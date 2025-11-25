package com.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.titles.badge;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import e.t.a.h.f.k.u.e.c.a.b;
import e.t.a.h.f.k.u.e.c.a.d;
import e.t.a.h.f.k.u.e.c.c.a.a;

/* loaded from: classes2.dex */
public class BadgePagerTitleView extends FrameLayout implements b {

    /* renamed from: b  reason: collision with root package name */
    public d f5308b;

    /* renamed from: c  reason: collision with root package name */
    public View f5309c;

    /* renamed from: d  reason: collision with root package name */
    public boolean f5310d = true;

    /* renamed from: e  reason: collision with root package name */
    public a f5311e;

    /* renamed from: f  reason: collision with root package name */
    public a f5312f;

    public BadgePagerTitleView(Context context) {
        super(context);
    }

    @Override // e.t.a.h.f.k.u.e.c.a.d
    public void a(int i2, int i3) {
        d dVar = this.f5308b;
        if (dVar != null) {
            dVar.a(i2, i3);
        }
    }

    @Override // e.t.a.h.f.k.u.e.c.a.d
    public void b(int i2, int i3) {
        d dVar = this.f5308b;
        if (dVar != null) {
            dVar.b(i2, i3);
        }
        if (this.f5310d) {
            setBadgeView(null);
        }
    }

    public View getBadgeView() {
        return this.f5309c;
    }

    @Override // e.t.a.h.f.k.u.e.c.a.b
    public int getContentBottom() {
        d dVar = this.f5308b;
        if (dVar instanceof b) {
            return ((b) dVar).getContentBottom();
        }
        return getBottom();
    }

    @Override // e.t.a.h.f.k.u.e.c.a.b
    public int getContentLeft() {
        if (this.f5308b instanceof b) {
            return getLeft() + ((b) this.f5308b).getContentLeft();
        }
        return getLeft();
    }

    @Override // e.t.a.h.f.k.u.e.c.a.b
    public int getContentRight() {
        if (this.f5308b instanceof b) {
            return getLeft() + ((b) this.f5308b).getContentRight();
        }
        return getRight();
    }

    @Override // e.t.a.h.f.k.u.e.c.a.b
    public int getContentTop() {
        d dVar = this.f5308b;
        if (dVar instanceof b) {
            return ((b) dVar).getContentTop();
        }
        return getTop();
    }

    public d getInnerPagerTitleView() {
        return this.f5308b;
    }

    public a getXBadgeRule() {
        return this.f5311e;
    }

    public a getYBadgeRule() {
        return this.f5312f;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        super.onLayout(z, i2, i3, i4, i5);
        d dVar = this.f5308b;
        if ((dVar instanceof View) && this.f5309c != null) {
            int[] iArr = new int[14];
            View view = (View) dVar;
            iArr[0] = view.getLeft();
            iArr[1] = view.getTop();
            iArr[2] = view.getRight();
            iArr[3] = view.getBottom();
            d dVar2 = this.f5308b;
            if (dVar2 instanceof b) {
                b bVar = (b) dVar2;
                iArr[4] = bVar.getContentLeft();
                iArr[5] = bVar.getContentTop();
                iArr[6] = bVar.getContentRight();
                iArr[7] = bVar.getContentBottom();
            } else {
                for (int i6 = 4; i6 < 8; i6++) {
                    iArr[i6] = iArr[i6 - 4];
                }
            }
            iArr[8] = view.getWidth() / 2;
            iArr[9] = view.getHeight() / 2;
            iArr[10] = iArr[4] / 2;
            iArr[11] = iArr[5] / 2;
            iArr[12] = iArr[6] + ((iArr[2] - iArr[6]) / 2);
            iArr[13] = iArr[7] + ((iArr[3] - iArr[7]) / 2);
            a aVar = this.f5311e;
            if (aVar == null) {
                a aVar2 = this.f5312f;
                if (aVar2 != null) {
                    aVar2.a();
                    throw null;
                }
                return;
            }
            aVar.a();
            throw null;
        }
    }

    public void setAutoCancelBadge(boolean z) {
        this.f5310d = z;
    }

    public void setBadgeView(View view) {
        if (this.f5309c != view) {
            this.f5309c = view;
            removeAllViews();
            if (this.f5308b instanceof View) {
                addView((View) this.f5308b, new LayoutParams(-1, -1));
            }
            if (this.f5309c != null) {
                addView(this.f5309c, new LayoutParams(-2, -2));
            }
        }
    }

    public void setInnerPagerTitleView(d dVar) {
        if (this.f5308b != dVar) {
            this.f5308b = dVar;
            removeAllViews();
            if (this.f5308b instanceof View) {
                addView((View) this.f5308b, new LayoutParams(-1, -1));
            }
            if (this.f5309c != null) {
                addView(this.f5309c, new LayoutParams(-2, -2));
            }
        }
    }

    public void setXBadgeRule(a aVar) {
        if (aVar == null) {
            this.f5311e = aVar;
        } else {
            aVar.a();
            throw null;
        }
    }

    public void setYBadgeRule(a aVar) {
        if (aVar == null) {
            this.f5312f = aVar;
        } else {
            aVar.a();
            throw null;
        }
    }

    @Override // e.t.a.h.f.k.u.e.c.a.d
    public void a(int i2, int i3, float f2, boolean z) {
        d dVar = this.f5308b;
        if (dVar != null) {
            dVar.a(i2, i3, f2, z);
        }
    }

    @Override // e.t.a.h.f.k.u.e.c.a.d
    public void b(int i2, int i3, float f2, boolean z) {
        d dVar = this.f5308b;
        if (dVar != null) {
            dVar.b(i2, i3, f2, z);
        }
    }
}
