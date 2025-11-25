package com.blmvl.blvl.fragment;

import android.os.Bundle;
import android.support.annotation.NonNull;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import com.alibaba.fastjson.JSON;
import com.blmvl.blvl.adapter.VideoHotRankListAdapter;
import com.blmvl.blvl.bean.VideoBean;
import com.blmvl.blvl.event.ChangeVideoEvent;
import com.blmvl.blvl.event.FollowEvent;
import com.blmvl.blvl.event.PositionChangeEvent;
import com.blmvl.blvl.fragment.VideoHotRankListFragment;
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
public class VideoHotRankListFragment extends AbsLazyFragment implements d, BaseListViewAdapter.a<VideoBean> {

    /* renamed from: e  reason: collision with root package name */
    public RecyclerView f892e;

    /* renamed from: f  reason: collision with root package name */
    public SmartRefreshLayout f893f;

    /* renamed from: g  reason: collision with root package name */
    public MultipleStatusLayout f894g;

    /* renamed from: h  reason: collision with root package name */
    public String f895h;

    /* renamed from: i  reason: collision with root package name */
    public VideoHotRankListAdapter f896i;
    public int j;
    public int k;

    /* loaded from: classes.dex */
    public class a extends e.c.a.i.a {
        public a() {
        }

        @Override // e.c.a.i.a
        public void onError() {
            super.onError();
            VideoHotRankListFragment.this.f893f.d();
            if (VideoHotRankListFragment.this.f896i.getItemCount() == 0) {
                VideoHotRankListFragment.this.f894g.d();
            }
        }

        @Override // e.c.a.i.a
        public void onException(int i2, String str) {
            super.onException(i2, str);
            VideoHotRankListFragment.this.f893f.d();
            if (!TextUtils.isEmpty(str)) {
                m0.c(VideoHotRankListFragment.this.getContext(), str);
            }
            if (VideoHotRankListFragment.this.f896i.getItemCount() == 0) {
                VideoHotRankListFragment.this.f894g.d();
            }
        }

        @Override // e.c.a.i.a
        public void onNetworkError() {
            super.onNetworkError();
            VideoHotRankListFragment.this.f893f.d();
            if (VideoHotRankListFragment.this.f896i.getItemCount() == 0) {
                VideoHotRankListFragment.this.f894g.f();
            }
        }

        @Override // e.c.a.i.a
        public void onSuccess(String str, String str2, boolean z, boolean z2) {
            super.onSuccess(str, str2, z, z2);
            try {
                VideoHotRankListFragment.this.f893f.d();
                if (!TextUtils.isEmpty(str)) {
                    VideoHotRankListFragment.this.f896i.refreshAddItems(JSON.parseArray(str, VideoBean.class));
                }
                if (VideoHotRankListFragment.this.f896i.getItemCount() == 0) {
                    VideoHotRankListFragment.this.f894g.c();
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    @Override // com.comod.baselib.fragment.AbsLazyFragment
    public void initView(View view) {
        try {
            Bundle arguments = getArguments();
            if (arguments != null) {
                int i2 = arguments.getInt("key_type", 1);
                this.k = arguments.getInt("key_load_method", 2);
                if (i2 == 1) {
                    this.f895h = "/api/topvideo/like";
                    this.j = 8;
                } else if (i2 == 2) {
                    this.f895h = "/api/topvideo/sale";
                    this.j = 9;
                }
                c.d().c(this);
                this.f892e = (RecyclerView) view.findViewById(R.id.recyclerView);
                this.f893f = (SmartRefreshLayout) view.findViewById(R.id.smartRefreshLayout);
                this.f894g = (MultipleStatusLayout) view.findViewById(R.id.multipleStatusLayout);
                LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext());
                linearLayoutManager.setOrientation(1);
                this.f892e.setLayoutManager(linearLayoutManager);
                this.f893f.a(a0.a(getContext(), R.mipmap.icon_down_arrow_white, R.color.white, R.color.transparent));
                this.f893f.a(this);
                this.f896i = new VideoHotRankListAdapter();
                this.f896i.setOnItemClickListener(this);
                this.f892e.setAdapter(this.f896i);
                this.f894g.setOnRetryClickListener(new View.OnClickListener() { // from class: e.c.a.g.m0
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        VideoHotRankListFragment.this.b(view2);
                    }
                });
                if (this.k == 2) {
                    this.f893f.a();
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @l(threadMode = ThreadMode.MAIN)
    public void onChangeVideoEvent(ChangeVideoEvent changeVideoEvent) {
        try {
            ArrayList arrayList = (ArrayList) this.f896i.getItems();
            if (!(arrayList == null || arrayList.isEmpty())) {
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    try {
                        if (arrayList.get(i2) != null && ((VideoBean) arrayList.get(i2)).getId() == changeVideoEvent.getVid()) {
                            this.f896i.setItem(i2, changeVideoEvent.getItem());
                        }
                    } catch (Exception e2) {
                        e2.printStackTrace();
                    }
                }
            }
        } catch (Exception e3) {
            e3.printStackTrace();
        }
    }

    @Override // android.support.v4.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        c.d().d(this);
        e.c.a.i.d.b(this.f895h);
    }

    @l(threadMode = ThreadMode.MAIN)
    public void onFollowEvent(FollowEvent followEvent) {
        try {
            if (!(this.f896i == null || this.f896i.getItems().isEmpty())) {
                for (int i2 = 0; i2 < this.f896i.getItems().size(); i2++) {
                    VideoBean videoBean = (VideoBean) this.f896i.getItems().get(i2);
                    if (videoBean != null && videoBean.getUser().getUid() == followEvent.getToUid()) {
                        videoBean.getUser().setIs_attention(followEvent.getIsAttention());
                        this.f896i.notifyItemChanged(i2);
                    }
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @Override // com.comod.baselib.fragment.AbsLazyFragment
    public void onLazyLoad() {
        if (this.k == 1) {
            this.f893f.a();
        }
    }

    @l(threadMode = ThreadMode.MAIN)
    public void onPositionChangeEvent(PositionChangeEvent positionChangeEvent) {
        try {
            if (positionChangeEvent.getFrom() == this.j) {
                this.f892e.smoothScrollToPosition(positionChangeEvent.getPosition());
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @Override // com.comod.baselib.fragment.AbsFragment
    public int r() {
        return R.layout.fragment_hot_video_rank_list;
    }

    public /* synthetic */ void b(View view) {
        SmartRefreshLayout smartRefreshLayout = this.f893f;
        if (smartRefreshLayout != null) {
            smartRefreshLayout.a();
        }
    }

    public static VideoHotRankListFragment a(int i2, int i3) {
        VideoHotRankListFragment videoHotRankListFragment = new VideoHotRankListFragment();
        Bundle bundle = new Bundle();
        bundle.putInt("key_type", i2);
        bundle.putInt("key_load_method", i3);
        videoHotRankListFragment.setArguments(bundle);
        return videoHotRankListFragment;
    }

    @Override // e.r.a.a.e.d
    public void b(@NonNull j jVar) {
        this.f894g.a();
        e.c.a.i.d.a(this.f895h, new a());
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
