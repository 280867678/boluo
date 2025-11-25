package com.comod.baselib.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.comod.baselib.R$id;
import com.comod.baselib.R$layout;
import com.comod.baselib.R$styleable;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class MultipleStatusLayout extends FrameLayout {
    public static final LayoutParams q = new LayoutParams(-1, -1);

    /* renamed from: b  reason: collision with root package name */
    public int f979b;

    /* renamed from: c  reason: collision with root package name */
    public int f980c;

    /* renamed from: d  reason: collision with root package name */
    public int f981d;

    /* renamed from: e  reason: collision with root package name */
    public int f982e;

    /* renamed from: f  reason: collision with root package name */
    public View f983f;

    /* renamed from: g  reason: collision with root package name */
    public View f984g;

    /* renamed from: h  reason: collision with root package name */
    public View f985h;

    /* renamed from: i  reason: collision with root package name */
    public View f986i;
    public View j;
    public int k;
    public LayoutInflater l;
    public int m;
    public final ArrayList<Integer> n;
    public OnClickListener o;
    public Context p;

    public MultipleStatusLayout(Context context) {
        this(context, null);
    }

    public final void a(int i2, ViewGroup.LayoutParams layoutParams) {
        a(a(i2), layoutParams);
    }

    public final void b(int i2, ViewGroup.LayoutParams layoutParams) {
        try {
            b(a(i2), layoutParams);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public final void c() {
        a(this.f979b, q);
    }

    public final void d() {
        b(this.f980c, q);
    }

    public final void e() {
        c(this.f981d, q);
    }

    public final void f() {
        d(this.f982e, q);
    }

    public int getViewStatus() {
        return this.m;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        a(this.f983f, this.f985h, this.f984g, this.f986i);
        this.f983f = null;
        this.f985h = null;
        this.f984g = null;
        this.f986i = null;
        if (!this.n.isEmpty()) {
            this.n.clear();
        }
        if (this.o != null) {
            this.o = null;
        }
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        a();
    }

    public void setOnRetryClickListener(OnClickListener onClickListener) {
        this.o = onClickListener;
    }

    public MultipleStatusLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public final void a(View view, ViewGroup.LayoutParams layoutParams) {
        try {
            a(view, "Empty view is null!");
            this.m = 2;
            if (this.f983f == null) {
                this.f983f = view;
                View findViewById = this.f983f.findViewById(R$id.empty_retry_view);
                if (!(this.o == null || findViewById == null)) {
                    findViewById.setOnClickListener(this.o);
                }
                this.n.add(Integer.valueOf(this.f983f.getId()));
                addView(this.f983f, 0, layoutParams);
            }
            b(this.f983f.getId());
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public final void c(int i2, ViewGroup.LayoutParams layoutParams) {
        c(a(i2), layoutParams);
    }

    public final void d(int i2, ViewGroup.LayoutParams layoutParams) {
        d(a(i2), layoutParams);
    }

    public MultipleStatusLayout(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.n = new ArrayList<>();
        this.p = context;
        this.l = LayoutInflater.from(this.p);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.MultipleStatusLayout, i2, 0);
        if (obtainStyledAttributes != null) {
            this.f979b = obtainStyledAttributes.getResourceId(R$styleable.MultipleStatusLayout_emptyView, R$layout.layout_empty_view);
            this.f980c = obtainStyledAttributes.getResourceId(R$styleable.MultipleStatusLayout_errorView, R$layout.layout_error_view);
            this.f981d = obtainStyledAttributes.getResourceId(R$styleable.MultipleStatusLayout_loadingView, R$layout.layout_loading_view);
            this.f982e = obtainStyledAttributes.getResourceId(R$styleable.MultipleStatusLayout_noNetworkView, R$layout.layout_no_network_view);
            this.k = obtainStyledAttributes.getResourceId(R$styleable.MultipleStatusLayout_contentView, -1);
            obtainStyledAttributes.recycle();
        }
    }

    public final void b(View view, ViewGroup.LayoutParams layoutParams) {
        try {
            a(view, "Error view is null!");
            this.m = 3;
            if (this.f984g == null) {
                this.f984g = view;
                View findViewById = this.f984g.findViewById(R$id.error_retry_view);
                if (!(this.o == null || findViewById == null)) {
                    findViewById.setOnClickListener(this.o);
                }
                this.n.add(Integer.valueOf(this.f984g.getId()));
                addView(this.f984g, 0, layoutParams);
            }
            b(this.f984g.getId());
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public final void c(View view, ViewGroup.LayoutParams layoutParams) {
        try {
            a(view, "Loading view is null!");
            this.m = 1;
            if (this.f985h == null) {
                this.f985h = view;
                this.n.add(Integer.valueOf(this.f985h.getId()));
                addView(this.f985h, 0, layoutParams);
            }
            b(this.f985h.getId());
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public final void d(View view, ViewGroup.LayoutParams layoutParams) {
        try {
            a(view, "No network view is null!");
            this.m = 4;
            if (this.f986i == null) {
                this.f986i = view;
                View findViewById = this.f986i.findViewById(R$id.no_network_retry_view);
                if (!(this.o == null || findViewById == null)) {
                    findViewById.setOnClickListener(this.o);
                }
                this.n.add(Integer.valueOf(this.f986i.getId()));
                addView(this.f986i, 0, layoutParams);
            }
            b(this.f986i.getId());
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public final void a() {
        try {
            this.m = 0;
            if (this.j == null && this.k != -1) {
                this.j = this.l.inflate(this.k, (ViewGroup) null);
                addView(this.j, 0, q);
            }
            b();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public final void b() {
        int childCount = getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = getChildAt(i2);
            childAt.setVisibility(this.n.contains(Integer.valueOf(childAt.getId())) ? 8 : 0);
        }
    }

    public final void b(int i2) {
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            childAt.setVisibility(childAt.getId() == i2 ? 0 : 8);
        }
    }

    public final View a(int i2) {
        LayoutInflater layoutInflater = this.l;
        if (layoutInflater != null) {
            return layoutInflater.inflate(i2, (ViewGroup) null);
        }
        return null;
    }

    public final void a(Object obj, String str) {
        if (obj == null) {
            throw new NullPointerException(str);
        }
    }

    public final void a(View... viewArr) {
        if (viewArr != null) {
            try {
                for (View view : viewArr) {
                    if (view != null) {
                        removeView(view);
                    }
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }
}
