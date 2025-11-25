package com.slzhibo.library.ui.view.dialog;

import android.content.Context;
import android.os.Bundle;
import android.support.annotation.NonNull;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.slzhibo.library.R$color;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.http.ApiRetrofit;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.bean.HttpResultPageModel;
import com.slzhibo.library.http.function.HttpResultFunction;
import com.slzhibo.library.http.function.ServerResultFunction;
import com.slzhibo.library.model.TicketRoomInfoEntity;
import com.slzhibo.library.model.UserEntity;
import com.slzhibo.library.ui.adapter.PayAudienceAdapter;
import com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment;
import com.slzhibo.library.ui.view.divider.RVDividerLinear;
import com.slzhibo.library.ui.view.emptyview.RecyclerIncomeEmptyView;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.SmartRefreshLayout;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshLayout;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.listener.OnLoadMoreListener;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.live.SimpleRxObserver;
import e.t.a.i.v;
import f.a.q;
import f.a.r;
import java.util.Collection;
import java.util.List;

/* loaded from: classes2.dex */
public class PayAudienceListDialog extends BaseDialogFragment {

    /* renamed from: b  reason: collision with root package name */
    public TextView f4327b;

    /* renamed from: c  reason: collision with root package name */
    public TextView f4328c;

    /* renamed from: d  reason: collision with root package name */
    public TextView f4329d;

    /* renamed from: e  reason: collision with root package name */
    public TextView f4330e;

    /* renamed from: f  reason: collision with root package name */
    public TextView f4331f;

    /* renamed from: g  reason: collision with root package name */
    public TextView f4332g;

    /* renamed from: h  reason: collision with root package name */
    public TextView f4333h;

    /* renamed from: i  reason: collision with root package name */
    public TextView f4334i;
    public TextView j;
    public TextView k;
    public ImageView l;
    public LinearLayout m;
    public LinearLayout n;
    public SmartRefreshLayout o;
    public RecyclerView p;
    public PayAudienceAdapter q;
    public boolean r = false;
    public String s = "";
    public String t = "";
    public long u = 0;
    public String v;
    public TicketRoomInfoEntity w;
    public e.t.a.h.d.q.k x;

    /* loaded from: classes2.dex */
    public class a extends SimpleRxObserver<HttpResultPageModel<UserEntity>> {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ boolean f4335b;

        /* renamed from: c  reason: collision with root package name */
        public final /* synthetic */ boolean f4336c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Context context, boolean z, boolean z2) {
            super(context);
            this.f4335b = z;
            this.f4336c = z2;
        }

        /* renamed from: a */
        public void accept(HttpResultPageModel<UserEntity> httpResultPageModel) {
            List<UserEntity> list;
            if (httpResultPageModel != null && (list = httpResultPageModel.dataList) != null) {
                int i2 = httpResultPageModel.totalRowsCount;
                if (i2 < 0) {
                    i2 = 0;
                }
                PayAudienceListDialog.this.k.setText(PayAudienceListDialog.this.mContext.getString(R$string.fq_pay_current_personal, String.valueOf(i2)));
                PayAudienceListDialog.this.l.setImageResource(PayAudienceListDialog.this.r ? R$drawable.fq_ic_pay_audience_rank_up : R$drawable.fq_ic_pay_audience_rank_down);
                if (this.f4336c) {
                    PayAudienceListDialog.this.q.setNewData(list);
                } else {
                    PayAudienceListDialog.this.q.addData((Collection) list);
                }
                AppUtils.updateRefreshLayoutFinishStatus(PayAudienceListDialog.this.o, httpResultPageModel.isMorePage(), this.f4336c);
                PayAudienceListDialog.this.a(2);
            }
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, f.a.r
        public void onError(Throwable th) {
            super.onError(th);
            PayAudienceListDialog.this.v();
            if (!this.f4336c) {
                PayAudienceListDialog.this.o.finishLoadMore();
            }
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, f.a.r
        public void onSubscribe(f.a.y.b bVar) {
            super.onSubscribe(bVar);
            if (this.f4335b) {
                PayAudienceListDialog.this.w();
            }
        }
    }

    /* loaded from: classes2.dex */
    public class b extends ServerResultFunction<HttpResultPageModel<UserEntity>> {
        public b(PayAudienceListDialog payAudienceListDialog) {
        }
    }

    /* loaded from: classes2.dex */
    public class c extends SimpleRxObserver<Object> {
        public c(Context context) {
            super(context);
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver
        public void accept(Object obj) {
            if (obj != null) {
                if (TextUtils.equals(PayAudienceListDialog.this.v, "1")) {
                    PayAudienceListDialog.this.w.setTicketRoomSwitch("1");
                    PayAudienceListDialog.this.f4333h.setText(R$string.fq_pay_stop_buying_tickets);
                    return;
                }
                PayAudienceListDialog.this.w.setTicketRoomSwitch("0");
                PayAudienceListDialog.this.f4333h.setText(R$string.fq_pay_open_tickets);
                PayAudienceListDialog.this.showToast(R$string.fq_pay_stopped_buying_tickets_tips);
            }
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, f.a.r
        public void onError(Throwable th) {
            super.onError(th);
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, f.a.r
        public void onSubscribe(f.a.y.b bVar) {
            super.onSubscribe(bVar);
            if (TextUtils.equals(PayAudienceListDialog.this.v, "1")) {
                PayAudienceListDialog.this.f4333h.setText(R$string.fq_pay_open_buying_tickets);
            } else {
                PayAudienceListDialog.this.f4333h.setText(R$string.fq_pay_stopping_buying_tickets);
            }
        }
    }

    /* loaded from: classes2.dex */
    public class d extends ServerResultFunction<Object> {
        public d(PayAudienceListDialog payAudienceListDialog) {
        }
    }

    /* loaded from: classes2.dex */
    public class e implements v.c {
        public e() {
        }

        @Override // e.t.a.i.v.c
        public void a(Object obj) {
            if (!PayAudienceListDialog.this.f4327b.isSelected()) {
                PayAudienceListDialog.this.r();
            }
        }
    }

    /* loaded from: classes2.dex */
    public class f implements v.c {
        public f() {
        }

        @Override // e.t.a.i.v.c
        public void a(Object obj) {
            if (!PayAudienceListDialog.this.f4328c.isSelected()) {
                PayAudienceListDialog payAudienceListDialog = PayAudienceListDialog.this;
                payAudienceListDialog.pageNum = 1;
                payAudienceListDialog.a(payAudienceListDialog.r, PayAudienceListDialog.this.pageNum, false, true);
            }
        }
    }

    /* loaded from: classes2.dex */
    public class g implements v.c {
        public g() {
        }

        @Override // e.t.a.i.v.c
        public void a(Object obj) {
            PayAudienceListDialog.this.t();
        }
    }

    /* loaded from: classes2.dex */
    public class h implements OnLoadMoreListener {
        public h() {
        }

        @Override // com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.listener.OnLoadMoreListener
        public void onLoadMore(@NonNull RefreshLayout refreshLayout) {
            PayAudienceListDialog payAudienceListDialog = PayAudienceListDialog.this;
            payAudienceListDialog.pageNum++;
            payAudienceListDialog.a(payAudienceListDialog.r, PayAudienceListDialog.this.pageNum, false, false);
        }
    }

    /* loaded from: classes2.dex */
    public class i implements BaseQuickAdapter.OnItemClickListener {
        public i() {
        }

        @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener
        public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i2) {
            UserEntity userEntity = (UserEntity) baseQuickAdapter.getItem(i2);
            if (userEntity != null && PayAudienceListDialog.this.x != null) {
                PayAudienceListDialog.this.x.a(userEntity);
            }
        }
    }

    /* loaded from: classes2.dex */
    public class j implements View.OnClickListener {
        public j() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (PayAudienceListDialog.this.f4327b.isSelected()) {
                PayAudienceListDialog.this.r();
            } else if (PayAudienceListDialog.this.f4328c.isSelected()) {
                PayAudienceListDialog payAudienceListDialog = PayAudienceListDialog.this;
                payAudienceListDialog.pageNum = 1;
                payAudienceListDialog.a(payAudienceListDialog.r, PayAudienceListDialog.this.pageNum, true, true);
            }
        }
    }

    /* loaded from: classes2.dex */
    public class k implements View.OnClickListener {
        public k() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            PayAudienceListDialog payAudienceListDialog = PayAudienceListDialog.this;
            payAudienceListDialog.r = !payAudienceListDialog.r;
            PayAudienceListDialog payAudienceListDialog2 = PayAudienceListDialog.this;
            payAudienceListDialog2.pageNum = 1;
            payAudienceListDialog2.a(payAudienceListDialog2.r, PayAudienceListDialog.this.pageNum, false, true);
        }
    }

    /* loaded from: classes2.dex */
    public class l extends SimpleRxObserver<TicketRoomInfoEntity> {
        public l(Context context) {
            super(context);
        }

        /* renamed from: a */
        public void accept(TicketRoomInfoEntity ticketRoomInfoEntity) {
            if (ticketRoomInfoEntity != null) {
                PayAudienceListDialog.this.a(1);
                PayAudienceListDialog.this.a(ticketRoomInfoEntity);
            }
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, f.a.r
        public void onError(Throwable th) {
            super.onError(th);
            PayAudienceListDialog.this.v();
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, f.a.r
        public void onSubscribe(f.a.y.b bVar) {
            super.onSubscribe(bVar);
            PayAudienceListDialog.this.w();
        }
    }

    /* loaded from: classes2.dex */
    public class m extends ServerResultFunction<TicketRoomInfoEntity> {
        public m(PayAudienceListDialog payAudienceListDialog) {
        }
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseRxDialogFragment
    public void getBundle(Bundle bundle) {
        super.getBundle(bundle);
        this.s = bundle.getString(ConstantUtils.RESULT_ID);
        this.t = bundle.getString(ConstantUtils.RESULT_COUNT);
        this.u = bundle.getLong(ConstantUtils.RESULT_ITEM, 0L);
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment
    public int getLayoutRes() {
        return R$layout.fq_dialog_pay_audience_list;
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment
    public void initListener(View view) {
        super.initListener(view);
        v.a().a(this.f4327b, 600, new e());
        v.a().a(this.f4328c, 600, new f());
        v.a().a(this.f4333h, 600, new g());
        this.o.setOnLoadMoreListener(new h());
        this.q.setOnItemClickListener(new i());
        this.f4334i.setOnClickListener(new j());
        this.l.setOnClickListener(new k());
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment
    public void initView(View view) {
        this.f4327b = (TextView) view.findViewById(R$id.tv_basic_information);
        this.f4328c = (TextView) view.findViewById(R$id.tv_audience_list);
        this.f4329d = (TextView) view.findViewById(R$id.tv_total_personal);
        this.f4330e = (TextView) view.findViewById(R$id.tv_current_personal);
        this.f4331f = (TextView) view.findViewById(R$id.tv_live_time);
        this.f4332g = (TextView) view.findViewById(R$id.tv_live_income);
        this.f4333h = (TextView) view.findViewById(R$id.tv_stop_buy);
        this.f4334i = (TextView) view.findViewById(R$id.tv_loading_fail);
        this.j = (TextView) view.findViewById(R$id.tv_loading);
        this.k = (TextView) view.findViewById(R$id.tv_personal);
        this.l = (ImageView) view.findViewById(R$id.iv_rank_down);
        this.m = (LinearLayout) view.findViewById(R$id.ll_basic_content_view);
        this.n = (LinearLayout) view.findViewById(R$id.ll_list_content_view);
        this.o = (SmartRefreshLayout) view.findViewById(R$id.record_refreshLayout);
        this.p = (RecyclerView) view.findViewById(R$id.recycler_view_record);
        q();
    }

    @Override // com.slzhibo.library.utils.rxlifecycle2.components.support.RxDialogFragment, android.support.v4.app.Fragment
    public void onResume() {
        super.onResume();
        this.pageNum = 1;
        r();
    }

    public final void q() {
        this.p.setLayoutManager(new LinearLayoutManager(this.mContext));
        this.p.addItemDecoration(new RVDividerLinear(this.mContext, R$color.fq_color_transparent, e.b.a.b.d.a(6.0f)));
        this.q = new PayAudienceAdapter(R$layout.fq_item_list_pay_audience);
        this.p.setAdapter(this.q);
        this.q.bindToRecyclerView(this.p);
        this.q.setEmptyView(new RecyclerIncomeEmptyView(this.mContext, 50));
    }

    public final void r() {
        this.f4327b.setSelected(true);
        this.f4328c.setSelected(false);
        ApiRetrofit.getInstance().getApiService().getTicketRoomBaseInfoService(new RequestParams().getTicketRoomBaseInfoParams(this.s, this.t)).c(new m(this)).d(new HttpResultFunction()).b(f.a.f0.b.b()).a(f.a.x.c.a.a()).a((q) bindToLifecycle()).a((r) new l(this.mContext));
    }

    public final void t() {
        TicketRoomInfoEntity ticketRoomInfoEntity = this.w;
        this.v = ticketRoomInfoEntity != null ? ticketRoomInfoEntity.isOpenTicketEnterEnable() ? "0" : "1" : "";
        ApiRetrofit.getInstance().getApiService().getSwitchTicketRoomService(new RequestParams().getSwitchTicketRoomParams(this.s, this.t, this.v)).c(new d(this)).d(new HttpResultFunction()).b(f.a.f0.b.b()).a(f.a.x.c.a.a()).a((q) bindToLifecycle()).a((r) new c(this.mContext));
    }

    public final void v() {
        this.m.setVisibility(4);
        this.n.setVisibility(4);
        this.f4334i.setVisibility(0);
        this.j.setVisibility(4);
    }

    public final void w() {
        this.m.setVisibility(4);
        this.n.setVisibility(4);
        this.f4334i.setVisibility(4);
        this.j.setVisibility(0);
    }

    public final void a(int i2) {
        int i3 = 0;
        this.m.setVisibility(i2 == 1 ? 0 : 4);
        LinearLayout linearLayout = this.n;
        if (i2 != 2) {
            i3 = 4;
        }
        linearLayout.setVisibility(i3);
        this.f4334i.setVisibility(4);
        this.j.setVisibility(4);
    }

    public final void a(boolean z, int i2, boolean z2, boolean z3) {
        this.f4327b.setSelected(false);
        this.f4328c.setSelected(true);
        ApiRetrofit.getInstance().getApiService().getTicketRoomUserListService(new RequestParams().getTicketRoomBaseInfoParams(this.s, this.t, z, i2)).c(new b(this)).d(new HttpResultFunction()).b(f.a.f0.b.b()).a(f.a.x.c.a.a()).a((q) bindToLifecycle()).a((r) new a(this.mContext, z2, z3));
    }

    public final void a(TicketRoomInfoEntity ticketRoomInfoEntity) {
        long currentTimeMillis = ((System.currentTimeMillis() - this.u) % 3600000) / 60000;
        if (currentTimeMillis < 1) {
            currentTimeMillis = 0;
        }
        this.w = ticketRoomInfoEntity;
        this.f4329d.setText(ticketRoomInfoEntity.totalUserNum);
        this.f4330e.setText(ticketRoomInfoEntity.currentUserNum);
        this.f4331f.setText(this.mContext.getString(R$string.fq_live_time_minute, String.valueOf(currentTimeMillis)));
        this.f4332g.setText(AppUtils.formatMoneyUnitStr(this.mContext, ticketRoomInfoEntity.income, true));
        this.f4333h.setText(ticketRoomInfoEntity.isOpenTicketEnterEnable() ? R$string.fq_pay_stop_buying_tickets : R$string.fq_pay_open_tickets);
    }
}
