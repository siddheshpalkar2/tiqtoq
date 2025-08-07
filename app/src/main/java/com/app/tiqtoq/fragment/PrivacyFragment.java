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
import com.app.tiqtoq.adapter.PrivacyAdapter;
import com.app.tiqtoq.databinding.PrivacyFragmentBinding;
import com.app.tiqtoq.model.SettingsListItemData;

import java.util.ArrayList;
import java.util.List;

public class PrivacyFragment extends Fragment {

    PrivacyFragmentBinding binding;

    List<SettingsListItemData> settingsListItemData = new ArrayList<>();

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        binding = DataBindingUtil.inflate(inflater, R.layout.privacy_fragment, container, false);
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
        settingsListItemData.add(new SettingsListItemData("Interactions", true, false, false, false));
        settingsListItemData.add(new SettingsListItemData("Comment", true, false, true, false, R.drawable.ic_comments));
        settingsListItemData.add(new SettingsListItemData("Message", true, false, true, false, R.drawable.comment));
        settingsListItemData.add(new SettingsListItemData("Mention", true, false, true, false, R.drawable.ic_live_help));
        settingsListItemData.add(new SettingsListItemData("Liked Videos", true, false, true, false, R.drawable.ic_favorite));
        settingsListItemData.add(new SettingsListItemData("Duet Videos", true, false, true, false, R.drawable.ic_duet, true));
        settingsListItemData.add(new SettingsListItemData("Connections", true, false, false, false));
        SettingsListItemData blockData = new SettingsListItemData("Blocked users", true, false, true, false, R.drawable.ic_block);
        settingsListItemData.add(blockData);
        settingsListItemData.add(new SettingsListItemData("Muted accounts", true, false, true, false, R.drawable.ic_mute));
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext());
        linearLayoutManager.setOrientation(LinearLayoutManager.VERTICAL);
        binding.listRecycleview.setLayoutManager(linearLayoutManager);
        binding.listRecycleview.setAdapter(new PrivacyAdapter(getActivity(), getActivity().getSupportFragmentManager(), settingsListItemData));
    }
}
