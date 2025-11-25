package com.blmvl.blvl.fragment;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.blmvl.blvl.R;



import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
//import com.blmvl.blvl.activity.PostVideoActivity;
//import com.blmvl.blvl.activity.SearchActivity;
import com.comod.baselib.fragment.AbsLazyFragment;
import com.scwang.smartrefresh.layout.api.RefreshLayout;

import java.util.ArrayList;
import java.util.List;
//import p068e.p104c.p105a.p108e.HotCollectVHDelegate;
//import p068e.p104c.p105a.p108e.MainFeaturedVideoBodyVHDelegate;
//import p068e.p104c.p105a.p108e.MainVideoBannerVHDelegate;
//import p068e.p104c.p105a.p108e.MainVideoBodyTitleVHDelegate;
//import p068e.p104c.p105a.p108e.VideoTopRankVHDelegate;
//import p068e.p104c.p105a.p110g.View$OnClickListenerC4202o;
//import p068e.p104c.p105a.p110g.View$OnClickListenerC4204p;
//import p068e.p104c.p105a.p114k.RecyclerViewHelper;
//import p068e.p131f.p132a.p134b.VHDelegateImpl;
//import p068e.p131f.p132a.p136d.ObjUtil;
//import p546me.pzyhe.gdlrup.R;

public class MainVideoFeaturedFragment extends AbsLazyFragment {

    /* renamed from: e */
    public LinearLayout f1226e;

    /* renamed from: f */
    public LinearLayout f1227f;

    /* renamed from: g */
//    public RecyclerViewHelper f1228g;

    /* renamed from: com.blmvl.blvl.fragment.MainVideoFeaturedFragment$a */
//    public class C0762a extends RecyclerViewHelper {
//        public C0762a(Context context, View view) {
//            super(context, view);
//        }
//
//        @Override // p068e.p104c.p105a.p114k.RecyclerViewHelper
//        /* renamed from: a */
//        public List mo11617a(String str) {
//            ArrayList arrayList = new ArrayList();
//            try {
//                MainVideoFeaturedFragment.this.mo13470b(str, arrayList);
//            } catch (Exception e) {
//                e.printStackTrace();
//            }
//            return arrayList;
//        }
//
//        @Override // p068e.p104c.p105a.p114k.RecyclerViewHelper
//        /* renamed from: b */
//        public VHDelegateImpl mo11618b(int i) {
//            if (i == 1) {
//                return new MainVideoBannerVHDelegate();
//            }
//            if (i == 2) {
//                return new VideoTopRankVHDelegate();
//            }
//            if (i == 3) {
//                return new MainVideoBodyTitleVHDelegate();
//            }
//            if (i == 4 || i == 5 || i == 6) {
//                return new MainFeaturedVideoBodyVHDelegate();
//            }
//            if (i == 7) {
//                return new HotCollectVHDelegate();
//            }
//            return new MainFeaturedVideoBodyVHDelegate();
//        }
//
//        @Override // p068e.p104c.p105a.p114k.RecyclerViewHelper
//        /* renamed from: b */
//        public String mo11619b() {
//            return "/api/mvnew/home";
//        }
//
//        @Override // p068e.p104c.p105a.p114k.RecyclerViewHelper
//        /* renamed from: c */
//        public int mo11712c() {
//            return 0;
//        }
//
//        @Override // p068e.p104c.p105a.p114k.RecyclerViewHelper
//        /* renamed from: p */
//        public String mo11621p() {
//            return "getFeaturedVideo";
//        }
//
//        @Override // p068e.p104c.p105a.p114k.RecyclerViewHelper
//        /* renamed from: v */
//        public boolean mo11977v() {
//            return false;
//        }
//
//        @Override
//        public void onLoadMore(@NonNull RefreshLayout refreshLayout) {
//
//        }
//
//        @Override
//        public void onRefresh(@NonNull RefreshLayout refreshLayout) {
//
//        }
//    }

    public static MainVideoFeaturedFragment newInstance() {
        return new MainVideoFeaturedFragment();
    }

    /* renamed from: b */
    public final void mo13469b(View view) {
//        this.f1228g = new C0762a(getContext(), view);
    }

    /* renamed from: c */
    public /* synthetic */ void mo13471c(View view) {
//        PostVideoActivity.m812a(getContext());
    }

    /* renamed from: d */
    public /* synthetic */ void mo13472d(View view) {
//        SearchActivity.m940a(getContext());
    }

    @Override // com.comod.baselib.fragment.AbsLazyFragment
    public void initView(View view) {
        this.f1226e = (LinearLayout) view.findViewById(R.id.layout_search);
        this.f1227f = (LinearLayout) view.findViewById(R.id.layout_post);
        this.f1227f.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

            }
        });
//        this.f1226e.setOnClickListener(new View$OnClickListenerC4204p(this));
        mo13469b(view);
    }

    @Override // android.support.p001v4.app.Fragment
    public void onDestroy() {
        super.onDestroy();
//        if (ObjUtil.m15630a(this.f1228g)) {
//            this.f1228g.mo35007C();
//        }
    }

    @Override // com.comod.baselib.fragment.AbsLazyFragment
    public void onLazyLoad() {
//        if (ObjUtil.m15630a(this.f1228g)) {
//            this.f1228g.mo35008E();
//        }
    }

    @Override // com.comod.baselib.fragment.AbsFragment
    /* renamed from: r */
    public int mo13303r() {
        return R.layout.fragment_main_video;
    }

    /* JADX WARNING: Removed duplicated region for block: B:20:0x00a8 A[Catch:{ Exception -> 0x0170 }] */
    /* JADX WARNING: Removed duplicated region for block: B:64:? A[RETURN, SYNTHETIC] */
    /* renamed from: b */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void mo13470b(java.lang.String r13, java.util.List r14) {
        /*
        // Method dump skipped, instructions count: 373
        */
        throw new UnsupportedOperationException("Method not decompiled: com.blmvl.blvl.fragment.MainVideoFeaturedFragment.mo13470b(java.lang.String, java.util.List):void");
    }
}