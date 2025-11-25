package com.slzhibo.library.utils.adapter;

//import android.support.annotation.IntRange;
//import android.support.annotation.LayoutRes;
//import android.support.annotation.NonNull;
import android.util.SparseIntArray;
import android.view.ViewGroup;

import androidx.annotation.IntRange;
import androidx.annotation.LayoutRes;
import androidx.annotation.NonNull;

import com.slzhibo.library.utils.adapter.BaseViewHolder;
import com.slzhibo.library.utils.adapter.entity.IExpandable;
import com.slzhibo.library.utils.adapter.entity.SectionMultiEntity;
import java.util.List;

public abstract class BaseSectionMultiItemQuickAdapter<T extends SectionMultiEntity, K extends BaseViewHolder> extends BaseQuickAdapter<T, K> {
    private static final int DEFAULT_VIEW_TYPE = -255;
    protected static final int SECTION_HEADER_VIEW = 1092;
    public static final int TYPE_NOT_FOUND = -404;
    private SparseIntArray layouts;
    protected int mSectionHeadResId;

    /* access modifiers changed from: protected */
    public abstract void convertHead(K k, T t);

    public BaseSectionMultiItemQuickAdapter(int i, List<T> list) {
        super(list);
        this.mSectionHeadResId = i;
    }

    /* access modifiers changed from: protected */
    @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter
    public int getDefItemViewType(int i) {
        T t = this.mData.get(i);
        if (t != null) {
            return t.isHeader ? SECTION_HEADER_VIEW : t.getItemType();
        }
        return DEFAULT_VIEW_TYPE;
    }

    /* access modifiers changed from: protected */
    public void setDefaultViewTypeLayout(@LayoutRes int i) {
        addItemType(DEFAULT_VIEW_TYPE, i);
    }

    /* access modifiers changed from: protected */
    @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter
    public K onCreateDefViewHolder(ViewGroup viewGroup, int i) {
        if (i == SECTION_HEADER_VIEW) {
            return createBaseViewHolder(getItemView(this.mSectionHeadResId, viewGroup));
        }
        return createBaseViewHolder(viewGroup, getLayoutId(i));
    }

    private int getLayoutId(int i) {
        return this.layouts.get(i, -404);
    }

    /* access modifiers changed from: protected */
    public void addItemType(int i, @LayoutRes int i2) {
        if (this.layouts == null) {
            this.layouts = new SparseIntArray();
        }
        this.layouts.put(i, i2);
    }

    /* access modifiers changed from: protected */
    @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter
    public boolean isFixedViewType(int i) {
        return super.isFixedViewType(i) || i == SECTION_HEADER_VIEW;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: com.slzhibo.library.utils.adapter.BaseSectionMultiItemQuickAdapter<T extends com.slzhibo.library.utils.adapter.entity.SectionMultiEntity, K extends com.slzhibo.library.utils.adapter.BaseViewHolder> */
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

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: com.slzhibo.library.utils.adapter.BaseSectionMultiItemQuickAdapter<T extends com.slzhibo.library.utils.adapter.entity.SectionMultiEntity, K extends com.slzhibo.library.utils.adapter.BaseViewHolder> */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter
    public void remove(@IntRange(from = 0) int i) {
        List<T> list = this.mData;
        if (list != null && i >= 0 && i < list.size()) {
//            T t = this.mData.get(i);
//            if (t instanceof IExpandable) {
//                removeAllChild(t, i);
//            }
//            removeDataFromParent(t);
            SectionMultiEntity sectionMultiEntity = (SectionMultiEntity) this.mData.get(i);
            if (sectionMultiEntity instanceof IExpandable) {
                removeAllChild((IExpandable) sectionMultiEntity, i);
            }
            removeDataFromParent((T)sectionMultiEntity);
            super.remove(i);
        }
    }

    /* access modifiers changed from: protected */
    public void removeAllChild(IExpandable iExpandable, int i) {
        List subItems;
        if (!(!iExpandable.isExpanded() || (subItems = iExpandable.getSubItems()) == null || subItems.size() == 0)) {
            int size = subItems.size();
            for (int i2 = 0; i2 < size; i2++) {
                remove(i + 1);
            }
        }
    }

    /* access modifiers changed from: protected */
    protected void removeDataFromParent(T t) {
        int parentPosition = getParentPosition(t);
        if (parentPosition >= 0) {
            ((IExpandable) this.mData.get(parentPosition)).getSubItems().remove(t);
        }
    }
}
