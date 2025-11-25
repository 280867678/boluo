package com.slzhibo.library.ui.view.divider;

import android.content.Context;
import android.support.annotation.ColorRes;
import android.support.v4.content.ContextCompat;
import com.slzhibo.library.ui.view.divider.decoration.Y_DividerItemDecoration;
import e.t.a.h.f.c.a.b;
import e.t.a.h.f.c.a.c;

/* loaded from: classes2.dex */
public class RVDividerLinear extends Y_DividerItemDecoration {

    /* renamed from: a  reason: collision with root package name */
    public Context f4645a;

    /* renamed from: b  reason: collision with root package name */
    public int f4646b;

    /* renamed from: c  reason: collision with root package name */
    public float f4647c;

    public RVDividerLinear(Context context, @ColorRes int i2) {
        super(context);
        this.f4647c = 0.8f;
        this.f4645a = context;
        this.f4646b = i2;
    }

    public final float a() {
        return 0.0f;
    }

    @Override // com.slzhibo.library.ui.view.divider.decoration.Y_DividerItemDecoration
    public b getDivider(int i2) {
        if (i2 == 0) {
            return new c().a();
        }
        if (i2 == 1) {
            c cVar = new c();
            cVar.d(true, ContextCompat.getColor(this.f4645a, this.f4646b), this.f4647c, a(), a());
            cVar.a(true, ContextCompat.getColor(this.f4645a, this.f4646b), this.f4647c, a(), a());
            return cVar.a();
        }
        c cVar2 = new c();
        cVar2.a(true, ContextCompat.getColor(this.f4645a, this.f4646b), this.f4647c, a(), a());
        return cVar2.a();
    }

    public RVDividerLinear(Context context, @ColorRes int i2, float f2) {
        super(context);
        this.f4647c = 0.8f;
        this.f4645a = context;
        this.f4646b = i2;
        this.f4647c = f2;
    }
}
