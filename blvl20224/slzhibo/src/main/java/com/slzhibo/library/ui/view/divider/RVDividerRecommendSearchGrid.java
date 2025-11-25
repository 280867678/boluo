package com.slzhibo.library.ui.view.divider;

import android.content.Context;
import android.support.annotation.ColorRes;
import android.support.v4.content.ContextCompat;
import com.slzhibo.library.ui.view.divider.decoration.Y_DividerItemDecoration;
import e.t.a.h.f.c.a.b;
import e.t.a.h.f.c.a.c;

/* loaded from: classes2.dex */
public class RVDividerRecommendSearchGrid extends Y_DividerItemDecoration {

    /* renamed from: a  reason: collision with root package name */
    public Context f4676a;

    /* renamed from: b  reason: collision with root package name */
    public int f4677b;

    public RVDividerRecommendSearchGrid(Context context, @ColorRes int i2) {
        super(context);
        this.f4676a = context;
        this.f4677b = i2;
    }

    @Override // com.slzhibo.library.ui.view.divider.decoration.Y_DividerItemDecoration
    public b getDivider(int i2) {
        int i3 = i2 % 3;
        if (i3 == 0) {
            c cVar = new c();
            cVar.c(true, ContextCompat.getColor(this.f4676a, this.f4677b), 10.0f, 0.0f, 0.0f);
            cVar.a(true, ContextCompat.getColor(this.f4676a, this.f4677b), 10.0f, 0.0f, 0.0f);
            return cVar.a();
        } else if (i3 == 1) {
            c cVar2 = new c();
            cVar2.c(true, ContextCompat.getColor(this.f4676a, this.f4677b), 10.0f, 0.0f, 0.0f);
            cVar2.a(true, ContextCompat.getColor(this.f4676a, this.f4677b), 10.0f, 0.0f, 0.0f);
            return cVar2.a();
        } else if (i3 != 2) {
            return null;
        } else {
            c cVar3 = new c();
            cVar3.a(true, ContextCompat.getColor(this.f4676a, this.f4677b), 10.0f, 0.0f, 0.0f);
            return cVar3.a();
        }
    }
}
