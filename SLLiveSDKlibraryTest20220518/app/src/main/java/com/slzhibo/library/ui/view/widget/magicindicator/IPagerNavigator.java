package com.slzhibo.library.ui.view.widget.magicindicator;



/* renamed from: com.slzhibo.library.ui.view.widget.magicindicator.abs.IPagerNavigator */
/* loaded from: classes6.dex */
public interface IPagerNavigator {
    void notifyDataSetChanged();

    void onAttachToMagicIndicator();

    void onDetachFromMagicIndicator();

    void onPageScrollStateChanged(int i);

    void onPageScrolled(int i, float f, int i2);

    void onPageSelected(int i);
}

