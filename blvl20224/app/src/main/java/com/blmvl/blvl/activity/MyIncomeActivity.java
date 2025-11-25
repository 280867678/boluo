package com.blmvl.blvl.activity;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.widget.LinearLayout;
import com.blmvl.blvl.activity.MyIncomeActivity;
import com.blmvl.blvl.fragment.PromoteIncomeFragment;
import com.blmvl.blvl.fragment.VideoIncomeFragment;
import com.comod.baselib.adapter.CommonPagerAdapter;
import com.comod.baselib.view.MyViewPager;
import com.comod.view.magicindicator.MagicIndicator;
import com.comod.view.magicindicator.buildins.commonnavigator.CommonNavigator;
import com.comod.view.magicindicator.buildins.commonnavigator.indicators.LinePagerIndicator;
import com.comod.view.magicindicator.ext.titles.ScaleTransitionPagerTitleView;
import e.c.a.k.n;
import e.c.a.k.v;
import e.f.b.a.e.b;
import e.f.b.a.e.c.a.c;
import e.f.b.a.e.c.a.d;
import java.util.ArrayList;
import java.util.List;
import me.pzyhe.gdlrup.R;

/* loaded from: classes.dex */
public class MyIncomeActivity extends AbsActivity {

    /* renamed from: b  reason: collision with root package name */
    public MagicIndicator f368b;

    /* renamed from: c  reason: collision with root package name */
    public MyViewPager f369c;

    /* renamed from: d  reason: collision with root package name */
    public List<String> f370d = null;

    /* renamed from: e  reason: collision with root package name */
    public int f371e = 0;

    /* loaded from: classes.dex */
    public class a extends e.f.b.a.e.c.a.a {
        public a() {
        }

        @Override // e.f.b.a.e.c.a.a
        public int a() {
            if (MyIncomeActivity.this.f370d == null) {
                return 0;
            }
            return MyIncomeActivity.this.f370d.size();
        }

        @Override // e.f.b.a.e.c.a.a
        public float b(Context context, int i2) {
            return 1.0f;
        }

        @Override // e.f.b.a.e.c.a.a
        public d a(Context context, final int i2) {
            ScaleTransitionPagerTitleView scaleTransitionPagerTitleView = new ScaleTransitionPagerTitleView(context);
            scaleTransitionPagerTitleView.setText((CharSequence) MyIncomeActivity.this.f370d.get(i2));
            scaleTransitionPagerTitleView.setTextSize(16.0f);
            scaleTransitionPagerTitleView.setNormalColor(MyIncomeActivity.this.getResources().getColor(R.color.color_666));
            scaleTransitionPagerTitleView.setSelectedColor(MyIncomeActivity.this.getResources().getColor(R.color.color_d7ab64));
            scaleTransitionPagerTitleView.setOnClickListener(new View.OnClickListener() { // from class: e.c.a.c.j0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    a.this.a(i2, view);
                }
            });
            return scaleTransitionPagerTitleView;
        }

        public /* synthetic */ void a(int i2, View view) {
            MyIncomeActivity.this.f369c.setCurrentItem(i2);
        }

        @Override // e.f.b.a.e.c.a.a
        public c a(Context context) {
            LinePagerIndicator linePagerIndicator = new LinePagerIndicator(context);
            linePagerIndicator.setMode(2);
            linePagerIndicator.setLineHeight(b.a(context, 3.0d));
            linePagerIndicator.setLineWidth(b.a(context, 16.0d));
            linePagerIndicator.setStartInterpolator(new AccelerateInterpolator());
            linePagerIndicator.setEndInterpolator(new DecelerateInterpolator(1.5f));
            linePagerIndicator.setColors(Integer.valueOf(MyIncomeActivity.this.getResources().getColor(R.color.color_d7ab64)));
            return linePagerIndicator;
        }
    }

    public final void G() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(VideoIncomeFragment.newInstance());
        arrayList.add(PromoteIncomeFragment.newInstance());
        this.f369c.setAdapter(new CommonPagerAdapter(getSupportFragmentManager(), arrayList));
    }

    public final void N() {
        this.f370d = new ArrayList();
        this.f370d.add(n.a((int) R.string.str_video_income));
        this.f370d.add(n.a((int) R.string.str_promote_income));
    }

    public final void Q() {
        try {
            CommonNavigator commonNavigator = new CommonNavigator(this);
            commonNavigator.setAdjustMode(true);
            commonNavigator.setAdapter(new a());
            this.f368b.setNavigator(commonNavigator);
            LinearLayout titleContainer = commonNavigator.getTitleContainer();
            titleContainer.setShowDividers(2);
            titleContainer.setDividerPadding(e.f.a.d.n.a(this, 15));
            titleContainer.setDividerDrawable(getResources().getDrawable(R.drawable.vertical_line_color_ccc));
            e.f.b.a.c.a(this.f368b, this.f369c);
            this.f369c.setCurrentItem(this.f371e);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public final void R() {
        this.f368b = (MagicIndicator) findViewById(R.id.indicator);
        this.f369c = (MyViewPager) findViewById(R.id.viewPager);
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    public int z() {
        return R.layout.activity_my_income;
    }

    public static void a(Context context, int i2) {
        Intent intent = new Intent(context, MyIncomeActivity.class);
        intent.putExtra("index", i2);
        context.startActivity(intent);
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    public void a(Bundle bundle) {
        d(getString(R.string.str_my_income));
        c(getString(R.string.str_withdraw_record));
        this.f371e = getIntent().getIntExtra("index", 0);
        R();
        findViewById(R.id.tv_sub_title).setOnClickListener(new View.OnClickListener() { // from class: e.c.a.c.k0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MyIncomeActivity.this.a(view);
            }
        });
        N();
        G();
        Q();
        v.a("BL_MY_INCOME_PAGE");
    }

    public /* synthetic */ void a(View view) {
        WithdrawRecordActivity.a(this);
    }
}
