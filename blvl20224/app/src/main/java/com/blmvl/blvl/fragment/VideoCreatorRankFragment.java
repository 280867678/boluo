package com.blmvl.blvl.fragment;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.blmvl.blvl.fragment.VideoCreatorRankFragment;
import com.comod.baselib.adapter.CommonPagerAdapter;
import com.comod.baselib.fragment.AbsFragment;
import com.comod.baselib.view.MyViewPager;
import com.comod.view.magicindicator.MagicIndicator;
import com.comod.view.magicindicator.buildins.commonnavigator.CommonNavigator;
import com.comod.view.magicindicator.buildins.commonnavigator.indicators.LineGradientPagerIndicator;
import com.comod.view.magicindicator.buildins.commonnavigator.titles.CommonPagerTitleView;
import com.slzhibo.library.utils.ConstantUtils;
import e.c.a.k.n;
import e.c.a.k.v;
import e.f.b.a.e.c.a.c;
import e.f.b.a.e.c.a.d;
import java.util.ArrayList;
import java.util.List;
import me.pzyhe.gdlrup.R;

/* loaded from: classes.dex */
public class VideoCreatorRankFragment extends AbsFragment {

    /* renamed from: b  reason: collision with root package name */
    public MagicIndicator f867b;

    /* renamed from: c  reason: collision with root package name */
    public MyViewPager f868c;

    /* renamed from: d  reason: collision with root package name */
    public List<String> f869d = null;

    /* renamed from: e  reason: collision with root package name */
    public int f870e;

    /* loaded from: classes.dex */
    public class a extends e.f.b.a.e.c.a.a {

        /* renamed from: com.blmvl.blvl.fragment.VideoCreatorRankFragment$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public class C0010a implements CommonPagerTitleView.b {

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ TextView f872a;

            public C0010a(TextView textView) {
                this.f872a = textView;
            }

            @Override // com.comod.view.magicindicator.buildins.commonnavigator.titles.CommonPagerTitleView.b
            public void a(int i2, int i3) {
                this.f872a.setTextColor(VideoCreatorRankFragment.this.getResources().getColor(R.color.color_80fff));
            }

            @Override // com.comod.view.magicindicator.buildins.commonnavigator.titles.CommonPagerTitleView.b
            public void a(int i2, int i3, float f2, boolean z) {
            }

            @Override // com.comod.view.magicindicator.buildins.commonnavigator.titles.CommonPagerTitleView.b
            public void b(int i2, int i3) {
                this.f872a.setTextColor(VideoCreatorRankFragment.this.getResources().getColor(R.color.white));
            }

            @Override // com.comod.view.magicindicator.buildins.commonnavigator.titles.CommonPagerTitleView.b
            public void b(int i2, int i3, float f2, boolean z) {
            }
        }

        public a() {
        }

        @Override // e.f.b.a.e.c.a.a
        public int a() {
            if (VideoCreatorRankFragment.this.f869d == null) {
                return 0;
            }
            return VideoCreatorRankFragment.this.f869d.size();
        }

        @Override // e.f.b.a.e.c.a.a
        public float b(Context context, int i2) {
            return 1.0f;
        }

        @Override // e.f.b.a.e.c.a.a
        public d a(Context context, final int i2) {
            CommonPagerTitleView commonPagerTitleView = new CommonPagerTitleView(context);
            View inflate = LayoutInflater.from(context).inflate(R.layout.view_rank_tab, (ViewGroup) null);
            TextView textView = (TextView) inflate.findViewById(R.id.tv_title);
            textView.setText((CharSequence) VideoCreatorRankFragment.this.f869d.get(i2));
            commonPagerTitleView.setContentView(inflate);
            commonPagerTitleView.setOnClickListener(new View.OnClickListener() { // from class: e.c.a.g.d0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    a.this.a(i2, view);
                }
            });
            commonPagerTitleView.setOnPagerTitleChangeListener(new C0010a(textView));
            return commonPagerTitleView;
        }

        public /* synthetic */ void a(int i2, View view) {
            VideoCreatorRankFragment.this.f868c.setCurrentItem(i2);
        }

        @Override // e.f.b.a.e.c.a.a
        public c a(Context context) {
            LineGradientPagerIndicator lineGradientPagerIndicator = new LineGradientPagerIndicator(context);
            float dimension = context.getResources().getDimension(R.dimen.dimen_30dp);
            lineGradientPagerIndicator.setLineHeight(dimension);
            lineGradientPagerIndicator.setRoundRadius(dimension / 2.0f);
            lineGradientPagerIndicator.setGradientColorList(new int[]{VideoCreatorRankFragment.this.getResources().getColor(R.color.color_cb4aed), VideoCreatorRankFragment.this.getResources().getColor(R.color.color_5d3ef9)});
            lineGradientPagerIndicator.setGradientPositionList(new float[]{0.0f, 1.0f});
            return lineGradientPagerIndicator;
        }
    }

    public final void initView(View view) {
        if (getArguments() != null) {
            this.f870e = getArguments().getInt("out_type", 1);
            this.f867b = (MagicIndicator) view.findViewById(R.id.indicator);
            this.f867b.setBackgroundResource(R.drawable.bg_rank_indicator);
            this.f868c = (MyViewPager) view.findViewById(R.id.viewPager);
        }
    }

    @Override // com.comod.baselib.fragment.AbsFragment
    public int r() {
        return R.layout.fragment_video_creator;
    }

    public final void t() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(VideoCreatorRankInnerFragment.b(this.f870e, ConstantUtils.TOP_DAY));
        arrayList.add(VideoCreatorRankInnerFragment.b(this.f870e, ConstantUtils.TOP_WEEK));
        arrayList.add(VideoCreatorRankInnerFragment.b(this.f870e, "moon"));
        this.f868c.setAdapter(new CommonPagerAdapter(getChildFragmentManager(), arrayList));
    }

    public final void v() {
        this.f869d = new ArrayList();
        this.f869d.add(n.a((int) R.string.main_rank_list_day));
        this.f869d.add(n.a((int) R.string.main_rank_list_week));
        this.f869d.add(n.a((int) R.string.main_rank_list_month));
    }

    public final void w() {
        try {
            CommonNavigator commonNavigator = new CommonNavigator(getContext());
            commonNavigator.setAdapter(new a());
            this.f867b.setNavigator(commonNavigator);
            e.f.b.a.c.a(this.f867b, this.f868c);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public static VideoCreatorRankFragment a(int i2) {
        VideoCreatorRankFragment videoCreatorRankFragment = new VideoCreatorRankFragment();
        Bundle bundle = new Bundle();
        bundle.putInt("out_type", i2);
        videoCreatorRankFragment.setArguments(bundle);
        return videoCreatorRankFragment;
    }

    @Override // com.comod.baselib.fragment.AbsFragment
    public void a(View view) {
        initView(view);
        v();
        t();
        w();
        v.a("BL_VIDEO_CREATOR_PAGE");
    }
}
