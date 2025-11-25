package com.blmvl.blvl.view.indexbar.bean;

/* loaded from: classes.dex */
public abstract class BaseIndexPinyinBean extends BaseIndexBean {
    public String baseIndexPinyin;

    public String getBaseIndexPinyin() {
        return this.baseIndexPinyin;
    }

    public abstract String getTarget();

    public boolean isNeedToPinyin() {
        return true;
    }

    public BaseIndexPinyinBean setBaseIndexPinyin(String str) {
        this.baseIndexPinyin = str;
        return this;
    }
}
