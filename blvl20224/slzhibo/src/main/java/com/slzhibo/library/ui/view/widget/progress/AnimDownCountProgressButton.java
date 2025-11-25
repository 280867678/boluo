package com.slzhibo.library.ui.view.widget.progress;

import android.animation.ValueAnimator;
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
import android.support.v7.widget.AppCompatTextView;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.LinearInterpolator;
import com.slzhibo.library.R$string;
import com.slzhibo.library.R$styleable;
import e.t.a.h.f.k.z.c;
import e.t.a.i.e0;

/* loaded from: classes2.dex */
public class AnimDownCountProgressButton extends AppCompatTextView {

    /* renamed from: b  reason: collision with root package name */
    public Paint f5525b;

    /* renamed from: c  reason: collision with root package name */
    public volatile Paint f5526c;

    /* renamed from: d  reason: collision with root package name */
    public int[] f5527d;

    /* renamed from: e  reason: collision with root package name */
    public int f5528e;

    /* renamed from: f  reason: collision with root package name */
    public int f5529f;

    /* renamed from: g  reason: collision with root package name */
    public int f5530g;

    /* renamed from: h  reason: collision with root package name */
    public float f5531h;

    /* renamed from: i  reason: collision with root package name */
    public float f5532i;
    public int j;
    public int k;
    public int l;
    public float m;
    public float n;
    public RectF o;
    public LinearGradient p;
    public LinearGradient q;
    public ValueAnimator r;
    public CharSequence s;
    public e.t.a.h.f.k.z.b t;
    public int u;
    public boolean v;
    public boolean w;
    public b x;

    /* loaded from: classes2.dex */
    public static class SavedState extends View.BaseSavedState {
        public static final Creator<SavedState> CREATOR = new a();

        /* renamed from: b  reason: collision with root package name */
        public int f5533b;

        /* renamed from: c  reason: collision with root package name */
        public int f5534c;

        /* renamed from: d  reason: collision with root package name */
        public String f5535d;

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
            parcel.writeInt(this.f5533b);
            parcel.writeInt(this.f5534c);
            parcel.writeString(this.f5535d);
        }

        public SavedState(Parcel parcel) {
            super(parcel);
            this.f5533b = parcel.readInt();
            this.f5534c = parcel.readInt();
            this.f5535d = parcel.readString();
        }
    }

    /* loaded from: classes2.dex */
    public class a implements ValueAnimator.AnimatorUpdateListener {
        public a() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            AnimDownCountProgressButton animDownCountProgressButton = AnimDownCountProgressButton.this;
            animDownCountProgressButton.j = (int) (animDownCountProgressButton.f5532i * (1.0f - floatValue));
            if (AnimDownCountProgressButton.this.j > 0) {
                AnimDownCountProgressButton animDownCountProgressButton2 = AnimDownCountProgressButton.this;
                animDownCountProgressButton2.s = animDownCountProgressButton2.getContext().getString(R$string.fq_git_batter, String.valueOf(AnimDownCountProgressButton.this.j));
                AnimDownCountProgressButton.this.invalidate();
            } else if (AnimDownCountProgressButton.this.j == 0 && AnimDownCountProgressButton.this.w) {
                AnimDownCountProgressButton.this.w = false;
                AnimDownCountProgressButton.this.setCurrentText(R$string.fq_text_send);
                if (AnimDownCountProgressButton.this.x != null) {
                    AnimDownCountProgressButton.this.x.onFinish();
                }
            }
        }
    }

    /* loaded from: classes2.dex */
    public interface b {
        void onFinish();

        void onStart();
    }

    public AnimDownCountProgressButton(Context context) {
        this(context, null);
    }

    @Override // android.support.v7.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
    }

    public float getButtonRadius() {
        return this.n;
    }

    public int getMaxProgress() {
        return this.k;
    }

    public int getMinProgress() {
        return this.l;
    }

    public float getProgress() {
        return this.f5532i;
    }

    public int getState() {
        return this.u;
    }

    public int getTextColor() {
        return this.f5529f;
    }

    public int getTextCoverColor() {
        return this.f5530g;
    }

    @Override // android.widget.TextView
    public float getTextSize() {
        return this.f5531h;
    }

    @Override // android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (!isInEditMode()) {
            c(canvas);
        }
    }

    public void setButtonRadius(float f2) {
        this.n = f2;
    }

    public void setCurrentText(CharSequence charSequence) {
        this.s = charSequence;
        invalidate();
    }

    public void setDownCountListener(b bVar) {
        this.x = bVar;
    }

    @Override // android.widget.TextView, android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        this.u = 0;
        c();
        invalidate();
    }

    public void setFullCorner(boolean z) {
        this.v = z;
        invalidate();
    }

    public void setMaxProgress(int i2) {
        this.k = i2;
    }

    public void setMinProgress(int i2) {
        this.l = i2;
    }

    public void setProgress(float f2) {
        this.f5532i = f2;
    }

    public void setProgressBtnBackgroundColor(int i2) {
        c(i2, i2);
    }

    public void setProgressBtnBackgroundSecondColor(int i2) {
        this.f5528e = i2;
    }

    public void setState(int i2) {
        if (this.u != i2) {
            this.u = i2;
            invalidate();
        }
    }

    @Override // android.widget.TextView
    public void setTextColor(int i2) {
        this.f5529f = i2;
    }

    public void setTextCoverColor(int i2) {
        this.f5530g = i2;
    }

    @Override // android.widget.TextView
    public void setTextSize(float f2) {
        this.f5531h = f2;
        this.f5526c.setTextSize(e0.b(f2));
    }

    public AnimDownCountProgressButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f5531h = 50.0f;
        this.f5532i = -1.0f;
        this.v = true;
        this.w = true;
        if (!isInEditMode()) {
            b();
            a(context, attributeSet);
            a();
            d();
            return;
        }
        b();
    }

    public final void b() {
        this.t = new c();
    }

    public final int[] c(int i2, int i3) {
        this.f5527d = new int[2];
        int[] iArr = this.f5527d;
        iArr[0] = i2;
        iArr[1] = i3;
        return iArr;
    }

    public final void d() {
        this.r = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(5000L);
        this.r.setInterpolator(new LinearInterpolator());
        this.r.addUpdateListener(new a());
    }

    public final void b(Canvas canvas) {
        float height = (canvas.getHeight() / 2) - ((this.f5526c.descent() / 2.0f) + (this.f5526c.ascent() / 2.0f));
        if (this.s == null) {
            this.s = "";
        }
        float measureText = this.f5526c.measureText(this.s.toString());
        int i2 = this.u;
        if (i2 == 0) {
            this.f5526c.setShader(null);
            this.f5526c.setColor(this.f5530g);
            canvas.drawText(this.s.toString(), (getMeasuredWidth() - measureText) / 2.0f, height, this.f5526c);
        } else if (i2 == 1) {
            float measuredWidth = getMeasuredWidth() * this.m;
            float f2 = measureText / 2.0f;
            float measuredWidth2 = (getMeasuredWidth() / 2) - f2;
            float measuredWidth3 = (getMeasuredWidth() / 2) + f2;
            float measuredWidth4 = ((f2 - (getMeasuredWidth() / 2)) + measuredWidth) / measureText;
            if (measuredWidth <= measuredWidth2) {
                this.f5526c.setShader(null);
                this.f5526c.setColor(this.f5529f);
            } else if (measuredWidth2 >= measuredWidth || measuredWidth > measuredWidth3) {
                this.f5526c.setShader(null);
                this.f5526c.setColor(this.f5530g);
            } else {
                this.q = new LinearGradient((getMeasuredWidth() - measureText) / 2.0f, 0.0f, (getMeasuredWidth() + measureText) / 2.0f, 0.0f, new int[]{this.f5530g, this.f5529f}, new float[]{measuredWidth4, measuredWidth4 + 0.001f}, Shader.TileMode.CLAMP);
                this.f5526c.setColor(this.f5529f);
                this.f5526c.setShader(this.q);
            }
            canvas.drawText(this.s.toString(), (getMeasuredWidth() - measureText) / 2.0f, height, this.f5526c);
        }
    }

    public void setCurrentText(int i2) {
        this.s = getContext().getResources().getText(i2);
        invalidate();
    }

    public final void a(Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.AnimDownloadProgressButton);
        int color = obtainStyledAttributes.getColor(R$styleable.AnimDownloadProgressButton_progressbtn_background_color, Color.parseColor("#6699ff"));
        c(color, color);
        this.f5528e = obtainStyledAttributes.getColor(R$styleable.AnimDownloadProgressButton_progressbtn_background_second_color, -3355444);
        this.n = obtainStyledAttributes.getFloat(R$styleable.AnimDownloadProgressButton_progressbtn_radius, getMeasuredHeight() / 2);
        this.f5531h = obtainStyledAttributes.getFloat(R$styleable.AnimDownloadProgressButton_progressbtn_text_size, 50.0f);
        this.f5529f = obtainStyledAttributes.getColor(R$styleable.AnimDownloadProgressButton_progressbtn_text_color, color);
        this.f5530g = obtainStyledAttributes.getColor(R$styleable.AnimDownloadProgressButton_progressbtn_text_covercolor, -1);
        boolean z = obtainStyledAttributes.getBoolean(R$styleable.AnimDownloadProgressButton_progressbtn_enable_gradient, false);
        boolean z2 = obtainStyledAttributes.getBoolean(R$styleable.AnimDownloadProgressButton_progressbtn_enable_press, false);
        c cVar = (c) this.t;
        cVar.a(z);
        cVar.b(z2);
        if (z) {
            c(this.t.a(this.f5527d[0]), this.f5527d[0]);
        }
        obtainStyledAttributes.recycle();
    }

    public final void c(Canvas canvas) {
        a(canvas);
        b(canvas);
    }

    public void c() {
        ValueAnimator valueAnimator = this.r;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.r.removeAllListeners();
        }
    }

    public final void a() {
        this.k = 50;
        this.l = 0;
        this.f5532i = 0.0f;
        this.f5525b = new Paint();
        this.f5525b.setAntiAlias(true);
        this.f5525b.setStyle(Paint.Style.FILL);
        this.f5526c = new Paint();
        this.f5526c.setAntiAlias(true);
        this.f5526c.setTextSize(e0.b(this.f5531h));
        if (Build.VERSION.SDK_INT >= 11) {
            setLayerType(1, this.f5526c);
        }
        this.u = 0;
        invalidate();
    }

    public final void a(Canvas canvas) {
        this.o = new RectF();
        if (this.n == 0.0f) {
            this.n = getMeasuredHeight() / 2;
        }
        this.o.left = this.v ? 0.0f : -100.0f;
        RectF rectF = this.o;
        rectF.top = 0.0f;
        rectF.right = getMeasuredWidth();
        this.o.bottom = getMeasuredHeight();
        int i2 = this.u;
        if (i2 == 0) {
            if (this.f5525b.getShader() != null) {
                this.f5525b.setShader(null);
            }
            if (isEnabled()) {
                this.f5525b.setColor(this.f5528e);
            } else {
                this.f5525b.setColor(Color.parseColor("#ff666666"));
            }
            RectF rectF2 = this.o;
            float f2 = this.n;
            canvas.drawRoundRect(rectF2, f2, f2, this.f5525b);
        } else if (i2 == 1) {
            this.m = this.j / (this.k + 0.0f);
            float measuredWidth = getMeasuredWidth();
            int[] iArr = {this.f5527d[0], this.f5528e};
            float f3 = this.m;
            this.p = new LinearGradient(0.0f, 0.0f, measuredWidth, 0.0f, iArr, new float[]{f3, f3 + 0.001f}, Shader.TileMode.CLAMP);
            this.f5525b.setColor(this.f5527d[0]);
            this.f5525b.setShader(this.p);
            RectF rectF3 = this.o;
            float f4 = this.n;
            canvas.drawRoundRect(rectF3, f4, f4, this.f5525b);
        }
    }

    public void a(int i2) {
        this.u = 1;
        this.f5532i = i2;
        this.j = 0;
        b bVar = this.x;
        if (bVar != null) {
            bVar.onStart();
        }
        this.w = true;
        this.r.start();
    }
}
