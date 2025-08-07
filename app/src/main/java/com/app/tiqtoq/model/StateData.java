package com.app.tiqtoq.model;

import com.google.gson.annotations.SerializedName;

import java.util.ArrayList;

public class StateData extends BaseApiData {

    @SerializedName("data")
    public
    ArrayList<Data> data;

    public static class Data {

        @SerializedName("id")
        public long id;

        @SerializedName("title")
        public String title;

    }
}
