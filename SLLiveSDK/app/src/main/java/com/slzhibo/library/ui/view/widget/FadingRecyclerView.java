package com.slzhibo.library.ui.view.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Shader;
//import android.support.annotation.Nullable;
//import android.support.v7.widget.RecyclerView;
import android.util.AttributeSet;

import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;

public class FadingRecyclerView extends RecyclerView {
    private int height;
    private Paint paint;
    private int spanPixel = 50;
    private int width;

    public FadingRecyclerView(Context context) {
        super(context);
        init(context, null);
    }

    public FadingRecyclerView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        init(context, attributeSet);
    }

    public FadingRecyclerView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        init(context, attributeSet);
    }

    private void init(Context context, AttributeSet attributeSet) {
        this.paint = new Paint();
        this.paint.setAntiAlias(true);
        this.paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
    }

    public void setSpanPixel(int i) {
        this.spanPixel = i;
    }

    /* access modifiers changed from: protected */
    @Override // android.support.v7.widget.RecyclerView
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.height = i2;
        this.width = i;
        int i5 = this.height;
        this.paint.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, ((float) i5) / 2.0f, new int[]{0, -16777216, -16777216}, new float[]{0.0f, ((float) this.spanPixel) / (((float) i5) / 2.0f), 1.0f}, Shader.TileMode.MIRROR));
    }

    @Override // android.support.v7.widget.RecyclerView
    public void draw(Canvas canvas) {
        canvas.saveLayer(0.0f, 0.0f, (float) this.width, (float) this.height, null, 31);
        super.draw(canvas);
        canvas.drawRect(0.0f, 0.0f, (float) this.width, (float) this.height, this.paint);
        canvas.restore();
    }
}
