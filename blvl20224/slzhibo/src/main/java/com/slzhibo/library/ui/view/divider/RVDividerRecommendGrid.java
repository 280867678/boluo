package com.slzhibo.library.ui.view.divider;

import android.content.Context;
import android.support.annotation.ColorRes;
import android.support.v4.content.ContextCompat;
import com.slzhibo.library.ui.view.divider.decoration.Y_DividerItemDecoration;
import e.t.a.h.f.c.a.b;
import e.t.a.h.f.c.a.c;

/* loaded from: classes2.dex */
public class RVDividerRecommendGrid extends Y_DividerItemDecoration {

    /* renamed from: a  reason: collision with root package name */
    public Context f4674a;

    /* renamed from: b  reason: collision with root package name */
    public int f4675b;

    public RVDividerRecommendGrid(Context context, @ColorRes int i2) {
        super(context);
        this.f4674a = context;
        this.f4675b = i2;
    }

    @Override // com.slzhibo.library.ui.view.divider.decoration.Y_DividerItemDecoration
    public b getDivider(int i2) {
        if (i2 == 0) {
            c cVar = new c();
            cVar.c(false, ContextCompat.getColor(this.f4674a, this.f4675b), 0.0f, 0.0f, 0.0f);
            cVar.b(false, ContextCompat.getColor(this.f4674a, this.f4675b), 0.0f, 0.0f, 0.0f);
            cVar.d(false, ContextCompat.getColor(this.f4674a, this.f4675b), 0.0f, 0.0f, 0.0f);
            cVar.a(false, ContextCompat.getColor(this.f4674a, this.f4675b), 0.0f, 0.0f, 0.0f);
            return cVar.a();
        }
        int i3 = i2 % 3;
        if (i3 == 0) {
            c cVar2 = new c();
            cVar2.c(true, ContextCompat.getColor(this.f4674a, this.f4675b), 16.0f, 0.0f, 0.0f);
            return cVar2.a();
        } else if (i3 == 1) {
            c cVar3 = new c();
            cVar3.b(true, ContextCompat.getColor(this.f4674a, this.f4675b), 16.0f, 0.0f, 0.0f);
            return cVar3.a();
        } else if (i3 != 2) {
            c cVar4 = new c();
            cVar4.c(false, ContextCompat.getColor(this.f4674a, this.f4675b), 0.0f, 0.0f, 0.0f);
            cVar4.b(false, ContextCompat.getColor(this.f4674a, this.f4675b), 0.0f, 0.0f, 0.0f);
            cVar4.d(false, ContextCompat.getColor(this.f4674a, this.f4675b), 0.0f, 0.0f, 0.0f);
            cVar4.a(false, ContextCompat.getColor(this.f4674a, this.f4675b), 0.0f, 0.0f, 0.0f);
            return cVar4.a();
        } else {
            c cVar5 = new c();
            cVar5.b(true, ContextCompat.getColor(this.f4674a, this.f4675b), 8.0f, 0.0f, 0.0f);
            cVar5.c(true, ContextCompat.getColor(this.f4674a, this.f4675b), 8.0f, 0.0f, 0.0f);
            return cVar5.a();
        }
    }
}
