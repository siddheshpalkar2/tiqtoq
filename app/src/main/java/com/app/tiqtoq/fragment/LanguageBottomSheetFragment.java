package com.app.tiqtoq.fragment;


import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatButton;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.app.tiqtoq.R;
import com.app.tiqtoq.adapter.LanguageAdapter;
import com.app.tiqtoq.databinding.BottomsheetLanguagesBinding;
import com.app.tiqtoq.model.LanguageApiData;
import com.app.tiqtoq.model.SaveLanguageData;
import com.app.tiqtoq.network.CommonInterfaces;
import com.app.tiqtoq.network.RestApiManager;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;

import java.util.HashMap;
import java.util.Map;

public class LanguageBottomSheetFragment extends BottomSheetDialogFragment {
    BottomsheetLanguagesBinding bottomsheetLanguagesBinding;
    RecyclerView recylerSlectlanguage;
    LanguageAdapter categoryAdapter;
    Map<String, String> requestParams = new HashMap<>();
    ViewGroup loadingLayout;
    AppCompatButton btndone;
//    AppCompatImageView iv_closeDialog;
//     NavigationView nav_view;


    private Context context;

    //public constructor
    public LanguageBottomSheetFragment() {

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
        return new BottomSheetDialog(requireContext(), getTheme());  //set your created theme here

    }


    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
    }

    void getDataFromApi() {
        setProgressDialogVisibility(true);
        RestApiManager.getLanguages(new CommonInterfaces.LanguageDelegate() {
            @Override
            public void languageSuccess(LanguageApiData languageApiData) {
                setProgressDialogVisibility(false);
                if (null != languageApiData && null != languageApiData.data && languageApiData.data.size() > 0) {
                    categoryAdapter = new LanguageAdapter(getActivity(), languageApiData.data);
                    GridLayoutManager gridLayoutManager = new GridLayoutManager(getActivity(), 3, RecyclerView.VERTICAL, false);
                    recylerSlectlanguage.setLayoutManager(gridLayoutManager);
                    //   staggeredGridLayoutManager.setGapStrategy(GAP_HANDLING_MOVE_ITEMS_BETWEEN_SPANS);
                    //  recylerSlectlanguage.setLayoutManager(staggeredGridLayoutManager);

                    recylerSlectlanguage.setAdapter(categoryAdapter);
                    categoryAdapter.notifyDataSetChanged();
                }
            }

            @Override
            public void languageFailure(String error) {
                setProgressDialogVisibility(false);
            }
        });
    }

    public void setProgressDialogVisibility(boolean visibility) {
        if (null != loadingLayout) {
            loadingLayout.setVisibility(visibility ? View.VISIBLE : View.GONE);
        }
    }

    @Override
    public void setupDialog(@NonNull Dialog dialog, int style) {
        super.setupDialog(dialog, style);

        View contentView = View.inflate(getContext(), R.layout.bottomsheet_languages, null);
        context = contentView.getContext();
        dialog.setContentView(contentView);
        recylerSlectlanguage = (RecyclerView) contentView.findViewById(R.id.recylerSlectlanguage);
        btndone = (AppCompatButton) contentView.findViewById(R.id.btndone);
        loadingLayout = contentView.findViewById(R.id.loading_layout);
        //tv_title.setText(getString(R.string.app_name)); R.style.AppBottomSheetDialogTheme

        DisplayMetrics displayMetrics = getActivity().getResources().getDisplayMetrics();
        int width = displayMetrics.widthPixels;
        int height = displayMetrics.heightPixels;
        int maxHeight = (int) (height * 0.65); //custom height of bottom sheet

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
                        case BottomSheetBehavior.STATE_EXPANDED: {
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
        btndone.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (validateInput()) {
                    setProgressDialogVisibility(true);
                    RestApiManager.saveLanguages(requestParams, new CommonInterfaces.SaveLanguageDelegate() {
                        @Override
                        public void saveLanguageSuccess(SaveLanguageData saveLanguageData) {
                            setProgressDialogVisibility(false);
                            dismiss();
                        }

                        @Override
                        public void saveLanguageFailure(String error) {
                            setProgressDialogVisibility(false);
                        }
                    });
                }
            }
        });

        getDataFromApi();
    }


    @Override
    public void onDestroyView() {
        super.onDestroyView();
    }


    boolean validateInput() {
        requestParams.clear();
        if (null != categoryAdapter && categoryAdapter.getSelectedLanguageIds().size() > 0) {
            String idsString = categoryAdapter.getSelectedLanguageIds().toString();
            idsString = idsString.replace("[", "");
            idsString = idsString.replace("]", "");
            requestParams.put("language_ids", idsString);
            return true;
        }
        Toast.makeText(getActivity(), "Please select languages !", Toast.LENGTH_SHORT).show();
        return false;
    }
}
