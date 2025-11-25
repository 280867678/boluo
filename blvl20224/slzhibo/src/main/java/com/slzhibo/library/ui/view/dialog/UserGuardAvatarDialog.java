package com.slzhibo.library.ui.view.dialog;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.http.ApiRetrofit;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.function.HttpResultFunction;
import com.slzhibo.library.http.function.ServerResultFunction;
import com.slzhibo.library.model.AnchorEntity;
import com.slzhibo.library.model.UserCardEntity;
import com.slzhibo.library.model.UserEntity;
import com.slzhibo.library.ui.view.custom.UserCardFunctionView;
import com.slzhibo.library.ui.view.custom.UserGradeView;
import com.slzhibo.library.ui.view.dialog.UserGuardAvatarDialog;
import com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.NumberUtils;
import com.slzhibo.library.utils.SysConfigInfoManager;
import com.slzhibo.library.utils.live.SimpleRxObserver;
import e.t.a.h.d.m;
import f.a.q;
import f.a.r;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public class UserGuardAvatarDialog extends BaseDialogFragment {

    /* renamed from: b  reason: collision with root package name */
    public RelativeLayout f4498b;

    /* renamed from: c  reason: collision with root package name */
    public ImageView f4499c;

    /* renamed from: d  reason: collision with root package name */
    public ImageView f4500d;

    /* renamed from: e  reason: collision with root package name */
    public ImageView f4501e;

    /* renamed from: f  reason: collision with root package name */
    public ImageView f4502f;

    /* renamed from: g  reason: collision with root package name */
    public TextView f4503g;

    /* renamed from: h  reason: collision with root package name */
    public TextView f4504h;

    /* renamed from: i  reason: collision with root package name */
    public TextView f4505i;
    public UserGradeView j;
    public UserCardFunctionView k;
    public String l;
    public String m;
    public String n;
    public String o;
    public String p;
    public String q;
    public String r;
    public String s;
    public String t;
    public boolean u;
    public int v;
    public AnchorEntity w;
    public String x = "0";
    public m y;

    /* loaded from: classes2.dex */
    public class a implements UserCardFunctionView.b {
        public a() {
        }

        @Override // com.slzhibo.library.ui.view.custom.UserCardFunctionView.b
        public void a() {
            if (UserGuardAvatarDialog.this.y != null) {
                UserGuardAvatarDialog.this.dismiss();
                UserGuardAvatarDialog.this.y.b(UserGuardAvatarDialog.this.w);
            }
        }

        @Override // com.slzhibo.library.ui.view.custom.UserCardFunctionView.b
        public void b() {
        }

        @Override // com.slzhibo.library.ui.view.custom.UserCardFunctionView.b
        public void c() {
        }

        @Override // com.slzhibo.library.ui.view.custom.UserCardFunctionView.b
        public void d() {
            if (UserGuardAvatarDialog.this.y != null) {
                UserGuardAvatarDialog.this.dismiss();
                UserGuardAvatarDialog.this.y.a(UserGuardAvatarDialog.this.r(), UserGuardAvatarDialog.this.x);
            }
        }
    }

    /* loaded from: classes2.dex */
    public class b extends SimpleRxObserver<UserCardEntity> {
        public b(Context context) {
            super(context);
        }

        /* renamed from: a */
        public void accept(UserCardEntity userCardEntity) {
            UserGuardAvatarDialog.this.k.setVisibility(0);
            boolean isAnchor = AppUtils.isAnchor(UserGuardAvatarDialog.this.q);
            UserGuardAvatarDialog.this.x = userCardEntity == null ? "0" : userCardEntity.getAchievementTotalNum();
            String str = UserGuardAvatarDialog.this.r;
            if (userCardEntity != null && !TextUtils.isEmpty(userCardEntity.getAnchorGrade())) {
                str = userCardEntity.getAnchorGrade();
                isAnchor = true;
            }
            UserGuardAvatarDialog.this.k.a(isAnchor, false, str, userCardEntity);
            if (userCardEntity != null) {
                UserGuardAvatarDialog.this.n = userCardEntity.avatar;
                GlideUtils.loadAvatar(UserGuardAvatarDialog.this.mContext, UserGuardAvatarDialog.this.f4499c, UserGuardAvatarDialog.this.n, R$drawable.fq_ic_placeholder_avatar);
                AppUtils.initUserCardDynamicMark(UserGuardAvatarDialog.this.mContext, UserGuardAvatarDialog.this.f4505i, UserGuardAvatarDialog.this.j, UserGuardAvatarDialog.this.p, UserGuardAvatarDialog.this.r, UserGuardAvatarDialog.this.v, UserGuardAvatarDialog.this.b(userCardEntity.userMark), false);
            }
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, f.a.r
        public void onError(Throwable th) {
            super.onError(th);
            UserGuardAvatarDialog.this.k.setVisibility(4);
            UserGuardAvatarDialog.this.x = "0";
            AppUtils.initUserCardDynamicMark(UserGuardAvatarDialog.this.mContext, UserGuardAvatarDialog.this.f4505i, UserGuardAvatarDialog.this.j, UserGuardAvatarDialog.this.p, UserGuardAvatarDialog.this.r, UserGuardAvatarDialog.this.v, UserGuardAvatarDialog.this.b((List<String>) null), false);
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, f.a.r
        public void onSubscribe(f.a.y.b bVar) {
            super.onSubscribe(bVar);
            UserGuardAvatarDialog.this.k.setVisibility(4);
        }
    }

    /* loaded from: classes2.dex */
    public class c extends ServerResultFunction<UserCardEntity> {
        public c(UserGuardAvatarDialog userGuardAvatarDialog) {
        }
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseRxDialogFragment
    public void getBundle(Bundle bundle) {
        super.getBundle(bundle);
        this.w = (AnchorEntity) bundle.getParcelable(ConstantUtils.RESULT_ITEM);
        this.u = getArgumentsBoolean(ConstantUtils.BUNDLE_VALUE_MANAGER, true);
        AnchorEntity anchorEntity = this.w;
        if (anchorEntity != null) {
            this.l = anchorEntity.userId;
            this.m = anchorEntity.nickname;
            this.n = anchorEntity.avatar;
            this.o = anchorEntity.sex;
            String str = anchorEntity.signature;
            this.p = anchorEntity.role;
            this.q = anchorEntity.userRole;
            this.r = anchorEntity.expGrade;
            this.s = anchorEntity.appId;
            this.t = anchorEntity.openId;
            this.v = NumberUtils.string2int(anchorEntity.guardType);
        }
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment
    public int getLayoutRes() {
        return R$layout.fq_dialog_live_user_guard_avatar;
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment
    public double getWidthScale() {
        return 0.73d;
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment
    public void initListener(final View view) {
        super.initListener(view);
        this.f4501e.setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.f.b.c3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                UserGuardAvatarDialog.this.a(view, view2);
            }
        });
        this.f4504h.setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.f.b.e3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                UserGuardAvatarDialog.this.a(view2);
            }
        });
        view.findViewById(R$id.iv_close).setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.f.b.d3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                UserGuardAvatarDialog.this.b(view2);
            }
        });
        this.k.setOnFunctionViewListener(new a());
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment
    public void initView(View view) {
        this.f4498b = (RelativeLayout) view.findViewById(R$id.rl_dialog_bg);
        this.f4499c = (ImageView) view.findViewById(R$id.iv_avatar);
        this.f4500d = (ImageView) view.findViewById(R$id.iv_avatar_bg);
        this.f4501e = (ImageView) view.findViewById(R$id.iv_manage);
        this.f4502f = (ImageView) view.findViewById(R$id.iv_gender);
        this.f4503g = (TextView) view.findViewById(R$id.tv_nick_name);
        this.f4504h = (TextView) view.findViewById(R$id.tv_homepage);
        this.k = (UserCardFunctionView) view.findViewById(R$id.corner_user_grade);
        this.f4505i = (TextView) view.findViewById(R$id.tv_mark_content);
        this.j = (UserGradeView) view.findViewById(R$id.user_grade_view);
    }

    @Override // com.slzhibo.library.utils.rxlifecycle2.components.support.RxDialogFragment, android.support.v4.app.Fragment
    public void onResume() {
        super.onResume();
        v();
        t();
    }

    public String q() {
        return this.l;
    }

    public final UserEntity r() {
        UserEntity userEntity = new UserEntity();
        userEntity.setUserId(this.l);
        userEntity.setAvatar(this.n);
        userEntity.setName(this.m);
        userEntity.setRole(this.p);
        userEntity.setUserRole(this.q);
        userEntity.setAppId(this.s);
        userEntity.setOpenId(this.t);
        return userEntity;
    }

    public final void t() {
        ApiRetrofit.getInstance().getApiService().getUserCardService(new RequestParams().getUserCardParams(this.l)).c(new c(this)).d(new HttpResultFunction()).b(f.a.f0.b.b()).a(f.a.x.c.a.a()).a((q) bindToLifecycle()).a((r) new b(this.mContext));
    }

    public final void v() {
        AppUtils.isAnchor(this.q);
        int i2 = 0;
        this.f4504h.setVisibility(SysConfigInfoManager.getInstance().isEnableUserHomepage() && !TextUtils.isEmpty(this.t) && !TextUtils.isEmpty(this.s) ? 0 : 8);
        this.f4503g.setText(this.m);
        if (AppUtils.getGenderRes(this.o) != -1) {
            this.f4502f.setImageResource(AppUtils.getGenderRes(this.o));
        }
        ImageView imageView = this.f4501e;
        if (!this.u) {
            i2 = 4;
        }
        imageView.setVisibility(i2);
        this.f4498b.setBackgroundResource(AppUtils.isYearGuard(this.v) ? R$drawable.fq_ic_dialog_bg_guard_year : R$drawable.fq_ic_dialog_bg_guard_month);
        this.f4500d.setImageResource(AppUtils.isYearGuard(this.v) ? R$drawable.fq_ic_guard_year_avatar_bg_big : R$drawable.fq_ic_guard_month_avatar_bg_big);
    }

    public /* synthetic */ void b(View view) {
        dismiss();
    }

    public static UserGuardAvatarDialog a(UserEntity userEntity, boolean z, m mVar) {
        AnchorEntity formatAnchorEntity = AppUtils.formatAnchorEntity(userEntity);
        Bundle bundle = new Bundle();
        bundle.putBoolean(ConstantUtils.BUNDLE_VALUE_MANAGER, z);
        bundle.putParcelable(ConstantUtils.RESULT_ITEM, formatAnchorEntity);
        UserGuardAvatarDialog userGuardAvatarDialog = new UserGuardAvatarDialog();
        userGuardAvatarDialog.setArguments(bundle);
        userGuardAvatarDialog.a(mVar);
        return userGuardAvatarDialog;
    }

    public final List<String> b(List<String> list) {
        ArrayList arrayList = new ArrayList();
        if (AppUtils.isAnchor(this.p) || AppUtils.isHouseManager(this.p)) {
            arrayList.add(ConstantUtils.ROLE_ICON_KEY);
        }
        if (AppUtils.isGuardUser(this.v)) {
            arrayList.add(ConstantUtils.GUARD_TYPE_ICON_KEY);
        }
        if (list != null && !list.isEmpty()) {
            arrayList.addAll(list);
        }
        arrayList.add(ConstantUtils.EXP_GRADE_ICON_KEY);
        return arrayList;
    }

    public /* synthetic */ void a(View view, View view2) {
        if (this.y != null && isRestrictionUser()) {
            this.y.b(view);
        }
    }

    public /* synthetic */ void a(View view) {
        if (isRestrictionUser()) {
            dismiss();
            UserEntity userEntity = new UserEntity();
            userEntity.setUserId(this.l);
            userEntity.setAvatar(this.n);
            userEntity.setName(this.m);
            userEntity.setSex(this.o);
            userEntity.setExpGrade(this.r);
            userEntity.setRole(this.p);
            userEntity.setAppId(this.s);
            userEntity.setOpenId(this.t);
            AppUtils.onUserHomepageListener(this.mContext, userEntity);
        }
    }

    public void a(m mVar) {
        this.y = mVar;
    }
}
