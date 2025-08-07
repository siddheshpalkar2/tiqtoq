package com.app.tiqtoq.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.RadioButton;

import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;

import com.app.tiqtoq.R;
import com.app.tiqtoq.fragment.ReportBottomFragment;
import com.app.tiqtoq.model.ReportData;

import java.util.ArrayList;

public class ReportAdapter extends RecyclerView.Adapter<ReportAdapter.ViewHolder> {

    FragmentActivity context;
    ArrayList<ReportData.Data> reportData;
    onRadioButtonClick reportClickListener;

    public ReportAdapter(FragmentActivity activity, ArrayList<ReportData.Data> reportData, ReportBottomFragment reportClickListener) {
        this.context = activity;
        this.reportData = reportData;
        this.reportClickListener = reportClickListener;
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        private RadioButton radioBtn;

        public ViewHolder(View view) {
            super(view);
            this.radioBtn = itemView.findViewById(R.id.radioBtn);
        }
    }

    @Override
    public int getItemCount() {
        return null != reportData ? reportData.size() : 0;
    }

    @Override
    public ReportAdapter.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View itemView = LayoutInflater.from(parent.getContext()).inflate(R.layout.row_report, parent, false);

        return new ReportAdapter.ViewHolder(itemView);
    }

    @Override
    public void onBindViewHolder(final ReportAdapter.ViewHolder holder, final int position) {
        final ReportData.Data data = reportData.get(position);
        holder.radioBtn.setText(data.title);
        holder.radioBtn.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton compoundButton, boolean b) {
                reportClickListener.onClick(position);
            }
        });
    }

    public interface onRadioButtonClick {
        void onClick(int position);
    }
}


