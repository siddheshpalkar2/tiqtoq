package com.app.tiqtoq.activity;

import android.Manifest;
import android.content.pm.PackageManager;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.core.app.ActivityCompat;
import androidx.databinding.DataBindingUtil;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;

import com.app.tiqtoq.R;
import com.app.tiqtoq.baseactivity.BaseActivity;
import com.app.tiqtoq.databinding.ActivityDashBoardBinding;
import com.app.tiqtoq.fragment.HomeFragment;
import com.app.tiqtoq.fragment.LoginBottomSheet;
import com.app.tiqtoq.fragment.profilefragment.MyProfileFragment;
import com.app.tiqtoq.util.Functions;
import com.app.tiqtoq.util.SharedPref;
import com.mancj.slideup.SlideUp;
import com.mancj.slideup.SlideUpBuilder;

import static com.app.tiqtoq.activity.DashBoardActivity.MenuConstant.HOME_MENU;


public class DashBoardActivity extends BaseActivity {

    class MenuConstant {
        public static final String HOME_MENU = "home_menu";
        public static final String PROFILE_MENU = "profile_menu";
    }

    private String selectedMenu = HOME_MENU;
    public static final String SHOW_WELCOME_SCREEN = "show_welcome_screen";
    ActivityDashBoardBinding activityDashBoardBinding;
    private static final int REQUEST_CAMERA_PERMISSION = 201;
    private static final int PERMISSION_CODE = 1000;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        hideStatusBar();
        activityDashBoardBinding = DataBindingUtil.setContentView(this, R.layout.activity_dash_board);
        boolean showWelcomeScreen = false;
        if (getIntent().getExtras() != null) {
            showWelcomeScreen = getIntent().getBooleanExtra(SHOW_WELCOME_SCREEN, false);
        }
        if (showWelcomeScreen) {
            ViewGroup viewGroup = findViewById(R.id.base_container);
            viewGroup.setVisibility(View.VISIBLE);
            TextView userName = findViewById(R.id.user_name);
            if (null != userName) {
                String title = SharedPref.getPrefsHelper().getIdName();
                if (title.length() > 0) {
                    title = title.substring(0, 1).toUpperCase() + title.substring(1);
                }
                userName.setText(title);
                Shader textShader = new LinearGradient(0, 0, userName.getWidth(), userName.getTextSize(),
                        new int[]{
                                Color.parseColor("#6659CA"),
                                Color.parseColor("#6659CA"),
                                Color.parseColor("#6659CA"),
                                Color.parseColor("#42C5B0"),
                        }, null, Shader.TileMode.CLAMP);
                userName.getPaint().setShader(textShader);
            }
            SlideUp slideUp = new SlideUpBuilder(viewGroup)
                    .withListeners(new SlideUp.Listener.Events() {
                        @Override
                        public void onSlide(float percent) {

                        }

                        @Override
                        public void onVisibilityChanged(int visibility) {
                            if (visibility == View.GONE) {
                                Fragment f = getSupportFragmentManager().findFragmentById(R.id.container);
                                if (f instanceof HomeFragment) {
                                    ((HomeFragment) f).playVideo();
                                }
                            }
                        }
                    })
                    .withStartGravity(Gravity.TOP)
                    .withLoggingEnabled(true)
                    .withGesturesEnabled(true)
                    .withTouchableAreaDp(400)
                    .withStartState(SlideUp.State.SHOWED)
                    .build();
            //slideUp.show();
        }

        activityDashBoardBinding.layoutProfile.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (TextUtils.isEmpty(SharedPref.getPrefsHelper().getAuth())) {
                    LoginBottomSheet loginBottomSheet = new LoginBottomSheet();
                    loginBottomSheet.show(getSupportFragmentManager(), loginBottomSheet.getTag());
                } else {
                    activityDashBoardBinding.homeMenu.setCompoundDrawablesWithIntrinsicBounds(0, R.drawable.ic_home_unselect, 0, 0);
                    activityDashBoardBinding.profileMenu.setCompoundDrawablesWithIntrinsicBounds(0, R.drawable.ic_profile_selected, 0, 0);
                    addFragment(new MyProfileFragment(SharedPref.getPrefsHelper().getUserId(), true), MyProfileFragment.class.getName());
                }
            }
        });


        boolean finalShowWelcomeScreen = showWelcomeScreen;
        activityDashBoardBinding.layoutHome.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                activityDashBoardBinding.homeMenu.setCompoundDrawablesWithIntrinsicBounds(0, R.drawable.ic_home_24px, 0, 0);
                activityDashBoardBinding.profileMenu.setCompoundDrawablesWithIntrinsicBounds(0, R.drawable.ic_user_24px, 0, 0);

                setFragment(new HomeFragment(finalShowWelcomeScreen, new HomeFragment.DataCallback() {
                    @Override
                    public void setLoaderVisibility(boolean visibility) {
                        setProgressDialogVisibility(visibility);
                    }
                }));
            }
        });
        setFragment(new HomeFragment(showWelcomeScreen, new HomeFragment.DataCallback() {
            @Override
            public void setLoaderVisibility(boolean visibility) {
                setProgressDialogVisibility(visibility);
            }
        }));
        iniComponents();

    }

    void iniComponents() {
//        activityDashBoardBinding.focusLayout.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//
//            }
//        });
        activityDashBoardBinding.menuConainer.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (activityDashBoardBinding.gooeyMenu.getVisibility() == View.VISIBLE) {
                    activityDashBoardBinding.gooeyMenu.dismissMenu();
                    activityDashBoardBinding.gooeyMenu.setVisibility(View.GONE);
                } else {
                    activityDashBoardBinding.gooeyMenu.setVisibility(View.VISIBLE);
                    activityDashBoardBinding.gooeyMenu.showMenu();
                }
            }
        });
        activityDashBoardBinding.gooeyMenu.setMenuClick(id -> {
            switch (id) {
                case "1":
                    Toast.makeText(getApplicationContext(), "shoot pic", Toast.LENGTH_SHORT).show();
                    break;

                case "2":
                    if (ActivityCompat.checkSelfPermission(DashBoardActivity.this, Manifest.permission.CAMERA) == PackageManager.PERMISSION_GRANTED
                            && ActivityCompat.checkSelfPermission(DashBoardActivity.this, Manifest.permission.WRITE_EXTERNAL_STORAGE) == PackageManager.PERMISSION_GRANTED
                            && ActivityCompat.checkSelfPermission(DashBoardActivity.this, Manifest.permission.RECORD_AUDIO) == PackageManager.PERMISSION_GRANTED) {
                        Toast.makeText(getApplicationContext(), "browse camera", Toast.LENGTH_SHORT).show();
                    } else {
                        boolean requestCamera = ActivityCompat.checkSelfPermission(DashBoardActivity.this, Manifest.permission.CAMERA) != PackageManager.PERMISSION_GRANTED;
                        boolean requestMic = ActivityCompat.checkSelfPermission(DashBoardActivity.this, Manifest.permission.RECORD_AUDIO) != PackageManager.PERMISSION_GRANTED;
                        boolean requestStorage = ActivityCompat.checkSelfPermission(DashBoardActivity.this, Manifest.permission.WRITE_EXTERNAL_STORAGE) != PackageManager.PERMISSION_GRANTED;
                        int permissionSize = (requestCamera ? 1 : 0) + (requestMic ? 1 : 0) + (requestStorage ? 1 : 0);
                        String[] permission = new String[permissionSize];
                        int currentPermissionIndex = 0;
                        if (requestCamera) {
                            permission[currentPermissionIndex] = Manifest.permission.CAMERA;
                            currentPermissionIndex++;
                        }
                        if (requestMic) {
                            permission[currentPermissionIndex] = Manifest.permission.RECORD_AUDIO;
                            currentPermissionIndex++;
                        }

                        if (requestStorage) {
                            permission[currentPermissionIndex] = Manifest.permission.WRITE_EXTERNAL_STORAGE;
                        }
                        ActivityCompat.requestPermissions(this, permission, PERMISSION_CODE);
                    }
                    //   Toast.makeText(getApplicationContext(), "shoot video", Toast.LENGTH_SHORT).show();
                    break;
                case "3":
                    Toast.makeText(getApplicationContext(), "browse image", Toast.LENGTH_SHORT).show();
                    break;
            }
        });
    }

    @Override
    public void onBackPressed() {
        if (getSupportFragmentManager().getBackStackEntryCount() > 0)
            getSupportFragmentManager().popBackStackImmediate();
        else super.onBackPressed();

    }

    private void setFragment(Fragment fragment) {

        FragmentManager fm = getSupportFragmentManager();
        for (int i = 0; i < fm.getBackStackEntryCount(); ++i) {
            fm.popBackStack();
        }
        final FragmentManager fragmentManager = getSupportFragmentManager();
        fragmentManager.beginTransaction()
                .replace(R.id.container, fragment)
                .commit();

    }

    private void addFragment(Fragment fragment, String name) {
        final FragmentManager fragmentManager = getSupportFragmentManager();
        if (null != fragmentManager) {
            for (int i = 0; i < fragmentManager.getBackStackEntryCount(); ++i) {
                fragmentManager.popBackStack();
            }
            fragmentManager.beginTransaction()
                    .add(R.id.container, fragment, name)
                    .addToBackStack(name)
                    .commit();
        }
    }


    @Override
    public void onLowMemory() {
        super.onLowMemory();
        Functions.deleteCache(this);
    }

    @Override
    protected void onResume() {
        super.onResume();
        getWindow().addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON);
    }

    @Override
    protected void onPause() {
        super.onPause();
        getWindow().clearFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON);
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        getWindow().clearFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON);
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (ActivityCompat.checkSelfPermission(DashBoardActivity.this, Manifest.permission.CAMERA) == PackageManager.PERMISSION_GRANTED
                && ActivityCompat.checkSelfPermission(DashBoardActivity.this, Manifest.permission.WRITE_EXTERNAL_STORAGE) == PackageManager.PERMISSION_GRANTED
                && ActivityCompat.checkSelfPermission(DashBoardActivity.this, Manifest.permission.RECORD_AUDIO) == PackageManager.PERMISSION_GRANTED) {

        }
    }
}