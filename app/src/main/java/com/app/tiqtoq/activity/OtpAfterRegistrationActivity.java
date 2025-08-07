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
import com.app.tiqtoq.databinding.ActivityOtpAfterRegistrationBinding;
import com.app.tiqtoq.model.BaseApiData;
import com.app.tiqtoq.model.OtpData;
import com.app.tiqtoq.network.CommonInterfaces;
import com.app.tiqtoq.network.RestApiManager;
import com.app.tiqtoq.util.UserInstance;

import java.util.HashMap;
import java.util.Map;

import static com.app.tiqtoq.activity.LoginActivity.SiGNUP_USER;

public class OtpAfterRegistrationActivity extends BaseActivity {

    ActivityOtpAfterRegistrationBinding binding;
    Map<String, Object> requestParams = new HashMap<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        //  setContentView(R.layout.activity_otp_after_registration);

        hideStatusBar();
        binding = DataBindingUtil.setContentView(this, R.layout.activity_otp_after_registration);


        binding.signupTextView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (null != UserInstance.getInstance().getUser()) {
                    setProgressDialogVisibility(true);
                    Map<String, String> requestParam = new HashMap<>();
                    requestParam.put("id", String.valueOf(UserInstance.getInstance().getUser().id));
                    requestParam.put("mobile_no", UserInstance.getInstance().getUser().mobileNo);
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
            }
        });

        binding.verifyLinearLayout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                if (validateInput()) {
                    setProgressDialogVisibility(true);
                    RestApiManager.verifyOtp(requestParams, getApplicationContext(), new CommonInterfaces.otpDelegate() {

                        @Override
                        public void otpSuccess(OtpData otpData) {
                            setProgressDialogVisibility(false);
                            Intent i = new Intent(OtpAfterRegistrationActivity.this, LoginActivity.class);
                            i.putExtra(SiGNUP_USER, true);
                            startActivity(i);
                            finish();
                        }

                        @Override
                        public void otpFailure(String error) {
                            setProgressDialogVisibility(false);
                        }
                    });
                } else {
                    Toast.makeText(getApplicationContext(), "Please enter otp !", Toast.LENGTH_LONG).show();
                }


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
            return false;
        } else {
            String otp = binding.oneEditText.getText().toString() + binding.twoEditText.getText().toString()
                    + binding.threeEditText.getText().toString() + binding.fourEditText.getText().toString();
            requestParams.clear();
            Intent mIntent = getIntent();
            long id = mIntent.getLongExtra("id", 0);
            requestParams.put("id", id);
            requestParams.put("otp", otp);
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