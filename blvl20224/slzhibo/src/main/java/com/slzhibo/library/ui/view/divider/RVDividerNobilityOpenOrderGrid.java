package com.slzhibo.library.ui.view.divider;

import android.content.Context;
import android.support.annotation.ColorRes;
import android.support.v4.content.ContextCompat;
import com.slzhibo.library.ui.view.divider.decoration.Y_DividerItemDecoration;
import e.t.a.h.f.c.a.b;
import e.t.a.h.f.c.a.c;

/* loaded from: classes2.dex */
public class RVDividerNobilityOpenOrderGrid extends Y_DividerItemDecoration {

    /* renamed from: a  reason: collision with root package name */
    public Context f4666a;

    /* renamed from: b  reason: collision with root package name */
    public int f4667b;

    public RVDividerNobilityOpenOrderGrid(Context context, @ColorRes int i2) {
        super(context);
        this.f4666a = context;
        this.f4667b = i2;
    }

    public final float a() {
        return 7.5f;
    }

    @Override // com.slzhibo.library.ui.view.divider.decoration.Y_DividerItemDecoration
    public b getDivider(int i2) {
        if (i2 == 0) {
            c cVar = new c();
            cVar.c(true, ContextCompat.getColor(this.f4666a, this.f4667b), 0.0f, 0.0f, 0.0f);
            cVar.b(true, ContextCompat.getColor(this.f4666a, this.f4667b), 0.0f, 0.0f, 0.0f);
            cVar.d(true, ContextCompat.getColor(this.f4666a, this.f4667b), 0.0f, 0.0f, 0.0f);
            cVar.a(false, ContextCompat.getColor(this.f4666a, this.f4667b), 0.0f, 0.0f, 0.0f);
            return cVar.a();
        }
        int i3 = i2 % 3;
        if (i3 == 0) {
            c cVar2 = new c();
            cVar2.c(true, ContextCompat.getColor(this.f4666a, this.f4667b), 15.0f, 0.0f, 0.0f);
            cVar2.b(true, ContextCompat.getColor(this.f4666a, this.f4667b), a(), 0.0f, 0.0f);
            cVar2.a(true, ContextCompat.getColor(this.f4666a, this.f4667b), 15.0f, 0.0f, 0.0f);
            return cVar2.a();
        } else if (i3 == 1) {
            c cVar3 = new c();
            cVar3.b(true, ContextCompat.getColor(this.f4666a, this.f4667b), 15.0f, 0.0f, 0.0f);
            cVar3.c(true, ContextCompat.getColor(this.f4666a, this.f4667b), a(), 0.0f, 0.0f);
            cVar3.a(true, ContextCompat.getColor(this.f4666a, this.f4667b), 15.0f, 0.0f, 0.0f);
            return cVar3.a();
        } else if (i3 != 2) {
            return null;
        } else {
            c cVar4 = new c();
            cVar4.b(true, ContextCompat.getColor(this.f4666a, this.f4667b), a(), 0.0f, 0.0f);
            cVar4.c(true, ContextCompat.getColor(this.f4666a, this.f4667b), a(), 0.0f, 0.0f);
            cVar4.a(true, ContextCompat.getColor(this.f4666a, this.f4667b), 15.0f, 0.0f, 0.0f);
            return cVar4.a();
        }
    }
}
