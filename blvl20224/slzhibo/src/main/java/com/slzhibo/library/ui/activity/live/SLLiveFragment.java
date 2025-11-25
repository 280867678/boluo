package com.slzhibo.library.ui.activity.live;

import android.animation.Animator;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.support.annotation.Nullable;
import android.support.annotation.StringRes;
import android.support.v4.content.ContextCompat;
import android.support.v4.view.InputDeviceCompat;
import android.text.TextUtils;
import android.view.TextureView;
import android.view.View;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.blankj.utilcode.util.NetworkUtils;
import com.blankj.utilcode.util.PermissionUtils;
import com.slzhibo.library.R$color;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.R$style;
import com.slzhibo.library.SLLiveSDK;
import com.slzhibo.library.base.BaseFragment;
import com.slzhibo.library.http.ResultCallBack;
import com.slzhibo.library.model.ActivityListEntity;
import com.slzhibo.library.model.AnchorEntity;
import com.slzhibo.library.model.BackpackItemEntity;
import com.slzhibo.library.model.BannerEntity;
import com.slzhibo.library.model.BaseGiftBackpackEntity;
import com.slzhibo.library.model.BoomStatusEntity;
import com.slzhibo.library.model.ChatEntity;
import com.slzhibo.library.model.CheckTicketEntity;
import com.slzhibo.library.model.ComponentsEntity;
import com.slzhibo.library.model.GiftBatchItemEntity;
import com.slzhibo.library.model.GiftDownloadItemEntity;
import com.slzhibo.library.model.GiftIndexEntity;
import com.slzhibo.library.model.GiftItemEntity;
import com.slzhibo.library.model.GuardItemEntity;
import com.slzhibo.library.model.HJProductEntity;
import com.slzhibo.library.model.LYModelDataEntity;
import com.slzhibo.library.model.LiveEndEntity;
import com.slzhibo.library.model.LiveEntity;
import com.slzhibo.library.model.LiveInitInfoEntity;
import com.slzhibo.library.model.LiveItemEntity;
import com.slzhibo.library.model.LotteryBoomDetailEntity;
import com.slzhibo.library.model.MenuEntity;
import com.slzhibo.library.model.MyAccountEntity;
import com.slzhibo.library.model.OnLineUsersEntity;
import com.slzhibo.library.model.PKRecordEntity;
import com.slzhibo.library.model.PropConfigEntity;
import com.slzhibo.library.model.QMInteractTaskEntity;
import com.slzhibo.library.model.SocketMessageEvent;
import com.slzhibo.library.model.TaskBoxEntity;
import com.slzhibo.library.model.TrumpetStatusEntity;
import com.slzhibo.library.model.UserEntity;
import com.slzhibo.library.model.UserPrivateMessageEntity;
import com.slzhibo.library.model.WSAddressEntity;
import com.slzhibo.library.model.WatermarkConfigEntity;
import com.slzhibo.library.model.YYLinkApplyEntity;
import com.slzhibo.library.model.YYNoticeEntity;
import com.slzhibo.library.model.YYRTCEntity;
import com.slzhibo.library.model.db.ActivityDBEntity;
import com.slzhibo.library.model.db.GiftBoxEntity;
import com.slzhibo.library.model.db.LiveDataEntity;
import com.slzhibo.library.model.db.MsgDetailListEntity;
import com.slzhibo.library.model.db.MsgListEntity;
import com.slzhibo.library.model.db.MsgStatusEntity;
import com.slzhibo.library.model.db.WatchRecordEntity;
import com.slzhibo.library.model.event.AttentionEvent;
import com.slzhibo.library.model.event.BaseEvent;
import com.slzhibo.library.model.event.ListDataUpdateEvent;
import com.slzhibo.library.model.event.LiveTopAttentionEvent;
import com.slzhibo.library.model.event.LoginEvent;
import com.slzhibo.library.model.event.NobilityOpenEvent;
import com.slzhibo.library.model.event.UpdateBalanceEvent;
import com.slzhibo.library.service.KickDialogService;
import com.slzhibo.library.service.TokenDialogService;
import com.slzhibo.library.ui.activity.live.SLLiveFragment;
import com.slzhibo.library.ui.adapter.ChatMsgListAdapter;
import com.slzhibo.library.ui.view.custom.ComponentsView;
import com.slzhibo.library.ui.view.custom.GiftBoxView;
import com.slzhibo.library.ui.view.custom.HdLotteryWindowView;
import com.slzhibo.library.ui.view.custom.LYCommandView;
import com.slzhibo.library.ui.view.custom.LYControlWindowView;
import com.slzhibo.library.ui.view.custom.LiveAdBannerBottomView;
import com.slzhibo.library.ui.view.custom.LiveAnimationView;
import com.slzhibo.library.ui.view.custom.LiveChatMsgView;
import com.slzhibo.library.ui.view.custom.LiveEndInfoView;
import com.slzhibo.library.ui.view.custom.LiveLoadingView;
import com.slzhibo.library.ui.view.custom.LivePayEnterView;
import com.slzhibo.library.ui.view.custom.LivePusherInfoView;
import com.slzhibo.library.ui.view.custom.PKInfoView;
import com.slzhibo.library.ui.view.custom.TaskBoxView;
import com.slzhibo.library.ui.view.custom.YYLikeSeatView;
import com.slzhibo.library.ui.view.custom.YYLinkSeatListView;
import com.slzhibo.library.ui.view.dialog.CommonRuleTipsDialog;
import com.slzhibo.library.ui.view.dialog.ComponentsDialog;
import com.slzhibo.library.ui.view.dialog.GiftBackpackDialog;
import com.slzhibo.library.ui.view.dialog.GiftBagWebViewDialog;
import com.slzhibo.library.ui.view.dialog.GiftBoxPresenterDialog;
import com.slzhibo.library.ui.view.dialog.GiftWallDialog;
import com.slzhibo.library.ui.view.dialog.GuardListDialog;
import com.slzhibo.library.ui.view.dialog.GuardOpenContentDialog;
import com.slzhibo.library.ui.view.dialog.GuardOpenTipsDialog;
import com.slzhibo.library.ui.view.dialog.HJProductRecommendDialog;
import com.slzhibo.library.ui.view.dialog.LYControlWindowDialog;
import com.slzhibo.library.ui.view.dialog.LYSendGiftTipsDialog;
import com.slzhibo.library.ui.view.dialog.LiveActionBottomDialog;
import com.slzhibo.library.ui.view.dialog.LiveEndEvaluationDialog;
import com.slzhibo.library.ui.view.dialog.LiveMoreDialog;
import com.slzhibo.library.ui.view.dialog.LoadingDialog;
import com.slzhibo.library.ui.view.dialog.LotteryDialog;
import com.slzhibo.library.ui.view.dialog.NobilityOpenTipsDialog;
import com.slzhibo.library.ui.view.dialog.PKRankDialog;
import com.slzhibo.library.ui.view.dialog.PayLiveTipsDialog;
import com.slzhibo.library.ui.view.dialog.PrivateMsgDialog;
import com.slzhibo.library.ui.view.dialog.QMInteractUserDialog;
import com.slzhibo.library.ui.view.dialog.QMTaskListUserDialog;
import com.slzhibo.library.ui.view.dialog.TaskBottomDialog;
import com.slzhibo.library.ui.view.dialog.UserAchieveDialog;
import com.slzhibo.library.ui.view.dialog.UserGuardAvatarDialog;
import com.slzhibo.library.ui.view.dialog.UserNobilityAvatarDialog;
import com.slzhibo.library.ui.view.dialog.UserNormalAvatarDialog;
import com.slzhibo.library.ui.view.dialog.UserSuperAvatarDialog;
import com.slzhibo.library.ui.view.dialog.WebViewDialog;
import com.slzhibo.library.ui.view.dialog.WeekStarRankingDialog;
import com.slzhibo.library.ui.view.dialog.YYLinkActionMenuDialog;
import com.slzhibo.library.ui.view.dialog.YYLinkAnchorInviteDialog;
import com.slzhibo.library.ui.view.dialog.YYLinkSendApplyDialog;
import com.slzhibo.library.ui.view.dialog.YYNoticeManageDialog;
import com.slzhibo.library.ui.view.dialog.alert.ChatTipDialog;
import com.slzhibo.library.ui.view.dialog.alert.ComposeDialog;
import com.slzhibo.library.ui.view.dialog.alert.ComposeSuccessDialog;
import com.slzhibo.library.ui.view.dialog.alert.WarnDialog;
import com.slzhibo.library.ui.view.dialog.base.BaseRxDialogFragment;
import com.slzhibo.library.ui.view.dialog.confirm.NetworkPromptDialog;
import com.slzhibo.library.ui.view.dialog.confirm.PermissionDialog;
import com.slzhibo.library.ui.view.dialog.confirm.SureCancelDialog;
import com.slzhibo.library.ui.view.dialog.confirm.TransDialog;
import com.slzhibo.library.ui.view.gift.GiftFrameLayout;
import com.slzhibo.library.ui.view.widget.QMNoticeAnimView;
import com.slzhibo.library.ui.view.widget.QMNoticeWindow;
import com.slzhibo.library.ui.view.widget.badgeView.QBadgeView;
import com.slzhibo.library.ui.view.widget.bgabanner.TopBannerUtils;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.CacheUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.NumberUtils;
import com.slzhibo.library.utils.SysConfigInfoManager;
import com.slzhibo.library.utils.UserInfoManager;
import com.slzhibo.library.utils.immersionbar.ImmersionBar;
import com.slzhibo.library.utils.live.SimpleRxObserver;
import com.slzhibo.library.utils.picker.ImageSet;
import com.slzhibo.library.utils.rxlifecycle2.android.FragmentEvent;
import com.slzhibo.library.websocket.nvwebsocket.WsStatus;
import e.t.a.h.a.b.v2;
import e.t.a.h.a.b.w2;
import e.t.a.h.a.b.x2;
import e.t.a.h.a.b.y2;
import e.t.a.h.f.b.a4;
import e.t.a.h.f.b.t3;
import e.t.a.h.f.b.u3;
import e.t.a.h.f.b.z3;
import e.t.a.i.f0;
import e.t.a.i.k0.l;
import e.t.a.i.u;
import e.t.a.i.v;
import io.agora.rtc.RtcEngine;
import io.agora.rtc.video.VideoCanvas;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes2.dex */
public class SLLiveFragment extends BaseFragment<e.t.a.h.e.c1> implements e.t.a.h.f.g.u0, e.t.a.j.a.a, a4.c, GiftFrameLayout.f, GuardOpenContentDialog.h, PrivateMsgDialog.o {
    public LYControlWindowDialog A0;
    public String A2;
    public View B;
    public CommonRuleTipsDialog B0;
    public SocketMessageEvent B2;
    public RelativeLayout C;
    public LYSendGiftTipsDialog C0;
    public LiveEndEntity C2;
    public TextView D;
    public AnchorEntity D2;
    public TextView E;
    public String E2;
    public TextView F;
    public String F2;
    public ImageView G;
    public LiveEntity G2;
    public YYLinkSeatListView H;
    public GuardItemEntity H2;
    public ImageView I;
    public UserEntity I2;
    public YYLikeSeatView J;
    public int J2;
    public ImageView K;
    public String K2;
    public QMNoticeAnimView L;
    public ComponentsEntity L2;
    public ViewStub M;
    public ViewStub O;
    public String O2;
    public boolean P0;
    public TextureView P2;
    public LoadingDialog Q;
    public e.t.a.i.k0.n Q2;
    public TransDialog R;
    public String R0;
    public boolean R2;
    public UserNormalAvatarDialog S;
    public boolean S0;
    public UserSuperAvatarDialog T;
    public String T0;
    public UserGuardAvatarDialog U;
    public String U0;
    public boolean U2;
    public UserNobilityAvatarDialog V;
    public String V0;
    public String V2;
    public UserNobilityAvatarDialog W;
    public String W0;
    public SocketMessageEvent.ResultData W1;
    public UserNormalAvatarDialog X;
    public boolean X0;
    public SocketMessageEvent.ResultData X1;
    public TaskBottomDialog Y;
    public volatile boolean Y0;
    public e.t.a.j.b.f Y1;
    public GiftBackpackDialog Z;
    public boolean Z0;
    public Handler Z1;
    public a4 a0;
    public boolean a1;
    public Handler a2;

    /* renamed from: b  reason: collision with root package name */
    public FrameLayout f3158b;
    public LotteryDialog b0;
    public volatile boolean b1;
    public f.a.y.b b2;

    /* renamed from: c  reason: collision with root package name */
    public RelativeLayout f3159c;
    public WeekStarRankingDialog c0;
    public f.a.y.b c2;

    /* renamed from: d  reason: collision with root package name */
    public ViewStub f3160d;
    public GuardListDialog d0;
    public f.a.y.b d2;
    public GuardOpenContentDialog e0;
    public volatile boolean e1;
    public f.a.y.b e2;

    /* renamed from: f  reason: collision with root package name */
    public LivePusherInfoView f3162f;
    public GiftWallDialog f0;
    public boolean f2;

    /* renamed from: g  reason: collision with root package name */
    public LiveLoadingView f3163g;
    public UserAchieveDialog g0;
    public e.t.a.i.k0.l g2;

    /* renamed from: h  reason: collision with root package name */
    public LiveChatMsgView f3164h;
    public ComponentsDialog h0;
    public k2 h2;

    /* renamed from: i  reason: collision with root package name */
    public ViewStub f3165i;
    public PrivateMsgDialog i0;
    public boolean i2;
    public LiveMoreDialog j0;
    public RelativeLayout k;
    public WebViewDialog k0;
    public volatile boolean k1;
    public ImageView l;
    public u3 l0;
    public e.t.a.i.d0 m;
    public PKRankDialog m0;
    public volatile boolean m1;
    public ImageView n;
    public z3 n0;
    public volatile boolean n1;
    public LiveItemEntity n2;
    public TextView o;
    public SureCancelDialog o0;
    public volatile boolean o1;
    public String o2;
    public View p;
    public LiveEndEvaluationDialog p0;
    public String p2;
    public ImageView q;
    public PayLiveTipsDialog q0;
    public LiveAnimationView r;
    public QMInteractUserDialog r0;
    public String r1;
    public GiftBoxView s;
    public QMTaskListUserDialog s0;
    public ComponentsView t;
    public SureCancelDialog t0;
    public String t2;
    public LiveAdBannerBottomView u;
    public YYLinkSendApplyDialog u0;
    public l2 u1;
    public QBadgeView v;
    public YYLinkAnchorInviteDialog v0;
    public Bundle v1;
    public ComponentsView w;
    public YYLinkActionMenuDialog w0;
    public ViewStub x;
    public YYNoticeManageDialog x0;
    public SureCancelDialog y0;
    public ViewStub z;
    public HJProductRecommendDialog z0;

    /* renamed from: e  reason: collision with root package name */
    public LiveEndInfoView f3161e = null;
    public View j = null;
    public LivePayEnterView y = null;
    public PKInfoView A = null;
    public LYControlWindowView N = null;
    public LYCommandView P = null;
    public volatile boolean D0 = false;
    public volatile boolean E0 = true;
    public volatile boolean F0 = true;
    public volatile boolean G0 = true;
    public volatile boolean H0 = true;
    public int I0 = 1;
    public AtomicInteger J0 = new AtomicInteger(0);
    public volatile long K0 = this.I0 * 3;
    public double L0 = 0.0d;
    public double M0 = 0.0d;
    public AtomicLong N0 = new AtomicLong(0);
    public String O0 = "1";
    public boolean Q0 = false;
    public volatile boolean c1 = true;
    public volatile boolean d1 = true;
    public boolean f1 = false;
    public boolean g1 = false;
    public long h1 = 6000;
    public long i1 = 5000;
    public int j1 = 7;
    public volatile boolean l1 = true;
    public volatile boolean p1 = false;
    public volatile boolean q1 = false;
    public boolean s1 = false;
    public boolean t1 = true;
    public Map<String, GiftIndexEntity> w1 = new HashMap(8);
    public Map<String, GiftIndexEntity> x1 = new HashMap(8);
    public Map<String, Map<String, GiftIndexEntity>> y1 = new HashMap(128);
    public Map<String, Map<String, GiftIndexEntity>> z1 = new HashMap(128);
    public ConcurrentLinkedQueue<ChatEntity> A1 = new ConcurrentLinkedQueue<>();
    public ConcurrentLinkedQueue<SocketMessageEvent.ResultData> B1 = new ConcurrentLinkedQueue<>();
    public ConcurrentLinkedQueue<SocketMessageEvent.ResultData> C1 = new ConcurrentLinkedQueue<>();
    public List<String> D1 = new ArrayList(3);
    public volatile List<String> E1 = new ArrayList();
    public ConcurrentLinkedQueue<SocketMessageEvent.ResultData> F1 = new ConcurrentLinkedQueue<>();
    public ConcurrentLinkedQueue<SocketMessageEvent.ResultData> G1 = new ConcurrentLinkedQueue<>();
    public ConcurrentLinkedQueue<SocketMessageEvent.ResultData> H1 = new ConcurrentLinkedQueue<>();
    public ConcurrentLinkedQueue<SocketMessageEvent.ResultData> I1 = new ConcurrentLinkedQueue<>();
    public ConcurrentLinkedQueue<SocketMessageEvent.ResultData> J1 = new ConcurrentLinkedQueue<>();
    public ConcurrentLinkedQueue<SocketMessageEvent.ResultData> K1 = new ConcurrentLinkedQueue<>();
    public ConcurrentLinkedQueue<SocketMessageEvent.ResultData> L1 = new ConcurrentLinkedQueue<>();
    public AtomicBoolean M1 = new AtomicBoolean(true);
    public AtomicBoolean N1 = new AtomicBoolean(true);
    public AtomicBoolean O1 = new AtomicBoolean(true);
    public AtomicBoolean P1 = new AtomicBoolean(true);
    public AtomicBoolean Q1 = new AtomicBoolean(true);
    public AtomicBoolean R1 = new AtomicBoolean(true);
    public AtomicBoolean S1 = new AtomicBoolean(true);
    public AtomicBoolean T1 = new AtomicBoolean(true);
    public AtomicBoolean U1 = new AtomicBoolean(true);
    public AtomicBoolean V1 = new AtomicBoolean(true);
    public AtomicInteger j2 = new AtomicInteger(0);
    public long k2 = 0;
    public long l2 = 0;
    public AtomicLong m2 = new AtomicLong(0);
    public String q2 = "0";
    public String r2 = "0";
    public String s2 = "2";
    public volatile boolean u2 = false;
    public volatile boolean v2 = false;
    public volatile boolean w2 = false;
    public volatile boolean x2 = true;
    public volatile boolean y2 = false;
    public String z2 = "";
    public AtomicInteger M2 = new AtomicInteger(288);
    public boolean N2 = false;
    public int S2 = 1;
    public AtomicInteger T2 = new AtomicInteger(0);
    public AtomicBoolean W2 = new AtomicBoolean(false);
    public String X2 = null;
    public Handler.Callback Y2 = new Handler.Callback() { // from class: e.t.a.h.a.b.v0
        @Override // android.os.Handler.Callback
        public final boolean handleMessage(Message message) {
            return SLLiveFragment.this.a(message);
        }
    };
    public Object Z2 = new Object();

    /* loaded from: classes2.dex */
    public class a1 implements Runnable {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ SocketMessageEvent.ResultData f3173b;

        public a1(SocketMessageEvent.ResultData resultData) {
            this.f3173b = resultData;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (SLLiveFragment.this.n2.isHdLotterySuccessToast(this.f3173b.markId) && SLLiveFragment.this.n0 != null) {
                SLLiveFragment.this.n0.c(NumberUtils.string2int(this.f3173b.giftNum, 1));
            }
        }
    }

    /* loaded from: classes2.dex */
    public class b implements LiveLoadingView.a {
        public b() {
        }

        @Override // com.slzhibo.library.ui.view.custom.LiveLoadingView.a
        public void a(int i2) {
            if (i2 == 1) {
                SLLiveFragment.this.c(0);
            } else if (i2 == 2) {
                SLLiveFragment.this.c(1);
            } else if (i2 == 3) {
                SLLiveFragment.this.c(2);
            }
        }

        @Override // com.slzhibo.library.ui.view.custom.LiveLoadingView.a
        public void b(int i2) {
            if (i2 != 1) {
                if (i2 == 2) {
                    SLLiveFragment.this.c(0);
                }
            } else if (e.t.a.i.s.b() == -1) {
                SLLiveFragment sLLiveFragment = SLLiveFragment.this;
                sLLiveFragment.showToast(sLLiveFragment.getResources().getString(R$string.fq_text_no_network));
            } else {
                if (SLLiveFragment.this.u0()) {
                    SLLiveFragment.this.m1();
                }
                SLLiveFragment.this.R0 = "";
                SLLiveFragment.this.d1();
            }
        }
    }

    /* loaded from: classes2.dex */
    public class b0 implements ResultCallBack<Object> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ SocketMessageEvent.ResultData f3177a;

        public b0(SocketMessageEvent.ResultData resultData) {
            this.f3177a = resultData;
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i2, String str) {
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onSuccess(Object obj) {
            h.a.a.c.d().a(new ListDataUpdateEvent(true));
            SLLiveFragment.this.G2.pullStreamUrl = this.f3177a.pullStreamUrl;
            SLLiveFragment.this.L1();
            SLLiveFragment.this.E1();
        }
    }

    /* loaded from: classes2.dex */
    public class b1 extends e.t.a.h.d.q.b {
        public b1() {
        }

        @Override // e.t.a.h.d.q.b, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            SLLiveFragment.this.M1.set(true);
            if (SLLiveFragment.this.F1 == null) {
                return;
            }
            if (SLLiveFragment.this.F1.isEmpty()) {
                SLLiveFragment.this.f3162f.e();
            } else {
                SLLiveFragment.this.g(10004);
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            SLLiveFragment.this.M1.set(true);
            if (SLLiveFragment.this.F1 == null) {
                return;
            }
            if (SLLiveFragment.this.F1.isEmpty()) {
                SLLiveFragment.this.f3162f.e();
            } else {
                SLLiveFragment.this.g(10004);
            }
        }

        @Override // e.t.a.h.d.q.b, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            SLLiveFragment.this.M1.set(false);
        }
    }

    /* loaded from: classes2.dex */
    public class b2 implements e.t.a.h.d.n {
        public b2() {
        }

        @Override // e.t.a.h.d.n
        public void a(String str) {
            ((e.t.a.h.e.c1) SLLiveFragment.this.mPresenter).a(SLLiveFragment.this.o2, SLLiveFragment.this.p2, str);
        }

        @Override // e.t.a.h.d.n
        public void b() {
            if (SLLiveFragment.this.u0()) {
                SLLiveFragment.this.d(true);
            }
        }

        @Override // e.t.a.h.d.n
        public VideoCanvas c(int i2) {
            if (SLLiveFragment.this.v0()) {
                return null;
            }
            return SLLiveFragment.this.a(i2);
        }

        @Override // e.t.a.h.d.n
        public void d(int i2) {
            if (!SLLiveFragment.this.v0() && SLLiveFragment.this.u0()) {
                SLLiveFragment.this.d(true);
            }
        }

        @Override // e.t.a.h.d.n
        public void a() {
            SLLiveFragment.this.d(true);
        }

        @Override // e.t.a.h.d.n
        public void a(int i2) {
            SLLiveFragment.this.d(true);
        }

        @Override // e.t.a.h.d.n
        public void b(int i2) {
            if (!SLLiveFragment.this.v0()) {
                SLLiveFragment.this.u0();
            }
        }
    }

    /* loaded from: classes2.dex */
    public class c extends e.t.a.h.d.q.j {
        public c() {
        }

        @Override // e.t.a.h.d.q.j, e.t.a.h.f.k.b0.b
        public void a() {
            super.a();
            SLLiveFragment.this.r.setGiftAnimViewVisibility(4);
            SLLiveFragment.this.Q1();
        }
    }

    /* loaded from: classes2.dex */
    public class c0 implements Runnable {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ SocketMessageEvent.ResultData f3182b;

        public c0(SocketMessageEvent.ResultData resultData) {
            this.f3182b = resultData;
        }

        @Override // java.lang.Runnable
        public void run() {
            SLLiveFragment.this.u.a(false, this.f3182b);
            SLLiveFragment sLLiveFragment = SLLiveFragment.this;
            if (sLLiveFragment.a((BaseRxDialogFragment) sLLiveFragment.s0)) {
                SLLiveFragment.this.s0.v();
            } else if (!TextUtils.equals(this.f3182b.putUserId, UserInfoManager.getInstance().getUserId()) && SLLiveFragment.this.u.getTaskListSize() > 1) {
                SLLiveFragment.this.u.r();
            }
        }
    }

    /* loaded from: classes2.dex */
    public class c1 implements ResultCallBack<UserEntity> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ int f3184a;

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ String f3185b;

        /* renamed from: c  reason: collision with root package name */
        public final /* synthetic */ boolean f3186c;

        /* renamed from: d  reason: collision with root package name */
        public final /* synthetic */ boolean f3187d;

        /* renamed from: e  reason: collision with root package name */
        public final /* synthetic */ String f3188e;

        public c1(int i2, String str, boolean z, boolean z2, String str2) {
            this.f3184a = i2;
            this.f3185b = str;
            this.f3186c = z;
            this.f3187d = z2;
            this.f3188e = str2;
        }

        /* JADX WARN: Code restructure failed: missing block: B:11:0x0029, code lost:
            if (android.text.TextUtils.equals(r9.f3185b, r9.f3189f.S.r()) != false) goto L_0x002b;
         */
        /* JADX WARN: Code restructure failed: missing block: B:12:0x002b, code lost:
            r2 = true;
         */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x0049, code lost:
            if (android.text.TextUtils.equals(r9.f3185b, r9.f3189f.U.q()) != false) goto L_0x002b;
         */
        /* JADX WARN: Code restructure failed: missing block: B:20:0x0068, code lost:
            if (android.text.TextUtils.equals(r9.f3185b, r9.f3189f.V.r()) != false) goto L_0x002b;
         */
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void onSuccess(UserEntity r10) {
            /*
                r9 = this;
                int r0 = r9.f3184a
                r1 = 1
                r2 = 0
                if (r0 == r1) goto L_0x004c
                r3 = 2
                if (r0 == r3) goto L_0x002d
                r3 = 3
                if (r0 == r3) goto L_0x000d
                goto L_0x006b
            L_0x000d:
                com.slzhibo.library.ui.activity.live.SLLiveFragment r0 = com.slzhibo.library.ui.activity.live.SLLiveFragment.this
                com.slzhibo.library.ui.view.dialog.UserNormalAvatarDialog r3 = com.slzhibo.library.ui.activity.live.SLLiveFragment.U(r0)
                boolean r0 = com.slzhibo.library.ui.activity.live.SLLiveFragment.b(r0, r3)
                if (r0 == 0) goto L_0x006b
                java.lang.String r0 = r9.f3185b
                com.slzhibo.library.ui.activity.live.SLLiveFragment r3 = com.slzhibo.library.ui.activity.live.SLLiveFragment.this
                com.slzhibo.library.ui.view.dialog.UserNormalAvatarDialog r3 = com.slzhibo.library.ui.activity.live.SLLiveFragment.U(r3)
                java.lang.String r3 = r3.r()
                boolean r0 = android.text.TextUtils.equals(r0, r3)
                if (r0 == 0) goto L_0x006b
            L_0x002b:
                r2 = 1
                goto L_0x006b
            L_0x002d:
                com.slzhibo.library.ui.activity.live.SLLiveFragment r0 = com.slzhibo.library.ui.activity.live.SLLiveFragment.this
                com.slzhibo.library.ui.view.dialog.UserGuardAvatarDialog r3 = com.slzhibo.library.ui.activity.live.SLLiveFragment.T(r0)
                boolean r0 = com.slzhibo.library.ui.activity.live.SLLiveFragment.b(r0, r3)
                if (r0 == 0) goto L_0x006b
                java.lang.String r0 = r9.f3185b
                com.slzhibo.library.ui.activity.live.SLLiveFragment r3 = com.slzhibo.library.ui.activity.live.SLLiveFragment.this
                com.slzhibo.library.ui.view.dialog.UserGuardAvatarDialog r3 = com.slzhibo.library.ui.activity.live.SLLiveFragment.T(r3)
                java.lang.String r3 = r3.q()
                boolean r0 = android.text.TextUtils.equals(r0, r3)
                if (r0 == 0) goto L_0x006b
                goto L_0x002b
            L_0x004c:
                com.slzhibo.library.ui.activity.live.SLLiveFragment r0 = com.slzhibo.library.ui.activity.live.SLLiveFragment.this
                com.slzhibo.library.ui.view.dialog.UserNobilityAvatarDialog r3 = com.slzhibo.library.ui.activity.live.SLLiveFragment.S(r0)
                boolean r0 = com.slzhibo.library.ui.activity.live.SLLiveFragment.b(r0, r3)
                if (r0 == 0) goto L_0x006b
                java.lang.String r0 = r9.f3185b
                com.slzhibo.library.ui.activity.live.SLLiveFragment r3 = com.slzhibo.library.ui.activity.live.SLLiveFragment.this
                com.slzhibo.library.ui.view.dialog.UserNobilityAvatarDialog r3 = com.slzhibo.library.ui.activity.live.SLLiveFragment.S(r3)
                java.lang.String r3 = r3.r()
                boolean r0 = android.text.TextUtils.equals(r0, r3)
                if (r0 == 0) goto L_0x006b
                goto L_0x002b
            L_0x006b:
                if (r2 == 0) goto L_0x007e
                com.slzhibo.library.ui.activity.live.SLLiveFragment r3 = com.slzhibo.library.ui.activity.live.SLLiveFragment.this
                boolean r4 = r9.f3186c
                boolean r5 = r10.isBanPostBoolean()
                boolean r6 = r9.f3187d
                java.lang.String r7 = r9.f3185b
                java.lang.String r8 = r9.f3188e
                com.slzhibo.library.ui.activity.live.SLLiveFragment.a(r3, r4, r5, r6, r7, r8)
            L_0x007e:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.ui.activity.live.SLLiveFragment.c1.onSuccess(com.slzhibo.library.model.UserEntity):void");
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i2, String str) {
        }
    }

    /* loaded from: classes2.dex */
    public class c2 implements YYLikeSeatView.a {
        public c2() {
        }

        @Override // com.slzhibo.library.ui.view.custom.YYLikeSeatView.a
        public void a(boolean z, String str) {
            if (!z) {
                SLLiveFragment.this.T2.decrementAndGet();
                if (SLLiveFragment.this.T2.get() < 0) {
                    SLLiveFragment.this.J.a(true);
                    return;
                }
                SLLiveFragment.this.J.setLikeCount(String.valueOf(SLLiveFragment.this.T2.get()));
                ((e.t.a.h.e.c1) SLLiveFragment.this.mPresenter).b(SLLiveFragment.this.o2, String.valueOf(SLLiveFragment.this.p2), str);
            }
        }

        @Override // com.slzhibo.library.ui.view.custom.YYLikeSeatView.a
        public void onFinish() {
            SLLiveFragment.this.J.setVisibility(8);
        }
    }

    /* loaded from: classes2.dex */
    public class d extends e.t.a.h.d.q.j {
        public d() {
        }

        @Override // e.t.a.h.d.q.j, e.t.a.h.f.k.b0.b
        public void a() {
            super.a();
            SLLiveFragment.this.r.setGuardEnterAnimViewVisibility(4);
            SLLiveFragment.this.P1.set(true);
        }
    }

    /* loaded from: classes2.dex */
    public class d0 implements Runnable {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ SocketMessageEvent.ResultData f3192b;

        public d0(SocketMessageEvent.ResultData resultData) {
            this.f3192b = resultData;
        }

        @Override // java.lang.Runnable
        public void run() {
            SLLiveFragment sLLiveFragment = SLLiveFragment.this;
            SocketMessageEvent.ResultData resultData = this.f3192b;
            sLLiveFragment.a(resultData.rtcAppId, resultData.rtcToken, NumberUtils.string2int(resultData.rtcUid), this.f3192b.rtcRoomId);
        }
    }

    /* loaded from: classes2.dex */
    public class d1 implements ResultCallBack<UserEntity> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ int f3194a;

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ String f3195b;

        /* renamed from: c  reason: collision with root package name */
        public final /* synthetic */ boolean f3196c;

        /* renamed from: d  reason: collision with root package name */
        public final /* synthetic */ String f3197d;

        public d1(int i2, String str, boolean z, String str2) {
            this.f3194a = i2;
            this.f3195b = str;
            this.f3196c = z;
            this.f3197d = str2;
        }

        /* JADX WARN: Code restructure failed: missing block: B:11:0x0029, code lost:
            if (android.text.TextUtils.equals(r4.f3195b, r4.f3198e.S.r()) != false) goto L_0x002b;
         */
        /* JADX WARN: Code restructure failed: missing block: B:12:0x002b, code lost:
            r2 = true;
         */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x0049, code lost:
            if (android.text.TextUtils.equals(r4.f3195b, r4.f3198e.U.q()) != false) goto L_0x002b;
         */
        /* JADX WARN: Code restructure failed: missing block: B:20:0x0068, code lost:
            if (android.text.TextUtils.equals(r4.f3195b, r4.f3198e.V.r()) != false) goto L_0x002b;
         */
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void onSuccess(UserEntity r5) {
            /*
                r4 = this;
                int r0 = r4.f3194a
                r1 = 1
                r2 = 0
                if (r0 == r1) goto L_0x004c
                r3 = 2
                if (r0 == r3) goto L_0x002d
                r3 = 3
                if (r0 == r3) goto L_0x000d
                goto L_0x006b
            L_0x000d:
                com.slzhibo.library.ui.activity.live.SLLiveFragment r0 = com.slzhibo.library.ui.activity.live.SLLiveFragment.this
                com.slzhibo.library.ui.view.dialog.UserNormalAvatarDialog r3 = com.slzhibo.library.ui.activity.live.SLLiveFragment.U(r0)
                boolean r0 = com.slzhibo.library.ui.activity.live.SLLiveFragment.b(r0, r3)
                if (r0 == 0) goto L_0x006b
                java.lang.String r0 = r4.f3195b
                com.slzhibo.library.ui.activity.live.SLLiveFragment r3 = com.slzhibo.library.ui.activity.live.SLLiveFragment.this
                com.slzhibo.library.ui.view.dialog.UserNormalAvatarDialog r3 = com.slzhibo.library.ui.activity.live.SLLiveFragment.U(r3)
                java.lang.String r3 = r3.r()
                boolean r0 = android.text.TextUtils.equals(r0, r3)
                if (r0 == 0) goto L_0x006b
            L_0x002b:
                r2 = 1
                goto L_0x006b
            L_0x002d:
                com.slzhibo.library.ui.activity.live.SLLiveFragment r0 = com.slzhibo.library.ui.activity.live.SLLiveFragment.this
                com.slzhibo.library.ui.view.dialog.UserGuardAvatarDialog r3 = com.slzhibo.library.ui.activity.live.SLLiveFragment.T(r0)
                boolean r0 = com.slzhibo.library.ui.activity.live.SLLiveFragment.b(r0, r3)
                if (r0 == 0) goto L_0x006b
                java.lang.String r0 = r4.f3195b
                com.slzhibo.library.ui.activity.live.SLLiveFragment r3 = com.slzhibo.library.ui.activity.live.SLLiveFragment.this
                com.slzhibo.library.ui.view.dialog.UserGuardAvatarDialog r3 = com.slzhibo.library.ui.activity.live.SLLiveFragment.T(r3)
                java.lang.String r3 = r3.q()
                boolean r0 = android.text.TextUtils.equals(r0, r3)
                if (r0 == 0) goto L_0x006b
                goto L_0x002b
            L_0x004c:
                com.slzhibo.library.ui.activity.live.SLLiveFragment r0 = com.slzhibo.library.ui.activity.live.SLLiveFragment.this
                com.slzhibo.library.ui.view.dialog.UserNobilityAvatarDialog r3 = com.slzhibo.library.ui.activity.live.SLLiveFragment.S(r0)
                boolean r0 = com.slzhibo.library.ui.activity.live.SLLiveFragment.b(r0, r3)
                if (r0 == 0) goto L_0x006b
                java.lang.String r0 = r4.f3195b
                com.slzhibo.library.ui.activity.live.SLLiveFragment r3 = com.slzhibo.library.ui.activity.live.SLLiveFragment.this
                com.slzhibo.library.ui.view.dialog.UserNobilityAvatarDialog r3 = com.slzhibo.library.ui.activity.live.SLLiveFragment.S(r3)
                java.lang.String r3 = r3.r()
                boolean r0 = android.text.TextUtils.equals(r0, r3)
                if (r0 == 0) goto L_0x006b
                goto L_0x002b
            L_0x006b:
                if (r2 == 0) goto L_0x007c
                com.slzhibo.library.ui.activity.live.SLLiveFragment r0 = com.slzhibo.library.ui.activity.live.SLLiveFragment.this
                boolean r1 = r4.f3196c
                boolean r5 = r5.isBanPostBoolean()
                java.lang.String r2 = r4.f3195b
                java.lang.String r3 = r4.f3197d
                com.slzhibo.library.ui.activity.live.SLLiveFragment.a(r0, r1, r5, r2, r3)
            L_0x007c:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.ui.activity.live.SLLiveFragment.d1.onSuccess(com.slzhibo.library.model.UserEntity):void");
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i2, String str) {
        }
    }

    /* loaded from: classes2.dex */
    public class d2 implements Runnable {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ GiftItemEntity f3199b;

        public d2(GiftItemEntity giftItemEntity) {
            this.f3199b = giftItemEntity;
        }

        @Override // java.lang.Runnable
        public void run() {
            SLLiveFragment.this.Z.a(this.f3199b.markId, true);
            SLLiveFragment.this.G1();
            SLLiveFragment sLLiveFragment = SLLiveFragment.this;
            GiftItemEntity giftItemEntity = this.f3199b;
            sLLiveFragment.a(giftItemEntity.duration + giftItemEntity.active_time, giftItemEntity.markId);
        }
    }

    /* loaded from: classes2.dex */
    public class e implements LiveAnimationView.i {
        public e() {
        }

        @Override // com.slzhibo.library.ui.view.custom.LiveAnimationView.i
        public void a(e.t.a.h.f.d.d dVar) {
            SLLiveFragment.this.a(AppUtils.formatUserEntity(dVar));
        }

        @Override // com.slzhibo.library.ui.view.custom.LiveAnimationView.i
        public void b(e.t.a.h.f.d.d dVar) {
            if (!TextUtils.equals(dVar.n(), SLLiveFragment.this.I2.getUserId())) {
                return;
            }
            if (dVar.x) {
                ((GiftIndexEntity) SLLiveFragment.this.x1.get(dVar.d())).countDownStartTime = System.currentTimeMillis();
                return;
            }
            ((GiftIndexEntity) SLLiveFragment.this.w1.get(dVar.d())).countDownStartTime = System.currentTimeMillis();
        }
    }

    /* loaded from: classes2.dex */
    public class e0 implements Runnable {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ SocketMessageEvent.ResultData f3202b;

        public e0(SocketMessageEvent.ResultData resultData) {
            this.f3202b = resultData;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (SLLiveFragment.this.u0()) {
                SLLiveFragment.this.a(SLLiveFragment.this.mContext.getString(R$string.fq_yy_chat_msg_video_audience_apply_tips, this.f3202b.userName));
                SLLiveFragment.this.u.a(SLLiveFragment.this.E(this.f3202b), SLLiveFragment.this.getString(R$string.fq_yy_linking));
                if (AppUtils.isCurrentLoginUser(this.f3202b.userId) && SLLiveFragment.this.u0 != null) {
                    if (SLLiveFragment.this.u0.isAdded()) {
                        SLLiveFragment.this.u0.L();
                    } else {
                        SLLiveFragment.this.u0.A();
                    }
                }
            }
        }
    }

    /* loaded from: classes2.dex */
    public class e1 implements f.a.r<Long> {
        public e1() {
        }

        /* renamed from: a */
        public void onNext(Long l) {
            SLLiveFragment.this.K0 = l.longValue();
            if (SLLiveFragment.this.K0 == 0) {
                SLLiveFragment.this.J0.getAndSet(2);
            }
        }

        @Override // f.a.r
        public void onComplete() {
        }

        @Override // f.a.r
        public void onError(Throwable th) {
        }

        @Override // f.a.r
        public void onSubscribe(f.a.y.b bVar) {
            SLLiveFragment.this.c2 = bVar;
        }
    }

    /* loaded from: classes2.dex */
    public class e2 implements f.a.a0.a {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ String f3205a;

        public e2(String str) {
            this.f3205a = str;
        }

        @Override // f.a.a0.a
        public void run() throws Exception {
            SLLiveFragment.this.Z.a(this.f3205a, false);
        }
    }

    /* loaded from: classes2.dex */
    public class f extends e.t.a.h.d.q.j {
        public f() {
        }

        @Override // e.t.a.h.d.q.j, e.t.a.h.f.k.b0.b
        public void a() {
            super.a();
            SLLiveFragment.this.Q1.set(true);
        }
    }

    /* loaded from: classes2.dex */
    public class f0 implements Runnable {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ SocketMessageEvent.ResultData f3208b;

        public f0(SocketMessageEvent.ResultData resultData) {
            this.f3208b = resultData;
        }

        @Override // java.lang.Runnable
        public void run() {
            SLLiveFragment.this.a(SLLiveFragment.this.mContext.getString(R$string.fq_yy_chat_msg_disconnect_tips, this.f3208b.userName));
            if (AppUtils.isCurrentLoginUser(this.f3208b.userId) && this.f3208b.isToastMsg()) {
                SLLiveFragment.this.showToast(this.f3208b.text);
            }
            if (SLLiveFragment.this.u0 != null) {
                SLLiveFragment.this.u0.r();
            }
            if (!SLLiveFragment.this.u0()) {
                SLLiveFragment.this.H.c(this.f3208b.userId);
                if (AppUtils.isCurrentLoginUser(this.f3208b.userId)) {
                    if (TextUtils.equals("1", this.f3208b.type)) {
                        SLLiveFragment.this.C1();
                    }
                    SLLiveFragment.this.m((String) null);
                    SLLiveFragment sLLiveFragment = SLLiveFragment.this;
                    sLLiveFragment.dismissDialogFragment(sLLiveFragment.u0);
                }
            } else if (AppUtils.isCurrentLoginUser(this.f3208b.userId)) {
                SLLiveFragment.this.d(false);
            } else {
                SLLiveFragment.this.u.c();
            }
        }
    }

    /* loaded from: classes2.dex */
    public class f1 implements LiveMoreDialog.a {

        /* loaded from: classes2.dex */
        public class a implements ResultCallBack<QMInteractTaskEntity> {
            public a() {
            }

            /* renamed from: a */
            public void onSuccess(QMInteractTaskEntity qMInteractTaskEntity) {
                SLLiveFragment.this.a(qMInteractTaskEntity);
            }

            @Override // com.slzhibo.library.http.ResultCallBack
            public void onError(int i2, String str) {
                SLLiveFragment.this.s1();
            }
        }

        public f1() {
        }

        @Override // com.slzhibo.library.ui.view.dialog.LiveMoreDialog.a
        public void a(int i2, MenuEntity menuEntity) {
            SLLiveFragment sLLiveFragment = SLLiveFragment.this;
            sLLiveFragment.dismissDialogFragment(sLLiveFragment.j0);
            switch (menuEntity.getMenuType()) {
                case 273:
                    if (SLLiveFragment.this.isConsumptionPermissionUserToLogin()) {
                        SLLiveFragment.this.I1();
                        return;
                    }
                    return;
                case 274:
                    SLLiveFragment.this.r1();
                    return;
                case 275:
                    if (SLLiveFragment.this.isConsumptionPermissionUserToLogin()) {
                        if (SLLiveFragment.this.o0()) {
                            SLLiveFragment.this.showToast(R$string.fq_qm_live_end_start_task_tips);
                            return;
                        } else if (SLLiveFragment.this.u.h()) {
                            SLLiveFragment.this.a((QMInteractTaskEntity) null);
                            return;
                        } else {
                            ((e.t.a.h.e.c1) SLLiveFragment.this.mPresenter).d(SLLiveFragment.this.o2, new a());
                            return;
                        }
                    } else {
                        return;
                    }
                case 276:
                    SLLiveFragment.this.l(false);
                    return;
                case 277:
                    SLLiveFragment.this.a((HJProductEntity) null);
                    return;
                case 278:
                    SLLiveFragment.this.h(0);
                    return;
                default:
                    return;
            }
        }
    }

    /* loaded from: classes2.dex */
    public class f2 extends e.t.a.h.d.q.b {
        public f2() {
        }

        @Override // e.t.a.h.d.q.b, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            SLLiveFragment.this.S1.set(true);
            if (SLLiveFragment.this.I1 == null) {
                return;
            }
            if (SLLiveFragment.this.I1.isEmpty()) {
                SLLiveFragment.this.f3162f.f();
            } else {
                SLLiveFragment.this.g((int) ConstantUtils.SYS_LUCK_HIT);
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            SLLiveFragment.this.S1.set(true);
            if (SLLiveFragment.this.I1 == null) {
                return;
            }
            if (SLLiveFragment.this.I1.isEmpty()) {
                SLLiveFragment.this.f3162f.f();
            } else {
                SLLiveFragment.this.g((int) ConstantUtils.SYS_LUCK_HIT);
            }
        }

        @Override // e.t.a.h.d.q.b, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            SLLiveFragment.this.S1.set(false);
        }
    }

    /* loaded from: classes2.dex */
    public class g implements ChatMsgListAdapter.a {
        public g() {
        }

        @Override // com.slzhibo.library.ui.adapter.ChatMsgListAdapter.a
        public void a(ChatEntity chatEntity) {
            if (AppUtils.isShowUserAvatarDialog(chatEntity)) {
                SLLiveFragment.this.a(AppUtils.formatUserEntity(chatEntity));
                return;
            }
            switch (chatEntity.getMsgType()) {
                case 16:
                    SLLiveFragment.this.a(true, CacheUtils.getLocalCacheComponentsByGameId(chatEntity.getPropId()));
                    return;
                case 17:
                    SLLiveFragment.this.H1();
                    return;
                case 18:
                    if (!AppUtils.isAttentionAnchor(SLLiveFragment.this.E2)) {
                        SLLiveFragment sLLiveFragment = SLLiveFragment.this;
                        sLLiveFragment.a(true, sLLiveFragment.E2);
                        return;
                    }
                    return;
                case 19:
                    SLLiveFragment.this.n1();
                    return;
                case 20:
                    SLLiveFragment.this.J1();
                    return;
                case 21:
                    SLLiveFragment.this.F1();
                    return;
                case 22:
                    SLLiveFragment.this.a((HJProductEntity) null);
                    return;
                case 23:
                    if (TextUtils.equals(chatEntity.getTargetId(), String.valueOf(1)) || TextUtils.equals(chatEntity.getTargetId(), String.valueOf(2))) {
                        SLLiveFragment.this.h(0);
                        return;
                    } else {
                        SLLiveFragment.this.k(true);
                        return;
                    }
                default:
                    return;
            }
        }
    }

    /* loaded from: classes2.dex */
    public class g0 implements l.d {

        /* loaded from: classes2.dex */
        public class a extends SimpleRxObserver<Bitmap> {
            public a() {
            }

            /* renamed from: a */
            public void accept(Bitmap bitmap) {
                e.b.a.b.g.a(bitmap, AppUtils.getScreenshotPath(), Bitmap.CompressFormat.PNG, true);
            }

            @Override // com.slzhibo.library.utils.live.SimpleRxObserver, f.a.r
            public void onComplete() {
                super.onComplete();
                if (SLLiveFragment.this.Q != null && SLLiveFragment.this.Q.isShowing()) {
                    SLLiveFragment.this.Q.dismiss();
                }
                Intent intent = new Intent(SLLiveFragment.this.mContext, ReportLiveActivity.class);
                intent.putExtra(ConstantUtils.RESULT_ITEM, SLLiveFragment.this.D2);
                SLLiveFragment.this.startActivity(intent);
            }

            @Override // com.slzhibo.library.utils.live.SimpleRxObserver, f.a.r
            public void onError(Throwable th) {
                super.onError(th);
                if (SLLiveFragment.this.Q != null && SLLiveFragment.this.Q.isShowing()) {
                    SLLiveFragment.this.Q.dismiss();
                }
            }

            @Override // com.slzhibo.library.utils.live.SimpleRxObserver, f.a.r
            public void onSubscribe(f.a.y.b bVar) {
                super.onSubscribe(bVar);
                ((e.t.a.h.e.c1) SLLiveFragment.this.mPresenter).b(bVar);
                if (SLLiveFragment.this.Q != null) {
                    SLLiveFragment.this.Q.show();
                }
            }
        }

        public g0() {
        }

        @Override // e.t.a.i.k0.l.d
        public void a() {
            SLLiveFragment.this.i(4);
        }

        @Override // e.t.a.i.k0.l.d
        public void b() {
            if (SLLiveFragment.this.u0()) {
                SLLiveFragment.this.m1();
            }
            SLLiveFragment.this.x1();
        }

        @Override // e.t.a.i.k0.l.d
        public void c() {
            SLLiveFragment.this.J();
        }

        @Override // e.t.a.i.k0.l.d
        public void d() {
            SLLiveFragment.this.E1();
        }

        @Override // e.t.a.i.k0.l.d
        public void e() {
            SLLiveFragment.this.i(4);
            e.t.a.i.f.a(SLLiveFragment.this.l);
        }

        @Override // e.t.a.i.k0.l.d
        public void a(final Bitmap bitmap) {
            f.a.m.a(AppUtils.getViewBitmap(SLLiveFragment.this.mActivity, SLLiveFragment.this.f3159c)).a(new f.a.a0.h() { // from class: e.t.a.h.a.b.s
                @Override // f.a.a0.h
                public final Object apply(Object obj) {
                    return SLLiveFragment.g0.a(bitmap, (Bitmap) obj);
                }
            }).b(f.a.f0.b.b()).a(f.a.x.c.a.a()).a((f.a.q) SLLiveFragment.this.bindUntilEvent(FragmentEvent.DESTROY)).a((f.a.r) new a());
        }

        public static /* synthetic */ f.a.p a(Bitmap bitmap, Bitmap bitmap2) throws Exception {
            if (bitmap == null) {
                return f.a.m.a(bitmap2);
            }
            e.b.a.b.g.a(bitmap2, AppUtils.getScreenshotPath(), Bitmap.CompressFormat.PNG, true);
            return f.a.m.a(AppUtils.toConformBitmap(bitmap, e.b.a.b.g.a(AppUtils.getScreenshotPath())));
        }
    }

    /* loaded from: classes2.dex */
    public class g1 implements LotteryDialog.p0 {
        public g1() {
        }

        @Override // com.slzhibo.library.ui.view.dialog.LotteryDialog.p0
        public void a(AnchorEntity anchorEntity) {
            SLLiveFragment.this.i(anchorEntity.liveId);
        }

        @Override // com.slzhibo.library.ui.view.dialog.LotteryDialog.p0
        public void a(UserEntity userEntity) {
            SLLiveFragment.this.a(userEntity);
        }

        @Override // com.slzhibo.library.ui.view.dialog.LotteryDialog.p0
        public void a() {
            if (SLLiveFragment.this.Z != null) {
                SLLiveFragment.this.f(0);
                SLLiveFragment.this.s1 = true;
                SLLiveFragment.this.Z.d(false);
                SLLiveFragment.this.Z.show(SLLiveFragment.this.getChildFragmentManager());
            }
        }
    }

    /* loaded from: classes2.dex */
    public class g2 implements LiveEndInfoView.a {
        public g2() {
        }

        @Override // com.slzhibo.library.ui.view.custom.LiveEndInfoView.a
        public void a(View view) {
            SLLiveFragment sLLiveFragment = SLLiveFragment.this;
            sLLiveFragment.a(view, sLLiveFragment.E2);
        }

        @Override // com.slzhibo.library.ui.view.custom.LiveEndInfoView.a
        public void b() {
            SLLiveFragment.this.R0();
        }

        @Override // com.slzhibo.library.ui.view.custom.LiveEndInfoView.a
        public void a() {
            SLLiveFragment.this.i(true);
            SLLiveFragment.this.b(256, true);
            if (!SLLiveFragment.this.p0() && SLLiveFragment.this.G2 != null) {
                SLLiveFragment.this.c0();
            }
        }
    }

    /* loaded from: classes2.dex */
    public class h implements GiftBoxView.d {
        public h() {
        }

        @Override // com.slzhibo.library.ui.view.custom.GiftBoxView.d
        public void a(GiftBoxEntity giftBoxEntity) {
            if (SLLiveFragment.this.Y1 != null && SLLiveFragment.this.Y1.e() == WsStatus.CONNECT_SUCCESS) {
                SLLiveFragment.this.Y1.f(e.t.a.j.b.e.a(giftBoxEntity.giftBoxUniqueCode));
            }
        }

        @Override // com.slzhibo.library.ui.view.custom.GiftBoxView.d
        public void b(GiftBoxEntity giftBoxEntity) {
            GiftBoxPresenterDialog.a(giftBoxEntity.presenterAvatar, giftBoxEntity.presenterName).show(SLLiveFragment.this.getChildFragmentManager());
        }
    }

    /* loaded from: classes2.dex */
    public class h0 implements Runnable {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ SocketMessageEvent.ResultData f3219b;

        public h0(SocketMessageEvent.ResultData resultData) {
            this.f3219b = resultData;
        }

        @Override // java.lang.Runnable
        public void run() {
            SLLiveFragment.this.h(this.f3219b.anchorAvatar);
        }
    }

    /* loaded from: classes2.dex */
    public class h1 implements ComponentsDialog.b {
        public h1() {
        }

        @Override // com.slzhibo.library.ui.view.dialog.ComponentsDialog.b
        public void a(int i2, ComponentsEntity componentsEntity) {
            if (componentsEntity != null) {
                SLLiveFragment sLLiveFragment = SLLiveFragment.this;
                sLLiveFragment.dismissDialogFragment(sLLiveFragment.h0);
                if (componentsEntity.isCacheLotteryComponents()) {
                    SLLiveFragment.this.n1();
                } else {
                    SLLiveFragment.this.a(true, componentsEntity);
                }
            }
        }
    }

    /* loaded from: classes2.dex */
    public class h2 extends e.t.a.h.d.q.h {
        public h2() {
        }

        @Override // e.t.a.h.d.q.h, e.t.a.h.d.j
        public void a(View view) {
            if (SLLiveFragment.this.isConsumptionPermissionUser()) {
                SLLiveFragment.this.y.d();
                SLLiveFragment.this.a(true, true, true);
                return;
            }
            AppUtils.onLoginListener(SLLiveFragment.this.mContext);
        }

        @Override // e.t.a.h.d.q.h, e.t.a.h.d.j
        public void b() {
            SLLiveFragment.this.R0();
        }
    }

    /* loaded from: classes2.dex */
    public class i0 implements Runnable {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ SocketMessageEvent.ResultData f3224b;

        public i0(SocketMessageEvent.ResultData resultData) {
            this.f3224b = resultData;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (AppUtils.isCurrentLoginUser(this.f3224b.userId)) {
                if (this.f3224b.isToastMsg()) {
                    SLLiveFragment.this.showToast(this.f3224b.text);
                }
                if (SLLiveFragment.this.u0()) {
                    SLLiveFragment sLLiveFragment = SLLiveFragment.this;
                    sLLiveFragment.dismissDialogFragment(sLLiveFragment.u0);
                }
            }
        }
    }

    /* loaded from: classes2.dex */
    public class i1 extends e.t.a.h.d.q.k {
        public i1() {
        }

        @Override // e.t.a.h.d.q.k, e.t.a.h.d.m
        public void a(AnchorEntity anchorEntity) {
            super.a(anchorEntity);
            SLLiveFragment.this.a(AppUtils.formatUserEntity(anchorEntity));
        }
    }

    /* loaded from: classes2.dex */
    public class i2 extends e.t.a.h.d.q.b {
        public i2() {
        }

        @Override // e.t.a.h.d.q.b, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            SLLiveFragment.this.U1.set(true);
            if (SLLiveFragment.this.J1 == null) {
                return;
            }
            if (SLLiveFragment.this.J1.isEmpty()) {
                SLLiveFragment.this.f3162f.d();
            } else {
                SLLiveFragment.this.g((int) ConstantUtils.GAME_NOTICE);
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            SLLiveFragment.this.U1.set(true);
            if (SLLiveFragment.this.J1 == null) {
                return;
            }
            if (SLLiveFragment.this.J1.isEmpty()) {
                SLLiveFragment.this.f3162f.d();
            } else {
                SLLiveFragment.this.g((int) ConstantUtils.GAME_NOTICE);
            }
        }

        @Override // e.t.a.h.d.q.b, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            SLLiveFragment.this.U1.set(false);
        }
    }

    /* loaded from: classes2.dex */
    public class j implements Runnable {
        public j() {
        }

        @Override // java.lang.Runnable
        public void run() {
            SLLiveFragment.this.b1();
        }
    }

    /* loaded from: classes2.dex */
    public class j0 implements Runnable {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ SocketMessageEvent.ResultData f3229b;

        public j0(SocketMessageEvent.ResultData resultData) {
            this.f3229b = resultData;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (AppUtils.isCurrentLoginUser(this.f3229b.userId)) {
                SLLiveFragment sLLiveFragment = SLLiveFragment.this;
                if (sLLiveFragment.a((BaseRxDialogFragment) sLLiveFragment.u0)) {
                    SLLiveFragment sLLiveFragment2 = SLLiveFragment.this;
                    sLLiveFragment2.dismissDialogFragment(sLLiveFragment2.u0);
                }
            }
        }
    }

    /* loaded from: classes2.dex */
    public class j1 extends e.t.a.h.d.q.b {
        public j1() {
        }

        @Override // e.t.a.h.d.q.b, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            SLLiveFragment.this.T1.set(true);
            if (SLLiveFragment.this.G1 == null) {
                return;
            }
            if (SLLiveFragment.this.G1.isEmpty()) {
                SLLiveFragment.this.f3162f.c();
            } else {
                SLLiveFragment.this.g((int) ConstantUtils.ANCHOR_INFO_NOTICE);
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            SLLiveFragment.this.T1.set(true);
            if (SLLiveFragment.this.G1 == null) {
                return;
            }
            if (SLLiveFragment.this.G1.isEmpty()) {
                SLLiveFragment.this.f3162f.c();
            } else {
                SLLiveFragment.this.g((int) ConstantUtils.ANCHOR_INFO_NOTICE);
            }
        }

        @Override // e.t.a.h.d.q.b, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            SLLiveFragment.this.T1.set(false);
        }
    }

    /* loaded from: classes2.dex */
    public class j2 extends Handler {
        public j2(SLLiveFragment sLLiveFragment, Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
        }
    }

    /* loaded from: classes2.dex */
    public class k implements e.t.a.h.d.g {
        public k() {
        }

        @Override // e.t.a.h.d.g
        public void a(BannerEntity bannerEntity) {
            SLLiveFragment.this.b(bannerEntity);
        }

        @Override // e.t.a.h.d.g
        public void a(YYLinkApplyEntity yYLinkApplyEntity) {
            if (yYLinkApplyEntity != null && AppUtils.isCurrentLoginUser(yYLinkApplyEntity.userId)) {
                SLLiveFragment.this.l(false);
            }
        }

        @Override // e.t.a.h.d.g
        public void a(boolean z, HJProductEntity hJProductEntity) {
            if (hJProductEntity != null) {
                hJProductEntity.setHotFlag(z);
            }
            SLLiveFragment.this.a(hJProductEntity);
        }

        @Override // e.t.a.h.d.g
        public void a() {
            SLLiveFragment.this.k(true);
        }
    }

    /* loaded from: classes2.dex */
    public class k0 implements Runnable {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ SocketMessageEvent.ResultData f3233b;

        public k0(SocketMessageEvent.ResultData resultData) {
            this.f3233b = resultData;
        }

        @Override // java.lang.Runnable
        public void run() {
            int string2int = NumberUtils.string2int(this.f3233b.quantity, 8);
            SLLiveFragment.this.H.a(string2int);
            SLLiveFragment sLLiveFragment = SLLiveFragment.this;
            if (sLLiveFragment.a((BaseRxDialogFragment) sLLiveFragment.u0)) {
                SLLiveFragment.this.u0.b(string2int);
            }
        }
    }

    /* loaded from: classes2.dex */
    public class k1 extends e.t.a.h.d.q.i {

        /* loaded from: classes2.dex */
        public class a implements ResultCallBack<MyAccountEntity> {

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ String f3236a;

            /* renamed from: b  reason: collision with root package name */
            public final /* synthetic */ String f3237b;

            /* renamed from: c  reason: collision with root package name */
            public final /* synthetic */ String f3238c;

            /* renamed from: d  reason: collision with root package name */
            public final /* synthetic */ String f3239d;

            public a(String str, String str2, String str3, String str4) {
                this.f3236a = str;
                this.f3237b = str2;
                this.f3238c = str3;
                this.f3239d = str4;
            }

            /* renamed from: a */
            public void onSuccess(MyAccountEntity myAccountEntity) {
                SLLiveFragment.this.a(this.f3236a, this.f3237b, this.f3238c, this.f3239d);
            }

            @Override // com.slzhibo.library.http.ResultCallBack
            public void onError(int i2, String str) {
                SLLiveFragment.this.showToast(R$string.fq_userover_loading_fail);
            }
        }

        public k1() {
        }

        @Override // e.t.a.h.d.q.i, e.t.a.h.d.l
        public void a(String str, String str2, String str3, String str4) {
            if (SLLiveFragment.this.isConsumptionPermissionUserToLogin()) {
                if (SLLiveFragment.this.c1) {
                    SLLiveFragment.this.c1 = false;
                    ((e.t.a.h.e.c1) SLLiveFragment.this.mPresenter).a(true, (ResultCallBack<MyAccountEntity>) new a(str, str2, str3, str4));
                    return;
                }
                SLLiveFragment.this.a(str, str2, str3, str4);
            }
        }
    }

    /* loaded from: classes2.dex */
    public interface k2 {
        void b(boolean z);

        void u();
    }

    /* loaded from: classes2.dex */
    public class l implements TopBannerUtils.d {
        public l() {
        }

        @Override // com.slzhibo.library.ui.view.widget.bgabanner.TopBannerUtils.d
        public void a(View view) {
            if (view instanceof HdLotteryWindowView) {
                if (SLLiveFragment.this.n0 != null) {
                    SLLiveFragment.this.n0.t();
                }
                SLLiveFragment.this.u.i();
            }
        }

        @Override // com.slzhibo.library.ui.view.widget.bgabanner.TopBannerUtils.d
        public void onClick(View view) {
            if (view instanceof HdLotteryWindowView) {
                SLLiveFragment.this.i1();
            }
            if (view instanceof QMNoticeWindow) {
                SLLiveFragment.this.u.e();
                SLLiveFragment.this.a((QMInteractTaskEntity) null);
            }
        }
    }

    /* loaded from: classes2.dex */
    public class l0 implements Runnable {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ SocketMessageEvent.ResultData f3242b;

        public l0(SocketMessageEvent.ResultData resultData) {
            this.f3242b = resultData;
        }

        @Override // java.lang.Runnable
        public void run() {
            SLLiveFragment.this.H.a(NumberUtils.string2int(this.f3242b.seat), this.f3242b.seatStatus);
        }
    }

    /* loaded from: classes2.dex */
    public class l1 implements View.OnClickListener {
        public l1(SLLiveFragment sLLiveFragment) {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
        }
    }

    /* loaded from: classes2.dex */
    public class m extends e.t.a.h.d.q.l {
        public m() {
        }

        @Override // e.t.a.h.d.q.l, e.t.a.h.d.p
        public void b(int i2, YYLinkApplyEntity yYLinkApplyEntity) {
            super.b(i2, yYLinkApplyEntity);
            if (i2 != 4) {
                SLLiveFragment.this.c(yYLinkApplyEntity);
            }
        }
    }

    /* loaded from: classes2.dex */
    public class m0 implements Runnable {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ SocketMessageEvent.ResultData f3254b;

        public m0(SocketMessageEvent.ResultData resultData) {
            this.f3254b = resultData;
        }

        @Override // java.lang.Runnable
        public void run() {
            YYLinkSeatListView yYLinkSeatListView = SLLiveFragment.this.H;
            SocketMessageEvent.ResultData resultData = this.f3254b;
            yYLinkSeatListView.a(resultData.userId, resultData.quantity);
        }
    }

    /* loaded from: classes2.dex */
    public class m1 implements View.OnClickListener {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ String f3256b;

        /* renamed from: c  reason: collision with root package name */
        public final /* synthetic */ String f3257c;

        /* renamed from: d  reason: collision with root package name */
        public final /* synthetic */ String f3258d;

        /* renamed from: e  reason: collision with root package name */
        public final /* synthetic */ String f3259e;

        /* loaded from: classes2.dex */
        public class a implements ResultCallBack<Object> {
            public a() {
            }

            @Override // com.slzhibo.library.http.ResultCallBack
            public void onError(int i2, String str) {
                if (TextUtils.equals(String.valueOf(i2), ConstantUtils.GIFT_NEED_UPDATE)) {
                    SLLiveFragment sLLiveFragment = SLLiveFragment.this;
                    if (sLLiveFragment.a((BaseRxDialogFragment) sLLiveFragment.r0)) {
                        SLLiveFragment.this.r0.c(true);
                    }
                }
            }

            @Override // com.slzhibo.library.http.ResultCallBack
            public void onSuccess(Object obj) {
                SLLiveFragment sLLiveFragment = SLLiveFragment.this;
                if (sLLiveFragment.a((BaseRxDialogFragment) sLLiveFragment.r0)) {
                    SLLiveFragment.this.r0.x();
                }
                SLLiveFragment.this.showToast(R$string.fq_qm_interact_task_publish_success);
                SLLiveFragment sLLiveFragment2 = SLLiveFragment.this;
                sLLiveFragment2.dismissDialogFragment(sLLiveFragment2.r0);
            }
        }

        public m1(String str, String str2, String str3, String str4) {
            this.f3256b = str;
            this.f3257c = str2;
            this.f3258d = str3;
            this.f3259e = str4;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ((e.t.a.h.e.c1) SLLiveFragment.this.mPresenter).b(SLLiveFragment.this.o2, this.f3256b, this.f3257c, this.f3258d, this.f3259e, new a());
        }
    }

    /* loaded from: classes2.dex */
    public class n implements ResultCallBack<YYNoticeEntity> {
        public n() {
        }

        /* renamed from: a */
        public void onSuccess(YYNoticeEntity yYNoticeEntity) {
            SLLiveFragment.this.f3162f.setLinkNoticeContent(true, yYNoticeEntity == null ? null : yYNoticeEntity.content);
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i2, String str) {
        }
    }

    /* loaded from: classes2.dex */
    public class n0 implements Runnable {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ SocketMessageEvent.ResultData f3263b;

        public n0(SocketMessageEvent.ResultData resultData) {
            this.f3263b = resultData;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (SLLiveFragment.this.u0()) {
                List<String> list = this.f3263b.userIdList;
                if (list == null || list.isEmpty()) {
                    SLLiveFragment.this.u.t();
                } else {
                    SLLiveFragment.this.u.s();
                }
            }
            if (SLLiveFragment.this.v0()) {
                SLLiveFragment.this.H.setUserSpeakBySocket(this.f3263b.userIdList);
            }
        }
    }

    /* loaded from: classes2.dex */
    public class o implements ResultCallBack<YYLinkApplyEntity> {
        public o() {
        }

        /* renamed from: a */
        public void onSuccess(YYLinkApplyEntity yYLinkApplyEntity) {
            if (yYLinkApplyEntity != null && !TextUtils.isEmpty(yYLinkApplyEntity.userId)) {
                yYLinkApplyEntity.status = "1";
                SLLiveFragment.this.u.a(yYLinkApplyEntity, SLLiveFragment.this.getString(R$string.fq_yy_linking));
            }
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i2, String str) {
        }
    }

    /* loaded from: classes2.dex */
    public class o0 implements Runnable {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ SocketMessageEvent.ResultData f3270b;

        public o0(SocketMessageEvent.ResultData resultData) {
            this.f3270b = resultData;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (SLLiveFragment.this.v0()) {
                SLLiveFragment.this.a(SLLiveFragment.this.mContext.getString(R$string.fq_yy_chat_msg_voice_audience_apply_tips, this.f3270b.userName));
            }
            SLLiveFragment.this.H.d(SLLiveFragment.this.D(this.f3270b));
            if (AppUtils.isCurrentLoginUser(this.f3270b.userId)) {
                SLLiveFragment.this.m("0");
                if (SLLiveFragment.this.u0 == null) {
                    return;
                }
                if (SLLiveFragment.this.u0.isAdded()) {
                    SLLiveFragment.this.u0.L();
                } else {
                    SLLiveFragment.this.u0.A();
                }
            }
        }
    }

    /* loaded from: classes2.dex */
    public class o1 extends e.t.a.h.d.q.l {
        public o1() {
        }

        @Override // e.t.a.h.d.q.l, e.t.a.h.d.p
        public void a() {
            super.a();
            if (SLLiveFragment.this.v0()) {
                SLLiveFragment.this.m((String) null);
                SLLiveFragment.this.C1();
            }
            if (SLLiveFragment.this.u0()) {
                SLLiveFragment.this.d(false);
            }
        }
    }

    /* loaded from: classes2.dex */
    public class p implements ResultCallBack<Object> {
        public p() {
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i2, String str) {
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onSuccess(Object obj) {
            if (!AppUtils.isAttentionAnchor(SLLiveFragment.this.E2)) {
                ChatEntity chatEntity = new ChatEntity();
                chatEntity.setUid(UserInfoManager.getInstance().getUserId());
                chatEntity.setMsgText(SLLiveFragment.this.getString(R$string.fq_msg_attention_tips));
                chatEntity.setMsgType(18);
                SLLiveFragment.this.f3164h.a(chatEntity);
            }
        }
    }

    /* loaded from: classes2.dex */
    public class p0 implements Runnable {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ SocketMessageEvent.ResultData f3274b;

        public p0(SocketMessageEvent.ResultData resultData) {
            this.f3274b = resultData;
        }

        @Override // java.lang.Runnable
        public void run() {
            SLLiveFragment.this.a(SLLiveFragment.this.v0() ? SLLiveFragment.this.mContext.getString(R$string.fq_yy_apply_up, this.f3274b.userName) : SLLiveFragment.this.mContext.getString(R$string.fq_yy_apply_video_up, this.f3274b.userName));
        }
    }

    /* loaded from: classes2.dex */
    public class p1 extends e.t.a.h.d.q.l {
        public p1() {
        }

        @Override // e.t.a.h.d.q.l, e.t.a.h.d.p
        public void a(boolean z, boolean z2, YYRTCEntity yYRTCEntity) {
            if (z2 && yYRTCEntity != null) {
                SLLiveFragment.this.a(yYRTCEntity.rtcAppId, yYRTCEntity.rtcToken, NumberUtils.string2int(yYRTCEntity.rtcUid), yYRTCEntity.rtcRoomId);
                SLLiveFragment.this.l(true);
            }
        }
    }

    /* loaded from: classes2.dex */
    public class q implements ResultCallBack<Object> {
        public q() {
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i2, String str) {
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onSuccess(Object obj) {
            ChatEntity chatEntity = new ChatEntity();
            chatEntity.setMsgText(SLLiveFragment.this.getString(AppUtils.isNobilityUser() ? R$string.fq_msg_renew_nobility_tips : R$string.fq_msg_open_nobility_tips));
            chatEntity.setMsgType(17);
            SLLiveFragment.this.f3164h.a(chatEntity);
        }
    }

    /* loaded from: classes2.dex */
    public class q0 implements Runnable {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ SocketMessageEvent.ResultData f3278b;

        public q0(SocketMessageEvent.ResultData resultData) {
            this.f3278b = resultData;
        }

        @Override // java.lang.Runnable
        public void run() {
            SLLiveFragment.this.V2 = this.f3278b.gameId;
            SLLiveFragment.this.t1();
        }
    }

    /* loaded from: classes2.dex */
    public class q1 extends e.t.a.h.d.q.l {
        public q1() {
        }

        @Override // e.t.a.h.d.q.l, e.t.a.h.d.p
        public void a(int i2, YYLinkApplyEntity yYLinkApplyEntity) {
            if (yYLinkApplyEntity != null) {
                if (i2 == 4) {
                    SLLiveFragment sLLiveFragment = SLLiveFragment.this;
                    sLLiveFragment.dismissDialogFragment(sLLiveFragment.w0);
                    SLLiveFragment sLLiveFragment2 = SLLiveFragment.this;
                    sLLiveFragment2.a(sLLiveFragment2.a(yYLinkApplyEntity));
                } else if (i2 == 1) {
                    if (NumberUtils.string2int(yYLinkApplyEntity.surplusNum) > 0) {
                        SLLiveFragment.this.b(yYLinkApplyEntity);
                        SLLiveFragment sLLiveFragment3 = SLLiveFragment.this;
                        sLLiveFragment3.dismissDialogFragment(sLLiveFragment3.w0);
                        return;
                    }
                    SLLiveFragment.this.showToast(R$string.fq_yy_like_count_over);
                } else if (i2 == 3) {
                    SLLiveFragment sLLiveFragment4 = SLLiveFragment.this;
                    sLLiveFragment4.dismissDialogFragment(sLLiveFragment4.w0);
                }
            }
        }
    }

    /* loaded from: classes2.dex */
    public class r implements ResultCallBack<HJProductEntity> {
        public r() {
        }

        /* renamed from: a */
        public void onSuccess(HJProductEntity hJProductEntity) {
            if (hJProductEntity != null) {
                SLLiveFragment.this.n2.shelfId = hJProductEntity.shelfId;
                hJProductEntity.productId = hJProductEntity.id;
                hJProductEntity.productName = hJProductEntity.name;
                SLLiveFragment.this.u.a(false, hJProductEntity);
            }
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i2, String str) {
        }
    }

    /* loaded from: classes2.dex */
    public class r0 implements Runnable {
        public r0() {
        }

        @Override // java.lang.Runnable
        public void run() {
            SLLiveFragment.this.u.a(false, false);
        }
    }

    /* loaded from: classes2.dex */
    public class r1 extends e.t.a.h.d.q.f {
        public r1() {
        }

        @Override // e.t.a.h.d.q.f, e.t.a.h.d.d
        public void a(MyAccountEntity myAccountEntity) {
            super.a(myAccountEntity);
            SLLiveFragment.this.a(myAccountEntity);
        }
    }

    /* loaded from: classes2.dex */
    public class s implements ResultCallBack<Object> {
        public s() {
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i2, String str) {
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onSuccess(Object obj) {
            ChatEntity chatEntity = new ChatEntity();
            chatEntity.setMsgText(SLLiveFragment.this.D2.nickname);
            chatEntity.setTargetId(String.valueOf(1));
            chatEntity.setMsgType(23);
            SLLiveFragment.this.f3164h.a(chatEntity);
        }
    }

    /* loaded from: classes2.dex */
    public class s0 implements Runnable {
        public s0() {
        }

        @Override // java.lang.Runnable
        public void run() {
            SLLiveFragment.this.u.a(false, true);
        }
    }

    /* loaded from: classes2.dex */
    public class t implements ResultCallBack<List<YYLinkApplyEntity>> {
        public t() {
        }

        /* renamed from: a */
        public void onSuccess(List<YYLinkApplyEntity> list) {
            SLLiveFragment.this.H.setVisibility(0);
            SLLiveFragment.this.H.a(list);
            SLLiveFragment.this.f3162f.a(e.b.a.b.d.a(240.0f));
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i2, String str) {
            SLLiveFragment.this.H.setVisibility(4);
        }
    }

    /* loaded from: classes2.dex */
    public class t0 implements Runnable {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ SocketMessageEvent.ResultData f3288b;

        public t0(SocketMessageEvent.ResultData resultData) {
            this.f3288b = resultData;
        }

        @Override // java.lang.Runnable
        public void run() {
            HJProductEntity hJProductEntity = new HJProductEntity();
            SocketMessageEvent.ResultData resultData = this.f3288b;
            hJProductEntity.productId = resultData.productId;
            hJProductEntity.productName = resultData.productName;
            hJProductEntity.image = resultData.image;
            hJProductEntity.setHotFlag(true);
            SLLiveFragment sLLiveFragment = SLLiveFragment.this;
            if (sLLiveFragment.a((BaseRxDialogFragment) sLLiveFragment.z0)) {
                SLLiveFragment.this.z0.a(this.f3288b.productId, true);
            }
            SLLiveFragment.this.u.a(hJProductEntity);
        }
    }

    /* loaded from: classes2.dex */
    public class t1 extends e.t.a.h.d.q.g {
        public t1() {
        }

        @Override // e.t.a.h.d.q.g, e.t.a.h.d.f
        public void a(int i2, LYModelDataEntity.Data data) {
            super.a(i2, data);
            if (i2 != -2) {
                SLLiveFragment.this.a(true, i2, data);
            } else if (SLLiveFragment.this.isConsumptionPermissionUserToLogin()) {
                SLLiveFragment.this.h(-2);
            }
        }

        @Override // e.t.a.h.d.q.g, e.t.a.h.d.f
        public void b() {
            super.b();
            SLLiveFragment.this.h(0);
        }

        @Override // e.t.a.h.d.q.g, e.t.a.h.d.f
        public void c() {
            super.c();
            SLLiveFragment.this.u.c(true);
        }

        @Override // e.t.a.h.d.q.g, e.t.a.h.d.f
        public void onClose() {
            if (SLLiveFragment.this.A0 != null) {
                SLLiveFragment.this.A0.w();
            }
        }
    }

    /* loaded from: classes2.dex */
    public class u implements e.t.a.h.d.o {
        public u() {
        }

        @Override // e.t.a.h.d.o
        public void a() {
            ((e.t.a.h.e.c1) SLLiveFragment.this.mPresenter).o();
        }
    }

    /* loaded from: classes2.dex */
    public class u0 implements Runnable {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ SocketMessageEvent.ResultData f3292b;

        public u0(SocketMessageEvent.ResultData resultData) {
            this.f3292b = resultData;
        }

        @Override // java.lang.Runnable
        public void run() {
            SLLiveFragment sLLiveFragment = SLLiveFragment.this;
            if (sLLiveFragment.a((BaseRxDialogFragment) sLLiveFragment.z0)) {
                SLLiveFragment.this.z0.a(this.f3292b.productId, false);
            }
            SLLiveFragment.this.u.a((HJProductEntity) null);
        }
    }

    /* loaded from: classes2.dex */
    public class u1 extends e.t.a.h.d.q.b {
        public u1() {
        }

        @Override // e.t.a.h.d.q.b, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            SLLiveFragment.this.O1.set(true);
            if (SLLiveFragment.this.H1 == null) {
                return;
            }
            if (SLLiveFragment.this.H1.isEmpty()) {
                SLLiveFragment.this.f3162f.g();
            } else {
                SLLiveFragment.this.g(10005);
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            SLLiveFragment.this.O1.set(true);
            if (SLLiveFragment.this.H1 == null) {
                return;
            }
            if (SLLiveFragment.this.H1.isEmpty()) {
                SLLiveFragment.this.f3162f.g();
            } else {
                SLLiveFragment.this.g(10005);
            }
        }

        @Override // e.t.a.h.d.q.b, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            SLLiveFragment.this.O1.set(false);
        }
    }

    /* loaded from: classes2.dex */
    public class v0 implements Runnable {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ SocketMessageEvent.ResultData f3299b;

        public v0(SocketMessageEvent.ResultData resultData) {
            this.f3299b = resultData;
        }

        @Override // java.lang.Runnable
        public void run() {
            ChatEntity chatEntity = new ChatEntity();
            chatEntity.setMsgText(this.f3299b.productName);
            chatEntity.setMsgType(22);
            chatEntity.setMsgSendName(this.f3299b.userName);
            SLLiveFragment.this.f3164h.a(chatEntity);
        }
    }

    /* loaded from: classes2.dex */
    public class v1 implements ResultCallBack<Object> {
        public v1() {
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i2, String str) {
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onSuccess(Object obj) {
            SLLiveFragment.this.u.c(false);
            if (SLLiveFragment.this.N != null) {
                SLLiveFragment.this.N.e();
            }
        }
    }

    /* loaded from: classes2.dex */
    public class w implements GiftBackpackDialog.h {

        /* loaded from: classes2.dex */
        public class b implements BaseRxDialogFragment.a {
            public b() {
            }

            @Override // com.slzhibo.library.ui.view.dialog.base.BaseRxDialogFragment.a
            public void a(BaseRxDialogFragment baseRxDialogFragment) {
                SLLiveFragment sLLiveFragment = SLLiveFragment.this;
                sLLiveFragment.showDialogFragment(sLLiveFragment.Z);
            }
        }

        public w() {
        }

        @Override // com.slzhibo.library.ui.view.dialog.GiftBackpackDialog.h
        public void a(boolean z, boolean z2, BaseGiftBackpackEntity baseGiftBackpackEntity) {
            if (z2) {
                if (baseGiftBackpackEntity instanceof GiftDownloadItemEntity) {
                    SLLiveFragment.this.a((GiftDownloadItemEntity) baseGiftBackpackEntity);
                }
            } else if (baseGiftBackpackEntity instanceof BackpackItemEntity) {
                BackpackItemEntity backpackItemEntity = (BackpackItemEntity) baseGiftBackpackEntity;
                if (backpackItemEntity.isNobilityTrumpetBoolean()) {
                    SLLiveFragment.this.s1 = false;
                    SLLiveFragment sLLiveFragment = SLLiveFragment.this;
                    sLLiveFragment.dismissDialogFragment(sLLiveFragment.Z);
                    SLLiveFragment.this.j(true);
                } else if (!backpackItemEntity.isPropFragmentBoolean()) {
                    SLLiveFragment.this.a(backpackItemEntity, z);
                } else if (NumberUtils.string2int(backpackItemEntity.count) < 50) {
                    ComposeDialog.a(null, false, null).show(SLLiveFragment.this.getChildFragmentManager());
                } else {
                    ((e.t.a.h.e.c1) SLLiveFragment.this.mPresenter).e(SLLiveFragment.this.o2);
                }
            }
        }

        @Override // com.slzhibo.library.ui.view.dialog.GiftBackpackDialog.h
        public void b(View view) {
            AppUtils.onScoreListener(SLLiveFragment.this.mContext);
        }

        @Override // com.slzhibo.library.ui.view.dialog.GiftBackpackDialog.h
        public void c() {
            SLLiveFragment sLLiveFragment = SLLiveFragment.this;
            sLLiveFragment.B0 = CommonRuleTipsDialog.a(ConstantUtils.APP_PARAM_SHAKE_GIFT_RULE, sLLiveFragment.getString(R$string.fq_ly_play_desc), true, SLLiveFragment.this.getString(R$string.fq_yx_i_know), 0.57d);
            SLLiveFragment.this.B0.show(SLLiveFragment.this.getChildFragmentManager());
            SLLiveFragment.this.B0.setOnDismissListener(new b());
        }

        @Override // com.slzhibo.library.ui.view.dialog.GiftBackpackDialog.h
        public void d() {
            SLLiveFragment.this.H1();
        }

        @Override // com.slzhibo.library.ui.view.dialog.GiftBackpackDialog.h
        public void b() {
            SLLiveFragment.this.t1 = true;
            SLLiveFragment sLLiveFragment = SLLiveFragment.this;
            sLLiveFragment.c0 = WeekStarRankingDialog.a(sLLiveFragment.D2, new a());
            SLLiveFragment.this.c0.show(SLLiveFragment.this.getChildFragmentManager());
            if (SLLiveFragment.this.c0 != null) {
                SLLiveFragment.this.c0.setOnDismissListener(new BaseRxDialogFragment.a() { // from class: e.t.a.h.a.b.n
                    @Override // com.slzhibo.library.ui.view.dialog.base.BaseRxDialogFragment.a
                    public final void a(BaseRxDialogFragment baseRxDialogFragment) {
                        SLLiveFragment.w.this.a(baseRxDialogFragment);
                    }
                });
            }
        }

        /* loaded from: classes2.dex */
        public class a extends e.t.a.h.d.q.k {
            public a() {
            }

            @Override // e.t.a.h.d.q.k, e.t.a.h.d.m
            public void a(AnchorEntity anchorEntity) {
                super.a(anchorEntity);
                SLLiveFragment.this.t1 = false;
                SLLiveFragment sLLiveFragment = SLLiveFragment.this;
                sLLiveFragment.dismissDialogFragment(sLLiveFragment.c0);
                SLLiveFragment.this.i(anchorEntity.liveId);
            }

            @Override // e.t.a.h.d.q.k, e.t.a.h.d.m
            public void a(UserEntity userEntity) {
                super.a(userEntity);
                if (!TextUtils.isEmpty(userEntity.getUserId())) {
                    SLLiveFragment.this.a(userEntity);
                }
            }
        }

        @Override // com.slzhibo.library.ui.view.dialog.GiftBackpackDialog.h
        public void a(View view) {
            AppUtils.onRechargeListener(SLLiveFragment.this.mContext);
            e.t.a.i.o.d(SLLiveFragment.this.getString(R$string.fq_gift_recharge_entrance));
        }

        public /* synthetic */ void a(BaseRxDialogFragment baseRxDialogFragment) {
            if (SLLiveFragment.this.t1 && SLLiveFragment.this.Z != null && !SLLiveFragment.this.Z.isAdded()) {
                SLLiveFragment.this.Z.show(SLLiveFragment.this.getChildFragmentManager());
            }
        }

        @Override // com.slzhibo.library.ui.view.dialog.GiftBackpackDialog.h
        public void a(GiftDownloadItemEntity giftDownloadItemEntity) {
            if (!giftDownloadItemEntity.isShakeGiftFlag()) {
                return;
            }
            if (SLLiveFragment.this.l0()) {
                SLLiveFragment sLLiveFragment = SLLiveFragment.this;
                sLLiveFragment.dismissDialogFragment(sLLiveFragment.Z);
                SLLiveFragment.this.k(true);
                return;
            }
            SLLiveFragment.this.showToast(R$string.fq_ly_not_support_bluetooth_tips);
        }

        @Override // com.slzhibo.library.ui.view.dialog.GiftBackpackDialog.h
        public void a() {
            ((e.t.a.h.e.c1) SLLiveFragment.this.mPresenter).i(SLLiveFragment.this.E2);
        }
    }

    /* loaded from: classes2.dex */
    public class w0 implements Runnable {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ SocketMessageEvent.ResultData f3305b;

        public w0(SocketMessageEvent.ResultData resultData) {
            this.f3305b = resultData;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f3305b.isBluetoothConnection()) {
                ChatEntity chatEntity = new ChatEntity();
                chatEntity.setMsgText(SLLiveFragment.this.getString(R$string.fq_ly_bluetooth_connection_msg_tips_2));
                chatEntity.setTargetId(String.valueOf(2));
                chatEntity.setMsgType(23);
                SLLiveFragment.this.f3164h.a(chatEntity);
                return;
            }
            if (SLLiveFragment.this.N != null) {
                SLLiveFragment.this.N.c();
            }
            SLLiveFragment sLLiveFragment = SLLiveFragment.this;
            sLLiveFragment.dismissDialogFragment(sLLiveFragment.A0);
        }
    }

    /* loaded from: classes2.dex */
    public class w1 implements ResultCallBack<Object> {
        public w1() {
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i2, String str) {
            if (TextUtils.equals(String.valueOf(i2), ConstantUtils.GIFT_NEED_UPDATE)) {
                SLLiveFragment.this.h(false);
                if (SLLiveFragment.this.N != null) {
                    SLLiveFragment.this.N.setVisibility(4);
                }
            }
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onSuccess(Object obj) {
            SLLiveFragment.this.k(true);
        }
    }

    /* loaded from: classes2.dex */
    public class x0 implements Runnable {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ SocketMessageEvent.ResultData f3310b;

        public x0(SocketMessageEvent.ResultData resultData) {
            this.f3310b = resultData;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (AppUtils.isCurrentLoginUser(this.f3310b.userId) && this.f3310b.isBluetoothWaveBandType()) {
                SLLiveFragment.this.showToast(R$string.fq_ly_bluetooth_connection_msg_tips_4);
            }
            if (this.f3310b.isBluetoothWaveBandType()) {
                ChatEntity chatEntity = new ChatEntity();
                chatEntity.setMsgSendName(this.f3310b.userName);
                chatEntity.setMsgText(this.f3310b.modelName);
                chatEntity.setTargetId(String.valueOf(3));
                chatEntity.setMsgType(23);
                SLLiveFragment.this.f3164h.a(chatEntity);
            }
            if (this.f3310b.isBluetoothFreeType()) {
                ChatEntity chatEntity2 = new ChatEntity();
                chatEntity2.setMsgText(this.f3310b.userName);
                chatEntity2.setTargetId(String.valueOf(4));
                chatEntity2.setMsgType(23);
                SLLiveFragment.this.f3164h.a(chatEntity2);
            }
        }
    }

    /* loaded from: classes2.dex */
    public class x1 implements View.OnClickListener {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ LYModelDataEntity.Data f3312b;

        /* renamed from: c  reason: collision with root package name */
        public final /* synthetic */ String f3313c;

        /* renamed from: d  reason: collision with root package name */
        public final /* synthetic */ ResultCallBack f3314d;

        public x1(LYModelDataEntity.Data data, String str, ResultCallBack resultCallBack) {
            this.f3312b = data;
            this.f3313c = str;
            this.f3314d = resultCallBack;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            e.t.a.h.e.c1 c1Var = (e.t.a.h.e.c1) SLLiveFragment.this.mPresenter;
            LYModelDataEntity.Data data = this.f3312b;
            c1Var.a(data.id, data.waveBand, SLLiveFragment.this.o2, this.f3313c, this.f3312b.totalPrice, this.f3314d);
        }
    }

    /* loaded from: classes2.dex */
    public class y implements Runnable {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ SocketMessageEvent.ResultData f3316b;

        public y(SocketMessageEvent.ResultData resultData) {
            this.f3316b = resultData;
        }

        @Override // java.lang.Runnable
        public void run() {
            SocketMessageEvent.ResultData resultData = this.f3316b;
            String str = resultData.joinNum;
            String str2 = resultData.content;
            String str3 = resultData.price;
            String str4 = resultData.icon;
            long string2int = NumberUtils.string2int(resultData.duration, 0) * 60;
            SLLiveFragment.this.n2.giftMarkId = this.f3316b.markId;
            SLLiveFragment.this.n2.drawStatus = "1";
            SLLiveFragment sLLiveFragment = SLLiveFragment.this;
            SocketMessageEvent.ResultData resultData2 = this.f3316b;
            sLLiveFragment.a(resultData2.liveDrawRecordId, resultData2.prizeName, resultData2.prizeNum, resultData2.scope, resultData2.markId, str, str2, str3, str4, string2int, "1");
        }
    }

    /* loaded from: classes2.dex */
    public class y0 implements Runnable {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ SocketMessageEvent.ResultData f3318b;

        public y0(SocketMessageEvent.ResultData resultData) {
            this.f3318b = resultData;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (SLLiveFragment.this.P == null) {
                SLLiveFragment sLLiveFragment = SLLiveFragment.this;
                sLLiveFragment.P = (LYCommandView) sLLiveFragment.O.inflate();
            }
            LYCommandView lYCommandView = SLLiveFragment.this.P;
            SocketMessageEvent.ResultData resultData = this.f3318b;
            lYCommandView.a(resultData.waitNum, resultData.duration);
        }
    }

    /* loaded from: classes2.dex */
    public class y1 implements f.a.a0.e<ArrayList<ActivityListEntity>> {
        public y1() {
        }

        /* renamed from: a */
        public void accept(ArrayList<ActivityListEntity> arrayList) throws Exception {
            if (arrayList != null && !arrayList.isEmpty()) {
                Iterator<ActivityListEntity> it = arrayList.iterator();
                while (it.hasNext()) {
                    ActivityListEntity next = it.next();
                    if (next.isCorrectLink()) {
                        ActivityDBEntity f2 = e.t.a.i.h.f(next.id);
                        e.t.a.i.h.a(next);
                        if (f2 == null) {
                            SLLiveFragment.this.a(next);
                        } else if (f2.isShowActivityDialog()) {
                            SLLiveFragment.this.a(next);
                        }
                    }
                }
            }
        }
    }

    /* loaded from: classes2.dex */
    public class z implements Runnable {
        public z() {
        }

        @Override // java.lang.Runnable
        public void run() {
            SLLiveFragment.this.u.l();
            SLLiveFragment.this.n0.s();
        }
    }

    /* loaded from: classes2.dex */
    public class z0 implements Runnable {
        public z0() {
        }

        @Override // java.lang.Runnable
        public void run() {
            SLLiveFragment.this.R0();
        }
    }

    private void showLinkUserDisconnectLinkDialog(View.OnClickListener onClickListener) {
        this.y0 = SureCancelDialog.a(null, getString(R$string.fq_yy_link_leave_tips), getString(R$string.fq_btn_cancel), getString(R$string.fq_yy_link_leave), R$color.fq_text_black, onClickListener);
        this.y0.show(getChildFragmentManager());
    }

    @Override // e.t.a.h.f.g.u0
    public void B() {
    }

    @Override // e.t.a.h.f.g.u0
    public void G() {
    }

    @Override // e.t.a.h.f.g.u0
    public void a(TaskBoxEntity taskBoxEntity) {
    }

    @Override // com.slzhibo.library.ui.view.gift.GiftFrameLayout.f
    public void b(e.t.a.h.f.d.d dVar) {
    }

    @Override // e.t.a.h.f.g.u0
    public void c() {
    }

    @Override // e.t.a.h.f.g.u0
    public void d(String str) {
    }

    public final void dismissDialogFragment(BaseRxDialogFragment baseRxDialogFragment) {
        if (baseRxDialogFragment != null && baseRxDialogFragment.isAdded()) {
            baseRxDialogFragment.dismiss();
        }
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public void getBundle(Bundle bundle) {
        super.getBundle(bundle);
        this.G2 = (LiveEntity) getArguments().getParcelable("LIVE_ITEM");
        this.s2 = bundle.getString(ConstantUtils.RESULT_FLAG, "2");
        this.O2 = bundle.getString(ConstantUtils.RESULT_ENTER_SOURCE, getString(R$string.fq_hot_list));
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public int getLayoutId() {
        return R$layout.fq_fragment_sl_live;
    }

    @Override // e.t.a.h.f.g.u0
    public void h(int i3, String str) {
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public void initListener(View view) {
        this.g2.setOnPlayListener(new g0());
        this.f3162f.setRootView(this.f3158b, this.m);
        this.f3162f.setGiftAnimListener(new b1());
        this.f3162f.setCharmAnimListener(new j1());
        this.f3162f.setSysNoticeAnimListener(new u1());
        this.f3162f.setLuckNoticeAnimListener(new f2());
        this.f3162f.setGameNoticeAnimListener(new i2());
        this.f3162f.a(2, getChildFragmentManager(), new a());
        e.t.a.i.v.a().a(this.n, 500, new v.c() { // from class: e.t.a.h.a.b.o2
            @Override // e.t.a.i.v.c
            public final void a(Object obj) {
                SLLiveFragment.this.a(obj);
            }
        });
        e.t.a.i.v.a().a(this.p, 500, new v.c() { // from class: e.t.a.h.a.b.s0
            @Override // e.t.a.i.v.c
            public final void a(Object obj) {
                SLLiveFragment.this.c(obj);
            }
        });
        e.t.a.i.v.a().a(this.q, 500, new v.c() { // from class: e.t.a.h.a.b.j1
            @Override // e.t.a.i.v.c
            public final void a(Object obj) {
                SLLiveFragment.this.d(obj);
            }
        });
        e.t.a.i.v.a().a(this.w, 500, new v.c() { // from class: e.t.a.h.a.b.b1
            @Override // e.t.a.i.v.c
            public final void a(Object obj) {
                SLLiveFragment.this.e(obj);
            }
        });
        e.t.a.i.v.a().a(this.t, 500, new v.c() { // from class: e.t.a.h.a.b.c1
            @Override // e.t.a.i.v.c
            public final void a(Object obj) {
                SLLiveFragment.this.f(obj);
            }
        });
        e.t.a.i.v.a().a(this.o, 500, new v.c() { // from class: e.t.a.h.a.b.k
            @Override // e.t.a.i.v.c
            public final void a(Object obj) {
                SLLiveFragment.this.g(obj);
            }
        });
        this.a0.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: e.t.a.h.a.b.z0
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                SLLiveFragment.this.a(dialogInterface);
            }
        });
        this.f3163g.setOnLiveLoadingListener(new b());
        this.r.setAnimationCallback(new c(), new d(), new e(), new f());
        this.f3164h.setOnChatMsgItemClickListener(new g());
        this.s.setOnSendGiftBoxMsgListener(new h());
        this.u.setOnRefreshTaskListener(new i());
        GiftBackpackDialog giftBackpackDialog = this.Z;
        if (giftBackpackDialog != null) {
            giftBackpackDialog.setOnDismissListener(new BaseRxDialogFragment.a() { // from class: e.t.a.h.a.b.q1
                @Override // com.slzhibo.library.ui.view.dialog.base.BaseRxDialogFragment.a
                public final void a(BaseRxDialogFragment baseRxDialogFragment) {
                    SLLiveFragment.this.c(baseRxDialogFragment);
                }
            });
        }
        this.t.setOnLotteryBoomEndCallback(new e.t.a.h.d.i() { // from class: e.t.a.h.a.b.b2
            @Override // e.t.a.h.d.i
            public final void a() {
                SLLiveFragment.this.F0();
            }
        });
        this.w.setOnLotteryBoomEndCallback(new e.t.a.h.d.i() { // from class: e.t.a.h.a.b.r1
            @Override // e.t.a.h.d.i
            public final void a() {
                SLLiveFragment.this.E0();
            }
        });
        this.u.setOnAdBannerClickListener(new k());
        this.u.setOnInteractWindowClickListener(new l());
        e.t.a.i.v.a().a(this.I, 500, new v.c() { // from class: e.t.a.h.a.b.i2
            @Override // e.t.a.i.v.c
            public final void a(Object obj) {
                SLLiveFragment.this.b(obj);
            }
        });
        this.H.setLinkCallback(new m());
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public void initView(View view, @Nullable Bundle bundle) {
        this.Z1 = e.t.a.i.m.b().a(SLLiveFragment.class.getName(), this.Y2);
        this.a2 = new j2(this, Looper.getMainLooper());
        this.g2 = new e.t.a.i.k0.l(this.mContext);
        this.E1 = e.t.a.i.h.h();
        ((e.t.a.h.e.c1) this.mPresenter).q();
        CacheUtils.updateCacheVersion();
        a(view);
        f0();
        if (this.G2 != null) {
            this.N2 = true;
            h0();
        }
        e.b.a.b.m.a().b(ConstantUtils.MUTE_KEY, false);
    }

    @Override // com.slzhibo.library.ui.view.dialog.GuardOpenContentDialog.h
    public void j() {
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public void onAttachToContext(Context context) {
        super.onAttachToContext(context);
        if (context instanceof k2) {
            this.h2 = (k2) context;
        }
    }

    @Override // com.slzhibo.library.base.BaseFragment, com.slzhibo.library.utils.rxlifecycle2.components.support.RxFragment, android.support.v4.app.Fragment
    public void onDestroy() {
        V0();
        Q0();
        super.onDestroy();
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public void onEventMainThread(BaseEvent baseEvent) {
        super.onEventMainThread(baseEvent);
        if (baseEvent instanceof LoginEvent) {
            this.y2 = true;
            ((e.t.a.h.e.c1) this.mPresenter).o();
            if (r0()) {
                ((e.t.a.h.e.c1) this.mPresenter).a(this.o2, false);
            } else {
                d1();
            }
        } else {
            if (baseEvent instanceof UpdateBalanceEvent) {
                ((e.t.a.h.e.c1) this.mPresenter).o();
            }
            if (baseEvent instanceof NobilityOpenEvent) {
                NobilityOpenEvent nobilityOpenEvent = (NobilityOpenEvent) baseEvent;
                if (nobilityOpenEvent.isOpenSuccess) {
                    showToast(nobilityOpenEvent.toastTips);
                    l(nobilityOpenEvent.accountBalance);
                }
            }
        }
    }

    @Override // com.slzhibo.library.base.BaseFragment, com.slzhibo.library.utils.rxlifecycle2.components.support.RxFragment, android.support.v4.app.Fragment
    public void onPause() {
        super.onPause();
        W0();
        LivePusherInfoView livePusherInfoView = this.f3162f;
        if (livePusherInfoView != null) {
            livePusherInfoView.m();
        }
        if (this.y != null && r0()) {
            this.y.c();
        }
        if (e.t.a.i.e0.a(this.mContext)) {
            e.t.a.h.f.j.a.e().a(true);
        }
    }

    @Override // com.slzhibo.library.base.BaseFragment, com.slzhibo.library.utils.rxlifecycle2.components.support.RxFragment, android.support.v4.app.Fragment
    public void onResume() {
        super.onResume();
        a1();
        LivePusherInfoView livePusherInfoView = this.f3162f;
        if (livePusherInfoView != null) {
            livePusherInfoView.o();
        }
        if (this.y != null && r0()) {
            this.y.f();
        }
        if (e.t.a.h.f.j.a.e().d() && this.Y != null) {
            this.u.a();
            e.t.a.h.f.j.a.e().a(false);
        }
        if (this.w2 && r0()) {
            showDialogFragment(this.q0);
        }
    }

    public final void showDialogFragment(BaseRxDialogFragment baseRxDialogFragment) {
        if (baseRxDialogFragment != null && !baseRxDialogFragment.isAdded()) {
            baseRxDialogFragment.show(getChildFragmentManager());
        }
    }

    @Override // e.t.a.h.f.g.u0
    public void u() {
    }

    /* loaded from: classes2.dex */
    public class a2 extends e.t.a.h.d.q.i {
        public a2() {
        }

        @Override // e.t.a.h.d.q.i, e.t.a.h.d.l
        public void a(String str, String str2) {
            super.a(str, str2);
            b();
        }

        @Override // e.t.a.h.d.q.i, e.t.a.h.d.l
        public void b() {
            super.b();
            SLLiveFragment.this.V1.set(true);
            if (!SLLiveFragment.this.L1.isEmpty()) {
                SLLiveFragment.this.g((int) ConstantUtils.INTIMATE_TASK_NOTICE);
            }
        }

        @Override // e.t.a.h.d.q.i, e.t.a.h.d.l
        public void a(String str) {
            super.a(str);
            ((e.t.a.h.e.c1) SLLiveFragment.this.mPresenter).g(str);
        }
    }

    /* loaded from: classes2.dex */
    public class s1 extends e.t.a.h.d.q.g {
        public s1() {
        }

        @Override // e.t.a.h.d.q.g, e.t.a.h.d.f
        public void a(int i2, LYModelDataEntity.Data data) {
            super.a(i2, data);
            SLLiveFragment.this.a(false, i2, data);
        }

        @Override // e.t.a.h.d.q.g, e.t.a.h.d.f
        public void a() {
            super.a();
            SLLiveFragment.this.k(true);
        }
    }

    public final void A(SocketMessageEvent.ResultData resultData) {
        synchronized (SLLiveFragment.class) {
            if (this.I1 == null) {
                this.I1 = new ConcurrentLinkedQueue<>();
            }
            if (this.I1.size() == 9999) {
                this.I1.poll();
            }
            this.I1.offer(resultData);
        }
        a(ConstantUtils.SYS_LUCK_HIT, 4000L);
    }

    public /* synthetic */ void A0() {
        this.f3162f.d();
    }

    public final void A1() {
        f.a.y.b bVar = this.d2;
        if (bVar != null && !bVar.isDisposed()) {
            this.d2.dispose();
        }
    }

    public final void B(SocketMessageEvent.ResultData resultData) {
        synchronized (SLLiveFragment.class) {
            if (this.H1 == null) {
                this.H1 = new ConcurrentLinkedQueue<>();
            }
            if (this.H1.size() == 9999) {
                this.H1.poll();
            }
            this.H1.offer(resultData);
        }
        g(10005);
    }

    public final void B1() {
        e.t.a.i.k0.l lVar = this.g2;
        if (lVar != null) {
            lVar.p();
        }
    }

    public final void C(final SocketMessageEvent.ResultData resultData) {
        a(new Runnable() { // from class: e.t.a.h.a.b.i1
            @Override // java.lang.Runnable
            public final void run() {
                SLLiveFragment.this.P(resultData);
            }
        });
    }

    public /* synthetic */ void C0() {
        LiveMoreDialog liveMoreDialog = this.j0;
        if (liveMoreDialog != null && liveMoreDialog.isAdded()) {
            this.j0.t();
        }
    }

    public final void C1() {
        if (this.R2) {
            this.R2 = false;
            e.t.a.i.k0.n nVar = this.Q2;
            if (nVar != null) {
                nVar.a();
                this.f3158b.removeView(this.P2);
            }
            e.t.a.i.k0.l lVar = this.g2;
            if (lVar != null) {
                lVar.b(this.R0);
            }
        }
    }

    public final void D() {
        final SocketMessageEvent.ResultData poll;
        if (this.N1.get() && (poll = this.B1.poll()) != null) {
            this.N1.set(false);
            if (TextUtils.equals(this.I2.getUserId(), poll.userId)) {
                this.J2 = poll.nobilityType;
                UserInfoManager.getInstance().setNobilityType(this.J2);
                this.K2 = poll.isWeekStar;
            } else if (AppUtils.isNobilityUser(poll.nobilityType) && !poll.isPlayNobilityEnterAnim()) {
                this.N1.set(true);
                ConcurrentLinkedQueue<SocketMessageEvent.ResultData> concurrentLinkedQueue = this.B1;
                if (concurrentLinkedQueue != null && !concurrentLinkedQueue.isEmpty()) {
                    a(10002, 1000L);
                    return;
                }
                return;
            }
            final String formatExpGrade = AppUtils.formatExpGrade(poll.expGrade);
            if (!TextUtils.isEmpty(formatExpGrade)) {
                a(new Runnable() { // from class: e.t.a.h.a.b.m1
                    @Override // java.lang.Runnable
                    public final void run() {
                        SLLiveFragment.this.b(poll, formatExpGrade);
                    }
                });
            }
        }
    }

    public /* synthetic */ void D0() {
        this.a0.q();
    }

    public final void D1() {
        e.t.a.j.b.f fVar = this.Y1;
        if (fVar != null) {
            fVar.q();
            this.Y1 = null;
        }
    }

    public final void E() {
        final SocketMessageEvent.ResultData poll;
        if (this.U1.get() && (poll = this.J1.poll()) != null) {
            if (e.b.a.b.m.a().a(ConstantUtils.NOTICE_GAME_KEY, true) || !TextUtils.equals(poll.sysNoticeType, "msgBroadcastGame")) {
                this.U1.set(false);
                this.X2 = poll.gameId;
                a(new Runnable() { // from class: e.t.a.h.a.b.n1
                    @Override // java.lang.Runnable
                    public final void run() {
                        SLLiveFragment.this.J(poll);
                    }
                });
            } else if (this.J1.isEmpty()) {
                a(new Runnable() { // from class: e.t.a.h.a.b.d0
                    @Override // java.lang.Runnable
                    public final void run() {
                        SLLiveFragment.this.A0();
                    }
                });
            } else {
                g(ConstantUtils.GAME_NOTICE);
            }
        }
    }

    public /* synthetic */ void E0() {
        if (AppUtils.isEnableTurntable()) {
            ((e.t.a.h.e.c1) this.mPresenter).c(this.o2);
        }
    }

    public final void E1() {
        if (!p0()) {
            return;
        }
        if (this.R2) {
            if (v0()) {
                C1();
                g0();
                m((String) null);
            }
            i(4);
            return;
        }
        x1();
        if (u0()) {
            m1();
        }
        e.t.a.i.k0.l lVar = this.g2;
        if (lVar != null) {
            lVar.c(this.R0);
        }
    }

    public final void F() {
        final SocketMessageEvent.ResultData poll;
        if (this.M1.get() && (poll = this.F1.poll()) != null) {
            this.M1.set(false);
            this.z2 = poll.liveId;
            a(new Runnable() { // from class: e.t.a.h.a.b.m
                @Override // java.lang.Runnable
                public final void run() {
                    SLLiveFragment.this.L(poll);
                }
            });
        }
    }

    public /* synthetic */ void F0() {
        if (AppUtils.isEnableTurntable()) {
            ((e.t.a.h.e.c1) this.mPresenter).c(this.o2);
        }
    }

    public final void F1() {
        SocketMessageEvent.ResultData resultData = this.W1;
        if (resultData != null) {
            String str = resultData.id;
            String str2 = resultData.clickEvent;
            String str3 = resultData.forwardText;
            char c3 = 65535;
            int hashCode = str2.hashCode();
            if (hashCode != -370076372) {
                if (hashCode == -289024721 && str2.equals(ConstantUtils.SOCKET_MSG_CLICK_EVENT_URL)) {
                    c3 = 1;
                }
            } else if (str2.equals(ConstantUtils.SOCKET_MSG_CLICK_EVENT_LIVE)) {
                c3 = 0;
            }
            if (c3 != 0) {
                if (c3 == 1) {
                    try {
                        WebViewDialog.a("    ", str3).show(getChildFragmentManager());
                        ((e.t.a.h.e.c1) this.mPresenter).d(str);
                        return;
                    } catch (Exception unused) {
                        return;
                    }
                }
            }
            ((e.t.a.h.e.c1) this.mPresenter).d(str);
            f(str3);
        }
    }

    public /* synthetic */ void G(SocketMessageEvent.ResultData resultData) {
        LivePusherInfoView livePusherInfoView = this.f3162f;
        if (livePusherInfoView != null) {
            livePusherInfoView.a(resultData.anchorGuardCount);
        }
        ChatEntity chatEntity = new ChatEntity();
        chatEntity.setMsgType(12);
        chatEntity.setMsgSendName(resultData.userName);
        chatEntity.setExpGrade(resultData.expGrade);
        chatEntity.setGuardType(NumberUtils.string2int(resultData.guardType));
        chatEntity.setNobilityType(resultData.nobilityType);
        chatEntity.setMarkUrls(resultData.markUrls);
        chatEntity.setMsgText(AppUtils.getGuardTypeStr(this.mContext, resultData.guardType));
        this.f3164h.a(chatEntity);
        this.f3164h.a(resultData.userId, NumberUtils.string2int(resultData.guardType));
        this.f3162f.a(resultData.userId, resultData.guardType, resultData.expGrade, resultData.nobilityType, resultData.role);
        if (TextUtils.equals(resultData.userId, this.I2.getUserId())) {
            GuardItemEntity guardItemEntity = this.H2;
            guardItemEntity.userGuardType = resultData.guardType;
            a4 a4Var = this.a0;
            if (a4Var != null) {
                a4Var.a(NumberUtils.string2int(guardItemEntity.userGuardType));
            }
        }
    }

    public final void G1() {
        f.a.y.b bVar = this.e2;
        if (bVar != null && !bVar.isDisposed()) {
            this.e2.dispose();
        }
    }

    public /* synthetic */ void H(SocketMessageEvent.ResultData resultData) {
        if (resultData.isChatRegionShowNotify()) {
            ChatEntity chatEntity = new ChatEntity();
            chatEntity.setMsgType(14);
            chatEntity.setMsgSendName(resultData.userName);
            chatEntity.setExpGrade(resultData.expGrade);
            chatEntity.setGuardType(NumberUtils.string2int(resultData.guardType));
            chatEntity.setNobilityType(resultData.nobilityType);
            chatEntity.setMarkUrls(resultData.markUrls);
            chatEntity.setMsgText(getString(R$string.fq_nobility_msg_open_tips, AppUtils.getNobilityBadgeName(this.mContext, resultData.nobilityType)));
            this.f3164h.a(chatEntity);
        }
        this.f3164h.b(resultData.userId, resultData.nobilityType);
        this.f3162f.a(resultData.userId, resultData.guardType, resultData.expGrade, resultData.nobilityType, resultData.role);
    }

    public /* synthetic */ void H0() {
        LivePusherInfoView livePusherInfoView = this.f3162f;
        if (livePusherInfoView != null) {
            livePusherInfoView.b(this.I2.getExpGrade());
        }
    }

    public final void H1() {
        AppUtils.toNobilityOpenActivity(this.mContext, this.D2);
    }

    public /* synthetic */ void I(SocketMessageEvent.ResultData resultData) {
        if (resultData.isChatRegionShowNotify()) {
            ChatEntity chatEntity = new ChatEntity();
            chatEntity.setMsgType(14);
            chatEntity.setMsgSendName(resultData.userName);
            chatEntity.setExpGrade(resultData.expGrade);
            chatEntity.setGuardType(NumberUtils.string2int(resultData.guardType));
            chatEntity.setNobilityType(resultData.nobilityType);
            chatEntity.setMarkUrls(resultData.markUrls);
            chatEntity.setMsgText(getString(R$string.fq_nobility_msg_renewal_tips, AppUtils.getNobilityBadgeName(this.mContext, resultData.nobilityType)));
            this.f3164h.a(chatEntity);
        }
        this.f3164h.b(resultData.userId, resultData.nobilityType);
        this.f3162f.a(resultData.userId, resultData.guardType, resultData.expGrade, resultData.nobilityType, resultData.role);
    }

    public /* synthetic */ void I0() {
        if (!o0()) {
            dismissDialogFragment(this.m0);
            z1();
        }
    }

    public final void I1() {
        if (!AppUtils.isEnableTranslation(this.I2.getExpGrade()) && !AppUtils.isHouseSuperManager(this.I2.getRole())) {
            WarnDialog.a("TRANSLATION_TIP", getString(R$string.fq_enable_translation_level_tips, AppUtils.getEnableTranslationLevel())).show(getChildFragmentManager());
        } else if (this.X0) {
            this.X0 = false;
            showToast(R$string.fq_close_tran);
        } else {
            TransDialog transDialog = this.R;
            if (transDialog != null) {
                transDialog.show(getChildFragmentManager());
            }
        }
    }

    public final void J() {
        r();
        if (!o0()) {
            this.t1 = false;
            u1();
        }
    }

    public /* synthetic */ void J0() {
        dismissDialogFragment(this.Z);
    }

    public final void J1() {
        SocketMessageEvent.ResultData resultData = this.W1;
        if (resultData != null) {
            ((e.t.a.h.e.c1) this.mPresenter).m(resultData.trumpetId);
            f(this.W1.liveId);
        }
    }

    public /* synthetic */ void K(SocketMessageEvent.ResultData resultData) {
        GiftBoxEntity giftBoxEntity = new GiftBoxEntity();
        giftBoxEntity.expirationTime = NumberUtils.string2long(resultData.expirationTime);
        giftBoxEntity.openTime = NumberUtils.string2long(resultData.openTime);
        giftBoxEntity.giftBoxUniqueCode = resultData.giftBoxUniqueCode;
        giftBoxEntity.presenterAvatar = resultData.presenterAvatar;
        giftBoxEntity.presenterId = resultData.presenterId;
        giftBoxEntity.presenterName = resultData.presenterName;
        giftBoxEntity.userId = this.I2.getUserId();
        giftBoxEntity.liveId = this.o2;
        GiftBoxView giftBoxView = this.s;
        if (giftBoxView != null) {
            giftBoxView.setVisibility(0);
            this.s.a(giftBoxEntity);
        }
    }

    public final void K1() {
        if (this.v != null) {
            this.v.d((e.t.a.i.h.j() || SysConfigInfoManager.getInstance().isEnableQMInteractRedDot()) ? -1 : 0);
        }
    }

    public final void L() {
        final SocketMessageEvent.ResultData poll;
        if (this.R1.get() && (poll = this.K1.poll()) != null) {
            if (TextUtils.equals(poll.sysNoticeType, "userPrivateMessage")) {
                this.R1.set(false);
                final List<UserPrivateMessageEntity> list = poll.userPrivateMessageDetailsDTOList;
                if (list != null && !list.isEmpty()) {
                    ArrayList arrayList = new ArrayList();
                    a(new Runnable() { // from class: e.t.a.h.a.b.c2
                        @Override // java.lang.Runnable
                        public final void run() {
                            SLLiveFragment.this.a(poll, list);
                        }
                    });
                    for (UserPrivateMessageEntity userPrivateMessageEntity : list) {
                        if (userPrivateMessageEntity != null) {
                            arrayList.add(userPrivateMessageEntity.messageId);
                            a(userPrivateMessageEntity.messageId, userPrivateMessageEntity.userId, userPrivateMessageEntity.avatar, userPrivateMessageEntity.userName, userPrivateMessageEntity.content, userPrivateMessageEntity.winningFlag, userPrivateMessageEntity.flagContent);
                        }
                    }
                    e.t.a.j.b.f fVar = this.Y1;
                    if (fVar != null) {
                        fVar.l(e.t.a.j.b.e.a(poll.offlineFlag, arrayList));
                    }
                }
                this.R1.set(true);
                g(10006);
            } else if (TextUtils.equals(UserInfoManager.getInstance().getUserId(), poll.userId)) {
                g(10006);
            } else {
                this.R1.set(false);
                a(poll.messageId, poll.userId, poll.avatar, poll.userName, poll.content, "", "");
                e.t.a.j.b.f fVar2 = this.Y1;
                if (fVar2 != null) {
                    fVar2.c(e.t.a.j.b.e.a(poll.userId, poll.messageId));
                }
                this.R1.set(true);
                g(10006);
                a(new Runnable() { // from class: e.t.a.h.a.b.t1
                    @Override // java.lang.Runnable
                    public final void run() {
                        SLLiveFragment.this.C0();
                    }
                });
            }
        }
    }

    public final void L1() {
        this.R0 = this.G2.getDefPullStreamUrlStr();
        this.D1.clear();
        this.D1.addAll(this.G2.getPullStreamUrlList());
    }

    public final void M0() {
        ArrayList<ActivityListEntity> operateActivityListByType;
        if (!this.W2.get() && (operateActivityListByType = CacheUtils.getOperateActivityListByType(true)) != null) {
            f.a.m.a(operateActivityListByType).b(f.a.f0.b.b()).a(f.a.x.c.a.a()).b(new y1());
        }
    }

    public final void M1() {
        e.t.a.i.o.a("LeaveRoom", false);
        if (this.k2 != 0 && p0()) {
            this.l2 = System.currentTimeMillis();
            long j3 = ((this.l2 - this.k2) % 3600000) / 60000;
            if (j3 >= 1) {
                e.t.a.i.o.b(this.D2, String.valueOf(j3), this.o2, this.I2.expGrade);
            }
        }
    }

    @Override // e.t.a.h.f.g.u0
    public void N() {
        showToast(R$string.fq_send_trumpet_suc);
        this.j2.decrementAndGet();
        if (this.j2.get() == 0) {
            this.j2.set(0);
        }
        this.a0.a(this.i2, this.j2.get());
        GiftBackpackDialog giftBackpackDialog = this.Z;
        if (giftBackpackDialog != null) {
            giftBackpackDialog.E();
        }
    }

    public final void N0() {
        if (AppUtils.highThanBoJue(this.W1.nobilityType) && TextUtils.equals(this.W1.clickEvent, ConstantUtils.SOCKET_MSG_CLICK_EVENT_LIVE)) {
            f(this.W1.forwardLiveId);
        }
    }

    public final void N1() {
        m((String) null);
        YYLinkSeatListView yYLinkSeatListView = this.H;
        if (yYLinkSeatListView != null) {
            yYLinkSeatListView.a();
        }
        YYLikeSeatView yYLikeSeatView = this.J;
        if (yYLikeSeatView != null) {
            yYLikeSeatView.setVisibility(8);
            this.J.c();
        }
    }

    public final void O() {
        final SocketMessageEvent.ResultData poll;
        if (this.S1.get() && (poll = this.I1.poll()) != null) {
            this.S1.set(false);
            this.A2 = poll.forwardLiveId;
            a(new Runnable() { // from class: e.t.a.h.a.b.z
                @Override // java.lang.Runnable
                public final void run() {
                    SLLiveFragment.this.N(poll);
                }
            });
        }
    }

    public void O0() {
        NetworkPromptDialog.a(getResources().getString(R$string.fq_text_mobile_net), getResources().getString(R$string.fq_text_go_on), getResources().getString(R$string.fq_text_stop), e.t.a.h.a.b.a0.f11910b, new View.OnClickListener() { // from class: e.t.a.h.a.b.h0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SLLiveFragment.this.d(view);
            }
        }).show(getChildFragmentManager());
    }

    public final void O1() {
        if (AppUtils.isConsumptionPermissionUser() && this.k2 != 0 && p0()) {
            this.l2 = System.currentTimeMillis();
            long j3 = ((this.l2 - this.k2) % 3600000) / 60000;
            if (j3 >= 1) {
                ((e.t.a.h.e.c1) this.mPresenter).b(this.o2, j3);
            }
        }
    }

    public /* synthetic */ void P(SocketMessageEvent.ResultData resultData) {
        l(resultData.getAccountBalance());
    }

    public final void P0() {
        e.t.a.i.k0.l lVar = this.g2;
        if (lVar != null) {
            lVar.e();
        }
    }

    public final void P1() {
        e.t.a.j.b.f fVar = this.Y1;
        if (fVar != null) {
            fVar.i();
        }
    }

    public void Q0() {
        P0();
        a4 a4Var = this.a0;
        if (a4Var != null) {
            a4Var.l();
            this.a0 = null;
        }
        LivePusherInfoView livePusherInfoView = this.f3162f;
        if (livePusherInfoView != null) {
            livePusherInfoView.l();
        }
        LiveLoadingView liveLoadingView = this.f3163g;
        if (liveLoadingView != null) {
            liveLoadingView.a();
        }
        e.t.a.i.d0 d0Var = this.m;
        if (d0Var != null) {
            d0Var.a();
        }
        LiveAdBannerBottomView liveAdBannerBottomView = this.u;
        if (liveAdBannerBottomView != null) {
            liveAdBannerBottomView.k();
        }
    }

    public final void Q1() {
        this.T0 = "";
        e.t.a.j.b.f fVar = this.Y1;
        if (fVar != null) {
            fVar.j();
        }
    }

    public final void R0() {
        D1();
        this.mActivity.onBackPressed();
    }

    public void S0() {
        e.t.a.j.b.f fVar = this.Y1;
        if (fVar != null) {
            fVar.b();
        }
    }

    public /* synthetic */ void T(SocketMessageEvent.ResultData resultData) {
        PrivateMsgDialog privateMsgDialog = this.i0;
        if (privateMsgDialog != null && privateMsgDialog.isAdded()) {
            this.i0.a(resultData.messageId, resultData.status);
        }
    }

    public final void T0() {
        this.p1 = false;
        ComponentsEntity componentsEntity = this.L2;
        if (componentsEntity == null || !componentsEntity.isCacheLotteryComponents()) {
            this.t.c();
        } else {
            this.w.c();
        }
    }

    public /* synthetic */ void U(SocketMessageEvent.ResultData resultData) {
        if (!o0()) {
            String str = this.o2;
            AnchorEntity anchorEntity = this.D2;
            a(str, anchorEntity.nickname, anchorEntity.avatar, resultData.matcherUserId, resultData.matcherLiveId, resultData.matcherAvatar, resultData.matcherUserName, 0L, 0L, false, false);
        }
    }

    public void U0() {
        e.t.a.i.u.a().a(getLifecycleProvider(), 2L, TimeUnit.SECONDS, new u.d() { // from class: e.t.a.h.a.b.l1
            @Override // e.t.a.i.u.d
            public final void a(long j3) {
                SLLiveFragment.this.b(j3);
            }
        });
    }

    @Override // e.t.a.h.f.g.u0
    public void V() {
        b(R$string.fq_connect_fail);
        e.t.a.j.b.f fVar = this.Y1;
        if (fVar != null) {
            fVar.l();
            this.Y1.a(WsStatus.CONNECT_FAIL);
            this.F0 = false;
            this.Y0 = true;
            TextView textView = this.o;
            if (textView != null) {
                textView.setText(R$string.fq_click_reconnect);
            }
        }
        c(false);
    }

    public final void V0() {
        YYLinkSendApplyDialog yYLinkSendApplyDialog;
        G1();
        e.b.a.b.m.a().b(ConstantUtils.MUTE_KEY, false);
        e.b.a.b.m.a().b(ConstantUtils.NOTICE_GAME_KEY, true);
        if (this.R2 || ((yYLinkSendApplyDialog = this.u0) != null && yYLinkSendApplyDialog.x())) {
            ((e.t.a.h.e.c1) this.mPresenter).a(v0(), this.o2, this.p2, (ResultCallBack<Object>) null);
            C1();
        }
        O1();
        M1();
        if (p0()) {
            ((e.t.a.h.e.c1) this.mPresenter).k(ConstantUtils.LEAVE_TYPE);
        }
        this.m.b();
        b(258, true);
        i(4);
        e.t.a.i.m.b().a();
        D1();
        T();
        GiftBoxView giftBoxView = this.s;
        if (giftBoxView != null) {
            giftBoxView.setVisibility(4);
            this.s.h();
        }
        LiveAdBannerBottomView liveAdBannerBottomView = this.u;
        if (liveAdBannerBottomView != null) {
            liveAdBannerBottomView.m();
        }
        TaskBottomDialog taskBottomDialog = this.Y;
        if (taskBottomDialog != null) {
            taskBottomDialog.onDestroy();
            this.Y = null;
        }
        LivePusherInfoView livePusherInfoView = this.f3162f;
        if (livePusherInfoView != null) {
            livePusherInfoView.n();
        }
        LiveChatMsgView liveChatMsgView = this.f3164h;
        if (liveChatMsgView != null) {
            liveChatMsgView.d();
        }
        if (this.y != null && r0()) {
            this.y.d();
        }
        LotteryDialog lotteryDialog = this.b0;
        if (lotteryDialog != null) {
            lotteryDialog.T();
            this.b0 = null;
        }
        T0();
        Handler handler = this.a2;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        Handler handler2 = this.Z1;
        if (handler2 != null) {
            handler2.removeCallbacksAndMessages(null);
        }
        f.a.y.b bVar = this.c2;
        if (bVar != null && !bVar.isDisposed()) {
            this.c2.dispose();
            this.c2 = null;
        }
        GiftBackpackDialog giftBackpackDialog = this.Z;
        if (giftBackpackDialog != null) {
            giftBackpackDialog.A();
            this.Z = null;
        }
        u3 u3Var = this.l0;
        if (u3Var != null) {
            u3Var.n();
        }
        z3 z3Var = this.n0;
        if (z3Var != null) {
            z3Var.t();
        }
        if (this.f1) {
            z1();
        }
        LiveAnimationView liveAnimationView = this.r;
        if (liveAnimationView != null) {
            liveAnimationView.e();
        }
        if (this.p0 != null) {
            this.p0 = null;
        }
        if (this.r0 != null) {
            this.r0 = null;
        }
        w();
        X0();
        if (v0()) {
            N1();
        }
        ((e.t.a.h.e.c1) this.mPresenter).i();
        t();
        Z0();
    }

    public /* synthetic */ void W(SocketMessageEvent.ResultData resultData) {
        if (!o0()) {
            a(resultData.anchorALiveId, resultData.anchorAFP, resultData.anchorAPopularity, resultData.anchorAAssists, resultData.anchorBLiveId, resultData.anchorBFP, resultData.anchorBPopularity, resultData.anchorBAssists);
        }
    }

    public final void W0() {
        e.t.a.i.k0.l lVar;
        boolean z2 = !n0();
        if (this.Q2 != null && this.R2) {
            this.U2 = !e.b.a.b.m.a().a(ConstantUtils.MUTE_KEY);
            if (this.U2) {
                this.Q2.b(true);
                ((e.t.a.h.e.c1) this.mPresenter).a(v0(), this.o2, String.valueOf(this.p2), 1);
            }
            if (z2) {
                this.Q2.a(true);
            }
        }
        if (!this.R2 && !o0() && (lVar = this.g2) != null) {
            if (z2) {
                lVar.k();
            }
            this.P0 = true;
        }
    }

    public /* synthetic */ void X(SocketMessageEvent.ResultData resultData) {
        PKInfoView pKInfoView;
        if (!o0() && (pKInfoView = this.A) != null) {
            pKInfoView.a(resultData.liveId, resultData.avatar);
        }
    }

    public final void X0() {
        PayLiveTipsDialog payLiveTipsDialog = this.q0;
        if (payLiveTipsDialog != null) {
            this.w2 = false;
            payLiveTipsDialog.q();
            dismissDialogFragment(this.q0);
            this.q0 = null;
        }
    }

    public final void Y() {
        if (TextUtils.equals("recommend", this.W1.type) && TextUtils.equals(this.W1.clickEvent, ConstantUtils.SOCKET_MSG_CLICK_EVENT_LIVE)) {
            f(this.W1.forwardLiveId);
        }
    }

    public final void Y0() {
        e.t.a.i.k0.l lVar = this.g2;
        if (lVar != null) {
            lVar.n();
        }
    }

    public /* synthetic */ void Z(SocketMessageEvent.ResultData resultData) {
        if (AppUtils.isCurrentLoginUser(resultData.userId)) {
            e.t.a.i.k0.n nVar = this.Q2;
            if (nVar != null) {
                nVar.b(resultData.isMuteStatus());
                showToast(!resultData.isMuteStatus() ? R$string.fq_yy_user_open_microphone_tips : R$string.fq_yy_user_disable_microphone_tips);
                e.b.a.b.m.a().b(ConstantUtils.MUTE_KEY, resultData.isMuteStatus());
            }
            if (resultData.isToastMsg()) {
                showToast(resultData.text);
            }
        }
        if (v0()) {
            this.H.a(resultData.userId, !resultData.isMuteStatus());
            if (AppUtils.isCurrentLoginUser(resultData.userId)) {
                m(resultData.isQuiet);
                if (a((BaseRxDialogFragment) this.u0)) {
                    this.u0.a(resultData.isQuiet);
                }
            }
        }
        if (u0()) {
            this.u.b(resultData.isQuiet);
            if (a((BaseRxDialogFragment) this.u0)) {
                this.u0.a(resultData.isQuiet);
            }
        }
    }

    public final void Z0() {
        this.o2 = "";
        this.p2 = "";
        this.R0 = "";
        this.A2 = "";
        this.z2 = "";
        this.X1 = null;
        this.T0 = "";
        this.l1 = true;
        this.U0 = "";
        this.g1 = false;
        this.M1.set(true);
        this.T1.set(true);
        this.U1.set(true);
        this.N1.set(true);
        this.P1.set(true);
        this.O1.set(true);
        this.S1.set(true);
        this.Q1.set(true);
        this.V1.set(true);
        this.P0 = false;
        this.Q0 = false;
        this.o1 = false;
        this.n1 = false;
        this.m1 = false;
        this.Y0 = false;
        this.Z0 = false;
        this.a1 = false;
        this.b1 = false;
        this.e1 = false;
        this.f2 = false;
        this.S0 = false;
        this.k1 = false;
        this.D0 = false;
        this.E0 = true;
        this.F0 = true;
        this.G0 = true;
        this.H0 = true;
        this.I0 = 1;
        this.J0.set(0);
        this.j2.set(0);
        this.K0 = this.I0 * 3;
        this.L0 = 0.0d;
        this.M0 = 0.0d;
        this.N0.set(0L);
        this.O0 = "1";
        this.I2 = null;
        this.H2 = null;
        this.D2 = null;
        this.d1 = true;
        this.c1 = true;
        this.k2 = 0L;
        this.l2 = 0L;
        this.m2.set(0L);
        this.q2 = "0";
        this.u2 = false;
        this.v2 = false;
        this.w2 = false;
        this.x2 = true;
        this.r2 = "0";
        this.N2 = false;
        this.p1 = false;
        this.y2 = false;
        this.f1 = false;
        this.O2 = getString(R$string.fq_hot_list);
        this.R2 = false;
        this.q1 = false;
        this.V2 = "";
    }

    public final int a0() {
        return Z() - this.B.getHeight();
    }

    public final void a1() {
        e.t.a.i.k0.l lVar;
        boolean z2 = !n0();
        e.t.a.i.k0.n nVar = this.Q2;
        if (nVar != null && this.R2) {
            if (this.U2) {
                nVar.b(false);
                ((e.t.a.h.e.c1) this.mPresenter).a(v0(), this.o2, String.valueOf(this.p2), 0);
            }
            if (z2) {
                this.Q2.a(false);
            }
        }
        if (!this.R2 && !o0() && (lVar = this.g2) != null) {
            if (z2) {
                lVar.a(this.P0);
            }
            this.P0 = false;
        }
    }

    public final void b0() {
        if (u0()) {
            d(false);
        }
        if (v0()) {
            N1();
        }
        T();
        B1();
        this.Q0 = true;
        this.g1 = false;
        k1();
    }

    public final void b1() {
        LiveDataEntity liveDataEntity = new LiveDataEntity();
        liveDataEntity.liveId = this.o2;
        AnchorEntity anchorEntity = this.D2;
        liveDataEntity.anchorId = anchorEntity.openId;
        liveDataEntity.appId = anchorEntity.appId;
        liveDataEntity.endTime = System.currentTimeMillis();
        liveDataEntity.startTime = this.k2;
        AnchorEntity anchorEntity2 = this.D2;
        liveDataEntity.expGrade = anchorEntity2.expGrade;
        liveDataEntity.nickname = anchorEntity2.nickname;
        liveDataEntity.tag = anchorEntity2.tag;
        liveDataEntity.viewerLevel = this.I2.expGrade;
        e.t.a.i.h.a(liveDataEntity);
    }

    public final void c0() {
        if (SysConfigInfoManager.getInstance().isEnableLiveGuide()) {
            this.x2 = false;
            i(false);
            if (this.j == null) {
                this.j = this.f3165i.inflate();
            }
            this.j.findViewById(R$id.iv_know).setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.a.b.g1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    SLLiveFragment.this.b(view);
                }
            });
        } else {
            i(true);
        }
        k0();
        if (this.n2.isVoiceRoomType()) {
            this.K.setVisibility(0);
            GlideUtils.loadImage(this.mContext, this.K, this.n2.backgroundUrl, R$drawable.fq_ic_yy_link_live_bg);
            i(false);
            this.I.setVisibility(0);
            this.f3162f.setLiveAdBannerViewVisibility(false);
            g0();
            ((e.t.a.h.e.c1) this.mPresenter).b(1L, this.o2, new n());
        } else {
            this.I.setVisibility(8);
            this.K.setVisibility(4);
            this.H.setVisibility(4);
            i(true);
            this.f3162f.setLiveAdBannerViewVisibility(true);
            ((e.t.a.h.e.c1) this.mPresenter).a(3L, this.o2, this.p2, new o());
        }
        if (this.n2.isPKLiveRoom()) {
            GlideUtils.loadImage(this.mContext, this.l, R$drawable.fq_ic_pk_main_bottom_bg);
            String str = this.o2;
            AnchorEntity anchorEntity = this.D2;
            String str2 = anchorEntity.nickname;
            String str3 = anchorEntity.avatar;
            LiveItemEntity liveItemEntity = this.n2;
            a(str, str2, str3, liveItemEntity.lianmaiTargetAnchorId, liveItemEntity.lianmaiTargetLiveId, liveItemEntity.lianmaiTargetAnchorAvatar, liveItemEntity.lianmaiTargetAnchorName, NumberUtils.string2long(liveItemEntity.pkTimeRemain), NumberUtils.string2long(this.n2.pkPunishTime), this.n2.isPKStart(), true);
            if (this.n2.isPKStart()) {
                ((e.t.a.h.e.c1) this.mPresenter).a(this.o2, this.n2.isPKEnd(), false);
            }
        }
        t1();
        this.V0 = AppUtils.formatLiveSocketUrl(this.n2.wsAddress, this.o2, this.p2, this.I2.getUserId(), "2", this.t2);
        i0();
        ((e.t.a.h.e.c1) this.mPresenter).a(this.o2, AppUtils.getOnlineCountSynInterval());
        ((e.t.a.h.e.c1) this.mPresenter).a(this.o2, this.F2);
        ((e.t.a.h.e.c1) this.mPresenter).a(5L, this.o2);
        c1();
        ((e.t.a.h.e.c1) this.mPresenter).k(ConstantUtils.ENTER_TYPE);
        ((e.t.a.h.e.c1) this.mPresenter).b(5L, this.o2);
        if (AppUtils.isEnableTurntable()) {
            ((e.t.a.h.e.c1) this.mPresenter).c(this.o2);
        }
        ((e.t.a.h.e.c1) this.mPresenter).b(new p());
        ((e.t.a.h.e.c1) this.mPresenter).c(new q());
        ((e.t.a.h.e.c1) this.mPresenter).a(5L, this.o2, new r());
        if (l0()) {
            k(false);
            ((e.t.a.h.e.c1) this.mPresenter).d(new s());
            GiftBackpackDialog giftBackpackDialog = this.Z;
            if (giftBackpackDialog != null) {
                giftBackpackDialog.g(l0());
            }
        }
    }

    public final void c1() {
        ((e.t.a.h.e.c1) this.mPresenter).a("2");
        ((e.t.a.h.e.c1) this.mPresenter).a("7");
        ((e.t.a.h.e.c1) this.mPresenter).a("3");
        ((e.t.a.h.e.c1) this.mPresenter).l();
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public e.t.a.h.e.c1 createPresenter() {
        return new e.t.a.h.e.c1(this.mContext, this);
    }

    public final void d0() {
        this.f3163g.c();
    }

    public final void d1() {
        a(false, this.u2, this.v2);
    }

    /* renamed from: e0 */
    public final void G0() {
        UserEntity userEntity;
        if (this.n1 && (userEntity = this.I2) != null && AppUtils.isAudience(userEntity.getRole())) {
            a4 a4Var = this.a0;
            if (a4Var != null) {
                a4Var.r();
                a(new SocketMessageEvent.ResultData(), getString(R$string.fq_anchor_start_banned), 5);
            }
        } else if (this.m1) {
            a4 a4Var2 = this.a0;
            if (a4Var2 != null) {
                a4Var2.q();
            }
        } else if (this.o1) {
            a4 a4Var3 = this.a0;
            if (a4Var3 != null) {
                a4Var3.b(e.t.a.i.i.b(this.W0));
            }
        } else {
            a4 a4Var4 = this.a0;
            if (a4Var4 != null) {
                a4Var4.b();
            }
        }
    }

    public final void e1() {
        if (this.l.getVisibility() != 0) {
            this.l.setVisibility(0);
        }
        GlideUtils.loadImageBlur(this.mContext, this.l, this.D2.liveCoverUrl, R$drawable.fq_shape_default_cover_bg);
    }

    public final void f0() {
        List<GiftDownloadItemEntity> b3 = e.t.a.f.k.g().b();
        if (b3 == null || b3.size() == 0) {
            this.e1 = true;
            return;
        }
        this.e1 = false;
        b(b3);
    }

    public final void f1() {
        if (this.F0) {
            showToast(R$string.fq_start_connect_socket);
        } else if (this.Y0) {
            e.t.a.j.b.f fVar = this.Y1;
            if (fVar != null) {
                fVar.l();
                this.Y1.k();
            }
        } else {
            j(false);
            g(true);
        }
    }

    public final void g0() {
        ((e.t.a.h.e.c1) this.mPresenter).b(1L, this.o2, this.p2, new t());
    }

    public final void g1() {
        if (this.h0 == null) {
            this.h0 = ComponentsDialog.a(this.p1, new h1());
            this.h0.show(getChildFragmentManager());
            return;
        }
        this.v1 = new Bundle();
        this.v1.putBoolean(ConstantUtils.RESULT_FLAG, this.p1);
        this.h0.setArguments(this.v1);
        showDialogFragment(this.h0);
    }

    public final void h0() {
        e.b.a.b.m.a().b(ConstantUtils.IS_CLOSE_QM_WINDOW, false);
        LiveEntity liveEntity = this.G2;
        this.o2 = liveEntity.liveId;
        this.p2 = liveEntity.liveCount;
        this.g1 = liveEntity.isOnLiving();
        this.D2 = a(this.G2);
        e1();
        if (this.N2) {
            L1();
            this.g2.a(this.f3158b, this.R0);
        }
        if (TextUtils.equals("2", this.s2)) {
            ((e.t.a.h.e.c1) this.mPresenter).a(this.o2, true);
        } else if (this.G2.isTimePayLive()) {
            showToast(R$string.fq_pay_time_live_toast);
            R0();
        } else if (this.G2.isRelationBoolean()) {
            ((e.t.a.h.e.c1) this.mPresenter).a(this.o2, false);
        } else if (!r0()) {
            if (this.G2.isPayLiveTicket()) {
                this.u2 = s0();
                this.v2 = false;
                this.q2 = this.G2.chargeType;
            }
            d1();
        } else if (e.t.a.i.h.e(this.o2, this.p2)) {
            a(false, true, false);
        } else {
            ((e.t.a.h.e.c1) this.mPresenter).a(this.o2, false);
        }
    }

    public final void h1() {
        AnchorEntity anchorEntity = this.D2;
        e.t.a.i.o.a(anchorEntity.openId, anchorEntity.appId, anchorEntity.nickname, this.o2, this.I2.expGrade);
        e.t.a.i.f.c(this.p);
        if (m0() && this.Z != null) {
            f(0);
            if (!this.Z.isAdded()) {
                this.s1 = false;
                showDialogFragment(this.Z);
            }
        }
    }

    public final void i0() {
        if (this.Y1 == null) {
            b(R$string.fq_start_connect_socket);
            this.Y1 = e.t.a.j.b.f.r();
            this.Y1.a(this, this.V0, AppUtils.getSocketHeartBeatInterval());
            this.Y1.setOnWebSocketListener(new x());
        }
    }

    public final void i1() {
        z3 z3Var = this.n0;
        if (z3Var != null) {
            z3Var.show();
        }
    }

    public final void j0() {
        this.u.setTaskBoxVisibility(8);
        if (this.Y == null) {
            this.Y = TaskBottomDialog.b(new TaskBottomDialog.a() { // from class: e.t.a.h.a.b.p1
                @Override // com.slzhibo.library.ui.view.dialog.TaskBottomDialog.a
                public final void a(TaskBoxEntity taskBoxEntity) {
                    SLLiveFragment.this.d(taskBoxEntity);
                }
            });
        }
        ((e.t.a.h.e.c1) this.mPresenter).a(false);
    }

    public final void j1() {
        String liveTitle = this.f3164h.getLiveTitle();
        String linkNoticeContent = this.f3162f.getLinkNoticeContent();
        if (this.x0 == null) {
            this.x0 = YYNoticeManageDialog.a(this.o2, liveTitle, linkNoticeContent);
            this.x0.show(getChildFragmentManager());
            return;
        }
        this.v1 = new Bundle();
        this.v1.putString(ConstantUtils.RESULT_ID, this.o2);
        this.v1.putString(ConstantUtils.RESULT_ITEM, liveTitle);
        this.v1.putString(ConstantUtils.RESULT_FLAG, linkNoticeContent);
        this.x0.setArguments(this.v1);
        showDialogFragment(this.x0);
    }

    public final void k0() {
        WatermarkConfigEntity watermarkConfig = SysConfigInfoManager.getInstance().getWatermarkConfig();
        if (watermarkConfig != null) {
            StringBuilder sb = new StringBuilder();
            if (watermarkConfig.isEnableLiveRoom()) {
                sb.append(getString(R$string.fq_live_room_num, this.o2));
            }
            if (watermarkConfig.isEnableDate()) {
                if (watermarkConfig.isEnableLiveRoom()) {
                    sb.append(" | ");
                }
                sb.append(e.t.a.i.i.c("yyyy.MM.dd"));
            }
            this.E.setText(sb.toString());
            this.D.setText(watermarkConfig.platform);
            this.F.setText(watermarkConfig.downloadUrl);
            if (!TextUtils.isEmpty(watermarkConfig.logoUrl)) {
                GlideUtils.loadImage(this.mContext, this.G, watermarkConfig.logoUrl, R$drawable.fq_ic_live_watermark);
            }
        }
    }

    public final void k1() {
        e1();
        i(4);
        i(false);
        if (this.f3161e == null) {
            this.f3161e = (LiveEndInfoView) this.f3160d.inflate();
        }
        b(InputDeviceCompat.SOURCE_KEYBOARD, false);
        this.f3161e.a(this.C2);
        this.f3161e.setLiveEndClickListener(new g2());
    }

    public final boolean l0() {
        LiveItemEntity liveItemEntity = this.n2;
        return liveItemEntity != null && liveItemEntity.isBluetoothDeviceStatus() && p0();
    }

    public final void l1() {
        boolean z2 = !TextUtils.isEmpty(this.n2.shelfId);
        f1 f1Var = new f1();
        if (this.j0 == null) {
            this.j0 = LiveMoreDialog.a(this.X0, u0(), z2, f1Var);
            this.j0.show(getChildFragmentManager());
            return;
        }
        this.v1 = new Bundle();
        this.v1.putBoolean(ConstantUtils.RESULT_FLAG, this.X0);
        this.v1.putBoolean(ConstantUtils.RESULT_ITEM, u0());
        this.v1.putBoolean(ConstantUtils.RESULT_FLAG_VAR, z2);
        this.j0.setArguments(this.v1);
        this.j0.setOnItemClickListener(f1Var);
        showDialogFragment(this.j0);
    }

    public final boolean m0() {
        if (TextUtils.equals(this.I2.getUserId(), this.E2)) {
            showToast(R$string.fq_no_send_gift_myself);
            return false;
        } else if (this.e1) {
            showToast(R$string.fq_gift_loading);
            if (!this.f2) {
                this.f2 = true;
                ((e.t.a.h.e.c1) this.mPresenter).k();
            }
            return false;
        } else if (!this.a1) {
            return true;
        } else {
            showToast(R$string.fq_gift_res_update);
            return false;
        }
    }

    public final void m1() {
        i(0);
        this.f3163g.b();
    }

    public final boolean n0() {
        return SysConfigInfoManager.getInstance().isEnableBackgroundPlay();
    }

    public final void n1() {
        if (this.b0 == null) {
            this.b0 = LotteryDialog.a(this.o2, new g1());
            this.b0.show(getChildFragmentManager());
        } else {
            this.v1 = new Bundle();
            this.v1.putString(ConstantUtils.RESULT_ITEM, this.o2);
            this.b0.setArguments(this.v1);
            showDialogFragment(this.b0);
        }
        f(1);
    }

    public final boolean o0() {
        return this.Q0;
    }

    public final void o1() {
        if (this.m0 == null) {
            this.m0 = PKRankDialog.a(this.o2, new i1());
            this.m0.show(getChildFragmentManager());
            return;
        }
        this.v1 = new Bundle();
        this.v1.putString(ConstantUtils.RESULT_ID, this.o2);
        this.m0.setArguments(this.v1);
        showDialogFragment(this.m0);
    }

    public final boolean p0() {
        return this.g1;
    }

    public final void p1() {
        if (this.p0 == null) {
            this.p0 = LiveEndEvaluationDialog.a(this.o2, this.p2, this.q2, this.k2, this.r2);
            this.p0.show(getChildFragmentManager());
            return;
        }
        this.v1 = new Bundle();
        this.v1.putString("liveId", this.o2);
        this.v1.putString("liveCount", this.p2);
        this.v1.putString("chargeType", this.q2);
        this.v1.putLong("watchDuration", this.k2);
        this.v1.putString("ticketPrice", this.r2);
        this.p0.setArguments(this.v1);
        showDialogFragment(this.p0);
    }

    public final boolean q0() {
        ComponentsEntity componentsEntity = this.L2;
        return (componentsEntity == null || !componentsEntity.isCacheLotteryComponents()) ? this.t.a() && this.t.b() : this.w.a() && this.w.b();
    }

    public final void q1() {
        this.f3162f.setChargeTypeTips(s0(), this.r2);
        if (SysConfigInfoManager.getInstance().isEnableRatingGuide() && s0() && this.x2) {
            this.f3162f.a(this.mActivity);
        }
    }

    public final boolean r0() {
        LiveEntity liveEntity = this.G2;
        return liveEntity != null && liveEntity.isPayLiveNeedBuyTicket();
    }

    public final void r1() {
        if (isConsumptionPermissionUserToLogin()) {
            boolean equals = TextUtils.equals(this.E2, this.I2.userId);
            boolean z2 = this.H0 || this.G0;
            PrivateMsgDialog privateMsgDialog = this.i0;
            if (privateMsgDialog == null) {
                if (equals) {
                    this.i0 = PrivateMsgDialog.a(true, z2);
                } else {
                    this.i0 = PrivateMsgDialog.newInstance(z2);
                }
                this.i0.a(this);
                this.i0.show(getChildFragmentManager());
            } else if (!privateMsgDialog.isAdded()) {
                Bundle bundle = new Bundle();
                if (equals) {
                    bundle.putBoolean(PrivateMsgDialog.S, true);
                }
                bundle.putInt(PrivateMsgDialog.P, 1);
                bundle.putBoolean(PrivateMsgDialog.T, z2);
                this.i0.setArguments(bundle);
                this.i0.show(getChildFragmentManager());
            }
            MsgStatusEntity msgStatusEntity = new MsgStatusEntity();
            msgStatusEntity.appId = UserInfoManager.getInstance().getAppId();
            msgStatusEntity.userId = UserInfoManager.getInstance().getUserId();
            msgStatusEntity.readStatus = "1";
            e.t.a.i.h.a(msgStatusEntity);
            K1();
        }
    }

    public final void s(SocketMessageEvent.ResultData resultData) {
        String str = resultData.changeType;
        if (((str.hashCode() == 1559674578 && str.equals("speakLevel")) ? (char) 0 : (char) 65535) == 0) {
            this.O0 = resultData.changeValue;
            final ChatEntity chatEntity = new ChatEntity();
            chatEntity.setMsgText(getString(R$string.fq_speak_level_tip_for_socket, this.O0));
            chatEntity.setExpGrade(this.O0);
            chatEntity.setMsgType(11);
            a(new Runnable() { // from class: e.t.a.h.a.b.p2
                @Override // java.lang.Runnable
                public final void run() {
                    SLLiveFragment.this.d(chatEntity);
                }
            });
        }
    }

    public final boolean s0() {
        LiveEntity liveEntity = this.G2;
        return liveEntity != null && liveEntity.isPayLiveTicket();
    }

    public final void s1() {
        k1 k1Var = new k1();
        if (this.r0 == null) {
            this.r0 = QMInteractUserDialog.a(this.o2, this.E2, k1Var);
            this.r0.show(getChildFragmentManager());
        } else {
            this.v1 = new Bundle();
            this.v1.putString(ConstantUtils.RESULT_ID, this.o2);
            this.v1.putString(ConstantUtils.RESULT_ITEM, this.E2);
            this.r0.setArguments(this.v1);
            this.r0.a((e.t.a.h.d.l) k1Var);
            showDialogFragment(this.r0);
        }
        SysConfigInfoManager.getInstance().setEnableQMInteractRedDot(false);
        K1();
    }

    /* renamed from: t */
    public final void S(SocketMessageEvent.ResultData resultData) {
        if (AppUtils.isEnableTurntable() && !q0()) {
            a(resultData.propUrl, resultData.boomMultiple, resultData.boomRemainTime, resultData.boomTotalTime, resultData.turntableType);
            LotteryDialog lotteryDialog = this.b0;
            if (lotteryDialog != null && lotteryDialog.isResumed()) {
                this.b0.d(resultData.turntableType == 20);
            }
        }
    }

    public final boolean t0() {
        return this.G0 || this.H0;
    }

    public final void t1() {
        this.L2 = CacheUtils.getLocalCacheRecommendComponents(this.V2);
        ComponentsEntity componentsEntity = this.L2;
        if (componentsEntity == null) {
            this.w.setVisibility(8);
        } else if (componentsEntity.isCacheLotteryComponents()) {
            if (AppUtils.isEnableTurntable()) {
                this.w.setVisibility(0);
                this.w.a(R$drawable.fq_ic_lottery);
                return;
            }
            this.w.setVisibility(8);
        } else if (!TextUtils.isEmpty(this.L2.imgUrl)) {
            this.w.setVisibility(0);
            this.w.a(this.L2.imgUrl);
        } else {
            this.w.setVisibility(8);
        }
    }

    public final void u(SocketMessageEvent.ResultData resultData) {
        GiftItemEntity giftItemEntity = new GiftItemEntity();
        giftItemEntity.bigAnimType = ConstantUtils.BIG_ANIM_PROP_TYPE;
        giftItemEntity.duration = NumberUtils.string2int(resultData.duration);
        giftItemEntity.activeTime = NumberUtils.string2int(resultData.activeTime);
        GiftIndexEntity giftIndexEntity = this.x1.get(resultData.propId);
        if (giftIndexEntity == null) {
            giftIndexEntity = new GiftIndexEntity();
            giftIndexEntity.sendIndex++;
            this.S0 = false;
            this.x1.put(resultData.propId, giftIndexEntity);
        } else if (giftIndexEntity.countDownStartTime == 0) {
            giftIndexEntity.sendIndex++;
            this.S0 = false;
        } else if (System.currentTimeMillis() - giftIndexEntity.countDownStartTime > NumberUtils.formatMillisecond(giftItemEntity.activeTime)) {
            giftIndexEntity.sendIndex = 1;
            giftIndexEntity.countDownStartTime = 0L;
            this.S0 = false;
        } else {
            giftIndexEntity.sendIndex++;
            this.S0 = true;
            giftIndexEntity.countDownStartTime = 0L;
        }
        giftItemEntity.sendUserName = resultData.userName;
        giftItemEntity.userId = resultData.userId;
        giftItemEntity.avatar = resultData.avatar;
        giftItemEntity.role = resultData.role;
        giftItemEntity.userRole = resultData.userRole;
        giftItemEntity.sex = resultData.sex;
        giftItemEntity.weekStar = resultData.isWeekStar;
        giftItemEntity.expGrade = AppUtils.formatExpGrade(resultData.expGrade);
        giftItemEntity.guardType = NumberUtils.string2int(resultData.guardType);
        giftItemEntity.nobilityType = resultData.nobilityType;
        giftItemEntity.appId = resultData.appId;
        giftItemEntity.openId = resultData.openId;
        giftItemEntity.animalUrl = resultData.animalUrl;
        giftItemEntity.markId = resultData.propId;
        giftItemEntity.name = resultData.propName;
        giftItemEntity.sendIndex = giftIndexEntity.sendIndex;
        giftItemEntity.effect_type = NumberUtils.string2int(resultData.animalType);
        giftItemEntity.animalType = giftItemEntity.effect_type;
        giftItemEntity.imgurl = resultData.coverUrl;
        giftItemEntity.giftNum = "1";
        giftItemEntity.marks = resultData.markUrls;
        if (giftItemEntity.isBigProp()) {
            a(new Runnable() { // from class: e.t.a.h.a.b.k0
                @Override // java.lang.Runnable
                public final void run() {
                    SLLiveFragment.this.B0();
                }
            });
            e.t.a.j.b.f fVar = this.Y1;
            if (fVar != null) {
                fVar.a(giftItemEntity);
            }
        }
        d(giftItemEntity);
        f(giftItemEntity);
        e.t.a.i.o.b(this.D2, giftItemEntity, resultData.giftNum, this.o2, this.I2.expGrade);
    }

    public boolean u0() {
        return this.S2 == 1;
    }

    public final void u1() {
        i(0);
        this.f3163g.a(2);
        T();
    }

    public final void v(SocketMessageEvent.ResultData resultData) {
        String str = resultData.type;
        if (!TextUtils.isEmpty(str)) {
            final String str2 = resultData.typeMsg;
            char c3 = 65535;
            int hashCode = str.hashCode();
            if (hashCode != 50) {
                if (hashCode == 1568 && str.equals("11")) {
                    c3 = 1;
                }
            } else if (str.equals("2")) {
                c3 = 0;
            }
            if (c3 == 0) {
                a(new Runnable() { // from class: e.t.a.h.a.b.j
                    @Override // java.lang.Runnable
                    public final void run() {
                        SLLiveFragment.this.e(str2);
                    }
                });
            } else if (c3 == 1) {
                this.q1 = true;
            }
        }
    }

    public boolean v0() {
        return this.S2 == 2;
    }

    public final void v1() {
        i(0);
        this.f3163g.a(1);
    }

    public final void w(SocketMessageEvent.ResultData resultData) {
        synchronized (SLLiveFragment.class) {
            if (this.K1 == null) {
                this.K1 = new ConcurrentLinkedQueue<>();
            }
            if (this.K1.size() == 9999) {
                this.K1.poll();
            }
            this.K1.offer(resultData);
            g(10006);
        }
    }

    public final void w1() {
        AppUtils.startDialogService(this.mContext, KickDialogService.class);
    }

    public final void x(SocketMessageEvent.ResultData resultData) {
        if (resultData.isPriceProps()) {
            d0(resultData);
        }
        if (TextUtils.equals(this.I2.getUserId(), resultData.userId)) {
            u(resultData);
        } else {
            y(resultData);
        }
    }

    public /* synthetic */ void x0() {
        a4 a4Var;
        if (this.n1) {
            if (AppUtils.isAudience(this.I2.getRole()) && (a4Var = this.a0) != null) {
                a4Var.r();
            }
        } else if (this.m1) {
            a4 a4Var2 = this.a0;
            if (a4Var2 != null) {
                a4Var2.q();
            }
        } else if (this.o1) {
            a4 a4Var3 = this.a0;
            if (a4Var3 != null) {
                a4Var3.b(e.t.a.i.i.b(this.W0));
            }
        } else {
            a4 a4Var4 = this.a0;
            if (a4Var4 != null) {
                a4Var4.b();
            }
        }
    }

    public final void x1() {
        r();
        this.b2 = f.a.m.e(10L, TimeUnit.SECONDS).b(f.a.f0.b.b()).a(f.a.x.c.a.a()).a(bindUntilEvent(FragmentEvent.DESTROY)).b(new f.a.a0.e() { // from class: e.t.a.h.a.b.u0
            @Override // f.a.a0.e
            public final void accept(Object obj) {
                SLLiveFragment.this.a((Long) obj);
            }
        });
    }

    @Override // e.t.a.h.f.g.u0
    public void y() {
        this.u.setTaskBoxVisibility(8);
    }

    public /* synthetic */ void y0() {
        this.Z.E();
    }

    public final void y1() {
        AppUtils.startDialogService(this.mContext, TokenDialogService.class);
    }

    @Override // e.t.a.h.f.g.u0
    public void z() {
        T0();
    }

    public /* synthetic */ void z0() {
        this.Z.E();
    }

    public final void z1() {
        A1();
        this.f3162f.setLiveAdBannerViewVisibility(true);
        this.M2.set(288);
        e.t.a.i.t.a(this.f3158b.getChildAt(0));
        this.f3158b.setBackgroundResource(0);
        PKInfoView pKInfoView = this.A;
        if (pKInfoView != null) {
            pKInfoView.f();
        }
        this.f1 = false;
    }

    /* loaded from: classes2.dex */
    public class a extends e.t.a.h.d.q.e {
        public a() {
        }

        @Override // e.t.a.h.d.h
        public void a(View view) {
            if (!SLLiveFragment.this.Z0) {
                ((e.t.a.h.e.c1) SLLiveFragment.this.mPresenter).b(SLLiveFragment.this.E2);
                SLLiveFragment.this.Z0 = true;
            }
        }

        @Override // e.t.a.h.d.q.e, e.t.a.h.d.h
        public void b(View view) {
            super.b(view);
            SLLiveFragment.this.p1();
        }

        @Override // e.t.a.h.d.h
        public void c(View view) {
            if (SLLiveFragment.this.X1 != null) {
                if (TextUtils.equals(SLLiveFragment.this.X1.type, "startLiveNotify")) {
                    ((e.t.a.h.e.c1) SLLiveFragment.this.mPresenter).l(SLLiveFragment.this.X1.forwardLiveId);
                }
                SLLiveFragment sLLiveFragment = SLLiveFragment.this;
                sLLiveFragment.i(sLLiveFragment.X1.forwardLiveId);
            }
        }

        @Override // e.t.a.h.d.h
        public void d(View view) {
            if (SLLiveFragment.this.W1 != null) {
                String str = SLLiveFragment.this.W1.sysNoticeType;
                char c2 = 65535;
                switch (str.hashCode()) {
                    case -1603387347:
                        if (str.equals("openNobilityBroadcast")) {
                            c2 = 2;
                            break;
                        }
                        break;
                    case -941691210:
                        if (str.equals("universalBroadcast")) {
                            c2 = 1;
                            break;
                        }
                        break;
                    case -370196576:
                        if (str.equals("generalFlutterScreen")) {
                            c2 = 3;
                            break;
                        }
                        break;
                    case 395254178:
                        if (str.equals("nobilityTrumpetBroadcast")) {
                            c2 = 0;
                            break;
                        }
                        break;
                }
                if (c2 == 0) {
                    SLLiveFragment.this.J1();
                } else if (c2 == 1) {
                    SLLiveFragment.this.F1();
                } else if (c2 == 2) {
                    SLLiveFragment.this.N0();
                } else if (c2 == 3) {
                    SLLiveFragment.this.Y();
                }
            }
        }

        @Override // e.t.a.h.d.h
        public void e(View view) {
            SLLiveFragment sLLiveFragment = SLLiveFragment.this;
            sLLiveFragment.i(sLLiveFragment.A2);
        }

        @Override // e.t.a.h.d.h
        public void f(View view) {
            SLLiveFragment sLLiveFragment = SLLiveFragment.this;
            sLLiveFragment.i(sLLiveFragment.z2);
        }

        @Override // e.t.a.h.d.h
        public void g(View view) {
            ComponentsEntity localCacheComponentsByGameId;
            if (!TextUtils.isEmpty(SLLiveFragment.this.X2) && (localCacheComponentsByGameId = CacheUtils.getLocalCacheComponentsByGameId(SLLiveFragment.this.X2)) != null) {
                SLLiveFragment.this.a(true, localCacheComponentsByGameId);
            }
        }

        @Override // e.t.a.h.d.q.e, e.t.a.h.d.h
        public void h(View view) {
            super.h(view);
            SLLiveFragment.this.j1();
        }

        @Override // e.t.a.h.d.h
        public void i(View view) {
            SLLiveFragment sLLiveFragment = SLLiveFragment.this;
            sLLiveFragment.a(view, sLLiveFragment.E2);
        }

        @Override // e.t.a.h.d.h
        public void a(UserEntity userEntity) {
            SLLiveFragment.this.a(userEntity);
        }

        @Override // e.t.a.h.d.h
        public void a(BannerEntity bannerEntity) {
            SLLiveFragment.this.b(bannerEntity);
        }

        @Override // e.t.a.h.d.h
        public void a() {
            SLLiveFragment.this.H1();
        }

        @Override // e.t.a.h.d.q.e, e.t.a.h.d.h
        public void a(GuardItemEntity guardItemEntity) {
            super.a(guardItemEntity);
            SLLiveFragment.this.d(guardItemEntity);
        }
    }

    /* loaded from: classes2.dex */
    public class i implements TaskBoxView.b {
        public i() {
        }

        @Override // com.slzhibo.library.ui.view.custom.TaskBoxView.b
        public void a() {
            if (SLLiveFragment.this.isConsumptionPermissionUserToLogin() && SLLiveFragment.this.Y != null && !SLLiveFragment.this.Y.isAdded()) {
                SLLiveFragment.this.Y.show(SLLiveFragment.this.getChildFragmentManager());
            }
        }

        @Override // com.slzhibo.library.ui.view.custom.TaskBoxView.b
        public void b(TaskBoxEntity taskBoxEntity) {
            SLLiveFragment.this.Y.d(taskBoxEntity);
        }

        @Override // com.slzhibo.library.ui.view.custom.TaskBoxView.b
        public void a(TaskBoxEntity taskBoxEntity) {
            if (SLLiveFragment.this.H0) {
                SLLiveFragment.this.u.q();
                SLLiveFragment.this.D0 = true;
                return;
            }
            SLLiveFragment.this.D0 = false;
            if (SLLiveFragment.this.p0()) {
                ((e.t.a.h.e.c1) SLLiveFragment.this.mPresenter).a(taskBoxEntity);
            }
        }
    }

    public final void P() {
        final SocketMessageEvent.ResultData poll;
        if (this.O1.get() && (poll = this.H1.poll()) != null) {
            this.O1.set(false);
            this.W1 = poll;
            a(new Runnable() { // from class: e.t.a.h.a.b.o0
                @Override // java.lang.Runnable
                public final void run() {
                    SLLiveFragment.this.O(poll);
                }
            });
        }
    }

    public /* synthetic */ void a0(SocketMessageEvent.ResultData resultData) {
        this.f3162f.setAnchorContribution(AppUtils.formatContributionValue(resultData));
    }

    public final void d0(final SocketMessageEvent.ResultData resultData) {
        if (resultData != null) {
            a(new Runnable() { // from class: e.t.a.h.a.b.m0
                @Override // java.lang.Runnable
                public final void run() {
                    SLLiveFragment.this.a0(resultData);
                }
            });
        }
    }

    public final void h(SocketMessageEvent.ResultData resultData) {
        this.F0 = false;
        this.G0 = false;
        this.H0 = false;
        if (!resultData.isEnterHideBoolean()) {
            synchronized (SLLiveFragment.class) {
                if (this.B1 == null) {
                    this.B1 = new ConcurrentLinkedQueue<>();
                }
                if (this.B1.size() == 9999) {
                    this.B1.poll();
                }
                this.B1.offer(resultData);
                g(10002);
            }
            if (resultData.isEnterGuardType() || AppUtils.hasCar(resultData.carId)) {
                synchronized (SLLiveFragment.class) {
                    if (this.C1 == null) {
                        this.C1 = new ConcurrentLinkedQueue<>();
                    }
                    if (this.C1.size() == 9999) {
                        this.C1.poll();
                    }
                    this.C1.offer(resultData);
                    g(10003);
                }
            }
            if (!resultData.isHighNobility()) {
                return;
            }
            if (TextUtils.equals(this.I2.getUserId(), resultData.userId) || resultData.isPlayNobilityEnterAnim()) {
                this.r.b(resultData);
            }
        } else if (TextUtils.equals(resultData.userId, this.I2.getUserId())) {
            showToast(R$string.fq_hide_enter_live);
            this.J2 = resultData.nobilityType;
            UserInfoManager.getInstance().setNobilityType(this.J2);
        }
    }

    public final void i(String str) {
        if (!TextUtils.isEmpty(str)) {
            if (TextUtils.equals(str, this.o2)) {
                showToast(R$string.fq_already_in_room);
                return;
            }
            LiveEntity liveEntity = new LiveEntity();
            liveEntity.liveId = str;
            a(liveEntity, "2");
        }
    }

    public final void j(String str) {
        this.f3164h.setLiveTitle(str);
    }

    public final void k(String str) {
        AppUtils.startDialogService(this.mContext, KickDialogService.class, str);
    }

    public final void l(final SocketMessageEvent.ResultData resultData) {
        a(new Runnable() { // from class: e.t.a.h.a.b.n0
            @Override // java.lang.Runnable
            public final void run() {
                SLLiveFragment.this.K(resultData);
            }
        });
    }

    public final void m(SocketMessageEvent.ResultData resultData) {
        if (!resultData.isScoreGift()) {
            d0(resultData);
        }
        UserEntity userEntity = this.I2;
        if (userEntity == null || !TextUtils.equals(userEntity.getUserId(), resultData.userId)) {
            c0(resultData);
            return;
        }
        b0(resultData);
        a((Runnable) new a1(resultData));
    }

    @Override // e.t.a.h.f.g.u0
    public void n() {
        this.Z0 = false;
    }

    public final void o(SocketMessageEvent.ResultData resultData) {
        synchronized (SLLiveFragment.class) {
            if (this.L1 == null) {
                this.L1 = new ConcurrentLinkedQueue<>();
            }
            if (this.L1.size() == 9999) {
                this.L1.poll();
            }
            this.L1.offer(resultData);
            g(ConstantUtils.INTIMATE_TASK_NOTICE);
        }
    }

    public final void p(SocketMessageEvent.ResultData resultData) {
        if (TextUtils.equals(this.E2, resultData.userId)) {
            resultData.userName = getString(R$string.fq_anchor);
        }
        a(resultData, resultData.userName, 9);
        if (TextUtils.equals(this.I2.getUserId(), resultData.targetId)) {
            k(resultData.tipsText);
            this.a2.post(new z0());
        }
    }

    /* renamed from: q */
    public final void Q(SocketMessageEvent.ResultData resultData) {
        if (AppUtils.isAnchor(resultData.role)) {
            this.t1 = false;
            LiveEndEntity liveEndEntity = resultData.lastLiveData;
            if (liveEndEntity == null) {
                liveEndEntity = new LiveEndEntity();
            }
            this.C2 = liveEndEntity;
            LiveEndEntity liveEndEntity2 = this.C2;
            String str = liveEndEntity2.appId;
            String str2 = liveEndEntity2.openId;
            AnchorEntity anchorEntity = this.D2;
            liveEndEntity2.userId = anchorEntity.userId;
            liveEndEntity2.nickname = anchorEntity.nickname;
            liveEndEntity2.avatar = anchorEntity.avatar;
            liveEndEntity2.expGrade = anchorEntity.expGrade;
            liveEndEntity2.liveId = anchorEntity.liveId;
            liveEndEntity2.sex = anchorEntity.sex;
            liveEndEntity2.appId = str;
            liveEndEntity2.openId = str2;
            w();
            ConcurrentLinkedQueue<SocketMessageEvent.ResultData> concurrentLinkedQueue = this.L1;
            if (concurrentLinkedQueue != null) {
                concurrentLinkedQueue.clear();
            }
            if (this.f1) {
                z1();
            }
            if (s0() && p0()) {
                X0();
                if (e.t.a.i.h.e(this.o2, this.p2)) {
                    p1();
                } else {
                    dismissDialogFragment(this.p0);
                }
                e.t.a.i.h.a(this.o2, this.p2);
            }
            b0();
            O1();
            this.k2 = 0L;
        }
    }

    public final void r() {
        f.a.y.b bVar = this.b2;
        if (bVar != null && !bVar.isDisposed()) {
            this.b2.dispose();
            this.b2 = null;
        }
    }

    public final void y(SocketMessageEvent.ResultData resultData) {
        long currentTimeMillis = System.currentTimeMillis();
        GiftItemEntity giftItemEntity = new GiftItemEntity();
        giftItemEntity.bigAnimType = ConstantUtils.BIG_ANIM_PROP_TYPE;
        giftItemEntity.animalUrl = resultData.animalUrl;
        giftItemEntity.duration = NumberUtils.string2int(resultData.duration);
        giftItemEntity.activeTime = NumberUtils.string2int(resultData.activeTime);
        if (!this.z1.containsKey(resultData.userId)) {
            HashMap hashMap = new HashMap(8);
            GiftIndexEntity giftIndexEntity = new GiftIndexEntity();
            giftIndexEntity.createTime = currentTimeMillis;
            giftIndexEntity.sendIndex = 1;
            hashMap.put(resultData.propId, giftIndexEntity);
            this.z1.put(resultData.userId, hashMap);
            giftItemEntity.sendIndex = giftIndexEntity.sendIndex;
        } else {
            Map<String, GiftIndexEntity> map = this.z1.get(resultData.userId);
            GiftIndexEntity giftIndexEntity2 = map.get(resultData.propId);
            if (giftIndexEntity2 == null) {
                giftIndexEntity2 = new GiftIndexEntity();
                giftIndexEntity2.createTime = currentTimeMillis;
                giftIndexEntity2.sendIndex = 1;
                map.put(resultData.propId, giftIndexEntity2);
            } else {
                if (currentTimeMillis - giftIndexEntity2.createTime < NumberUtils.formatMillisecond(giftItemEntity.activeTime + giftItemEntity.duration)) {
                    giftIndexEntity2.sendIndex++;
                } else {
                    giftIndexEntity2.sendIndex = 1;
                }
                giftIndexEntity2.createTime = currentTimeMillis;
            }
            giftItemEntity.sendIndex = giftIndexEntity2.sendIndex;
        }
        giftItemEntity.sendUserName = resultData.userName;
        giftItemEntity.userId = resultData.userId;
        giftItemEntity.role = resultData.role;
        giftItemEntity.userRole = resultData.userRole;
        giftItemEntity.sex = resultData.sex;
        giftItemEntity.guardType = NumberUtils.string2int(resultData.guardType);
        giftItemEntity.nobilityType = resultData.nobilityType;
        giftItemEntity.expGrade = AppUtils.formatExpGrade(resultData.expGrade);
        giftItemEntity.avatar = resultData.avatar;
        giftItemEntity.effect_type = NumberUtils.string2int(resultData.animalType);
        giftItemEntity.animalType = giftItemEntity.effect_type;
        giftItemEntity.imgurl = resultData.coverUrl;
        String str = resultData.propName;
        giftItemEntity.name = str;
        String str2 = resultData.propId;
        giftItemEntity.markId = str2;
        resultData.giftName = str;
        resultData.markId = str2;
        giftItemEntity.giftNum = "1";
        giftItemEntity.marks = resultData.markUrls;
        e(giftItemEntity);
        if (giftItemEntity.isBigProp()) {
            e.t.a.j.b.f fVar = this.Y1;
            if (fVar != null) {
                fVar.b(giftItemEntity);
            }
            a(resultData, AppUtils.appendGiftStringWithIndex(giftItemEntity), 1);
        } else {
            int i3 = giftItemEntity.sendIndex;
            if (i3 == 1) {
                a(resultData, AppUtils.appendGiftStringNoIndex(giftItemEntity), 1);
            } else if (i3 != 0 && i3 % 10 == 0) {
                a(resultData, AppUtils.appendGiftStringWithIndex(giftItemEntity), 1);
            }
        }
        P1();
    }

    public final void z(SocketMessageEvent.ResultData resultData) {
        if (TextUtils.equals(this.I2.getUserId(), resultData.targetId)) {
            this.m1 = true;
            if (!this.n1 && this.a0 != null) {
                a(new Runnable() { // from class: e.t.a.h.a.b.r0
                    @Override // java.lang.Runnable
                    public final void run() {
                        SLLiveFragment.this.D0();
                    }
                });
            }
        }
        a(resultData, resultData.userName, 4);
    }

    /* loaded from: classes2.dex */
    public class l2 extends e.t.a.h.d.q.k {

        /* renamed from: a  reason: collision with root package name */
        public String f3244a;

        /* renamed from: b  reason: collision with root package name */
        public String f3245b;

        /* renamed from: c  reason: collision with root package name */
        public int f3246c;

        /* renamed from: d  reason: collision with root package name */
        public boolean f3247d;

        /* renamed from: e  reason: collision with root package name */
        public boolean f3248e;

        /* renamed from: f  reason: collision with root package name */
        public boolean f3249f;

        /* renamed from: g  reason: collision with root package name */
        public boolean f3250g;

        /* renamed from: h  reason: collision with root package name */
        public boolean f3251h;

        public l2(String str, boolean z) {
            this.f3251h = false;
            this.f3244a = str;
            this.f3251h = z;
        }

        @Override // e.t.a.h.d.q.k, e.t.a.h.d.m
        public void a() {
            super.a();
            if (this.f3251h) {
                SLLiveFragment sLLiveFragment = SLLiveFragment.this;
                sLLiveFragment.dismissDialogFragment(sLLiveFragment.W);
                SLLiveFragment sLLiveFragment2 = SLLiveFragment.this;
                sLLiveFragment2.dismissDialogFragment(sLLiveFragment2.X);
                SLLiveFragment sLLiveFragment3 = SLLiveFragment.this;
                sLLiveFragment3.d(sLLiveFragment3.H2);
            }
        }

        @Override // e.t.a.h.d.q.k, e.t.a.h.d.m
        public void b(View view) {
            super.b(view);
            if (this.f3251h) {
                SLLiveFragment sLLiveFragment = SLLiveFragment.this;
                sLLiveFragment.dismissDialogFragment(sLLiveFragment.W);
                SLLiveFragment sLLiveFragment2 = SLLiveFragment.this;
                sLLiveFragment2.dismissDialogFragment(sLLiveFragment2.X);
                SLLiveFragment.this.g2.h();
                return;
            }
            SLLiveFragment.this.a(this.f3246c, this.f3247d, this.f3248e, this.f3249f, this.f3250g, this.f3245b, this.f3244a);
        }

        @Override // e.t.a.h.d.q.k, e.t.a.h.d.m
        public void c(View view) {
            super.c(view);
            if (this.f3251h) {
                SLLiveFragment.this.a(view, this.f3244a);
            }
        }

        public l2(String str, String str2, int i2, boolean z, boolean z2, boolean z3, boolean z4) {
            this.f3251h = false;
            this.f3244a = str;
            this.f3245b = str2;
            this.f3246c = i2;
            this.f3247d = z;
            this.f3248e = z2;
            this.f3249f = z3;
            this.f3250g = z4;
        }

        @Override // e.t.a.h.d.q.k, e.t.a.h.d.m
        public void a(View view) {
            super.a(view);
            SLLiveFragment.this.H1();
        }

        @Override // e.t.a.h.d.q.k, e.t.a.h.d.m
        public void b(AnchorEntity anchorEntity) {
            super.b(anchorEntity);
            SLLiveFragment.this.b(anchorEntity);
        }

        @Override // e.t.a.h.d.q.k, e.t.a.h.d.m
        public void a(UserEntity userEntity, String str) {
            super.a(userEntity, str);
            SLLiveFragment.this.a(userEntity, str);
        }
    }

    public final void T() {
        X();
        LivePusherInfoView livePusherInfoView = this.f3162f;
        if (livePusherInfoView != null) {
            livePusherInfoView.b();
        }
        u3 u3Var = this.l0;
        if (u3Var != null && u3Var.isShowing()) {
            this.l0.dismiss();
        }
        z3 z3Var = this.n0;
        if (z3Var != null && z3Var.isShowing()) {
            this.n0.dismiss();
        }
        W();
        a(this.Z, this.Y, this.b0, this.c0, this.d0, this.e0, this.f0, this.g0, this.h0, this.i0, this.j0, this.k0, this.m0, this.o0, this.q0, this.r0, this.t0, this.s0, this.u0, this.v0, this.w0, this.x0, this.y0, this.z0, this.A0, this.B0, this.C0);
        LivePusherInfoView livePusherInfoView2 = this.f3162f;
        if (livePusherInfoView2 != null) {
            livePusherInfoView2.a();
        }
        LYCommandView lYCommandView = this.P;
        if (lYCommandView != null) {
            lYCommandView.b();
        }
        LYControlWindowView lYControlWindowView = this.N;
        if (lYControlWindowView != null) {
            lYControlWindowView.setVisibility(4);
        }
    }

    public final void W() {
        a4 a4Var = this.a0;
        if (a4Var != null && a4Var.isShowing()) {
            this.a0.dismiss();
        }
    }

    public final void j(SocketMessageEvent.ResultData resultData) {
        synchronized (SLLiveFragment.class) {
            if (this.J1 == null) {
                this.J1 = new ConcurrentLinkedQueue<>();
            }
            if (this.J1.size() == 9999) {
                this.J1.poll();
            }
            this.J1.offer(resultData);
        }
        g(ConstantUtils.GAME_NOTICE);
    }

    public final void k(SocketMessageEvent.ResultData resultData) {
        ChatEntity chatEntity = new ChatEntity();
        chatEntity.setMsgSendName(resultData.userName);
        chatEntity.setMsgText(getString(R$string.fq_giftbox_tips));
        chatEntity.setMsgType(13);
        chatEntity.setTargetName(resultData.presenterName);
        chatEntity.setPropId(resultData.propId);
        chatEntity.setPropName(resultData.propName);
        chatEntity.setPropNum(resultData.propNum);
        a(chatEntity);
    }

    public final void l(boolean z2) {
        boolean v02 = v0();
        if (isConsumptionPermissionUserToLogin()) {
            if (o0()) {
                showToast(v02 ? R$string.fq_yy_live_end_start_link_tips_2 : R$string.fq_yy_live_end_start_link_tips);
            } else if (this.f1) {
                showToast(R$string.fq_yy_pk_enable_tips);
            } else if (!this.q1 || this.R2) {
                o1 o1Var = new o1();
                int currentLinkMode = this.H.getCurrentLinkMode();
                if (this.u0 == null) {
                    this.u0 = YYLinkSendApplyDialog.a(this.D2, currentLinkMode, v02, this.R2, z2, o1Var);
                    this.u0.show(getChildFragmentManager());
                    return;
                }
                this.v1 = new Bundle();
                this.v1.putInt(ConstantUtils.RESULT_COUNT, currentLinkMode);
                this.v1.putBoolean(ConstantUtils.RESULT_FLAG, v02);
                this.v1.putBoolean(ConstantUtils.RESULT_ENTER_SOURCE, this.R2);
                this.v1.putBoolean(ConstantUtils.RESULT_FLAG_VAR, z2);
                this.v1.putParcelable(ConstantUtils.RESULT_ITEM, this.D2);
                this.u0.setArguments(this.v1);
                this.u0.a(o1Var);
                showDialogFragment(this.u0);
            } else {
                showToast(R$string.fq_yy_pk_ban_group_code_tips);
            }
        }
    }

    public final void n(SocketMessageEvent.ResultData resultData) {
        synchronized (SLLiveFragment.class) {
            if (this.F1 == null) {
                this.F1 = new ConcurrentLinkedQueue<>();
            }
            if (this.F1.size() == 9999) {
                this.F1.poll();
            }
            this.F1.offer(resultData);
        }
        g(10004);
    }

    /* loaded from: classes2.dex */
    public class a0 implements Runnable {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ SocketMessageEvent.ResultData f3167b;

        /* loaded from: classes2.dex */
        public class a implements ResultCallBack<Object> {
            public a() {
            }

            @Override // com.slzhibo.library.http.ResultCallBack
            public void onError(int i2, String str) {
            }

            @Override // com.slzhibo.library.http.ResultCallBack
            public void onSuccess(Object obj) {
                SLLiveFragment.this.h2.u();
            }
        }

        public a0(SocketMessageEvent.ResultData resultData) {
            this.f3167b = resultData;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (SLLiveFragment.this.h2 != null) {
                ((e.t.a.h.e.c1) SLLiveFragment.this.mPresenter).a(4L, new a());
            }
            if (!this.f3167b.isNeedBuyTicket()) {
                SLLiveFragment.this.q1();
                return;
            }
            SLLiveFragment sLLiveFragment = SLLiveFragment.this;
            sLLiveFragment.q0 = PayLiveTipsDialog.a(this.f3167b.freeWatchTime, AppUtils.formatMoneyUnitStr(sLLiveFragment.mContext, SLLiveFragment.this.r2, false), new b());
            SLLiveFragment.this.q0.show(SLLiveFragment.this.getChildFragmentManager());
            SLLiveFragment.this.w2 = true;
        }

        /* loaded from: classes2.dex */
        public class b extends e.t.a.h.d.q.h {

            /* loaded from: classes2.dex */
            public class a implements ResultCallBack<MyAccountEntity> {

                /* renamed from: a  reason: collision with root package name */
                public final /* synthetic */ View f3171a;

                public a(View view) {
                    this.f3171a = view;
                }

                /* renamed from: a */
                public void onSuccess(MyAccountEntity myAccountEntity) {
                    this.f3171a.setEnabled(true);
                    e.t.a.i.h.a(SLLiveFragment.this.o2, SLLiveFragment.this.p2, String.valueOf(System.currentTimeMillis()));
                    SLLiveFragment.this.showToast(R$string.fq_pay_live_ticket_verification_toast);
                    SLLiveFragment.this.l(myAccountEntity.getAccountBalance());
                    SLLiveFragment.this.c1 = false;
                    SLLiveFragment.this.q1();
                    SLLiveFragment.this.X0();
                }

                @Override // com.slzhibo.library.http.ResultCallBack
                public void onError(int i2, String str) {
                    this.f3171a.setEnabled(true);
                    if (i2 == 300006) {
                        AppUtils.onRechargeListener(SLLiveFragment.this.mContext);
                    }
                }
            }

            public b() {
            }

            @Override // e.t.a.h.d.q.h, e.t.a.h.d.j
            public void a(View view) {
                super.a(view);
                SLLiveFragment.this.w2 = false;
                if (SLLiveFragment.this.isConsumptionPermissionUser()) {
                    view.setEnabled(false);
                    ((e.t.a.h.e.c1) SLLiveFragment.this.mPresenter).a(SLLiveFragment.this.o2, new a(view));
                    return;
                }
                AppUtils.onLoginListener(SLLiveFragment.this.mContext);
            }

            @Override // e.t.a.h.d.q.h, e.t.a.h.d.j
            public void b() {
                super.b();
                SLLiveFragment.this.w2 = false;
                SLLiveFragment.this.R0();
            }

            @Override // e.t.a.h.d.q.h, e.t.a.h.d.j
            public void a() {
                super.a();
                SLLiveFragment.this.w2 = false;
            }
        }
    }

    /* loaded from: classes2.dex */
    public class z1 implements e.t.a.h.d.k {

        /* loaded from: classes2.dex */
        public class a implements f.a.a0.e<Long> {
            public a() {
            }

            /* renamed from: a */
            public void accept(Long l) throws Exception {
                if (SLLiveFragment.this.M2.get() != 281 || SLLiveFragment.this.M2.get() != 288) {
                    ((e.t.a.h.e.c1) SLLiveFragment.this.mPresenter).a(SLLiveFragment.this.o2, SLLiveFragment.this.n2.isPKEnd(), true);
                }
            }
        }

        public z1() {
        }

        @Override // e.t.a.h.d.k
        public void a(View view) {
        }

        @Override // e.t.a.h.d.k
        public void a(String str, View view) {
            if (SLLiveFragment.this.isConsumptionPermissionUserToLogin()) {
                ((e.t.a.h.e.c1) SLLiveFragment.this.mPresenter).a(str, 1);
                SLLiveFragment.this.showToast(R$string.fq_text_attention_success);
                e.t.a.i.h.a(str, true);
                view.setVisibility(4);
            }
        }

        @Override // e.t.a.h.d.k
        public void b() {
            SLLiveFragment.this.o1();
        }

        @Override // e.t.a.h.d.k
        public void a(String str) {
            SLLiveFragment.this.i(str);
        }

        @Override // e.t.a.h.d.k
        public void a() {
            SLLiveFragment.this.d2 = f.a.m.c(30L, TimeUnit.SECONDS, f.a.x.c.a.a()).b(new a());
            ((e.t.a.h.e.c1) SLLiveFragment.this.mPresenter).b(SLLiveFragment.this.d2);
        }
    }

    public final void X() {
        a(this.S, this.T, this.U, this.V, this.X, this.W);
    }

    public /* synthetic */ void Y(SocketMessageEvent.ResultData resultData) {
        if (!o0()) {
            A1();
            a(resultData.anchorALiveId, resultData.anchorAFP, resultData.anchorAPopularity, resultData.anchorAAssists, resultData.anchorBLiveId, resultData.anchorBFP, resultData.anchorBPopularity, resultData.anchorBAssists, false);
        }
    }

    @Override // e.t.a.h.f.g.u0
    public void e(int i3, String str) {
        if (!AppUtils.isTokenInvalidErrorCode(i3)) {
            if (AppUtils.isNoEnterLivePermissionErrorCode(i3)) {
                g(str);
            } else if (AppUtils.isKickOutErrorCode(i3)) {
                w1();
                R0();
            } else {
                R0();
            }
        }
    }

    public /* synthetic */ void f(Object obj) {
        g1();
    }

    public /* synthetic */ void g(Object obj) {
        f1();
    }

    /* loaded from: classes2.dex */
    public class n1 extends e.t.a.h.d.q.i {

        /* loaded from: classes2.dex */
        public class a implements ResultCallBack<QMInteractTaskEntity> {
            public a() {
            }

            /* renamed from: a */
            public void onSuccess(QMInteractTaskEntity qMInteractTaskEntity) {
                SLLiveFragment.this.showToast(R$string.fq_qm_start_task_wait_tips);
            }

            @Override // com.slzhibo.library.http.ResultCallBack
            public void onError(int i2, String str) {
                SLLiveFragment sLLiveFragment = SLLiveFragment.this;
                sLLiveFragment.dismissDialogFragment(sLLiveFragment.s0);
                SLLiveFragment.this.s1();
            }
        }

        /* loaded from: classes2.dex */
        public class b implements ResultCallBack<MyAccountEntity> {

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ GiftDownloadItemEntity f3267a;

            public b(GiftDownloadItemEntity giftDownloadItemEntity) {
                this.f3267a = giftDownloadItemEntity;
            }

            /* renamed from: a */
            public void onSuccess(MyAccountEntity myAccountEntity) {
                SLLiveFragment.this.a(this.f3267a);
            }

            @Override // com.slzhibo.library.http.ResultCallBack
            public void onError(int i2, String str) {
                SLLiveFragment.this.showToast(R$string.fq_userover_loading_fail);
            }
        }

        public n1() {
        }

        @Override // e.t.a.h.d.q.i, e.t.a.h.d.l
        public void a() {
            super.a();
            if (SLLiveFragment.this.o0()) {
                SLLiveFragment.this.showToast(R$string.fq_qm_live_end_start_task_tips);
            } else if (SLLiveFragment.this.u.h()) {
                SLLiveFragment.this.showToast(R$string.fq_qm_start_task_wait_tips);
            } else {
                ((e.t.a.h.e.c1) SLLiveFragment.this.mPresenter).d(SLLiveFragment.this.o2, new a());
            }
        }

        @Override // e.t.a.h.d.q.i, e.t.a.h.d.l
        public void a(GiftDownloadItemEntity giftDownloadItemEntity) {
            super.a(giftDownloadItemEntity);
            if (!SLLiveFragment.this.isConsumptionPermissionUserToLogin() || !SLLiveFragment.this.m0()) {
                return;
            }
            if (SLLiveFragment.this.c1) {
                SLLiveFragment.this.c1 = false;
                ((e.t.a.h.e.c1) SLLiveFragment.this.mPresenter).a(true, (ResultCallBack<MyAccountEntity>) new b(giftDownloadItemEntity));
                return;
            }
            SLLiveFragment.this.a(giftDownloadItemEntity);
        }
    }

    public /* synthetic */ void J(SocketMessageEvent.ResultData resultData) {
        if (TextUtils.equals(resultData.sysNoticeType, "msgBroadcastGame")) {
            this.f3162f.setGameNoticeAnim(resultData, this.i1);
        } else if (TextUtils.equals(resultData.sysNoticeType, "assistKing")) {
            this.f3162f.setPkAssistNoticeAnim(resultData, this.i1);
        }
    }

    public /* synthetic */ void d(Object obj) {
        if (this.R2) {
            showLinkUserDisconnectLinkDialog(new v2(this));
        } else {
            R0();
        }
    }

    public final void f(int i3) {
        if (!AppUtils.isConsumptionPermissionUser()) {
            this.c1 = false;
            this.d1 = false;
            this.L0 = 0.0d;
            this.M0 = 0.0d;
            GiftBackpackDialog giftBackpackDialog = this.Z;
            if (giftBackpackDialog != null) {
                giftBackpackDialog.b(this.L0);
                this.Z.c(this.M0);
            }
            LotteryDialog lotteryDialog = this.b0;
            if (lotteryDialog != null) {
                lotteryDialog.a(this.L0);
            }
        } else if (i3 == 0) {
            if (this.c1) {
                this.c1 = false;
                this.Z.b(R$string.fq_userover_loading);
                ((e.t.a.h.e.c1) this.mPresenter).o();
            } else if (this.b1) {
                this.Z.b(R$string.fq_userover_loading);
                ((e.t.a.h.e.c1) this.mPresenter).o();
            }
        } else if (i3 != 1) {
        } else {
            if (this.d1) {
                this.d1 = false;
                this.b0.c(R$string.fq_userover_loading);
                ((e.t.a.h.e.c1) this.mPresenter).o();
            } else if (this.b1) {
                this.b0.c(R$string.fq_userover_loading);
                ((e.t.a.h.e.c1) this.mPresenter).o();
            }
        }
    }

    public final void g(final SocketMessageEvent.ResultData resultData) {
        char c3;
        d0(resultData);
        String str = resultData.type;
        int hashCode = str.hashCode();
        if (hashCode == -903754697) {
            if (str.equals(ConstantUtils.SOCKET_CONSUME_TYPE_RENEW_NOBILITY)) {
                c3 = 2;
            }
            c3 = 65535;
        } else if (hashCode != -736437516) {
            if (hashCode == 1524196987 && str.equals(ConstantUtils.SOCKET_CONSUME_TYPE_OPEN_GUARD)) {
                c3 = 0;
            }
            c3 = 65535;
        } else {
            if (str.equals("openNobility")) {
                c3 = 1;
            }
            c3 = 65535;
        }
        if (c3 == 0) {
            if (v0()) {
                this.H.b(resultData.userId, resultData.guardType);
            }
            a(new Runnable() { // from class: e.t.a.h.a.b.w0
                @Override // java.lang.Runnable
                public final void run() {
                    SLLiveFragment.this.G(resultData);
                }
            });
            a(resultData, ConstantUtils.BIG_ANIM_OPEN_GUARD_TYPE);
            this.r.a(resultData);
        } else if (c3 == 1) {
            if (TextUtils.equals(this.I2.getUserId(), resultData.userId)) {
                ((e.t.a.h.e.c1) this.mPresenter).n();
                a(new Runnable() { // from class: e.t.a.h.a.b.s2
                    @Override // java.lang.Runnable
                    public final void run() {
                        SLLiveFragment.this.y0();
                    }
                });
                this.J2 = resultData.nobilityType;
                UserInfoManager.getInstance().setNobilityType(this.J2);
            }
            if (v0()) {
                this.H.a(resultData.userId, resultData.nobilityType);
            }
            a(new Runnable() { // from class: e.t.a.h.a.b.d1
                @Override // java.lang.Runnable
                public final void run() {
                    SLLiveFragment.this.H(resultData);
                }
            });
            if (resultData.isBigAnimRegionShowNotify() && AppUtils.isCanShowOpenNobilityAnim(resultData.nobilityType)) {
                a(resultData, ConstantUtils.BIG_ANIM_OPEN_NOBILITY_TYPE);
            }
            if (resultData.isLeftAnimRegionShowNotify()) {
                this.r.c(resultData);
            }
        } else if (c3 == 2) {
            if (TextUtils.equals(this.I2.getUserId(), resultData.userId)) {
                ((e.t.a.h.e.c1) this.mPresenter).n();
                a(new Runnable() { // from class: e.t.a.h.a.b.y
                    @Override // java.lang.Runnable
                    public final void run() {
                        SLLiveFragment.this.z0();
                    }
                });
                this.J2 = resultData.nobilityType;
                UserInfoManager.getInstance().setNobilityType(this.J2);
            }
            a(new Runnable() { // from class: e.t.a.h.a.b.a2
                @Override // java.lang.Runnable
                public final void run() {
                    SLLiveFragment.this.I(resultData);
                }
            });
        }
    }

    /* renamed from: r */
    public final void R(SocketMessageEvent.ResultData resultData) {
        a4 a4Var;
        a4 a4Var2;
        boolean isManager = resultData.isManager();
        if (isManager) {
            a(resultData, resultData.userName, 6);
            if (TextUtils.equals(this.I2.getUserId(), resultData.targetId)) {
                this.I2.setRole("3");
                if (this.m1) {
                    a4 a4Var3 = this.a0;
                    if (a4Var3 != null) {
                        a4Var3.q();
                    }
                } else if (this.o1) {
                    a4 a4Var4 = this.a0;
                    if (a4Var4 != null) {
                        a4Var4.b(e.t.a.i.i.b(this.W0));
                    }
                } else if (this.n1 && (a4Var2 = this.a0) != null) {
                    a4Var2.b();
                }
            }
        } else if (TextUtils.equals(this.I2.getUserId(), resultData.targetId)) {
            this.I2.setRole("2");
            if (this.n1 && (a4Var = this.a0) != null) {
                a4Var.r();
            }
        }
        a4 a4Var5 = this.a0;
        if (a4Var5 != null) {
            a4Var5.c(this.I2.getRole());
        }
        String str = isManager ? "3" : "2";
        this.f3164h.a(resultData.targetId, str);
        if (v0()) {
            this.H.c(resultData.targetId, str);
        }
        this.f3162f.a(resultData.targetId, null, null, -1, str);
    }

    /* loaded from: classes2.dex */
    public class v extends e.t.a.h.d.q.c {

        /* loaded from: classes2.dex */
        public class a implements ResultCallBack<MyAccountEntity> {

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ GiftDownloadItemEntity f3296a;

            /* renamed from: b  reason: collision with root package name */
            public final /* synthetic */ String f3297b;

            public a(GiftDownloadItemEntity giftDownloadItemEntity, String str) {
                this.f3296a = giftDownloadItemEntity;
                this.f3297b = str;
            }

            /* renamed from: a */
            public void onSuccess(MyAccountEntity myAccountEntity) {
                SLLiveFragment.this.a(this.f3296a, this.f3297b);
            }

            @Override // com.slzhibo.library.http.ResultCallBack
            public void onError(int i2, String str) {
                SLLiveFragment.this.showToast(R$string.fq_userover_loading_fail);
            }
        }

        public v() {
        }

        @Override // e.t.a.h.d.q.c, e.t.a.h.d.e
        public void a(GiftDownloadItemEntity giftDownloadItemEntity, String str) {
            super.a(giftDownloadItemEntity, str);
            if (!SLLiveFragment.this.isConsumptionPermissionUserToLogin() || !SLLiveFragment.this.m0()) {
                return;
            }
            if (SLLiveFragment.this.c1) {
                SLLiveFragment.this.c1 = false;
                ((e.t.a.h.e.c1) SLLiveFragment.this.mPresenter).a(true, (ResultCallBack<MyAccountEntity>) new a(giftDownloadItemEntity, str));
                return;
            }
            SLLiveFragment.this.a(giftDownloadItemEntity, str);
        }

        @Override // e.t.a.h.d.q.c, e.t.a.h.d.e
        public void a() {
            super.a();
            SLLiveFragment.this.u.n();
        }
    }

    public /* synthetic */ void F(SocketMessageEvent.ResultData resultData) {
        char c3;
        String str = resultData.sysNoticeType;
        int hashCode = str.hashCode();
        if (hashCode != -1671569065) {
            if (hashCode == -648591709 && str.equals("dayRankUp")) {
                c3 = 0;
            }
            c3 = 65535;
        } else {
            if (str.equals("startLiveNotify")) {
                c3 = 1;
            }
            c3 = 65535;
        }
        if (c3 == 0) {
            this.f3162f.setCharmNoticeAnim(resultData.anchorName, resultData.anchorNewRank, AppUtils.getGiftNoticeInterval());
        } else if (c3 == 1) {
            this.f3162f.setAnchorOpenNoticeAnim(resultData, AppUtils.getGiftNoticeInterval());
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public /* synthetic */ void O(SocketMessageEvent.ResultData resultData) {
        char c3;
        String str = resultData.sysNoticeType;
        switch (str.hashCode()) {
            case -1603387347:
                if (str.equals("openNobilityBroadcast")) {
                    c3 = 2;
                    break;
                }
                c3 = 65535;
                break;
            case -941691210:
                if (str.equals("universalBroadcast")) {
                    c3 = 1;
                    break;
                }
                c3 = 65535;
                break;
            case -370196576:
                if (str.equals("generalFlutterScreen")) {
                    c3 = 3;
                    break;
                }
                c3 = 65535;
                break;
            case 395254178:
                if (str.equals("nobilityTrumpetBroadcast")) {
                    c3 = 0;
                    break;
                }
                c3 = 65535;
                break;
            default:
                c3 = 65535;
                break;
        }
        if (c3 == 0) {
            this.f3162f.setSysNobilityTrumpetAnim(resultData, this.i1);
            ChatEntity chatEntity = new ChatEntity();
            chatEntity.setMsgText(resultData.content);
            chatEntity.setMsgType(20);
            chatEntity.setMsgSendName(resultData.userName);
            chatEntity.setTargetName(resultData.anchorName);
            this.f3164h.a(chatEntity);
        } else if (c3 == 1) {
            this.f3162f.setSysNoticeAnim(resultData.content, this.h1);
            ChatEntity chatEntity2 = new ChatEntity();
            chatEntity2.setMsgText(resultData.content);
            chatEntity2.setMsgType(21);
            this.f3164h.a(chatEntity2);
        } else if (c3 != 2) {
            if (c3 == 3 && TextUtils.equals("recommend", resultData.type)) {
                this.f3162f.setSysNobilityRecommendHotAnim(resultData, this.h1);
            }
        } else if (resultData.nobilityType != 1 || !TextUtils.equals(resultData.type, "2")) {
            this.f3162f.setSysNobilityOpenAnim(resultData, this.o2, this.h1);
        }
    }

    public /* synthetic */ void c(View view) {
        this.X0 = true;
    }

    public final void t() {
        ConcurrentLinkedQueue<ChatEntity> concurrentLinkedQueue = this.A1;
        if (concurrentLinkedQueue != null) {
            concurrentLinkedQueue.clear();
        }
        ConcurrentLinkedQueue<SocketMessageEvent.ResultData> concurrentLinkedQueue2 = this.B1;
        if (concurrentLinkedQueue2 != null) {
            concurrentLinkedQueue2.clear();
        }
        ConcurrentLinkedQueue<SocketMessageEvent.ResultData> concurrentLinkedQueue3 = this.C1;
        if (concurrentLinkedQueue3 != null) {
            concurrentLinkedQueue3.clear();
        }
        ConcurrentLinkedQueue<SocketMessageEvent.ResultData> concurrentLinkedQueue4 = this.F1;
        if (concurrentLinkedQueue4 != null) {
            concurrentLinkedQueue4.clear();
        }
        ConcurrentLinkedQueue<SocketMessageEvent.ResultData> concurrentLinkedQueue5 = this.H1;
        if (concurrentLinkedQueue5 != null) {
            concurrentLinkedQueue5.clear();
        }
        ConcurrentLinkedQueue<SocketMessageEvent.ResultData> concurrentLinkedQueue6 = this.J1;
        if (concurrentLinkedQueue6 != null) {
            concurrentLinkedQueue6.clear();
        }
        ConcurrentLinkedQueue<SocketMessageEvent.ResultData> concurrentLinkedQueue7 = this.G1;
        if (concurrentLinkedQueue7 != null) {
            concurrentLinkedQueue7.clear();
        }
        ConcurrentLinkedQueue<SocketMessageEvent.ResultData> concurrentLinkedQueue8 = this.I1;
        if (concurrentLinkedQueue8 != null) {
            concurrentLinkedQueue8.clear();
        }
        Map<String, GiftIndexEntity> map = this.w1;
        if (map != null) {
            map.clear();
        }
        Map<String, GiftIndexEntity> map2 = this.x1;
        if (map2 != null) {
            map2.clear();
        }
        Map<String, Map<String, GiftIndexEntity>> map3 = this.z1;
        if (map3 != null) {
            map3.clear();
        }
        Map<String, Map<String, GiftIndexEntity>> map4 = this.y1;
        if (map4 != null) {
            map4.clear();
        }
        List<String> list = this.D1;
        if (list != null) {
            list.clear();
        }
        ConcurrentLinkedQueue<SocketMessageEvent.ResultData> concurrentLinkedQueue9 = this.K1;
        if (concurrentLinkedQueue9 != null) {
            concurrentLinkedQueue9.clear();
        }
        ConcurrentLinkedQueue<SocketMessageEvent.ResultData> concurrentLinkedQueue10 = this.L1;
        if (concurrentLinkedQueue10 != null) {
            concurrentLinkedQueue10.clear();
        }
    }

    public final void x() {
        final SocketMessageEvent.ResultData poll;
        if (this.T1.get() && (poll = this.G1.poll()) != null) {
            this.T1.set(false);
            this.X1 = poll;
            a(new Runnable() { // from class: e.t.a.h.a.b.k2
                @Override // java.lang.Runnable
                public final void run() {
                    SLLiveFragment.this.F(poll);
                }
            });
        }
    }

    public /* synthetic */ void c(Object obj) {
        h1();
    }

    public final void v() {
        this.o1 = false;
        if (this.n1 && AppUtils.isAudience(this.I2.getRole())) {
            a4 a4Var = this.a0;
            if (a4Var != null) {
                a4Var.r();
            }
        } else if (this.m1) {
            a4 a4Var2 = this.a0;
            if (a4Var2 != null) {
                a4Var2.q();
            }
        } else {
            a4 a4Var3 = this.a0;
            if (a4Var3 != null) {
                a4Var3.b();
            }
        }
    }

    public static SLLiveFragment b(LiveEntity liveEntity, String str) {
        Bundle bundle = new Bundle();
        bundle.putParcelable("LIVE_ITEM", liveEntity);
        bundle.putString(ConstantUtils.RESULT_FLAG, str);
        SLLiveFragment sLLiveFragment = new SLLiveFragment();
        sLLiveFragment.setArguments(bundle);
        return sLLiveFragment;
    }

    public /* synthetic */ void N(SocketMessageEvent.ResultData resultData) {
        this.f3162f.setLuckNoticeAnim(resultData, this.o2, this.i1);
        ChatEntity chatEntity = new ChatEntity();
        chatEntity.setMsgText(getString(R$string.fq_msg_attention_tips));
        chatEntity.setMsgType(19);
        chatEntity.setTargetName(resultData.anchorName);
        chatEntity.setMsgSendName(resultData.userName);
        chatEntity.setPropId(resultData.drawWay);
        chatEntity.setPropName(resultData.propName);
        chatEntity.setPropNum(resultData.propCount);
        chatEntity.setTargetId(TextUtils.equals(this.o2, resultData.forwardLiveId) ? null : resultData.forwardLiveId);
        this.f3164h.a(chatEntity);
    }

    public /* synthetic */ void c(BaseRxDialogFragment baseRxDialogFragment) {
        if (this.s1) {
            showDialogFragment(this.b0);
        }
    }

    @Override // e.t.a.h.f.g.u0
    public void d(List<GiftDownloadItemEntity> list) {
        LiveItemEntity liveItemEntity;
        z3 z3Var;
        if (this.a1 && (liveItemEntity = this.n2) != null && liveItemEntity.isEnableHdLottery() && (z3Var = this.n0) != null) {
            z3Var.A();
        }
        this.a1 = false;
        this.e1 = false;
        this.f2 = false;
        b(list);
    }

    public final void i(int i3) {
        this.f3163g.setVisibility(i3);
        if (i3 == 4 || i3 == 8) {
            d0();
            r();
        }
    }

    public final void m(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.I.setImageResource(TextUtils.equals(str, "0") ? R$drawable.fq_ic_anchor_connect_ing : R$drawable.fq_ic_anchor_connect_off);
        } else {
            this.I.setImageResource(R$drawable.fq_ic_anchor_connect_default);
        }
    }

    public final void w() {
        QMNoticeAnimView qMNoticeAnimView = this.L;
        if (qMNoticeAnimView != null) {
            qMNoticeAnimView.e();
            this.f3158b.removeView(this.L);
            this.L = null;
        }
    }

    public final void A() {
        ChatEntity poll;
        final LinkedList linkedList = new LinkedList();
        synchronized (SLLiveFragment.class) {
            if (this.A1 != null && !this.A1.isEmpty()) {
                for (int i3 = 0; i3 < 5 && (poll = this.A1.poll()) != null; i3++) {
                    linkedList.add(poll);
                }
                a(new Runnable() { // from class: e.t.a.h.a.b.e2
                    @Override // java.lang.Runnable
                    public final void run() {
                        SLLiveFragment.this.f(linkedList);
                    }
                });
                return;
            }
            this.l1 = true;
        }
    }

    public /* synthetic */ void V(SocketMessageEvent.ResultData resultData) {
        if (!o0()) {
            this.M2.set(ConstantUtils.PK_TYPE_PK_PROCESSING);
            PKInfoView pKInfoView = this.A;
            if (pKInfoView != null) {
                pKInfoView.a(NumberUtils.string2long(resultData.pkCountDownTime), NumberUtils.string2long(resultData.punishCountDownTime));
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0108  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void b0(SocketMessageEvent.ResultData r14) {
        /*
            Method dump skipped, instructions count: 308
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.ui.activity.live.SLLiveFragment.b0(com.slzhibo.library.model.SocketMessageEvent$ResultData):void");
    }

    @Override // e.t.a.h.f.g.u0
    public void c(UserEntity userEntity) {
        a(userEntity);
    }

    public final YYLinkApplyEntity E(SocketMessageEvent.ResultData resultData) {
        YYLinkApplyEntity yYLinkApplyEntity = new YYLinkApplyEntity();
        yYLinkApplyEntity.userId = resultData.userId;
        yYLinkApplyEntity.userName = resultData.userName;
        yYLinkApplyEntity.userAvatar = resultData.userAvatar;
        yYLinkApplyEntity.status = "1";
        yYLinkApplyEntity.isQuiet = resultData.isQuiet;
        return yYLinkApplyEntity;
    }

    @Override // e.t.a.h.f.g.u0
    public void c(List<TaskBoxEntity> list, boolean z2) {
        this.u.setTaskBoxVisibility((list == null || list.isEmpty()) ? 8 : 0);
        e.t.a.h.f.j.a.e().b();
        e.t.a.h.f.j.a.e().a(list);
        this.Y.b(list);
        this.u.p();
    }

    public /* synthetic */ void e(Object obj) {
        ComponentsEntity componentsEntity = this.L2;
        if (componentsEntity == null) {
            return;
        }
        if (componentsEntity.isCacheLotteryComponents()) {
            n1();
        } else {
            a(true, this.L2);
        }
    }

    @Override // e.t.a.h.f.g.u0
    public void i(List<QMInteractTaskEntity> list) {
        this.u.a(false, list);
    }

    public final void i(SocketMessageEvent.ResultData resultData) {
        a(resultData, "dealExpGradeUpdate", 15);
    }

    public final void j(final int i3) {
        f.a.m.d(1L, TimeUnit.SECONDS).c(new f.a.a0.h() { // from class: e.t.a.h.a.b.u
            @Override // f.a.a0.h
            public final Object apply(Object obj) {
                Long valueOf;
                valueOf = Long.valueOf(i3 - ((Long) obj).longValue());
                return valueOf;
            }
        }).d(i3 + 1).b(f.a.f0.b.b()).a(f.a.f0.b.b()).a((f.a.q) bindUntilEvent(FragmentEvent.DESTROY)).a((f.a.r) new e1());
    }

    public final void k(boolean z2) {
        if (!l0()) {
            showToast(R$string.fq_ly_anchor_bluetooth_tips);
            return;
        }
        if (this.N == null) {
            this.N = (LYControlWindowView) this.M.inflate();
        }
        if (!z2 || this.N.getVisibility() != 0) {
            this.N.setVisibility(z2 ? 0 : 4);
            this.N.a(this.o2);
            this.N.setCallback(new t1());
        }
    }

    public final void H() {
        final SocketMessageEvent.ResultData poll;
        if (this.P1.get() && this.Q1.get() && (poll = this.C1.poll()) != null) {
            this.P1.set(false);
            final String formatExpGrade = AppUtils.formatExpGrade(poll.expGrade);
            a(new Runnable() { // from class: e.t.a.h.a.b.t0
                @Override // java.lang.Runnable
                public final void run() {
                    SLLiveFragment.this.c(poll, formatExpGrade);
                }
            });
        }
        ConcurrentLinkedQueue<SocketMessageEvent.ResultData> concurrentLinkedQueue = this.C1;
        if (concurrentLinkedQueue != null && !concurrentLinkedQueue.isEmpty()) {
            g(10003);
        }
    }

    public final void I() {
        final SocketMessageEvent.ResultData poll;
        if (this.V1.get() && (poll = this.L1.poll()) != null) {
            this.V1.set(false);
            a(new Runnable() { // from class: e.t.a.h.a.b.e0
                @Override // java.lang.Runnable
                public final void run() {
                    SLLiveFragment.this.M(poll);
                }
            });
        }
    }

    public /* synthetic */ void b(Object obj) {
        l(false);
    }

    public final void e0(SocketMessageEvent.ResultData resultData) {
        UserEntity userEntity = new UserEntity();
        userEntity.setAvatar(resultData.avatar);
        userEntity.setUserId(resultData.userId);
        userEntity.setName(resultData.userName);
        userEntity.setSex(resultData.sex);
        userEntity.setExpGrade(AppUtils.formatExpGrade(resultData.expGrade));
        userEntity.setGuardType(NumberUtils.string2int(resultData.guardType));
        userEntity.setRole(resultData.role);
        userEntity.setUserRole(resultData.userRole);
        userEntity.setNobilityType(resultData.nobilityType);
        this.f3162f.a(userEntity);
    }

    public final void i(boolean z2) {
        k2 k2Var = this.h2;
        if (k2Var != null) {
            k2Var.b(z2);
        }
    }

    public /* synthetic */ void b(View view) {
        this.j.setVisibility(8);
        SysConfigInfoManager.getInstance().setEnableLiveGuide(false);
        i(true);
        this.x2 = true;
        if (SysConfigInfoManager.getInstance().isEnableRatingGuide() && this.u2) {
            this.f3162f.a(this.mActivity);
        }
    }

    public final YYLinkApplyEntity D(SocketMessageEvent.ResultData resultData) {
        YYLinkApplyEntity yYLinkApplyEntity = new YYLinkApplyEntity();
        yYLinkApplyEntity.rtcUid = NumberUtils.string2long(resultData.rtcUid);
        yYLinkApplyEntity.userId = resultData.userId;
        yYLinkApplyEntity.userName = resultData.userName;
        yYLinkApplyEntity.sex = resultData.sex;
        yYLinkApplyEntity.userAvatar = resultData.userAvatar;
        yYLinkApplyEntity.likeCount = resultData.likeCount;
        yYLinkApplyEntity.isQuiet = "0";
        yYLinkApplyEntity.seatStatus = "1";
        yYLinkApplyEntity.expGrade = resultData.expGrade;
        yYLinkApplyEntity.guardType = resultData.guardType;
        yYLinkApplyEntity.nobilityType = resultData.nobilityType;
        yYLinkApplyEntity.seat = resultData.seat;
        yYLinkApplyEntity.userOpenId = resultData.userOpenId;
        yYLinkApplyEntity.userAppId = resultData.userAppId;
        yYLinkApplyEntity.role = resultData.role;
        return yYLinkApplyEntity;
    }

    @Override // e.t.a.h.f.g.u0
    public void d(AnchorEntity anchorEntity) {
        if (anchorEntity != null) {
            anchorEntity.userRole = "1";
            anchorEntity.role = "1";
            if (AppUtils.isNobilityUser(anchorEntity.nobilityType)) {
                this.u1 = new l2(anchorEntity.userId, true);
                if (this.W == null) {
                    this.W = UserNobilityAvatarDialog.a(anchorEntity, this.u1);
                    this.W.show(getChildFragmentManager());
                } else {
                    this.v1 = new Bundle();
                    this.v1.putBoolean(ConstantUtils.BUNDLE_VALUE_MANAGER, true);
                    this.v1.putBoolean(ConstantUtils.BUNDLE_VALUE_IMPRESSION, true);
                    this.v1.putBoolean(ConstantUtils.BUNDLE_VALUE_REPORT, true);
                    this.v1.putInt(ConstantUtils.BUNDLE_VALUE_LIVE_TYPE, 2);
                    this.v1.putParcelable(ConstantUtils.RESULT_ITEM, anchorEntity);
                    this.W.setArguments(this.v1);
                    this.W.a(this.u1);
                    showDialogFragment(this.W);
                }
                this.Z0 = false;
                return;
            }
            this.u1 = new l2(anchorEntity.userId, true);
            if (this.X == null) {
                this.X = UserNormalAvatarDialog.a(anchorEntity, this.u1);
                this.X.show(getChildFragmentManager());
            } else {
                this.v1 = new Bundle();
                this.v1.putBoolean(ConstantUtils.BUNDLE_VALUE_MANAGER, true);
                this.v1.putBoolean(ConstantUtils.BUNDLE_VALUE_IMPRESSION, true);
                this.v1.putBoolean(ConstantUtils.BUNDLE_VALUE_REPORT, true);
                this.v1.putInt(ConstantUtils.BUNDLE_VALUE_LIVE_TYPE, 2);
                this.v1.putParcelable(ConstantUtils.RESULT_ITEM, anchorEntity);
                this.X.setArguments(this.v1);
                this.X.a(this.u1);
                showDialogFragment(this.X);
            }
            this.Z0 = false;
        }
    }

    @Override // e.t.a.h.f.g.u0
    public void e(int i3) {
        if (i3 != 200107) {
            switch (i3) {
                case 200099:
                    this.J2 = -1;
                    UserInfoManager.getInstance().setNobilityType(this.J2);
                    if (this.a0 != null) {
                        this.i2 = false;
                        this.j2.set(0);
                        this.a0.a(false, 0);
                        return;
                    }
                    return;
                case 200100:
                    showToast(R$string.fq_nobility_expire);
                    this.J2 = -1;
                    UserInfoManager.getInstance().setNobilityType(this.J2);
                    a4 a4Var = this.a0;
                    if (a4Var != null) {
                        this.i2 = false;
                        a4Var.a(false, this.j2.get());
                        return;
                    }
                    return;
                case 200101:
                    showToast(R$string.fq_trumpet_freezen);
                    a4 a4Var2 = this.a0;
                    if (a4Var2 != null) {
                        this.i2 = false;
                        a4Var2.a(false, this.j2.get());
                        return;
                    }
                    return;
                case 200102:
                    showToast(R$string.fq_trumpet_count_not_enough);
                    if (this.a0 != null) {
                        this.i2 = true;
                        this.j2.set(0);
                        this.a0.a(true, 0);
                        return;
                    }
                    return;
                default:
                    return;
            }
        } else {
            a4 a4Var3 = this.a0;
            if (a4Var3 != null) {
                this.i2 = false;
                a4Var3.a(false, this.j2.get());
            }
        }
    }

    @Override // e.t.a.h.f.g.u0
    public void c(TaskBoxEntity taskBoxEntity) {
        this.u.a(true);
        taskBoxEntity.setStatus(1);
        this.Y.d(taskBoxEntity);
        List<TaskBoxEntity> c3 = e.t.a.h.f.j.a.e().c();
        int indexOf = c3.indexOf(taskBoxEntity);
        int i3 = indexOf + 1;
        if (i3 < c3.size()) {
            c3.get(i3).setStatus(0);
            this.Y.d(c3.get(indexOf));
        }
        this.u.a();
    }

    /* loaded from: classes2.dex */
    public class x implements e.t.a.j.a.b {

        /* loaded from: classes2.dex */
        public class a implements ResultCallBack<Object> {
            public a() {
            }

            @Override // com.slzhibo.library.http.ResultCallBack
            public void onError(int i2, String str) {
            }

            @Override // com.slzhibo.library.http.ResultCallBack
            public void onSuccess(Object obj) {
                if (SLLiveFragment.this.N == null) {
                    SLLiveFragment sLLiveFragment = SLLiveFragment.this;
                    sLLiveFragment.N = (LYControlWindowView) sLLiveFragment.M.inflate();
                }
                SLLiveFragment.this.N.e();
            }
        }

        public x() {
        }

        @Override // e.t.a.j.a.b
        public void a(boolean z) {
            if (SLLiveFragment.this.D0) {
                SLLiveFragment.this.D0 = false;
            }
            SLLiveFragment.this.k1 = z;
            SLLiveFragment.this.F0 = false;
            SLLiveFragment.this.Y0 = false;
            if (z) {
                SLLiveFragment.this.b(R$string.fq_reconnect_suc);
                SLLiveFragment.this.d1();
                SLLiveFragment.this.a(new Runnable() { // from class: e.t.a.h.a.b.q
                    @Override // java.lang.Runnable
                    public final void run() {
                        SLLiveFragment.x.this.c();
                    }
                });
            } else {
                SLLiveFragment.this.b(R$string.fq_connect_suc);
                if (AppUtils.isConsumptionPermissionUser() && SLLiveFragment.this.B2 != null) {
                    SLLiveFragment sLLiveFragment = SLLiveFragment.this;
                    sLLiveFragment.a(sLLiveFragment.B2);
                }
                if (SLLiveFragment.this.l0()) {
                    ((e.t.a.h.e.c1) SLLiveFragment.this.mPresenter).c(SLLiveFragment.this.o2, new a());
                }
            }
            if (SLLiveFragment.this.I2 != null && SLLiveFragment.this.I2.isOfflinePrivateMsg()) {
                ((e.t.a.h.e.c1) SLLiveFragment.this.mPresenter).r();
            }
            SLLiveFragment.this.G0 = false;
            SLLiveFragment.this.H0 = false;
            SLLiveFragment.this.a(new Runnable() { // from class: e.t.a.h.a.b.p
                @Override // java.lang.Runnable
                public final void run() {
                    SLLiveFragment.x.this.d();
                }
            });
        }

        @Override // e.t.a.j.a.b
        public void b() {
            SLLiveFragment.this.F0 = false;
            SLLiveFragment.this.Y0 = true;
            SLLiveFragment.this.a(new Runnable() { // from class: e.t.a.h.a.b.r
                @Override // java.lang.Runnable
                public final void run() {
                    SLLiveFragment.x.this.e();
                }
            });
        }

        public /* synthetic */ void c() {
            SLLiveFragment.this.c(true);
        }

        public /* synthetic */ void d() {
            SLLiveFragment.this.o.setText(R$string.fq_talk_something);
        }

        public /* synthetic */ void e() {
            SLLiveFragment.this.o.setText(R$string.fq_click_reconnect);
            SLLiveFragment.this.c(false);
        }

        public /* synthetic */ void f() {
            SLLiveFragment.this.o.setText(R$string.fq_reconnect_socket_input_title);
        }

        @Override // e.t.a.j.a.b
        public void onClose() {
            SLLiveFragment.this.G0 = true;
        }

        @Override // e.t.a.j.a.b
        public void a(boolean z, String str) {
            if (str == null || !str.contains("HTTP/1.1 403")) {
                SLLiveFragment.this.H0 = true;
                SLLiveFragment.this.b(R$string.fq_connect_fail);
                return;
            }
            SLLiveFragment.this.y1();
            SLLiveFragment.this.R0();
        }

        @Override // e.t.a.j.a.b
        public void a() {
            SLLiveFragment.this.F0 = true;
            SLLiveFragment.this.b(R$string.fq_start_reconnect_socket);
            SLLiveFragment.this.a(new Runnable() { // from class: e.t.a.h.a.b.o
                @Override // java.lang.Runnable
                public final void run() {
                    SLLiveFragment.x.this.f();
                }
            });
            ((e.t.a.h.e.c1) SLLiveFragment.this.mPresenter).b(SLLiveFragment.this.o2, "2");
        }
    }

    public final int Z() {
        return this.f3162f.getContributionViewTopMarginHeight();
    }

    public final void j(boolean z2) {
        a4 a4Var = this.a0;
        if (a4Var != null && !a4Var.isShowing()) {
            this.a0.b(z2);
        }
    }

    @Override // e.t.a.h.f.g.u0
    public void b() {
        this.b1 = true;
        GiftBackpackDialog giftBackpackDialog = this.Z;
        if (giftBackpackDialog != null) {
            giftBackpackDialog.b(R$string.fq_userover_loading_fail);
        }
        LotteryDialog lotteryDialog = this.b0;
        if (lotteryDialog != null) {
            lotteryDialog.c(R$string.fq_userover_loading_fail);
        }
    }

    public /* synthetic */ void L(SocketMessageEvent.ResultData resultData) {
        this.f3162f.setGiftNoticeAnim(resultData.userName, resultData.anchorName, resultData.giftNum, resultData.giftName, resultData.markId, AppUtils.getGiftNoticeInterval());
    }

    @Override // e.t.a.h.f.g.u0
    public void b(TaskBoxEntity taskBoxEntity) {
        taskBoxEntity.setStatus(2);
        this.u.a(false);
        this.u.a();
        this.Y.d(taskBoxEntity);
    }

    public final void l(String str) {
        this.L0 = NumberUtils.string2Double(str);
        if (this.L0 < 0.0d) {
            this.L0 = 0.0d;
        }
        GiftBackpackDialog giftBackpackDialog = this.Z;
        if (giftBackpackDialog != null) {
            giftBackpackDialog.b(this.L0);
        }
        LotteryDialog lotteryDialog = this.b0;
        if (lotteryDialog != null) {
            lotteryDialog.a(this.L0);
        }
    }

    public /* synthetic */ void c(PropConfigEntity propConfigEntity) {
        ((e.t.a.h.e.c1) this.mPresenter).a(propConfigEntity, this.o2);
    }

    public final void c(int i3) {
        if (i3 != -1) {
            String d3 = d(i3);
            if (!TextUtils.isEmpty(d3)) {
                this.R0 = d3;
            }
        }
        if (e.t.a.i.s.b() == -1) {
            showToast(getResources().getString(R$string.fq_text_no_network));
        } else {
            E1();
        }
    }

    @Override // e.t.a.h.f.g.u0
    public void b(PropConfigEntity propConfigEntity) {
        ComposeDialog.a(propConfigEntity, true, new ComposeDialog.a() { // from class: e.t.a.h.a.b.a1
            @Override // com.slzhibo.library.ui.view.dialog.alert.ComposeDialog.a
            public final void a(PropConfigEntity propConfigEntity2) {
                SLLiveFragment.this.c(propConfigEntity2);
            }
        }).show(getChildFragmentManager());
    }

    public final void f(final SocketMessageEvent.ResultData resultData) {
        if (!this.E1.contains(resultData.userId)) {
            this.r1 = resultData.content;
            if (this.X0) {
                e.t.a.i.f0.a(this.r1, new f0.b() { // from class: e.t.a.h.a.b.t
                    @Override // e.t.a.i.f0.b
                    public final void a(String str) {
                        SLLiveFragment.this.a(resultData, str);
                    }
                });
            } else {
                a(resultData, this.r1, 3);
            }
        }
    }

    /* renamed from: q */
    public final void w0() {
        if (this.r.d() && !TextUtils.equals(this.I2.getUserId(), this.T0)) {
            this.r.f();
        }
    }

    @Override // com.slzhibo.library.ui.view.dialog.GuardOpenContentDialog.h
    public void b(GuardItemEntity guardItemEntity) {
        this.L0 = NumberUtils.string2Double(guardItemEntity.getAccountBalance());
        GiftBackpackDialog giftBackpackDialog = this.Z;
        if (giftBackpackDialog != null) {
            giftBackpackDialog.b(this.L0);
        }
        ((e.t.a.h.e.c1) this.mPresenter).f(this.E2);
    }

    public /* synthetic */ void g(View view) {
        H1();
    }

    public final void g(boolean z2) {
        float f3 = 0.0f;
        this.f3164h.setTranslationY(z2 ? -(e.b.a.b.n.b() * 0.42f) : 0.0f);
        this.f3162f.setTranslationY(z2 ? -(e.b.a.b.n.b() / 4.0f) : 0.0f);
        LiveAnimationView liveAnimationView = this.r;
        if (z2) {
            f3 = -(e.b.a.b.n.b() / 3.0f);
        }
        liveAnimationView.setTranslationY(f3);
    }

    public /* synthetic */ void h(View view) {
        H1();
    }

    @Override // com.slzhibo.library.ui.view.dialog.PrivateMsgDialog.o
    public void l() {
        e.t.a.j.b.f fVar = this.Y1;
        if (fVar != null) {
            fVar.l();
            this.Y1.k();
        }
    }

    public final void c(GiftItemEntity giftItemEntity) {
        switch (giftItemEntity.bigAnimType) {
            case ConstantUtils.BIG_ANIM_GIFT_TYPE /* 2304 */:
                if (!giftItemEntity.isSendSingleGift()) {
                    this.r.c(giftItemEntity.animalUrl);
                    return;
                } else if (TextUtils.isEmpty(giftItemEntity.giftDirPath) || !e.t.a.i.k.i(AppUtils.getLocalGiftFilePath(giftItemEntity.giftDirPath))) {
                    this.r.c(giftItemEntity);
                    return;
                } else {
                    this.r.a(giftItemEntity);
                    return;
                }
            case ConstantUtils.BIG_ANIM_PROP_TYPE /* 2305 */:
                this.r.c(giftItemEntity.animalUrl);
                return;
            case ConstantUtils.BIG_ANIM_OPEN_NOBILITY_TYPE /* 2306 */:
                this.r.b(giftItemEntity);
                return;
            case ConstantUtils.BIG_ANIM_OPEN_GUARD_TYPE /* 2307 */:
                this.r.a(giftItemEntity.guardType);
                return;
            default:
                return;
        }
    }

    public final void h(String str) {
        p1 p1Var = new p1();
        boolean v02 = v0();
        if (this.v0 == null) {
            this.v0 = YYLinkAnchorInviteDialog.a(this.o2, String.valueOf(this.p2), str, v02, p1Var);
            this.v0.show(getChildFragmentManager());
            return;
        }
        this.v1 = new Bundle();
        this.v1.putString(ConstantUtils.RESULT_ID, this.o2);
        this.v1.putString(ConstantUtils.RESULT_COUNT, String.valueOf(this.p2));
        this.v1.putString(ConstantUtils.RESULT_ITEM, str);
        this.v1.putBoolean(ConstantUtils.RESULT_FLAG, v02);
        this.v0.setArguments(this.v1);
        this.v0.a(p1Var);
        this.v0.show(getChildFragmentManager());
    }

    public /* synthetic */ void f(View view) {
        H1();
    }

    public final void b(List<GiftDownloadItemEntity> list) {
        GiftBackpackDialog giftBackpackDialog = this.Z;
        if (giftBackpackDialog == null) {
            this.Z = GiftBackpackDialog.a(l0(), list, new w());
        } else {
            giftBackpackDialog.g(list);
        }
    }

    public final void f(GiftItemEntity giftItemEntity) {
        ChatEntity chatEntity = new ChatEntity();
        chatEntity.setMsgSendName(UserInfoManager.getInstance().getUserNickname());
        chatEntity.setUid(this.I2.getUserId());
        chatEntity.setMsgType(1);
        chatEntity.setGiftName(giftItemEntity.name);
        chatEntity.setUserAvatar(giftItemEntity.avatar);
        chatEntity.setRole(giftItemEntity.role);
        chatEntity.setUserRole(giftItemEntity.userRole);
        chatEntity.setExpGrade(AppUtils.formatExpGrade(giftItemEntity.expGrade));
        chatEntity.setGuardType(giftItemEntity.guardType);
        chatEntity.setSex(giftItemEntity.sex);
        chatEntity.setNobilityType(giftItemEntity.nobilityType);
        chatEntity.setWeekStar(giftItemEntity.weekStar);
        chatEntity.setGiftNum(giftItemEntity.giftNum);
        chatEntity.setOpenId(giftItemEntity.openId);
        chatEntity.setAppId(giftItemEntity.appId);
        chatEntity.setMarkUrls(giftItemEntity.marks);
        if (!giftItemEntity.isSendSingleGift()) {
            chatEntity.setMsgText(AppUtils.appendBatchGiftString(giftItemEntity));
        } else if (giftItemEntity.isBigAnim()) {
            chatEntity.setMsgText(AppUtils.appendGiftStringWithIndex(giftItemEntity));
        } else {
            int i3 = giftItemEntity.sendIndex;
            if (i3 == 1) {
                chatEntity.setMsgText(AppUtils.appendGiftStringNoIndex(giftItemEntity));
            } else if (i3 != 0 && i3 % 10 == 0) {
                chatEntity.setMsgText(AppUtils.appendGiftStringWithIndex(giftItemEntity));
            } else {
                return;
            }
        }
        a(chatEntity);
    }

    public final void g(int i3) {
        synchronized (this.Z2) {
            if (this.Z1 != null && !this.Z1.hasMessages(i3)) {
                this.Z1.sendEmptyMessage(i3);
            }
        }
    }

    public final boolean b(GiftItemEntity giftItemEntity) {
        int r2 = this.Z.r() == 0 ? 1 : this.Z.r();
        giftItemEntity.isScoreGift();
        return (giftItemEntity.isScoreGift() ? this.M0 : this.L0) >= NumberUtils.mul((double) r2, NumberUtils.string2Double(giftItemEntity.price));
    }

    public void a(LiveEntity liveEntity, String str) {
        this.O2 = getString(R$string.fq_hot_list);
        Y0();
        V0();
        f0();
        this.Z1 = e.t.a.i.m.b().a(SLLiveFragment.class.getName(), this.Y2);
        this.a2 = new j2(this, Looper.getMainLooper());
        this.s2 = str;
        this.G2 = liveEntity;
        if (this.G2 != null) {
            this.N2 = false;
            h0();
        }
        initListener(this.mFragmentRootView);
    }

    @Override // e.t.a.h.f.g.u0
    public void e(List<GiftBoxEntity> list) {
        if (this.s != null && !list.isEmpty()) {
            this.s.setVisibility(0);
            this.s.a(list, this.o2);
        }
    }

    public final void g(String str) {
        if (SLLiveSDK.getSingleton().sdkCallbackListener != null) {
            R0();
            if (!SLLiveSDK.getSingleton().sdkCallbackListener.onEnterLivePermissionListener(this.mContext, 2)) {
                showToast(str);
            }
        }
    }

    public /* synthetic */ void b(e.t.a.h.f.d.d dVar, GiftItemEntity giftItemEntity) {
        this.r.b(dVar, giftItemEntity);
    }

    public final void b(@StringRes int i3) {
        final ChatEntity chatEntity = new ChatEntity();
        chatEntity.setMsgText(getString(i3));
        chatEntity.setMsgType(7);
        a(new Runnable() { // from class: e.t.a.h.a.b.p0
            @Override // java.lang.Runnable
            public final void run() {
                SLLiveFragment.this.b(chatEntity);
            }
        });
    }

    public final void e(final GiftItemEntity giftItemEntity) {
        if (giftItemEntity != null) {
            final e.t.a.h.f.d.d dVar = new e.t.a.h.f.d.d();
            dVar.d(giftItemEntity.markId);
            dVar.b(giftItemEntity.isPropBigAnimType());
            dVar.i(giftItemEntity.animalUrl);
            dVar.j(giftItemEntity.onlineDefaultUrl);
            dVar.b(String.valueOf(giftItemEntity.effect_type));
            dVar.e(giftItemEntity.name);
            dVar.a(1);
            dVar.g(giftItemEntity.imgurl);
            dVar.h(giftItemEntity.price);
            dVar.a(Long.valueOf(System.currentTimeMillis()));
            dVar.a(true);
            dVar.c(giftItemEntity.giftDirPath);
            dVar.b(NumberUtils.formatMillisecond(giftItemEntity.duration));
            dVar.e(giftItemEntity.sendIndex);
            dVar.a(this);
            dVar.f(giftItemEntity.giftNum);
            dVar.o(giftItemEntity.userId);
            dVar.p(giftItemEntity.sendUserName);
            dVar.n(giftItemEntity.expGrade);
            dVar.f(giftItemEntity.guardType);
            dVar.g(giftItemEntity.nobilityType);
            dVar.q(giftItemEntity.userRole);
            dVar.l(giftItemEntity.role);
            dVar.r(giftItemEntity.sex);
            dVar.a(giftItemEntity.appId);
            dVar.k(giftItemEntity.openId);
            dVar.m(giftItemEntity.avatar);
            dVar.d(giftItemEntity.sendIndex);
            a(new Runnable() { // from class: e.t.a.h.a.b.r2
                @Override // java.lang.Runnable
                public final void run() {
                    SLLiveFragment.this.b(dVar, giftItemEntity);
                }
            });
        }
    }

    public /* synthetic */ void c(ChatEntity chatEntity) {
        this.f3164h.a(chatEntity);
    }

    public final void c(final SocketMessageEvent.ResultData resultData) {
        final boolean isSomeoneBanPost = resultData.isSomeoneBanPost();
        if (TextUtils.equals(this.I2.getUserId(), resultData.targetId)) {
            a(new Runnable() { // from class: e.t.a.h.a.b.n2
                @Override // java.lang.Runnable
                public final void run() {
                    SLLiveFragment.this.a(isSomeoneBanPost, resultData);
                }
            });
        }
        if (TextUtils.equals(getString(R$string.fq_system), resultData.userName) || TextUtils.equals(this.E2, resultData.userId)) {
            resultData.userName = getString(R$string.fq_anchor);
        }
        a(resultData, resultData.userName, 4);
    }

    public /* synthetic */ void b(ChatEntity chatEntity) {
        this.f3164h.a(chatEntity);
    }

    public /* synthetic */ void d(BaseRxDialogFragment baseRxDialogFragment) {
        GiftBackpackDialog giftBackpackDialog = this.Z;
        if (giftBackpackDialog != null) {
            giftBackpackDialog.E();
        }
    }

    public final void h(int i3) {
        if (!l0()) {
            showToast(R$string.fq_ly_anchor_bluetooth_tips);
            return;
        }
        s1 s1Var = new s1();
        if (this.A0 == null) {
            this.A0 = LYControlWindowDialog.a(this.o2, i3, s1Var);
            this.A0.show(getChildFragmentManager());
            return;
        }
        this.v1 = new Bundle();
        this.v1.putString(ConstantUtils.RESULT_ID, this.o2);
        this.v1.putInt(ConstantUtils.RESULT_FLAG, i3);
        this.A0.setArguments(this.v1);
        this.A0.a(s1Var);
        showDialogFragment(this.A0);
    }

    public final void b(SocketMessageEvent.ResultData resultData) {
        synchronized (SLLiveFragment.class) {
            if (this.G1 == null) {
                this.G1 = new ConcurrentLinkedQueue<>();
            }
            if (this.G1.size() == 9999) {
                this.G1.poll();
            }
            this.G1.offer(resultData);
        }
        g(ConstantUtils.ANCHOR_INFO_NOTICE);
    }

    public final String d(int i3) {
        try {
            return this.D1.get(i3);
        } catch (Exception unused) {
            return "";
        }
    }

    public /* synthetic */ void d(TaskBoxEntity taskBoxEntity) {
        if (taskBoxEntity.getStatus() == 1 && !this.H0) {
            ((e.t.a.h.e.c1) this.mPresenter).b(taskBoxEntity);
        }
    }

    public /* synthetic */ void c(String str, String str2, int i3, boolean z2) {
        X();
        if (i3 == 2) {
            a(z2, str, str2);
        } else if (i3 == 3) {
            c(z2, str, str2);
        } else if (i3 == 4) {
            a(str, str2);
        }
    }

    public final void a(boolean z2, boolean z3, boolean z4) {
        this.u2 = z3;
        this.v2 = z4;
        ((e.t.a.h.e.c1) this.mPresenter).a(this.o2, this.s2, z2, z3, z4, this.y2);
    }

    public final void d(final GiftItemEntity giftItemEntity) {
        if (giftItemEntity != null) {
            final e.t.a.h.f.d.d dVar = new e.t.a.h.f.d.d();
            dVar.d(giftItemEntity.markId);
            dVar.b(giftItemEntity.isPropBigAnimType());
            dVar.i(giftItemEntity.animalUrl);
            dVar.j(giftItemEntity.onlineDefaultUrl);
            dVar.b(String.valueOf(giftItemEntity.effect_type));
            dVar.e(giftItemEntity.name);
            dVar.a(1);
            dVar.g(giftItemEntity.imgurl);
            dVar.h(giftItemEntity.price);
            dVar.a(Long.valueOf(System.currentTimeMillis()));
            dVar.a(true);
            dVar.c(giftItemEntity.giftDirPath);
            dVar.b(NumberUtils.formatMillisecond(giftItemEntity.duration));
            dVar.e(giftItemEntity.sendIndex);
            dVar.a(this);
            dVar.f(giftItemEntity.giftNum);
            dVar.o(this.I2.getUserId());
            dVar.p(UserInfoManager.getInstance().getUserNickname());
            dVar.n(giftItemEntity.expGrade);
            dVar.f(giftItemEntity.guardType);
            dVar.g(giftItemEntity.nobilityType);
            dVar.q(giftItemEntity.userRole);
            dVar.l(giftItemEntity.role);
            dVar.r(giftItemEntity.sex);
            dVar.a(giftItemEntity.appId);
            dVar.k(giftItemEntity.openId);
            dVar.m(giftItemEntity.avatar);
            if (this.S0) {
                dVar.d(giftItemEntity.sendIndex);
            } else {
                dVar.d(0);
            }
            a(new Runnable() { // from class: e.t.a.h.a.b.s1
                @Override // java.lang.Runnable
                public final void run() {
                    SLLiveFragment.this.a(dVar, giftItemEntity);
                }
            });
        }
    }

    public final void c0(SocketMessageEvent.ResultData resultData) {
        e.t.a.j.b.f fVar;
        long currentTimeMillis = System.currentTimeMillis();
        GiftItemEntity b3 = e.t.a.f.k.g().b(resultData.markId);
        if (b3 == null) {
            h(true);
            return;
        }
        b3.onlineDefaultUrl = b3.animalUrl;
        boolean z2 = false;
        boolean z3 = !TextUtils.equals(resultData.giftNum, "1");
        if (z3) {
            GiftBatchItemEntity giftBatchByNum = b3.getGiftBatchByNum(resultData.giftNum);
            b3.markId = e.t.a.i.q.a(resultData.userId + resultData.markId + resultData.giftNum);
            if (giftBatchByNum != null) {
                b3.animalUrl = giftBatchByNum.animalUrl;
                b3.active_time = giftBatchByNum.active_time;
                b3.duration = giftBatchByNum.duration;
                if (!TextUtils.isEmpty(b3.animalUrl)) {
                    z2 = true;
                }
            }
        }
        if (!this.y1.containsKey(resultData.userId)) {
            HashMap hashMap = new HashMap(8);
            GiftIndexEntity giftIndexEntity = new GiftIndexEntity();
            giftIndexEntity.createTime = currentTimeMillis;
            giftIndexEntity.sendIndex = 1;
            hashMap.put(b3.markId, giftIndexEntity);
            this.y1.put(resultData.userId, hashMap);
            b3.sendIndex = giftIndexEntity.sendIndex;
        } else {
            Map<String, GiftIndexEntity> map = this.y1.get(resultData.userId);
            GiftIndexEntity giftIndexEntity2 = map.get(b3.markId);
            if (giftIndexEntity2 == null) {
                giftIndexEntity2 = new GiftIndexEntity();
                giftIndexEntity2.createTime = currentTimeMillis;
                giftIndexEntity2.sendIndex = 1;
                map.put(b3.markId, giftIndexEntity2);
            } else {
                if (currentTimeMillis - giftIndexEntity2.createTime < NumberUtils.formatMillisecond(b3.active_time + b3.duration)) {
                    giftIndexEntity2.sendIndex++;
                } else {
                    giftIndexEntity2.sendIndex = 1;
                }
                giftIndexEntity2.createTime = currentTimeMillis;
            }
            b3.sendIndex = giftIndexEntity2.sendIndex;
        }
        b3.sendUserName = resultData.userName;
        b3.userId = resultData.userId;
        b3.avatar = resultData.avatar;
        b3.role = resultData.role;
        b3.userRole = resultData.userRole;
        b3.expGrade = AppUtils.formatExpGrade(resultData.expGrade);
        b3.sex = resultData.sex;
        b3.nobilityType = resultData.nobilityType;
        b3.guardType = NumberUtils.string2int(resultData.guardType);
        b3.openId = resultData.openId;
        b3.appId = resultData.appId;
        b3.giftNum = resultData.giftNum;
        if (z3) {
            if (z2 && (fVar = this.Y1) != null) {
                fVar.b(b3);
            }
            if (b3.sendIndex == 0) {
                b3.sendIndex = 1;
            }
        } else if (b3.isBigAnim()) {
            e.t.a.j.b.f fVar2 = this.Y1;
            if (fVar2 != null) {
                fVar2.b(b3);
            }
            if (b3.sendIndex == 0) {
                b3.sendIndex = 1;
            }
        }
        if (NumberUtils.string2int(resultData.giftNum) > 1) {
            a(resultData, AppUtils.appendBatchGiftString(b3), 1);
        } else if (b3.isBigAnim()) {
            a(resultData, AppUtils.appendGiftStringWithIndex(b3), 1);
        } else {
            int i3 = b3.sendIndex;
            if (i3 == 1) {
                a(resultData, AppUtils.appendGiftStringNoIndex(b3), 1);
            } else if (i3 != 0 && i3 % 10 == 0) {
                a(resultData, AppUtils.appendGiftStringWithIndex(b3), 1);
            }
        }
        e(b3);
        P1();
    }

    @Override // e.t.a.h.f.g.u0
    public void a(String str, String str2, LiveInitInfoEntity liveInitInfoEntity, boolean z2, boolean z3) {
        CharSequence charSequence;
        if (liveInitInfoEntity != null && TextUtils.equals(this.o2, str)) {
            this.t2 = liveInitInfoEntity.k;
            this.n2 = liveInitInfoEntity.liveDto;
            this.I2 = liveInitInfoEntity.myUserDto;
            this.I2.setUserId(UserInfoManager.getInstance().getUserId());
            if (TextUtils.equals(str2, "2")) {
                AnchorEntity anchorEntity = liveInitInfoEntity.anchorDto;
                AnchorEntity anchorEntity2 = this.D2;
                anchorEntity2.userId = anchorEntity.userId;
                anchorEntity2.appId = anchorEntity.appId;
                anchorEntity2.openId = anchorEntity.openId;
                anchorEntity2.tag = anchorEntity.tag;
                anchorEntity2.avatar = anchorEntity.avatar;
                anchorEntity2.sex = anchorEntity.sex;
                anchorEntity2.nickname = anchorEntity.nickname;
                anchorEntity2.expGrade = anchorEntity.expGrade;
                this.E2 = anchorEntity2.userId;
                this.F2 = anchorEntity2.appId;
            }
            this.g1 = liveInitInfoEntity.isLiving();
            LiveItemEntity liveItemEntity = this.n2;
            this.p2 = liveItemEntity.liveCount;
            AnchorEntity anchorEntity3 = this.D2;
            anchorEntity3.liveCount = this.p2;
            anchorEntity3.topic = liveItemEntity.topic;
            this.r2 = liveItemEntity.ticketPrice;
            this.S2 = NumberUtils.string2int(liveItemEntity.liveType);
            LiveItemEntity liveItemEntity2 = this.n2;
            this.V2 = liveItemEntity2.gameId;
            this.O0 = liveItemEntity2.speakLevel;
            this.q1 = UserInfoManager.getInstance().isInBanGroup();
            if (TextUtils.equals(this.I2.getUserId(), this.D2.userId)) {
                this.I2.setRole("1");
            }
            this.n1 = this.n2.isBanAll();
            this.m1 = this.I2.isSuperBanPost();
            G0();
            this.j1 = AppUtils.getNobilityTypeThresholdForHasPreventBanned();
            this.H2 = c(liveInitInfoEntity.guardDto);
            this.B2 = liveInitInfoEntity.formatMyselfEnterMessageEvent();
            int string2int = NumberUtils.string2int(this.n2.postIntervalTimes);
            if (string2int >= 0) {
                this.I0 = string2int;
            }
            j(this.n2.topic);
            this.N0.set(NumberUtils.string2long(this.n2.onlineUserCount));
            a4 a4Var = this.a0;
            if (a4Var != null) {
                a4Var.a(NumberUtils.string2int(this.H2.userGuardType));
                this.a0.b(AppUtils.getGradeSet10CharacterLimit());
                this.a0.c(this.I2.getRole());
                this.a0.d(this.I2.getExpGrade());
            }
            if (AppUtils.isNobilityUser()) {
                ((e.t.a.h.e.c1) this.mPresenter).n();
            }
            if (this.n2.isEnableHdLottery()) {
                LiveItemEntity liveItemEntity3 = this.n2;
                charSequence = "2";
                a(liveItemEntity3.liveDrawRecordId, liveItemEntity3.prizeName, liveItemEntity3.prizeNum, liveItemEntity3.liveDrawScope, liveItemEntity3.giftMarkId, liveItemEntity3.joinNum, liveItemEntity3.giftName, liveItemEntity3.giftPrice, liveItemEntity3.giftImg, NumberUtils.string2long(liveItemEntity3.liveDrawTimeRemain), this.n2.drawStatus);
            } else {
                charSequence = "2";
            }
            if (!this.N2 || TextUtils.equals(charSequence, this.s2) || z3) {
                this.R0 = this.n2.getDefPullStreamUrlStr();
                E1();
            }
            this.G2.pullStreamUrl = this.n2.getDefPullStreamUrlStr();
            L1();
            b(256, true);
            if (r0() && !e.t.a.i.h.e(str, this.p2)) {
                long string2long = NumberUtils.string2long(this.n2.anchorContribution, -1L);
                if (string2long != -1) {
                    long longValue = string2long + new Double(AppUtils.getFormatVirtualGold(this.r2)).longValue();
                    this.n2.anchorContribution = String.valueOf(longValue);
                }
            }
            this.f3162f.a(this.n2, this.D2, this.H2);
            if (z2 && p0()) {
                q1();
                X0();
                LivePayEnterView livePayEnterView = this.y;
                if (livePayEnterView != null) {
                    livePayEnterView.d();
                }
                if (this.v2) {
                    e.t.a.i.h.a(str, this.p2, String.valueOf(System.currentTimeMillis()));
                }
                showToast(R$string.fq_pay_live_ticket_verification_toast);
            }
            if (z3) {
                D1();
                this.V0 = AppUtils.formatLiveSocketUrl(this.n2.wsAddress, str, this.p2, this.I2.getUserId(), "2", this.t2);
                i0();
            } else if (!this.k1) {
                a(liveInitInfoEntity);
            }
        }
    }

    public final void c(boolean z2, String str, String str2) {
        if (!z2) {
            this.E1.remove(str);
            e.t.a.i.h.b(str, false);
            showToast(getString(R$string.fq_cancel_shielded, str2));
        } else if (!this.E1.contains(str)) {
            this.E1.add(str);
            e.t.a.i.h.b(str, true);
            showToast(getString(R$string.fq_shielded) + str2);
        }
        e.t.a.j.b.f fVar = this.Y1;
        if (fVar != null) {
            fVar.i(e.t.a.j.b.e.a(this.o2, str, z2));
        }
    }

    public final void b(String str) {
        this.o1 = true;
        this.W0 = str;
        if (this.a0 != null) {
            if (!this.n1 && !this.m1) {
                this.a0.b(e.t.a.i.i.b(this.W0));
            }
            W();
        }
    }

    public final void h(boolean z2) {
        if (z2) {
            showToast(R$string.fq_gift_res_update);
        }
        if (!this.a1) {
            this.a1 = true;
            ((e.t.a.h.e.c1) this.mPresenter).k();
        }
        a(new Runnable() { // from class: e.t.a.h.a.b.u1
            @Override // java.lang.Runnable
            public final void run() {
                SLLiveFragment.this.J0();
            }
        });
    }

    public /* synthetic */ void f(List list) {
        this.f3164h.a(list);
        a(10001, 1000L);
    }

    public /* synthetic */ void b(String str, String str2, int i3, boolean z2) {
        if (i3 == 3) {
            X();
            c(z2, str, str2);
        }
    }

    public /* synthetic */ void c(SocketMessageEvent.ResultData resultData, String str) {
        if (!resultData.isEnterGuardType() || !AppUtils.hasCar(resultData.carId)) {
            if (resultData.isEnterGuardType()) {
                this.r.a(resultData.guardType, GlideUtils.getGuardSVGADynamicEntity(this.mContext, resultData.avatar, resultData.userName, str, resultData.guardType));
            } else if (TextUtils.equals(this.I2.getUserId(), resultData.userId)) {
                this.Q1.set(false);
                this.r.a(resultData, true);
            } else if (resultData.isOnPlayCarAnim()) {
                this.Q1.set(false);
                this.r.a(resultData, true);
            } else {
                this.P1.set(true);
            }
        } else if (TextUtils.equals(this.I2.getUserId(), resultData.userId)) {
            this.r.a(resultData.guardType, GlideUtils.getGuardSVGADynamicEntity(this.mContext, resultData.avatar, resultData.userName, str, resultData.guardType));
            this.r.a(resultData, false);
            this.Q1.set(false);
        } else {
            this.r.a(resultData.guardType, GlideUtils.getGuardSVGADynamicEntity(this.mContext, resultData.avatar, resultData.userName, str, resultData.guardType));
            if (resultData.isOnPlayCarAnim()) {
                this.Q1.set(false);
                this.r.a(resultData, false);
            }
        }
    }

    public final void f(final String str) {
        e.t.a.i.u.a().a(this.mContext, 200L, TimeUnit.MILLISECONDS, new u.d() { // from class: e.t.a.h.a.b.z1
            @Override // e.t.a.i.u.d
            public final void a(long j3) {
                SLLiveFragment.this.a(str, j3);
            }
        });
    }

    public final void b(final String str, final String str2) {
        LiveActionBottomDialog.a("5", new LiveActionBottomDialog.b() { // from class: e.t.a.h.a.b.m2
            @Override // com.slzhibo.library.ui.view.dialog.LiveActionBottomDialog.b
            public final void a(int i3, boolean z2) {
                SLLiveFragment.this.d(str, str2, i3, z2);
            }
        }).show(getChildFragmentManager());
    }

    public final void b(boolean z2, String str, String str2) {
        e.t.a.j.b.f fVar = this.Y1;
        if (fVar != null) {
            fVar.d(e.t.a.j.b.e.a(this.o2, str, str2, z2));
        }
    }

    public void b(String str, int i3) {
        if (TextUtils.equals(this.I2.getUserId(), this.E2)) {
            this.I2.setRole("1");
            a4 a4Var = this.a0;
            if (a4Var != null) {
                a4Var.c(this.I2.getRole());
            }
        }
        if (AppUtils.isAudience(this.I2.getRole())) {
            if (AppUtils.isGuardUser(NumberUtils.string2int(this.H2.userGuardType)) || AppUtils.isNobilityUser() || NumberUtils.string2int(this.O0) <= NumberUtils.string2int(this.I2.getExpGrade())) {
                if (!AppUtils.isNobilityUser()) {
                    this.J0.incrementAndGet();
                    if (this.I0 == 0) {
                        this.J0.getAndSet(2);
                    } else {
                        if (this.J0.get() == 3) {
                            j(this.I0 * 3);
                        }
                        if (this.J0.get() > 3) {
                            ChatTipDialog.a(String.format(getString(R$string.fq_text_CD), Long.valueOf(this.K0))).show(getChildFragmentManager(), "CD");
                            return;
                        }
                    }
                }
                if (TextUtils.equals(str, this.U0)) {
                    ChatTipDialog.a(getString(R$string.fq_text_same_content)).show(getChildFragmentManager(), "same_content");
                    return;
                }
                this.U0 = str;
            } else {
                ChatTipDialog.a(getString(R$string.fq_banned_speak_level_tip, this.O0), true).show(getChildFragmentManager(), "speakLevel");
                return;
            }
        }
        if (this.q1) {
            final ChatEntity chatEntity = new ChatEntity();
            chatEntity.setMsgSendName(UserInfoManager.getInstance().getUserNickname());
            chatEntity.setMsgText(str);
            chatEntity.setMsgType(3);
            chatEntity.setSex(UserInfoManager.getInstance().getUserSex());
            chatEntity.setRole(this.I2.getRole());
            chatEntity.setUserRole(this.I2.getUserRole());
            chatEntity.setUid(this.I2.getUserId());
            chatEntity.setUserAvatar(UserInfoManager.getInstance().getAvatar());
            chatEntity.setExpGrade(this.I2.getExpGrade());
            chatEntity.setGuardType(NumberUtils.string2int(this.H2.userGuardType));
            chatEntity.setWeekStar(this.K2);
            chatEntity.setDanmuType(i3);
            chatEntity.setNobilityType(this.J2);
            chatEntity.setMarkUrls(this.I2.getMarkUrls());
            this.f3164h.a(chatEntity);
            if (i3 == 1 || i3 == 2) {
                b(new Runnable() { // from class: e.t.a.h.a.b.b0
                    @Override // java.lang.Runnable
                    public final void run() {
                        SLLiveFragment.this.e(chatEntity);
                    }
                });
                return;
            }
            return;
        }
        e.t.a.j.b.f fVar = this.Y1;
        if (fVar != null) {
            fVar.b(e.t.a.j.b.e.a(str, i3));
        }
    }

    public final void e(SocketMessageEvent.ResultData resultData) {
        final ChatEntity chatEntity = new ChatEntity();
        chatEntity.setMsgText(resultData.content);
        chatEntity.setPropId(resultData.gameId);
        chatEntity.setMsgType(16);
        a(new Runnable() { // from class: e.t.a.h.a.b.u2
            @Override // java.lang.Runnable
            public final void run() {
                SLLiveFragment.this.c(chatEntity);
            }
        });
    }

    public /* synthetic */ void e(String str) {
        j(str);
        ChatEntity chatEntity = new ChatEntity();
        chatEntity.setMsgType(8);
        chatEntity.setMsgText(str);
        this.f3164h.a(chatEntity);
    }

    public /* synthetic */ void e(View view) {
        H1();
    }

    public /* synthetic */ void d(ChatEntity chatEntity) {
        this.f3164h.a(chatEntity);
    }

    public /* synthetic */ void e(ChatEntity chatEntity) {
        this.f3162f.a(chatEntity);
    }

    public final GuardItemEntity c(GuardItemEntity guardItemEntity) {
        if (guardItemEntity == null) {
            GuardItemEntity guardItemEntity2 = new GuardItemEntity();
            AnchorEntity anchorEntity = this.D2;
            guardItemEntity2.anchorId = anchorEntity.userId;
            guardItemEntity2.anchorName = anchorEntity.nickname;
            guardItemEntity2.expGrade = this.I2.getExpGrade();
            guardItemEntity2.anchorGuardCount = this.n2.anchorGuardCount;
            guardItemEntity2.liveCount = this.p2;
            return guardItemEntity2;
        }
        AnchorEntity anchorEntity2 = this.D2;
        guardItemEntity.anchorId = anchorEntity2.userId;
        guardItemEntity.anchorName = anchorEntity2.nickname;
        guardItemEntity.expGrade = this.I2.getExpGrade();
        guardItemEntity.anchorGuardCount = this.n2.anchorGuardCount;
        guardItemEntity.liveCount = this.p2;
        return guardItemEntity;
    }

    public final void d(SocketMessageEvent.ResultData resultData) {
        this.n1 = resultData.isBanAll();
        a(new Runnable() { // from class: e.t.a.h.a.b.f1
            @Override // java.lang.Runnable
            public final void run() {
                SLLiveFragment.this.x0();
            }
        });
        a(resultData, getString(this.n1 ? R$string.fq_text_input_banned_hint : R$string.fq_anchor_cancel_banned), 5);
    }

    public /* synthetic */ void e(boolean z2) {
        C1();
        dismissDialogFragment(this.u0);
        this.u0 = null;
        this.u.c();
        if (z2) {
            ((e.t.a.h.e.c1) this.mPresenter).c(this.o2, this.p2);
        }
    }

    public final void d(boolean z2, final String str, final String str2) {
        LiveActionBottomDialog.a("2", z2, new LiveActionBottomDialog.b() { // from class: e.t.a.h.a.b.y0
            @Override // com.slzhibo.library.ui.view.dialog.LiveActionBottomDialog.b
            public final void a(int i3, boolean z3) {
                SLLiveFragment.this.b(str, str2, i3, z3);
            }
        }).show(getChildFragmentManager());
    }

    public /* synthetic */ void d(String str, String str2, int i3, boolean z2) {
        e.t.a.j.b.f fVar;
        X();
        if (i3 == 2) {
            e.t.a.j.b.f fVar2 = this.Y1;
            if (fVar2 != null) {
                fVar2.j(e.t.a.j.b.e.b(this.o2, str, str2));
            }
        } else if (i3 == 4 && (fVar = this.Y1) != null) {
            fVar.k(e.t.a.j.b.e.b(this.o2, this.p2, str, str2, String.valueOf(this.S2)));
        }
    }

    public final void d(final GuardItemEntity guardItemEntity) {
        this.H2 = guardItemEntity;
        this.d0 = GuardListDialog.a(2, guardItemEntity, new View.OnClickListener() { // from class: e.t.a.h.a.b.t2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SLLiveFragment.this.a(guardItemEntity, view);
            }
        });
        this.d0.show(getChildFragmentManager());
    }

    public final void c(boolean z2) {
        PrivateMsgDialog privateMsgDialog = this.i0;
        if (privateMsgDialog != null && privateMsgDialog.isAdded()) {
            this.i0.d(z2);
        }
    }

    public final void c(BannerEntity bannerEntity) {
        this.k0 = WebViewDialog.a(bannerEntity.name, bannerEntity.url);
        this.k0.show(getChildFragmentManager());
    }

    public final void d(final boolean z2) {
        a(new Runnable() { // from class: e.t.a.h.a.b.l
            @Override // java.lang.Runnable
            public final void run() {
                SLLiveFragment.this.e(z2);
            }
        });
    }

    public /* synthetic */ void d(View view) {
        R0();
    }

    public final void c(YYLinkApplyEntity yYLinkApplyEntity) {
        if (yYLinkApplyEntity != null) {
            q1 q1Var = new q1();
            if (this.w0 == null) {
                this.w0 = YYLinkActionMenuDialog.a(this.o2, String.valueOf(this.p2), yYLinkApplyEntity, q1Var);
                this.w0.show(getChildFragmentManager());
                return;
            }
            this.v1 = new Bundle();
            this.v1.putString(ConstantUtils.RESULT_ID, this.o2);
            this.v1.putString(ConstantUtils.RESULT_COUNT, String.valueOf(this.p2));
            this.v1.putParcelable(ConstantUtils.RESULT_ITEM, yYLinkApplyEntity);
            this.w0.setArguments(this.v1);
            this.w0.a(q1Var);
            showDialogFragment(this.w0);
        }
    }

    public /* synthetic */ void b(SocketMessageEvent.ResultData resultData, String str) {
        if (!TextUtils.isEmpty(resultData.userId) || AppUtils.isChatEnterMsg(resultData.role, resultData.guardType, resultData.carId, resultData.nobilityType)) {
            e0(resultData);
            ChatEntity chatEntity = new ChatEntity();
            chatEntity.setMsgType(0);
            chatEntity.setMsgSendName(resultData.userName);
            chatEntity.setExpGrade(str);
            chatEntity.setRole(resultData.role);
            chatEntity.setUserRole(resultData.userRole);
            chatEntity.setGuardType(NumberUtils.string2int(resultData.guardType));
            chatEntity.setMsgText(getString(R$string.fq_live_join_notify_nobility));
            chatEntity.setUserAvatar(resultData.avatar);
            chatEntity.setUid(resultData.userId);
            chatEntity.setSex(resultData.sex);
            chatEntity.setCarIcon(resultData.carIcon);
            chatEntity.setNobilityType(resultData.nobilityType);
            chatEntity.setWeekStar(resultData.isWeekStar);
            chatEntity.setOpenId(resultData.openId);
            chatEntity.setAppId(resultData.appId);
            chatEntity.setMarkUrls(resultData.markUrls);
            this.f3164h.a(chatEntity);
        } else {
            this.f3164h.setUserGradeInfo(str, resultData.userName);
        }
        this.N1.set(true);
        ConcurrentLinkedQueue<SocketMessageEvent.ResultData> concurrentLinkedQueue = this.B1;
        if (concurrentLinkedQueue != null && !concurrentLinkedQueue.isEmpty()) {
            a(10002, 1000L);
        }
    }

    public final void b(Runnable runnable) {
        synchronized (this.Z2) {
            if (!(this.Z1 == null || runnable == null)) {
                this.Z1.post(runnable);
            }
        }
    }

    @Override // e.t.a.h.f.g.u0
    public void a(int i3, String str) {
        LivePayEnterView livePayEnterView;
        if (!AppUtils.isTokenInvalidErrorCode(i3)) {
            if (AppUtils.isNoEnterLivePermissionErrorCode(i3)) {
                g(str);
            } else if (i3 == 200164 || i3 == 300004 || i3 == 200157 || i3 == 200171 || i3 == 200169 || i3 == 200165) {
                R0();
            } else if (AppUtils.isKickOutErrorCode(i3)) {
                w1();
                R0();
            } else if (i3 == 300006) {
                if (r0() && (livePayEnterView = this.y) != null) {
                    livePayEnterView.e();
                }
                AppUtils.onRechargeListener(this.mContext);
            } else if (i3 == 200166) {
                this.p2 = "";
                ((e.t.a.h.e.c1) this.mPresenter).a(this.o2, true);
            } else {
                this.Q0 = true;
                b(258, true);
                B1();
                showToast(R$string.fq_live_room_loading_fail_tips);
                v1();
            }
        }
    }

    public final void b(AnchorEntity anchorEntity) {
        if (this.f0 == null) {
            this.f0 = GiftWallDialog.b(anchorEntity);
            this.f0.show(getChildFragmentManager());
            return;
        }
        this.v1 = new Bundle();
        this.v1.putParcelable(ConstantUtils.RESULT_ITEM, anchorEntity);
        this.f0.setArguments(this.v1);
        showDialogFragment(this.f0);
    }

    public final boolean b(BaseRxDialogFragment baseRxDialogFragment) {
        return baseRxDialogFragment != null && baseRxDialogFragment.isResumed();
    }

    public final void b(BannerEntity bannerEntity) {
        if (bannerEntity != null) {
            if (bannerEntity.isLiveSDKCallback()) {
                AppUtils.onCustomAdBannerClickListener(this.mContext, bannerEntity.url);
            } else if (bannerEntity.isGameComponents()) {
                ComponentsEntity localCacheComponentsById = CacheUtils.getLocalCacheComponentsById(bannerEntity.componentId);
                if (localCacheComponentsById == null || !localCacheComponentsById.isCacheLotteryComponents()) {
                    a(true, localCacheComponentsById);
                } else {
                    n1();
                }
            } else if (bannerEntity.isJumpLiveRoom()) {
                i(bannerEntity.url);
            } else if (!bannerEntity.isJumpWebUrl()) {
            } else {
                if (bannerEntity.isJumpCustomUrl()) {
                    AppUtils.onSysWebView(this.mContext, bannerEntity.url);
                } else {
                    c(bannerEntity);
                }
            }
        }
    }

    @Override // e.t.a.h.f.g.u0
    public void a(CheckTicketEntity checkTicketEntity) {
        if (checkTicketEntity == null) {
            showToast(R$string.fq_room_info_fail);
            R0();
            return;
        }
        this.q2 = checkTicketEntity.chargeType;
        this.r2 = checkTicketEntity.getPayLivePrice();
        LiveEntity liveEntity = this.G2;
        liveEntity.chargeType = this.q2;
        liveEntity.ticketPrice = this.r2;
        liveEntity.isPrivateAnchor = checkTicketEntity.isPrivateAnchor;
        liveEntity.privateAnchorPrice = checkTicketEntity.privateAnchorPrice;
        liveEntity.appId = checkTicketEntity.anchorAppId;
        liveEntity.pullStreamUrl = checkTicketEntity.pullStreamUrl;
        liveEntity.liveStatus = checkTicketEntity.liveStatus;
        liveEntity.avatar = checkTicketEntity.avatar;
        liveEntity.liveCoverUrl = checkTicketEntity.getLiveCoverUrl();
        if (TextUtils.equals("2", this.s2)) {
            e1();
            L1();
        }
        if (!checkTicketEntity.isNeedBuyTicket()) {
            if (this.G2.isPayLiveTicket()) {
                this.u2 = s0();
                this.v2 = false;
                this.q2 = this.G2.chargeType;
            }
            d1();
        } else if (this.G2.isTimePayLive()) {
            showToast(R$string.fq_pay_time_live_toast);
            R0();
        } else if (e.t.a.i.h.e(this.o2, this.p2)) {
            a(false, true, false);
        } else {
            LivePayEnterView livePayEnterView = this.y;
            if (livePayEnterView != null) {
                livePayEnterView.f();
            } else {
                a(this.q2, this.r2, checkTicketEntity.startTotalTime, checkTicketEntity.historyLiveEvaluation, checkTicketEntity.payLiveCount, checkTicketEntity.predictTicketEnd);
            }
        }
    }

    public final void b(int i3, boolean z2) {
        int i4 = 0;
        this.q.setVisibility(z2 ? 0 : 4);
        this.k.setVisibility(i3 == 256 ? 0 : 4);
        this.C.setVisibility(i3 == 256 ? 0 : 4);
        LivePayEnterView livePayEnterView = this.y;
        if (livePayEnterView != null) {
            livePayEnterView.setVisibility(i3 == 259 ? 0 : 4);
        }
        LiveEndInfoView liveEndInfoView = this.f3161e;
        if (liveEndInfoView != null) {
            if (i3 != 257) {
                i4 = 4;
            }
            liveEndInfoView.setVisibility(i4);
        }
    }

    public /* synthetic */ void b(long j3) {
        if (!e.t.a.i.s.c()) {
            showToast(R$string.fq_text_no_network);
        }
    }

    public final void b(YYLinkApplyEntity yYLinkApplyEntity) {
        this.T2.set(NumberUtils.string2int(yYLinkApplyEntity.surplusNum) - 1);
        if (this.J == null) {
            this.J = new YYLikeSeatView(this.mContext);
            this.J.setListener(new c2());
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
            layoutParams.gravity = 81;
            layoutParams.leftMargin = 20;
            layoutParams.rightMargin = 20;
            layoutParams.bottomMargin = 50;
            this.f3158b.addView(this.J, layoutParams);
        }
        this.J.a(false);
        this.J.setLikeCount(String.valueOf(this.T2.get()));
        this.J.setTargetName(yYLinkApplyEntity.userName);
        this.J.setUserId(yYLinkApplyEntity.userId);
        this.J.setVisibility(0);
        this.J.d();
    }

    public final void a(LiveInitInfoEntity liveInitInfoEntity) {
        M0();
        if (p0() || this.k1) {
            this.k2 = System.currentTimeMillis();
            e.t.a.i.o.a("LeaveRoom", new j(), 60000L, 10000L);
            if (p0() && !TextUtils.equals(this.I2.getUserId(), this.D2.userId) && this.E0) {
                this.E0 = false;
                j0();
            }
            c0();
        } else {
            LiveEndEntity liveEndEntity = liveInitInfoEntity.lastLiveData;
            if (liveEndEntity == null) {
                liveEndEntity = new LiveEndEntity();
            }
            this.C2 = liveEndEntity;
            LiveEndEntity liveEndEntity2 = this.C2;
            AnchorEntity anchorEntity = this.D2;
            liveEndEntity2.liveId = anchorEntity.liveId;
            liveEndEntity2.userId = anchorEntity.userId;
            liveEndEntity2.avatar = anchorEntity.avatar;
            liveEndEntity2.sex = anchorEntity.sex;
            liveEndEntity2.nickname = anchorEntity.nickname;
            liveEndEntity2.expGrade = anchorEntity.expGrade;
            b0();
        }
        e.t.a.i.o.a(this.D2, this.o2, this.I2.expGrade, this.O2);
        WatchRecordEntity watchRecordEntity = new WatchRecordEntity();
        watchRecordEntity.userId = this.I2.getUserId();
        AnchorEntity anchorEntity2 = this.D2;
        watchRecordEntity.liveId = anchorEntity2.liveId;
        watchRecordEntity.coverUrl = anchorEntity2.liveCoverUrl;
        watchRecordEntity.label = anchorEntity2.tag;
        watchRecordEntity.title = this.n2.topic;
        watchRecordEntity.anchorNickname = anchorEntity2.nickname;
        watchRecordEntity.liveTime = System.currentTimeMillis();
        e.t.a.i.h.a(watchRecordEntity);
    }

    public final void a(View view) {
        int i3 = 0;
        try {
            this.mImmersionBar = ImmersionBar.with(this.mActivity);
            this.mImmersionBar.transparentStatusBar().statusBarView(view.findViewById(R$id.title_top_view)).statusBarDarkFont(false).init();
        } catch (Exception unused) {
        }
        this.f3158b = (FrameLayout) view.findViewById(R$id.rl_play_root);
        this.f3159c = (RelativeLayout) view.findViewById(R$id.rl_live_bg);
        this.n = (ImageView) view.findViewById(R$id.iv_private_message);
        this.o = (TextView) view.findViewById(R$id.iv_input);
        this.f3162f = (LivePusherInfoView) view.findViewById(R$id.ll_pusher_info);
        this.k = (RelativeLayout) view.findViewById(R$id.rl_control_layout);
        this.l = (ImageView) view.findViewById(R$id.iv_anchor_cover);
        this.f3163g = (LiveLoadingView) view.findViewById(R$id.live_loading_view);
        this.f3160d = (ViewStub) view.findViewById(R$id.live_end_view);
        this.r = (LiveAnimationView) view.findViewById(R$id.live_anim_view);
        this.f3164h = (LiveChatMsgView) view.findViewById(R$id.live_chat_msg_view);
        this.p = view.findViewById(R$id.iv_gift);
        this.q = (ImageView) view.findViewById(R$id.iv_closed);
        this.f3165i = (ViewStub) view.findViewById(R$id.live_guide_view);
        this.t = (ComponentsView) view.findViewById(R$id.iv_components);
        this.u = (LiveAdBannerBottomView) view.findViewById(R$id.live_bottom_banner_view);
        this.w = (ComponentsView) view.findViewById(R$id.iv_recommend_components);
        this.s = (GiftBoxView) this.f3162f.findViewById(R$id.gift_box_view);
        this.x = (ViewStub) view.findViewById(R$id.pay_enter_view);
        this.z = (ViewStub) view.findViewById(R$id.fq_pk_info_view);
        this.B = view.findViewById(R$id.title_top_view);
        this.C = (RelativeLayout) view.findViewById(R$id.rl_watermark_shadow_bg);
        this.D = (TextView) view.findViewById(R$id.tv_watermark_title);
        this.E = (TextView) view.findViewById(R$id.tv_watermark_room);
        this.F = (TextView) view.findViewById(R$id.tv_watermark_url);
        this.G = (ImageView) view.findViewById(R$id.iv_watermark_logo);
        this.I = (ImageView) view.findViewById(R$id.iv_yy_link);
        this.K = (ImageView) view.findViewById(R$id.iv_link_cover);
        this.H = (YYLinkSeatListView) this.f3162f.findViewById(R$id.seat_list_view);
        this.M = (ViewStub) view.findViewById(R$id.vs_ly_control_view);
        this.O = (ViewStub) view.findViewById(R$id.vs_ly_command_view);
        this.m = new e.t.a.i.d0(this.mContext, this.k);
        this.Q = new LoadingDialog(this.mContext);
        ComponentsView componentsView = this.t;
        if (!AppUtils.isEnableComponents()) {
            i3 = 8;
        }
        componentsView.setVisibility(i3);
        this.t.a(R$drawable.fq_ic_live_game);
        if (AppUtils.isEnablePrivateMsg() || AppUtils.isEnableQMInteract()) {
            this.v = new QBadgeView(this.mContext);
            this.v.a(this.n).a(-1).a(1.0f, true).a(true).b(8388661).c(ContextCompat.getColor(this.mContext, R$color.fq_colorRed)).a(-1, 1.0f, true);
            K1();
        }
        this.a0 = new a4(this.mActivity, this);
        this.R = TransDialog.a(new View.OnClickListener() { // from class: e.t.a.h.a.b.i0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                SLLiveFragment.this.c(view2);
            }
        });
        this.l0 = new u3(this.mContext, new u());
        this.n0 = new z3(this.mContext, R$style.fq_GeneralDialogStyle, new v());
    }

    public /* synthetic */ void a(Object obj) {
        l1();
    }

    public /* synthetic */ void a(DialogInterface dialogInterface) {
        g(false);
    }

    @Override // e.t.a.h.f.g.u0
    public void a() {
        h.a.a.c.d().b(new AttentionEvent());
        h.a.a.c.d().b(new LiveTopAttentionEvent());
    }

    @Override // e.t.a.h.f.g.u0
    public void a(MyAccountEntity myAccountEntity) {
        if (myAccountEntity == null) {
            this.b1 = true;
            return;
        }
        this.b1 = false;
        if (!TextUtils.isEmpty(myAccountEntity.getAccountBalance())) {
            if (this.Z != null) {
                this.L0 = NumberUtils.string2Double(myAccountEntity.getAccountBalance());
                this.Z.b(this.L0);
            }
            if (this.b0 != null) {
                this.L0 = NumberUtils.string2Double(myAccountEntity.getAccountBalance());
                this.b0.a(this.L0);
            }
        }
        if (!TextUtils.isEmpty(myAccountEntity.score) && this.Z != null) {
            this.M0 = NumberUtils.string2Double(myAccountEntity.score);
            this.Z.c(NumberUtils.string2Double(myAccountEntity.score));
        }
    }

    @Override // e.t.a.h.f.g.u0
    public void a(OnLineUsersEntity onLineUsersEntity) {
        if (!(onLineUsersEntity == null || onLineUsersEntity.getUserEntityList() == null)) {
            this.f3162f.a(onLineUsersEntity.getUserEntityList());
        }
        this.f3162f.b(onLineUsersEntity.vipCount);
    }

    @Override // e.t.a.h.f.g.u0
    public void a(GuardItemEntity guardItemEntity) {
        LivePusherInfoView livePusherInfoView = this.f3162f;
        if (livePusherInfoView != null) {
            livePusherInfoView.a(guardItemEntity);
        }
    }

    @Override // e.t.a.h.f.g.u0
    public void a(long j3) {
        this.N0.set(j3);
        this.f3162f.setLivePopularityCount(this.N0.get());
    }

    @Override // e.t.a.h.f.g.u0
    public void a(TrumpetStatusEntity trumpetStatusEntity) {
        this.i2 = trumpetStatusEntity.isEnable();
        this.j2.set(trumpetStatusEntity.count);
        a4 a4Var = this.a0;
        if (a4Var != null) {
            a4Var.a(trumpetStatusEntity.isEnable(), trumpetStatusEntity.count);
        }
    }

    @Override // e.t.a.h.f.g.u0
    public void a(PropConfigEntity propConfigEntity) {
        ComposeSuccessDialog a3 = ComposeSuccessDialog.a(propConfigEntity.propUrl);
        a3.show(getChildFragmentManager());
        a3.setOnDismissListener(new BaseRxDialogFragment.a() { // from class: e.t.a.h.a.b.f2
            @Override // com.slzhibo.library.ui.view.dialog.base.BaseRxDialogFragment.a
            public final void a(BaseRxDialogFragment baseRxDialogFragment) {
                SLLiveFragment.this.d(baseRxDialogFragment);
            }
        });
    }

    @Override // e.t.a.h.f.g.u0
    public void a(BoomStatusEntity boomStatusEntity) {
        LotteryBoomDetailEntity lotteryBoomDetailEntity = boomStatusEntity.rich;
        LotteryBoomDetailEntity lotteryBoomDetailEntity2 = boomStatusEntity.normal;
        if (lotteryBoomDetailEntity != null && lotteryBoomDetailEntity.boomStatus > -1) {
            a(lotteryBoomDetailEntity.boomPropUrl, lotteryBoomDetailEntity.boomMultiple, lotteryBoomDetailEntity.boomRemainTime, lotteryBoomDetailEntity.boomTotalTime, 20);
        } else if (lotteryBoomDetailEntity2 == null || lotteryBoomDetailEntity2.boomStatus <= -1) {
            T0();
        } else {
            a(lotteryBoomDetailEntity2.boomPropUrl, lotteryBoomDetailEntity2.boomMultiple, lotteryBoomDetailEntity2.boomRemainTime, lotteryBoomDetailEntity2.boomTotalTime, 1);
        }
    }

    @Override // e.t.a.h.f.g.u0
    public void a(boolean z2, boolean z3, PKRecordEntity pKRecordEntity) {
        if (z2) {
            a(pKRecordEntity.anchorALiveId, pKRecordEntity.anchorAFP, pKRecordEntity.anchorAPopularity, pKRecordEntity.anchorAAssists, pKRecordEntity.anchorBLiveId, pKRecordEntity.anchorBFP, pKRecordEntity.anchorBPopularity, pKRecordEntity.anchorBAssists, z3);
        } else {
            a(pKRecordEntity.anchorALiveId, pKRecordEntity.anchorAFP, pKRecordEntity.anchorAPopularity, pKRecordEntity.anchorAAssists, pKRecordEntity.anchorBLiveId, pKRecordEntity.anchorBFP, pKRecordEntity.anchorBPopularity, pKRecordEntity.anchorBAssists);
        }
    }

    @Override // e.t.a.h.f.g.u0
    public void a(String str, List<BannerEntity> list) {
        LivePusherInfoView livePusherInfoView;
        LiveAdBannerBottomView liveAdBannerBottomView;
        LivePusherInfoView livePusherInfoView2;
        AnchorEntity anchorEntity = this.D2;
        String str2 = anchorEntity == null ? "" : anchorEntity.openId;
        if (TextUtils.equals(str, "2") && (livePusherInfoView2 = this.f3162f) != null) {
            livePusherInfoView2.a(this.F2, str2, list);
        }
        if (TextUtils.equals(str, "7") && (liveAdBannerBottomView = this.u) != null) {
            liveAdBannerBottomView.a(this.F2, str2, list);
        }
        if (TextUtils.equals(str, "3") && (livePusherInfoView = this.f3162f) != null) {
            livePusherInfoView.b(this.F2, str2, list);
        }
    }

    @Override // e.t.a.h.f.g.u0
    public void a(BannerEntity bannerEntity) {
        if (!TextUtils.isEmpty(bannerEntity.content)) {
            ChatEntity chatEntity = new ChatEntity();
            chatEntity.setMsgType(10);
            chatEntity.setMsgText(bannerEntity.content);
            this.f3164h.a(chatEntity);
        }
    }

    public /* synthetic */ void a(Long l3) throws Exception {
        if (this.b2 != null && this.g2.b() != null) {
            this.g2.b().c();
        }
    }

    @Override // com.slzhibo.library.ui.view.gift.GiftFrameLayout.f
    public void a(e.t.a.h.f.d.d dVar) {
        if (this.I2 != null && TextUtils.equals(dVar.n(), this.I2.getUserId())) {
            if (dVar.x) {
                this.x1.get(dVar.d()).countDownStartTime = System.currentTimeMillis();
                return;
            }
            this.w1.get(dVar.d()).countDownStartTime = System.currentTimeMillis();
        }
    }

    @Override // e.t.a.j.a.a
    public void a(GiftItemEntity giftItemEntity) {
        this.T0 = giftItemEntity.userId;
        c(giftItemEntity);
    }

    public final void a(BackpackItemEntity backpackItemEntity, boolean z2) {
        if (!e.t.a.i.s.c() || t0()) {
            showToast(R$string.fq_text_no_network_send_prop);
        } else if (backpackItemEntity == null) {
            showToast(R$string.fq_please_choose_prop);
        } else {
            GiftBackpackDialog giftBackpackDialog = this.Z;
            if (giftBackpackDialog != null && giftBackpackDialog.isResumed()) {
                this.Z.h(z2);
            }
            e.t.a.j.b.f fVar = this.Y1;
            if (fVar != null) {
                fVar.h(e.t.a.j.b.e.a("1", backpackItemEntity.id, this.p2));
            }
        }
    }

    public final void a(GiftDownloadItemEntity giftDownloadItemEntity) {
        if (giftDownloadItemEntity != null) {
            GiftItemEntity b3 = e.t.a.f.k.g().b(giftDownloadItemEntity);
            if (!e.t.a.i.s.c()) {
                showToast(R$string.fq_text_no_network_send_gift);
            } else if (t0()) {
                showToast(R$string.fq_text_network_error_send_gift);
            } else if (b3 == null) {
                showToast(R$string.fq_please_choose_gift);
            } else if (this.b1) {
                showToast(R$string.fq_userover_loading_fail);
                this.Z.b(R$string.fq_userover_loading);
                ((e.t.a.h.e.c1) this.mPresenter).o();
            } else if (!b(b3)) {
                dismissDialogFragment(this.Z);
                if (!b3.isScoreGift()) {
                    AppUtils.onRechargeListener(this.mContext);
                    e.t.a.i.o.d(getString(R$string.fq_gift_recharge_entrance));
                } else if (AppUtils.isEnableScore()) {
                    AppUtils.onScoreListener(this.mContext);
                } else {
                    showToast(R$string.fq_score_not_enough_tips);
                }
            } else if (!e.t.a.f.k.g().a(b3)) {
                h(true);
            } else {
                GiftBackpackDialog giftBackpackDialog = this.Z;
                if (giftBackpackDialog != null && giftBackpackDialog.isResumed()) {
                    this.Z.h(false);
                }
                String a3 = NetworkUtils.a(true);
                b3.userId = this.I2.getUserId();
                b3.avatar = UserInfoManager.getInstance().getAvatar();
                b3.role = this.I2.getRole();
                b3.anchorId = this.E2;
                b3.anchorName = this.D2.nickname;
                b3.liveId = this.o2;
                b3.expGrade = this.I2.getExpGrade();
                b3.liveCount = this.p2;
                if (TextUtils.isEmpty(a3)) {
                    a3 = "172.19.24.10";
                }
                b3.clientIp = a3;
                b3.guardType = NumberUtils.string2int(this.H2.userGuardType);
                if (b3.isScoreGift()) {
                    this.M0 -= NumberUtils.mul(this.Z.r(), NumberUtils.string2Double(b3.price));
                    if (this.M0 < 0.0d) {
                        this.M0 = 0.0d;
                    }
                    this.Z.c(this.M0);
                } else {
                    this.L0 -= NumberUtils.mul(this.Z.r(), NumberUtils.string2Double(b3.price));
                    if (this.L0 < 0.0d) {
                        this.L0 = 0.0d;
                    }
                    this.Z.b(this.L0);
                }
                e.t.a.j.b.f fVar = this.Y1;
                if (fVar != null) {
                    fVar.e(e.t.a.j.b.e.a(b3));
                }
            }
        }
    }

    public /* synthetic */ void a(e.t.a.h.f.d.d dVar, GiftItemEntity giftItemEntity) {
        this.r.a(dVar, giftItemEntity);
    }

    @Override // e.t.a.h.f.g.u0
    public void a(WSAddressEntity wSAddressEntity) {
        this.V0 = AppUtils.formatLiveSocketUrl(wSAddressEntity.wsAddress, this.o2, this.p2, this.I2.getUserId(), "2", wSAddressEntity.k);
        e.t.a.j.b.f fVar = this.Y1;
        if (fVar != null) {
            fVar.b(this.V0);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:357:0x06a4, code lost:
        if (r1.equals("1") != false) goto L_0x06a8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:377:0x071c, code lost:
        if (r1.equals("recommend") != false) goto L_0x0734;
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:360:0x06aa  */
    /* JADX WARN: Removed duplicated region for block: B:364:0x06c3  */
    @Override // e.t.a.j.a.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(SocketMessageEvent r17) {
        /*
            Method dump skipped, instructions count: 2570
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.ui.activity.live.SLLiveFragment.a(com.slzhibo.library.model.SocketMessageEvent):void");
    }

    public /* synthetic */ void a(SocketMessageEvent.ResultData resultData, String str) {
        a(resultData, str, 3);
    }

    public /* synthetic */ void a(boolean z2, SocketMessageEvent.ResultData resultData) {
        if (z2) {
            b(resultData.duration);
        } else {
            v();
        }
    }

    public final void a(UserEntity userEntity) {
        if (TextUtils.equals(userEntity.getUserId(), this.I2.getUserId())) {
            a(userEntity, false);
        } else if (TextUtils.equals(userEntity.getUserId(), this.E2)) {
            if (!this.Z0) {
                ((e.t.a.h.e.c1) this.mPresenter).b(userEntity.getUserId());
                this.Z0 = true;
            }
        } else if (userEntity.isRankHideBoolean()) {
            NobilityOpenTipsDialog.a(13, new View.OnClickListener() { // from class: e.t.a.h.a.b.f0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    SLLiveFragment.this.h(view);
                }
            }).show(getChildFragmentManager());
        } else {
            a(userEntity, true);
        }
    }

    public final void a(UserEntity userEntity, boolean z2) {
        userEntity.getAvatar();
        String name = TextUtils.isEmpty(userEntity.getName()) ? userEntity.nickname : userEntity.getName();
        String userId = userEntity.getUserId();
        String sex = userEntity.getSex();
        String signature = userEntity.getSignature();
        String expGrade = userEntity.getExpGrade();
        int guardType = userEntity.getGuardType();
        String role = userEntity.getRole();
        int nobilityType = userEntity.getNobilityType();
        boolean contains = this.E1.contains(userId);
        boolean isHouseManager = AppUtils.isHouseManager(role);
        boolean isYearGuard = AppUtils.isYearGuard(guardType);
        boolean z3 = (!isHouseManager || !AppUtils.isAudience(this.I2.getRole())) ? z2 : false;
        if (AppUtils.isHouseSuperManager(role)) {
            this.T = UserSuperAvatarDialog.a(userId, name, sex, signature, expGrade, guardType);
            this.T.show(getChildFragmentManager());
        } else if (AppUtils.isNobilityUser(nobilityType)) {
            this.u1 = new l2(userId, name, 1, isHouseManager, contains, isYearGuard, AppUtils.cannotBannedNobility(nobilityType, this.j1));
            if (this.V == null) {
                this.V = UserNobilityAvatarDialog.a(userEntity, z3, this.u1);
                this.V.show(getChildFragmentManager());
                return;
            }
            this.v1 = new Bundle();
            this.v1.putBoolean(ConstantUtils.BUNDLE_VALUE_MANAGER, z3);
            this.v1.putBoolean(ConstantUtils.BUNDLE_VALUE_IMPRESSION, false);
            this.v1.putBoolean(ConstantUtils.BUNDLE_VALUE_REPORT, false);
            this.v1.putParcelable(ConstantUtils.RESULT_ITEM, AppUtils.formatAnchorEntity(userEntity));
            this.V.setArguments(this.v1);
            this.V.a(this.u1);
            showDialogFragment(this.V);
        } else if (AppUtils.isGuardUser(guardType)) {
            this.u1 = new l2(userId, name, 2, isHouseManager, contains, isYearGuard, false);
            if (this.U == null) {
                this.U = UserGuardAvatarDialog.a(userEntity, z3, this.u1);
                this.U.show(getChildFragmentManager());
                return;
            }
            this.v1 = new Bundle();
            this.v1.putBoolean(ConstantUtils.BUNDLE_VALUE_MANAGER, z3);
            this.v1.putParcelable(ConstantUtils.RESULT_ITEM, AppUtils.formatAnchorEntity(userEntity));
            this.U.setArguments(this.v1);
            this.U.a(this.u1);
            showDialogFragment(this.U);
        } else {
            this.u1 = new l2(userId, name, 3, isHouseManager, contains, isYearGuard, false);
            if (this.S == null) {
                this.u1 = new l2(userId, name, 3, isHouseManager, contains, isYearGuard, false);
                this.S = UserNormalAvatarDialog.a(userEntity, z3, this.u1);
                this.S.show(getChildFragmentManager());
                return;
            }
            this.v1 = new Bundle();
            this.v1.putBoolean(ConstantUtils.BUNDLE_VALUE_MANAGER, z3);
            this.v1.putBoolean(ConstantUtils.BUNDLE_VALUE_IMPRESSION, false);
            this.v1.putBoolean(ConstantUtils.BUNDLE_VALUE_REPORT, false);
            this.v1.putParcelable(ConstantUtils.RESULT_ITEM, AppUtils.formatAnchorEntity(userEntity));
            this.S.setArguments(this.v1);
            this.S.a(this.u1);
            showDialogFragment(this.S);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public final void a(int i3, boolean z2, boolean z3, boolean z4, boolean z5, String str, String str2) {
        char c3;
        String role = this.I2.getRole();
        switch (role.hashCode()) {
            case 49:
                if (role.equals("1")) {
                    c3 = 0;
                    break;
                }
                c3 = 65535;
                break;
            case 50:
                if (role.equals("2")) {
                    c3 = 1;
                    break;
                }
                c3 = 65535;
                break;
            case 51:
                if (role.equals("3")) {
                    c3 = 2;
                    break;
                }
                c3 = 65535;
                break;
            case 52:
            default:
                c3 = 65535;
                break;
            case 53:
                if (role.equals("5")) {
                    c3 = 3;
                    break;
                }
                c3 = 65535;
                break;
        }
        if (c3 == 0) {
            ((e.t.a.h.e.c1) this.mPresenter).a(this.o2, str2, new c1(i3, str2, z2, z3, str));
        } else if (c3 == 1) {
            d(z3, str2, str);
        } else if (c3 != 2) {
            if (c3 == 3) {
                b(str2, str);
            }
        } else if (z2 || z4 || z5) {
            d(z3, str2, str);
        } else {
            ((e.t.a.h.e.c1) this.mPresenter).a(this.o2, str2, new d1(i3, str2, z3, str));
        }
    }

    public final void a(boolean z2, boolean z3, final String str, final String str2) {
        LiveActionBottomDialog.a("3", z2, z3, r0(), new LiveActionBottomDialog.b() { // from class: e.t.a.h.a.b.x0
            @Override // com.slzhibo.library.ui.view.dialog.LiveActionBottomDialog.b
            public final void a(int i3, boolean z4) {
                SLLiveFragment.this.c(str, str2, i3, z4);
            }
        }).show(getChildFragmentManager());
    }

    public final void a(boolean z2, final String str, final String str2) {
        if (z2) {
            t3.a(this.mContext, new t3.j() { // from class: e.t.a.h.a.b.w
                @Override // e.t.a.h.f.b.t3.j
                public final void a(long j3) {
                    SLLiveFragment.this.a(str, str2, j3);
                }
            });
            return;
        }
        e.t.a.j.b.f fVar = this.Y1;
        if (fVar != null) {
            fVar.a(e.t.a.j.b.e.a(str, str2, ImageSet.ID_ALL_MEDIA, "2"));
        }
    }

    public /* synthetic */ void a(String str, String str2, long j3) {
        e.t.a.j.b.f fVar = this.Y1;
        if (fVar != null) {
            fVar.a(e.t.a.j.b.e.a(str, str2, String.valueOf(j3), "1"));
        }
    }

    public final void a(boolean z2, boolean z3, boolean z4, final String str, final String str2) {
        LiveActionBottomDialog.a("1", z2, z4, z3, true, new LiveActionBottomDialog.b() { // from class: e.t.a.h.a.b.q2
            @Override // com.slzhibo.library.ui.view.dialog.LiveActionBottomDialog.b
            public final void a(int i3, boolean z5) {
                SLLiveFragment.this.a(str2, str, i3, z5);
            }
        }).show(getChildFragmentManager());
    }

    public /* synthetic */ void a(String str, String str2, int i3, boolean z2) {
        X();
        if (i3 == 1) {
            b(z2, str2, str);
        } else if (i3 == 2) {
            a(z2, str2, str);
        } else if (i3 == 3) {
            c(z2, str2, str);
        } else if (i3 == 4) {
            a(str2, str);
        } else if (i3 == 5) {
            ((e.t.a.h.e.c1) this.mPresenter).a(new w2(this, str, str2));
        }
    }

    public final void a(String str, String str2) {
        e.t.a.j.b.f fVar = this.Y1;
        if (fVar != null) {
            fVar.g(e.t.a.j.b.e.a(this.o2, this.p2, str, str2, String.valueOf(this.S2)));
        }
    }

    @Override // e.t.a.h.f.b.a4.c
    public void a(String str, int i3) {
        if (isLoginUser()) {
            if (t0()) {
                showToast(R$string.fq_text_network_error_chat);
            } else if (i3 == 0 || i3 == 1 || i3 == 2) {
                b(str, i3);
            } else if (i3 == 3) {
                if (!this.i2) {
                    showToast(R$string.fq_trumpet_freezen);
                } else if (this.j2.get() == 0) {
                    showToast(R$string.fq_trumpet_count_not_enough);
                    NobilityOpenTipsDialog.a(12, new View.OnClickListener() { // from class: e.t.a.h.a.b.v1
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            SLLiveFragment.this.e(view);
                        }
                    }).show(getFragmentManager());
                } else {
                    ((e.t.a.h.e.c1) this.mPresenter).j(str);
                }
            }
        }
    }

    @Override // e.t.a.h.f.b.a4.c
    public void a(View view, int i3) {
        if (isConsumptionPermissionUserToLogin()) {
            if (i3 != 1) {
                if (i3 != 2) {
                    if (i3 == 3) {
                        if (AppUtils.highThanBoJue(this.J2)) {
                            this.a0.a(view);
                            return;
                        }
                        W();
                        NobilityOpenTipsDialog.a(12, new View.OnClickListener() { // from class: e.t.a.h.a.b.v
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view2) {
                                SLLiveFragment.this.g(view2);
                            }
                        }).show(getFragmentManager());
                    }
                } else if (AppUtils.highThanBoJue(this.J2)) {
                    this.a0.n();
                } else {
                    W();
                    NobilityOpenTipsDialog.a(11, new View.OnClickListener() { // from class: e.t.a.h.a.b.y1
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            SLLiveFragment.this.f(view2);
                        }
                    }).show(getFragmentManager());
                }
            } else if (AppUtils.isGuardUser(NumberUtils.string2int(this.H2.userGuardType))) {
                this.a0.m();
            } else {
                W();
                GuardOpenTipsDialog.a(11, this.H2, this).show(getChildFragmentManager());
            }
        }
    }

    public final void a(ChatEntity chatEntity) {
        synchronized (SLLiveFragment.class) {
            if (this.A1 == null) {
                this.A1 = new ConcurrentLinkedQueue<>();
            }
            if (this.A1.size() == 9999) {
                this.A1.poll();
            }
            this.A1.offer(chatEntity);
            if (this.l1) {
                this.l1 = false;
                g(10001);
            }
        }
    }

    public final void a(SocketMessageEvent.ResultData resultData, String str, int i3) {
        ChatEntity chatEntity = new ChatEntity();
        chatEntity.setAnchorId(this.E2);
        chatEntity.setMsgSendName(resultData.userName);
        chatEntity.setMsgText(str);
        chatEntity.setMsgType(i3);
        chatEntity.setSex(resultData.sex);
        chatEntity.setRole(resultData.role);
        chatEntity.setUserRole(resultData.userRole);
        chatEntity.setUid(resultData.userId);
        chatEntity.setWeekStar(resultData.isWeekStar);
        chatEntity.setGiftName(resultData.giftName);
        chatEntity.setGiftNum(resultData.giftNum);
        chatEntity.setUserAvatar(resultData.avatar);
        chatEntity.setTargetAvatar(resultData.targetAvatar);
        chatEntity.setTargetName(resultData.targetName);
        chatEntity.setTargetId(resultData.targetId);
        chatEntity.setExpGrade(AppUtils.formatExpGrade(resultData.expGrade));
        chatEntity.setGuardType(NumberUtils.string2int(resultData.guardType));
        chatEntity.setSomeoneBanPost(resultData.isSomeoneBanPost());
        chatEntity.setAppId(resultData.appId);
        chatEntity.setOpenId(resultData.openId);
        chatEntity.setMarkUrls(resultData.markUrls);
        if (resultData.isOpenGuardDanmu()) {
            chatEntity.setDanmuType(1);
        }
        if (resultData.isOpenNobilityDanmu()) {
            chatEntity.setDanmuType(2);
        }
        chatEntity.setNobilityType(resultData.nobilityType);
        if (i3 == 6) {
            chatEntity.setSetManager(TextUtils.equals(resultData.action, "1"));
        }
        if (i3 == 15) {
            chatEntity.setMsgSendName(TextUtils.equals(resultData.userId, this.E2) ? this.mContext.getString(R$string.fq_anchor) : resultData.userName);
            chatEntity.setExpGrade(resultData.afterGrade);
        }
        a(chatEntity);
        if (i3 == 3 && ((resultData.isOpenGuardDanmu() || resultData.isOpenNobilityDanmu()) && (AppUtils.isGuardUser(NumberUtils.string2int(resultData.guardType)) || AppUtils.isNobilityUser(resultData.nobilityType)))) {
            this.f3162f.a(chatEntity);
        }
        if (TextUtils.equals(resultData.userId, UserInfoManager.getInstance().getUserId())) {
            this.m2.incrementAndGet();
        }
        if (TextUtils.equals(chatEntity.getUid(), UserInfoManager.getInstance().getUserId())) {
            e.t.a.i.o.a(this.D2, chatEntity.getDanmuType(), this.I2.expGrade);
        }
    }

    public /* synthetic */ boolean a(Message message) {
        switch (message.what) {
            case 10001:
                A();
                return true;
            case 10002:
                D();
                return true;
            case 10003:
                H();
                return true;
            case 10004:
                F();
                return true;
            case 10005:
                P();
                return true;
            case 10006:
                L();
                return true;
            case 10007:
            case 10008:
            case 10009:
            default:
                return true;
            case ConstantUtils.SYS_LUCK_HIT /* 10010 */:
                O();
                return true;
            case ConstantUtils.ANCHOR_INFO_NOTICE /* 10011 */:
                x();
                return true;
            case ConstantUtils.GAME_NOTICE /* 10012 */:
                E();
                return true;
            case ConstantUtils.INTIMATE_TASK_NOTICE /* 10013 */:
                I();
                return true;
        }
    }

    public /* synthetic */ void a(SocketMessageEvent.ResultData resultData, List list) {
        LiveMoreDialog liveMoreDialog = this.j0;
        if (liveMoreDialog != null && liveMoreDialog.isAdded()) {
            this.j0.t();
        }
        if (resultData.isOfflinePrivateMsgFlag() && e.t.a.i.h.a(list)) {
            this.o0 = SureCancelDialog.a(null, this.mContext.getString(R$string.fq_hd_offline_private_msg_tips), this.mContext.getString(R$string.fq_hd_not_prompt_tips), this.mContext.getString(R$string.fq_hd_view_detail_tips), R$color.fq_text_black, new x2(this), new y2(this));
            this.o0.show(getChildFragmentManager());
        }
    }

    public final void a(SocketMessageEvent.ResultData resultData, int i3) {
        GiftItemEntity giftItemEntity = new GiftItemEntity();
        giftItemEntity.name = resultData.userName;
        giftItemEntity.bigAnimType = i3;
        giftItemEntity.avatar = resultData.avatar;
        giftItemEntity.nobilityType = resultData.nobilityType;
        giftItemEntity.guardType = NumberUtils.string2int(resultData.guardType);
        if (TextUtils.equals(resultData.userId, this.I2.getUserId())) {
            a(new Runnable() { // from class: e.t.a.h.a.b.q0
                @Override // java.lang.Runnable
                public final void run() {
                    SLLiveFragment.this.w0();
                }
            });
            e.t.a.j.b.f fVar = this.Y1;
            if (fVar != null) {
                fVar.a(giftItemEntity);
                return;
            }
            return;
        }
        e.t.a.j.b.f fVar2 = this.Y1;
        if (fVar2 != null) {
            fVar2.b(giftItemEntity);
        }
    }

    public final void a(int i3, long j3) {
        synchronized (this.Z2) {
            if (this.Z1 != null && !this.Z1.hasMessages(i3)) {
                this.Z1.sendEmptyMessageDelayed(i3, j3);
            }
        }
    }

    public final void a(Runnable runnable) {
        synchronized (this.Z2) {
            if (!(this.a2 == null || runnable == null)) {
                this.a2.post(runnable);
            }
        }
    }

    public final AnchorEntity a(LiveEntity liveEntity) {
        AnchorEntity anchorEntity = new AnchorEntity();
        anchorEntity.appId = liveEntity.appId;
        anchorEntity.openId = liveEntity.openId;
        anchorEntity.liveId = liveEntity.liveId;
        anchorEntity.liveCount = liveEntity.liveCount;
        anchorEntity.tag = liveEntity.tag;
        anchorEntity.userId = TextUtils.isEmpty(liveEntity.anchorId) ? liveEntity.userId : liveEntity.anchorId;
        anchorEntity.avatar = liveEntity.avatar;
        anchorEntity.sex = liveEntity.sex;
        anchorEntity.nickname = liveEntity.nickname;
        anchorEntity.expGrade = liveEntity.expGrade;
        anchorEntity.liveCoverUrl = TextUtils.isEmpty(liveEntity.liveCoverUrl) ? liveEntity.avatar : liveEntity.liveCoverUrl;
        this.E2 = anchorEntity.userId;
        this.F2 = anchorEntity.appId;
        return anchorEntity;
    }

    public final void a(View view, String str) {
        if (isConsumptionPermissionUserToLogin() && AppUtils.isAttentionUser(this.mContext, str)) {
            boolean z2 = !view.isSelected();
            view.setSelected(z2);
            a(z2, str);
        }
    }

    public final void a(boolean z2, String str) {
        if (isConsumptionPermissionUserToLogin()) {
            showToast(z2 ? R$string.fq_text_attention_success : R$string.fq_text_attention_cancel_success);
            ((e.t.a.h.e.c1) this.mPresenter).a(str, z2 ? 1 : 0);
            this.f3162f.setFollowed(z2);
            e.t.a.i.h.a(str, z2);
            this.f3164h.a(z2);
            if (this.f3161e == null) {
                this.f3161e = (LiveEndInfoView) this.f3160d.inflate();
                this.f3161e.setVisibility(4);
            }
            this.f3161e.setTvAttentionText(z2);
            AnchorEntity anchorEntity = this.D2;
            e.t.a.i.o.a(anchorEntity.openId, anchorEntity.appId, anchorEntity.tag, anchorEntity.expGrade, anchorEntity.nickname, getString(R$string.fq_live_room), z2, this.o2);
        }
    }

    public /* synthetic */ void a(GuardItemEntity guardItemEntity, View view) {
        if (isConsumptionPermissionUserToLogin() && AppUtils.isEnableGuard()) {
            this.e0 = GuardOpenContentDialog.a(guardItemEntity, this);
            this.e0.show(getChildFragmentManager());
        }
    }

    public final void a(UserEntity userEntity, String str) {
        if (this.g0 == null) {
            this.g0 = UserAchieveDialog.a(userEntity, str);
            this.g0.show(getChildFragmentManager());
            return;
        }
        this.v1 = new Bundle();
        this.v1.putParcelable(ConstantUtils.RESULT_ITEM, userEntity);
        this.v1.putString(ConstantUtils.RESULT_COUNT, str);
        this.g0.setArguments(this.v1);
        showDialogFragment(this.g0);
    }

    public final void a(boolean z2, ComponentsEntity componentsEntity) {
        if (isConsumptionPermissionUserToLogin()) {
            if (componentsEntity == null || !componentsEntity.isCorrectLink()) {
                showToast(R$string.fq_game_url_invalid);
            } else if (this.l0 != null) {
                AnchorEntity anchorEntity = this.D2;
                this.l0.a(z2, anchorEntity == null ? "" : anchorEntity.openId, this.F2, componentsEntity);
            }
        }
    }

    public final void a(String str, String str2, String str3, String str4) {
        if (this.L0 <= 0.0d) {
            AppUtils.onRechargeListener(this.mContext);
        } else if (NumberUtils.mul(NumberUtils.string2Double(str3), NumberUtils.string2Double(str4)) > this.L0) {
            AppUtils.onRechargeListener(this.mContext);
        } else {
            this.t0 = SureCancelDialog.a(null, this.mContext.getString(R$string.fq_qm_invite_sure_tips), this.mContext.getString(R$string.fq_btn_cancel), this.mContext.getString(R$string.fq_qm_sure_send), R$color.fq_text_black, new l1(this), new m1(str, str2, str3, str4));
            this.t0.show(getChildFragmentManager());
        }
    }

    public final void a(QMInteractTaskEntity qMInteractTaskEntity) {
        n1 n1Var = new n1();
        if (this.s0 == null) {
            this.s0 = QMTaskListUserDialog.a(this.o2, qMInteractTaskEntity, n1Var);
            this.s0.show(getChildFragmentManager());
            return;
        }
        this.v1 = new Bundle();
        this.v1.putString(ConstantUtils.RESULT_ID, this.o2);
        this.v1.putParcelable(ConstantUtils.RESULT_ITEM, qMInteractTaskEntity);
        this.s0.setArguments(this.v1);
        this.s0.a((e.t.a.h.d.l) n1Var);
        showDialogFragment(this.s0);
    }

    public final void a(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, long j3, String str10) {
        if (TextUtils.equals("1", str10)) {
            this.u.a(false, str, j3);
            UserEntity userEntity = this.I2;
            int partHdLotteryCount = userEntity == null ? 0 : userEntity.getPartHdLotteryCount();
            AnchorEntity anchorEntity = this.D2;
            this.n0.a(str, str2, str3, str4, str5, str6, str7, str8, str9, j3, anchorEntity != null ? anchorEntity.nickname : "", partHdLotteryCount);
            return;
        }
        this.u.l();
        if (TextUtils.equals("3", str10)) {
            this.n0.c(str);
        } else {
            this.n0.d(str);
        }
    }

    public void a(GiftDownloadItemEntity giftDownloadItemEntity, String str) {
        if (this.L0 <= 0.0d) {
            AppUtils.onRechargeListener(this.mContext);
            return;
        }
        if (TextUtils.equals("2", str) && !AppUtils.isAttentionAnchor(this.E2)) {
            a(true, this.E2);
        }
        a(giftDownloadItemEntity);
    }

    public final void a(HJProductEntity hJProductEntity) {
        String str = this.n2.shelfId;
        r1 r1Var = new r1();
        if (this.z0 == null) {
            this.z0 = HJProductRecommendDialog.a(str, this.E2, hJProductEntity, r1Var);
            this.z0.show(getChildFragmentManager());
            return;
        }
        this.v1 = new Bundle();
        this.v1.putString(ConstantUtils.RESULT_ID, str);
        this.v1.putString(ConstantUtils.RESULT_FLAG, this.E2);
        this.v1.putParcelable(ConstantUtils.RESULT_ITEM, hJProductEntity);
        this.z0.setArguments(this.v1);
        this.z0.a(r1Var);
        showDialogFragment(this.z0);
    }

    public final void a(boolean z2, int i3, LYModelDataEntity.Data data) {
        GiftDownloadItemEntity e3;
        if (isConsumptionPermissionUserToLogin()) {
            if (t0()) {
                showToast(R$string.fq_ly_socket_error_send_tips);
            } else if (i3 == 5) {
                ((e.t.a.h.e.c1) this.mPresenter).b(this.o2, new v1());
            } else if (data != null && (e3 = e.t.a.f.k.g().e()) != null) {
                w1 w1Var = new w1();
                String str = e3.markId;
                if (!z2 || i3 == -2) {
                    ((e.t.a.h.e.c1) this.mPresenter).a(data.id, data.waveBand, this.o2, str, data.totalPrice, w1Var);
                } else if (!SysConfigInfoManager.getInstance().isLYSendGiftPrompt(i3)) {
                    String string = getString(R$string.fq_ly_send_gift_tips, String.valueOf(NumberUtils.string2long(data.totalPrice) / NumberUtils.string2long(e3.price, 1L)), e3.name, AppUtils.formatDisplayPrice(data.totalPrice, false), data.name);
                    x1 x1Var = new x1(data, str, w1Var);
                    if (this.C0 == null) {
                        this.C0 = LYSendGiftTipsDialog.a(string, i3, x1Var);
                        this.C0.show(getChildFragmentManager());
                        return;
                    }
                    this.v1 = new Bundle();
                    this.v1.putString(ConstantUtils.RESULT_ITEM, string);
                    this.v1.putInt(ConstantUtils.RESULT_FLAG, i3);
                    this.C0.setArguments(this.v1);
                    this.C0.setOnSureListener(x1Var);
                    showDialogFragment(this.C0);
                } else {
                    ((e.t.a.h.e.c1) this.mPresenter).a(data.id, data.waveBand, this.o2, str, data.totalPrice, w1Var);
                }
            }
        }
    }

    public final void a(ActivityListEntity activityListEntity) {
        GiftBagWebViewDialog.a(activityListEntity).show(getChildFragmentManager());
        this.W2.set(true);
    }

    public final void a(BaseRxDialogFragment... baseRxDialogFragmentArr) {
        for (BaseRxDialogFragment baseRxDialogFragment : baseRxDialogFragmentArr) {
            if (baseRxDialogFragment != null && baseRxDialogFragment.isAdded()) {
                baseRxDialogFragment.dismiss();
            }
        }
    }

    public final boolean a(BaseRxDialogFragment baseRxDialogFragment) {
        return baseRxDialogFragment != null && baseRxDialogFragment.isAdded();
    }

    public /* synthetic */ void a(String str, long j3) {
        i(str);
    }

    public final void a(String str, int i3, int i4, int i5, int i6) {
        this.p1 = true;
        ComponentsEntity componentsEntity = this.L2;
        if (componentsEntity == null || !componentsEntity.isCacheLotteryComponents()) {
            this.t.a(str, i3, i4, i5, i6);
        } else {
            this.w.a(str, i3, i4, i5, i6);
        }
    }

    public final void a(String str, String str2, String str3, String str4, String str5, String str6, String str7, long j3, long j4, boolean z2, boolean z3) {
        if (this.A == null) {
            this.A = (PKInfoView) this.z.inflate();
        }
        this.f1 = true;
        this.f3162f.setLiveAdBannerViewVisibility(false);
        this.f3158b.setBackgroundResource(R$drawable.fq_ic_pk_main_bottom_bg);
        e.t.a.i.t.a(this.f3158b.getChildAt(0), Z());
        this.A.a(e.t.a.i.t.a(), a0());
        if (z3) {
            this.A.a(str, str2, str3, str4, str5, str6, str7, j3, j4, z2);
        } else {
            this.A.a(str, str2, str3, str4, str5, str6, str7, true);
        }
        this.A.setOnPkViewListener(new z1());
    }

    public final void a(String str, String str2, String str3, List<String> list, String str4, String str5, String str6, List<String> list2) {
        PKInfoView pKInfoView = this.A;
        if (pKInfoView != null) {
            pKInfoView.a(str, str2, str3, list, str4, str5, str6, list2);
        }
    }

    public final void a(String str, String str2, String str3, List<String> list, String str4, String str5, String str6, List<String> list2, boolean z2) {
        this.M2.set(ConstantUtils.PK_TYPE_PK_ENDING);
        PKInfoView pKInfoView = this.A;
        if (pKInfoView != null) {
            pKInfoView.a(str, str2, str3, list, str4, str5, str6, list2, z2);
        }
    }

    public final void a(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        final MsgDetailListEntity msgDetailListEntity = new MsgDetailListEntity();
        msgDetailListEntity.userId = UserInfoManager.getInstance().getUserId();
        msgDetailListEntity.targetId = str2;
        msgDetailListEntity.targetAvatar = str3;
        msgDetailListEntity.msg = str5;
        msgDetailListEntity.type = 2;
        msgDetailListEntity.targetName = str4;
        msgDetailListEntity.time = String.valueOf(System.currentTimeMillis());
        msgDetailListEntity.status = 1;
        msgDetailListEntity.winningFlag = str6;
        msgDetailListEntity.flagContent = str7;
        msgDetailListEntity.messageId = str;
        e.t.a.i.h.a(msgDetailListEntity);
        final MsgListEntity msgListEntity = new MsgListEntity();
        msgListEntity.userId = UserInfoManager.getInstance().getUserId();
        msgListEntity.appId = UserInfoManager.getInstance().getAppId();
        msgListEntity.targetId = str2;
        msgListEntity.time = String.valueOf(System.currentTimeMillis());
        e.t.a.i.h.a(msgListEntity);
        a(new Runnable() { // from class: e.t.a.h.a.b.l2
            @Override // java.lang.Runnable
            public final void run() {
                SLLiveFragment.this.a(msgListEntity, msgDetailListEntity);
            }
        });
    }

    public /* synthetic */ void a(MsgListEntity msgListEntity, MsgDetailListEntity msgDetailListEntity) {
        PrivateMsgDialog privateMsgDialog = this.i0;
        if (privateMsgDialog == null || !privateMsgDialog.isAdded()) {
            MsgStatusEntity msgStatusEntity = new MsgStatusEntity();
            msgStatusEntity.appId = UserInfoManager.getInstance().getAppId();
            msgStatusEntity.userId = UserInfoManager.getInstance().getUserId();
            msgStatusEntity.readStatus = "0";
            e.t.a.i.h.a(msgStatusEntity);
            K1();
            return;
        }
        this.i0.a(msgListEntity, msgDetailListEntity);
    }

    /* renamed from: a */
    public final void M(SocketMessageEvent.ResultData resultData) {
        if (this.L == null) {
            this.L = new QMNoticeAnimView(this.mContext);
            this.L.setOnQMInteractCallback(new a2());
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
            layoutParams.gravity = 17;
            this.f3158b.addView(this.L, layoutParams);
        }
        this.L.a(false, resultData.putAvatar, resultData.putName, resultData.giftName, resultData.giftNum, resultData.taskName, resultData.putUserId, resultData.taskId);
    }

    public final UserEntity a(YYLinkApplyEntity yYLinkApplyEntity) {
        UserEntity userEntity = new UserEntity();
        userEntity.setAvatar(yYLinkApplyEntity.userAvatar);
        userEntity.setUserId(yYLinkApplyEntity.userId);
        userEntity.setName(yYLinkApplyEntity.userName);
        userEntity.setSex(yYLinkApplyEntity.sex);
        userEntity.setExpGrade(yYLinkApplyEntity.expGrade);
        userEntity.setGuardType(NumberUtils.string2int(yYLinkApplyEntity.guardType));
        userEntity.setNobilityType(yYLinkApplyEntity.nobilityType);
        userEntity.setRole(yYLinkApplyEntity.role);
        userEntity.setOpenId(yYLinkApplyEntity.userOpenId);
        userEntity.setAppId(yYLinkApplyEntity.userAppId);
        return userEntity;
    }

    public final void a(String str) {
        ChatEntity chatEntity = new ChatEntity();
        chatEntity.setMsgType(10);
        chatEntity.setMsgText(str);
        this.f3164h.a(chatEntity);
    }

    @Override // com.slzhibo.library.ui.view.dialog.PrivateMsgDialog.o
    public void a(MsgDetailListEntity msgDetailListEntity) {
        e.t.a.j.b.f fVar = this.Y1;
        if (fVar != null) {
            fVar.b(e.t.a.j.b.e.a(msgDetailListEntity));
        }
    }

    public final void a(String str, String str2, int i3, String str3) {
        if (!PermissionUtils.a("android.permission.RECORD_AUDIO")) {
            PermissionDialog.a("MIC_TIP").show(getChildFragmentManager());
            return;
        }
        this.R2 = true;
        if (this.g2 != null) {
            i(4);
            this.g2.r();
        }
        if (this.Q2 == null) {
            this.Q2 = new e.t.a.i.k0.n(this.mContext);
        }
        this.Q2.a(new b2());
        this.Q2.a(str, i3, str3, str2, this.S2);
    }

    public final VideoCanvas a(int i3) {
        TextureView textureView = this.P2;
        this.P2 = RtcEngine.CreateTextureView(this.mContext);
        e.t.a.i.t.a(this.P2);
        FrameLayout frameLayout = this.f3158b;
        if (frameLayout != null) {
            if (textureView != null) {
                frameLayout.removeView(textureView);
            }
            this.f3158b.addView(this.P2, 0);
        }
        return new VideoCanvas(this.P2, 1, i3);
    }

    public final void a(GiftItemEntity giftItemEntity, SocketMessageEvent.ResultData resultData) {
        if (giftItemEntity.isShakeGiftFlag() && this.Z != null && l0() && resultData.isUpdateThermometerScale()) {
            a((Runnable) new d2(giftItemEntity));
        }
    }

    public final void a(long j3, String str) {
        this.e2 = f.a.f.a(0L, j3 + 1, 0L, 1L, TimeUnit.SECONDS).a(f.a.x.c.a.a()).a(new e2(str)).d();
    }

    public final void a(String str, String str2, String str3, String str4, String str5, String str6) {
        if (this.y == null) {
            this.y = (LivePayEnterView) this.x.inflate();
        }
        b(259, false);
        this.y.a(str, str2, str3, str4, str5, str6);
        this.y.setOnPayLiveEnterCallback(new h2());
    }
}
