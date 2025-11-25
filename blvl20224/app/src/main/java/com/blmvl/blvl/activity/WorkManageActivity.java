package com.blmvl.blvl.activity;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import com.blmvl.blvl.activity.WorkManageActivity;
import com.blmvl.blvl.fragment.VideoCollectListManageFragment;
import com.blmvl.blvl.fragment.VideoManageFragment;
import com.comod.baselib.adapter.CommonPagerAdapter;
import com.comod.baselib.view.MyViewPager;
import com.comod.view.magicindicator.MagicIndicator;
import com.comod.view.magicindicator.buildins.commonnavigator.CommonNavigator;
import com.comod.view.magicindicator.ext.titles.ScaleTransitionPagerTitleView;
import e.c.a.k.n;
import e.c.a.k.v;
import e.f.a.d.s;
import e.f.b.a.e.c.a.c;
import e.f.b.a.e.c.a.d;
import java.util.ArrayList;
import java.util.List;
import me.pzyhe.gdlrup.R;

/* loaded from: classes.dex */
public class WorkManageActivity extends AbsActivity {

    /* renamed from: b  reason: collision with root package name */
    public MagicIndicator f660b;

    /* renamed from: c  reason: collision with root package name */
    public MyViewPager f661c;

    /* renamed from: d  reason: collision with root package name */
    public List<String> f662d = null;

    /* loaded from: classes.dex */
    public class a extends e.f.b.a.e.c.a.a {
        public a() {
        }

        @Override // e.f.b.a.e.c.a.a
        public int a() {
            if (WorkManageActivity.this.f662d == null) {
                return 0;
            }
            return WorkManageActivity.this.f662d.size();
        }

        @Override // e.f.b.a.e.c.a.a
        public c a(Context context) {
            return null;
        }

        @Override // e.f.b.a.e.c.a.a
        public float b(Context context, int i2) {
            return 1.0f;
        }

        @Override // e.f.b.a.e.c.a.a
        public d a(Context context, final int i2) {
            ScaleTransitionPagerTitleView scaleTransitionPagerTitleView = new ScaleTransitionPagerTitleView(context);
            scaleTransitionPagerTitleView.setText((CharSequence) WorkManageActivity.this.f662d.get(i2));
            scaleTransitionPagerTitleView.setTextSize(18.0f);
            scaleTransitionPagerTitleView.setNormalColor(WorkManageActivity.this.getResources().getColor(R.color.color_80));
            scaleTransitionPagerTitleView.setSelectedColor(WorkManageActivity.this.getResources().getColor(R.color.color_1a));
            scaleTransitionPagerTitleView.setOnClickListener(new View.OnClickListener() { // from class: e.c.a.c.m2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    a.this.a(i2, view);
                }
            });
            return scaleTransitionPagerTitleView;
        }

        public /* synthetic */ void a(int i2, View view) {
            WorkManageActivity.this.f661c.setCurrentItem(i2);
        }
    }

    public final void G() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(VideoManageFragment.newInstance());
        arrayList.add(VideoCollectListManageFragment.newInstance());
        CommonPagerAdapter commonPagerAdapter = new CommonPagerAdapter(getSupportFragmentManager(), arrayList);
        this.f661c.setOffscreenPageLimit(2);
        this.f661c.setAdapter(commonPagerAdapter);
    }

    public final void N() {
        this.f662d = new ArrayList();
        this.f662d.add(n.a((int) R.string.str_video));
        this.f662d.add(n.a((int) R.string.str_video_collect));
    }

    public final void Q() {
        try {
            CommonNavigator commonNavigator = new CommonNavigator(this);
            commonNavigator.setAdjustMode(true);
            commonNavigator.setAdapter(new a());
            this.f660b.setNavigator(commonNavigator);
            e.f.b.a.c.a(this.f660b, this.f661c);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public final void R() {
        this.f660b = (MagicIndicator) findViewById(R.id.indicator);
        this.f661c = (MyViewPager) findViewById(R.id.viewPager);
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    public void subTitleClick(View view) {
        super.subTitleClick(view);
        UploadManageActivity.a(this);
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    public int z() {
        return R.layout.activity_work_manage;
    }

    public static void a(Context context) {
        s.a(context, WorkManageActivity.class);
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    public void a(Bundle bundle) {
        c(getString(R.string.str_upload_management));
        R();
        N();
        G();
        Q();
        v.a("BL_WORK_MANAGE_PAGE");
    }
}
