package com.slzhibo.library.ui.view.divider;

import android.content.Context;
import android.support.annotation.ColorRes;
import android.support.v4.content.ContextCompat;
import com.slzhibo.library.R$color;
import com.slzhibo.library.ui.view.divider.decoration.Y_DividerItemDecoration;
import e.t.a.h.f.c.a.b;
import e.t.a.h.f.c.a.c;

/* loaded from: classes2.dex */
public class RVDividerProductDetail extends Y_DividerItemDecoration {

    /* renamed from: a  reason: collision with root package name */
    public Context f4671a;

    /* renamed from: b  reason: collision with root package name */
    public int f4672b;

    /* renamed from: c  reason: collision with root package name */
    public boolean f4673c = true;

    public RVDividerProductDetail(Context context, @ColorRes int i2) {
        super(context);
        this.f4671a = context;
        this.f4672b = i2;
    }

    @Override // com.slzhibo.library.ui.view.divider.decoration.Y_DividerItemDecoration
    public b getDivider(int i2) {
        if (i2 == 0) {
            c cVar = new c();
            cVar.c(true, ContextCompat.getColor(this.f4671a, R$color.fq_colorWhite), 0.0f, 0.0f, 0.0f);
            cVar.b(true, ContextCompat.getColor(this.f4671a, R$color.fq_colorWhite), 0.0f, 0.0f, 0.0f);
            cVar.d(true, ContextCompat.getColor(this.f4671a, R$color.fq_colorWhite), 0.0f, 0.0f, 0.0f);
            cVar.a(false, ContextCompat.getColor(this.f4671a, R$color.fq_colorWhite), 0.0f, 0.0f, 0.0f);
            return cVar.a();
        }
        int i3 = i2 % 2;
        if (i3 == 0) {
            c cVar2 = new c();
            cVar2.b(true, ContextCompat.getColor(this.f4671a, this.f4672b), 5.0f, 0.0f, 0.0f);
            cVar2.c(true, ContextCompat.getColor(this.f4671a, this.f4672b), 10.0f, 0.0f, 0.0f);
            cVar2.a(true, ContextCompat.getColor(this.f4671a, this.f4672b), 10.0f, 0.0f, 0.0f);
            cVar2.d(true, ContextCompat.getColor(this.f4671a, this.f4672b), getTopDp(i2), 0.0f, 0.0f);
            return cVar2.a();
        } else if (i3 != 1) {
            return null;
        } else {
            c cVar3 = new c();
            cVar3.c(true, ContextCompat.getColor(this.f4671a, this.f4672b), 5.0f, 0.0f, 0.0f);
            cVar3.b(true, ContextCompat.getColor(this.f4671a, this.f4672b), 10.0f, 0.0f, 0.0f);
            cVar3.a(true, ContextCompat.getColor(this.f4671a, this.f4672b), 10.0f, 0.0f, 0.0f);
            cVar3.d(true, ContextCompat.getColor(this.f4671a, this.f4672b), getTopDp(i2), 0.0f, 0.0f);
            return cVar3.a();
        }
    }

    public final float getTopDp(int i2) {
        return this.f4673c ? (i2 == 1 || i2 == 2) ? 10.0f : 0.0f : (i2 == 0 || i2 == 1) ? 10.0f : 0.0f;
    }
}
