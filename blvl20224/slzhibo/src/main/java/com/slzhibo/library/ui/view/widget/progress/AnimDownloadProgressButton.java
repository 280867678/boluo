package com.slzhibo.library.ui.view.widget.progress;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.v4.view.animation.PathInterpolatorCompat;
import android.support.v7.widget.AppCompatTextView;
import android.util.AttributeSet;
import android.view.View;
import com.slzhibo.library.R$styleable;
import com.slzhibo.library.ui.view.widget.progress.AnimDownloadProgressButton;

/* loaded from: classes2.dex */
public class AnimDownloadProgressButton extends AppCompatTextView {
    public e.t.a.h.f.k.z.b A;
    public int B;
    public d C;

    /* renamed from: b  reason: collision with root package name */
    public Paint f5537b;

    /* renamed from: c  reason: collision with root package name */
    public volatile Paint f5538c;

    /* renamed from: d  reason: collision with root package name */
    public Paint f5539d;

    /* renamed from: e  reason: collision with root package name */
    public Paint f5540e;

    /* renamed from: f  reason: collision with root package name */
    public int[] f5541f;

    /* renamed from: g  reason: collision with root package name */
    public int[] f5542g;

    /* renamed from: h  reason: collision with root package name */
    public int f5543h;

    /* renamed from: i  reason: collision with root package name */
    public int f5544i;
    public int j;
    public float k;
    public float l;
    public int m;
    public int n;
    public float o;
    public float p;
    public float q;
    public float r;
    public RectF s;
    public LinearGradient t;
    public LinearGradient u;
    public LinearGradient v;
    public AnimatorSet w;
    public ValueAnimator x;
    public CharSequence y;
    public e.t.a.h.f.k.z.b z;

    /* loaded from: classes2.dex */
    public static class SavedState extends View.BaseSavedState {
        public static final Creator<SavedState> CREATOR = new a();

        /* renamed from: b  reason: collision with root package name */
        public int f5545b;

        /* renamed from: c  reason: collision with root package name */
        public int f5546c;

        /* renamed from: d  reason: collision with root package name */
        public String f5547d;

        /* loaded from: classes2.dex */
        public static class a implements Creator<SavedState> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel, null);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public SavedState[] newArray(int i2) {
                return new SavedState[i2];
            }
        }

        public /* synthetic */ SavedState(Parcel parcel, a aVar) {
            this(parcel);
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i2) {
            super.writeToParcel(parcel, i2);
            parcel.writeInt(this.f5545b);
            parcel.writeInt(this.f5546c);
            parcel.writeString(this.f5547d);
        }

        public SavedState(Parcelable parcelable, int i2, int i3, String str) {
            super(parcelable);
            this.f5545b = i2;
            this.f5546c = i3;
            this.f5547d = str;
        }

        public SavedState(Parcel parcel) {
            super(parcel);
            this.f5545b = parcel.readInt();
            this.f5546c = parcel.readInt();
            this.f5547d = parcel.readString();
        }
    }

    /* loaded from: classes2.dex */
    public class a implements ValueAnimator.AnimatorUpdateListener {
        public a() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            AnimDownloadProgressButton.this.q = floatValue;
            AnimDownloadProgressButton.this.r = floatValue;
            AnimDownloadProgressButton.this.invalidate();
        }
    }

    /* loaded from: classes2.dex */
    public class b implements ValueAnimator.AnimatorUpdateListener {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ ValueAnimator f5549b;

        public b(ValueAnimator valueAnimator) {
            this.f5549b = valueAnimator;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            int intValue = ((Integer) this.f5549b.getAnimatedValue()).intValue();
            int a2 = AnimDownloadProgressButton.this.a(intValue);
            int b2 = AnimDownloadProgressButton.this.b(intValue);
            AnimDownloadProgressButton.this.f5539d.setColor(AnimDownloadProgressButton.this.j);
            AnimDownloadProgressButton.this.f5540e.setColor(AnimDownloadProgressButton.this.j);
            AnimDownloadProgressButton.this.f5539d.setAlpha(a2);
            AnimDownloadProgressButton.this.f5540e.setAlpha(b2);
        }
    }

    /* loaded from: classes2.dex */
    public class c implements Animator.AnimatorListener {
        public c() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            AnimDownloadProgressButton.this.f5539d.setAlpha(0);
            AnimDownloadProgressButton.this.f5540e.setAlpha(0);
        }
    }

    /* loaded from: classes2.dex */
    public interface d {
        void a();
    }

    public AnimDownloadProgressButton(Context context) {
        this(context, null);
    }

    public final void d() {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 20.0f);
        ofFloat.setInterpolator(PathInterpolatorCompat.create(0.11f, 0.0f, 0.12f, 1.0f));
        ofFloat.addUpdateListener(new a());
        ofFloat.setDuration(1243L);
        ofFloat.setRepeatMode(1);
        ofFloat.setRepeatCount(-1);
        ValueAnimator duration = ValueAnimator.ofInt(0, 1243).setDuration(1243L);
        duration.addUpdateListener(new b(duration));
        duration.addListener(new c());
        duration.setRepeatMode(1);
        duration.setRepeatCount(-1);
        this.w = new AnimatorSet();
        this.w.playTogether(duration, ofFloat);
        this.x = ValueAnimator.ofFloat(0.0f, 0.3f, 0.5f, 0.8f, 1.0f).setDuration(3000L);
        this.x.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: e.t.a.h.f.k.z.a
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                AnimDownloadProgressButton.this.a(valueAnimator);
            }
        });
    }

    @Override // android.support.v7.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        e.t.a.h.f.k.z.b e2 = e();
        if (e2.a()) {
            if (this.f5542g == null) {
                this.f5542g = new int[2];
                int[] iArr = this.f5542g;
                int[] iArr2 = this.f5541f;
                iArr[0] = iArr2[0];
                iArr[1] = iArr2[1];
            }
            if (isPressed()) {
                int b2 = e2.b(this.f5541f[0]);
                int b3 = e2.b(this.f5541f[1]);
                if (e2.b()) {
                    c(b2, b3);
                } else {
                    c(b2, b2);
                }
            } else if (e2.b()) {
                int[] iArr3 = this.f5542g;
                c(iArr3[0], iArr3[1]);
            } else {
                int[] iArr4 = this.f5542g;
                c(iArr4[0], iArr4[0]);
            }
            invalidate();
        }
    }

    public final e.t.a.h.f.k.z.b e() {
        e.t.a.h.f.k.z.b bVar = this.A;
        return bVar != null ? bVar : this.z;
    }

    public float getButtonRadius() {
        return this.p;
    }

    public int getMaxProgress() {
        return this.m;
    }

    public int getMinProgress() {
        return this.n;
    }

    public float getProgress() {
        return this.l;
    }

    public int getState() {
        return this.B;
    }

    public int getTextColor() {
        return this.f5544i;
    }

    public int getTextCoverColor() {
        return this.j;
    }

    @Override // android.widget.TextView
    public float getTextSize() {
        return this.k;
    }

    @Override // android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (!isInEditMode()) {
            c(canvas);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof SavedState) {
            SavedState savedState = (SavedState) parcelable;
            super.onRestoreInstanceState(savedState.getSuperState());
            this.B = savedState.f5546c;
            this.l = savedState.f5545b;
            this.y = savedState.f5547d;
        }
    }

    @Override // android.widget.TextView, android.view.View
    public Parcelable onSaveInstanceState() {
        Parcelable onSaveInstanceState = super.onSaveInstanceState();
        CharSequence charSequence = this.y;
        if (charSequence != null) {
            return new SavedState(onSaveInstanceState, (int) this.l, this.B, charSequence.toString());
        }
        return super.onSaveInstanceState();
    }

    public void setButtonRadius(float f2) {
        this.p = f2;
    }

    public void setCurrentText(CharSequence charSequence) {
        this.y = charSequence;
        invalidate();
    }

    public void setLoadingEndListener(d dVar) {
        this.C = dVar;
    }

    public void setMaxProgress(int i2) {
        this.m = i2;
    }

    public void setMinProgress(int i2) {
        this.n = i2;
    }

    public void setProgress(float f2) {
        this.l = f2;
    }

    public void setProgressBtnBackgroundColor(int i2) {
        c(i2, i2);
    }

    public void setProgressBtnBackgroundSecondColor(int i2) {
        this.f5543h = i2;
    }

    @TargetApi(19)
    public void setProgressText(String str, float f2) {
        if (f2 >= this.n && f2 <= this.m) {
            this.y = str;
            if (this.x.isRunning()) {
                this.x.start();
            } else {
                this.x.start();
            }
        } else if (f2 < this.n) {
            this.l = 0.0f;
        }
    }

    public void setState(int i2) {
        if (this.B != i2) {
            this.B = i2;
            invalidate();
            if (i2 == 2) {
                this.w.start();
            } else if (i2 == 0) {
                this.w.cancel();
            } else if (i2 == 1) {
                this.w.cancel();
            }
        }
    }

    @Override // android.widget.TextView
    public void setTextColor(int i2) {
        this.f5544i = i2;
    }

    public void setTextCoverColor(int i2) {
        this.j = i2;
    }

    @Override // android.widget.TextView
    public void setTextSize(float f2) {
        this.k = f2;
        this.f5538c.setTextSize(f2);
    }

    public AnimDownloadProgressButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.k = 50.0f;
        this.l = -1.0f;
        if (!isInEditMode()) {
            c();
            a(context, attributeSet);
            b();
            d();
            return;
        }
        c();
    }

    public final void c() {
        this.z = new e.t.a.h.f.k.z.c();
    }

    public final int[] c(int i2, int i3) {
        this.f5541f = new int[2];
        int[] iArr = this.f5541f;
        iArr[0] = i2;
        iArr[1] = i3;
        return iArr;
    }

    public final void a(Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.AnimDownloadProgressButton);
        int color = obtainStyledAttributes.getColor(R$styleable.AnimDownloadProgressButton_progressbtn_background_color, Color.parseColor("#6699ff"));
        c(color, color);
        this.f5543h = obtainStyledAttributes.getColor(R$styleable.AnimDownloadProgressButton_progressbtn_background_second_color, -3355444);
        this.p = obtainStyledAttributes.getFloat(R$styleable.AnimDownloadProgressButton_progressbtn_radius, getMeasuredHeight() / 2);
        this.k = obtainStyledAttributes.getFloat(R$styleable.AnimDownloadProgressButton_progressbtn_text_size, 50.0f);
        this.f5544i = obtainStyledAttributes.getColor(R$styleable.AnimDownloadProgressButton_progressbtn_text_color, color);
        this.j = obtainStyledAttributes.getColor(R$styleable.AnimDownloadProgressButton_progressbtn_text_covercolor, -1);
        boolean z = obtainStyledAttributes.getBoolean(R$styleable.AnimDownloadProgressButton_progressbtn_enable_gradient, false);
        boolean z2 = obtainStyledAttributes.getBoolean(R$styleable.AnimDownloadProgressButton_progressbtn_enable_press, false);
        e.t.a.h.f.k.z.c cVar = (e.t.a.h.f.k.z.c) this.z;
        cVar.a(z);
        cVar.b(z2);
        if (z) {
            c(this.z.a(this.f5541f[0]), this.f5541f[0]);
        }
        obtainStyledAttributes.recycle();
    }

    public final void b() {
        this.m = 100;
        this.n = 0;
        this.l = 0.0f;
        this.f5537b = new Paint();
        this.f5537b.setAntiAlias(true);
        this.f5537b.setStyle(Paint.Style.FILL);
        this.f5538c = new Paint();
        this.f5538c.setAntiAlias(true);
        this.f5538c.setTextSize(this.k);
        if (Build.VERSION.SDK_INT >= 11) {
            setLayerType(1, this.f5538c);
        }
        this.f5539d = new Paint();
        this.f5539d.setAntiAlias(true);
        this.f5539d.setTextSize(this.k);
        this.f5540e = new Paint();
        this.f5540e.setAntiAlias(true);
        this.f5540e.setTextSize(this.k);
        this.B = 1;
        invalidate();
    }

    public final void c(Canvas canvas) {
        a(canvas);
        b(canvas);
    }

    public /* synthetic */ void a(ValueAnimator valueAnimator) {
        this.l = ((Float) valueAnimator.getAnimatedValue()).floatValue() * 100.0f;
        if (this.l >= 99.0f) {
            this.x.cancel();
            d dVar = this.C;
            if (dVar != null) {
                dVar.a();
            }
        }
        invalidate();
    }

    public final int b(int i2) {
        if (i2 >= 0 && i2 <= 83) {
            double d2 = i2;
            Double.isNaN(d2);
            return (int) (d2 * 3.072289156626506d);
        } else if (83 < i2 && i2 <= 1000) {
            return 255;
        } else {
            if (1000 >= i2 || i2 > 1083) {
                return (1083 >= i2 || i2 > 1243) ? 255 : 0;
            }
            double d3 = i2 - 1083;
            Double.isNaN(d3);
            return (int) (d3 * (-3.072289156626506d));
        }
    }

    public void a() {
        ValueAnimator valueAnimator = this.x;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.x.cancel();
        }
    }

    public final void b(Canvas canvas) {
        float height = (canvas.getHeight() / 2) - ((this.f5538c.descent() / 2.0f) + (this.f5538c.ascent() / 2.0f));
        if (this.y == null) {
            this.y = "";
        }
        float measureText = this.f5538c.measureText(this.y.toString());
        int i2 = this.B;
        if (i2 == 0) {
            this.f5538c.setShader(null);
            this.f5538c.setColor(this.j);
            canvas.drawText(this.y.toString(), (getMeasuredWidth() - measureText) / 2.0f, height, this.f5538c);
        } else if (i2 == 1) {
            float measuredWidth = getMeasuredWidth() * this.o;
            float f2 = measureText / 2.0f;
            float measuredWidth2 = (getMeasuredWidth() / 2) - f2;
            float measuredWidth3 = (getMeasuredWidth() / 2) + f2;
            float measuredWidth4 = ((f2 - (getMeasuredWidth() / 2)) + measuredWidth) / measureText;
            if (measuredWidth <= measuredWidth2) {
                this.f5538c.setShader(null);
                this.f5538c.setColor(this.f5544i);
            } else if (measuredWidth2 >= measuredWidth || measuredWidth > measuredWidth3) {
                this.f5538c.setShader(null);
                this.f5538c.setColor(this.j);
            } else {
                this.v = new LinearGradient((getMeasuredWidth() - measureText) / 2.0f, 0.0f, (getMeasuredWidth() + measureText) / 2.0f, 0.0f, new int[]{this.j, this.f5544i}, new float[]{measuredWidth4, measuredWidth4 + 0.001f}, Shader.TileMode.CLAMP);
                this.f5538c.setColor(this.f5544i);
                this.f5538c.setShader(this.v);
            }
            canvas.drawText(this.y.toString(), (getMeasuredWidth() - measureText) / 2.0f, height, this.f5538c);
        } else if (i2 == 2) {
            this.f5538c.setColor(this.j);
            canvas.drawText(this.y.toString(), (getMeasuredWidth() - measureText) / 2.0f, height, this.f5538c);
            canvas.drawCircle(((getMeasuredWidth() + measureText) / 2.0f) + 4.0f + this.q, height, 4.0f, this.f5539d);
            canvas.drawCircle(((getMeasuredWidth() + measureText) / 2.0f) + 24.0f + this.r, height, 4.0f, this.f5540e);
        }
    }

    public final int a(int i2) {
        double d2;
        double d3;
        if (i2 >= 0 && i2 <= 160) {
            return 0;
        }
        if (160 < i2 && i2 <= 243) {
            d2 = 3.072289156626506d;
            d3 = i2 - 160;
            Double.isNaN(d3);
        } else if ((243 < i2 && i2 <= 1160) || 1160 >= i2 || i2 > 1243) {
            return 255;
        } else {
            d2 = -3.072289156626506d;
            d3 = i2 - 1243;
            Double.isNaN(d3);
        }
        return (int) (d3 * d2);
    }

    public final void a(Canvas canvas) {
        this.s = new RectF();
        if (this.p == 0.0f) {
            this.p = getMeasuredHeight() / 2;
        }
        RectF rectF = this.s;
        rectF.left = 2.0f;
        rectF.top = 2.0f;
        rectF.right = getMeasuredWidth() - 2;
        this.s.bottom = getMeasuredHeight() - 2;
        e.t.a.h.f.k.z.b e2 = e();
        int i2 = this.B;
        if (i2 == 0) {
            if (e2.b()) {
                this.t = new LinearGradient(0.0f, getMeasuredHeight() / 2, getMeasuredWidth(), getMeasuredHeight() / 2, this.f5541f, (float[]) null, Shader.TileMode.CLAMP);
                this.f5537b.setShader(this.t);
            } else {
                if (this.f5537b.getShader() != null) {
                    this.f5537b.setShader(null);
                }
                this.f5537b.setColor(this.f5541f[0]);
            }
            RectF rectF2 = this.s;
            float f2 = this.p;
            canvas.drawRoundRect(rectF2, f2, f2, this.f5537b);
        } else if (i2 == 1) {
            if (e2.b()) {
                this.o = this.l / (this.m + 0.0f);
                int[] iArr = this.f5541f;
                int[] iArr2 = {iArr[0], iArr[1], this.f5543h};
                float f3 = this.o;
                this.u = new LinearGradient(0.0f, 0.0f, getMeasuredWidth(), 0.0f, iArr2, new float[]{0.0f, f3, f3 + 0.001f}, Shader.TileMode.CLAMP);
                this.f5537b.setShader(this.u);
            } else {
                this.o = this.l / (this.m + 0.0f);
                float measuredWidth = getMeasuredWidth();
                int[] iArr3 = {this.f5541f[0], this.f5543h};
                float f4 = this.o;
                this.u = new LinearGradient(0.0f, 0.0f, measuredWidth, 0.0f, iArr3, new float[]{f4, f4 + 0.001f}, Shader.TileMode.CLAMP);
                this.f5537b.setColor(this.f5541f[0]);
                this.f5537b.setShader(this.u);
            }
            RectF rectF3 = this.s;
            float f5 = this.p;
            canvas.drawRoundRect(rectF3, f5, f5, this.f5537b);
        } else if (i2 == 2) {
            if (e2.b()) {
                this.t = new LinearGradient(0.0f, getMeasuredHeight() / 2, getMeasuredWidth(), getMeasuredHeight() / 2, this.f5541f, (float[]) null, Shader.TileMode.CLAMP);
                this.f5537b.setShader(this.t);
            } else {
                this.f5537b.setShader(null);
                this.f5537b.setColor(this.f5541f[0]);
            }
            RectF rectF4 = this.s;
            float f6 = this.p;
            canvas.drawRoundRect(rectF4, f6, f6, this.f5537b);
        }
    }
}
