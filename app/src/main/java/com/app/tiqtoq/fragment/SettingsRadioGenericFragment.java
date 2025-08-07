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
import com.app.tiqtoq.adapter.SettingsRadioAdapter;
import com.app.tiqtoq.databinding.SettingsRadioFragmentBinding;
import com.app.tiqtoq.model.SettingsListRadioData;

import java.util.ArrayList;
import java.util.List;

public class SettingsRadioGenericFragment extends Fragment {

    SettingsRadioFragmentBinding binding;

    List<SettingsListRadioData> settingsListItemData = new ArrayList<>();
    String title, header, subHeader;

    public SettingsRadioGenericFragment(String title, String header, String subHeader, List<SettingsListRadioData> settingsListItemData) {
        this.settingsListItemData = settingsListItemData;
        this.title = title;
        this.header = header;
        this.subHeader = subHeader;
    }

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        binding = DataBindingUtil.inflate(inflater, R.layout.settings_radio_fragment, container, false);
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
        binding.title.setText(this.title);
        binding.header.setText(header);
        binding.subHeader.setText(subHeader);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext());
        linearLayoutManager.setOrientation(LinearLayoutManager.VERTICAL);
        binding.listRecycleview.setLayoutManager(linearLayoutManager);
        binding.listRecycleview.setAdapter(new SettingsRadioAdapter(getActivity(), getActivity().getSupportFragmentManager(), settingsListItemData));
    }
}
