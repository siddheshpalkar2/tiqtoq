package com.app.tiqtoq.activity;

import android.content.Intent;
import android.graphics.Typeface;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.method.PasswordTransformationMethod;
import android.view.View;
import android.widget.Toast;

import androidx.core.content.res.ResourcesCompat;
import androidx.databinding.DataBindingUtil;

import com.app.tiqtoq.R;
import com.app.tiqtoq.baseactivity.BaseActivity;
import com.app.tiqtoq.databinding.ActivityCreateNewPasswordBinding;
import com.app.tiqtoq.model.BaseApiData;
import com.app.tiqtoq.network.CommonInterfaces;
import com.app.tiqtoq.network.RestApiManager;

import java.util.HashMap;
import java.util.Map;

public class CreateNewPasswordActivity extends BaseActivity {

    public static final String USER_ID = "user_id";
    ActivityCreateNewPasswordBinding binding;
    Map<String, String> requestParam = new HashMap<>();
    boolean isPasswordShow = false, isPasswordShowRetype = false;
    long userId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // setContentView(R.layout.activity_create_new_password);
        userId = getIntent().getLongExtra(USER_ID, -1);
        hideStatusBar();

        binding = DataBindingUtil.setContentView(this, R.layout.activity_create_new_password);

        binding.updatePasswordLinearLayout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (validateInput()) {
                    setProgressDialogVisibility(true);
                    RestApiManager.resetPassword(requestParam, new CommonInterfaces.ResetPasswordDelegate() {
                        @Override
                        public void resetPasswordSuccess(BaseApiData baseApiData) {
                            setProgressDialogVisibility(false);
                            startActivity(new Intent(CreateNewPasswordActivity.this, GotoLoginActivity.class));
                        }

                        @Override
                        public void resetPasswordFailure(String error) {
                            setProgressDialogVisibility(false);
                        }
                    });
                } else {
                    Toast.makeText(getApplicationContext(), "Please make sure both passwords are same !", Toast.LENGTH_SHORT).show();
                }
            }
        });

        binding.backImageView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });


        binding.passwordEditText.addTextChangedListener(new TextWatcher() {

            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                if (binding.passwordEditText.length() <= 0) {
                    // no text, hint is visible

                    binding.passwordEditText.setTypeface(ResourcesCompat.getFont(CreateNewPasswordActivity.this, R.font.roboto_light), Typeface.ITALIC);
                    // binding.usernameEditText.setTypeface(binding.usernameEditText.getTypeface(), Typeface.ITALIC);
                } else {
                    binding.passwordEditText.setTypeface(ResourcesCompat.getFont(CreateNewPasswordActivity.this, R.font.roboto), Typeface.NORMAL);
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


//        binding.retypePasswordEditText.addTextChangedListener(new TextWatcher() {
//
//            @Override
//            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
//            }
//
//            @Override
//            public void onTextChanged(CharSequence s, int start, int before, int count) {
//                if (binding.retypePasswordEditText.length() <= 0) {
//                    // no text, hint is visible
//
//                    binding.retypePasswordEditText.setTypeface(ResourcesCompat.getFont(CreateNewPasswordActivity.this, R.font.roboto_light), Typeface.ITALIC);
//                    // binding.usernameEditText.setTypeface(binding.usernameEditText.getTypeface(), Typeface.ITALIC);
//                } else {
//                    binding.retypePasswordEditText.setTypeface(ResourcesCompat.getFont(CreateNewPasswordActivity.this, R.font.roboto), Typeface.NORMAL);
//                }
//            }
//
//            @Override
//            public void afterTextChanged(Editable s) {
//            }
//        });


        binding.passwordHideShowReTypeImageView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (isPasswordShowRetype) {
                    binding.passwordHideShowReTypeImageView.setImageResource(R.drawable.ic_visibility_24px);
                    isPasswordShowRetype = false;
                    binding.retypePasswordEditText.setTransformationMethod(new PasswordTransformationMethod());
                    binding.retypePasswordEditText.setSelection(binding.retypePasswordEditText.getText().length());
                } else {
                    binding.passwordHideShowReTypeImageView.setImageResource(R.drawable.passwordshow);
                    isPasswordShowRetype = true;
                    binding.retypePasswordEditText.setTransformationMethod(null);
                    binding.retypePasswordEditText.setSelection(binding.retypePasswordEditText.getText().length());
                }
            }
        });
    }

    boolean validateInput() {
        boolean result = false;
        if (!TextUtils.isEmpty(binding.passwordEditText.getText().toString()) &&
                !TextUtils.isEmpty(binding.retypePasswordEditText.getText().toString()) &&
                binding.passwordEditText.getText().toString().equalsIgnoreCase(binding.passwordEditText.getText().toString())) {
            result = true;
            requestParam.clear();
            requestParam.put("id", String.valueOf(userId));
            requestParam.put("password", binding.passwordEditText.getText().toString());
        }
        return result;
    }
}