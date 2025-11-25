package com.slzhibo.library.ui.view.divider;

import android.content.Context;
import android.support.annotation.ColorRes;
import android.support.v4.content.ContextCompat;
import com.slzhibo.library.ui.view.divider.decoration.Y_DividerItemDecoration;
import e.t.a.h.f.c.a.b;
import e.t.a.h.f.c.a.c;

/* loaded from: classes2.dex */
public class RVDividerWeekStarReward extends Y_DividerItemDecoration {

    /* renamed from: a  reason: collision with root package name */
    public Context f4678a;

    /* renamed from: b  reason: collision with root package name */
    public int f4679b;

    public RVDividerWeekStarReward(Context context, @ColorRes int i2) {
        super(context);
        this.f4678a = context;
        this.f4679b = i2;
    }

    @Override // com.slzhibo.library.ui.view.divider.decoration.Y_DividerItemDecoration
    public b getDivider(int i2) {
        int i3 = i2 % 2;
        if (i3 == 0) {
            c cVar = new c();
            cVar.c(true, ContextCompat.getColor(this.f4678a, this.f4679b), 5.0f, 0.0f, 0.0f);
            cVar.b(true, ContextCompat.getColor(this.f4678a, this.f4679b), 10.0f, 0.0f, 0.0f);
            cVar.a(true, ContextCompat.getColor(this.f4678a, this.f4679b), 10.0f, 0.0f, 0.0f);
            cVar.d(true, ContextCompat.getColor(this.f4678a, this.f4679b), 5.0f, 0.0f, 0.0f);
            return cVar.a();
        } else if (i3 != 1) {
            return null;
        } else {
            c cVar2 = new c();
            cVar2.b(true, ContextCompat.getColor(this.f4678a, this.f4679b), 5.0f, 0.0f, 0.0f);
            cVar2.c(true, ContextCompat.getColor(this.f4678a, this.f4679b), 10.0f, 0.0f, 0.0f);
            cVar2.a(true, ContextCompat.getColor(this.f4678a, this.f4679b), 10.0f, 0.0f, 0.0f);
            cVar2.d(true, ContextCompat.getColor(this.f4678a, this.f4679b), 5.0f, 0.0f, 0.0f);
            return cVar2.a();
        }
    }
}
