package com.app.tiqtoq.model;

import com.google.gson.annotations.SerializedName;

import java.util.ArrayList;

public class LanguageApiData {

    @SerializedName("data")
    public ArrayList<LanguageData> data;

    @SerializedName("status_code")
    public int statusCode;
}
