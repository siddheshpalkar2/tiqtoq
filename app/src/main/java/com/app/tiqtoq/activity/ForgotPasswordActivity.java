package com.app.tiqtoq.activity;

import android.content.Intent;
import android.graphics.Typeface;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import android.widget.Toast;

import androidx.core.content.res.ResourcesCompat;
import androidx.databinding.DataBindingUtil;

import com.app.tiqtoq.R;
import com.app.tiqtoq.baseactivity.BaseActivity;
import com.app.tiqtoq.databinding.ActivityForgotPasswordBinding;
import com.app.tiqtoq.model.ForgetPasswordData;
import com.app.tiqtoq.network.CommonInterfaces;
import com.app.tiqtoq.network.RestApiManager;

import java.util.HashMap;
import java.util.Map;

import static com.app.tiqtoq.activity.OtpActivity.USER_ID;
import static com.app.tiqtoq.activity.OtpActivity.USER_MOBILE;

public class ForgotPasswordActivity extends BaseActivity {

    ActivityForgotPasswordBinding binding;
    Map<String, String> requestParams = new HashMap<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // setContentView(R.layout.activity_forgot_password);
        hideStatusBar();
        binding = DataBindingUtil.setContentView(this, R.layout.activity_forgot_password);
        binding.mobileEditText.requestFocus();
        binding.resetPasswordLinearLayout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (validateInput()) {
                    setProgressDialogVisibility(true);
                    RestApiManager.forgetPassword(requestParams, new CommonInterfaces.forgetPasswordDelegate() {
                        @Override
                        public void forgetPassSuccess(ForgetPasswordData forgetPasswordData) {
                            setProgressDialogVisibility(false);
                            if (null != forgetPasswordData && forgetPasswordData.user != null) {
                                Intent intent = new Intent(ForgotPasswordActivity.this, OtpActivity.class);
                                intent.putExtra(USER_ID, forgetPasswordData.user.id);
                                intent.putExtra(USER_MOBILE, forgetPasswordData.user.mobileNo);
                                startActivity(intent);
                            }
                        }

                        @Override
                        public void forgetPassFailure(String error) {
                            setProgressDialogVisibility(false);
                        }
                    });

                } else {
                    Toast.makeText(getApplicationContext(), "Please fill all details !", Toast.LENGTH_LONG).show();
                }

            }
        });

        binding.backImageView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });

        binding.mobileEditText.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {

            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {

            }

            @Override
            public void afterTextChanged(Editable s) {
                String num = binding.mobileEditText.getText().toString().trim();
                if (num.equalsIgnoreCase("")) {
                    binding.resetPasswordLinearLayout.setBackgroundResource(R.drawable.buttongray);
                    binding.resetPasswordLabelTextView.setTextColor(getResources().getColor(R.color.black));
                } else {
                    binding.resetPasswordLinearLayout.setBackgroundResource(R.drawable.buttoncolor);
                    binding.resetPasswordLabelTextView.setTextColor(getResources().getColor(R.color.white));
                }


                if (binding.mobileEditText.length() <= 0) {
                    // no text, hint is visible

                    binding.mobileEditText.setTypeface(ResourcesCompat.getFont(ForgotPasswordActivity.this, R.font.roboto), Typeface.NORMAL);
                    //  binding.mobileEditText.setTextSize(12);
                    // binding.usernameEditText.setTypeface(binding.usernameEditText.getTypeface(), Typeface.ITALIC);
                } else {
                    binding.mobileEditText.setTypeface(ResourcesCompat.getFont(ForgotPasswordActivity.this, R.font.roboto), Typeface.NORMAL);
                    //  binding.mobileEditText.setTextSize(14);
                }
            }
        });
    }

    private boolean validateInput() {
        boolean result = true;
        if (TextUtils.isEmpty(binding.mobileEditText.getText().toString())) {
            result = false;
        } else {
            requestParams.clear();
            requestParams.put("mobile_no", binding.mobileEditText.getText().toString());
        }
        return result;
    }
}