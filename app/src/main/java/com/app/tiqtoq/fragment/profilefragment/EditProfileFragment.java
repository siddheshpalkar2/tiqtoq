package com.app.tiqtoq.fragment.profilefragment;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;

import com.app.tiqtoq.R;
import com.app.tiqtoq.adapter.StateSpinnerAdapter;
import com.app.tiqtoq.databinding.EditProfileFragmentBinding;
import com.app.tiqtoq.fragment.BaseFragment;
import com.app.tiqtoq.model.BaseApiData;
import com.app.tiqtoq.model.ProfileData;
import com.app.tiqtoq.model.StateData;
import com.app.tiqtoq.network.CommonInterfaces;
import com.app.tiqtoq.network.RestApiManager;
import com.avatarfirst.avatargenlib.AvatarConstants;
import com.avatarfirst.avatargenlib.AvatarGenerator;
import com.bumptech.glide.Glide;
import com.bumptech.glide.request.RequestOptions;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

import static android.app.Activity.RESULT_OK;

public class EditProfileFragment extends BaseFragment {

    Map<String, String> requestParam = new HashMap<>();
    private static final int PICK_IMAGE = 100;
    Uri imageUri;

    ProfileData user;
    ArrayList<StateData.Data> stateDataList;
    EditProfileFragmentBinding binding;

    EditProfileFragment(ProfileData user) {
        this.user = user;
    }

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        binding = DataBindingUtil.inflate(inflater, R.layout.edit_profile_fragment, container, false);
        View view = binding.getRoot();
        iniComponents();
        getData();
        return view;
    }

    void getData() {
        setProgressDialogVisibility(true);
        RestApiManager.getState(new CommonInterfaces.StateDelegate() {
            @Override
            public void StateSuccess(StateData stateData) {
                setProgressDialogVisibility(false);
                if (null != stateData && null != stateData.data) {
                    StateData.Data data = new StateData.Data();
                    data.id = -1;
                    data.title = "Select State";
                    stateData.data.add(0, data);
                    stateDataList = stateData.data;
                    StateSpinnerAdapter stateSpinnerAdapter = new StateSpinnerAdapter(getContext(), R.layout.spinner_item, stateData.data);
                    binding.state.setAdapter(stateSpinnerAdapter);
                    int selectedIndex = stateSpinnerAdapter.getSelectedIdPosition(user.data.stateId);
                    if (selectedIndex != -1) {
                        binding.state.setSelection(selectedIndex);
                    } else {
                        binding.state.setSelection(0);
                    }
                }
            }

            @Override
            public void StateFailure(String error) {
                setProgressDialogVisibility(false);
            }
        });
    }

    void iniComponents() {
        binding.backImg.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                getActivity().getSupportFragmentManager().popBackStackImmediate();
            }
        });

        binding.profileName.setText(user.data.tiqtoqId);
        binding.tiqtoqId.setText(user.data.tiqtoqId);
        binding.dateBirth.setText(user.data.dateOfBirth);
        binding.bio.setText(user.data.biography);

        binding.camera.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                openGallery();
            }
        });

        if (!TextUtils.isEmpty(user.data.userPicture)) {
            RequestOptions options = new RequestOptions()
                    .centerCrop()
                    .placeholder(AvatarGenerator.Companion.avatarImage(getActivity(), 200, AvatarConstants.Companion.getCIRCLE(), user.data.tiqtoqId))
                    .error(AvatarGenerator.Companion.avatarImage(getActivity(), 200, AvatarConstants.Companion.getCIRCLE(), user.data.tiqtoqId));
            Glide.with(getActivity()).load(user.data.userPicture).apply(options).into(binding.profileImage);

        } else {
            binding.profileImage.setImageDrawable(AvatarGenerator.Companion.avatarImage(getActivity(), 200, AvatarConstants.Companion.getCIRCLE(), user.data.tiqtoqId));
        }

        switch (user.data.gender) {
            case "F":
                binding.radioFemale.setChecked(true);
                break;

            case "M":
                binding.radioMale.setChecked(true);
                break;

            case "O":
                binding.radioOther.setChecked(true);
                break;
        }


        binding.saveText.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (validInput()) {
                    setProgressDialogVisibility(true);
                    RestApiManager.saveProfile(requestParam, new CommonInterfaces.SaveProfileDelegate() {
                        @Override
                        public void SaveProfileSuccess(BaseApiData baseApiData) {
                            setProgressDialogVisibility(false);
                            Toast.makeText(getContext(), "Profile Saved", Toast.LENGTH_SHORT).show();
                        }

                        @Override
                        public void SaveProfileFailure(String error) {
                            setProgressDialogVisibility(false);
                            Toast.makeText(getContext(), error, Toast.LENGTH_SHORT).show();
                        }
                    });
                }
            }
        });
    }

    String getGenderText() {
        if (binding.radioMale.isChecked()) {
            return "M";
        } else if (binding.radioFemale.isChecked()) {
            return "F";
        } else if (binding.radioOther.isChecked()) {
            return "O";
        }
        return "";
    }

    boolean validInput() {
        boolean result = false;
        String profileName = binding.profileName.getText().toString();
        String tiqtoqId = binding.tiqtoqId.getText().toString();
        String birthday = binding.dateBirth.getText().toString();
        String gender = getGenderText();
        long state = stateDataList != null ? stateDataList.get(binding.state.getSelectedItemPosition()).id : -1;
        String bio = binding.bio.getText().toString();

        if (!TextUtils.isEmpty(profileName)
                && !TextUtils.isEmpty(tiqtoqId)
                && !TextUtils.isEmpty(birthday)
                && !TextUtils.isEmpty(gender)
                && !TextUtils.isEmpty(bio)) {
            result = true;
            requestParam.clear();
            requestParam.put("full_name", profileName);
            requestParam.put("tiqtoq_id", tiqtoqId);
            requestParam.put("date_of_birth", birthday);
            requestParam.put("gender", gender);
            requestParam.put("biography", bio);
            if (state != -1) {
                requestParam.put("state_id", String.valueOf(state));
            }
        }


        return result;
    }

    private void openGallery() {
        Intent gallery = new Intent(Intent.ACTION_PICK, MediaStore.Images.Media.INTERNAL_CONTENT_URI);
        startActivityForResult(gallery, PICK_IMAGE);
    }


    @Override
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        if (resultCode == RESULT_OK && requestCode == PICK_IMAGE) {
            imageUri = data.getData();
            binding.profileImage.setImageURI(imageUri);
        }
    }
}
