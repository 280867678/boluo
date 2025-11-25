package com.blmvl.blvl.fragment;

import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.blmvl.blvl.R;



import android.content.Context;
//import android.support.annotation.NonNull;
//import android.support.p001v4.app.Fragment;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
//import com.blmvl.blvl.activity.AppCenterActivity;
//import com.blmvl.blvl.activity.BuyMemberActivity;
//import com.blmvl.blvl.activity.CoinRechargeActivity;
//import com.blmvl.blvl.activity.CreateCourseActivity;
//import com.blmvl.blvl.activity.FansActivity;
//import com.blmvl.blvl.activity.FollowActivity;
//import com.blmvl.blvl.activity.HelpCenterActivity;
//import com.blmvl.blvl.activity.HomePageActivity;
//import com.blmvl.blvl.activity.LiveCenterActivity;
//import com.blmvl.blvl.activity.MyBoughtActivity;
//import com.blmvl.blvl.activity.MyIncomeActivity;
//import com.blmvl.blvl.activity.MyLikeActivity;
//import com.blmvl.blvl.activity.MyQRCodeActivity;
//import com.blmvl.blvl.activity.MyTicketActivity;
//import com.blmvl.blvl.activity.PromoteEarnActivity;
//import com.blmvl.blvl.activity.RegisterLoginActivity;
//import com.blmvl.blvl.activity.SettingActivity;
//import com.blmvl.blvl.activity.SystemNoticeActivity;
//import com.blmvl.blvl.activity.WorkManageActivity;
import com.blmvl.blvl.bean.AppConfig;
import com.blmvl.blvl.bean.AppUser;
import com.blmvl.blvl.bean.UserBean;
//import com.blmvl.blvl.event.RegSuccessEvent;
//import com.blmvl.blvl.event.UserInfoChangeEvent;
import com.blmvl.blvl.util.CommonCallback;
import com.blmvl.blvl.view.CustomTextView;
import com.comod.baselib.fragment.AbsLazyFragment;
//import com.comod.baselib.view.CustomTextView;
import com.makeramen.roundedimageview.RoundedImageView;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.scwang.smartrefresh.layout.listener.OnRefreshListener;

import java.util.Objects;
//import org.greenrobot.eventbus.ThreadMode;
//import p068e.p104c.p105a.p111h.CommonCallback;
//import p068e.p104c.p105a.p112i.HttpUtil;
//import p068e.p104c.p105a.p114k.CustomWordUtil;
//import p068e.p104c.p105a.p114k.ImgLoader;
//import p068e.p104c.p105a.p114k.LogUtil;
//import p068e.p104c.p105a.p114k.SmartRefreshLayoutUtil;
//import p068e.p104c.p105a.p114k.SpUtil;
//import p068e.p104c.p105a.p114k.VipMakerMarkUtil;
//import p068e.p131f.p132a.p136d.DateFormatUtil;
//import p068e.p131f.p132a.p136d.DpUtil;
//import p068e.p131f.p132a.p136d.IntentUtil;
//import p068e.p131f.p132a.p136d.LayoutParamsUtil;
//import p068e.p131f.p132a.p136d.NumberUtil;
//import p068e.p131f.p132a.p136d.ScreenUtil;
//import p068e.p131f.p132a.p136d.WebViewUtil;
//import p068e.p283r.p284a.p285a.p286a.RefreshLayout;
//import p068e.p283r.p284a.p285a.p290e.OnRefreshListener;
//import p523h.p524a.p525a.EventBus;
//import p523h.p524a.p525a.Subscribe;
//import p546me.pzyhe.gdlrup.R;

public class MineFragment extends AbsLazyFragment{

    /* renamed from: A */
    public LinearLayout f1230A;

    /* renamed from: B */
    public LinearLayout f1231B;

    /* renamed from: C */
//    public CustomTextView f1232C;

    /* renamed from: D */
    public LinearLayout f1233D;

    /* renamed from: E */
//    public CustomTextView f1234E;

    /* renamed from: F */
    public LinearLayout f1235F;

    /* renamed from: G */
    public LinearLayout f1236G;

    /* renamed from: H */
    public LinearLayout f1237H;

    /* renamed from: I */
    public LinearLayout f1238I;

    /* renamed from: J */
    public ImageView f1239J;

    /* renamed from: K */
    public SmartRefreshLayout f1240K;

    /* renamed from: L */
    public TextView f1241L;

    /* renamed from: M */
    public LinearLayout f1242M;

    /* renamed from: N */
    public LinearLayout f1243N;

    /* renamed from: O */
    public TextView f1244O;

    /* renamed from: P */
    public LinearLayout f1245P;

    /* renamed from: Q */
    public LinearLayout f1246Q;

    /* renamed from: R */
    public LinearLayout f1247R;

    /* renamed from: S */
    public LinearLayout f1248S;

    /* renamed from: T */
    public ImageView f1249T;

    /* renamed from: U */
    public FrameLayout f1250U;

    /* renamed from: V */
    public LinearLayout f1251V;

    /* renamed from: W */
    public LinearLayout f1252W;

    /* renamed from: e */
    public RoundedImageView f1253e;

    /* renamed from: f */
    public TextView f1254f;

    /* renamed from: g */
    public ImageView f1255g;

    /* renamed from: h */
    public TextView f1256h;

    /* renamed from: i */
    public LinearLayout f1257i;

    /* renamed from: j */
    public LinearLayout f1258j;

    /* renamed from: k */
//    public CustomTextView f1259k;

    /* renamed from: l */
    public TextView f1260l;

    /* renamed from: m */
    public LinearLayout f1261m;

    /* renamed from: n */
//    public CustomTextView f1262n;

    /* renamed from: o */
//    public CustomTextView f1263o;

    /* renamed from: p */
    public LinearLayout f1264p;

    /* renamed from: q */
//    public CustomTextView f1265q;

    /* renamed from: r */
    public LinearLayout f1266r;

    /* renamed from: s */
//    public CustomTextView f1267s;

    /* renamed from: t */
    public TextView f1268t;

    /* renamed from: u */
    public CustomTextView f1269u;

    /* renamed from: v */
    public TextView f1270v;

    /* renamed from: w */
    public CustomTextView f1271w;

    /* renamed from: x */
    public LinearLayout f1272x;

    /* renamed from: y */
    public CustomTextView f1273y;

    /* renamed from: z */
    public LinearLayout f1274z;

    /* renamed from: com.blmvl.blvl.fragment.MineFragment$a */
//    public class C0763a extends CommonCallback<UserBean> {
//        public C0763a() {
//        }
//
//        /* renamed from: a */
//        public void mo11568a(UserBean userBean) {
//            MineFragment.this.f1240K.mo18833d();
//            MineFragment.this.mo13473a((MineFragment) userBean);
//        }
//    }

    public static Fragment newInstance() {
        return new MineFragment();
    }

    /* renamed from: b */
    public final void mo13474b(View view) {
        try {
//            int b = ScreenUtil.m15652b((Context) Objects.requireNonNull(getContext()));
//            this.f1249T = (ImageView) view.findViewById(R.id.img_top_b);
//            LayoutParamsUtil.m15781a(this.f1249T, b, 125, 16);
//            ViewGroup.LayoutParams layoutParams = ((ImageView) view.findViewById(R.id.img_bg_top_b)).getLayoutParams();
//            layoutParams.width = b;
//            layoutParams.height = (((b * 16) / 125) * 16) / 19;
//            this.f1250U = (FrameLayout) view.findViewById(R.id.layout_top_b);
//            LayoutParamsUtil.m15781a(this.f1250U, b, 125, 16);
//            this.f1251V = (LinearLayout) view.findViewById(R.id.layout_vip_hint);
//            int a = (b / 11) + DpUtil.m15757a(getContext(), 5);
//            this.f1251V.setPadding(a, 0, a, 0);
//            this.f1252W = (LinearLayout) view.findViewById(R.id.layout_vip_hint_left);
//            ViewGroup.LayoutParams layoutParams2 = this.f1252W.getLayoutParams();
//            layoutParams2.width = (b * 19) / 80;
//            layoutParams2.height = -1;
//            this.f1239J = (ImageView) view.findViewById(R.id.img_setting);
//            LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) this.f1239J.getLayoutParams();
//            layoutParams3.topMargin = ScreenUtil.m15653c(getContext());
//            this.f1239J.setLayoutParams(layoutParams3);
//            this.f1253e = (RoundedImageView) view.findViewById(R.id.img_avatar);
//            this.f1254f = (TextView) view.findViewById(R.id.tv_name);
//            this.f1255g = (ImageView) view.findViewById(R.id.img_vip);
//            this.f1255g.setVisibility(8);
//            this.f1256h = (TextView) view.findViewById(R.id.tv_video_maker_level);
//            this.f1257i = (LinearLayout) view.findViewById(R.id.layout_video_maker_level);
//            this.f1258j = (LinearLayout) view.findViewById(R.id.layout_mark);
//            this.f1258j.setVisibility(8);
//            this.f1259k = (CustomTextView) view.findViewById(R.id.tv_uid);
//            this.f1260l = (TextView) view.findViewById(R.id.tv_register_or_login);
//            this.f1261m = (LinearLayout) view.findViewById(R.id.layout_user_info);
//            this.f1262n = (CustomTextView) view.findViewById(R.id.tv_watch_num);
//            this.f1263o = (CustomTextView) view.findViewById(R.id.tv_fans_num);
//            this.f1264p = (LinearLayout) view.findViewById(R.id.layout_fans);
//            this.f1265q = (CustomTextView) view.findViewById(R.id.tv_follow_num);
//            this.f1266r = (LinearLayout) view.findViewById(R.id.layout_follow);
//            this.f1267s = (CustomTextView) view.findViewById(R.id.tv_like_num);
//            this.f1268t = (TextView) view.findViewById(R.id.tv_vip_hint);
//            this.f1269u = (CustomTextView) view.findViewById(R.id.tv_expire_date);
//            this.f1270v = (TextView) view.findViewById(R.id.tv_renew);
//            this.f1271w = (CustomTextView) view.findViewById(R.id.tv_work_num);
//            this.f1272x = (LinearLayout) view.findViewById(R.id.layout_work_manage);
//            this.f1273y = (CustomTextView) view.findViewById(R.id.tv_coin_num);
//            this.f1274z = (LinearLayout) view.findViewById(R.id.layout_gold_recharge);
//            this.f1230A = (LinearLayout) view.findViewById(R.id.layout_share);
//            this.f1231B = (LinearLayout) view.findViewById(R.id.layout_promote_earn);
//            this.f1232C = (CustomTextView) view.findViewById(R.id.tv_today_video_income);
//            this.f1233D = (LinearLayout) view.findViewById(R.id.layout_today_video_income);
//            this.f1234E = (CustomTextView) view.findViewById(R.id.tv_today_promote_income);
//            this.f1235F = (LinearLayout) view.findViewById(R.id.layout_today_promote_income);
//            this.f1236G = (LinearLayout) view.findViewById(R.id.layout_help);
//            this.f1237H = (LinearLayout) view.findViewById(R.id.layout_group);
//            this.f1238I = (LinearLayout) view.findViewById(R.id.layout_app_center);
//            this.f1240K = (SmartRefreshLayout) view.findViewById(R.id.smartRefreshLayout);
//            this.f1241L = (TextView) view.findViewById(R.id.tv_msg_num);
//            this.f1241L.setVisibility(8);
//            this.f1242M = (LinearLayout) view.findViewById(R.id.layout_system_notice);
//            this.f1243N = (LinearLayout) view.findViewById(R.id.layout_live_center);
//            if (SpUtil.m15244D().mo34973y()) {
//                this.f1243N.setVisibility(0);
//            } else {
//                this.f1243N.setVisibility(8);
//            }
//            this.f1240K.mo18813a(SmartRefreshLayoutUtil.m15240a(getContext(), R.mipmap.icon_down_arrow_white, R.color.white, R.color.color_fcd935));
//            this.f1240K.mo18816a(this);
//            this.f1244O = (TextView) view.findViewById(R.id.tv_coin_recharge);
//            this.f1244O.setText("鑽石充值");
//            this.f1245P = (LinearLayout) view.findViewById(R.id.layout_my_collect);
//            this.f1246Q = (LinearLayout) view.findViewById(R.id.layout_my_bought);
//            this.f1247R = (LinearLayout) view.findViewById(R.id.layout_my_ticket);
//            this.f1248S = (LinearLayout) view.findViewById(R.id.layout_creation_tutorial);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.comod.baselib.fragment.AbsLazyFragment
    public void initView(View view) {
//        EventBus.m26258d().mo41764c(this);
        mo13474b(view);
        mo13479w();
        mo13473a(AppUser.getInstance().getUser());
//        LogUtil.m15417a("BL_MINE_PAGE");
    }

    public void onClick(View view) {
        try {
//            if (view.getId() == R.id.layout_user_info) {
//                HomePageActivity.m634a(getContext(), AppUser.getInstance().getUser().getUid());
//            } else if (view.getId() == R.id.layout_fans) {
//                FansActivity.m550a(getContext(), AppUser.getInstance().getUser().getUid());
//            } else if (view.getId() == R.id.layout_follow) {
//                FollowActivity.m557a(getContext(), AppUser.getInstance().getUser().getUid());
//            } else if (view.getId() == R.id.img_setting) {
//                SettingActivity.m976a(getContext());
//            } else if (view.getId() == R.id.layout_share) {
//                MyQRCodeActivity.m789a(getContext());
//            } else if (view.getId() == R.id.layout_work_manage) {
//                WorkManageActivity.m1370a(getContext());
//            } else if (view.getId() == R.id.layout_gold_recharge) {
//                CoinRechargeActivity.m418a(getContext());
//            } else if (view.getId() == R.id.layout_help) {
//                HelpCenterActivity.m622a(getContext());
//            } else if (view.getId() == R.id.layout_group) {
//                WebViewUtil.m15771a((Context) Objects.requireNonNull(getContext()), AppConfig.getInstance().getConfig().getTg());
//            } else if (view.getId() == R.id.layout_promote_earn) {
//                PromoteEarnActivity.m843a(getContext());
//            } else if (view.getId() == R.id.layout_today_video_income) {
//                MyIncomeActivity.m770a(getContext(), 0);
//            } else if (view.getId() == R.id.layout_today_promote_income) {
//                MyIncomeActivity.m770a(getContext(), 1);
//            } else if (view.getId() == R.id.layout_system_notice) {
//                if (this.f1241L.getVisibility() == 0) {
//                    this.f1241L.setVisibility(8);
//                }
//                SystemNoticeActivity.m1077a(getContext());
//            } else if (view.getId() == R.id.tv_renew) {
//                BuyMemberActivity.m390a(getContext());
//            } else if (view.getId() == R.id.tv_register_or_login) {
//                RegisterLoginActivity.m872a(getContext());
//            } else if (view.getId() == R.id.layout_app_center) {
//                AppCenterActivity.m375a(getContext());
//            } else if (view.getId() == R.id.layout_live_center) {
//                IntentUtil.m15777a(getContext(), LiveCenterActivity.class);
//            } else if (view.getId() == R.id.layout_my_collect) {
//                IntentUtil.m15777a(getContext(), MyLikeActivity.class);
//            } else if (view.getId() == R.id.layout_my_bought) {
//                IntentUtil.m15777a(getContext(), MyBoughtActivity.class);
//            } else if (view.getId() == R.id.layout_my_ticket) {
//                IntentUtil.m15777a(getContext(), MyTicketActivity.class);
//            } else if (view.getId() == R.id.layout_creation_tutorial) {
//                CreateCourseActivity.m457a(getContext());
//            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // android.support.p001v4.app.Fragment
    public void onDestroy() {
        super.onDestroy();
//        EventBus.m26258d().mo41766d(this);
    }

    @Override // com.comod.baselib.fragment.AbsLazyFragment
    public void onLazyLoad() {
        mo13478v();
    }

//    @Subscribe(threadMode = ThreadMode.MAIN)
//    public void onRegSuccessEvent(RegSuccessEvent regSuccessEvent) {
//        try {
//            mo13478v();
//        } catch (Exception e) {
//            e.printStackTrace();
//        }
//    }

//    @Subscribe(threadMode = ThreadMode.MAIN)
//    public void onUserInfoChangeEvent(UserInfoChangeEvent userInfoChangeEvent) {
//        try {
//            mo13473a(AppUser.getInstance().getUser());
//        } catch (Exception e) {
//            e.printStackTrace();
//        }
//    }

    @Override // com.comod.baselib.fragment.AbsFragment
    /* renamed from: r */
    public int mo13303r() {
        return R.layout.fragment_mine;
    }

    /* renamed from: v */
    public final void mo13478v() {
//        HttpUtil.m15085b(new C0763a());
    }

    /* renamed from: w */
    public final void mo13479w() {
        try {
//            this.f1261m.setOnClickListener(this);
//            this.f1264p.setOnClickListener(this);
//            this.f1266r.setOnClickListener(this);
//            this.f1239J.setOnClickListener(this);
//            this.f1230A.setOnClickListener(this);
//            this.f1272x.setOnClickListener(this);
//            this.f1274z.setOnClickListener(this);
//            this.f1231B.setOnClickListener(this);
//            this.f1237H.setOnClickListener(this);
//            this.f1236G.setOnClickListener(this);
//            this.f1233D.setOnClickListener(this);
//            this.f1235F.setOnClickListener(this);
//            this.f1242M.setOnClickListener(this);
//            this.f1270v.setOnClickListener(this);
//            this.f1260l.setOnClickListener(this);
//            this.f1238I.setOnClickListener(this);
//            this.f1243N.setOnClickListener(this);
//            this.f1245P.setOnClickListener(this);
//            this.f1246Q.setOnClickListener(this);
//            this.f1247R.setOnClickListener(this);
//            this.f1248S.setOnClickListener(this);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: a */
    public final void mo13473a(UserBean userBean) {
        try {
//            this.f1254f.setText(CustomWordUtil.m15365a(userBean.getNickname()));
//            this.f1259k.setText(String.format("ID:%s", Integer.valueOf(userBean.getUid())));
//            ImgLoader.m15403b(CustomWordUtil.m15365a(userBean.getAvatar_url()), this.f1253e, (int) R.mipmap.img_square_default);
//            this.f1263o.setText(NumberUtil.m15793a(userBean.getFans_count(), 2));
//            this.f1265q.setText(NumberUtil.m15793a(userBean.getFollowed_count(), 2));
//            this.f1267s.setText(NumberUtil.m15793a(userBean.getFabulous_count(), 2));
//            if (userBean.getIs_vip() == 1) {
//                this.f1262n.setText("無限次");
//            } else {
//                this.f1262n.setText(String.format("%s/%s", Integer.valueOf(SpUtil.m15244D().mo34959l()), Integer.valueOf(SpUtil.m15244D().mo34968t())));
//            }
//            if (userBean.getMessage_tip() > 0) {
//                this.f1241L.setVisibility(0);
//                if (userBean.getMessage_tip() < 100) {
//                    this.f1241L.setText(String.valueOf(userBean.getMessage_tip()));
//                } else {
//                    this.f1241L.setText(getString(R.string.str_more_msg_count));
//                }
//            } else {
//                this.f1241L.setVisibility(8);
//            }
//            if (userBean.getIs_vip() == 1) {
//                String format = String.format("到期時間：%s", DateFormatUtil.m15727a(userBean.getExpired_str()));
//                if (userBean.getVip_level() == 4) {
//                    format = "永久無限觀看";
//                } else {
//                    this.f1270v.setVisibility(0);
//                }
//                this.f1268t.setText(VipMakerMarkUtil.m15328c(userBean.getVip_level()));
//                this.f1269u.setText(format);
//                this.f1270v.setText(CustomWordUtil.m15364a((int) R.string.str_renew));
//            } else {
//                this.f1255g.setVisibility(8);
//                this.f1268t.setText("普通用戶");
//                this.f1269u.setText("成為會員即可無限觀看");
//                this.f1270v.setText(CustomWordUtil.m15364a((int) R.string.str_open));
//            }
//            this.f1271w.setText(String.format("%s部", NumberUtil.m15793a(userBean.getVideos_count(), 2)));
//            this.f1273y.setText(String.format("%s%s", NumberUtil.m15793a(userBean.getCoins(), 2), "鑽石"));
//            this.f1232C.setText(NumberUtil.m15793a(userBean.getToday_mv_score(), 2));
//            this.f1234E.setText(NumberUtil.m15793a(userBean.getToday_tui_coins(), 2));
//            if (!SpUtil.m15244D().mo34974z() || userBean.getIs_reg() != 1) {
//                this.f1260l.setVisibility(0);
//            } else {
//                this.f1260l.setVisibility(4);
//            }
//            VipMakerMarkUtil.m15325a(this.f1258j, this.f1255g, this.f1257i, this.f1256h, userBean);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

//    @Override // p068e.p283r.p284a.p285a.p290e.OnRefreshListener
//    /* renamed from: b */
//    public void mo11494b(@NonNull RefreshLayout jVar) {
//        mo13478v();
//    }
}