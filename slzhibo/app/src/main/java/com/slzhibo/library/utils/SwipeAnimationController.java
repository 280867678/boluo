package com.slzhibo.library.utils;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.animation.AnticipateOvershootInterpolator;
import android.view.animation.LayoutAnimationController;
import android.widget.RelativeLayout;
import com.slzhibo.library.R;

/* loaded from: classes12.dex */
public class SwipeAnimationController {
    private static final String TAG = "SwipeAnimationController";
    private Animation animation;
    private LayoutAnimationController controller;
    private Context mContext;
    private float mInitX;
    private float mInitY;
    private float mScreenwidth;
    private float mTouchSlop;
    private ViewGroup mViewGroup;
    private boolean isMoving = false;
    private ValueAnimator valueAnimator = new ValueAnimator();

    public SwipeAnimationController(Context context, ViewGroup viewGroup) {
        this.mContext = context;
        this.mViewGroup = viewGroup;
        this.mScreenwidth = context.getResources().getDisplayMetrics().widthPixels;
        this.mTouchSlop = ViewConfiguration.get(context).getScaledTouchSlop();
        this.valueAnimator.setInterpolator(new AnticipateOvershootInterpolator());
        this.valueAnimator.setDuration(200L);
        this.valueAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.slzhibo.library.utils.SwipeAnimationController.1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                SwipeAnimationController.this.mViewGroup.setTranslationX(((Integer) valueAnimator.getAnimatedValue()).intValue());
            }
        });
        this.animation = AnimationUtils.loadAnimation(this.mContext, R.anim.fq_anim_slice_in_right);
        this.animation.setDuration(150L);
        this.animation.setInterpolator(new AccelerateDecelerateInterpolator());
        this.controller = new LayoutAnimationController(this.animation);
        this.controller.setOrder(1);
    }

    public void setAnimationView(RelativeLayout relativeLayout) {
        this.mViewGroup = relativeLayout;
    }

    public boolean isMoving() {
        return this.isMoving;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x001b, code lost:
        if (r3 != 3) goto L_0x00f3;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean processEvent(android.view.MotionEvent r8) {
        /*
            Method dump skipped, instructions count: 244
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.utils.SwipeAnimationController.processEvent(android.view.MotionEvent):boolean");
    }

    public void resetClearScreen() {
        if (this.mViewGroup.getTranslationX() < 0.0f) {
            this.mViewGroup.setLayoutAnimation(null);
            this.mViewGroup.setTranslationX((int) this.mScreenwidth);
            this.mViewGroup.setLayoutAnimation(this.controller);
            this.mViewGroup.startLayoutAnimation();
            this.mViewGroup.setTranslationX(0.0f);
            this.isMoving = false;
            this.mInitX = 0.0f;
            this.mInitY = 0.0f;
        }
    }

    public void onDestroy() {
        ValueAnimator valueAnimator = this.valueAnimator;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.valueAnimator.removeAllUpdateListeners();
        }
        Animation animation = this.animation;
        if (animation != null) {
            animation.cancel();
        }
    }
}
