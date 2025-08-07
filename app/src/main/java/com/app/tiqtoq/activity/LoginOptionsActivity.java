package com.app.tiqtoq.activity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import androidx.databinding.DataBindingUtil;

import com.app.tiqtoq.R;
import com.app.tiqtoq.baseactivity.BaseActivity;
import com.app.tiqtoq.databinding.ActivityLoginOptionsBinding;

public class LoginOptionsActivity extends BaseActivity {

    ActivityLoginOptionsBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // setContentView(R.layout.activity_login_options);

        binding = DataBindingUtil.setContentView(this, R.layout.activity_login_options);
        hideStatusBar();
        binding.login.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                finish();
            }
        });
        binding.skipLayout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent i = new Intent(LoginOptionsActivity.this, DashBoardActivity.class);
                i.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                startActivity(i);
            }
        });
        binding.registrationLinearLayout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(LoginOptionsActivity.this, RegistrationActivity.class));
            }
        });


        binding.googleLinearLayout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                //  startActivity(new Intent(LoginOptionsActivity.this, RegistrationActivity.class));
                Toast.makeText(LoginOptionsActivity.this, "Coming Soon..", Toast.LENGTH_SHORT).show();
            }
        });


    }
}