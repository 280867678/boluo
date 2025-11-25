package com.blmvl.blvl.view.indexbar.bean;

import com.blmvl.blvl.view.suspension.ISuspensionInterface;
import com.comod.baselib.list.BaseListViewAdapter;

/* loaded from: classes.dex */
public abstract class BaseIndexBean extends BaseListViewAdapter.c implements ISuspensionInterface {
    public String baseIndexTag;

    public String getBaseIndexTag() {
        return this.baseIndexTag;
    }

    @Override // com.blmvl.blvl.view.suspension.ISuspensionInterface
    public String getSuspensionTag() {
        return this.baseIndexTag;
    }

    @Override // com.blmvl.blvl.view.suspension.ISuspensionInterface
    public boolean isShowSuspension() {
        return true;
    }

    public BaseIndexBean setBaseIndexTag(String str) {
        this.baseIndexTag = str;
        return this;
    }
}
