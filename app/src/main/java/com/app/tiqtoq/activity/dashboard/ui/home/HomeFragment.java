package com.app.tiqtoq.activity.dashboard.ui.home;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.GestureDetector;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.databinding.DataBindingUtil;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.PagerSnapHelper;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SnapHelper;

// Use androidx.media3 imports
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

import com.app.tiqtoq.R;
import com.app.tiqtoq.adapter.HomeVideosAdapter;
import com.app.tiqtoq.databinding.FragmentHomeBinding;
import com.app.tiqtoq.model.VideoApiData;
import com.app.tiqtoq.model.VideoData;
import com.app.tiqtoq.network.CommonInterfaces;
import com.app.tiqtoq.network.RestApiManager;
import com.app.tiqtoq.util.MainApplication;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

import static com.app.tiqtoq.util.Constants.TRENDING;

@UnstableApi
public class HomeFragment extends Fragment implements Player.Listener {

    private com.app.tiqtoq.fragment.HomeFragment.DataCallback dataCallback;

    String videoType = TRENDING;
    private HomeViewModel homeViewModel;

    public HomeFragment(com.app.tiqtoq.fragment.HomeFragment.DataCallback dataCallback) {
        this.dataCallback = dataCallback;
    }

    FragmentHomeBinding binding;

    int currentPage = -1;
    boolean hasNextPage = false;
    private ExoPlayer privious_player;
    boolean is_user_stop_video = false;
    boolean is_visible_to_user;
    Context context;
    LinearLayoutManager layoutManager;
    ArrayList<VideoData> dataList;
    HomeVideosAdapter adapter;
    boolean isSettingOpen = false;
    int apiPageNo = 1;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             ViewGroup container, Bundle savedInstanceState) {
        binding = DataBindingUtil.inflate(inflater, R.layout.fragment_home, container, false);
        View view = binding.getRoot();
        context = getActivity();
        init();
        getDataFromApi(videoType, apiPageNo);
        return view;
    }

    private void init() {
        layoutManager = new LinearLayoutManager(context);
        binding.videosRecyclerView.setLayoutManager(layoutManager);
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
                final int scrollOffset = recyclerView.computeVerticalScrollOffset();
                final int height = recyclerView.getHeight();
                int page_no = scrollOffset / height;

                if (adapter != null && adapter.getItemCount() - currentPage < 4) {
                    if (hasNextPage) {
                        apiPageNo++;
                        getDataFromApi(videoType, apiPageNo);
                    } else {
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


     /*   binding.swiperefresh.setProgressViewOffset(false, 0, 200);

        binding.swiperefresh.setColorSchemeResources(R.color.black);
        binding.swiperefresh.setOnRefreshListener(new SwipeRefreshLayout.OnRefreshListener() {
            @Override
            public void onRefresh() {
                // Call_Api_For_get_Allvideos();
            }
        });*/

        binding.settingImageView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (isSettingOpen) {
                    isSettingOpen = false;
                    binding.settingOptionLinearLayout.setVisibility(View.GONE);
                    binding.settingMainRelativeLayout.setBackgroundColor(getActivity().getResources().getColor(R.color.transperent));
                } else {
                    isSettingOpen = true;
                    binding.settingOptionLinearLayout.setVisibility(View.VISIBLE);
                    binding.settingMainRelativeLayout.setBackgroundResource(R.drawable.settinbgtransparent);
                }
            }
        });
    }


    public void setAdapter() {

        adapter = new HomeVideosAdapter(context, dataList, new HomeVideosAdapter.OnItemClickListener() {
            @Override
            public void onItemClick(int postion, final VideoData item, View view) {
                switch (view.getId()) {/*



                    case R.id.user_pic:
                        onPause();
                        OpenProfile(item, false);
                        break;

                    case R.id.followImageView:
                        if (Variables.sharedPreferences.getBoolean(Variables.islogin, false)) {
                            Follow_unFollow_User();
                        } else {
                            Toast.makeText(context, "Please login in to app", Toast.LENGTH_SHORT).show();
                        }
                        break;
                    case R.id.username:
                        onPause();
                        OpenProfile(item, false);
                        break;

                    case R.id.like_layout:
                        if (Variables.sharedPreferences.getBoolean(Variables.islogin, false)) {
                            Like_Video(postion, item);
                        } else {
                            Toast.makeText(context, "Please Login.", Toast.LENGTH_SHORT).show();
                        }
                        break;

                    case R.id.comment_layout:
                        OpenComment(item);
                        break;

                    case R.id.shared_layout:
                        if (!is_add_show && (mInterstitialAd != null && mInterstitialAd.isLoaded())) {
                            mInterstitialAd.show();
                            is_add_show = true;
                        } else {
                            is_add_show = false;
                            final VideoAction_F fragment = new VideoAction_F(item.video_id, new Fragment_Callback() {
                                @Override
                                public void Responce(Bundle bundle) {

                                    if (bundle.getString("action").equals("save")) {
                                        Save_Video(item);
                                    } else if (bundle.getString("action").equals("delete")) {
                                        Functions.Show_loader(context, false, false);
                                        Functions.Call_Api_For_Delete_Video(getActivity(), item.video_id, new API_CallBack() {
                                            @Override
                                            public void ArrayData(ArrayList arrayList) {

                                            }

                                            @Override
                                            public void OnSuccess(String responce) {
                                                data_list.remove(currentPage);
                                                adapter.notifyDataSetChanged();

                                            }

                                            @Override
                                            public void OnFail(String responce) {

                                            }
                                        });

                                    }

                                }
                            });

                            Bundle bundle = new Bundle();
                            bundle.putString("video_id", item.video_id);
                            bundle.putString("user_id", item.fb_id);
                            fragment.setArguments(bundle);
                            fragment.show(getChildFragmentManager(), "");
                        }

                        break;


                    case R.id.sound_image_layout:
                        if (Variables.sharedPreferences.getBoolean(Variables.islogin, false)) {
                            if (check_permissions()) {

                                Intent intent = new Intent(getActivity(), VideoSound_A.class);
                                intent.putExtra("data", item);
                                startActivity(intent);
                            }
                        } else {
                            Toast.makeText(context, "Please Login.", Toast.LENGTH_SHORT).show();
                        }

                        break;*/
                }
            }

            @Override
            public void onSingleItemCheckFollow(int positon, VideoData homeGetSet) {
                //   homeGetSetGlobal = homeGetSet;
                //  checkFollowUnFollowStatus(homeGetSet.fb_id);
            }
        });

        adapter.setHasStableIds(true);
        binding.videosRecyclerView.setAdapter(adapter);
        adapter.notifyDataSetChanged();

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
        if (dataList == null || dataList.size() <= currentPage || currentPage == -1) {
            return;
        }
        final VideoData item = dataList.get(currentPage);

        // Use direct media url as in ProfileVideoFragment (no proxy for now)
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
        if (layout == null) {
            return;
        }
        final PlayerView playerView = layout.findViewById(R.id.playerview);
        playerView.setPlayer(player);

        player.setPlayWhenReady(true);

        privious_player = player;

        final RelativeLayout mainlayout = layout.findViewById(R.id.mainlayout);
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


    public void Release_Privious_Player() {
        if (privious_player != null) {
            privious_player.removeListener(this);
            privious_player.release();
        }
    }

    void getDataFromApi(String type, int pageNo) {
        Map<String, String> requestParams = new HashMap<>();
        requestParams.put("type", "V");
        dataCallback.setLoaderVisibility(true);
        RestApiManager.getTrendingVideos(type, pageNo, requestParams, new CommonInterfaces.TrendingVideoDelegate() {
            @Override
            public void trendingVideoSuccess(VideoApiData videoApiData) {
                dataCallback.setLoaderVisibility(false);
                if (null != videoApiData && null != videoApiData.data && videoApiData.data.size() > 0) {
                    hasNextPage = (null != videoApiData.links && !TextUtils.isEmpty(videoApiData.links.next));
                    dataList = videoApiData.data;
                    setAdapter();
                }
            }

            @Override
            public void trendingVideoFailure(String error) {
                dataCallback.setLoaderVisibility(false);
            }
        });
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

