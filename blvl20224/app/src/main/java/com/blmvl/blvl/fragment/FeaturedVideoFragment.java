package com.blmvl.blvl.fragment;

import android.content.Context;
import android.os.Bundle;
import android.support.annotation.NonNull;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.blmvl.blvl.activity.BuyMemberActivity;
import com.blmvl.blvl.activity.MyQRCodeActivity;
import com.blmvl.blvl.adapter.ShortVideoPlayAdapter;
import com.blmvl.blvl.bean.VideoBean;
import com.blmvl.blvl.event.ChangeVideoEvent;
import com.blmvl.blvl.event.FollowEvent;
import com.blmvl.blvl.event.PayJumpEvent;
import com.blmvl.blvl.event.RefreshFeaturedVideoListEvent;
import com.blmvl.blvl.event.VideoPauseEvent;
import com.blmvl.blvl.videoplayer.ShortVideoPlayer;
import com.comod.baselib.fragment.AbsLazyFragment;
import com.comod.baselib.view.CustomTextView;
import com.dingmouren.layoutmanagergroup.viewpager.ViewPagerLayoutManager;
import com.like.LikeButton;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.slzhibo.library.utils.litepal.parser.LitePalParser;
import e.c.a.f.l0;
import e.c.a.k.a0;
import e.c.a.k.p;
import e.c.a.k.v;
import e.c.a.k.x;
import e.f.a.d.m0;
import e.f.a.d.t;
import e.f.a.d.z;
import e.r.a.a.a.j;
import e.r.a.a.e.d;
import h.a.a.l;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import me.pzyhe.gdlrup.R;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes.dex */
public class FeaturedVideoFragment extends AbsLazyFragment implements ShortVideoPlayer.VideoListener, e.h.a.c.a, d, e.r.a.a.e.b {

    /* renamed from: e  reason: collision with root package name */
    public RecyclerView f749e;

    /* renamed from: f  reason: collision with root package name */
    public SmartRefreshLayout f750f;

    /* renamed from: g  reason: collision with root package name */
    public ViewPagerLayoutManager f751g;

    /* renamed from: h  reason: collision with root package name */
    public ShortVideoPlayAdapter f752h;

    /* renamed from: i  reason: collision with root package name */
    public int f753i;
    public ShortVideoPlayer j;
    public VideoBean k;
    public String l;
    public int m = 0;
    public int n = 1;
    public boolean o = false;
    public l0 p;
    public int q;
    public String r;

    /* loaded from: classes.dex */
    public class a extends RecyclerView.OnScrollListener {
        public a() {
        }

        @Override // android.support.v7.widget.RecyclerView.OnScrollListener
        public void onScrollStateChanged(@NonNull RecyclerView recyclerView, int i2) {
            super.onScrollStateChanged(recyclerView, i2);
        }

        @Override // android.support.v7.widget.RecyclerView.OnScrollListener
        public void onScrolled(@NonNull RecyclerView recyclerView, int i2, int i3) {
            super.onScrolled(recyclerView, i2, i3);
            try {
                int findLastVisibleItemPosition = FeaturedVideoFragment.this.f751g.findLastVisibleItemPosition();
                if (FeaturedVideoFragment.this.f752h != null && FeaturedVideoFragment.this.f752h.getItemCount() - findLastVisibleItemPosition < 6) {
                    FeaturedVideoFragment.this.D();
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    /* loaded from: classes.dex */
    public class b implements l0.a {
        public b() {
        }

        @Override // e.c.a.f.l0.a
        public void a() {
        }

        @Override // e.c.a.f.l0.a
        public void b() {
            try {
                v.a("BL_VIDEO_DIALOG_SHARE", FeaturedVideoFragment.this.l);
                MyQRCodeActivity.a(FeaturedVideoFragment.this.getContext());
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }

        @Override // e.c.a.f.l0.a
        public void c() {
            try {
                v.a("BL_VIDEO_DIALOG_VIP", FeaturedVideoFragment.this.l);
                BuyMemberActivity.a(FeaturedVideoFragment.this.getContext());
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    /* loaded from: classes.dex */
    public class c extends e.c.a.i.a {
        public c() {
        }

        @Override // e.c.a.i.a
        public void onError() {
            super.onError();
            FeaturedVideoFragment.this.v();
        }

        @Override // e.c.a.i.a
        public void onException(int i2, String str) {
            super.onException(i2, str);
            FeaturedVideoFragment.this.v();
            if (!TextUtils.isEmpty(str)) {
                m0.c(FeaturedVideoFragment.this.getContext(), str);
            }
        }

        @Override // e.c.a.i.a
        public void onNetworkError() {
            super.onNetworkError();
            FeaturedVideoFragment.this.v();
        }

        @Override // e.c.a.i.a
        public void onSuccess(String str, String str2, boolean z, boolean z2) {
            super.onSuccess(str, str2, z, z2);
            FeaturedVideoFragment.this.v();
            List list = null;
            try {
                if (FeaturedVideoFragment.this.q == 2) {
                    JSONObject parseObject = JSON.parseObject(str);
                    String str3 = "";
                    if (parseObject.containsKey("vlist")) {
                        str3 = parseObject.getString("vlist");
                    } else if (parseObject.containsKey(LitePalParser.NODE_LIST)) {
                        str3 = parseObject.getString(LitePalParser.NODE_LIST);
                    }
                    if (!TextUtils.isEmpty(str3)) {
                        list = JSON.parseArray(str3, VideoBean.class);
                    }
                } else {
                    list = JSON.parseArray(str, VideoBean.class);
                }
                if (list != null && !list.isEmpty()) {
                    if (FeaturedVideoFragment.this.n == 1) {
                        FeaturedVideoFragment.this.f752h.clear();
                        FeaturedVideoFragment.this.m = 0;
                    }
                    FeaturedVideoFragment.this.f752h.addItems(list);
                    FeaturedVideoFragment.h(FeaturedVideoFragment.this);
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    public static /* synthetic */ int h(FeaturedVideoFragment featuredVideoFragment) {
        int i2 = featuredVideoFragment.n;
        featuredVideoFragment.n = i2 + 1;
        return i2;
    }

    public final void A() {
        try {
            boolean z = false;
            View childAt = this.f749e.getChildAt(0);
            if (childAt != null) {
                this.k.setIs_like(1);
                this.k.setLike(this.k.getLike() + 1);
                LikeButton likeButton = (LikeButton) childAt.findViewById(R.id.likeBtn);
                if (this.k.getIs_like() == 1) {
                    z = true;
                }
                likeButton.setLiked(Boolean.valueOf(z));
                ((TextView) childAt.findViewById(R.id.text_like_num)).setText(z.a(String.valueOf(this.k.getLike()), 2));
                e.c.a.i.d.a(getContext(), this.k.getIs_like(), this.k.getId(), new e.c.a.i.a());
                v.a("BL_VIDEO_LIKE", this.l);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public final void D() {
        if (!this.o) {
            this.o = true;
            w();
        }
    }

    public final void E() {
        if (!this.o) {
            this.o = true;
            this.n = 1;
            w();
        }
    }

    public final void F() {
        if (this.p == null) {
            this.p = new l0((Context) Objects.requireNonNull(getContext()));
        }
        this.p.a(new b());
        p.a(getContext(), this.p);
    }

    @Override // e.h.a.c.a
    public void M() {
        a(this.m);
    }

    @Override // e.h.a.c.a
    public void a(boolean z, int i2) {
    }

    @Override // com.comod.baselib.fragment.AbsLazyFragment
    public void initView(View view) {
        h.a.a.c.d().c(this);
        if (getArguments() != null) {
            this.q = getArguments().getInt("key_type", 1);
            if (this.q == 2) {
                this.r = "/api/mv/listOfFollow";
                this.l = "featured_follow_video";
            } else {
                this.r = "/api/mv/find_feature";
                this.l = "featured_video";
            }
            this.f750f = (SmartRefreshLayout) view.findViewById(R.id.smartRefreshLayout);
            this.f750f.a(a0.a(getContext(), R.mipmap.icon_down_arrow, R.color.color_9fff, R.color.transparent));
            this.f750f.a((d) this);
            this.f749e = (RecyclerView) view.findViewById(R.id.recyclerView);
            this.f751g = new ViewPagerLayoutManager(getContext(), 1);
            this.f749e.setLayoutManager(this.f751g);
            this.f751g.setOnViewPagerListener(this);
            this.f752h = new ShortVideoPlayAdapter(this.f753i);
            this.f749e.setAdapter(this.f752h);
            this.f749e.addOnScrollListener(new a());
            x();
            v.a("BL_FEATURED_VIDEO");
        }
    }

    @Override // com.blmvl.blvl.videoplayer.ShortVideoPlayer.VideoListener
    public void likeOnclick() {
        try {
            if (this.k != null && this.k.getIs_like() != 1) {
                A();
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @l(threadMode = ThreadMode.MAIN)
    public void onChangeVideoEvent(ChangeVideoEvent changeVideoEvent) {
        try {
            ArrayList arrayList = (ArrayList) this.f752h.getItems();
            if (!(arrayList == null || arrayList.isEmpty())) {
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    VideoBean videoBean = (VideoBean) arrayList.get(i2);
                    if (videoBean != null && videoBean.getId() == changeVideoEvent.getVid()) {
                        videoBean.setIs_like(changeVideoEvent.getItem().getIs_like());
                        videoBean.setLike(changeVideoEvent.getItem().getLike());
                        videoBean.setIs_pay(changeVideoEvent.getItem().getIs_pay());
                        if (videoBean.getId() == this.k.getId()) {
                            this.f752h.setItemWithoutNotify(i2, videoBean);
                            View childAt = this.f749e.getChildAt(0);
                            LikeButton likeButton = (LikeButton) childAt.findViewById(R.id.likeBtn);
                            CustomTextView customTextView = (CustomTextView) childAt.findViewById(R.id.text_like_num);
                            boolean z = true;
                            if (videoBean.getIs_like() != 1) {
                                z = false;
                            }
                            likeButton.setLiked(Boolean.valueOf(z));
                            customTextView.setText(z.a(videoBean.getLike(), 2));
                        } else {
                            this.f752h.setItem(i2, videoBean);
                        }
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
        t.a("-----------onDestroy---" + this.q);
        h.a.a.c.d().d(this);
        ShortVideoPlayer shortVideoPlayer = this.j;
        if (shortVideoPlayer != null) {
            shortVideoPlayer.release();
        }
    }

    @l(threadMode = ThreadMode.MAIN)
    public void onFollowEvent(FollowEvent followEvent) {
        try {
            if (this.q == 2) {
                E();
                return;
            }
            ArrayList arrayList = (ArrayList) this.f752h.getItems();
            if (!(arrayList == null || arrayList.isEmpty())) {
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    VideoBean videoBean = (VideoBean) arrayList.get(i2);
                    if (videoBean != null && videoBean.getUser().getUid() == followEvent.getToUid()) {
                        videoBean.getUser().setIs_attention(followEvent.getIsAttention());
                        if (videoBean.getId() == this.k.getId()) {
                            this.f752h.setItemWithoutNotify(i2, videoBean);
                            ((ImageView) this.f749e.getChildAt(0).findViewById(R.id.image_following)).setVisibility(followEvent.getIsAttention() == 1 ? 8 : 0);
                        } else {
                            this.f752h.setItem(i2, videoBean);
                        }
                    }
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @Override // com.comod.baselib.fragment.AbsLazyFragment
    public void onLazyLoad() {
        this.f750f.a();
    }

    @Override // android.support.v4.app.Fragment
    public void onPause() {
        super.onPause();
        t.a("-----------onPause---" + this.q);
        ShortVideoPlayer shortVideoPlayer = this.j;
        if (shortVideoPlayer != null) {
            shortVideoPlayer.isInPlayingState();
            this.j.onVideoPause();
        }
    }

    @l(threadMode = ThreadMode.MAIN)
    public void onPayJumpEvent(PayJumpEvent payJumpEvent) {
        if (payJumpEvent != null) {
            try {
                if (!TextUtils.isEmpty(payJumpEvent.getVid()) && Integer.parseInt(payJumpEvent.getVid()) == this.k.getId()) {
                    p.a(getContext(), new e.c.a.f.z((Context) Objects.requireNonNull(getContext())));
                    if (this.k != null && this.k.getIs_like() != 1) {
                        A();
                    }
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    @l(threadMode = ThreadMode.MAIN)
    public void onRefreshFeaturedVideoListEvent(RefreshFeaturedVideoListEvent refreshFeaturedVideoListEvent) {
        if (refreshFeaturedVideoListEvent != null) {
            try {
                if (refreshFeaturedVideoListEvent.getType() == this.q) {
                    if (this.f750f != null) {
                        this.f750f.a();
                    }
                    if (this.f749e != null) {
                        this.f749e.scrollToPosition(0);
                    }
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    @l(threadMode = ThreadMode.MAIN)
    public void onVideoPauseEvent(VideoPauseEvent videoPauseEvent) {
        if (videoPauseEvent != null) {
            try {
                if (videoPauseEvent.getType() == this.q && this.j != null) {
                    this.j.isInPlayingState();
                    this.j.onVideoPause();
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    @Override // com.comod.baselib.fragment.AbsFragment
    public int r() {
        return R.layout.fragment_video_featured;
    }

    public final void v() {
        try {
            this.o = false;
            this.f750f.d();
            this.f750f.a(true);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public final void w() {
        e.c.a.i.d.a(this.r, this.n, new c());
    }

    public final void x() {
        if (this.j == null) {
            this.j = new ShortVideoPlayer(getContext(), 1);
        }
        this.j.setListener(this);
    }

    public static FeaturedVideoFragment b(int i2) {
        FeaturedVideoFragment featuredVideoFragment = new FeaturedVideoFragment();
        Bundle bundle = new Bundle();
        bundle.putInt("key_type", i2);
        featuredVideoFragment.setArguments(bundle);
        return featuredVideoFragment;
    }

    public final void a(int i2) {
        try {
            FrameLayout frameLayout = (FrameLayout) this.f749e.getChildAt(0).findViewById(R.id.container);
            ViewParent parent = this.j.getParent();
            if (parent instanceof FrameLayout) {
                ((FrameLayout) parent).removeView(this.j);
                if (this.j != null) {
                    this.j.release();
                }
            }
            this.k = (VideoBean) this.f752h.getItem(i2);
            if (this.k != null) {
                frameLayout.addView(this.j);
                this.j.setLooping(true);
                String play_url = this.k.getPlay_url();
                String.valueOf(this.k.getId());
                this.k.getUser().getUid();
                if (!x.b().b(this.k)) {
                    this.j.setVideoData(this.k);
                    v.a("BL_VIDEO_WATCH_TIMES_RUN_OUT", this.l);
                    F();
                } else if (!TextUtils.isEmpty(play_url)) {
                    this.j.setVideoData(this.k);
                    this.j.setUp(play_url, true, "");
                    this.j.startPlayLogic();
                    v.a("BL_VIDEO_PLAY", this.l);
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @Override // e.r.a.a.e.d
    public void b(j jVar) {
        E();
    }

    @Override // e.h.a.c.a
    public void a(int i2, boolean z) {
        if (this.m != i2) {
            this.m = i2;
            a(i2);
            if (z) {
                D();
            }
        }
    }

    @Override // e.r.a.a.e.b
    public void a(j jVar) {
        D();
    }
}
