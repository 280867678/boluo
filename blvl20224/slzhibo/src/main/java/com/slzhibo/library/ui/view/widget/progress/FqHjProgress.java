package com.slzhibo.library.ui.view.widget.progress;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.os.Bundle;
import android.os.Parcelable;
import android.support.v4.app.NotificationCompat;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import com.slzhibo.library.R$styleable;
import com.tencent.smtt.sdk.TbsListener;
import e.b.a.b.d;

/* loaded from: classes2.dex */
public class FqHjProgress extends View {
    public float A;
    public int B;
    public String C;
    public String D;
    public String E;
    public float F;
    public String G;
    public float H;
    public final float I;
    public final int J;
    public final int K;
    public final int L;
    public final int M;
    public final float N;
    public final float O;
    public final int P;

    /* renamed from: b  reason: collision with root package name */
    public Paint f5552b;

    /* renamed from: c  reason: collision with root package name */
    public Paint f5553c;

    /* renamed from: d  reason: collision with root package name */
    public Paint f5554d;

    /* renamed from: e  reason: collision with root package name */
    public Paint f5555e;

    /* renamed from: f  reason: collision with root package name */
    public Paint f5556f;

    /* renamed from: g  reason: collision with root package name */
    public RectF f5557g;

    /* renamed from: h  reason: collision with root package name */
    public RectF f5558h;

    /* renamed from: i  reason: collision with root package name */
    public int f5559i;
    public int j;
    public int k;
    public int l;
    public int m;
    public int n;
    public boolean o;
    public float p;
    public int q;
    public int r;
    public float s;
    public int t;
    public int u;
    public int v;
    public int w;
    public int x;
    public int y;
    public float z;

    public FqHjProgress(Context context) {
        this(context, null);
    }

    private float getProgressAngle() {
        return (getProgress() / this.t) * 360.0f;
    }

    public void a() {
        if (this.o) {
            this.f5555e = new TextPaint();
            this.f5555e.setColor(this.q);
            this.f5555e.setTextSize(this.p);
            this.f5555e.setAntiAlias(true);
            this.f5556f = new TextPaint();
            this.f5556f.setColor(this.r);
            this.f5556f.setTextSize(this.F);
            this.f5556f.setAntiAlias(true);
        }
        this.f5552b = new Paint();
        this.f5552b.setColor(this.u);
        this.f5552b.setStyle(Paint.Style.STROKE);
        this.f5552b.setAntiAlias(true);
        this.f5552b.setStrokeWidth(this.z);
        this.f5553c = new Paint();
        this.f5553c.setColor(this.x);
        this.f5553c.setStyle(Paint.Style.STROKE);
        this.f5553c.setAntiAlias(true);
        this.f5553c.setStrokeWidth(this.A);
        this.f5554d = new Paint();
        this.f5554d.setColor(this.B);
        this.f5554d.setAntiAlias(true);
    }

    public int getFinishedStrokeColor() {
        return this.u;
    }

    public float getFinishedStrokeWidth() {
        return this.z;
    }

    public int getInnerBackgroundColor() {
        return this.B;
    }

    public String getInnerBottomText() {
        return this.G;
    }

    public int getInnerBottomTextColor() {
        return this.r;
    }

    public float getInnerBottomTextSize() {
        return this.F;
    }

    public int getMax() {
        return this.t;
    }

    public int getNormalResourceId() {
        return this.j;
    }

    public String getPrefixText() {
        return this.C;
    }

    public float getProgress() {
        return this.s;
    }

    public int getStartingDegree() {
        return this.y;
    }

    public String getSuffixText() {
        return this.D;
    }

    public String getText() {
        return this.E;
    }

    public int getTextColor() {
        return this.q;
    }

    public float getTextSize() {
        return this.p;
    }

    public int getUnfinishedStrokeColor() {
        return this.x;
    }

    public float getUnfinishedStrokeWidth() {
        return this.A;
    }

    @Override // android.view.View
    public void invalidate() {
        a();
        super.invalidate();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        Bitmap decodeResource;
        super.onDraw(canvas);
        float max = Math.max(this.z, this.A);
        this.f5557g.set(max, max, getWidth() - max, getHeight() - max);
        this.f5558h.set(max, max, getWidth() - max, getHeight() - max);
        if (this.f5559i != 0) {
            canvas.drawBitmap(BitmapFactory.decodeResource(getResources(), this.f5559i), (getWidth() - decodeResource.getWidth()) / 2.0f, (getHeight() - decodeResource.getHeight()) / 2.0f, (Paint) null);
        }
        canvas.drawCircle(getWidth() / 2.0f, getHeight() / 2.0f, ((getWidth() - Math.min(this.z, this.A)) + Math.abs(this.z - this.A)) / 2.0f, this.f5554d);
        canvas.drawArc(this.f5557g, getStartingDegree(), getProgressAngle(), false, this.f5552b);
        canvas.drawArc(this.f5558h, getProgressAngle() + getStartingDegree(), 360.0f - getProgressAngle(), false, this.f5553c);
        if (this.o) {
            String str = this.E;
            if (str == null) {
                str = this.C + this.s + this.D;
            }
            if (!TextUtils.isEmpty(str)) {
                canvas.drawText(str, (getWidth() - this.f5555e.measureText(str)) / 2.0f, (getWidth() - (this.f5555e.descent() + this.f5555e.ascent())) / 2.0f, this.f5555e);
            }
            if (!TextUtils.isEmpty(getInnerBottomText())) {
                this.f5556f.setTextSize(this.F);
                canvas.drawText(getInnerBottomText(), (getWidth() - this.f5556f.measureText(getInnerBottomText())) / 2.0f, (getHeight() - this.H) - ((this.f5555e.descent() + this.f5555e.ascent()) / 2.0f), this.f5556f);
            }
        }
    }

    @Override // android.view.View
    public void onMeasure(int i2, int i3) {
        setMeasuredDimension(a(i2), a(i3));
        this.H = getHeight() - ((getHeight() * 3) / 4);
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof Bundle) {
            Bundle bundle = (Bundle) parcelable;
            this.q = bundle.getInt("text_color");
            this.p = bundle.getFloat("text_size");
            this.F = bundle.getFloat("inner_bottom_text_size");
            this.G = bundle.getString("inner_bottom_text");
            this.r = bundle.getInt("inner_bottom_text_color");
            this.u = bundle.getInt("finished_stroke_color");
            this.x = bundle.getInt("unfinished_stroke_color");
            this.z = bundle.getFloat("finished_stroke_width");
            this.A = bundle.getFloat("unfinished_stroke_width");
            this.B = bundle.getInt("inner_background_color");
            this.j = bundle.getInt("inner_drawable");
            a();
            setMax(bundle.getInt("max"));
            setStartingDegree(bundle.getInt("starting_degree"));
            setProgress(bundle.getFloat(NotificationCompat.CATEGORY_PROGRESS));
            this.C = bundle.getString("prefix");
            this.D = bundle.getString("suffix");
            this.E = bundle.getString("text");
            super.onRestoreInstanceState(bundle.getParcelable("saved_instance"));
            return;
        }
        super.onRestoreInstanceState(parcelable);
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        Bundle bundle = new Bundle();
        bundle.putParcelable("saved_instance", super.onSaveInstanceState());
        bundle.putInt("text_color", getTextColor());
        bundle.putFloat("text_size", getTextSize());
        bundle.putFloat("inner_bottom_text_size", getInnerBottomTextSize());
        bundle.putFloat("inner_bottom_text_color", getInnerBottomTextColor());
        bundle.putString("inner_bottom_text", getInnerBottomText());
        bundle.putInt("inner_bottom_text_color", getInnerBottomTextColor());
        bundle.putInt("finished_stroke_color", getFinishedStrokeColor());
        bundle.putInt("unfinished_stroke_color", getUnfinishedStrokeColor());
        bundle.putInt("max", getMax());
        bundle.putInt("starting_degree", getStartingDegree());
        bundle.putFloat(NotificationCompat.CATEGORY_PROGRESS, getProgress());
        bundle.putString("suffix", getSuffixText());
        bundle.putString("prefix", getPrefixText());
        bundle.putString("text", getText());
        bundle.putFloat("finished_stroke_width", getFinishedStrokeWidth());
        bundle.putFloat("unfinished_stroke_width", getUnfinishedStrokeWidth());
        bundle.putInt("inner_background_color", getInnerBackgroundColor());
        bundle.putInt("inner_drawable", getNormalResourceId());
        return bundle;
    }

    public void setDonut_progress(String str) {
        if (!TextUtils.isEmpty(str)) {
            setProgress(Integer.parseInt(str));
        }
    }

    public void setFail() {
        this.f5559i = this.m;
        this.u = this.w;
        invalidate();
    }

    public void setFinishResourceId(int i2) {
        this.k = i2;
    }

    public void setFinishedStrokeWidth(float f2) {
        this.z = f2;
        invalidate();
    }

    public void setInnerBackgroundColor(int i2) {
        this.B = i2;
        invalidate();
    }

    public void setInnerBottomText(String str) {
        this.G = str;
        invalidate();
    }

    public void setInnerBottomTextColor(int i2) {
        this.r = i2;
        invalidate();
    }

    public void setInnerBottomTextSize(float f2) {
        this.F = f2;
        invalidate();
    }

    public void setMax(int i2) {
        if (i2 > 0) {
            this.t = i2;
            invalidate();
        }
    }

    public void setNormalResourceId(int i2) {
        this.j = i2;
    }

    public void setPause() {
        this.f5559i = this.l;
        this.u = this.v;
        invalidate();
    }

    public void setPrefixText(String str) {
        this.C = str;
        invalidate();
    }

    public void setProgress(float f2) {
        this.s = f2;
        if (this.s > getMax()) {
            this.s %= getMax();
        }
        setResume();
        invalidate();
    }

    public void setResume() {
        this.f5559i = this.j;
        this.u = this.v;
    }

    public void setShowText(boolean z) {
        this.o = z;
    }

    public void setStartingDegree(int i2) {
        this.y = i2;
        invalidate();
    }

    public void setSuc() {
        this.s = 100.0f;
        this.f5559i = this.k;
        this.u = this.v;
        invalidate();
    }

    public void setSuffixText(String str) {
        this.D = str;
        invalidate();
    }

    public void setText(String str) {
        this.E = str;
        invalidate();
    }

    public void setTextColor(int i2) {
        this.q = i2;
        invalidate();
    }

    public void setTextSize(float f2) {
        this.p = f2;
        invalidate();
    }

    public void setTranscodeFail() {
        this.f5559i = this.n;
        this.u = this.w;
        invalidate();
    }

    public void setUnfinishedStrokeColor(int i2) {
        this.x = i2;
        invalidate();
    }

    public void setUnfinishedStrokeWidth(float f2) {
        this.A = f2;
        invalidate();
    }

    public FqHjProgress(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public FqHjProgress(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.f5557g = new RectF();
        this.f5558h = new RectF();
        this.j = 0;
        this.k = 0;
        this.l = 0;
        this.m = 0;
        this.n = 0;
        this.s = 0.0f;
        this.C = "";
        this.D = "%";
        this.E = null;
        this.J = Color.rgb(66, (int) TbsListener.ErrorCode.NEEDDOWNLOAD_6, (int) TbsListener.ErrorCode.TPATCH_BACKUP_NOT_VALID);
        this.K = Color.rgb((int) TbsListener.ErrorCode.APK_INVALID, (int) TbsListener.ErrorCode.APK_INVALID, (int) TbsListener.ErrorCode.APK_INVALID);
        this.L = Color.rgb(66, (int) TbsListener.ErrorCode.NEEDDOWNLOAD_6, (int) TbsListener.ErrorCode.TPATCH_BACKUP_NOT_VALID);
        this.M = Color.rgb(66, (int) TbsListener.ErrorCode.NEEDDOWNLOAD_6, (int) TbsListener.ErrorCode.TPATCH_BACKUP_NOT_VALID);
        this.N = d.c(18.0f);
        this.P = d.a(100.0f);
        this.I = d.a(10.0f);
        this.O = d.c(18.0f);
        TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R$styleable.FqHjProgress, i2, 0);
        a(obtainStyledAttributes);
        obtainStyledAttributes.recycle();
        a();
    }

    public void a(TypedArray typedArray) {
        this.v = typedArray.getColor(R$styleable.FqHjProgress_fq_hj_finished_normal_color, this.J);
        this.w = typedArray.getColor(R$styleable.FqHjProgress_fq_hj_finished_fail_color, this.J);
        this.u = this.v;
        this.x = typedArray.getColor(R$styleable.FqHjProgress_fq_hj_unfinished_color, this.K);
        this.o = typedArray.getBoolean(R$styleable.FqHjProgress_fq_hj_show_text, true);
        this.j = typedArray.getResourceId(R$styleable.FqHjProgress_fq_hj_normal_drawable, 0);
        this.k = typedArray.getResourceId(R$styleable.FqHjProgress_fq_hj_finish_drawable, 0);
        this.l = typedArray.getResourceId(R$styleable.FqHjProgress_fq_hj_pause_drawable, 0);
        this.m = typedArray.getResourceId(R$styleable.FqHjProgress_fq_hj_fail_drawable, 0);
        this.n = typedArray.getResourceId(R$styleable.FqHjProgress_fq_hj_transcode_fail_drawable, 0);
        this.f5559i = this.j;
        setMax(typedArray.getInt(R$styleable.FqHjProgress_fq_hj_max, 100));
        setProgress(typedArray.getFloat(R$styleable.FqHjProgress_fq_hj_progress, 0.0f));
        this.z = typedArray.getDimension(R$styleable.FqHjProgress_fq_hj_finished_stroke_width, this.I);
        this.A = typedArray.getDimension(R$styleable.FqHjProgress_fq_hj_unfinished_stroke_width, this.I);
        if (this.o) {
            if (typedArray.getString(R$styleable.FqHjProgress_fq_hj_prefix_text) != null) {
                this.C = typedArray.getString(R$styleable.FqHjProgress_fq_hj_prefix_text);
            }
            if (typedArray.getString(R$styleable.FqHjProgress_fq_hj_suffix_text) != null) {
                this.D = typedArray.getString(R$styleable.FqHjProgress_fq_hj_suffix_text);
            }
            if (typedArray.getString(R$styleable.FqHjProgress_fq_hj_text) != null) {
                this.E = typedArray.getString(R$styleable.FqHjProgress_fq_hj_text);
            }
            this.q = typedArray.getColor(R$styleable.FqHjProgress_fq_hj_text_color, this.L);
            this.p = typedArray.getDimension(R$styleable.FqHjProgress_fq_hj_text_size, this.N);
            this.F = typedArray.getDimension(R$styleable.FqHjProgress_fq_hj_inner_bottom_text_size, this.O);
            this.r = typedArray.getColor(R$styleable.FqHjProgress_fq_hj_inner_bottom_text_color, this.M);
            this.G = typedArray.getString(R$styleable.FqHjProgress_fq_hj_inner_bottom_text);
        }
        this.F = typedArray.getDimension(R$styleable.FqHjProgress_fq_hj_inner_bottom_text_size, this.O);
        this.r = typedArray.getColor(R$styleable.FqHjProgress_fq_hj_inner_bottom_text_color, this.M);
        this.G = typedArray.getString(R$styleable.FqHjProgress_fq_hj_inner_bottom_text);
        this.y = typedArray.getInt(R$styleable.FqHjProgress_fq_hj_circle_starting_degree, 90);
        this.B = typedArray.getColor(R$styleable.FqHjProgress_fq_hj_background_color, 0);
    }

    public final int a(int i2) {
        int mode = MeasureSpec.getMode(i2);
        int size = MeasureSpec.getSize(i2);
        if (mode == 1073741824) {
            return size;
        }
        int i3 = this.P;
        return mode == Integer.MIN_VALUE ? Math.min(i3, size) : i3;
    }
}
