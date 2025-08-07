package com.app.tiqtoq.adapter;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.app.tiqtoq.R;
import com.app.tiqtoq.fragment.SoundFragment;
import com.app.tiqtoq.model.ProfileVideoData;
import com.bumptech.glide.Glide;
import com.bumptech.glide.request.RequestOptions;

import java.util.ArrayList;


public class SoundAdapter extends RecyclerView.Adapter<SoundAdapter.ViewHolder> {

    private LayoutInflater mInflater;
    ArrayList<ProfileVideoData> soundData;
    Context context;
    SoundFragment.SoundClickCallBack soundClickCallBack;

    public SoundAdapter(Context context, SoundFragment.SoundClickCallBack soundClickCallBack, ArrayList<ProfileVideoData> soundData) {
        this.mInflater = LayoutInflater.from(context);
        this.soundData = soundData;
        this.context = context;
        this.soundClickCallBack = soundClickCallBack;
    }

    @NonNull
    @Override
    public SoundAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = mInflater.inflate(R.layout.sound_recyclerview_item, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull SoundAdapter.ViewHolder holder, int position) {

        if (null != soundData && soundData.size() > position) {
            ProfileVideoData data = soundData.get(position);
            if (null != data) {
                if (!TextUtils.isEmpty(data.media)) {
                    RequestOptions options = new RequestOptions()
                            .centerCrop()
                            .placeholder(R.drawable.exo_controls_play)
                            .error(R.drawable.exo_controls_play);
                    Glide.with(context).load(data.media).apply(options).into(holder.soundImg);
                }

                holder.likeCount.setText(String.valueOf(data.countLikes));

                holder.soundImg.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {

                        if (null != soundClickCallBack) {
                            soundClickCallBack.onSoundSelect(data, position);
                        }
                    }
                });
            }
        }

    }

    @Override
    public int getItemCount() {
        return (null != soundData) ? soundData.size() : 0;
    }

    public class ViewHolder extends RecyclerView.ViewHolder implements View.OnClickListener {
        ImageView soundImg;
        TextView likeCount;

        ViewHolder(View itemView) {
            super(itemView);

            soundImg = itemView.findViewById(R.id.sound_img);
            likeCount = itemView.findViewById(R.id.like_count);

        }

        @Override
        public void onClick(View view) {

        }
    }

}
