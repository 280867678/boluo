package com.blmvl.blvl.adapter;

import com.blmvl.blvl.bean.VideoBean;
import com.comod.baselib.list.BaseListViewAdapter;
import e.c.a.e.h2;
import e.f.a.b.d;

/* loaded from: classes.dex */
public class CommentReplyAdapter extends BaseListViewAdapter {

    /* renamed from: a  reason: collision with root package name */
    public VideoBean f672a;

    public CommentReplyAdapter(VideoBean videoBean) {
        this.f672a = videoBean;
    }

    @Override // com.comod.baselib.list.BaseListViewAdapter
    public d createVHDelegate(int i2) {
        return new h2(this, this.f672a);
    }
}
