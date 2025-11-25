package com.slzhibo.library.ui.view.divider;

import android.content.Context;
import android.support.annotation.ColorRes;
import android.support.v4.content.ContextCompat;
import com.slzhibo.library.ui.view.divider.decoration.Y_DividerItemDecoration;
import e.t.a.h.f.c.a.b;
import e.t.a.h.f.c.a.c;

/* loaded from: classes2.dex */
public class RVDividerGridItem4 extends Y_DividerItemDecoration {

    /* renamed from: a  reason: collision with root package name */
    public Context f4639a;

    /* renamed from: b  reason: collision with root package name */
    public int f4640b;

    public RVDividerGridItem4(Context context, @ColorRes int i2) {
        super(context);
        this.f4639a = context;
        this.f4640b = i2;
    }

    public final float a() {
        return 4.0f;
    }

    public final float b() {
        return 8.0f;
    }

    @Override // com.slzhibo.library.ui.view.divider.decoration.Y_DividerItemDecoration
    public b getDivider(int i2) {
        int i3 = i2 % 4;
        if (i3 == 0) {
            c cVar = new c();
            cVar.c(true, ContextCompat.getColor(this.f4639a, this.f4640b), a(), 0.0f, 0.0f);
            cVar.b(true, ContextCompat.getColor(this.f4639a, this.f4640b), 0.0f, 0.0f, 0.0f);
            cVar.d(true, ContextCompat.getColor(this.f4639a, this.f4640b), b(), 0.0f, 0.0f);
            return cVar.a();
        } else if (i3 == 1) {
            c cVar2 = new c();
            cVar2.b(true, ContextCompat.getColor(this.f4639a, this.f4640b), a(), 0.0f, 0.0f);
            cVar2.c(true, ContextCompat.getColor(this.f4639a, this.f4640b), a(), 0.0f, 0.0f);
            cVar2.d(true, ContextCompat.getColor(this.f4639a, this.f4640b), b(), 0.0f, 0.0f);
            return cVar2.a();
        } else if (i3 == 2) {
            c cVar3 = new c();
            cVar3.b(true, ContextCompat.getColor(this.f4639a, this.f4640b), a(), 0.0f, 0.0f);
            cVar3.c(true, ContextCompat.getColor(this.f4639a, this.f4640b), 8.0f, 0.0f, 0.0f);
            cVar3.d(true, ContextCompat.getColor(this.f4639a, this.f4640b), b(), 0.0f, 0.0f);
            return cVar3.a();
        } else if (i3 != 3) {
            return null;
        } else {
            c cVar4 = new c();
            cVar4.b(true, ContextCompat.getColor(this.f4639a, this.f4640b), 0.0f, 0.0f, 0.0f);
            cVar4.c(true, ContextCompat.getColor(this.f4639a, this.f4640b), 0.0f, 0.0f, 0.0f);
            cVar4.d(true, ContextCompat.getColor(this.f4639a, this.f4640b), b(), 0.0f, 0.0f);
            return cVar4.a();
        }
    }
}
