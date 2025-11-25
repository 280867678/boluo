package com.slzhibo.library.ui.view.custom.luckpan;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.os.Bundle;
import android.os.Parcelable;
import android.support.v4.app.NotificationCompat;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.view.View;
import com.slzhibo.library.R$styleable;
import com.tencent.smtt.sdk.TbsListener;
import e.t.a.i.e0;
import java.text.DecimalFormat;

/* loaded from: classes2.dex */
public class ArcProgress extends View {

    /* renamed from: b  reason: collision with root package name */
    public Paint f4029b;

    /* renamed from: c  reason: collision with root package name */
    public Paint f4030c;

    /* renamed from: d  reason: collision with root package name */
    public RectF f4031d;

    /* renamed from: e  reason: collision with root package name */
    public float f4032e;

    /* renamed from: f  reason: collision with root package name */
    public float f4033f;

    /* renamed from: g  reason: collision with root package name */
    public String f4034g;

    /* renamed from: h  reason: collision with root package name */
    public float f4035h;

    /* renamed from: i  reason: collision with root package name */
    public int f4036i;
    public float j;
    public int k;
    public int l;
    public float m;
    public float n;
    public final int o;
    public final int p;
    public final float q;
    public final float r;
    public final float s;
    public float t;
    public final int u;

    public ArcProgress(Context context) {
        this(context, null);
    }

    public void a(TypedArray typedArray) {
        this.l = typedArray.getColor(R$styleable.ArcProgress_arc_finished_color, this.o);
        this.f4036i = typedArray.getColor(R$styleable.ArcProgress_arc_text_color, this.p);
        this.f4035h = typedArray.getDimension(R$styleable.ArcProgress_arc_text_size, this.t);
        this.m = typedArray.getFloat(R$styleable.ArcProgress_arc_angle, 288.0f);
        setMax(typedArray.getInt(R$styleable.ArcProgress_arc_max, 100));
        setProgress(typedArray.getFloat(R$styleable.ArcProgress_arc_progress, 0.0f));
        this.f4032e = typedArray.getDimension(R$styleable.ArcProgress_arc_stroke_width, this.s);
        this.f4033f = typedArray.getDimension(R$styleable.ArcProgress_arc_suffix_text_size, this.q);
        this.n = typedArray.getDimension(R$styleable.ArcProgress_arc_suffix_text_padding, this.r);
        this.f4034g = typedArray.getString(R$styleable.ArcProgress_arc_bottom_text);
    }

    public float getArcAngle() {
        return this.m;
    }

    public String getBottomText() {
        return this.f4034g;
    }

    public int getFinishedStrokeColor() {
        return this.l;
    }

    public int getMax() {
        return this.k;
    }

    public float getProgress() {
        return this.j;
    }

    public float getStrokeWidth() {
        return this.f4032e;
    }

    public float getSuffixTextPadding() {
        return this.n;
    }

    public float getSuffixTextSize() {
        return this.f4033f;
    }

    @Override // android.view.View
    public int getSuggestedMinimumHeight() {
        return this.u;
    }

    @Override // android.view.View
    public int getSuggestedMinimumWidth() {
        return this.u;
    }

    public int getTextColor() {
        return this.f4036i;
    }

    @Override // android.view.View
    public void invalidate() {
        a();
        super.invalidate();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        float f2 = 270.0f - (this.m / 2.0f);
        float max = (this.j / getMax()) * this.m;
        float f3 = this.j == 0.0f ? 0.01f : f2;
        canvas.drawArc(this.f4031d, f2, this.m, false, this.f4030c);
        canvas.drawArc(this.f4031d, f3, max, false, this.f4029b);
    }

    @Override // android.view.View
    public void onMeasure(int i2, int i3) {
        setMeasuredDimension(i2, i3);
        int min = Math.min(MeasureSpec.getSize(i2), MeasureSpec.getSize(i3));
        float f2 = min;
        this.f4031d.set((this.f4032e / 2.0f) + getPaddingLeft(), (this.f4032e / 2.0f) + getPaddingTop(), (f2 - (this.f4032e / 2.0f)) - getPaddingRight(), (f2 - (this.f4032e / 2.0f)) - getPaddingBottom());
        setMeasuredDimension(min, min);
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof Bundle) {
            Bundle bundle = (Bundle) parcelable;
            this.f4032e = bundle.getFloat("stroke_width");
            this.f4033f = bundle.getFloat("suffix_text_size");
            this.n = bundle.getFloat("suffix_text_padding");
            this.f4034g = bundle.getString("bottom_text");
            this.f4035h = bundle.getFloat("text_size");
            this.f4036i = bundle.getInt("text_color");
            setMax(bundle.getInt("max"));
            setProgress(bundle.getFloat(NotificationCompat.CATEGORY_PROGRESS));
            this.l = bundle.getInt("finished_stroke_color");
            a();
            super.onRestoreInstanceState(bundle.getParcelable("saved_instance"));
            return;
        }
        super.onRestoreInstanceState(parcelable);
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        Bundle bundle = new Bundle();
        bundle.putParcelable("saved_instance", super.onSaveInstanceState());
        bundle.putFloat("stroke_width", getStrokeWidth());
        bundle.putFloat("suffix_text_size", getSuffixTextSize());
        bundle.putFloat("suffix_text_padding", getSuffixTextPadding());
        bundle.putString("bottom_text", getBottomText());
        bundle.putInt("text_color", getTextColor());
        bundle.putFloat(NotificationCompat.CATEGORY_PROGRESS, getProgress());
        bundle.putInt("max", getMax());
        bundle.putInt("finished_stroke_color", getFinishedStrokeColor());
        bundle.putFloat("arc_angle", getArcAngle());
        return bundle;
    }

    public void setMax(int i2) {
        if (i2 > 0) {
            this.k = i2;
            invalidate();
        }
    }

    public void setProgress(float f2) {
        this.j = Float.valueOf(new DecimalFormat("#.##").format(f2)).floatValue();
        if (this.j > getMax()) {
            this.j %= getMax();
        }
        invalidate();
    }

    public void setStrokeWidth(float f2) {
        this.f4032e = f2;
        invalidate();
    }

    public void setTextColor(int i2) {
        this.f4036i = i2;
        invalidate();
    }

    public ArcProgress(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ArcProgress(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.f4031d = new RectF();
        this.j = 0.0f;
        this.o = Color.parseColor("#24ffffff");
        this.p = Color.rgb(66, (int) TbsListener.ErrorCode.NEEDDOWNLOAD_6, (int) TbsListener.ErrorCode.TPATCH_BACKUP_NOT_VALID);
        this.t = e0.b(18.0f);
        this.u = (int) e0.a(100.0f);
        this.t = e0.b(40.0f);
        this.q = e0.b(15.0f);
        this.r = e0.a(4.0f);
        e0.b(10.0f);
        this.s = e0.a(8.0f);
        TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R$styleable.ArcProgress, i2, 0);
        a(obtainStyledAttributes);
        obtainStyledAttributes.recycle();
        a();
    }

    public void a() {
        this.f4030c = new TextPaint();
        this.f4030c.setTextSize(this.f4035h);
        this.f4030c.setAntiAlias(true);
        this.f4030c.setStrokeWidth(this.f4032e);
        this.f4030c.setStyle(Paint.Style.STROKE);
        this.f4030c.setStrokeCap(Paint.Cap.ROUND);
        this.f4030c.setColor(this.l);
        this.f4029b = new Paint();
        this.f4029b.setShader(new LinearGradient(0.0f, getHeight() / 2, getWidth(), getHeight() / 2, Color.parseColor("#FF8013"), Color.parseColor("#FF4154"), Shader.TileMode.CLAMP));
        this.f4029b.setAntiAlias(true);
        this.f4029b.setStrokeWidth(this.f4032e);
        this.f4029b.setStyle(Paint.Style.STROKE);
        this.f4029b.setStrokeCap(Paint.Cap.ROUND);
    }
}
