package com.blmvl.blvl.fragment;

import android.os.Bundle;
import android.support.v7.widget.DefaultItemAnimator;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import com.alibaba.fastjson.JSON;
import com.blmvl.blvl.adapter.VideoCreatorRankAdapter;
import com.blmvl.blvl.bean.VideoCreatorBean;
import com.blmvl.blvl.event.FollowEvent;
import com.blmvl.blvl.fragment.VideoCreatorRankInnerFragment;
import com.comod.baselib.fragment.AbsLazyFragment;
import com.comod.baselib.view.MultipleStatusLayout;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.slzhibo.library.utils.ConstantUtils;
import e.c.a.k.a0;
import e.f.a.d.m0;
import e.r.a.a.a.j;
import e.r.a.a.e.d;
import h.a.a.c;
import h.a.a.l;
import java.util.List;
import me.pzyhe.gdlrup.R;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes.dex */
public class VideoCreatorRankInnerFragment extends AbsLazyFragment implements d {

    /* renamed from: e  reason: collision with root package name */
    public RecyclerView f874e;

    /* renamed from: f  reason: collision with root package name */
    public SmartRefreshLayout f875f;

    /* renamed from: g  reason: collision with root package name */
    public MultipleStatusLayout f876g;

    /* renamed from: h  reason: collision with root package name */
    public VideoCreatorRankAdapter f877h;

    /* renamed from: i  reason: collision with root package name */
    public boolean f878i = false;
    public int j;
    public String k;

    /* loaded from: classes.dex */
    public class a extends e.c.a.i.a {
        public a() {
        }

        @Override // e.c.a.i.a
        public void onError() {
            super.onError();
            VideoCreatorRankInnerFragment.this.v();
        }

        @Override // e.c.a.i.a
        public void onException(int i2, String str) {
            super.onException(i2, str);
            VideoCreatorRankInnerFragment.this.v();
            if (!TextUtils.isEmpty(str)) {
                m0.c(VideoCreatorRankInnerFragment.this.getContext(), str);
            }
        }

        @Override // e.c.a.i.a
        public void onNetworkError() {
            super.onNetworkError();
            VideoCreatorRankInnerFragment.this.v();
        }

        @Override // e.c.a.i.a
        public void onSuccess(String str, String str2, boolean z, boolean z2) {
            super.onSuccess(str, str2, z, z2);
            try {
                VideoCreatorRankInnerFragment.this.v();
                List<VideoCreatorBean> parseArray = JSON.parseArray(str, VideoCreatorBean.class);
                if (!(parseArray == null || parseArray.isEmpty())) {
                    for (VideoCreatorBean videoCreatorBean : parseArray) {
                        videoCreatorBean.setViewRenderType(VideoCreatorRankInnerFragment.this.j);
                    }
                    VideoCreatorRankInnerFragment.this.f877h.refreshAddItems(parseArray);
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    @Override // com.comod.baselib.fragment.AbsLazyFragment
    public void initView(View view) {
        if (getArguments() != null) {
            this.j = getArguments().getInt("out_type", 1);
            this.k = getArguments().getString("in_type", ConstantUtils.TOP_DAY);
            this.f875f = (SmartRefreshLayout) view.findViewById(R.id.smartRefreshLayout);
            this.f875f.a(a0.a(getContext(), R.mipmap.icon_down_arrow_white, R.color.white, R.color.transparent));
            this.f875f.a(this);
            this.f875f.d(false);
            this.f874e = (RecyclerView) view.findViewById(R.id.recyclerView);
            this.f874e.setItemAnimator(new DefaultItemAnimator());
            LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext());
            linearLayoutManager.setOrientation(1);
            this.f874e.setLayoutManager(linearLayoutManager);
            this.f877h = new VideoCreatorRankAdapter();
            this.f874e.setAdapter(this.f877h);
            this.f876g = (MultipleStatusLayout) view.findViewById(R.id.multipleStatusLayout);
            this.f876g.setOnRetryClickListener(new View.OnClickListener() { // from class: e.c.a.g.e0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    VideoCreatorRankInnerFragment.this.b(view2);
                }
            });
            c.d().c(this);
        }
    }

    @Override // android.support.v4.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        c.d().d(this);
    }

    @l(threadMode = ThreadMode.MAIN)
    public void onFollowEvent(FollowEvent followEvent) {
        try {
            if (!(this.f877h == null || this.f877h.getItems().isEmpty())) {
                for (int i2 = 0; i2 < this.f877h.getItems().size(); i2++) {
                    VideoCreatorBean videoCreatorBean = (VideoCreatorBean) this.f877h.getItems().get(i2);
                    if (videoCreatorBean != null && videoCreatorBean.getUid() == followEvent.getToUid()) {
                        videoCreatorBean.setIs_attention(followEvent.getIsAttention());
                        this.f877h.notifyItemChanged(i2);
                    }
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @Override // com.comod.baselib.fragment.AbsLazyFragment
    public void onLazyLoad() {
        try {
            if (this.f875f != null) {
                this.f875f.a();
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @Override // com.comod.baselib.fragment.AbsFragment
    public int r() {
        return R.layout.fragment_rank_inner;
    }

    public final void v() {
        try {
            this.f878i = false;
            this.f875f.d();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public final void w() {
        int i2 = this.j;
        e.c.a.i.d.a(i2 == 1 ? "/api/Topcreator/like" : i2 == 2 ? "/api/Topcreator/up" : i2 == 3 ? "/api/Topcreator/income" : "", this.k, new a());
    }

    public final void x() {
        if (!this.f878i) {
            this.f878i = true;
            w();
        }
    }

    public static VideoCreatorRankInnerFragment b(int i2, String str) {
        VideoCreatorRankInnerFragment videoCreatorRankInnerFragment = new VideoCreatorRankInnerFragment();
        Bundle bundle = new Bundle();
        bundle.putInt("out_type", i2);
        bundle.putString("in_type", str);
        videoCreatorRankInnerFragment.setArguments(bundle);
        return videoCreatorRankInnerFragment;
    }

    public /* synthetic */ void b(View view) {
        SmartRefreshLayout smartRefreshLayout = this.f875f;
        if (smartRefreshLayout != null) {
            smartRefreshLayout.a();
        }
    }

    @Override // e.r.a.a.e.d
    public void b(j jVar) {
        x();
    }
}
