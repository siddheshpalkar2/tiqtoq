package com.app.tiqtoq.model;

import com.google.gson.annotations.SerializedName;

public class MediaSoundApiData extends BaseApiData {

    @SerializedName("data")
    public SoundData data;
}
