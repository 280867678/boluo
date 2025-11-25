package com.slzhibo.library.ui.view.gift;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
//import android.support.v7.widget.AppCompatTextView;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.appcompat.widget.AppCompatTextView;

import com.slzhibo.library.R;

public class StrokeTextView extends AppCompatTextView {
    private int mBorderColor;
    private int mBorderWidth;
    private TextView outlineTextView;

    public StrokeTextView(Context context) {
        super(context);
        this.outlineTextView = null;
        this.mBorderColor = -1;
        this.mBorderWidth = 0;
        this.outlineTextView = new TextView(context);
        init();
    }

    public StrokeTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public StrokeTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.outlineTextView = null;
        this.mBorderColor = -1;
        this.mBorderWidth = 0;
        this.outlineTextView = new TextView(context, attributeSet, i);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.StrokeTextView, i, 0);
        this.mBorderWidth = obtainStyledAttributes.getDimensionPixelSize(R.styleable.StrokeTextView_strokeWidth, 0);
        this.mBorderColor = obtainStyledAttributes.getColor(R.styleable.StrokeTextView_strokeColor, -1);
        obtainStyledAttributes.recycle();
        init();
    }

    private void init() {
        TextPaint paint = this.outlineTextView.getPaint();
        paint.setStrokeWidth((float) this.mBorderWidth);
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        paint.setAntiAlias(true);
        this.outlineTextView.setTextColor(this.mBorderColor);
        this.outlineTextView.setGravity(getGravity());
    }

    public void setLayoutParams(ViewGroup.LayoutParams layoutParams) {
        super.setLayoutParams(layoutParams);
        this.outlineTextView.setLayoutParams(layoutParams);
    }

    /* access modifiers changed from: protected */
    @Override // android.support.v7.widget.AppCompatTextView
    public void onMeasure(int i, int i2) {
        CharSequence text = this.outlineTextView.getText();
        if (text == null || !text.equals(getText())) {
            this.outlineTextView.setText(getText());
            postInvalidate();
        }
        super.onMeasure(i, i2);
        this.outlineTextView.measure(i, i2);
    }

    /* access modifiers changed from: protected */
    @Override // android.support.v7.widget.AppCompatTextView
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.outlineTextView.layout(i, i2, i3, i4);
    }

    /* access modifiers changed from: protected */
    public void onDraw(Canvas canvas) {
        this.outlineTextView.draw(canvas);
        super.onDraw(canvas);
    }
}
