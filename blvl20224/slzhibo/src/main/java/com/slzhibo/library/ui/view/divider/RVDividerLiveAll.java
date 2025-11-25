package com.slzhibo.library.ui.view.divider;

import android.content.Context;
import android.support.annotation.ColorRes;
import android.support.v4.content.ContextCompat;
import com.slzhibo.library.ui.view.divider.decoration.Y_DividerItemDecoration;
import e.t.a.h.f.c.a.b;
import e.t.a.h.f.c.a.c;

/* loaded from: classes2.dex */
public class RVDividerLiveAll extends Y_DividerItemDecoration {

    /* renamed from: a  reason: collision with root package name */
    public Context f4653a;

    /* renamed from: b  reason: collision with root package name */
    public int f4654b;

    /* renamed from: e  reason: collision with root package name */
    public int f4657e;

    /* renamed from: c  reason: collision with root package name */
    public boolean f4655c = false;

    /* renamed from: d  reason: collision with root package name */
    public boolean f4656d = true;

    /* renamed from: f  reason: collision with root package name */
    public boolean f4658f = false;

    public RVDividerLiveAll(Context context, @ColorRes int i2) {
        super(context);
        this.f4653a = context;
        this.f4654b = i2;
    }

    public void a(int i2) {
        this.f4657e = i2;
    }

    @Override // com.slzhibo.library.ui.view.divider.decoration.Y_DividerItemDecoration
    public b getDivider(int i2) {
        if (this.f4655c) {
            if (i2 == 0) {
                c cVar = new c();
                cVar.c(true, ContextCompat.getColor(this.f4653a, this.f4654b), getHeadViewWidthDp(), 0.0f, 0.0f);
                cVar.b(true, ContextCompat.getColor(this.f4653a, this.f4654b), getHeadViewWidthDp(), 0.0f, 0.0f);
                cVar.d(true, ContextCompat.getColor(this.f4653a, this.f4654b), getHeadViewWidthDp(), 0.0f, 0.0f);
                cVar.a(false, ContextCompat.getColor(this.f4653a, this.f4654b), 0.0f, 0.0f, 0.0f);
                return cVar.a();
            }
            int i3 = i2 % 2;
            if (i3 == 0) {
                c cVar2 = new c();
                cVar2.b(true, ContextCompat.getColor(this.f4653a, this.f4654b), 5.0f, 0.0f, 0.0f);
                cVar2.c(true, ContextCompat.getColor(this.f4653a, this.f4654b), 10.0f, 0.0f, 0.0f);
                cVar2.a(true, ContextCompat.getColor(this.f4653a, this.f4654b), 10.0f, 0.0f, 0.0f);
                cVar2.d(true, ContextCompat.getColor(this.f4653a, this.f4654b), getTopDp(i2), 0.0f, 0.0f);
                return cVar2.a();
            } else if (i3 == 1) {
                c cVar3 = new c();
                cVar3.c(true, ContextCompat.getColor(this.f4653a, this.f4654b), 5.0f, 0.0f, 0.0f);
                cVar3.b(true, ContextCompat.getColor(this.f4653a, this.f4654b), 10.0f, 0.0f, 0.0f);
                cVar3.a(true, ContextCompat.getColor(this.f4653a, this.f4654b), 10.0f, 0.0f, 0.0f);
                cVar3.d(true, ContextCompat.getColor(this.f4653a, this.f4654b), getTopDp(i2), 0.0f, 0.0f);
                return cVar3.a();
            }
        } else if (!this.f4658f) {
            int i4 = i2 % 2;
            if (i4 == 0) {
                c cVar4 = new c();
                cVar4.c(true, ContextCompat.getColor(this.f4653a, this.f4654b), 5.0f, 0.0f, 0.0f);
                cVar4.b(true, ContextCompat.getColor(this.f4653a, this.f4654b), 10.0f, 0.0f, 0.0f);
                cVar4.a(true, ContextCompat.getColor(this.f4653a, this.f4654b), 10.0f, 0.0f, 0.0f);
                cVar4.d(true, ContextCompat.getColor(this.f4653a, this.f4654b), getTopDp(i2), 0.0f, 0.0f);
                return cVar4.a();
            } else if (i4 == 1) {
                c cVar5 = new c();
                cVar5.b(true, ContextCompat.getColor(this.f4653a, this.f4654b), 5.0f, 0.0f, 0.0f);
                cVar5.c(true, ContextCompat.getColor(this.f4653a, this.f4654b), 10.0f, 0.0f, 0.0f);
                cVar5.a(true, ContextCompat.getColor(this.f4653a, this.f4654b), 10.0f, 0.0f, 0.0f);
                cVar5.d(true, ContextCompat.getColor(this.f4653a, this.f4654b), getTopDp(i2), 0.0f, 0.0f);
                return cVar5.a();
            }
        } else {
            int i5 = this.f4657e;
            if (i2 < i5) {
                int i6 = i2 % 2;
                if (i6 == 0) {
                    c cVar6 = new c();
                    cVar6.c(true, ContextCompat.getColor(this.f4653a, this.f4654b), 5.0f, 0.0f, 0.0f);
                    cVar6.b(true, ContextCompat.getColor(this.f4653a, this.f4654b), 10.0f, 0.0f, 0.0f);
                    cVar6.a(true, ContextCompat.getColor(this.f4653a, this.f4654b), 10.0f, 0.0f, 0.0f);
                    cVar6.d(true, ContextCompat.getColor(this.f4653a, this.f4654b), getTopDp(i2), 0.0f, 0.0f);
                    return cVar6.a();
                } else if (i6 == 1) {
                    c cVar7 = new c();
                    cVar7.b(true, ContextCompat.getColor(this.f4653a, this.f4654b), 5.0f, 0.0f, 0.0f);
                    cVar7.c(true, ContextCompat.getColor(this.f4653a, this.f4654b), 10.0f, 0.0f, 0.0f);
                    cVar7.a(true, ContextCompat.getColor(this.f4653a, this.f4654b), 10.0f, 0.0f, 0.0f);
                    cVar7.d(true, ContextCompat.getColor(this.f4653a, this.f4654b), getTopDp(i2), 0.0f, 0.0f);
                    return cVar7.a();
                }
            } else if (i2 > i5) {
                int i7 = i2 % 2;
                if (i7 == 0) {
                    c cVar8 = new c();
                    cVar8.b(true, ContextCompat.getColor(this.f4653a, this.f4654b), 5.0f, 0.0f, 0.0f);
                    cVar8.c(true, ContextCompat.getColor(this.f4653a, this.f4654b), 10.0f, 0.0f, 0.0f);
                    cVar8.a(true, ContextCompat.getColor(this.f4653a, this.f4654b), 10.0f, 0.0f, 0.0f);
                    cVar8.d(true, ContextCompat.getColor(this.f4653a, this.f4654b), getTopDp(i2), 0.0f, 0.0f);
                    return cVar8.a();
                } else if (i7 == 1) {
                    c cVar9 = new c();
                    cVar9.c(true, ContextCompat.getColor(this.f4653a, this.f4654b), 5.0f, 0.0f, 0.0f);
                    cVar9.b(true, ContextCompat.getColor(this.f4653a, this.f4654b), 10.0f, 0.0f, 0.0f);
                    cVar9.a(true, ContextCompat.getColor(this.f4653a, this.f4654b), 10.0f, 0.0f, 0.0f);
                    cVar9.d(true, ContextCompat.getColor(this.f4653a, this.f4654b), getTopDp(i2), 0.0f, 0.0f);
                    return cVar9.a();
                }
            } else {
                c cVar10 = new c();
                cVar10.c(true, ContextCompat.getColor(this.f4653a, this.f4654b), 10.0f, 0.0f, 0.0f);
                cVar10.b(true, ContextCompat.getColor(this.f4653a, this.f4654b), 10.0f, 0.0f, 0.0f);
                cVar10.a(true, ContextCompat.getColor(this.f4653a, this.f4654b), 10.0f, 0.0f, 0.0f);
                cVar10.d(true, ContextCompat.getColor(this.f4653a, this.f4654b), getTopDp(i2), 0.0f, 0.0f);
                return cVar10.a();
            }
        }
        return null;
    }

    public final float getHeadViewWidthDp() {
        return this.f4656d ? 10.0f : 0.0f;
    }

    public final float getTopDp(int i2) {
        return this.f4655c ? (i2 == 1 || i2 == 2) ? 10.0f : 0.0f : (i2 == 0 || i2 == 1) ? 10.0f : 0.0f;
    }

    public void a(boolean z) {
        this.f4658f = z;
    }
}
