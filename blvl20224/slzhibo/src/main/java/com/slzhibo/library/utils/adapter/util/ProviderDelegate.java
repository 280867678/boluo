package com.slzhibo.library.utils.adapter.util;

import android.util.SparseArray;
import com.slzhibo.library.utils.adapter.provider.BaseItemProvider;

/* loaded from: classes2.dex */
public class ProviderDelegate {
    public SparseArray<BaseItemProvider> mItemProviders = new SparseArray<>();

    public SparseArray<BaseItemProvider> getItemProviders() {
        return this.mItemProviders;
    }

    public void registerProvider(BaseItemProvider baseItemProvider) {
        if (baseItemProvider != null) {
            int viewType = baseItemProvider.viewType();
            if (this.mItemProviders.get(viewType) == null) {
                this.mItemProviders.put(viewType, baseItemProvider);
                return;
            }
            return;
        }
        throw new ItemProviderException("ItemProvider can not be null");
    }
}
