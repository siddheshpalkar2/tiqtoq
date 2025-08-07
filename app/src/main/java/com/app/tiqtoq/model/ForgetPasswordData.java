package com.app.tiqtoq.model;

import com.google.gson.annotations.SerializedName;

public class ForgetPasswordData extends BaseApiData {


    @SerializedName("data")
    public User user;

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
