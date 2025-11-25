package com.slzhibo.library.ui.view.custom;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.BitmapFactory;
import android.support.annotation.DrawableRes;
import android.support.annotation.Nullable;
import android.support.v4.app.FragmentManager;
import android.support.v4.content.ContextCompat;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.text.Html;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.slzhibo.library.R$color;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.model.AnchorEntity;
import com.slzhibo.library.model.BannerEntity;
import com.slzhibo.library.model.ChatEntity;
import com.slzhibo.library.model.GuardItemEntity;
import com.slzhibo.library.model.LiveItemEntity;
import com.slzhibo.library.model.SocketMessageEvent;
import com.slzhibo.library.model.UserEntity;
import com.slzhibo.library.ui.adapter.UserAvatarListAdapter;
import com.slzhibo.library.ui.view.custom.LivePusherInfoView;
import com.slzhibo.library.ui.view.dialog.DedicateTopDialog;
import com.slzhibo.library.ui.view.dialog.VipDialog;
import com.slzhibo.library.ui.view.headview.OnlineUserHeadView;
import com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.android.DanmakuContext;
import com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.ui.widget.DanmakuView;
import com.slzhibo.library.ui.view.widget.guideview.GuideBuilder;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.NumberUtils;
import com.slzhibo.library.utils.SysConfigInfoManager;
import com.slzhibo.library.utils.live.SimpleRxObserver;
import e.t.a.h.f.a.t1;
import e.t.a.h.f.a.w1;
import e.t.a.h.f.k.n.a.a.a.a.c;
import e.t.a.h.f.k.n.a.a.a.a.f;
import e.t.a.h.f.k.n.a.a.a.b.a.r.a;
import e.t.a.h.f.k.n.a.a.a.b.a.r.b;
import e.t.a.h.f.k.n.a.a.a.b.a.r.j;
import e.t.a.i.b0;
import e.t.a.i.d0;
import e.t.a.i.v;
import f.a.r;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes2.dex */
public class LivePusherInfoView extends LinearLayout {
    public DedicateTopDialog A;
    public VipDialog B;
    public AnimatorSet C;
    public AnimatorSet D;
    public AnimatorSet E;
    public AnimatorSet F;
    public AnimatorSet G;
    public RelativeLayout H;
    public RelativeLayout I;
    public RelativeLayout J;
    public RelativeLayout K;
    public RelativeLayout L;
    public TextView M;
    public TextView N;
    public RelativeLayout O;
    public RelativeLayout P;
    public RelativeLayout Q;
    public RelativeLayout R;
    public RelativeLayout S;
    public TextView T;
    public TextView U;
    public LiveGamePrizeView V;
    public View W;
    public GuardItemEntity a0;

    /* renamed from: b  reason: collision with root package name */
    public Context f3877b;
    public AnchorEntity b0;

    /* renamed from: c  reason: collision with root package name */
    public TextView f3878c;
    public int c0;

    /* renamed from: d  reason: collision with root package name */
    public TextView f3879d;

    /* renamed from: e  reason: collision with root package name */
    public TextView f3880e;

    /* renamed from: f  reason: collision with root package name */
    public ImageView f3881f;
    public String f0;

    /* renamed from: g  reason: collision with root package name */
    public ImageView f3882g;

    /* renamed from: h  reason: collision with root package name */
    public RecyclerView f3883h;
    public d0 h0;

    /* renamed from: i  reason: collision with root package name */
    public TextView f3884i;
    public e.t.a.h.f.k.q.e i0;
    public TextView j;
    public ImageView k;
    public ImageView l;
    public TextView m;
    public TextView n;
    public View o;
    public TextView p;
    public LiveAdBannerView q;
    public TextView r;
    public NobilityOpenTopNoticeView s;
    public TextView t;
    public DanmakuView u;
    public OnlineUserHeadView v;
    public DanmakuContext w;
    public FragmentManager x;
    public UserAvatarListAdapter y;
    public e.t.a.h.d.h z;
    public long d0 = 0;
    public long e0 = 0;
    public String g0 = "translationX";

    /* loaded from: classes2.dex */
    public class a implements f.a.a0.h<List<UserEntity>, List<UserEntity>> {
        public a(LivePusherInfoView livePusherInfoView) {
        }

        public List<UserEntity> a(List<UserEntity> list) throws Exception {
            for (UserEntity userEntity : list) {
                if (userEntity != null) {
                    String str = userEntity.openId;
                    String str2 = userEntity.avatar;
                    String str3 = userEntity.name;
                    userEntity.openId = AppUtils.getCurrentOnlineUserXORField(str);
                    userEntity.avatar = AppUtils.getCurrentOnlineUserXORField(str2);
                    userEntity.name = AppUtils.getCurrentOnlineUserXORField(str3);
                }
            }
            return list;
        }

        @Override // f.a.a0.h
        public /* bridge */ /* synthetic */ List<UserEntity> apply(List<UserEntity> list) throws Exception {
            List<UserEntity> list2 = list;
            a(list2);
            return list2;
        }
    }

    /* loaded from: classes2.dex */
    public class c implements c.d {
        public c() {
        }

        @Override // e.t.a.h.f.k.n.a.a.a.a.c.d
        public void a(e.t.a.h.f.k.n.a.a.a.b.a.d dVar) {
        }

        @Override // e.t.a.h.f.k.n.a.a.a.a.c.d
        public void a(e.t.a.h.f.k.n.a.a.a.b.a.f fVar) {
        }

        @Override // e.t.a.h.f.k.n.a.a.a.a.c.d
        public void d() {
        }

        @Override // e.t.a.h.f.k.n.a.a.a.a.c.d
        public void e() {
            LivePusherInfoView.this.u.s();
        }
    }

    /* loaded from: classes2.dex */
    public class d extends e.t.a.h.f.k.n.a.a.a.b.b.a {
        public d(LivePusherInfoView livePusherInfoView) {
        }

        @Override // e.t.a.h.f.k.n.a.a.a.b.b.a
        public e.t.a.h.f.k.n.a.a.a.b.a.l e() {
            return new e.t.a.h.f.k.n.a.a.a.b.a.r.e();
        }
    }

    /* loaded from: classes2.dex */
    public class e implements f.a {
        public e() {
        }

        @Override // e.t.a.h.f.k.n.a.a.a.a.f.a
        public boolean a(e.t.a.h.f.k.n.a.a.a.a.f fVar) {
            return false;
        }

        @Override // e.t.a.h.f.k.n.a.a.a.a.f.a
        public boolean a(e.t.a.h.f.k.n.a.a.a.b.a.l lVar) {
            return false;
        }

        @Override // e.t.a.h.f.k.n.a.a.a.a.f.a
        public boolean b(e.t.a.h.f.k.n.a.a.a.b.a.l lVar) {
            if (!(lVar.c().f13355e instanceof ChatEntity)) {
                return false;
            }
            ChatEntity chatEntity = (ChatEntity) lVar.c().f13355e;
            if (LivePusherInfoView.this.z == null) {
                return false;
            }
            LivePusherInfoView.this.z.a(AppUtils.formatUserEntity(chatEntity));
            return false;
        }
    }

    /* loaded from: classes2.dex */
    public class f implements GuideBuilder.b {
        public f(LivePusherInfoView livePusherInfoView) {
        }

        @Override // com.slzhibo.library.ui.view.widget.guideview.GuideBuilder.b
        public void onDismiss() {
            SysConfigInfoManager.getInstance().setEnableRatingGuide(false);
        }

        @Override // com.slzhibo.library.ui.view.widget.guideview.GuideBuilder.b
        public void onShown() {
        }
    }

    /* loaded from: classes2.dex */
    public class g implements v.c {
        public g() {
        }

        @Override // e.t.a.i.v.c
        public void a(Object obj) {
            if (LivePusherInfoView.this.x != null) {
                LivePusherInfoView livePusherInfoView = LivePusherInfoView.this;
                livePusherInfoView.A = DedicateTopDialog.a(livePusherInfoView.c0, LivePusherInfoView.this.b0, LivePusherInfoView.this.z);
                LivePusherInfoView.this.A.show(LivePusherInfoView.this.x);
            }
        }
    }

    /* loaded from: classes2.dex */
    public class h extends e.t.a.h.d.q.d {
        public h() {
        }

        @Override // e.t.a.h.d.g
        public void a(BannerEntity bannerEntity) {
            if (LivePusherInfoView.this.z != null) {
                LivePusherInfoView.this.z.a(bannerEntity);
            }
        }
    }

    /* loaded from: classes2.dex */
    public class i extends SimpleRxObserver<List<UserEntity>> {
        public i() {
        }

        public void accept(List<UserEntity> list) {
            LivePusherInfoView.this.y.replaceData(list);
        }
    }

    /* loaded from: classes2.dex */
    public class j implements f.a.a0.h<List<UserEntity>, List<UserEntity>> {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ UserEntity f3891b;

        public j(LivePusherInfoView livePusherInfoView, UserEntity userEntity) {
            this.f3891b = userEntity;
        }

        /* renamed from: a */
        public List<UserEntity> apply(List<UserEntity> list) throws Exception {
            boolean z = true;
            for (UserEntity userEntity : list) {
                if (TextUtils.equals(userEntity.getUserId(), this.f3891b.getUserId())) {
                    z = false;
                }
            }
            if (z) {
                list.add(this.f3891b);
            }
            Collections.sort(list);
            return null;
        }
    }

    /* loaded from: classes2.dex */
    public class k extends SimpleRxObserver<List<UserEntity>> {
        public k() {
        }

        public void accept(List<UserEntity> list) {
            LivePusherInfoView.this.y.replaceData(list);
        }
    }

    /* loaded from: classes2.dex */
    public class l implements f.a.a0.h<List<UserEntity>, List<UserEntity>> {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ String f3893b;

        /* renamed from: c  reason: collision with root package name */
        public final /* synthetic */ String f3894c;

        /* renamed from: d  reason: collision with root package name */
        public final /* synthetic */ String f3895d;

        /* renamed from: e  reason: collision with root package name */
        public final /* synthetic */ String f3896e;

        /* renamed from: f  reason: collision with root package name */
        public final /* synthetic */ int f3897f;

        public l(LivePusherInfoView livePusherInfoView, String str, String str2, String str3, String str4, int i2) {
            this.f3893b = str;
            this.f3894c = str2;
            this.f3895d = str3;
            this.f3896e = str4;
            this.f3897f = i2;
        }

        public List<UserEntity> a(List<UserEntity> list) throws Exception {
            Iterator<UserEntity> it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                UserEntity next = it.next();
                if (TextUtils.equals(next.getUserId(), this.f3893b)) {
                    if (!TextUtils.isEmpty(this.f3894c)) {
                        next.setGuardType(NumberUtils.string2int(this.f3894c));
                    }
                    if (!TextUtils.isEmpty(this.f3895d)) {
                        next.setExpGrade(this.f3895d);
                    }
                    if (!TextUtils.isEmpty(this.f3896e)) {
                        next.setRole(this.f3896e);
                    }
                    int i2 = this.f3897f;
                    if (i2 > -1) {
                        next.setNobilityType(i2);
                    }
                }
            }
            Collections.sort(list);
            return list;
        }

        @Override // f.a.a0.h
        public /* bridge */ /* synthetic */ List<UserEntity> apply(List<UserEntity> list) throws Exception {
            List<UserEntity> list2 = list;
            a(list2);
            return list2;
        }
    }

    /* loaded from: classes2.dex */
    public class m extends SimpleRxObserver<List<UserEntity>> {
        public m() {
        }

        public void accept(List<UserEntity> list) {
            LivePusherInfoView.this.y.replaceData(list);
        }
    }

    /* loaded from: classes2.dex */
    public class o extends n {

        /* renamed from: b  reason: collision with root package name */
        public TextView f3899b;

        /* renamed from: c  reason: collision with root package name */
        public ImageView f3900c;

        /* renamed from: d  reason: collision with root package name */
        public ImageView f3901d;

        public /* synthetic */ o(LivePusherInfoView livePusherInfoView, View view, w1 w1Var) {
            this(livePusherInfoView, view);
        }

        public o(LivePusherInfoView livePusherInfoView, View view) {
            super(livePusherInfoView, view);
            this.f3899b = (TextView) view.findViewById(R$id.tv_msg_content);
            this.f3900c = (ImageView) view.findViewById(R$id.iv_avatar);
            this.f3901d = (ImageView) view.findViewById(R$id.iv_avatar_bg);
        }
    }

    /* loaded from: classes2.dex */
    public class p extends n {

        /* renamed from: b  reason: collision with root package name */
        public TextView f3902b;

        /* renamed from: c  reason: collision with root package name */
        public FrameLayout f3903c;

        /* renamed from: d  reason: collision with root package name */
        public ImageView f3904d;

        /* renamed from: e  reason: collision with root package name */
        public ImageView f3905e;

        /* renamed from: f  reason: collision with root package name */
        public ImageView f3906f;

        /* renamed from: g  reason: collision with root package name */
        public ImageView f3907g;

        public p(LivePusherInfoView livePusherInfoView, View view) {
            super(livePusherInfoView, view);
            this.f3902b = (TextView) view.findViewById(R$id.tv_title);
            this.f3903c = (FrameLayout) view.findViewById(R$id.fl_avatar_bg);
            this.f3904d = (ImageView) view.findViewById(R$id.iv_avatar);
            this.f3905e = (ImageView) view.findViewById(R$id.iv_badge);
            this.f3906f = (ImageView) view.findViewById(R$id.iv_badge_left);
            this.f3907g = (ImageView) view.findViewById(R$id.iv_badge_right);
        }

        @DrawableRes
        public final int a(int i2) {
            switch (i2) {
                case 1:
                    return R$drawable.fq_ic_nobility_dm_roll_1_left;
                case 2:
                    return R$drawable.fq_ic_nobility_dm_roll_2_left;
                case 3:
                    return R$drawable.fq_ic_nobility_dm_roll_3_left;
                case 4:
                    return R$drawable.fq_ic_nobility_dm_roll_4_left;
                case 5:
                    return R$drawable.fq_ic_nobility_dm_roll_5_left;
                case 6:
                    return R$drawable.fq_ic_nobility_dm_roll_6_left;
                case 7:
                    return R$drawable.fq_ic_nobility_dm_roll_7_left;
                default:
                    return R$drawable.fq_ic_nobility_dm_roll_1_left;
            }
        }

        @DrawableRes
        public final int b(int i2) {
            switch (i2) {
                case 1:
                    return R$drawable.fq_ic_nobility_dm_roll_1_right;
                case 2:
                    return R$drawable.fq_ic_nobility_dm_roll_2_right;
                case 3:
                    return R$drawable.fq_ic_nobility_dm_roll_3_right;
                case 4:
                    return R$drawable.fq_ic_nobility_dm_roll_4_right;
                case 5:
                    return R$drawable.fq_ic_nobility_dm_roll_5_right;
                case 6:
                    return R$drawable.fq_ic_nobility_dm_roll_6_right;
                case 7:
                    return R$drawable.fq_ic_nobility_dm_roll_7_right;
                default:
                    return R$drawable.fq_ic_nobility_dm_roll_1_right;
            }
        }

        @DrawableRes
        public final int c(int i2) {
            switch (i2) {
                case 1:
                    return R$drawable.fq_shape_danmu_nobility_bg_1;
                case 2:
                    return R$drawable.fq_shape_danmu_nobility_bg_2;
                case 3:
                    return R$drawable.fq_shape_danmu_nobility_bg_3;
                case 4:
                    return R$drawable.fq_shape_danmu_nobility_bg_4;
                case 5:
                    return R$drawable.fq_shape_danmu_nobility_bg_5;
                case 6:
                    return R$drawable.fq_shape_danmu_nobility_bg_6;
                case 7:
                    return R$drawable.fq_shape_danmu_nobility_bg_7;
                default:
                    return R$drawable.fq_shape_danmu_nobility_bg_1;
            }
        }
    }

    public LivePusherInfoView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f3877b = context;
        k();
    }

    public final long a(long j2) {
        long j3 = j2 - 3000;
        if (j3 < 0) {
            return 6000L;
        }
        return j3;
    }

    public final long a(long j2, long j3) {
        long j4 = j2 - j3;
        if (j4 < 0) {
            return 6000L;
        }
        return j4;
    }

    public int getContributionViewTopMarginHeight() {
        int[] iArr = new int[2];
        this.f3880e.getLocationInWindow(iArr);
        return iArr[1] + this.f3880e.getHeight() + e.b.a.b.d.a(12.0f);
    }

    public String getLinkNoticeContent() {
        return this.f0;
    }

    public final void i() {
        v.a().a(this.f3880e, 500, new g());
        v.a().a(this.v, 500, new v.c() { // from class: e.t.a.h.f.a.n0
            @Override // e.t.a.i.v.c
            public final void a(Object obj) {
                LivePusherInfoView.this.a(obj);
            }
        });
        v.a().a(findViewById(R$id.rl_vip_number), 500, new v.c() { // from class: e.t.a.h.f.a.h0
            @Override // e.t.a.i.v.c
            public final void a(Object obj) {
                LivePusherInfoView.this.b(obj);
            }
        });
        v.a().a(this.f3881f, 500, new v.c() { // from class: e.t.a.h.f.a.j0
            @Override // e.t.a.i.v.c
            public final void a(Object obj) {
                LivePusherInfoView.this.e(obj);
            }
        });
        v.a().a(this.H, 500, new v.c() { // from class: e.t.a.h.f.a.i0
            @Override // e.t.a.i.v.c
            public final void a(Object obj) {
                LivePusherInfoView.this.f(obj);
            }
        });
        v.a().a(this.I, 500, new v.c() { // from class: e.t.a.h.f.a.o0
            @Override // e.t.a.i.v.c
            public final void a(Object obj) {
                LivePusherInfoView.this.g(obj);
            }
        });
        v.a().a(this.J, 500, new v.c() { // from class: e.t.a.h.f.a.k0
            @Override // e.t.a.i.v.c
            public final void a(Object obj) {
                LivePusherInfoView.this.h(obj);
            }
        });
        v.a().a(this.K, 500, new v.c() { // from class: e.t.a.h.f.a.q0
            @Override // e.t.a.i.v.c
            public final void a(Object obj) {
                LivePusherInfoView.this.i(obj);
            }
        });
        v.a().a(this.V, 500, new v.c() { // from class: e.t.a.h.f.a.t0
            @Override // e.t.a.i.v.c
            public final void a(Object obj) {
                LivePusherInfoView.this.j(obj);
            }
        });
        v.a().a(this.W, 500, new v.c() { // from class: e.t.a.h.f.a.l0
            @Override // e.t.a.i.v.c
            public final void a(Object obj) {
                LivePusherInfoView.this.k(obj);
            }
        });
        v.a().a(this.f3882g, 500, new v.c() { // from class: e.t.a.h.f.a.m0
            @Override // e.t.a.i.v.c
            public final void a(Object obj) {
                LivePusherInfoView.this.l(obj);
            }
        });
        v.a().a(this.n, 500, new v.c() { // from class: e.t.a.h.f.a.p0
            @Override // e.t.a.i.v.c
            public final void a(Object obj) {
                LivePusherInfoView.this.c(obj);
            }
        });
        this.q.setOnAdBannerClickListener(new h());
        v.a().a(this.p, 500, new v.c() { // from class: e.t.a.h.f.a.s0
            @Override // e.t.a.i.v.c
            public final void a(Object obj) {
                LivePusherInfoView.this.d(obj);
            }
        });
    }

    public /* synthetic */ void j(Object obj) {
        e.t.a.h.d.h hVar = this.z;
        if (hVar != null) {
            hVar.g(this.V);
        }
    }

    public final void k() {
        setOrientation(1);
        LinearLayout.inflate(this.f3877b, R$layout.fq_include_live_pusher_info, this);
        this.f3878c = (TextView) findViewById(R$id.tv_name);
        this.f3879d = (TextView) findViewById(R$id.tv_member);
        this.f3881f = (ImageView) findViewById(R$id.iv_avatar);
        this.f3882g = (ImageView) findViewById(R$id.iv_follow);
        this.f3880e = (TextView) findViewById(R$id.tv_money);
        this.f3884i = (TextView) findViewById(R$id.tv_top_notice);
        this.n = (TextView) findViewById(R$id.tv_charge_type);
        this.M = (TextView) findViewById(R$id.tv_top_charm_notice);
        this.N = (TextView) findViewById(R$id.tv_anchor_open_notice);
        this.f3883h = (RecyclerView) findViewById(R$id.recycle_user_avatar);
        this.k = (ImageView) findViewById(R$id.iv_gift_img);
        this.H = (RelativeLayout) findViewById(R$id.rl_top_notice_bg);
        this.I = (RelativeLayout) findViewById(R$id.rl_top_charm_bg);
        this.O = (RelativeLayout) findViewById(R$id.rl_trumpet_notice_bg);
        this.P = (RelativeLayout) findViewById(R$id.rl_nobility_open_notice_bg);
        this.Q = (RelativeLayout) findViewById(R$id.rl_recommend_hot_notice_bg);
        this.q = (LiveAdBannerView) findViewById(R$id.live_banner_view);
        this.U = (TextView) findViewById(R$id.tv_sys_notice);
        this.j = (TextView) findViewById(R$id.tv_nobility_trumpet);
        this.J = (RelativeLayout) findViewById(R$id.rl_sys_notice_bg);
        this.r = (TextView) findViewById(R$id.tv_vip_count);
        this.t = (TextView) findViewById(R$id.tv_recommend_hot_tips);
        this.s = (NobilityOpenTopNoticeView) findViewById(R$id.nobility_open_notice_view);
        this.l = (ImageView) findViewById(R$id.iv_luck_gift_icon);
        this.m = (TextView) findViewById(R$id.tv_luck_tips);
        this.K = (RelativeLayout) findViewById(R$id.rl_luck_notice_bg);
        this.L = (RelativeLayout) findViewById(R$id.rl_game_notice_bg);
        this.V = (LiveGamePrizeView) findViewById(R$id.game_prize_view);
        this.W = this.V.findViewById(R$id.iv_game_close);
        this.R = (RelativeLayout) findViewById(R$id.rl_pk_assist_king_bg);
        this.T = (TextView) findViewById(R$id.tv_pk_assist_king);
        this.o = findViewById(R$id.ll_notice_bg);
        this.p = (TextView) findViewById(R$id.tv_notice);
        this.S = (RelativeLayout) findViewById(R$id.rl_sys_notice_text_bg);
        this.v = new OnlineUserHeadView(this.f3877b);
        h();
        j();
        i();
    }

    public /* synthetic */ void l(Object obj) {
        e.t.a.h.d.h hVar = this.z;
        if (hVar != null) {
            hVar.i(this.f3882g);
        }
    }

    public void m() {
        DanmakuView danmakuView = this.u;
        if (danmakuView != null && danmakuView.j()) {
            this.u.m();
        }
    }

    public void n() {
        a(this.C, this.H);
        this.C = null;
        a(this.D, this.I);
        this.D = null;
        a(this.E, this.J);
        this.E = null;
        a(this.F, this.K);
        this.F = null;
        a(this.G, this.L);
        this.G = null;
        DanmakuView danmakuView = this.u;
        if (danmakuView != null) {
            danmakuView.f();
        }
        UserAvatarListAdapter userAvatarListAdapter = this.y;
        if (!(userAvatarListAdapter == null || userAvatarListAdapter.getData() == null)) {
            this.y.getData().clear();
            this.y.notifyDataSetChanged();
        }
        setLiveAdBannerViewVisibility(true);
        this.o.setVisibility(4);
        a(e.b.a.b.d.a(50.0f));
        this.f0 = "";
    }

    public void o() {
        DanmakuView danmakuView = this.u;
        if (danmakuView != null && danmakuView.j() && this.u.i()) {
            this.u.r();
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    public void setAdBannerViewVisibility(int i2) {
        this.q.setVisibility(i2);
    }

    public void setAnchorContribution(String str) {
        long j2 = this.d0;
        if (j2 == -1) {
            this.f3880e.setText(this.f3877b.getString(R$string.fq_top_contribution));
            return;
        }
        this.d0 = j2 + NumberUtils.string2long(str);
        if (this.d0 < 0) {
            this.d0 = 0L;
        }
        this.f3880e.setText(NumberUtils.formatThreeNumStr(this.d0));
    }

    public void setAnchorOpenNoticeAnim(SocketMessageEvent.ResultData resultData, long j2) {
        this.I.setVisibility(0);
        this.M.setVisibility(8);
        this.N.setVisibility(0);
        String formatUserNickNameByNotice = AppUtils.formatUserNickNameByNotice(resultData.anchorName);
        String string = this.f3877b.getString(R$string.fq_achieve_anchor_open_notice, formatUserNickNameByNotice);
        if (!TextUtils.isEmpty(resultData.content) && resultData.content.contains("${}$")) {
            string = resultData.content.replace("${}$", formatUserNickNameByNotice);
        }
        this.N.setText(Html.fromHtml(string));
        AnimatorSet animatorSet = this.D;
        if (animatorSet != null) {
            animatorSet.setDuration(a(j2));
            this.D.start();
        }
    }

    public void setChargeTypeTips(boolean z, String str) {
        long string2long = NumberUtils.string2long(str);
        if (!z || TextUtils.isEmpty(str) || string2long <= 0) {
            this.n.setVisibility(4);
            return;
        }
        Context context = this.f3877b;
        String string = context.getString(R$string.fq_pay_ticket_price, AppUtils.formatMoneyUnitStr(context, str, false));
        this.n.setVisibility(0);
        this.n.setText(this.f3877b.getString(R$string.fq_pay_charge_type_top_tips, string));
        this.n.setSelected(true);
    }

    public void setCharmAnimListener(Animator.AnimatorListener animatorListener) {
        if (animatorListener != null) {
            int c2 = e.b.a.b.n.c();
            this.D = new AnimatorSet();
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.I, this.g0, c2, 0.0f);
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.I, this.g0, 0.0f, -c2);
            ofFloat2.setStartDelay(3000L);
            this.D.play(ofFloat).before(ofFloat2);
            this.D.addListener(animatorListener);
        }
    }

    public void setCharmNoticeAnim(String str, String str2, long j2) {
        this.I.setVisibility(0);
        this.N.setVisibility(8);
        this.M.setVisibility(0);
        this.M.setText(Html.fromHtml(this.f3877b.getString(R$string.fq_text_top_charm_up, AppUtils.formatUserNickNameByNotice(str), str2)));
        AnimatorSet animatorSet = this.D;
        if (animatorSet != null) {
            animatorSet.setDuration(a(j2));
            this.D.start();
        }
    }

    public void setFollowed(boolean z) {
        this.f3882g.setSelected(z);
    }

    public void setGameNoticeAnim(SocketMessageEvent.ResultData resultData, long j2) {
        this.L.setVisibility(0);
        this.R.setVisibility(4);
        this.V.setVisibility(0);
        this.V.a(resultData);
        AnimatorSet animatorSet = this.G;
        if (animatorSet != null) {
            animatorSet.setDuration(a(10000L, 5000L));
            this.G.start();
        }
    }

    public void setGameNoticeAnimListener(Animator.AnimatorListener animatorListener) {
        if (animatorListener != null) {
            int c2 = e.b.a.b.n.c();
            this.G = new AnimatorSet();
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.L, this.g0, c2, 0.0f);
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.L, this.g0, 0.0f, -c2);
            ofFloat2.setStartDelay(5000L);
            this.G.play(ofFloat).before(ofFloat2);
            this.G.addListener(animatorListener);
        }
    }

    public void setGiftAnimListener(Animator.AnimatorListener animatorListener) {
        if (animatorListener != null) {
            int c2 = e.b.a.b.n.c();
            this.C = new AnimatorSet();
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.H, this.g0, c2, 0.0f);
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.H, this.g0, 0.0f, -c2);
            ofFloat2.setStartDelay(3000L);
            this.C.play(ofFloat).before(ofFloat2);
            this.C.addListener(animatorListener);
        }
    }

    public void setGiftNoticeAnim(String str, String str2, String str3, String str4, String str5, long j2) {
        this.H.setVisibility(0);
        this.f3884i.setText(Html.fromHtml(this.f3877b.getString(R$string.fq_text_live_gift_notice_tips, AppUtils.formatUserNickNameByNotice(str), AppUtils.formatUserNickNameByNotice(str2), str3, str4)));
        String c2 = e.t.a.f.k.g().c(str5);
        if (!TextUtils.isEmpty(c2)) {
            GlideUtils.loadImage(this.f3877b, this.k, c2);
        }
        AnimatorSet animatorSet = this.C;
        if (animatorSet != null) {
            animatorSet.setDuration(a(j2));
            this.C.start();
        }
    }

    public void setLinkNoticeContent(boolean z, String str) {
        this.f0 = str;
        this.o.setVisibility(z ? 0 : 4);
        if (TextUtils.isEmpty(str)) {
            this.p.setText(R$string.fq_yy_room_bulletin);
            return;
        }
        this.p.setText(str);
        this.p.setSelected(true);
    }

    public void setLiveAdBannerViewVisibility(boolean z) {
        this.q.setVisibility(z ? 0 : 4);
    }

    public void setLivePopularityCount(long j2) {
        this.f3879d.setText(AppUtils.formatLivePopularityCount(j2));
    }

    public void setLuckNoticeAnim(SocketMessageEvent.ResultData resultData, String str, long j2) {
        GlideUtils.loadImage(this.f3877b, this.l, resultData.propUrl);
        this.K.setVisibility(0);
        this.m.setText(Html.fromHtml(this.f3877b.getString(R$string.fq_msg_luck_notice_tips_1, AppUtils.formatUserNickNameByNotice(resultData.userName), resultData.drawWay, resultData.propName, resultData.propCount)));
        AnimatorSet animatorSet = this.F;
        if (animatorSet != null) {
            animatorSet.setDuration(a(j2));
            this.F.start();
        }
    }

    public void setLuckNoticeAnimListener(Animator.AnimatorListener animatorListener) {
        if (animatorListener != null) {
            int c2 = e.b.a.b.n.c();
            this.F = new AnimatorSet();
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.K, this.g0, c2, 0.0f);
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.K, this.g0, 0.0f, -c2);
            ofFloat2.setStartDelay(3000L);
            this.F.play(ofFloat).before(ofFloat2);
            this.F.addListener(animatorListener);
        }
    }

    public void setPkAssistNoticeAnim(SocketMessageEvent.ResultData resultData, long j2) {
        this.L.setVisibility(0);
        this.R.setVisibility(0);
        this.V.setVisibility(4);
        this.T.setText(Html.fromHtml(this.f3877b.getString(R$string.fq_pk_assist_king_tips, AppUtils.formatUserNickNameByNotice(resultData.userName), resultData.fp)));
        AnimatorSet animatorSet = this.G;
        if (animatorSet != null) {
            animatorSet.setDuration(a(10000L, 5000L));
            this.G.start();
        }
    }

    public void setRootView(View view, final d0 d0Var) {
        this.h0 = d0Var;
        view.setOnTouchListener(new OnTouchListener() { // from class: e.t.a.h.f.a.u0
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view2, MotionEvent motionEvent) {
                boolean a2;
                a2 = d0.this.a(motionEvent);
                return a2;
            }
        });
        a(d0Var);
    }

    public void setSysNobilityOpenAnim(SocketMessageEvent.ResultData resultData, String str, long j2) {
        this.J.setVisibility(0);
        this.P.setVisibility(0);
        this.S.setVisibility(8);
        this.O.setVisibility(8);
        this.Q.setVisibility(8);
        this.s.a(resultData, str);
        AnimatorSet animatorSet = this.E;
        if (animatorSet != null) {
            animatorSet.setDuration(a(j2));
            this.E.start();
        }
    }

    public void setSysNobilityRecommendHotAnim(SocketMessageEvent.ResultData resultData, long j2) {
        this.J.setVisibility(0);
        this.Q.setVisibility(0);
        this.O.setVisibility(8);
        this.S.setVisibility(8);
        this.P.setVisibility(8);
        String formatUserNickName = AppUtils.formatUserNickName(resultData.fromUserName);
        String formatUserNickName2 = AppUtils.formatUserNickName(resultData.targetUserName);
        if (resultData.isAnonymousRecommendBoolean()) {
            this.t.setText(Html.fromHtml(this.f3877b.getString(R$string.fq_text_nobility_recommend_hot_tips, formatUserNickName2)));
        } else {
            this.t.setText(Html.fromHtml(this.f3877b.getString(R$string.fq_text_nobility_recommend_hot_tips_2, formatUserNickName, formatUserNickName2)));
        }
        AnimatorSet animatorSet = this.E;
        if (animatorSet != null) {
            animatorSet.setDuration(a(j2));
            this.E.start();
        }
    }

    public void setSysNobilityTrumpetAnim(SocketMessageEvent.ResultData resultData, long j2) {
        this.J.setVisibility(0);
        this.O.setVisibility(0);
        this.S.setVisibility(8);
        this.P.setVisibility(8);
        this.Q.setVisibility(8);
        this.j.setText(Html.fromHtml(this.f3877b.getString(R$string.fq_text_live_trumpet_notice_tips, AppUtils.formatUserNickNameByNotice(resultData.userName), resultData.content, AppUtils.formatUserNickNameByNotice(resultData.anchorName))));
        AnimatorSet animatorSet = this.E;
        if (animatorSet != null) {
            animatorSet.setDuration(a(j2));
            this.E.start();
        }
    }

    public void setSysNoticeAnim(String str, long j2) {
        this.J.setVisibility(0);
        this.S.setVisibility(0);
        this.O.setVisibility(8);
        this.P.setVisibility(8);
        this.Q.setVisibility(8);
        this.U.setText(str);
        AnimatorSet animatorSet = this.E;
        if (animatorSet != null) {
            animatorSet.setDuration(a(j2));
            this.E.start();
        }
    }

    public void setSysNoticeAnimListener(Animator.AnimatorListener animatorListener) {
        if (animatorListener != null) {
            int c2 = e.b.a.b.n.c();
            this.E = new AnimatorSet();
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.J, this.g0, c2, 0.0f);
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.J, this.g0, 0.0f, -c2);
            ofFloat2.setStartDelay(3000L);
            this.E.play(ofFloat).before(ofFloat2);
            this.E.addListener(animatorListener);
        }
    }

    /* loaded from: classes2.dex */
    public class b extends e.t.a.h.f.k.n.a.a.a.b.a.r.j<n> {
        public b() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // e.t.a.h.f.k.n.a.a.a.b.a.r.j
        public n a(int i2) {
            if (i2 == 1) {
                LivePusherInfoView livePusherInfoView = LivePusherInfoView.this;
                return new o(livePusherInfoView, View.inflate(livePusherInfoView.f3877b, R$layout.fq_layout_live_msg_danmu_view, null), null);
            }
            LivePusherInfoView livePusherInfoView2 = LivePusherInfoView.this;
            return new p(livePusherInfoView2, View.inflate(livePusherInfoView2.f3877b, R$layout.fq_layout_live_msg_danmu_nobitity_view, null));
        }

        @Override // e.t.a.h.f.k.n.a.a.a.b.a.r.j
        public int a(int i2, e.t.a.h.f.k.n.a.a.a.b.a.d dVar) {
            if (dVar == null) {
                return super.a(i2, dVar);
            }
            Object obj = dVar.f13355e;
            if (obj == null) {
                return super.a(i2, dVar);
            }
            if (obj instanceof ChatEntity) {
                return ((ChatEntity) obj).getDanmuType();
            }
            return super.a(i2, dVar);
        }

        public void a(int i2, n nVar, e.t.a.h.f.k.n.a.a.a.b.a.d dVar, a.C0148a aVar, TextPaint textPaint) {
            Object obj;
            if (dVar != null && (obj = dVar.f13355e) != null && (obj instanceof ChatEntity)) {
                final ChatEntity chatEntity = (ChatEntity) obj;
                if (nVar instanceof o) {
                    final o oVar = (o) nVar;
                    oVar.f3899b.setText(chatEntity.getMsgText());
                    oVar.f3899b.setBackground(ContextCompat.getDrawable(LivePusherInfoView.this.f3877b, chatEntity.getGuardType() == NumberUtils.string2int("3") ? R$drawable.fq_shape_danmu_guard_year_text_bg : R$drawable.fq_shape_danmu_guard_month_text_bg));
                    oVar.f3901d.setImageResource(chatEntity.getGuardType() == NumberUtils.string2int("3") ? R$drawable.fq_ic_guard_year_avatar_bg : R$drawable.fq_ic_guard_month_avatar_bg);
                    if (LivePusherInfoView.this.f3877b instanceof Activity) {
                        ((Activity) LivePusherInfoView.this.f3877b).runOnUiThread(new Runnable() { // from class: e.t.a.h.f.a.g0
                            @Override // java.lang.Runnable
                            public final void run() {
                                b.this.a(oVar, chatEntity);
                            }
                        });
                    }
                }
                if (nVar instanceof p) {
                    final p pVar = (p) nVar;
                    pVar.f3902b.setTextColor(ContextCompat.getColor(LivePusherInfoView.this.f3877b, chatEntity.getNobilityType() == 7 ? R$color.fq_nobility_badge_7_open_tips : R$color.fq_text_white_color));
                    pVar.f3902b.setText(chatEntity.getMsgText());
                    pVar.f3903c.setBackgroundResource(AppUtils.getNobilityAvatarBgDrawableRes(chatEntity.getNobilityType()));
                    pVar.f3905e.setImageResource(AppUtils.getNobilityBadgeDrawableRes(chatEntity.getNobilityType()));
                    pVar.f3902b.setBackgroundResource(pVar.c(chatEntity.getNobilityType()));
                    pVar.f3906f.setImageResource(pVar.a(chatEntity.getNobilityType()));
                    pVar.f3907g.setImageResource(pVar.b(chatEntity.getNobilityType()));
                    if (LivePusherInfoView.this.f3877b instanceof Activity) {
                        ((Activity) LivePusherInfoView.this.f3877b).runOnUiThread(new Runnable() { // from class: e.t.a.h.f.a.f0
                            @Override // java.lang.Runnable
                            public final void run() {
                                b.this.a(pVar, chatEntity);
                            }
                        });
                    }
                }
            }
        }

        public /* synthetic */ void a(o oVar, ChatEntity chatEntity) {
            GlideUtils.loadAvatar(LivePusherInfoView.this.f3877b, oVar.f3900c, chatEntity.getUserAvatar(), R$drawable.fq_ic_placeholder_avatar);
        }

        public /* synthetic */ void a(p pVar, ChatEntity chatEntity) {
            GlideUtils.loadAvatar(LivePusherInfoView.this.f3877b, pVar.f3904d, chatEntity.getUserAvatar(), R$drawable.fq_ic_placeholder_avatar);
        }

        @Override // e.t.a.h.f.k.n.a.a.a.b.a.r.j, e.t.a.h.f.k.n.a.a.a.b.a.r.b
        public void a(e.t.a.h.f.k.n.a.a.a.b.a.d dVar) {
            super.a(dVar);
            if (dVar != null) {
                dVar.a((Object) null);
            }
        }
    }

    /* loaded from: classes2.dex */
    public abstract class n extends j.a {
        public n(LivePusherInfoView livePusherInfoView, View view) {
            super(view);
        }

        @Override // e.t.a.h.f.k.n.a.a.a.b.a.r.j.a
        public void a(int i2, int i3) {
            try {
                super.a(i2, i3);
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }

        @Override // e.t.a.h.f.k.n.a.a.a.b.a.r.j.a
        public void a(int i2, int i3, int i4, int i5) {
            try {
                super.a(i2, i3, i4, i5);
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    public /* synthetic */ void b(Object obj) {
        this.B = VipDialog.a(this.b0, this.e0, this.c0, this.z);
        this.B.show(this.x);
    }

    public /* synthetic */ void c(Object obj) {
        e.t.a.h.d.h hVar = this.z;
        if (hVar != null) {
            hVar.b(this.n);
        }
    }

    public /* synthetic */ void d(Object obj) {
        e.t.a.h.d.h hVar = this.z;
        if (hVar != null) {
            hVar.h(this.p);
        }
    }

    public /* synthetic */ void e(Object obj) {
        e.t.a.h.d.h hVar = this.z;
        if (hVar != null) {
            hVar.a(this.f3881f);
        }
    }

    public /* synthetic */ void f(Object obj) {
        e.t.a.h.d.h hVar = this.z;
        if (hVar != null) {
            hVar.f(this.H);
        }
    }

    public /* synthetic */ void g(Object obj) {
        e.t.a.h.d.h hVar = this.z;
        if (hVar != null) {
            hVar.c(this.I);
        }
    }

    public /* synthetic */ void h(Object obj) {
        e.t.a.h.d.h hVar = this.z;
        if (hVar != null) {
            hVar.d(this.J);
        }
    }

    public final e.t.a.h.f.k.q.e a(e.t.a.h.f.k.q.c cVar, GuideBuilder.b bVar) {
        GuideBuilder guideBuilder = new GuideBuilder();
        guideBuilder.a(this.n);
        guideBuilder.a(cVar);
        guideBuilder.a(BitmapFactory.decodeResource(getResources(), R$drawable.fq_ic_guide_frame));
        guideBuilder.b(2);
        guideBuilder.a(150);
        guideBuilder.a(bVar);
        return guideBuilder.a();
    }

    public final void j() {
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this.f3877b);
        linearLayoutManager.setOrientation(0);
        this.y = new UserAvatarListAdapter(R$layout.fq_recycle_item_user_avatar);
        this.f3883h.setAdapter(this.y);
        this.f3883h.setLayoutManager(linearLayoutManager);
        this.y.bindToRecyclerView(this.f3883h);
        if (AppUtils.isEnableGuard()) {
            this.y.addHeaderView(this.v, -1, 0);
        }
        this.y.setHeaderAndEmpty(true);
        this.y.a(new UserAvatarListAdapter.b() { // from class: e.t.a.h.f.a.r0
            @Override // com.slzhibo.library.ui.adapter.UserAvatarListAdapter.b
            public final void a(UserEntity userEntity) {
                LivePusherInfoView.this.b(userEntity);
            }
        });
    }

    public void l() {
        n();
        DanmakuView danmakuView = this.u;
        if (danmakuView != null) {
            danmakuView.setCallback(null);
            this.u.p();
            this.u = null;
        }
        if (this.z != null) {
            this.z = null;
        }
        d0 d0Var = this.h0;
        if (d0Var != null) {
            d0Var.a();
        }
    }

    public /* synthetic */ void b(UserEntity userEntity) {
        e.t.a.h.d.h hVar = this.z;
        if (hVar != null) {
            hVar.a(userEntity);
        }
    }

    public void c() {
        this.I.setVisibility(8);
    }

    public void d() {
        this.L.setVisibility(8);
        this.V.setVisibility(4);
        this.R.setVisibility(4);
    }

    public void e() {
        this.H.setVisibility(8);
    }

    public void f() {
        this.K.setVisibility(8);
    }

    public void g() {
        this.J.setVisibility(8);
    }

    public final void h() {
        HashMap hashMap = new HashMap();
        hashMap.put(1, 3);
        HashMap hashMap2 = new HashMap();
        hashMap2.put(1, true);
        hashMap2.put(5, true);
        this.u = (DanmakuView) findViewById(R$id.sv_danmaku);
        this.w = DanmakuContext.h();
        this.w.a(true);
        DanmakuContext danmakuContext = this.w;
        danmakuContext.b(false);
        danmakuContext.c(2.2f);
        danmakuContext.b(1.2f);
        danmakuContext.a(new b(), (b.a) null);
        danmakuContext.b(hashMap);
        danmakuContext.a(hashMap2);
        this.u.setCallback(new c());
        this.u.a(new d(this), this.w);
        this.u.b(false);
        this.u.a(false);
        this.u.setOnDanmakuClickListener(new e());
    }

    public void b() {
        DedicateTopDialog dedicateTopDialog = this.A;
        if (dedicateTopDialog != null && dedicateTopDialog.isAdded()) {
            this.A.dismiss();
        }
        VipDialog vipDialog = this.B;
        if (vipDialog != null && vipDialog.isAdded()) {
            this.B.dismiss();
        }
    }

    public void b(long j2) {
        this.e0 = j2;
        this.r.setText(AppUtils.formatLiveVipCount(this.e0));
    }

    public void a(Activity activity) {
        this.i0 = a(new t1(), new f(this));
        this.i0.a(activity);
    }

    public void b(String str, String str2, List<BannerEntity> list) {
        this.q.b(str, str2, list);
    }

    public void a() {
        e.t.a.h.f.k.q.e eVar = this.i0;
        if (eVar != null) {
            eVar.a();
        }
    }

    public void b(String str) {
        GuardItemEntity guardItemEntity = this.a0;
        if (guardItemEntity != null) {
            guardItemEntity.expGrade = str;
        }
    }

    public /* synthetic */ void a(Object obj) {
        e.t.a.h.d.h hVar = this.z;
        if (hVar != null) {
            hVar.a(this.a0);
        }
    }

    public /* synthetic */ void i(Object obj) {
        e.t.a.h.d.h hVar = this.z;
        if (hVar != null) {
            hVar.e(this.K);
        }
    }

    public void a(int i2, FragmentManager fragmentManager, e.t.a.h.d.h hVar) {
        this.c0 = i2;
        this.x = fragmentManager;
        this.f3882g.setVisibility(AppUtils.isAudienceLiveType(this.c0) ? 0 : 8);
        this.z = hVar;
    }

    public void a(LiveItemEntity liveItemEntity, AnchorEntity anchorEntity, GuardItemEntity guardItemEntity) {
        if (liveItemEntity == null) {
            this.f3880e.setText(this.f3877b.getString(R$string.fq_top_contribution));
            return;
        }
        this.a0 = guardItemEntity;
        this.b0 = anchorEntity;
        this.d0 = NumberUtils.string2long(liveItemEntity.anchorContribution);
        GuardItemEntity guardItemEntity2 = this.a0;
        String str = anchorEntity.userId;
        guardItemEntity2.anchorId = str;
        guardItemEntity2.anchorGuardCount = liveItemEntity.anchorGuardCount;
        setFollowed(AppUtils.isAttentionAnchor(str));
        this.v.a(liveItemEntity.anchorGuardCount);
        GlideUtils.loadAvatar(this.f3877b, this.f3881f, anchorEntity.avatar);
        this.f3878c.setText(b0.a(anchorEntity.nickname, 6));
        b(NumberUtils.string2long(liveItemEntity.vipCount));
        long j2 = this.d0;
        if (j2 == -1) {
            this.f3880e.setText(this.f3877b.getString(R$string.fq_top_contribution));
            return;
        }
        if (j2 < 0) {
            this.d0 = 0L;
        }
        this.f3880e.setText(NumberUtils.formatThreeNumStr(this.d0));
    }

    public void a(UserEntity userEntity) {
        if (NumberUtils.string2int(userEntity.getExpGrade()) >= NumberUtils.string2int(SysConfigInfoManager.getInstance().getOnlineUserLevelFilter())) {
            f.a.m.a(this.y.getData()).c(new j(this, userEntity)).b(f.a.f0.b.b()).a(f.a.x.c.a.a()).a((r) new i());
        }
    }

    public /* synthetic */ void k(Object obj) {
        this.V.setVisibility(4);
        e.b.a.b.m.a().b(ConstantUtils.NOTICE_GAME_KEY, false);
    }

    public void a(String str, String str2, String str3, int i2, String str4) {
        f.a.m.a(this.y.getData()).c(new l(this, str, str2, str3, str4, i2)).b(f.a.f0.b.b()).a(f.a.x.c.a.a()).a((r) new k());
    }

    public void a(List<UserEntity> list) {
        f.a.m.a(list).c(new a(this)).b(f.a.f0.b.b()).a(f.a.x.c.a.a()).a((r) new m());
    }

    public void a(String str, String str2, List<BannerEntity> list) {
        this.q.a(str, str2, list);
    }

    public void a(ChatEntity chatEntity) {
        e.t.a.h.f.k.n.a.a.a.b.a.d a2;
        DanmakuContext danmakuContext = this.w;
        if (danmakuContext != null && (a2 = danmakuContext.o.a(1)) != null && this.u != null) {
            a2.a(chatEntity);
            a2.n = (byte) 1;
            a2.c(this.u.getCurrentTime() + 1200);
            a2.f13359i = 0;
            this.u.b(a2);
        }
    }

    public void a(int i2) {
        DanmakuView danmakuView = this.u;
        if (danmakuView != null) {
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) danmakuView.getLayoutParams();
            layoutParams.topMargin = i2;
            this.u.setLayoutParams(layoutParams);
        }
    }

    public final void a(AnimatorSet animatorSet, RelativeLayout relativeLayout) {
        if (animatorSet != null) {
            animatorSet.cancel();
            animatorSet.removeAllListeners();
            relativeLayout.setVisibility(8);
        }
    }

    public void a(GuardItemEntity guardItemEntity) {
        GuardItemEntity guardItemEntity2;
        if (guardItemEntity != null && (guardItemEntity2 = this.a0) != null) {
            String str = guardItemEntity.guardType;
            guardItemEntity2.userGuardType = str;
            guardItemEntity2.userGuardExpireTime = guardItemEntity.endTime;
            if (NumberUtils.string2int(str) == NumberUtils.string2int("1")) {
                this.a0.isOpenWeekGuard = "1";
            }
        }
    }

    public void a(String str) {
        if (this.a0 != null && !TextUtils.isEmpty(str)) {
            GuardItemEntity guardItemEntity = this.a0;
            guardItemEntity.anchorGuardCount = str;
            this.v.a(guardItemEntity.anchorGuardCount);
        }
    }

    public final void a(final d0 d0Var) {
        final e.t.a.h.f.k.n.a.a.a.c.a.a a2 = e.t.a.h.f.k.n.a.a.a.c.a.a.a(this.u);
        this.u.setOnTouchListener(new OnTouchListener() { // from class: e.t.a.h.f.a.v0
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return LivePusherInfoView.a(d0.this, a2, view, motionEvent);
            }
        });
    }

    public static /* synthetic */ boolean a(d0 d0Var, e.t.a.h.f.k.n.a.a.a.c.a.a aVar, View view, MotionEvent motionEvent) {
        boolean a2 = d0Var.a(motionEvent);
        boolean a3 = aVar != null ? aVar.a(motionEvent) : false;
        if (a2 || a3) {
        }
        return true;
    }
}
