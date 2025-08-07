package com.app.tiqtoq.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.databinding.DataBindingUtil;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.RecyclerView;

import com.app.tiqtoq.R;
import com.app.tiqtoq.databinding.SettingsImageRecyclerviewItemBinding;
import com.app.tiqtoq.model.SettingsListImageItemData;

import java.util.ArrayList;
import java.util.List;


public class SettingsImageAdapter extends RecyclerView.Adapter<SettingsImageAdapter.ViewHolder> {

    private LayoutInflater mInflater;
    private List<SettingsListImageItemData> settingsListItemData = new ArrayList<>();
    private SettingsImageRecyclerviewItemBinding binding;
    private FragmentManager fragmentManager;

    public SettingsImageAdapter(Context context, FragmentManager fragmentManager, List<SettingsListImageItemData> settingsListItemData) {
        this.mInflater = LayoutInflater.from(context);
        this.settingsListItemData = settingsListItemData;
        this.fragmentManager = fragmentManager;
    }

    @NonNull
    @Override
    public SettingsImageAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        binding = DataBindingUtil.inflate(mInflater, R.layout.settings_image_recyclerview_item, parent, false);
        View view = binding.getRoot();
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull SettingsImageAdapter.ViewHolder holder, int position) {
        if (null != this.settingsListItemData && this.settingsListItemData.size() > 0) {
            binding.titleText.setText(this.settingsListItemData.get(position).title);
            if (this.settingsListItemData.get(position).icon != -1) {
                binding.icnImg.setVisibility(View.VISIBLE);
                binding.icnImg.setImageResource(this.settingsListItemData.get(position).icon);
            } else {
                binding.icnImg.setVisibility(View.GONE);
            }

            if (this.settingsListItemData.get(position).followBtn) {
                binding.btnView.setText(this.settingsListItemData.get(position).btnText);
                binding.btnView.setVisibility(View.VISIBLE);
            } else {
                binding.btnView.setVisibility(View.GONE);
            }

            binding.navigationImg.setVisibility(this.settingsListItemData.get(position).navigationBtn ? View.VISIBLE : View.GONE);

            binding.dividerView.setVisibility(this.settingsListItemData.get(position).showDivider ? View.VISIBLE : View.GONE);

            binding.itemContainer.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    handleItemClick(position);
                }
            });
        }

    }

    void handleItemClick(int position) {
        if (null != this.settingsListItemData.get(position).fragment) {
            addFragment(this.settingsListItemData.get(position).fragment, this.settingsListItemData.get(position).fragmentName);
        }
    }

    void addFragment(Fragment fragment, String name) {
        if (null != fragmentManager) {
            fragmentManager.beginTransaction().add(R.id.container, fragment, name).addToBackStack(name).commit();
        }

    }

    @Override
    public int getItemCount() {
        return this.settingsListItemData.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder implements View.OnClickListener {

        ViewHolder(View itemView) {
            super(itemView);

        }

        @Override
        public void onClick(View view) {

        }
    }

}
