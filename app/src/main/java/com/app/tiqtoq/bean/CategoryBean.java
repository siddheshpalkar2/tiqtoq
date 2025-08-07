package com.app.tiqtoq.bean;

import com.google.gson.annotations.SerializedName;

public class CategoryBean {

    @SerializedName("id")
    Long id;

    @SerializedName("title")
    String title;

    @SerializedName("user")
    public Object user;

    @SerializedName("picture")
    public String picture;

    @SerializedName("selected_picture")
    public String selectedPicture;

    public boolean isSelected = false;

    public CategoryBean() {
        this.isSelected = (this.user != null);
    }

    public CategoryBean(String title, boolean isSelected) {
        this.title = title;
        this.isSelected = isSelected;
    }

    public String getTitle() {
        return title;
    }

    public Long getId() {
        return id;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public boolean isSelected() {
        return isSelected;
    }

    public void setSelected(boolean selected) {
        isSelected = selected;
    }
}
