package com.app.tiqtoq.adapter;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.databinding.DataBindingUtil;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.RecyclerView;

import com.app.tiqtoq.R;
import com.app.tiqtoq.activity.LoginActivity;
import com.app.tiqtoq.databinding.SettingsRecyclerviewItemBinding;
import com.app.tiqtoq.fragment.SettingsImageGenricFragment;
import com.app.tiqtoq.model.SettingsListImageItemData;
import com.app.tiqtoq.model.SettingsListItemData;
import com.app.tiqtoq.util.SharedPref;

import java.util.ArrayList;
import java.util.List;


public class SettingsAdapter extends RecyclerView.Adapter<SettingsAdapter.ViewHolder> {

    private LayoutInflater mInflater;
    private List<SettingsListItemData> settingsListItemData = new ArrayList<>();
    private SettingsRecyclerviewItemBinding binding;
    private FragmentManager fragmentManager;
    private Context context;

    public SettingsAdapter(Context context, FragmentManager fragmentManager, List<SettingsListItemData> settingsListItemData) {
        this.mInflater = LayoutInflater.from(context);
        this.context = context;
        this.settingsListItemData = settingsListItemData;
        this.fragmentManager = fragmentManager;
    }

    @NonNull
    @Override
    public SettingsAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        binding = DataBindingUtil.inflate(mInflater, R.layout.settings_recyclerview_item, parent, false);
        View view = binding.getRoot();
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull SettingsAdapter.ViewHolder holder, int position) {
        if (null != this.settingsListItemData && this.settingsListItemData.size() > 0) {
            binding.titleText.setText(this.settingsListItemData.get(position).title);
            if (this.settingsListItemData.get(position).icon != -1) {
                binding.icnImg.setImageResource(this.settingsListItemData.get(position).icon);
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
        List<SettingsListImageItemData> settingsListItemData = new ArrayList<>();
        switch (position) {
            case 0:
                if (null != this.settingsListItemData.get(position).fragment) {
                    addFragment(this.settingsListItemData.get(position).fragment, this.settingsListItemData.get(position).fragmentName);
                }
                break;
            case 1:
//                settingsListItemData.clear();
//                settingsListItemData.add(new SettingsListImageItemData("Login Security", true, false, false, false));
//                settingsListItemData.add(new SettingsListImageItemData("Password", true, false, true, false, R.drawable.ic_password));
//                settingsListItemData.add(new SettingsListImageItemData("Save Login Information", true, false, true, false, R.drawable.ic_save_login, true));
//                settingsListItemData.add(new SettingsListImageItemData("Dara And History", true, false, false, false));
//                settingsListItemData.add(new SettingsListImageItemData("Clear Search History", true, false, false, false, R.drawable.ic_clear_search, true, true));
//                settingsListItemData.add(new SettingsListImageItemData("Account", true, false, false, false));
//                settingsListItemData.add(new SettingsListImageItemData("Deactivate M Account", true, false, true, false, R.drawable.ic_do_not_disturb));
//                addFragment(new SettingsImageGenricFragment("Security", settingsListItemData), SettingsImageGenricFragment.class.getName());

                SharedPref.getPrefsHelper().clearAll();
                Intent i1 = new Intent(context, LoginActivity.class);
                i1.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                context.startActivity(i1);
                break;
            case 2:
                settingsListItemData.clear();
                settingsListItemData.add(new SettingsListImageItemData("Data-Policy", true, false, true, false, R.drawable.ic_privacy_policy, true));
                settingsListItemData.add(new SettingsListImageItemData("Terms of Use", true, false, true, false, R.drawable.ic_checklist, true));
                settingsListItemData.add(new SettingsListImageItemData("Help us improve", true, false, true, false, R.drawable.ic_improve, true));
                addFragment(new SettingsImageGenricFragment("About", settingsListItemData), SettingsImageGenricFragment.class.getName());
                break;
            case 3:
                settingsListItemData.clear();
                SettingsListImageItemData settingsImageItemData = new SettingsListImageItemData("Report a Problem", true, false, true, false, R.drawable.ic_report_document, true);

                ArrayList<SettingsListImageItemData> reportProblemListData = new ArrayList<>();
                reportProblemListData.add(new SettingsListImageItemData("Spam or Abuse", true, false, true, false, R.drawable.ic_spam, true));
                reportProblemListData.add(new SettingsListImageItemData("Something Isn't Working", true, false, true, false, R.drawable.ic_something_wrong, true));
                reportProblemListData.add(new SettingsListImageItemData("General Feedback", true, false, true, false, R.drawable.ic_general_feedback, true));
                reportProblemListData.add(new SettingsListImageItemData("Image or Video Quality issue", true, false, true, false, R.drawable.ic_image_video, false));
                settingsImageItemData.setFragment(new SettingsImageGenricFragment("Report a Problem", reportProblemListData), SettingsImageGenricFragment.class.getName());
                settingsListItemData.add(settingsImageItemData);
                settingsListItemData.add(new SettingsListImageItemData("Privacy and security Help", true, false, true, false, R.drawable.ic_privacy_help, false));
                addFragment(new SettingsImageGenricFragment("Help Center", settingsListItemData), SettingsImageGenricFragment.class.getName());
                break;
            case 4:
                SharedPref.getPrefsHelper().clearAll();
                Intent i = new Intent(context, LoginActivity.class);
                i.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                context.startActivity(i);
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
