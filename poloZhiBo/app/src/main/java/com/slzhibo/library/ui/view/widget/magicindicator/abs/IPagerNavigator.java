package com.slzhibo.library.ui.view.widget.magicindicator.abs;

/* loaded from: classes3.dex */
public interface IPagerNavigator {
    void onAttachToMagicIndicator();

    void onDetachFromMagicIndicator();

    void onPageScrollStateChanged(int i);

    void onPageScrolled(int i, float f, int i2);

    void onPageSelected(int i);
}
