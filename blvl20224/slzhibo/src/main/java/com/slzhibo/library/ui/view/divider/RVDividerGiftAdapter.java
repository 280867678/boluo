package com.slzhibo.library.ui.view.divider;

import android.content.Context;
import android.support.annotation.ColorRes;
import android.support.v4.content.ContextCompat;
import com.slzhibo.library.ui.view.divider.decoration.Y_DividerItemDecoration;
import e.t.a.h.f.c.a.b;
import e.t.a.h.f.c.a.c;

/* loaded from: classes2.dex */
public class RVDividerGiftAdapter extends Y_DividerItemDecoration {

    /* renamed from: a  reason: collision with root package name */
    public Context f4633a;

    /* renamed from: b  reason: collision with root package name */
    public int f4634b;

    /* renamed from: c  reason: collision with root package name */
    public float f4635c;

    /* renamed from: d  reason: collision with root package name */
    public boolean f4636d;

    public RVDividerGiftAdapter(Context context, @ColorRes int i2) {
        this(context, i2, false);
    }

    @Override // com.slzhibo.library.ui.view.divider.decoration.Y_DividerItemDecoration
    public b getDivider(int i2) {
        if (this.f4636d) {
            if (i2 != 0 && i2 != 1 && i2 != 2 && i2 != 3) {
                int i3 = i2 % 4;
                if (i3 != 0) {
                    if (i3 != 1) {
                        if (i3 == 2) {
                            c cVar = new c();
                            cVar.b(true, ContextCompat.getColor(this.f4633a, this.f4634b), 0.0f, 0.0f, 0.0f);
                            cVar.c(true, ContextCompat.getColor(this.f4633a, this.f4634b), 0.0f, 0.0f, 0.0f);
                            cVar.a(true, ContextCompat.getColor(this.f4633a, this.f4634b), this.f4635c, 0.0f, 0.0f);
                            return cVar.a();
                        } else if (i3 != 3) {
                            return null;
                        }
                    }
                    c cVar2 = new c();
                    cVar2.b(true, ContextCompat.getColor(this.f4633a, this.f4634b), this.f4635c, 0.0f, 0.0f);
                    cVar2.c(true, ContextCompat.getColor(this.f4633a, this.f4634b), this.f4635c, 0.0f, 0.0f);
                    cVar2.a(true, ContextCompat.getColor(this.f4633a, this.f4634b), this.f4635c, 0.0f, 0.0f);
                    return cVar2.a();
                }
                c cVar3 = new c();
                cVar3.b(true, ContextCompat.getColor(this.f4633a, this.f4634b), this.f4635c, 0.0f, 0.0f);
                cVar3.a(true, ContextCompat.getColor(this.f4633a, this.f4634b), this.f4635c, 0.0f, 0.0f);
                return cVar3.a();
            } else if (i2 == 0) {
                c cVar4 = new c();
                cVar4.b(true, ContextCompat.getColor(this.f4633a, this.f4634b), this.f4635c, 0.0f, 0.0f);
                cVar4.d(true, ContextCompat.getColor(this.f4633a, this.f4634b), this.f4635c, 0.0f, 0.0f);
                cVar4.a(true, ContextCompat.getColor(this.f4633a, this.f4634b), this.f4635c, 0.0f, 0.0f);
                return cVar4.a();
            } else if (i2 == 3) {
                c cVar5 = new c();
                cVar5.d(true, ContextCompat.getColor(this.f4633a, this.f4634b), this.f4635c, 0.0f, 0.0f);
                cVar5.b(true, ContextCompat.getColor(this.f4633a, this.f4634b), this.f4635c, 0.0f, 0.0f);
                cVar5.a(true, ContextCompat.getColor(this.f4633a, this.f4634b), this.f4635c, 0.0f, 0.0f);
                cVar5.c(true, ContextCompat.getColor(this.f4633a, this.f4634b), this.f4635c, 0.0f, 0.0f);
                return cVar5.a();
            } else {
                c cVar6 = new c();
                cVar6.d(true, ContextCompat.getColor(this.f4633a, this.f4634b), this.f4635c, 0.0f, 0.0f);
                cVar6.b(true, ContextCompat.getColor(this.f4633a, this.f4634b), this.f4635c, 0.0f, 0.0f);
                cVar6.a(true, ContextCompat.getColor(this.f4633a, this.f4634b), this.f4635c, 0.0f, 0.0f);
                return cVar6.a();
            }
        } else if (i2 != 0 && i2 != 1 && i2 != 2 && i2 != 3) {
            int i4 = i2 % 4;
            if (i4 == 0) {
                c cVar7 = new c();
                cVar7.a(true, ContextCompat.getColor(this.f4633a, this.f4634b), this.f4635c, 0.0f, 0.0f);
                return cVar7.a();
            } else if (i4 != 1 && i4 != 2 && i4 != 3) {
                return null;
            } else {
                c cVar8 = new c();
                cVar8.b(true, ContextCompat.getColor(this.f4633a, this.f4634b), this.f4635c, 0.0f, 0.0f);
                cVar8.a(true, ContextCompat.getColor(this.f4633a, this.f4634b), this.f4635c, 0.0f, 0.0f);
                return cVar8.a();
            }
        } else if (i2 == 0) {
            c cVar9 = new c();
            cVar9.d(true, ContextCompat.getColor(this.f4633a, this.f4634b), this.f4635c, 0.0f, 0.0f);
            cVar9.a(true, ContextCompat.getColor(this.f4633a, this.f4634b), this.f4635c, 0.0f, 0.0f);
            return cVar9.a();
        } else {
            c cVar10 = new c();
            cVar10.d(true, ContextCompat.getColor(this.f4633a, this.f4634b), this.f4635c, 0.0f, 0.0f);
            cVar10.b(true, ContextCompat.getColor(this.f4633a, this.f4634b), this.f4635c, 0.0f, 0.0f);
            cVar10.a(true, ContextCompat.getColor(this.f4633a, this.f4634b), this.f4635c, 0.0f, 0.0f);
            return cVar10.a();
        }
    }

    public RVDividerGiftAdapter(Context context, @ColorRes int i2, boolean z) {
        super(context);
        this.f4635c = 0.8f;
        this.f4636d = false;
        this.f4633a = context;
        this.f4634b = i2;
        this.f4636d = z;
    }
}
