package com.app.tiqtoq.activity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import androidx.databinding.DataBindingUtil;

import com.app.tiqtoq.R;
import com.app.tiqtoq.baseactivity.BaseActivity;
import com.app.tiqtoq.databinding.ActivityGotoLoginBinding;

public class GotoLoginActivity extends BaseActivity {

    ActivityGotoLoginBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // setContentView(R.layout.activity_goto_login);

        hideStatusBar();

        binding = DataBindingUtil.setContentView(this, R.layout.activity_goto_login);

        binding.gotoLoginLinearLayout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(GotoLoginActivity.this, LoginActivity.class));
            }
        });


    }
}