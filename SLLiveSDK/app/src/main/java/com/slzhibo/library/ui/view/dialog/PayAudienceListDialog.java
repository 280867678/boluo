package com.slzhibo.library.ui.view.dialog;

import android.annotation.SuppressLint;
import android.os.Bundle;
//import android.support.annotation.NonNull;
//import android.support.v7.widget.LinearLayoutManager;
//import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.blankj.utilcode.util.ConvertUtils;
import com.slzhibo.library.R;
import com.slzhibo.library.http.ApiRetrofit;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.bean.HttpResultPageModel;
import com.slzhibo.library.http.function.HttpResultFunction;
import com.slzhibo.library.http.function.ServerResultFunction;
import com.slzhibo.library.model.TicketRoomInfoEntity;
import com.slzhibo.library.model.UserEntity;
import com.slzhibo.library.ui.adapter.PayAudienceAdapter;
import com.slzhibo.library.ui.interfaces.impl.SimpleUserCardCallback;
import com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment;
import com.slzhibo.library.ui.view.dialog.base.BaseRxDialogFragment;
import com.slzhibo.library.ui.view.divider.RVDividerLinear;
import com.slzhibo.library.ui.view.emptyview.RecyclerIncomeEmptyView;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.SmartRefreshLayout;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshLayout;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.listener.OnLoadMoreListener;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.RxViewUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.live.SimpleRxObserver;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.Collection;
import java.util.List;

public class PayAudienceListDialog extends BaseDialogFragment {
    private ImageView ivRankDown;
    private String liveCount = "";
    private String liveId = "";
    private LinearLayout llAudienceContentView;
    private LinearLayout llBasicContentView;
    private PayAudienceAdapter mAdapter;
    private RecyclerView mRecyclerView;
    private boolean rankUpSort = false;
    private SimpleUserCardCallback simpleUserCardCallback;
    private SmartRefreshLayout smartRefreshLayout;
    private long startLiveTimeMillis = 0;
    private String switchAction;
    private TicketRoomInfoEntity ticketRoomInfoEntity;
    private TextView tvAudienceList;
    private TextView tvBasicInformation;
    private TextView tvCurrentPersonal;
    private TextView tvLiveIncome;
    private TextView tvLiveTime;
    private TextView tvLoading;
    private TextView tvLoadingFail;
    private TextView tvPersonal;
    private TextView tvStopBuy;
    private TextView tvTotalPersonal;

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseRxDialogFragment
    public void getBundle(Bundle bundle) {
        super.getBundle(bundle);
        this.liveId = bundle.getString(ConstantUtils.RESULT_ID);
        this.liveCount = bundle.getString(ConstantUtils.RESULT_COUNT);
        this.startLiveTimeMillis = bundle.getLong(ConstantUtils.RESULT_ITEM, 0);
    }

    /* access modifiers changed from: protected */
    @Override // com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment
    public int getLayoutRes() {
        return R.layout.fq_dialog_pay_audience_list;
    }

    /* access modifiers changed from: protected */
    @Override // com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment
    public void initView(View view) {
        this.tvBasicInformation = (TextView) view.findViewById(R.id.tv_basic_information);
        this.tvAudienceList = (TextView) view.findViewById(R.id.tv_audience_list);
        this.tvTotalPersonal = (TextView) view.findViewById(R.id.tv_total_personal);
        this.tvCurrentPersonal = (TextView) view.findViewById(R.id.tv_current_personal);
        this.tvLiveTime = (TextView) view.findViewById(R.id.tv_live_time);
        this.tvLiveIncome = (TextView) view.findViewById(R.id.tv_live_income);
        this.tvStopBuy = (TextView) view.findViewById(R.id.tv_stop_buy);
        this.tvLoadingFail = (TextView) view.findViewById(R.id.tv_loading_fail);
        this.tvLoading = (TextView) view.findViewById(R.id.tv_loading);
        this.tvPersonal = (TextView) view.findViewById(R.id.tv_personal);
        this.ivRankDown = (ImageView) view.findViewById(R.id.iv_rank_down);
        this.llBasicContentView = (LinearLayout) view.findViewById(R.id.ll_basic_content_view);
        this.llAudienceContentView = (LinearLayout) view.findViewById(R.id.ll_list_content_view);
        this.smartRefreshLayout = (SmartRefreshLayout) view.findViewById(R.id.record_refreshLayout);
        this.mRecyclerView = (RecyclerView) view.findViewById(R.id.recycler_view_record);
        initAdapter();
    }

    @Override // android.support.v4.app.Fragment, com.slzhibo.library.utils.rxlifecycle2.components.support.RxDialogFragment
    public void onResume() {
        super.onResume();
        this.pageNum = 1;
        sendBaseInfoRequest();
    }

    /* access modifiers changed from: protected */
    @Override // com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment
    public void initListener(View view) {
        super.initListener(view);
        RxViewUtils.getInstance().throttleFirst(this.tvBasicInformation, 600, new RxViewUtils.RxViewAction() {
            /* class com.slzhibo.library.ui.view.dialog.PayAudienceListDialog.AnonymousClass1 */

            @Override // com.slzhibo.library.utils.RxViewUtils.RxViewAction
            public void action(Object obj) {
                if (!PayAudienceListDialog.this.tvBasicInformation.isSelected()) {
                    PayAudienceListDialog.this.sendBaseInfoRequest();
                }
            }
        });
        RxViewUtils.getInstance().throttleFirst(this.tvAudienceList, 600, new RxViewUtils.RxViewAction() {
            /* class com.slzhibo.library.ui.view.dialog.PayAudienceListDialog.AnonymousClass2 */

            @Override // com.slzhibo.library.utils.RxViewUtils.RxViewAction
            public void action(Object obj) {
                if (!PayAudienceListDialog.this.tvAudienceList.isSelected()) {
                    PayAudienceListDialog payAudienceListDialog = PayAudienceListDialog.this;
                    payAudienceListDialog.pageNum = 1;
                    payAudienceListDialog.sendAudienceListRequest(payAudienceListDialog.rankUpSort, PayAudienceListDialog.this.pageNum, false, true);
                }
            }
        });
        RxViewUtils.getInstance().throttleFirst(this.tvStopBuy, 600, new RxViewUtils.RxViewAction() {
            /* class com.slzhibo.library.ui.view.dialog.PayAudienceListDialog.AnonymousClass3 */

            @Override // com.slzhibo.library.utils.RxViewUtils.RxViewAction
            public void action(Object obj) {
                PayAudienceListDialog.this.sendStopRequest();
            }
        });
        this.smartRefreshLayout.setOnLoadMoreListener(new OnLoadMoreListener() {
            /* class com.slzhibo.library.ui.view.dialog.PayAudienceListDialog.AnonymousClass4 */

            @Override // com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.listener.OnLoadMoreListener
            public void onLoadMore(@NonNull RefreshLayout refreshLayout) {
                PayAudienceListDialog payAudienceListDialog = PayAudienceListDialog.this;
                payAudienceListDialog.pageNum++;
                payAudienceListDialog.sendAudienceListRequest(payAudienceListDialog.rankUpSort, PayAudienceListDialog.this.pageNum, false, false);
            }
        });
        this.mAdapter.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() {
            /* class com.slzhibo.library.ui.view.dialog.PayAudienceListDialog.AnonymousClass5 */

            @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener
            public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                UserEntity userEntity = (UserEntity) baseQuickAdapter.getItem(i);
                if (userEntity != null && PayAudienceListDialog.this.simpleUserCardCallback != null) {
                    PayAudienceListDialog.this.simpleUserCardCallback.onUserItemClickListener(userEntity);
                }
            }
        });
        this.tvLoadingFail.setOnClickListener(new View.OnClickListener() {
            /* class com.slzhibo.library.ui.view.dialog.PayAudienceListDialog.AnonymousClass6 */

            public void onClick(View view) {
                if (PayAudienceListDialog.this.tvBasicInformation.isSelected()) {
                    PayAudienceListDialog.this.sendBaseInfoRequest();
                } else if (PayAudienceListDialog.this.tvAudienceList.isSelected()) {
                    PayAudienceListDialog payAudienceListDialog = PayAudienceListDialog.this;
                    payAudienceListDialog.pageNum = 1;
                    payAudienceListDialog.sendAudienceListRequest(payAudienceListDialog.rankUpSort, PayAudienceListDialog.this.pageNum, true, true);
                }
            }
        });
        this.ivRankDown.setOnClickListener(new View.OnClickListener() {
            /* class com.slzhibo.library.ui.view.dialog.PayAudienceListDialog.AnonymousClass7 */

            public void onClick(View view) {
                PayAudienceListDialog payAudienceListDialog = PayAudienceListDialog.this;
                payAudienceListDialog.rankUpSort = !payAudienceListDialog.rankUpSort;
                PayAudienceListDialog payAudienceListDialog2 = PayAudienceListDialog.this;
                payAudienceListDialog2.pageNum = 1;
                payAudienceListDialog2.sendAudienceListRequest(payAudienceListDialog2.rankUpSort, PayAudienceListDialog.this.pageNum, false, true);
            }
        });
    }

    private void initAdapter() {
        this.mRecyclerView.setLayoutManager(new LinearLayoutManager(this.mContext));
        this.mRecyclerView.addItemDecoration(new RVDividerLinear(this.mContext, R.color.fq_color_transparent, (float) ConvertUtils.dp2px(6.0f)));
        this.mAdapter = new PayAudienceAdapter(R.layout.fq_item_list_pay_audience);
        this.mRecyclerView.setAdapter(this.mAdapter);
        this.mAdapter.bindToRecyclerView(this.mRecyclerView);
        this.mAdapter.setEmptyView(new RecyclerIncomeEmptyView(this.mContext, 50));
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    @SuppressLint("WrongConstant")
    private void showContentView(int i) {
        int i2 = 0;
        this.llBasicContentView.setVisibility(i == 1 ? View.VISIBLE : View.INVISIBLE);
        LinearLayout linearLayout = this.llAudienceContentView;
        if (i != 2) {
            i2 = 4;
        }
        linearLayout.setVisibility(i2);
        this.tvLoadingFail.setVisibility(View.INVISIBLE);
        this.tvLoading.setVisibility(View.INVISIBLE);
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void showLoadingView() {
        this.llBasicContentView.setVisibility(View.INVISIBLE);
        this.llAudienceContentView.setVisibility(View.INVISIBLE);
        this.tvLoadingFail.setVisibility(View.INVISIBLE);
        this.tvLoading.setVisibility(View.VISIBLE);
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void showFailView() {
        this.llBasicContentView.setVisibility(View.INVISIBLE);
        this.llAudienceContentView.setVisibility(View.INVISIBLE);
        this.tvLoadingFail.setVisibility(View.VISIBLE);
        this.tvLoading.setVisibility(View.INVISIBLE);
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void sendBaseInfoRequest() {
        this.tvBasicInformation.setSelected(true);
        this.tvAudienceList.setSelected(false);
        ApiRetrofit.getInstance().getApiService().getTicketRoomBaseInfoService(new RequestParams().getTicketRoomBaseInfoParams(this.liveId, this.liveCount)).map(new ServerResultFunction<TicketRoomInfoEntity>() {
            /* class com.slzhibo.library.ui.view.dialog.PayAudienceListDialog.AnonymousClass9 */
        }).onErrorResumeNext(new HttpResultFunction()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).compose(bindToLifecycle()).subscribe(new SimpleRxObserver<TicketRoomInfoEntity>(this.mContext) {
            /* class com.slzhibo.library.ui.view.dialog.PayAudienceListDialog.AnonymousClass8 */

            @Override // io.reactivex.Observer, com.slzhibo.library.utils.live.SimpleRxObserver
            public void onSubscribe(Disposable disposable) {
                super.onSubscribe(disposable);
                PayAudienceListDialog.this.showLoadingView();
            }

            public void accept(TicketRoomInfoEntity ticketRoomInfoEntity) {
                if (ticketRoomInfoEntity != null) {
                    PayAudienceListDialog.this.showContentView(1);
                    PayAudienceListDialog.this.initBaseInfo(ticketRoomInfoEntity);
                }
            }

            @Override // io.reactivex.Observer, com.slzhibo.library.utils.live.SimpleRxObserver
            public void onError(Throwable th) {
                super.onError(th);
                PayAudienceListDialog.this.showFailView();
            }
        });
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void sendAudienceListRequest(boolean z, int i, final boolean z2, final boolean z3) {
        this.tvBasicInformation.setSelected(false);
        this.tvAudienceList.setSelected(true);
        ApiRetrofit.getInstance().getApiService().getTicketRoomUserListService(new RequestParams().getTicketRoomBaseInfoParams(this.liveId, this.liveCount, z, i)).map(new ServerResultFunction<HttpResultPageModel<UserEntity>>() {
            /* class com.slzhibo.library.ui.view.dialog.PayAudienceListDialog.AnonymousClass11 */
        }).onErrorResumeNext(new HttpResultFunction()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).compose(bindToLifecycle()).subscribe(new SimpleRxObserver<HttpResultPageModel<UserEntity>>(this.mContext) {
            /* class com.slzhibo.library.ui.view.dialog.PayAudienceListDialog.AnonymousClass10 */

            @Override // io.reactivex.Observer, com.slzhibo.library.utils.live.SimpleRxObserver
            public void onSubscribe(Disposable disposable) {
                super.onSubscribe(disposable);
                if (z2) {
                    PayAudienceListDialog.this.showLoadingView();
                }
            }

            public void accept(HttpResultPageModel<UserEntity> httpResultPageModel) {
                List<UserEntity> list;
                if (httpResultPageModel != null && (list = httpResultPageModel.dataList) != null) {
                    int i = httpResultPageModel.totalRowsCount;
                    if (i < 0) {
                        i = 0;
                    }
                    PayAudienceListDialog.this.tvPersonal.setText(( PayAudienceListDialog.this).mContext.getString(R.string.fq_pay_current_personal, String.valueOf(i)));
                    PayAudienceListDialog.this.ivRankDown.setImageResource(PayAudienceListDialog.this.rankUpSort ? R.drawable.fq_ic_pay_audience_rank_up : R.drawable.fq_ic_pay_audience_rank_down);
                    if (z3) {
                        PayAudienceListDialog.this.mAdapter.setNewData(list);
                    } else {
                        PayAudienceListDialog.this.mAdapter.addData((Collection) list);
                    }
                    AppUtils.updateRefreshLayoutFinishStatus(PayAudienceListDialog.this.smartRefreshLayout, httpResultPageModel.isMorePage(), z3);
                    PayAudienceListDialog.this.showContentView(2);
                }
            }

            @Override // io.reactivex.Observer, com.slzhibo.library.utils.live.SimpleRxObserver
            public void onError(Throwable th) {
                super.onError(th);
                PayAudienceListDialog.this.showFailView();
                if (!z3) {
                    PayAudienceListDialog.this.smartRefreshLayout.finishLoadMore();
                }
            }
        });
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void sendStopRequest() {
        TicketRoomInfoEntity ticketRoomInfoEntity2 = this.ticketRoomInfoEntity;
        this.switchAction = ticketRoomInfoEntity2 != null ? ticketRoomInfoEntity2.isOpenTicketEnterEnable() ? "0" : "1" : "";
        ApiRetrofit.getInstance().getApiService().getSwitchTicketRoomService(new RequestParams().getSwitchTicketRoomParams(this.liveId, this.liveCount, this.switchAction)).map(new ServerResultFunction<Object>() {
            /* class com.slzhibo.library.ui.view.dialog.PayAudienceListDialog.AnonymousClass13 */
        }).onErrorResumeNext(new HttpResultFunction()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).compose(bindToLifecycle()).subscribe(new SimpleRxObserver<Object>(this.mContext) {
            /* class com.slzhibo.library.ui.view.dialog.PayAudienceListDialog.AnonymousClass12 */

            @Override // io.reactivex.Observer, com.slzhibo.library.utils.live.SimpleRxObserver
            public void onSubscribe(Disposable disposable) {
                super.onSubscribe(disposable);
                if (TextUtils.equals(PayAudienceListDialog.this.switchAction, "1")) {
                    PayAudienceListDialog.this.tvStopBuy.setText(R.string.fq_pay_open_buying_tickets);
                } else {
                    PayAudienceListDialog.this.tvStopBuy.setText(R.string.fq_pay_stopping_buying_tickets);
                }
            }

            @Override // com.slzhibo.library.utils.live.SimpleRxObserver
            public void accept(Object obj) {
                if (obj != null) {
                    if (TextUtils.equals(PayAudienceListDialog.this.switchAction, "1")) {
                        PayAudienceListDialog.this.ticketRoomInfoEntity.setTicketRoomSwitch("1");
                        PayAudienceListDialog.this.tvStopBuy.setText(R.string.fq_pay_stop_buying_tickets);
                        return;
                    }
                    PayAudienceListDialog.this.ticketRoomInfoEntity.setTicketRoomSwitch("0");
                    PayAudienceListDialog.this.tvStopBuy.setText(R.string.fq_pay_open_tickets);
                    PayAudienceListDialog.this.showToast(R.string.fq_pay_stopped_buying_tickets_tips);
                }
            }

            @Override // io.reactivex.Observer, com.slzhibo.library.utils.live.SimpleRxObserver
            public void onError(Throwable th) {
                super.onError(th);
            }
        });
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void initBaseInfo(TicketRoomInfoEntity ticketRoomInfoEntity2) {
        long currentTimeMillis = ((System.currentTimeMillis() - this.startLiveTimeMillis) % 3600000) / 60000;
        if (currentTimeMillis < 1) {
            currentTimeMillis = 0;
        }
        this.ticketRoomInfoEntity = ticketRoomInfoEntity2;
        this.tvTotalPersonal.setText(ticketRoomInfoEntity2.totalUserNum);
        this.tvCurrentPersonal.setText(ticketRoomInfoEntity2.currentUserNum);
        this.tvLiveTime.setText(this.mContext.getString(R.string.fq_live_time_minute, String.valueOf(currentTimeMillis)));
        this.tvLiveIncome.setText(AppUtils.formatMoneyUnitStr(this.mContext, ticketRoomInfoEntity2.income, true));
        this.tvStopBuy.setText(ticketRoomInfoEntity2.isOpenTicketEnterEnable() ? R.string.fq_pay_stop_buying_tickets : R.string.fq_pay_open_tickets);
    }
}
