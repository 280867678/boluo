package com.slzhibo.library.ui.view.widget.smartrefreshlayout.header;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.PointF;
//import android.support.annotation.ColorInt;
//import android.support.annotation.NonNull;
//import android.support.v7.widget.helper.ItemTouchHelper;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.Animation;
import android.view.animation.Transformation;

import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;

import com.slzhibo.library.R;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.header.storehouse.StoreHouseBarItem;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.header.storehouse.StoreHousePath;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshHeader;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshKernel;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshLayout;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.internal.InternalAbstract;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.util.SmartUtil;
import java.util.ArrayList;
import java.util.List;

public class StoreHouseHeader extends InternalAbstract implements RefreshHeader {
    protected static final float mBarDarkAlpha = 0.4f;
    protected static final float mFromAlpha = 1.0f;
    protected static final float mInternalAnimationFactor = 0.7f;
    protected static final int mLoadingAniItemDuration = 400;
    protected static final float mToAlpha = 0.4f;
    protected AniController mAniController;
    protected int mBackgroundColor;
    protected int mDrawZoneHeight;
    protected int mDrawZoneWidth;
    protected int mDropHeight;
    protected boolean mEnableFadeAnimation;
    protected int mHorizontalRandomness;
    protected boolean mIsInLoading;
    public List<StoreHouseBarItem> mItemList;
    protected int mLineWidth;
    protected int mLoadingAniDuration;
    protected int mLoadingAniSegDuration;
    protected Matrix mMatrix;
    protected int mOffsetX;
    protected int mOffsetY;
    protected float mProgress;
    protected RefreshKernel mRefreshKernel;
    protected float mScale;
    protected int mTextColor;
    protected Transformation mTransformation;

    public StoreHouseHeader(Context context) {
        this(context, null);
    }

    public StoreHouseHeader(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.mItemList = new ArrayList();
        this.mScale = mFromAlpha;
        this.mLineWidth = -1;
        this.mDropHeight = -1;
        this.mHorizontalRandomness = -1;
        this.mProgress = 0.0f;
        this.mDrawZoneWidth = 0;
        this.mDrawZoneHeight = 0;
        this.mOffsetX = 0;
        this.mOffsetY = 0;
        this.mLoadingAniDuration = 1000;
        this.mLoadingAniSegDuration = 1000;
        this.mTextColor = -1;
        this.mBackgroundColor = 0;
        this.mIsInLoading = false;
        this.mEnableFadeAnimation = false;
        this.mMatrix = new Matrix();
        this.mAniController = new AniController();
        this.mTransformation = new Transformation();
        this.mLineWidth = SmartUtil.dp2px(mFromAlpha);
        this.mDropHeight = SmartUtil.dp2px(40.0f);
        this.mHorizontalRandomness = Resources.getSystem().getDisplayMetrics().widthPixels / 2;
        this.mBackgroundColor = -13421773;
        setTextColor(-3355444);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.Common_StoreHouseHeader);
        this.mLineWidth = obtainStyledAttributes.getDimensionPixelOffset(R.styleable.Common_StoreHouseHeader_common_shhLineWidth, this.mLineWidth);
        this.mDropHeight = obtainStyledAttributes.getDimensionPixelOffset(R.styleable.Common_StoreHouseHeader_common_shhDropHeight, this.mDropHeight);
        this.mEnableFadeAnimation = obtainStyledAttributes.getBoolean(R.styleable.Common_StoreHouseHeader_common_shhEnableFadeAnimation, this.mEnableFadeAnimation);
        if (obtainStyledAttributes.hasValue(R.styleable.Common_StoreHouseHeader_common_shhText)) {
            initWithString(obtainStyledAttributes.getString(R.styleable.Common_StoreHouseHeader_common_shhText));
        } else {
            initWithString("StoreHouse");
        }
        obtainStyledAttributes.recycle();
        setMinimumHeight(this.mDrawZoneHeight + SmartUtil.dp2px(40.0f));
    }

    /* access modifiers changed from: protected */
    public void onMeasure(int i, int i2) {
        super.setMeasuredDimension(View.resolveSize(super.getSuggestedMinimumWidth(), i), View.resolveSize(super.getSuggestedMinimumHeight(), i2));
        this.mOffsetX = (getMeasuredWidth() - this.mDrawZoneWidth) / 2;
        this.mOffsetY = (getMeasuredHeight() - this.mDrawZoneHeight) / 2;
        this.mDropHeight = getMeasuredHeight() / 2;
    }

    /* access modifiers changed from: protected */
    public void dispatchDraw(Canvas canvas) {
        int save = canvas.save();
        int size = this.mItemList.size();
        float f = isInEditMode() ? mFromAlpha : this.mProgress;
        for (int i = 0; i < size; i++) {
            canvas.save();
            StoreHouseBarItem storeHouseBarItem = this.mItemList.get(i);
            PointF pointF = storeHouseBarItem.midPoint;
            float f2 = ((float) this.mOffsetX) + pointF.x;
            float f3 = ((float) this.mOffsetY) + pointF.y;
            if (this.mIsInLoading) {
                storeHouseBarItem.getTransformation(getDrawingTime(), this.mTransformation);
                canvas.translate(f2, f3);
            } else {
                float f4 = 0.0f;
                if (f == 0.0f) {
                    storeHouseBarItem.resetPosition(this.mHorizontalRandomness);
                } else {
                    float f5 = (((float) i) * 0.3f) / ((float) size);
                    float f6 = 0.3f - f5;
                    if (f == mFromAlpha || f >= mFromAlpha - f6) {
                        canvas.translate(f2, f3);
                        storeHouseBarItem.setAlpha(0.4f);
                    } else {
                        if (f > f5) {
                            f4 = Math.min((float) mFromAlpha, (f - f5) / mInternalAnimationFactor);
                        }
                        float f7 = storeHouseBarItem.translationX;
                        float f8 = mFromAlpha - f4;
                        float f9 = f3 + (((float) (-this.mDropHeight)) * f8);
                        this.mMatrix.reset();
                        this.mMatrix.postRotate(360.0f * f4);
                        this.mMatrix.postScale(f4, f4);
                        this.mMatrix.postTranslate(f2 + (f7 * f8), f9);
                        storeHouseBarItem.setAlpha(f4 * 0.4f);
                        canvas.concat(this.mMatrix);
                    }
                }
            }
            storeHouseBarItem.draw(canvas);
            canvas.restore();
        }
        if (this.mIsInLoading) {
            invalidate();
        }
        canvas.restoreToCount(save);
        super.dispatchDraw(canvas);
    }

    public StoreHouseHeader setLoadingAniDuration(int i) {
        this.mLoadingAniDuration = i;
        this.mLoadingAniSegDuration = i;
        return this;
    }

    public StoreHouseHeader setLineWidth(int i) {
        this.mLineWidth = i;
        for (int i2 = 0; i2 < this.mItemList.size(); i2++) {
            this.mItemList.get(i2).setLineWidth(i);
        }
        return this;
    }

    public StoreHouseHeader setTextColor(@ColorInt int i) {
        this.mTextColor = i;
        for (int i2 = 0; i2 < this.mItemList.size(); i2++) {
            this.mItemList.get(i2).setColor(i);
        }
        return this;
    }

    public StoreHouseHeader setDropHeight(int i) {
        this.mDropHeight = i;
        return this;
    }

    public StoreHouseHeader initWithString(String str) {
        initWithString(str, 25);
        return this;
    }

    public StoreHouseHeader initWithString(String str, int i) {
        initWithPointList(StoreHousePath.getPath(str, ((float) i) * 0.01f, 14));
        return this;
    }

    public StoreHouseHeader initWithStringArray(int i) {
        String[] stringArray = getResources().getStringArray(i);
        ArrayList arrayList = new ArrayList();
        for (String str : stringArray) {
            String[] split = str.split(",");
            float[] fArr = new float[4];
            for (int i2 = 0; i2 < 4; i2++) {
                fArr[i2] = Float.parseFloat(split[i2]);
            }
            arrayList.add(fArr);
        }
        initWithPointList(arrayList);
        return this;
    }

    public StoreHouseHeader setScale(float f) {
        this.mScale = f;
        return this;
    }

    public StoreHouseHeader initWithPointList(List<float[]> list) {
        boolean z = this.mItemList.size() > 0;
        this.mItemList.clear();
        int i = 0;
        float f = 0.0f;
        float f2 = 0.0f;
        while (i < list.size()) {
            float[] fArr = list.get(i);
            PointF pointF = new PointF(((float) SmartUtil.dp2px(fArr[0])) * this.mScale, ((float) SmartUtil.dp2px(fArr[1])) * this.mScale);
            PointF pointF2 = new PointF(((float) SmartUtil.dp2px(fArr[2])) * this.mScale, ((float) SmartUtil.dp2px(fArr[3])) * this.mScale);
            float max = Math.max(Math.max(f, pointF.x), pointF2.x);
            float max2 = Math.max(Math.max(f2, pointF.y), pointF2.y);
            StoreHouseBarItem storeHouseBarItem = new StoreHouseBarItem(i, pointF, pointF2, this.mTextColor, this.mLineWidth);
            storeHouseBarItem.resetPosition(this.mHorizontalRandomness);
            this.mItemList.add(storeHouseBarItem);
            i++;
            f = max;
            f2 = max2;
        }
        this.mDrawZoneWidth = (int) Math.ceil((double) f);
        this.mDrawZoneHeight = (int) Math.ceil((double) f2);
        if (z) {
            requestLayout();
        }
        return this;
    }

    @Override // com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshInternal, com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.internal.InternalAbstract
    public void onInitialized(@NonNull RefreshKernel refreshKernel, int i, int i2) {
        this.mRefreshKernel = refreshKernel;
        this.mRefreshKernel.requestDrawBackgroundFor(this, this.mBackgroundColor);
    }

    @Override // com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshInternal, com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.internal.InternalAbstract
    public void onMoving(boolean z, float f, int i, int i2, int i3) {
        this.mProgress = f * 0.8f;
        invalidate();
    }

    @Override // com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshInternal, com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.internal.InternalAbstract
    public void onReleased(@NonNull RefreshLayout refreshLayout, int i, int i2) {
        this.mIsInLoading = true;
        this.mAniController.start();
        invalidate();
    }

    @Override // com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshInternal, com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.internal.InternalAbstract
    public int onFinish(@NonNull RefreshLayout refreshLayout, boolean z) {
        this.mIsInLoading = false;
        this.mAniController.stop();
        if (!z || !this.mEnableFadeAnimation) {
            for (int i = 0; i < this.mItemList.size(); i++) {
                this.mItemList.get(i).resetPosition(this.mHorizontalRandomness);
            }
            return 0;
        }
        startAnimation(new Animation() {
            /* class com.slzhibo.library.ui.view.widget.smartrefreshlayout.header.StoreHouseHeader.AnonymousClass1 */

            {
                super.setDuration(250);
                super.setInterpolator(new AccelerateInterpolator());
            }

            /* access modifiers changed from: protected */
            public void applyTransformation(float f, Transformation transformation) {
                StoreHouseHeader storeHouseHeader = StoreHouseHeader.this;
                storeHouseHeader.mProgress = StoreHouseHeader.mFromAlpha - f;
                storeHouseHeader.invalidate();
                if (f == StoreHouseHeader.mFromAlpha) {
                    for (int i = 0; i < StoreHouseHeader.this.mItemList.size(); i++) {
                        StoreHouseHeader.this.mItemList.get(i).resetPosition(StoreHouseHeader.this.mHorizontalRandomness);
                    }
                }
            }
        });
        return ItemTouchHelper.Callback.DEFAULT_SWIPE_ANIMATION_DURATION;
    }

    @Override // com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshInternal, com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.internal.InternalAbstract
    @Deprecated
    public void setPrimaryColors(@ColorInt int... iArr) {
        if (iArr.length > 0) {
            this.mBackgroundColor = iArr[0];
            RefreshKernel refreshKernel = this.mRefreshKernel;
            if (refreshKernel != null) {
                refreshKernel.requestDrawBackgroundFor(this, this.mBackgroundColor);
            }
            if (iArr.length > 1) {
                setTextColor(iArr[1]);
            }
        }
    }

    protected class AniController implements Runnable {
        int mCountPerSeg = 0;
        int mInterval = 0;
        boolean mRunning = true;
        int mSegCount = 0;
        int mTick = 0;

        protected AniController() {
        }

        /* access modifiers changed from: protected */
        public void start() {
            this.mRunning = true;
            this.mTick = 0;
            StoreHouseHeader storeHouseHeader = StoreHouseHeader.this;
            this.mInterval = storeHouseHeader.mLoadingAniDuration / storeHouseHeader.mItemList.size();
            StoreHouseHeader storeHouseHeader2 = StoreHouseHeader.this;
            this.mCountPerSeg = storeHouseHeader2.mLoadingAniSegDuration / this.mInterval;
            this.mSegCount = (storeHouseHeader2.mItemList.size() / this.mCountPerSeg) + 1;
            run();
        }

        public void run() {
            RefreshKernel refreshKernel;
            int i = this.mTick % this.mCountPerSeg;
            for (int i2 = 0; i2 < this.mSegCount; i2++) {
                int i3 = (this.mCountPerSeg * i2) + i;
                if (i3 <= this.mTick) {
                    StoreHouseBarItem storeHouseBarItem = StoreHouseHeader.this.mItemList.get(i3 % StoreHouseHeader.this.mItemList.size());
                    storeHouseBarItem.setFillAfter(false);
                    storeHouseBarItem.setFillEnabled(true);
                    storeHouseBarItem.setFillBefore(false);
                    storeHouseBarItem.setDuration(400);
                    storeHouseBarItem.start(StoreHouseHeader.mFromAlpha, 0.4f);
                }
            }
            this.mTick++;
            if (this.mRunning && (refreshKernel = StoreHouseHeader.this.mRefreshKernel) != null) {
                refreshKernel.getRefreshLayout().getLayout().postDelayed(this, (long) this.mInterval);
            }
        }

        /* access modifiers changed from: protected */
        public void stop() {
            this.mRunning = false;
            StoreHouseHeader.this.removeCallbacks(this);
        }
    }
}
