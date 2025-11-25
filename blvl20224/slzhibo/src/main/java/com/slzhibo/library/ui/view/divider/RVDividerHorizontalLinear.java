package com.slzhibo.library.ui.view.divider;

import android.content.Context;
import android.support.annotation.ColorRes;
import android.support.v4.content.ContextCompat;
import com.slzhibo.library.ui.view.divider.decoration.Y_DividerItemDecoration;
import e.t.a.h.f.c.a.b;
import e.t.a.h.f.c.a.c;

/* loaded from: classes2.dex */
public class RVDividerHorizontalLinear extends Y_DividerItemDecoration {

    /* renamed from: a  reason: collision with root package name */
    public Context f4641a;

    /* renamed from: b  reason: collision with root package name */
    public int f4642b;

    /* renamed from: c  reason: collision with root package name */
    public float f4643c;

    /* renamed from: d  reason: collision with root package name */
    public boolean f4644d;

    public RVDividerHorizontalLinear(Context context, @ColorRes int i2, float f2) {
        super(context);
        this.f4643c = 0.8f;
        this.f4644d = true;
        this.f4641a = context;
        this.f4642b = i2;
        this.f4643c = f2;
    }

    public final float a() {
        return 0.0f;
    }

    @Override // com.slzhibo.library.ui.view.divider.decoration.Y_DividerItemDecoration
    public b getDivider(int i2) {
        if (i2 == 0 && this.f4644d) {
            c cVar = new c();
            cVar.b(true, ContextCompat.getColor(this.f4641a, this.f4642b), this.f4643c, a(), a());
            return cVar.a();
        } else if (i2 == 1) {
            c cVar2 = new c();
            cVar2.b(true, ContextCompat.getColor(this.f4641a, this.f4642b), this.f4643c, a(), a());
            cVar2.c(true, ContextCompat.getColor(this.f4641a, this.f4642b), this.f4643c, a(), a());
            return cVar2.a();
        } else {
            c cVar3 = new c();
            cVar3.c(true, ContextCompat.getColor(this.f4641a, this.f4642b), this.f4643c, a(), a());
            return cVar3.a();
        }
    }

    public RVDividerHorizontalLinear(Context context, @ColorRes int i2, float f2, boolean z) {
        super(context);
        this.f4643c = 0.8f;
        this.f4644d = true;
        this.f4641a = context;
        this.f4642b = i2;
        this.f4643c = f2;
        this.f4644d = z;
    }
}
