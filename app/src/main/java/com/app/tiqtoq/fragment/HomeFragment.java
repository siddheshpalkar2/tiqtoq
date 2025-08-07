package com.app.tiqtoq.fragment;

import android.Manifest;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Color;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Log;
import android.view.GestureDetector;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.databinding.DataBindingUtil;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.media3.common.MediaItem;
import androidx.media3.common.Player;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import androidx.media3.datasource.DataSource;
import androidx.media3.datasource.DefaultDataSource;
import androidx.media3.datasource.DefaultDataSourceFactory;
import androidx.media3.exoplayer.DefaultLoadControl;
import androidx.media3.exoplayer.ExoPlayer;
import androidx.media3.exoplayer.LoadControl;
import androidx.media3.exoplayer.SimpleExoPlayer;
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
import com.app.tiqtoq.adapter.FollowingAdapter;
import com.app.tiqtoq.adapter.HomeVideosAdapter;
import com.app.tiqtoq.databinding.FragmentHomeBinding;
import com.app.tiqtoq.fragment.profilefragment.MyProfileFragment;
import com.app.tiqtoq.model.BaseApiData;
import com.app.tiqtoq.model.FollowerUserData;
import com.app.tiqtoq.model.ReportData;
import com.app.tiqtoq.model.User;
import com.app.tiqtoq.model.VideoApiData;
import com.app.tiqtoq.model.VideoData;
import com.app.tiqtoq.network.CommonInterfaces;
import com.app.tiqtoq.network.RestApiManager;
import com.app.tiqtoq.util.DownloadProgressDialog;
import com.app.tiqtoq.util.MainApplication;
import com.app.tiqtoq.util.SharedPref;
import com.app.tiqtoq.util.VideoDownload;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

import static com.app.tiqtoq.util.Constants.FOLLOWING;
import static com.app.tiqtoq.util.Constants.TRENDING;


@UnstableApi
public class HomeFragment extends Fragment implements Player.Listener {
    int apiPageNo = 1;
    String videoType = TRENDING;
    ArrayList<ReportData.Data> reportData;
    boolean apiCallIdle = true;
    boolean hasNextPage = false;
    private static final int PERMISSION_CODE = 1000;
    private DataCallback dataCallback;
    boolean showWelcomeScreen;
    private ExoPlayer privious_player;
    public interface DataCallback {

        void setLoaderVisibility(boolean visibility);
    }


    public HomeFragment(boolean showWelcomeScreen, DataCallback dataCallback) {
        this.dataCallback = dataCallback;
        this.showWelcomeScreen = showWelcomeScreen;
    }

    ArrayList<User> followUserData;
    FollowingAdapter FollowAdapter;
    FragmentHomeBinding binding;
    int currentPage = -1;
//    SimpleExoPlayer privious_player;
    boolean is_user_stop_video = false;
    boolean is_visible_to_user;
    Context context;
    LinearLayoutManager layoutManager;
    ArrayList<VideoData> dataList;
    HomeVideosAdapter adapter;
    LinearLayout layoutFollowing;
    boolean isSettingOpen = false;
    LinearLayoutManager linearLayoutManagerFollowing;


    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        binding = DataBindingUtil.inflate(inflater, R.layout.fragment_home, container, false);
        View view = binding.getRoot();
        init();
        getDataFromApi(videoType, apiPageNo);
        getFollowUserData();
        getReportData();
        return view;
    }

    @Override
    public void onAttachFragment(@NonNull Fragment childFragment) {
        super.onAttachFragment(childFragment);
        int i = 0;
        if (isVisible()) {
            i = 1;
        }
    }

    private void init() {
        FragmentManager fragmentManager = getActivity().getSupportFragmentManager();
        if (null != fragmentManager) {
            fragmentManager.addOnBackStackChangedListener(new FragmentManager.OnBackStackChangedListener() {
                @Override
                public void onBackStackChanged() {
                    Fragment f = fragmentManager.findFragmentById(R.id.container);
                    if (f instanceof HomeFragment) {
                        privious_player.setPlayWhenReady(true);
                    } else {
                        privious_player.setPlayWhenReady(false);
                    }
                }
            });
        }


        layoutManager = new LinearLayoutManager(context);
        linearLayoutManagerFollowing = new LinearLayoutManager(context);
        binding.videosRecyclerView.setLayoutManager(layoutManager);
        binding.followingRecyclerView.setLayoutManager(linearLayoutManagerFollowing);
        binding.videosRecyclerView.setHasFixedSize(false);
        SnapHelper snapHelper = new PagerSnapHelper();
        snapHelper.attachToRecyclerView(binding.videosRecyclerView);
        context = getActivity();

        binding.followingMenuLayout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                isSettingOpen = false;
                binding.settingOptionLinearLayout.setVisibility(View.GONE);
                binding.settingMainRelativeLayout.setBackgroundColor(getActivity().getResources().getColor(R.color.transperent));
                binding.followingRecyclerView.setVisibility(View.VISIBLE);
            }
        });

        binding.downloadLayout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                isSettingOpen = false;
                binding.settingOptionLinearLayout.setVisibility(View.GONE);
                binding.settingMainRelativeLayout.setBackgroundColor(getActivity().getResources().getColor(R.color.transperent));

                boolean storagePermission = ActivityCompat.checkSelfPermission(getActivity(), Manifest.permission.WRITE_EXTERNAL_STORAGE) == PackageManager.PERMISSION_GRANTED;
                if (storagePermission) {
                    downloadVideo();
                } else {
                    String[] permission = {Manifest.permission.WRITE_EXTERNAL_STORAGE};
                    ActivityCompat.requestPermissions(getActivity(), permission, PERMISSION_CODE);
                }

            }
        });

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
                        getDataFromApi(videoType, apiPageNo);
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

//        binding.linearlayoutlanguage.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View view) {
//                LanguageBottomSheetFragment bf = new LanguageBottomSheetFragment();
//                bf.show(getActivity().getSupportFragmentManager(), bf.getTag());
//
//
//            }
//        });
        binding.layoutFollowing.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (TextUtils.isEmpty(SharedPref.getPrefsHelper().getAuth())) {
                    LoginBottomSheet loginBottomSheet = new LoginBottomSheet();
                    loginBottomSheet.show(getActivity().getSupportFragmentManager(), loginBottomSheet.getTag());
                } else {
                    binding.viewTrendingLine.setVisibility(View.INVISIBLE);
                    binding.followingMenuLayout.setVisibility(View.VISIBLE);
                    binding.viewFollowing.setVisibility(View.VISIBLE);
                    binding.followingRecyclerView.setVisibility(View.GONE);
                    FollowAdapter = new FollowingAdapter(getActivity(), followUserData);
                    binding.followingRecyclerView.setAdapter(FollowAdapter);
                    videoType = FOLLOWING;
                    apiPageNo = 1;
                    getDataFromApi(videoType, apiPageNo);
                }
            }
        });
        binding.layoutTrending.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                binding.followingMenuLayout.setVisibility(View.GONE);
                binding.viewTrendingLine.setVisibility(View.VISIBLE);
                binding.viewFollowing.setVisibility(View.INVISIBLE);
                binding.followingRecyclerView.setVisibility(View.GONE);
                binding.followingRecyclerView.setAdapter(null);
                videoType = TRENDING;
                apiPageNo = 1;
                getDataFromApi(videoType, apiPageNo);
            }
        });
        binding.linearLayoutReport.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                isSettingOpen = false;
                binding.settingOptionLinearLayout.setVisibility(View.GONE);
                binding.settingMainRelativeLayout.setBackgroundColor(getActivity().getResources().getColor(R.color.transperent));
                VideoData videoData = adapter.getItemAtPosition(currentPage);
                if (null != videoData) {
                    ReportBottomFragment reportBottomFragment = new ReportBottomFragment(reportData, videoData.id);
                    reportBottomFragment.show(getActivity().getSupportFragmentManager(), reportBottomFragment.getTag());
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
                    binding.followingRecyclerView.setVisibility(View.GONE);
                    binding.settingOptionLinearLayout.setVisibility(View.VISIBLE);
                    binding.settingMainRelativeLayout.setBackgroundResource(R.drawable.settinbgtransparent);
                }
            }
        });
    }

    void getReportData() {
        RestApiManager.getReportData(new CommonInterfaces.ReportDelegate() {
            @Override
            public void ReportSuccess(ReportData rData) {
                if (null != rData && null != rData.data) {
                    reportData = rData.data;
                }
            }

            @Override
            public void ReportFailure(String error) {

            }
        });

    }

    private void downloadVideo() {
        LinearLayoutManager linearLayoutManager = (LinearLayoutManager) binding.videosRecyclerView.getLayoutManager();
        if (null != linearLayoutManager) {
            int position = linearLayoutManager.findFirstVisibleItemPosition();
            if (position >= 0) {
                VideoData videoData = adapter.getItemAtPosition(position);
                if (null != videoData) {
                    new VideoDownload(getActivity(), new DownloadProgressDialog(getActivity()), videoData.media).execute(videoData.media);
                }
            }
        }
    }


    public void setAdapter() {
        adapter = new HomeVideosAdapter(context, dataList, new HomeVideosAdapter.OnItemClickListener() {
            @Override
            public void onItemClick(int postion, final VideoData item, View view) {
                VideoData videoData = adapter.getItemAtPosition(postion);
                int id = view.getId();
                if (id == R.id.user_container) {
                    if (TextUtils.isEmpty(SharedPref.getPrefsHelper().getAuth())) {
                        LoginBottomSheet loginBottomSheet = new LoginBottomSheet();
                        loginBottomSheet.show(getActivity().getSupportFragmentManager(), loginBottomSheet.getTag());
                    } else {
                        if (null != videoData) {
                            FragmentTransaction ft = getActivity().getSupportFragmentManager().beginTransaction();
                            ft.add(R.id.container, new MyProfileFragment(videoData.user.id, false), MyProfileFragment.class.getName());
                            ft.addToBackStack(MyProfileFragment.class.getName());
                            ft.commit();
                        }
                    }
                } else if (id == R.id.share_text) {
                    boolean storagePermission = ActivityCompat.checkSelfPermission(getActivity(), Manifest.permission.WRITE_EXTERNAL_STORAGE) == PackageManager.PERMISSION_GRANTED;
                    if (!storagePermission) {
                        String[] permission = {Manifest.permission.WRITE_EXTERNAL_STORAGE};
                        ActivityCompat.requestPermissions(getActivity(), permission, PERMISSION_CODE);
                        return;
                    }
                    new VideoDownload(getActivity(), new DownloadProgressDialog(getActivity()), videoData.media, new VideoDownload.VideoPathCallBack() {
                        @Override
                        public void onDownloadComplete(Uri videoUri) {
                            Intent shareIntent = new Intent();
                            shareIntent.setAction(Intent.ACTION_SEND);
                            shareIntent.putExtra(Intent.EXTRA_STREAM, videoUri);
                            shareIntent.putExtra(Intent.EXTRA_TEXT, (videoData.description != null) ? videoData.description : "" + "\n\nhttps://play.google.com/store/apps/details?id=com.next.innovation.takatak");
                            shareIntent.putExtra(Intent.EXTRA_SUBJECT, videoData.description);
                            shareIntent.setType("video/mp4");
                            shareIntent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);
                            startActivity(Intent.createChooser(shareIntent, "app playstore url"));
                            //startActivity(shareIntent);
                        }
                    }).execute(videoData.media);
                } else if (id == R.id.follow_container) {
                    if (TextUtils.isEmpty(SharedPref.getPrefsHelper().getAuth())) {
                        LoginBottomSheet loginBottomSheet = new LoginBottomSheet();
                        loginBottomSheet.show(getActivity().getSupportFragmentManager(), loginBottomSheet.getTag());
                    } else {
                        if (null != videoData) {
                            Map<String, String> requestParams = new HashMap<>();
                            requestParams.put("follow_id", String.valueOf(videoData.user.id));
                            requestParams.put("type", videoData.user.follow ? "U" : "F");
                            videoData.user.follow = !videoData.user.follow;
                            adapter.notifyDataSetChanged();
                            RestApiManager.followUnfollow(requestParams, new CommonInterfaces.FollowUnfollowDelegate() {
                                @Override
                                public void FollowUnfollowSuccess(BaseApiData baseApiData) {
                                    Toast toast = Toast.makeText(getActivity(), "You are " + (videoData.user.follow ? "following" : "unfollowing") + " to" + videoData.user.tiqToqId, Toast.LENGTH_LONG);
                                    toast.setGravity(Gravity.TOP | Gravity.CENTER_HORIZONTAL, 0, 150);
                                    View view = toast.getView();
                                    //To change the Background of Toast
                                    view.setBackground(ContextCompat.getDrawable(getActivity(), R.drawable.bgwhite8radius));
                                    TextView text = (TextView) view.findViewById(android.R.id.message);
                                    //Shadow of the Of the Text Color
                                    text.setShadowLayer(18, 0, 0, Color.TRANSPARENT);
                                    text.setPadding(6, 0, 6, 0);
                                    text.setTextColor(Color.BLACK);
                                    toast.show();
                                }

                                @Override
                                public void FollowUnfollowFailure(String error) {
                                    videoData.user.follow = !videoData.user.follow;
                                    adapter.notifyDataSetChanged();
                                }
                            });
                        }
                    }
                } else if (id == R.id.comment_layout) {
                    if (null != videoData) {
                        if (TextUtils.isEmpty(SharedPref.getPrefsHelper().getAuth())) {
                            LoginBottomSheet loginBottomSheet = new LoginBottomSheet();
                            loginBottomSheet.show(getActivity().getSupportFragmentManager(), loginBottomSheet.getTag());
                        } else {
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
                        ft.add(R.id.container, new SoundFragment(videoData.sound.id), SoundFragment.class.getName());
                        ft.addToBackStack(SoundFragment.class.getName());
                        ft.commit();
                    }
                } else if (id == R.id.like_layout) {
                    if (TextUtils.isEmpty(SharedPref.getPrefsHelper().getAuth())) {
                        LoginBottomSheet loginBottomSheet = new LoginBottomSheet();
                        loginBottomSheet.show(getActivity().getSupportFragmentManager(), loginBottomSheet.getTag());
                    } else {
                        if (null != videoData) {
                            videoData.like = videoData.like == 0 ? 1 : 0;
                            videoData.countLikes = videoData.like == 0 ? videoData.countLikes - 1 : videoData.countLikes + 1;
                            Map<String, String> requestParams = new HashMap<>();
                            requestParams.put("media_id", String.valueOf(videoData.id));
                            requestParams.put("type", videoData.like == 0 ? "L" : "U");
                            adapter.notifyDataSetChanged();
                            RestApiManager.likeUnLikeVideo(requestParams, new CommonInterfaces.LikeUnlikeDelegate() {
                                @Override
                                public void LikeUnlikeSuccess(BaseApiData baseApiData) {

                                }

                                @Override
                                public void LikeUnlikeFailure(String error) {
                                    videoData.like = videoData.like == 0 ? 1 : 0;
                                    videoData.countLikes = videoData.like == 0 ? videoData.countLikes - 1 : videoData.countLikes + 1;
                                    adapter.notifyDataSetChanged();
                                }
                            });
                        }
                    }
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
        binding.videosRecyclerView.setItemViewCacheSize(5);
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

        if (null == dataList || dataList.size() <= currentPage || currentPage == -1) {
            return;
        }
        final VideoData item = dataList.get(currentPage);

//        Call_cache();


//        HttpProxyCacheServer proxy = MainApplication.getProxy(context);
//        String proxyUrl = proxy.getProxyUrl();
        String proxyUrl = item.media;

        DefaultLoadControl loadControl = new DefaultLoadControl.Builder()
                .setAllocator(new DefaultAllocator(true, 16))
                .setBufferDurationsMs(1 * 1024, 1 * 1024, 500, 1024)
                .setTargetBufferBytes(-1)
                .setPrioritizeTimeOverSizeThresholds(true)
//                .createDefaultLoadControl();
                .build();

       /* DefaultTrackSelector trackSelector = new DefaultTrackSelector();
        final SimpleExoPlayer player = ExoPlayerFactory.newSimpleInstance(context, trackSelector, loadControl);

        DataSource.Factory dataSourceFactory = new DefaultDataSourceFactory(context,
                Util.getUserAgent(context, context.getResources().getString(R.string.app_name)));


        MediaSource videoSource = new ExtractorMediaSource.Factory(dataSourceFactory)
                .createMediaSource(Uri.parse(proxyUrl));*/

// 2. Create a DefaultTrackSelector
        DefaultTrackSelector trackSelector = new DefaultTrackSelector(context);

        // 3. Create an ExoPlayer instance
        // Note: SimpleExoPlayer is now just ExoPlayer in androidx.media3
        ExoPlayer player = new ExoPlayer.Builder(context)
                .setTrackSelector(trackSelector)
                .setLoadControl(loadControl)
                .build();

        // 4. Create a MediaItem
        MediaItem mediaItem = MediaItem.fromUri(Uri.parse(proxyUrl));
        DataSource.Factory dataSourceFactory = new DefaultDataSource.Factory(context);
// 6. Create a MediaSource
        MediaSource mediaSource = new ProgressiveMediaSource.Factory(dataSourceFactory)
                .createMediaSource(mediaItem);
        // Log.d(Variables.tag, item.video_url);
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


        player.setPlayWhenReady(true); // is_visible_to_user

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

        if (showWelcomeScreen) {
            privious_player.setPlayWhenReady(false);
        }

    }

    public void playVideo() {
        if (privious_player != null) {
            showWelcomeScreen = false;
            privious_player.setPlayWhenReady(true);
        }
    }


   /* public void Call_cache() {

        if (currentPage + 1 < dataList.size()) {
            HttpProxyCacheServer proxy = MainApplication.getProxy(context);
            proxy.getProxyUrl(dataList.get(currentPage + 1).media);
        }
    }*/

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


    // when we swipe for another video this will relaese the privious player


    public void Release_Privious_Player() {
        if (privious_player != null) {
            privious_player.removeListener(this);
            privious_player.release();
        }
    }

    void getFollowUserData() {
        RestApiManager.getFollowerUser(new CommonInterfaces.FollowUserDelegate() {
            @Override
            public void FollowUserSuccess(FollowerUserData followerUserData) {
                if (null != followerUserData && null != followerUserData.data) {
                    followUserData = followerUserData.data;
                    if (FollowAdapter != null) {
                        FollowAdapter.setData(followerUserData.data);
                        FollowAdapter.notifyDataSetChanged();
                    }


                }
            }

            @Override
            public void FollowUserFailure(String error) {

            }
        });
    }

    void getDataFromApi(String type, int pageNo) {
        apiCallIdle = false;
        Map<String, String> requestParams = new HashMap<>();
        requestParams.put("type", "V");
        if (apiPageNo == 1) {
            dataCallback.setLoaderVisibility(true);
        }
        RestApiManager.getTrendingVideos(type, pageNo, requestParams, new CommonInterfaces.TrendingVideoDelegate() {
            @Override
            public void trendingVideoSuccess(VideoApiData videoApiData) {
                dataCallback.setLoaderVisibility(false);
                apiCallIdle = true;
                if (null != videoApiData && null != videoApiData.data && videoApiData.data.size() > 0) {
                    hasNextPage = (null != videoApiData.links && !TextUtils.isEmpty(videoApiData.links.next));
                    if (apiPageNo > 1) {
                        dataList.addAll(videoApiData.data);
                        adapter.notifyDataSetChanged();
                    } else {
                        dataList = videoApiData.data;
                        setAdapter();
                        new Handler().postDelayed(new Runnable() {
                            @Override
                            public void run() {
                                Release_Privious_Player();
                                Set_Player(0);
                            }
                        }, 1000);

                    }


                }
            }

            @Override
            public void trendingVideoFailure(String error) {
                apiCallIdle = true;
                dataCallback.setLoaderVisibility(false);
            }
        });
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
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        switch (requestCode) {
            case PERMISSION_CODE: {
                if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                    downloadVideo();
                } else {
                    Toast.makeText(getActivity(), "Permission denied...", Toast.LENGTH_SHORT).show();
                }
            }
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