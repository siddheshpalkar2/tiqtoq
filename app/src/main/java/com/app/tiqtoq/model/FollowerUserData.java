package com.app.tiqtoq.model;

import com.google.gson.annotations.SerializedName;

import java.util.ArrayList;

public class FollowerUserData extends BaseApiData {

    @SerializedName("data")
    public
    ArrayList<User> data;
}
