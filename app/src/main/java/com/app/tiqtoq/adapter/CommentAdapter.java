package com.app.tiqtoq.adapter;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.app.tiqtoq.R;
import com.app.tiqtoq.model.BaseApiData;
import com.app.tiqtoq.model.CommentData;
import com.app.tiqtoq.network.CommonInterfaces;
import com.app.tiqtoq.network.RestApiManager;
import com.avatarfirst.avatargenlib.AvatarConstants;
import com.avatarfirst.avatargenlib.AvatarGenerator;
import com.bumptech.glide.Glide;
import com.bumptech.glide.request.RequestOptions;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class CommentAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    private final Context context;
    private List<CommentData> profileList;

    public class MyViewHolder extends RecyclerView.ViewHolder {
        TextView textPersonName, txtComment, createdAt, txtnumberofcomment;
        ImageView imgFollowing, imgLike;

        public MyViewHolder(View view) {
            super(view);
            textPersonName = view.findViewById(R.id.textPersonName);
            txtComment = view.findViewById(R.id.txtComment);
            createdAt = view.findViewById(R.id.created_at);
            imgFollowing = view.findViewById(R.id.imgFollowing);
            txtnumberofcomment = view.findViewById(R.id.txtnumberofcomment);
            imgLike = view.findViewById(R.id.imgLike);
        }
    }

    public void addDataItem(CommentData commentData) {
        if (null != profileList) {
            profileList.add(commentData);
            notifyDataSetChanged();
        }
    }

    public class MyViewHolder2 extends RecyclerView.ViewHolder {
        ViewGroup baseContainer;
        TextView textView;

        public MyViewHolder2(View view) {
            super(view);
            baseContainer = view.findViewById(R.id.more_comment);
            textView = view.findViewById(R.id.txtMoreComment);
        }

    }

    public CommentAdapter(List<CommentData> moviesList, Context context) {
        this.profileList = moviesList;
        this.context = context;
    }

    @Override
    public int getItemViewType(int position) {
        switch (position) {
            case 8:
            case 2:
                return 2;

            default:
                return 0;

        }
    }

    @Override
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View itemView = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.row_comment, parent, false);
        View itemView2 = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.row_morecomment, parent, false);
        switch (viewType) {
            case 0:
                return new MyViewHolder(itemView);
            case 2:
                return new MyViewHolder2(itemView2);
        }

        return null;
    }

    @Override
    public void onBindViewHolder(final RecyclerView.ViewHolder holder, int position) {
        if (profileList.size() > position) {
            CommentData commentData = profileList.get(position);
            if (null != commentData) {
                switch (holder.getItemViewType()) {
                    case 0:
                        final MyViewHolder myViewHolder = (MyViewHolder) holder;
                        if (null != commentData) {

                            myViewHolder.txtComment.setText(commentData.comment);
                            myViewHolder.createdAt.setText(commentData.createdAt);
                            myViewHolder.textPersonName.setText(commentData.fullName);
                            myViewHolder.txtnumberofcomment.setText(String.valueOf(commentData.countLikes));
                            if (commentData.like == 0) {
                                myViewHolder.txtnumberofcomment.setCompoundDrawablesWithIntrinsicBounds(0, R.drawable.ic_favorite_comment, 0, 0);
                            } else {
                                myViewHolder.txtnumberofcomment.setCompoundDrawablesWithIntrinsicBounds(0, R.drawable.ic_like_small, 0, 0);
                            }

                            myViewHolder.txtnumberofcomment.setOnClickListener(new View.OnClickListener() {
                                @Override
                                public void onClick(View view) {
                                    commentData.like = commentData.like == 0 ? 1 : 0;
                                    commentData.countLikes = commentData.like == 1 ? commentData.countLikes + 1 : commentData.countLikes - 1;
                                    Map<String, String> requestParam = new HashMap<>();
                                    requestParam.put("comment_id", String.valueOf(commentData.id));
                                    requestParam.put("type", commentData.like == 0 ? "L" : "U");
                                    notifyDataSetChanged();
                                    RestApiManager.likeComment(requestParam, new CommonInterfaces.LikeCommentDelegate() {
                                        @Override
                                        public void LikeCommentSuccess(BaseApiData baseApiData) {

                                        }

                                        @Override
                                        public void LikeCommentFailure(String error) {
                                            commentData.like = commentData.like == 0 ? 1 : 0;
                                            commentData.countLikes = commentData.like == 1 ? commentData.countLikes + 1 : commentData.countLikes - 1;
                                            notifyDataSetChanged();
                                        }
                                    });
                                }
                            });

                            if (!TextUtils.isEmpty(commentData.userPicture)) {
                                RequestOptions options = new RequestOptions()
                                        .centerCrop()
                                        .placeholder(AvatarGenerator.Companion.avatarImage(context, 200, AvatarConstants.Companion.getCIRCLE(), commentData.tiqtoqId))
                                        .error(AvatarGenerator.Companion.avatarImage(context, 200, AvatarConstants.Companion.getCIRCLE(), commentData.tiqtoqId));
                                Glide.with(context).load(commentData.userPicture).apply(options).into(myViewHolder.imgFollowing);
                            } else {
                                myViewHolder.imgFollowing.setImageDrawable(AvatarGenerator.Companion.avatarImage(context, 200, AvatarConstants.Companion.getCIRCLE(), commentData.tiqtoqId));
                            }


                        }
                        break;

                    case 2:
                        final MyViewHolder2 myViewHolder2 = (MyViewHolder2) holder;
                        if (null != commentData.repliedCommentList && commentData.repliedCommentList.size() > 0) {
                            myViewHolder2.baseContainer.setVisibility(View.VISIBLE);
                            String textValue = String.valueOf(commentData.repliedCommentList.size()) + " More Comment";
                            myViewHolder2.textView.setText(textValue);
                        } else {
                            myViewHolder2.baseContainer.setVisibility(View.GONE);
                        }
                        break;
                }
            }
        }

    }


    @Override
    public int getItemCount() {
        return profileList.size();
    }
}

