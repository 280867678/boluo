package com.blmvl.blvl.fragment;

import android.content.Context;
import android.support.v4.app.Fragment;
import android.support.v4.app.FragmentManager;
import android.support.v4.view.ViewPager;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.alibaba.fastjson.JSON;
import com.blmvl.blvl.activity.PostVideoActivity;
import com.blmvl.blvl.activity.SearchActivity;
import com.blmvl.blvl.activity.VideoDailyMoreActivity;
import com.blmvl.blvl.activity.VideoSortTagActivity;
import com.blmvl.blvl.bean.HomeTabItem;
import com.blmvl.blvl.event.GetGameInfoEvent;
import com.blmvl.blvl.fragment.HomeFragment;
import com.comod.baselib.fragment.AbsLazyFragment;
import e.c.a.k.m;
import e.f.a.d.a0;
import e.f.a.d.g;
import e.f.a.d.q0;
import e.f.a.d.v;
import e.f.b.a.e.c.a.d;
import h.a.a.c;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import me.pzyhe.gdlrup.R;

/* loaded from: classes.dex */
public class HomeFragment extends AbsLazyFragment {

    /* renamed from: e  reason: collision with root package name */
    public g f765e;

    /* renamed from: f  reason: collision with root package name */
    public ImageView f766f;

    /* renamed from: g  reason: collision with root package name */
    public LinearLayout f767g;

    /* renamed from: h  reason: collision with root package name */
    public LinearLayout f768h;

    /* renamed from: i  reason: collision with root package name */
    public View f769i;
    public ImageView j;
    public int k = 0;

    /* loaded from: classes.dex */
    public class a extends e.c.a.i.a {
        public a() {
        }

        @Override // e.c.a.i.a
        public void onSuccess(String str, String str2, boolean z, boolean z2) {
            super.onSuccess(str, str2, z, z2);
            try {
                if (!TextUtils.isEmpty(str)) {
                    HomeFragment.this.b(JSON.parseArray(str, HomeTabItem.class));
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    /* loaded from: classes.dex */
    public class b extends g {

        /* renamed from: c  reason: collision with root package name */
        public final /* synthetic */ List f771c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Context context, View view, List list, List list2, List list3, FragmentManager fragmentManager, List list4) {
            super(context, view, list, list2, list3, fragmentManager);
            this.f771c = list4;
        }

        @Override // e.f.a.d.g
        public d a(Context context, int i2, ViewPager viewPager, List<String> list, List<Integer> list2) {
            return m.a(context, i2, list, viewPager, 18, ((Context) Objects.requireNonNull(HomeFragment.this.getContext())).getResources().getColor(R.color.color_333), HomeFragment.this.getContext().getResources().getColor(R.color.color_1a));
        }

        @Override // e.f.a.d.g
        public boolean a() {
            return false;
        }

        @Override // e.f.a.d.g
        public void b(int i2) {
            super.b(i2);
            if (i2 == HomeFragment.this.k) {
                c.d().a(new GetGameInfoEvent());
            }
        }

        @Override // e.f.a.d.g
        public e.f.b.a.e.c.a.c c(Context context) {
            return m.a(context);
        }

        @Override // e.f.a.d.g
        public int d() {
            List list = this.f771c;
            if (list == null || list.isEmpty() || this.f771c.size() <= 4) {
                return 2;
            }
            return this.f771c.size() - 2;
        }
    }

    public static HomeFragment newInstance() {
        return new HomeFragment();
    }

    public final void b(View view) {
        this.f769i = view;
        this.f766f = (ImageView) view.findViewById(R.id.img_daily_featured);
        this.f767g = (LinearLayout) view.findViewById(R.id.layout_search);
        this.f768h = (LinearLayout) view.findViewById(R.id.layout_post);
        this.f766f.setOnClickListener(new View.OnClickListener() { // from class: e.c.a.g.i
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                HomeFragment.this.c(view2);
            }
        });
        this.f768h.setOnClickListener(new View.OnClickListener() { // from class: e.c.a.g.h
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                HomeFragment.this.d(view2);
            }
        });
        this.f767g.setOnClickListener(new View.OnClickListener() { // from class: e.c.a.g.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                HomeFragment.this.e(view2);
            }
        });
        this.j = (ImageView) view.findViewById(R.id.img_sort_tag);
        this.j.setOnClickListener(new View.OnClickListener() { // from class: e.c.a.g.j
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                HomeFragment.this.f(view2);
            }
        });
    }

    public /* synthetic */ void c(View view) {
        VideoDailyMoreActivity.a(getContext());
    }

    public /* synthetic */ void d(View view) {
        PostVideoActivity.a(getContext());
    }

    public /* synthetic */ void e(View view) {
        SearchActivity.a(getContext());
    }

    public /* synthetic */ void f(View view) {
        VideoSortTagActivity.a(getContext());
    }

    @Override // com.comod.baselib.fragment.AbsLazyFragment
    public void initView(View view) {
        b(view);
    }

    @Override // com.comod.baselib.fragment.AbsLazyFragment
    public void onLazyLoad() {
        e.c.a.i.d.l(new a());
    }

    @Override // com.comod.baselib.fragment.AbsFragment
    public int r() {
        return R.layout.fragment_home;
    }

    public final void a(List<String> list, List<Fragment> list2, int i2) {
        this.f765e = new b(getContext(), this.f769i, list, list2, null, getChildFragmentManager(), list2);
        this.f765e.c(i2);
    }

    public final void b(List<HomeTabItem> list) {
        if (v.b(list)) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            int i2 = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                if (a0.a(list.get(i3))) {
                    HomeTabItem homeTabItem = list.get(i3);
                    arrayList.add(q0.a(homeTabItem.getName()));
                    if (!TextUtils.isEmpty(homeTabItem.getType())) {
                        if (homeTabItem.getType().equals("game")) {
                            this.k = i3;
                            arrayList2.add(GameFragment.b(homeTabItem.getApi(), 1));
                        } else {
                            arrayList2.add(VideoSortFragment.a(homeTabItem));
                        }
                    }
                    if (homeTabItem.isCurrent()) {
                        i2 = i3;
                    }
                }
            }
            a(arrayList, arrayList2, i2);
        }
    }
}
