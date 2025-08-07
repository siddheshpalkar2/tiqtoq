package com.app.tiqtoq.model;

import com.google.gson.annotations.SerializedName;

public class LanguageData {

    @SerializedName("id")
    public long id;

    @SerializedName("title")
    public String title;

    @SerializedName("user")
    public Object user;

    boolean isSelected = false;

    public boolean isSelected() {
        return isSelected;
    }

    public void setSelected(boolean value) {
        this.isSelected = value;
    }
}
