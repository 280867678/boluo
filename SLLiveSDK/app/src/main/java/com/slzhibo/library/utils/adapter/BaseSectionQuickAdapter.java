package com.slzhibo.library.utils.adapter;

//import android.support.annotation.NonNull;
import android.view.ViewGroup;

import androidx.annotation.NonNull;

import com.slzhibo.library.utils.adapter.BaseViewHolder;
import com.slzhibo.library.utils.adapter.entity.SectionEntity;
import java.util.List;

public abstract class BaseSectionQuickAdapter<T extends SectionEntity, K extends BaseViewHolder> extends BaseQuickAdapter<T, K> {
    protected static final int SECTION_HEADER_VIEW = 1092;
    protected int mSectionHeadResId;

    /* access modifiers changed from: protected */
    public abstract void convertHead(K k, T t);

    public BaseSectionQuickAdapter(int i, int i2, List<T> list) {
        super(i, list);
        this.mSectionHeadResId = i2;
    }

    /* access modifiers changed from: protected */
    @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter
    public int getDefItemViewType(int i) {
        if (this.mData.get(i).isHeader) {
            return SECTION_HEADER_VIEW;
        }
        return 0;
    }

    /* access modifiers changed from: protected */
    @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter
    public K onCreateDefViewHolder(ViewGroup viewGroup, int i) {
        return i == SECTION_HEADER_VIEW ? createBaseViewHolder(getItemView(this.mSectionHeadResId, viewGroup)) : (K) super.onCreateDefViewHolder(viewGroup, i);
    }

    /* access modifiers changed from: protected */
    @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter
    public boolean isFixedViewType(int i) {
        return super.isFixedViewType(i) || i == SECTION_HEADER_VIEW;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: com.slzhibo.library.utils.adapter.BaseSectionQuickAdapter<T extends com.slzhibo.library.utils.adapter.entity.SectionEntity, K extends com.slzhibo.library.utils.adapter.BaseViewHolder> */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter
    public void onBindViewHolder(@NonNull K k, int i) {
        if (k.getItemViewType() != SECTION_HEADER_VIEW) {
            super.onBindViewHolder( k, i);
            return;
        }
        setFullSpan(k);
        convertHead(k,  getItem(i - getHeaderLayoutCount()));
    }
}
