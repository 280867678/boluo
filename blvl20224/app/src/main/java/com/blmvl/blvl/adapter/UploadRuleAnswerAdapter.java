package com.blmvl.blvl.adapter;

import android.view.View;
import com.blmvl.blvl.bean.UploadRuleAnswerItemBean;
import com.comod.baselib.list.BaseListViewAdapter;
import e.c.a.e.a2;
import e.f.a.b.d;

/* loaded from: classes.dex */
public class UploadRuleAnswerAdapter extends BaseListViewAdapter {

    /* renamed from: a  reason: collision with root package name */
    public a f679a;

    /* loaded from: classes.dex */
    public interface a {
        void a(View view, UploadRuleAnswerItemBean uploadRuleAnswerItemBean, int i2);
    }

    @Override // com.comod.baselib.list.BaseListViewAdapter
    public d createVHDelegate(int i2) {
        return new a2(this.f679a);
    }

    public void setOnNextClickListener(a aVar) {
        this.f679a = aVar;
    }
}
