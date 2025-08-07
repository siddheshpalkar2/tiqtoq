package com.app.tiqtoq.model;

import com.google.gson.annotations.SerializedName;

public class SaveCommentData extends BaseApiData {

    @SerializedName("data")
    public CommentData commentData;
}
