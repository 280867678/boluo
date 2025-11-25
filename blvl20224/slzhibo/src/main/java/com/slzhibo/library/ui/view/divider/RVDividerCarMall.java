package com.slzhibo.library.ui.view.divider;

import android.content.Context;
import android.support.annotation.ColorRes;
import android.support.v4.content.ContextCompat;
import com.slzhibo.library.ui.view.divider.decoration.Y_DividerItemDecoration;
import e.t.a.h.f.c.a.b;
import e.t.a.h.f.c.a.c;

/* loaded from: classes2.dex */
public class RVDividerCarMall extends Y_DividerItemDecoration {

    /* renamed from: a  reason: collision with root package name */
    public Context f4630a;

    /* renamed from: b  reason: collision with root package name */
    public int f4631b;

    /* renamed from: c  reason: collision with root package name */
    public boolean f4632c;

    public RVDividerCarMall(Context context, @ColorRes int i2) {
        super(context);
        this.f4632c = false;
        this.f4630a = context;
        this.f4631b = i2;
    }

    @Override // com.slzhibo.library.ui.view.divider.decoration.Y_DividerItemDecoration
    public b getDivider(int i2) {
        if (!this.f4632c) {
            int i3 = i2 % 2;
            if (i3 == 0) {
                c cVar = new c();
                cVar.c(true, ContextCompat.getColor(this.f4630a, this.f4631b), 5.0f, 0.0f, 0.0f);
                cVar.b(true, ContextCompat.getColor(this.f4630a, this.f4631b), 10.0f, 0.0f, 0.0f);
                cVar.a(true, ContextCompat.getColor(this.f4630a, this.f4631b), 10.0f, 0.0f, 0.0f);
                cVar.d(true, ContextCompat.getColor(this.f4630a, this.f4631b), getTopDp(i2), 0.0f, 0.0f);
                return cVar.a();
            } else if (i3 == 1) {
                c cVar2 = new c();
                cVar2.b(true, ContextCompat.getColor(this.f4630a, this.f4631b), 5.0f, 0.0f, 0.0f);
                cVar2.c(true, ContextCompat.getColor(this.f4630a, this.f4631b), 10.0f, 0.0f, 0.0f);
                cVar2.a(true, ContextCompat.getColor(this.f4630a, this.f4631b), 10.0f, 0.0f, 0.0f);
                cVar2.d(true, ContextCompat.getColor(this.f4630a, this.f4631b), getTopDp(i2), 0.0f, 0.0f);
                return cVar2.a();
            }
        } else if (i2 == 0) {
            c cVar3 = new c();
            cVar3.c(true, ContextCompat.getColor(this.f4630a, this.f4631b), 0.0f, 0.0f, 0.0f);
            cVar3.b(true, ContextCompat.getColor(this.f4630a, this.f4631b), 0.0f, 0.0f, 0.0f);
            cVar3.d(true, ContextCompat.getColor(this.f4630a, this.f4631b), 10.0f, 0.0f, 0.0f);
            cVar3.a(false, ContextCompat.getColor(this.f4630a, this.f4631b), 0.0f, 0.0f, 0.0f);
            return cVar3.a();
        } else {
            int i4 = i2 % 2;
            if (i4 == 0) {
                c cVar4 = new c();
                cVar4.b(true, ContextCompat.getColor(this.f4630a, this.f4631b), 5.0f, 0.0f, 0.0f);
                cVar4.c(true, ContextCompat.getColor(this.f4630a, this.f4631b), 10.0f, 0.0f, 0.0f);
                cVar4.a(true, ContextCompat.getColor(this.f4630a, this.f4631b), 10.0f, 0.0f, 0.0f);
                cVar4.d(true, ContextCompat.getColor(this.f4630a, this.f4631b), getTopDp(i2), 0.0f, 0.0f);
                return cVar4.a();
            } else if (i4 == 1) {
                c cVar5 = new c();
                cVar5.c(true, ContextCompat.getColor(this.f4630a, this.f4631b), 5.0f, 0.0f, 0.0f);
                cVar5.b(true, ContextCompat.getColor(this.f4630a, this.f4631b), 10.0f, 0.0f, 0.0f);
                cVar5.a(true, ContextCompat.getColor(this.f4630a, this.f4631b), 10.0f, 0.0f, 0.0f);
                cVar5.d(true, ContextCompat.getColor(this.f4630a, this.f4631b), getTopDp(i2), 0.0f, 0.0f);
                return cVar5.a();
            }
        }
        return null;
    }

    public final float getTopDp(int i2) {
        return this.f4632c ? (i2 == 1 || i2 == 2) ? 10.0f : 0.0f : (i2 == 0 || i2 == 1) ? 10.0f : 0.0f;
    }

    public RVDividerCarMall(Context context, @ColorRes int i2, boolean z) {
        super(context);
        this.f4632c = false;
        this.f4630a = context;
        this.f4631b = i2;
        this.f4632c = z;
    }
}
