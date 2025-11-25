package com.comod.view.magicindicator.buildins.commonnavigator.titles.badge;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import e.f.b.a.e.c.a.b;
import e.f.b.a.e.c.a.d;
import e.f.b.a.e.c.c.a.a;

/* loaded from: classes.dex */
public class BadgePagerTitleView extends FrameLayout implements b {

    /* renamed from: b  reason: collision with root package name */
    public d f1175b;

    /* renamed from: c  reason: collision with root package name */
    public View f1176c;

    /* renamed from: d  reason: collision with root package name */
    public boolean f1177d = true;

    /* renamed from: e  reason: collision with root package name */
    public a f1178e;

    /* renamed from: f  reason: collision with root package name */
    public a f1179f;

    public BadgePagerTitleView(Context context) {
        super(context);
    }

    @Override // e.f.b.a.e.c.a.d
    public void a(int i2, int i3) {
        d dVar = this.f1175b;
        if (dVar != null) {
            dVar.a(i2, i3);
        }
    }

    @Override // e.f.b.a.e.c.a.d
    public void b(int i2, int i3) {
        d dVar = this.f1175b;
        if (dVar != null) {
            dVar.b(i2, i3);
        }
        if (this.f1177d) {
            setBadgeView(null);
        }
    }

    public View getBadgeView() {
        return this.f1176c;
    }

    @Override // e.f.b.a.e.c.a.b
    public int getContentBottom() {
        d dVar = this.f1175b;
        if (dVar instanceof b) {
            return ((b) dVar).getContentBottom();
        }
        return getBottom();
    }

    @Override // e.f.b.a.e.c.a.b
    public int getContentLeft() {
        if (this.f1175b instanceof b) {
            return getLeft() + ((b) this.f1175b).getContentLeft();
        }
        return getLeft();
    }

    @Override // e.f.b.a.e.c.a.b
    public int getContentRight() {
        if (this.f1175b instanceof b) {
            return getLeft() + ((b) this.f1175b).getContentRight();
        }
        return getRight();
    }

    @Override // e.f.b.a.e.c.a.b
    public int getContentTop() {
        d dVar = this.f1175b;
        if (dVar instanceof b) {
            return ((b) dVar).getContentTop();
        }
        return getTop();
    }

    public d getInnerPagerTitleView() {
        return this.f1175b;
    }

    public a getXBadgeRule() {
        return this.f1178e;
    }

    public a getYBadgeRule() {
        return this.f1179f;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        super.onLayout(z, i2, i3, i4, i5);
        d dVar = this.f1175b;
        if ((dVar instanceof View) && this.f1176c != null) {
            int[] iArr = new int[14];
            View view = (View) dVar;
            iArr[0] = view.getLeft();
            iArr[1] = view.getTop();
            iArr[2] = view.getRight();
            iArr[3] = view.getBottom();
            d dVar2 = this.f1175b;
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
            a aVar = this.f1178e;
            if (aVar == null) {
                a aVar2 = this.f1179f;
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
        this.f1177d = z;
    }

    public void setBadgeView(View view) {
        if (this.f1176c != view) {
            this.f1176c = view;
            removeAllViews();
            if (this.f1175b instanceof View) {
                addView((View) this.f1175b, new LayoutParams(-1, -1));
            }
            if (this.f1176c != null) {
                addView(this.f1176c, new LayoutParams(-2, -2));
            }
        }
    }

    public void setInnerPagerTitleView(d dVar) {
        if (this.f1175b != dVar) {
            this.f1175b = dVar;
            removeAllViews();
            if (this.f1175b instanceof View) {
                addView((View) this.f1175b, new LayoutParams(-1, -1));
            }
            if (this.f1176c != null) {
                addView(this.f1176c, new LayoutParams(-2, -2));
            }
        }
    }

    public void setXBadgeRule(a aVar) {
        if (aVar == null) {
            this.f1178e = aVar;
        } else {
            aVar.a();
            throw null;
        }
    }

    public void setYBadgeRule(a aVar) {
        if (aVar == null) {
            this.f1179f = aVar;
        } else {
            aVar.a();
            throw null;
        }
    }

    @Override // e.f.b.a.e.c.a.d
    public void a(int i2, int i3, float f2, boolean z) {
        d dVar = this.f1175b;
        if (dVar != null) {
            dVar.a(i2, i3, f2, z);
        }
    }

    @Override // e.f.b.a.e.c.a.d
    public void b(int i2, int i3, float f2, boolean z) {
        d dVar = this.f1175b;
        if (dVar != null) {
            dVar.b(i2, i3, f2, z);
        }
    }
}
