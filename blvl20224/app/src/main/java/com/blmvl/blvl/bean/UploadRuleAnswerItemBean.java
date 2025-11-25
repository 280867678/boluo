package com.blmvl.blvl.bean;

import com.comod.baselib.list.BaseListViewAdapter;
import java.util.List;

/* loaded from: classes.dex */
public class UploadRuleAnswerItemBean extends BaseListViewAdapter.c {
    public List<UploadRuleAnswerOptionBean> item;
    public String title;
    public int type;

    public List<UploadRuleAnswerOptionBean> getItem() {
        return this.item;
    }

    public String getTitle() {
        return this.title;
    }

    public int getType() {
        return this.type;
    }

    public void setItem(List<UploadRuleAnswerOptionBean> list) {
        this.item = list;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public void setType(int i2) {
        this.type = i2;
    }
}
