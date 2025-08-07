package com.app.tiqtoq.fragment;

import android.app.ProgressDialog;

import androidx.fragment.app.Fragment;

public class BaseFragment extends Fragment {
    ProgressDialog mProgressDialog;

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
        ProgressDialog dialog = new ProgressDialog(getActivity());
        dialog.setProgressStyle(ProgressDialog.STYLE_SPINNER);
        dialog.setTitle("Loading");
        dialog.setMessage("Loading. Please wait...");
        dialog.setIndeterminate(true);
        dialog.setCanceledOnTouchOutside(false);
        return dialog;
    }

}

