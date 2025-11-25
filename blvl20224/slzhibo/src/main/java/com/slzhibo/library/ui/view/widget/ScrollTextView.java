package com.slzhibo.library.ui.view.widget;

import android.content.Context;
import android.graphics.Camera;
import android.graphics.Matrix;
import android.support.v4.content.ContextCompat;
import android.support.v4.view.GravityCompat;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.Animation;
import android.view.animation.Transformation;
import android.widget.TextSwitcher;
import android.widget.TextView;
import android.widget.ViewSwitcher;
import com.slzhibo.library.R$color;
import e.b.a.b.d;

/* loaded from: classes2.dex */
public class ScrollTextView extends TextSwitcher implements ViewSwitcher.ViewFactory {

    /* renamed from: b  reason: collision with root package name */
    public Context f4953b;

    /* renamed from: c  reason: collision with root package name */
    public b f4954c;

    /* renamed from: d  reason: collision with root package name */
    public b f4955d;

    /* renamed from: e  reason: collision with root package name */
    public float f4956e;

    /* renamed from: f  reason: collision with root package name */
    public CharSequence f4957f;

    /* loaded from: classes2.dex */
    public class b extends Animation {

        /* renamed from: b  reason: collision with root package name */
        public final float f4958b;

        /* renamed from: c  reason: collision with root package name */
        public final float f4959c;

        /* renamed from: d  reason: collision with root package name */
        public float f4960d;

        /* renamed from: e  reason: collision with root package name */
        public float f4961e;

        /* renamed from: f  reason: collision with root package name */
        public final boolean f4962f;

        /* renamed from: g  reason: collision with root package name */
        public final boolean f4963g;

        /* renamed from: h  reason: collision with root package name */
        public Camera f4964h;

        @Override // android.view.animation.Animation
        public void applyTransformation(float f2, Transformation transformation) {
            float f3 = this.f4960d;
            float f4 = this.f4961e;
            Camera camera = this.f4964h;
            int i2 = this.f4963g ? 1 : -1;
            Matrix matrix = transformation.getMatrix();
            camera.save();
            if (this.f4962f) {
                camera.translate(0.0f, i2 * this.f4961e * (f2 - 1.0f), 0.0f);
            } else {
                camera.translate(0.0f, i2 * this.f4961e * f2, 0.0f);
            }
            camera.getMatrix(matrix);
            camera.restore();
            matrix.preTranslate(-f3, -f4);
            matrix.postTranslate(f3, f4);
        }

        @Override // android.view.animation.Animation
        public void initialize(int i2, int i3, int i4, int i5) {
            super.initialize(i2, i3, i4, i5);
            this.f4964h = new Camera();
            this.f4961e = ScrollTextView.this.getHeight() / 2.0f;
            this.f4960d = ScrollTextView.this.getWidth() / 2.0f;
        }

        public b(float f2, float f3, boolean z, boolean z2) {
            this.f4958b = f2;
            this.f4959c = f3;
            this.f4962f = z;
            this.f4963g = z2;
        }
    }

    public ScrollTextView(Context context) {
        this(context, null);
    }

    public final void a() {
        setFactory(this);
        this.f4954c = a(-90.0f, 0.0f, true);
        this.f4955d = a(0.0f, 90.0f, false);
        setInAnimation(this.f4954c);
        setOutAnimation(this.f4955d);
    }

    @Override // android.widget.ViewSwitcher.ViewFactory
    public View makeView() {
        TextView textView = new TextView(this.f4953b);
        textView.setGravity(GravityCompat.START);
        textView.setPadding(d.a(5.0f), d.a(5.0f), d.a(5.0f), d.a(5.0f));
        textView.setTextSize(2, this.f4956e);
        textView.setGravity(16);
        textView.setSingleLine(true);
        textView.setTextColor(-1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setShadowLayer(4.0f, 0.0f, 5.0f, ContextCompat.getColor(this.f4953b, R$color.fq_text_shadow_color));
        return textView;
    }

    @Override // android.widget.TextSwitcher
    public void setText(CharSequence charSequence) {
        this.f4957f = charSequence;
        super.setText(charSequence);
    }

    public ScrollTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f4956e = 12.0f;
        this.f4953b = context;
        a();
    }

    public final b a(float f2, float f3, boolean z) {
        b bVar = new b(f2, f3, z, true);
        bVar.setDuration(250L);
        bVar.setFillAfter(false);
        bVar.setInterpolator(new AccelerateInterpolator());
        return bVar;
    }

    public void a(float f2) {
        removeAllViews();
        this.f4956e = f2;
        setFactory(this);
        if (!TextUtils.isEmpty(this.f4957f)) {
            setText(this.f4957f);
        }
    }
}
