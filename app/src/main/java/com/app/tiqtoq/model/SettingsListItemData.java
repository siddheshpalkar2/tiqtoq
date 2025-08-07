package com.app.tiqtoq.model;

import androidx.fragment.app.Fragment;

public class SettingsListItemData {

    public boolean isImageType = true;
    public boolean isSelected = false;
    public boolean navigationBtn = false;
    public boolean followBtn = false;
    public int icon = -1;
    public String title;
    public boolean showDivider = false;
    public Fragment fragment;
    public String fragmentName;

    public void setFragment(Fragment fragment, String fragmentName) {
        this.fragment = fragment;
        this.fragmentName = fragmentName;
    }

    public SettingsListItemData(String title, boolean isImageType, boolean isSelected, boolean navigationBtn, boolean followBtn, int icon, boolean showDivider) {
        this.isImageType = isImageType;
        this.isSelected = isSelected;
        this.navigationBtn = navigationBtn;
        this.followBtn = followBtn;
        this.icon = icon;
        this.title = title;
        this.showDivider = showDivider;
    }

    public SettingsListItemData(String title, boolean isImageType, boolean isSelected, boolean navigationBtn, boolean followBtn, int icon) {
        this.isImageType = isImageType;
        this.isSelected = isSelected;
        this.navigationBtn = navigationBtn;
        this.followBtn = followBtn;
        this.icon = icon;
        this.title = title;
    }

    public SettingsListItemData(String title, boolean isImageType, boolean isSelected, boolean navigationBtn, boolean followBtn) {
        this.isImageType = isImageType;
        this.isSelected = isSelected;
        this.navigationBtn = navigationBtn;
        this.followBtn = followBtn;
        this.icon = icon;
        this.title = title;
    }

}
