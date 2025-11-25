package com.slzhibo.library.ui.view.custom;

import android.animation.AnimatorSet;
import android.content.Context;
import android.util.AttributeSet;
import android.widget.RelativeLayout;
import com.slzhibo.library.model.LeftAnimEntity;
import e.t.a.h.d.b;

/* loaded from: classes2.dex */
public abstract class LeftAnimView extends RelativeLayout {

    /* renamed from: b  reason: collision with root package name */
    public Context f3772b;

    /* renamed from: d  reason: collision with root package name */
    public boolean f3774d;

    /* renamed from: e  reason: collision with root package name */
    public LeftAnimEntity f3775e;

    /* renamed from: f  reason: collision with root package name */
    public AnimatorSet f3776f;

    /* renamed from: h  reason: collision with root package name */
    public b f3778h;

    /* renamed from: c  reason: collision with root package name */
    public int f3773c = -1;

    /* renamed from: g  reason: collision with root package name */
    public String f3777g = "translationX";

    public LeftAnimView(Context context) {
        super(context);
        a(context);
    }

    public void a() {
        b bVar = this.f3778h;
        if (bVar != null) {
            bVar.a(this);
        }
    }

    public abstract void a(LeftAnimEntity leftAnimEntity);

    public void b() {
        AnimatorSet animatorSet = this.f3776f;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.f3776f.removeAllListeners();
        }
    }

    public abstract void b(Context context);

    public void c() {
        if (this.f3778h != null) {
            setRootViewVisibility(0);
            this.f3778h.onStart();
        }
    }

    public void setOnAnimPlayListener(b bVar) {
        this.f3778h = bVar;
    }

    public void setRootViewVisibility(int i2) {
        setVisibility(i2);
    }

    public final void a(Context context) {
        this.f3772b = context;
        this.f3776f = new AnimatorSet();
        b(context);
    }

    public LeftAnimView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a(context);
    }

    public LeftAnimView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        a(context);
    }
}
