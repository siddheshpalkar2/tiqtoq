package com.app.tiqtoq.model;

import com.google.gson.annotations.SerializedName;

public class RegisterData {

    @SerializedName("message")
    public String message;

    @SerializedName("data")
    public Data data;

    @SerializedName("status_code")
    public int statusCode;

    public class Data {
        @SerializedName("id")
        public long id;

        @SerializedName("tiqtoq_id")
        public String tiqtoqId;

        @SerializedName("date_of_birth")
        public String dateOfBirth;

        @SerializedName("mobile_no")
        public String mobileNo;

        @SerializedName("gender")
        public String gender;

        @SerializedName("otp")
        public String otp;

        @SerializedName("message")
        public String message;

    }

}
