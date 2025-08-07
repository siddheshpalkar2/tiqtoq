package com.app.tiqtoq.util;

import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Handler;
import android.util.Log;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;

import com.app.tiqtoq.activity.DashBoardActivity;

import java.util.HashMap;
import java.util.List;
import java.util.Map;


public class RunTimePermissionChecker {
    AppCompatActivity appCompatActivity;
    public static final int REQUEST_ID_MULTIPLE_PERMISSIONS = 100;
    private String TAG = "tag";
    List<String> listPermissionsNeeded;

    public RunTimePermissionChecker(AppCompatActivity appCompatActivity, List<String> listPermissionsNeeded) {
        this.appCompatActivity = appCompatActivity;
        this.listPermissionsNeeded = listPermissionsNeeded;
    }

    public boolean checkAndRequestPermissions() {

        if (!listPermissionsNeeded.isEmpty()) {
            ActivityCompat.requestPermissions(appCompatActivity, listPermissionsNeeded.toArray(new String[listPermissionsNeeded.size()]), REQUEST_ID_MULTIPLE_PERMISSIONS);
            return false;
        }
        return true;
    }


    public void onRequestPermissionsResult(int requestCode, String permissions[], int[] grantResults) {

        switch (requestCode) {
            case REQUEST_ID_MULTIPLE_PERMISSIONS: {


                Map<String, Integer> perms = new HashMap<>();
                // Initialize the map with both permissions

                for (int i = 0; i < listPermissionsNeeded.size(); i++) {
                    perms.put(listPermissionsNeeded.get(i), PackageManager.PERMISSION_GRANTED);
                }

            /*    perms.put(android.Manifest.permission.WRITE_EXTERNAL_STORAGE, PackageManager.PERMISSION_GRANTED);
                perms.put(android.Manifest.permission.READ_EXTERNAL_STORAGE, PackageManager.PERMISSION_GRANTED);
*/

                // Fill with actual results from user
                if (grantResults.length > 0) {
                    for (int i = 0; i < permissions.length; i++) {
                        perms.put(permissions[i], grantResults[i]);
                    }

                    boolean isAllPermissionGranted = true;
                    for (int i = 0; i < listPermissionsNeeded.size(); i++) {
                        if (!(perms.get(listPermissionsNeeded.get(i)) == PackageManager.PERMISSION_GRANTED)) {
                            isAllPermissionGranted = false;
                            break;
                        }
                    }


                    // Check for both permissions
                    if (isAllPermissionGranted) {

                        Log.e(TAG, "permission granted");
                        // process the normal flow
                        otherScreenSend();

                        //else any one or both the permissions are not granted
                    } else {
                        Log.e(TAG, "Some permissions are not granted ask again ");
                        //permission is denied (this is the first time, when "never ask again" is not checked) so ask again explaining the usage of permission
                        // shouldShowRequestPermissionRationale will return true
                        //show the dialog or snackbar saying its necessary and try again otherwise proceed with setup.
                        if (ActivityCompat.shouldShowRequestPermissionRationale(appCompatActivity, android.Manifest.permission.WRITE_EXTERNAL_STORAGE)
                                || ActivityCompat.shouldShowRequestPermissionRationale(appCompatActivity, android.Manifest.permission.READ_EXTERNAL_STORAGE)) {

                            showDialogOK("Service Permissions are required for this app",
                                    new DialogInterface.OnClickListener() {
                                        @Override
                                        public void onClick(DialogInterface dialog, int which) {
                                            switch (which) {
                                                case DialogInterface.BUTTON_POSITIVE:
                                                    checkAndRequestPermissions();
                                                    break;
                                                case DialogInterface.BUTTON_NEGATIVE:
                                                    // proceed with logic by disabling the related features or quit the app.
                                                    appCompatActivity.finish();
                                                    break;
                                            }
                                        }
                                    });
                        }
                        //permission is denied (and never ask again is  checked)
                        //shouldShowRequestPermissionRationale will return false
                        else {
                            //  explain("You need to give some mandatory permissions to continue. Do you want to go to app settings?");
                            //proceed with logic by disabling the related features or quit the app.
                            otherScreenSend();
                        }
                    }
                }
            }
        }
    }


    private void otherScreenSend() {
        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {

                appCompatActivity.startActivity(new Intent(appCompatActivity, DashBoardActivity.class));
                appCompatActivity.finish();

            }
        }, 1000);
    }

    private void showDialogOK(String message, DialogInterface.OnClickListener okListener) {
        new AlertDialog.Builder(appCompatActivity)
                .setMessage(message)
                .setPositiveButton("OK", okListener)
                .setNegativeButton("Cancel", okListener)
                .create()
                .show();
    }


}
