package com.comod.view.magicindicator.buildins.commonnavigator;

import android.content.Context;
import android.database.DataSetObserver;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import com.comod.view.magicindicator.R$id;
import com.comod.view.magicindicator.R$layout;
import e.f.b.a.b;
import e.f.b.a.e.c.a.c;
import e.f.b.a.e.c.a.d;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public class CommonNavigator extends FrameLayout implements e.f.b.a.d.a, b.a {

    /* renamed from: b  reason: collision with root package name */
    public HorizontalScrollView f1109b;

    /* renamed from: c  reason: collision with root package name */
    public LinearLayout f1110c;

    /* renamed from: d  reason: collision with root package name */
    public LinearLayout f1111d;

    /* renamed from: e  reason: collision with root package name */
    public c f1112e;

    /* renamed from: f  reason: collision with root package name */
    public e.f.b.a.e.c.a.a f1113f;

    /* renamed from: h  reason: collision with root package name */
    public boolean f1115h;

    /* renamed from: i  reason: collision with root package name */
    public boolean f1116i;
    public int m;
    public int n;
    public boolean o;
    public float j = 0.5f;
    public boolean k = true;
    public boolean l = true;
    public boolean p = true;
    public List<e.f.b.a.e.c.b.a> q = new ArrayList();
    public DataSetObserver r = new a();

    /* renamed from: g  reason: collision with root package name */
    public b f1114g = new b();

    /* loaded from: classes.dex */
    public class a extends DataSetObserver {
        public a() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            CommonNavigator.this.f1114g.e(CommonNavigator.this.f1113f.a());
            CommonNavigator.this.c();
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
        }
    }

    public CommonNavigator(Context context) {
        super(context);
        this.f1114g.setNavigatorScrollListener(this);
    }

    @Override // e.f.b.a.d.a
    public void b() {
    }

    public final void d() {
        LinearLayout.LayoutParams layoutParams;
        int c2 = this.f1114g.c();
        for (int i2 = 0; i2 < c2; i2++) {
            d a2 = this.f1113f.a(getContext(), i2);
            if (a2 instanceof View) {
                View view = (View) a2;
                if (this.f1115h) {
                    layoutParams = new LinearLayout.LayoutParams(0, -1);
                    layoutParams.weight = this.f1113f.b(getContext(), i2);
                } else {
                    layoutParams = new LinearLayout.LayoutParams(-2, -1);
                }
                this.f1110c.addView(view, layoutParams);
            }
        }
        e.f.b.a.e.c.a.a aVar = this.f1113f;
        if (aVar != null) {
            this.f1112e = aVar.a(getContext());
            if (this.f1112e instanceof View) {
                this.f1111d.addView((View) this.f1112e, new LayoutParams(-1, -1));
            }
        }
    }

    public final void e() {
        this.q.clear();
        int c2 = this.f1114g.c();
        for (int i2 = 0; i2 < c2; i2++) {
            e.f.b.a.e.c.b.a aVar = new e.f.b.a.e.c.b.a();
            View childAt = this.f1110c.getChildAt(i2);
            if (childAt != null) {
                aVar.f8777a = childAt.getLeft();
                aVar.f8778b = childAt.getTop();
                aVar.f8779c = childAt.getRight();
                aVar.f8780d = childAt.getBottom();
                if (childAt instanceof e.f.b.a.e.c.a.b) {
                    e.f.b.a.e.c.a.b bVar = (e.f.b.a.e.c.a.b) childAt;
                    aVar.f8781e = bVar.getContentLeft();
                    aVar.f8782f = bVar.getContentTop();
                    aVar.f8783g = bVar.getContentRight();
                    aVar.f8784h = bVar.getContentBottom();
                } else {
                    aVar.f8781e = aVar.f8777a;
                    aVar.f8782f = aVar.f8778b;
                    aVar.f8783g = aVar.f8779c;
                    aVar.f8784h = aVar.f8780d;
                }
            }
            this.q.add(aVar);
        }
    }

    public e.f.b.a.e.c.a.a getAdapter() {
        return this.f1113f;
    }

    public int getLeftPadding() {
        return this.n;
    }

    public c getPagerIndicator() {
        return this.f1112e;
    }

    public int getRightPadding() {
        return this.m;
    }

    public float getScrollPivotX() {
        return this.j;
    }

    public LinearLayout getTitleContainer() {
        return this.f1110c;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        super.onLayout(z, i2, i3, i4, i5);
        if (this.f1113f != null) {
            e();
            c cVar = this.f1112e;
            if (cVar != null) {
                cVar.a(this.q);
            }
            if (this.p && this.f1114g.b() == 0) {
                onPageSelected(this.f1114g.a());
                onPageScrolled(this.f1114g.a(), 0.0f, 0);
            }
        }
    }

    @Override // e.f.b.a.d.a
    public void onPageScrollStateChanged(int i2) {
        if (this.f1113f != null) {
            this.f1114g.c(i2);
            c cVar = this.f1112e;
            if (cVar != null) {
                cVar.onPageScrollStateChanged(i2);
            }
        }
    }

    @Override // e.f.b.a.d.a
    public void onPageScrolled(int i2, float f2, int i3) {
        if (this.f1113f != null) {
            this.f1114g.a(i2, f2, i3);
            c cVar = this.f1112e;
            if (cVar != null) {
                cVar.onPageScrolled(i2, f2, i3);
            }
            if (this.f1109b != null && this.q.size() > 0 && i2 >= 0 && i2 < this.q.size() && this.l) {
                int min = Math.min(this.q.size() - 1, i2);
                int min2 = Math.min(this.q.size() - 1, i2 + 1);
                float a2 = this.q.get(min).a() - (this.f1109b.getWidth() * this.j);
                this.f1109b.scrollTo((int) (a2 + (((this.q.get(min2).a() - (this.f1109b.getWidth() * this.j)) - a2) * f2)), 0);
            }
        }
    }

    @Override // e.f.b.a.d.a
    public void onPageSelected(int i2) {
        if (this.f1113f != null) {
            this.f1114g.d(i2);
            c cVar = this.f1112e;
            if (cVar != null) {
                cVar.onPageSelected(i2);
            }
        }
    }

    public void setAdapter(e.f.b.a.e.c.a.a aVar) {
        e.f.b.a.e.c.a.a aVar2 = this.f1113f;
        if (aVar2 != aVar) {
            if (aVar2 != null) {
                aVar2.b(this.r);
            }
            this.f1113f = aVar;
            e.f.b.a.e.c.a.a aVar3 = this.f1113f;
            if (aVar3 != null) {
                aVar3.a(this.r);
                this.f1114g.e(this.f1113f.a());
                if (this.f1110c != null) {
                    this.f1113f.b();
                    return;
                }
                return;
            }
            this.f1114g.e(0);
            c();
        }
    }

    public void setAdjustMode(boolean z) {
        this.f1115h = z;
    }

    public void setEnablePivotScroll(boolean z) {
        this.f1116i = z;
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
        this.f1114g.a(z);
    }

    public void setSmoothScroll(boolean z) {
        this.k = z;
    }

    @Override // e.f.b.a.d.a
    public void a() {
        c();
    }

    @Override // e.f.b.a.b.a
    public void b(int i2, int i3, float f2, boolean z) {
        LinearLayout linearLayout = this.f1110c;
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
        if (this.f1115h) {
            view = LayoutInflater.from(getContext()).inflate(R$layout.pager_navigator_layout_no_scroll, this);
        } else {
            view = LayoutInflater.from(getContext()).inflate(R$layout.pager_navigator_layout, this);
        }
        this.f1109b = (HorizontalScrollView) view.findViewById(R$id.scroll_view);
        this.f1110c = (LinearLayout) view.findViewById(R$id.title_container);
        this.f1110c.setPadding(this.n, 0, this.m, 0);
        this.f1111d = (LinearLayout) view.findViewById(R$id.indicator_container);
        if (this.o) {
            this.f1111d.getParent().bringChildToFront(this.f1111d);
        }
        d();
    }

    @Override // e.f.b.a.b.a
    public void a(int i2, int i3, float f2, boolean z) {
        LinearLayout linearLayout = this.f1110c;
        if (linearLayout != null) {
            View childAt = linearLayout.getChildAt(i2);
            if (childAt instanceof d) {
                ((d) childAt).a(i2, i3, f2, z);
            }
        }
    }

    @Override // e.f.b.a.b.a
    public void b(int i2, int i3) {
        LinearLayout linearLayout = this.f1110c;
        if (linearLayout != null) {
            View childAt = linearLayout.getChildAt(i2);
            if (childAt instanceof d) {
                ((d) childAt).b(i2, i3);
            }
            if (!this.f1115h && !this.l && this.f1109b != null && this.q.size() > 0) {
                e.f.b.a.e.c.b.a aVar = this.q.get(Math.min(this.q.size() - 1, i2));
                if (this.f1116i) {
                    float a2 = aVar.a() - (this.f1109b.getWidth() * this.j);
                    if (this.k) {
                        this.f1109b.smoothScrollTo((int) a2, 0);
                    } else {
                        this.f1109b.scrollTo((int) a2, 0);
                    }
                } else {
                    int scrollX = this.f1109b.getScrollX();
                    int i4 = aVar.f8777a;
                    if (scrollX <= i4) {
                        int scrollX2 = this.f1109b.getScrollX() + getWidth();
                        int i5 = aVar.f8779c;
                        if (scrollX2 >= i5) {
                            return;
                        }
                        if (this.k) {
                            this.f1109b.smoothScrollTo(i5 - getWidth(), 0);
                        } else {
                            this.f1109b.scrollTo(i5 - getWidth(), 0);
                        }
                    } else if (this.k) {
                        this.f1109b.smoothScrollTo(i4, 0);
                    } else {
                        this.f1109b.scrollTo(i4, 0);
                    }
                }
            }
        }
    }

    @Override // e.f.b.a.b.a
    public void a(int i2, int i3) {
        LinearLayout linearLayout = this.f1110c;
        if (linearLayout != null) {
            View childAt = linearLayout.getChildAt(i2);
            if (childAt instanceof d) {
                ((d) childAt).a(i2, i3);
            }
        }
    }
}
