package com.slzhibo.library.ui.view.widget.smartrefreshlayout.header.storehouse;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PointF;
import android.view.animation.Animation;
import android.view.animation.Transformation;
import java.util.Random;

/* loaded from: classes2.dex */
public class StoreHouseBarItem extends Animation {
    public int index;
    public PointF mCEndPoint;
    public PointF mCStartPoint;
    public PointF midPoint;
    public float translationX;
    public final Paint mPaint = new Paint();
    public float mFromAlpha = 1.0f;
    public float mToAlpha = 0.4f;

    public StoreHouseBarItem(int i2, PointF pointF, PointF pointF2, int i3, int i4) {
        this.index = i2;
        this.midPoint = new PointF((pointF.x + pointF2.x) / 2.0f, (pointF.y + pointF2.y) / 2.0f);
        float f2 = pointF.x;
        PointF pointF3 = this.midPoint;
        this.mCStartPoint = new PointF(f2 - pointF3.x, pointF.y - pointF3.y);
        float f3 = pointF2.x;
        PointF pointF4 = this.midPoint;
        this.mCEndPoint = new PointF(f3 - pointF4.x, pointF2.y - pointF4.y);
        setColor(i3);
        setLineWidth(i4);
        this.mPaint.setAntiAlias(true);
        this.mPaint.setStyle(Paint.Style.STROKE);
    }

    @Override // android.view.animation.Animation
    public void applyTransformation(float f2, Transformation transformation) {
        float f3 = this.mFromAlpha;
        setAlpha(f3 + ((this.mToAlpha - f3) * f2));
    }

    public void draw(Canvas canvas) {
        PointF pointF = this.mCStartPoint;
        float f2 = pointF.x;
        float f3 = pointF.y;
        PointF pointF2 = this.mCEndPoint;
        canvas.drawLine(f2, f3, pointF2.x, pointF2.y, this.mPaint);
    }

    public void resetPosition(int i2) {
        this.translationX = (-new Random().nextInt(i2)) + i2;
    }

    public void setAlpha(float f2) {
        this.mPaint.setAlpha((int) (f2 * 255.0f));
    }

    public void setColor(int i2) {
        this.mPaint.setColor(i2);
    }

    public void setLineWidth(int i2) {
        this.mPaint.setStrokeWidth(i2);
    }

    public void start(float f2, float f3) {
        this.mFromAlpha = f2;
        this.mToAlpha = f3;
        super.start();
    }
}
