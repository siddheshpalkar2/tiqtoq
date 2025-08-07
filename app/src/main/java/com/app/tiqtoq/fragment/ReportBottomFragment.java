package com.app.tiqtoq.fragment;

import android.app.Dialog;
import android.content.Context;
import android.graphics.Color;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.Gravity;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.app.tiqtoq.R;
import com.app.tiqtoq.adapter.ReportAdapter;
import com.app.tiqtoq.databinding.BottomsheetLanguagesBinding;
import com.app.tiqtoq.model.BaseApiData;
import com.app.tiqtoq.model.ReportData;
import com.app.tiqtoq.network.CommonInterfaces;
import com.app.tiqtoq.network.RestApiManager;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class ReportBottomFragment extends BottomSheetDialogFragment implements ReportAdapter.onRadioButtonClick {
    BottomsheetLanguagesBinding bottomsheetLanguagesBinding;
    ArrayList<ReportData.Data> reportData;
    RecyclerView recylerReport;
    ProgressBar progressBar;
    long mediaId;
//    AppCompatButton btndone;
//    AppCompatImageView iv_closeDialog;
//     NavigationView nav_view;


    private Context context;

    //public constructor
    public ReportBottomFragment() {

    }

    public ReportBottomFragment(ArrayList<ReportData.Data> reportData, long mediaId) {
        this.reportData = reportData;
        this.mediaId = mediaId;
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


    @Override
    public void setupDialog(@NonNull Dialog dialog, int style) {
        super.setupDialog(dialog, style);

        View contentView = View.inflate(getContext(), R.layout.bottomsheet_report, null);
        context = contentView.getContext();
        dialog.setContentView(contentView);
        recylerReport = (RecyclerView) contentView.findViewById(R.id.recylerReport);
        progressBar = contentView.findViewById(R.id.loader);
        //     btndone=(AppCompatButton) contentView.findViewById(R.id.btndone);
        //tv_title.setText(getString(R.string.app_name)); R.style.AppBottomSheetDialogTheme

        DisplayMetrics displayMetrics = getActivity().getResources().getDisplayMetrics();
        int width = displayMetrics.widthPixels;
        int height = displayMetrics.heightPixels;
        int maxHeight = (int) (height * 0.40); //custom height of bottom sheet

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
//        btndone.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View view) {
//                dismiss();
//            }
//        });

        ReportAdapter categoryAdapter = new ReportAdapter(getActivity(), reportData, this);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getActivity());
//        LinearLayoutCompat myRoot = (LinearLayoutCompat) contentView.findViewById(R.id.layoutdynamic);
//        for(int i=0;i<categoryBeans.size();i++) {
//            CategoryBean  categoryBean=categoryBeans.get(i);
//            LinearLayout a = new LinearLayout(getActivity());
//            a.setOrientation(LinearLayout.HORIZONTAL);
//            AppCompatTextView appCompatTextView = new AppCompatTextView(getActivity());
//            AppCompatTextView appCompatTextView2 = new AppCompatTextView(getActivity());
//            AppCompatTextView appCompatTextView3 = new AppCompatTextView(getActivity());
//
//           // appCompatTextView.setId(i);
//            //appCompatTextView.setLayoutParams();
//            appCompatTextView.setText(categoryBean.getTitle());
//            appCompatTextView2.setText(categoryBean.getTitle());
//            appCompatTextView3.setText(categoryBean.getTitle());
//            a.addView(appCompatTextView);
//            a.addView(appCompatTextView2);
//            a.addView(appCompatTextView3);
//            if(i!=0 && i%3==0) {
//                AppCompatTextView appCompatTextView4 = new AppCompatTextView(getActivity());
//                appCompatTextView4.setText(categoryBean.getTitle());
//                a.addView(appCompatTextView4);
//            }
//
//
//            myRoot.addView(a);
//        }
        // gridLayoutManager.setOrientation(GridLayoutManager.VERTICAL);
        // GridLayoutManager staggeredGridLayoutManager=new GridLayoutManager(3,StaggeredGridLayoutManager.VERTICAL);
//           gridLayoutManager.setSpanSizeLookup(new GridLayoutManager.SpanSizeLookup() {
//               @Override
//               public int getSpanSize(int position) {
//                   if (position == 0) {
//                       return 1;
//                   } else if (position % 4 == 0) {
//                       return 2;
//                   }
//                   return 1;
//               }
//           });
        recylerReport.setLayoutManager(linearLayoutManager);
        //   staggeredGridLayoutManager.setGapStrategy(GAP_HANDLING_MOVE_ITEMS_BETWEEN_SPANS);
        //  recylerSlectlanguage.setLayoutManager(staggeredGridLayoutManager);

        recylerReport.setAdapter(categoryAdapter);

    }

    void setLoaderVisibility(boolean visibility) {
        if (null != progressBar) {
            progressBar.setVisibility(visibility ? View.VISIBLE : View.GONE);
        }
    }


    @Override
    public void onDestroyView() {
        super.onDestroyView();
    }

    @Override
    public void onClick(int position) {
        setLoaderVisibility(true);
        Map<String, String> requestParam = new HashMap<>();
        requestParam.put("media_id", String.valueOf(mediaId));
        requestParam.put("report_id", String.valueOf(reportData.get(position).id));
        RestApiManager.reportMedia(requestParam, new CommonInterfaces.ReportMediaDelegate() {
            @Override
            public void ReportMediaSuccess(BaseApiData baseApiData) {
                setLoaderVisibility(false);
                dismiss();
                Toast toast = Toast.makeText(getActivity(), "Reported Successfully", Toast.LENGTH_LONG);
                toast.setGravity(Gravity.TOP | Gravity.CENTER_HORIZONTAL, 0, 150);
                View view = toast.getView();

                //To change the Background of Toast
                view.setBackground(ContextCompat.getDrawable(getActivity(), R.drawable.bgwhite8radius));
                TextView text = (TextView) view.findViewById(android.R.id.message);
                //Shadow of the Of the Text Color
                text.setShadowLayer(18, 0, 0, Color.TRANSPARENT);
                text.setTextColor(Color.BLACK);
                toast.show();
            }

            @Override
            public void ReportMediaFailure(String error) {
                setLoaderVisibility(false);
            }
        });
    }
}

