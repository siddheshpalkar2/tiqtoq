package com.app.tiqtoq.model;

import com.google.gson.annotations.SerializedName;

import java.util.List;

public class CommentData {

    @SerializedName("id")
    public long id;

    @SerializedName("user_id")
    public long userId;

    @SerializedName("tiqtoq_id")
    public String tiqtoqId;

    @SerializedName("full_name")
    public String fullName;

    @SerializedName("like")
    public long like;

    @SerializedName("user_picture")
    public String userPicture;

    @SerializedName("comment")
    public String comment;

    @SerializedName("count_likes")
    public long countLikes;

    @SerializedName("created_at")
    public String createdAt;

    @SerializedName("replied_comments")
    public List<RepliedComment> repliedCommentList;

    class RepliedComment {
        @SerializedName("id")
        public long id;

        @SerializedName("count_reply_comments")
        public long countReplyComments;

        @SerializedName("comment")
        public String comment;

        @SerializedName("created_at")
        public String createdAt;

        @SerializedName("user_id")
        public long userId;

        @SerializedName("tiqtoq_id")
        public String tiqtoqId;

        @SerializedName("full_name")
        public String fullName;

        @SerializedName("user_picture")
        public String userPicture;
    }

}
