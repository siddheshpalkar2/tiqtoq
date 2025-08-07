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
import com.app.tiqtoq.adapter.SettingsAdapter;
import com.app.tiqtoq.databinding.SettingsFragmentBinding;
import com.app.tiqtoq.model.SettingsListItemData;

import java.util.ArrayList;
import java.util.List;

public class SettingsFragment extends Fragment {

    SettingsFragmentBinding binding;

    List<SettingsListItemData> settingsListItemData = new ArrayList<>();

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        binding = DataBindingUtil.inflate(inflater, R.layout.settings_fragment, container, false);
        View view = binding.getRoot();
        iniComponents();
        return view;
    }

    void iniComponents() {
        binding.backImg.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                getActivity().getSupportFragmentManager().popBackStackImmediate();
            }
        });
        settingsListItemData.clear();
        SettingsListItemData settingsItemData = new SettingsListItemData("Privacy", true, false, true, false, R.drawable.ic_privacy, true);
        settingsItemData.setFragment(new PrivacyFragment(), PrivacyFragment.class.getName());
        settingsListItemData.add(settingsItemData);
//        settingsListItemData.add(new SettingsListItemData("Security", true, false, true, false, R.drawable.ic_security, true));
//        settingsListItemData.add(new SettingsListItemData("About", true, false, true, false, R.drawable.ic_about, true));
//        settingsListItemData.add(new SettingsListItemData("Help Center", true, false, true, false, R.drawable.ic_help, true));
        settingsListItemData.add(new SettingsListItemData("Logout", true, false, false, false, R.drawable.ic_logout));
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext());
        linearLayoutManager.setOrientation(LinearLayoutManager.VERTICAL);
        binding.listRecycleview.setLayoutManager(linearLayoutManager);
        binding.listRecycleview.setAdapter(new SettingsAdapter(getContext(), getActivity().getSupportFragmentManager(), settingsListItemData));
    }
}
