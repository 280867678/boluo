package com.slzhibo.library.ui.view.widget.imagezoom;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.ViewConfiguration;
import android.view.animation.DecelerateInterpolator;
import android.widget.ImageView;
import com.slzhibo.library.ui.view.widget.imagezoom.graphics.FastBitmapDrawable;
import com.slzhibo.library.ui.view.widget.imagezoom.utils.IDisposable;

public abstract class ImageViewTouchBase extends ImageView implements IDisposable {
    protected static boolean DEBUG;
    protected Matrix mBaseMatrix;
    protected boolean mBitmapChanged;
    protected RectF mBitmapRect;
    protected RectF mBitmapRectTmp;
    protected PointF mCenter;
    protected RectF mCenterRect;
    private Animator mCurrentAnimation;
    protected int mDefaultAnimationDuration;
    protected final Matrix mDisplayMatrix;
    private OnDrawableChangeListener mDrawableChangeListener;
    protected Runnable mLayoutRunnable;
    protected final float[] mMatrixValues;
    protected int mMaxFlingVelocity;
    protected float mMaxZoom;
    protected boolean mMaxZoomDefined;
    protected int mMinFlingVelocity;
    protected float mMinZoom;
    protected boolean mMinZoomDefined;
    protected Matrix mNextMatrix;
    private OnLayoutChangeListener mOnLayoutChangeListener;
    protected DisplayType mScaleType;
    protected boolean mScaleTypeChanged;
    protected PointF mScrollPoint;
    protected Matrix mSuppMatrix;
    protected boolean mUserScaled;
    protected RectF mViewPort;
    protected RectF mViewPortOld;

    public enum DisplayType {
        NONE,
        FIT_TO_SCREEN,
        FIT_IF_BIGGER,
        FIT_HEIGHT,
        FIT_WIDTH
    }

    public interface OnDrawableChangeListener {
        void onDrawableChanged(Drawable drawable);
    }

    public interface OnLayoutChangeListener {
        void onLayoutChanged(boolean z, int i, int i2, int i3, int i4);
    }

    @SuppressLint({"Override"})
    public float getRotation() {
        return 0.0f;
    }

    /* access modifiers changed from: protected */
    public void onImageMatrixChanged() {
    }

    /* access modifiers changed from: protected */
    public void onZoom(float f) {
    }

    /* access modifiers changed from: protected */
    public void updateRect(RectF rectF, PointF pointF) {
        if (rectF == null) {
        }
    }

    public ImageViewTouchBase(Context context) {
        this(context, null);
    }

    public ImageViewTouchBase(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ImageViewTouchBase(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mBaseMatrix = new Matrix();
        this.mSuppMatrix = new Matrix();
        this.mLayoutRunnable = null;
        this.mUserScaled = false;
        this.mMaxZoom = -1.0f;
        this.mMinZoom = -1.0f;
        this.mDisplayMatrix = new Matrix();
        this.mMatrixValues = new float[9];
        this.mScaleType = DisplayType.FIT_IF_BIGGER;
        this.mCenter = new PointF();
        this.mBitmapRect = new RectF();
        this.mBitmapRectTmp = new RectF();
        this.mCenterRect = new RectF();
        this.mScrollPoint = new PointF();
        this.mViewPort = new RectF();
        this.mViewPortOld = new RectF();
        init(context, attributeSet, i);
    }

    public boolean getBitmapChanged() {
        return this.mBitmapChanged;
    }

    public void setOnDrawableChangedListener(OnDrawableChangeListener onDrawableChangeListener) {
        this.mDrawableChangeListener = onDrawableChangeListener;
    }

    public void setOnLayoutChangeListener(OnLayoutChangeListener onLayoutChangeListener) {
        this.mOnLayoutChangeListener = onLayoutChangeListener;
    }

    /* access modifiers changed from: protected */
    public void init(Context context, AttributeSet attributeSet, int i) {
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.mMinFlingVelocity = viewConfiguration.getScaledMinimumFlingVelocity();
        this.mMaxFlingVelocity = viewConfiguration.getScaledMaximumFlingVelocity();
        this.mDefaultAnimationDuration = getResources().getInteger(17694720);
        setScaleType(ImageView.ScaleType.MATRIX);
    }

    public void setDisplayType(DisplayType displayType) {
        if (displayType != this.mScaleType) {
            if (DEBUG) {
                Log.i("ImageViewTouchBase", "setDisplayType: " + displayType);
            }
            this.mUserScaled = false;
            this.mScaleType = displayType;
            this.mScaleTypeChanged = true;
            requestLayout();
        }
    }

    public DisplayType getDisplayType() {
        return this.mScaleType;
    }

    /* access modifiers changed from: protected */
    public void setMinScale(float f) {
        if (DEBUG) {
            Log.d("ImageViewTouchBase", "setMinZoom: " + f);
        }
        this.mMinZoom = f;
    }

    /* access modifiers changed from: protected */
    public void setMaxScale(float f) {
        if (DEBUG) {
            Log.d("ImageViewTouchBase", "setMaxZoom: " + f);
        }
        this.mMaxZoom = f;
    }

    /* access modifiers changed from: protected */
    public void onViewPortChanged(float f, float f2, float f3, float f4) {
        this.mViewPort.set(f, f2, f3, f4);
        this.mCenter.x = this.mViewPort.centerX();
        this.mCenter.y = this.mViewPort.centerY();
    }

    /* access modifiers changed from: protected */
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        float f;
        boolean z2;
        float f2;
        boolean z3;
        float f3;
        float f4;
        if (DEBUG) {
            Log.e("ImageViewTouchBase", "onLayout: " + z + ", bitmapChanged: " + this.mBitmapChanged + ", scaleChanged: " + this.mScaleTypeChanged);
        }
        float f5 = 0.0f;
        if (z) {
            this.mViewPortOld.set(this.mViewPort);
            onViewPortChanged((float) i, (float) i2, (float) i3, (float) i4);
            f5 = this.mViewPort.width() - this.mViewPortOld.width();
            f = this.mViewPort.height() - this.mViewPortOld.height();
        } else {
            f = 0.0f;
        }
        super.onLayout(z, i, i2, i3, i4);
        Runnable runnable = this.mLayoutRunnable;
        if (runnable != null) {
            this.mLayoutRunnable = null;
            runnable.run();
        }
        Drawable drawable = getDrawable();
        if (drawable == null) {
            if (this.mBitmapChanged) {
                onDrawableChanged(drawable);
            }
            if (z || this.mBitmapChanged || this.mScaleTypeChanged) {
                onLayoutChanged(i, i2, i3, i4);
            }
            if (this.mBitmapChanged) {
                z2 = false;
                this.mBitmapChanged = false;
            } else {
                z2 = false;
            }
            if (this.mScaleTypeChanged) {
                this.mScaleTypeChanged = z2;
            }
        } else if (z || this.mScaleTypeChanged || this.mBitmapChanged) {
            if (this.mBitmapChanged) {
                this.mUserScaled = false;
                this.mBaseMatrix.reset();
                if (!this.mMinZoomDefined) {
                    this.mMinZoom = -1.0f;
                }
                if (!this.mMaxZoomDefined) {
                    this.mMaxZoom = -1.0f;
                }
            }
            float defaultScale = getDefaultScale(getDisplayType());
            float scale = getScale(this.mBaseMatrix);
            float scale2 = getScale();
            float min = Math.min(1.0f, 1.0f / scale);
            getProperBaseMatrix(drawable, this.mBaseMatrix, this.mViewPort);
            float scale3 = getScale(this.mBaseMatrix);
            if (DEBUG) {
                Log.d("ImageViewTouchBase", "old matrix scale: " + scale);
                Log.d("ImageViewTouchBase", "new matrix scale: " + scale3);
                Log.d("ImageViewTouchBase", "old min scale: " + min);
                Log.d("ImageViewTouchBase", "old scale: " + scale2);
            }
            if (this.mBitmapChanged || this.mScaleTypeChanged) {
                if (DEBUG) {
                    Log.d("ImageViewTouchBase", "display type: " + getDisplayType());
                    Log.d("ImageViewTouchBase", "newMatrix: " + this.mNextMatrix);
                }
                Matrix matrix = this.mNextMatrix;
                if (matrix != null) {
                    this.mSuppMatrix.set(matrix);
                    this.mNextMatrix = null;
                    f3 = getScale();
                } else {
                    this.mSuppMatrix.reset();
                    f3 = getDefaultScale(getDisplayType());
                }
                f2 = f3;
                setImageMatrix(getImageViewMatrix());
                if (f2 != getScale()) {
                    if (DEBUG) {
                        Log.v("ImageViewTouchBase", "scale != getScale: " + f2 + " != " + getScale());
                    }
                    zoomTo(f2);
                }
            } else if (z) {
                if (!this.mMinZoomDefined) {
                    f4 = -1.0f;
                    this.mMinZoom = -1.0f;
                } else {
                    f4 = -1.0f;
                }
                if (!this.mMaxZoomDefined) {
                    this.mMaxZoom = f4;
                }
                setImageMatrix(getImageViewMatrix());
                postTranslate(-f5, -f);
                if (!this.mUserScaled) {
                    float defaultScale2 = getDefaultScale(getDisplayType());
                    if (DEBUG) {
                        Log.v("ImageViewTouchBase", "!userScaled. scale=" + defaultScale2);
                    }
                    zoomTo(defaultScale2);
                    f2 = defaultScale2;
                } else {
                    f2 = Math.abs(scale2 - min) > 0.1f ? (scale / scale3) * scale2 : 1.0f;
                    if (DEBUG) {
                        Log.v("ImageViewTouchBase", "userScaled. scale=" + f2);
                    }
                    zoomTo(f2);
                }
                if (DEBUG) {
                    Log.d("ImageViewTouchBase", "old min scale: " + defaultScale);
                    Log.d("ImageViewTouchBase", "old scale: " + scale2);
                    Log.d("ImageViewTouchBase", "new scale: " + f2);
                }
            } else {
                f2 = 1.0f;
            }
            if (f2 > getMaxScale() || f2 < getMinScale()) {
                zoomTo(f2);
            }
            center(true, true);
            if (this.mBitmapChanged) {
                onDrawableChanged(drawable);
            }
            if (z || this.mBitmapChanged || this.mScaleTypeChanged) {
                onLayoutChanged(i, i2, i3, i4);
            }
            if (this.mScaleTypeChanged) {
                z3 = false;
                this.mScaleTypeChanged = false;
            } else {
                z3 = false;
            }
            if (this.mBitmapChanged) {
                this.mBitmapChanged = z3;
            }
            if (DEBUG) {
                Log.d("ImageViewTouchBase", "scale: " + getScale() + ", minScale: " + getMinScale() + ", maxScale: " + getMaxScale());
            }
        }
    }

    /* access modifiers changed from: protected */
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (DEBUG) {
            Log.i("ImageViewTouchBase", "onConfigurationChanged. scale: " + getScale() + ", minScale: " + getMinScale() + ", mUserScaled: " + this.mUserScaled);
        }
        if (this.mUserScaled) {
            this.mUserScaled = Math.abs(getScale() - getMinScale()) > 0.1f;
        }
        if (DEBUG) {
            Log.v("ImageViewTouchBase", "mUserScaled: " + this.mUserScaled);
        }
    }

    public void resetMatrix() {
        if (DEBUG) {
            Log.i("ImageViewTouchBase", "resetMatrix");
        }
        this.mSuppMatrix = new Matrix();
        float defaultScale = getDefaultScale(getDisplayType());
        setImageMatrix(getImageViewMatrix());
        if (DEBUG) {
            Log.d("ImageViewTouchBase", "default scale: " + defaultScale + ", scale: " + getScale());
        }
        if (defaultScale != getScale()) {
            zoomTo(defaultScale);
        }
        postInvalidate();
    }

    /* access modifiers changed from: protected */
    public float getDefaultScale(DisplayType displayType) {
        if (displayType == DisplayType.FIT_TO_SCREEN) {
            return 1.0f;
        }
        if (displayType == DisplayType.FIT_IF_BIGGER) {
            return Math.min(1.0f, 1.0f / getScale(this.mBaseMatrix));
        }
        if (displayType == DisplayType.FIT_HEIGHT) {
            return ((float) getHeight()) / (getYScale(this.mBaseMatrix) * this.mBitmapRect.height());
        }
        if (displayType == DisplayType.FIT_WIDTH) {
            return ((float) getWidth()) / (getXScale(this.mBaseMatrix) * this.mBitmapRect.width());
        }
        return 1.0f / getScale(this.mBaseMatrix);
    }

    public void setImageResource(int i) {
        setImageDrawable(getContext().getResources().getDrawable(i));
    }

    public void setImageBitmap(Bitmap bitmap) {
        setImageBitmap(bitmap, null, -1.0f, -1.0f);
    }

    public void setImageBitmap(Bitmap bitmap, Matrix matrix, float f, float f2) {
        if (bitmap != null) {
            setImageDrawable(new FastBitmapDrawable(bitmap), matrix, f, f2);
        } else {
            setImageDrawable(null, matrix, f, f2);
        }
    }

    public void setImageDrawable(Drawable drawable) {
        setImageDrawable(drawable, null, -1.0f, -1.0f);
    }

    public void setImageDrawable(final Drawable drawable, final Matrix matrix, final float f, final float f2) {
        if (getWidth() <= 0) {
            this.mLayoutRunnable = new Runnable() {
                /* class com.slzhibo.library.ui.view.widget.imagezoom.ImageViewTouchBase.AnonymousClass1 */

                public void run() {
                    ImageViewTouchBase.this.setImageDrawable(drawable, matrix, f, f2);
                }
            };
        } else {
            setImageDrawableInternal(drawable, matrix, f, f2);
        }
    }

    /* access modifiers changed from: protected */
    public void setImageDrawableInternal(Drawable drawable, Matrix matrix, float f, float f2) {
        this.mBaseMatrix.reset();
        super.setImageDrawable(drawable);
        if (f == -1.0f || f2 == -1.0f) {
            this.mMinZoom = -1.0f;
            this.mMaxZoom = -1.0f;
            this.mMinZoomDefined = false;
            this.mMaxZoomDefined = false;
        } else {
            float min = Math.min(f, f2);
            float max = Math.max(min, f2);
            this.mMinZoom = min;
            this.mMaxZoom = max;
            this.mMinZoomDefined = true;
            this.mMaxZoomDefined = true;
            if (getDisplayType() == DisplayType.FIT_TO_SCREEN || getDisplayType() == DisplayType.FIT_IF_BIGGER) {
                if (this.mMinZoom >= 1.0f) {
                    this.mMinZoomDefined = false;
                    this.mMinZoom = -1.0f;
                }
                if (this.mMaxZoom <= 1.0f) {
                    this.mMaxZoomDefined = true;
                    this.mMaxZoom = -1.0f;
                }
            }
        }
        if (matrix != null) {
            this.mNextMatrix = new Matrix(matrix);
        }
        if (DEBUG) {
            Log.v("ImageViewTouchBase", "mMinZoom: " + this.mMinZoom + ", mMaxZoom: " + this.mMaxZoom);
        }
        this.mBitmapChanged = true;
        updateDrawable(drawable);
        requestLayout();
    }

    /* access modifiers changed from: protected */
    public void updateDrawable(Drawable drawable) {
        if (drawable != null) {
            this.mBitmapRect.set(0.0f, 0.0f, (float) drawable.getIntrinsicWidth(), (float) drawable.getIntrinsicHeight());
        } else {
            this.mBitmapRect.setEmpty();
        }
    }

    /* access modifiers changed from: protected */
    public void onDrawableChanged(Drawable drawable) {
        if (DEBUG) {
            Log.i("ImageViewTouchBase", "onDrawableChanged");
            Log.v("ImageViewTouchBase", "scale: " + getScale() + ", minScale: " + getMinScale());
        }
        fireOnDrawableChangeListener(drawable);
    }

    /* access modifiers changed from: protected */
    public void fireOnLayoutChangeListener(int i, int i2, int i3, int i4) {
        OnLayoutChangeListener onLayoutChangeListener = this.mOnLayoutChangeListener;
        if (onLayoutChangeListener != null) {
            onLayoutChangeListener.onLayoutChanged(true, i, i2, i3, i4);
        }
    }

    /* access modifiers changed from: protected */
    public void fireOnDrawableChangeListener(Drawable drawable) {
        OnDrawableChangeListener onDrawableChangeListener = this.mDrawableChangeListener;
        if (onDrawableChangeListener != null) {
            onDrawableChangeListener.onDrawableChanged(drawable);
        }
    }

    /* access modifiers changed from: protected */
    public void onLayoutChanged(int i, int i2, int i3, int i4) {
        if (DEBUG) {
            Log.i("ImageViewTouchBase", "onLayoutChanged");
        }
        fireOnLayoutChangeListener(i, i2, i3, i4);
    }

    /* access modifiers changed from: protected */
    public float computeMaxZoom() {
        if (getDrawable() == null) {
            return 1.0f;
        }
        float max = Math.max(this.mBitmapRect.width() / this.mViewPort.width(), this.mBitmapRect.height() / this.mViewPort.height()) * 4.0f;
        if (DEBUG) {
            Log.i("ImageViewTouchBase", "computeMaxZoom: " + max);
        }
        return max;
    }

    /* access modifiers changed from: protected */
    public float computeMinZoom() {
        if (DEBUG) {
            Log.i("ImageViewTouchBase", "computeMinZoom");
        }
        if (getDrawable() == null) {
            return 1.0f;
        }
        float min = Math.min(1.0f, 1.0f / getScale(this.mBaseMatrix));
        if (DEBUG) {
            Log.i("ImageViewTouchBase", "computeMinZoom: " + min);
        }
        return min;
    }

    public float getMaxScale() {
        if (this.mMaxZoom == -1.0f) {
            this.mMaxZoom = computeMaxZoom();
        }
        return this.mMaxZoom;
    }

    public float getMinScale() {
        if (DEBUG) {
            Log.i("ImageViewTouchBase", "getMinScale, mMinZoom: " + this.mMinZoom);
        }
        if (this.mMinZoom == -1.0f) {
            this.mMinZoom = computeMinZoom();
        }
        if (DEBUG) {
            Log.v("ImageViewTouchBase", "mMinZoom: " + this.mMinZoom);
        }
        return this.mMinZoom;
    }

    public Matrix getImageViewMatrix() {
        return getImageViewMatrix(this.mSuppMatrix);
    }

    public Matrix getImageViewMatrix(Matrix matrix) {
        this.mDisplayMatrix.set(this.mBaseMatrix);
        this.mDisplayMatrix.postConcat(matrix);
        return this.mDisplayMatrix;
    }

    public void setImageMatrix(Matrix matrix) {
        Matrix imageMatrix = getImageMatrix();
        boolean z = (matrix == null && !imageMatrix.isIdentity()) || (matrix != null && !imageMatrix.equals(matrix));
        super.setImageMatrix(matrix);
        if (z) {
            onImageMatrixChanged();
        }
    }

    public Matrix getDisplayMatrix() {
        return new Matrix(this.mSuppMatrix);
    }

    /* access modifiers changed from: protected */
    public void getProperBaseMatrix(Drawable drawable, Matrix matrix, RectF rectF) {
        float width = this.mBitmapRect.width();
        float height = this.mBitmapRect.height();
        matrix.reset();
        float min = Math.min(rectF.width() / width, rectF.height() / height);
        matrix.postScale(min, min);
        matrix.postTranslate(rectF.left, rectF.top);
        matrix.postTranslate((rectF.width() - (width * min)) / 2.0f, (rectF.height() - (height * min)) / 2.0f);
        printMatrix(matrix);
    }

    /* access modifiers changed from: protected */
    public float getValue(Matrix matrix, int i) {
        matrix.getValues(this.mMatrixValues);
        return this.mMatrixValues[i];
    }

    public void printMatrix(Matrix matrix) {
        float value = getValue(matrix, 0);
        float value2 = getValue(matrix, 4);
        float value3 = getValue(matrix, 2);
        float value4 = getValue(matrix, 5);
        Log.d("ImageViewTouchBase", "matrix: { x: " + value3 + ", y: " + value4 + ", scalex: " + value + ", scaley: " + value2 + " }");
    }

    public RectF getBitmapRect() {
        return getBitmapRect(this.mSuppMatrix);
    }

    /* access modifiers changed from: protected */
    public RectF getBitmapRect(Matrix matrix) {
        getImageViewMatrix(matrix).mapRect(this.mBitmapRectTmp, this.mBitmapRect);
        return this.mBitmapRectTmp;
    }

    /* access modifiers changed from: protected */
    public float getYScale(Matrix matrix) {
        return getValue(matrix, 4);
    }

    /* access modifiers changed from: protected */
    public float getXScale(Matrix matrix) {
        return getValue(matrix, 0);
    }

    /* access modifiers changed from: protected */
    public float getScale(Matrix matrix) {
        return getValue(matrix, 0);
    }

    public float getScale() {
        return getScale(this.mSuppMatrix);
    }

    public float getBaseScale() {
        return getScale(this.mBaseMatrix);
    }

    /* access modifiers changed from: protected */
    public void center(boolean z, boolean z2) {
        if (getDrawable() != null) {
            RectF center = getCenter(this.mSuppMatrix, z, z2);
            if (center.left != 0.0f || center.top != 0.0f) {
                postTranslate(center.left, center.top);
            }
        }
    }

    /* access modifiers changed from: protected */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x0087, code lost:
        if (r7 < r8) goto L_0x0071;
     */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x0058  */
    public RectF getCenter(Matrix matrix, boolean z, boolean z2) {
        float f;
        float f2;
        float f3;
        float f4;
        if (getDrawable() == null) {
            return new RectF(0.0f, 0.0f, 0.0f, 0.0f);
        }
        this.mCenterRect.set(0.0f, 0.0f, 0.0f, 0.0f);
        RectF bitmapRect = getBitmapRect(matrix);
        float height = bitmapRect.height();
        float width = bitmapRect.width();
        if (z2) {
            if (height < this.mViewPort.height()) {
                f = ((this.mViewPort.height() - height) / 2.0f) - (bitmapRect.top - this.mViewPort.top);
            } else {
                float f5 = bitmapRect.top;
                RectF rectF = this.mViewPort;
                float f6 = rectF.top;
                if (f5 > f6) {
                    f = -(f5 - f6);
                } else {
                    float f7 = bitmapRect.bottom;
                    float f8 = rectF.bottom;
                    if (f7 < f8) {
                        f = f8 - f7;
                    }
                }
            }
            if (z) {
                if (width < this.mViewPort.width()) {
                    f4 = (this.mViewPort.width() - width) / 2.0f;
                    f3 = bitmapRect.left - this.mViewPort.left;
                } else {
                    float f9 = bitmapRect.left;
                    RectF rectF2 = this.mViewPort;
                    float f10 = rectF2.left;
                    if (f9 > f10) {
                        f2 = -(f9 - f10);
                        this.mCenterRect.set(f2, f, 0.0f, 0.0f);
                        return this.mCenterRect;
                    }
                    f3 = bitmapRect.right;
                    f4 = rectF2.right;
                }
                f2 = f4 - f3;
                this.mCenterRect.set(f2, f, 0.0f, 0.0f);
                return this.mCenterRect;
            }
            f2 = 0.0f;
            this.mCenterRect.set(f2, f, 0.0f, 0.0f);
            return this.mCenterRect;
        }
        f = 0.0f;
        if (z) {
        }
        f2 = 0.0f;
        this.mCenterRect.set(f2, f, 0.0f, 0.0f);
        return this.mCenterRect;
    }

    /* access modifiers changed from: protected */
    public void postTranslate(float f, float f2) {
        if (f != 0.0f || f2 != 0.0f) {
            this.mSuppMatrix.postTranslate(f, f2);
            setImageMatrix(getImageViewMatrix());
        }
    }

    /* access modifiers changed from: protected */
    public void postScale(float f, float f2, float f3) {
        this.mSuppMatrix.postScale(f, f, f2, f3);
        setImageMatrix(getImageViewMatrix());
    }

    /* access modifiers changed from: protected */
    public PointF getCenter() {
        return this.mCenter;
    }

    /* access modifiers changed from: protected */
    public void zoomTo(float f) {
        if (DEBUG) {
            Log.i("ImageViewTouchBase", "zoomTo: " + f);
        }
        if (f > getMaxScale()) {
            f = getMaxScale();
        }
        if (f < getMinScale()) {
            f = getMinScale();
        }
        if (DEBUG) {
            Log.d("ImageViewTouchBase", "sanitized scale: " + f);
        }
        PointF center = getCenter();
        zoomTo(f, center.x, center.y);
    }

    public void zoomTo(float f, long j) {
        PointF center = getCenter();
        zoomTo(f, center.x, center.y, j);
    }

    /* access modifiers changed from: protected */
    public void zoomTo(float f, float f2, float f3) {
        if (f > getMaxScale()) {
            f = getMaxScale();
        }
        postScale(f / getScale(), f2, f3);
        onZoom(getScale());
        center(true, true);
    }

    public void scrollBy(float f, float f2) {
        panBy((double) f, (double) f2);
    }

    /* access modifiers changed from: protected */
    public void panBy(double d, double d2) {
        RectF bitmapRect = getBitmapRect();
        this.mScrollPoint.set((float) d, (float) d2);
        updateRect(bitmapRect, this.mScrollPoint);
        PointF pointF = this.mScrollPoint;
        if (pointF.x != 0.0f || pointF.y != 0.0f) {
            PointF pointF2 = this.mScrollPoint;
            postTranslate(pointF2.x, pointF2.y);
            center(true, true);
        }
    }

    /* access modifiers changed from: protected */
    public void stopAllAnimations() {
        Animator animator = this.mCurrentAnimation;
        if (animator != null) {
            animator.cancel();
            this.mCurrentAnimation = null;
        }
    }

    /* access modifiers changed from: protected */
    public void scrollBy(float f, float f2, long j) {
        final ValueAnimator duration = ValueAnimator.ofFloat(0.0f, f).setDuration(j);
        final ValueAnimator duration2 = ValueAnimator.ofFloat(0.0f, f2).setDuration(j);
        stopAllAnimations();
        this.mCurrentAnimation = new AnimatorSet();
        ((AnimatorSet) this.mCurrentAnimation).playTogether(duration, duration2);
        this.mCurrentAnimation.setDuration(j);
        this.mCurrentAnimation.setInterpolator(new DecelerateInterpolator());
        this.mCurrentAnimation.start();
        duration2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
            /* class com.slzhibo.library.ui.view.widget.imagezoom.ImageViewTouchBase.AnonymousClass2 */
            float oldValueX = 0.0f;
            float oldValueY = 0.0f;

            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                float floatValue = ((Float) duration.getAnimatedValue()).floatValue();
                float floatValue2 = ((Float) duration2.getAnimatedValue()).floatValue();
                ImageViewTouchBase.this.panBy((double) (floatValue - this.oldValueX), (double) (floatValue2 - this.oldValueY));
                this.oldValueX = floatValue;
                this.oldValueY = floatValue2;
                ImageViewTouchBase.this.postInvalidateOnAnimation();
            }
        });
        this.mCurrentAnimation.addListener(new Animator.AnimatorListener() {
            /* class com.slzhibo.library.ui.view.widget.imagezoom.ImageViewTouchBase.AnonymousClass3 */

            public void onAnimationCancel(Animator animator) {
            }

            public void onAnimationRepeat(Animator animator) {
            }

            public void onAnimationStart(Animator animator) {
            }

            public void onAnimationEnd(Animator animator) {
                ImageViewTouchBase imageViewTouchBase = ImageViewTouchBase.this;
                RectF center = imageViewTouchBase.getCenter(imageViewTouchBase.mSuppMatrix, true, true);
                if (center.left != 0.0f || center.top != 0.0f) {
                    ImageViewTouchBase.this.scrollBy(center.left, center.top);
                }
            }
        });
    }

    /* access modifiers changed from: protected */
    public void zoomTo(float f, float f2, float f3, long j) {
        if (f > getMaxScale()) {
            f = getMaxScale();
        }
        float scale = getScale();
        Matrix matrix = new Matrix(this.mSuppMatrix);
        matrix.postScale(f, f, f2, f3);
        RectF center = getCenter(matrix, true, true);
        final float f4 = f2 + (center.left * f);
        final float f5 = f3 + (center.top * f);
        stopAllAnimations();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(scale, f);
        ofFloat.setDuration(j);
        ofFloat.setInterpolator(new DecelerateInterpolator(1.0f));
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
            /* class com.slzhibo.library.ui.view.widget.imagezoom.ImageViewTouchBase.AnonymousClass4 */

            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                ImageViewTouchBase.this.zoomTo(((Float) valueAnimator.getAnimatedValue()).floatValue(), f4, f5);
                ImageViewTouchBase.this.postInvalidateOnAnimation();
            }
        });
        ofFloat.start();
    }

    /* access modifiers changed from: protected */
    public void onDraw(Canvas canvas) {
        if (getScaleType() == ImageView.ScaleType.FIT_XY) {
            Drawable drawable = getDrawable();
            if (drawable != null) {
                drawable.draw(canvas);
                return;
            }
            return;
        }
        super.onDraw(canvas);
    }
}
