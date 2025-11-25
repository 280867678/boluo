package com.blmvl.blvl.fragment;

import android.content.Context;
import android.support.design.widget.AppBarLayout;
import android.support.design.widget.CollapsingToolbarLayout;
import android.support.design.widget.CoordinatorLayout;
import android.support.transition.Transition;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.alibaba.fastjson.JSON;
import com.blmvl.blvl.activity.HomePageActivity;
import com.blmvl.blvl.activity.TagVideoActivity;
import com.blmvl.blvl.activity.VideoCollectDetailActivity;
import com.blmvl.blvl.adapter.VideoSetAdapter;
import com.blmvl.blvl.bean.AppUser;
import com.blmvl.blvl.bean.UserBean;
import com.blmvl.blvl.bean.VideoBean;
import com.blmvl.blvl.bean.VideoCollectInfoBean;
import com.blmvl.blvl.bean.VideoDetailBean;
import com.blmvl.blvl.event.FollowEvent;
import com.blmvl.blvl.fragment.VideoDetailInfoFragment;
import com.comod.baselib.bean.AdBannerBean;
import com.comod.baselib.fragment.AbsLazyFragment;
import com.comod.baselib.util.SpacesItemDecoration;
import com.comod.baselib.view.CustomTextView;
import com.comod.baselib.view.banner.XBanner;
import com.comod.baselib.view.flow.AutoFlowLayout;
import com.cooltechworks.views.shimmer.ShimmerRecyclerView;
import com.lzy.okgo.model.HttpParams;
import com.makeramen.roundedimageview.RoundedImageView;
import com.slzhibo.library.utils.litepal.parser.LitePalParser;
import e.c.a.e.t2;
import e.c.a.f.r0;
import e.c.a.k.i;
import e.c.a.k.n;
import e.c.a.k.s;
import e.c.a.k.z;
import e.f.a.d.a0;
import e.f.a.d.m;
import e.f.a.d.m0;
import e.f.a.d.q0;
import e.f.a.d.v;
import h.a.a.l;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import me.pzyhe.gdlrup.R;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes.dex */
public class VideoDetailInfoFragment extends AbsLazyFragment {
    public View A;
    public ImageView B;
    public TextView C;

    /* renamed from: e  reason: collision with root package name */
    public TextView f880e;

    /* renamed from: f  reason: collision with root package name */
    public TextView f881f;

    /* renamed from: g  reason: collision with root package name */
    public XBanner f882g;

    /* renamed from: h  reason: collision with root package name */
    public LinearLayout f883h;

    /* renamed from: i  reason: collision with root package name */
    public ImageView f884i;
    public CustomTextView j;
    public LinearLayout k;
    public int l;
    public z m;
    public AutoFlowLayout<String> n;
    public VideoBean o;
    public AppBarLayout p;
    public ShimmerRecyclerView q;
    public CoordinatorLayout r;
    public ProgressBar s;
    public RoundedImageView t;
    public TextView u;
    public TextView v;
    public TextView w;
    public LinearLayout x;
    public RecyclerView y;
    public VideoSetAdapter z;

    /* loaded from: classes.dex */
    public class a extends e.c.a.h.a<Integer> {
        public a() {
        }

        public void a(Integer num) {
            VideoDetailInfoFragment.this.o.getUser().setIs_attention(num.intValue());
            VideoDetailInfoFragment.this.b(num.intValue());
        }
    }

    /* loaded from: classes.dex */
    public class b implements View.OnClickListener {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ VideoCollectInfoBean f886b;

        public b(VideoCollectInfoBean videoCollectInfoBean) {
            this.f886b = videoCollectInfoBean;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            VideoCollectDetailActivity.a(VideoDetailInfoFragment.this.getContext(), this.f886b.getId());
        }
    }

    /* loaded from: classes.dex */
    public class c extends e.f.a.e.d.a<String> {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ List f888b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(List list, List list2) {
            super(list);
            this.f888b = list2;
        }

        @Override // e.f.a.e.d.a
        public View a(int i2) {
            try {
                if (!TextUtils.isEmpty(((String) this.f888b.get(i2)).trim())) {
                    View inflate = LayoutInflater.from(VideoDetailInfoFragment.this.getContext()).inflate(R.layout.item_video_detail_tag, (ViewGroup) null, false);
                    ((TextView) inflate.findViewById(R.id.text_tag)).setText(String.format("%s", ((String) this.f888b.get(i2)).trim()));
                    return inflate;
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
            return new View(VideoDetailInfoFragment.this.getContext());
        }
    }

    /* loaded from: classes.dex */
    public class d extends z<VideoBean> {
        public d(Context context, View view) {
            super(context, view);
        }

        @Override // e.c.a.k.z
        public List<VideoBean> a(String str) {
            try {
                if (!TextUtils.isEmpty(str)) {
                    return JSON.parseArray(JSON.parseObject(str).getString(LitePalParser.NODE_LIST), VideoBean.class);
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
            return new ArrayList();
        }

        @Override // e.c.a.k.z
        public e.f.a.b.d<VideoBean> b(int i2) {
            return new t2();
        }

        @Override // e.c.a.k.z
        public int c() {
            return R.layout.item_video_mid_video_default;
        }

        @Override // e.c.a.k.z
        public String p() {
            return "getRecVideoList";
        }

        @Override // e.c.a.k.z
        public boolean s() {
            return true;
        }

        @Override // e.c.a.k.z
        public String b() {
            return e.f.a.d.c.a("/api/mvnew/detailRecommend");
        }

        @Override // e.c.a.k.z
        public void a(HttpParams httpParams) {
            super.a(httpParams);
            if (a0.a(VideoDetailInfoFragment.this.o)) {
                httpParams.put(Transition.MATCH_ID_STR, VideoDetailInfoFragment.this.o.getId(), new boolean[0]);
            }
        }
    }

    /* loaded from: classes.dex */
    public class e extends e.c.a.i.a {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ int f890a;

        public e(int i2) {
            this.f890a = i2;
        }

        @Override // e.c.a.i.a
        public void onException(int i2, String str) {
            super.onException(i2, str);
            if (!TextUtils.isEmpty(str)) {
                m0.a(str);
            }
        }

        @Override // e.c.a.i.a
        public void onSuccess(String str, String str2, boolean z, boolean z2) {
            super.onSuccess(str, str2, z, z2);
            VideoDetailInfoFragment.this.c(this.f890a);
            VideoDetailInfoFragment.this.o.setIs_like(this.f890a);
            if (this.f890a == 1) {
                VideoDetailInfoFragment.this.l++;
            } else {
                VideoDetailInfoFragment videoDetailInfoFragment = VideoDetailInfoFragment.this;
                videoDetailInfoFragment.l = Math.max(videoDetailInfoFragment.l - 1, 0);
            }
            VideoDetailInfoFragment.this.x();
        }
    }

    public final void A() {
        try {
            this.q.scrollToPosition(0);
            CoordinatorLayout.Behavior behavior = ((CoordinatorLayout.LayoutParams) this.p.getLayoutParams()).getBehavior();
            if (behavior instanceof AppBarLayout.Behavior) {
                AppBarLayout.Behavior behavior2 = (AppBarLayout.Behavior) behavior;
                if (behavior2.getTopAndBottomOffset() != 0) {
                    behavior2.setTopAndBottomOffset(0);
                    this.p.setExpanded(true, true);
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public final void D() {
        try {
            if (this.o != null) {
                m.a(getContext(), new r0((Context) Objects.requireNonNull(getContext()), this.o.getTitle(), this.o.getCover_thumb_url()));
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public /* synthetic */ void d(View view) {
        v();
    }

    public /* synthetic */ void e(View view) {
        w();
    }

    public /* synthetic */ void f(View view) {
        D();
    }

    @Override // com.comod.baselib.fragment.AbsLazyFragment
    public void initView(View view) {
        c(view);
    }

    @Override // android.support.v4.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        if (a0.a(this.m)) {
            this.m.C();
        }
        h.a.a.c.d().d(this);
    }

    @l(threadMode = ThreadMode.MAIN)
    public void onFollowEvent(FollowEvent followEvent) {
        try {
            if (this.o != null && this.o.getUser() != null && this.o.getUser().getUid() == followEvent.getToUid()) {
                b(this.o.getUser().getUid() == AppUser.getInstance().getUser().getUid(), followEvent.getIsAttention());
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @Override // com.comod.baselib.fragment.AbsLazyFragment
    public void onLazyLoad() {
    }

    @Override // com.comod.baselib.fragment.AbsFragment
    public int r() {
        return R.layout.fragment_video_detail;
    }

    public final void v() {
        VideoBean videoBean = this.o;
        if (videoBean != null && videoBean.getUser() != null) {
            e.c.a.i.d.a(this.o.getUser().getUid(), new a());
        }
    }

    public final void w() {
        if (a0.a(this.o)) {
            int i2 = 0;
            if (this.o.getIs_like() == 0) {
                i2 = 1;
            }
            a(i2);
        }
    }

    public final void x() {
        this.j.setText(String.format("%s", e.f.a.d.z.a(this.l, 1)));
    }

    public final void a(VideoDetailBean videoDetailBean) {
        List<AdBannerBean> ads = videoDetailBean.getAds();
        if (v.b(ads)) {
            this.f882g.setVisibility(0);
            i.a(getContext(), this.f882g, R.layout.xbanner_item_normal, ads);
            return;
        }
        this.f882g.setVisibility(8);
    }

    public final void b(VideoDetailBean videoDetailBean) {
        List<VideoBean> topic_mv = videoDetailBean.getTopic_mv();
        if (v.b(topic_mv)) {
            this.x.setVisibility(0);
            this.y.setVisibility(0);
            this.z.refreshAddItems(topic_mv);
            if (a0.a(videoDetailBean.getTopic())) {
                VideoCollectInfoBean topic = videoDetailBean.getTopic();
                this.w.setText(n.b(topic.getTitle()));
                this.x.setOnClickListener(new b(topic));
                return;
            }
            return;
        }
        this.x.setVisibility(8);
        this.y.setVisibility(8);
    }

    public final void c(View view) {
        this.r = (CoordinatorLayout) view.findViewById(R.id.layout_video_info);
        this.s = (ProgressBar) view.findViewById(R.id.loading);
        this.s.setVisibility(0);
        this.r.setVisibility(8);
        this.f880e = (TextView) view.findViewById(R.id.tv_title);
        this.f881f = (TextView) view.findViewById(R.id.tv_play_num);
        this.f883h = (LinearLayout) view.findViewById(R.id.layout_share);
        this.f884i = (ImageView) view.findViewById(R.id.img_like);
        this.j = (CustomTextView) view.findViewById(R.id.tv_like_num);
        this.k = (LinearLayout) view.findViewById(R.id.layout_like);
        this.n = (AutoFlowLayout) view.findViewById(R.id.layout_tags);
        this.f882g = (XBanner) view.findViewById(R.id.banner);
        CollapsingToolbarLayout collapsingToolbarLayout = (CollapsingToolbarLayout) view.findViewById(R.id.collapsingToolbarLayout);
        this.p = (AppBarLayout) view.findViewById(R.id.appBarLayout);
        this.q = (ShimmerRecyclerView) view.findViewById(R.id.recyclerView);
        this.t = (RoundedImageView) view.findViewById(R.id.img_avatar);
        this.u = (TextView) view.findViewById(R.id.tv_name);
        this.v = (TextView) view.findViewById(R.id.tv_signature);
        this.B = (ImageView) view.findViewById(R.id.img_add);
        this.C = (TextView) view.findViewById(R.id.tv_follow);
        this.A = view.findViewById(R.id.btn_follow);
        this.A.setOnClickListener(new View.OnClickListener() { // from class: e.c.a.g.h0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                VideoDetailInfoFragment.this.d(view2);
            }
        });
        i.d(getContext(), this.f882g);
        this.k.setOnClickListener(new View.OnClickListener() { // from class: e.c.a.g.g0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                VideoDetailInfoFragment.this.e(view2);
            }
        });
        this.f883h.setOnClickListener(new View.OnClickListener() { // from class: e.c.a.g.j0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                VideoDetailInfoFragment.this.f(view2);
            }
        });
        this.w = (TextView) view.findViewById(R.id.tv_set_title);
        this.x = (LinearLayout) view.findViewById(R.id.layout_set_info);
        this.y = (RecyclerView) view.findViewById(R.id.setRecyclerView);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext());
        linearLayoutManager.setOrientation(0);
        this.y.setLayoutManager(linearLayoutManager);
        this.y.setHasFixedSize(true);
        this.y.addItemDecoration(new SpacesItemDecoration(e.f.a.d.n.a((Context) Objects.requireNonNull(getContext()), 10)));
        this.z = new VideoSetAdapter();
        this.y.setAdapter(this.z);
        b(view);
        h.a.a.c.d().c(this);
    }

    public final void a(VideoBean videoBean) {
        try {
            boolean z = true;
            this.f880e.setText(String.format("%s", q0.a(videoBean.getTitle())));
            this.f881f.setText(String.format("%s次播放", e.f.a.d.z.a(videoBean.getRating(), 1)));
            this.l = videoBean.getLike();
            x();
            c(videoBean.getIs_like());
            if (a0.a(videoBean.getUser())) {
                final UserBean user = videoBean.getUser();
                s.a(q0.a(user.getAvatar_url()), this.t);
                this.u.setText(q0.a(user.getNickname()));
                this.v.setText(n.b(user.getPerson_signnatrue()));
                this.t.setOnClickListener(new View.OnClickListener() { // from class: e.c.a.g.k0
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        VideoDetailInfoFragment.this.a(user, view);
                    }
                });
                this.u.setOnClickListener(new View.OnClickListener() { // from class: e.c.a.g.l0
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        VideoDetailInfoFragment.this.b(user, view);
                    }
                });
                this.v.setOnClickListener(new View.OnClickListener() { // from class: e.c.a.g.f0
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        VideoDetailInfoFragment.this.c(user, view);
                    }
                });
                if (user.getUid() != AppUser.getInstance().getUser().getUid()) {
                    z = false;
                }
                b(z, user.getIs_attention());
            }
            if (v.b(videoBean.getTags_list())) {
                this.n.setVisibility(0);
                List<String> tags_list = videoBean.getTags_list();
                b(tags_list.subList(0, Math.min(5, tags_list.size())));
            } else {
                this.n.setVisibility(8);
            }
            if (a0.a(this.m)) {
                this.m.E();
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public /* synthetic */ void b(UserBean userBean, View view) {
        HomePageActivity.a(getContext(), userBean.getUid());
    }

    public final void b(boolean z, int i2) {
        if (z) {
            this.A.setVisibility(8);
        } else {
            b(i2);
        }
    }

    public final void b(int i2) {
        if (i2 == 1) {
            this.A.setVisibility(0);
            this.A.setSelected(true);
            this.B.setVisibility(8);
            this.C.setText(n.a((int) R.string.following));
            this.C.setTextColor(getContext().getResources().getColor(R.color.color_b4));
            return;
        }
        this.A.setVisibility(0);
        this.A.setSelected(false);
        this.B.setVisibility(0);
        this.C.setText(n.a((int) R.string.follow));
        this.C.setTextColor(getContext().getResources().getColor(R.color.black));
    }

    public final void b(final List<String> list) {
        try {
            this.n.a();
            this.n.setAdapter(new c(list, list));
            this.n.setOnItemClickListener(new AutoFlowLayout.c() { // from class: e.c.a.g.i0
                @Override // com.comod.baselib.view.flow.AutoFlowLayout.c
                public final void a(int i2, View view) {
                    VideoDetailInfoFragment.this.a(list, i2, view);
                }
            });
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public /* synthetic */ void a(UserBean userBean, View view) {
        HomePageActivity.a(getContext(), userBean.getUid());
    }

    public /* synthetic */ void a(List list, int i2, View view) {
        try {
            if (i2 < list.size()) {
                TagVideoActivity.a(getContext(), q0.a((String) list.get(i2)));
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public final void b(View view) {
        this.m = new d(getContext(), view);
    }

    public final void a(int i2) {
        e.c.a.i.d.a(getContext(), i2, this.o.getId(), new e(i2));
    }

    public void c(VideoDetailBean videoDetailBean) {
        this.o = videoDetailBean.getRow();
        if (this.o != null) {
            this.s.setVisibility(8);
            this.r.setVisibility(0);
            A();
            a(this.o);
            a(videoDetailBean);
            b(videoDetailBean);
            return;
        }
        this.s.setVisibility(0);
        this.r.setVisibility(8);
    }

    public /* synthetic */ void c(UserBean userBean, View view) {
        HomePageActivity.a(getContext(), userBean.getUid());
    }

    public final void c(int i2) {
        if (i2 == 1) {
            this.f884i.setImageResource(R.mipmap.ic_like_red);
            this.j.setTextColor(getResources().getColor(R.color.color_ff454a));
            return;
        }
        this.f884i.setImageResource(R.mipmap.ic_like_gray);
        this.j.setTextColor(getResources().getColor(R.color.color_a1a1b2));
    }
}
