package com.app.tiqtoq.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.RecyclerView;

import com.app.tiqtoq.R;
import com.app.tiqtoq.fragment.ProfileVideoFragment;
import com.app.tiqtoq.model.ProfileVideoData;
import com.bumptech.glide.Glide;
import com.bumptech.glide.request.RequestOptions;

import java.util.ArrayList;


public class ProfileVideoAdapter extends RecyclerView.Adapter<ProfileVideoAdapter.ViewHolder> {

    private LayoutInflater mInflater;
    ArrayList<ProfileVideoData> profileVideoData;
    FragmentActivity activity;

    public ProfileVideoAdapter(FragmentActivity activity, ArrayList<ProfileVideoData> data) {
        this.mInflater = LayoutInflater.from(activity);
        this.profileVideoData = data;
        this.activity = activity;
    }

    @NonNull
    @Override
    public ProfileVideoAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        View view = mInflater.inflate(R.layout.video_recyclerview_item, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ProfileVideoAdapter.ViewHolder holder, int position) {

        if (null != profileVideoData && profileVideoData.size() > position) {
            ProfileVideoData data = profileVideoData.get(position);

            holder.likeCount.setText(String.valueOf(data.countLikes));
            RequestOptions options = new RequestOptions()
                    .centerCrop()
                    .placeholder(R.drawable.exo_controls_play)
                    .error(R.drawable.exo_controls_play);
            Glide.with(activity).load(data.media).apply(options).into(holder.videoImage);

            holder.layoutContainer.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    final FragmentManager fragmentManager = activity.getSupportFragmentManager();
                    fragmentManager.beginTransaction()
                            .add(R.id.container, new ProfileVideoFragment(profileVideoData, true, position, new ProfileVideoFragment.DataCallback() {
                                @Override
                                public void setLoaderVisibility(boolean visibility) {

                                }
                            }), ProfileVideoFragment.class.toString())
                            .addToBackStack(ProfileVideoFragment.class.toString())
                            .commit();
                }
            });

        }

    }

    @Override
    public int getItemCount() {
        return (profileVideoData != null) ? profileVideoData.size() : 0;
    }

    public void setData(ArrayList<ProfileVideoData> data) {
        this.profileVideoData = data;
    }

    public class ViewHolder extends RecyclerView.ViewHolder implements View.OnClickListener {
        ImageView videoImage;
        TextView likeCount;
        ViewGroup layoutContainer;

        ViewHolder(View itemView) {
            super(itemView);
            videoImage = itemView.findViewById(R.id.video_img);
            likeCount = itemView.findViewById(R.id.like_count);
            layoutContainer = itemView.findViewById(R.id.layout_container);
        }

        @Override
        public void onClick(View view) {

        }
    }

}
