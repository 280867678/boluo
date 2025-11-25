package com.slzhibo.library.ui.view.widget.indexablerv;

import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.slzhibo.library.ui.view.widget.indexablerv.IndexableEntity;
import java.util.List;

/* loaded from: classes11.dex */
public class SimpleFooterAdapter<T extends IndexableEntity> extends IndexableFooterAdapter<T> {
    private IndexableAdapter<T> mAdapter;

    @Override // com.slzhibo.library.ui.view.widget.indexablerv.AbstractHeaderFooterAdapter
    public int getItemViewType() {
        return Integer.MAX_VALUE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.slzhibo.library.ui.view.widget.indexablerv.AbstractHeaderFooterAdapter
    public /* bridge */ /* synthetic */ void onBindContentViewHolder(RecyclerView.ViewHolder viewHolder, Object obj) {
        onBindContentViewHolder(viewHolder, (RecyclerView.ViewHolder) ((IndexableEntity) obj));
    }

    public SimpleFooterAdapter(IndexableAdapter<T> indexableAdapter, String str, String str2, List<T> list) {
        super(str, str2, list);
        this.mAdapter = indexableAdapter;
    }

    @Override // com.slzhibo.library.ui.view.widget.indexablerv.AbstractHeaderFooterAdapter
    public RecyclerView.ViewHolder onCreateContentViewHolder(ViewGroup viewGroup) {
        return this.mAdapter.onCreateContentViewHolder(viewGroup);
    }

    public void onBindContentViewHolder(RecyclerView.ViewHolder viewHolder, T t) {
        this.mAdapter.onBindContentViewHolder(viewHolder, t);
    }
}
