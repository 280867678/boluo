package com.slzhibo.library.ui.view.divider;

import android.content.Context;
import android.support.v4.content.ContextCompat;
import com.slzhibo.library.R$color;
import com.slzhibo.library.ui.view.divider.decoration.Y_DividerItemDecoration;
import e.t.a.h.f.c.a.b;
import e.t.a.h.f.c.a.c;

/* loaded from: classes2.dex */
public class RVDividerLotteryRecord extends Y_DividerItemDecoration {

    /* renamed from: a  reason: collision with root package name */
    public Context f4659a;

    /* renamed from: c  reason: collision with root package name */
    public float f4661c = 15.0f;

    /* renamed from: b  reason: collision with root package name */
    public int f4660b = R$color.fq_color_transparent;

    public RVDividerLotteryRecord(Context context) {
        super(context);
        this.f4659a = context;
    }

    public final float a() {
        return 0.0f;
    }

    @Override // com.slzhibo.library.ui.view.divider.decoration.Y_DividerItemDecoration
    public b getDivider(int i2) {
        if (i2 == 0) {
            c cVar = new c();
            cVar.d(true, ContextCompat.getColor(this.f4659a, this.f4660b), 10.0f, a(), a());
            cVar.a(true, ContextCompat.getColor(this.f4659a, this.f4660b), this.f4661c, a(), a());
            return cVar.a();
        }
        c cVar2 = new c();
        cVar2.a(true, ContextCompat.getColor(this.f4659a, this.f4660b), this.f4661c, a(), a());
        return cVar2.a();
    }
}
