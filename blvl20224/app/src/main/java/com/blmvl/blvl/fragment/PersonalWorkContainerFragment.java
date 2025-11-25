package com.blmvl.blvl.fragment;

import android.content.Context;
import android.view.View;
import com.comod.baselib.adapter.CommonPagerAdapter;
import com.comod.baselib.fragment.AbsLazyFragment;
import com.comod.baselib.view.MyViewPager;
import com.comod.view.magicindicator.MagicIndicator;
import com.comod.view.magicindicator.buildins.commonnavigator.CommonNavigator;
import e.c.a.k.m;
import e.c.a.k.n;
import e.f.b.a.e.c.a.c;
import e.f.b.a.e.c.a.d;
import java.util.ArrayList;
import java.util.List;
import me.pzyhe.gdlrup.R;

/* loaded from: classes.dex */
public class PersonalWorkContainerFragment extends AbsLazyFragment {

    /* renamed from: e  reason: collision with root package name */
    public MagicIndicator f815e;

    /* renamed from: f  reason: collision with root package name */
    public MyViewPager f816f;

    /* renamed from: g  reason: collision with root package name */
    public List<String> f817g = null;

    /* renamed from: h  reason: collision with root package name */
    public int f818h;

    /* renamed from: i  reason: collision with root package name */
    public int f819i;

    /* loaded from: classes.dex */
    public class a extends e.f.b.a.e.c.a.a {
        public a() {
        }

        @Override // e.f.b.a.e.c.a.a
        public int a() {
            if (PersonalWorkContainerFragment.this.f817g == null) {
                return 0;
            }
            return PersonalWorkContainerFragment.this.f817g.size();
        }

        @Override // e.f.b.a.e.c.a.a
        public d a(Context context, int i2) {
            return m.a(context, i2, PersonalWorkContainerFragment.this.f817g, PersonalWorkContainerFragment.this.f816f, 15, PersonalWorkContainerFragment.this.getResources().getColor(R.color.color_999), PersonalWorkContainerFragment.this.getResources().getColor(R.color.color_1a));
        }

        @Override // e.f.b.a.e.c.a.a
        public c a(Context context) {
            return m.a(context, PersonalWorkContainerFragment.this.getResources().getColor(R.color.color_fcd935));
        }
    }

    @Override // com.comod.baselib.fragment.AbsLazyFragment
    public void initView(View view) {
        if (getArguments() != null) {
            this.f818h = getArguments().getInt("key_uid");
            this.f819i = getArguments().getInt("key_type");
            b(view);
        }
    }

    @Override // com.comod.baselib.fragment.AbsLazyFragment
    public void onLazyLoad() {
        v();
        w();
    }

    @Override // com.comod.baselib.fragment.AbsFragment
    public int r() {
        return R.layout.fragment_personal_work_container;
    }

    public final void v() {
        ArrayList arrayList = new ArrayList();
        this.f817g = new ArrayList();
        int i2 = 2;
        int i3 = 1;
        if (this.f819i == 1) {
            i2 = 1;
        } else {
            i3 = 2;
        }
        arrayList.add(PersonalVideoListFragment.a(i2, this.f818h));
        this.f817g.add(n.a((int) R.string.str_video));
        arrayList.add(PersonalVideoCollectListFragment.a(i3, this.f818h));
        this.f817g.add(n.a((int) R.string.str_video_collect));
        this.f816f.setAdapter(new CommonPagerAdapter(getChildFragmentManager(), arrayList));
    }

    public final void w() {
        try {
            CommonNavigator commonNavigator = new CommonNavigator(getContext());
            commonNavigator.setAdapter(new a());
            this.f815e.setNavigator(commonNavigator);
            e.f.b.a.c.a(this.f815e, this.f816f);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public final void b(View view) {
        this.f815e = (MagicIndicator) view.findViewById(R.id.indicator);
        this.f816f = (MyViewPager) view.findViewById(R.id.viewPager);
    }
}
