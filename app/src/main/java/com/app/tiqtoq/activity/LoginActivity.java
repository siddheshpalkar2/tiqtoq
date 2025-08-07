package com.app.tiqtoq.activity;

import android.content.Intent;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.method.PasswordTransformationMethod;
import android.util.Log;
import android.view.View;
import android.widget.Toast;

import androidx.annotation.OptIn;
import androidx.core.content.res.ResourcesCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.databinding.DataBindingUtil;
import androidx.media3.common.MediaItem;
import androidx.media3.common.Player;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.datasource.DataSource;
import androidx.media3.datasource.DefaultDataSource;
import androidx.media3.exoplayer.DefaultLoadControl;
import androidx.media3.exoplayer.ExoPlayer;
import androidx.media3.exoplayer.source.MediaSource;
import androidx.media3.exoplayer.source.ProgressiveMediaSource;
import androidx.media3.exoplayer.trackselection.DefaultTrackSelector;
import androidx.media3.exoplayer.upstream.DefaultAllocator;

import com.app.tiqtoq.R;
import com.app.tiqtoq.baseactivity.BaseActivity;
import com.app.tiqtoq.databinding.ActivityLoginBinding;
import com.app.tiqtoq.model.LoginData;
import com.app.tiqtoq.network.CommonInterfaces;
import com.app.tiqtoq.network.RestApiManager;

import java.util.HashMap;
import java.util.Map;


public class LoginActivity extends BaseActivity {

    public static final String SiGNUP_USER = "signup_user";

    ActivityLoginBinding binding;
    boolean isPasswordShow = false;
    boolean isSignupUser = false;
    Map<String, String> requestParams = new HashMap<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.setDecorFitsSystemWindows(getWindow(), false);
        // setContentView(R.layout.activity_login);
        if (getIntent() != null) {
            isSignupUser = getIntent().getBooleanExtra(SiGNUP_USER, false);
        }
        binding = DataBindingUtil.setContentView(this, R.layout.activity_login);
        hideStatusBar();
        // In your LoginActivity.java, after binding is initialized
        ViewCompat.setOnApplyWindowInsetsListener(binding.getRoot(), (v, insets) -> {
            Insets systemBarInsets = insets.getInsets(WindowInsetsCompat.Type.systemBars());

            // Apply padding to your root layout or specific views
            // For example, if your root layout in activity_login.xml is a ConstraintLayout:
            binding.getRoot().setPadding(
                    systemBarInsets.left,
                    systemBarInsets.top,    // Padding for the status bar
                    systemBarInsets.right,
                    systemBarInsets.bottom  // Padding for the navigation bar
            );

            // Or apply to specific important views that should not be obscured
            // binding.loginLinearLayout.setPadding(0, systemBarInsets.top, 0, 0); // Example for top padding
            // binding.someBottomView.setPadding(0, 0, 0, systemBarInsets.bottom); // Example for bottom padding

            return WindowInsetsCompat.CONSUMED; // Consume the insets
        });

        binding.signupLinearLayout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(LoginActivity.this, LoginOptionsActivity.class));
            }
        });


        binding.loginLinearLayout.setOnClickListener(v -> {

            if (validateInput()) {
                setProgressDialogVisibility(true);
                RestApiManager.login(requestParams, getApplicationContext(), new CommonInterfaces.LoginDelegate() {
                    @Override
                    public void loginSuccess(LoginData loginData) {
                        setProgressDialogVisibility(false);
                        if (isSignupUser) {
                            Intent i = new Intent(LoginActivity.this, SelectCategoryActivity.class);
                            i.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                            startActivity(i);
                        } else {
                            Intent i = new Intent(LoginActivity.this, DashBoardActivity.class);
                            i.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                            startActivity(i);
                        }
                    }

                    @Override
                    public void loginFailure(String error) {
                        setProgressDialogVisibility(false);
                    }
                });
            } else {
                Toast.makeText(getApplicationContext(), "Please fill all details !", Toast.LENGTH_LONG).show();
            }
        });

        binding.forgetPasswordTextView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(LoginActivity.this, ForgotPasswordActivity.class));
            }
        });

        binding.usernameEditText.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                if (binding.usernameEditText.length() <= 0) {
                    binding.usernameEditText.setTypeface(ResourcesCompat.getFont(LoginActivity.this, R.font.roboto_light), Typeface.ITALIC);
                } else {
                    binding.usernameEditText.setTypeface(ResourcesCompat.getFont(LoginActivity.this, R.font.roboto), Typeface.NORMAL);
                }
            }

            @Override
            public void afterTextChanged(Editable s) {
            }
        });


        binding.passwordEditText.addTextChangedListener(new TextWatcher() {

            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                if (binding.passwordEditText.length() <= 0) {
                    binding.passwordEditText.setTypeface(ResourcesCompat.getFont(LoginActivity.this, R.font.roboto_light), Typeface.ITALIC);
                } else {
                    binding.passwordEditText.setTypeface(ResourcesCompat.getFont(LoginActivity.this, R.font.roboto), Typeface.NORMAL);
                }
            }

            @Override
            public void afterTextChanged(Editable s) {
            }
        });

        binding.passwordHideShowImageView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (isPasswordShow) {
                    binding.passwordHideShowImageView.setImageResource(R.drawable.ic_visibility_24px);
                    isPasswordShow = false;
                    binding.passwordEditText.setTransformationMethod(new PasswordTransformationMethod());
                    binding.passwordEditText.setSelection(binding.passwordEditText.getText().length());
                } else {
                    binding.passwordHideShowImageView.setImageResource(R.drawable.passwordshow);
                    isPasswordShow = true;
                    binding.passwordEditText.setTransformationMethod(null);
                    binding.passwordEditText.setSelection(binding.passwordEditText.getText().length());
                }
            }
        });

        binding.skipView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(LoginActivity.this, DashBoardActivity.class));
            }
        });

        // MediaController mediaController = new MediaController(this);
        //mediaController.setAnchorView(binding.mainVideoView);
 /*       binding.mainVideoView.setMediaController(null);
        binding.mainVideoView.setVideoURI(Uri.parse("android.resource://" + getPackageName() + "/" +
                R.raw.jumpgirl));
        binding.mainVideoView.start();*/

      /*  DisplayMetrics metrics = new DisplayMetrics();
        getWindowManager().getDefaultDisplay().getMetrics(metrics);
        android.widget.RelativeLayout.LayoutParams params = (android.widget.RelativeLayout.LayoutParams) binding.mainVideoView.getLayoutParams();
        params.width = metrics.widthPixels;
        params.height = metrics.heightPixels;
        params.leftMargin = 0;
        binding.mainVideoView.setLayoutParams(params);*/

        // http://commondatastorage.googleapis.com/gtv-videos-bucket/sample/TearsOfSteel.mp4

        playVideo();
    }

    private boolean validateInput() {
        boolean result = true;

        if (TextUtils.isEmpty(binding.usernameEditText.getText().toString()) ||
                TextUtils.isEmpty(binding.passwordEditText.getText().toString())) {
            result = false;
        } else {
            requestParams.clear();
            requestParams.put("mobile_no", binding.usernameEditText.getText().toString());
            requestParams.put("password", binding.passwordEditText.getText().toString());
        }


        return result;
    }

    /*private void playVideo() {
// https://gist.github.com/jsturgis/3b19447b304616f18657
        HttpProxyCacheServer proxy = MainApplication.getProxy(this);
        String proxyUrl = proxy.getProxyUrl("http://commondatastorage.googleapis.com/gtv-videos-bucket/sample/Sintel.mp4");

        LoadControl loadControl = new DefaultLoadControl.Builder()
                .setAllocator(new DefaultAllocator(true, 16))
                .setBufferDurationsMs(1 * 1024, 1 * 1024, 500, 1024)
                .setTargetBufferBytes(-1)
                .setPrioritizeTimeOverSizeThresholds(true)
                .createDefaultLoadControl();

        DefaultTrackSelector trackSelector = new DefaultTrackSelector();
        final SimpleExoPlayer player = ExoPlayerFactory.newSimpleInstance(this, trackSelector, loadControl);


        DataSource.Factory dataSourceFactory = new DefaultDataSourceFactory(this,
                Util.getUserAgent(this, getResources().getString(R.string.app_name)));


        MediaSource videoSource = new ExtractorMediaSource.Factory(dataSourceFactory)
                .createMediaSource(Uri.parse(proxyUrl));

        // Log.d(Variables.tag, item.video_url);
        Log.e("UrlMain", proxyUrl);


        player.prepare(videoSource);

        player.setPlayWhenReady(true);
        player.setRepeatMode(Player.REPEAT_MODE_ALL);

        binding.playerview.setPlayer(player);

        player.getAudioComponent().setVolume(0f);
        privious_player = player;
    }

    SimpleExoPlayer privious_player;

    @Override
    public void onLowMemory() {
        super.onLowMemory();
        Functions.deleteCache(this);
    }

    @Override
    public void onResume() {
        super.onResume();
        if (privious_player != null) {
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
    }*/
    @OptIn(markerClass = UnstableApi.class)
    private void playVideo() {
//        HttpProxyCacheServer proxy = MainApplication.getProxy(this); // Your existing proxy logic
//        String proxyUrl = proxy.getProxyUrl("http://commondatastorage.googleapis.com/gtv-videos-bucket/sample/Sintel.mp4");
        String proxyUrl = "http://commondatastorage.googleapis.com/gtv-videos-bucket/sample/Sintel.mp4";
        // 1. Create a DefaultLoadControl
        DefaultLoadControl loadControl = new DefaultLoadControl.Builder()
                .setAllocator(new DefaultAllocator(true, 16 * 1024)) // 16K is a common default
                .setBufferDurationsMs(
                        DefaultLoadControl.DEFAULT_MIN_BUFFER_MS,
                        DefaultLoadControl.DEFAULT_MAX_BUFFER_MS,
                        DefaultLoadControl.DEFAULT_BUFFER_FOR_PLAYBACK_MS,
                        DefaultLoadControl.DEFAULT_BUFFER_FOR_PLAYBACK_AFTER_REBUFFER_MS
                )
                .setTargetBufferBytes(DefaultLoadControl.DEFAULT_TARGET_BUFFER_BYTES)
                .setPrioritizeTimeOverSizeThresholds(DefaultLoadControl.DEFAULT_PRIORITIZE_TIME_OVER_SIZE_THRESHOLDS)
                .build();

        // 2. Create a DefaultTrackSelector
        DefaultTrackSelector trackSelector = new DefaultTrackSelector(this);

        // 3. Create an ExoPlayer instance
        // Note: SimpleExoPlayer is now just ExoPlayer in androidx.media3
        ExoPlayer player = new ExoPlayer.Builder(this)
                .setTrackSelector(trackSelector)
                .setLoadControl(loadControl)
                .build();

        // 4. Create a MediaItem
        MediaItem mediaItem = MediaItem.fromUri(Uri.parse(proxyUrl));

        // 5. Create a MediaSource Factory
        // Using DefaultDataSource.Factory for simplicity.
        // For caching with androidx.media3, you'd typically use CacheDataSource.Factory
        DataSource.Factory dataSourceFactory = new DefaultDataSource.Factory(this);

        // If you want to integrate ExoPlayer's own caching mechanism (recommended over HttpProxyCacheServer
        // when using androidx.media3 for better integration):
        /*
        File cacheDir = new File(getCacheDir(), "media");
        DatabaseProvider databaseProvider = new StandaloneDatabaseProvider(this);
        SimpleCache simpleCache = new SimpleCache(cacheDir, new LeastRecentlyUsedCacheEvictor(100 * 1024 * 1024), databaseProvider); // 100MB cache
        DataSource.Factory upstreamDataSourceFactory = new DefaultDataSource.Factory(this);
        dataSourceFactory = new CacheDataSource.Factory()
                .setCache(simpleCache)
                .setUpstreamDataSourceFactory(upstreamDataSourceFactory)
                .setFlags(CacheDataSource.FLAG_IGNORE_CACHE_ON_ERROR);
        */


        // 6. Create a MediaSource
        MediaSource mediaSource = new ProgressiveMediaSource.Factory(dataSourceFactory)
                .createMediaSource(mediaItem);

        Log.d("UrlMain", "Playing URL: " + proxyUrl); // Changed to Log.d and added a message

        // 7. Set the MediaSource to the player
        player.setMediaSource(mediaSource); // Use setMediaSource for androidx.media3

        // 8. Prepare the player
        player.prepare();

        // 9. Start playback
        player.setPlayWhenReady(true);
        player.setRepeatMode(Player.REPEAT_MODE_ALL);

        // 10. Set the player to the PlayerView
        binding.playerview.setPlayer(player); // Use setPlayer for PlayerView

        // 11. Set volume (optional)
        player.setVolume(0f); // Use setVolume method

        if (privious_player != null) {
            privious_player.release(); // Release the previous player
        }
        privious_player = player; // Store the new player
    }

    // Ensure your privious_player is of type ExoPlayer (from androidx.media3.exoplayer.ExoPlayer)
    // if you update its declaration. If you kept SimpleExoPlayer from the old package,
    // you will have a type mismatch.
    // SimpleExoPlayer privious_player; // Old type
    ExoPlayer privious_player; // New type for androidx.media3

    // ... (onResume, onPause, onStop, onDestroy methods - ensure they use 'privious_player' correctly)

    @Override
    protected void onResume() {
        super.onResume();
        if (privious_player != null) {
            privious_player.setPlayWhenReady(true);
        }
    }

    @Override
    protected void onPause() {
        super.onPause();
        if (privious_player != null) {
            privious_player.setPlayWhenReady(false);
        }
    }

    @Override
    protected void onStop() {
        super.onStop();
        if (privious_player != null) {
            privious_player.setPlayWhenReady(false);
        }
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (privious_player != null) {
            privious_player.release();
            privious_player = null; // Help garbage collection
        }
        // Also consider releasing your HttpProxyCacheServer if it's no longer needed application-wide
        // MainApplication.getProxy(this).shutdown(); // Example, implement shutdown in MainApplication if needed
    }
}