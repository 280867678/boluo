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

/* loaded from: classes11.dex */
public abstract class ImageViewTouchBase extends ImageView implements IDisposable {
    protected static boolean DEBUG = false;
    public static final float MIN_SCALE_DIFF = 0.1f;
    public static final String TAG = "ImageViewTouchBase";
    public static final String VERSION = "4.1.0";
    public static final float ZOOM_INVALID = -1.0f;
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

    /* loaded from: classes11.dex */
    public enum DisplayType {
        NONE,
        FIT_TO_SCREEN,
        FIT_IF_BIGGER,
        FIT_HEIGHT,
        FIT_WIDTH
    }

    /* loaded from: classes11.dex */
    public interface OnDrawableChangeListener {
        void onDrawableChanged(Drawable drawable);
    }

    /* loaded from: classes11.dex */
    public interface OnLayoutChangeListener {
        void onLayoutChanged(boolean z, int i, int i2, int i3, int i4);
    }

    @Override // android.view.View
    @SuppressLint({"Override"})
    public float getRotation() {
        return 0.0f;
    }

    protected void onImageMatrixChanged() {
    }

    protected void onZoom(float f) {
    }

    protected void onZoomAnimationCompleted(float f) {
    }

    /* JADX INFO: Access modifiers changed from: protected */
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

    /* JADX INFO: Access modifiers changed from: protected */
    public void init(Context context, AttributeSet attributeSet, int i) {
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.mMinFlingVelocity = viewConfiguration.getScaledMinimumFlingVelocity();
        this.mMaxFlingVelocity = viewConfiguration.getScaledMaximumFlingVelocity();
        this.mDefaultAnimationDuration = getResources().getInteger(17694720);
        setScaleType(ScaleType.MATRIX);
    }

    public void clear() {
        setImageBitmap(null);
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

    protected void setMinScale(float f) {
        if (DEBUG) {
            Log.d("ImageViewTouchBase", "setMinZoom: " + f);
        }
        this.mMinZoom = f;
    }

    protected void setMaxScale(float f) {
        if (DEBUG) {
            Log.d("ImageViewTouchBase", "setMaxZoom: " + f);
        }
        this.mMaxZoom = f;
    }

    protected void onViewPortChanged(float f, float f2, float f3, float f4) {
        this.mViewPort.set(f, f2, f3, f4);
        this.mCenter.x = this.mViewPort.centerX();
        this.mCenter.y = this.mViewPort.centerY();
    }

    @Override // android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        float f;
        boolean z2;
        float f2;
        boolean z3;
        float f3;
        if (DEBUG) {
            Log.e("ImageViewTouchBase", "onLayout: " + z + ", bitmapChanged: " + this.mBitmapChanged + ", scaleChanged: " + this.mScaleTypeChanged);
        }
        float f4 = 0.0f;
        if (z) {
            this.mViewPortOld.set(this.mViewPort);
            onViewPortChanged(i, i2, i3, i4);
            f4 = this.mViewPort.width() - this.mViewPortOld.width();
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
                    f2 = getScale();
                } else {
                    this.mSuppMatrix.reset();
                    f2 = getDefaultScale(getDisplayType());
                }
                setImageMatrix(getImageViewMatrix());
                if (f2 != getScale()) {
                    if (DEBUG) {
                        Log.v("ImageViewTouchBase", "scale != getScale: " + f2 + " != " + getScale());
                    }
                    zoomTo(f2);
                }
            } else if (z) {
                if (!this.mMinZoomDefined) {
                    f3 = -1.0f;
                    this.mMinZoom = -1.0f;
                } else {
                    f3 = -1.0f;
                }
                if (!this.mMaxZoomDefined) {
                    this.mMaxZoom = f3;
                }
                setImageMatrix(getImageViewMatrix());
                postTranslate(-f4, -f);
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

    @Override // android.view.View
    protected void onConfigurationChanged(Configuration configuration) {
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

    public void resetDisplay() {
        this.mBitmapChanged = true;
        requestLayout();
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

    protected float getDefaultScale(DisplayType displayType) {
        if (displayType == DisplayType.FIT_TO_SCREEN) {
            return 1.0f;
        }
        if (displayType == DisplayType.FIT_IF_BIGGER) {
            return Math.min(1.0f, 1.0f / getScale(this.mBaseMatrix));
        }
        if (displayType == DisplayType.FIT_HEIGHT) {
            return getHeight() / (getYScale(this.mBaseMatrix) * this.mBitmapRect.height());
        }
        if (displayType == DisplayType.FIT_WIDTH) {
            return getWidth() / (getXScale(this.mBaseMatrix) * this.mBitmapRect.width());
        }
        return 1.0f / getScale(this.mBaseMatrix);
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i) {
        setImageDrawable(getContext().getResources().getDrawable(i));
    }

    @Override // android.widget.ImageView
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

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        setImageDrawable(drawable, null, -1.0f, -1.0f);
    }

    public void setImageDrawable(final Drawable drawable, final Matrix matrix, final float f, final float f2) {
        if (getWidth() <= 0) {
            this.mLayoutRunnable = new Runnable() { // from class: com.slzhibo.library.ui.view.widget.imagezoom.ImageViewTouchBase.1
                @Override // java.lang.Runnable
                public void run() {
                    ImageViewTouchBase.this.setImageDrawable(drawable, matrix, f, f2);
                }
            };
        } else {
            setImageDrawableInternal(drawable, matrix, f, f2);
        }
    }

    protected void setImageDrawableInternal(Drawable drawable, Matrix matrix, float f, float f2) {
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

    protected void updateDrawable(Drawable drawable) {
        if (drawable != null) {
            this.mBitmapRect.set(0.0f, 0.0f, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        } else {
            this.mBitmapRect.setEmpty();
        }
    }

    protected void onDrawableChanged(Drawable drawable) {
        if (DEBUG) {
            Log.i("ImageViewTouchBase", "onDrawableChanged");
            Log.v("ImageViewTouchBase", "scale: " + getScale() + ", minScale: " + getMinScale());
        }
        fireOnDrawableChangeListener(drawable);
    }

    protected void fireOnLayoutChangeListener(int i, int i2, int i3, int i4) {
        OnLayoutChangeListener onLayoutChangeListener = this.mOnLayoutChangeListener;
        if (onLayoutChangeListener != null) {
            onLayoutChangeListener.onLayoutChanged(true, i, i2, i3, i4);
        }
    }

    protected void fireOnDrawableChangeListener(Drawable drawable) {
        OnDrawableChangeListener onDrawableChangeListener = this.mDrawableChangeListener;
        if (onDrawableChangeListener != null) {
            onDrawableChangeListener.onDrawableChanged(drawable);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void onLayoutChanged(int i, int i2, int i3, int i4) {
        if (DEBUG) {
            Log.i("ImageViewTouchBase", "onLayoutChanged");
        }
        fireOnLayoutChangeListener(i, i2, i3, i4);
    }

    protected float computeMaxZoom() {
        if (getDrawable() == null) {
            return 1.0f;
        }
        float max = Math.max(this.mBitmapRect.width() / this.mViewPort.width(), this.mBitmapRect.height() / this.mViewPort.height()) * 4.0f;
        if (DEBUG) {
            Log.i("ImageViewTouchBase", "computeMaxZoom: " + max);
        }
        return max;
    }

    protected float computeMinZoom() {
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

    @Override // android.widget.ImageView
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

    protected void getProperBaseMatrix(Drawable drawable, Matrix matrix, RectF rectF) {
        float width = this.mBitmapRect.width();
        float height = this.mBitmapRect.height();
        matrix.reset();
        float min = Math.min(rectF.width() / width, rectF.height() / height);
        matrix.postScale(min, min);
        matrix.postTranslate(rectF.left, rectF.top);
        matrix.postTranslate((rectF.width() - (width * min)) / 2.0f, (rectF.height() - (height * min)) / 2.0f);
        printMatrix(matrix);
    }

    protected float getValue(Matrix matrix, int i) {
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

    protected RectF getBitmapRect(Matrix matrix) {
        getImageViewMatrix(matrix).mapRect(this.mBitmapRectTmp, this.mBitmapRect);
        return this.mBitmapRectTmp;
    }

    protected float getYScale(Matrix matrix) {
        return getValue(matrix, 4);
    }

    protected float getXScale(Matrix matrix) {
        return getValue(matrix, 0);
    }

    protected float getScale(Matrix matrix) {
        return getValue(matrix, 0);
    }

    public float getScale() {
        return getScale(this.mSuppMatrix);
    }

    public float getBaseScale() {
        return getScale(this.mBaseMatrix);
    }

    protected void center(boolean z, boolean z2) {
        if (getDrawable() != null) {
            RectF center = getCenter(this.mSuppMatrix, z, z2);
            if (center.left != 0.0f || center.top != 0.0f) {
                postTranslate(center.left, center.top);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0087, code lost:
        if (r7 < r8) goto L_0x0071;
     */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0058  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected RectF getCenter(Matrix r7, boolean r8, boolean r9) {
        /*
            r6 = this;
            android.graphics.drawable.Drawable r0 = r6.getDrawable()
            r1 = 0
            if (r0 != 0) goto L_0x000d
            android.graphics.RectF r7 = new android.graphics.RectF
            r7.<init>(r1, r1, r1, r1)
            return r7
        L_0x000d:
            android.graphics.RectF r0 = r6.mCenterRect
            r0.set(r1, r1, r1, r1)
            android.graphics.RectF r7 = r6.getBitmapRect(r7)
            float r0 = r7.height()
            float r2 = r7.width()
            r3 = 1073741824(0x40000000, float:2.0)
            if (r9 == 0) goto L_0x0055
            android.graphics.RectF r9 = r6.mViewPort
            float r9 = r9.height()
            int r9 = (r0 > r9 ? 1 : (r0 == r9 ? 0 : -1))
            if (r9 >= 0) goto L_0x003d
            android.graphics.RectF r9 = r6.mViewPort
            float r9 = r9.height()
            float r9 = r9 - r0
            float r9 = r9 / r3
            float r0 = r7.top
            android.graphics.RectF r4 = r6.mViewPort
            float r4 = r4.top
            float r0 = r0 - r4
            float r9 = r9 - r0
            goto L_0x0056
        L_0x003d:
            float r9 = r7.top
            android.graphics.RectF r0 = r6.mViewPort
            float r4 = r0.top
            int r5 = (r9 > r4 ? 1 : (r9 == r4 ? 0 : -1))
            if (r5 <= 0) goto L_0x004a
            float r9 = r9 - r4
            float r9 = -r9
            goto L_0x0056
        L_0x004a:
            float r9 = r7.bottom
            float r0 = r0.bottom
            int r4 = (r9 > r0 ? 1 : (r9 == r0 ? 0 : -1))
            if (r4 >= 0) goto L_0x0055
            float r9 = r0 - r9
            goto L_0x0056
        L_0x0055:
            r9 = 0
        L_0x0056:
            if (r8 == 0) goto L_0x008a
            android.graphics.RectF r8 = r6.mViewPort
            float r8 = r8.width()
            int r8 = (r2 > r8 ? 1 : (r2 == r8 ? 0 : -1))
            if (r8 >= 0) goto L_0x0074
            android.graphics.RectF r8 = r6.mViewPort
            float r8 = r8.width()
            float r8 = r8 - r2
            float r8 = r8 / r3
            float r7 = r7.left
            android.graphics.RectF r0 = r6.mViewPort
            float r0 = r0.left
            float r7 = r7 - r0
        L_0x0071:
            float r7 = r8 - r7
            goto L_0x008b
        L_0x0074:
            float r8 = r7.left
            android.graphics.RectF r0 = r6.mViewPort
            float r2 = r0.left
            int r3 = (r8 > r2 ? 1 : (r8 == r2 ? 0 : -1))
            if (r3 <= 0) goto L_0x0081
            float r8 = r8 - r2
            float r7 = -r8
            goto L_0x008b
        L_0x0081:
            float r7 = r7.right
            float r8 = r0.right
            int r0 = (r7 > r8 ? 1 : (r7 == r8 ? 0 : -1))
            if (r0 >= 0) goto L_0x008a
            goto L_0x0071
        L_0x008a:
            r7 = 0
        L_0x008b:
            android.graphics.RectF r8 = r6.mCenterRect
            r8.set(r7, r9, r1, r1)
            android.graphics.RectF r7 = r6.mCenterRect
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.ui.view.widget.imagezoom.ImageViewTouchBase.getCenter(android.graphics.Matrix, boolean, boolean):android.graphics.RectF");
    }

    protected void postTranslate(float f, float f2) {
        if (f != 0.0f || f2 != 0.0f) {
            this.mSuppMatrix.postTranslate(f, f2);
            setImageMatrix(getImageViewMatrix());
        }
    }

    protected void postScale(float f, float f2, float f3) {
        this.mSuppMatrix.postScale(f, f, f2, f3);
        setImageMatrix(getImageViewMatrix());
    }

    protected PointF getCenter() {
        return this.mCenter;
    }

    protected void zoomTo(float f) {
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

    /* JADX INFO: Access modifiers changed from: protected */
    public void zoomTo(float f, float f2, float f3) {
        if (f > getMaxScale()) {
            f = getMaxScale();
        }
        postScale(f / getScale(), f2, f3);
        onZoom(getScale());
        center(true, true);
    }

    public void scrollBy(float f, float f2) {
        panBy(f, f2);
    }

    protected void panBy(double d, double d2) {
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

    /* JADX INFO: Access modifiers changed from: protected */
    public void stopAllAnimations() {
        Animator animator = this.mCurrentAnimation;
        if (animator != null) {
            animator.cancel();
            this.mCurrentAnimation = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void scrollBy(float f, float f2, long j) {
        final ValueAnimator duration = ValueAnimator.ofFloat(0.0f, f).setDuration(j);
        final ValueAnimator duration2 = ValueAnimator.ofFloat(0.0f, f2).setDuration(j);
        stopAllAnimations();
        this.mCurrentAnimation = new AnimatorSet();
        ((AnimatorSet) this.mCurrentAnimation).playTogether(duration, duration2);
        this.mCurrentAnimation.setDuration(j);
        this.mCurrentAnimation.setInterpolator(new DecelerateInterpolator());
        this.mCurrentAnimation.start();
        duration2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.slzhibo.library.ui.view.widget.imagezoom.ImageViewTouchBase.2
            float oldValueX = 0.0f;
            float oldValueY = 0.0f;

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                float floatValue = ((Float) duration.getAnimatedValue()).floatValue();
                float floatValue2 = ((Float) duration2.getAnimatedValue()).floatValue();
                ImageViewTouchBase.this.panBy(floatValue - this.oldValueX, floatValue2 - this.oldValueY);
                this.oldValueX = floatValue;
                this.oldValueY = floatValue2;
                ImageViewTouchBase.this.postInvalidateOnAnimation();
            }
        });
        this.mCurrentAnimation.addListener(new Animator.AnimatorListener() { // from class: com.slzhibo.library.ui.view.widget.imagezoom.ImageViewTouchBase.3
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                ImageViewTouchBase imageViewTouchBase = ImageViewTouchBase.this;
                RectF center = imageViewTouchBase.getCenter(imageViewTouchBase.mSuppMatrix, true, true);
                if (center.left != 0.0f || center.top != 0.0f) {
                    ImageViewTouchBase.this.scrollBy(center.left, center.top);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: protected */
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
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.slzhibo.library.ui.view.widget.imagezoom.ImageViewTouchBase.4
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                ImageViewTouchBase.this.zoomTo(((Float) valueAnimator.getAnimatedValue()).floatValue(), f4, f5);
                ImageViewTouchBase.this.postInvalidateOnAnimation();
            }
        });
        ofFloat.start();
    }

    @Override // com.slzhibo.library.ui.view.widget.imagezoom.utils.IDisposable
    public void dispose() {
        clear();
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDraw(Canvas canvas) {
        if (getScaleType() == ScaleType.FIT_XY) {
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
