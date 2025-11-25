package com.slzhibo.library.ui.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.slzhibo.library.R;
import com.slzhibo.library.model.MLCityEntity;
import com.slzhibo.library.ui.view.widget.indexablerv.IndexableAdapter;

/* loaded from: classes10.dex */
public class MLCityAdapter extends IndexableAdapter<MLCityEntity> {
    private LayoutInflater mInflater;

    public MLCityAdapter(Context context) {
        this.mInflater = LayoutInflater.from(context);
    }

    @Override // com.slzhibo.library.ui.view.widget.indexablerv.IndexableAdapter
    public RecyclerView.ViewHolder onCreateTitleViewHolder(ViewGroup viewGroup) {
        return new IndexVH(this.mInflater.inflate(R.layout.fq_ml_item_list_index_city, viewGroup, false));
    }

    @Override // com.slzhibo.library.ui.view.widget.indexablerv.IndexableAdapter
    public RecyclerView.ViewHolder onCreateContentViewHolder(ViewGroup viewGroup) {
        return new ContentVH(this.mInflater.inflate(R.layout.fq_ml_item_list_city, viewGroup, false));
    }

    @Override // com.slzhibo.library.ui.view.widget.indexablerv.IndexableAdapter
    public void onBindTitleViewHolder(RecyclerView.ViewHolder viewHolder, String str) {
        ((IndexVH) viewHolder).f145tv.setText(str);
    }

    public void onBindContentViewHolder(RecyclerView.ViewHolder viewHolder, MLCityEntity mLCityEntity) {
        ((ContentVH) viewHolder).f144tv.setText(mLCityEntity.getName());
    }

    /* loaded from: classes10.dex */
    private class IndexVH extends RecyclerView.ViewHolder {

        /* renamed from: tv  reason: collision with root package name */
        TextView f145tv;

        public IndexVH(View view) {
            super(view);
            this.f145tv = (TextView) view.findViewById(R.id.tv_index);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes10.dex */
    public class ContentVH extends RecyclerView.ViewHolder {

        /* renamed from: tv  reason: collision with root package name */
        TextView f144tv;

        public ContentVH(View view) {
            super(view);
            this.f144tv = (TextView) view.findViewById(R.id.tv_name);
        }
    }
}
