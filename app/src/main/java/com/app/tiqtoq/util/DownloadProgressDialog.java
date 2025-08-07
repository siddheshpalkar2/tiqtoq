package com.app.tiqtoq.util;

import android.app.Activity;
import android.app.Dialog;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.TextView;

import com.app.tiqtoq.R;


public class DownloadProgressDialog extends Dialog {

    ProgressBar progressBar;
    TextView textView, downloadTextView;
    Button button;

    public DownloadProgressDialog(Activity a) {
        super(a);
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        requestWindowFeature(Window.FEATURE_NO_TITLE);
        setContentView(R.layout.custom_download_dialog);
        getWindow().setBackgroundDrawableResource(android.R.color.transparent);
        setCancelable(false);
        button = findViewById(R.id.cancel_btn);
        progressBar = findViewById(R.id.progress_bar);
        textView = findViewById(R.id.download_progress_text);
        downloadTextView = findViewById(R.id.download_text);
        if (null != button) {
            button.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    dismiss();
                }
            });
        }
    }

    public void setProgress(int dialogDownloadProgress) {

        if (null != progressBar) {
            progressBar.setProgress(dialogDownloadProgress);
        }

        if (null != textView) {
            textView.setText(String.valueOf(dialogDownloadProgress) + "%");
        }

        if (dialogDownloadProgress >= 100) {
            setCancelable(true);
            if (null != downloadTextView) {
                downloadTextView.setText("Completed");
            }
            if (null != button) {
                button.setVisibility(View.INVISIBLE);
            }
        } else {
            setCancelable(false);
            if (null != downloadTextView) {
                downloadTextView.setText("Downloading...");
            }
            if (null != button) {
                button.setVisibility(View.VISIBLE);
            }
        }

    }
}

