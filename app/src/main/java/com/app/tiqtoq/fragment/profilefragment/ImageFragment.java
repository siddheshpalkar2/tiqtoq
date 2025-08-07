package com.app.tiqtoq.fragment.profilefragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.app.tiqtoq.R;

public class ImageFragment extends Fragment {

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.my_image_fragment, container, false);
        iniComponents(view);
        return view;
    }


    void iniComponents(View view) {
        RecyclerView recyclerView = view.findViewById(R.id.image_recyclerview);
        recyclerView.setLayoutManager(new GridLayoutManager(getContext(), 4));
        //  recyclerView.setAdapter(new ProfileImageAdapter(getActivity(), null));
    }

}
