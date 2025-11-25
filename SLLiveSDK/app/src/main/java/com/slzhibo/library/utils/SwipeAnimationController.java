package com.slzhibo.library.utils;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.animation.AnticipateOvershootInterpolator;
import android.view.animation.LayoutAnimationController;

import com.slzhibo.library.R;
//import com.slzhibo.library.R$anim;

public class SwipeAnimationController {
    private final Animation animation;
    private final LayoutAnimationController controller;
    private boolean isMoving = false;
    private final Context mContext;
    private float mInitX;
    private float mInitY;
    private final float mScreenwidth;
    private final float mTouchSlop;
    private final ViewGroup mViewGroup;
    private final ValueAnimator valueAnimator;

    public SwipeAnimationController(Context context, ViewGroup viewGroup) {
        this.mContext = context;
        this.mViewGroup = viewGroup;
        this.mScreenwidth = (float) context.getResources().getDisplayMetrics().widthPixels;
        this.mTouchSlop = (float) ViewConfiguration.get(context).getScaledTouchSlop();
        this.valueAnimator = new ValueAnimator();
        this.valueAnimator.setInterpolator(new AnticipateOvershootInterpolator());
        this.valueAnimator.setDuration(200L);
        this.valueAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
            /* class com.slzhibo.library.utils.SwipeAnimationController.AnonymousClass1 */

            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                SwipeAnimationController.this.mViewGroup.setTranslationX((float) ((Integer) valueAnimator.getAnimatedValue()).intValue());
            }
        });
        this.animation = AnimationUtils.loadAnimation(this.mContext, R.anim.fq_anim_slice_in_right);
        this.animation.setDuration(150);
        this.animation.setInterpolator(new AccelerateDecelerateInterpolator());
        this.controller = new LayoutAnimationController(this.animation);
        this.controller.setOrder(1);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:9:0x001b, code lost:
        if (r3 != 3) goto L_0x00f3;
     */
    public boolean processEvent(MotionEvent motionEvent) {
        if (this.valueAnimator.isRunning()) {
            return true;
        }
        VelocityTracker obtain = VelocityTracker.obtain();
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action == 2) {
                    float rawX = motionEvent.getRawX() - this.mInitX;
                    float rawY = motionEvent.getRawY() - this.mInitY;
                    if (!this.isMoving && Math.abs(rawX) > this.mTouchSlop && Math.abs(rawX) > Math.abs(rawY)) {
                        this.isMoving = true;
                    }
                }
            }
            int rawX2 = (int) (motionEvent.getRawX() - this.mInitX);
            obtain.addMovement(motionEvent);
            obtain.computeCurrentVelocity(100);
            float xVelocity = obtain.getXVelocity(-1);
            if (this.isMoving) {
                if (rawX2 >= this.mContext.getResources().getDisplayMetrics().widthPixels / 5 || xVelocity > 1000.0f) {
                    if (this.mViewGroup.getTranslationX() < 0.0f) {
                        this.mViewGroup.setLayoutAnimation(null);
                        this.mViewGroup.setTranslationX((float) ((int) this.mScreenwidth));
                        this.mViewGroup.setLayoutAnimation(this.controller);
                        this.mViewGroup.startLayoutAnimation();
                        this.mViewGroup.setTranslationX(0.0f);
                    }
                } else if (rawX2 < 0 - (this.mContext.getResources().getDisplayMetrics().widthPixels / 5) && this.mViewGroup.getTranslationX() == 0.0f) {
                    this.valueAnimator.setIntValues(0, -((int) this.mScreenwidth));
                    this.valueAnimator.start();
                }
                this.isMoving = false;
            }
            this.mInitX = 0.0f;
            this.mInitY = 0.0f;
            obtain.clear();
            obtain.recycle();
        } else {
            this.mInitX = motionEvent.getRawX();
            this.mInitY = motionEvent.getRawY();
            obtain.addMovement(motionEvent);
        }
        return true;
    }

    public void resetClearScreen() {
        if (this.mViewGroup.getTranslationX() < 0.0f) {
            this.mViewGroup.setLayoutAnimation(null);
            this.mViewGroup.setTranslationX((float) ((int) this.mScreenwidth));
            this.mViewGroup.setLayoutAnimation(this.controller);
            this.mViewGroup.startLayoutAnimation();
            this.mViewGroup.setTranslationX(0.0f);
            this.isMoving = false;
            this.mInitX = 0.0f;
            this.mInitY = 0.0f;
        }
    }

    public void onDestroy() {
        ValueAnimator valueAnimator2 = this.valueAnimator;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
            this.valueAnimator.removeAllUpdateListeners();
        }
        Animation animation2 = this.animation;
        if (animation2 != null) {
            animation2.cancel();
        }
    }
}
