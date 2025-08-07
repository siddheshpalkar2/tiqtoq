package com.app.tiqtoq.adapter;

import android.app.ProgressDialog;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentTransaction;
import androidx.recyclerview.widget.RecyclerView;

import com.app.tiqtoq.R;
import com.app.tiqtoq.fragment.ProfileVideoFragment;
import com.app.tiqtoq.model.ProfileMediaData;
import com.app.tiqtoq.model.User;
import com.app.tiqtoq.network.CommonInterfaces;
import com.app.tiqtoq.network.RestApiManager;
import com.avatarfirst.avatargenlib.AvatarConstants;
import com.avatarfirst.avatargenlib.AvatarGenerator;
import com.bumptech.glide.Glide;
import com.bumptech.glide.request.RequestOptions;

import java.util.ArrayList;

public class FollowingAdapter extends RecyclerView.Adapter<FollowingAdapter.ViewHolder> {

    FragmentActivity activity;
    private ProgressDialog mProgressDialog;
    ArrayList<User> userData;

    public FollowingAdapter(FragmentActivity activity, ArrayList<User> userData) {
        this.activity = activity;
        this.userData = userData;

    }

    public void setData(ArrayList<User> data) {
        this.userData = data;
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        private TextView titleTextView;
        private ImageView imgFollowing;

        public ViewHolder(View view) {
            super(view);
            this.titleTextView = view.findViewById(R.id.titleTextView);
            this.imgFollowing = view.findViewById(R.id.imgFollowing);
        }
    }

    @Override
    public int getItemCount() {
        return userData != null ? userData.size() : 0;
    }

    @Override
    public FollowingAdapter.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View itemView = LayoutInflater.from(parent.getContext()).inflate(R.layout.row_following, parent, false);

        return new FollowingAdapter.ViewHolder(itemView);
    }

    @Override
    public void onBindViewHolder(final FollowingAdapter.ViewHolder holder, final int position) {
        if (userData.size() > position) {
            if (!TextUtils.isEmpty(userData.get(position).userPicture)) {
                RequestOptions options = new RequestOptions()
                        .centerCrop()
                        .placeholder(AvatarGenerator.Companion.avatarImage(activity, 200, AvatarConstants.Companion.getCIRCLE(), userData.get(position).tiqtoqId))
                        .error(AvatarGenerator.Companion.avatarImage(activity, 200, AvatarConstants.Companion.getCIRCLE(), userData.get(position).tiqtoqId));
                Glide.with(activity).load(userData.get(position).userPicture).apply(options).into(holder.imgFollowing);
            } else {
                holder.imgFollowing.setImageDrawable(AvatarGenerator.Companion.avatarImage(activity, 200, AvatarConstants.Companion.getCIRCLE(), userData.get(position).tiqtoqId));
            }

            holder.imgFollowing.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    setProgressDialogVisibility(true);
                    RestApiManager.getProfileInfoVideo(userData.get(position).id, new CommonInterfaces.ProfileInfoVideoDelegate() {
                        @Override
                        public void ProfileInfoVideoSuccess(ProfileMediaData profileMediaData) {
                            setProgressDialogVisibility(false);
                            if (null != profileMediaData && null != profileMediaData.data) {
                                FragmentTransaction ft = activity.getSupportFragmentManager().beginTransaction();
                                ft.add(R.id.container, new ProfileVideoFragment(profileMediaData.data, false, 0, new ProfileVideoFragment.DataCallback() {
                                    @Override
                                    public void setLoaderVisibility(boolean visibility) {

                                    }
                                }), ProfileVideoFragment.class.getName());
                                ft.addToBackStack(ProfileVideoFragment.class.getName());
                                ft.commit();
                            }
                        }

                        @Override
                        public void ProfileInfoVideoFailure(String error) {
                            setProgressDialogVisibility(false);
                        }
                    });

                }
            });
        }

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
        ProgressDialog dialog = new ProgressDialog(activity);
        dialog.setProgressStyle(ProgressDialog.STYLE_SPINNER);
        dialog.setTitle("Loading");
        dialog.setMessage("Loading. Please wait...");
        dialog.setIndeterminate(true);
        dialog.setCanceledOnTouchOutside(false);
        return dialog;
    }


}


