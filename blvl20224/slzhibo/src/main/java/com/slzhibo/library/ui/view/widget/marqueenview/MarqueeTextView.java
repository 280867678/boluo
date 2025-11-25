package com.slzhibo.library.ui.view.widget.marqueenview;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.support.v7.widget.AppCompatTextView;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.view.animation.LinearInterpolator;
import android.widget.Scroller;
import com.slzhibo.library.R$styleable;

/* loaded from: classes2.dex */
public class MarqueeTextView extends AppCompatTextView {

    /* renamed from: b  reason: collision with root package name */
    public Scroller f5325b;

    /* renamed from: c  reason: collision with root package name */
    public int f5326c;

    /* renamed from: d  reason: collision with root package name */
    public int f5327d;

    /* renamed from: e  reason: collision with root package name */
    public boolean f5328e;

    /* renamed from: f  reason: collision with root package name */
    public int f5329f;

    /* renamed from: g  reason: collision with root package name */
    public int f5330g;

    /* renamed from: h  reason: collision with root package name */
    public int f5331h;

    /* renamed from: i  reason: collision with root package name */
    public int f5332i;
    public int j;

    /* loaded from: classes2.dex */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            MarqueeTextView.this.b();
        }
    }

    /* loaded from: classes2.dex */
    public class b implements Runnable {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ String f5334b;

        public b(String str) {
            this.f5334b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            MarqueeTextView.this.setText(this.f5334b);
            MarqueeTextView.this.c();
        }
    }

    public MarqueeTextView(Context context) {
        this(context, null);
    }

    public final void a(Context context, AttributeSet attributeSet, int i2) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.MarqueeTextView);
        this.f5326c = obtainStyledAttributes.getInt(R$styleable.MarqueeTextView_scroll_interval, 3000);
        this.f5329f = obtainStyledAttributes.getInt(R$styleable.MarqueeTextView_scroll_mode, 100);
        this.f5330g = obtainStyledAttributes.getInt(R$styleable.MarqueeTextView_scroll_first_delay, 1000);
        obtainStyledAttributes.recycle();
        setSingleLine();
        setEllipsize(null);
    }

    public void b() {
        if (this.f5328e) {
            setHorizontallyScrolling(true);
            if (this.f5325b == null) {
                this.f5325b = new Scroller(getContext(), new LinearInterpolator());
                setScroller(this.f5325b);
            }
            int a2 = a();
            int i2 = this.j;
            if (i2 == 1) {
                this.f5331h = a2 - this.f5327d;
                this.j = 2;
            } else if (i2 == 2) {
                this.f5331h = getWidth();
                this.f5327d = getWidth() * (-1);
                this.j = 1;
            }
            double d2 = this.f5326c * this.f5331h;
            Double.isNaN(d2);
            double d3 = a2;
            Double.isNaN(d3);
            this.f5332i = Double.valueOf((d2 * 1.0d) / d3).intValue();
            this.f5325b.startScroll(this.f5327d, 0, this.f5331h, 0, this.f5332i);
            invalidate();
            this.f5328e = false;
        }
    }

    public void c() {
        this.f5328e = true;
        int a2 = a();
        if (a2 < (getWidth() - getPaddingLeft()) - getPaddingRight()) {
            Scroller scroller = this.f5325b;
            if (scroller != null) {
                scroller.startScroll(0, 0, (int) ((a2 / 2.0f) - (((getWidth() - getPaddingLeft()) - getPaddingRight()) / 2.0f)), 0, 0);
            } else {
                setGravity(17);
            }
        } else {
            setGravity(8388627);
            this.f5327d = 0;
            this.j = 1;
            b();
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void computeScroll() {
        super.computeScroll();
        Scroller scroller = this.f5325b;
        if (scroller == null || !scroller.isFinished() || this.f5328e) {
            return;
        }
        if (this.f5329f == 101) {
            d();
            return;
        }
        this.f5328e = true;
        if (this.j == 1) {
            this.f5327d = 0;
            postDelayed(new a(), 2000L);
            return;
        }
        b();
    }

    public void d() {
        Scroller scroller = this.f5325b;
        if (scroller != null) {
            this.f5328e = true;
            scroller.startScroll(0, 0, 0, 0, 0);
        }
    }

    public int getRndDuration() {
        return this.f5326c;
    }

    public int getScrollFirstDelay() {
        return this.f5330g;
    }

    public int getScrollMode() {
        return this.f5329f;
    }

    public void setRndDuration(int i2) {
        this.f5326c = i2;
    }

    public void setScrollFirstDelay(int i2) {
        this.f5330g = i2;
    }

    public void setScrollMode(int i2) {
        this.f5329f = i2;
    }

    public MarqueeTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public MarqueeTextView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.f5327d = 0;
        this.f5328e = true;
        this.j = 0;
        a(context, attributeSet, i2);
    }

    public final int a() {
        TextPaint paint = getPaint();
        Rect rect = new Rect();
        String charSequence = getText().toString();
        paint.getTextBounds(charSequence, 0, charSequence.length(), rect);
        return rect.width();
    }

    public void a(String str) {
        post(new b(str));
    }
}
