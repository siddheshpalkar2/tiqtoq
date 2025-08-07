package com.app.tiqtoq.fragment;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Log;
import android.view.GestureDetector;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.databinding.DataBindingUtil;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.media3.common.MediaItem;
import androidx.media3.common.Player;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.datasource.DataSource;
import androidx.media3.datasource.DefaultDataSource;
import androidx.media3.exoplayer.DefaultLoadControl;
import androidx.media3.exoplayer.ExoPlayer;
import androidx.media3.exoplayer.LoadControl;
import androidx.media3.exoplayer.source.MediaSource;
import androidx.media3.exoplayer.source.ProgressiveMediaSource;
import androidx.media3.exoplayer.trackselection.DefaultTrackSelector;
import androidx.media3.exoplayer.upstream.DefaultAllocator;
import androidx.media3.ui.PlayerView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.PagerSnapHelper;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SnapHelper;

import com.app.tiqtoq.R;
import com.app.tiqtoq.adapter.ProfileVideosAdapter;
import com.app.tiqtoq.databinding.FragmentProfileVideoBinding;
import com.app.tiqtoq.fragment.profilefragment.MyProfileFragment;
import com.app.tiqtoq.model.BaseApiData;
import com.app.tiqtoq.model.ProfileVideoData;
import com.app.tiqtoq.model.VideoData;
import com.app.tiqtoq.network.CommonInterfaces;
import com.app.tiqtoq.network.RestApiManager;
import com.app.tiqtoq.util.MainApplication;
import com.app.tiqtoq.util.SharedPref;
import com.google.gson.Gson;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

import static com.app.tiqtoq.util.Constants.TRENDING;

@UnstableApi
public class ProfileVideoFragment extends Fragment implements Player.Listener {
    int apiPageNo = 1;
    String videoType = TRENDING;
    boolean apiCallIdle = true;
    boolean hasNextPage = false;
    private DataCallback dataCallback;
    ArrayList<ProfileVideoData> profileVideoData;
    int position = 0;

    public ProfileVideoFragment(ArrayList<ProfileVideoData> profileVideoData, boolean fromMyProfilePage, int position, DataCallback dataCallback) {
        this.dataCallback = dataCallback;
        this.profileVideoData = profileVideoData;
        this.position = position;
        this.fromMyProfilePage = fromMyProfilePage;
    }

    public interface DataCallback {
        void setLoaderVisibility(boolean visibility);
    }

    public ProfileVideoFragment(DataCallback dataCallback) {
        this.dataCallback = dataCallback;
    }

    FragmentProfileVideoBinding binding;
    int currentPage = -1;
    private ExoPlayer privious_player;
    boolean is_user_stop_video = false;
    boolean is_visible_to_user;
    Context context;
    boolean fromMyProfilePage = false;
    LinearLayoutManager layoutManager;
    ArrayList<ProfileVideoData> dataList;
    ProfileVideosAdapter adapter;
    LinearLayoutManager linearLayoutManagerFollowing;

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        binding = DataBindingUtil.inflate(inflater, R.layout.fragment_profile_video, container, false);
        View view = binding.getRoot();
        context = getActivity();
        //binding.appbarContainer.setVisibility(fromMyProfilePage ? View.VISIBLE : View.GONE);

        if (null != profileVideoData && profileVideoData.size() > 0) {
            dataList = profileVideoData;
            setAdapter();
            init();
        }
        return view;
    }

    private void init() {
        FragmentManager fragmentManager = getActivity().getSupportFragmentManager();
        if (null != fragmentManager) {
            fragmentManager.addOnBackStackChangedListener(new FragmentManager.OnBackStackChangedListener() {
                @Override
                public void onBackStackChanged() {
                    Fragment f = fragmentManager.findFragmentById(R.id.container);
                    if (f instanceof ProfileVideoFragment && privious_player != null) {
                        privious_player.setPlayWhenReady(true);
                    } else if (privious_player != null) {
                        privious_player.setPlayWhenReady(false);
                    }
                }
            });
        }

        binding.backImg.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                getActivity().getSupportFragmentManager().popBackStackImmediate();
            }
        });

        layoutManager = new LinearLayoutManager(context);
        linearLayoutManagerFollowing = new LinearLayoutManager(context);
        binding.videosRecyclerView.setLayoutManager(layoutManager);
        binding.followingRecyclerView.setLayoutManager(linearLayoutManagerFollowing);
        binding.videosRecyclerView.setHasFixedSize(false);
        SnapHelper snapHelper = new PagerSnapHelper();
        snapHelper.attachToRecyclerView(binding.videosRecyclerView);

        // this is the scroll listener of recycler view which will tell the current item number
        binding.videosRecyclerView.addOnScrollListener(new RecyclerView.OnScrollListener() {
            @Override
            public void onScrollStateChanged(RecyclerView recyclerView, int newState) {
                super.onScrollStateChanged(recyclerView, newState);
            }

            @Override
            public void onScrolled(RecyclerView recyclerView, int dx, int dy) {
                super.onScrolled(recyclerView, dx, dy);
                //here we find the current item number
                final int scrollOffset = recyclerView.computeVerticalScrollOffset();
                final int height = recyclerView.getHeight();
                int page_no = scrollOffset / height;

                if (adapter.getItemCount() - currentPage < 4 && apiCallIdle) {
                    if (hasNextPage) {
                        apiPageNo++;
                        //getDataFromApi(videoType, apiPageNo);
                    } else if (apiPageNo > 1) {
                        Toast.makeText(getActivity(), "No more videos ", Toast.LENGTH_SHORT).show();
                    }
                }

                if (page_no != currentPage) {
                    currentPage = page_no;

                    Release_Privious_Player();
                    Set_Player(currentPage);

                }
            }
        });
    }

    public void setAdapter() {
        adapter = new ProfileVideosAdapter(context, profileVideoData, new ProfileVideosAdapter.OnItemClickListener() {
            @Override
            public void onItemClick(int postion, final ProfileVideoData item, View view) {
                int id = view.getId();
                if (id == R.id.user_container) {
                    if (TextUtils.isEmpty(SharedPref.getPrefsHelper().getAuth())) {
                        LoginBottomSheet loginBottomSheet = new LoginBottomSheet();
                        loginBottomSheet.show(getActivity().getSupportFragmentManager(), loginBottomSheet.getTag());
                    } else {
                        if (null != item) {
                            FragmentTransaction ft = getActivity().getSupportFragmentManager().beginTransaction();
                            ft.add(R.id.container, new MyProfileFragment(item.user.id, false), MyProfileFragment.class.getName());
                            ft.addToBackStack(MyProfileFragment.class.getName());
                            ft.commit();
                        }
                    }
                } else if (id == R.id.follow_container) {
                    if (TextUtils.isEmpty(SharedPref.getPrefsHelper().getAuth())) {
                        LoginBottomSheet loginBottomSheet = new LoginBottomSheet();
                        loginBottomSheet.show(getActivity().getSupportFragmentManager(), loginBottomSheet.getTag());
                    } else {
                        if (null != item) {
                            Map<String, String> requestParams = new HashMap<>();
                            requestParams.put("follow_id", String.valueOf(item.user.id));
                            requestParams.put("type", item.user.follow ? "U" : "F");
                            item.user.follow = !item.user.follow;
                            adapter.notifyDataSetChanged();
                            RestApiManager.followUnfollow(requestParams, new CommonInterfaces.FollowUnfollowDelegate() {
                                @Override
                                public void FollowUnfollowSuccess(BaseApiData baseApiData) {
                                }

                                @Override
                                public void FollowUnfollowFailure(String error) {
                                    item.user.follow = !item.user.follow;
                                    adapter.notifyDataSetChanged();
                                }
                            });
                        }
                    }
                } else if (id == R.id.comment_layout) {
                    if (null != item) {
                        if (TextUtils.isEmpty(SharedPref.getPrefsHelper().getAuth())) {
                            LoginBottomSheet loginBottomSheet = new LoginBottomSheet();
                            loginBottomSheet.show(getActivity().getSupportFragmentManager(), loginBottomSheet.getTag());
                        } else {
                            Gson gson = new Gson();
                            VideoData videoData = gson.fromJson(gson.toJson(item), VideoData.class);
                            CommentBottomSheet commentBottomSheet = new CommentBottomSheet(videoData);
                            commentBottomSheet.show(getActivity().getSupportFragmentManager(), commentBottomSheet.getTag());
                        }

                    }
                } else if (id == R.id.sound_image_layout) {
                    if (TextUtils.isEmpty(SharedPref.getPrefsHelper().getAuth())) {
                        LoginBottomSheet loginBottomSheet = new LoginBottomSheet();
                        loginBottomSheet.show(getActivity().getSupportFragmentManager(), loginBottomSheet.getTag());
                    } else {
                        FragmentTransaction ft = getActivity().getSupportFragmentManager().beginTransaction();
                        ft.add(R.id.container, new SoundFragment(item.sound.id), SoundFragment.class.getName());
                        ft.addToBackStack(SoundFragment.class.getName());
                        ft.commit();
                    }
                } else if (id == R.id.like_layout) {
                    if (TextUtils.isEmpty(SharedPref.getPrefsHelper().getAuth())) {
                        LoginBottomSheet loginBottomSheet = new LoginBottomSheet();
                        loginBottomSheet.show(getActivity().getSupportFragmentManager(), loginBottomSheet.getTag());
                    } else {
                        if (null != item) {
                            item.like = item.like == 0 ? 1 : 0;
                            item.countLikes = item.like == 0 ? item.countLikes - 1 : item.countLikes + 1;
                            Map<String, String> requestParams = new HashMap<>();
                            requestParams.put("media_id", String.valueOf(item.id));
                            requestParams.put("type", item.like == 0 ? "L" : "U");
                            adapter.notifyDataSetChanged();
                            RestApiManager.likeUnLikeVideo(requestParams, new CommonInterfaces.LikeUnlikeDelegate() {
                                @Override
                                public void LikeUnlikeSuccess(BaseApiData baseApiData) {
                                }

                                @Override
                                public void LikeUnlikeFailure(String error) {
                                    item.like = item.like == 0 ? 1 : 0;
                                    item.countLikes = item.like == 0 ? item.countLikes - 1 : item.countLikes + 1;
                                    adapter.notifyDataSetChanged();
                                }
                            });
                        }
                    }
                }
            }

            @Override
            public void onSingleItemCheckFollow(int positon, ProfileVideoData homeGetSet) {
                //   homeGetSetGlobal = homeGetSet;
                //  checkFollowUnFollowStatus(homeGetSet.fb_id);
            }
        });

        adapter.setHasStableIds(true);
        binding.videosRecyclerView.setAdapter(adapter);

        adapter.notifyDataSetChanged();
        Handler handler = new Handler();
        handler.postDelayed(new Runnable() {
            public void run() {
                try {
                    binding.videosRecyclerView.scrollToPosition(position);
                } catch (Exception e) {}
            }
        }, 500);

    }


    @Override
    public void onPlayerStateChanged(boolean playWhenReady, int playbackState) {

        if (playbackState == Player.STATE_BUFFERING) {
            binding.bottomProgressBar.setVisibility(View.VISIBLE);
        } else if (playbackState == Player.STATE_READY) {
            binding.bottomProgressBar.setVisibility(View.GONE);
        }


    }

    public void Set_Player(final int currentPage) {
        if (null == dataList || dataList.size() <= currentPage || currentPage == -1) {
            return;
        }
        final ProfileVideoData item = dataList.get(currentPage);

        // Use direct media url as in HomeFragment
        String proxyUrl = item.media;

        DefaultLoadControl loadControl = new DefaultLoadControl.Builder()
                .setAllocator(new DefaultAllocator(true, 16))
                .setBufferDurationsMs(1 * 1024, 1 * 1024, 500, 1024)
                .setTargetBufferBytes(-1)
                .setPrioritizeTimeOverSizeThresholds(true)
                .build();

        DefaultTrackSelector trackSelector = new DefaultTrackSelector(context);

        ExoPlayer player = new ExoPlayer.Builder(context)
                .setTrackSelector(trackSelector)
                .setLoadControl(loadControl)
                .build();

        MediaItem mediaItem = MediaItem.fromUri(Uri.parse(proxyUrl));
        DataSource.Factory dataSourceFactory = new DefaultDataSource.Factory(context);
        MediaSource mediaSource = new ProgressiveMediaSource.Factory(dataSourceFactory)
                .createMediaSource(mediaItem);

        Log.e("UrlMain", proxyUrl);

        player.setMediaSource(mediaSource);
        player.prepare();

        player.setRepeatMode(Player.REPEAT_MODE_ALL);
        player.addListener(this);

        View layout = layoutManager.findViewByPosition(currentPage);
        if (null == layout) {
            return;
        }
        final PlayerView playerView = layout.findViewById(R.id.playerview);
        playerView.setPlayer(player);

        player.setPlayWhenReady(true);

        privious_player = player;

        playerView.setOnTouchListener(new View.OnTouchListener() {
            private GestureDetector gestureDetector = new GestureDetector(context, new GestureDetector.SimpleOnGestureListener() {

                @Override
                public boolean onFling(MotionEvent e1, MotionEvent e2, float velocityX, float velocityY) {
                    super.onFling(e1, e2, velocityX, velocityY);
                    float deltaX = e1.getX() - e2.getX();
                    float deltaXAbs = Math.abs(deltaX);
                    // Only when swipe distance between minimal and maximal distance value then we treat it as effective swipe
                    if ((deltaXAbs > 100) && (deltaXAbs < 1000)) {
                        if (deltaX > 0) {
                            //  OpenProfile(item, true);
                        }
                    }
                    return true;
                }

                @Override
                public boolean onSingleTapUp(MotionEvent e) {
                    super.onSingleTapUp(e);
                    if (!player.getPlayWhenReady()) {
                        is_user_stop_video = false;
                        privious_player.setPlayWhenReady(true);
                    } else {
                        is_user_stop_video = true;
                        privious_player.setPlayWhenReady(false);
                    }
                    return true;
                }

                @Override
                public void onLongPress(MotionEvent e) {
                    super.onLongPress(e);
                    //  Show_video_option(item);
                }

                @Override
                public boolean onDoubleTap(MotionEvent e) {

                    if (!player.getPlayWhenReady()) {
                        is_user_stop_video = false;
                        privious_player.setPlayWhenReady(true);
                    }
                  /*  if (Variables.sharedPreferences.getBoolean(Variables.islogin, false)) {
                        Show_heart_on_DoubleTap(item, mainlayout, e);
                        Like_Video(currentPage, item);
                    } else {
                        Toast.makeText(context, "Please Login into app", Toast.LENGTH_SHORT).show();
                    }*/
                    return super.onDoubleTap(e);

                }
            });

            @Override
            public boolean onTouch(View v, MotionEvent event) {
                gestureDetector.onTouchEvent(event);
                return true;
            }
        });

        TextView desc_txt = layout.findViewById(R.id.desc_txt);

       /* HashTagHelper.Creator.create(context.getResources().getColor(R.color.maincolor), new HashTagHelper.OnHashTagClickListener() {
            @Override
            public void onHashTagClicked(String hashTag) {

                onPause();
                OpenHashtag(hashTag);

            }
        }).handle(desc_txt);


        LinearLayout soundimage = (LinearLayout) layout.findViewById(R.id.sound_image_layout);
        Animation sound_animation = AnimationUtils.loadAnimation(context, R.anim.d_clockwise_rotation);
        soundimage.startAnimation(sound_animation);

        if (Variables.sharedPreferences.getBoolean(Variables.islogin, false))
            Functions.Call_Api_For_update_view(getActivity(), item.video_id);


        swipe_count++;
        if (swipe_count > 6) {
            Show_add();
            swipe_count = 0;
        }

        Call_Api_For_Singlevideos(currentPage);
*/
    }


    @Override
    public void setUserVisibleHint(boolean isVisibleToUser) {
        super.setUserVisibleHint(isVisibleToUser);
        is_visible_to_user = isVisibleToUser;

        if (privious_player != null && (isVisibleToUser && !is_user_stop_video)) {
            privious_player.setPlayWhenReady(true);
        } else if (privious_player != null && !isVisibleToUser) {
            privious_player.setPlayWhenReady(false);
        }
    }


    public void Release_Privious_Player() {
        if (privious_player != null) {
            privious_player.removeListener(this);
            privious_player.release();
        }
    }

    @Override
    public void onResume() {
        super.onResume();
        if ((privious_player != null && (is_visible_to_user && !is_user_stop_video)) && !is_fragment_exits()) {
            privious_player.setPlayWhenReady(true);
        }
    }


    @Override
    public void onPause() {
        super.onPause();
        if (privious_player != null) {
            privious_player.setPlayWhenReady(false);
        }
    }


    @Override
    public void onStop() {
        super.onStop();
        if (privious_player != null) {
            privious_player.setPlayWhenReady(false);
        }
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        if (privious_player != null) {
            privious_player.release();
        }

    }

    public boolean is_fragment_exits() {
        FragmentManager fm = getActivity().getSupportFragmentManager();
        if (fm.getBackStackEntryCount() == 0) {
            return false;
        } else {
            return true;
        }

    }

}

