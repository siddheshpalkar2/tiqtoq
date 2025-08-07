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
import com.app.tiqtoq.databinding.PrivacyRecyclerviewItemBinding;
import com.app.tiqtoq.fragment.SettingsImageGenricFragment;
import com.app.tiqtoq.fragment.SettingsRadioGenericFragment;
import com.app.tiqtoq.model.SettingsListImageItemData;
import com.app.tiqtoq.model.SettingsListItemData;
import com.app.tiqtoq.model.SettingsListRadioData;

import java.util.ArrayList;
import java.util.List;


public class PrivacyAdapter extends RecyclerView.Adapter<PrivacyAdapter.ViewHolder> {

    private LayoutInflater mInflater;
    private List<SettingsListItemData> settingsListItemData = new ArrayList<>();
    private PrivacyRecyclerviewItemBinding binding;
    private FragmentManager fragmentManager;

    public PrivacyAdapter(Context context, FragmentManager fragmentManager, List<SettingsListItemData> settingsListItemData) {
        this.mInflater = LayoutInflater.from(context);
        this.settingsListItemData = settingsListItemData;
        this.fragmentManager = fragmentManager;
    }

    @NonNull
    @Override
    public PrivacyAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        binding = DataBindingUtil.inflate(mInflater, R.layout.privacy_recyclerview_item, parent, false);
        View view = binding.getRoot();
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull PrivacyAdapter.ViewHolder holder, int position) {
        if (null != this.settingsListItemData && this.settingsListItemData.size() > 0) {
            binding.titleText.setText(this.settingsListItemData.get(position).title);
            if (this.settingsListItemData.get(position).icon != -1) {
                binding.icnImg.setVisibility(View.VISIBLE);
                binding.icnImg.setImageResource(this.settingsListItemData.get(position).icon);
            } else {
                binding.icnImg.setVisibility(View.GONE);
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
        List<SettingsListRadioData> settingsListItemData = new ArrayList<>();
        switch (position) {
            case 1:
                settingsListItemData.clear();
                settingsListItemData.add(new SettingsListRadioData("Everyone", true));
                settingsListItemData.add(new SettingsListRadioData("Your Followers", false));
                settingsListItemData.add(new SettingsListRadioData("People You Follow", false));
                settingsListItemData.add(new SettingsListRadioData("No One", false));
                addFragment(new SettingsRadioGenericFragment("Comment", "Comment", "Mange users who can comment on your post", settingsListItemData), SettingsRadioGenericFragment.class.getName());
                break;
            case 2:
                settingsListItemData.clear();
                settingsListItemData.add(new SettingsListRadioData("Everyone", true));
                settingsListItemData.add(new SettingsListRadioData("Your Followers", false));
                settingsListItemData.add(new SettingsListRadioData("People You Follow", false));
                settingsListItemData.add(new SettingsListRadioData("No One", false));
                addFragment(new SettingsRadioGenericFragment("Message", "Message", "Mange users who can message you", settingsListItemData), SettingsRadioGenericFragment.class.getName());
                break;
            case 3:
                settingsListItemData.clear();
                settingsListItemData.add(new SettingsListRadioData("Everyone", true));
                settingsListItemData.add(new SettingsListRadioData("Your Followers", false));
                settingsListItemData.add(new SettingsListRadioData("People You Follow", false));
                settingsListItemData.add(new SettingsListRadioData("No One", false));
                addFragment(new SettingsRadioGenericFragment("Mention", "Mention", "Mange users who can mention you in their post", settingsListItemData), SettingsRadioGenericFragment.class.getName());

                break;
            case 7:
                ArrayList<SettingsListImageItemData> blockUsersListItemData = new ArrayList<>();
                blockUsersListItemData.add(new SettingsListImageItemData("Zain Malik", true, false, false, true, R.drawable.sample_follow, true, "Unblock"));
                blockUsersListItemData.add(new SettingsListImageItemData("Megha patel", true, false, false, true, R.drawable.sample_follow, true, "Unblock"));
                blockUsersListItemData.add(new SettingsListImageItemData("Avinash sam", true, false, false, true, R.drawable.sample_follow, "Unblock"));
                addFragment(new SettingsImageGenricFragment("Blocked Users", blockUsersListItemData, true), SettingsImageGenricFragment.class.getName());

                break;

            case 8:
                ArrayList<SettingsListImageItemData> mutedUsersListItemData = new ArrayList<>();
                mutedUsersListItemData.add(new SettingsListImageItemData("Zain Malik", true, false, false, true, R.drawable.sample_follow, true, "Unmute"));
                mutedUsersListItemData.add(new SettingsListImageItemData("Megha patel", true, false, false, true, R.drawable.sample_follow, true, "Unmute"));
                mutedUsersListItemData.add(new SettingsListImageItemData("Avinash sam", true, false, false, true, R.drawable.sample_follow, "Unmute"));
                addFragment(new SettingsImageGenricFragment("Muted Users", mutedUsersListItemData, true), SettingsImageGenricFragment.class.getName());

                break;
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
