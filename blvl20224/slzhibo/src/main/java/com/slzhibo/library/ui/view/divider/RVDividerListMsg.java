package com.slzhibo.library.ui.view.divider;

import android.content.Context;
import android.support.annotation.ColorRes;
import android.support.v4.content.ContextCompat;
import com.slzhibo.library.ui.view.divider.decoration.Y_DividerItemDecoration;
import e.t.a.h.f.c.a.b;
import e.t.a.h.f.c.a.c;

/* loaded from: classes2.dex */
public class RVDividerListMsg extends Y_DividerItemDecoration {

    /* renamed from: a  reason: collision with root package name */
    public Context f4648a;

    /* renamed from: b  reason: collision with root package name */
    public int f4649b;

    public RVDividerListMsg(Context context, @ColorRes int i2) {
        super(context);
        this.f4648a = context;
        this.f4649b = i2;
    }

    @Override // com.slzhibo.library.ui.view.divider.decoration.Y_DividerItemDecoration
    public b getDivider(int i2) {
        c cVar = new c();
        cVar.a(true, ContextCompat.getColor(this.f4648a, this.f4649b), 6.0f, 0.0f, 0.0f);
        return cVar.a();
    }
}
