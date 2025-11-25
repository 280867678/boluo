package com.slzhibo.library.utils.adapter.util;

import android.support.annotation.LayoutRes;
import android.util.SparseIntArray;
import java.util.List;

/* loaded from: classes2.dex */
public abstract class MultiTypeDelegate<T> {
    public static final int DEFAULT_VIEW_TYPE = -255;
    public boolean autoMode;
    public SparseIntArray layouts;
    public boolean selfMode;

    public MultiTypeDelegate(SparseIntArray sparseIntArray) {
        this.layouts = sparseIntArray;
    }

    private void addItemType(int i2, @LayoutRes int i3) {
        if (this.layouts == null) {
            this.layouts = new SparseIntArray();
        }
        this.layouts.put(i2, i3);
    }

    private void checkMode(boolean z) {
        if (z) {
            throw new IllegalArgumentException("Don't mess two register mode");
        }
    }

    public final int getDefItemViewType(List<T> list, int i2) {
        T t = list.get(i2);
        if (t != null) {
            return getItemType(t);
        }
        return -255;
    }

    public abstract int getItemType(T t);

    public final int getLayoutId(int i2) {
        return this.layouts.get(i2, -404);
    }

    public MultiTypeDelegate registerItemType(int i2, @LayoutRes int i3) {
        this.selfMode = true;
        checkMode(this.autoMode);
        addItemType(i2, i3);
        return this;
    }

    public MultiTypeDelegate registerItemTypeAutoIncrease(@LayoutRes int... iArr) {
        this.autoMode = true;
        checkMode(this.selfMode);
        for (int i2 = 0; i2 < iArr.length; i2++) {
            addItemType(i2, iArr[i2]);
        }
        return this;
    }

    public MultiTypeDelegate() {
    }
}
