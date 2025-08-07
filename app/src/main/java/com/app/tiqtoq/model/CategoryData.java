package com.app.tiqtoq.model;

import com.app.tiqtoq.bean.CategoryBean;
import com.google.gson.annotations.SerializedName;

import java.util.ArrayList;

public class CategoryData {

    @SerializedName("data")
    public ArrayList<CategoryBean> categoryDataList;

    @SerializedName("status_code")
    public int statusCode;

}
