package com.slzhibo.library.ui.activity.mylive;

import android.content.Intent;
import android.os.Bundle;
import android.support.v4.content.ContextCompat;
import android.text.TextUtils;
import android.view.View;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.slzhibo.library.R$color;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.SLLiveSDK;
import com.slzhibo.library.base.BaseActivity;
import com.slzhibo.library.http.ResultCallBack;
import com.slzhibo.library.model.AnchorEntity;
import com.slzhibo.library.model.HJShopEntity;
import com.slzhibo.library.model.LiveHelperAppConfigEntity;
import com.slzhibo.library.model.MessageDetailEntity;
import com.slzhibo.library.model.MyLiveEntity;
import com.slzhibo.library.model.UserEntity;
import com.slzhibo.library.model.event.BaseEvent;
import com.slzhibo.library.model.event.LoginEvent;
import com.slzhibo.library.model.event.NobilityOpenEvent;
import com.slzhibo.library.ui.activity.home.AnchorAuthActivity;
import com.slzhibo.library.ui.activity.home.AnchorAuthResultActivity;
import com.slzhibo.library.ui.activity.home.WebViewActivity;
import com.slzhibo.library.ui.activity.mylive.MyLiveActivity;
import com.slzhibo.library.ui.activity.noble.NobilityOpenActivity;
import com.slzhibo.library.ui.activity.noble.NobilityPrivilegeActivity;
import com.slzhibo.library.ui.activity.shelf.HJProductBuyActivity;
import com.slzhibo.library.ui.activity.shelf.HJProductConfigActivity;
import com.slzhibo.library.ui.view.dialog.alert.WarnDialog;
import com.slzhibo.library.ui.view.widget.StateView;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.SysConfigInfoManager;
import com.slzhibo.library.utils.UserInfoManager;
import e.t.a.h.a.c.x2;
import e.t.a.h.e.n0;
import e.t.a.h.f.g.h0;
import e.t.a.i.v;

/* loaded from: classes2.dex */
public class MyLiveActivity extends BaseActivity<n0> implements h0 {
    public ImageView A;
    public ImageView B;
    public CheckBox C;
    public TextView D;
    public boolean E = false;
    public boolean F = false;
    public int G = 500;
    public TextView n;
    public TextView o;
    public TextView p;
    public TextView q;
    public TextView r;
    public LinearLayout s;
    public LinearLayout t;
    public LinearLayout u;
    public LinearLayout v;
    public FrameLayout w;
    public LinearLayout x;
    public ImageView y;
    public ImageView z;

    /* loaded from: classes2.dex */
    public class a implements CompoundButton.OnCheckedChangeListener {
        public a(MyLiveActivity myLiveActivity) {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
            SysConfigInfoManager.getInstance().setEnableBackgroundPlay(z);
        }
    }

    /* loaded from: classes2.dex */
    public class b implements ResultCallBack<MessageDetailEntity> {
        public b() {
        }

        /* renamed from: a */
        public void onSuccess(MessageDetailEntity messageDetailEntity) {
            if (messageDetailEntity != null && messageDetailEntity.isUnReadFlag()) {
                MyLiveActivity.this.B.setVisibility(0);
            }
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i2, String str) {
        }
    }

    /* loaded from: classes2.dex */
    public class c implements ResultCallBack<MessageDetailEntity> {
        public c() {
        }

        /* renamed from: a */
        public void onSuccess(MessageDetailEntity messageDetailEntity) {
            if (messageDetailEntity != null && messageDetailEntity.isUnReadFlag()) {
                MyLiveActivity.this.A.setVisibility(0);
            }
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i2, String str) {
        }
    }

    /* loaded from: classes2.dex */
    public class d implements ResultCallBack<HJShopEntity> {
        public d() {
        }

        /* renamed from: a */
        public void onSuccess(HJShopEntity hJShopEntity) {
            if (hJShopEntity == null || TextUtils.isEmpty(hJShopEntity.shelfId) || TextUtils.isEmpty(hJShopEntity.shopId)) {
                MyLiveActivity.this.g(false);
            } else {
                MyLiveActivity.this.g(true);
            }
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i2, String str) {
        }
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public int B() {
        return R$layout.fq_activity_my_live;
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void G() {
        super.G();
        this.f3103f.setOnRetryClickListener(new StateView.e() { // from class: e.t.a.h.a.c.k2
            @Override // com.slzhibo.library.ui.view.widget.StateView.e
            public final void a() {
                MyLiveActivity.this.k0();
            }
        });
        v.a().a(findViewById(R$id.rl_live_grade), this.G, new v.c() { // from class: e.t.a.h.a.c.t1
            @Override // e.t.a.i.v.c
            public final void a(Object obj) {
                MyLiveActivity.this.a(obj);
            }
        });
        v.a().a(findViewById(R$id.rl_auth), this.G, new v.c() { // from class: e.t.a.h.a.c.x1
            @Override // e.t.a.i.v.c
            public final void a(Object obj) {
                MyLiveActivity.this.l(obj);
            }
        });
        v.a().a(findViewById(R$id.tv_income_record), this.G, new v.c() { // from class: e.t.a.h.a.c.u1
            @Override // e.t.a.i.v.c
            public final void a(Object obj) {
                MyLiveActivity.this.p(obj);
            }
        });
        v.a().a(findViewById(R$id.tv_watch_record), this.G, new v.c() { // from class: e.t.a.h.a.c.j2
            @Override // e.t.a.i.v.c
            public final void a(Object obj) {
                MyLiveActivity.this.q(obj);
            }
        });
        v.a().a(findViewById(R$id.tv_my_title), this.G, new v.c() { // from class: e.t.a.h.a.c.b2
            @Override // e.t.a.i.v.c
            public final void a(Object obj) {
                MyLiveActivity.this.r(obj);
            }
        });
        v.a().a(findViewById(R$id.tv_my_income), this.G, new v.c() { // from class: e.t.a.h.a.c.y1
            @Override // e.t.a.i.v.c
            public final void a(Object obj) {
                MyLiveActivity.this.s(obj);
            }
        });
        v.a().a(findViewById(R$id.tv_dedicate), this.G, new v.c() { // from class: e.t.a.h.a.c.p1
            @Override // e.t.a.i.v.c
            public final void a(Object obj) {
                MyLiveActivity.this.t(obj);
            }
        });
        v.a().a(findViewById(R$id.tv_house_setting), this.G, new v.c() { // from class: e.t.a.h.a.c.z1
            @Override // e.t.a.i.v.c
            public final void a(Object obj) {
                MyLiveActivity.this.u(obj);
            }
        });
        v.a().a(findViewById(R$id.tv_banned_setting), this.G, new v.c() { // from class: e.t.a.h.a.c.f2
            @Override // e.t.a.i.v.c
            public final void a(Object obj) {
                MyLiveActivity.this.v(obj);
            }
        });
        v.a().a(findViewById(R$id.tv_live_pre_notice), this.G, new v.c() { // from class: e.t.a.h.a.c.q1
            @Override // e.t.a.i.v.c
            public final void a(Object obj) {
                MyLiveActivity.this.b(obj);
            }
        });
        v.a().a(findViewById(R$id.tv_live_give_awards), this.G, new v.c() { // from class: e.t.a.h.a.c.g2
            @Override // e.t.a.i.v.c
            public final void a(Object obj) {
                MyLiveActivity.this.c(obj);
            }
        });
        v.a().a(findViewById(R$id.tv_my_ticket), this.G, new v.c() { // from class: e.t.a.h.a.c.s1
            @Override // e.t.a.i.v.c
            public final void a(Object obj) {
                MyLiveActivity.this.d(obj);
            }
        });
        v.a().a(findViewById(R$id.tv_awards), this.G, new v.c() { // from class: e.t.a.h.a.c.e2
            @Override // e.t.a.i.v.c
            public final void a(Object obj) {
                MyLiveActivity.this.e(obj);
            }
        });
        v.a().a(findViewById(R$id.rl_live_anchor_grade), this.G, new v.c() { // from class: e.t.a.h.a.c.c2
            @Override // e.t.a.i.v.c
            public final void a(Object obj) {
                MyLiveActivity.this.f(obj);
            }
        });
        v.a().a(findViewById(R$id.tv_my_clan), this.G, new v.c() { // from class: e.t.a.h.a.c.r1
            @Override // e.t.a.i.v.c
            public final void a(Object obj) {
                MyLiveActivity.this.g(obj);
            }
        });
        v.a().a(this.u, this.G, new v.c() { // from class: e.t.a.h.a.c.d2
            @Override // e.t.a.i.v.c
            public final void a(Object obj) {
                MyLiveActivity.this.h(obj);
            }
        });
        v.a().a(findViewById(R$id.rl_my_nobility), this.G, new v.c() { // from class: e.t.a.h.a.c.l2
            @Override // e.t.a.i.v.c
            public final void a(Object obj) {
                MyLiveActivity.this.i(obj);
            }
        });
        v.a().a(findViewById(R$id.tv_anchor_college), this.G, new v.c() { // from class: e.t.a.h.a.c.h2
            @Override // e.t.a.i.v.c
            public final void a(Object obj) {
                MyLiveActivity.this.j(obj);
            }
        });
        v.a().a(findViewById(R$id.tv_clan_business_income), this.G, new v.c() { // from class: e.t.a.h.a.c.w1
            @Override // e.t.a.i.v.c
            public final void a(Object obj) {
                MyLiveActivity.this.k(obj);
            }
        });
        v.a().a(findViewById(R$id.tv_anchor_business_income), this.G, new v.c() { // from class: e.t.a.h.a.c.a2
            @Override // e.t.a.i.v.c
            public final void a(Object obj) {
                MyLiveActivity.this.m(obj);
            }
        });
        v.a().a(findViewById(R$id.ll_buy_product), this.G, new v.c() { // from class: e.t.a.h.a.c.v1
            @Override // e.t.a.i.v.c
            public final void a(Object obj) {
                MyLiveActivity.this.n(obj);
            }
        });
        v.a().a(findViewById(R$id.rl_live_hj), this.G, new v.c() { // from class: e.t.a.h.a.c.i2
            @Override // e.t.a.i.v.c
            public final void a(Object obj) {
                MyLiveActivity.this.o(obj);
            }
        });
        this.C.setOnCheckedChangeListener(new a(this));
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public View Q() {
        return findViewById(R$id.fl_content_view);
    }

    public /* synthetic */ void c(Object obj) {
        this.B.setVisibility(4);
        Intent intent = new Intent(this.f3100c, AwardHistoryActivity.class);
        intent.putExtra(ConstantUtils.RESULT_FLAG, false);
        startActivity(intent);
    }

    public /* synthetic */ void d(Object obj) {
        b(MyTicketActivity.class);
    }

    @Override // e.t.a.h.f.g.h0
    public void e() {
    }

    public /* synthetic */ void e(Object obj) {
        this.A.setVisibility(4);
        Intent intent = new Intent(this.f3100c, AwardHistoryActivity.class);
        intent.putExtra(ConstantUtils.RESULT_FLAG, true);
        startActivity(intent);
    }

    public /* synthetic */ void f(Object obj) {
        b(AnchorGradeActivity.class);
    }

    public /* synthetic */ void g(Object obj) {
        b(MyClanActivity.class);
    }

    public /* synthetic */ void h(Object obj) {
        if (AppUtils.isConsumptionPermissionUser(this.f3100c)) {
            Intent intent = new Intent(this.f3100c, CarMallActivity.class);
            intent.putExtra(ConstantUtils.RESULT_FLAG, false);
            startActivity(intent);
        }
    }

    public final String h0() {
        return AppUtils.getUploadUrl() + "html/dist/index.html?" + System.currentTimeMillis();
    }

    public /* synthetic */ void i(Object obj) {
        if (AppUtils.isConsumptionPermissionUser(this.f3100c)) {
            if (SysConfigInfoManager.getInstance().isEnableNobilityGuide()) {
                SysConfigInfoManager.getInstance().setEnableNobilityGuide(false);
                this.z.setVisibility(4);
            }
            if (AppUtils.isNobilityUser()) {
                a(NobilityPrivilegeActivity.class);
            } else {
                a(NobilityOpenActivity.class);
            }
        }
    }

    public final void i0() {
        this.n.setText(AppUtils.isNobilityUser() ? R$string.fq_nobility_my : R$string.fq_text_live_nobility);
        int i2 = 0;
        this.w.setVisibility(AppUtils.isEnableNobility() ? 0 : 8);
        ImageView imageView = this.z;
        if (!SysConfigInfoManager.getInstance().isEnableNobilityGuide()) {
            i2 = 4;
        }
        imageView.setVisibility(i2);
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void initView(Bundle bundle) {
        i(R$string.fq_my_live);
        this.n = (TextView) findViewById(R$id.tv_my_nobility);
        this.o = (TextView) findViewById(R$id.tv_auth);
        this.p = (TextView) findViewById(R$id.tv_live_grade);
        this.q = (TextView) findViewById(R$id.tv_live_anchor_grade);
        this.r = (TextView) findViewById(R$id.tv_my_income);
        LinearLayout linearLayout = (LinearLayout) findViewById(R$id.ll_my_ticket_bg);
        this.s = (LinearLayout) findViewById(R$id.ll_anchor_bg);
        this.t = (LinearLayout) findViewById(R$id.ll_anchor_grade_bg);
        this.u = (LinearLayout) findViewById(R$id.ll_my_car);
        this.y = (ImageView) findViewById(R$id.iv_badge);
        this.z = (ImageView) findViewById(R$id.iv_dot);
        this.x = (LinearLayout) findViewById(R$id.ll_nobility_car_bg);
        this.w = (FrameLayout) findViewById(R$id.rl_my_nobility);
        this.v = (LinearLayout) findViewById(R$id.ll_my_clan_bg);
        this.A = (ImageView) findViewById(R$id.iv_awards_red);
        this.B = (ImageView) findViewById(R$id.iv_give_awards_red);
        this.C = (CheckBox) findViewById(R$id.cb_background_play);
        this.D = (TextView) findViewById(R$id.tv_live_shelf);
        this.z.setSelected(true);
        this.C.setChecked(SysConfigInfoManager.getInstance().isEnableBackgroundPlay());
        i0();
        k0();
    }

    public /* synthetic */ void j(Object obj) {
        Intent intent = new Intent(this.f3100c, WebViewActivity.class);
        intent.putExtra("url", h0());
        intent.putExtra("title", getString(R$string.fq_anchor_college));
        startActivity(intent);
    }

    public final void j0() {
        int nobilityType = UserInfoManager.getInstance().getNobilityType();
        if (SysConfigInfoManager.getInstance().isEnableNobilityGuide() || !AppUtils.isNobilityUser(nobilityType)) {
            this.y.setImageResource(R$drawable.fq_ic_my_live_default_nobility);
        } else {
            this.y.setImageResource(AppUtils.getNobilityBadgeDrawableRes(nobilityType));
        }
    }

    public /* synthetic */ void k(Object obj) {
        f(true);
    }

    public /* synthetic */ void l(Object obj) {
        if (AppUtils.isLogin(this.f3100c)) {
            ((n0) this.f3101d).l();
        }
    }

    /* renamed from: l0 */
    public final void k0() {
        ((n0) this.f3101d).a(this.f3103f, true);
        ((n0) this.f3101d).k();
        ((n0) this.f3101d).a(true, (ResultCallBack<MessageDetailEntity>) new c());
        ((n0) this.f3101d).a((ResultCallBack<HJShopEntity>) new d(), false);
    }

    public /* synthetic */ void m(Object obj) {
        f(false);
    }

    public /* synthetic */ void n(Object obj) {
        a(HJProductBuyActivity.class);
    }

    public /* synthetic */ void o(Object obj) {
        if (this.F) {
            b(HJProductConfigActivity.class);
        } else {
            ((n0) this.f3101d).a((ResultCallBack<HJShopEntity>) new x2(this), true);
        }
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void onEventMainThread(BaseEvent baseEvent) {
        super.onEventMainThread(baseEvent);
        if (baseEvent instanceof LoginEvent) {
            i0();
            k0();
        } else if (baseEvent instanceof NobilityOpenEvent) {
            NobilityOpenEvent nobilityOpenEvent = (NobilityOpenEvent) baseEvent;
            if (nobilityOpenEvent.isOpenSuccess) {
                i(nobilityOpenEvent.toastTips);
            }
            j0();
        }
    }

    public /* synthetic */ void p(Object obj) {
        if (AppUtils.isConsumptionPermissionUser(this.f3100c)) {
            Intent intent = new Intent(this.f3100c, MyAccountActivity.class);
            intent.putExtra(ConstantUtils.IS_AUTH, this.E);
            startActivity(intent);
        }
    }

    public /* synthetic */ void q(Object obj) {
        c(WatchRecordActivity.class);
    }

    public /* synthetic */ void r(Object obj) {
        c(WearCenterActivity.class);
    }

    public /* synthetic */ void s(Object obj) {
        if (SLLiveSDK.getSingleton().sdkCallbackListener != null) {
            SLLiveSDK.getSingleton().sdkCallbackListener.onIncomeWithdrawalListener(this.f3100c);
        }
    }

    public /* synthetic */ void t(Object obj) {
        b(DedicateTopActivity.class);
    }

    public /* synthetic */ void u(Object obj) {
        b(HouseSettingActivity.class);
    }

    public /* synthetic */ void v(Object obj) {
        b(BannedSettingActivity.class);
    }

    public /* synthetic */ void b(Object obj) {
        b(LivePreNoticeActivity.class);
    }

    public final void f(boolean z) {
        Intent intent = new Intent(this.f3100c, WebViewActivity.class);
        intent.putExtra("url", AppUtils.getImgDownloadURl() + "build/business-activity.html");
        intent.putExtra("title", getString(R$string.fq_yx_business_activity_income));
        startActivity(intent);
    }

    public final void g(boolean z) {
        this.F = z;
        this.D.setText(this.F ? R$string.fq_hj_already_opened : R$string.fq_btn_open);
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public n0 z() {
        return new n0(this.f3100c, this);
    }

    public /* synthetic */ void a(Object obj) {
        c(UserGradeActivity.class);
    }

    @Override // e.t.a.h.f.g.h0
    public void b(UserEntity userEntity) {
        this.p.setText(String.format(getString(R$string.fq_lv), AppUtils.formatExpGrade(userEntity.expGrade)));
        UserInfoManager.getInstance().setNobilityType(userEntity.nobilityType);
        UserInfoManager.getInstance().setExpGrade(userEntity.expGrade);
        j0();
    }

    @Override // e.t.a.h.f.g.h0
    public void a(MyLiveEntity myLiveEntity) {
        if (myLiveEntity != null) {
            SysConfigInfoManager.getInstance().setEnableCar(myLiveEntity.openCar);
            this.E = TextUtils.equals("1", myLiveEntity.role);
            this.o.setText(this.E ? R$string.fq_already_identy : R$string.fq_no_identy);
            this.o.setTextColor(ContextCompat.getColor(this.f3100c, this.E ? R$color.fq_text_gray : R$color.fq_colorRed));
            if (this.E) {
                ((n0) this.f3101d).i();
                ((n0) this.f3101d).a(false, (ResultCallBack<MessageDetailEntity>) new b());
            }
            this.s.setVisibility(this.E ? 0 : 8);
            this.t.setVisibility(this.E ? 0 : 8);
            this.r.setVisibility(this.E ? 0 : 8);
            this.u.setVisibility(myLiveEntity.openCar ? 0 : 8);
            if (AppUtils.isEnableNobility() || myLiveEntity.openCar) {
                this.x.setVisibility(0);
            } else {
                this.x.setVisibility(8);
            }
            if (TextUtils.equals(myLiveEntity.role, "4")) {
                this.s.setVisibility(8);
                this.t.setVisibility(8);
                this.r.setVisibility(0);
                this.v.setVisibility(0);
            }
        }
    }

    @Override // e.t.a.h.f.g.h0
    public void c(AnchorEntity anchorEntity) {
        this.q.setText(String.format(getString(R$string.fq_lv), AppUtils.formatExpGrade(anchorEntity.expGrade)));
    }

    @Override // e.t.a.h.f.g.h0
    public void a(AnchorEntity anchorEntity) {
        if (anchorEntity != null) {
            int i2 = anchorEntity.isChecked;
            if (i2 == -2) {
                Intent intent = new Intent(this.f3100c, AnchorAuthActivity.class);
                intent.putExtra(ConstantUtils.AUTH_TYPE, anchorEntity.isChecked);
                startActivity(intent);
            } else if (i2 == -1 || i2 == 0) {
                Intent intent2 = new Intent(this.f3100c, AnchorAuthResultActivity.class);
                intent2.putExtra(ConstantUtils.AUTH_TYPE, anchorEntity.isChecked);
                startActivity(intent2);
            } else if (i2 == 1) {
                if (anchorEntity.isFrozenFlag()) {
                    WarnDialog.a("FROZEN_TIP").show(getSupportFragmentManager());
                } else {
                    ((n0) this.f3101d).j();
                }
            }
        }
    }

    @Override // e.t.a.h.f.g.h0
    public void a(LiveHelperAppConfigEntity liveHelperAppConfigEntity) {
        if (liveHelperAppConfigEntity == null) {
            j(R$string.fq_start_live_helper_error_tips);
        } else if (TextUtils.isEmpty(liveHelperAppConfigEntity.androidPackageName)) {
            j(R$string.fq_start_live_helper_error_tips);
        } else {
            AppUtils.toLiveHelperApp(this.f3100c, liveHelperAppConfigEntity.androidPackageName, liveHelperAppConfigEntity.startLiveAppDownloadUrl, getSupportFragmentManager());
        }
    }
}
