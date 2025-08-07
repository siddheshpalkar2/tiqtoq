package com.app.tiqtoq.activity;

import android.app.DatePickerDialog;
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
import android.widget.DatePicker;
import android.widget.TextView;
import android.widget.Toast;

import androidx.core.content.res.ResourcesCompat;
import androidx.databinding.DataBindingUtil;

import com.app.tiqtoq.R;
import com.app.tiqtoq.baseactivity.BaseActivity;
import com.app.tiqtoq.databinding.ActivityRegistrationBinding;
import com.app.tiqtoq.network.CommonInterfaces;
import com.app.tiqtoq.network.RestApiManager;
import com.app.tiqtoq.util.Functions;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

public class RegistrationActivity extends BaseActivity {

    ActivityRegistrationBinding binding;
    Calendar myCalendar;
    boolean isPasswordShow = false;
    Map<String, String> requestParams = new HashMap<>();
    String selectedGender = "";


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        //  setContentView(R.layout.activity_registration);
        hideStatusBar();

        binding = DataBindingUtil.setContentView(this, R.layout.activity_registration);
        myCalendar = Calendar.getInstance();
        binding.login.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent i = new Intent(RegistrationActivity.this, LoginActivity.class);
                i.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                startActivity(i);
            }
        });
        binding.skipLayout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent i = new Intent(RegistrationActivity.this, DashBoardActivity.class);
                i.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                startActivity(i);
            }
        });
        binding.registrationLinearLayout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (validateInput()) {
                    setProgressDialogVisibility(true);
                    RestApiManager.registration(requestParams, getApplicationContext(), new CommonInterfaces.RegistrationDelegate() {
                        @Override
                        public void regisSuccess(String msg, long user_id) {
                            setProgressDialogVisibility(false);
                            startActivity(new Intent(RegistrationActivity.this, OtpAfterRegistrationActivity.class).putExtra("id", user_id));
                        }

                        @Override
                        public void regisFailure(String failedResp) {
                            setProgressDialogVisibility(false);
                            Toast.makeText(getApplicationContext(), failedResp, Toast.LENGTH_LONG).show();
                        }
                    });

                } else {
                    Toast.makeText(getApplicationContext(), "Please fill all details !", Toast.LENGTH_LONG).show();
                }


            }
        });


        binding.loginLinearLayout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(RegistrationActivity.this, LoginActivity.class));
            }
        });


        binding.maleTextView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                binding.maleTextView.setBackgroundResource(R.drawable.gendercolor);
                binding.maleTextView.setTextColor(getResources().getColor(R.color.white));

                binding.registrationLinearLayout.setBackgroundResource(R.drawable.buttoncolor);
                binding.createAccountTextView.setTextColor(getResources().getColor(R.color.white));
                binding.feMaleTextView.setBackgroundResource(R.drawable.gendergray);
                binding.feMaleTextView.setTextColor(getResources().getColor(R.color.black));
                binding.otherTextView.setBackgroundResource(R.drawable.gendergray);
                binding.otherTextView.setTextColor(getResources().getColor(R.color.black));
                selectedGender = "M";
            }
        });

        binding.feMaleTextView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                binding.feMaleTextView.setBackgroundResource(R.drawable.gendercolor);
                binding.feMaleTextView.setTextColor(getResources().getColor(R.color.white));
                binding.registrationLinearLayout.setBackgroundResource(R.drawable.buttoncolor);
                binding.createAccountTextView.setTextColor(getResources().getColor(R.color.white));
                binding.maleTextView.setBackgroundResource(R.drawable.gendergray);
                binding.maleTextView.setTextColor(getResources().getColor(R.color.black));
                binding.otherTextView.setBackgroundResource(R.drawable.gendergray);
                binding.otherTextView.setTextColor(getResources().getColor(R.color.black));
                selectedGender = "F";
            }
        });

        binding.otherTextView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                binding.otherTextView.setBackgroundResource(R.drawable.gendercolor);
                binding.otherTextView.setTextColor(getResources().getColor(R.color.white));
                binding.registrationLinearLayout.setBackgroundResource(R.drawable.buttoncolor);
                binding.createAccountTextView.setTextColor(getResources().getColor(R.color.white));

                binding.maleTextView.setBackgroundResource(R.drawable.gendergray);
                binding.maleTextView.setTextColor(getResources().getColor(R.color.black));
                binding.feMaleTextView.setBackgroundResource(R.drawable.gendergray);
                binding.feMaleTextView.setTextColor(getResources().getColor(R.color.black));
                selectedGender = "O";
            }
        });

        binding.dobTextView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                setDateDatePicker(binding.dobTextView);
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


        binding.usernameEditText.addTextChangedListener(new TextWatcher() {

            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                if (binding.usernameEditText.length() <= 0) {
                    // no text, hint is visible

                    binding.usernameEditText.setTypeface(ResourcesCompat.getFont(RegistrationActivity.this, R.font.roboto_light), Typeface.ITALIC);
                } else {
                    binding.usernameEditText.setTypeface(ResourcesCompat.getFont(RegistrationActivity.this, R.font.roboto), Typeface.NORMAL);
                }
            }

            @Override
            public void afterTextChanged(Editable s) {
            }
        });


        binding.mobileEditText.addTextChangedListener(new TextWatcher() {

            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                if (binding.mobileEditText.length() <= 0) {
                    // no text, hint is visible

                    binding.mobileEditText.setTypeface(ResourcesCompat.getFont(RegistrationActivity.this, R.font.roboto_light), Typeface.ITALIC);
                    //  binding.mobileEditText.setTextSize(12);
                    // binding.usernameEditText.setTypeface(binding.usernameEditText.getTypeface(), Typeface.ITALIC);
                } else {
                    binding.mobileEditText.setTypeface(ResourcesCompat.getFont(RegistrationActivity.this, R.font.roboto), Typeface.NORMAL);
                    //  binding.mobileEditText.setTextSize(14);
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
                    // no text, hint is visible

                    binding.passwordEditText.setTypeface(ResourcesCompat.getFont(RegistrationActivity.this, R.font.roboto_light), Typeface.ITALIC);
                    // binding.passwordEditText.setTextSize(12);
                    // binding.usernameEditText.setTypeface(binding.usernameEditText.getTypeface(), Typeface.ITALIC);
                } else {
                    binding.passwordEditText.setTypeface(ResourcesCompat.getFont(RegistrationActivity.this, R.font.roboto), Typeface.NORMAL);
                    //  binding.passwordEditText.setTextSize(14);
                }
            }

            @Override
            public void afterTextChanged(Editable s) {
            }
        });

    }


    private boolean validateInput() {
        boolean result = true;
        if (TextUtils.isEmpty(binding.usernameEditText.getText().toString()) ||
                TextUtils.isEmpty(binding.mobileEditText.getText().toString()) ||
                TextUtils.isEmpty(binding.passwordEditText.getText().toString()) ||
                TextUtils.isEmpty(binding.dobTextView.getText().toString()) ||
                TextUtils.isEmpty(selectedGender)) {
            result = false;
        } else {
            requestParams.clear();
            requestParams.put("tiqtoq_id", binding.usernameEditText.getText().toString());
            requestParams.put("mobile_no", binding.mobileEditText.getText().toString());
            requestParams.put("password", binding.passwordEditText.getText().toString());
            requestParams.put("date_of_birth", binding.dobTextView.getText().toString().replace("/", "-"));
            requestParams.put("gender", selectedGender);
        }
        return result;
    }


    protected void setDateDatePicker(TextView dateDatePicker) {
        Calendar myCalendar = Calendar.getInstance();
        DatePickerDialog datePickerDialog = new DatePickerDialog(this, new DatePickerDialog.OnDateSetListener() {
            @Override
            public void onDateSet(DatePicker view, int year, int month, int dayOfMonth) {

                myCalendar.set(Calendar.YEAR, year);
                myCalendar.set(Calendar.MONTH, month);
                myCalendar.set(Calendar.DAY_OF_MONTH, dayOfMonth);
                String myFormat = "dd/MM/yyyy";
                SimpleDateFormat sdf = new SimpleDateFormat(myFormat, Locale.US);

                dateDatePicker.setText(sdf.format(myCalendar.getTime()));
                //dateDatePicker.setTextSize(14);
                dateDatePicker.setTypeface(ResourcesCompat.getFont(RegistrationActivity.this, R.font.roboto), Typeface.NORMAL);
            }
        }, myCalendar
                .get(Calendar.YEAR), myCalendar.get(Calendar.MONTH),
                myCalendar.get(Calendar.DAY_OF_MONTH));

        datePickerDialog.getDatePicker().setMinDate(System.currentTimeMillis() - 1000);
        datePickerDialog.show();
        // playVideo();
    }


    /*private void playVideo() {
// how to mute audio in exoplaye rian android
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

        // binding.registPlayerView.setPlayer(player);

        player.getAudioComponent().setVolume(0f);
        privious_player = player;
    }

    SimpleExoPlayer privious_player;*/

    @Override
    public void onLowMemory() {
        super.onLowMemory();
        Functions.deleteCache(this);
    }

   /* @Override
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

}