package com.app.tiqtoq.baseactivity;


import android.app.Dialog;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.location.LocationManager;
import android.os.Build;
import android.os.Bundle;
import android.provider.Settings;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.RecyclerView;

import com.app.tiqtoq.R;
import com.app.tiqtoq.bean.UserBean;
import com.app.tiqtoq.util.SharedPref;
import com.nostra13.universalimageloader.core.ImageLoader;

import java.util.Locale;


public class BaseActivity extends AppCompatActivity implements View.OnClickListener {


    protected ImageView menuLeftDrawer, logoImageView;
    public ImageView backImageView, notificationImageView;
    protected Toolbar toolBar;
    protected TextView toolbarTitleTextView, cartCountTextView, drawerFirmTitleTextView;
    protected RelativeLayout cartRelativeLayout;
    private ProgressDialog dialog;
    private LinearLayout drawerMainLinearLayout;
    public ImageLoader imageLoader;
    private ProgressDialog mProgressDialog;

    public RecyclerView drawerRecyclerView;
    //  public DrawerAdapter drawerAdapter;
    public UserBean userBean;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        imageLoader = ImageLoader.getInstance();
        if (SharedPref.getPrefsHelper().getPref("user") != null) {
            //  userBean = JSonParser.stringJSonToUserLoggedInfo();
        }
    }

    public void hideStatusBar() {
        if (Build.VERSION.SDK_INT < 16) {
            getWindow().setFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN, WindowManager.LayoutParams.FLAG_FULLSCREEN);
        } else {
            getWindow().setFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN, WindowManager.LayoutParams.FLAG_FULLSCREEN);
        }
    }

    protected void setToolBar(String title, boolean isMenuShow, boolean showBackArrow) {
        toolBar = (Toolbar) findViewById(R.id.toolbar);
        setSupportActionBar(toolBar);

        menuLeftDrawer = (ImageView) toolBar.findViewById(R.id.menuLeftDrawer);
        backImageView = (ImageView) toolBar.findViewById(R.id.backImageView);
        notificationImageView = (ImageView) toolBar.findViewById(R.id.notificationImageView);
        toolbarTitleTextView = (TextView) toolBar.findViewById(R.id.toolbarTitleTextView);
        cartCountTextView = (TextView) toolBar.findViewById(R.id.cartCountTextView);
        logoImageView = findViewById(R.id.logoImageView);


        menuLeftDrawer.setOnClickListener(this);
        backImageView.setOnClickListener(this);
        cartCountTextView.setOnClickListener(this);
        notificationImageView.setOnClickListener(this);
        notificationImageView.setVisibility(View.VISIBLE);

        getSupportActionBar().setDisplayShowTitleEnabled(false);
        getSupportActionBar().setDisplayShowHomeEnabled(false);
        getSupportActionBar().setDisplayHomeAsUpEnabled(false);

    }


    protected void setCustomToolBar(String title, boolean isMenuShow, boolean showBackArrow) {

        toolBar = (Toolbar) findViewById(R.id.toolbar);
        setSupportActionBar(toolBar);
        cartRelativeLayout = (RelativeLayout) toolBar.findViewById(R.id.cartRelativeLayout);
        menuLeftDrawer = (ImageView) toolBar.findViewById(R.id.menuLeftDrawer);
        backImageView = (ImageView) toolBar.findViewById(R.id.backImageView);
        toolbarTitleTextView = (TextView) toolBar.findViewById(R.id.toolbarTitleTextView);
        cartCountTextView = (TextView) toolBar.findViewById(R.id.cartCountTextView);
        menuLeftDrawer.setOnClickListener(this);
        backImageView.setOnClickListener(this);
        cartCountTextView.setOnClickListener(this);

        getSupportActionBar().setDisplayShowTitleEnabled(false);
        getSupportActionBar().setDisplayShowHomeEnabled(false);
        getSupportActionBar().setDisplayHomeAsUpEnabled(false);

        // toolbarTitleTextView.setText(title);
        menuLeftDrawer.setVisibility(isMenuShow ? View.VISIBLE : View.GONE);
        backImageView.setVisibility(showBackArrow ? View.VISIBLE : View.GONE);

    }



 /*   private Res res;

    @Override
    public Resources getResources() {
        if (res == null) {
            res = new Res(super.getResources());
        }
        return res;
    }*/

    @Override
    protected void onResume() {
        super.onResume();
        //  enableGPS();

/*
        if (SharedPref.getPrefsHelper().getPref("user") != null) {
            userBean = JSonParser.stringJSonToUserLoggedInfo();
        }
*/

    }

    public void enableGPS() {
        LocationManager lm = (LocationManager) getSystemService(LOCATION_SERVICE);
        if (!lm.isProviderEnabled(LocationManager.GPS_PROVIDER) ||
                !lm.isProviderEnabled(LocationManager.NETWORK_PROVIDER)) {
            // Build the alert dialog
            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            builder.setTitle("Location Services Not Enable");
            builder.setMessage("Please Enable Location Services and GPS");
            builder.setPositiveButton("OK", new DialogInterface.OnClickListener() {
                public void onClick(DialogInterface dialogInterface, int i) {
                    // Show location settings when the user acknowledges the alert dialog
                    Intent intent = new Intent(Settings.ACTION_LOCATION_SOURCE_SETTINGS);
                    startActivity(intent);
                }
            });
            Dialog alertDialog = builder.create();
            alertDialog.setCancelable(false);
            alertDialog.setCanceledOnTouchOutside(false);
            alertDialog.show();
        }
    }


    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
    }


    protected void toolbarBackArrow() {
        toolBar = (Toolbar) findViewById(R.id.toolbar);
        setSupportActionBar(toolBar);
        backImageView = (ImageView) toolBar.findViewById(R.id.backImageView);
        backImageView.setOnClickListener(this);
        getSupportActionBar().setDisplayShowTitleEnabled(false);
        getSupportActionBar().setDisplayShowHomeEnabled(false);
        getSupportActionBar().setDisplayHomeAsUpEnabled(false);
    }


    protected void showDialog(Context context) {
        dialog = new ProgressDialog(context);
        dialog.setTitle("Please wait...");
        dialog.show();
    }

    protected void dismissDialog() {
        if (dialog != null) {
            dialog.dismiss();
        }
    }


    public void setLocale(String lang) {
        Locale myLocale = new Locale(lang);
        Resources res = getResources();
        DisplayMetrics dm = res.getDisplayMetrics();
        Configuration conf = res.getConfiguration();
        conf.locale = myLocale;
        res.updateConfiguration(conf, dm);

    /*    Intent refresh = new Intent(this, DashBoardActivity.class);
          startActivity(refresh);*/

        finish();
    }

    @Override
    public void onClick(View v) {

    }

    public void setProgressDialogVisibility(boolean visibility) {
        if (null == mProgressDialog) {
            mProgressDialog = getProgressDialog();
        }
        if (null != mProgressDialog) {
            if (visibility) {
                mProgressDialog.show();
            } else {
                mProgressDialog.dismiss();
                mProgressDialog = null;
            }
        }
    }

    ProgressDialog getProgressDialog() {
        ProgressDialog dialog = new ProgressDialog(BaseActivity.this);
        dialog.setProgressStyle(ProgressDialog.STYLE_SPINNER);
        dialog.setTitle("Loading");
        dialog.setMessage("Loading. Please wait...");
        dialog.setIndeterminate(true);
        dialog.setCanceledOnTouchOutside(false);
        return dialog;
    }

}