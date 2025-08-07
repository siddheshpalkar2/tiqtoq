package com.app.tiqtoq.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.databinding.DataBindingUtil;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.RecyclerView;

import com.app.tiqtoq.R;
import com.app.tiqtoq.databinding.SettingsRadioRecyclerviewItemBinding;
import com.app.tiqtoq.model.SettingsListRadioData;

import java.util.ArrayList;
import java.util.List;


public class SettingsRadioAdapter extends RecyclerView.Adapter<SettingsRadioAdapter.ViewHolder> {

    private LayoutInflater mInflater;
    private List<SettingsListRadioData> settingsListItemData = new ArrayList<>();
    private SettingsRadioRecyclerviewItemBinding binding;
    private FragmentManager fragmentManager;

    public SettingsRadioAdapter(Context context, FragmentManager fragmentManager, List<SettingsListRadioData> settingsListItemData) {
        this.mInflater = LayoutInflater.from(context);
        this.settingsListItemData = settingsListItemData;
        this.fragmentManager = fragmentManager;
    }

    @NonNull
    @Override
    public SettingsRadioAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        binding = DataBindingUtil.inflate(mInflater, R.layout.settings_radio_recyclerview_item, parent, false);
        View view = binding.getRoot();
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull SettingsRadioAdapter.ViewHolder holder, int position) {
        if (null != this.settingsListItemData && this.settingsListItemData.size() > 0) {
            binding.radioBtn.setText(this.settingsListItemData.get(position).title);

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
