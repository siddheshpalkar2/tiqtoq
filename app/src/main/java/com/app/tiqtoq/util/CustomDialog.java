package com.app.tiqtoq.util;

import android.app.Dialog;
import android.app.ProgressDialog;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import org.json.JSONException;
import org.json.JSONObject;


/**
 * Created by Admin on 26-05-2017.
 */

public class CustomDialog extends Dialog implements View.OnClickListener {

    String forWhich;
    AppCompatActivity context;
    String someData;

    private ImageView cancelTextImageView;

    private TextView titleTextView, verifyOtpTextView;
    private ImageView closeImageView;
    private EditText oldPasswordEditText, otpEditText, newPassEditText, confirmPassEditText;
    private EditText emailEditText;
    private EditText mobileEditText;
    private TextView submitTextView, changeTextView;

    protected ProgressDialog progressDialog;

    private EditText passwordForgetdEditText, confirmPassForgetPassEditText;
    TextView generateOtpTextView, checkOtpTextView, timeTextView, resendOtpTextView;
    LinearLayout otpSectionLinearLayout, passwordSectionLinearLayout;

    @Override
    public void onClick(View v) {

    }


    public interface Listner {
        void onClickListner();
    }

    public CustomDialog(@NonNull AppCompatActivity context, String forWhich, String someData) {
        super(context);
        this.forWhich = forWhich;
        this.context = context;
        this.someData = someData;
    }


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
        // this.setCancelable(true);

        if (forWhich.equalsIgnoreCase("forServices")) {
            //  this.setContentView(R.layout.services_dialogxml);
            //  this.requestWindowFeature(Window.FEATURE_NO_TITLE);
            getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
      /*      DisplayMetrics metrics = context.getResources().getDisplayMetrics();
            int width = metrics.widthPixels;
            int height = metrics.heightPixels;
            getWindow().setLayout((5 * width) / 6, (4 * height) / 5);
            getWindow().setSoftInputMode(WindowManager.LayoutParams.SOFT_INPUT_STATE_ALWAYS_HIDDEN);
*/
        }

    }


    int time = 90;
    CountDownTimer countDownTimer;


    public String checkDigit(int number) {
        return number <= 9 ? "0" + number : String.valueOf(number);
    }


    private String getMakeParameter() {
        JSONObject jsonObject = new JSONObject();

        String newPas = passwordForgetdEditText.getText().toString().trim();
        String confirmPas = confirmPassForgetPassEditText.getText().toString().trim();

        try {
            jsonObject.put("user_id", someData);
            jsonObject.put("password", confirmPas);


            //   jsonObject.put("device_id", SharedPref.getPrefsHelper().getPref(Constants.DEVICEID).toString());
            //   jsonObject.put("device_token", SharedPref.getPrefsHelper().getPref(Constants.DEVICETOKEN));
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return jsonObject.toString();
    }


    protected void showDialog(Context context, String msg) {
        progressDialog = new ProgressDialog(context);
        progressDialog.setMessage(msg);
        progressDialog.show();
    }

    protected void dismissDialog() {
        if (progressDialog != null) {
            progressDialog.dismiss();
        }
    }


}
