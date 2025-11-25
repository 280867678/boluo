package com.example.boluouitest2zhibo.util;

import android.content.Context;
import android.graphics.Typeface;
import android.view.View;

import androidx.viewpager.widget.ViewPager;

import com.example.boluouitest2zhibo.TitleView.DotPagerIndicator;
import com.example.boluouitest2zhibo.TitleView.SimplePagerTitleView;

import java.util.List;

public class CustomMagicIndicatorUtil {



    /* compiled from: CustomMagicIndicatorUtil.java */
    /* renamed from: e.c.a.k.m$a */
    /* loaded from: classes.dex */
    public static class C4240a extends SimplePagerTitleView {
        public C4240a(Context context) {
            super(context);
        }

        @Override // com.comod.view.magicindicator.buildins.commonnavigator.titles.SimplePagerTitleView, p067e.p130f.p148b.p149a.p151e.p152c.p153a.IPagerTitleView
        /* renamed from: a */
        public void mo8979a(int i, int i2) {
            super.mo8979a(i, i2);
            setTypeface(Typeface.DEFAULT);
        }

        @Override // com.comod.view.magicindicator.buildins.commonnavigator.titles.SimplePagerTitleView, p067e.p130f.p148b.p149a.p151e.p152c.p153a.IPagerTitleView
        /* renamed from: b */
        public void mo8977b(int i, int i2) {
            super.mo8977b(i, i2);
            setTypeface(Typeface.DEFAULT_BOLD);
        }
    }





    /* renamed from: a */
    public static SimplePagerTitleView m9466a(Context context, final int i, List<String> list, final ViewPager viewPager, int i2, int i3, int i4) {
        C4240a aVar = new C4240a(context);
        aVar.setText(list.get(i));
        aVar.setTextSize(i2);
        aVar.setNormalColor(i3);
        aVar.setSelectedColor(i4);
        aVar.setOnClickListener(new View.OnClickListener() { // from class: e.c.a.k.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                viewPager.setCurrentItem(i);
            }
        });
        return aVar;
    }



    /* renamed from: a */
    public static DotPagerIndicator m9469a(Context context, int i) {
        DotPagerIndicator dotPagerIndicator = new DotPagerIndicator(context);
        dotPagerIndicator.setColor(i);
        dotPagerIndicator.setXOffset(5.0f);
        dotPagerIndicator.setYOffset(15.0f);
        return dotPagerIndicator;
    }





}
