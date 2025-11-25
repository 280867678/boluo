package com.slzhibo.library.ui.view.dialog;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.http.ApiRetrofit;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.function.HttpResultFunction;
import com.slzhibo.library.http.function.ServerResultFunction;
import com.slzhibo.library.model.AnchorEntity;
import com.slzhibo.library.model.UserCardEntity;
import com.slzhibo.library.model.UserEntity;
import com.slzhibo.library.ui.activity.live.AnchorImpressionActivity;
import com.slzhibo.library.ui.view.custom.UserCardFunctionView;
import com.slzhibo.library.ui.view.custom.UserGradeView;
import com.slzhibo.library.ui.view.dialog.UserNormalAvatarDialog;
import com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.NumberUtils;
import com.slzhibo.library.utils.SysConfigInfoManager;
import com.slzhibo.library.utils.UserInfoManager;
import com.slzhibo.library.utils.live.SimpleRxObserver;
import e.t.a.h.d.m;
import f.a.q;
import f.a.r;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public class UserNormalAvatarDialog extends BaseDialogFragment {
    public String A;
    public String B;
    public boolean C;
    public AnchorEntity G;
    public m H;

    /* renamed from: b  reason: collision with root package name */
    public ImageView f4518b;

    /* renamed from: c  reason: collision with root package name */
    public ImageView f4519c;

    /* renamed from: d  reason: collision with root package name */
    public TextView f4520d;

    /* renamed from: e  reason: collision with root package name */
    public TextView f4521e;

    /* renamed from: f  reason: collision with root package name */
    public LinearLayout f4522f;

    /* renamed from: g  reason: collision with root package name */
    public LinearLayout f4523g;

    /* renamed from: h  reason: collision with root package name */
    public LinearLayout f4524h;

    /* renamed from: i  reason: collision with root package name */
    public ImageView f4525i;
    public TextView j;
    public TextView k;
    public FrameLayout l;
    public TextView m;
    public TextView n;
    public TextView o;
    public UserGradeView p;
    public UserCardFunctionView q;
    public String t;
    public String u;
    public String v;
    public String w;
    public String x;
    public String y;
    public String z;
    public int r = 2;
    public String s = "0";
    public boolean D = false;
    public boolean E = false;
    public int F = 0;

    /* loaded from: classes2.dex */
    public class a implements UserCardFunctionView.b {
        public a() {
        }

        @Override // com.slzhibo.library.ui.view.custom.UserCardFunctionView.b
        public void a() {
            if (UserNormalAvatarDialog.this.H != null) {
                UserNormalAvatarDialog.this.dismiss();
                UserNormalAvatarDialog.this.H.b(UserNormalAvatarDialog.this.G);
            }
        }

        @Override // com.slzhibo.library.ui.view.custom.UserCardFunctionView.b
        public void b() {
            if (UserNormalAvatarDialog.this.H != null) {
                UserNormalAvatarDialog.this.H.a();
            }
        }

        @Override // com.slzhibo.library.ui.view.custom.UserCardFunctionView.b
        public void c() {
            if (UserNormalAvatarDialog.this.isRestrictionUser() && !AppUtils.isAnchorLiveType(UserNormalAvatarDialog.this.r)) {
                UserNormalAvatarDialog.this.dismiss();
                Intent intent = new Intent(UserNormalAvatarDialog.this.mContext, AnchorImpressionActivity.class);
                intent.putExtra(ConstantUtils.RESULT_ITEM, AppUtils.getAnchorImpressionEntity(UserNormalAvatarDialog.this.G));
                UserNormalAvatarDialog.this.mContext.startActivity(intent);
            }
        }

        @Override // com.slzhibo.library.ui.view.custom.UserCardFunctionView.b
        public void d() {
            if (UserNormalAvatarDialog.this.H != null) {
                UserNormalAvatarDialog.this.dismiss();
                UserNormalAvatarDialog.this.H.a(UserNormalAvatarDialog.this.t(), UserNormalAvatarDialog.this.s);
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
            boolean z = false;
            UserNormalAvatarDialog.this.q.setVisibility(0);
            boolean isAnchor = AppUtils.isAnchor(UserNormalAvatarDialog.this.y);
            if (isAnchor && UserNormalAvatarDialog.this.D) {
                z = true;
            }
            UserNormalAvatarDialog.this.s = userCardEntity == null ? "0" : userCardEntity.getAchievementTotalNum();
            String str = UserNormalAvatarDialog.this.z;
            if (userCardEntity != null && !TextUtils.isEmpty(userCardEntity.getAnchorGrade())) {
                str = userCardEntity.getAnchorGrade();
                isAnchor = true;
            }
            UserNormalAvatarDialog.this.q.a(isAnchor, z, str, userCardEntity);
            if (userCardEntity != null) {
                UserNormalAvatarDialog.this.v = userCardEntity.avatar;
                GlideUtils.loadAvatar(UserNormalAvatarDialog.this.mContext, UserNormalAvatarDialog.this.f4518b, UserNormalAvatarDialog.this.v, R$drawable.fq_ic_placeholder_avatar);
                AppUtils.initUserCardDynamicMark(UserNormalAvatarDialog.this.mContext, UserNormalAvatarDialog.this.o, UserNormalAvatarDialog.this.p, UserNormalAvatarDialog.this.x, UserNormalAvatarDialog.this.z, 0, UserNormalAvatarDialog.this.b(userCardEntity.userMark), false);
            }
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, f.a.r
        public void onError(Throwable th) {
            super.onError(th);
            th.printStackTrace();
            UserNormalAvatarDialog.this.q.setVisibility(4);
            UserNormalAvatarDialog.this.s = "0";
            AppUtils.initUserCardDynamicMark(UserNormalAvatarDialog.this.mContext, UserNormalAvatarDialog.this.o, UserNormalAvatarDialog.this.p, UserNormalAvatarDialog.this.x, UserNormalAvatarDialog.this.z, 0, UserNormalAvatarDialog.this.b((List<String>) null), false);
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, f.a.r
        public void onSubscribe(f.a.y.b bVar) {
            super.onSubscribe(bVar);
            UserNormalAvatarDialog.this.q.setVisibility(4);
        }
    }

    /* loaded from: classes2.dex */
    public class c extends ServerResultFunction<UserCardEntity> {
        public c(UserNormalAvatarDialog userNormalAvatarDialog) {
        }
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseRxDialogFragment
    public void getBundle(Bundle bundle) {
        super.getBundle(bundle);
        this.G = (AnchorEntity) bundle.getParcelable(ConstantUtils.RESULT_ITEM);
        this.C = getArgumentsBoolean(ConstantUtils.BUNDLE_VALUE_MANAGER, true);
        this.E = getArgumentsBoolean(ConstantUtils.BUNDLE_VALUE_REPORT, false);
        this.D = getArgumentsBoolean(ConstantUtils.BUNDLE_VALUE_IMPRESSION, false);
        this.r = bundle.getInt(ConstantUtils.BUNDLE_VALUE_LIVE_TYPE, 2);
        AnchorEntity anchorEntity = this.G;
        if (anchorEntity != null) {
            this.t = anchorEntity.userId;
            this.u = anchorEntity.nickname;
            this.v = anchorEntity.avatar;
            this.w = anchorEntity.sex;
            String str = anchorEntity.signature;
            this.x = anchorEntity.role;
            this.y = anchorEntity.userRole;
            this.z = anchorEntity.expGrade;
            this.A = anchorEntity.appId;
            this.B = anchorEntity.openId;
        }
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment
    public int getLayoutRes() {
        return R$layout.fq_dialog_live_user_normal_avatar;
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment
    public double getWidthScale() {
        return 0.73d;
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment
    public void initListener(View view) {
        super.initListener(view);
        view.findViewById(R$id.iv_close).setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.f.b.m3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                UserNormalAvatarDialog.this.a(view2);
            }
        });
        this.k.setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.f.b.k3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                UserNormalAvatarDialog.this.b(view2);
            }
        });
        this.l.setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.f.b.n3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                UserNormalAvatarDialog.this.c(view2);
            }
        });
        this.m.setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.f.b.l3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                UserNormalAvatarDialog.this.d(view2);
            }
        });
        this.q.setOnFunctionViewListener(new a());
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment
    public void initView(View view) {
        this.f4518b = (ImageView) view.findViewById(R$id.iv_avatar);
        this.f4519c = (ImageView) view.findViewById(R$id.iv_gender);
        this.f4520d = (TextView) view.findViewById(R$id.tv_nick_name);
        this.f4521e = (TextView) view.findViewById(R$id.tv_room_number);
        this.f4522f = (LinearLayout) view.findViewById(R$id.ll_bottom_bg);
        this.f4523g = (LinearLayout) view.findViewById(R$id.ll_attention_fans_bg);
        this.f4524h = (LinearLayout) view.findViewById(R$id.ll_user_icon_bg);
        this.f4525i = (ImageView) view.findViewById(R$id.iv_more);
        this.q = (UserCardFunctionView) view.findViewById(R$id.corner_user_grade);
        this.n = (TextView) view.findViewById(R$id.tv_report);
        this.j = (TextView) view.findViewById(R$id.tv_fans_num);
        this.k = (TextView) view.findViewById(R$id.tv_manage);
        this.l = (FrameLayout) view.findViewById(R$id.rl_manage_btn);
        this.m = (TextView) view.findViewById(R$id.tv_homepage);
        this.o = (TextView) view.findViewById(R$id.tv_mark_content);
        this.p = (UserGradeView) view.findViewById(R$id.user_grade_view);
    }

    @Override // com.slzhibo.library.utils.rxlifecycle2.components.support.RxDialogFragment, android.support.v4.app.Fragment
    public void onResume() {
        super.onResume();
        w();
        v();
    }

    public final UserEntity t() {
        UserEntity userEntity = new UserEntity();
        userEntity.setUserId(this.t);
        userEntity.setAvatar(this.v);
        userEntity.setName(this.u);
        userEntity.setRole(this.x);
        userEntity.setUserRole(this.y);
        userEntity.setAppId(this.A);
        userEntity.setOpenId(this.B);
        return userEntity;
    }

    public final void v() {
        ApiRetrofit.getInstance().getApiService().getUserCardService(new RequestParams().getUserCardParams(this.t)).c(new c(this)).d(new HttpResultFunction()).b(f.a.f0.b.b()).a(f.a.x.c.a.a()).a((q) bindToLifecycle()).a((r) new b(this.mContext));
    }

    public final void w() {
        boolean isAnchor = AppUtils.isAnchor(this.y);
        boolean z = SysConfigInfoManager.getInstance().isEnableUserHomepage() && !TextUtils.isEmpty(this.B) && !TextUtils.isEmpty(this.A);
        this.l.setVisibility(this.C ? 0 : 4);
        this.m.setVisibility(SysConfigInfoManager.getInstance().isEnableAnchorHomepage() ? 0 : 8);
        this.f4520d.setText(this.u);
        if (AppUtils.getGenderRes(this.w) != -1) {
            this.f4519c.setImageResource(AppUtils.getGenderRes(this.w));
        }
        AnchorEntity anchorEntity = this.G;
        if (anchorEntity == null || !isAnchor) {
            this.f4524h.setVisibility(0);
            this.f4523g.setVisibility(8);
            this.n.setVisibility(4);
            this.f4525i.setVisibility(0);
            if (z) {
                this.f4522f.setVisibility(0);
                this.k.setVisibility(8);
                this.m.setVisibility(0);
            } else {
                this.f4522f.setVisibility(8);
            }
        } else {
            this.u = anchorEntity.nickname;
            this.w = anchorEntity.sex;
            this.z = anchorEntity.expGrade;
            this.f4524h.setVisibility(8);
            this.f4522f.setVisibility(0);
            this.f4523g.setVisibility(0);
            this.F = NumberUtils.string2int(this.G.followerCount, 0);
            this.f4521e.setText(getString(R$string.fq_room_id, this.G.liveId));
            this.j.setText(q());
            this.k.setText(this.G.isAttention() ? R$string.fq_home_btn_attention_yes : R$string.fq_home_btn_attention);
            this.k.setVisibility(TextUtils.equals(this.G.userId, UserInfoManager.getInstance().getUserId()) ? 8 : 0);
            this.k.setSelected(this.G.isAttention());
            this.m.setVisibility(z ? 0 : 8);
            if (this.E) {
                this.f4525i.setVisibility(4);
                this.n.setVisibility((TextUtils.equals(this.G.userId, UserInfoManager.getInstance().getUserId()) || !SysConfigInfoManager.getInstance().isEnableReport()) ? 8 : 0);
            } else {
                this.f4525i.setVisibility(0);
                this.n.setVisibility(4);
            }
            if (AppUtils.isAnchorLiveType(this.r)) {
                this.l.setVisibility(8);
                this.f4522f.setVisibility(8);
            } else if (TextUtils.isEmpty(this.G.liveId)) {
                this.f4524h.setVisibility(0);
                this.f4523g.setVisibility(8);
                this.n.setVisibility(4);
                this.f4525i.setVisibility(0);
                if (z) {
                    this.k.setVisibility(8);
                    this.m.setVisibility(0);
                } else {
                    this.f4522f.setVisibility(8);
                }
            }
        }
        if (this.f4524h.getVisibility() == 0) {
            this.o.setText("");
            this.p.a(this.z);
        }
    }

    public /* synthetic */ void c(View view) {
        if (this.H != null && isRestrictionUser()) {
            this.H.b(view);
        }
    }

    public /* synthetic */ void d(View view) {
        if (isRestrictionUser()) {
            dismiss();
            AppUtils.onUserHomepageListener(this.mContext, this.G);
        }
    }

    public final String q() {
        return getString(R$string.fq_fans) + ConstantUtils.PLACEHOLDER_STR_ONE + AppUtils.formatTenThousandUnit(String.valueOf(this.F));
    }

    public String r() {
        return this.t;
    }

    public /* synthetic */ void b(View view) {
        if (this.H == null) {
            return;
        }
        if (AppUtils.isAnchorLiveType(this.r)) {
            this.H.c(view);
        } else if (isRestrictionUser() && this.G != null && AppUtils.isAttentionUser(getContext(), this.G.userId)) {
            this.H.c(view);
            boolean isSelected = view.isSelected();
            int i2 = this.F;
            this.F = isSelected ? i2 + 1 : i2 - 1;
            if (this.F < 0) {
                this.F = 0;
            }
            this.k.setSelected(isSelected);
            this.k.setText(!isSelected ? R$string.fq_home_btn_attention : R$string.fq_home_btn_attention_yes);
            this.j.setText(q());
        }
    }

    public static UserNormalAvatarDialog a(UserEntity userEntity, boolean z, m mVar) {
        AnchorEntity formatAnchorEntity = AppUtils.formatAnchorEntity(userEntity);
        if (AppUtils.isAnchor(userEntity.getUserRole())) {
            return a(formatAnchorEntity, 2, z, false, false, mVar);
        }
        Bundle bundle = new Bundle();
        bundle.putBoolean(ConstantUtils.BUNDLE_VALUE_MANAGER, z);
        bundle.putBoolean(ConstantUtils.BUNDLE_VALUE_IMPRESSION, false);
        bundle.putBoolean(ConstantUtils.BUNDLE_VALUE_REPORT, false);
        bundle.putInt(ConstantUtils.BUNDLE_VALUE_LIVE_TYPE, 2);
        bundle.putParcelable(ConstantUtils.RESULT_ITEM, formatAnchorEntity);
        UserNormalAvatarDialog userNormalAvatarDialog = new UserNormalAvatarDialog();
        userNormalAvatarDialog.setArguments(bundle);
        userNormalAvatarDialog.a(mVar);
        return userNormalAvatarDialog;
    }

    public static UserNormalAvatarDialog a(AnchorEntity anchorEntity, m mVar) {
        return a(anchorEntity, 2, mVar);
    }

    public static UserNormalAvatarDialog a(AnchorEntity anchorEntity, int i2, m mVar) {
        return a(anchorEntity, i2, true, true, true, mVar);
    }

    public static UserNormalAvatarDialog a(AnchorEntity anchorEntity, int i2, boolean z, boolean z2, boolean z3, m mVar) {
        Bundle bundle = new Bundle();
        if (AppUtils.isAnchorLiveType(i2)) {
            String str = "1";
            anchorEntity.userRole = str;
            if (!TextUtils.isEmpty(anchorEntity.role)) {
                str = anchorEntity.role;
            }
            anchorEntity.role = str;
        }
        bundle.putBoolean(ConstantUtils.BUNDLE_VALUE_MANAGER, z);
        bundle.putBoolean(ConstantUtils.BUNDLE_VALUE_IMPRESSION, z2);
        bundle.putBoolean(ConstantUtils.BUNDLE_VALUE_REPORT, z3);
        bundle.putInt(ConstantUtils.BUNDLE_VALUE_LIVE_TYPE, i2);
        bundle.putParcelable(ConstantUtils.RESULT_ITEM, anchorEntity);
        UserNormalAvatarDialog userNormalAvatarDialog = new UserNormalAvatarDialog();
        userNormalAvatarDialog.setArguments(bundle);
        userNormalAvatarDialog.a(mVar);
        return userNormalAvatarDialog;
    }

    public final List<String> b(List<String> list) {
        ArrayList arrayList = new ArrayList();
        if (AppUtils.isAnchor(this.x) || AppUtils.isHouseManager(this.x)) {
            arrayList.add(ConstantUtils.ROLE_ICON_KEY);
        }
        if (list != null && !list.isEmpty()) {
            arrayList.addAll(list);
        }
        arrayList.add(ConstantUtils.EXP_GRADE_ICON_KEY);
        return arrayList;
    }

    public /* synthetic */ void a(View view) {
        dismiss();
    }

    public void a(m mVar) {
        this.H = mVar;
    }
}
