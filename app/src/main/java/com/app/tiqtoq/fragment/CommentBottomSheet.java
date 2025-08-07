package com.app.tiqtoq.fragment;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.app.tiqtoq.R;
import com.app.tiqtoq.adapter.CommentAdapter;
import com.app.tiqtoq.model.BaseApiData;
import com.app.tiqtoq.model.CommentApiData;
import com.app.tiqtoq.model.SaveCommentData;
import com.app.tiqtoq.model.VideoData;
import com.app.tiqtoq.network.CommonInterfaces;
import com.app.tiqtoq.network.RestApiManager;
import com.app.tiqtoq.util.SharedPref;
import com.avatarfirst.avatargenlib.AvatarConstants;
import com.avatarfirst.avatargenlib.AvatarGenerator;
import com.bumptech.glide.Glide;
import com.bumptech.glide.request.RequestOptions;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;

import java.util.HashMap;
import java.util.Map;

import static com.google.android.material.bottomsheet.BottomSheetBehavior.STATE_EXPANDED;

public class CommentBottomSheet extends BottomSheetDialogFragment {
    RecyclerView recylerSlectlanguage;
    CommentAdapter categoryAdapter;
    EditText commentEditText;
    AppCompatTextView txtSend;
    TextView totalComment, userName, description, followText;
    ViewGroup baseContainer;
    ImageView userImage;
    ProgressBar progressBar;
    VideoData videoData;

//    AppCompatImageView iv_closeDialog;
//     NavigationView nav_view;


    private Context context;

    //public constructor
    public CommentBottomSheet() {
    }

    public CommentBottomSheet(VideoData videoData) {
        this.videoData = videoData;
    }

    //create custom theme for your bottom sheet modal
    @Override
    public int getTheme() {
        //return super.getTheme();
        return R.style.AppBottomSheetDialogTheme;
    }


    @Override
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        //return super.onCreateDialog(savedInstanceState);
        BottomSheetDialog bottomSheetDialog = new BottomSheetDialog(requireContext(), getTheme());  //set your created theme here


        return bottomSheetDialog;

    }


    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
    }


    @Override
    public void setupDialog(@NonNull Dialog dialog, int style) {
        super.setupDialog(dialog, style);

        View contentView = View.inflate(getContext(), R.layout.comment_bottomsheet, null);
        getDialog().getWindow().setSoftInputMode(WindowManager.LayoutParams.SOFT_INPUT_ADJUST_RESIZE);
        context = contentView.getContext();
        dialog.setContentView(contentView);
        totalComment = contentView.findViewById(R.id.total_comment);
        baseContainer = contentView.findViewById(R.id.base_container);
        userName = contentView.findViewById(R.id.user_name);
        description = contentView.findViewById(R.id.description);
        userImage = contentView.findViewById(R.id.user_image);
        recylerSlectlanguage = (RecyclerView) contentView.findViewById(R.id.recylerSlectlanguage);
        txtSend = (AppCompatTextView) contentView.findViewById(R.id.txtSend);
        commentEditText = contentView.findViewById(R.id.comment_edit_text);
        followText = contentView.findViewById(R.id.follow_text);
        progressBar = contentView.findViewById(R.id.loader);
        //tv_title.setText(getString(R.string.app_name)); R.style.AppBottomSheetDialogTheme

        if (null != videoData && null != videoData.user) {
            followText.setText(videoData.user.follow ? "Following" : "Follow");
            userName.setText(videoData.user.tiqToqId);
            description.setText(videoData.description);
            if (!TextUtils.isEmpty(videoData.user.userPicture)) {
                RequestOptions options = new RequestOptions()
                        .centerCrop()
                        .placeholder(AvatarGenerator.Companion.avatarImage(context, 200, AvatarConstants.Companion.getCIRCLE(), videoData.user.tiqToqId))
                        .error(AvatarGenerator.Companion.avatarImage(context, 200, AvatarConstants.Companion.getCIRCLE(), videoData.user.tiqToqId));
                Glide.with(context).load(videoData.user.userPicture).apply(options).into(userImage);
            }
        }

        followText.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                followUnfollowClick();
            }
        });

        DisplayMetrics displayMetrics = getActivity().getResources().getDisplayMetrics();
        int width = displayMetrics.widthPixels;
        int height = displayMetrics.heightPixels;
        int maxHeight = (int) (height * 8); //custom height of bottom sheet(int)((height / displayMetrics.density)*2);//

        CoordinatorLayout.LayoutParams params = (CoordinatorLayout.LayoutParams) ((View) contentView.getParent()).getLayoutParams();
        CoordinatorLayout.Behavior behavior = params.getBehavior();
        ((BottomSheetBehavior) behavior).setPeekHeight(maxHeight);  //changed default peek height of bottom sheet

        if (behavior != null && behavior instanceof BottomSheetBehavior) {
            ((BottomSheetBehavior) behavior).setBottomSheetCallback(new BottomSheetBehavior.BottomSheetCallback() {

                @Override
                public void onStateChanged(@NonNull View bottomSheet, int newState) {
                    String state = "";
                    switch (newState) {
                        case BottomSheetBehavior.STATE_DRAGGING: {
                            //imgBtnClose.setVisibility(View.INVISIBLE);
                            //  iv_closeDialog.setVisibility(View.GONE);
                            state = "DRAGGING";
                            break;
                        }
                        case BottomSheetBehavior.STATE_SETTLING: {
                            // imgBtnClose.setVisibility(View.INVISIBLE);
                            // iv_closeDialog.setVisibility(View.GONE);
                            state = "SETTLING";
                            break;
                        }
                        case STATE_EXPANDED: {
                            // imgBtnClose.setVisibility(View.VISIBLE);
                            // iv_closeDialog.setVisibility(View.VISIBLE);
                            state = "EXPANDED";
                            break;
                        }
                        case BottomSheetBehavior.STATE_COLLAPSED: {
                            //imgBtnClose.setVisibility(View.INVISIBLE);
                            //iv_closeDialog.setVisibility(View.GONE);
                            state = "COLLAPSED";
                            break;
                        }
                        case BottomSheetBehavior.STATE_HIDDEN: {
                            // imgBtnClose.setVisibility(View.INVISIBLE);
                            // iv_closeDialog.setVisibility(View.GONE);
                            dismiss();
                            state = "HIDDEN";
                            break;
                        }
                    }
                    Log.i("BottomSheetFrag", "onStateChanged: " + state);
                }

                @Override
                public void onSlide(@NonNull View bottomSheet, float slideOffset) {
                }
            });
        }

        Map<String, String> requestParams = new HashMap<>();
        requestParams.put("media_id", String.valueOf(videoData.id));
        setLoaderVisibility(true);
        RestApiManager.getVideoComments(requestParams, new CommonInterfaces.CommentVideoDelegate() {
            @Override
            public void CommentVideoSuccess(CommentApiData commentApiData) {
                setLoaderVisibility(false);
                if (null != commentApiData && null != commentApiData.commentDataArrayList) {
                    categoryAdapter = new CommentAdapter(commentApiData.commentDataArrayList, getActivity());
                    LinearLayoutManager gridLayoutManager = new LinearLayoutManager(getActivity());
                    recylerSlectlanguage.setLayoutManager(gridLayoutManager);
                    //   staggeredGridLayoutManager.setGapStrategy(GAP_HANDLING_MOVE_ITEMS_BETWEEN_SPANS);
                    //  recylerSlectlanguage.setLayoutManager(staggeredGridLayoutManager);
                    recylerSlectlanguage.setAdapter(categoryAdapter);

                    String text = categoryAdapter.getItemCount() + " Comments";
                    totalComment.setText(text);
                }
            }

            @Override
            public void CommentVideoFailure(String error) {
                setLoaderVisibility(false);
            }
        });

        txtSend.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (TextUtils.isEmpty(SharedPref.getPrefsHelper().getAuth())) {
                    LoginBottomSheet loginBottomSheet = new LoginBottomSheet();
                    loginBottomSheet.show(getActivity().getSupportFragmentManager(), loginBottomSheet.getTag());
                } else {
                    if (commentEditText.getText().toString().trim().length() > 0) {
                        Map<String, String> requestParams = new HashMap<>();
                        requestParams.put("media_id", String.valueOf(videoData.id));
                        requestParams.put("comment", commentEditText.getText().toString());
                        setLoaderVisibility(true);
                        RestApiManager.saveComment(requestParams, new CommonInterfaces.SaveCommentDelegate() {
                            @Override
                            public void SaveCommentSuccess(SaveCommentData saveCommentData) {
                                if (saveCommentData != null && saveCommentData.commentData != null) {
                                    if (categoryAdapter != null) {
                                        categoryAdapter.addDataItem(saveCommentData.commentData);
                                    }
                                }

                                setLoaderVisibility(false);
                                commentEditText.setText("");
                                Toast.makeText(getContext(), "Comment Posted", Toast.LENGTH_SHORT).show();
                            }

                            @Override
                            public void SaveCommentFailure(String error) {
                                setLoaderVisibility(false);
                            }
                        });
                    } else {
                        Toast.makeText(getActivity(), "Please enter comment first", Toast.LENGTH_SHORT).show();
                    }
                }

            }
        });
    }


    @Override
    public void onDestroyView() {
        super.onDestroyView();
    }

    void setLoaderVisibility(boolean visibility) {

        if (null != baseContainer) {
            baseContainer.setVisibility(!visibility ? View.VISIBLE : View.GONE);
        }
        if (null != progressBar) {
            progressBar.setVisibility(visibility ? View.VISIBLE : View.GONE);
        }
    }

    void followUnfollowClick() {
        if (TextUtils.isEmpty(SharedPref.getPrefsHelper().getAuth())) {
            LoginBottomSheet loginBottomSheet = new LoginBottomSheet();
            loginBottomSheet.show(getActivity().getSupportFragmentManager(), loginBottomSheet.getTag());
        } else {
            Map<String, String> requestParams = new HashMap<>();
            requestParams.put("follow_id", String.valueOf(videoData.user.id));
            requestParams.put("type", videoData.user.follow ? "U" : "F");
            videoData.user.follow = !videoData.user.follow;
            followText.setText(videoData.user.follow ? "Following" : "Follow");
            RestApiManager.followUnfollow(requestParams, new CommonInterfaces.FollowUnfollowDelegate() {
                @Override
                public void FollowUnfollowSuccess(BaseApiData baseApiData) {

                }

                @Override
                public void FollowUnfollowFailure(String error) {
                    videoData.user.follow = !videoData.user.follow;
                    followText.setText(videoData.user.follow ? "Following" : "Follow");
                }
            });
        }
    }

}

