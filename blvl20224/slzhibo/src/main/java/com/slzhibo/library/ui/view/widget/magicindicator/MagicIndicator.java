package com.slzhibo.library.ui.view.widget.magicindicator;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import e.t.a.h.f.k.u.d.a;

/* loaded from: classes2.dex */
public class MagicIndicator extends FrameLayout {

    /* renamed from: b  reason: collision with root package name */
    public a f5241b;

    public MagicIndicator(Context context) {
        super(context);
    }

    public void a(int i2, float f2, int i3) {
        a aVar = this.f5241b;
        if (aVar != null) {
            aVar.onPageScrolled(i2, f2, i3);
        }
    }

    public void b(int i2) {
        a aVar = this.f5241b;
        if (aVar != null) {
            aVar.onPageSelected(i2);
        }
    }

    public a getNavigator() {
        return this.f5241b;
    }

    public void setNavigator(a aVar) {
        a aVar2 = this.f5241b;
        if (aVar2 != aVar) {
            if (aVar2 != null) {
                aVar2.b();
            }
            this.f5241b = aVar;
            removeAllViews();
            if (this.f5241b instanceof View) {
                addView((View) this.f5241b, new LayoutParams(-1, -1));
                this.f5241b.a();
            }
        }
    }

    public MagicIndicator(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public void a(int i2) {
        a aVar = this.f5241b;
        if (aVar != null) {
            aVar.onPageScrollStateChanged(i2);
        }
    }
}
