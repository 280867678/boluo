package com.slzhibo.library.ui.view.dialog;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.support.annotation.DrawableRes;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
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
import com.slzhibo.library.ui.view.dialog.UserNobilityAvatarDialog;
import com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.NumberUtils;
import com.slzhibo.library.utils.SysConfigInfoManager;
import com.slzhibo.library.utils.UserInfoManager;
import com.slzhibo.library.utils.live.SimpleRxObserver;
import e.b.a.b.d;
import e.t.a.h.d.m;
import f.a.q;
import f.a.r;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public class UserNobilityAvatarDialog extends BaseDialogFragment {
    public String A;
    public String B;
    public String C;
    public String D;
    public String E;
    public boolean F;
    public int G;
    public int H;
    public AnchorEntity L;
    public m O;

    /* renamed from: b  reason: collision with root package name */
    public RelativeLayout f4508b;

    /* renamed from: c  reason: collision with root package name */
    public FrameLayout f4509c;

    /* renamed from: d  reason: collision with root package name */
    public ImageView f4510d;

    /* renamed from: e  reason: collision with root package name */
    public ImageView f4511e;

    /* renamed from: f  reason: collision with root package name */
    public ImageView f4512f;

    /* renamed from: g  reason: collision with root package name */
    public ImageView f4513g;

    /* renamed from: h  reason: collision with root package name */
    public ImageView f4514h;

    /* renamed from: i  reason: collision with root package name */
    public ImageView f4515i;
    public TextView j;
    public TextView k;
    public LinearLayout l;
    public LinearLayout m;
    public LinearLayout n;
    public TextView o;
    public TextView p;
    public TextView q;
    public TextView r;
    public TextView s;
    public TextView t;
    public UserGradeView u;
    public UserCardFunctionView v;
    public String w;
    public String x;
    public String y;
    public String z;
    public boolean I = false;
    public boolean J = false;
    public int K = 0;
    public String M = "0";
    public int N = 2;

    /* loaded from: classes2.dex */
    public class a implements UserCardFunctionView.b {
        public a() {
        }

        @Override // com.slzhibo.library.ui.view.custom.UserCardFunctionView.b
        public void a() {
            if (UserNobilityAvatarDialog.this.O != null) {
                UserNobilityAvatarDialog.this.dismiss();
                UserNobilityAvatarDialog.this.O.b(UserNobilityAvatarDialog.this.L);
            }
        }

        @Override // com.slzhibo.library.ui.view.custom.UserCardFunctionView.b
        public void b() {
            if (UserNobilityAvatarDialog.this.O != null) {
                UserNobilityAvatarDialog.this.O.a();
            }
        }

        @Override // com.slzhibo.library.ui.view.custom.UserCardFunctionView.b
        public void c() {
            if (UserNobilityAvatarDialog.this.isRestrictionUser() && !AppUtils.isAnchorLiveType(UserNobilityAvatarDialog.this.N)) {
                UserNobilityAvatarDialog.this.dismiss();
                Intent intent = new Intent(UserNobilityAvatarDialog.this.mContext, AnchorImpressionActivity.class);
                intent.putExtra(ConstantUtils.RESULT_ITEM, AppUtils.getAnchorImpressionEntity(UserNobilityAvatarDialog.this.L));
                UserNobilityAvatarDialog.this.mContext.startActivity(intent);
            }
        }

        @Override // com.slzhibo.library.ui.view.custom.UserCardFunctionView.b
        public void d() {
            if (UserNobilityAvatarDialog.this.O != null) {
                UserNobilityAvatarDialog.this.dismiss();
                UserNobilityAvatarDialog.this.O.a(UserNobilityAvatarDialog.this.t(), UserNobilityAvatarDialog.this.M);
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
            boolean z;
            UserNobilityAvatarDialog.this.v.setVisibility(0);
            boolean isAnchor = AppUtils.isAnchor(UserNobilityAvatarDialog.this.B);
            boolean z2 = isAnchor && UserNobilityAvatarDialog.this.I;
            UserNobilityAvatarDialog.this.M = userCardEntity == null ? "0" : userCardEntity.getAchievementTotalNum();
            String str = UserNobilityAvatarDialog.this.C;
            if (userCardEntity == null || TextUtils.isEmpty(userCardEntity.getAnchorGrade())) {
                z = isAnchor;
            } else {
                str = userCardEntity.getAnchorGrade();
                z = true;
            }
            UserNobilityAvatarDialog.this.v.a(z, z2, str, UserNobilityAvatarDialog.this.H, userCardEntity);
            if (userCardEntity != null) {
                UserNobilityAvatarDialog.this.y = userCardEntity.avatar;
                GlideUtils.loadAvatar(UserNobilityAvatarDialog.this.mContext, UserNobilityAvatarDialog.this.f4512f, UserNobilityAvatarDialog.this.y, R$drawable.fq_ic_placeholder_avatar);
                AppUtils.initUserCardDynamicMark(UserNobilityAvatarDialog.this.mContext, UserNobilityAvatarDialog.this.t, UserNobilityAvatarDialog.this.u, UserNobilityAvatarDialog.this.A, UserNobilityAvatarDialog.this.C, UserNobilityAvatarDialog.this.G, UserNobilityAvatarDialog.this.b(userCardEntity.userMark), true);
            }
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, f.a.r
        public void onError(Throwable th) {
            super.onError(th);
            UserNobilityAvatarDialog.this.v.setVisibility(4);
            UserNobilityAvatarDialog.this.M = "0";
            AppUtils.initUserCardDynamicMark(UserNobilityAvatarDialog.this.mContext, UserNobilityAvatarDialog.this.t, UserNobilityAvatarDialog.this.u, UserNobilityAvatarDialog.this.A, UserNobilityAvatarDialog.this.C, UserNobilityAvatarDialog.this.G, UserNobilityAvatarDialog.this.b((List<String>) null), true);
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, f.a.r
        public void onSubscribe(f.a.y.b bVar) {
            super.onSubscribe(bVar);
            UserNobilityAvatarDialog.this.v.setVisibility(4);
        }
    }

    /* loaded from: classes2.dex */
    public class c extends ServerResultFunction<UserCardEntity> {
        public c(UserNobilityAvatarDialog userNobilityAvatarDialog) {
        }
    }

    public final int a(int i2) {
        switch (i2) {
            case 1:
                return 12;
            case 2:
            case 3:
                return 25;
            case 4:
                return 20;
            case 5:
                return 25;
            case 6:
                return 35;
            case 7:
                return 30;
            default:
                return 12;
        }
    }

    public final int c(int i2) {
        if (i2 == 1 || i2 == 2) {
            return 10;
        }
        return (i2 == 4 || i2 == 5 || i2 == 6 || i2 == 7) ? 12 : 15;
    }

    public final int d(int i2) {
        if (i2 == 1 || i2 == 2) {
            return 8;
        }
        if (i2 != 4) {
            return (i2 == 5 || i2 == 7) ? 12 : 15;
        }
        return 10;
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseRxDialogFragment
    public void getBundle(Bundle bundle) {
        super.getBundle(bundle);
        this.L = (AnchorEntity) bundle.getParcelable(ConstantUtils.RESULT_ITEM);
        this.F = getArgumentsBoolean(ConstantUtils.BUNDLE_VALUE_MANAGER, true);
        this.J = getArgumentsBoolean(ConstantUtils.BUNDLE_VALUE_REPORT, false);
        this.I = getArgumentsBoolean(ConstantUtils.BUNDLE_VALUE_IMPRESSION, false);
        this.N = bundle.getInt(ConstantUtils.BUNDLE_VALUE_LIVE_TYPE, 2);
        AnchorEntity anchorEntity = this.L;
        if (anchorEntity != null) {
            this.w = anchorEntity.userId;
            this.x = anchorEntity.nickname;
            this.y = anchorEntity.avatar;
            this.z = anchorEntity.sex;
            String str = anchorEntity.signature;
            this.A = anchorEntity.role;
            this.B = anchorEntity.userRole;
            this.C = anchorEntity.expGrade;
            this.D = anchorEntity.appId;
            this.E = anchorEntity.openId;
            this.G = NumberUtils.string2int(anchorEntity.guardType);
            this.H = this.L.nobilityType;
        }
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment
    public int getLayoutRes() {
        return R$layout.fq_dialog_live_nobility_avatar;
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment
    public double getWidthScale() {
        return 0.83d;
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment
    public void initListener(View view) {
        super.initListener(view);
        this.s.setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.f.b.g3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                UserNobilityAvatarDialog.this.a(view2);
            }
        });
        this.r.setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.f.b.j3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                UserNobilityAvatarDialog.this.b(view2);
            }
        });
        view.findViewById(R$id.iv_close).setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.f.b.f3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                UserNobilityAvatarDialog.this.c(view2);
            }
        });
        this.o.setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.f.b.h3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                UserNobilityAvatarDialog.this.d(view2);
            }
        });
        this.q.setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.f.b.i3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                UserNobilityAvatarDialog.this.e(view2);
            }
        });
        this.v.setOnFunctionViewListener(new a());
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment
    public void initView(View view) {
        this.f4508b = (RelativeLayout) view.findViewById(R$id.rl_content_bg);
        this.f4509c = (FrameLayout) view.findViewById(R$id.fl_avatar_bg);
        this.f4510d = (ImageView) view.findViewById(R$id.iv_card_bg);
        this.f4511e = (ImageView) view.findViewById(R$id.iv_card_frame);
        this.f4512f = (ImageView) view.findViewById(R$id.iv_avatar);
        this.f4513g = (ImageView) view.findViewById(R$id.iv_badge);
        this.f4514h = (ImageView) view.findViewById(R$id.iv_gender);
        this.f4515i = (ImageView) view.findViewById(R$id.iv_close);
        this.j = (TextView) view.findViewById(R$id.tv_nick_name);
        this.k = (TextView) view.findViewById(R$id.tv_room_number);
        this.l = (LinearLayout) view.findViewById(R$id.ll_attention_bg);
        this.m = (LinearLayout) view.findViewById(R$id.ll_attention_fans_bg);
        this.n = (LinearLayout) view.findViewById(R$id.ll_user_icon_bg);
        this.s = (TextView) view.findViewById(R$id.tv_manage);
        this.r = (TextView) view.findViewById(R$id.tv_know);
        this.o = (TextView) view.findViewById(R$id.tv_attention);
        this.q = (TextView) view.findViewById(R$id.tv_homepage);
        this.p = (TextView) view.findViewById(R$id.tv_fans_num);
        this.v = (UserCardFunctionView) view.findViewById(R$id.corner_user_grade);
        this.t = (TextView) view.findViewById(R$id.tv_mark_content);
        this.u = (UserGradeView) view.findViewById(R$id.user_grade_view);
    }

    @Override // com.slzhibo.library.utils.rxlifecycle2.components.support.RxDialogFragment, android.support.v4.app.Fragment
    public void onResume() {
        super.onResume();
        w();
        v();
    }

    public final void v() {
        ApiRetrofit.getInstance().getApiService().getUserCardService(new RequestParams().getUserCardParams(this.w)).c(new c(this)).d(new HttpResultFunction()).b(f.a.f0.b.b()).a(f.a.x.c.a.a()).a((q) bindToLifecycle()).a((r) new b(this.mContext));
    }

    public final void w() {
        boolean isAnchor = AppUtils.isAnchor(this.B);
        boolean z = SysConfigInfoManager.getInstance().isEnableUserHomepage() && !TextUtils.isEmpty(this.E) && !TextUtils.isEmpty(this.D);
        int i2 = 4;
        this.r.setVisibility(AppUtils.isEnableNobility() ? 0 : 4);
        this.q.setVisibility(SysConfigInfoManager.getInstance().isEnableAnchorHomepage() ? 0 : 8);
        b(this.f4508b, this.H);
        c(this.f4510d, d.a(a(this.H)));
        c(this.s, d.a(d(this.H)));
        c(this.f4515i, d.a(c(this.H)));
        this.f4509c.setBackgroundResource(AppUtils.getNobilityAvatarBgDrawableRes(this.H));
        this.f4510d.setImageResource(AppUtils.getNobilityCardBgDrawableRes(this.H));
        this.f4513g.setImageResource(AppUtils.getNobilityBadgeDrawableRes(this.H));
        this.f4511e.setImageResource(b(this.H));
        TextView textView = this.s;
        if (this.F) {
            i2 = 0;
        }
        textView.setVisibility(i2);
        this.j.setText(this.x);
        if (AppUtils.getGenderRes(this.z) != -1) {
            this.f4514h.setImageResource(AppUtils.getGenderRes(this.z));
        }
        AnchorEntity anchorEntity = this.L;
        if (anchorEntity == null || !isAnchor) {
            this.n.setVisibility(0);
            this.m.setVisibility(8);
            if (z) {
                this.l.setVisibility(0);
                this.o.setVisibility(8);
                this.q.setVisibility(0);
            } else {
                this.l.setVisibility(8);
            }
        } else {
            this.x = anchorEntity.nickname;
            this.z = anchorEntity.sex;
            this.C = anchorEntity.expGrade;
            this.n.setVisibility(8);
            this.l.setVisibility(0);
            this.m.setVisibility(0);
            this.k.setText(getString(R$string.fq_room_id, this.L.liveId));
            this.s.setText(this.J ? R$string.fq_report : R$string.fq_manage);
            if (this.J) {
                this.s.setVisibility((TextUtils.equals(this.L.userId, UserInfoManager.getInstance().getUserId()) || !SysConfigInfoManager.getInstance().isEnableReport()) ? 8 : 0);
            } else {
                this.s.setVisibility((!this.F || TextUtils.equals(this.L.userId, UserInfoManager.getInstance().getUserId())) ? 8 : 0);
            }
            this.K = NumberUtils.string2int(this.L.followerCount, 0);
            this.p.setText(q());
            this.o.setText(this.L.isAttention() ? R$string.fq_home_btn_attention_yes : R$string.fq_home_btn_attention);
            this.o.setVisibility(TextUtils.equals(this.L.userId, UserInfoManager.getInstance().getUserId()) ? 8 : 0);
            this.o.setSelected(this.L.isAttention());
            this.q.setVisibility(z ? 0 : 8);
            if (AppUtils.isAnchorLiveType(this.N)) {
                this.s.setVisibility(8);
                this.l.setVisibility(8);
            } else {
                if (TextUtils.isEmpty(this.L.liveId)) {
                    this.n.setVisibility(0);
                    this.m.setVisibility(8);
                }
                if (z) {
                    this.l.setVisibility(0);
                    this.o.setVisibility(8);
                    this.q.setVisibility(0);
                } else {
                    this.l.setVisibility(8);
                }
            }
        }
        if (this.n.getVisibility() == 0) {
            this.t.setText("");
            this.u.a(this.C, true);
        }
    }

    public /* synthetic */ void c(View view) {
        dismiss();
    }

    public /* synthetic */ void d(View view) {
        if (this.O != null && isRestrictionUser() && this.L != null && AppUtils.isAttentionUser(getContext(), this.L.userId)) {
            this.O.c(view);
            boolean isSelected = view.isSelected();
            int i2 = this.K;
            this.K = isSelected ? i2 + 1 : i2 - 1;
            if (this.K < 0) {
                this.K = 0;
            }
            this.o.setSelected(isSelected);
            this.o.setText(!isSelected ? R$string.fq_home_btn_attention : R$string.fq_home_btn_attention_yes);
            this.p.setText(q());
        }
    }

    public /* synthetic */ void e(View view) {
        if (isRestrictionUser()) {
            dismiss();
            if (AppUtils.isAnchor(this.B)) {
                AppUtils.onUserHomepageListener(this.mContext, this.L);
                return;
            }
            AppUtils.onUserHomepageListener(this.mContext, AppUtils.formatUserEntity(this.L));
        }
    }

    public final String q() {
        return getString(R$string.fq_fans) + ConstantUtils.PLACEHOLDER_STR_ONE + AppUtils.formatTenThousandUnit(String.valueOf(this.K));
    }

    public String r() {
        return this.w;
    }

    public final UserEntity t() {
        UserEntity userEntity = new UserEntity();
        userEntity.setUserId(this.w);
        userEntity.setAvatar(this.y);
        userEntity.setName(this.x);
        userEntity.setRole(this.A);
        userEntity.setUserRole(this.B);
        userEntity.setAppId(this.D);
        userEntity.setOpenId(this.E);
        return userEntity;
    }

    public /* synthetic */ void b(View view) {
        if (isRestrictionUser() && !AppUtils.isAnchorLiveType(this.N)) {
            dismiss();
            m mVar = this.O;
            if (mVar != null) {
                mVar.a(view);
            }
        }
    }

    public final void c(View view, int i2) {
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) view.getLayoutParams();
        layoutParams.topMargin = i2;
        view.setLayoutParams(layoutParams);
    }

    public static UserNobilityAvatarDialog a(UserEntity userEntity, boolean z, m mVar) {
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
        UserNobilityAvatarDialog userNobilityAvatarDialog = new UserNobilityAvatarDialog();
        userNobilityAvatarDialog.setArguments(bundle);
        userNobilityAvatarDialog.a(mVar);
        return userNobilityAvatarDialog;
    }

    public final List<String> b(List<String> list) {
        ArrayList arrayList = new ArrayList();
        if (AppUtils.isAnchor(this.A) || AppUtils.isHouseManager(this.A)) {
            arrayList.add(ConstantUtils.ROLE_ICON_KEY);
        }
        if (AppUtils.isGuardUser(this.G)) {
            arrayList.add(ConstantUtils.GUARD_TYPE_ICON_KEY);
        }
        if (list != null && !list.isEmpty()) {
            arrayList.addAll(list);
        }
        arrayList.add(ConstantUtils.EXP_GRADE_ICON_KEY);
        return arrayList;
    }

    public static UserNobilityAvatarDialog a(AnchorEntity anchorEntity, m mVar) {
        return a(anchorEntity, 2, mVar);
    }

    public final void b(View view, int i2) {
        int a2 = d.a((i2 == 1 || i2 == 2) ? 10 : 13);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        layoutParams.leftMargin = a2;
        layoutParams.rightMargin = a2;
        view.setLayoutParams(layoutParams);
    }

    public static UserNobilityAvatarDialog a(AnchorEntity anchorEntity, int i2, m mVar) {
        return a(anchorEntity, i2, true, true, true, mVar);
    }

    public static UserNobilityAvatarDialog a(AnchorEntity anchorEntity, int i2, boolean z, boolean z2, boolean z3, m mVar) {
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
        UserNobilityAvatarDialog userNobilityAvatarDialog = new UserNobilityAvatarDialog();
        userNobilityAvatarDialog.setArguments(bundle);
        userNobilityAvatarDialog.a(mVar);
        return userNobilityAvatarDialog;
    }

    @DrawableRes
    public final int b(int i2) {
        switch (i2) {
            case 1:
                return R$drawable.fq_ic_nobility_card_frame_1;
            case 2:
                return R$drawable.fq_ic_nobility_card_frame_2;
            case 3:
                return R$drawable.fq_ic_nobility_card_frame_3;
            case 4:
                return R$drawable.fq_ic_nobility_card_frame_4;
            case 5:
                return R$drawable.fq_ic_nobility_card_frame_5;
            case 6:
                return R$drawable.fq_ic_nobility_card_frame_6;
            case 7:
                return R$drawable.fq_ic_nobility_card_frame_7;
            default:
                return R$drawable.fq_ic_nobility_card_frame_1;
        }
    }

    public /* synthetic */ void a(View view) {
        if (this.O != null && isRestrictionUser()) {
            this.O.b(view);
        }
    }

    public void a(m mVar) {
        this.O = mVar;
    }
}
