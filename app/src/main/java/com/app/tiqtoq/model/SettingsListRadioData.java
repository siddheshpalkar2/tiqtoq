package com.app.tiqtoq.model;

public class SettingsListRadioData {

    public boolean isSelected = false;
    public String title;
    public boolean showDivider = false;

    public SettingsListRadioData(String title, boolean isSelected, boolean showDivider) {
        this.isSelected = isSelected;
        this.title = title;
        this.showDivider = showDivider;
    }

    public SettingsListRadioData(String title, boolean isSelected) {
        this.isSelected = isSelected;
        this.title = title;
    }

}
