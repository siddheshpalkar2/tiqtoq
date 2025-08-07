package com.app.tiqtoq.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.app.tiqtoq.R;
import com.app.tiqtoq.adapter.SettingsImageAdapter;
import com.app.tiqtoq.databinding.SettingsImageFragmentBinding;
import com.app.tiqtoq.model.SettingsListImageItemData;

import java.util.ArrayList;
import java.util.List;

public class SettingsImageGenricFragment extends Fragment {

    SettingsImageFragmentBinding binding;
    String title;
    boolean showSearch = false;

    List<SettingsListImageItemData> settingsListItemData = new ArrayList<>();

    public SettingsImageGenricFragment(String title, List<SettingsListImageItemData> settingsListItemData) {
        this.settingsListItemData = settingsListItemData;
        this.title = title;
    }

    public SettingsImageGenricFragment(String title, List<SettingsListImageItemData> settingsListItemData, boolean showSearch) {
        this.settingsListItemData = settingsListItemData;
        this.title = title;
        this.showSearch = showSearch;
    }

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        binding = DataBindingUtil.inflate(inflater, R.layout.settings_image_fragment, container, false);
        View view = binding.getRoot();
        iniComponents();
        return view;
    }

    void iniComponents() {
        binding.title.setText(title);
        if (showSearch) {
            binding.searchLayout.setVisibility(View.VISIBLE);
        } else {
            binding.searchLayout.setVisibility(View.GONE);
        }
        binding.backImg.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                getActivity().getSupportFragmentManager().popBackStackImmediate();
            }
        });
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext());
        linearLayoutManager.setOrientation(LinearLayoutManager.VERTICAL);
        binding.listRecycleview.setLayoutManager(linearLayoutManager);
        binding.listRecycleview.setAdapter(new SettingsImageAdapter(getContext(), getActivity().getSupportFragmentManager(), settingsListItemData));
    }
}
