package com.example.boluouitest2zhibo.ViewPager.IPagerIndicator;


import com.example.boluouitest2zhibo.ViewPager.PositionData;

import java.util.List;

/* renamed from: e.f.b.a.e.c.a.c */
/* loaded from: classes.dex */
public interface IPagerIndicator {
    /* renamed from: a */
    void mo8980a(List<PositionData> list);

    void onPageScrollStateChanged(int i);

    void onPageScrolled(int i, float f, int i2);

    void onPageSelected(int i);
}
