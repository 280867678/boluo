package com.blmvl.blvl.fragment;

import android.os.Bundle;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.viewpager.widget.ViewPager;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.blmvl.blvl.R;



import android.content.Context;

import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.alibaba.fastjson.JSON;
//import com.blmvl.blvl.activity.PostVideoActivity;
//import com.blmvl.blvl.activity.SearchActivity;
//import com.blmvl.blvl.activity.VideoDailyMoreActivity;
//import com.blmvl.blvl.activity.VideoSortTagActivity;
//import com.blmvl.blvl.bean.HomeTabItem;
//import com.blmvl.blvl.event.GetGameInfoEvent;
import com.blmvl.blvl.util.HttpCallback;
import com.comod.baselib.fragment.AbsLazyFragment;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
//import p068e.p104c.p105a.p110g.View$OnClickListenerC4186g;
//import p068e.p104c.p105a.p110g.View$OnClickListenerC4188h;
//import p068e.p104c.p105a.p110g.View$OnClickListenerC4190i;
//import p068e.p104c.p105a.p110g.View$OnClickListenerC4192j;
//import p068e.p104c.p105a.p112i.HttpCallback;
//import p068e.p104c.p105a.p112i.HttpUtil;
//import p068e.p104c.p105a.p114k.CustomMagicIndicatorUtil;
//import p068e.p131f.p132a.p136d.ComViewPagerHelper;
//import p068e.p131f.p132a.p136d.ListUtil;
//import p068e.p131f.p132a.p136d.ObjUtil;
//import p068e.p131f.p132a.p136d.WordUtil;
//import p068e.p131f.p149b.p150a.p152e.p153c.p154a.IPagerIndicator;
//import p068e.p131f.p149b.p150a.p152e.p153c.p154a.IPagerTitleView;
//import p523h.p524a.p525a.EventBus;
//import p546me.pzyhe.gdlrup.R;

public class HomeFragment extends AbsLazyFragment {

    /* renamed from: e */
//    public ComViewPagerHelper f1188e;

    /* renamed from: f */
    public ImageView f1189f;

    /* renamed from: g */
    public LinearLayout f1190g;

    /* renamed from: h */
    public LinearLayout f1191h;

    /* renamed from: i */
    public View f1192i;

    /* renamed from: j */
    public ImageView f1193j;

    /* renamed from: k */
    public int f1194k = 0;

    /* renamed from: com.blmvl.blvl.fragment.HomeFragment$a */
    public class C0756a extends HttpCallback {
        public C0756a() {
        }

        @Override // p068e.p104c.p105a.p112i.HttpCallback
        public void onSuccess(String str, String str2, boolean z, boolean z2) {
            super.onSuccess(str, str2, z, z2);
            try {
                if (!TextUtils.isEmpty(str)) {
//                    HomeFragment.this.mo13437b((HomeFragment) JSON.parseArray(str, HomeTabItem.class));
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* renamed from: com.blmvl.blvl.fragment.HomeFragment$b */
//    public class C0757b extends ComViewPagerHelper {
//
//        /* renamed from: c */
//        public final /* synthetic */ List f1196c;
//
//        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
//        public C0757b(Context context, View view, List list, List list2, List list3, FragmentManager fragmentManager, List list4) {
//            super(context, view, list, list2, list3, fragmentManager);
//            this.f1196c = list4;
//        }
//
//        @Override // p068e.p131f.p132a.p136d.ComViewPagerHelper
//        /* renamed from: a */
//        public IPagerTitleView mo11615a(Context context, int i, ViewPager viewPager, List<String> list, List<Integer> list2) {
//            return CustomMagicIndicatorUtil.m15356a(context, i, list, viewPager, 18, ((Context) Objects.requireNonNull(HomeFragment.this.getContext())).getResources().getColor(R.color.color_333), HomeFragment.this.getContext().getResources().getColor(R.color.color_1a));
//        }
//
//        @Override // p068e.p131f.p132a.p136d.ComViewPagerHelper
//        /* renamed from: a */
//        public boolean mo11700a() {
//            return false;
//        }
//
//        @Override // p068e.p131f.p132a.p136d.ComViewPagerHelper
//        /* renamed from: b */
//        public void mo11701b(int i) {
//            super.mo11701b(i);
//            if (i == HomeFragment.this.f1194k) {
//                EventBus.m26258d().mo41756a(new GetGameInfoEvent());
//            }
//        }
//
//        @Override // p068e.p131f.p132a.p136d.ComViewPagerHelper
//        /* renamed from: c */
//        public IPagerIndicator mo11616c(Context context) {
//            return CustomMagicIndicatorUtil.m15358a(context);
//        }
//
//        @Override // p068e.p131f.p132a.p136d.ComViewPagerHelper
//        /* renamed from: d */
//        public int mo13442d() {
//            List list = this.f1196c;
//            if (list == null || list.isEmpty() || this.f1196c.size() <= 4) {
//                return 2;
//            }
//            return this.f1196c.size() - 2;
//        }
//    }

    public static HomeFragment newInstance() {
        return new HomeFragment();
    }

    /* renamed from: b */
    public final void mo13436b(View view) {
        this.f1192i = view;
        this.f1189f = (ImageView) view.findViewById(R.id.img_daily_featured);
        this.f1190g = (LinearLayout) view.findViewById(R.id.layout_search);
        this.f1191h = (LinearLayout) view.findViewById(R.id.layout_post);
//        this.f1189f.setOnClickListener(new View$OnClickListenerC4190i(this));
//        this.f1191h.setOnClickListener(new View$OnClickListenerC4188h(this));
//        this.f1190g.setOnClickListener(new View$OnClickListenerC4186g(this));
//        this.f1193j = (ImageView) view.findViewById(R.id.img_sort_tag);
//        this.f1193j.setOnClickListener(new View$OnClickListenerC4192j(this));
    }

    /* renamed from: c */
//    public /* synthetic */ void mo13438c(View view) {
//        VideoDailyMoreActivity.m1219a(getContext());
//    }
//
//    /* renamed from: d */
//    public /* synthetic */ void mo13439d(View view) {
//        PostVideoActivity.m812a(getContext());
//    }
//
//    /* renamed from: e */
//    public /* synthetic */ void mo13440e(View view) {
//        SearchActivity.m940a(getContext());
//    }
//
//    /* renamed from: f */
//    public /* synthetic */ void mo13441f(View view) {
//        VideoSortTagActivity.m1304a(getContext());
//    }

    @Override // com.comod.baselib.fragment.AbsLazyFragment
    public void initView(View view) {
        mo13436b(view);
    }

    @Override // com.comod.baselib.fragment.AbsLazyFragment
    public void onLazyLoad() {
//        HttpUtil.m15155l(new C0756a());
    }

    @Override // com.comod.baselib.fragment.AbsFragment
    /* renamed from: r */
    public int mo13303r() {
        return R.layout.fragment_home;
    }

    /* renamed from: a */
    public final void mo13435a(List<String> list, List<Fragment> list2, int i) {
//        this.f1188e = new C0757b(getContext(), this.f1192i, list, list2, null, getChildFragmentManager(), list2);
//        this.f1188e.mo35162c(i);
    }

    /* renamed from: b */
//    public final void mo13437b(List<HomeTabItem> list) {
//        if (ListUtil.m15783b(list)) {
//            ArrayList arrayList = new ArrayList();
//            ArrayList arrayList2 = new ArrayList();
//            int i = 0;
//            for (int i2 = 0; i2 < list.size(); i2++) {
//                if (ObjUtil.m15630a(list.get(i2))) {
//                    HomeTabItem homeTabItem = list.get(i2);
//                    arrayList.add(WordUtil.m15774a(homeTabItem.getName()));
//                    if (!TextUtils.isEmpty(homeTabItem.getType())) {
//                        if (homeTabItem.getType().equals("game")) {
//                            this.f1194k = i2;
//                            arrayList2.add(GameFragment.m1617b(homeTabItem.getApi(), 1));
//                        } else {
//                            arrayList2.add(VideoSortFragment.m2021a(homeTabItem));
//                        }
//                    }
//                    if (homeTabItem.isCurrent()) {
//                        i = i2;
//                    }
//                }
//            }
//            mo13435a(arrayList, arrayList2, i);
//        }
//    }
}