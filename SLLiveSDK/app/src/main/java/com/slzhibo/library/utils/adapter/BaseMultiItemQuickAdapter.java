package com.slzhibo.library.utils.adapter;

//import android.support.annotation.IntRange;
//import android.support.annotation.LayoutRes;
import android.util.SparseIntArray;
import android.view.ViewGroup;

import androidx.annotation.IntRange;
import androidx.annotation.LayoutRes;

import com.slzhibo.library.utils.adapter.BaseViewHolder;
import com.slzhibo.library.utils.adapter.entity.IExpandable;
import com.slzhibo.library.utils.adapter.entity.MultiItemEntity;
import java.util.List;

public abstract class BaseMultiItemQuickAdapter<T extends MultiItemEntity, K extends BaseViewHolder> extends BaseQuickAdapter<T, K> {
    private static final int DEFAULT_VIEW_TYPE = -255;
    public static final int TYPE_NOT_FOUND = -404;
    private SparseIntArray layouts;

    public BaseMultiItemQuickAdapter(List<T> list) {
        super(list);
    }

    /* access modifiers changed from: protected */
    @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter
    public int getDefItemViewType(int i) {
        T t = this.mData.get(i);
        return t != null ? t.getItemType() : DEFAULT_VIEW_TYPE;
    }

    /* access modifiers changed from: protected */
    public void setDefaultViewTypeLayout(@LayoutRes int i) {
        addItemType(DEFAULT_VIEW_TYPE, i);
    }

    /* access modifiers changed from: protected */
    @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter
    public K onCreateDefViewHolder(ViewGroup viewGroup, int i) {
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

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: com.slzhibo.library.utils.adapter.BaseMultiItemQuickAdapter<T extends com.slzhibo.library.utils.adapter.entity.MultiItemEntity, K extends com.slzhibo.library.utils.adapter.BaseViewHolder> */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter
    public void remove(@IntRange(from = 0) int i) {
        List<T> list = this.mData;
        if (list != null && i >= 0 && i < list.size()) {
//            T t = this.mData.get(i);
            MultiItemEntity multiItemEntity = (MultiItemEntity) this.mData.get(i);
//            if (t instanceof IExpandable) {
//                removeAllChild(t, i);
//            }
//            removeDataFromParent(t);
            if (multiItemEntity instanceof IExpandable) {
                removeAllChild((IExpandable) multiItemEntity, i);
            }
            removeDataFromParent((T)multiItemEntity);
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
        IExpandable iExpandable;
        int parentPosition = getParentPosition(t);
        if (parentPosition >= 0 && (iExpandable = (IExpandable) this.mData.get(parentPosition)) != t) {
            iExpandable.getSubItems().remove(t);
        }
    }

    public int getParentPositionInAll(int i) {
        List<T> data = getData();
        MultiItemEntity multiItemEntity = (MultiItemEntity) getItem(i);
        if (isExpandable(multiItemEntity)) {
            IExpandable iExpandable = (IExpandable) multiItemEntity;
            for (int i2 = i - 1; i2 >= 0; i2--) {
                MultiItemEntity multiItemEntity2 = (MultiItemEntity) data.get(i2);
                if (isExpandable(multiItemEntity2) && iExpandable.getLevel() > ((IExpandable) multiItemEntity2).getLevel()) {
                    return i2;
                }
            }
            return -1;
        }
        for (int i3 = i - 1; i3 >= 0; i3--) {
            if (isExpandable((MultiItemEntity) data.get(i3))) {
                return i3;
            }
        }
        return -1;
    }

    public boolean isExpandable(MultiItemEntity multiItemEntity) {
        return multiItemEntity != null && (multiItemEntity instanceof IExpandable);
    }
}
