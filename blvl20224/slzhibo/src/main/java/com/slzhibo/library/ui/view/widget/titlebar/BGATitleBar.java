package com.slzhibo.library.ui.view.widget.titlebar;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.support.annotation.DrawableRes;
import android.support.annotation.IdRes;
import android.support.v7.widget.AppCompatCheckedTextView;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.widget.RelativeLayout;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$styleable;

/* loaded from: classes2.dex */
public class BGATitleBar extends RelativeLayout {

    /* renamed from: b  reason: collision with root package name */
    public AppCompatCheckedTextView f5698b;

    /* renamed from: c  reason: collision with root package name */
    public AppCompatCheckedTextView f5699c;

    /* renamed from: d  reason: collision with root package name */
    public AppCompatCheckedTextView f5700d;

    /* renamed from: e  reason: collision with root package name */
    public AppCompatCheckedTextView f5701e;

    /* renamed from: f  reason: collision with root package name */
    public e f5702f;

    /* loaded from: classes2.dex */
    public class a extends e.t.a.h.f.k.d0.a {
        public a() {
        }

        @Override // e.t.a.h.f.k.d0.a
        public void a(View view) {
            if (BGATitleBar.this.f5702f != null) {
                BGATitleBar.this.f5702f.a();
            }
        }
    }

    /* loaded from: classes2.dex */
    public class b extends e.t.a.h.f.k.d0.a {
        public b() {
        }

        @Override // e.t.a.h.f.k.d0.a
        public void a(View view) {
            if (BGATitleBar.this.f5702f != null) {
                BGATitleBar.this.f5702f.b();
            }
        }
    }

    /* loaded from: classes2.dex */
    public class c extends e.t.a.h.f.k.d0.a {
        public c() {
        }

        @Override // e.t.a.h.f.k.d0.a
        public void a(View view) {
            if (BGATitleBar.this.f5702f != null) {
                BGATitleBar.this.f5702f.c();
            }
        }
    }

    /* loaded from: classes2.dex */
    public class d extends e.t.a.h.f.k.d0.a {
        public d() {
        }

        @Override // e.t.a.h.f.k.d0.a
        public void a(View view) {
            if (BGATitleBar.this.f5702f != null) {
                BGATitleBar.this.f5702f.d();
            }
        }
    }

    /* loaded from: classes2.dex */
    public interface e {
        void a();

        void b();

        void c();

        void d();
    }

    public BGATitleBar(Context context) {
        this(context, null);
    }

    public BGATitleBar b(int i2) {
        this.f5699c.setMaxWidth(i2);
        return this;
    }

    public BGATitleBar c(@DrawableRes int i2) {
        a(getResources().getDrawable(i2));
        return this;
    }

    public BGATitleBar d(int i2) {
        this.f5700d.setMaxWidth(i2);
        this.f5701e.setMaxWidth(i2);
        return this;
    }

    public void e() {
        this.f5699c = (AppCompatCheckedTextView) a(R$id.ctv_bgatitlebar_left);
        this.f5700d = (AppCompatCheckedTextView) a(R$id.ctv_bgatitlebar_right);
        this.f5701e = (AppCompatCheckedTextView) a(R$id.ctv_bgatitlebar_right_secondary);
        this.f5698b = (AppCompatCheckedTextView) a(R$id.ctv_bgatitlebar_title);
    }

    public void f() {
        this.f5699c.setOnClickListener(new a());
        this.f5698b.setOnClickListener(new b());
        this.f5700d.setOnClickListener(new c());
        this.f5701e.setOnClickListener(new d());
    }

    public BGATitleBar g() {
        this.f5699c.setVisibility(0);
        return this;
    }

    public AppCompatCheckedTextView getLeftCtv() {
        return this.f5699c;
    }

    public AppCompatCheckedTextView getRightCtv() {
        return this.f5700d;
    }

    public AppCompatCheckedTextView getRightSecondaryCtv() {
        return this.f5701e;
    }

    public AppCompatCheckedTextView getTitleCtv() {
        return this.f5698b;
    }

    public BGATitleBar h() {
        this.f5700d.setVisibility(0);
        return this;
    }

    public BGATitleBar i() {
        this.f5701e.setVisibility(0);
        return this;
    }

    public BGATitleBar j() {
        this.f5698b.setVisibility(0);
        return this;
    }

    public BGATitleBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public final void a(Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.BGATitleBar);
        int indexCount = obtainStyledAttributes.getIndexCount();
        for (int i2 = 0; i2 < indexCount; i2++) {
            a(obtainStyledAttributes.getIndex(i2), obtainStyledAttributes);
        }
        obtainStyledAttributes.recycle();
    }

    public BGATitleBar b(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            this.f5701e.setText("");
            if (this.f5701e.getCompoundDrawables()[2] == null) {
                c();
            }
        } else {
            this.f5701e.setText(charSequence);
            i();
        }
        return this;
    }

    public BGATitleBar c() {
        this.f5701e.setVisibility(8);
        return this;
    }

    public BGATitleBar(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        View.inflate(context, R$layout.view_bgatitlebar, this);
        e();
        f();
        a(context, attributeSet);
    }

    public BGATitleBar c(Drawable drawable) {
        if (drawable == null) {
            this.f5701e.setCompoundDrawables(null, null, null, null);
            if (TextUtils.isEmpty(this.f5701e.getText())) {
                c();
            }
        } else {
            drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
            this.f5701e.setCompoundDrawables(null, null, drawable, null);
            i();
        }
        return this;
    }

    public BGATitleBar d() {
        this.f5698b.setVisibility(8);
        return this;
    }

    public BGATitleBar d(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            this.f5698b.setText("");
            if (this.f5698b.getCompoundDrawables()[2] == null) {
                d();
            }
        } else {
            this.f5698b.setText(charSequence);
            j();
        }
        return this;
    }

    public BGATitleBar e(@DrawableRes int i2) {
        b(getResources().getDrawable(i2));
        return this;
    }

    public BGATitleBar f(int i2) {
        this.f5698b.setMaxWidth(i2);
        return this;
    }

    public void a(int i2, TypedArray typedArray) {
        if (i2 == R$styleable.BGATitleBar_bgatitlebar_leftText) {
            a(typedArray.getText(i2));
        } else if (i2 == R$styleable.BGATitleBar_bgatitlebar_titleText) {
            d(typedArray.getText(i2));
        } else if (i2 == R$styleable.BGATitleBar_bgatitlebar_rightText) {
            c(typedArray.getText(i2));
        } else if (i2 == R$styleable.BGATitleBar_bgatitlebar_rightSecondaryText) {
            b(typedArray.getText(i2));
        } else if (i2 == R$styleable.BGATitleBar_bgatitlebar_leftDrawable) {
            a(typedArray.getDrawable(i2));
        } else if (i2 == R$styleable.BGATitleBar_bgatitlebar_titleDrawable) {
            d(typedArray.getDrawable(i2));
        } else if (i2 == R$styleable.BGATitleBar_bgatitlebar_rightDrawable) {
            b(typedArray.getDrawable(i2));
        } else if (i2 == R$styleable.BGATitleBar_bgatitlebar_rightSecondaryDrawable) {
            c(typedArray.getDrawable(i2));
        } else if (i2 == R$styleable.BGATitleBar_bgatitlebar_leftAndRightTextSize) {
            float dimensionPixelSize = typedArray.getDimensionPixelSize(i2, b(getContext(), 12.0f));
            this.f5699c.setTextSize(0, dimensionPixelSize);
            this.f5700d.setTextSize(0, dimensionPixelSize);
            this.f5701e.setTextSize(0, dimensionPixelSize);
        } else if (i2 == R$styleable.BGATitleBar_bgatitlebar_titleTextSize) {
            this.f5698b.setTextSize(0, typedArray.getDimensionPixelSize(i2, b(getContext(), 16.0f)));
        } else if (i2 == R$styleable.BGATitleBar_bgatitlebar_leftAndRightTextColor) {
            this.f5699c.setTextColor(typedArray.getColorStateList(i2));
            this.f5700d.setTextColor(typedArray.getColorStateList(i2));
            this.f5701e.setTextColor(typedArray.getColorStateList(i2));
        } else if (i2 == R$styleable.BGATitleBar_bgatitlebar_titleTextColor) {
            this.f5698b.setTextColor(typedArray.getColorStateList(i2));
        } else if (i2 == R$styleable.BGATitleBar_bgatitlebar_titleDrawablePadding) {
            this.f5698b.setCompoundDrawablePadding(typedArray.getDimensionPixelSize(i2, a(getContext(), 3.0f)));
        } else if (i2 == R$styleable.BGATitleBar_bgatitlebar_leftDrawablePadding) {
            this.f5699c.setCompoundDrawablePadding(typedArray.getDimensionPixelSize(i2, a(getContext(), 3.0f)));
        } else if (i2 == R$styleable.BGATitleBar_bgatitlebar_rightDrawablePadding) {
            this.f5700d.setCompoundDrawablePadding(typedArray.getDimensionPixelSize(i2, a(getContext(), 3.0f)));
            this.f5701e.setCompoundDrawablePadding(typedArray.getDimensionPixelSize(i2, a(getContext(), 3.0f)));
        } else if (i2 == R$styleable.BGATitleBar_bgatitlebar_leftAndRightPadding) {
            int dimensionPixelSize2 = typedArray.getDimensionPixelSize(i2, a(getContext(), 10.0f));
            this.f5699c.setPadding(dimensionPixelSize2, 0, dimensionPixelSize2, 0);
            int i3 = dimensionPixelSize2 / 2;
            this.f5700d.setPadding(i3, 0, dimensionPixelSize2, 0);
            this.f5701e.setPadding(i3, 0, i3, 0);
        } else if (i2 == R$styleable.BGATitleBar_bgatitlebar_leftMaxWidth) {
            b(typedArray.getDimensionPixelSize(i2, a(getContext(), 85.0f)));
        } else if (i2 == R$styleable.BGATitleBar_bgatitlebar_rightMaxWidth) {
            d(typedArray.getDimensionPixelSize(i2, a(getContext(), 85.0f)));
        } else if (i2 == R$styleable.BGATitleBar_bgatitlebar_titleMaxWidth) {
            f(typedArray.getDimensionPixelSize(i2, a(getContext(), 144.0f)));
        } else if (i2 == R$styleable.BGATitleBar_bgatitlebar_isTitleTextBold) {
            this.f5698b.getPaint().setTypeface(a(typedArray.getBoolean(i2, true)));
        } else if (i2 == R$styleable.BGATitleBar_bgatitlebar_isLeftTextBold) {
            this.f5699c.getPaint().setTypeface(a(typedArray.getBoolean(i2, false)));
        } else if (i2 == R$styleable.BGATitleBar_bgatitlebar_isRightTextBold) {
            this.f5700d.getPaint().setTypeface(a(typedArray.getBoolean(i2, false)));
            this.f5701e.getPaint().setTypeface(a(typedArray.getBoolean(i2, false)));
        }
    }

    public BGATitleBar b() {
        this.f5700d.setVisibility(8);
        return this;
    }

    public BGATitleBar b(Drawable drawable) {
        if (drawable == null) {
            this.f5700d.setCompoundDrawables(null, null, null, null);
            if (TextUtils.isEmpty(this.f5700d.getText())) {
                b();
            }
        } else {
            drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
            this.f5700d.setCompoundDrawables(null, null, drawable, null);
            h();
        }
        return this;
    }

    public BGATitleBar c(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            this.f5700d.setText("");
            if (this.f5700d.getCompoundDrawables()[2] == null) {
                b();
            }
        } else {
            this.f5700d.setText(charSequence);
            h();
        }
        return this;
    }

    public BGATitleBar d(Drawable drawable) {
        if (drawable == null) {
            this.f5698b.setCompoundDrawables(null, null, null, null);
            if (TextUtils.isEmpty(this.f5698b.getText())) {
                d();
            }
        } else {
            drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
            this.f5698b.setCompoundDrawables(null, null, drawable, null);
            j();
        }
        return this;
    }

    public static int b(Context context, float f2) {
        return (int) TypedValue.applyDimension(2, f2, context.getResources().getDisplayMetrics());
    }

    public final Typeface a(boolean z) {
        return z ? Typeface.DEFAULT_BOLD : Typeface.DEFAULT;
    }

    public BGATitleBar a() {
        this.f5699c.setVisibility(8);
        return this;
    }

    public BGATitleBar a(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            this.f5699c.setText("");
            if (this.f5699c.getCompoundDrawables()[0] == null) {
                a();
            }
        } else {
            this.f5699c.setText(charSequence);
            g();
        }
        return this;
    }

    public BGATitleBar a(Drawable drawable) {
        if (drawable == null) {
            this.f5699c.setCompoundDrawables(null, null, null, null);
            if (TextUtils.isEmpty(this.f5699c.getText())) {
                a();
            }
        } else {
            drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
            this.f5699c.setCompoundDrawables(drawable, null, null, null);
            g();
        }
        return this;
    }

    public BGATitleBar a(e eVar) {
        this.f5702f = eVar;
        return this;
    }

    public <VT extends View> VT a(@IdRes int i2) {
        return (VT) findViewById(i2);
    }

    public static int a(Context context, float f2) {
        return (int) TypedValue.applyDimension(1, f2, context.getResources().getDisplayMetrics());
    }
}
