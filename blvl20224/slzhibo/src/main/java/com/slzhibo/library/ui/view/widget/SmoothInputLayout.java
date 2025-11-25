package com.slzhibo.library.ui.view.widget;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.LinearLayout;
import com.slzhibo.library.R$styleable;

/* loaded from: classes2.dex */
public class SmoothInputLayout extends LinearLayout {

    /* renamed from: b  reason: collision with root package name */
    public int f4979b;

    /* renamed from: c  reason: collision with root package name */
    public int f4980c;

    /* renamed from: d  reason: collision with root package name */
    public int f4981d;

    /* renamed from: e  reason: collision with root package name */
    public int f4982e;

    /* renamed from: f  reason: collision with root package name */
    public int f4983f;

    /* renamed from: g  reason: collision with root package name */
    public View f4984g;

    /* renamed from: h  reason: collision with root package name */
    public boolean f4985h;

    /* renamed from: i  reason: collision with root package name */
    public int f4986i;
    public View j;
    public c k;
    public b l;
    public boolean m;
    public a n;
    public boolean o;
    public boolean p;

    /* loaded from: classes2.dex */
    public interface a {
        int a(int i2);

        void b(int i2);
    }

    /* loaded from: classes2.dex */
    public interface b {
        void a(boolean z);
    }

    /* loaded from: classes2.dex */
    public interface c {
        void a(int i2);
    }

    public SmoothInputLayout(Context context) {
        this(context, null);
    }

    private SharedPreferences getKeyboardSharedPreferences() {
        return getContext().getSharedPreferences("keyboard", 0);
    }

    public final void a(AttributeSet attributeSet) {
        this.f4983f = -1;
        this.f4986i = -1;
        TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R$styleable.SmoothInputLayout);
        int dimensionPixelOffset = obtainStyledAttributes.getDimensionPixelOffset(R$styleable.SmoothInputLayout_silDefaultKeyboardHeight, (int) (getResources().getDisplayMetrics().density * 300.0f));
        int dimensionPixelOffset2 = obtainStyledAttributes.getDimensionPixelOffset(R$styleable.SmoothInputLayout_silMinKeyboardHeight, (int) (getResources().getDisplayMetrics().density * 200.0f));
        this.f4983f = obtainStyledAttributes.getResourceId(R$styleable.SmoothInputLayout_silInputView, this.f4983f);
        this.f4986i = obtainStyledAttributes.getResourceId(R$styleable.SmoothInputLayout_silInputPane, this.f4986i);
        boolean z = obtainStyledAttributes.getBoolean(R$styleable.SmoothInputLayout_silAutoSaveKeyboardHeight, true);
        obtainStyledAttributes.recycle();
        setDefaultKeyboardHeight(dimensionPixelOffset);
        setMinKeyboardHeight(dimensionPixelOffset2);
        setAutoSaveKeyboardHeight(z);
    }

    public void b(int i2) {
        if (this.f4982e != i2) {
            this.f4982e = i2;
            e();
        }
        setKeyboardBoolean(true);
        View view = this.j;
        if (view != null && view.getVisibility() == 0) {
            this.j.setVisibility(8);
            c cVar = this.k;
            if (cVar != null) {
                cVar.a(8);
            }
        }
    }

    public boolean c() {
        View view = this.j;
        return view != null && view.getVisibility() == 0;
    }

    public boolean d() {
        return this.f4985h;
    }

    public final void e() {
        if (!this.p) {
            if (this.m) {
                getKeyboardSharedPreferences().edit().putInt("height", this.f4982e).commit();
                return;
            }
            a aVar = this.n;
            if (aVar != null) {
                aVar.b(this.f4982e);
            }
        }
    }

    public void f() {
        View view = this.f4984g;
        if (view != null) {
            view.requestFocus();
            this.f4984g.requestFocusFromTouch();
            ((InputMethodManager) getContext().getSystemService("input_method")).showSoftInput(this.f4984g, 1);
        }
    }

    public final void g() {
        if (this.j != null) {
            if (this.f4982e == 0) {
                this.f4982e = a(this.f4980c);
            }
            ViewGroup.LayoutParams layoutParams = this.j.getLayoutParams();
            if (layoutParams != null) {
                if (this.p) {
                    layoutParams.height = a(this.f4980c);
                } else {
                    layoutParams.height = this.f4982e;
                }
                this.j.setLayoutParams(layoutParams);
            }
        }
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        int i2 = this.f4983f;
        if (i2 != -1) {
            setInputView(findViewById(i2));
        }
        int i3 = this.f4986i;
        if (i3 != -1) {
            setInputPane(findViewById(i3));
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int i2, int i3) {
        int size = MeasureSpec.getSize(i3);
        if (size > this.f4979b) {
            this.f4979b = size;
        }
        int i4 = this.f4979b - size;
        if (i4 > this.f4981d) {
            b(i4);
        } else {
            b();
        }
        super.onMeasure(i2, i3);
    }

    @Override // android.view.View
    public void onSizeChanged(int i2, int i3, int i4, int i5) {
        super.onSizeChanged(i2, i3, i4, i5);
        b bVar = this.l;
        if (bVar != null) {
            bVar.a(this.f4985h);
        }
    }

    public void setAutoSaveKeyboardHeight(boolean z) {
        this.m = z;
    }

    public void setDefaultKeyboardHeight(int i2) {
        if (this.f4980c != i2) {
            this.f4980c = i2;
        }
    }

    public void setInputPane(View view) {
        if (this.j != view) {
            this.j = view;
        }
    }

    public void setInputView(View view) {
        if (this.f4984g != view) {
            this.f4984g = view;
        }
    }

    public void setKeyboardBoolean(boolean z) {
        this.f4985h = z;
    }

    public void setKeyboardProcessor(a aVar) {
        this.n = aVar;
    }

    public void setMinKeyboardHeight(int i2) {
        if (this.f4981d != i2) {
            this.f4981d = i2;
        }
    }

    public void setNoSaveHeight(boolean z) {
        this.p = z;
    }

    public void setOnKeyboardChangeListener(b bVar) {
        this.l = bVar;
    }

    public void setOnVisibilityChangeListener(c cVar) {
        this.k = cVar;
    }

    public void setOutSideView(View view) {
    }

    public void settShowInputPane(boolean z) {
        this.o = z;
    }

    public SmoothInputLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @TargetApi(11)
    public SmoothInputLayout(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.f4979b = Integer.MIN_VALUE;
        this.f4985h = false;
        this.o = false;
        a(attributeSet);
    }

    public void b() {
        if (this.o) {
            this.o = false;
            View view = this.j;
            if (view != null && view.getVisibility() == 8) {
                g();
                this.j.setVisibility(0);
                c cVar = this.k;
                if (cVar != null) {
                    cVar.a(0);
                }
                forceLayout();
            }
        }
    }

    public final int a(int i2) {
        if (this.m) {
            return getKeyboardSharedPreferences().getInt("height", i2);
        }
        a aVar = this.n;
        return aVar != null ? aVar.a(i2) : i2;
    }

    public void b(boolean z) {
        if (d()) {
            this.o = true;
            ((InputMethodManager) getContext().getSystemService("input_method")).hideSoftInputFromWindow(getWindowToken(), 2);
        } else {
            View view = this.j;
            if (view != null && view.getVisibility() == 8) {
                g();
                this.j.setVisibility(0);
                c cVar = this.k;
                if (cVar != null) {
                    cVar.a(0);
                }
            }
        }
        if (z) {
            View view2 = this.f4984g;
            if (view2 != null) {
                view2.requestFocus();
                this.f4984g.requestFocusFromTouch();
            }
        } else if (this.f4984g != null) {
            setFocusable(true);
            setFocusableInTouchMode(true);
            this.f4984g.clearFocus();
        }
    }

    public void a() {
        if (c()) {
            this.j.setVisibility(8);
            c cVar = this.k;
            if (cVar != null) {
                cVar.a(8);
            }
        }
    }

    public void a(boolean z) {
        ((InputMethodManager) getContext().getSystemService("input_method")).hideSoftInputFromWindow(getWindowToken(), 2);
        if (z && this.f4984g != null) {
            setFocusable(true);
            setFocusableInTouchMode(true);
            this.f4984g.clearFocus();
        }
    }
}
