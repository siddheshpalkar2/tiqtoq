package com.app.tiqtoq.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.app.tiqtoq.R;


public class ProfileLikeAdapter extends RecyclerView.Adapter<ProfileLikeAdapter.ViewHolder> {

    private LayoutInflater mInflater;

    public ProfileLikeAdapter(Context context, String[] data) {
        this.mInflater = LayoutInflater.from(context);
    }

    @NonNull
    @Override
    public ProfileLikeAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = mInflater.inflate(R.layout.like_recyclerview_item, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ProfileLikeAdapter.ViewHolder holder, int position) {
        if (null != holder.imageView) {
            if (position == 0 || position == 9) {
                holder.imageView.setImageResource(R.drawable.sample_img_1);
            }
        }
    }

    @Override
    public int getItemCount() {
        return 10;
    }

    public class ViewHolder extends RecyclerView.ViewHolder implements View.OnClickListener {

        ImageView imageView;

        ViewHolder(View itemView) {
            super(itemView);
            imageView = itemView.findViewById(R.id.like_image);
        }

        @Override
        public void onClick(View view) {

        }
    }

}
