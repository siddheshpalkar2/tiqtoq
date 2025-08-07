package com.app.tiqtoq.util;

import android.app.Activity;
import android.net.Uri;
import android.os.AsyncTask;
import android.util.Log;
import android.view.Gravity;
import android.widget.Toast;

import androidx.core.content.FileProvider;

import com.app.tiqtoq.interfaces.InterfaceDownloadFilePath;

import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;


public class VideoDownload extends AsyncTask<String, String, String> {

    public static final String LOG_TAG = "Android Downloader";
    private boolean isFileAlreadyExist = false;
    boolean anyError = false;

    //initialize our progress dialog/bar
    private DownloadProgressDialog mProgressDialog;
    public static final int DIALOG_DOWNLOAD_PROGRESS = 0;
    File processFile;

    //initialize root directory
    //  File rootDir = Environment.getExternalStorageDirectory();

    //defining file name and url
    public String fileName = "";
    public String fileURL = "";
    String filepath = "";
    Activity activity;
    InterfaceDownloadFilePath interfaceDownloadFilePath;
    VideoPathCallBack videoPathCallBack;

    public interface VideoPathCallBack {
        void onDownloadComplete(Uri uriFile);
    }

    public VideoDownload(Activity activity, DownloadProgressDialog dialog, String url) {
        this.fileURL = url;
        this.fileName = url.substring(url.lastIndexOf('/') + 1);
        mProgressDialog = dialog;
        this.activity = activity;
    }

    public VideoDownload(Activity activity, DownloadProgressDialog dialog, String url, VideoPathCallBack videoPathCallBack) {
        this.fileURL = url;
        this.fileName = url.substring(url.lastIndexOf('/') + 1);
        mProgressDialog = dialog;
        this.activity = activity;
        this.videoPathCallBack = videoPathCallBack;
    }

    public VideoDownload(Activity activity, DownloadProgressDialog dialog, String url, InterfaceDownloadFilePath interfaceDownloadFilePath) {
        this.fileURL = url;
        this.fileName = url.substring(url.lastIndexOf('/') + 1);
        mProgressDialog = dialog;
        this.activity = activity;
        this.interfaceDownloadFilePath = interfaceDownloadFilePath;
    }

    @Override
    protected void onPreExecute() {
        super.onPreExecute();
        this.isFileAlreadyExist = false;
        anyError = false;
        mProgressDialog.setProgress(DIALOG_DOWNLOAD_PROGRESS);
        mProgressDialog.show();
        //showDialog(DIALOG_DOWNLOAD_PROGRESS);
    }


    @Override
    protected String doInBackground(String... aurl) {

        try {
            //connecting to url
            URL u = new URL(fileURL);
            HttpURLConnection c = (HttpURLConnection) u.openConnection();
            c.setRequestMethod("GET");
            c.setDoOutput(true);
            c.connect();

            //lenghtOfFile is used for calculating download progress
            int lenghtOfFile = c.getContentLength();
            File directory = new File(Variables.app_folder);
            if (!directory.exists()) {
                if (!directory.mkdir()) {
                    directory.mkdirs();
                }
                // If you require it to make the entire directory path including parents,
                // use directory.mkdirs(); here instead.
            }
            File file;
            if (null != interfaceDownloadFilePath) {
                String strfileName = "";
                if (!fileURL.contains(".mp3")) {
                    strfileName = Variables.SelectedAudio_AAC;
                } else {
                    strfileName = Variables.SelectedAudio_MP3;
                }
                file = new File(Variables.app_folder, strfileName);
            } else {
                file = new File(Variables.app_folder, fileName);
            }
            //this is where the file will be seen after the download
            processFile = file;
            filepath = file.getAbsolutePath();
            if (file.exists()) {
                isFileAlreadyExist = true;
                return null;
            }

            FileOutputStream f = new FileOutputStream(file);
            //file input is from the url
            InputStream in = c.getInputStream();

            //here’s the download code
            byte[] buffer = new byte[1024];
            int len1 = 0;
            long total = 0;

            while ((len1 = in.read(buffer)) > 0) {
                total += len1; //total = total + len1
                publishProgress("" + (int) ((total * 100) / lenghtOfFile));
                f.write(buffer, 0, len1);
            }
            f.close();

        } catch (Exception e) {
            anyError = true;
            Log.d(LOG_TAG, e.getMessage());
        }

        return null;
    }

    protected void onProgressUpdate(String... progress) {
        Log.d(LOG_TAG, progress[0]);
        mProgressDialog.setProgress(Integer.parseInt(progress[0]));
    }

    @Override
    protected void onPostExecute(String unused) {
        mProgressDialog.dismiss();
        if (anyError) {
            Toast toast = Toast.makeText(activity, "Unable to download", Toast.LENGTH_LONG);
            toast.setGravity(Gravity.TOP | Gravity.CENTER_HORIZONTAL, 0, 250);
            toast.show();
            return;
        }
        if (isFileAlreadyExist) {
            Toast toast = Toast.makeText(activity, "Your video is already download", Toast.LENGTH_LONG);
            toast.setGravity(Gravity.TOP | Gravity.CENTER_HORIZONTAL, 0, 250);
            toast.show();
        } else {
            Toast toast = Toast.makeText(activity, "Your download is save in gallery", Toast.LENGTH_LONG);
            toast.setGravity(Gravity.TOP | Gravity.CENTER_HORIZONTAL, 0, 250);
            toast.show();
        }
        if (null != interfaceDownloadFilePath) {
            interfaceDownloadFilePath.downloadedFilePath(filepath);
        }
        if (null != videoPathCallBack && processFile != null) {
            Uri videoUri = FileProvider.getUriForFile(activity, activity.getApplicationContext().getPackageName() + ".provider", processFile);
            videoPathCallBack.onDownloadComplete(videoUri);
        }

    }
}
