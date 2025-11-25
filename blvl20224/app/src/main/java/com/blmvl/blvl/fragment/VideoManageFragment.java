package com.blmvl.blvl.fragment;

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import com.blmvl.blvl.fragment.VideoManageFragment;
import com.comod.baselib.adapter.CommonPagerAdapter;
import com.comod.baselib.fragment.AbsLazyFragment;
import com.comod.baselib.view.MyViewPager;
import com.comod.view.magicindicator.MagicIndicator;
import com.comod.view.magicindicator.buildins.commonnavigator.CommonNavigator;
import e.c.a.k.m;
import e.c.a.k.n;
import e.c.a.k.u;
import e.f.b.a.e.c.a.c;
import e.f.b.a.e.c.a.d;
import java.util.ArrayList;
import java.util.List;
import me.pzyhe.gdlrup.R;

/* loaded from: classes.dex */
public class VideoManageFragment extends AbsLazyFragment {

    /* renamed from: e  reason: collision with root package name */
    public MagicIndicator f905e;

    /* renamed from: f  reason: collision with root package name */
    public MyViewPager f906f;

    /* renamed from: g  reason: collision with root package name */
    public LinearLayout f907g;

    /* renamed from: h  reason: collision with root package name */
    public List<String> f908h = null;

    /* loaded from: classes.dex */
    public class a extends e.f.b.a.e.c.a.a {
        public a() {
        }

        @Override // e.f.b.a.e.c.a.a
        public int a() {
            if (VideoManageFragment.this.f908h == null) {
                return 0;
            }
            return VideoManageFragment.this.f908h.size();
        }

        @Override // e.f.b.a.e.c.a.a
        public d a(Context context, int i2) {
            return m.a(context, i2, VideoManageFragment.this.f908h, VideoManageFragment.this.f906f, 16, VideoManageFragment.this.getResources().getColor(R.color.color_999), VideoManageFragment.this.getResources().getColor(R.color.color_1a));
        }

        @Override // e.f.b.a.e.c.a.a
        public c a(Context context) {
            return m.a(context, VideoManageFragment.this.getResources().getColor(R.color.color_fcd935));
        }
    }

    public static VideoManageFragment newInstance() {
        return new VideoManageFragment();
    }

    public /* synthetic */ void c(View view) {
        u.a().a(getContext());
    }

    @Override // com.comod.baselib.fragment.AbsLazyFragment
    public void initView(View view) {
        b(view);
        this.f907g.setOnClickListener(new View.OnClickListener() { // from class: e.c.a.g.p0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                VideoManageFragment.this.c(view2);
            }
        });
        v();
        w();
    }

    @Override // com.comod.baselib.fragment.AbsLazyFragment
    public void onLazyLoad() {
    }

    @Override // com.comod.baselib.fragment.AbsFragment
    public int r() {
        return R.layout.fragment_video_manage;
    }

    public final void v() {
        this.f908h = new ArrayList();
        this.f908h.add(n.a((int) R.string.str_on_shelf_ing));
        this.f908h.add(n.a((int) R.string.str_wait_review));
        this.f908h.add(n.a((int) R.string.str_not_pass));
        this.f908h.add(n.a((int) R.string.str_removed_shelf));
        ArrayList arrayList = new ArrayList();
        arrayList.add(WorkManageFragment.a(1));
        arrayList.add(WorkManageFragment.a(2));
        arrayList.add(WorkManageFragment.a(3));
        arrayList.add(WorkManageFragment.a(4));
        CommonPagerAdapter commonPagerAdapter = new CommonPagerAdapter(getChildFragmentManager(), arrayList);
        this.f906f.setOffscreenPageLimit(2);
        this.f906f.setAdapter(commonPagerAdapter);
    }

    public final void w() {
        try {
            CommonNavigator commonNavigator = new CommonNavigator(getContext());
            commonNavigator.setAdjustMode(true);
            commonNavigator.setAdapter(new a());
            this.f905e.setNavigator(commonNavigator);
            e.f.b.a.c.a(this.f905e, this.f906f);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public final void b(View view) {
        this.f905e = (MagicIndicator) view.findViewById(R.id.indicator);
        this.f906f = (MyViewPager) view.findViewById(R.id.viewPager);
        this.f907g = (LinearLayout) view.findViewById(R.id.btn_post_video);
    }
}
