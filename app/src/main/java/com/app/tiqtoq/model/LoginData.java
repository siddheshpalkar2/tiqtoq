package com.app.tiqtoq.model;

import com.google.gson.annotations.SerializedName;

public class LoginData {

    @SerializedName("status_code")
    public int statusCode;

    @SerializedName("message")
    public String message;

    @SerializedName("data")
    public Data data;

    public class Data {

        @SerializedName("user_id")
        public int userId;

        @SerializedName("access_token")
        public String accessToken;

        @SerializedName("tiqtoq_id")
        public String tiqToqId;

        @SerializedName("token_type")
        public String tokenType;

        @SerializedName("expires_at")
        public String expiresAt;
    }

}
