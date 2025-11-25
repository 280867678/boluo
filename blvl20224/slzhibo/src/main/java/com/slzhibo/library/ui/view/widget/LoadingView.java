package com.slzhibo.library.ui.view.widget;

import android.content.Context;
import android.graphics.drawable.AnimationDrawable;
import android.support.v4.content.ContextCompat;
import android.support.v7.widget.AppCompatImageView;
import android.util.AttributeSet;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.ui.view.widget.LoadingView;

/* loaded from: classes2.dex */
public class LoadingView extends AppCompatImageView {

    /* renamed from: b  reason: collision with root package name */
    public AnimationDrawable f4921b;

    public LoadingView(Context context) {
        super(context);
        a(context);
    }

    public final void a(Context context) {
        setImageDrawable(ContextCompat.getDrawable(context, R$drawable.fq_live_loading_animation));
        this.f4921b = (AnimationDrawable) getDrawable();
    }

    public void b() {
        post(new Runnable() { // from class: e.t.a.h.f.k.d
            @Override // java.lang.Runnable
            public final void run() {
                LoadingView.this.a();
            }
        });
    }

    public void c() {
        AnimationDrawable animationDrawable = this.f4921b;
        if (animationDrawable != null && animationDrawable.isRunning()) {
            this.f4921b.stop();
        }
    }

    public LoadingView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a(context);
    }

    public /* synthetic */ void a() {
        AnimationDrawable animationDrawable = this.f4921b;
        if (animationDrawable != null) {
            animationDrawable.start();
        }
    }
}
