package com.app.tiqtoq.activity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import androidx.databinding.DataBindingUtil;
import androidx.recyclerview.widget.GridLayoutManager;

import com.app.tiqtoq.R;
import com.app.tiqtoq.adapter.CategoryAdapter;
import com.app.tiqtoq.baseactivity.BaseActivity;
import com.app.tiqtoq.databinding.ActivitySelectCategoryBinding;
import com.app.tiqtoq.model.CategoryData;
import com.app.tiqtoq.model.SaveCategoryData;
import com.app.tiqtoq.network.CommonInterfaces;
import com.app.tiqtoq.network.RestApiManager;

import java.util.HashMap;
import java.util.Map;

import static com.app.tiqtoq.activity.DashBoardActivity.SHOW_WELCOME_SCREEN;


public class SelectCategoryActivity extends BaseActivity {

    ActivitySelectCategoryBinding binding;
    CategoryAdapter categoryAdapter;
    Map<String, String> requestParams = new HashMap<>();


    @Override
    protected void onResume() {
        super.onResume();
        getCategoryData();
    }

    void getCategoryData() {
        setProgressDialogVisibility(true);
        RestApiManager.getCategory(new CommonInterfaces.GetCategoryDelegate() {
            @Override
            public void categorySuccess(CategoryData categoryData) {
                setProgressDialogVisibility(false);
                categoryAdapter = new CategoryAdapter(SelectCategoryActivity.this, new CategoryAdapter.DataChangeCallBack() {
                    @Override
                    public void onDataChange(int count) {
                        binding.doneLinearLayout.setBackgroundResource(count > 0 ? R.drawable.button_background : R.drawable.silver_back_btn);
                    }
                }, categoryData.categoryDataList);
                binding.categoryRecyclerView.setAdapter(categoryAdapter);

            }

            @Override
            public void categoryFailure(String error) {
                setProgressDialogVisibility(false);
            }
        });
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        hideStatusBar();
        binding = DataBindingUtil.setContentView(this, R.layout.activity_select_category);

        binding.selectAll.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (null != categoryAdapter) {
                    categoryAdapter.selectAll();
                }
            }
        });

        binding.doneLinearLayout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                if (validateInput()) {
                    setProgressDialogVisibility(true);
                    RestApiManager.saveCategory(requestParams, new CommonInterfaces.SaveCategoryDelegate() {
                        @Override
                        public void categorySuccess(SaveCategoryData saveCategoryData) {
                            setProgressDialogVisibility(false);
                            Intent i = new Intent(SelectCategoryActivity.this, DashBoardActivity.class);
                            i.putExtra(SHOW_WELCOME_SCREEN, true);
                            i.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                            startActivity(i);
                        }

                        @Override
                        public void categoryFailure(String error) {
                            setProgressDialogVisibility(false);
                            Toast.makeText(getApplicationContext(), error, Toast.LENGTH_LONG).show();
                        }
                    });

                } else {
                    Toast.makeText(getApplicationContext(), "Please select category first !", Toast.LENGTH_LONG).show();
                }
            }
        });


        binding.skipLinearLayout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i = new Intent(SelectCategoryActivity.this, DashBoardActivity.class);
                i.putExtra(SHOW_WELCOME_SCREEN, true);
                i.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                startActivity(i);
            }
        });

        binding.backImageView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });

        binding.categoryRecyclerView.setLayoutManager(new GridLayoutManager(this, 2));

    }

    private boolean validateInput() {
        requestParams.clear();
        boolean result = true;
        if (null != binding.categoryRecyclerView) {
            CategoryAdapter categoryAdapter = (CategoryAdapter) binding.categoryRecyclerView.getAdapter();
            if (null == categoryAdapter || null == categoryAdapter.getSelectedIdList() || categoryAdapter.getSelectedIdList().size() == 0) {
                result = false;
            } else {
                String requestValue = categoryAdapter.getSelectedIdList().toString().replace("[", "");
                requestValue = requestValue.replace("]", "");
                requestParams.put("category_ids", requestValue);
            }
        }
        return result;
    }
}