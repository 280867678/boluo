package com.slzhibo.library.ui.view.widget;

import android.content.Context;
import android.graphics.Camera;
import android.graphics.Matrix;
import android.graphics.drawable.Drawable;
import android.support.annotation.DrawableRes;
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
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.NumberUtils;
import e.b.a.b.d;

/* loaded from: classes2.dex */
public class ScrollTextViewForGrade extends TextSwitcher implements ViewSwitcher.ViewFactory {

    /* renamed from: b  reason: collision with root package name */
    public Context f4966b;

    /* renamed from: c  reason: collision with root package name */
    public b f4967c;

    /* renamed from: d  reason: collision with root package name */
    public b f4968d;

    /* renamed from: e  reason: collision with root package name */
    public float f4969e;

    /* renamed from: f  reason: collision with root package name */
    public CharSequence f4970f;

    /* loaded from: classes2.dex */
    public class b extends Animation {

        /* renamed from: b  reason: collision with root package name */
        public final float f4971b;

        /* renamed from: c  reason: collision with root package name */
        public final float f4972c;

        /* renamed from: d  reason: collision with root package name */
        public float f4973d;

        /* renamed from: e  reason: collision with root package name */
        public float f4974e;

        /* renamed from: f  reason: collision with root package name */
        public final boolean f4975f;

        /* renamed from: g  reason: collision with root package name */
        public final boolean f4976g;

        /* renamed from: h  reason: collision with root package name */
        public Camera f4977h;

        @Override // android.view.animation.Animation
        public void applyTransformation(float f2, Transformation transformation) {
            float f3 = this.f4973d;
            float f4 = this.f4974e;
            Camera camera = this.f4977h;
            int i2 = this.f4976g ? 1 : -1;
            Matrix matrix = transformation.getMatrix();
            camera.save();
            if (this.f4975f) {
                camera.translate(0.0f, i2 * this.f4974e * (f2 - 1.0f), 0.0f);
            } else {
                camera.translate(0.0f, i2 * this.f4974e * f2, 0.0f);
            }
            camera.getMatrix(matrix);
            camera.restore();
            matrix.preTranslate(-f3, -f4);
            matrix.postTranslate(f3, f4);
        }

        @Override // android.view.animation.Animation
        public void initialize(int i2, int i3, int i4, int i5) {
            super.initialize(i2, i3, i4, i5);
            this.f4977h = new Camera();
            this.f4974e = ScrollTextViewForGrade.this.getHeight() / 2.0f;
            this.f4973d = ScrollTextViewForGrade.this.getWidth() / 2.0f;
        }

        public b(float f2, float f3, boolean z, boolean z2) {
            this.f4971b = f2;
            this.f4972c = f3;
            this.f4975f = z;
            this.f4976g = z2;
        }
    }

    public ScrollTextViewForGrade(Context context) {
        this(context, null);
    }

    public final void a() {
        setFactory(this);
        this.f4967c = a(-90.0f, 0.0f, true);
        this.f4968d = a(0.0f, 90.0f, false);
        setInAnimation(this.f4967c);
        setOutAnimation(this.f4968d);
    }

    public final void b(@DrawableRes int i2, TextView textView) {
        textView.setCompoundDrawablesWithIntrinsicBounds(ContextCompat.getDrawable(this.f4966b, i2), (Drawable) null, (Drawable) null, (Drawable) null);
    }

    @Override // android.widget.ViewSwitcher.ViewFactory
    public View makeView() {
        TextView textView = new TextView(this.f4966b);
        textView.setGravity(GravityCompat.START);
        textView.setCompoundDrawablePadding(d.a(3.0f));
        textView.setPadding(d.a(2.0f), d.a(0.6f), d.a(4.0f), d.a(0.6f));
        textView.setTextSize(2, this.f4969e);
        textView.setMinWidth(d.a(40.0f));
        textView.setGravity(16);
        textView.setSingleLine(true);
        textView.setTextColor(-1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        AppUtils.formatTvNumTypeface(getContext(), textView, "");
        return textView;
    }

    @Override // android.widget.TextSwitcher
    public void setText(CharSequence charSequence) {
        this.f4970f = charSequence;
        TextView textView = (TextView) getNextView();
        a(NumberUtils.string2int(charSequence.toString()), textView);
        if (textView != null) {
            super.setText(charSequence);
        }
    }

    public ScrollTextViewForGrade(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f4969e = 10.0f;
        this.f4966b = context;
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
        this.f4969e = f2;
        setFactory(this);
        if (!TextUtils.isEmpty(this.f4970f)) {
            setText(this.f4970f);
        }
    }

    public final void a(int i2, TextView textView) {
        textView.setBackgroundResource(AppUtils.getUserGradeBackgroundResource(true, i2));
        b(AppUtils.getUserGradeIconResource(false, i2), textView);
    }
}
