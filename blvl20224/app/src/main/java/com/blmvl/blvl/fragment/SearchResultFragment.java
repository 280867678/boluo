package com.blmvl.blvl.fragment;

import android.content.Context;
import android.os.Bundle;
import android.support.v4.view.ViewPager;
import android.view.View;
import com.comod.baselib.adapter.CommonPagerAdapter;
import com.comod.baselib.fragment.AbsFragment;
import com.comod.view.magicindicator.MagicIndicator;
import com.comod.view.magicindicator.buildins.commonnavigator.CommonNavigator;
import e.c.a.k.m;
import e.f.b.a.e.c.a.c;
import e.f.b.a.e.c.a.d;
import java.util.ArrayList;
import java.util.List;
import me.pzyhe.gdlrup.R;

/* loaded from: classes.dex */
public class SearchResultFragment extends AbsFragment {

    /* renamed from: b  reason: collision with root package name */
    public MagicIndicator f846b;

    /* renamed from: c  reason: collision with root package name */
    public ViewPager f847c;

    /* renamed from: d  reason: collision with root package name */
    public List<String> f848d = null;

    /* renamed from: e  reason: collision with root package name */
    public String f849e;

    /* loaded from: classes.dex */
    public class a extends e.f.b.a.e.c.a.a {
        public a() {
        }

        @Override // e.f.b.a.e.c.a.a
        public int a() {
            if (SearchResultFragment.this.f848d == null) {
                return 0;
            }
            return SearchResultFragment.this.f848d.size();
        }

        @Override // e.f.b.a.e.c.a.a
        public d a(Context context, int i2) {
            return m.a(context, i2, SearchResultFragment.this.f848d, SearchResultFragment.this.f847c, 16, SearchResultFragment.this.getResources().getColor(R.color.color_999), SearchResultFragment.this.getResources().getColor(R.color.color_1a));
        }

        @Override // e.f.b.a.e.c.a.a
        public c a(Context context) {
            return m.a(context, SearchResultFragment.this.getResources().getColor(R.color.color_fcd935));
        }
    }

    public final void initView(View view) {
        this.f846b = (MagicIndicator) view.findViewById(R.id.indicator);
        this.f847c = (ViewPager) view.findViewById(R.id.viewPager);
    }

    @Override // com.comod.baselib.fragment.AbsFragment
    public int r() {
        return R.layout.fragment_search_result_out;
    }

    public final void t() {
        try {
            ArrayList arrayList = new ArrayList();
            arrayList.add(SearchResultVideoFragment.a(this.f849e));
            arrayList.add(SearchResultUserFragment.b(this.f849e));
            this.f847c.setAdapter(new CommonPagerAdapter(getChildFragmentManager(), arrayList));
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public final void v() {
        this.f848d = new ArrayList();
        this.f848d.add(getResources().getString(R.string.str_video));
        this.f848d.add(getResources().getString(R.string.str_user));
    }

    public final void w() {
        CommonNavigator commonNavigator = new CommonNavigator(getContext());
        commonNavigator.setAdapter(new a());
        this.f846b.setNavigator(commonNavigator);
        e.f.b.a.c.a(this.f846b, this.f847c);
    }

    public static SearchResultFragment a(String str) {
        SearchResultFragment searchResultFragment = new SearchResultFragment();
        Bundle bundle = new Bundle();
        bundle.putString("keyword", str);
        searchResultFragment.setArguments(bundle);
        return searchResultFragment;
    }

    @Override // com.comod.baselib.fragment.AbsFragment
    public void a(View view) {
        if (getArguments() != null) {
            this.f849e = getArguments().getString("keyword");
            initView(view);
            v();
            t();
            w();
        }
    }
}
