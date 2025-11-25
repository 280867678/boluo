package com.slzhibo.library.ui.view.widget.heard;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.widget.RelativeLayout;
import com.slzhibo.library.R$styleable;
import e.t.a.h.f.k.r.a.b;
import e.t.a.h.f.k.r.a.c;

/* loaded from: classes2.dex */
public class RxHeartLayout extends RelativeLayout {

    /* renamed from: b  reason: collision with root package name */
    public b f5209b;

    public RxHeartLayout(Context context) {
        super(context);
        a(null, 0);
    }

    public final void a(AttributeSet attributeSet, int i2) {
        TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R$styleable.RxHeartLayout, i2, 0);
        this.f5209b = new c(b.a.a(obtainStyledAttributes));
        obtainStyledAttributes.recycle();
    }

    @Override // android.view.View
    public void clearAnimation() {
        for (int i2 = 0; i2 < getChildCount(); i2++) {
            getChildAt(i2).clearAnimation();
        }
        removeAllViews();
    }

    public b getAnimator() {
        return this.f5209b;
    }

    public void setAnimator(b bVar) {
        clearAnimation();
        this.f5209b = bVar;
    }

    public RxHeartLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a(attributeSet, 0);
    }

    public RxHeartLayout(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        a(attributeSet, i2);
    }
}
