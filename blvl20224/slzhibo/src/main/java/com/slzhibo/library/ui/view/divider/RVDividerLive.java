package com.slzhibo.library.ui.view.divider;

import android.content.Context;
import android.support.annotation.ColorRes;
import android.support.v4.content.ContextCompat;
import com.slzhibo.library.ui.view.divider.decoration.Y_DividerItemDecoration;
import e.t.a.h.f.c.a.b;
import e.t.a.h.f.c.a.c;

/* loaded from: classes2.dex */
public class RVDividerLive extends Y_DividerItemDecoration {
    public int colorRes;
    public Context context;
    public boolean isHeadView;
    public boolean isHeadViewWidth;
    public final float widthDp;

    public RVDividerLive(Context context, @ColorRes int i2) {
        super(context);
        this.isHeadView = false;
        this.isHeadViewWidth = true;
        this.widthDp = 10.0f;
        this.context = context;
        this.colorRes = i2;
    }

    private float getHeadViewWidthDp() {
        return this.isHeadViewWidth ? 10.0f : 0.0f;
    }

    private float getTopDp(int i2) {
        return this.isHeadView ? (i2 == 1 || i2 == 2) ? 10.0f : 0.0f : (i2 == 0 || i2 == 1) ? 10.0f : 0.0f;
    }

    @Override // com.slzhibo.library.ui.view.divider.decoration.Y_DividerItemDecoration
    public b getDivider(int i2) {
        if (!this.isHeadView) {
            int i3 = i2 % 2;
            if (i3 == 0) {
                c cVar = new c();
                cVar.c(true, ContextCompat.getColor(this.context, this.colorRes), 5.0f, 0.0f, 0.0f);
                cVar.b(true, ContextCompat.getColor(this.context, this.colorRes), 10.0f, 0.0f, 0.0f);
                cVar.a(true, ContextCompat.getColor(this.context, this.colorRes), 10.0f, 0.0f, 0.0f);
                cVar.d(true, ContextCompat.getColor(this.context, this.colorRes), getTopDp(i2), 0.0f, 0.0f);
                return cVar.a();
            } else if (i3 == 1) {
                c cVar2 = new c();
                cVar2.b(true, ContextCompat.getColor(this.context, this.colorRes), 5.0f, 0.0f, 0.0f);
                cVar2.c(true, ContextCompat.getColor(this.context, this.colorRes), 10.0f, 0.0f, 0.0f);
                cVar2.a(true, ContextCompat.getColor(this.context, this.colorRes), 10.0f, 0.0f, 0.0f);
                cVar2.d(true, ContextCompat.getColor(this.context, this.colorRes), getTopDp(i2), 0.0f, 0.0f);
                return cVar2.a();
            }
        } else if (i2 == 0) {
            c cVar3 = new c();
            cVar3.c(true, ContextCompat.getColor(this.context, this.colorRes), getHeadViewWidthDp(), 0.0f, 0.0f);
            cVar3.b(true, ContextCompat.getColor(this.context, this.colorRes), getHeadViewWidthDp(), 0.0f, 0.0f);
            cVar3.d(true, ContextCompat.getColor(this.context, this.colorRes), getHeadViewWidthDp(), 0.0f, 0.0f);
            cVar3.a(false, ContextCompat.getColor(this.context, this.colorRes), 0.0f, 0.0f, 0.0f);
            return cVar3.a();
        } else {
            int i4 = i2 % 2;
            if (i4 == 0) {
                c cVar4 = new c();
                cVar4.b(true, ContextCompat.getColor(this.context, this.colorRes), 5.0f, 0.0f, 0.0f);
                cVar4.c(true, ContextCompat.getColor(this.context, this.colorRes), 10.0f, 0.0f, 0.0f);
                cVar4.a(true, ContextCompat.getColor(this.context, this.colorRes), 10.0f, 0.0f, 0.0f);
                cVar4.d(true, ContextCompat.getColor(this.context, this.colorRes), getTopDp(i2), 0.0f, 0.0f);
                return cVar4.a();
            } else if (i4 == 1) {
                c cVar5 = new c();
                cVar5.c(true, ContextCompat.getColor(this.context, this.colorRes), 5.0f, 0.0f, 0.0f);
                cVar5.b(true, ContextCompat.getColor(this.context, this.colorRes), 10.0f, 0.0f, 0.0f);
                cVar5.a(true, ContextCompat.getColor(this.context, this.colorRes), 10.0f, 0.0f, 0.0f);
                cVar5.d(true, ContextCompat.getColor(this.context, this.colorRes), getTopDp(i2), 0.0f, 0.0f);
                return cVar5.a();
            }
        }
        return null;
    }

    public RVDividerLive(Context context, @ColorRes int i2, boolean z, boolean z2) {
        super(context);
        this.isHeadView = false;
        this.isHeadViewWidth = true;
        this.widthDp = 10.0f;
        this.context = context;
        this.colorRes = i2;
        this.isHeadView = z;
        this.isHeadViewWidth = z2;
    }
}
