package com.app.tiqtoq;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;

import com.app.tiqtoq.activity.DashBoardActivity;
import com.app.tiqtoq.activity.LoginActivity;
import com.app.tiqtoq.baseactivity.BaseActivity;
import com.app.tiqtoq.util.SharedPref;

public class SplashNewActivity extends BaseActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        hideStatusBar();
        setContentView(R.layout.activity_main);
        otherScreenSend();
    }


    private void otherScreenSend() {
        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {

                if (!TextUtils.isEmpty(SharedPref.getPrefsHelper().getAuth())) {
                    Intent i = new Intent(SplashNewActivity.this, DashBoardActivity.class);
                    i.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                    startActivity(i);
                    finish();
                } else {
                    startActivity(new Intent(SplashNewActivity.this, LoginActivity.class).putExtra("isComesFromSplash", true));
                    finish();
                }
            }
        }, 1000);

    }

}