package com.app.tiqtoq.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.app.tiqtoq.R;
import com.app.tiqtoq.model.LanguageData;

import java.util.ArrayList;
import java.util.List;

public class LanguageAdapter extends RecyclerView.Adapter<LanguageAdapter.ViewHolder> {

    Context context;
    private ArrayList<LanguageData> categoryList;
    private List<Long> selectedLanguageIds = new ArrayList<Long>();

    public LanguageAdapter(Context context, ArrayList<LanguageData> categoryList) {
        this.context = context;
        this.categoryList = categoryList;

    }

    public List<Long> getSelectedLanguageIds() {
        return selectedLanguageIds;
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        private TextView titleTextView;
        private ImageView selectedImg;
        private ViewGroup layoutContainer;

        //        private TextView titleTextView1;
//        private TextView titleTextView2;
//        private TextView titleTextView3;
        public ViewHolder(View view) {
            super(view);
            this.titleTextView = itemView.findViewById(R.id.titleTextView);
            this.selectedImg = itemView.findViewById(R.id.selected_img);
            this.layoutContainer = itemView.findViewById(R.id.layout_container);
//            this.titleTextView1 = itemView.findViewById(R.id.titleTextView1);
//            this.titleTextView2 = itemView.findViewById(R.id.titleTextView2);
//            this.titleTextView3 = itemView.findViewById(R.id.titleTextView3);

        }
    }

    @Override
    public int getItemCount() {
        return categoryList.size();
    }

    @Override
    public LanguageAdapter.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View itemView = LayoutInflater.from(parent.getContext()).inflate(R.layout.row_language, parent, false);

        return new LanguageAdapter.ViewHolder(itemView);
    }

    @Override
    public void onBindViewHolder(final LanguageAdapter.ViewHolder holder, final int position) {
        final LanguageData languageData = categoryList.get(position);

        if (languageData.title.equalsIgnoreCase("")) {
            holder.titleTextView.setVisibility(View.GONE);
        } else {
            holder.titleTextView.setVisibility(View.VISIBLE);
        }
        holder.titleTextView.setText(languageData.title);

        if (languageData.isSelected()) {
            holder.selectedImg.setVisibility(View.VISIBLE);
            holder.layoutContainer.setBackgroundResource(R.drawable.buttongradient);
            holder.titleTextView.setTextColor(context.getResources().getColor(R.color.white));
        } else {
            holder.selectedImg.setVisibility(View.GONE);
            holder.layoutContainer.setBackgroundResource(R.drawable.bgwhite8radius);
            holder.titleTextView.setTextColor(context.getResources().getColor(R.color.black));
        }

        holder.titleTextView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (languageData.isSelected()) {
                    selectedLanguageIds.remove(languageData.id);
                    languageData.setSelected(false);
                } else {
                    languageData.setSelected(true);
                    selectedLanguageIds.add(languageData.id);
                }
                notifyDataSetChanged();
            }
        });
    }


}

