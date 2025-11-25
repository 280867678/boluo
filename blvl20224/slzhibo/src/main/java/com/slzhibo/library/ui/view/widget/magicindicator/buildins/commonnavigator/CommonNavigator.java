package com.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator;

import android.content.Context;
import android.database.DataSetObserver;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import e.t.a.h.f.k.u.b;
import e.t.a.h.f.k.u.e.c.a.c;
import e.t.a.h.f.k.u.e.c.a.d;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public class CommonNavigator extends FrameLayout implements e.t.a.h.f.k.u.d.a, b.a {

    /* renamed from: b  reason: collision with root package name */
    public HorizontalScrollView f5250b;

    /* renamed from: c  reason: collision with root package name */
    public LinearLayout f5251c;

    /* renamed from: d  reason: collision with root package name */
    public LinearLayout f5252d;

    /* renamed from: e  reason: collision with root package name */
    public c f5253e;

    /* renamed from: f  reason: collision with root package name */
    public e.t.a.h.f.k.u.e.c.a.a f5254f;

    /* renamed from: h  reason: collision with root package name */
    public boolean f5256h;

    /* renamed from: i  reason: collision with root package name */
    public boolean f5257i;
    public int m;
    public int n;
    public boolean o;
    public float j = 0.5f;
    public boolean k = true;
    public boolean l = true;
    public boolean p = true;
    public List<e.t.a.h.f.k.u.e.c.b.a> q = new ArrayList();
    public DataSetObserver r = new a();

    /* renamed from: g  reason: collision with root package name */
    public b f5255g = new b();

    /* loaded from: classes2.dex */
    public class a extends DataSetObserver {
        public a() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            CommonNavigator.this.f5255g.e(CommonNavigator.this.f5254f.a());
            CommonNavigator.this.c();
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
        }
    }

    public CommonNavigator(Context context) {
        super(context);
        this.f5255g.setNavigatorScrollListener(this);
    }

    @Override // e.t.a.h.f.k.u.d.a
    public void b() {
    }

    public final void d() {
        LinearLayout.LayoutParams layoutParams;
        int c2 = this.f5255g.c();
        for (int i2 = 0; i2 < c2; i2++) {
            d a2 = this.f5254f.a(getContext(), i2);
            if (a2 instanceof View) {
                View view = (View) a2;
                if (this.f5256h) {
                    layoutParams = new LinearLayout.LayoutParams(0, -1);
                    layoutParams.weight = this.f5254f.b(getContext(), i2);
                } else {
                    layoutParams = new LinearLayout.LayoutParams(-2, -1);
                }
                this.f5251c.addView(view, layoutParams);
            }
        }
        e.t.a.h.f.k.u.e.c.a.a aVar = this.f5254f;
        if (aVar != null) {
            this.f5253e = aVar.a(getContext());
            if (this.f5253e instanceof View) {
                this.f5252d.addView((View) this.f5253e, new LayoutParams(-1, -1));
            }
        }
    }

    public final void e() {
        this.q.clear();
        int c2 = this.f5255g.c();
        for (int i2 = 0; i2 < c2; i2++) {
            e.t.a.h.f.k.u.e.c.b.a aVar = new e.t.a.h.f.k.u.e.c.b.a();
            View childAt = this.f5251c.getChildAt(i2);
            if (childAt != null) {
                aVar.f13616a = childAt.getLeft();
                aVar.f13617b = childAt.getTop();
                aVar.f13618c = childAt.getRight();
                aVar.f13619d = childAt.getBottom();
                if (childAt instanceof e.t.a.h.f.k.u.e.c.a.b) {
                    e.t.a.h.f.k.u.e.c.a.b bVar = (e.t.a.h.f.k.u.e.c.a.b) childAt;
                    aVar.f13620e = bVar.getContentLeft();
                    aVar.f13621f = bVar.getContentTop();
                    aVar.f13622g = bVar.getContentRight();
                    aVar.f13623h = bVar.getContentBottom();
                } else {
                    aVar.f13620e = aVar.f13616a;
                    aVar.f13621f = aVar.f13617b;
                    aVar.f13622g = aVar.f13618c;
                    aVar.f13623h = aVar.f13619d;
                }
            }
            this.q.add(aVar);
        }
    }

    public e.t.a.h.f.k.u.e.c.a.a getAdapter() {
        return this.f5254f;
    }

    public int getLeftPadding() {
        return this.n;
    }

    public c getPagerIndicator() {
        return this.f5253e;
    }

    public int getRightPadding() {
        return this.m;
    }

    public float getScrollPivotX() {
        return this.j;
    }

    public LinearLayout getTitleContainer() {
        return this.f5251c;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        super.onLayout(z, i2, i3, i4, i5);
        if (this.f5254f != null) {
            e();
            c cVar = this.f5253e;
            if (cVar != null) {
                cVar.a(this.q);
            }
            if (this.p && this.f5255g.b() == 0) {
                onPageSelected(this.f5255g.a());
                onPageScrolled(this.f5255g.a(), 0.0f, 0);
            }
        }
    }

    @Override // e.t.a.h.f.k.u.d.a
    public void onPageScrollStateChanged(int i2) {
        if (this.f5254f != null) {
            this.f5255g.c(i2);
            c cVar = this.f5253e;
            if (cVar != null) {
                cVar.onPageScrollStateChanged(i2);
            }
        }
    }

    @Override // e.t.a.h.f.k.u.d.a
    public void onPageScrolled(int i2, float f2, int i3) {
        if (this.f5254f != null) {
            this.f5255g.a(i2, f2, i3);
            c cVar = this.f5253e;
            if (cVar != null) {
                cVar.onPageScrolled(i2, f2, i3);
            }
            if (this.f5250b != null && this.q.size() > 0 && i2 >= 0 && i2 < this.q.size() && this.l) {
                int min = Math.min(this.q.size() - 1, i2);
                int min2 = Math.min(this.q.size() - 1, i2 + 1);
                float a2 = this.q.get(min).a() - (this.f5250b.getWidth() * this.j);
                this.f5250b.scrollTo((int) (a2 + (((this.q.get(min2).a() - (this.f5250b.getWidth() * this.j)) - a2) * f2)), 0);
            }
        }
    }

    @Override // e.t.a.h.f.k.u.d.a
    public void onPageSelected(int i2) {
        if (this.f5254f != null) {
            this.f5255g.d(i2);
            c cVar = this.f5253e;
            if (cVar != null) {
                cVar.onPageSelected(i2);
            }
        }
    }

    public void setAdapter(e.t.a.h.f.k.u.e.c.a.a aVar) {
        e.t.a.h.f.k.u.e.c.a.a aVar2 = this.f5254f;
        if (aVar2 != aVar) {
            if (aVar2 != null) {
                aVar2.b(this.r);
            }
            this.f5254f = aVar;
            e.t.a.h.f.k.u.e.c.a.a aVar3 = this.f5254f;
            if (aVar3 != null) {
                aVar3.a(this.r);
                this.f5255g.e(this.f5254f.a());
                if (this.f5251c != null) {
                    this.f5254f.b();
                    return;
                }
                return;
            }
            this.f5255g.e(0);
            c();
        }
    }

    public void setAdjustMode(boolean z) {
        this.f5256h = z;
    }

    public void setEnablePivotScroll(boolean z) {
        this.f5257i = z;
    }

    public void setFollowTouch(boolean z) {
        this.l = z;
    }

    public void setIndicatorOnTop(boolean z) {
        this.o = z;
    }

    public void setLeftPadding(int i2) {
        this.n = i2;
    }

    public void setReselectWhenLayout(boolean z) {
        this.p = z;
    }

    public void setRightPadding(int i2) {
        this.m = i2;
    }

    public void setScrollPivotX(float f2) {
        this.j = f2;
    }

    public void setSkimOver(boolean z) {
        this.f5255g.a(z);
    }

    public void setSmoothScroll(boolean z) {
        this.k = z;
    }

    @Override // e.t.a.h.f.k.u.d.a
    public void a() {
        c();
    }

    @Override // e.t.a.h.f.k.u.b.a
    public void b(int i2, int i3, float f2, boolean z) {
        LinearLayout linearLayout = this.f5251c;
        if (linearLayout != null) {
            View childAt = linearLayout.getChildAt(i2);
            if (childAt instanceof d) {
                ((d) childAt).b(i2, i3, f2, z);
            }
        }
    }

    public final void c() {
        View view;
        removeAllViews();
        if (this.f5256h) {
            view = LayoutInflater.from(getContext()).inflate(R$layout.fq_pager_navigator_layout_no_scroll, this);
        } else {
            view = LayoutInflater.from(getContext()).inflate(R$layout.fq_pager_navigator_layout, this);
        }
        this.f5250b = (HorizontalScrollView) view.findViewById(R$id.scroll_view);
        this.f5251c = (LinearLayout) view.findViewById(R$id.title_container);
        this.f5251c.setPadding(this.n, 0, this.m, 0);
        this.f5252d = (LinearLayout) view.findViewById(R$id.indicator_container);
        if (this.o) {
            this.f5252d.getParent().bringChildToFront(this.f5252d);
        }
        d();
    }

    @Override // e.t.a.h.f.k.u.b.a
    public void a(int i2, int i3, float f2, boolean z) {
        LinearLayout linearLayout = this.f5251c;
        if (linearLayout != null) {
            View childAt = linearLayout.getChildAt(i2);
            if (childAt instanceof d) {
                ((d) childAt).a(i2, i3, f2, z);
            }
        }
    }

    @Override // e.t.a.h.f.k.u.b.a
    public void b(int i2, int i3) {
        LinearLayout linearLayout = this.f5251c;
        if (linearLayout != null) {
            View childAt = linearLayout.getChildAt(i2);
            if (childAt instanceof d) {
                ((d) childAt).b(i2, i3);
            }
            if (!this.f5256h && !this.l && this.f5250b != null && this.q.size() > 0) {
                e.t.a.h.f.k.u.e.c.b.a aVar = this.q.get(Math.min(this.q.size() - 1, i2));
                if (this.f5257i) {
                    float a2 = aVar.a() - (this.f5250b.getWidth() * this.j);
                    if (this.k) {
                        this.f5250b.smoothScrollTo((int) a2, 0);
                    } else {
                        this.f5250b.scrollTo((int) a2, 0);
                    }
                } else {
                    int scrollX = this.f5250b.getScrollX();
                    int i4 = aVar.f13616a;
                    if (scrollX <= i4) {
                        int scrollX2 = this.f5250b.getScrollX() + getWidth();
                        int i5 = aVar.f13618c;
                        if (scrollX2 >= i5) {
                            return;
                        }
                        if (this.k) {
                            this.f5250b.smoothScrollTo(i5 - getWidth(), 0);
                        } else {
                            this.f5250b.scrollTo(i5 - getWidth(), 0);
                        }
                    } else if (this.k) {
                        this.f5250b.smoothScrollTo(i4, 0);
                    } else {
                        this.f5250b.scrollTo(i4, 0);
                    }
                }
            }
        }
    }

    @Override // e.t.a.h.f.k.u.b.a
    public void a(int i2, int i3) {
        LinearLayout linearLayout = this.f5251c;
        if (linearLayout != null) {
            View childAt = linearLayout.getChildAt(i2);
            if (childAt instanceof d) {
                ((d) childAt).a(i2, i3);
            }
        }
    }
}
