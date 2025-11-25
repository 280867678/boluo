package com.slzhibo.library.ui.view.widget;

import android.content.Context;
import android.graphics.drawable.AnimationDrawable;
import androidx.core.content.ContextCompat;
import android.support.v7.widget.AppCompatImageView;
import android.util.AttributeSet;
import com.slzhibo.library.R$drawable;

/* loaded from: classes3.dex */
public class LiveLoadingAnimationView extends AppCompatImageView {
    private AnimationDrawable frameAnimation;

    public LiveLoadingAnimationView(Context context) {
        super(context);
        initView(context);
    }

    public LiveLoadingAnimationView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        initView(context);
    }

    private void initView(Context context) {
        setImageDrawable(ContextCompat.getDrawable(context, R$drawable.fq_live_loading_animation_circle));
        this.frameAnimation = (AnimationDrawable) getDrawable();
    }

    public void showLoading() {
        post(new Runnable() { // from class: com.slzhibo.library.ui.view.widget.-$$Lambda$LiveLoadingAnimationView$Y-FP-_ZPdix6skdfyJtEQXkOTFA
            @Override // java.lang.Runnable
            public final void run() {
                LiveLoadingAnimationView.this.lambda$showLoading$0$LiveLoadingAnimationView();
            }
        });
    }

    public /* synthetic */ void lambda$showLoading$0$LiveLoadingAnimationView() {
        AnimationDrawable animationDrawable = this.frameAnimation;
        if (animationDrawable != null) {
            animationDrawable.start();
        }
    }

    public void stopLoading() {
        AnimationDrawable animationDrawable = this.frameAnimation;
        if (animationDrawable != null && animationDrawable.isRunning()) {
            this.frameAnimation.stop();
        }
    }

    public void release() {
        AnimationDrawable animationDrawable = this.frameAnimation;
        if (animationDrawable != null && animationDrawable.isRunning()) {
            this.frameAnimation.stop();
        }
        this.frameAnimation = null;
        setImageDrawable(null);
    }
}
