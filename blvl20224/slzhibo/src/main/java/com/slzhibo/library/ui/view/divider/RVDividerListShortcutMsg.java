package com.slzhibo.library.ui.view.divider;

import android.content.Context;
import android.support.annotation.ColorRes;
import android.support.v4.content.ContextCompat;
import com.slzhibo.library.ui.view.divider.decoration.Y_DividerItemDecoration;
import e.t.a.h.f.c.a.b;
import e.t.a.h.f.c.a.c;

/* loaded from: classes2.dex */
public class RVDividerListShortcutMsg extends Y_DividerItemDecoration {

    /* renamed from: a  reason: collision with root package name */
    public Context f4650a;

    /* renamed from: b  reason: collision with root package name */
    public int f4651b;

    /* renamed from: c  reason: collision with root package name */
    public float f4652c = 1.0f;

    public RVDividerListShortcutMsg(Context context, @ColorRes int i2) {
        super(context);
        this.f4650a = context;
        this.f4651b = i2;
    }

    @Override // com.slzhibo.library.ui.view.divider.decoration.Y_DividerItemDecoration
    public b getDivider(int i2) {
        if (i2 == 0) {
            c cVar = new c();
            cVar.a(false, ContextCompat.getColor(this.f4650a, this.f4651b), 0.0f, 0.0f, 0.0f);
            return cVar.a();
        }
        c cVar2 = new c();
        cVar2.d(true, ContextCompat.getColor(this.f4650a, this.f4651b), this.f4652c, 0.0f, 0.0f);
        return cVar2.a();
    }
}
