package com.slzhibo.library.ui.view.dialog;

import android.content.Context;
import android.os.Bundle;
import android.support.transition.Transition;
import android.support.v4.content.ContextCompat;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.slzhibo.library.R$color;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.http.ApiRetrofit;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.function.HttpResultFunction;
import com.slzhibo.library.http.function.ServerResultFunction;
import com.slzhibo.library.model.UserCardEntity;
import com.slzhibo.library.ui.view.custom.UserNickNameGradeView;
import com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.live.SimpleRxObserver;
import f.a.q;
import f.a.r;

/* loaded from: classes2.dex */
public class UserSuperAvatarDialog extends BaseDialogFragment {

    /* renamed from: b  reason: collision with root package name */
    public ImageView f4528b;

    /* renamed from: c  reason: collision with root package name */
    public ImageView f4529c;

    /* renamed from: d  reason: collision with root package name */
    public UserNickNameGradeView f4530d;

    /* renamed from: e  reason: collision with root package name */
    public TextView f4531e;

    /* renamed from: f  reason: collision with root package name */
    public TextView f4532f;

    /* renamed from: g  reason: collision with root package name */
    public ImageView f4533g;

    /* renamed from: h  reason: collision with root package name */
    public String f4534h;

    /* loaded from: classes2.dex */
    public class a extends SimpleRxObserver<UserCardEntity> {
        public a(Context context) {
            super(context);
        }

        /* renamed from: a */
        public void accept(UserCardEntity userCardEntity) {
            if (userCardEntity != null) {
                GlideUtils.loadAvatar(UserSuperAvatarDialog.this.getActivity(), UserSuperAvatarDialog.this.f4528b, userCardEntity.avatar, 6, ContextCompat.getColor(UserSuperAvatarDialog.this.mContext, R$color.fq_colorWhite));
            }
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, f.a.r
        public void onError(Throwable th) {
            super.onError(th);
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, f.a.r
        public void onSubscribe(f.a.y.b bVar) {
            super.onSubscribe(bVar);
        }
    }

    /* loaded from: classes2.dex */
    public class b extends ServerResultFunction<UserCardEntity> {
        public b(UserSuperAvatarDialog userSuperAvatarDialog) {
        }
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseRxDialogFragment
    public void getBundle(Bundle bundle) {
        super.getBundle(bundle);
        this.f4534h = bundle.getString(Transition.MATCH_ID_STR);
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment
    public int getLayoutRes() {
        return R$layout.fq_dialog_live_super_avatar;
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment
    public void initView(View view) {
        this.f4528b = (ImageView) view.findViewById(R$id.iv_avatar);
        this.f4529c = (ImageView) view.findViewById(R$id.iv_avatar_bg);
        this.f4530d = (UserNickNameGradeView) view.findViewById(R$id.user_nickname);
        this.f4531e = (TextView) view.findViewById(R$id.tv_id);
        this.f4532f = (TextView) view.findViewById(R$id.tv_tips);
        this.f4533g = (ImageView) view.findViewById(R$id.iv_guard_type);
        this.f4531e.setText(getString(R$string.fq_live_room_id, getArgumentsString(Transition.MATCH_ID_STR)));
        this.f4532f.setText(R$string.fq_avatar_dialog_sign_tips);
        this.f4530d.a(getArgumentsString("name"), R$color.fq_text_white_color, getArgumentsString("sex"), getArgumentsString("audienceExpGrade"));
        if (AppUtils.isGuardUser(getArgumentsInt("targetGuardType"))) {
            this.f4529c.setImageResource(AppUtils.isYearGuard(getArgumentsInt("targetGuardType")) ? R$drawable.fq_ic_guard_year_avatar_bg_big : R$drawable.fq_ic_guard_month_avatar_bg_big);
            this.f4533g.setImageResource(AppUtils.isYearGuard(getArgumentsInt("targetGuardType")) ? R$drawable.fq_ic_live_msg_year_guard : R$drawable.fq_ic_live_msg_mouth_guard);
        }
    }

    @Override // com.slzhibo.library.utils.rxlifecycle2.components.support.RxDialogFragment, android.support.v4.app.Fragment
    public void onResume() {
        super.onResume();
        q();
    }

    public final void q() {
        ApiRetrofit.getInstance().getApiService().getUserCardService(new RequestParams().getUserCardParams(this.f4534h)).c(new b(this)).d(new HttpResultFunction()).b(f.a.f0.b.b()).a(f.a.x.c.a.a()).a((q) bindToLifecycle()).a((r) new a(this.mContext));
    }

    public static UserSuperAvatarDialog a(String str, String str2, String str3, String str4, String str5, int i2) {
        Bundle bundle = new Bundle();
        bundle.putString(Transition.MATCH_ID_STR, str);
        bundle.putString("name", str2);
        bundle.putString("sex", str3);
        bundle.putString("tips", str4);
        bundle.putString("audienceExpGrade", str5);
        bundle.putInt("targetGuardType", i2);
        UserSuperAvatarDialog userSuperAvatarDialog = new UserSuperAvatarDialog();
        userSuperAvatarDialog.setArguments(bundle);
        return userSuperAvatarDialog;
    }
}
