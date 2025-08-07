package com.app.tiqtoq.activity;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import android.widget.Toast;

import androidx.databinding.DataBindingUtil;

import com.app.tiqtoq.R;
import com.app.tiqtoq.baseactivity.BaseActivity;
import com.app.tiqtoq.databinding.ActivityOtpBinding;
import com.app.tiqtoq.model.BaseApiData;
import com.app.tiqtoq.model.ForgetOtpData;
import com.app.tiqtoq.network.CommonInterfaces;
import com.app.tiqtoq.network.RestApiManager;

import java.util.HashMap;
import java.util.Map;

public class OtpActivity extends BaseActivity {

    public static final String USER_ID = "user_id";
    public static final String USER_MOBILE = "user_mobile";

    ActivityOtpBinding binding;
    Map<String, String> requestParam = new HashMap<>();
    private String userMobile;
    private long userId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        //  setContentView(R.layout.activity_otp);
        hideStatusBar();
        userMobile = getIntent().getStringExtra(USER_MOBILE);
        userId = getIntent().getLongExtra(USER_ID, -1);
        binding = DataBindingUtil.setContentView(this, R.layout.activity_otp);
        binding.oneEditText.requestFocus();
        binding.verifyLinearLayout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (validateInput()) {
                    setProgressDialogVisibility(true);
                    RestApiManager.verifyForgetPasswordOtp(requestParam, new CommonInterfaces.forgetPasswordOtpDelegate() {
                        @Override
                        public void forgetPassSuccess(ForgetOtpData forgetOtpData) {
                            setProgressDialogVisibility(false);
                            Intent intent = new Intent(OtpActivity.this, CreateNewPasswordActivity.class);
                            intent.putExtra(USER_ID, userId);
                            startActivity(intent);
                            finish();
                        }

                        @Override
                        public void forgetPassFailure(String error) {
                            Toast.makeText(getApplicationContext(), error, Toast.LENGTH_LONG).show();
                            setProgressDialogVisibility(false);
                        }
                    });
                } else {
                    Toast.makeText(getApplicationContext(), "Please fill all details !", Toast.LENGTH_LONG).show();
                }

            }
        });

        binding.signupTextView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                setProgressDialogVisibility(true);
                Map<String, String> requestParam = new HashMap<>();
                requestParam.put("id", String.valueOf(userId));
                requestParam.put("mobile_no", userMobile);
                RestApiManager.resendOtp(requestParam, new CommonInterfaces.ResendOtpDelegate() {
                    @Override
                    public void ResendOtpSuccess(BaseApiData baseApiData) {
                        setProgressDialogVisibility(false);
                    }

                    @Override
                    public void ResendOtpFailure(String error) {
                        setProgressDialogVisibility(false);

                    }
                });
            }
        });


        binding.backImageView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });

        config();

    }

    private boolean validateInput() {
        boolean result = true;
        if (TextUtils.isEmpty(binding.oneEditText.getText().toString()) ||
                TextUtils.isEmpty(binding.twoEditText.getText().toString()) ||
                TextUtils.isEmpty(binding.threeEditText.getText().toString()) ||
                TextUtils.isEmpty(binding.fourEditText.getText().toString())) {
            result = false;
        } else {
            String otp = binding.oneEditText.getText().toString() + binding.twoEditText.getText().toString()
                    + binding.threeEditText.getText().toString() + binding.fourEditText.getText().toString();
            requestParam.clear();
            requestParam.put("otp", otp);
            requestParam.put("id", String.valueOf(userId));
        }
        return result;
    }

    private void config() {

        binding.oneEditText.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {

            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {

            }

            @Override
            public void afterTextChanged(Editable s) {
                String otp1 = binding.oneEditText.getText().toString().trim();
                if (!otp1.equalsIgnoreCase("")) {
                    binding.oneEditText.setBackgroundResource(R.drawable.line_spinnerpurple);
                    binding.oneTextInputLayout.setBackgroundResource(R.drawable.ed_roundedpurple);

                    binding.oneEditText.clearFocus();
                    binding.twoEditText.clearFocus();
                    binding.twoEditText.requestFocus();
                    binding.twoEditText.setCursorVisible(true);
                } else {
                    binding.oneEditText.setBackgroundResource(R.drawable.line_spinner);
                    binding.oneTextInputLayout.setBackgroundResource(R.drawable.ed_rounded);
                }
            }
        });

        binding.twoEditText.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {

            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {

            }

            @Override
            public void afterTextChanged(Editable s) {
                String otp1 = binding.twoEditText.getText().toString().trim();
                if (!otp1.equalsIgnoreCase("")) {
                    binding.twoEditText.setBackgroundResource(R.drawable.line_spinnerpurple);
                    binding.twoTextInputLayout.setBackgroundResource(R.drawable.ed_roundedpurple);
                    binding.oneEditText.clearFocus();
                    binding.twoEditText.clearFocus();
                    binding.threeEditText.requestFocus();
                    binding.threeEditText.setCursorVisible(true);
                } else {
                    binding.twoEditText.setBackgroundResource(R.drawable.line_spinner);
                    binding.twoTextInputLayout.setBackgroundResource(R.drawable.ed_rounded);
                }
            }
        });

        binding.threeEditText.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {

            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {

            }

            @Override
            public void afterTextChanged(Editable s) {
                String otp1 = binding.threeEditText.getText().toString().trim();
                if (!otp1.equalsIgnoreCase("")) {
                    binding.threeEditText.setBackgroundResource(R.drawable.line_spinnerpurple);
                    binding.threeTextInputLayout.setBackgroundResource(R.drawable.ed_roundedpurple);

                    binding.threeEditText.clearFocus();
                    binding.fourEditText.clearFocus();
                    binding.fourEditText.requestFocus();
                    binding.fourEditText.setCursorVisible(true);
                } else {
                    binding.threeEditText.setBackgroundResource(R.drawable.line_spinner);
                    binding.threeTextInputLayout.setBackgroundResource(R.drawable.ed_rounded);
                }
            }
        });

        binding.fourEditText.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {

            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {

            }

            @Override
            public void afterTextChanged(Editable s) {
                String otp1 = binding.fourEditText.getText().toString().trim();
                if (!otp1.equalsIgnoreCase("")) {
                    binding.fourEditText.setBackgroundResource(R.drawable.line_spinnerpurple);
                    binding.fourTextInputLayout.setBackgroundResource(R.drawable.ed_roundedpurple);

                    binding.fourEditText.clearFocus();
                    binding.fourEditText.clearFocus();
                    binding.fourEditText.requestFocus();
                    binding.fourEditText.setCursorVisible(true);

                    binding.verifyLinearLayout.setBackgroundResource(R.drawable.buttoncolor);
                    binding.otpLabelTextView.setTextColor(getResources().getColor(R.color.white));
                    binding.otpLabelTextView.setText("SUBMIT");
                } else {
                    binding.fourEditText.setBackgroundResource(R.drawable.line_spinner);
                    binding.fourTextInputLayout.setBackgroundResource(R.drawable.ed_rounded);
                }
            }
        });

    }
}