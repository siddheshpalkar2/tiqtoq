package com.app.tiqtoq.model;

import com.google.gson.annotations.SerializedName;

import java.util.ArrayList;

public class VideoApiData {

    @SerializedName("status_code")
    public int statusCode;

    @SerializedName("data")
    public ArrayList<VideoData> data;

    @SerializedName("links")
    public Link links;

    @SerializedName("meta")
    public Meta meta;

    public class Link {

        @SerializedName("first")
        public String first;

        @SerializedName("last")
        public String last;

        @SerializedName("prev")
        public String prev;

        @SerializedName("next")
        public String next;
    }

    public class Meta {

        @SerializedName("current_page")
        public String currentPage;

        @SerializedName("from")
        public long from;

        @SerializedName("path")
        public String path;

        @SerializedName("per_page")
        long perPage;

        @SerializedName("to")
        long to;

    }
}
