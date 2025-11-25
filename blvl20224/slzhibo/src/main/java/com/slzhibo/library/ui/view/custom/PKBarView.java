package com.slzhibo.library.ui.view.custom;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.support.annotation.Nullable;
import android.util.AttributeSet;
import android.view.View;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.R$string;
import com.slzhibo.library.utils.ConstantUtils;
import e.b.a.b.d;

/* loaded from: classes2.dex */
public class PKBarView extends View {
    public float j;

    /* renamed from: b  reason: collision with root package name */
    public float f3934b = 0.5f;

    /* renamed from: c  reason: collision with root package name */
    public final Drawable f3935c = getResources().getDrawable(R$drawable.fq_pk_bar_red);

    /* renamed from: d  reason: collision with root package name */
    public final Drawable f3936d = getResources().getDrawable(R$drawable.fq_pk_bar_blue);

    /* renamed from: e  reason: collision with root package name */
    public Bitmap f3937e = BitmapFactory.decodeResource(getResources(), R$drawable.fq_ic_pk_progress_bar_cursor);

    /* renamed from: f  reason: collision with root package name */
    public Rect f3938f = new Rect();

    /* renamed from: g  reason: collision with root package name */
    public Paint f3939g = new Paint();

    /* renamed from: h  reason: collision with root package name */
    public int f3940h = d.a(8.0f);

    /* renamed from: i  reason: collision with root package name */
    public int f3941i = d.a(6.0f);
    public long l = 0;
    public long m = 0;
    public final Paint.FontMetrics k = this.f3939g.getFontMetrics();
    public StringBuilder n = new StringBuilder();

    public PKBarView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f3939g.setColor(-1);
        this.f3939g.setTextSize(d.a(14.0f));
        this.f3939g.setAntiAlias(true);
        Paint.FontMetrics fontMetrics = this.k;
        this.j = (fontMetrics.bottom - fontMetrics.top) / 2.0f;
    }

    public void a(long j, long j2) {
        this.l = j;
        this.m = j2;
        if (j == 0 && j2 == 0) {
            this.f3934b = 0.5f;
        } else if (j == 0) {
            this.f3934b = 0.0f;
        } else if (j2 == 0) {
            this.f3934b = 1.0f;
        } else {
            this.f3934b = (((float) j) * 1.0f) / ((float) (j + j2));
        }
        invalidate();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int paddingStart = getPaddingStart();
        int paddingTop = getPaddingTop();
        int width = (getWidth() - paddingStart) - getPaddingEnd();
        int i2 = (int) (width * this.f3934b);
        int i3 = this.f3940h;
        if (i2 < i3) {
            i2 = i3;
        } else if (i2 > width - i3) {
            i2 = width - i3;
        }
        int i4 = i2 + paddingStart;
        this.f3938f.set(i4 - (this.f3937e.getWidth() / 2), paddingTop, (this.f3937e.getWidth() / 2) + i4, this.f3937e.getHeight() + paddingTop);
        int height = paddingTop + (this.f3938f.height() / 4);
        int height2 = (this.f3937e.getHeight() / 2) + height;
        this.f3935c.setBounds(paddingStart, height, i4, height2);
        this.f3935c.draw(canvas);
        this.f3936d.setBounds(i4, height, getWidth() - getPaddingEnd(), height2);
        this.f3936d.draw(canvas);
        canvas.drawBitmap(this.f3937e, (Rect) null, this.f3938f, (Paint) null);
        float f2 = (((height + height2) / 2) + this.j) - this.k.bottom;
        StringBuilder sb = this.n;
        sb.delete(0, sb.length());
        StringBuilder sb2 = this.n;
        sb2.append(getContext().getString(R$string.fq_pk_our_side));
        sb2.append(ConstantUtils.PLACEHOLDER_STR_ONE);
        sb2.append(this.l);
        canvas.drawText(sb2.toString(), paddingStart + this.f3941i, f2, this.f3939g);
        StringBuilder sb3 = this.n;
        sb3.delete(0, sb3.length());
        StringBuilder sb4 = this.n;
        sb4.append(this.m);
        sb4.append(ConstantUtils.PLACEHOLDER_STR_ONE);
        sb4.append(getContext().getString(R$string.fq_pk_other_side));
        canvas.drawText(sb4.toString(), ((getWidth() - getPaddingEnd()) - this.f3939g.measureText(this.n.toString())) - this.f3941i, f2, this.f3939g);
    }
}
