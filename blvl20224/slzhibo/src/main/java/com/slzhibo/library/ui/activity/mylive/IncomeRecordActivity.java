package com.slzhibo.library.ui.activity.mylive;

import android.content.Context;
import android.os.Bundle;
import android.support.v4.app.FragmentManager;
import android.support.v4.content.ContextCompat;
import android.support.v4.view.ViewPager;
import android.view.View;
import com.slzhibo.library.R$color;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.base.BaseActivity;
import com.slzhibo.library.base.BaseFragment;
import com.slzhibo.library.model.LabelEntity;
import com.slzhibo.library.ui.activity.mylive.IncomeRecordActivity;
import com.slzhibo.library.ui.adapter.HomeMenuTagAdapter;
import com.slzhibo.library.ui.fragment.ConsumeFragment;
import com.slzhibo.library.ui.fragment.IncomeFragment;
import com.slzhibo.library.ui.view.widget.magicindicator.MagicIndicator;
import com.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.CommonNavigator;
import com.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.indicators.LinePagerIndicator;
import com.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.titles.SimplePagerTitleView;
import com.slzhibo.library.utils.ConstantUtils;
import e.t.a.h.f.k.u.e.c.a.c;
import e.t.a.h.f.k.u.e.c.a.d;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public class IncomeRecordActivity extends BaseActivity {
    public boolean n = false;

    /* loaded from: classes2.dex */
    public class a extends e.t.a.h.f.k.u.e.c.a.a {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ List f3349b;

        /* renamed from: c  reason: collision with root package name */
        public final /* synthetic */ List f3350c;

        /* renamed from: d  reason: collision with root package name */
        public final /* synthetic */ ViewPager f3351d;

        public a(List list, List list2, ViewPager viewPager) {
            this.f3349b = list;
            this.f3350c = list2;
            this.f3351d = viewPager;
        }

        @Override // e.t.a.h.f.k.u.e.c.a.a
        public int a() {
            List list = this.f3349b;
            if (list == null) {
                return 0;
            }
            return list.size();
        }

        @Override // e.t.a.h.f.k.u.e.c.a.a
        public d a(Context context, final int i2) {
            SimplePagerTitleView simplePagerTitleView = new SimplePagerTitleView(context);
            simplePagerTitleView.setText(((LabelEntity) this.f3350c.get(i2)).name);
            simplePagerTitleView.setTextSize(18.0f);
            simplePagerTitleView.setNormalColor(ContextCompat.getColor(context, R$color.fq_tab_menu_text_color));
            simplePagerTitleView.setSelectedColor(ContextCompat.getColor(context, this.f3349b.size() == 1 ? R$color.fq_colorTextTitlePrimary : R$color.fq_tab_menu_text_select_color));
            final ViewPager viewPager = this.f3351d;
            simplePagerTitleView.setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.a.c.c1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewPager.this.setCurrentItem(i2, false);
                }
            });
            return simplePagerTitleView;
        }

        @Override // e.t.a.h.f.k.u.e.c.a.a
        public c a(Context context) {
            LinePagerIndicator linePagerIndicator = new LinePagerIndicator(context);
            int i2 = 0;
            linePagerIndicator.setColors(Integer.valueOf(ContextCompat.getColor(IncomeRecordActivity.this.f3100c, R$color.fq_tab_menu_text_select_color)));
            linePagerIndicator.setLineHeight(e.b.a.b.d.a(2.0f));
            linePagerIndicator.setLineWidth(e.b.a.b.d.a(30.0f));
            linePagerIndicator.setRoundRadius(e.b.a.b.d.a(3.0f));
            linePagerIndicator.setMode(2);
            if (this.f3349b.size() <= 1) {
                i2 = 4;
            }
            linePagerIndicator.setVisibility(i2);
            return linePagerIndicator;
        }
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public int B() {
        return R$layout.fq_activity_income_record;
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void G() {
        super.G();
        findViewById(R$id.ctv_back).setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.a.c.d1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                IncomeRecordActivity.this.a(view);
            }
        });
    }

    public final List<BaseFragment> h0() {
        ArrayList arrayList = new ArrayList();
        if (this.n) {
            arrayList.add(IncomeFragment.newInstance());
        }
        arrayList.add(ConsumeFragment.newInstance());
        return arrayList;
    }

    public final List<LabelEntity> i0() {
        ArrayList arrayList = new ArrayList();
        if (this.n) {
            arrayList.add(new LabelEntity(getString(R$string.fq_my_live_income_detail)));
        }
        arrayList.add(new LabelEntity(getString(R$string.fq_my_live_consume_detail)));
        return arrayList;
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void initView(Bundle bundle) {
        setTitle(getString(R$string.fq_my_live_income_record));
        this.n = getIntent().getBooleanExtra(ConstantUtils.IS_AUTH, false);
        a(this.f3100c, getSupportFragmentManager(), (MagicIndicator) findViewById(R$id.magic_indicator), (ViewPager) findViewById(R$id.view_pager), h0(), i0(), 0);
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public e.t.a.e.a z() {
        return null;
    }

    public /* synthetic */ void a(View view) {
        onBackPressed();
    }

    public final void a(Context context, FragmentManager fragmentManager, MagicIndicator magicIndicator, ViewPager viewPager, List<BaseFragment> list, List<LabelEntity> list2, int i2) {
        magicIndicator.setBackgroundColor(ContextCompat.getColor(context, R$color.fq_colorWhite));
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
