package com.app.tiqtoq.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.app.tiqtoq.R;
import com.app.tiqtoq.bean.CategoryBean;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;


public class CategoryAdapter extends RecyclerView.Adapter<CategoryAdapter.ViewHolder> {
    Map<String, Integer> imageMap = new HashMap<>();
    Map<String, Integer> imageSelectedMap = new HashMap<>();

    void iniImages() {
        imageMap.clear();
        imageMap.put("automobile", R.drawable.automobile);
        imageMap.put("beauty", R.drawable.beauty);
        imageMap.put("cooking", R.drawable.cooking);
        imageMap.put("fitness", R.drawable.fitness);
        imageMap.put("motivation", R.drawable.motivation);
        imageMap.put("music", R.drawable.music);
        imageMap.put("news", R.drawable.news);
        imageMap.put("sports", R.drawable.sports);
        imageMap.put("style", R.drawable.style);
        imageMap.put("travel", R.drawable.travel);
    }

    void iniSelectedImages() {
        imageSelectedMap.clear();
        imageSelectedMap.put("automobile", R.drawable.automobile_selected);
        imageSelectedMap.put("beauty", R.drawable.beauty_selected);
        imageSelectedMap.put("cooking", R.drawable.cooking_selected);
        imageSelectedMap.put("fitness", R.drawable.fitness_selected);
        imageSelectedMap.put("motivation", R.drawable.motivation_selected);
        imageSelectedMap.put("music", R.drawable.music_selected);
        imageSelectedMap.put("news", R.drawable.news_selected);
        imageSelectedMap.put("sports", R.drawable.sports_selected);
        imageSelectedMap.put("style", R.drawable.style_selected);
        imageSelectedMap.put("travel", R.drawable.travel_selected);
    }

    public void selectAll() {
        if (null != this.categoryList & this.categoryList.size() > 0) {
            for (int i = 0; i < categoryList.size(); i++) {
                this.categoryList.get(i).isSelected = true;
                selectedIdList.add(this.categoryList.get(i).getId());
            }
        }
        notifyDataSetChanged();
    }

    public interface DataChangeCallBack {
        void onDataChange(int count);
    }

    Context context;
    private ArrayList<CategoryBean> categoryList;
    private ArrayList<Long> selectedIdList = new ArrayList<>();
    DataChangeCallBack dataChangeCallBack;

    public CategoryAdapter(Context context, DataChangeCallBack dataChangeCallBack, ArrayList<CategoryBean> categoryList) {
        iniImages();
        iniSelectedImages();
        this.context = context;
        this.dataChangeCallBack = dataChangeCallBack;
        this.categoryList = categoryList;
    }

    public ArrayList<Long> getSelectedIdList() {
        return selectedIdList;
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        private TextView titleTextView;
        private ImageView backImage;

        public ViewHolder(View view) {
            super(view);
            this.titleTextView = itemView.findViewById(R.id.titleTextView);
            this.backImage = itemView.findViewById(R.id.back_picture);

        }
    }

    @Override
    public int getItemCount() {
        return categoryList.size();
    }

    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View itemView = LayoutInflater.from(parent.getContext()).inflate(R.layout.row_category, parent, false);

        return new ViewHolder(itemView);
    }

    @Override
    public void onBindViewHolder(final ViewHolder holder, final int position) {
        final CategoryBean categoryBean = categoryList.get(position);
        holder.titleTextView.setText(categoryBean.getTitle());


//        if (!TextUtils.isEmpty(categoryBean.picture)) {
//            GlideToVectorYou
//                    .init()
//                    .with(context)
//                    .withListener(new GlideToVectorYouListener() {
//                        @Override
//                        public void onLoadFailed() {
//                            //  Toast.makeText(context, "Load failed", Toast.LENGTH_SHORT).show();
//                        }
//
//                        @Override
//                        public void onResourceReady() {
//                            //  Toast.makeText(context, "Image ready", Toast.LENGTH_SHORT).show();
//                        }
//                    })
//                    .setPlaceHolder(R.color.transperent, R.color.transperent)
//                    .load(Uri.parse(categoryBean.isSelected() ? categoryBean.selectedPicture : categoryBean.picture), holder.backImage);
//        }

        if (categoryBean.isSelected()) {
            if (imageSelectedMap.get(categoryBean.getTitle().toLowerCase()) != null) {
                holder.backImage.setImageResource(imageSelectedMap.get(categoryBean.getTitle().toLowerCase()));
            }
        } else {
            if (imageMap.get(categoryBean.getTitle().toLowerCase()) != null) {
                holder.backImage.setImageResource(imageMap.get(categoryBean.getTitle().toLowerCase()));
            }
        }


        holder.backImage.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (categoryBean.isSelected()) {
                    selectedIdList.remove(categoryBean.getId());
                    categoryBean.setSelected(false);
                } else {
                    selectedIdList.add(categoryBean.getId());
                    categoryBean.setSelected(true);
                }
                notifyDataSetChanged();
                if (null != dataChangeCallBack) {
                    dataChangeCallBack.onDataChange(selectedIdList.size());
                }
            }
        });
    }


}
