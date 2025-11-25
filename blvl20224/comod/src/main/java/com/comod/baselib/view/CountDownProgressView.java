package com.comod.baselib.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.support.annotation.Nullable;
import android.util.AttributeSet;
import android.view.View;
import e.f.a.c.b;

/* loaded from: classes.dex */
public class CountDownProgressView extends View {

    /* renamed from: b  reason: collision with root package name */
    public RectF f960b;

    /* renamed from: c  reason: collision with root package name */
    public Paint f961c;

    /* renamed from: d  reason: collision with root package name */
    public int f962d;

    /* renamed from: e  reason: collision with root package name */
    public int f963e;

    /* renamed from: f  reason: collision with root package name */
    public float f964f;

    /* renamed from: g  reason: collision with root package name */
    public float f965g;

    /* loaded from: classes.dex */
    public class a implements Runnable {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ long f966b;

        /* renamed from: c  reason: collision with root package name */
        public final /* synthetic */ b f967c;

        /* renamed from: com.comod.baselib.view.CountDownProgressView$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public class RunnableC0013a implements Runnable {
            public RunnableC0013a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                a.this.f967c.onFinish();
            }
        }

        public a(long j, b bVar) {
            this.f966b = j;
            this.f967c = bVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            for (int i2 = (int) CountDownProgressView.this.f964f; i2 >= 0; i2--) {
                try {
                    Thread.sleep(((float) this.f966b) / CountDownProgressView.this.f964f);
                    if (i2 == 0 && this.f967c != null) {
                        CountDownProgressView.this.post(new RunnableC0013a());
                    }
                } catch (InterruptedException e2) {
                    e2.printStackTrace();
                }
                CountDownProgressView.this.f965g = i2;
                CountDownProgressView.this.postInvalidate();
            }
        }
    }

    public CountDownProgressView(Context context) {
        this(context, null);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        try {
            int width = getWidth();
            int height = getHeight();
            if (width != height) {
                width = Math.min(width, height);
                height = width;
            }
            this.f960b.left = this.f963e / 2;
            this.f960b.top = this.f963e / 2;
            this.f960b.right = width - (this.f963e / 2);
            this.f960b.bottom = height - (this.f963e / 2);
            canvas.drawColor(0);
            this.f961c.setColor(Color.parseColor("#80000000"));
            this.f961c.setStyle(Paint.Style.FILL);
            canvas.drawCircle(width / 2.0f, height / 2.0f, (width - this.f963e) / 2, this.f961c);
            this.f961c.setAntiAlias(true);
            this.f961c.setColor(this.f962d == 0 ? -1 : this.f962d);
            this.f961c.setStyle(Paint.Style.STROKE);
            this.f961c.setStrokeWidth(this.f963e);
            canvas.drawArc(this.f960b, -90.0f, (-(this.f965g / this.f964f)) * 360.0f, false, this.f961c);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public void setPaintColor(String str) {
        this.f962d = Color.parseColor(str);
    }

    public CountDownProgressView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public CountDownProgressView(Context context, @Nullable AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.f963e = 5;
        this.f964f = 100.0f;
        this.f965g = 0.0f;
        this.f960b = new RectF();
        this.f961c = new Paint();
    }

    public void a(long j, b bVar) {
        try {
            this.f964f = 100.0f;
            new Thread(new a(j, bVar)).start();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }
}
