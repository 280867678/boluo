package com.comod.baselib.view.banner;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.support.annotation.Dimension;
import android.support.annotation.DrawableRes;
import android.support.annotation.LayoutRes;
import android.support.annotation.NonNull;
import android.support.v4.view.PagerAdapter;
import android.support.v4.view.ViewPager;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.comod.baselib.R$drawable;
import com.comod.baselib.R$id;
import com.comod.baselib.R$layout;
import com.comod.baselib.R$styleable;
import com.comod.baselib.view.banner.XBannerViewPager;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public class XBanner extends RelativeLayout implements XBannerViewPager.a, ViewPager.OnPageChangeListener {
    public boolean A;
    public int B;
    public boolean C;
    public List<String> D;
    public int E;
    public d F;
    public LayoutParams G;
    public boolean H;
    public TextView I;
    public Drawable J;
    public boolean K;
    public int L;
    public boolean M;
    public boolean N;
    public boolean O;
    public Transformer P;
    public int Q;
    public ImageView R;
    public boolean S;
    public int T;
    public int U;
    public int V;
    public boolean W;
    public int a0;

    /* renamed from: b  reason: collision with root package name */
    public int f1002b;

    /* renamed from: c  reason: collision with root package name */
    public float f1003c;

    /* renamed from: d  reason: collision with root package name */
    public ViewPager.OnPageChangeListener f1004d;

    /* renamed from: e  reason: collision with root package name */
    public c f1005e;

    /* renamed from: f  reason: collision with root package name */
    public b f1006f;

    /* renamed from: g  reason: collision with root package name */
    public LinearLayout f1007g;

    /* renamed from: h  reason: collision with root package name */
    public XBannerViewPager f1008h;

    /* renamed from: i  reason: collision with root package name */
    public int f1009i;
    public int j;
    public int k;
    public List<?> l;
    public List<View> m;
    public List<View> n;
    public boolean o;
    public boolean p;
    public int q;
    public boolean r;
    public int s;
    public int t;
    @DrawableRes
    public int u;
    @DrawableRes
    public int v;
    public Drawable w;
    public LayoutParams x;
    public TextView y;
    public int z;

    /* loaded from: classes.dex */
    public static class b implements Runnable {

        /* renamed from: b  reason: collision with root package name */
        public final WeakReference<XBanner> f1010b;

        @Override // java.lang.Runnable
        public void run() {
            XBanner xBanner = this.f1010b.get();
            if (xBanner != null) {
                if (xBanner.f1008h != null) {
                    xBanner.f1008h.setCurrentItem(xBanner.f1008h.getCurrentItem() + 1);
                }
                xBanner.g();
            }
        }

        public b(XBanner xBanner) {
            this.f1010b = new WeakReference<>(xBanner);
        }
    }

    /* loaded from: classes.dex */
    public interface c {
        void a(XBanner xBanner, Object obj, View view, int i2);
    }

    /* loaded from: classes.dex */
    public interface d {
        void a(XBanner xBanner, Object obj, View view, int i2);
    }

    /* loaded from: classes.dex */
    public class e extends PagerAdapter {

        /* loaded from: classes.dex */
        public class a extends e.f.a.e.b.b {

            /* renamed from: d  reason: collision with root package name */
            public final /* synthetic */ int f1012d;

            public a(int i2) {
                this.f1012d = i2;
            }

            @Override // e.f.a.e.b.b
            public void a(View view) {
                c cVar = XBanner.this.f1005e;
                XBanner xBanner = XBanner.this;
                cVar.a(xBanner, xBanner.l.get(this.f1012d), view, this.f1012d);
            }
        }

        public e() {
        }

        @Override // android.support.v4.view.PagerAdapter
        public void destroyItem(ViewGroup viewGroup, int i2, Object obj) {
        }

        @Override // android.support.v4.view.PagerAdapter
        public int getCount() {
            if (XBanner.this.o) {
                return 1;
            }
            if (!XBanner.this.p && !XBanner.this.O) {
                return XBanner.this.getRealCount();
            }
            return Integer.MAX_VALUE;
        }

        @Override // android.support.v4.view.PagerAdapter
        public int getItemPosition(Object obj) {
            return -2;
        }

        @Override // android.support.v4.view.PagerAdapter
        public Object instantiateItem(ViewGroup viewGroup, int i2) {
            if (XBanner.this.getRealCount() == 0) {
                return null;
            }
            int realCount = i2 % XBanner.this.getRealCount();
            View view = XBanner.this.m == null ? (View) XBanner.this.n.get(realCount) : (View) XBanner.this.m.get(i2 % XBanner.this.m.size());
            if (viewGroup.equals(view.getParent())) {
                viewGroup.removeView(view);
            }
            if (XBanner.this.f1005e != null && !XBanner.this.l.isEmpty()) {
                view.setOnClickListener(new a(realCount));
            }
            if (XBanner.this.F != null && !XBanner.this.l.isEmpty()) {
                d dVar = XBanner.this.F;
                XBanner xBanner = XBanner.this;
                dVar.a(xBanner, xBanner.l.get(realCount), view, realCount);
            }
            viewGroup.addView(view);
            return view;
        }

        @Override // android.support.v4.view.PagerAdapter
        public boolean isViewFromObject(View view, Object obj) {
            return view == obj;
        }
    }

    public XBanner(Context context) {
        this(context, null);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.p) {
            if ((!this.o) && (this.f1008h != null)) {
                int action = motionEvent.getAction();
                if (action == 0) {
                    float rawX = motionEvent.getRawX();
                    int left = this.f1008h.getLeft();
                    if (rawX >= left && rawX < e.f.a.e.b.e.a(getContext()) - left) {
                        h();
                    }
                } else if (action == 1 || action == 3 || action == 4) {
                    g();
                }
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public int getBannerCurrentItem() {
        List<?> list;
        if (this.f1008h == null || (list = this.l) == null || list.isEmpty()) {
            return -1;
        }
        return this.f1008h.getCurrentItem() % getRealCount();
    }

    public int getRealCount() {
        List<?> list = this.l;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public XBannerViewPager getViewPager() {
        return this.f1008h;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        g();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        d();
    }

    @Override // android.support.v4.view.ViewPager.OnPageChangeListener
    public void onPageScrollStateChanged(int i2) {
        ViewPager.OnPageChangeListener onPageChangeListener = this.f1004d;
        if (onPageChangeListener != null) {
            onPageChangeListener.onPageScrollStateChanged(i2);
        }
    }

    @Override // android.support.v4.view.ViewPager.OnPageChangeListener
    public void onPageScrolled(int i2, float f2, int i3) {
        List<String> list;
        List<?> list2;
        this.f1002b = i2;
        this.f1003c = f2;
        if (this.y == null || (list2 = this.l) == null || list2.isEmpty() || !(this.l.get(0) instanceof e.f.a.e.b.c)) {
            if (!(this.y == null || (list = this.D) == null || list.isEmpty())) {
                if (f2 > 0.5d) {
                    TextView textView = this.y;
                    List<String> list3 = this.D;
                    textView.setText(list3.get((i2 + 1) % list3.size()));
                    this.y.setAlpha(f2);
                } else {
                    TextView textView2 = this.y;
                    List<String> list4 = this.D;
                    textView2.setText(list4.get(i2 % list4.size()));
                    this.y.setAlpha(1.0f - f2);
                }
            }
        } else if (f2 > 0.5d) {
            TextView textView3 = this.y;
            List<?> list5 = this.l;
            textView3.setText(((e.f.a.e.b.c) list5.get((i2 + 1) % list5.size())).getXBannerTitle());
            this.y.setAlpha(f2);
        } else {
            TextView textView4 = this.y;
            List<?> list6 = this.l;
            textView4.setText(((e.f.a.e.b.c) list6.get(i2 % list6.size())).getXBannerTitle());
            this.y.setAlpha(1.0f - f2);
        }
        if (this.f1004d != null && getRealCount() != 0) {
            this.f1004d.onPageScrolled(i2 % getRealCount(), f2, i3);
        }
    }

    @Override // android.support.v4.view.ViewPager.OnPageChangeListener
    public void onPageSelected(int i2) {
        if (getRealCount() != 0) {
            int realCount = i2 % getRealCount();
            a(realCount);
            ViewPager.OnPageChangeListener onPageChangeListener = this.f1004d;
            if (onPageChangeListener != null) {
                onPageChangeListener.onPageSelected(realCount);
            }
        }
    }

    @Override // android.view.View
    public void onVisibilityChanged(@NonNull View view, int i2) {
        super.onVisibilityChanged(view, i2);
        if (i2 == 0) {
            g();
        } else if (8 == i2 || 4 == i2) {
            d();
        }
    }

    public void setAllowUserScrollable(boolean z) {
        this.r = z;
        XBannerViewPager xBannerViewPager = this.f1008h;
        if (xBannerViewPager != null) {
            xBannerViewPager.setIsAllowUserScroll(z);
        }
    }

    public void setAutoPalyTime(int i2) {
        this.q = i2;
    }

    public void setAutoPlayAble(boolean z) {
        this.p = z;
    }

    public void setBannerCurrentItem(int i2) {
        if (!(this.f1008h == null || this.l == null)) {
            if (i2 <= getRealCount() - 1) {
                if (this.p || this.O) {
                    int currentItem = this.f1008h.getCurrentItem();
                    int realCount = i2 - (currentItem % getRealCount());
                    if (realCount < 0) {
                        for (int i3 = -1; i3 >= realCount; i3--) {
                            this.f1008h.setCurrentItem(currentItem + i3, false);
                        }
                    } else if (realCount > 0) {
                        for (int i4 = 1; i4 <= realCount; i4++) {
                            this.f1008h.setCurrentItem(currentItem + i4, false);
                        }
                    }
                    if (this.p) {
                        g();
                        return;
                    }
                    return;
                }
                this.f1008h.setCurrentItem(i2, false);
            }
        }
    }

    public void setBannerData(@LayoutRes int i2, @NonNull List<? extends e.f.a.e.b.c> list) {
        this.n = new ArrayList();
        if (list == null) {
            list = new ArrayList<>();
        }
        for (int i3 = 0; i3 < list.size(); i3++) {
            this.n.add(View.inflate(getContext(), i2, null));
        }
        if (this.n.isEmpty()) {
            this.p = false;
            this.S = false;
        }
        if (this.p && this.n.size() < 3) {
            this.m = new ArrayList(this.n);
            this.m.add(View.inflate(getContext(), i2, null));
            if (this.m.size() == 2) {
                this.m.add(View.inflate(getContext(), i2, null));
            }
        }
        a(this.n, list);
    }

    public void setCustomPageTransformer(ViewPager.PageTransformer pageTransformer) {
        XBannerViewPager xBannerViewPager;
        if (pageTransformer != null && (xBannerViewPager = this.f1008h) != null) {
            xBannerViewPager.setPageTransformer(true, pageTransformer);
        }
    }

    @Deprecated
    public void setData(@LayoutRes int i2, @NonNull List<?> list, List<String> list2) {
        this.n = new ArrayList();
        if (list == null) {
            list = new ArrayList<>();
        }
        for (int i3 = 0; i3 < list.size(); i3++) {
            this.n.add(View.inflate(getContext(), i2, null));
        }
        if (this.n.isEmpty()) {
            this.p = false;
            this.S = false;
        }
        if (this.p && this.n.size() < 3) {
            this.m = new ArrayList(this.n);
            this.m.add(View.inflate(getContext(), i2, null));
            if (this.m.size() == 2) {
                this.m.add(View.inflate(getContext(), i2, null));
            }
        }
        a(this.n, list, list2);
    }

    public void setHandLoop(boolean z) {
        this.O = z;
    }

    public void setIsClipChildrenMode(boolean z) {
        this.S = z;
    }

    public void setOnItemClickListener(c cVar) {
        this.f1005e = cVar;
    }

    public void setOnPageChangeListener(ViewPager.OnPageChangeListener onPageChangeListener) {
        this.f1004d = onPageChangeListener;
    }

    public void setPageChangeDuration(int i2) {
        XBannerViewPager xBannerViewPager = this.f1008h;
        if (xBannerViewPager != null) {
            xBannerViewPager.setScrollDuration(i2);
        }
    }

    public void setPageTransformer(Transformer transformer) {
        this.P = transformer;
        XBannerViewPager xBannerViewPager = this.f1008h;
        if (xBannerViewPager != null && transformer != null) {
            xBannerViewPager.setPageTransformer(true, BasePageTransformer.a(transformer));
        }
    }

    public void setPointContainerPosition(int i2) {
        if (12 == i2) {
            this.G.addRule(12);
        } else if (10 == i2) {
            this.G.addRule(10);
        }
    }

    public void setPointPosition(int i2) {
        if (1 == i2) {
            this.x.addRule(14);
        } else if (i2 == 0) {
            this.x.addRule(9);
        } else if (2 == i2) {
            this.x.addRule(11);
        }
    }

    public void setPointsIsVisible(boolean z) {
        LinearLayout linearLayout = this.f1007g;
        if (linearLayout == null) {
            return;
        }
        if (z) {
            linearLayout.setVisibility(0);
        } else {
            linearLayout.setVisibility(8);
        }
    }

    public void setShowIndicatorOnlyOne(boolean z) {
        this.K = z;
    }

    public void setSlideScrollMode(int i2) {
        this.s = i2;
        XBannerViewPager xBannerViewPager = this.f1008h;
        if (xBannerViewPager != null) {
            xBannerViewPager.setOverScrollMode(i2);
        }
    }

    public void setViewPagerMargin(@Dimension int i2) {
        this.V = i2;
        XBannerViewPager xBannerViewPager = this.f1008h;
        if (xBannerViewPager != null) {
            xBannerViewPager.setPageMargin(e.f.a.e.b.e.a(getContext(), i2));
        }
    }

    @Deprecated
    public void setmAdapter(d dVar) {
        this.F = dVar;
    }

    public XBanner(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public void a(d dVar) {
        this.F = dVar;
    }

    public final void b() {
        RelativeLayout relativeLayout = new RelativeLayout(getContext());
        if (Build.VERSION.SDK_INT >= 16) {
            relativeLayout.setBackground(this.w);
        } else {
            relativeLayout.setBackgroundDrawable(this.w);
        }
        int i2 = this.k;
        int i3 = this.j;
        relativeLayout.setPadding(i2, i3, i2, i3);
        this.G = new LayoutParams(-1, -2);
        this.G.addRule(this.E);
        if (this.S) {
            LayoutParams layoutParams = this.G;
            int i4 = this.T;
            layoutParams.setMargins(i4, 0, i4, this.U);
        }
        addView(relativeLayout, this.G);
        this.x = new LayoutParams(-2, -2);
        if (this.H) {
            this.I = new TextView(getContext());
            this.I.setId(R$id.xbanner_pointId);
            this.I.setGravity(17);
            this.I.setSingleLine(true);
            this.I.setEllipsize(TextUtils.TruncateAt.END);
            this.I.setTextColor(this.z);
            this.I.setTextSize(0, this.B);
            this.I.setVisibility(4);
            Drawable drawable = this.J;
            if (drawable != null) {
                if (Build.VERSION.SDK_INT >= 16) {
                    this.I.setBackground(drawable);
                } else {
                    this.I.setBackgroundDrawable(drawable);
                }
            }
            relativeLayout.addView(this.I, this.x);
        } else {
            this.f1007g = new LinearLayout(getContext());
            this.f1007g.setOrientation(0);
            this.f1007g.setId(R$id.xbanner_pointId);
            relativeLayout.addView(this.f1007g, this.x);
        }
        LinearLayout linearLayout = this.f1007g;
        if (linearLayout != null) {
            if (this.A) {
                linearLayout.setVisibility(0);
            } else {
                linearLayout.setVisibility(8);
            }
        }
        LayoutParams layoutParams2 = new LayoutParams(-1, -2);
        layoutParams2.addRule(15);
        if (this.C) {
            this.y = new TextView(getContext());
            this.y.setGravity(16);
            this.y.setSingleLine(true);
            if (this.M) {
                this.y.setEllipsize(TextUtils.TruncateAt.MARQUEE);
                this.y.setMarqueeRepeatLimit(3);
                this.y.setSelected(true);
            } else {
                this.y.setEllipsize(TextUtils.TruncateAt.END);
            }
            this.y.setTextColor(this.z);
            this.y.setTextSize(0, this.B);
            relativeLayout.addView(this.y, layoutParams2);
        }
        int i5 = this.t;
        if (1 == i5) {
            this.x.addRule(14);
            layoutParams2.addRule(0, R$id.xbanner_pointId);
        } else if (i5 == 0) {
            this.x.addRule(9);
            this.y.setGravity(21);
            layoutParams2.addRule(1, R$id.xbanner_pointId);
        } else if (2 == i5) {
            this.x.addRule(11);
            layoutParams2.addRule(0, R$id.xbanner_pointId);
        }
        f();
    }

    public final void c() {
        XBannerViewPager xBannerViewPager = this.f1008h;
        if (xBannerViewPager != null && equals(xBannerViewPager.getParent())) {
            removeView(this.f1008h);
            this.f1008h = null;
        }
        this.f1008h = new XBannerViewPager(getContext());
        this.f1008h.setAdapter(new e());
        this.f1008h.addOnPageChangeListener(this);
        this.f1008h.setOverScrollMode(this.s);
        this.f1008h.setIsAllowUserScroll(this.r);
        setPageTransformer(this.P);
        setPageChangeDuration(this.L);
        LayoutParams layoutParams = new LayoutParams(-1, -1);
        layoutParams.setMargins(0, 0, 0, this.a0);
        if (this.S) {
            this.f1008h.setClipChildren(false);
            Object obj = this.l.get(0);
            if (obj instanceof e.f.a.e.b.c) {
                if (!(((e.f.a.e.b.c) obj).getXBannerUrl() instanceof Integer) && this.l.size() > 4) {
                    this.f1008h.setOffscreenPageLimit(3);
                }
            } else if (!(obj instanceof Integer) && this.l.size() > 4) {
                this.f1008h.setOffscreenPageLimit(3);
            }
            this.f1008h.setPageMargin(this.V);
            setClipChildren(false);
            int i2 = this.T;
            int i3 = this.U;
            layoutParams.setMargins(i2, i3, i2, this.a0 + i3);
        }
        addView(this.f1008h, 0, layoutParams);
        if (this.o || !this.p || getRealCount() == 0) {
            if (this.O && getRealCount() != 0) {
                this.f1008h.setCurrentItem(1073741823 - (1073741823 % getRealCount()), false);
            }
            a(0);
            return;
        }
        this.f1008h.setAutoPlayDelegate(this);
        this.f1008h.setCurrentItem(1073741823 - (1073741823 % getRealCount()), false);
        g();
    }

    public final void d() {
        h();
        if (!this.N && this.p && this.f1008h != null && getRealCount() > 0 && this.f1003c != 0.0f) {
            XBannerViewPager xBannerViewPager = this.f1008h;
            xBannerViewPager.setCurrentItem(xBannerViewPager.getCurrentItem() - 1, false);
            XBannerViewPager xBannerViewPager2 = this.f1008h;
            xBannerViewPager2.setCurrentItem(xBannerViewPager2.getCurrentItem() + 1, false);
        }
        this.N = false;
    }

    public final void e() {
        ImageView imageView = this.R;
        if (imageView != null && equals(imageView.getParent())) {
            removeView(this.R);
            this.R = null;
        }
    }

    public final void f() {
        if (this.Q != -1 && this.R == null) {
            this.R = new ImageView(getContext());
            this.R.setScaleType(ImageView.ScaleType.FIT_XY);
            this.R.setImageResource(this.Q);
            addView(this.R, new LayoutParams(-1, -1));
        }
    }

    public void g() {
        h();
        if (this.p) {
            postDelayed(this.f1006f, this.q);
        }
    }

    public void h() {
        if (this.p) {
            removeCallbacks(this.f1006f);
        }
    }

    public XBanner(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.o = false;
        this.p = true;
        this.q = 5000;
        this.r = true;
        this.s = 0;
        this.t = 1;
        this.A = true;
        this.E = 12;
        this.H = false;
        this.K = false;
        this.L = 1000;
        this.M = false;
        this.N = true;
        this.O = false;
        this.Q = -1;
        this.a0 = 0;
        a(context);
        a(context, attributeSet);
        b();
    }

    public final void a(Context context) {
        this.f1006f = new b();
        this.f1009i = e.f.a.e.b.e.a(context, 3.0f);
        this.j = e.f.a.e.b.e.a(context, 6.0f);
        this.k = e.f.a.e.b.e.a(context, 10.0f);
        this.T = e.f.a.e.b.e.a(context, 30.0f);
        this.U = e.f.a.e.b.e.a(context, 10.0f);
        this.V = e.f.a.e.b.e.a(context, 10.0f);
        this.B = e.f.a.e.b.e.b(context, 10.0f);
        this.P = Transformer.Default;
        this.z = -1;
        this.w = new ColorDrawable(Color.parseColor("#44aaaaaa"));
    }

    public final void a(Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.XBanner);
        if (obtainStyledAttributes != null) {
            this.p = obtainStyledAttributes.getBoolean(R$styleable.XBanner_isAutoPlay, true);
            this.O = obtainStyledAttributes.getBoolean(R$styleable.XBanner_isHandLoop, false);
            this.M = obtainStyledAttributes.getBoolean(R$styleable.XBanner_isTipsMarquee, false);
            this.q = obtainStyledAttributes.getInteger(R$styleable.XBanner_AutoPlayTime, 5000);
            this.A = obtainStyledAttributes.getBoolean(R$styleable.XBanner_pointsVisibility, true);
            this.t = obtainStyledAttributes.getInt(R$styleable.XBanner_pointsPosition, 1);
            this.k = obtainStyledAttributes.getDimensionPixelSize(R$styleable.XBanner_pointContainerLeftRightPadding, this.k);
            this.f1009i = obtainStyledAttributes.getDimensionPixelSize(R$styleable.XBanner_pointLeftRightPadding, this.f1009i);
            this.j = obtainStyledAttributes.getDimensionPixelSize(R$styleable.XBanner_pointTopBottomPadding, this.j);
            this.E = obtainStyledAttributes.getInt(R$styleable.XBanner_pointContainerPosition, 12);
            this.w = obtainStyledAttributes.getDrawable(R$styleable.XBanner_pointsContainerBackground);
            this.u = obtainStyledAttributes.getResourceId(R$styleable.XBanner_pointNormal, R$drawable.shape_point_normal);
            this.v = obtainStyledAttributes.getResourceId(R$styleable.XBanner_pointSelect, R$drawable.shape_point_select);
            this.z = obtainStyledAttributes.getColor(R$styleable.XBanner_tipTextColor, this.z);
            this.B = obtainStyledAttributes.getDimensionPixelSize(R$styleable.XBanner_tipTextSize, this.B);
            this.H = obtainStyledAttributes.getBoolean(R$styleable.XBanner_isShowNumberIndicator, this.H);
            this.J = obtainStyledAttributes.getDrawable(R$styleable.XBanner_numberIndicatorBacgroud);
            this.K = obtainStyledAttributes.getBoolean(R$styleable.XBanner_isShowIndicatorOnlyOne, this.K);
            this.L = obtainStyledAttributes.getInt(R$styleable.XBanner_pageChangeDuration, this.L);
            this.Q = obtainStyledAttributes.getResourceId(R$styleable.XBanner_placeholderDrawable, this.Q);
            this.S = obtainStyledAttributes.getBoolean(R$styleable.XBanner_isClipChildrenMode, false);
            this.T = obtainStyledAttributes.getDimensionPixelSize(R$styleable.XBanner_clipChildrenLeftRightMargin, this.T);
            this.U = obtainStyledAttributes.getDimensionPixelSize(R$styleable.XBanner_clipChildrenTopBottomMargin, this.U);
            this.V = obtainStyledAttributes.getDimensionPixelSize(R$styleable.XBanner_viewpagerMargin, this.V);
            this.W = obtainStyledAttributes.getBoolean(R$styleable.XBanner_isClipChildrenModeLessThree, false);
            this.C = obtainStyledAttributes.getBoolean(R$styleable.XBanner_isShowTips, false);
            this.a0 = obtainStyledAttributes.getDimensionPixelSize(R$styleable.XBanner_bannerBottomMargin, this.a0);
            obtainStyledAttributes.recycle();
        }
        if (this.S) {
            this.P = Transformer.Scale;
        }
    }

    public void setBannerData(@NonNull List<? extends e.f.a.e.b.c> list) {
        setBannerData(R$layout.xbanner_item_image_corner_5, list);
    }

    @Deprecated
    public void setData(@NonNull List<?> list, List<String> list2) {
        setData(R$layout.xbanner_item_image_corner_5, list, list2);
    }

    @Deprecated
    public final void a(@NonNull List<View> list, @NonNull List<?> list2, List<String> list3) {
        if (this.p && list.size() < 3 && this.m == null) {
            this.p = false;
        }
        if (!this.W && list.size() < 3) {
            this.S = false;
        }
        this.l = list2;
        this.D = list3;
        this.n = list;
        boolean z = true;
        if (list2.size() > 1) {
            z = false;
        }
        this.o = z;
        a();
        c();
        e();
        if (!list2.isEmpty()) {
            e();
        } else {
            f();
        }
    }

    public final void a(@NonNull List<View> list, @NonNull List<? extends e.f.a.e.b.c> list2) {
        if (this.p && list.size() < 3 && this.m == null) {
            this.p = false;
        }
        if (!this.W && list.size() < 3) {
            this.S = false;
        }
        this.l = list2;
        this.n = list;
        boolean z = true;
        if (list2.size() > 1) {
            z = false;
        }
        this.o = z;
        a();
        c();
        e();
        if (!list2.isEmpty()) {
            e();
        } else {
            f();
        }
    }

    @Override // com.comod.baselib.view.banner.XBannerViewPager.a
    public void a(float f2) {
        if (this.f1002b < this.f1008h.getCurrentItem()) {
            if (f2 > 400.0f || (this.f1003c < 0.7f && f2 > -400.0f)) {
                this.f1008h.setBannerCurrentItemInternal(this.f1002b, true);
            } else {
                this.f1008h.setBannerCurrentItemInternal(this.f1002b + 1, true);
            }
        } else if (f2 < -400.0f || (this.f1003c > 0.3f && f2 < 400.0f)) {
            this.f1008h.setBannerCurrentItemInternal(this.f1002b + 1, true);
        } else {
            this.f1008h.setBannerCurrentItemInternal(this.f1002b, true);
        }
    }

    public final void a() {
        LinearLayout linearLayout = this.f1007g;
        if (linearLayout != null) {
            linearLayout.removeAllViews();
            if (getRealCount() > 0 && (this.K || !this.o)) {
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
                layoutParams.gravity = 16;
                int i2 = this.f1009i;
                int i3 = this.j;
                layoutParams.setMargins(i2, i3, i2, i3);
                for (int i4 = 0; i4 < getRealCount(); i4++) {
                    ImageView imageView = new ImageView(getContext());
                    imageView.setLayoutParams(layoutParams);
                    int i5 = this.u;
                    if (!(i5 == 0 || this.v == 0)) {
                        imageView.setImageResource(i5);
                    }
                    this.f1007g.addView(imageView);
                }
            }
        }
        if (this.I == null) {
            return;
        }
        if (getRealCount() <= 0 || (!this.K && this.o)) {
            this.I.setVisibility(8);
        } else {
            this.I.setVisibility(0);
        }
    }

    public final void a(int i2) {
        List<String> list;
        List<?> list2;
        if (((this.f1007g != null) && (this.l != null)) && getRealCount() > 1) {
            for (int i3 = 0; i3 < this.f1007g.getChildCount(); i3++) {
                if (i3 == i2) {
                    ((ImageView) this.f1007g.getChildAt(i3)).setImageResource(this.v);
                } else {
                    ((ImageView) this.f1007g.getChildAt(i3)).setImageResource(this.u);
                }
                this.f1007g.getChildAt(i3).requestLayout();
            }
        }
        if (this.y != null && (list2 = this.l) != null && !list2.isEmpty() && (this.l.get(0) instanceof e.f.a.e.b.c)) {
            this.y.setText(((e.f.a.e.b.c) this.l.get(i2)).getXBannerTitle());
        } else if (!(this.y == null || (list = this.D) == null || list.isEmpty())) {
            this.y.setText(this.D.get(i2));
        }
        if (!(this.I == null || this.n == null)) {
            if (this.K || !this.o) {
                TextView textView = this.I;
                textView.setText(String.valueOf((i2 + 1) + "/" + this.n.size()));
            }
        }
    }
}
