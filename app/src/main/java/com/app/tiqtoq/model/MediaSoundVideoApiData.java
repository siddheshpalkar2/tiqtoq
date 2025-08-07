package com.app.tiqtoq.model;

import com.google.gson.annotations.SerializedName;

import java.util.ArrayList;

public class MediaSoundVideoApiData extends BaseApiData {

    @SerializedName("data")
    public ArrayList<ProfileVideoData> videoData;

}
