package com.slzhibo.library.ui.view.widget.smartrefreshlayout.header;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.animation.AccelerateInterpolator;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.graphics.ColorUtils;
import com.slzhibo.library.R;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.header.internal.pathview.PathsDrawable;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshHeader;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshKernel;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshLayout;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.constant.RefreshState;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.constant.SpinnerStyle;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.internal.InternalAbstract;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.util.SmartUtil;

/* loaded from: classes11.dex */
public class DropBoxHeader extends InternalAbstract implements RefreshHeader {
    protected int mAccentColor;
    protected int mBackgroundColor;
    protected BoxBody mBoxBody;
    protected Drawable mDrawable1;
    protected Drawable mDrawable2;
    protected Drawable mDrawable3;
    protected ValueAnimator mDropOutAnimator;
    protected boolean mDropOutOverFlow;
    protected float mDropOutPercent;
    protected int mHeaderHeight;
    protected int mHeight;
    protected RefreshKernel mKernel;
    protected Paint mPaint;
    protected Path mPath;
    protected ValueAnimator mReboundAnimator;
    protected float mReboundPercent;
    protected RefreshState mState;
    protected static String[] drawable1Paths = {"M3 2h18v20h-18z", "m4,1c-1.105,0 -2,0.895 -2,2v3,11 3,1c0,1.105 0.895,2 2,2h2,12 2c1.105,0 2,-0.895 2,-2v-1,-3 -11,-3c0,-1.105 -0.895,-2 -2,-2h-2,-12 -2zM3.5,3h1c0.276,0 0.5,0.224 0.5,0.5v1c0,0.276 -0.224,0.5 -0.5,0.5h-1c-0.276,0 -0.5,-0.224 -0.5,-0.5v-1c0,-0.276 0.224,-0.5 0.5,-0.5zM19.5,3h1c0.276,0 0.5,0.224 0.5,0.5v1c0,0.276 -0.224,0.5 -0.5,0.5h-1c-0.276,0 -0.5,-0.224 -0.5,-0.5v-1c0,-0.276 0.224,-0.5 0.5,-0.5zM3.5,6h1c0.276,0 0.5,0.224 0.5,0.5v1c0,0.276 -0.224,0.5 -0.5,0.5h-1c-0.276,0 -0.5,-0.224 -0.5,-0.5v-1c0,-0.276 0.224,-0.5 0.5,-0.5zM19.5,6h1c0.276,0 0.5,0.224 0.5,0.5v1c0,0.276 -0.224,0.5 -0.5,0.5h-1c-0.276,0 -0.5,-0.224 -0.5,-0.5v-1c0,-0.276 0.224,-0.5 0.5,-0.5zM3.5,9h1c0.276,0 0.5,0.224 0.5,0.5v1c0,0.276 -0.224,0.5 -0.5,0.5h-1c-0.276,0 -0.5,-0.224 -0.5,-0.5v-1c0,-0.276 0.224,-0.5 0.5,-0.5zM19.5,9h1c0.276,0 0.5,0.224 0.5,0.5v1c0,0.276 -0.224,0.5 -0.5,0.5h-1c-0.276,0 -0.5,-0.224 -0.5,-0.5v-1c0,-0.276 0.224,-0.5 0.5,-0.5zM3.5,12h1c0.276,0 0.5,0.224 0.5,0.5v1c0,0.276 -0.224,0.5 -0.5,0.5h-1c-0.276,0 -0.5,-0.224 -0.5,-0.5v-1c0,-0.276 0.224,-0.5 0.5,-0.5zM19.5,12h1c0.276,0 0.5,0.224 0.5,0.5v1c0,0.276 -0.224,0.5 -0.5,0.5h-1c-0.276,0 -0.5,-0.224 -0.5,-0.5v-1c0,-0.276 0.224,-0.5 0.5,-0.5zM3.5,15h1c0.276,0 0.5,0.224 0.5,0.5v1c0,0.276 -0.224,0.5 -0.5,0.5h-1c-0.276,0 -0.5,-0.224 -0.5,-0.5v-1c0,-0.276 0.224,-0.5 0.5,-0.5zM19.5,15h1c0.276,0 0.5,0.224 0.5,0.5v1c0,0.276 -0.224,0.5 -0.5,0.5h-1c-0.276,0 -0.5,-0.224 -0.5,-0.5v-1c0,-0.276 0.224,-0.5 0.5,-0.5zM3.5,18h1c0.276,0 0.5,0.224 0.5,0.5v1c0,0.276 -0.224,0.5 -0.5,0.5h-1c-0.276,0 -0.5,-0.224 -0.5,-0.5v-1c0,-0.276 0.224,-0.5 0.5,-0.5zM19.5,18h1c0.276,0 0.5,0.224 0.5,0.5v1c0,0.276 -0.224,0.5 -0.5,0.5h-1c-0.276,0 -0.5,-0.224 -0.5,-0.5v-1c0,-0.276 0.224,-0.5 0.5,-0.5z"};
    protected static int[] drawable1Colors = {-1249039, -245496};
    protected static String[] drawable2Paths = {"M49,16.5l-14,-14l-27,0l0,53l41,0z", "m16,23.5h25c0.55,0 1,-0.45 1,-1 0,-0.55 -0.45,-1 -1,-1L16,21.5c-0.55,0 -1,0.45 -1,1 0,0.55 0.45,1 1,1z", "m16,15.5h10c0.55,0 1,-0.45 1,-1 0,-0.55 -0.45,-1 -1,-1L16,13.5c-0.55,0 -1,0.45 -1,1 0,0.55 0.45,1 1,1z", "M41,29.5L16,29.5c-0.55,0 -1,0.45 -1,1 0,0.55 0.45,1 1,1h25c0.55,0 1,-0.45 1,-1 0,-0.55 -0.45,-1 -1,-1z", "M41,37.5L16,37.5c-0.55,0 -1,0.45 -1,1 0,0.55 0.45,1 1,1h25c0.55,0 1,-0.45 1,-1 0,-0.55 -0.45,-1 -1,-1z", "M41,45.5L16,45.5c-0.55,0 -1,0.45 -1,1 0,0.55 0.45,1 1,1h25c0.55,0 1,-0.45 1,-1 0,-0.55 -0.45,-1 -1,-1z", "M49,16.5l-14,-14l0,14z"};
    protected static int[] drawable2Colors = {-76695, -2773417};
    protected static String[] drawable3Paths = {"M6.021,2.188L6.021,11.362C5.46,11.327 4.843,11.414 4.229,11.663C2.624,12.312 1.696,13.729 2.155,14.825C2.62,15.924 4.294,16.284 5.898,15.634C7.131,15.134 7.856,14.184 7.965,13.272L7.958,4.387L15.02,3.028L15.02,9.406C14.422,9.343 13.746,9.432 13.076,9.703C11.471,10.353 10.544,11.77 11.004,12.866C11.467,13.964 13.141,14.325 14.746,13.675C15.979,13.174 16.836,12.224 16.947,11.313L16.958,0.002L6.021,2.188L6.021,2.188Z"};
    protected static int[] drawable3Colors = {-6760607};

    public DropBoxHeader(Context context) {
        this(context, null);
    }

    public DropBoxHeader(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.mPath = new Path();
        this.mPaint = new Paint();
        this.mBoxBody = new BoxBody();
        this.mPaint.setAntiAlias(true);
        this.mAccentColor = -9524737;
        this.mBackgroundColor = -14141883;
        setMinimumHeight(SmartUtil.dp2px(150.0f));
        this.mSpinnerStyle = SpinnerStyle.FixedBehind;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.Common_DropBoxHeader);
        if (obtainStyledAttributes.hasValue(R.styleable.Common_DropBoxHeader_common_dhDrawable1)) {
            this.mDrawable1 = obtainStyledAttributes.getDrawable(R.styleable.Common_DropBoxHeader_common_dhDrawable1);
        } else {
            PathsDrawable pathsDrawable = new PathsDrawable();
            pathsDrawable.parserColors(drawable1Colors);
            if (!pathsDrawable.parserPaths(drawable1Paths)) {
                pathsDrawable.declareOriginal(2, 1, 20, 22);
            }
            this.mDrawable1 = pathsDrawable;
        }
        if (obtainStyledAttributes.hasValue(R.styleable.Common_DropBoxHeader_common_dhDrawable2)) {
            this.mDrawable2 = obtainStyledAttributes.getDrawable(R.styleable.Common_DropBoxHeader_common_dhDrawable2);
        } else {
            PathsDrawable pathsDrawable2 = new PathsDrawable();
            pathsDrawable2.parserColors(drawable2Colors);
            if (!pathsDrawable2.parserPaths(drawable2Paths)) {
                pathsDrawable2.declareOriginal(8, 3, 41, 53);
            }
            this.mDrawable2 = pathsDrawable2;
        }
        if (obtainStyledAttributes.hasValue(R.styleable.Common_DropBoxHeader_common_dhDrawable3)) {
            this.mDrawable3 = obtainStyledAttributes.getDrawable(R.styleable.Common_DropBoxHeader_common_dhDrawable3);
        } else {
            PathsDrawable pathsDrawable3 = new PathsDrawable();
            pathsDrawable3.parserColors(drawable3Colors);
            if (!pathsDrawable3.parserPaths(drawable3Paths)) {
                pathsDrawable3.declareOriginal(2, 0, 15, 16);
            }
            this.mDrawable3 = pathsDrawable3;
        }
        obtainStyledAttributes.recycle();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        AccelerateInterpolator accelerateInterpolator = new AccelerateInterpolator();
        this.mReboundAnimator = ValueAnimator.ofFloat(0.0f, 1.0f, 0.0f);
        this.mReboundAnimator.setInterpolator(accelerateInterpolator);
        this.mReboundAnimator.setDuration(300L);
        this.mReboundAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.slzhibo.library.ui.view.widget.smartrefreshlayout.header.DropBoxHeader.1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                DropBoxHeader dropBoxHeader = DropBoxHeader.this;
                dropBoxHeader.mReboundPercent = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                dropBoxHeader.invalidate();
            }
        });
        this.mReboundAnimator.addListener(new AnimatorListenerAdapter() { // from class: com.slzhibo.library.ui.view.widget.smartrefreshlayout.header.DropBoxHeader.2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                DropBoxHeader dropBoxHeader = DropBoxHeader.this;
                if (dropBoxHeader.mState == RefreshState.Refreshing) {
                    ValueAnimator valueAnimator = dropBoxHeader.mDropOutAnimator;
                    if (valueAnimator != null) {
                        valueAnimator.start();
                        return;
                    }
                    return;
                }
                dropBoxHeader.mDropOutPercent = 0.0f;
            }
        });
        this.mDropOutAnimator = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.mDropOutAnimator.setInterpolator(accelerateInterpolator);
        this.mDropOutAnimator.setDuration(300L);
        this.mDropOutAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.slzhibo.library.ui.view.widget.smartrefreshlayout.header.DropBoxHeader.3
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                DropBoxHeader dropBoxHeader = DropBoxHeader.this;
                float f = dropBoxHeader.mDropOutPercent;
                if (f < 1.0f || f >= 3.0f) {
                    DropBoxHeader.this.mDropOutPercent = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                } else if (f < 2.0f) {
                    dropBoxHeader.mDropOutPercent = ((Float) valueAnimator.getAnimatedValue()).floatValue() + 1.0f;
                } else if (f < 3.0f) {
                    dropBoxHeader.mDropOutPercent = ((Float) valueAnimator.getAnimatedValue()).floatValue() + 2.0f;
                    DropBoxHeader dropBoxHeader2 = DropBoxHeader.this;
                    if (dropBoxHeader2.mDropOutPercent == 3.0f) {
                        dropBoxHeader2.mDropOutOverFlow = true;
                    }
                }
                DropBoxHeader.this.invalidate();
            }
        });
        this.mDropOutAnimator.addListener(new AnimatorListenerAdapter() { // from class: com.slzhibo.library.ui.view.widget.smartrefreshlayout.header.DropBoxHeader.4
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                ValueAnimator valueAnimator = DropBoxHeader.this.mReboundAnimator;
                if (valueAnimator != null) {
                    valueAnimator.start();
                }
            }
        });
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ValueAnimator valueAnimator = this.mReboundAnimator;
        if (valueAnimator != null) {
            valueAnimator.removeAllUpdateListeners();
            this.mReboundAnimator.removeAllListeners();
            this.mReboundAnimator = null;
        }
        ValueAnimator valueAnimator2 = this.mDropOutAnimator;
        if (valueAnimator2 != null) {
            valueAnimator2.removeAllUpdateListeners();
            this.mDropOutAnimator.removeAllListeners();
            this.mDropOutAnimator = null;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        int width = getWidth();
        int i = this.mHeight;
        int generateSideLength = generateSideLength();
        RefreshKernel refreshKernel = this.mKernel;
        boolean z = refreshKernel != null && equals(refreshKernel.getRefreshLayout().getRefreshFooter());
        if (z) {
            canvas.save();
            canvas.translate(0.0f, getHeight() - this.mHeight);
        }
        BoxBody generateBoxBody = generateBoxBody(width, i, generateSideLength);
        this.mPaint.setColor(ColorUtils.setAlphaComponent(this.mAccentColor, 150));
        canvas.drawPath(generateBoxBodyPath(generateBoxBody), this.mPaint);
        this.mPaint.setColor(this.mAccentColor);
        canvas.drawPath(generateBoxCoverPath(generateBoxBody), this.mPaint);
        if (isInEditMode()) {
            this.mDropOutPercent = 2.5f;
        }
        if (this.mDropOutPercent > 0.0f) {
            canvas.clipPath(generateClipPath(generateBoxBody, width));
            float min = Math.min(this.mDropOutPercent, 1.0f);
            Rect bounds = this.mDrawable1.getBounds();
            int i2 = width / 2;
            bounds.offsetTo(i2 - (bounds.width() / 2), ((int) (((generateBoxBody.boxCenterY - (bounds.height() / 2)) + bounds.height()) * min)) - bounds.height());
            this.mDrawable1.draw(canvas);
            float min2 = Math.min(Math.max(this.mDropOutPercent - 1.0f, 0.0f), 1.0f);
            Rect bounds2 = this.mDrawable2.getBounds();
            bounds2.offsetTo(i2 - (bounds2.width() / 2), ((int) (((generateBoxBody.boxCenterY - (bounds2.height() / 2)) + bounds2.height()) * min2)) - bounds2.height());
            this.mDrawable2.draw(canvas);
            float min3 = Math.min(Math.max(this.mDropOutPercent - 2.0f, 0.0f), 1.0f);
            Rect bounds3 = this.mDrawable3.getBounds();
            bounds3.offsetTo(i2 - (bounds3.width() / 2), ((int) (((generateBoxBody.boxCenterY - (bounds3.height() / 2)) + bounds3.height()) * min3)) - bounds3.height());
            this.mDrawable3.draw(canvas);
            if (this.mDropOutOverFlow) {
                bounds.offsetTo(i2 - (bounds.width() / 2), generateBoxBody.boxCenterY - (bounds.height() / 2));
                this.mDrawable1.draw(canvas);
                bounds2.offsetTo(i2 - (bounds2.width() / 2), generateBoxBody.boxCenterY - (bounds2.height() / 2));
                this.mDrawable2.draw(canvas);
                bounds3.offsetTo(i2 - (bounds3.width() / 2), generateBoxBody.boxCenterY - (bounds3.height() / 2));
                this.mDrawable3.draw(canvas);
            }
        }
        if (z) {
            canvas.restore();
        }
        super.dispatchDraw(canvas);
    }

    protected int generateSideLength() {
        return this.mHeaderHeight / 5;
    }

    @NonNull
    protected Path generateClipPath(BoxBody boxBody, int i) {
        this.mPath.reset();
        this.mPath.lineTo(0.0f, boxBody.boxCenterTop);
        this.mPath.lineTo(boxBody.boxLeft, boxBody.boxCenterTop);
        this.mPath.lineTo(boxBody.boxCenterX, boxBody.boxCenterY);
        this.mPath.lineTo(boxBody.boxRight, boxBody.boxCenterTop);
        float f = i;
        this.mPath.lineTo(f, boxBody.boxCenterTop);
        this.mPath.lineTo(f, 0.0f);
        this.mPath.close();
        return this.mPath;
    }

    @NonNull
    protected BoxBody generateBoxBody(int i, int i2, int i3) {
        return this.mBoxBody.measure(i, i2, i3, i3 / 2);
    }

    @NonNull
    protected Path generateBoxCoverPath(BoxBody boxBody) {
        this.mPath.reset();
        double d = this.mReboundPercent;
        Double.isNaN(d);
        double d2 = d * 1.2566370614359172d;
        float f = ((boxBody.boxCenterX - boxBody.boxLeft) * 4) / 5;
        double d3 = 1.0471975511965976d - (d2 / 2.0d);
        float sin = ((float) Math.sin(d3)) * f;
        float cos = ((float) Math.cos(d3)) * f;
        this.mPath.moveTo(boxBody.boxLeft, boxBody.boxCenterTop);
        this.mPath.lineTo(boxBody.boxCenterX, boxBody.boxTop);
        this.mPath.lineTo(boxBody.boxCenterX - sin, boxBody.boxTop - cos);
        this.mPath.lineTo(boxBody.boxLeft - sin, boxBody.boxCenterTop - cos);
        this.mPath.close();
        double d4 = d2 + 1.0471975511965976d;
        float sin2 = ((float) Math.sin(d4)) * f;
        float cos2 = ((float) Math.cos(d4)) * f;
        this.mPath.moveTo(boxBody.boxLeft, boxBody.boxCenterTop);
        this.mPath.lineTo(boxBody.boxCenterX, (boxBody.boxBottom + boxBody.boxTop) / 2.0f);
        this.mPath.lineTo(boxBody.boxCenterX - sin2, ((boxBody.boxBottom + boxBody.boxTop) / 2.0f) + cos2);
        this.mPath.lineTo(boxBody.boxLeft - sin2, boxBody.boxCenterTop + cos2);
        this.mPath.close();
        float sin3 = ((float) Math.sin(d3)) * f;
        float cos3 = ((float) Math.cos(d3)) * f;
        this.mPath.moveTo(boxBody.boxRight, boxBody.boxCenterTop);
        this.mPath.lineTo(boxBody.boxCenterX, boxBody.boxTop);
        this.mPath.lineTo(boxBody.boxCenterX + sin3, boxBody.boxTop - cos3);
        this.mPath.lineTo(boxBody.boxRight + sin3, boxBody.boxCenterTop - cos3);
        this.mPath.close();
        float sin4 = ((float) Math.sin(d4)) * f;
        float cos4 = f * ((float) Math.cos(d4));
        this.mPath.moveTo(boxBody.boxRight, boxBody.boxCenterTop);
        this.mPath.lineTo(boxBody.boxCenterX, (boxBody.boxBottom + boxBody.boxTop) / 2.0f);
        this.mPath.lineTo(boxBody.boxCenterX + sin4, ((boxBody.boxBottom + boxBody.boxTop) / 2.0f) + cos4);
        this.mPath.lineTo(boxBody.boxRight + sin4, boxBody.boxCenterTop + cos4);
        this.mPath.close();
        return this.mPath;
    }

    @NonNull
    protected Path generateBoxBodyPath(BoxBody boxBody) {
        this.mPath.reset();
        this.mPath.moveTo(boxBody.boxLeft, boxBody.boxCenterBottom);
        this.mPath.lineTo(boxBody.boxCenterX, boxBody.boxBottom);
        this.mPath.lineTo(boxBody.boxRight, boxBody.boxCenterBottom);
        Path path = this.mPath;
        int i = boxBody.boxRight;
        path.quadTo(i + ((boxBody.boxSideLength / 2.0f) * this.mReboundPercent), boxBody.boxCenterY, i, boxBody.boxCenterTop);
        this.mPath.lineTo(boxBody.boxCenterX, boxBody.boxTop);
        this.mPath.lineTo(boxBody.boxLeft, boxBody.boxCenterTop);
        Path path2 = this.mPath;
        int i2 = boxBody.boxLeft;
        path2.quadTo(i2 - ((boxBody.boxSideLength / 2.0f) * this.mReboundPercent), boxBody.boxCenterY, i2, boxBody.boxCenterBottom);
        this.mPath.close();
        return this.mPath;
    }

    @Override // com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.internal.InternalAbstract, com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshInternal
    public void onInitialized(@NonNull RefreshKernel refreshKernel, int i, int i2) {
        this.mKernel = refreshKernel;
        this.mHeaderHeight = i;
        refreshKernel.requestDrawBackgroundFor(this, this.mBackgroundColor);
        int generateSideLength = generateSideLength();
        this.mDrawable1.setBounds(0, 0, generateSideLength, generateSideLength);
        this.mDrawable2.setBounds(0, 0, generateSideLength, generateSideLength);
        this.mDrawable3.setBounds(0, 0, generateSideLength, generateSideLength);
    }

    @Override // com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.internal.InternalAbstract, com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshInternal
    public void onMoving(boolean z, float f, int i, int i2, int i3) {
        this.mHeight = i;
        if (!z || this.mState != RefreshState.Refreshing) {
            this.mReboundPercent = (Math.max(0, i - i2) * 1.0f) / i3;
        }
        invalidate();
    }

    @Override // com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.internal.InternalAbstract, com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.listener.OnStateChangedListener
    public void onStateChanged(@NonNull RefreshLayout refreshLayout, @NonNull RefreshState refreshState, @NonNull RefreshState refreshState2) {
        this.mState = refreshState2;
        if (refreshState2 == RefreshState.None) {
            this.mDropOutOverFlow = false;
        }
    }

    @Override // com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.internal.InternalAbstract, com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshInternal
    @Deprecated
    public void setPrimaryColors(@ColorInt int... iArr) {
        if (iArr.length > 0) {
            this.mBackgroundColor = iArr[0];
            RefreshKernel refreshKernel = this.mKernel;
            if (refreshKernel != null) {
                refreshKernel.requestDrawBackgroundFor(this, this.mBackgroundColor);
            }
            if (iArr.length > 1) {
                this.mAccentColor = iArr[1];
            }
        }
    }

    @Override // com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.internal.InternalAbstract, com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshInternal
    public void onStartAnimator(@NonNull RefreshLayout refreshLayout, int i, int i2) {
        ValueAnimator valueAnimator = this.mDropOutAnimator;
        if (valueAnimator != null) {
            valueAnimator.start();
        }
    }

    @Override // com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.internal.InternalAbstract, com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshInternal
    public int onFinish(@NonNull RefreshLayout refreshLayout, boolean z) {
        this.mDropOutPercent = 0.0f;
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* loaded from: classes11.dex */
    public static class BoxBody {
        int boxBottom;
        int boxCenterBottom;
        int boxCenterTop;
        int boxCenterX;
        int boxCenterY;
        int boxLeft;
        int boxRight;
        int boxSideLength;
        int boxTop;

        protected BoxBody() {
        }

        BoxBody measure(int i, int i2, int i3, int i4) {
            this.boxSideLength = i3;
            this.boxCenterX = i / 2;
            this.boxBottom = i2 - i4;
            this.boxTop = this.boxBottom - (i3 * 2);
            int i5 = this.boxCenterX;
            double d = i3;
            double sin = Math.sin(1.0471975511965976d);
            Double.isNaN(d);
            this.boxLeft = i5 - ((int) (d * sin));
            int i6 = i3 / 2;
            this.boxCenterTop = this.boxTop + i6;
            int i7 = this.boxBottom;
            this.boxCenterBottom = i7 - i6;
            this.boxRight = i - this.boxLeft;
            this.boxCenterY = i7 - i3;
            return this;
        }
    }
}
