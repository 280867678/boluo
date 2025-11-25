package com.comod.baselib.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.os.Handler;
import android.os.Message;
import android.support.annotation.Nullable;
import android.util.AttributeSet;
import android.view.View;
import com.comod.baselib.R$styleable;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
public class LoadingView extends View {

    /* renamed from: b  reason: collision with root package name */
    public int f970b;

    /* renamed from: c  reason: collision with root package name */
    public int f971c;

    /* renamed from: d  reason: collision with root package name */
    public int f972d;

    /* renamed from: e  reason: collision with root package name */
    public int f973e;

    /* renamed from: f  reason: collision with root package name */
    public int f974f;

    /* renamed from: g  reason: collision with root package name */
    public int f975g;

    /* renamed from: h  reason: collision with root package name */
    public Paint f976h;

    /* renamed from: i  reason: collision with root package name */
    public String f977i;
    public Handler j;
    public int k;

    /* loaded from: classes.dex */
    public class a extends Handler {
        public a() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            LoadingView.this.invalidate();
            sendEmptyMessageDelayed(1, LoadingView.this.k);
        }
    }

    public LoadingView(Context context) {
        this(context, null);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int i2 = this.f974f;
        if (i2 < this.f970b) {
            this.f974f = i2 + 10;
        } else {
            this.f974f = this.f975g;
        }
        int i3 = 255 - ((this.f974f * 255) / this.f970b);
        if (i3 > 255) {
            i3 = 255;
        }
        if (i3 < 30) {
            i3 = 30;
        }
        String hexString = Integer.toHexString(i3);
        StringBuilder sb = new StringBuilder();
        sb.append("#");
        sb.append(hexString);
        String str = this.f977i;
        sb.append(str.substring(1, str.length()));
        this.f976h.setColor(Color.parseColor(sb.toString()));
        int i4 = this.f970b;
        int i5 = this.f974f;
        int i6 = this.f973e;
        canvas.drawLine((i4 / 2) - (i5 / 2), i6 / 2, (i4 / 2) + (i5 / 2), i6 / 2, this.f976h);
    }

    @Override // android.view.View
    public void onMeasure(int i2, int i3) {
        super.onMeasure(i2, i3);
        setMeasuredDimension(a(i2, true), a(i3, false));
    }

    @Override // android.view.View
    public void onSizeChanged(int i2, int i3, int i4, int i5) {
        super.onSizeChanged(i2, i3, i4, i5);
        this.f970b = i2;
        this.f971c = i3;
        if (this.f970b >= this.f974f) {
            this.f976h.setStrokeWidth(this.f971c);
            return;
        }
        throw new IllegalArgumentException("the progressWidth must less than mWidth");
    }

    public void setTimePeriod(int i2) {
        if (this.k > 0) {
            this.k = i2;
        }
    }

    public LoadingView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public final int a(int i2, boolean z) {
        int mode = MeasureSpec.getMode(i2);
        int size = MeasureSpec.getSize(i2);
        if (mode != Integer.MIN_VALUE) {
            return mode != 0 ? mode != 1073741824 ? z ? this.f972d : this.f973e : size : z ? this.f972d : this.f973e;
        }
        return Math.min(z ? this.f972d : this.f973e, size);
    }

    public LoadingView(Context context, @Nullable AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.k = 2;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.LoadingView);
        String string = obtainStyledAttributes.getString(R$styleable.LoadingView_progressColor);
        this.f972d = (int) obtainStyledAttributes.getDimension(R$styleable.LoadingView_minWidth, 600.0f);
        this.f973e = (int) obtainStyledAttributes.getDimension(R$styleable.LoadingView_minHeight, 5.0f);
        this.f975g = (int) obtainStyledAttributes.getDimension(R$styleable.LoadingView_minProgressWidth, 100.0f);
        this.f974f = this.f975g;
        Pattern compile = Pattern.compile("^#[A-Fa-f0-9]{6}");
        if (string == null) {
            this.f977i = "#808080";
        } else if (compile.matcher(string).matches()) {
            this.f977i = string;
        } else {
            throw new IllegalArgumentException("wrong color string type!");
        }
        obtainStyledAttributes.recycle();
        this.f976h = new Paint();
        this.f976h.setStyle(Paint.Style.FILL_AND_STROKE);
        this.f976h.setAntiAlias(true);
        this.j = new a();
        this.j.sendEmptyMessageDelayed(1, this.k);
    }
}
