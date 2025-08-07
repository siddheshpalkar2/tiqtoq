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
import com.app.tiqtoq.adapter.ProfileVideoAdapter;
import com.app.tiqtoq.model.ProfileMediaData;
import com.app.tiqtoq.model.ProfileVideoData;
import com.app.tiqtoq.network.CommonInterfaces;
import com.app.tiqtoq.network.RestApiManager;

import java.util.ArrayList;


public class VideoFragment extends Fragment {
    ArrayList<ProfileVideoData> videos;
    ProfileVideoAdapter profileVideoAdapter;

    public VideoFragment(long userId) {
        getData(userId);
    }

    void getData(long userId) {
        RestApiManager.getProfileInfoVideo(userId, new CommonInterfaces.ProfileInfoVideoDelegate() {
            @Override
            public void ProfileInfoVideoSuccess(ProfileMediaData profileMediaData) {
                //  setProgressDialogVisibility(false);
                if (null != profileMediaData && null != profileMediaData.data) {
                    videos = profileMediaData.data;
                    if (null != profileVideoAdapter) {
                        profileVideoAdapter.setData(profileMediaData.data);
                        profileVideoAdapter.notifyDataSetChanged();
                    }
                }

            }

            @Override
            public void ProfileInfoVideoFailure(String error) {
                // setProgressDialogVisibility(false);
            }
        });
    }

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.my_video_fragment, container, false);
        iniComponents(view);
        return view;
    }

    void iniComponents(View view) {
        RecyclerView recyclerView = view.findViewById(R.id.video_recyclerview);
        recyclerView.setLayoutManager(new GridLayoutManager(getContext(), 3));
        profileVideoAdapter = new ProfileVideoAdapter(getActivity(), videos);
        recyclerView.setAdapter(profileVideoAdapter);
    }

}
