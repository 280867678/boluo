package com.slzhibo.library.ui.view.gift;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.support.v7.widget.AppCompatTextView;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.widget.TextView;
import com.slzhibo.library.R$styleable;

/* loaded from: classes2.dex */
public class StrokeTextView extends AppCompatTextView {

    /* renamed from: b  reason: collision with root package name */
    public TextView f4720b;

    /* renamed from: c  reason: collision with root package name */
    public int f4721c;

    /* renamed from: d  reason: collision with root package name */
    public int f4722d;

    public StrokeTextView(Context context) {
        super(context);
        this.f4720b = null;
        this.f4721c = -1;
        this.f4722d = 0;
        this.f4720b = new TextView(context);
        a();
    }

    public final void a() {
        TextPaint paint = this.f4720b.getPaint();
        paint.setStrokeWidth(this.f4722d);
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        paint.setAntiAlias(true);
        this.f4720b.setTextColor(this.f4721c);
        this.f4720b.setGravity(getGravity());
    }

    @Override // android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        this.f4720b.draw(canvas);
        super.onDraw(canvas);
    }

    @Override // android.support.v7.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        super.onLayout(z, i2, i3, i4, i5);
        this.f4720b.layout(i2, i3, i4, i5);
    }

    @Override // android.support.v7.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public void onMeasure(int i2, int i3) {
        CharSequence text = this.f4720b.getText();
        if (text == null || !text.equals(getText())) {
            this.f4720b.setText(getText());
            postInvalidate();
        }
        super.onMeasure(i2, i3);
        this.f4720b.measure(i2, i3);
    }

    @Override // android.view.View
    public void setLayoutParams(ViewGroup.LayoutParams layoutParams) {
        super.setLayoutParams(layoutParams);
        this.f4720b.setLayoutParams(layoutParams);
    }

    public StrokeTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public StrokeTextView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.f4720b = null;
        this.f4721c = -1;
        this.f4722d = 0;
        this.f4720b = new TextView(context, attributeSet, i2);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.StrokeTextView, i2, 0);
        this.f4722d = obtainStyledAttributes.getDimensionPixelSize(R$styleable.StrokeTextView_strokeWidth, 0);
        this.f4721c = obtainStyledAttributes.getColor(R$styleable.StrokeTextView_strokeColor, -1);
        obtainStyledAttributes.recycle();
        a();
    }
}
