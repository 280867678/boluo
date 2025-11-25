package com.slzhibo.library.utils.adapter.util;

import android.util.SparseArray;
import com.slzhibo.library.utils.adapter.provider.BaseItemProvider;

/* loaded from: classes12.dex */
public class ProviderDelegate {
    private SparseArray<BaseItemProvider> mItemProviders = new SparseArray<>();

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

    public SparseArray<BaseItemProvider> getItemProviders() {
        return this.mItemProviders;
    }
}
