package com.slzhibo.library.ui.view.dialog;

import android.content.Context;
import android.os.Bundle;
import android.support.v4.content.ContextCompat;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.slzhibo.library.R$color;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.http.ApiRetrofit;
import com.slzhibo.library.http.ApiService;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.function.HttpResultFunction;
import com.slzhibo.library.http.function.ServerResultFunction;
import com.slzhibo.library.model.YYRTCEntity;
import com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.live.SimpleRxObserver;
import com.slzhibo.library.utils.rxlifecycle2.android.FragmentEvent;
import e.t.a.h.d.p;
import f.a.m;
import f.a.q;
import f.a.r;
import java.util.concurrent.TimeUnit;

/* loaded from: classes2.dex */
public class YYLinkAnchorInviteDialog extends BaseDialogFragment {

    /* renamed from: b  reason: collision with root package name */
    public ImageView f4570b;

    /* renamed from: c  reason: collision with root package name */
    public TextView f4571c;

    /* renamed from: d  reason: collision with root package name */
    public String f4572d;

    /* renamed from: e  reason: collision with root package name */
    public String f4573e;

    /* renamed from: f  reason: collision with root package name */
    public String f4574f;

    /* renamed from: h  reason: collision with root package name */
    public f.a.y.b f4576h;

    /* renamed from: i  reason: collision with root package name */
    public p f4577i;
    public boolean k;

    /* renamed from: g  reason: collision with root package name */
    public boolean f4575g = false;
    public long j = 60;

    /* loaded from: classes2.dex */
    public class a extends ServerResultFunction<YYRTCEntity> {
        public a(YYLinkAnchorInviteDialog yYLinkAnchorInviteDialog) {
        }
    }

    /* loaded from: classes2.dex */
    public class b extends SimpleRxObserver<YYRTCEntity> {
        public b(Context context) {
            super(context);
        }

        /* renamed from: a */
        public void accept(YYRTCEntity yYRTCEntity) {
            YYLinkAnchorInviteDialog.this.q();
            YYLinkAnchorInviteDialog.this.dismiss();
            if (YYLinkAnchorInviteDialog.this.f4577i != null) {
                YYLinkAnchorInviteDialog.this.f4577i.a(YYLinkAnchorInviteDialog.this.f4575g, false, yYRTCEntity);
            }
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, f.a.r
        public void onError(Throwable th) {
            super.onError(th);
            YYLinkAnchorInviteDialog.this.dismiss();
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, f.a.r
        public void onSubscribe(f.a.y.b bVar) {
            super.onSubscribe(bVar);
        }
    }

    /* loaded from: classes2.dex */
    public class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            YYLinkAnchorInviteDialog.this.r();
        }
    }

    /* loaded from: classes2.dex */
    public class d implements View.OnClickListener {
        public d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            YYLinkAnchorInviteDialog.this.t();
        }
    }

    /* loaded from: classes2.dex */
    public class e implements f.a.a0.a {
        public e() {
        }

        @Override // f.a.a0.a
        public void run() throws Exception {
            YYLinkAnchorInviteDialog.this.k = false;
            YYLinkAnchorInviteDialog.this.dismiss();
        }
    }

    /* loaded from: classes2.dex */
    public class f implements f.a.a0.e<Long> {
        public f() {
        }

        /* renamed from: a */
        public void accept(Long l) throws Exception {
            YYLinkAnchorInviteDialog.this.f4571c.setText(YYLinkAnchorInviteDialog.this.mContext.getString(R$string.fq_yy_link_refuse_time, String.valueOf(YYLinkAnchorInviteDialog.this.j - l.longValue())));
        }
    }

    /* loaded from: classes2.dex */
    public class g implements f.a.a0.e<h.b.c> {
        public g() {
        }

        /* renamed from: a */
        public void accept(h.b.c cVar) throws Exception {
            YYLinkAnchorInviteDialog.this.k = true;
        }
    }

    /* loaded from: classes2.dex */
    public class h extends ServerResultFunction<YYRTCEntity> {
        public h(YYLinkAnchorInviteDialog yYLinkAnchorInviteDialog) {
        }
    }

    /* loaded from: classes2.dex */
    public class i extends ServerResultFunction<YYRTCEntity> {
        public i(YYLinkAnchorInviteDialog yYLinkAnchorInviteDialog) {
        }
    }

    /* loaded from: classes2.dex */
    public class j extends SimpleRxObserver<YYRTCEntity> {
        public j(Context context) {
            super(context);
        }

        /* renamed from: a */
        public void accept(YYRTCEntity yYRTCEntity) {
            YYLinkAnchorInviteDialog.this.q();
            YYLinkAnchorInviteDialog.this.dismiss();
            if (YYLinkAnchorInviteDialog.this.f4577i != null) {
                YYLinkAnchorInviteDialog.this.f4577i.a(YYLinkAnchorInviteDialog.this.f4575g, true, yYRTCEntity);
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
    public class k extends ServerResultFunction<YYRTCEntity> {
        public k(YYLinkAnchorInviteDialog yYLinkAnchorInviteDialog) {
        }
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseRxDialogFragment
    public void getBundle(Bundle bundle) {
        super.getBundle(bundle);
        this.f4572d = bundle.getString(ConstantUtils.RESULT_ID);
        this.f4573e = bundle.getString(ConstantUtils.RESULT_COUNT);
        this.f4574f = bundle.getString(ConstantUtils.RESULT_ITEM);
        this.f4575g = bundle.getBoolean(ConstantUtils.RESULT_FLAG, false);
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment
    public boolean getCancelOutside() {
        return false;
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment
    public int getLayoutRes() {
        return R$layout.fq_dialog_yy_link_anchor_invite;
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment
    public void initListener(View view) {
        super.initListener(view);
        view.findViewById(R$id.tv_sure).setOnClickListener(new c());
        this.f4571c.setOnClickListener(new d());
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment
    public void initView(View view) {
        this.f4570b = (ImageView) view.findViewById(R$id.iv_anchor_avatar);
        this.f4571c = (TextView) view.findViewById(R$id.tv_cancel);
    }

    @Override // com.slzhibo.library.utils.rxlifecycle2.components.support.RxDialogFragment, android.support.v4.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this.k = false;
        q();
    }

    @Override // com.slzhibo.library.utils.rxlifecycle2.components.support.RxDialogFragment, android.support.v4.app.Fragment
    public void onResume() {
        super.onResume();
        v();
        Context context = this.mContext;
        GlideUtils.loadAvatar(context, this.f4570b, this.f4574f, 2, ContextCompat.getColor(context, R$color.fq_colorWhite));
    }

    public void q() {
        f.a.y.b bVar = this.f4576h;
        if (bVar != null && !bVar.isDisposed()) {
            this.f4576h.dispose();
            this.k = false;
        }
    }

    public final void r() {
        m mVar;
        ApiService apiService = ApiRetrofit.getInstance().getApiService();
        if (this.f4575g) {
            mVar = apiService.voiceRoomUserAcceptService(new RequestParams().getLiveIdCountParams(this.f4572d, this.f4573e)).c(new h(this)).d(new HttpResultFunction());
        } else {
            mVar = apiService.videoRoomUserAcceptService(new RequestParams().getVideoRoomAcceptParams(this.f4572d, this.f4573e, true)).c(new i(this)).d(new HttpResultFunction());
        }
        mVar.b(f.a.f0.b.b()).a(f.a.x.c.a.a()).a((q) bindUntilEvent(FragmentEvent.DESTROY)).a((r) new j(this.mContext));
    }

    public final void t() {
        m mVar;
        ApiService apiService = ApiRetrofit.getInstance().getApiService();
        if (this.f4575g) {
            mVar = apiService.voiceRoomUserRefuseService(new RequestParams().getLiveIdCountParams(this.f4572d, this.f4573e)).c(new k(this)).d(new HttpResultFunction());
        } else {
            mVar = apiService.videoRoomUserAcceptService(new RequestParams().getVideoRoomAcceptParams(this.f4572d, this.f4573e, false)).c(new a(this)).d(new HttpResultFunction());
        }
        mVar.b(f.a.f0.b.b()).a(f.a.x.c.a.a()).a((q) bindUntilEvent(FragmentEvent.DESTROY)).a((r) new b(this.mContext));
    }

    public final void v() {
        if (this.j > 0 && !this.k) {
            q();
            this.f4576h = f.a.f.a(0L, this.j + 1, 0L, 1L, TimeUnit.SECONDS).a(f.a.x.c.a.a()).b(new g()).a(new f()).a(new e()).d();
        }
    }

    public static YYLinkAnchorInviteDialog a(String str, String str2, String str3, boolean z, p pVar) {
        Bundle bundle = new Bundle();
        YYLinkAnchorInviteDialog yYLinkAnchorInviteDialog = new YYLinkAnchorInviteDialog();
        bundle.putString(ConstantUtils.RESULT_ID, str);
        bundle.putString(ConstantUtils.RESULT_COUNT, str2);
        bundle.putString(ConstantUtils.RESULT_ITEM, str3);
        bundle.putBoolean(ConstantUtils.RESULT_FLAG, z);
        yYLinkAnchorInviteDialog.a(pVar);
        yYLinkAnchorInviteDialog.setArguments(bundle);
        return yYLinkAnchorInviteDialog;
    }

    public void a(p pVar) {
        this.f4577i = pVar;
    }
}
