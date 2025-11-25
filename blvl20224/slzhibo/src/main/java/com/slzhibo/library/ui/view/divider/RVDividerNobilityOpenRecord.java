package com.slzhibo.library.ui.view.divider;

import android.content.Context;
import android.support.annotation.ColorRes;
import android.support.v4.content.ContextCompat;
import com.slzhibo.library.ui.view.divider.decoration.Y_DividerItemDecoration;
import e.t.a.h.f.c.a.b;
import e.t.a.h.f.c.a.c;

/* loaded from: classes2.dex */
public class RVDividerNobilityOpenRecord extends Y_DividerItemDecoration {

    /* renamed from: a  reason: collision with root package name */
    public Context f4668a;

    /* renamed from: b  reason: collision with root package name */
    public int f4669b;

    /* renamed from: c  reason: collision with root package name */
    public float f4670c = 15.0f;

    public RVDividerNobilityOpenRecord(Context context, @ColorRes int i2) {
        super(context);
        this.f4668a = context;
        this.f4669b = i2;
    }

    public final float a() {
        return 0.0f;
    }

    @Override // com.slzhibo.library.ui.view.divider.decoration.Y_DividerItemDecoration
    public b getDivider(int i2) {
        c cVar = new c();
        cVar.d(true, ContextCompat.getColor(this.f4668a, this.f4669b), this.f4670c, a(), a());
        return cVar.a();
    }
}
