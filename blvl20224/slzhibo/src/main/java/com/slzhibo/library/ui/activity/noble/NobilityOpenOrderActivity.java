package com.slzhibo.library.ui.activity.noble;

import android.os.Bundle;
import android.support.v7.widget.GridLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.slzhibo.library.R$color;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.SLLiveSDK;
import com.slzhibo.library.base.BaseActivity;
import com.slzhibo.library.model.AnchorEntity;
import com.slzhibo.library.model.MyAccountEntity;
import com.slzhibo.library.model.NobilityEntity;
import com.slzhibo.library.model.event.BaseEvent;
import com.slzhibo.library.model.event.NobilityOpenEvent;
import com.slzhibo.library.model.event.UpdateBalanceEvent;
import com.slzhibo.library.ui.activity.noble.NobilityOpenOrderActivity;
import com.slzhibo.library.ui.adapter.NobilityOpenOrderAdapter;
import com.slzhibo.library.ui.view.dialog.confirm.SureCancelDialog;
import com.slzhibo.library.ui.view.divider.RVDividerNobilityOpenOrderGrid;
import com.slzhibo.library.ui.view.headview.NobilityOrderHeadView;
import com.slzhibo.library.ui.view.widget.StateView;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.NumberUtils;
import com.slzhibo.library.utils.UserInfoManager;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import e.t.a.h.e.p0;
import e.t.a.h.f.g.j0;
import e.t.a.i.i;
import e.t.a.i.o;
import e.t.a.i.v;
import h.a.a.c;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public class NobilityOpenOrderActivity extends BaseActivity<p0> implements j0 {
    public TextView n;
    public TextView o;
    public RecyclerView p;
    public NobilityOpenOrderAdapter q;
    public NobilityOrderHeadView r;
    public String s = "0";
    public String t = "";
    public String u;
    public String v;
    public NobilityEntity w;

    /* loaded from: classes2.dex */
    public class a implements v.c {
        public a() {
        }

        @Override // e.t.a.i.v.c
        public void a(Object obj) {
            if (TextUtils.isEmpty(NobilityOpenOrderActivity.this.t)) {
                NobilityOpenOrderActivity.this.j(R$string.fq_nobility_open_selected_item);
                return;
            }
            NobilityOpenOrderActivity.this.w.isRenew();
            if (NumberUtils.string2long(NobilityOpenOrderActivity.this.s) == 0 || NumberUtils.string2long(NobilityOpenOrderActivity.this.s) < NumberUtils.string2long(NobilityOpenOrderActivity.this.t)) {
                NobilityOpenOrderActivity.this.h0();
                return;
            }
            NobilityOpenOrderActivity.this.o.setEnabled(false);
            ((p0) NobilityOpenOrderActivity.this.f3101d).a(NobilityOpenOrderActivity.this.w.type, NobilityOpenOrderActivity.this.u, NobilityOpenOrderActivity.this.w.isRenew() ? "2" : "1", NobilityOpenOrderActivity.this.v);
        }
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public int B() {
        return R$layout.fq_activity_nobility_open_order;
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void G() {
        super.G();
        this.f3103f.setOnRetryClickListener(new StateView.e() { // from class: e.t.a.h.a.d.e
            @Override // com.slzhibo.library.ui.view.widget.StateView.e
            public final void a() {
                NobilityOpenOrderActivity.this.j0();
            }
        });
        this.q.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: e.t.a.h.a.d.d
            @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i2) {
                NobilityOpenOrderActivity.this.a(baseQuickAdapter, view, i2);
            }
        });
        v.a().a(this.o, 1000, new a());
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public View Q() {
        return findViewById(R$id.fl_content_view);
    }

    public final void h0() {
        if (SLLiveSDK.getSingleton().sdkCallbackListener != null) {
            SureCancelDialog.a(getString(R$string.fq_over_insufficient), new View.OnClickListener() { // from class: e.t.a.h.a.d.c
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    NobilityOpenOrderActivity.this.a(view);
                }
            }).show(getSupportFragmentManager());
        }
    }

    @Override // e.t.a.h.f.g.j0
    public void i() {
    }

    public final void i0() {
        this.r = new NobilityOrderHeadView(this.f3100c);
        this.q = new NobilityOpenOrderAdapter(R$layout.fq_item_grid_nobility_open_order);
        this.p.setLayoutManager(new GridLayoutManager(this.f3100c, 3));
        this.p.addItemDecoration(new RVDividerNobilityOpenOrderGrid(this.f3100c, R$color.fq_colorWhite));
        this.p.setAdapter(this.q);
        this.q.bindToRecyclerView(this.p);
        this.q.addHeaderView(this.r);
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void initView(Bundle bundle) {
        this.w = (NobilityEntity) getIntent().getParcelableExtra(ConstantUtils.RESULT_ITEM);
        this.n = (TextView) findViewById(R$id.tv_open_tips);
        this.o = (TextView) findViewById(R$id.tv_now_pay);
        this.p = (RecyclerView) findViewById(R$id.recycler_view);
        d(getString(R$string.fq_nobility_open_order));
        i0();
        this.o.setText(getString(R$string.fq_nobility_open_now_pay, new Object[]{"", ""}));
        ((p0) this.f3101d).a(this.f3103f, true);
        ((p0) this.f3101d).i();
    }

    public final String j(String str) {
        String formatStarNum = NumberUtils.formatStarNum(new Double(AppUtils.formatPriceExchangeProportion(str)).longValue(), true, true);
        return formatStarNum.endsWith(".00") ? formatStarNum.substring(0, formatStarNum.length() - 3) : formatStarNum;
    }

    public /* synthetic */ void j0() {
        ((p0) this.f3101d).a(this.f3103f, true);
        ((p0) this.f3101d).i();
    }

    public final int k(int i2) {
        List<NobilityEntity> data = this.q.getData();
        for (int i3 = 0; i3 < data.size(); i3++) {
            if (NumberUtils.string2int(data.get(i3).type) == i2) {
                return i3;
            }
        }
        return 0;
    }

    @Override // e.t.a.h.f.g.j0
    public void n(List<NobilityEntity> list) {
        this.q.setNewData(c(list));
        NobilityEntity nobilityEntity = this.w;
        if (nobilityEntity != null) {
            AnchorEntity anchorEntity = nobilityEntity.anchorInfoItem;
            if (anchorEntity != null) {
                this.u = anchorEntity.userId;
                this.v = anchorEntity.liveCount;
                this.r.a(anchorEntity.nickname, anchorEntity.liveId, nobilityEntity.isOpen());
            }
            NobilityEntity nobilityEntity2 = this.w;
            a(nobilityEntity2, k(NumberUtils.string2int(nobilityEntity2.type)));
        }
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void onEventMainThread(BaseEvent baseEvent) {
        super.onEventMainThread(baseEvent);
        if (baseEvent instanceof UpdateBalanceEvent) {
            ((p0) this.f3101d).i();
        }
    }

    public /* synthetic */ void a(BaseQuickAdapter baseQuickAdapter, View view, int i2) {
        NobilityEntity nobilityEntity = (NobilityEntity) baseQuickAdapter.getItem(i2);
        if (nobilityEntity != null) {
            if (nobilityEntity.isBanBuy()) {
                j(R$string.fq_nobility_open_no_tips);
                return;
            }
            this.w = nobilityEntity;
            a(nobilityEntity, i2);
        }
    }

    @Override // e.t.a.h.f.g.j0
    public void b() {
        this.r.a();
    }

    public final List<NobilityEntity> c(List<NobilityEntity> list) {
        ArrayList arrayList = new ArrayList();
        for (NobilityEntity nobilityEntity : list) {
            if (!nobilityEntity.isBanBuy()) {
                arrayList.add(nobilityEntity);
            }
        }
        return arrayList;
    }

    @Override // e.t.a.h.f.g.j0
    public void g(int i2) {
        this.o.setEnabled(true);
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public p0 z() {
        return new p0(this.f3100c, this);
    }

    public /* synthetic */ void a(View view) {
        AppUtils.onRechargeListener(this.f3100c);
        o.d(getString(R$string.fq_open_nobility_recharge_entrance));
    }

    @Override // e.t.a.h.f.g.j0
    public void a(MyAccountEntity myAccountEntity) {
        this.s = myAccountEntity.price;
        this.r.a(this.s);
    }

    @Override // e.t.a.h.f.g.j0
    public void a(String str) {
        String string = getString(this.w.isRenew() ? R$string.fq_nobility_renewal_success_tips : R$string.fq_nobility_open_success_tips);
        UserInfoManager.getInstance().setNobilityType(NumberUtils.string2int(this.w.type));
        c.d().a(new NobilityOpenEvent(true, string, str));
        finish();
    }

    public final void a(NobilityEntity nobilityEntity, int i2) {
        this.t = nobilityEntity.isRenew() ? nobilityEntity.getRenewPrice() : nobilityEntity.getOpenPrice();
        String str = this.t;
        this.q.a(i2);
        this.o.setText(getString(R$string.fq_nobility_open_now_pay, new Object[]{AppUtils.getLiveMoneyUnitStr(this.f3100c), j(str)}));
        this.n.setText(getString(R$string.fq_nobility_open_reward_tips, new Object[]{j(nobilityEntity.getRebatePrice()), i.c("MM月dd日")}));
        this.r.a(NumberUtils.string2int(nobilityEntity.type));
        this.r.a(nobilityEntity.isOpen());
    }
}
