package com.slzhibo.library.ui.view.dialog;

import android.content.Context;
import android.os.Bundle;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.slzhibo.library.R$color;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.http.ApiRetrofit;
import com.slzhibo.library.http.ApiService;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.function.HttpResultFunction;
import com.slzhibo.library.http.function.ServerResultFunction;
import com.slzhibo.library.model.AnchorEntity;
import com.slzhibo.library.model.YYLinkApplyEntity;
import com.slzhibo.library.ui.adapter.YYLinkApplyAdapter;
import com.slzhibo.library.ui.view.dialog.alert.WarnDialog;
import com.slzhibo.library.ui.view.dialog.base.BaseBottomDialogFragment;
import com.slzhibo.library.ui.view.dialog.confirm.SureCancelDialog;
import com.slzhibo.library.ui.view.emptyview.YYLinkEmptyView;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.UserInfoManager;
import com.slzhibo.library.utils.live.SimpleRxObserver;
import com.slzhibo.library.utils.rxlifecycle2.android.FragmentEvent;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* loaded from: classes2.dex */
public class YYLinkSendApplyDialog extends BaseBottomDialogFragment {
    public YYLinkApplyEntity B;
    public e.t.a.h.d.p C;
    public f.a.y.b D;
    public long E;
    public long F;

    /* renamed from: f  reason: collision with root package name */
    public View f4585f;

    /* renamed from: g  reason: collision with root package name */
    public View f4586g;

    /* renamed from: h  reason: collision with root package name */
    public TextView f4587h;

    /* renamed from: i  reason: collision with root package name */
    public YYLinkEmptyView f4588i;
    public RecyclerView j;
    public ImageView k;
    public ImageView l;
    public TextView m;
    public TextView n;
    public TextView o;
    public View p;
    public View q;
    public YYLinkApplyAdapter r;
    public SureCancelDialog t;
    public String u;
    public String v;
    public String w;
    public int x;
    public boolean y;
    public int s = 1;
    public boolean z = false;
    public boolean A = false;

    /* loaded from: classes2.dex */
    public class a extends ServerResultFunction<Object> {
        public a(YYLinkSendApplyDialog yYLinkSendApplyDialog) {
        }
    }

    /* loaded from: classes2.dex */
    public class b extends ServerResultFunction<Object> {
        public b(YYLinkSendApplyDialog yYLinkSendApplyDialog) {
        }
    }

    /* loaded from: classes2.dex */
    public class c extends SimpleRxObserver<Object> {
        public c(Context context) {
            super(context);
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver
        public void accept(Object obj) {
            YYLinkSendApplyDialog.this.J();
            if (YYLinkSendApplyDialog.this.B != null) {
                YYLinkSendApplyDialog.this.B.setMuteStatus(false);
                YYLinkSendApplyDialog.this.l.setImageResource(R$drawable.fq_ic_yy_link_mute_cancel);
                YYLinkSendApplyDialog.this.B = null;
            }
            YYLinkSendApplyDialog.this.a(1);
            YYLinkSendApplyDialog.this.dismiss();
            if (YYLinkSendApplyDialog.this.C != null) {
                YYLinkSendApplyDialog.this.C.a();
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
    public class d extends ServerResultFunction<Object> {
        public d(YYLinkSendApplyDialog yYLinkSendApplyDialog) {
        }
    }

    /* loaded from: classes2.dex */
    public class e extends ServerResultFunction<Object> {
        public e(YYLinkSendApplyDialog yYLinkSendApplyDialog) {
        }
    }

    /* loaded from: classes2.dex */
    public class f extends SimpleRxObserver<Object> {
        public f(Context context) {
            super(context);
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver
        public void accept(Object obj) {
            if (YYLinkSendApplyDialog.this.C != null) {
                YYLinkSendApplyDialog.this.C.a(YYLinkSendApplyDialog.this.B.isMuteStatus());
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
    public class g extends SimpleRxObserver<YYLinkApplyEntity> {
        public g(Context context) {
            super(context);
        }

        /* renamed from: a */
        public void accept(YYLinkApplyEntity yYLinkApplyEntity) {
            if (yYLinkApplyEntity != null) {
                yYLinkApplyEntity.status = "1";
                YYLinkSendApplyDialog.this.a(yYLinkApplyEntity);
            }
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver
        public void onError(int i2, String str) {
            super.onError(i2, str);
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, f.a.r
        public void onSubscribe(f.a.y.b bVar) {
            super.onSubscribe(bVar);
        }
    }

    /* loaded from: classes2.dex */
    public class h extends ServerResultFunction<YYLinkApplyEntity> {
        public h(YYLinkSendApplyDialog yYLinkSendApplyDialog) {
        }
    }

    /* loaded from: classes2.dex */
    public class i implements f.a.a0.e<Integer> {
        public i() {
        }

        /* renamed from: a */
        public void accept(Integer num) throws Exception {
            if (num.intValue() <= 0) {
                YYLinkSendApplyDialog.this.f4587h.setText(R$string.fq_yy_link_no_one_apply_tips);
                return;
            }
            TextView textView = YYLinkSendApplyDialog.this.f4587h;
            textView.setText("(" + num + "/20)");
        }
    }

    /* loaded from: classes2.dex */
    public class j implements f.a.a0.h<List<YYLinkApplyEntity>, f.a.p<Integer>> {
        public j(YYLinkSendApplyDialog yYLinkSendApplyDialog) {
        }

        /* renamed from: a */
        public f.a.p<Integer> apply(List<YYLinkApplyEntity> list) throws Exception {
            ArrayList arrayList = new ArrayList();
            for (YYLinkApplyEntity yYLinkApplyEntity : list) {
                if (!yYLinkApplyEntity.isLinking()) {
                    arrayList.add(yYLinkApplyEntity);
                }
            }
            return f.a.m.a(Integer.valueOf(arrayList.size()));
        }
    }

    /* loaded from: classes2.dex */
    public class k implements View.OnClickListener {
        public k() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            YYLinkSendApplyDialog.this.H();
        }
    }

    /* loaded from: classes2.dex */
    public class l implements f.a.a0.a {
        public l(YYLinkSendApplyDialog yYLinkSendApplyDialog) {
        }

        @Override // f.a.a0.a
        public void run() throws Exception {
        }
    }

    /* loaded from: classes2.dex */
    public class m implements f.a.a0.e<Long> {
        public m() {
        }

        /* renamed from: a */
        public void accept(Long l) throws Exception {
            if (YYLinkSendApplyDialog.this.n != null) {
                YYLinkSendApplyDialog.this.n.setText(e.t.a.i.i.d(l.longValue() + YYLinkSendApplyDialog.this.F));
            }
        }
    }

    /* loaded from: classes2.dex */
    public class n implements f.a.a0.e<h.b.c> {
        public n(YYLinkSendApplyDialog yYLinkSendApplyDialog) {
        }

        /* renamed from: a */
        public void accept(h.b.c cVar) throws Exception {
        }
    }

    /* loaded from: classes2.dex */
    public class o implements View.OnClickListener {
        public o() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (YYLinkSendApplyDialog.this.isRestrictionUser()) {
                YYLinkSendApplyDialog.this.E();
            }
        }
    }

    /* loaded from: classes2.dex */
    public class p implements View.OnClickListener {

        /* loaded from: classes2.dex */
        public class a implements View.OnClickListener {
            public a() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                YYLinkSendApplyDialog.this.E = 0L;
                YYLinkSendApplyDialog.this.F = 0L;
                YYLinkSendApplyDialog.this.F();
            }
        }

        public p() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            YYLinkSendApplyDialog yYLinkSendApplyDialog = YYLinkSendApplyDialog.this;
            yYLinkSendApplyDialog.t = SureCancelDialog.a(null, yYLinkSendApplyDialog.mContext.getString(R$string.fq_yy_close_current_link_tips), YYLinkSendApplyDialog.this.mContext.getString(R$string.fq_btn_cancel), YYLinkSendApplyDialog.this.mContext.getString(R$string.fq_btn_confirm), R$color.fq_text_black, new a());
            YYLinkSendApplyDialog.this.t.show(YYLinkSendApplyDialog.this.getChildFragmentManager());
        }
    }

    /* loaded from: classes2.dex */
    public class q extends ServerResultFunction<List<YYLinkApplyEntity>> {
        public q(YYLinkSendApplyDialog yYLinkSendApplyDialog) {
        }
    }

    /* loaded from: classes2.dex */
    public class r extends ServerResultFunction<List<YYLinkApplyEntity>> {
        public r(YYLinkSendApplyDialog yYLinkSendApplyDialog) {
        }
    }

    /* loaded from: classes2.dex */
    public class s extends SimpleRxObserver<List<YYLinkApplyEntity>> {
        public s(Context context) {
            super(context);
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, f.a.r
        public void onError(Throwable th) {
            super.onError(th);
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, f.a.r
        public void onSubscribe(f.a.y.b bVar) {
            super.onSubscribe(bVar);
        }

        public void accept(List<YYLinkApplyEntity> list) {
            if (list == null) {
                YYLinkSendApplyDialog.this.J();
                YYLinkSendApplyDialog.this.a(1);
                YYLinkSendApplyDialog.this.r.setNewData(null);
                YYLinkSendApplyDialog.this.w();
                return;
            }
            YYLinkSendApplyDialog.this.r.setNewData(list);
            YYLinkSendApplyDialog.this.w();
            YYLinkSendApplyDialog yYLinkSendApplyDialog = YYLinkSendApplyDialog.this;
            yYLinkSendApplyDialog.B = yYLinkSendApplyDialog.t();
            if (YYLinkSendApplyDialog.this.B == null || TextUtils.isEmpty(YYLinkSendApplyDialog.this.B.userId)) {
                YYLinkSendApplyDialog.this.a(1);
                return;
            }
            if (TextUtils.isEmpty(YYLinkSendApplyDialog.this.B.status)) {
                YYLinkSendApplyDialog.this.B.status = "2";
            }
            if (YYLinkSendApplyDialog.this.A) {
                YYLinkSendApplyDialog.this.J();
            }
            YYLinkSendApplyDialog yYLinkSendApplyDialog2 = YYLinkSendApplyDialog.this;
            yYLinkSendApplyDialog2.a(yYLinkSendApplyDialog2.B);
        }
    }

    /* loaded from: classes2.dex */
    public class t extends ServerResultFunction<Object> {
        public t(YYLinkSendApplyDialog yYLinkSendApplyDialog) {
        }
    }

    /* loaded from: classes2.dex */
    public class u extends ServerResultFunction<Object> {
        public u(YYLinkSendApplyDialog yYLinkSendApplyDialog) {
        }
    }

    /* loaded from: classes2.dex */
    public class v extends SimpleRxObserver<Object> {
        public v(Context context) {
            super(context);
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver
        public void accept(Object obj) {
            if (YYLinkSendApplyDialog.this.B == null) {
                YYLinkSendApplyDialog.this.B = new YYLinkApplyEntity();
                YYLinkSendApplyDialog.this.B.userId = UserInfoManager.getInstance().getUserId();
                YYLinkSendApplyDialog.this.B.status = "2";
            }
            YYLinkSendApplyDialog.this.J();
            YYLinkSendApplyDialog yYLinkSendApplyDialog = YYLinkSendApplyDialog.this;
            yYLinkSendApplyDialog.a(yYLinkSendApplyDialog.B);
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver
        public void onError(int i2, String str) {
            super.onError(i2, str);
            if (i2 == 210024) {
                WarnDialog.a("YY_LINK_APPLY", AppUtils.getUserApplyLinkErrorCodeTips(str)).show(YYLinkSendApplyDialog.this.getChildFragmentManager());
            }
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, f.a.r
        public void onSubscribe(f.a.y.b bVar) {
            super.onSubscribe(bVar);
        }
    }

    public void A() {
        J();
        TextView textView = this.n;
        if (textView != null) {
            textView.setText(e.t.a.i.i.d(0L));
            this.E = System.currentTimeMillis();
        }
    }

    public final void D() {
        f.a.m mVar;
        if (this.y || !this.z) {
            ApiService apiService = ApiRetrofit.getInstance().getApiService();
            Map<String, Object> liveIdCountParams = new RequestParams().getLiveIdCountParams(this.u, this.v);
            if (this.y) {
                mVar = apiService.voiceRoomUserApplyListService(liveIdCountParams).c(new q(this)).d(new HttpResultFunction());
            } else {
                mVar = apiService.videoRoomUserApplyListService(liveIdCountParams).c(new r(this)).d(new HttpResultFunction());
            }
            mVar.b(f.a.f0.b.b()).a(f.a.x.c.a.a()).a((f.a.q) bindUntilEvent(FragmentEvent.DESTROY)).a((f.a.r) new s(this.mContext));
            return;
        }
        a(this.u, this.v);
    }

    public final void E() {
        f.a.m mVar;
        ApiService apiService = ApiRetrofit.getInstance().getApiService();
        Map<String, Object> liveIdCountParams = new RequestParams().getLiveIdCountParams(this.u, this.v);
        if (this.y) {
            mVar = apiService.voiceRoomUserApplyService(liveIdCountParams).c(new t(this)).d(new HttpResultFunction());
        } else {
            mVar = apiService.videoRoomUserApplyLinkService(liveIdCountParams).c(new u(this)).d(new HttpResultFunction());
        }
        mVar.b(f.a.f0.b.b()).a(f.a.x.c.a.a()).a((f.a.q) bindUntilEvent(FragmentEvent.DESTROY)).a((f.a.r) new v(this.mContext));
    }

    public final void F() {
        f.a.m mVar;
        ApiService apiService = ApiRetrofit.getInstance().getApiService();
        Map<String, Object> liveIdCountParams = new RequestParams().getLiveIdCountParams(this.u, this.v);
        if (this.y) {
            mVar = apiService.voiceRoomUserDisconnectLinkService(liveIdCountParams).c(new a(this)).d(new HttpResultFunction());
        } else {
            mVar = apiService.videoRoomUserDisconnectLinkService(liveIdCountParams).c(new b(this)).d(new HttpResultFunction());
        }
        mVar.b(f.a.f0.b.b()).a(f.a.x.c.a.a()).a((f.a.q) bindUntilEvent(FragmentEvent.DESTROY)).a((f.a.r) new c(this.mContext));
    }

    public final void H() {
        f.a.m mVar;
        if (this.B != null) {
            String userId = UserInfoManager.getInstance().getUserId();
            YYLinkApplyEntity yYLinkApplyEntity = this.B;
            int i2 = (yYLinkApplyEntity == null || !yYLinkApplyEntity.isMuteStatus()) ? 1 : 0;
            ApiService apiService = ApiRetrofit.getInstance().getApiService();
            Map<String, Object> yYLinkMuteSeatParams = new RequestParams().getYYLinkMuteSeatParams(this.u, this.v, userId, i2);
            if (this.y) {
                mVar = apiService.voiceRoomMuteActionService(yYLinkMuteSeatParams).c(new d(this)).d(new HttpResultFunction());
            } else {
                mVar = apiService.videoRoomAnchorSetQuietService(yYLinkMuteSeatParams).c(new e(this)).d(new HttpResultFunction());
            }
            mVar.b(f.a.f0.b.b()).a(f.a.x.c.a.a()).a((f.a.q) bindUntilEvent(FragmentEvent.DESTROY)).a((f.a.r) new f(this.mContext));
        }
    }

    public void I() {
        f.a.y.b bVar = this.D;
        if (bVar == null || bVar.isDisposed()) {
            if (this.E != 0) {
                this.F = (System.currentTimeMillis() - this.E) / 1000;
            }
            this.D = f.a.f.a(0L, 1L, TimeUnit.SECONDS).a(f.a.x.c.a.a()).b(new n(this)).a(new m()).a(new l(this)).d();
        }
    }

    public final void J() {
        f.a.y.b bVar = this.D;
        if (bVar != null && !bVar.isDisposed()) {
            this.D.dispose();
        }
    }

    public void L() {
        YYLinkApplyEntity yYLinkApplyEntity = this.B;
        if (yYLinkApplyEntity == null) {
            this.B = new YYLinkApplyEntity();
            this.B.userId = UserInfoManager.getInstance().getUserId();
            this.B.status = "1";
        } else {
            yYLinkApplyEntity.status = "1";
            yYLinkApplyEntity.userId = UserInfoManager.getInstance().getUserId();
        }
        J();
        a(this.B);
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseRxDialogFragment
    public void getBundle(Bundle bundle) {
        super.getBundle(bundle);
        AnchorEntity anchorEntity = (AnchorEntity) bundle.getParcelable(ConstantUtils.RESULT_ITEM);
        this.x = bundle.getInt(ConstantUtils.RESULT_COUNT);
        this.y = bundle.getBoolean(ConstantUtils.RESULT_FLAG, false);
        this.z = bundle.getBoolean(ConstantUtils.RESULT_ENTER_SOURCE, false);
        this.A = bundle.getBoolean(ConstantUtils.RESULT_FLAG_VAR, false);
        String str = "";
        this.u = anchorEntity != null ? anchorEntity.liveId : str;
        this.v = anchorEntity != null ? anchorEntity.liveCount : str;
        if (anchorEntity != null) {
            str = anchorEntity.avatar;
        }
        this.w = str;
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseBottomDialogFragment
    public int getLayoutRes() {
        return R$layout.fq_dialog_yy_link_apply_audience;
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseBottomDialogFragment
    public void initListener(View view) {
        super.initListener(view);
        this.l.setOnClickListener(new k());
        this.o.setOnClickListener(new o());
        this.p.setOnClickListener(new p());
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseBottomDialogFragment
    public void initView(View view) {
        this.f4585f = view.findViewById(R$id.ll_apply_list_bg);
        this.f4586g = view.findViewById(R$id.ll_link_detail);
        this.f4587h = (TextView) view.findViewById(R$id.tv_apply_num);
        this.j = (RecyclerView) view.findViewById(R$id.rv_apply);
        this.k = (ImageView) view.findViewById(R$id.iv_user_avatar);
        this.l = (ImageView) view.findViewById(R$id.iv_mic_icon);
        this.m = (TextView) view.findViewById(R$id.tv_link_status);
        this.n = (TextView) view.findViewById(R$id.tv_link_time);
        this.p = view.findViewById(R$id.ll_link_call_bg);
        this.q = view.findViewById(R$id.fl_mute_bg);
        this.o = (TextView) view.findViewById(R$id.tv_apply_link);
        v();
    }

    @Override // com.slzhibo.library.utils.rxlifecycle2.components.support.RxDialogFragment, android.support.v4.app.Fragment
    public void onResume() {
        super.onResume();
        if (!this.y || this.x != 1) {
            this.o.setEnabled(true);
            this.f4588i.a(60);
            D();
            return;
        }
        this.o.setEnabled(false);
        this.f4588i.a(62);
        this.r.setNewData(null);
        w();
        J();
        a(1);
    }

    public final YYLinkApplyEntity t() {
        for (YYLinkApplyEntity yYLinkApplyEntity : this.r.getData()) {
            if (AppUtils.isCurrentLoginUser(yYLinkApplyEntity.userId)) {
                return yYLinkApplyEntity;
            }
        }
        return null;
    }

    public final void v() {
        this.f4588i = new YYLinkEmptyView(this.mContext, 60);
        this.j.setLayoutManager(new LinearLayoutManager(this.mContext));
        this.r = new YYLinkApplyAdapter(R$layout.fq_item_list_yy_link_apply_audience);
        this.j.setAdapter(this.r);
        this.r.bindToRecyclerView(this.j);
        this.r.setEmptyView(this.f4588i);
    }

    public final void w() {
        List<YYLinkApplyEntity> data = this.r.getData();
        if (data == null || data.isEmpty()) {
            this.f4587h.setText(R$string.fq_yy_link_no_one_apply_tips);
        } else {
            f.a.m.a(data).a((f.a.a0.h) new j(this)).b(f.a.f0.b.b()).a(f.a.x.c.a.a()).b(new i());
        }
    }

    public boolean x() {
        YYLinkApplyEntity yYLinkApplyEntity = this.B;
        return yYLinkApplyEntity != null && yYLinkApplyEntity.isLinkApplying();
    }

    public void r() {
        this.E = 0L;
        this.F = 0L;
    }

    public void b(int i2) {
        this.x = i2;
        if (i2 == 1) {
            this.o.setEnabled(false);
            this.f4588i.a(62);
            this.r.setNewData(null);
            w();
            return;
        }
        this.o.setEnabled(true);
        this.f4588i.a(60);
    }

    public static YYLinkSendApplyDialog a(AnchorEntity anchorEntity, int i2, boolean z, boolean z2, boolean z3, e.t.a.h.d.p pVar) {
        Bundle bundle = new Bundle();
        YYLinkSendApplyDialog yYLinkSendApplyDialog = new YYLinkSendApplyDialog();
        bundle.putParcelable(ConstantUtils.RESULT_ITEM, anchorEntity);
        bundle.putInt(ConstantUtils.RESULT_COUNT, i2);
        bundle.putBoolean(ConstantUtils.RESULT_FLAG, z);
        bundle.putBoolean(ConstantUtils.RESULT_ENTER_SOURCE, z2);
        bundle.putBoolean(ConstantUtils.RESULT_FLAG_VAR, z3);
        yYLinkSendApplyDialog.a(pVar);
        yYLinkSendApplyDialog.setArguments(bundle);
        return yYLinkSendApplyDialog;
    }

    public void a(e.t.a.h.d.p pVar) {
        this.C = pVar;
    }

    public void a(String str) {
        YYLinkApplyEntity yYLinkApplyEntity = this.B;
        if (yYLinkApplyEntity != null) {
            yYLinkApplyEntity.isQuiet = str;
            this.l.setImageResource(yYLinkApplyEntity.isMuteStatus() ? R$drawable.fq_ic_yy_link_mute : R$drawable.fq_ic_yy_link_mute_cancel);
        }
    }

    public final void a(int i2) {
        this.s = i2;
        int i3 = 0;
        this.f4585f.setVisibility(this.s == 1 ? 0 : 4);
        View view = this.f4586g;
        if (this.s != 2) {
            i3 = 4;
        }
        view.setVisibility(i3);
    }

    public final void a(String str, String str2) {
        ApiRetrofit.getInstance().getApiService().videoRoomLinkDetailService(new RequestParams().getLiveIdCountParams(str, str2)).c(new h(this)).d(new HttpResultFunction()).b(f.a.f0.b.b()).a(f.a.x.c.a.a()).a((f.a.r) new g(this.mContext));
    }

    public void a(YYLinkApplyEntity yYLinkApplyEntity) {
        a(2);
        GlideUtils.loadAvatar(this.mContext, this.k, this.w, R$drawable.fq_ic_placeholder_avatar);
        I();
        if (yYLinkApplyEntity.isLinking()) {
            this.q.setVisibility(0);
            this.m.setText(R$string.fq_yy_linking);
        } else {
            this.m.setText(R$string.fq_yy_link_apply_send_tips);
            this.q.setVisibility(4);
        }
        this.l.setImageResource(yYLinkApplyEntity.isMuteStatus() ? R$drawable.fq_ic_yy_link_mute : R$drawable.fq_ic_yy_link_mute_cancel);
    }
}
