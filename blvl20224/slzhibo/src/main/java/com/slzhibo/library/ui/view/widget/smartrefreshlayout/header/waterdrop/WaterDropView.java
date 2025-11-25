package com.slzhibo.library.ui.view.widget.smartrefreshlayout.header.waterdrop;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.support.annotation.ColorInt;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.util.SmartUtil;

/* loaded from: classes2.dex */
public class WaterDropView extends View {
    public static final int BACK_ANIM_DURATION = 180;
    public static int STROKE_WIDTH = 2;
    public int mMinCircleRadius;
    public Circle topCircle = new Circle();
    public Circle bottomCircle = new Circle();
    public Path mPath = new Path();
    public Paint mPaint = new Paint();
    public int mMaxCircleRadius = SmartUtil.dp2px(20.0f);

    public WaterDropView(Context context) {
        super(context);
        this.mPaint.setColor(-7829368);
        this.mPaint.setAntiAlias(true);
        this.mPaint.setStyle(Paint.Style.FILL_AND_STROKE);
        Paint paint = this.mPaint;
        int dp2px = SmartUtil.dp2px(1.0f);
        STROKE_WIDTH = dp2px;
        paint.setStrokeWidth(dp2px);
        Paint paint2 = this.mPaint;
        int i2 = STROKE_WIDTH;
        paint2.setShadowLayer(i2, i2 / 2.0f, i2, -1728053248);
        setLayerType(1, null);
        int i3 = STROKE_WIDTH * 4;
        setPadding(i3, i3, i3, i3);
        this.mPaint.setColor(-7829368);
        int i4 = this.mMaxCircleRadius;
        this.mMinCircleRadius = i4 / 5;
        Circle circle = this.topCircle;
        circle.radius = i4;
        Circle circle2 = this.bottomCircle;
        circle2.radius = i4;
        int i5 = STROKE_WIDTH;
        circle.x = i5 + i4;
        circle.y = i5 + i4;
        circle2.x = i5 + i4;
        circle2.y = i5 + i4;
    }

    public ValueAnimator createAnimator() {
        ValueAnimator duration = ValueAnimator.ofFloat(1.0f, 0.001f).setDuration(180L);
        duration.setInterpolator(new DecelerateInterpolator());
        duration.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.slzhibo.library.ui.view.widget.smartrefreshlayout.header.waterdrop.WaterDropView.1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                WaterDropView.this.updateCompleteState(((Float) valueAnimator.getAnimatedValue()).floatValue());
                WaterDropView.this.postInvalidate();
            }
        });
        return duration;
    }

    public double getAngle() {
        Circle circle = this.bottomCircle;
        float f2 = circle.radius;
        Circle circle2 = this.topCircle;
        float f3 = circle2.radius;
        if (f2 > f3) {
            return 0.0d;
        }
        return Math.asin((f3 - f2) / (circle.y - circle2.y));
    }

    public Circle getBottomCircle() {
        return this.bottomCircle;
    }

    public int getIndicatorColor() {
        return this.mPaint.getColor();
    }

    public int getMaxCircleRadius() {
        return this.mMaxCircleRadius;
    }

    public Circle getTopCircle() {
        return this.topCircle;
    }

    public void makeBezierPath() {
        this.mPath.reset();
        Path path = this.mPath;
        Circle circle = this.topCircle;
        path.addCircle(circle.x, circle.y, circle.radius, Path.Direction.CCW);
        if (this.bottomCircle.y > this.topCircle.y + SmartUtil.dp2px(1.0f)) {
            Path path2 = this.mPath;
            Circle circle2 = this.bottomCircle;
            path2.addCircle(circle2.x, circle2.y, circle2.radius, Path.Direction.CCW);
            double angle = getAngle();
            Circle circle3 = this.topCircle;
            double d2 = circle3.x;
            double d3 = circle3.radius;
            double cos = Math.cos(angle);
            Double.isNaN(d3);
            Double.isNaN(d2);
            float f2 = (float) (d2 - (d3 * cos));
            Circle circle4 = this.topCircle;
            double d4 = circle4.y;
            double d5 = circle4.radius;
            double sin = Math.sin(angle);
            Double.isNaN(d5);
            Double.isNaN(d4);
            float f3 = (float) (d4 + (d5 * sin));
            Circle circle5 = this.topCircle;
            double d6 = circle5.x;
            double d7 = circle5.radius;
            double cos2 = Math.cos(angle);
            Double.isNaN(d7);
            Double.isNaN(d6);
            float f4 = (float) (d6 + (d7 * cos2));
            Circle circle6 = this.bottomCircle;
            double d8 = circle6.x;
            double d9 = circle6.radius;
            double cos3 = Math.cos(angle);
            Double.isNaN(d9);
            Double.isNaN(d8);
            float f5 = (float) (d8 - (d9 * cos3));
            Circle circle7 = this.bottomCircle;
            double d10 = circle7.y;
            double d11 = circle7.radius;
            double sin2 = Math.sin(angle);
            Double.isNaN(d11);
            Double.isNaN(d10);
            float f6 = (float) (d10 + (d11 * sin2));
            Circle circle8 = this.bottomCircle;
            double d12 = circle8.x;
            double d13 = circle8.radius;
            double cos4 = Math.cos(angle);
            Double.isNaN(d13);
            Double.isNaN(d12);
            Path path3 = this.mPath;
            Circle circle9 = this.topCircle;
            path3.moveTo(circle9.x, circle9.y);
            this.mPath.lineTo(f2, f3);
            Path path4 = this.mPath;
            Circle circle10 = this.bottomCircle;
            path4.quadTo(circle10.x - circle10.radius, (circle10.y + this.topCircle.y) / 2.0f, f5, f6);
            this.mPath.lineTo((float) (d12 + (d13 * cos4)), f6);
            Path path5 = this.mPath;
            Circle circle11 = this.bottomCircle;
            path5.quadTo(circle11.x + circle11.radius, (circle11.y + f3) / 2.0f, f4, f3);
        }
        this.mPath.close();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int paddingTop = getPaddingTop();
        int paddingLeft = getPaddingLeft();
        int paddingBottom = getPaddingBottom();
        int height = getHeight();
        canvas.save();
        float f2 = height;
        float f3 = this.topCircle.radius;
        float f4 = paddingTop;
        float f5 = paddingBottom;
        if (f2 <= (f3 * 2.0f) + f4 + f5) {
            canvas.translate(paddingLeft, (f2 - (f3 * 2.0f)) - f5);
            Circle circle = this.topCircle;
            canvas.drawCircle(circle.x, circle.y, circle.radius, this.mPaint);
        } else {
            canvas.translate(paddingLeft, f4);
            makeBezierPath();
            canvas.drawPath(this.mPath, this.mPaint);
        }
        canvas.restore();
    }

    @Override // android.view.View
    public void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        super.onLayout(z, i2, i3, i4, i5);
        updateCompleteState(getHeight());
    }

    @Override // android.view.View
    public void onMeasure(int i2, int i3) {
        int i4 = this.mMaxCircleRadius;
        int i5 = STROKE_WIDTH;
        Circle circle = this.bottomCircle;
        super.setMeasuredDimension(((i4 + i5) * 2) + getPaddingLeft() + getPaddingRight(), View.resolveSize(((int) Math.ceil(circle.y + circle.radius + (i5 * 2))) + getPaddingTop() + getPaddingBottom(), i3));
    }

    public void setIndicatorColor(@ColorInt int i2) {
        this.mPaint.setColor(i2);
    }

    public void updateCompleteState(float f2) {
        int i2 = this.mMaxCircleRadius;
        double d2 = i2;
        double d3 = f2;
        Double.isNaN(d3);
        double d4 = i2;
        Double.isNaN(d4);
        Double.isNaN(d2);
        float f3 = f2 * 4.0f * i2;
        Circle circle = this.topCircle;
        circle.radius = (float) (d2 - ((d3 * 0.25d) * d4));
        Circle circle2 = this.bottomCircle;
        circle2.radius = ((this.mMinCircleRadius - i2) * f2) + i2;
        circle2.y = circle.y + f3;
    }

    public void updateCompleteState(int i2, int i3) {
    }

    public void updateCompleteState(int i2) {
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int i3 = this.mMaxCircleRadius;
        float f2 = (i3 * 2) + paddingTop + paddingBottom;
        float f3 = i2;
        if (f3 < f2) {
            Circle circle = this.topCircle;
            circle.radius = i3;
            Circle circle2 = this.bottomCircle;
            circle2.radius = i3;
            circle2.y = circle.y;
            return;
        }
        float max = Math.max(0.0f, f3 - f2);
        Double.isNaN(r4);
        float pow = (float) (r4 * (1.0d - Math.pow(100.0d, (-max) / SmartUtil.dp2px(200.0f))));
        Circle circle3 = this.topCircle;
        int i4 = this.mMaxCircleRadius;
        circle3.radius = i4 - (pow / 4.0f);
        Circle circle4 = this.bottomCircle;
        circle4.radius = i4 - pow;
        circle4.y = ((i2 - paddingTop) - paddingBottom) - circle4.radius;
    }
}
