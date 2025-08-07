package com.app.tiqtoq.model;

import com.google.gson.annotations.SerializedName;

public class ProfileVideoData {

    @SerializedName("id")
    public long id;

    @SerializedName("title")
    public String title;

    @SerializedName("media")
    public String media;

    @SerializedName("type")
    public String type;

    @SerializedName("description")
    public String description;

    @SerializedName("count_comments")
    public long countComments;

    @SerializedName("like")
    public long like;

    @SerializedName("count_reply_comments")
    public long countReplyComments;

    @SerializedName("count_likes")
    public long countLikes;

    @SerializedName("count_shares")
    public long countShares;

    @SerializedName("user")
    public User user;

    @SerializedName("sound")
    public Sound sound;

    public class Sound {

        @SerializedName("id")
        public long id;

        @SerializedName("title")
        public String title;

        @SerializedName("description")
        public String description;

        @SerializedName("sound_file")
        public String soundFile;

        @SerializedName("sound_image")
        public String soundImage;

    }

    public class User {

        @SerializedName("id")
        public long id;

        @SerializedName("tiqtoq_id")
        public String tiqtoqId;

        @SerializedName("mobile_no")
        public String mobileNo;

        @SerializedName("mobile_verified")
        public int mobileVerified;

        @SerializedName("date_of_birth")
        public String dateOfBirth;

        @SerializedName("gender")
        public String gender;

        @SerializedName("dob_hide")
        public int dobHide;

        @SerializedName("biography")
        public String biography;

        @SerializedName("blocked")
        public int blocked;

        @SerializedName("user_picture")
        public String userPicture;

        @SerializedName("state_id")
        public Object stateId;

        @SerializedName("count_follower")
        public long countFollower;

        @SerializedName("count_following")
        public long countFollowing;

        @SerializedName("count_likes")
        public long countLikes;

        @SerializedName("follow")
        public boolean follow;
    }

}
