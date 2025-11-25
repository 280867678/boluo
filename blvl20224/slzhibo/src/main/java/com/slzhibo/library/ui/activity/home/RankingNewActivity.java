package com.slzhibo.library.ui.activity.home;

import android.content.Context;
import android.os.Bundle;
import android.support.v4.app.FragmentManager;
import android.support.v4.content.ContextCompat;
import android.support.v4.view.ViewPager;
import android.view.View;
import android.widget.ImageView;
import com.slzhibo.library.R$array;
import com.slzhibo.library.R$color;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.base.BaseActivity;
import com.slzhibo.library.base.BaseFragment;
import com.slzhibo.library.model.LabelEntity;
import com.slzhibo.library.ui.activity.home.RankingNewActivity;
import com.slzhibo.library.ui.adapter.HomeMenuTagAdapter;
import com.slzhibo.library.ui.fragment.RankingTabFragment;
import com.slzhibo.library.ui.fragment.RankingWeekStarFragment;
import com.slzhibo.library.ui.view.widget.ScaleTransitionPagerTitleView;
import com.slzhibo.library.ui.view.widget.magicindicator.MagicIndicator;
import com.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.CommonNavigator;
import com.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.indicators.LinePagerIndicator;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.SysConfigInfoManager;
import e.t.a.h.f.k.u.e.c.a.c;
import e.t.a.h.f.k.u.e.c.a.d;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes2.dex */
public class RankingNewActivity extends BaseActivity {
    public ImageView n;
    public int o = 0;
    public ArrayList<String> p = null;

    /* loaded from: classes2.dex */
    public class a extends e.t.a.h.f.k.u.e.c.a.a {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ List f3133b;

        /* renamed from: c  reason: collision with root package name */
        public final /* synthetic */ List f3134c;

        /* renamed from: d  reason: collision with root package name */
        public final /* synthetic */ ViewPager f3135d;

        public a(List list, List list2, ViewPager viewPager) {
            this.f3133b = list;
            this.f3134c = list2;
            this.f3135d = viewPager;
        }

        @Override // e.t.a.h.f.k.u.e.c.a.a
        public int a() {
            List list = this.f3133b;
            if (list == null) {
                return 0;
            }
            return list.size();
        }

        @Override // e.t.a.h.f.k.u.e.c.a.a
        public d a(Context context, final int i2) {
            ScaleTransitionPagerTitleView scaleTransitionPagerTitleView = new ScaleTransitionPagerTitleView(context);
            scaleTransitionPagerTitleView.setText(((LabelEntity) this.f3134c.get(i2)).name);
            scaleTransitionPagerTitleView.setTextSize(20.0f);
            scaleTransitionPagerTitleView.setNormalColor(RankingNewActivity.this.j0());
            scaleTransitionPagerTitleView.setSelectedColor(RankingNewActivity.this.k(this.f3133b.size()));
            final ViewPager viewPager = this.f3135d;
            scaleTransitionPagerTitleView.setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.a.a.v
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewPager.this.setCurrentItem(i2, false);
                }
            });
            return scaleTransitionPagerTitleView;
        }

        @Override // e.t.a.h.f.k.u.e.c.a.a
        public c a(Context context) {
            LinePagerIndicator linePagerIndicator = new LinePagerIndicator(context);
            int i2 = 0;
            linePagerIndicator.setColors(Integer.valueOf(ContextCompat.getColor(RankingNewActivity.this.f3100c, R$color.fq_color_transparent)));
            linePagerIndicator.setLineHeight(e.b.a.b.d.a(0.0f));
            linePagerIndicator.setLineWidth(e.b.a.b.d.a(30.0f));
            linePagerIndicator.setRoundRadius(e.b.a.b.d.a(3.0f));
            linePagerIndicator.setMode(2);
            if (this.f3133b.size() <= 1) {
                i2 = 4;
            }
            linePagerIndicator.setVisibility(i2);
            return linePagerIndicator;
        }
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public int B() {
        return R$layout.fq_activity_ranking_new;
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void C() {
        super.C();
        this.f3102e.statusBarDarkFont(true).init();
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void G() {
        super.G();
        this.n.setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.a.a.w
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RankingNewActivity.this.a(view);
            }
        });
    }

    public final List<BaseFragment> h0() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(RankingTabFragment.a(4));
        arrayList.add(RankingTabFragment.a(5));
        ArrayList<String> arrayList2 = this.p;
        if (arrayList2 == null) {
            return arrayList;
        }
        Iterator<String> it = arrayList2.iterator();
        while (it.hasNext()) {
            String next = it.next();
            char c2 = 65535;
            if (next.hashCode() == -622460826 && next.equals(ConstantUtils.RANK_TYPE_WEEKSTAR)) {
                c2 = 0;
            }
            if (c2 == 0) {
                arrayList.add(RankingWeekStarFragment.newInstance());
            }
        }
        return arrayList;
    }

    public final List<LabelEntity> i0() {
        ArrayList arrayList = new ArrayList();
        String[] stringArray = getResources().getStringArray(R$array.fq_home_ranking_menu);
        arrayList.add(new LabelEntity(stringArray[0]));
        arrayList.add(new LabelEntity(stringArray[1]));
        ArrayList<String> arrayList2 = this.p;
        if (arrayList2 == null) {
            return arrayList;
        }
        Iterator<String> it = arrayList2.iterator();
        while (it.hasNext()) {
            String next = it.next();
            char c2 = 65535;
            if (next.hashCode() == -622460826 && next.equals(ConstantUtils.RANK_TYPE_WEEKSTAR)) {
                c2 = 0;
            }
            if (c2 == 0) {
                arrayList.add(new LabelEntity(stringArray[2]));
            }
        }
        return arrayList;
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void initView(Bundle bundle) {
        setTitle(R$string.fq_home_top);
        SysConfigInfoManager.getInstance().setEnableShowCurrentTop10(false);
        this.o = getIntent().getIntExtra(ConstantUtils.RESULT_FLAG, 0);
        this.p = getIntent().getStringArrayListExtra(ConstantUtils.RESULT_ITEM);
        this.n = (ImageView) findViewById(R$id.ctv_back);
        a(this.f3100c, getSupportFragmentManager(), (MagicIndicator) findViewById(R$id.magic_indicator), (ViewPager) findViewById(R$id.view_pager), h0(), i0(), this.o);
    }

    public final int j0() {
        return ContextCompat.getColor(this.f3100c, R$color.fq_tab_menu_text_color);
    }

    public final int k(int i2) {
        return ContextCompat.getColor(this.f3100c, i2 == 1 ? R$color.fq_colorTextTitlePrimary : R$color.fq_tab_menu_text_select_color);
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public e.t.a.e.a z() {
        return null;
    }

    public /* synthetic */ void a(View view) {
        onBackPressed();
    }

    public final void a(Context context, FragmentManager fragmentManager, MagicIndicator magicIndicator, ViewPager viewPager, List<BaseFragment> list, List<LabelEntity> list2, int i2) {
        viewPager.setAdapter(new HomeMenuTagAdapter(list, list2, fragmentManager));
        CommonNavigator commonNavigator = new CommonNavigator(context);
        commonNavigator.setAdjustMode(true);
        commonNavigator.setAdapter(new a(list, list2, viewPager));
        magicIndicator.setNavigator(commonNavigator);
        e.t.a.h.f.k.u.c.a(magicIndicator, viewPager);
        viewPager.setOffscreenPageLimit(list.size());
        viewPager.setCurrentItem(i2, false);
    }
}
