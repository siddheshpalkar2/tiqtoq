package com.app.tiqtoq.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;

import androidx.annotation.NonNull;

import com.app.tiqtoq.R;
import com.app.tiqtoq.model.StateData;

import java.util.ArrayList;

public class StateSpinnerAdapter extends ArrayAdapter {
    Context context;
    ArrayList<StateData.Data> data;

    public StateSpinnerAdapter(@NonNull Context context, int resource, ArrayList<StateData.Data> data) {
        super(context, resource);
        this.context = context;
        this.data = data;
    }

    @Override
    public int getCount() {
        return data != null ? data.size() : 0;
    }

    public int getSelectedIdPosition(long id) {
        int result = -1;
        if (null != data && id != -1) {
            for (int i = 0; i < data.size(); i++) {
                if (data.get(i).id == id) {
                    result = i;
                    break;
                }
            }
        }
        return result;
    }

    public View getCustomView(int position, View convertView,
                              ViewGroup parent) {
        View layout = LayoutInflater.from(parent.getContext()).inflate(R.layout.spinner_item, parent, false);
        TextView tvLanguage = (TextView) layout
                .findViewById(R.id.state_text);
        if (data.size() > position) {
            tvLanguage.setText(data.get(position).title);
        }
        return layout;
    }

    @Override
    public View getDropDownView(int position, View convertView,
                                ViewGroup parent) {
        return getCustomView(position, convertView, parent);
    }

    // It gets a View that displays the data at the specified position
    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        return getCustomView(position, convertView, parent);
    }
}
