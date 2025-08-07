package com.app.tiqtoq.activity;


import android.content.Intent;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;

import androidx.databinding.DataBindingUtil;

import com.app.tiqtoq.R;
import com.app.tiqtoq.baseactivity.BaseActivity;
import com.app.tiqtoq.databinding.ActivityWelcomeBinding;
import com.mancj.slideup.SlideUp;
import com.mancj.slideup.SlideUpBuilder;

public class WelcomeActivity extends BaseActivity {

    ActivityWelcomeBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        //  setContentView(R.layout.activity_welcome);
        hideStatusBar();

        binding = DataBindingUtil.setContentView(this, R.layout.activity_welcome);
        new SlideUpBuilder(binding.baseContainer).withStartState(SlideUp.State.HIDDEN).withStartGravity(Gravity.BOTTOM).build();
        binding.gotoLinearLayout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i = new Intent(WelcomeActivity.this, DashBoardActivity.class);
                i.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                startActivity(i);
            }
        });
        Shader shader = new LinearGradient(0, 0, 0, binding.userName.getLineHeight(),
                Color.parseColor("#FF6659CA"), Color.parseColor("#FF42C5B0"), Shader.TileMode.REPEAT);
        binding.userName.getPaint().setShader(shader);

    }
}