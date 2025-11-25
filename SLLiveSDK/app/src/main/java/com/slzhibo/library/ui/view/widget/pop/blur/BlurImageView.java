package com.slzhibo.library.ui.view.widget.pop.blur;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.os.Build;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.widget.ImageView;
import com.slzhibo.library.ui.view.widget.pop.blur.thread.ThreadPoolManager;
import com.slzhibo.library.ui.view.widget.pop.util.log.PopupLog;
import java.util.concurrent.atomic.AtomicBoolean;

public class BlurImageView extends ImageView {
    private volatile boolean abortBlur;
    private final AtomicBoolean blurFinish;
    private int cutoutX;
    private int cutoutY;
    private volatile boolean isAnimating;
    private boolean isAttachedToWindow;
    private CacheAction mAttachedCache;
    private PopupBlurOption mBlurOption;
    private CacheAction mCacheAction;
    private long startDuration;

    public BlurImageView(Context context) {
        this(context, null);
    }

    public BlurImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public BlurImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.abortBlur = false;
        this.blurFinish = new AtomicBoolean(false);
        this.isAnimating = false;
        this.isAttachedToWindow = false;
        init();
    }

    private void init() {
        setFocusable(false);
        setFocusableInTouchMode(false);
        setScaleType(ImageView.ScaleType.MATRIX);
        if (Build.VERSION.SDK_INT >= 16) {
            setBackground(null);
        } else {
            setBackgroundDrawable(null);
        }
    }

    public BlurImageView setCutoutX(int i) {
        this.cutoutX = i;
        return this;
    }

    public BlurImageView setCutoutY(int i) {
        this.cutoutY = i;
        return this;
    }

    public void applyBlurOption(PopupBlurOption popupBlurOption) {
        applyBlurOption(popupBlurOption, false);
    }

    private void applyBlurOption(PopupBlurOption popupBlurOption, boolean z) {
        if (popupBlurOption != null) {
            this.mBlurOption = popupBlurOption;
            View blurView = popupBlurOption.getBlurView();
            if (blurView == null) {
                PopupLog.e("BlurImageView", "模糊锚点View为空，放弃模糊操作...");
                destroy();
            } else if (!popupBlurOption.isBlurAsync() || z) {
                try {
                    PopupLog.i("BlurImageView", "主线程blur");
                    if (!BlurHelper.renderScriptSupported()) {
                        PopupLog.e("BlurImageView", "不支持脚本模糊。。。最低支持api 17(Android 4.2.2)，将采用fastblur");
                    }
                    setImageBitmapOnUiThread(BlurHelper.blur(getContext(), blurView, popupBlurOption.getBlurPreScaleRatio(), popupBlurOption.getBlurRadius(), popupBlurOption.isFullScreen(), this.cutoutX, this.cutoutY), z);
                } catch (Exception e) {
                    PopupLog.e("BlurImageView", "模糊异常", e);
                    e.printStackTrace();
                    destroy();
                }
            } else {
                PopupLog.i("BlurImageView", "子线程blur");
                startBlurTask(blurView);
            }
        }
    }

    /* access modifiers changed from: protected */
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.abortBlur = true;
    }

    public void update() {
        PopupBlurOption popupBlurOption = this.mBlurOption;
        if (popupBlurOption != null) {
            applyBlurOption(popupBlurOption, true);
        }
    }

    public void start(long j) {
        this.startDuration = j;
        if (this.blurFinish.get()) {
            CacheAction cacheAction = this.mCacheAction;
            if (cacheAction != null) {
                cacheAction.destroy();
                this.mCacheAction = null;
            }
            if (!this.isAnimating) {
                PopupLog.i("BlurImageView", "开始模糊alpha动画");
                this.isAnimating = true;
                if (j > 0) {
                    startAlphaInAnimation(j);
                } else if (j == -2) {
                    PopupBlurOption popupBlurOption = this.mBlurOption;
                    startAlphaInAnimation(popupBlurOption == null ? 500 : popupBlurOption.getBlurInDuration());
                } else {
                    setImageAlpha(255);
                }
            }
        } else if (this.mCacheAction == null) {
            this.mCacheAction = new CacheAction(new Runnable() {
                /* class com.slzhibo.library.ui.view.widget.pop.blur.BlurImageView.AnonymousClass1 */

                public void run() {
                    BlurImageView blurImageView = BlurImageView.this;
                    blurImageView.start(blurImageView.startDuration);
                }
            }, 0);
            PopupLog.e("BlurImageView", "缓存模糊动画，等待模糊完成");
        }
    }

    private void startAlphaInAnimation(long j) {
        ValueAnimator ofInt = ValueAnimator.ofInt(0, 255);
        ofInt.setDuration(j);
        ofInt.setInterpolator(new AccelerateDecelerateInterpolator());
        ofInt.addListener(new AnimatorListenerAdapter() {
            /* class com.slzhibo.library.ui.view.widget.pop.blur.BlurImageView.AnonymousClass2 */

            public void onAnimationEnd(Animator animator) {
                BlurImageView.this.isAnimating = false;
            }
        });
        ofInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
            /* class com.slzhibo.library.ui.view.widget.pop.blur.BlurImageView.AnonymousClass3 */

            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                BlurImageView.this.setImageAlpha(((Integer) valueAnimator.getAnimatedValue()).intValue());
            }
        });
        ofInt.start();
    }

    public void dismiss(long j) {
        this.isAnimating = false;
        PopupLog.i("BlurImageView", "dismiss模糊imageview alpha动画");
        if (j > 0) {
            startAlphaOutAnimation(j);
        } else if (j == -2) {
            PopupBlurOption popupBlurOption = this.mBlurOption;
            startAlphaOutAnimation(popupBlurOption == null ? 500 : popupBlurOption.getBlurOutDuration());
        } else {
            setImageAlpha(0);
        }
    }

    private void startAlphaOutAnimation(long j) {
        ValueAnimator ofInt = ValueAnimator.ofInt(255, 0);
        ofInt.setDuration(j);
        ofInt.setInterpolator(new AccelerateInterpolator());
        ofInt.addListener(new AnimatorListenerAdapter() {
            /* class com.slzhibo.library.ui.view.widget.pop.blur.BlurImageView.AnonymousClass4 */

            public void onAnimationEnd(Animator animator) {
                BlurImageView.this.isAnimating = false;
            }
        });
        ofInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
            /* class com.slzhibo.library.ui.view.widget.pop.blur.BlurImageView.AnonymousClass5 */

            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                BlurImageView.this.setImageAlpha(((Integer) valueAnimator.getAnimatedValue()).intValue());
            }
        });
        ofInt.start();
    }

    private void startBlurTask(View view) {
        ThreadPoolManager.execute(new CreateBlurBitmapRunnable(view));
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void setImageBitmapOnUiThread(final Bitmap bitmap, final boolean z) {
        if (isUiThread()) {
            handleSetImageBitmap(bitmap, z);
        } else if (!this.isAttachedToWindow) {
            this.mAttachedCache = new CacheAction(new Runnable() {
                /* class com.slzhibo.library.ui.view.widget.pop.blur.BlurImageView.AnonymousClass6 */

                public void run() {
                    BlurImageView.this.handleSetImageBitmap(bitmap, z);
                }
            }, 0);
        } else {
            post(new Runnable() {
                /* class com.slzhibo.library.ui.view.widget.pop.blur.BlurImageView.AnonymousClass7 */

                public void run() {
                    BlurImageView.this.handleSetImageBitmap(bitmap, z);
                }
            });
        }
    }

    /* access modifiers changed from: protected */
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.isAttachedToWindow = true;
        CacheAction cacheAction = this.mAttachedCache;
        if (cacheAction != null) {
            cacheAction.forceRestore();
        }
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void handleSetImageBitmap(Bitmap bitmap, boolean z) {
        if (bitmap != null) {
            PopupLog.i("bitmap: 【" + bitmap.getWidth() + "," + bitmap.getHeight() + "】");
        }
        setImageAlpha(z ? 255 : 0);
        setImageBitmap(bitmap);
        PopupBlurOption popupBlurOption = this.mBlurOption;
        if (popupBlurOption != null && !popupBlurOption.isFullScreen()) {
            View blurView = popupBlurOption.getBlurView();
            if (blurView != null) {
                Rect rect = new Rect();
                blurView.getGlobalVisibleRect(rect);
                Matrix imageMatrix = getImageMatrix();
                imageMatrix.setTranslate((float) rect.left, (float) rect.top);
                setImageMatrix(imageMatrix);
            } else {
                return;
            }
        }
        this.blurFinish.compareAndSet(false, true);
        PopupLog.i("BlurImageView", "设置成功：" + this.blurFinish.get());
        if (this.mCacheAction != null) {
            PopupLog.i("BlurImageView", "恢复缓存动画");
            this.mCacheAction.restore();
        }
        CacheAction cacheAction = this.mAttachedCache;
        if (cacheAction != null) {
            cacheAction.destroy();
            this.mAttachedCache = null;
        }
    }

    private boolean isUiThread() {
        return Thread.currentThread() == Looper.getMainLooper().getThread();
    }

    public void destroy() {
        setImageBitmap(null);
        this.abortBlur = true;
        if (this.mBlurOption != null) {
            this.mBlurOption = null;
        }
        CacheAction cacheAction = this.mCacheAction;
        if (cacheAction != null) {
            cacheAction.destroy();
            this.mCacheAction = null;
        }
        this.blurFinish.set(false);
        this.isAnimating = false;
        this.startDuration = 0;
    }

    /* access modifiers changed from: package-private */
    public class CreateBlurBitmapRunnable implements Runnable {
        private final Bitmap mBitmap;
        private final int outHeight;
        private final int outWidth;

        CreateBlurBitmapRunnable(View view) {
            this.outWidth = view.getWidth();
            this.outHeight = view.getHeight();
            this.mBitmap = BlurHelper.getViewBitmap(view, BlurImageView.this.mBlurOption.getBlurPreScaleRatio(), BlurImageView.this.mBlurOption.isFullScreen(), BlurImageView.this.cutoutX, BlurImageView.this.cutoutY);
        }

        public void run() {
            if (BlurImageView.this.abortBlur || BlurImageView.this.mBlurOption == null) {
                PopupLog.e("BlurImageView", "放弃模糊，可能是已经移除了布局");
                return;
            }
            PopupLog.i("BlurImageView", "子线程模糊执行");
            BlurImageView blurImageView = BlurImageView.this;
            blurImageView.setImageBitmapOnUiThread(BlurHelper.blur(blurImageView.getContext(), this.mBitmap, this.outWidth, this.outHeight, BlurImageView.this.mBlurOption.getBlurRadius()), false);
        }
    }

    /* access modifiers changed from: package-private */
    public class CacheAction {
        Runnable action;
        final long startTime = System.currentTimeMillis();

        CacheAction(Runnable runnable, long j) {
            this.action = runnable;
        }

        /* access modifiers changed from: package-private */
        public void restore() {
            if (isOverTime()) {
                PopupLog.e("BlurImageView", "模糊超时");
                destroy();
                return;
            }
            Runnable runnable = this.action;
            if (runnable != null) {
                BlurImageView.this.post(runnable);
            }
        }

        /* access modifiers changed from: package-private */
        public void forceRestore() {
            Runnable runnable = this.action;
            if (runnable != null) {
                BlurImageView.this.post(runnable);
            }
        }

        /* access modifiers changed from: package-private */
        public boolean isOverTime() {
            return System.currentTimeMillis() - this.startTime > 1000;
        }

        /* access modifiers changed from: package-private */
        public void destroy() {
            Runnable runnable = this.action;
            if (runnable != null) {
                BlurImageView.this.removeCallbacks(runnable);
            }
            this.action = null;
        }
    }
}
