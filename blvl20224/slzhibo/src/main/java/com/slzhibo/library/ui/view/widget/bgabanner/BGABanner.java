package com.slzhibo.library.ui.view.widget.bgabanner;

import android.app.Activity;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.support.annotation.DimenRes;
import android.support.annotation.DrawableRes;
import android.support.annotation.LayoutRes;
import android.support.annotation.Nullable;
import android.support.v4.view.PagerAdapter;
import android.support.v4.view.ViewCompat;
import android.support.v4.view.ViewPager;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.alibaba.fastjson.util.AntiCollisionHashMap;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$styleable;
import com.slzhibo.library.ui.view.widget.BannerWebView;
import com.slzhibo.library.ui.view.widget.bgabanner.BGAViewPager;
import com.slzhibo.library.ui.view.widget.bgabanner.transformer.BGAPageTransformer;
import com.slzhibo.library.ui.view.widget.bgabanner.transformer.TransitionEffect;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* loaded from: classes2.dex */
public class BGABanner extends RelativeLayout implements BGAViewPager.a, ViewPager.OnPageChangeListener {
    public static final ImageView.ScaleType[] T = {ImageView.ScaleType.MATRIX, ImageView.ScaleType.FIT_XY, ImageView.ScaleType.FIT_START, ImageView.ScaleType.FIT_CENTER, ImageView.ScaleType.FIT_END, ImageView.ScaleType.CENTER, ImageView.ScaleType.CENTER_CROP, ImageView.ScaleType.CENTER_INSIDE};
    public d A;
    public b B;
    public int C;
    public ViewPager.OnPageChangeListener D;
    public RelativeLayout E;
    public boolean F;
    public TextView G;
    public int H;
    public int I;
    public Drawable J;
    public boolean K;
    public int L;
    public float M;
    public boolean N;
    public View O;
    public View P;
    public e Q;
    public boolean R;
    public e.t.a.h.f.k.l.d S;

    /* renamed from: b  reason: collision with root package name */
    public BGAViewPager f5038b;

    /* renamed from: c  reason: collision with root package name */
    public List<View> f5039c;

    /* renamed from: d  reason: collision with root package name */
    public List<View> f5040d;

    /* renamed from: e  reason: collision with root package name */
    public List<String> f5041e;

    /* renamed from: f  reason: collision with root package name */
    public LinearLayout f5042f;

    /* renamed from: g  reason: collision with root package name */
    public TextView f5043g;

    /* renamed from: h  reason: collision with root package name */
    public boolean f5044h;

    /* renamed from: i  reason: collision with root package name */
    public int f5045i;
    public int j;
    public int k;
    public int l;
    public int m;
    public int n;
    public int o;
    public int p;
    public int q;
    public Drawable r;
    public c s;
    public int t;
    public float u;
    public TransitionEffect v;
    public ImageView w;
    public ImageView.ScaleType x;
    public int y;
    public List<? extends Object> z;

    /* loaded from: classes2.dex */
    public class a extends e.t.a.h.f.k.l.d {
        public a() {
        }

        @Override // e.t.a.h.f.k.l.d
        public void a(View view) {
            if (BGABanner.this.Q != null) {
                BGABanner.this.Q.a();
            }
        }
    }

    /* loaded from: classes2.dex */
    public interface b<V extends View, M> {
        void a(BGABanner bGABanner, V v, @Nullable M m, int i2);
    }

    /* loaded from: classes2.dex */
    public static class c implements Runnable {

        /* renamed from: b  reason: collision with root package name */
        public final WeakReference<BGABanner> f5047b;

        public /* synthetic */ c(BGABanner bGABanner, a aVar) {
            this(bGABanner);
        }

        @Override // java.lang.Runnable
        public void run() {
            BGABanner bGABanner = this.f5047b.get();
            if (bGABanner != null) {
                bGABanner.g();
                bGABanner.i();
            }
        }

        public c(BGABanner bGABanner) {
            this.f5047b = new WeakReference<>(bGABanner);
        }
    }

    /* loaded from: classes2.dex */
    public interface d<V extends View, M> {
        void a(BGABanner bGABanner, V v, @Nullable M m, int i2);
    }

    /* loaded from: classes2.dex */
    public interface e {
        void a();
    }

    /* loaded from: classes2.dex */
    public class f extends PagerAdapter {

        /* loaded from: classes2.dex */
        public class a extends e.t.a.h.f.k.l.d {
            public a() {
            }

            @Override // e.t.a.h.f.k.l.d
            public void a(View view) {
                int currentItem = BGABanner.this.f5038b.getCurrentItem() % BGABanner.this.f5040d.size();
                if (e.t.a.h.f.k.l.b.a(currentItem, BGABanner.this.z)) {
                    d dVar = BGABanner.this.A;
                    BGABanner bGABanner = BGABanner.this;
                    dVar.a(bGABanner, view, bGABanner.z.get(currentItem), currentItem);
                } else if (e.t.a.h.f.k.l.b.a(BGABanner.this.z, new Collection[0])) {
                    BGABanner.this.A.a(BGABanner.this, view, null, currentItem);
                }
            }
        }

        public f() {
        }

        @Override // android.support.v4.view.PagerAdapter
        public void destroyItem(ViewGroup viewGroup, int i2, Object obj) {
        }

        @Override // android.support.v4.view.PagerAdapter
        public int getCount() {
            if (BGABanner.this.f5040d == null) {
                return 0;
            }
            if (BGABanner.this.f5044h) {
                return Integer.MAX_VALUE;
            }
            return BGABanner.this.f5040d.size();
        }

        @Override // android.support.v4.view.PagerAdapter
        public int getItemPosition(Object obj) {
            return -2;
        }

        @Override // android.support.v4.view.PagerAdapter
        public Object instantiateItem(ViewGroup viewGroup, int i2) {
            if (e.t.a.h.f.k.l.b.a(BGABanner.this.f5040d, new Collection[0])) {
                return null;
            }
            int size = i2 % BGABanner.this.f5040d.size();
            View view = BGABanner.this.f5039c == null ? (View) BGABanner.this.f5040d.get(size) : (View) BGABanner.this.f5039c.get(i2 % BGABanner.this.f5039c.size());
            if (BGABanner.this.A != null) {
                view.setOnClickListener(new a());
            }
            if (BGABanner.this.B != null) {
                if (e.t.a.h.f.k.l.b.a(size, BGABanner.this.z)) {
                    b bVar = BGABanner.this.B;
                    BGABanner bGABanner = BGABanner.this;
                    bVar.a(bGABanner, view, bGABanner.z.get(size), size);
                } else if (e.t.a.h.f.k.l.b.a(BGABanner.this.z, new Collection[0])) {
                    BGABanner.this.B.a(BGABanner.this, view, null, size);
                }
            }
            ViewParent parent = view.getParent();
            if (parent != null) {
                ((ViewGroup) parent).removeView(view);
            }
            viewGroup.addView(view);
            return view;
        }

        @Override // android.support.v4.view.PagerAdapter
        public boolean isViewFromObject(View view, Object obj) {
            return view == obj;
        }

        public /* synthetic */ f(BGABanner bGABanner, a aVar) {
            this();
        }
    }

    public BGABanner(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // com.slzhibo.library.ui.view.widget.bgabanner.BGAViewPager.a
    public void a(MotionEvent motionEvent) {
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.f5044h) {
            int action = motionEvent.getAction();
            if (action == 0) {
                h();
            } else if (action == 1 || action == 3) {
                g();
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public int getCurrentItem() {
        if (this.f5038b == null || e.t.a.h.f.k.l.b.a(this.f5040d, new Collection[0])) {
            return -1;
        }
        return this.f5038b.getCurrentItem() % this.f5040d.size();
    }

    public int getItemCount() {
        List<View> list = this.f5040d;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public List<String> getTips() {
        return this.f5041e;
    }

    public BGAViewPager getViewPager() {
        return this.f5038b;
    }

    public List<? extends View> getViews() {
        return this.f5040d;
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

    @Override // android.widget.RelativeLayout, android.view.View
    public void onMeasure(int i2, int i3) {
        try {
            if (this.M > 0.0f) {
                i3 = MeasureSpec.makeMeasureSpec((int) (MeasureSpec.getSize(i2) / this.M), AntiCollisionHashMap.MAXIMUM_CAPACITY);
            }
            setMeasuredDimension(i2, i3);
            super.onMeasure(i2, i3);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @Override // android.support.v4.view.ViewPager.OnPageChangeListener
    public void onPageScrollStateChanged(int i2) {
        ViewPager.OnPageChangeListener onPageChangeListener = this.D;
        if (onPageChangeListener != null) {
            onPageChangeListener.onPageScrollStateChanged(i2);
        }
    }

    @Override // android.support.v4.view.ViewPager.OnPageChangeListener
    public void onPageScrolled(int i2, float f2, int i3) {
        if (!e.t.a.h.f.k.l.b.a(this.f5040d, new Collection[0])) {
            a(i2 % this.f5040d.size(), f2);
            this.t = i2;
            this.u = f2;
            if (this.f5043g != null) {
                if (e.t.a.h.f.k.l.b.b(this.f5041e, new Collection[0])) {
                    this.f5043g.setVisibility(0);
                    int size = i2 % this.f5041e.size();
                    int size2 = (i2 + 1) % this.f5041e.size();
                    if (size2 < this.f5041e.size() && size < this.f5041e.size()) {
                        if (f2 > 0.5d) {
                            this.f5043g.setText(this.f5041e.get(size2));
                            ViewCompat.setAlpha(this.f5043g, f2);
                        } else {
                            ViewCompat.setAlpha(this.f5043g, 1.0f - f2);
                            this.f5043g.setText(this.f5041e.get(size));
                        }
                    }
                } else {
                    this.f5043g.setVisibility(8);
                }
            }
            ViewPager.OnPageChangeListener onPageChangeListener = this.D;
            if (onPageChangeListener != null) {
                onPageChangeListener.onPageScrolled(i2 % this.f5040d.size(), f2, i3);
            }
        }
    }

    @Override // android.support.v4.view.ViewPager.OnPageChangeListener
    public void onPageSelected(int i2) {
        if (!e.t.a.h.f.k.l.b.a(this.f5040d, new Collection[0])) {
            int size = i2 % this.f5040d.size();
            b(size);
            ViewPager.OnPageChangeListener onPageChangeListener = this.D;
            if (onPageChangeListener != null) {
                onPageChangeListener.onPageSelected(size);
            }
        }
    }

    @Override // android.view.View
    public void onVisibilityChanged(View view, int i2) {
        super.onVisibilityChanged(view, i2);
        if (i2 == 0) {
            g();
        } else if (i2 == 4 || i2 == 8) {
            d();
        }
    }

    public void setAdapter(b bVar) {
        this.B = bVar;
    }

    public void setAllowUserScrollable(boolean z) {
        this.N = z;
        BGAViewPager bGAViewPager = this.f5038b;
        if (bGAViewPager != null) {
            bGAViewPager.setAllowUserScrollable(this.N);
        }
    }

    public void setAspectRatio(float f2) {
        this.M = f2;
        requestLayout();
    }

    public void setAutoPlayAble(boolean z) {
        this.f5044h = z;
        h();
        BGAViewPager bGAViewPager = this.f5038b;
        if (bGAViewPager != null && bGAViewPager.getAdapter() != null) {
            this.f5038b.getAdapter().notifyDataSetChanged();
        }
    }

    public void setAutoPlayInterval(int i2) {
        this.f5045i = i2;
    }

    public void setCurrentItem(int i2) {
        if (!(this.f5038b == null || this.f5040d == null)) {
            if (i2 <= getItemCount() - 1) {
                if (this.f5044h) {
                    int currentItem = this.f5038b.getCurrentItem();
                    int size = i2 - (currentItem % this.f5040d.size());
                    if (size < 0) {
                        for (int i3 = -1; i3 >= size; i3--) {
                            this.f5038b.setCurrentItem(currentItem + i3, false);
                        }
                    } else if (size > 0) {
                        for (int i4 = 1; i4 <= size; i4++) {
                            this.f5038b.setCurrentItem(currentItem + i4, false);
                        }
                    }
                    g();
                    return;
                }
                this.f5038b.setCurrentItem(i2, false);
            }
        }
    }

    public void setData(List<View> list, List<? extends Object> list2, List<String> list3) {
        if (e.t.a.h.f.k.l.b.a(list, new Collection[0])) {
            this.f5044h = false;
            list = new ArrayList<>();
            list2 = new ArrayList<>();
            list3 = new ArrayList<>();
        }
        if (this.f5044h && list.size() < 3 && this.f5039c == null) {
            this.f5044h = false;
        }
        this.z = list2;
        this.f5040d = list;
        this.f5041e = list3;
        a();
        b();
        e();
        a(0, 0.0f);
    }

    public void setDataWithWebView(List<View> list, List<? extends Object> list2) {
        if (e.t.a.h.f.k.l.b.a(list, new Collection[0])) {
            this.f5044h = false;
            list = new ArrayList<>();
            list2 = new ArrayList<>();
        }
        this.z = list2;
        this.f5040d = list;
        a();
        b();
        e();
        a(0, 0.0f);
    }

    public void setDelegate(d dVar) {
        this.A = dVar;
    }

    public void setEnterSkipViewId(int i2, int i3) {
        if (i2 != 0) {
            this.P = ((Activity) getContext()).findViewById(i2);
        }
        if (i3 != 0) {
            this.O = ((Activity) getContext()).findViewById(i3);
        }
    }

    public void setEnterSkipViewIdAndDelegate(int i2, int i3, e eVar) {
        if (eVar != null) {
            this.Q = eVar;
            if (i2 != 0) {
                this.P = ((Activity) getContext()).findViewById(i2);
                this.P.setOnClickListener(this.S);
            }
            if (i3 != 0) {
                this.O = ((Activity) getContext()).findViewById(i3);
                this.O.setOnClickListener(this.S);
            }
        }
        a(0, 0.0f);
    }

    public void setIndicatorTopBottomMarginDp(int i2) {
        setIndicatorTopBottomMarginPx(e.t.a.h.f.k.l.b.a(getContext(), i2));
    }

    public void setIndicatorTopBottomMarginPx(int i2) {
        this.m = i2;
        RelativeLayout relativeLayout = this.E;
        int i3 = this.n;
        int i4 = this.m;
        relativeLayout.setPadding(i3, i4, i3, i4);
    }

    public void setIndicatorTopBottomMarginRes(@DimenRes int i2) {
        setIndicatorTopBottomMarginPx(getResources().getDimensionPixelOffset(i2));
    }

    public void setIndicatorVisibility(boolean z) {
        this.E.setVisibility(z ? 0 : 8);
    }

    public void setIsNeedShowIndicatorOnOnlyOnePage(boolean z) {
        this.K = z;
    }

    public void setOnPageChangeListener(ViewPager.OnPageChangeListener onPageChangeListener) {
        this.D = onPageChangeListener;
    }

    @Override // android.view.View
    public void setOverScrollMode(int i2) {
        this.C = i2;
        BGAViewPager bGAViewPager = this.f5038b;
        if (bGAViewPager != null) {
            bGAViewPager.setOverScrollMode(this.C);
        }
    }

    public void setPageChangeDuration(int i2) {
        if (i2 >= 0 && i2 <= 2000) {
            this.j = i2;
            BGAViewPager bGAViewPager = this.f5038b;
            if (bGAViewPager != null) {
                bGAViewPager.setPageChangeDuration(i2);
            }
        }
    }

    public void setPageTransformer(ViewPager.PageTransformer pageTransformer) {
        BGAViewPager bGAViewPager;
        if (pageTransformer != null && (bGAViewPager = this.f5038b) != null) {
            bGAViewPager.setPageTransformer(true, pageTransformer);
        }
    }

    public void setPointDrawable(@DrawableRes int i2) {
        this.q = i2;
    }

    public void setTransitionEffect(TransitionEffect transitionEffect) {
        this.v = transitionEffect;
        if (this.f5038b != null) {
            b();
            List<View> list = this.f5039c;
            if (list == null) {
                e.t.a.h.f.k.l.b.a(this.f5040d);
            } else {
                e.t.a.h.f.k.l.b.a(list);
            }
        }
    }

    public BGABanner(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.f5044h = true;
        this.f5045i = 3000;
        this.j = 800;
        this.k = 81;
        this.p = -1;
        this.q = R$drawable.fq_bga_banner_selector_point_solid;
        this.x = ImageView.ScaleType.CENTER_CROP;
        this.y = -1;
        this.C = 2;
        this.F = false;
        this.H = -1;
        this.N = true;
        this.R = true;
        this.S = new a();
        a(context);
        a(context, attributeSet);
        b(context);
    }

    public final void a(Context context) {
        this.s = new c(this, null);
        this.l = e.t.a.h.f.k.l.b.a(context, 3.0f);
        this.m = e.t.a.h.f.k.l.b.a(context, 6.0f);
        this.n = e.t.a.h.f.k.l.b.a(context, 10.0f);
        this.o = e.t.a.h.f.k.l.b.b(context, 10.0f);
        this.r = new ColorDrawable(Color.parseColor("#44aaaaaa"));
        this.v = TransitionEffect.Default;
        this.I = e.t.a.h.f.k.l.b.b(context, 10.0f);
        this.L = 0;
        this.M = 0.0f;
    }

    public final void b(Context context) {
        this.E = new RelativeLayout(context);
        if (Build.VERSION.SDK_INT >= 16) {
            this.E.setBackground(this.r);
        } else {
            this.E.setBackgroundDrawable(this.r);
        }
        RelativeLayout relativeLayout = this.E;
        int i2 = this.n;
        int i3 = this.m;
        relativeLayout.setPadding(i2, i3, i2, i3);
        LayoutParams layoutParams = new LayoutParams(-1, -2);
        if ((this.k & 112) == 48) {
            layoutParams.addRule(10);
        } else {
            layoutParams.addRule(12);
        }
        addView(this.E, layoutParams);
        LayoutParams layoutParams2 = new LayoutParams(-2, -2);
        layoutParams2.addRule(15);
        if (this.F) {
            this.G = new TextView(context);
            this.G.setId(R$id.fq_banner_indicatorId);
            this.G.setGravity(16);
            this.G.setSingleLine(true);
            this.G.setEllipsize(TextUtils.TruncateAt.END);
            this.G.setTextColor(this.H);
            this.G.setTextSize(0, this.I);
            this.G.setVisibility(4);
            Drawable drawable = this.J;
            if (drawable != null) {
                if (Build.VERSION.SDK_INT >= 16) {
                    this.G.setBackground(drawable);
                } else {
                    this.G.setBackgroundDrawable(drawable);
                }
            }
            this.E.addView(this.G, layoutParams2);
        } else {
            this.f5042f = new LinearLayout(context);
            this.f5042f.setId(R$id.fq_banner_indicatorId);
            this.f5042f.setOrientation(0);
            this.f5042f.setGravity(16);
            this.E.addView(this.f5042f, layoutParams2);
        }
        LayoutParams layoutParams3 = new LayoutParams(-1, -2);
        layoutParams3.addRule(15);
        this.f5043g = new TextView(context);
        this.f5043g.setGravity(16);
        this.f5043g.setSingleLine(true);
        this.f5043g.setEllipsize(TextUtils.TruncateAt.END);
        this.f5043g.setTextColor(this.p);
        this.f5043g.setTextSize(0, this.o);
        this.E.addView(this.f5043g, layoutParams3);
        int i4 = this.k & 7;
        if (i4 == 3) {
            layoutParams2.addRule(9);
            layoutParams3.addRule(1, R$id.fq_banner_indicatorId);
            this.f5043g.setGravity(21);
        } else if (i4 == 5) {
            layoutParams2.addRule(11);
            layoutParams3.addRule(0, R$id.fq_banner_indicatorId);
        } else {
            layoutParams2.addRule(14);
            layoutParams3.addRule(0, R$id.fq_banner_indicatorId);
        }
        f();
    }

    public void c() {
        h();
        List<View> list = this.f5040d;
        if (list != null) {
            for (View view : list) {
                if (view instanceof BannerWebView) {
                    ((BannerWebView) view).c();
                }
            }
        }
    }

    public final void d() {
        h();
        if (!this.R && this.f5044h && this.f5038b != null && getItemCount() > 0 && this.u != 0.0f) {
            BGAViewPager bGAViewPager = this.f5038b;
            bGAViewPager.setCurrentItem(bGAViewPager.getCurrentItem() - 1);
            BGAViewPager bGAViewPager2 = this.f5038b;
            bGAViewPager2.setCurrentItem(bGAViewPager2.getCurrentItem() + 1);
        }
        this.R = false;
    }

    public void e() {
        ImageView imageView = this.w;
        if (imageView != null && equals(imageView.getParent())) {
            removeView(this.w);
            this.w = null;
        }
    }

    public void f() {
        if (this.w == null && this.y != -1) {
            this.w = e.t.a.h.f.k.l.b.a(getContext(), this.y, new e.t.a.h.f.k.l.c(720, 360, 640.0f, 320.0f), this.x);
            LayoutParams layoutParams = new LayoutParams(-1, -1);
            layoutParams.setMargins(0, 0, 0, this.L);
            addView(this.w, layoutParams);
        }
    }

    public void g() {
        h();
        if (this.f5044h) {
            postDelayed(this.s, this.f5045i);
        }
    }

    public void h() {
        c cVar = this.s;
        if (cVar != null) {
            removeCallbacks(cVar);
        }
    }

    public final void i() {
        BGAViewPager bGAViewPager = this.f5038b;
        if (bGAViewPager != null) {
            bGAViewPager.setCurrentItem(bGAViewPager.getCurrentItem() + 1);
        }
    }

    public final void a(Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.BGABanner);
        int indexCount = obtainStyledAttributes.getIndexCount();
        for (int i2 = 0; i2 < indexCount; i2++) {
            a(obtainStyledAttributes.getIndex(i2), obtainStyledAttributes);
        }
        obtainStyledAttributes.recycle();
    }

    public void setData(@LayoutRes int i2, List<? extends Object> list, List<String> list2) {
        this.f5040d = new ArrayList();
        if (list == null) {
            list = new ArrayList<>();
            list2 = new ArrayList<>();
        }
        for (int i3 = 0; i3 < list.size(); i3++) {
            this.f5040d.add(a(i2));
        }
        if (this.f5044h && this.f5040d.size() < 3) {
            this.f5039c = new ArrayList(this.f5040d);
            this.f5039c.add(a(i2));
            if (this.f5039c.size() == 2) {
                this.f5039c.add(a(i2));
            }
        }
        setData(this.f5040d, list, list2);
    }

    public final void a(int i2, TypedArray typedArray) {
        int i3;
        if (i2 == R$styleable.BGABanner_banner_pointDrawable) {
            this.q = typedArray.getResourceId(i2, R$drawable.fq_bga_banner_selector_point_solid);
        } else if (i2 == R$styleable.BGABanner_banner_pointContainerBackground) {
            this.r = typedArray.getDrawable(i2);
        } else if (i2 == R$styleable.BGABanner_banner_pointLeftRightMargin) {
            this.l = typedArray.getDimensionPixelSize(i2, this.l);
        } else if (i2 == R$styleable.BGABanner_banner_pointContainerLeftRightPadding) {
            this.n = typedArray.getDimensionPixelSize(i2, this.n);
        } else if (i2 == R$styleable.BGABanner_banner_pointTopBottomMargin) {
            this.m = typedArray.getDimensionPixelSize(i2, this.m);
        } else if (i2 == R$styleable.BGABanner_banner_indicatorGravity) {
            this.k = typedArray.getInt(i2, this.k);
        } else if (i2 == R$styleable.BGABanner_banner_pointAutoPlayAble) {
            this.f5044h = typedArray.getBoolean(i2, this.f5044h);
        } else if (i2 == R$styleable.BGABanner_banner_pointAutoPlayInterval) {
            this.f5045i = typedArray.getInteger(i2, this.f5045i);
        } else if (i2 == R$styleable.BGABanner_banner_pageChangeDuration) {
            this.j = typedArray.getInteger(i2, this.j);
        } else if (i2 == R$styleable.BGABanner_banner_transitionEffect) {
            this.v = TransitionEffect.values()[typedArray.getInt(i2, TransitionEffect.Accordion.ordinal())];
        } else if (i2 == R$styleable.BGABanner_banner_tipTextColor) {
            this.p = typedArray.getColor(i2, this.p);
        } else if (i2 == R$styleable.BGABanner_banner_tipTextSize) {
            this.o = typedArray.getDimensionPixelSize(i2, this.o);
        } else if (i2 == R$styleable.BGABanner_banner_placeholderDrawable) {
            this.y = typedArray.getResourceId(i2, this.y);
        } else if (i2 == R$styleable.BGABanner_banner_isNumberIndicator) {
            this.F = typedArray.getBoolean(i2, this.F);
        } else if (i2 == R$styleable.BGABanner_banner_numberIndicatorTextColor) {
            this.H = typedArray.getColor(i2, this.H);
        } else if (i2 == R$styleable.BGABanner_banner_numberIndicatorTextSize) {
            this.I = typedArray.getDimensionPixelSize(i2, this.I);
        } else if (i2 == R$styleable.BGABanner_banner_numberIndicatorBackground) {
            this.J = typedArray.getDrawable(i2);
        } else if (i2 == R$styleable.BGABanner_banner_isNeedShowIndicatorOnOnlyOnePage) {
            this.K = typedArray.getBoolean(i2, this.K);
        } else if (i2 == R$styleable.BGABanner_banner_contentBottomMargin) {
            this.L = typedArray.getDimensionPixelSize(i2, this.L);
        } else if (i2 == R$styleable.BGABanner_banner_aspectRatio) {
            this.M = typedArray.getFloat(i2, this.M);
        } else if (i2 == R$styleable.BGABanner_android_scaleType && (i3 = typedArray.getInt(i2, -1)) >= 0) {
            ImageView.ScaleType[] scaleTypeArr = T;
            if (i3 < scaleTypeArr.length) {
                this.x = scaleTypeArr[i3];
            }
        }
    }

    public void setData(List<? extends Object> list, List<String> list2) {
        setData(R$layout.fq_bga_banner_item_image, list, list2);
    }

    public void setData(List<View> list) {
        setData(list, (List<? extends Object>) null, (List<String>) null);
    }

    public void setData(@Nullable e.t.a.h.f.k.l.c cVar, @Nullable ImageView.ScaleType scaleType, @DrawableRes int... iArr) {
        if (cVar == null) {
            cVar = new e.t.a.h.f.k.l.c(720, 1280, 320.0f, 640.0f);
        }
        if (scaleType != null) {
            this.x = scaleType;
        }
        ArrayList arrayList = new ArrayList();
        for (int i2 : iArr) {
            arrayList.add(e.t.a.h.f.k.l.b.a(getContext(), i2, cVar, this.x));
        }
        setData(arrayList);
    }

    public final void b() {
        BGAViewPager bGAViewPager = this.f5038b;
        if (bGAViewPager != null && equals(bGAViewPager.getParent())) {
            removeView(this.f5038b);
            this.f5038b = null;
        }
        this.f5038b = new BGAViewPager(getContext());
        this.f5038b.setAdapter(new f(this, null));
        this.f5038b.addOnPageChangeListener(this);
        this.f5038b.setOverScrollMode(this.C);
        this.f5038b.setAllowUserScrollable(this.N);
        this.f5038b.setPageTransformer(true, BGAPageTransformer.a(this.v));
        setPageChangeDuration(this.j);
        LayoutParams layoutParams = new LayoutParams(-1, -1);
        layoutParams.setMargins(0, 0, 0, this.L);
        addView(this.f5038b, 0, layoutParams);
        if (!this.f5044h || e.t.a.h.f.k.l.b.a(this.f5040d, new Collection[0])) {
            b(0);
            return;
        }
        this.f5038b.setAutoPlayDelegate(this);
        this.f5038b.setCurrentItem(1073741823 - (1073741823 % this.f5040d.size()));
        g();
    }

    public final View a(@LayoutRes int i2) {
        View inflate = View.inflate(getContext(), i2, null);
        if (inflate instanceof ImageView) {
            ((ImageView) inflate).setScaleType(this.x);
        }
        return inflate;
    }

    public final void a() {
        LinearLayout linearLayout = this.f5042f;
        if (linearLayout != null) {
            linearLayout.removeAllViews();
            boolean z = this.K;
            if (z || (!z && this.f5040d.size() > 1)) {
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
                int i2 = this.l;
                layoutParams.setMargins(i2, 0, i2, 0);
                for (int i3 = 0; i3 < this.f5040d.size(); i3++) {
                    ImageView imageView = new ImageView(getContext());
                    imageView.setLayoutParams(layoutParams);
                    imageView.setImageResource(this.q);
                    this.f5042f.addView(imageView);
                }
            }
        }
        if (this.G != null) {
            boolean z2 = this.K;
            if (z2 || (!z2 && this.f5040d.size() > 1)) {
                this.G.setVisibility(0);
            } else {
                this.G.setVisibility(4);
            }
        }
    }

    public final void b(int i2) {
        boolean z;
        boolean z2;
        if (this.f5043g != null) {
            List<String> list = this.f5041e;
            if (list == null || list.size() < 1 || i2 >= this.f5041e.size()) {
                this.f5043g.setVisibility(8);
            } else {
                this.f5043g.setVisibility(0);
                this.f5043g.setText(this.f5041e.get(i2));
            }
        }
        if (this.f5042f != null) {
            List<View> list2 = this.f5040d;
            if (list2 == null || list2.size() <= 0 || i2 >= this.f5040d.size() || (!(z2 = this.K) && (z2 || this.f5040d.size() <= 1))) {
                this.f5042f.setVisibility(8);
            } else {
                this.f5042f.setVisibility(0);
                int i3 = 0;
                while (i3 < this.f5042f.getChildCount()) {
                    this.f5042f.getChildAt(i3).setSelected(i3 == i2);
                    this.f5042f.getChildAt(i3).requestLayout();
                    i3++;
                }
            }
        }
        if (this.G != null) {
            List<View> list3 = this.f5040d;
            if (list3 == null || list3.size() <= 0 || i2 >= this.f5040d.size() || (!(z = this.K) && (z || this.f5040d.size() <= 1))) {
                this.G.setVisibility(8);
                return;
            }
            this.G.setVisibility(0);
            TextView textView = this.G;
            textView.setText((i2 + 1) + "/" + this.f5040d.size());
        }
    }

    @Override // com.slzhibo.library.ui.view.widget.bgabanner.BGAViewPager.a
    public void a(float f2) {
        BGAViewPager bGAViewPager = this.f5038b;
        if (bGAViewPager == null) {
            return;
        }
        if (this.t < bGAViewPager.getCurrentItem()) {
            if (f2 > 400.0f || (this.u < 0.7f && f2 > -400.0f)) {
                this.f5038b.setBannerCurrentItemInternal(this.t, true);
            } else {
                this.f5038b.setBannerCurrentItemInternal(this.t + 1, true);
            }
        } else if (this.t != this.f5038b.getCurrentItem()) {
            this.f5038b.setBannerCurrentItemInternal(this.t, true);
        } else if (f2 < -400.0f || (this.u > 0.3f && f2 < 400.0f)) {
            this.f5038b.setBannerCurrentItemInternal(this.t + 1, true);
        } else {
            this.f5038b.setBannerCurrentItemInternal(this.t, true);
        }
    }

    public final void a(int i2, float f2) {
        if (this.P != null || this.O != null) {
            if (getItemCount() < 2) {
                View view = this.P;
                if (view != null) {
                    view.setVisibility(0);
                    View view2 = this.O;
                    if (view2 != null) {
                        view2.setVisibility(8);
                        return;
                    }
                    return;
                }
                View view3 = this.O;
                if (view3 != null) {
                    view3.setVisibility(0);
                    return;
                }
            }
            if (i2 == getItemCount() - 2) {
                View view4 = this.P;
                if (view4 != null) {
                    ViewCompat.setAlpha(view4, f2);
                }
                View view5 = this.O;
                if (view5 != null) {
                    ViewCompat.setAlpha(view5, 1.0f - f2);
                }
                if (f2 > 0.5f) {
                    View view6 = this.P;
                    if (view6 != null) {
                        view6.setVisibility(0);
                    }
                    View view7 = this.O;
                    if (view7 != null) {
                        view7.setVisibility(8);
                        return;
                    }
                    return;
                }
                View view8 = this.P;
                if (view8 != null) {
                    view8.setVisibility(8);
                }
                View view9 = this.O;
                if (view9 != null) {
                    view9.setVisibility(0);
                }
            } else if (i2 == getItemCount() - 1) {
                View view10 = this.P;
                if (view10 != null) {
                    ViewCompat.setAlpha(view10, 1.0f - f2);
                }
                View view11 = this.O;
                if (view11 != null) {
                    ViewCompat.setAlpha(view11, f2);
                }
                if (f2 < 0.5f) {
                    View view12 = this.P;
                    if (view12 != null) {
                        view12.setVisibility(0);
                    }
                    View view13 = this.O;
                    if (view13 != null) {
                        view13.setVisibility(8);
                        return;
                    }
                    return;
                }
                View view14 = this.P;
                if (view14 != null) {
                    view14.setVisibility(8);
                }
                View view15 = this.O;
                if (view15 != null) {
                    view15.setVisibility(0);
                }
            } else {
                View view16 = this.O;
                if (view16 != null) {
                    view16.setVisibility(0);
                    ViewCompat.setAlpha(this.O, 1.0f);
                }
                View view17 = this.P;
                if (view17 != null) {
                    view17.setVisibility(8);
                }
            }
        }
    }
}
