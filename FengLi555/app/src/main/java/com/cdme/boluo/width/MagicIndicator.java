package com.cdme.boluo.width;



import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;

import net.lucode.hackware.magicindicator.abs.IPagerNavigator;

//import e.f.b.a.d.a;

/* loaded from: classes.dex */
public class MagicIndicator extends FrameLayout {

    /* renamed from: b  reason: collision with root package name */
    public IPagerNavigator f1100b;

    public MagicIndicator(Context context) {
        super(context);
    }

    public void a(int i2, float f2, int i3) {
        IPagerNavigator aVar = this.f1100b;
        if (aVar != null) {
            aVar.onPageScrolled(i2, f2, i3);
        }
    }

    public void b(int i2) {
        IPagerNavigator aVar = this.f1100b;
        if (aVar != null) {
            aVar.onPageSelected(i2);
        }
    }

    public IPagerNavigator getNavigator() {
        return this.f1100b;
    }

    public void setNavigator(IPagerNavigator aVar) {
        IPagerNavigator aVar2 = this.f1100b;
        if (aVar2 != aVar) {
            if (aVar2 != null) {
                aVar2.notifyDataSetChanged();
            }
            this.f1100b = aVar;
            removeAllViews();
            if (this.f1100b instanceof View) {
                addView((View) this.f1100b, new FrameLayout.LayoutParams(-1, -1));
                this.f1100b.notify();
            }
        }
    }

    public MagicIndicator(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public void a(int i2) {
        IPagerNavigator aVar = this.f1100b;
        if (aVar != null) {
            aVar.onPageScrollStateChanged(i2);
        }
    }
}

