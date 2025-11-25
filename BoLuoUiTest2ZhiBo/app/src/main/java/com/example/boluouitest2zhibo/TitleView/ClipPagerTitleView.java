package com.example.boluouitest2zhibo.TitleView;



import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.view.View;

import com.example.boluouitest2zhibo.ViewPager.IMeasurablePagerTitleView;


/* loaded from: classes.dex */
public class ClipPagerTitleView extends View implements IMeasurablePagerTitleView {

    /* renamed from: b */
    public String f1899b;

    /* renamed from: c */
    public int f1900c;

    /* renamed from: d */
    public int f1901d;

    /* renamed from: e */
    public boolean f1902e;

    /* renamed from: f */
    public float f1903f;

    /* renamed from: g */
    public Paint f1904g;

    /* renamed from: h */
    public Rect f1905h = new Rect();

    public ClipPagerTitleView(Context context) {
        super(context);
        m19972a(context);
    }

    @Override // p067e.p130f.p148b.p149a.p151e.p152c.p153a.IPagerTitleView
    /* renamed from: a */
    public void mo8979a(int i, int i2) {
    }

    /* renamed from: a */
    public final void m19972a(Context context) {
        int a = UIUtil.m8988a(context, 16.0d);
        this.f1904g = new Paint(1);
        this.f1904g.setTextSize(a);
        int a2 = UIUtil.m8988a(context, 10.0d);
        setPadding(a2, 0, a2, 0);
    }

    /* renamed from: b */
    public final int m19971b(int i) {
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        if (mode != Integer.MIN_VALUE) {
            return mode != 0 ? size : this.f1905h.width() + getPaddingLeft() + getPaddingRight();
        }
        return Math.min(this.f1905h.width() + getPaddingLeft() + getPaddingRight(), size);
    }

    @Override // p067e.p130f.p148b.p149a.p151e.p152c.p153a.IPagerTitleView
    /* renamed from: b */
    public void mo8977b(int i, int i2) {
    }

    public int getClipColor() {
        return this.f1901d;
    }

    @Override // p067e.p130f.p148b.p149a.p151e.p152c.p153a.IMeasurablePagerTitleView
    public int getContentBottom() {
        Paint.FontMetrics fontMetrics = this.f1904g.getFontMetrics();
        return (int) ((getHeight() / 2) + ((fontMetrics.bottom - fontMetrics.top) / 2.0f));
    }

    @Override // p067e.p130f.p148b.p149a.p151e.p152c.p153a.IMeasurablePagerTitleView
    public int getContentLeft() {
        return (getLeft() + (getWidth() / 2)) - (this.f1905h.width() / 2);
    }

    @Override // p067e.p130f.p148b.p149a.p151e.p152c.p153a.IMeasurablePagerTitleView
    public int getContentRight() {
        return getLeft() + (getWidth() / 2) + (this.f1905h.width() / 2);
    }

    @Override // p067e.p130f.p148b.p149a.p151e.p152c.p153a.IMeasurablePagerTitleView
    public int getContentTop() {
        Paint.FontMetrics fontMetrics = this.f1904g.getFontMetrics();
        return (int) ((getHeight() / 2) - ((fontMetrics.bottom - fontMetrics.top) / 2.0f));
    }

    public String getText() {
        return this.f1899b;
    }

    public int getTextColor() {
        return this.f1900c;
    }

    public float getTextSize() {
        return this.f1904g.getTextSize();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        Paint.FontMetrics fontMetrics = this.f1904g.getFontMetrics();
        int height = (int) (((getHeight() - fontMetrics.bottom) - fontMetrics.top) / 2.0f);
        this.f1904g.setColor(this.f1900c);
        float width = (getWidth() - this.f1905h.width()) / 2;
        float f = height;
        canvas.drawText(this.f1899b, width, f, this.f1904g);
        canvas.save();
        if (this.f1902e) {
            canvas.clipRect(0.0f, 0.0f, getWidth() * this.f1903f, getHeight());
        } else {
            canvas.clipRect(getWidth() * (1.0f - this.f1903f), 0.0f, getWidth(), getHeight());
        }
        this.f1904g.setColor(this.f1901d);
        canvas.drawText(this.f1899b, width, f, this.f1904g);
        canvas.restore();
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        m19974a();
        setMeasuredDimension(m19971b(i), m19973a(i2));
    }

    public void setClipColor(int i) {
        this.f1901d = i;
        invalidate();
    }

    public void setText(String str) {
        this.f1899b = str;
        requestLayout();
    }

    public void setTextColor(int i) {
        this.f1900c = i;
        invalidate();
    }

    public void setTextSize(float f) {
        this.f1904g.setTextSize(f);
        requestLayout();
    }

    /* renamed from: a */
    public final int m19973a(int i) {
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        if (mode != Integer.MIN_VALUE) {
            return mode != 0 ? size : this.f1905h.height() + getPaddingTop() + getPaddingBottom();
        }
        return Math.min(this.f1905h.height() + getPaddingTop() + getPaddingBottom(), size);
    }

    @Override // p067e.p130f.p148b.p149a.p151e.p152c.p153a.IPagerTitleView
    /* renamed from: b */
    public void mo8976b(int i, int i2, float f, boolean z) {
        this.f1902e = !z;
        this.f1903f = 1.0f - f;
        invalidate();
    }

    @Override // p067e.p130f.p148b.p149a.p151e.p152c.p153a.IPagerTitleView
    /* renamed from: a */
    public void mo8978a(int i, int i2, float f, boolean z) {
        this.f1902e = z;
        this.f1903f = f;
        invalidate();
    }

    /* renamed from: a */
    public final void m19974a() {
        Paint paint = this.f1904g;
        String str = this.f1899b;
        paint.getTextBounds(str, 0, str == null ? 0 : str.length(), this.f1905h);
    }
}

