package com.slzhibo.library.ui.view.sticker.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.slzhibo.library.R$drawable;
import e.t.a.h.f.i.b.h.a;
import e.t.a.h.f.i.b.h.b;
import e.t.a.h.f.i.b.h.c;
import e.t.a.h.f.i.b.h.d;
import e.t.a.h.f.i.b.h.e;

/* loaded from: classes2.dex */
public abstract class IMGStickerView extends ViewGroup implements a, View.OnClickListener {

    /* renamed from: b  reason: collision with root package name */
    public View f4887b;

    /* renamed from: c  reason: collision with root package name */
    public float f4888c;

    /* renamed from: d  reason: collision with root package name */
    public int f4889d;

    /* renamed from: e  reason: collision with root package name */
    public d f4890e;

    /* renamed from: f  reason: collision with root package name */
    public c<IMGStickerView> f4891f;

    /* renamed from: g  reason: collision with root package name */
    public ImageView f4892g;

    /* renamed from: h  reason: collision with root package name */
    public ImageView f4893h;

    /* renamed from: i  reason: collision with root package name */
    public Paint f4894i;
    public Matrix j;
    public RectF k;
    public Rect l;

    public IMGStickerView(Context context) {
        this(context, null, 0);
    }

    private LayoutParams getAnchorLayoutParams() {
        return new LayoutParams(38, 38);
    }

    private LayoutParams getContentLayoutParams() {
        return new LayoutParams(-2, -2);
    }

    public abstract View a(Context context);

    public void a() {
    }

    @Override // e.t.a.h.f.i.b.d
    public void a(float f2) {
        setScale(getScale() * f2);
    }

    public void b(Context context) {
        setBackgroundColor(0);
        this.f4887b = a(context);
        addView(this.f4887b, getContentLayoutParams());
        this.f4892g = new ImageView(context);
        this.f4892g.setScaleType(ImageView.ScaleType.FIT_XY);
        this.f4892g.setImageResource(R$drawable.fq_icons_fork_4);
        addView(this.f4892g, getAnchorLayoutParams());
        this.f4892g.setOnClickListener(this);
        this.f4893h = new ImageView(context);
        this.f4893h.setScaleType(ImageView.ScaleType.FIT_XY);
        this.f4893h.setImageResource(R$drawable.fq_icon_scaling);
        addView(this.f4893h, getAnchorLayoutParams());
        new b(this, this.f4893h);
        this.f4891f = new c<>(this);
        this.f4890e = new d(this);
    }

    @Override // e.t.a.h.f.i.b.h.e
    public boolean dismiss() {
        return this.f4891f.dismiss();
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        if (isShowing()) {
            canvas.drawRect(19.0f, 19.0f, getWidth() - 19, getHeight() - 19, this.f4894i);
        }
        super.draw(canvas);
    }

    @Override // android.view.ViewGroup
    public boolean drawChild(Canvas canvas, View view, long j) {
        return isShowing() && super.drawChild(canvas, view, j);
    }

    @Override // e.t.a.h.f.i.b.h.e
    public RectF getFrame() {
        return this.f4891f.getFrame();
    }

    @Override // e.t.a.h.f.i.b.d
    public float getScale() {
        return this.f4888c;
    }

    @Override // e.t.a.h.f.i.b.h.e
    public boolean isShowing() {
        return this.f4891f.isShowing();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view == this.f4892g) {
            b();
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (isShowing() || motionEvent.getAction() != 0) {
            return isShowing() && super.onInterceptTouchEvent(motionEvent);
        }
        this.f4889d = 0;
        show();
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        this.k.set(i2, i3, i4, i5);
        if (getChildCount() != 0) {
            ImageView imageView = this.f4892g;
            imageView.layout(0, 0, imageView.getMeasuredWidth(), this.f4892g.getMeasuredHeight());
            ImageView imageView2 = this.f4893h;
            int i6 = i4 - i2;
            int i7 = i5 - i3;
            imageView2.layout(i6 - imageView2.getMeasuredWidth(), i7 - this.f4893h.getMeasuredHeight(), i6, i7);
            int i8 = i6 >> 1;
            int i9 = i7 >> 1;
            int measuredWidth = this.f4887b.getMeasuredWidth() >> 1;
            int measuredHeight = this.f4887b.getMeasuredHeight() >> 1;
            this.f4887b.layout(i8 - measuredWidth, i9 - measuredHeight, i8 + measuredWidth, i9 + measuredHeight);
        }
    }

    @Override // android.view.View
    public void onMeasure(int i2, int i3) {
        int childCount = getChildCount();
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        for (int i7 = 0; i7 < childCount; i7++) {
            View childAt = getChildAt(i7);
            if (childAt.getVisibility() != 8) {
                childAt.measure(i2, i3);
                i5 = Math.round(Math.max(i5, childAt.getMeasuredWidth() * childAt.getScaleX()));
                i4 = Math.round(Math.max(i4, childAt.getMeasuredHeight() * childAt.getScaleY()));
                i6 = ViewGroup.combineMeasuredStates(i6, childAt.getMeasuredState());
            }
        }
        setMeasuredDimension(ViewGroup.resolveSizeAndState(Math.max(i5, getSuggestedMinimumWidth()), i2, i6), ViewGroup.resolveSizeAndState(Math.max(i4, getSuggestedMinimumHeight()), i3, i6 << 16));
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean a2 = this.f4890e.a(this, motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f4889d++;
        } else if (actionMasked == 1 && this.f4889d > 1 && motionEvent.getEventTime() - motionEvent.getDownTime() < ViewConfiguration.getTapTimeout()) {
            a();
            return true;
        }
        return a2 || super.onTouchEvent(motionEvent);
    }

    public void setScale(float f2) {
        if (f2 <= 1.2f && f2 >= 0.9f) {
            this.f4888c = f2;
            float left = (getLeft() + getRight()) >> 1;
            float top = (getTop() + getBottom()) >> 1;
            this.k.set(left, top, left, top);
            this.k.inset(-(this.f4887b.getMeasuredWidth() >> 1), -(this.f4887b.getMeasuredHeight() >> 1));
            Matrix matrix = this.j;
            float f3 = this.f4888c;
            matrix.setScale(f3, f3, this.k.centerX(), this.k.centerY());
            this.j.mapRect(this.k);
            this.k.round(this.l);
            this.f4887b.setScaleX(this.f4888c);
            this.f4887b.setScaleY(this.f4888c);
            Rect rect = this.l;
            layout(rect.left, rect.top, rect.right, rect.bottom);
        }
    }

    @Override // e.t.a.h.f.i.b.h.e
    public boolean show() {
        return this.f4891f.show();
    }

    public IMGStickerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // e.t.a.h.f.i.b.h.e
    public void a(Canvas canvas) {
        canvas.translate(this.f4887b.getX(), this.f4887b.getY());
        this.f4887b.draw(canvas);
    }

    public IMGStickerView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.f4888c = 1.0f;
        this.f4889d = 0;
        this.j = new Matrix();
        this.k = new RectF();
        this.l = new Rect();
        this.f4894i = new Paint(1);
        this.f4894i.setColor(-1);
        this.f4894i.setStyle(Paint.Style.STROKE);
        this.f4894i.setStrokeWidth(1.0f);
        b(context);
    }

    @Override // e.t.a.h.f.i.b.h.e
    public void a(e.a aVar) {
        this.f4891f.a(aVar);
    }

    public void b() {
        this.f4891f.a();
    }
}
