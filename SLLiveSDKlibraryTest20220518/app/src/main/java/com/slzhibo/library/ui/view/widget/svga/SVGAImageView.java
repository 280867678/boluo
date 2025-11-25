package com.slzhibo.library.ui.view.widget.svga;



import android.animation.Animator;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.widget.ImageView;

import androidx.annotation.NonNull;
import androidx.core.app.NotificationCompat;

//import com.example.boluouitest2zhibo.R;
import com.slzhibo.library.R;
import com.slzhibo.library.utils.LogConstants;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.net.URL;
import java.util.Map;
//import kotlin.Metadata;
//import kotlin.TypeCastException;
//import kotlin.jvm.JvmOverloads;
//import kotlin.jvm.internal.DefaultConstructorMarker;
//import kotlin.jvm.internal.Intrinsics;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class SVGAImageView extends androidx.appcompat.widget.AppCompatImageView {
    public SVGAImageView(@NonNull Context context) {
        super(context);
    }
//    private final String TAG;
//    @Nullable
//    private SVGACallback callback;
//    private boolean clearsAfterDetached;
//    private boolean clearsAfterStop;
//    @NotNull
//    private FillMode fillMode;
//    private boolean isAnimating;
//    private int loops;
//    private ValueAnimator mAnimator;
//    private final AnimatorListener mAnimatorListener;
//    private final AnimatorUpdateListener mAnimatorUpdateListener;
//    private boolean mAntiAlias;
//    private boolean mAutoPlay;
//    private int mEndFrame;
//    private SVGAClickAreaListener mItemClickAreaListener;
//    private int mStartFrame;
//
//
//    public enum FillMode {
//        Backward,
//        Forward
//    }
//
//    @JvmOverloads
//    public SVGAImageView(@NotNull Context context) {
//        this(context, null, 0, 6, null);
//    }
//
//    @JvmOverloads
//    public SVGAImageView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
//        this(context, attributeSet, 0, 4, null);
//    }
//
//    @JvmOverloads
//    public /* synthetic */ SVGAImageView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
//        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
//    }
//
//    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
//    @JvmOverloads
//    public SVGAImageView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
//        super(context, attributeSet, i);
//        Intrinsics.checkParameterIsNotNull(context, "context");
//        this.TAG = "SVGAImageView";
//        this.clearsAfterStop = true;
//        this.clearsAfterDetached = true;
//        this.fillMode = FillMode.Forward;
//        this.mAntiAlias = true;
//        this.mAutoPlay = true;
//        this.mAnimatorListener = new AnimatorListener(this);
//        this.mAnimatorUpdateListener = new AnimatorUpdateListener(this);
//        if (Build.VERSION.SDK_INT < 18) {
//            setLayerType(View.LAYER_TYPE_SOFTWARE, null);
//        }
//        if (attributeSet != null) {
//            loadAttrs(attributeSet);
//        }
//    }
//
//    private final void setAnimating(boolean z) {
//        this.isAnimating = z;
//    }
//
//    public final boolean isAnimating() {
//        return this.isAnimating;
//    }
//
//    public final int getLoops() {
//        return this.loops;
//    }
//
//    public final void setLoops(int i) {
//        this.loops = i;
//    }
//
//    public final boolean getClearsAfterStop() {
//        return this.clearsAfterStop;
//    }
//
//    public final void setClearsAfterStop(boolean z) {
//        this.clearsAfterStop = z;
//    }
//
//    public final boolean getClearsAfterDetached() {
//        return this.clearsAfterDetached;
//    }
//
//    public final void setClearsAfterDetached(boolean z) {
//        this.clearsAfterDetached = z;
//    }
//
//    @NotNull
//    public final FillMode getFillMode() {
//        return this.fillMode;
//    }
//
//    public final void setFillMode(@NotNull FillMode fillMode) {
//        Intrinsics.checkParameterIsNotNull(fillMode, "<set-?>");
//        this.fillMode = fillMode;
//    }
//
//    @Nullable
//    public final SVGACallback getCallback() {
//        return this.callback;
//    }
//
//    public final void setCallback(@Nullable SVGACallback sVGACallback) {
//        this.callback = sVGACallback;
//    }
//
//    private final void loadAttrs(AttributeSet attributeSet) {
//        Context context = getContext();
//        Intrinsics.checkExpressionValueIsNotNull(context, "context");
//        TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R.styleable.fq_base_SVGAImageView, 0, 0);
//        this.loops = obtainStyledAttributes.getInt(R.styleable.fq_base_SVGAImageView_fq_base_loopCount, 0);
//        this.clearsAfterStop = obtainStyledAttributes.getBoolean(R.styleable.fq_base_SVGAImageView_fq_base_clearsAfterStop, true);
//        this.mAntiAlias = obtainStyledAttributes.getBoolean(R.styleable.fq_base_SVGAImageView_fq_base_antiAlias, true);
//        this.mAutoPlay = obtainStyledAttributes.getBoolean(R.styleable.fq_base_SVGAImageView_fq_base_autoPlay, true);
//        String string = obtainStyledAttributes.getString(R.styleable.fq_base_SVGAImageView_fq_base_fillMode);
//        if (string != null) {
//            if (Intrinsics.areEqual(string, "0")) {
//                this.fillMode = FillMode.Backward;
//            } else if (Intrinsics.areEqual(string, "1")) {
//                this.fillMode = FillMode.Forward;
//            }
//        }
//        String string2 = obtainStyledAttributes.getString(R.styleable.fq_base_SVGAImageView_fq_base_source);
//        if (string2 != null) {
//            parserSource(string2);
//        }
//        obtainStyledAttributes.recycle();
//    }
//
//    private final void parserSource(String str) {
//        boolean startsWith$default;
//        boolean startsWith$default2;
//        WeakReference<SVGAImageView> weakReference = new WeakReference<>(this);
//        SVGAParser sVGAParser = new SVGAParser(getContext());
//        startsWith$default = StringsKt__StringsJVMKt.startsWith$default(str, "http://", false, 2, null);
//        if (!startsWith$default) {
//            startsWith$default2 = StringsKt__StringsJVMKt.startsWith$default(str, "https://", false, 2, null);
//            if (!startsWith$default2) {
//                sVGAParser.decodeFromAssets(str, createParseCompletion(weakReference));
//                return;
//            }
//        }
//        sVGAParser.decodeFromURL(new URL(str), createParseCompletion(weakReference));
//    }
//
//    private final SVGAParser.ParseCompletion createParseCompletion(final WeakReference<SVGAImageView> weakReference) {
//        return new SVGAParser.ParseCompletion() { // from class: com.slzhibo.library.ui.view.widget.svga.SVGAImageView$createParseCompletion$1
//            @Override // com.slzhibo.library.p115ui.view.widget.svga.SVGAParser.ParseCompletion
//            public void onError() {
//            }
//
//            @Override // com.slzhibo.library.p115ui.view.widget.svga.SVGAParser.ParseCompletion
//            public void onComplete(@NotNull SVGAVideoEntity videoItem) {
//                Intrinsics.checkParameterIsNotNull(videoItem, "videoItem");
//                SVGAImageView sVGAImageView = (SVGAImageView) weakReference.get();
//                if (sVGAImageView != null) {
//                    sVGAImageView.startAnimation(videoItem);
//                }
//            }
//        };
//    }
//
//    /* JADX INFO: Access modifiers changed from: private */
//    public final void startAnimation(final SVGAVideoEntity sVGAVideoEntity) {
//        post(new Runnable() { // from class: com.slzhibo.library.ui.view.widget.svga.SVGAImageView$startAnimation$1
//            @Override // java.lang.Runnable
//            public final void run() {
//                boolean z;
//                SVGADrawable sVGADrawable;
//                boolean z2;
//                SVGAVideoEntity sVGAVideoEntity2 = sVGAVideoEntity;
//                z = SVGAImageView.this.mAntiAlias;
//                sVGAVideoEntity2.setAntiAlias(z);
//                SVGAImageView.this.setVideoItem(sVGAVideoEntity);
//                sVGADrawable = SVGAImageView.this.getSVGADrawable();
//                if (sVGADrawable != null) {
//                    ImageView.ScaleType scaleType = SVGAImageView.this.getScaleType();
//                    Intrinsics.checkExpressionValueIsNotNull(scaleType, "scaleType");
//                    sVGADrawable.setScaleType(scaleType);
//                }
//                z2 = SVGAImageView.this.mAutoPlay;
//                if (z2) {
//                    SVGAImageView.this.startAnimation();
//                }
//            }
//        });
//    }
//
//    public final void startAnimation() {
//        startAnimation(null, false);
//    }
//
//    public static /* synthetic */ void startAnimation$default(SVGAImageView sVGAImageView, SVGARange sVGARange, boolean z, int i, Object obj) {
//        if (obj == null) {
//            if ((i & 2) != 0) {
//                z = false;
//            }
//            sVGAImageView.startAnimation(sVGARange, z);
//            return;
//        }
//        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: startAnimation");
//    }
//
//    public final void startAnimation(@Nullable SVGARange sVGARange, boolean z) {
//        stopAnimation(false);
//        play(sVGARange, z);
//    }
//
//    private final void play(SVGARange sVGARange, boolean z) {
////        LogUtils.INSTANCE.info(this.TAG, "================ start animation ================");
//        SVGADrawable sVGADrawable = getSVGADrawable();
//        if (sVGADrawable != null) {
//            setupDrawable();
//            this.mStartFrame = Math.max(0, sVGARange != null ? sVGARange.getLocation() : 0);
//            SVGAVideoEntity videoItem = sVGADrawable.getVideoItem();
//            this.mEndFrame = Math.min(videoItem.getFrames() - 1, ((sVGARange != null ? sVGARange.getLocation() : 0) + (sVGARange != null ? sVGARange.getLength() : Integer.MAX_VALUE)) - 1);
//            ValueAnimator animator = ValueAnimator.ofInt(this.mStartFrame, this.mEndFrame);
//            Intrinsics.checkExpressionValueIsNotNull(animator, "animator");
//            animator.setInterpolator(new LinearInterpolator());
//            double fps = ((this.mEndFrame - this.mStartFrame) + 1) * (1000 / videoItem.getFPS());
//            double generateScale = generateScale();
//            Double.isNaN(fps);
//            animator.setDuration((long) (fps / generateScale));
//            int i = this.loops;
//            animator.setRepeatCount(i <= 0 ? MultiTypeItemHelper.ITEM_TYPE_BASE_TITLE : i - 1);
//            animator.addUpdateListener(this.mAnimatorUpdateListener);
//            animator.addListener(this.mAnimatorListener);
//            if (z) {
//                animator.reverse();
//            } else {
//                animator.start();
//            }
//            this.mAnimator = animator;
//        }
//    }
//
//    private final void setupDrawable() {
//        SVGADrawable sVGADrawable = getSVGADrawable();
//        if (sVGADrawable != null) {
//            sVGADrawable.setCleared$TomatoLiveLibrary_zmRelease(false);
//            ImageView.ScaleType scaleType = getScaleType();
//            Intrinsics.checkExpressionValueIsNotNull(scaleType, "scaleType");
//            sVGADrawable.setScaleType(scaleType);
//        }
//    }
//
//    /* JADX INFO: Access modifiers changed from: private */
//    public final SVGADrawable getSVGADrawable() {
//        Drawable drawable = getDrawable();
//        if (!(drawable instanceof SVGADrawable)) {
//            drawable = null;
//        }
//        return (SVGADrawable) drawable;
//    }
//
//    private final double generateScale() {
//        Field declaredField;
//        try {
//            Class<?> cls = Class.forName("android.animation.ValueAnimator");
//            if (cls == null || (declaredField = cls.getDeclaredField("sDurationScale")) == null) {
//                return 1.0d;
//            }
//            declaredField.setAccessible(true);
//            double d = declaredField.getFloat(cls);
//            if (d == 0.0d) {
//                try {
//                    declaredField.setFloat(cls, 1.0f);
//                    LogUtils.INSTANCE.info(this.TAG, "The animation duration scale has been reset to 1.0x, because you closed it on developer options.");
//                    return 1.0d;
//                } catch (Exception unused) {
//                }
//            }
//            return d;
//        } catch (Exception unused2) {
//            return 1.0d;
//        }
//    }
//
//    /* JADX INFO: Access modifiers changed from: private */
//    public final void onAnimatorUpdate(ValueAnimator valueAnimator) {
//        SVGADrawable sVGADrawable = getSVGADrawable();
//        if (sVGADrawable != null) {
//            Object animatedValue = valueAnimator != null ? valueAnimator.getAnimatedValue() : null;
//            if (animatedValue != null) {
//                sVGADrawable.setCurrentFrame$TomatoLiveLibrary_zmRelease(((Integer) animatedValue).intValue());
//                double currentFrame = sVGADrawable.getCurrentFrame() + 1;
//                double frames = sVGADrawable.getVideoItem().getFrames();
//                Double.isNaN(currentFrame);
//                Double.isNaN(frames);
//                double d = currentFrame / frames;
//                SVGACallback sVGACallback = this.callback;
//                if (sVGACallback != null) {
//                    sVGACallback.onStep(sVGADrawable.getCurrentFrame(), d);
//                    return;
//                }
//                return;
//            }
//            throw new TypeCastException("null cannot be cast to non-null type kotlin.Int");
//        }
//    }
//
//    /* JADX INFO: Access modifiers changed from: private */
//    public final void onAnimationEnd(Animator animator) {
//        this.isAnimating = false;
//        stopAnimation();
//        SVGADrawable sVGADrawable = getSVGADrawable();
//        if (!this.clearsAfterStop && sVGADrawable != null) {
//            FillMode fillMode = this.fillMode;
//            if (fillMode == FillMode.Backward) {
//                sVGADrawable.setCurrentFrame$TomatoLiveLibrary_zmRelease(this.mStartFrame);
//            } else if (fillMode == FillMode.Forward) {
//                sVGADrawable.setCurrentFrame$TomatoLiveLibrary_zmRelease(this.mEndFrame);
//            }
//        }
//        if (this.clearsAfterStop) {
//            if (animator == null) {
//                throw new TypeCastException("null cannot be cast to non-null type android.animation.ValueAnimator");
//            } else if (((ValueAnimator) animator).getRepeatCount() <= 0) {
//                clear();
//            }
//        }
//        SVGACallback sVGACallback = this.callback;
//        if (sVGACallback != null) {
//            sVGACallback.onFinished();
//        }
//    }
//
//    public final void clear() {
//        SVGADrawable sVGADrawable = getSVGADrawable();
//        if (sVGADrawable != null) {
//            sVGADrawable.setCleared$TomatoLiveLibrary_zmRelease(true);
//        }
//        SVGADrawable sVGADrawable2 = getSVGADrawable();
//        if (sVGADrawable2 != null) {
//            sVGADrawable2.clear();
//        }
//        setImageDrawable(null);
//    }
//
//    public final void pauseAnimation() {
//        stopAnimation(false);
//        SVGACallback sVGACallback = this.callback;
//        if (sVGACallback != null) {
//            sVGACallback.onPause();
//        }
//    }
//
//    public final void stopAnimation() {
//        stopAnimation(this.clearsAfterStop);
//    }
//
//    public final void stopAnimation(boolean z) {
//        ValueAnimator valueAnimator = this.mAnimator;
//        if (valueAnimator != null) {
//            valueAnimator.cancel();
//        }
//        ValueAnimator valueAnimator2 = this.mAnimator;
//        if (valueAnimator2 != null) {
//            valueAnimator2.removeAllListeners();
//        }
//        ValueAnimator valueAnimator3 = this.mAnimator;
//        if (valueAnimator3 != null) {
//            valueAnimator3.removeAllUpdateListeners();
//        }
//        SVGADrawable sVGADrawable = getSVGADrawable();
//        if (sVGADrawable != null) {
//            sVGADrawable.setCleared$TomatoLiveLibrary_zmRelease(z);
//        }
//    }
//
//    public final void setVideoItem(@Nullable SVGAVideoEntity sVGAVideoEntity) {
//        setVideoItem(sVGAVideoEntity, new SVGADynamicEntity());
//    }
//
//    public final void setVideoItem(@Nullable SVGAVideoEntity sVGAVideoEntity, @Nullable SVGADynamicEntity sVGADynamicEntity) {
//        if (sVGAVideoEntity == null) {
//            setImageDrawable(null);
//            return;
//        }
//        if (sVGADynamicEntity == null) {
//            sVGADynamicEntity = new SVGADynamicEntity();
//        }
//        SVGADrawable sVGADrawable = new SVGADrawable(sVGAVideoEntity, sVGADynamicEntity);
//        sVGADrawable.setCleared$TomatoLiveLibrary_zmRelease(this.clearsAfterStop);
//        setImageDrawable(sVGADrawable);
//    }
//
//    public final void stepToFrame(int i, boolean z) {
//        pauseAnimation();
//        SVGADrawable sVGADrawable = getSVGADrawable();
//        if (sVGADrawable != null) {
//            sVGADrawable.setCurrentFrame$TomatoLiveLibrary_zmRelease(i);
//            if (z) {
//                startAnimation();
//                ValueAnimator valueAnimator = this.mAnimator;
//                if (valueAnimator != null) {
//                    valueAnimator.setCurrentPlayTime(Math.max(0.0f, Math.min(1.0f, i / sVGADrawable.getVideoItem().getFrames())) * ((float) valueAnimator.getDuration()));
//                }
//            }
//        }
//    }
//
//    public final void stepToPercentage(double d, boolean z) {
//        Drawable drawable = getDrawable();
//        if (!(drawable instanceof SVGADrawable)) {
//            drawable = null;
//        }
//        SVGADrawable sVGADrawable = (SVGADrawable) drawable;
//        if (sVGADrawable != null) {
//            double frames = sVGADrawable.getVideoItem().getFrames();
//            Double.isNaN(frames);
//            int i = (int) (frames * d);
//            if (i >= sVGADrawable.getVideoItem().getFrames() && i > 0) {
//                i = sVGADrawable.getVideoItem().getFrames() - 1;
//            }
//            stepToFrame(i, z);
//        }
//    }
//
//    public final void setOnAnimKeyClickListener(@NotNull SVGAClickAreaListener clickListener) {
//        Intrinsics.checkParameterIsNotNull(clickListener, "clickListener");
//        this.mItemClickAreaListener = clickListener;
//    }
//
//    @Override // android.view.View
//    @SuppressLint({"ClickableViewAccessibility"})
//    public boolean onTouchEvent(@Nullable MotionEvent motionEvent) {
//        SVGAClickAreaListener sVGAClickAreaListener;
//        if (motionEvent == null || motionEvent.getAction() != 0) {
//            return super.onTouchEvent(motionEvent);
//        }
//        SVGADrawable sVGADrawable = getSVGADrawable();
//        if (sVGADrawable == null) {
//            return false;
//        }
//        for (Map.Entry<String, int[]> entry : sVGADrawable.getDynamicItem().getMClickMap$TomatoLiveLibrary_zmRelease().entrySet()) {
//            String key = entry.getKey();
//            int[] value = entry.getValue();
//            if (motionEvent.getX() >= value[0] && motionEvent.getX() <= value[2] && motionEvent.getY() >= value[1] && motionEvent.getY() <= value[3] && (sVGAClickAreaListener = this.mItemClickAreaListener) != null) {
//                sVGAClickAreaListener.onClick(key);
//                return true;
//            }
//        }
//        return super.onTouchEvent(motionEvent);
//    }
//
//    @Override // android.widget.ImageView, android.view.View
//    protected void onDetachedFromWindow() {
//        super.onDetachedFromWindow();
//        stopAnimation(true);
//        if (this.clearsAfterDetached) {
//            clear();
//        }
//    }
//
//    /* JADX INFO: Access modifiers changed from: private */
//    @Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0012\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0016J\u0012\u0010\u000b\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0016J\u0012\u0010\f\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0016J\u0012\u0010\r\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0016R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, m104d2 = {"Lcom/slzhibo/library/ui/view/widget/svga/SVGAImageView$AnimatorListener;", "Landroid/animation/Animator$AnimatorListener;", "view", "Lcom/slzhibo/library/ui/view/widget/svga/SVGAImageView;", "(Lcom/slzhibo/library/ui/view/widget/svga/SVGAImageView;)V", "weakReference", "Ljava/lang/ref/WeakReference;", "onAnimationCancel", "", "animation", "Landroid/animation/Animator;", "onAnimationEnd", "onAnimationRepeat", "onAnimationStart", "TomatoLiveLibrary_zmRelease"}, m103k = 1, m102mv = {1, 1, 13})
//    /* renamed from: com.slzhibo.library.ui.view.widget.svga.SVGAImageView$AnimatorListener */
//    /* loaded from: classes6.dex */
//    public static final class AnimatorListener implements Animator.AnimatorListener {
//        private final WeakReference<SVGAImageView> weakReference;
//
//        public AnimatorListener(@NotNull SVGAImageView view) {
//            Intrinsics.checkParameterIsNotNull(view, "view");
//            this.weakReference = new WeakReference<>(view);
//        }
//
//        @Override // android.animation.Animator.AnimatorListener
//        public void onAnimationRepeat(@Nullable Animator animator) {
//            SVGACallback callback;
//            SVGAImageView sVGAImageView = this.weakReference.get();
//            if (sVGAImageView != null && (callback = sVGAImageView.getCallback()) != null) {
//                callback.onRepeat();
//            }
//        }
//
//        @Override // android.animation.Animator.AnimatorListener
//        public void onAnimationEnd(@Nullable Animator animator) {
//            SVGAImageView sVGAImageView = this.weakReference.get();
//            if (sVGAImageView != null) {
//                sVGAImageView.onAnimationEnd(animator);
//            }
//        }
//
//        @Override // android.animation.Animator.AnimatorListener
//        public void onAnimationCancel(@Nullable Animator animator) {
//            SVGAImageView sVGAImageView = this.weakReference.get();
//            if (sVGAImageView != null) {
//                sVGAImageView.isAnimating = false;
//            }
//        }
//
//        @Override // android.animation.Animator.AnimatorListener
//        public void onAnimationStart(@Nullable Animator animator) {
//            SVGAImageView sVGAImageView = this.weakReference.get();
//            if (sVGAImageView != null) {
//                sVGAImageView.isAnimating = true;
//            }
//        }
//    }
//
//    /* JADX INFO: Access modifiers changed from: private */
//    @Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0012\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0016R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, m104d2 = {"Lcom/slzhibo/library/ui/view/widget/svga/SVGAImageView$AnimatorUpdateListener;", "Landroid/animation/ValueAnimator$AnimatorUpdateListener;", "view", "Lcom/slzhibo/library/ui/view/widget/svga/SVGAImageView;", "(Lcom/slzhibo/library/ui/view/widget/svga/SVGAImageView;)V", "weakReference", "Ljava/lang/ref/WeakReference;", "onAnimationUpdate", "", "animation", "Landroid/animation/ValueAnimator;", "TomatoLiveLibrary_zmRelease"}, m103k = 1, m102mv = {1, 1, 13})
//    /* renamed from: com.slzhibo.library.ui.view.widget.svga.SVGAImageView$AnimatorUpdateListener */
//    /* loaded from: classes6.dex */
//    public static final class AnimatorUpdateListener implements ValueAnimator.AnimatorUpdateListener {
//        private final WeakReference<SVGAImageView> weakReference;
//
//        public AnimatorUpdateListener(@NotNull SVGAImageView view) {
//            Intrinsics.checkParameterIsNotNull(view, "view");
//            this.weakReference = new WeakReference<>(view);
//        }
//
//        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
//        public void onAnimationUpdate(@Nullable ValueAnimator valueAnimator) {
//            SVGAImageView sVGAImageView = this.weakReference.get();
//            if (sVGAImageView != null) {
//                sVGAImageView.onAnimatorUpdate(valueAnimator);
//            }
//        }
//    }
}

