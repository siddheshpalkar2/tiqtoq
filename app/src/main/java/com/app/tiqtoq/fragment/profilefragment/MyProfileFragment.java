package com.app.tiqtoq.fragment.profilefragment;

import android.app.ProgressDialog;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.fragment.app.Fragment;
import androidx.viewpager.widget.ViewPager;

import com.app.tiqtoq.R;
import com.app.tiqtoq.adapter.TabAdapter;
import com.app.tiqtoq.databinding.MyProfileFragmentBinding;
import com.app.tiqtoq.fragment.LoginBottomSheet;
import com.app.tiqtoq.fragment.SettingsFragment;
import com.app.tiqtoq.model.BaseApiData;
import com.app.tiqtoq.model.ProfileData;
import com.app.tiqtoq.network.CommonInterfaces;
import com.app.tiqtoq.network.RestApiManager;
import com.app.tiqtoq.util.Functions;
import com.app.tiqtoq.util.SharedPref;
import com.avatarfirst.avatargenlib.AvatarConstants;
import com.avatarfirst.avatargenlib.AvatarGenerator;
import com.bumptech.glide.Glide;
import com.bumptech.glide.request.RequestOptions;
import com.google.android.material.tabs.TabLayout;

import java.util.HashMap;
import java.util.Map;

public class MyProfileFragment extends Fragment {

    MyProfileFragmentBinding binding;
    TabAdapter adapter;
    ProgressDialog mProgressDialog;

    long userId;
    ProfileData userProfileData;
    boolean loginProfile = false;

    public MyProfileFragment(long id, boolean loginProfile) {
        this.userId = id;
        this.loginProfile = loginProfile;
    }

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        binding = DataBindingUtil.inflate(inflater, R.layout.my_profile_fragment, container, false);
        View view = binding.getRoot();
        iniComponents();
        getData();
        return view;
    }


    void getData() {
        setProgressDialogVisibility(true);
        if (userId < 0) {
            userId = SharedPref.getPrefsHelper().getUserId();
        }
        Map<String, String> requestParams = new HashMap<>();
        requestParams.put("user_id", String.valueOf(userId));
        RestApiManager.getProfile(requestParams, new CommonInterfaces.ProfileDataDelegate() {
            @Override
            public void profileSuccess(ProfileData profileData) {
                setProgressDialogVisibility(false);
                if (null != profileData && profileData.data != null) {
                    userProfileData = profileData;
                    binding.profileName.setText(profileData.data.tiqtoqId);
                    binding.profileNameTitle.setText(profileData.data.tiqtoqId);
                    if (!TextUtils.isEmpty(profileData.data.userPicture)) {
                        RequestOptions options = new RequestOptions()
                                .centerCrop()
                                .placeholder(AvatarGenerator.Companion.avatarImage(getActivity(), 200, AvatarConstants.Companion.getCIRCLE(), profileData.data.tiqtoqId))
                                .error(AvatarGenerator.Companion.avatarImage(getActivity(), 200, AvatarConstants.Companion.getCIRCLE(), profileData.data.tiqtoqId));
                        Glide.with(getActivity()).load(profileData.data.userPicture).apply(options).into(binding.profileImage);
                    }
                    binding.bio.setText(profileData.data.biography);
                    binding.followerCount.setText(Functions.GetSuffix(String.valueOf(profileData.data.countFollower)));
                    binding.followingCount.setText(Functions.GetSuffix(String.valueOf(profileData.data.countFollowing)));
                    binding.likeCount.setText(Functions.GetSuffix(String.valueOf(profileData.data.countLikes)));
                    if (loginProfile) {
                        binding.settings.setVisibility(View.VISIBLE);
                        binding.editProfile.setText("Edit Profile");
                    } else {
                        binding.settings.setVisibility(View.GONE);
                        binding.editProfile.setText(userProfileData.data.follow ? "Following" : "Follow");
                    }
                }
            }

            @Override
            public void profileFailure(String error) {
                setProgressDialogVisibility(false);
            }
        });
    }

    void iniComponents() {
        adapter = new TabAdapter(getActivity().getSupportFragmentManager(), getContext());
        adapter.addFragment(new VideoFragment(userId));
        adapter.addFragment(new ImageFragment());
        adapter.addFragment(new LikesFragment());
        binding.viewPager.setAdapter(adapter);
        binding.tabLayout.setupWithViewPager(binding.viewPager);


        binding.editProfile.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (loginProfile) {
                    getActivity().getSupportFragmentManager().beginTransaction().
                            add(R.id.container, new EditProfileFragment(userProfileData), EditProfileFragment.class.getName()).
                            addToBackStack(EditProfileFragment.class.getName()).commit();
                } else {
                    followUnfollowClick();
                }
            }
        });

        binding.editProfileIcn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (loginProfile) {
                    getActivity().getSupportFragmentManager().beginTransaction().
                            add(R.id.container, new EditProfileFragment(userProfileData), EditProfileFragment.class.getName()).
                            addToBackStack(EditProfileFragment.class.getName()).commit();
                } else {
                    followUnfollowClick();
                }
            }
        });

        binding.viewPager.addOnPageChangeListener(new ViewPager.OnPageChangeListener() {
            @Override
            public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {
            }

            @Override
            public void onPageSelected(int position) {
                highLightCurrentTab(position); // for tab change
            }

            @Override
            public void onPageScrollStateChanged(int state) {
            }
        });
        highLightCurrentTab(0);
        binding.settings.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                addFragment();
            }
        });
    }

    void followUnfollowClick() {
        if (TextUtils.isEmpty(SharedPref.getPrefsHelper().getAuth())) {
            LoginBottomSheet loginBottomSheet = new LoginBottomSheet();
            loginBottomSheet.show(getActivity().getSupportFragmentManager(), loginBottomSheet.getTag());
        } else {
            Map<String, String> requestParams = new HashMap<>();
            requestParams.put("follow_id", String.valueOf(userProfileData.data.id));
            requestParams.put("type", userProfileData.data.follow ? "U" : "F");
            userProfileData.data.follow = !userProfileData.data.follow;
            binding.editProfile.setText(userProfileData.data.follow ? "Following" : "Follow");
            RestApiManager.followUnfollow(requestParams, new CommonInterfaces.FollowUnfollowDelegate() {
                @Override
                public void FollowUnfollowSuccess(BaseApiData baseApiData) {

                }

                @Override
                public void FollowUnfollowFailure(String error) {
                    userProfileData.data.follow = !userProfileData.data.follow;
                    binding.editProfile.setText(userProfileData.data.follow ? "Following" : "Follow");
                }
            });
        }
    }

    public void setProgressDialogVisibility(boolean visibility) {
        if (null == mProgressDialog) {
            mProgressDialog = getProgressDialog();
        }
        if (null != mProgressDialog) {
            if (visibility) {
                binding.baseContainer.setVisibility(View.INVISIBLE);
                mProgressDialog.show();
            } else {
                binding.baseContainer.setVisibility(View.VISIBLE);
                mProgressDialog.dismiss();
                mProgressDialog = null;
            }
        }
    }

    ProgressDialog getProgressDialog() {
        ProgressDialog dialog = new ProgressDialog(getActivity());
        dialog.setProgressStyle(ProgressDialog.STYLE_SPINNER);
        dialog.setTitle("Loading");
        dialog.setMessage("Loading. Please wait...");
        dialog.setIndeterminate(true);
        dialog.setCanceledOnTouchOutside(false);
        return dialog;
    }


    void addFragment() {
        getActivity().getSupportFragmentManager().beginTransaction().add(R.id.container, new SettingsFragment(), SettingsFragment.class.getName()).addToBackStack(SettingsFragment.class.getName()).commit();
    }


    private void highLightCurrentTab(int position) {
        TabLayout tabLayout = binding.tabLayout;
        for (int i = 0; i < tabLayout.getTabCount(); i++) {
            TabLayout.Tab tab = tabLayout.getTabAt(i);
            assert tab != null;
            tab.setCustomView(null);
            tab.setCustomView(adapter.getTabView(i));
        }
        TabLayout.Tab tab = tabLayout.getTabAt(position);
        assert tab != null;
        tab.setCustomView(null);
        tab.setCustomView(adapter.getSelectedTabView(position));
    }


}