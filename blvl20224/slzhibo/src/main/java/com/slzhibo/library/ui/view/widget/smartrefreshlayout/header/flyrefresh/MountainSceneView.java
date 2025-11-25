package com.slzhibo.library.ui.view.widget.smartrefreshlayout.header.flyrefresh;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.support.annotation.ColorInt;
import android.support.v4.graphics.ColorUtils;
import android.support.v4.view.animation.PathInterpolatorCompat;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.Interpolator;
import com.slzhibo.library.R$styleable;

/* loaded from: classes2.dex */
public class MountainSceneView extends View {
    public static final int HEIGHT = 180;
    public static final int TREE_HEIGHT = 200;
    public static final int TREE_WIDTH = 100;
    public static final int WIDTH = 240;
    public int COLOR_BACKGROUND;
    public int COLOR_MOUNTAIN_1;
    public int COLOR_MOUNTAIN_2;
    public int COLOR_MOUNTAIN_3;
    public int COLOR_TREE_1_BRANCH;
    public int COLOR_TREE_1_BRINK;
    public int COLOR_TREE_2_BRANCH;
    public int COLOR_TREE_2_BRINK;
    public int COLOR_TREE_3_BRANCH;
    public int COLOR_TREE_3_BRINK;
    public Paint mBoarderPaint;
    public float mBounceMax;
    public Path mBranch;
    public Paint mBranchPaint;
    public Path mMount1;
    public Path mMount2;
    public Path mMount3;
    public Paint mMountPaint;
    public float mMoveFactor;
    public float mScaleX;
    public float mScaleY;
    public Matrix mTransMatrix;
    public float mTreeBendFactor;
    public Path mTrunk;
    public Paint mTrunkPaint;
    public int mViewportHeight;

    public MountainSceneView(Context context) {
        this(context, null);
    }

    public void drawTree(Canvas canvas, float f2, float f3, float f4, int i2, int i3) {
        canvas.save();
        canvas.translate(f3 - ((100.0f * f2) / 2.0f), f4 - (200.0f * f2));
        canvas.scale(f2, f2);
        this.mBranchPaint.setColor(i3);
        canvas.drawPath(this.mBranch, this.mBranchPaint);
        this.mTrunkPaint.setColor(i2);
        canvas.drawPath(this.mTrunk, this.mTrunkPaint);
        this.mBoarderPaint.setColor(i2);
        canvas.drawPath(this.mBranch, this.mBoarderPaint);
        canvas.restore();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.drawColor(this.COLOR_BACKGROUND);
        this.mMountPaint.setColor(this.COLOR_MOUNTAIN_1);
        canvas.drawPath(this.mMount1, this.mMountPaint);
        canvas.save();
        canvas.scale(-1.0f, 1.0f, getWidth() / 2.0f, 0.0f);
        float f2 = this.mScaleX;
        drawTree(canvas, f2 * 0.12f, f2 * 180.0f, ((this.mMoveFactor * 20.0f) + 93.0f) * this.mScaleY, this.COLOR_TREE_3_BRINK, this.COLOR_TREE_3_BRANCH);
        float f3 = this.mScaleX;
        drawTree(canvas, f3 * 0.1f, f3 * 200.0f, ((this.mMoveFactor * 20.0f) + 96.0f) * this.mScaleY, this.COLOR_TREE_3_BRINK, this.COLOR_TREE_3_BRANCH);
        canvas.restore();
        this.mMountPaint.setColor(this.COLOR_MOUNTAIN_2);
        canvas.drawPath(this.mMount2, this.mMountPaint);
        float f4 = this.mScaleX;
        drawTree(canvas, f4 * 0.2f, f4 * 160.0f, ((this.mMoveFactor * 30.0f) + 105.0f) * this.mScaleY, this.COLOR_TREE_1_BRINK, this.COLOR_TREE_1_BRANCH);
        float f5 = this.mScaleX;
        drawTree(canvas, f5 * 0.14f, f5 * 180.0f, ((this.mMoveFactor * 30.0f) + 105.0f) * this.mScaleY, this.COLOR_TREE_2_BRINK, this.COLOR_TREE_2_BRANCH);
        float f6 = this.mScaleX;
        drawTree(canvas, f6 * 0.16f, f6 * 140.0f, ((this.mMoveFactor * 30.0f) + 105.0f) * this.mScaleY, this.COLOR_TREE_2_BRINK, this.COLOR_TREE_2_BRANCH);
        this.mMountPaint.setColor(this.COLOR_MOUNTAIN_3);
        canvas.drawPath(this.mMount3, this.mMountPaint);
    }

    @Override // android.view.View
    public void onMeasure(int i2, int i3) {
        super.onMeasure(i2, i3);
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        this.mScaleX = (measuredWidth * 1.0f) / 240.0f;
        int i4 = this.mViewportHeight;
        if (i4 <= 0) {
            i4 = measuredHeight;
        }
        this.mScaleY = (i4 * 1.0f) / 180.0f;
        updateMountainPath(this.mMoveFactor, measuredHeight);
        updateTreePath(this.mMoveFactor, true);
    }

    public void setPrimaryColor(@ColorInt int i2) {
        this.COLOR_BACKGROUND = i2;
        this.COLOR_MOUNTAIN_1 = ColorUtils.compositeColors(-1711276033, i2);
        this.COLOR_MOUNTAIN_2 = ColorUtils.compositeColors(-1724083556, i2);
        this.COLOR_MOUNTAIN_3 = ColorUtils.compositeColors(-868327565, i2);
        this.COLOR_TREE_1_BRANCH = ColorUtils.compositeColors(1428124023, i2);
        this.COLOR_TREE_1_BRINK = ColorUtils.compositeColors(-871612856, i2);
        this.COLOR_TREE_2_BRANCH = ColorUtils.compositeColors(1429506191, i2);
        this.COLOR_TREE_2_BRINK = ColorUtils.compositeColors(-870620823, i2);
        this.COLOR_TREE_3_BRANCH = ColorUtils.compositeColors(1431810478, i2);
        this.COLOR_TREE_3_BRINK = ColorUtils.compositeColors(-865950547, i2);
    }

    public void updateMountainPath(float f2, int i2) {
        this.mTransMatrix.reset();
        this.mTransMatrix.setScale(this.mScaleX, this.mScaleY);
        float f3 = 10.0f * f2;
        this.mMount1.reset();
        this.mMount1.moveTo(0.0f, 95.0f + f3);
        this.mMount1.lineTo(55.0f, 74.0f + f3);
        this.mMount1.lineTo(146.0f, f3 + 104.0f);
        this.mMount1.lineTo(227.0f, 72.0f + f3);
        this.mMount1.lineTo(240.0f, f3 + 80.0f);
        this.mMount1.lineTo(240.0f, 180.0f);
        this.mMount1.lineTo(0.0f, 180.0f);
        this.mMount1.close();
        this.mMount1.transform(this.mTransMatrix);
        float f4 = 20.0f * f2;
        this.mMount2.reset();
        this.mMount2.moveTo(0.0f, 103.0f + f4);
        this.mMount2.lineTo(67.0f, 90.0f + f4);
        this.mMount2.lineTo(165.0f, 115.0f + f4);
        this.mMount2.lineTo(221.0f, 87.0f + f4);
        this.mMount2.lineTo(240.0f, f4 + 100.0f);
        this.mMount2.lineTo(240.0f, 180.0f);
        this.mMount2.lineTo(0.0f, 180.0f);
        this.mMount2.close();
        this.mMount2.transform(this.mTransMatrix);
        float f5 = f2 * 30.0f;
        this.mMount3.reset();
        this.mMount3.moveTo(0.0f, 114.0f + f5);
        this.mMount3.cubicTo(30.0f, f5 + 106.0f, 196.0f, f5 + 97.0f, 240.0f, f5 + 104.0f);
        float f6 = i2;
        this.mMount3.lineTo(240.0f, f6 / this.mScaleY);
        this.mMount3.lineTo(0.0f, f6 / this.mScaleY);
        this.mMount3.close();
        this.mMount3.transform(this.mTransMatrix);
    }

    public void updatePercent(float f2) {
        this.mBounceMax = f2;
        float max = Math.max(0.0f, f2);
        this.mMoveFactor = Math.max(0.0f, this.mBounceMax);
        int measuredHeight = getMeasuredHeight();
        float f3 = this.mMoveFactor;
        if (measuredHeight <= 0) {
            measuredHeight = 180;
        }
        updateMountainPath(f3, measuredHeight);
        updateTreePath(max, false);
    }

    public void updateTreePath(float f2, boolean z) {
        int i2;
        if (f2 != this.mTreeBendFactor || z) {
            Interpolator create = PathInterpolatorCompat.create(0.8f, (-0.5f) * f2);
            float f3 = f2 * 30.000002f;
            float[] fArr = new float[26];
            float[] fArr2 = new float[26];
            int i3 = 0;
            float f4 = 0.0f;
            float f5 = 200.0f;
            while (true) {
                if (i3 > 25) {
                    break;
                }
                fArr[i3] = (create.getInterpolation(f4) * f3) + 50.0f;
                fArr2[i3] = f5;
                f5 -= 8.0f;
                f4 += 0.04f;
                i3++;
            }
            this.mTrunk.reset();
            this.mTrunk.moveTo(45.0f, 200.0f);
            int i4 = (int) (17 * 0.5f);
            float f6 = 17 - i4;
            for (int i5 = 0; i5 < 17; i5++) {
                if (i5 < i4) {
                    this.mTrunk.lineTo(fArr[i5] - 5.0f, fArr2[i5]);
                } else {
                    this.mTrunk.lineTo(fArr[i5] - (((17 - i5) * 5.0f) / f6), fArr2[i5]);
                }
            }
            for (int i6 = 16; i6 >= 0; i6--) {
                if (i6 < i4) {
                    this.mTrunk.lineTo(fArr[i6] + 5.0f, fArr2[i6]);
                } else {
                    this.mTrunk.lineTo(fArr[i6] + (((17 - i6) * 5.0f) / f6), fArr2[i6]);
                }
            }
            this.mTrunk.close();
            this.mBranch.reset();
            float f7 = 15;
            this.mBranch.moveTo(fArr[10] - 20.0f, fArr2[10]);
            this.mBranch.addArc(new RectF(fArr[10] - 20.0f, fArr2[10] - 20.0f, fArr[10] + 20.0f, fArr2[10] + 20.0f), 0.0f, 180.0f);
            for (int i7 = 10; i7 <= 25; i7++) {
                float f8 = (i7 - 10) / f7;
                this.mBranch.lineTo((fArr[i7] - 20.0f) + (f8 * f8 * 20.0f), fArr2[i7]);
            }
            for (i2 = 25; i2 >= 10; i2--) {
                float f9 = (i2 - 10) / f7;
                this.mBranch.lineTo((fArr[i2] + 20.0f) - ((f9 * f9) * 20.0f), fArr2[i2]);
            }
        }
    }

    public MountainSceneView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.COLOR_BACKGROUND = -8466743;
        this.COLOR_MOUNTAIN_1 = -7939369;
        this.COLOR_MOUNTAIN_2 = -12807524;
        this.COLOR_MOUNTAIN_3 = -12689549;
        this.COLOR_TREE_1_BRANCH = -14716553;
        this.COLOR_TREE_1_BRINK = -15974840;
        this.COLOR_TREE_2_BRANCH = -13334385;
        this.COLOR_TREE_2_BRINK = -14982807;
        this.COLOR_TREE_3_BRANCH = -11030098;
        this.COLOR_TREE_3_BRINK = -10312531;
        this.mMountPaint = new Paint();
        this.mTrunkPaint = new Paint();
        this.mBranchPaint = new Paint();
        this.mBoarderPaint = new Paint();
        this.mMount1 = new Path();
        this.mMount2 = new Path();
        this.mMount3 = new Path();
        this.mTrunk = new Path();
        this.mBranch = new Path();
        this.mTransMatrix = new Matrix();
        this.mScaleX = 5.0f;
        this.mScaleY = 5.0f;
        this.mMoveFactor = 0.0f;
        this.mBounceMax = 1.0f;
        this.mTreeBendFactor = Float.MAX_VALUE;
        this.mViewportHeight = 0;
        this.mMountPaint.setAntiAlias(true);
        this.mMountPaint.setStyle(Paint.Style.FILL);
        this.mTrunkPaint.setAntiAlias(true);
        this.mBranchPaint.setAntiAlias(true);
        this.mBoarderPaint.setAntiAlias(true);
        this.mBoarderPaint.setStyle(Paint.Style.STROKE);
        this.mBoarderPaint.setStrokeWidth(2.0f);
        this.mBoarderPaint.setStrokeJoin(Paint.Join.ROUND);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.Common_MountainSceneView);
        if (obtainStyledAttributes.hasValue(R$styleable.Common_MountainSceneView_common_msvPrimaryColor)) {
            setPrimaryColor(obtainStyledAttributes.getColor(R$styleable.Common_MountainSceneView_common_msvPrimaryColor, -16777216));
        }
        this.mViewportHeight = obtainStyledAttributes.getDimensionPixelOffset(R$styleable.Common_MountainSceneView_common_msvViewportHeight, 0);
        obtainStyledAttributes.recycle();
        updateMountainPath(this.mMoveFactor, 180);
        updateTreePath(this.mMoveFactor, true);
    }
}
