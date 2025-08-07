package com.app.tiqtoq.model;

import androidx.fragment.app.Fragment;

public class SettingsListImageItemData {

    public boolean isImageType = true;
    public boolean isSelected = false;
    public boolean navigationBtn = false;
    public boolean followBtn = false;
    public boolean showText = false;
    public int icon = -1;
    public String title;
    public boolean showDivider = false;
    public Fragment fragment;
    public String fragmentName;
    public String btnText;

    public SettingsListImageItemData(String title, boolean isImageType, boolean isSelected, boolean navigationBtn, boolean followBtn, int icon, String btnText) {
        this.isImageType = isImageType;
        this.isSelected = isSelected;
        this.navigationBtn = navigationBtn;
        this.followBtn = followBtn;
        this.icon = icon;
        this.title = title;
        this.btnText = btnText;
    }


    public void setFragment(Fragment fragment, String fragmentName) {
        this.fragment = fragment;
        this.fragmentName = fragmentName;
    }

    public SettingsListImageItemData(String title, boolean isImageType, boolean isSelected, boolean navigationBtn, boolean followBtn, int icon, boolean showDivider, boolean showText) {
        this.isImageType = isImageType;
        this.isSelected = isSelected;
        this.navigationBtn = navigationBtn;
        this.followBtn = followBtn;
        this.icon = icon;
        this.title = title;
        this.showDivider = showDivider;
        this.showText = showText;
    }

    public SettingsListImageItemData(String title, boolean isImageType, boolean isSelected, boolean navigationBtn, boolean followBtn, int icon, boolean showDivider) {
        this.isImageType = isImageType;
        this.isSelected = isSelected;
        this.navigationBtn = navigationBtn;
        this.followBtn = followBtn;
        this.icon = icon;
        this.title = title;
        this.showDivider = showDivider;
    }

    public SettingsListImageItemData(String title, boolean isImageType, boolean isSelected, boolean navigationBtn, boolean followBtn, int icon, boolean showDivider, String btnText) {
        this.isImageType = isImageType;
        this.isSelected = isSelected;
        this.navigationBtn = navigationBtn;
        this.followBtn = followBtn;
        this.icon = icon;
        this.title = title;
        this.showDivider = showDivider;
        this.btnText = btnText;
    }

    public SettingsListImageItemData(String title, boolean isImageType, boolean isSelected, boolean navigationBtn, boolean followBtn, int icon) {
        this.isImageType = isImageType;
        this.isSelected = isSelected;
        this.navigationBtn = navigationBtn;
        this.followBtn = followBtn;
        this.icon = icon;
        this.title = title;
    }

    public SettingsListImageItemData(String title, boolean isImageType, boolean isSelected, boolean navigationBtn, boolean followBtn) {
        this.isImageType = isImageType;
        this.isSelected = isSelected;
        this.navigationBtn = navigationBtn;
        this.followBtn = followBtn;
        this.title = title;
    }

}
