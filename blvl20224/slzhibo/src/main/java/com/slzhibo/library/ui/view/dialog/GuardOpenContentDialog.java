package com.slzhibo.library.ui.view.dialog;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.support.annotation.DrawableRes;
import android.text.Html;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.http.ApiRetrofit;
import com.slzhibo.library.http.HttpRxObserver;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.ResultCallBack;
import com.slzhibo.library.http.function.HttpResultFunction;
import com.slzhibo.library.http.function.ServerResultFunction;
import com.slzhibo.library.model.GuardItemEntity;
import com.slzhibo.library.model.MyAccountEntity;
import com.slzhibo.library.ui.activity.home.WebViewActivity;
import com.slzhibo.library.ui.view.custom.GuardChangeTitleView;
import com.slzhibo.library.ui.view.dialog.GuardOpenContentDialog;
import com.slzhibo.library.ui.view.dialog.base.BaseBottomDialogFragment;
import com.slzhibo.library.ui.view.widget.StateView;
import com.slzhibo.library.ui.view.widget.pop.basepopup.QuickPopupBuilder;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.NumberUtils;
import com.slzhibo.library.utils.live.SimpleRxObserver;
import com.slzhibo.library.utils.transformations.RoundedCornersTransformation;
import e.t.a.h.f.b.v3;
import e.t.a.h.f.b.w3;
import e.t.a.h.f.b.x3;
import e.t.a.h.f.b.y3;
import e.t.a.h.f.k.y.a.k;
import e.t.a.i.v;
import f.a.m;
import f.a.q;
import f.a.r;
import java.util.List;

/* loaded from: classes2.dex */
public class GuardOpenContentDialog extends BaseBottomDialogFragment {
    public String A;
    public boolean B;
    public GuardItemEntity C;
    public h D;
    public QuickPopupBuilder E;
    public String F;

    /* renamed from: f  reason: collision with root package name */
    public ImageView f4174f;

    /* renamed from: g  reason: collision with root package name */
    public GuardChangeTitleView f4175g;

    /* renamed from: h  reason: collision with root package name */
    public GuardChangeTitleView f4176h;

    /* renamed from: i  reason: collision with root package name */
    public GuardChangeTitleView f4177i;
    public StateView j;
    public TextView k;
    public TextView l;
    public TextView m;
    public TextView n;
    public TextView o;
    public TextView p;
    public TextView q;
    public FrameLayout r;
    public ImageView s;
    public QuickPopupBuilder t;
    public QuickPopupBuilder u;
    public QuickPopupBuilder v;
    public QuickPopupBuilder w;
    public GuardItemEntity y;
    public String x = "";
    public String z = "0";

    /* loaded from: classes2.dex */
    public class a extends SimpleRxObserver<MyAccountEntity> {
        public a(Context context) {
            super(context);
        }

        /* renamed from: a */
        public void accept(MyAccountEntity myAccountEntity) {
            String str = "0";
            String accountBalance = myAccountEntity == null ? str : myAccountEntity.getAccountBalance();
            GuardOpenContentDialog guardOpenContentDialog = GuardOpenContentDialog.this;
            if (myAccountEntity != null) {
                str = myAccountEntity.getAccountBalance();
            }
            guardOpenContentDialog.z = str;
            GuardOpenContentDialog.this.k.setText(Html.fromHtml(GuardOpenContentDialog.this.mContext.getString(R$string.fq_my_money_str, AppUtils.formatDisplayPrice(accountBalance, true))));
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, f.a.r
        public void onError(Throwable th) {
            super.onError(th);
            GuardOpenContentDialog.this.k.setText(Html.fromHtml(GuardOpenContentDialog.this.mContext.getString(R$string.fq_my_money_str, GuardOpenContentDialog.this.getString(R$string.fq_userover_loading_fail))));
        }
    }

    /* loaded from: classes2.dex */
    public class b extends ServerResultFunction<MyAccountEntity> {
        public b(GuardOpenContentDialog guardOpenContentDialog) {
        }
    }

    /* loaded from: classes2.dex */
    public class c extends ServerResultFunction<List<GuardItemEntity>> {
        public c(GuardOpenContentDialog guardOpenContentDialog) {
        }
    }

    /* loaded from: classes2.dex */
    public class d extends ServerResultFunction<GuardItemEntity> {
        public d(GuardOpenContentDialog guardOpenContentDialog) {
        }
    }

    /* loaded from: classes2.dex */
    public class e implements ResultCallBack<List<GuardItemEntity>> {
        public e() {
        }

        /* renamed from: a */
        public void onSuccess(List<GuardItemEntity> list) {
            if (list != null) {
                GuardOpenContentDialog.this.b(list);
            }
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i2, String str) {
        }
    }

    /* loaded from: classes2.dex */
    public class f implements ResultCallBack<GuardItemEntity> {
        public f() {
        }

        /* renamed from: a */
        public void onSuccess(GuardItemEntity guardItemEntity) {
            if (GuardOpenContentDialog.this.D != null) {
                GuardOpenContentDialog.this.dismiss();
                if (guardItemEntity == null || TextUtils.isEmpty(guardItemEntity.getAccountBalance())) {
                    GuardOpenContentDialog.this.D.j();
                } else {
                    GuardOpenContentDialog.this.D.b(guardItemEntity);
                }
            }
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i2, String str) {
            if (GuardOpenContentDialog.this.D != null) {
                GuardOpenContentDialog.this.dismiss();
                GuardOpenContentDialog.this.showToast(str);
                GuardOpenContentDialog.this.D.j();
            }
        }
    }

    /* loaded from: classes2.dex */
    public class g extends ServerResultFunction<GuardItemEntity> {
        public g(GuardOpenContentDialog guardOpenContentDialog) {
        }
    }

    /* loaded from: classes2.dex */
    public interface h {
        void b(GuardItemEntity guardItemEntity);

        void j();
    }

    private void setOpenGuardCallbackListener(h hVar) {
        this.D = hVar;
    }

    public /* synthetic */ boolean g(View view) {
        QuickPopupBuilder quickPopupBuilder = this.E;
        if (quickPopupBuilder == null) {
            return false;
        }
        quickPopupBuilder.a(TextUtils.equals("3", this.F) ? R$layout.fq_dialog_pop_guard_year_chat_bg : R$layout.fq_dialog_pop_guard_week_chat_bg);
        this.E.a(this.m);
        return false;
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseBottomDialogFragment
    public double getHeightScale() {
        return -2.0d;
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseBottomDialogFragment
    public int getLayoutRes() {
        return R$layout.fq_dialog_open_guard;
    }

    public /* synthetic */ boolean h(View view) {
        QuickPopupBuilder quickPopupBuilder = this.w;
        if (quickPopupBuilder == null) {
            return false;
        }
        quickPopupBuilder.a(this.n);
        return false;
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseBottomDialogFragment
    public void initListener(View view) {
        super.initListener(view);
        this.f4175g.setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.f.b.t0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                GuardOpenContentDialog.this.a(view2);
            }
        });
        this.f4176h.setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.f.b.q0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                GuardOpenContentDialog.this.b(view2);
            }
        });
        this.f4177i.setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.f.b.p0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                GuardOpenContentDialog.this.c(view2);
            }
        });
        this.l.setOnLongClickListener(new View.OnLongClickListener() { // from class: e.t.a.h.f.b.o0
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view2) {
                return GuardOpenContentDialog.this.d(view2);
            }
        });
        this.p.setOnLongClickListener(new View.OnLongClickListener() { // from class: e.t.a.h.f.b.s0
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view2) {
                return GuardOpenContentDialog.this.e(view2);
            }
        });
        this.m.setOnLongClickListener(new View.OnLongClickListener() { // from class: e.t.a.h.f.b.u0
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view2) {
                return GuardOpenContentDialog.this.f(view2);
            }
        });
        this.q.setOnLongClickListener(new View.OnLongClickListener() { // from class: e.t.a.h.f.b.x0
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view2) {
                return GuardOpenContentDialog.this.g(view2);
            }
        });
        this.n.setOnLongClickListener(new View.OnLongClickListener() { // from class: e.t.a.h.f.b.w0
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view2) {
                return GuardOpenContentDialog.this.h(view2);
            }
        });
        v.a().a(this.o, 500, new v.c() { // from class: e.t.a.h.f.b.m0
            @Override // e.t.a.i.v.c
            public final void a(Object obj) {
                GuardOpenContentDialog.this.b(obj);
            }
        });
        v.a().a(view.findViewById(R$id.tv_guard_rule), 500, new v.c() { // from class: e.t.a.h.f.b.r0
            @Override // e.t.a.i.v.c
            public final void a(Object obj) {
                GuardOpenContentDialog.this.c(obj);
            }
        });
        v.a().a(this.k, 500, new v.c() { // from class: e.t.a.h.f.b.n0
            @Override // e.t.a.i.v.c
            public final void a(Object obj) {
                GuardOpenContentDialog.this.a(obj);
            }
        });
        this.j.setOnRetryClickListener(new StateView.e() { // from class: e.t.a.h.f.b.v0
            @Override // com.slzhibo.library.ui.view.widget.StateView.e
            public final void a() {
                GuardOpenContentDialog.this.v();
            }
        });
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseBottomDialogFragment
    public void initView(View view) {
        this.y = (GuardItemEntity) getArguments().getParcelable("serItem");
        GuardItemEntity guardItemEntity = this.y;
        if (guardItemEntity != null) {
            this.x = guardItemEntity.anchorId;
            this.A = guardItemEntity.liveCount;
        }
        this.f4174f = (ImageView) view.findViewById(R$id.iv_cover);
        this.f4175g = (GuardChangeTitleView) view.findViewById(R$id.tv_week);
        this.f4176h = (GuardChangeTitleView) view.findViewById(R$id.tv_month);
        this.f4177i = (GuardChangeTitleView) view.findViewById(R$id.tv_year);
        this.k = (TextView) view.findViewById(R$id.tv_money);
        this.l = (TextView) view.findViewById(R$id.tv_identity);
        this.p = (TextView) view.findViewById(R$id.tv_join);
        this.m = (TextView) view.findViewById(R$id.tv_privilege);
        this.n = (TextView) view.findViewById(R$id.tv_gift);
        this.q = (TextView) view.findViewById(R$id.tv_guard_chat_bg);
        this.o = (TextView) view.findViewById(R$id.tv_open);
        this.s = (ImageView) view.findViewById(R$id.iv_guard_type);
        this.r = (FrameLayout) view.findViewById(R$id.fl_avatar_bg);
        this.j = StateView.a((ViewGroup) view.findViewById(R$id.fl_content_view));
        a(R$drawable.fq_ic_guard_top_bg_1);
        t();
        r();
        v();
    }

    @Override // com.slzhibo.library.utils.rxlifecycle2.components.support.RxDialogFragment, android.support.v4.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        if (this.D != null) {
            this.D = null;
        }
    }

    public final void r() {
        this.k.setText(getString(R$string.fq_userover_loading));
        ApiRetrofit.getInstance().getApiService().getQueryBalanceService(new RequestParams().getDefaultParams()).c(new b(this)).d(new HttpResultFunction()).b(f.a.f0.b.b()).a(f.a.x.c.a.a()).a((q) bindToLifecycle()).a((r) new a(this.mContext));
    }

    public final void t() {
        QuickPopupBuilder a2 = QuickPopupBuilder.a(this).a(R$layout.fq_dialog_pop_guard_identity);
        k kVar = new k();
        kVar.b(48);
        this.t = a2.a(kVar);
        QuickPopupBuilder a3 = QuickPopupBuilder.a(this).a(R$layout.fq_dialog_pop_guard_join);
        k kVar2 = new k();
        kVar2.b(49);
        this.u = a3.a(kVar2);
        QuickPopupBuilder a4 = QuickPopupBuilder.a(this);
        k kVar3 = new k();
        kVar3.b(51);
        this.E = a4.a(kVar3);
        QuickPopupBuilder a5 = QuickPopupBuilder.a(this).a(R$layout.fq_dialog_pop_guard_privilege);
        k kVar4 = new k();
        kVar4.b(49);
        this.v = a5.a(kVar4);
        QuickPopupBuilder a6 = QuickPopupBuilder.a(this).a(R$layout.fq_dialog_pop_guard_gift);
        k kVar5 = new k();
        kVar5.b(48);
        this.w = a6.a(kVar5);
    }

    /* renamed from: w */
    public final void v() {
        m.b(ApiRetrofit.getInstance().getApiService().getIsOpenWeekGuardService(new RequestParams().getDefaultParams()).c(new d(this)).d(new HttpResultFunction()), ApiRetrofit.getInstance().getApiService().getGuardListService(new RequestParams().getAppIdParams()).c(new c(this)).d(new HttpResultFunction()), new f.a.a0.b() { // from class: e.t.a.h.f.b.y0
            @Override // f.a.a0.b
            public final Object apply(Object obj, Object obj2) {
                return GuardOpenContentDialog.this.a((GuardItemEntity) obj, (List) obj2);
            }
        }).b(f.a.f0.b.b()).a(f.a.x.c.a.a()).a((q) bindToLifecycle()).a((r) new HttpRxObserver(this.mContext, (ResultCallBack) new e(), this.j, true));
    }

    public /* synthetic */ void b(View view) {
        b("2");
    }

    public /* synthetic */ void c(View view) {
        b("3");
    }

    public /* synthetic */ boolean d(View view) {
        QuickPopupBuilder quickPopupBuilder = this.t;
        if (quickPopupBuilder == null) {
            return false;
        }
        quickPopupBuilder.a(this.l);
        return false;
    }

    public /* synthetic */ boolean e(View view) {
        QuickPopupBuilder quickPopupBuilder = this.u;
        if (quickPopupBuilder == null) {
            return false;
        }
        quickPopupBuilder.a(this.p);
        return false;
    }

    public /* synthetic */ boolean f(View view) {
        QuickPopupBuilder quickPopupBuilder = this.v;
        if (quickPopupBuilder == null) {
            return false;
        }
        quickPopupBuilder.a(this.m);
        return false;
    }

    public /* synthetic */ void b(Object obj) {
        GuardItemEntity guardItemEntity;
        if (this.f4175g.isSelected()) {
            this.C = this.f4175g.getGuardItemEntity();
        } else if (this.f4176h.isSelected()) {
            this.C = this.f4176h.getGuardItemEntity();
        } else if (this.f4177i.isSelected()) {
            this.C = this.f4177i.getGuardItemEntity();
        }
        if (this.y == null || (guardItemEntity = this.C) == null) {
            showToast(getString(R$string.fq_guard_select_type));
        } else if (NumberUtils.string2Double(guardItemEntity.price) > NumberUtils.string2Double(this.z)) {
            RechargeDialog.a(this.mContext.getString(R$string.fq_guard_money_not_enough), new v3(this)).show(getFragmentManager());
        } else {
            GuardItemEntity guardItemEntity2 = this.y;
            GuardItemEntity guardItemEntity3 = this.C;
            guardItemEntity2.price = guardItemEntity3.price;
            guardItemEntity2.name = a(guardItemEntity3.name);
            GuardItemEntity guardItemEntity4 = this.C;
            GuardItemEntity guardItemEntity5 = this.y;
            guardItemEntity4.expGrade = guardItemEntity5.expGrade;
            int string2int = NumberUtils.string2int(guardItemEntity5.userGuardType);
            int string2int2 = NumberUtils.string2int(this.C.type);
            if (string2int == 0) {
                GuardOpenTipsDialog.a(12, this.y, new w3(this)).show(getFragmentManager());
            } else if (string2int == string2int2) {
                GuardOpenTipsDialog.a(13, this.y, new x3(this)).show(getFragmentManager());
            } else if (string2int < string2int2) {
                GuardOpenTipsDialog.a(15, this.y, new y3(this)).show(getFragmentManager());
            } else if (string2int > string2int2) {
                GuardOpenTipsDialog.a(14).show(getFragmentManager());
            }
        }
    }

    public /* synthetic */ void c(Object obj) {
        Intent intent = new Intent(this.mContext, WebViewActivity.class);
        intent.putExtra(ConstantUtils.WEB_VIEW_FROM_SERVICE, true);
        intent.putExtra("url", ConstantUtils.APP_PARAM_GUARD_RULE);
        intent.putExtra("title", getString(R$string.fq_guard_rule));
        this.mContext.startActivity(intent);
    }

    public final void d(GuardItemEntity guardItemEntity) {
        ApiRetrofit.getInstance().getApiService().getOpenGuardService(new RequestParams().getOpenGuardParams(guardItemEntity, this.A)).c(new g(this)).d(new HttpResultFunction()).b(f.a.f0.b.b()).a(f.a.x.c.a.a()).a((q) bindToLifecycle()).a((r) new HttpRxObserver(this.mContext, new f(), true));
    }

    public static GuardOpenContentDialog a(GuardItemEntity guardItemEntity, h hVar) {
        Bundle bundle = new Bundle();
        GuardOpenContentDialog guardOpenContentDialog = new GuardOpenContentDialog();
        bundle.putParcelable("serItem", guardItemEntity);
        guardOpenContentDialog.setArguments(bundle);
        guardOpenContentDialog.setOpenGuardCallbackListener(hVar);
        return guardOpenContentDialog;
    }

    public final void c(GuardItemEntity guardItemEntity) {
        if (guardItemEntity != null) {
            this.o.setText(NumberUtils.string2int(this.y.userGuardType) == NumberUtils.string2int(guardItemEntity.type) ? R$string.fq_guard_renewal_fee : R$string.fq_guard_open);
        }
    }

    public /* synthetic */ void a(View view) {
        b("1");
    }

    public /* synthetic */ void a(Object obj) {
        r();
    }

    public final void a(@DrawableRes int i2) {
        GlideUtils.loadRoundCornersImage(this.mContext, this.f4174f, i2, 10, RoundedCornersTransformation.CornerType.TOP);
    }

    public /* synthetic */ List a(GuardItemEntity guardItemEntity, List list) throws Exception {
        this.B = guardItemEntity.isOpenWeekGuardBoolean();
        return list;
    }

    public final String a(String str) {
        GuardItemEntity guardItemEntity = this.C;
        if (guardItemEntity == null) {
            return str;
        }
        String str2 = guardItemEntity.type;
        char c2 = 65535;
        switch (str2.hashCode()) {
            case 49:
                if (str2.equals("1")) {
                    c2 = 0;
                    break;
                }
                break;
            case 50:
                if (str2.equals("2")) {
                    c2 = 1;
                    break;
                }
                break;
            case 51:
                if (str2.equals("3")) {
                    c2 = 2;
                    break;
                }
                break;
        }
        if (c2 == 0) {
            return this.mContext.getString(R$string.fq_guard_week_money);
        }
        if (c2 != 1) {
            return c2 != 2 ? str : this.mContext.getString(R$string.fq_guard_year_money);
        }
        return this.mContext.getString(R$string.fq_guard_month_money);
    }

    public final void b(List<GuardItemEntity> list) {
        for (GuardItemEntity guardItemEntity : list) {
            String str = guardItemEntity.type;
            char c2 = 65535;
            switch (str.hashCode()) {
                case 49:
                    if (str.equals("1")) {
                        c2 = 0;
                        break;
                    }
                    break;
                case 50:
                    if (str.equals("2")) {
                        c2 = 1;
                        break;
                    }
                    break;
                case 51:
                    if (str.equals("3")) {
                        c2 = 2;
                        break;
                    }
                    break;
            }
            if (c2 != 0) {
                if (c2 == 1) {
                    this.f4176h.setVisibility(0);
                    this.f4176h.a(guardItemEntity, this.x);
                    b(this.y.userGuardType);
                } else if (c2 == 2) {
                    this.f4177i.setVisibility(0);
                    this.f4177i.a(guardItemEntity, this.x);
                    if (this.f4175g.getVisibility() == 0 || this.f4176h.getVisibility() == 0) {
                        b(this.y.userGuardType);
                    } else {
                        b("3");
                    }
                }
            } else if (!this.B) {
                this.f4175g.setVisibility(0);
                this.f4175g.a(guardItemEntity, this.x);
                b(this.y.userGuardType);
            }
        }
    }

    public final void b(String str) {
        this.F = str;
        a(TextUtils.equals(str, "3") ? R$drawable.fq_ic_guard_top_bg_2 : R$drawable.fq_ic_guard_top_bg_1);
        this.r.setBackgroundResource(TextUtils.equals(str, "3") ? R$drawable.fq_shape_guard_avatar_bg_circle_2 : R$drawable.fq_shape_guard_avatar_bg_circle_1);
        this.s.setImageResource(TextUtils.equals(str, "3") ? R$drawable.fq_ic_live_msg_year_guard : R$drawable.fq_ic_live_msg_mouth_guard);
        this.f4175g.a(TextUtils.equals(str, "0") || TextUtils.equals(str, "1"));
        this.f4176h.a(TextUtils.equals(str, "2"));
        this.f4177i.a(TextUtils.equals(str, "3"));
        this.m.setSelected(TextUtils.equals(str, "3"));
        char c2 = 65535;
        switch (str.hashCode()) {
            case 49:
                if (str.equals("1")) {
                    c2 = 0;
                    break;
                }
                break;
            case 50:
                if (str.equals("2")) {
                    c2 = 1;
                    break;
                }
                break;
            case 51:
                if (str.equals("3")) {
                    c2 = 2;
                    break;
                }
                break;
        }
        if (c2 == 0) {
            c(this.f4175g.getGuardItemEntity());
        } else if (c2 == 1) {
            c(this.f4176h.getGuardItemEntity());
        } else if (c2 == 2) {
            c(this.f4177i.getGuardItemEntity());
        }
    }
}
