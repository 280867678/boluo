package com.blmvl.blvl.fragment;

import android.content.Context;
import android.support.annotation.NonNull;
import android.support.v4.app.Fragment;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.blmvl.blvl.activity.AppCenterActivity;
import com.blmvl.blvl.activity.BuyMemberActivity;
import com.blmvl.blvl.activity.CoinRechargeActivity;
import com.blmvl.blvl.activity.CreateCourseActivity;
import com.blmvl.blvl.activity.FansActivity;
import com.blmvl.blvl.activity.FollowActivity;
import com.blmvl.blvl.activity.HelpCenterActivity;
import com.blmvl.blvl.activity.HomePageActivity;
import com.blmvl.blvl.activity.LiveCenterActivity;
import com.blmvl.blvl.activity.MyBoughtActivity;
import com.blmvl.blvl.activity.MyIncomeActivity;
import com.blmvl.blvl.activity.MyLikeActivity;
import com.blmvl.blvl.activity.MyQRCodeActivity;
import com.blmvl.blvl.activity.MyTicketActivity;
import com.blmvl.blvl.activity.PromoteEarnActivity;
import com.blmvl.blvl.activity.RegisterLoginActivity;
import com.blmvl.blvl.activity.SettingActivity;
import com.blmvl.blvl.activity.SystemNoticeActivity;
import com.blmvl.blvl.activity.WorkManageActivity;
import com.blmvl.blvl.bean.AppConfig;
import com.blmvl.blvl.bean.AppUser;
import com.blmvl.blvl.bean.UserBean;
import com.blmvl.blvl.event.RegSuccessEvent;
import com.blmvl.blvl.event.UserInfoChangeEvent;
import com.comod.baselib.fragment.AbsLazyFragment;
import com.comod.baselib.view.CustomTextView;
import com.makeramen.roundedimageview.RoundedImageView;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import e.c.a.k.a0;
import e.c.a.k.b0;
import e.c.a.k.h0;
import e.c.a.k.v;
import e.f.a.d.e0;
import e.f.a.d.i;
import e.f.a.d.n;
import e.f.a.d.p0;
import e.f.a.d.s;
import e.f.a.d.u;
import e.f.a.d.z;
import e.r.a.a.a.j;
import e.r.a.a.e.d;
import h.a.a.c;
import h.a.a.l;
import java.util.Objects;
import me.pzyhe.gdlrup.R;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes.dex */
public class MineFragment extends AbsLazyFragment implements View.OnClickListener, d {
    public LinearLayout A;
    public LinearLayout B;
    public CustomTextView C;
    public LinearLayout D;
    public CustomTextView E;
    public LinearLayout F;
    public LinearLayout G;
    public LinearLayout H;
    public LinearLayout I;
    public ImageView J;
    public SmartRefreshLayout K;
    public TextView L;
    public LinearLayout M;
    public LinearLayout N;
    public TextView O;
    public LinearLayout P;
    public LinearLayout Q;
    public LinearLayout R;
    public LinearLayout S;
    public ImageView T;
    public FrameLayout U;
    public LinearLayout V;
    public LinearLayout W;

    /* renamed from: e  reason: collision with root package name */
    public RoundedImageView f797e;

    /* renamed from: f  reason: collision with root package name */
    public TextView f798f;

    /* renamed from: g  reason: collision with root package name */
    public ImageView f799g;

    /* renamed from: h  reason: collision with root package name */
    public TextView f800h;

    /* renamed from: i  reason: collision with root package name */
    public LinearLayout f801i;
    public LinearLayout j;
    public CustomTextView k;
    public TextView l;
    public LinearLayout m;
    public CustomTextView n;
    public CustomTextView o;
    public LinearLayout p;
    public CustomTextView q;
    public LinearLayout r;
    public CustomTextView s;
    public TextView t;
    public CustomTextView u;
    public TextView v;
    public CustomTextView w;
    public LinearLayout x;
    public CustomTextView y;
    public LinearLayout z;

    /* loaded from: classes.dex */
    public class a extends e.c.a.h.a<UserBean> {
        public a() {
        }

        public void a(UserBean userBean) {
            MineFragment.this.K.d();
            MineFragment.this.a(userBean);
        }
    }

    public static Fragment newInstance() {
        return new MineFragment();
    }

    public final void b(View view) {
        try {
            int b2 = e0.b((Context) Objects.requireNonNull(getContext()));
            this.T = (ImageView) view.findViewById(R.id.img_top_b);
            u.a(this.T, b2, 125, 16);
            ViewGroup.LayoutParams layoutParams = ((ImageView) view.findViewById(R.id.img_bg_top_b)).getLayoutParams();
            layoutParams.width = b2;
            layoutParams.height = (((b2 * 16) / 125) * 16) / 19;
            this.U = (FrameLayout) view.findViewById(R.id.layout_top_b);
            u.a(this.U, b2, 125, 16);
            this.V = (LinearLayout) view.findViewById(R.id.layout_vip_hint);
            int a2 = (b2 / 11) + n.a(getContext(), 5);
            this.V.setPadding(a2, 0, a2, 0);
            this.W = (LinearLayout) view.findViewById(R.id.layout_vip_hint_left);
            ViewGroup.LayoutParams layoutParams2 = this.W.getLayoutParams();
            layoutParams2.width = (b2 * 19) / 80;
            layoutParams2.height = -1;
            this.J = (ImageView) view.findViewById(R.id.img_setting);
            LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) this.J.getLayoutParams();
            layoutParams3.topMargin = e0.c(getContext());
            this.J.setLayoutParams(layoutParams3);
            this.f797e = (RoundedImageView) view.findViewById(R.id.img_avatar);
            this.f798f = (TextView) view.findViewById(R.id.tv_name);
            this.f799g = (ImageView) view.findViewById(R.id.img_vip);
            this.f799g.setVisibility(8);
            this.f800h = (TextView) view.findViewById(R.id.tv_video_maker_level);
            this.f801i = (LinearLayout) view.findViewById(R.id.layout_video_maker_level);
            this.j = (LinearLayout) view.findViewById(R.id.layout_mark);
            this.j.setVisibility(8);
            this.k = (CustomTextView) view.findViewById(R.id.tv_uid);
            this.l = (TextView) view.findViewById(R.id.tv_register_or_login);
            this.m = (LinearLayout) view.findViewById(R.id.layout_user_info);
            this.n = (CustomTextView) view.findViewById(R.id.tv_watch_num);
            this.o = (CustomTextView) view.findViewById(R.id.tv_fans_num);
            this.p = (LinearLayout) view.findViewById(R.id.layout_fans);
            this.q = (CustomTextView) view.findViewById(R.id.tv_follow_num);
            this.r = (LinearLayout) view.findViewById(R.id.layout_follow);
            this.s = (CustomTextView) view.findViewById(R.id.tv_like_num);
            this.t = (TextView) view.findViewById(R.id.tv_vip_hint);
            this.u = (CustomTextView) view.findViewById(R.id.tv_expire_date);
            this.v = (TextView) view.findViewById(R.id.tv_renew);
            this.w = (CustomTextView) view.findViewById(R.id.tv_work_num);
            this.x = (LinearLayout) view.findViewById(R.id.layout_work_manage);
            this.y = (CustomTextView) view.findViewById(R.id.tv_coin_num);
            this.z = (LinearLayout) view.findViewById(R.id.layout_gold_recharge);
            this.A = (LinearLayout) view.findViewById(R.id.layout_share);
            this.B = (LinearLayout) view.findViewById(R.id.layout_promote_earn);
            this.C = (CustomTextView) view.findViewById(R.id.tv_today_video_income);
            this.D = (LinearLayout) view.findViewById(R.id.layout_today_video_income);
            this.E = (CustomTextView) view.findViewById(R.id.tv_today_promote_income);
            this.F = (LinearLayout) view.findViewById(R.id.layout_today_promote_income);
            this.G = (LinearLayout) view.findViewById(R.id.layout_help);
            this.H = (LinearLayout) view.findViewById(R.id.layout_group);
            this.I = (LinearLayout) view.findViewById(R.id.layout_app_center);
            this.K = (SmartRefreshLayout) view.findViewById(R.id.smartRefreshLayout);
            this.L = (TextView) view.findViewById(R.id.tv_msg_num);
            this.L.setVisibility(8);
            this.M = (LinearLayout) view.findViewById(R.id.layout_system_notice);
            this.N = (LinearLayout) view.findViewById(R.id.layout_live_center);
            if (b0.D().y()) {
                this.N.setVisibility(0);
            } else {
                this.N.setVisibility(8);
            }
            this.K.a(a0.a(getContext(), R.mipmap.icon_down_arrow_white, R.color.white, R.color.color_fcd935));
            this.K.a(this);
            this.O = (TextView) view.findViewById(R.id.tv_coin_recharge);
            this.O.setText("鑽石充值");
            this.P = (LinearLayout) view.findViewById(R.id.layout_my_collect);
            this.Q = (LinearLayout) view.findViewById(R.id.layout_my_bought);
            this.R = (LinearLayout) view.findViewById(R.id.layout_my_ticket);
            this.S = (LinearLayout) view.findViewById(R.id.layout_creation_tutorial);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @Override // com.comod.baselib.fragment.AbsLazyFragment
    public void initView(View view) {
        c.d().c(this);
        b(view);
        w();
        a(AppUser.getInstance().getUser());
        v.a("BL_MINE_PAGE");
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        try {
            if (view.getId() == R.id.layout_user_info) {
                HomePageActivity.a(getContext(), AppUser.getInstance().getUser().getUid());
            } else if (view.getId() == R.id.layout_fans) {
                FansActivity.a(getContext(), AppUser.getInstance().getUser().getUid());
            } else if (view.getId() == R.id.layout_follow) {
                FollowActivity.a(getContext(), AppUser.getInstance().getUser().getUid());
            } else if (view.getId() == R.id.img_setting) {
                SettingActivity.a(getContext());
            } else if (view.getId() == R.id.layout_share) {
                MyQRCodeActivity.a(getContext());
            } else if (view.getId() == R.id.layout_work_manage) {
                WorkManageActivity.a(getContext());
            } else if (view.getId() == R.id.layout_gold_recharge) {
                CoinRechargeActivity.a(getContext());
            } else if (view.getId() == R.id.layout_help) {
                HelpCenterActivity.a(getContext());
            } else if (view.getId() == R.id.layout_group) {
                p0.a((Context) Objects.requireNonNull(getContext()), AppConfig.getInstance().getConfig().getTg());
            } else if (view.getId() == R.id.layout_promote_earn) {
                PromoteEarnActivity.a(getContext());
            } else if (view.getId() == R.id.layout_today_video_income) {
                MyIncomeActivity.a(getContext(), 0);
            } else if (view.getId() == R.id.layout_today_promote_income) {
                MyIncomeActivity.a(getContext(), 1);
            } else if (view.getId() == R.id.layout_system_notice) {
                if (this.L.getVisibility() == 0) {
                    this.L.setVisibility(8);
                }
                SystemNoticeActivity.a(getContext());
            } else if (view.getId() == R.id.tv_renew) {
                BuyMemberActivity.a(getContext());
            } else if (view.getId() == R.id.tv_register_or_login) {
                RegisterLoginActivity.a(getContext());
            } else if (view.getId() == R.id.layout_app_center) {
                AppCenterActivity.a(getContext());
            } else if (view.getId() == R.id.layout_live_center) {
                s.a(getContext(), LiveCenterActivity.class);
            } else if (view.getId() == R.id.layout_my_collect) {
                s.a(getContext(), MyLikeActivity.class);
            } else if (view.getId() == R.id.layout_my_bought) {
                s.a(getContext(), MyBoughtActivity.class);
            } else if (view.getId() == R.id.layout_my_ticket) {
                s.a(getContext(), MyTicketActivity.class);
            } else if (view.getId() == R.id.layout_creation_tutorial) {
                CreateCourseActivity.a(getContext());
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @Override // android.support.v4.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        c.d().d(this);
    }

    @Override // com.comod.baselib.fragment.AbsLazyFragment
    public void onLazyLoad() {
        v();
    }

    @l(threadMode = ThreadMode.MAIN)
    public void onRegSuccessEvent(RegSuccessEvent regSuccessEvent) {
        try {
            v();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @l(threadMode = ThreadMode.MAIN)
    public void onUserInfoChangeEvent(UserInfoChangeEvent userInfoChangeEvent) {
        try {
            a(AppUser.getInstance().getUser());
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @Override // com.comod.baselib.fragment.AbsFragment
    public int r() {
        return R.layout.fragment_mine;
    }

    public final void v() {
        e.c.a.i.d.b(new a());
    }

    public final void w() {
        try {
            this.m.setOnClickListener(this);
            this.p.setOnClickListener(this);
            this.r.setOnClickListener(this);
            this.J.setOnClickListener(this);
            this.A.setOnClickListener(this);
            this.x.setOnClickListener(this);
            this.z.setOnClickListener(this);
            this.B.setOnClickListener(this);
            this.H.setOnClickListener(this);
            this.G.setOnClickListener(this);
            this.D.setOnClickListener(this);
            this.F.setOnClickListener(this);
            this.M.setOnClickListener(this);
            this.v.setOnClickListener(this);
            this.l.setOnClickListener(this);
            this.I.setOnClickListener(this);
            this.N.setOnClickListener(this);
            this.P.setOnClickListener(this);
            this.Q.setOnClickListener(this);
            this.R.setOnClickListener(this);
            this.S.setOnClickListener(this);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public final void a(UserBean userBean) {
        try {
            this.f798f.setText(e.c.a.k.n.a(userBean.getNickname()));
            this.k.setText(String.format("ID:%s", Integer.valueOf(userBean.getUid())));
            e.c.a.k.s.b(e.c.a.k.n.a(userBean.getAvatar_url()), this.f797e, (int) R.mipmap.img_square_default);
            this.o.setText(z.a(userBean.getFans_count(), 2));
            this.q.setText(z.a(userBean.getFollowed_count(), 2));
            this.s.setText(z.a(userBean.getFabulous_count(), 2));
            if (userBean.getIs_vip() == 1) {
                this.n.setText("無限次");
            } else {
                this.n.setText(String.format("%s/%s", Integer.valueOf(b0.D().l()), Integer.valueOf(b0.D().t())));
            }
            if (userBean.getMessage_tip() > 0) {
                this.L.setVisibility(0);
                if (userBean.getMessage_tip() < 100) {
                    this.L.setText(String.valueOf(userBean.getMessage_tip()));
                } else {
                    this.L.setText(getString(R.string.str_more_msg_count));
                }
            } else {
                this.L.setVisibility(8);
            }
            if (userBean.getIs_vip() == 1) {
                String format = String.format("到期時間：%s", i.a(userBean.getExpired_str()));
                if (userBean.getVip_level() == 4) {
                    format = "永久無限觀看";
                } else {
                    this.v.setVisibility(0);
                }
                this.t.setText(h0.c(userBean.getVip_level()));
                this.u.setText(format);
                this.v.setText(e.c.a.k.n.a((int) R.string.str_renew));
            } else {
                this.f799g.setVisibility(8);
                this.t.setText("普通用戶");
                this.u.setText("成為會員即可無限觀看");
                this.v.setText(e.c.a.k.n.a((int) R.string.str_open));
            }
            this.w.setText(String.format("%s部", z.a(userBean.getVideos_count(), 2)));
            this.y.setText(String.format("%s%s", z.a(userBean.getCoins(), 2), "鑽石"));
            this.C.setText(z.a(userBean.getToday_mv_score(), 2));
            this.E.setText(z.a(userBean.getToday_tui_coins(), 2));
            if (!b0.D().z() || userBean.getIs_reg() != 1) {
                this.l.setVisibility(0);
            } else {
                this.l.setVisibility(4);
            }
            h0.a(this.j, this.f799g, this.f801i, this.f800h, userBean);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @Override // e.r.a.a.e.d
    public void b(@NonNull j jVar) {
        v();
    }
}
