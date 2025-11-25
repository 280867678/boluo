package com.blmvl.blvl.fragment;

import android.os.Bundle;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import com.alibaba.fastjson.JSON;
import com.blmvl.blvl.adapter.HotVideoListAdapter;
import com.blmvl.blvl.bean.VideoBean;
import com.blmvl.blvl.event.ChangeVideoEvent;
import com.blmvl.blvl.event.PositionChangeEvent;
import com.blmvl.blvl.fragment.HotVideoRankListFragment;
import com.comod.baselib.fragment.AbsLazyFragment;
import com.comod.baselib.list.BaseListViewAdapter;
import com.comod.baselib.view.MultipleStatusLayout;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import e.c.a.k.a0;
import e.c.a.k.u;
import e.f.a.d.m0;
import e.r.a.a.a.j;
import e.r.a.a.e.d;
import h.a.a.c;
import h.a.a.l;
import java.util.ArrayList;
import me.pzyhe.gdlrup.R;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes.dex */
public class HotVideoRankListFragment extends AbsLazyFragment implements d, BaseListViewAdapter.a<VideoBean> {

    /* renamed from: e  reason: collision with root package name */
    public RecyclerView f776e;

    /* renamed from: f  reason: collision with root package name */
    public SmartRefreshLayout f777f;

    /* renamed from: g  reason: collision with root package name */
    public MultipleStatusLayout f778g;

    /* renamed from: h  reason: collision with root package name */
    public String f779h;

    /* renamed from: i  reason: collision with root package name */
    public HotVideoListAdapter f780i;
    public int j;
    public int k;

    /* loaded from: classes.dex */
    public class a extends e.c.a.i.a {
        public a() {
        }

        @Override // e.c.a.i.a
        public void onError() {
            super.onError();
            HotVideoRankListFragment.this.f777f.d();
            if (HotVideoRankListFragment.this.f780i.getItemCount() == 0) {
                HotVideoRankListFragment.this.f778g.d();
            }
        }

        @Override // e.c.a.i.a
        public void onException(int i2, String str) {
            super.onException(i2, str);
            HotVideoRankListFragment.this.f777f.d();
            if (!TextUtils.isEmpty(str)) {
                m0.c(HotVideoRankListFragment.this.getContext(), str);
            }
            if (HotVideoRankListFragment.this.f780i.getItemCount() == 0) {
                HotVideoRankListFragment.this.f778g.d();
            }
        }

        @Override // e.c.a.i.a
        public void onNetworkError() {
            super.onNetworkError();
            HotVideoRankListFragment.this.f777f.d();
            if (HotVideoRankListFragment.this.f780i.getItemCount() == 0) {
                HotVideoRankListFragment.this.f778g.f();
            }
        }

        @Override // e.c.a.i.a
        public void onSuccess(String str, String str2, boolean z, boolean z2) {
            super.onSuccess(str, str2, z, z2);
            try {
                HotVideoRankListFragment.this.f777f.d();
                if (!TextUtils.isEmpty(str)) {
                    HotVideoRankListFragment.this.f780i.refreshAddItems(JSON.parseArray(str, VideoBean.class));
                }
                if (HotVideoRankListFragment.this.f780i.getItemCount() == 0) {
                    HotVideoRankListFragment.this.f778g.c();
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    @Override // com.comod.baselib.fragment.AbsLazyFragment
    public void initView(View view) {
        Bundle arguments = getArguments();
        if (arguments != null) {
            int i2 = arguments.getInt("key_type", 1);
            this.k = arguments.getInt("key_load_method", 2);
            if (i2 == 1) {
                this.f779h = "/api/topvideo/play";
                this.j = 8;
            } else if (i2 == 2) {
                this.f779h = "/api/topvideo/sale";
                this.j = 9;
            }
            c.d().c(this);
            this.f776e = (RecyclerView) view.findViewById(R.id.recyclerView);
            this.f777f = (SmartRefreshLayout) view.findViewById(R.id.smartRefreshLayout);
            this.f778g = (MultipleStatusLayout) view.findViewById(R.id.multipleStatusLayout);
            LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext());
            linearLayoutManager.setOrientation(1);
            this.f776e.setLayoutManager(linearLayoutManager);
            this.f777f.a(a0.b(getContext()));
            this.f777f.a(this);
            this.f780i = new HotVideoListAdapter();
            this.f780i.setOnItemClickListener(this);
            this.f776e.setAdapter(this.f780i);
            this.f778g.setOnRetryClickListener(new View.OnClickListener() { // from class: e.c.a.g.l
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    HotVideoRankListFragment.this.b(view2);
                }
            });
            if (this.k == 2) {
                this.f777f.a();
            }
        }
    }

    @l(threadMode = ThreadMode.MAIN)
    public void onChangePositionEvent(PositionChangeEvent positionChangeEvent) {
        try {
            if (positionChangeEvent.getFrom() == this.j) {
                this.f776e.smoothScrollToPosition(positionChangeEvent.getPosition());
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @l(threadMode = ThreadMode.MAIN)
    public void onChangeVideoEvent(ChangeVideoEvent changeVideoEvent) {
        ArrayList arrayList;
        try {
            if (!(this.f780i == null || (arrayList = (ArrayList) this.f780i.getItems()) == null || arrayList.isEmpty())) {
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    if (arrayList.get(i2) != null && ((VideoBean) arrayList.get(i2)).getId() == changeVideoEvent.getVid()) {
                        this.f780i.setItem(i2, changeVideoEvent.getItem());
                    }
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @Override // android.support.v4.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        c.d().d(this);
        e.c.a.i.d.b(this.f779h);
    }

    @Override // com.comod.baselib.fragment.AbsLazyFragment
    public void onLazyLoad() {
        if (this.k == 1) {
            this.f777f.a();
        }
    }

    @Override // com.comod.baselib.fragment.AbsFragment
    public int r() {
        return R.layout.fragment_hot_video_rank_list;
    }

    public /* synthetic */ void b(View view) {
        SmartRefreshLayout smartRefreshLayout = this.f777f;
        if (smartRefreshLayout != null) {
            smartRefreshLayout.a();
        }
    }

    public static HotVideoRankListFragment a(int i2, int i3) {
        HotVideoRankListFragment hotVideoRankListFragment = new HotVideoRankListFragment();
        Bundle bundle = new Bundle();
        bundle.putInt("key_type", i2);
        bundle.putInt("key_load_method", i3);
        hotVideoRankListFragment.setArguments(bundle);
        return hotVideoRankListFragment;
    }

    @Override // e.r.a.a.e.d
    public void b(j jVar) {
        this.f778g.a();
        e.c.a.i.d.a(this.f779h, new a());
    }

    /* renamed from: b */
    public void a(View view, VideoBean videoBean, int i2) {
        try {
            if (e.f.a.d.a0.a(videoBean)) {
                u.a().a(getContext(), videoBean.getId());
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }
}
