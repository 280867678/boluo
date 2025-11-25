package com.slzhibo.library.ui.activity.mylive;

import android.content.Context;
import android.os.Bundle;
import android.support.v4.app.FragmentManager;
import android.support.v4.content.ContextCompat;
import android.support.v4.view.ViewPager;
import android.view.View;
import com.slzhibo.library.R$array;
import com.slzhibo.library.R$color;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.base.BaseActivity;
import com.slzhibo.library.base.BaseFragment;
import com.slzhibo.library.model.LabelEntity;
import com.slzhibo.library.ui.adapter.HomeMenuTagAdapter;
import com.slzhibo.library.ui.fragment.WearCenterSpeakMedalFragment;
import com.slzhibo.library.ui.view.widget.DrawableTransitionPagerTitleView;
import com.slzhibo.library.ui.view.widget.magicindicator.MagicIndicator;
import com.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.CommonNavigator;
import com.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.indicators.LinePagerIndicator;
import e.t.a.h.f.k.u.e.c.a.c;
import e.t.a.h.f.k.u.e.c.a.d;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public class WearCenterActivity extends BaseActivity {
    public int n = 0;

    /* loaded from: classes2.dex */
    public class a extends e.t.a.h.f.k.u.e.c.a.a {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ List f3380b;

        /* renamed from: c  reason: collision with root package name */
        public final /* synthetic */ List f3381c;

        /* renamed from: d  reason: collision with root package name */
        public final /* synthetic */ ViewPager f3382d;

        public a(List list, List list2, ViewPager viewPager) {
            this.f3380b = list;
            this.f3381c = list2;
            this.f3382d = viewPager;
        }

        @Override // e.t.a.h.f.k.u.e.c.a.a
        public int a() {
            List list = this.f3380b;
            if (list == null) {
                return 0;
            }
            return list.size();
        }

        @Override // e.t.a.h.f.k.u.e.c.a.a
        public d a(Context context, final int i2) {
            DrawableTransitionPagerTitleView drawableTransitionPagerTitleView = new DrawableTransitionPagerTitleView(context);
            drawableTransitionPagerTitleView.setText(((LabelEntity) this.f3381c.get(i2)).name);
            drawableTransitionPagerTitleView.setTextSize(2, 14.0f);
            drawableTransitionPagerTitleView.setNormalColor(ContextCompat.getColor(context, R$color.fq_tab_menu_text_color));
            drawableTransitionPagerTitleView.setSelectedColor(ContextCompat.getColor(context, R$color.image_color_white));
            final ViewPager viewPager = this.f3382d;
            drawableTransitionPagerTitleView.setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.a.c.u2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewPager.this.setCurrentItem(i2, false);
                }
            });
            return drawableTransitionPagerTitleView;
        }

        @Override // e.t.a.h.f.k.u.e.c.a.a
        public c a(Context context) {
            LinePagerIndicator linePagerIndicator = new LinePagerIndicator(context);
            linePagerIndicator.setColors(Integer.valueOf(ContextCompat.getColor(WearCenterActivity.this.f3100c, R$color.fq_color_transparent)));
            linePagerIndicator.setMode(1);
            return linePagerIndicator;
        }
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public int B() {
        return R$layout.fq_activity_wear_center;
    }

    public final List<BaseFragment> h0() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(WearCenterSpeakMedalFragment.newInstance());
        return arrayList;
    }

    public final List<LabelEntity> i0() {
        ArrayList arrayList = new ArrayList();
        for (String str : getResources().getStringArray(R$array.fq_achieve_wear_center_menu)) {
            arrayList.add(new LabelEntity(str));
        }
        return arrayList;
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void initView(Bundle bundle) {
        i(R$string.fq_achieve_wear_center);
        a(this.f3100c, getSupportFragmentManager(), (MagicIndicator) findViewById(R$id.magic_indicator), (ViewPager) findViewById(R$id.view_pager), h0(), i0(), this.n);
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public e.t.a.e.a z() {
        return null;
    }

    public final void a(Context context, FragmentManager fragmentManager, MagicIndicator magicIndicator, ViewPager viewPager, List<BaseFragment> list, List<LabelEntity> list2, int i2) {
        viewPager.setAdapter(new HomeMenuTagAdapter(list, list2, fragmentManager));
        CommonNavigator commonNavigator = new CommonNavigator(context);
        commonNavigator.setAdapter(new a(list, list2, viewPager));
        magicIndicator.setNavigator(commonNavigator);
        e.t.a.h.f.k.u.c.a(magicIndicator, viewPager);
        viewPager.setOffscreenPageLimit(list.size());
        viewPager.setCurrentItem(i2, false);
    }
}
