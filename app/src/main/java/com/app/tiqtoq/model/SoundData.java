package com.app.tiqtoq.model;

import com.google.gson.annotations.SerializedName;

public class SoundData {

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
