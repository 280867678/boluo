package com.slzhibo.library.ui.view.dialog;

import android.content.Context;
import android.os.Bundle;
import android.support.annotation.NonNull;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.view.View;
import android.widget.TextView;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.http.ApiRetrofit;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.bean.HttpResultPageModel;
import com.slzhibo.library.http.function.HttpResultFunction;
import com.slzhibo.library.http.function.ServerResultFunction;
import com.slzhibo.library.model.ReceiveGiftRecordEntity;
import com.slzhibo.library.model.ReceiveGiftRecordPageEntity;
import com.slzhibo.library.model.UserEntity;
import com.slzhibo.library.ui.adapter.GiftRecordAdapter;
import com.slzhibo.library.ui.view.dialog.base.BaseBottomDialogFragment;
import com.slzhibo.library.ui.view.emptyview.RecyclerIncomeEmptyView;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.SmartRefreshLayout;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshLayout;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.listener.OnRefreshLoadMoreListener;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.NumberUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.live.SimpleRxObserver;
import e.t.a.h.d.q.k;
import f.a.q;
import f.a.r;
import java.util.Collection;

/* loaded from: classes2.dex */
public class GiftRecordDialog extends BaseBottomDialogFragment {

    /* renamed from: f  reason: collision with root package name */
    public TextView f4148f;

    /* renamed from: g  reason: collision with root package name */
    public TextView f4149g;

    /* renamed from: h  reason: collision with root package name */
    public RecyclerView f4150h;

    /* renamed from: i  reason: collision with root package name */
    public GiftRecordAdapter f4151i;
    public SmartRefreshLayout j;
    public boolean k;
    public int l;
    public k m;

    /* loaded from: classes2.dex */
    public class a implements OnRefreshLoadMoreListener {
        public a() {
        }

        @Override // com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.listener.OnLoadMoreListener
        public void onLoadMore(@NonNull RefreshLayout refreshLayout) {
            GiftRecordDialog.this.k = false;
            GiftRecordDialog giftRecordDialog = GiftRecordDialog.this;
            giftRecordDialog.pageNum++;
            giftRecordDialog.t();
        }

        @Override // com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.listener.OnRefreshListener
        public void onRefresh(@NonNull RefreshLayout refreshLayout) {
            GiftRecordDialog.this.k = true;
            GiftRecordDialog giftRecordDialog = GiftRecordDialog.this;
            giftRecordDialog.pageNum = 1;
            giftRecordDialog.t();
            refreshLayout.finishRefresh();
        }
    }

    /* loaded from: classes2.dex */
    public class b implements BaseQuickAdapter.OnItemClickListener {
        public b() {
        }

        @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener
        public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i2) {
            ReceiveGiftRecordEntity receiveGiftRecordEntity = (ReceiveGiftRecordEntity) baseQuickAdapter.getItem(i2);
            if (receiveGiftRecordEntity != null && GiftRecordDialog.this.m != null) {
                UserEntity userEntity = new UserEntity();
                userEntity.setUserId(receiveGiftRecordEntity.userId);
                userEntity.setAvatar(receiveGiftRecordEntity.avatar);
                userEntity.setName(receiveGiftRecordEntity.name);
                userEntity.setSex(receiveGiftRecordEntity.sex);
                userEntity.setExpGrade(receiveGiftRecordEntity.expGrade);
                userEntity.setGuardType(NumberUtils.string2int(receiveGiftRecordEntity.guardType));
                userEntity.setRole(receiveGiftRecordEntity.role);
                userEntity.setNobilityType(receiveGiftRecordEntity.nobilityType);
                userEntity.setUserRole(receiveGiftRecordEntity.userRole);
                GiftRecordDialog.this.m.a(userEntity);
            }
        }
    }

    /* loaded from: classes2.dex */
    public class c extends SimpleRxObserver<ReceiveGiftRecordPageEntity> {
        public c(Context context) {
            super(context);
        }

        /* renamed from: a */
        public void accept(ReceiveGiftRecordPageEntity receiveGiftRecordPageEntity) {
            if (receiveGiftRecordPageEntity != null) {
                ReceiveGiftRecordPageEntity.GiftStatisticsEntity giftStatisticsEntity = receiveGiftRecordPageEntity.statis;
                if (giftStatisticsEntity != null) {
                    GiftRecordDialog.this.f4148f.setText(GiftRecordDialog.this.mContext.getString(R$string.fq_git_expected_profits, AppUtils.formatDisplayPrice(giftStatisticsEntity.totalPracticalPrice, false)));
                    GiftRecordDialog.this.f4149g.setText(GiftRecordDialog.this.mContext.getString(R$string.fq_git_rewards_personal, String.valueOf(giftStatisticsEntity.payMemberCount)));
                }
                HttpResultPageModel<ReceiveGiftRecordEntity> httpResultPageModel = receiveGiftRecordPageEntity.page;
                if (httpResultPageModel != null) {
                    if (GiftRecordDialog.this.k) {
                        GiftRecordDialog.this.f4151i.setNewData(httpResultPageModel.dataList);
                    } else {
                        GiftRecordDialog.this.f4151i.addData((Collection) httpResultPageModel.dataList);
                    }
                    AppUtils.updateRefreshLayoutFinishStatus(GiftRecordDialog.this.j, httpResultPageModel.isMorePage(), GiftRecordDialog.this.k);
                }
            }
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, f.a.r
        public void onError(Throwable th) {
            super.onError(th);
            if (!GiftRecordDialog.this.k) {
                GiftRecordDialog.this.j.finishLoadMore();
            }
        }
    }

    /* loaded from: classes2.dex */
    public class d extends ServerResultFunction<ReceiveGiftRecordPageEntity> {
        public d(GiftRecordDialog giftRecordDialog) {
        }
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseRxDialogFragment
    public void getBundle(Bundle bundle) {
        super.getBundle(bundle);
        this.l = bundle.getInt(ConstantUtils.RESULT_COUNT);
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseRxDialogFragment
    public float getDimAmount() {
        return 0.0f;
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseBottomDialogFragment
    public double getHeightScale() {
        return this.f4614e;
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseBottomDialogFragment
    public int getLayoutRes() {
        return R$layout.fq_layout_bottom_gift_record_view;
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseBottomDialogFragment
    public void initListener(View view) {
        super.initListener(view);
        this.j.setOnRefreshLoadMoreListener(new a());
        this.f4151i.setOnItemClickListener(new b());
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseBottomDialogFragment
    public void initView(View view) {
        this.j = (SmartRefreshLayout) view.findViewById(R$id.refreshLayout);
        this.f4150h = (RecyclerView) view.findViewById(R$id.rv_operate);
        this.f4148f = (TextView) view.findViewById(R$id.tv_expected_profits);
        this.f4149g = (TextView) view.findViewById(R$id.tv_rewards_personal);
        r();
    }

    @Override // com.slzhibo.library.utils.rxlifecycle2.components.support.RxDialogFragment, android.support.v4.app.Fragment
    public void onResume() {
        super.onResume();
        this.k = true;
        this.pageNum = 1;
        this.j.autoRefresh();
        t();
    }

    public final void r() {
        this.f4151i = new GiftRecordAdapter(R$layout.fq_item_list_gift_record_view);
        this.f4150h.setLayoutManager(new LinearLayoutManager(this.mContext));
        this.f4150h.setAdapter(this.f4151i);
        this.f4151i.bindToRecyclerView(this.f4150h);
        this.f4151i.setEmptyView(new RecyclerIncomeEmptyView(this.mContext, 40));
        this.f4151i.setHeaderAndEmpty(true);
    }

    public final void t() {
        ApiRetrofit.getInstance().getApiService().getLiveCountPageService(new RequestParams().getLiveCountPageService(this.pageNum, this.l)).c(new d(this)).d(new HttpResultFunction()).b(f.a.f0.b.b()).a(f.a.x.c.a.a()).a((q) bindToLifecycle()).a((r) new c(this.mContext));
    }
}
