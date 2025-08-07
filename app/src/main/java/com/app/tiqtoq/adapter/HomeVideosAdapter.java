package com.app.tiqtoq.adapter;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.app.tiqtoq.R;
import com.app.tiqtoq.model.VideoData;
import com.app.tiqtoq.util.Functions;
import com.app.tiqtoq.util.SharedPref;
import com.avatarfirst.avatargenlib.AvatarConstants;
import com.avatarfirst.avatargenlib.AvatarGenerator;
import com.bumptech.glide.Glide;
import com.bumptech.glide.request.RequestOptions;

import java.util.ArrayList;


public class HomeVideosAdapter extends RecyclerView.Adapter<HomeVideosAdapter.CustomViewHolder> {

    public Context context;
    private OnItemClickListener listener;
    private ArrayList<VideoData> dataList;

    public VideoData getItemAtPosition(int position) {
        if (null != dataList && dataList.size() > position) {
            return dataList.get(position);
        }
        return null;
    }


    // meker the onitemclick listener interface and this interface is impliment in Chatinbox activity
    // for to do action when user click on item
    public interface OnItemClickListener {
        void onItemClick(int positon, VideoData item, View view);

        void onSingleItemCheckFollow(int positon, VideoData item);
    }


    public HomeVideosAdapter(Context context, ArrayList<VideoData> dataList, HomeVideosAdapter.OnItemClickListener listener) {
        this.context = context;
        this.dataList = dataList;
        this.listener = listener;

    }

    @Override
    public HomeVideosAdapter.CustomViewHolder onCreateViewHolder(ViewGroup viewGroup, int viewtype) {
        View view = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_home_layout, null);
        view.setLayoutParams(new RecyclerView.LayoutParams(RecyclerView.LayoutParams.MATCH_PARENT, RecyclerView.LayoutParams.MATCH_PARENT));
        HomeVideosAdapter.CustomViewHolder viewHolder = new HomeVideosAdapter.CustomViewHolder(view);
        return viewHolder;
    }


    @Override
    public int getItemCount() {
        return (null != dataList) ? dataList.size() : 0;
    }


    @Override
    public void onBindViewHolder(final HomeVideosAdapter.CustomViewHolder holder, final int i) {
        final VideoData item = dataList.get(i);
        holder.setIsRecyclable(false);

        try {

            holder.bind(i, item, listener);


            holder.username.setSelected(true);
            holder.username.setHorizontallyScrolling(true);
            holder.username.setText(item.user.tiqToqId);

//            if ((item.sound == null || item.sound_name.equals("") || item.sound_name.equals("null"))) {
//                holder.sound_name.setText("original sound - " + item.first_name + " " + item.last_name);
//            } else {
//                holder.sound_name.setText(item.sound_name);
//            }
            holder.sound_name.setSelected(true);
            if (item.sound != null && !TextUtils.isEmpty(item.sound.title)) {
                holder.sound_name.setText(item.sound.title);
            }

            if (SharedPref.getPrefsHelper().getUserId() == item.user.id) {
                holder.followContainer.setVisibility(View.GONE);
            } else {
                holder.followContainer.setVisibility(View.VISIBLE);
                if (item.user.follow) {
                    holder.followText.setText("Following");
                } else {
                    holder.followText.setText("Follow");
                }

            }


            listener.onSingleItemCheckFollow(i, item);

            holder.desc_txt.setText(item.description);

//            if ((item.sound_name == null || item.sound_name.equals(""))
//                    || item.sound_name.equals("null")) {
//
//                item.sound_pic = item.profile_pic;
//
//            } else if (item.sound_pic.equals(""))
//                item.sound_pic = "Null";

        /*    Picasso.get().
                    load(item.sound_pic).centerCrop()
                    .placeholder(context.getResources().getDrawable(R.drawable.ic_music_24))
                    .resize(100, 100).into(holder.sound_image);*/

            if (item.like == 1) {
                holder.like_txt.setCompoundDrawablesWithIntrinsicBounds(0, R.drawable.ic_like_red, 0, 0);
            } else {
                holder.like_txt.setCompoundDrawablesWithIntrinsicBounds(0, R.drawable.ic_favorite_24px, 0, 0);
            }


//            if (item.allow_comments != null && item.allow_comments.equalsIgnoreCase("false"))
//                holder.comment_layout.setVisibility(View.GONE);
//            else
            holder.comment_layout.setVisibility(View.VISIBLE);

            holder.like_txt.setText(Functions.GetSuffix(String.valueOf(item.countLikes > 0 ? item.countLikes : 0)));

            holder.shareText.setText(Functions.GetSuffix(String.valueOf(item.countShares > 0 ? item.countShares : 0)));
            ;

            holder.comment_txt.setText(Functions.GetSuffix(String.valueOf(item.countComments > 0 ? item.countComments : 0)));
//
            if (!TextUtils.isEmpty(item.user.userPicture)) {
                RequestOptions options = new RequestOptions()
                        .centerCrop()
                        .placeholder(AvatarGenerator.Companion.avatarImage(context, 200, AvatarConstants.Companion.getCIRCLE(), item.user.tiqToqId))
                        .error(AvatarGenerator.Companion.avatarImage(context, 200, AvatarConstants.Companion.getCIRCLE(), item.user.tiqToqId));
                Glide.with(context).load(item.user.userPicture).apply(options).into(holder.videoUserPic);
            }


//            if (item.user != null && item.user.mobileVerified == 1) {
//                holder.varified_btn.setVisibility(View.VISIBLE);
//            } else {
//                holder.varified_btn.setVisibility(View.GONE);
//            }

        } catch (Exception e) {
            Log.e("Exception_video", e.getMessage());
        }
    }


    class CustomViewHolder extends RecyclerView.ViewHolder {

        TextView username, desc_txt, sound_name, followText, shareText;
        ImageView sound_image, varified_btn, videoUserPic;
        ViewGroup userContainer, followContainer;
        ViewGroup like_layout, comment_layout, shared_layout, sound_image_layout;
        //ImageView like_image, comment_image;
        TextView like_txt, comment_txt;
        // ImageView followImageView;

        public CustomViewHolder(View view) {
            super(view);


            username = view.findViewById(R.id.username);
            sound_name = view.findViewById(R.id.sound_name);
            sound_image = view.findViewById(R.id.sound_image);
            varified_btn = view.findViewById(R.id.varified_btn);
            shareText = view.findViewById(R.id.share_text);
            like_layout = view.findViewById(R.id.like_layout);
            userContainer = view.findViewById(R.id.user_container);
            followText = view.findViewById(R.id.follow_text);
            followContainer = view.findViewById(R.id.follow_container);
            like_txt = view.findViewById(R.id.like_txt);
            videoUserPic = view.findViewById(R.id.video_user_pic);
            desc_txt = view.findViewById(R.id.desc_txt);

            comment_layout = view.findViewById(R.id.comment_layout);
            //comment_image = view.findViewById(R.id.comment_image);
            comment_txt = view.findViewById(R.id.comment_txt);


            sound_image_layout = view.findViewById(R.id.sound_image_layout);
            shared_layout = view.findViewById(R.id.shared_layout);
        }

        public void bind(final int postion, final VideoData item, final HomeVideosAdapter.OnItemClickListener listener) {

//            itemView.setOnClickListener(new View.OnClickListener() {
//                @Override
//                public void onClick(View v) {
//                    listener.onItemClick(postion, item, v);
//                }
//            });


//            followImageView.setOnClickListener(new View.OnClickListener() {
//                @Override
//                public void onClick(View v) {
//
//                    listener.onItemClick(postion, item, v);
//                }
//            });


//            username.setOnClickListener(new View.OnClickListener() {
//                @Override
//                public void onClick(View v) {
//
//                    listener.onItemClick(postion, item, v);
//                }
//            });

            shareText.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    listener.onItemClick(postion, item, view);
                }
            });

            userContainer.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    listener.onItemClick(postion, item, view);
                }
            });

            followContainer.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    listener.onItemClick(postion, item, view);
                }
            });


            like_layout.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {

                    listener.onItemClick(postion, item, v);
                }
            });

            comment_layout.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {

                    listener.onItemClick(postion, item, v);
                }
            });


            shared_layout.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {

                    listener.onItemClick(postion, item, v);
                }
            });

            sound_image_layout.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    listener.onItemClick(postion, item, v);
                }
            });


        }


    }
//  interface   onClickButtons{
//        void onClickVideoButton(String btnid);
//    }
}