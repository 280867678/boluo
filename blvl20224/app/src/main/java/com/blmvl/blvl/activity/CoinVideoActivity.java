package com.blmvl.blvl.activity;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.support.v4.view.ViewPager;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.blmvl.blvl.activity.CoinVideoActivity;
import com.blmvl.blvl.fragment.BoughtVideoListFragment;
import com.blmvl.blvl.fragment.CoinVideoFragment;
import com.comod.baselib.adapter.CommonPagerAdapter;
import com.comod.view.magicindicator.MagicIndicator;
import com.comod.view.magicindicator.buildins.commonnavigator.CommonNavigator;
import com.comod.view.magicindicator.buildins.commonnavigator.titles.CommonPagerTitleView;
import e.c.a.k.v;
import e.f.b.a.e.c.a.c;
import e.f.b.a.e.c.a.d;
import java.util.ArrayList;
import java.util.List;
import me.pzyhe.gdlrup.R;

/* loaded from: classes.dex */
public class CoinVideoActivity extends AbsActivity {

    /* renamed from: b  reason: collision with root package name */
    public ViewPager f226b;

    /* renamed from: c  reason: collision with root package name */
    public MagicIndicator f227c;

    /* renamed from: d  reason: collision with root package name */
    public List<String> f228d = null;

    /* renamed from: e  reason: collision with root package name */
    public List<Integer> f229e = null;

    /* loaded from: classes.dex */
    public class a extends e.f.b.a.e.c.a.a {

        /* renamed from: com.blmvl.blvl.activity.CoinVideoActivity$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public class C0007a implements CommonPagerTitleView.b {

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ TextView f231a;

            /* renamed from: b  reason: collision with root package name */
            public final /* synthetic */ ImageView f232b;

            public C0007a(a aVar, TextView textView, ImageView imageView) {
                this.f231a = textView;
                this.f232b = imageView;
            }

            @Override // com.comod.view.magicindicator.buildins.commonnavigator.titles.CommonPagerTitleView.b
            public void a(int i2, int i3) {
                this.f231a.setSelected(false);
                this.f232b.setSelected(false);
            }

            @Override // com.comod.view.magicindicator.buildins.commonnavigator.titles.CommonPagerTitleView.b
            public void a(int i2, int i3, float f2, boolean z) {
            }

            @Override // com.comod.view.magicindicator.buildins.commonnavigator.titles.CommonPagerTitleView.b
            public void b(int i2, int i3) {
                this.f231a.setSelected(true);
                this.f232b.setSelected(true);
            }

            @Override // com.comod.view.magicindicator.buildins.commonnavigator.titles.CommonPagerTitleView.b
            public void b(int i2, int i3, float f2, boolean z) {
            }
        }

        public a() {
        }

        @Override // e.f.b.a.e.c.a.a
        public int a() {
            if (CoinVideoActivity.this.f228d == null) {
                return 0;
            }
            return CoinVideoActivity.this.f228d.size();
        }

        @Override // e.f.b.a.e.c.a.a
        public c a(Context context) {
            return null;
        }

        @Override // e.f.b.a.e.c.a.a
        public d a(Context context, final int i2) {
            CommonPagerTitleView commonPagerTitleView = new CommonPagerTitleView(context);
            View inflate = LayoutInflater.from(context).inflate(R.layout.tab_coin_video_view, (ViewGroup) null);
            ImageView imageView = (ImageView) inflate.findViewById(R.id.img_tab_title);
            TextView textView = (TextView) inflate.findViewById(R.id.tv_tab_title);
            textView.setText((CharSequence) CoinVideoActivity.this.f228d.get(i2));
            imageView.setImageResource(((Integer) CoinVideoActivity.this.f229e.get(i2)).intValue());
            commonPagerTitleView.setContentView(inflate);
            commonPagerTitleView.setOnClickListener(new View.OnClickListener() { // from class: e.c.a.c.j
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    a.this.a(i2, view);
                }
            });
            commonPagerTitleView.setOnPagerTitleChangeListener(new C0007a(this, textView, imageView));
            return commonPagerTitleView;
        }

        public /* synthetic */ void a(int i2, View view) {
            CoinVideoActivity.this.f226b.setCurrentItem(i2);
        }
    }

    public final void G() {
        try {
            this.f228d = new ArrayList();
            this.f228d.add(getString(R.string.str_plaza));
            this.f228d.add(getString(R.string.str_bought));
            this.f229e = new ArrayList();
            this.f229e.add(Integer.valueOf((int) R.drawable.ic_tab_coin_selector));
            this.f229e.add(Integer.valueOf((int) R.drawable.ic_tab_coin_buy_selector));
            ArrayList arrayList = new ArrayList();
            arrayList.add(CoinVideoFragment.newInstance());
            arrayList.add(BoughtVideoListFragment.newInstance());
            this.f226b.setAdapter(new CommonPagerAdapter(getSupportFragmentManager(), arrayList));
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public final void N() {
        try {
            CommonNavigator commonNavigator = new CommonNavigator(this);
            commonNavigator.setAdjustMode(true);
            commonNavigator.setAdapter(new a());
            this.f227c.setNavigator(commonNavigator);
            e.f.b.a.c.a(this.f227c, this.f226b);
            this.f226b.setCurrentItem(0);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public final void Q() {
        this.f226b = (ViewPager) findViewById(R.id.viewPager);
        this.f227c = (MagicIndicator) findViewById(R.id.indicator);
        d("鑽石廣場");
        v.a("BL_COIN_VIDEO_PAGE");
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    public int z() {
        return R.layout.activity_coin_video;
    }

    public static void a(Context context) {
        context.startActivity(new Intent(context, CoinVideoActivity.class));
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    public void a(Bundle bundle) {
        Q();
        G();
        N();
    }
}
