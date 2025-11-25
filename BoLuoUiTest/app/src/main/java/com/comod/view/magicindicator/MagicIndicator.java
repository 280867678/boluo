package com.comod.view.magicindicator;



import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;

//import net.lucode.hackware.magicindicator.abs.IPagerNavigator;



public class MagicIndicator extends FrameLayout {

    /* renamed from: b */
//    public IPagerNavigator f1793b;

    public MagicIndicator(Context context) {
        super(context);
    }

    /* renamed from: a */
    public void mo15300a(int i, float f, int i2) {
//        IPagerNavigator aVar = this.f1793b;
//        if (aVar != null) {
//            aVar.onPageScrolled(i, f, i2);
//        }
    }

    /* renamed from: b */
    public void mo15301b(int i) {
//        IPagerNavigator aVar = this.f1793b;
//        if (aVar != null) {
//            aVar.onPageSelected(i);
//        }
    }

//    public IPagerNavigator getNavigator() {
//        return this.f1793b;
//    }

//    public void setNavigator(IPagerNavigator aVar) {
//        IPagerNavigator aVar2 = this.f1793b;
//        if (aVar2 != aVar) {
//            if (aVar2 != null) {
//                aVar2.notifyDataSetChanged();
//            }
//            this.f1793b = aVar;
//            removeAllViews();
//            if (this.f1793b instanceof View) {
//                addView((View) this.f1793b, new FrameLayout.LayoutParams(-1, -1));
//                this.f1793b.notify();
//            }
//        }
//    }

    public MagicIndicator(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    /* renamed from: a */
//    public void mo15299a(int i) {
//        IPagerNavigator aVar = this.f1793b;
//        if (aVar != null) {
//            aVar.onPageScrollStateChanged(i);
//        }
//    }
}
