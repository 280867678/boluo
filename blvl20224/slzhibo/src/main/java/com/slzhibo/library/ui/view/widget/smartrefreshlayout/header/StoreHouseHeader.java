package com.slzhibo.library.ui.view.widget.smartrefreshlayout.header;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.support.annotation.ColorInt;
import android.support.annotation.NonNull;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.Animation;
import android.view.animation.Transformation;
import com.slzhibo.library.R$styleable;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.header.storehouse.StoreHouseBarItem;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.header.storehouse.StoreHousePath;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshHeader;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshKernel;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshLayout;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.internal.InternalAbstract;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.util.SmartUtil;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public class StoreHouseHeader extends InternalAbstract implements RefreshHeader {
    public static final float mBarDarkAlpha = 0.4f;
    public static final float mFromAlpha = 1.0f;
    public static final float mInternalAnimationFactor = 0.7f;
    public static final int mLoadingAniItemDuration = 400;
    public static final float mToAlpha = 0.4f;
    public AniController mAniController;
    public int mBackgroundColor;
    public int mDrawZoneHeight;
    public int mDrawZoneWidth;
    public int mDropHeight;
    public boolean mEnableFadeAnimation;
    public int mHorizontalRandomness;
    public boolean mIsInLoading;
    public List<StoreHouseBarItem> mItemList;
    public int mLineWidth;
    public int mLoadingAniDuration;
    public int mLoadingAniSegDuration;
    public Matrix mMatrix;
    public int mOffsetX;
    public int mOffsetY;
    public float mProgress;
    public RefreshKernel mRefreshKernel;
    public float mScale;
    public int mTextColor;
    public Transformation mTransformation;

    /* loaded from: classes2.dex */
    public class AniController implements Runnable {
        public int mTick = 0;
        public int mCountPerSeg = 0;
        public int mSegCount = 0;
        public int mInterval = 0;
        public boolean mRunning = true;

        public AniController() {
        }

        @Override // java.lang.Runnable
        public void run() {
            RefreshKernel refreshKernel;
            int i2 = this.mTick % this.mCountPerSeg;
            for (int i3 = 0; i3 < this.mSegCount; i3++) {
                int i4 = (this.mCountPerSeg * i3) + i2;
                if (i4 <= this.mTick) {
                    StoreHouseBarItem storeHouseBarItem = StoreHouseHeader.this.mItemList.get(i4 % StoreHouseHeader.this.mItemList.size());
                    storeHouseBarItem.setFillAfter(false);
                    storeHouseBarItem.setFillEnabled(true);
                    storeHouseBarItem.setFillBefore(false);
                    storeHouseBarItem.setDuration(400L);
                    storeHouseBarItem.start(1.0f, 0.4f);
                }
            }
            this.mTick++;
            if (this.mRunning && (refreshKernel = StoreHouseHeader.this.mRefreshKernel) != null) {
                refreshKernel.getRefreshLayout().getLayout().postDelayed(this, this.mInterval);
            }
        }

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

        public void stop() {
            this.mRunning = false;
            StoreHouseHeader.this.removeCallbacks(this);
        }
    }

    public StoreHouseHeader(Context context) {
        this(context, null);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        int save = canvas.save();
        int size = this.mItemList.size();
        float f2 = isInEditMode() ? 1.0f : this.mProgress;
        for (int i2 = 0; i2 < size; i2++) {
            canvas.save();
            StoreHouseBarItem storeHouseBarItem = this.mItemList.get(i2);
            PointF pointF = storeHouseBarItem.midPoint;
            float f3 = this.mOffsetX + pointF.x;
            float f4 = this.mOffsetY + pointF.y;
            if (this.mIsInLoading) {
                storeHouseBarItem.getTransformation(getDrawingTime(), this.mTransformation);
                canvas.translate(f3, f4);
            } else {
                float f5 = 0.0f;
                if (f2 == 0.0f) {
                    storeHouseBarItem.resetPosition(this.mHorizontalRandomness);
                } else {
                    float f6 = (i2 * 0.3f) / size;
                    float f7 = 0.3f - f6;
                    if (f2 == 1.0f || f2 >= 1.0f - f7) {
                        canvas.translate(f3, f4);
                        storeHouseBarItem.setAlpha(0.4f);
                    } else {
                        if (f2 > f6) {
                            f5 = Math.min(1.0f, (f2 - f6) / 0.7f);
                        }
                        float f8 = 1.0f - f5;
                        float f9 = f3 + (storeHouseBarItem.translationX * f8);
                        float f10 = f4 + ((-this.mDropHeight) * f8);
                        this.mMatrix.reset();
                        this.mMatrix.postRotate(360.0f * f5);
                        this.mMatrix.postScale(f5, f5);
                        this.mMatrix.postTranslate(f9, f10);
                        storeHouseBarItem.setAlpha(f5 * 0.4f);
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

    public StoreHouseHeader initWithPointList(List<float[]> list) {
        boolean z = this.mItemList.size() > 0;
        this.mItemList.clear();
        float f2 = 0.0f;
        float f3 = 0.0f;
        for (int i2 = 0; i2 < list.size(); i2++) {
            float[] fArr = list.get(i2);
            PointF pointF = new PointF(SmartUtil.dp2px(fArr[0]) * this.mScale, SmartUtil.dp2px(fArr[1]) * this.mScale);
            PointF pointF2 = new PointF(SmartUtil.dp2px(fArr[2]) * this.mScale, SmartUtil.dp2px(fArr[3]) * this.mScale);
            f2 = Math.max(Math.max(f2, pointF.x), pointF2.x);
            f3 = Math.max(Math.max(f3, pointF.y), pointF2.y);
            StoreHouseBarItem storeHouseBarItem = new StoreHouseBarItem(i2, pointF, pointF2, this.mTextColor, this.mLineWidth);
            storeHouseBarItem.resetPosition(this.mHorizontalRandomness);
            this.mItemList.add(storeHouseBarItem);
        }
        this.mDrawZoneWidth = (int) Math.ceil(f2);
        this.mDrawZoneHeight = (int) Math.ceil(f3);
        if (z) {
            requestLayout();
        }
        return this;
    }

    public StoreHouseHeader initWithString(String str) {
        initWithString(str, 25);
        return this;
    }

    public StoreHouseHeader initWithStringArray(int i2) {
        String[] stringArray = getResources().getStringArray(i2);
        ArrayList arrayList = new ArrayList();
        for (String str : stringArray) {
            String[] split = str.split(",");
            float[] fArr = new float[4];
            for (int i3 = 0; i3 < 4; i3++) {
                fArr[i3] = Float.parseFloat(split[i3]);
            }
            arrayList.add(fArr);
        }
        initWithPointList(arrayList);
        return this;
    }

    @Override // com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.internal.InternalAbstract, com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshInternal
    public int onFinish(@NonNull RefreshLayout refreshLayout, boolean z) {
        this.mIsInLoading = false;
        this.mAniController.stop();
        if (!z || !this.mEnableFadeAnimation) {
            for (int i2 = 0; i2 < this.mItemList.size(); i2++) {
                this.mItemList.get(i2).resetPosition(this.mHorizontalRandomness);
            }
            return 0;
        }
        startAnimation(new Animation() { // from class: com.slzhibo.library.ui.view.widget.smartrefreshlayout.header.StoreHouseHeader.1
            {
                super.setDuration(250L);
                super.setInterpolator(new AccelerateInterpolator());
            }

            @Override // android.view.animation.Animation
            public void applyTransformation(float f2, Transformation transformation) {
                StoreHouseHeader storeHouseHeader = StoreHouseHeader.this;
                storeHouseHeader.mProgress = 1.0f - f2;
                storeHouseHeader.invalidate();
                if (f2 == 1.0f) {
                    for (int i3 = 0; i3 < StoreHouseHeader.this.mItemList.size(); i3++) {
                        StoreHouseHeader.this.mItemList.get(i3).resetPosition(StoreHouseHeader.this.mHorizontalRandomness);
                    }
                }
            }
        });
        return 250;
    }

    @Override // com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.internal.InternalAbstract, com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshInternal
    public void onInitialized(@NonNull RefreshKernel refreshKernel, int i2, int i3) {
        this.mRefreshKernel = refreshKernel;
        this.mRefreshKernel.requestDrawBackgroundFor(this, this.mBackgroundColor);
    }

    @Override // android.widget.RelativeLayout, android.view.View
    public void onMeasure(int i2, int i3) {
        super.setMeasuredDimension(View.resolveSize(super.getSuggestedMinimumWidth(), i2), View.resolveSize(super.getSuggestedMinimumHeight(), i3));
        this.mOffsetX = (getMeasuredWidth() - this.mDrawZoneWidth) / 2;
        this.mOffsetY = (getMeasuredHeight() - this.mDrawZoneHeight) / 2;
        this.mDropHeight = getMeasuredHeight() / 2;
    }

    @Override // com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.internal.InternalAbstract, com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshInternal
    public void onMoving(boolean z, float f2, int i2, int i3, int i4) {
        this.mProgress = f2 * 0.8f;
        invalidate();
    }

    @Override // com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.internal.InternalAbstract, com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshInternal
    public void onReleased(@NonNull RefreshLayout refreshLayout, int i2, int i3) {
        this.mIsInLoading = true;
        this.mAniController.start();
        invalidate();
    }

    public StoreHouseHeader setDropHeight(int i2) {
        this.mDropHeight = i2;
        return this;
    }

    public StoreHouseHeader setLineWidth(int i2) {
        this.mLineWidth = i2;
        for (int i3 = 0; i3 < this.mItemList.size(); i3++) {
            this.mItemList.get(i3).setLineWidth(i2);
        }
        return this;
    }

    public StoreHouseHeader setLoadingAniDuration(int i2) {
        this.mLoadingAniDuration = i2;
        this.mLoadingAniSegDuration = i2;
        return this;
    }

    @Override // com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.internal.InternalAbstract, com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshInternal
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

    public StoreHouseHeader setScale(float f2) {
        this.mScale = f2;
        return this;
    }

    public StoreHouseHeader setTextColor(@ColorInt int i2) {
        this.mTextColor = i2;
        for (int i3 = 0; i3 < this.mItemList.size(); i3++) {
            this.mItemList.get(i3).setColor(i2);
        }
        return this;
    }

    public StoreHouseHeader(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.mItemList = new ArrayList();
        this.mScale = 1.0f;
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
        this.mLineWidth = SmartUtil.dp2px(1.0f);
        this.mDropHeight = SmartUtil.dp2px(40.0f);
        this.mHorizontalRandomness = Resources.getSystem().getDisplayMetrics().widthPixels / 2;
        this.mBackgroundColor = -13421773;
        setTextColor(-3355444);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.Common_StoreHouseHeader);
        this.mLineWidth = obtainStyledAttributes.getDimensionPixelOffset(R$styleable.Common_StoreHouseHeader_common_shhLineWidth, this.mLineWidth);
        this.mDropHeight = obtainStyledAttributes.getDimensionPixelOffset(R$styleable.Common_StoreHouseHeader_common_shhDropHeight, this.mDropHeight);
        this.mEnableFadeAnimation = obtainStyledAttributes.getBoolean(R$styleable.Common_StoreHouseHeader_common_shhEnableFadeAnimation, this.mEnableFadeAnimation);
        if (obtainStyledAttributes.hasValue(R$styleable.Common_StoreHouseHeader_common_shhText)) {
            initWithString(obtainStyledAttributes.getString(R$styleable.Common_StoreHouseHeader_common_shhText));
        } else {
            initWithString("StoreHouse");
        }
        obtainStyledAttributes.recycle();
        setMinimumHeight(this.mDrawZoneHeight + SmartUtil.dp2px(40.0f));
    }

    public StoreHouseHeader initWithString(String str, int i2) {
        initWithPointList(StoreHousePath.getPath(str, i2 * 0.01f, 14));
        return this;
    }
}
