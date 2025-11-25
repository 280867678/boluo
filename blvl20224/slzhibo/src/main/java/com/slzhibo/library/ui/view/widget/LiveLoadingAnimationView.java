package com.slzhibo.library.ui.view.widget;

import android.content.Context;
import android.graphics.drawable.AnimationDrawable;
import android.support.v4.content.ContextCompat;
import android.support.v7.widget.AppCompatImageView;
import android.util.AttributeSet;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.ui.view.widget.LiveLoadingAnimationView;

/* loaded from: classes2.dex */
public class LiveLoadingAnimationView extends AppCompatImageView {

    /* renamed from: b  reason: collision with root package name */
    public AnimationDrawable f4920b;

    public LiveLoadingAnimationView(Context context) {
        super(context);
        a(context);
    }

    public final void a(Context context) {
        setImageDrawable(ContextCompat.getDrawable(context, R$drawable.fq_live_loading_animation_circle));
        this.f4920b = (AnimationDrawable) getDrawable();
    }

    public void b() {
        AnimationDrawable animationDrawable = this.f4920b;
        if (animationDrawable != null && animationDrawable.isRunning()) {
            this.f4920b.stop();
        }
        this.f4920b = null;
        setImageDrawable(null);
    }

    public void c() {
        post(new Runnable() { // from class: e.t.a.h.f.k.c
            @Override // java.lang.Runnable
            public final void run() {
                LiveLoadingAnimationView.this.a();
            }
        });
    }

    public void d() {
        AnimationDrawable animationDrawable = this.f4920b;
        if (animationDrawable != null && animationDrawable.isRunning()) {
            this.f4920b.stop();
        }
    }

    public LiveLoadingAnimationView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a(context);
    }

    public /* synthetic */ void a() {
        AnimationDrawable animationDrawable = this.f4920b;
        if (animationDrawable != null) {
            animationDrawable.start();
        }
    }
}
