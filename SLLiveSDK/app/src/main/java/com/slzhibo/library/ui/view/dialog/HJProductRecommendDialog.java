package com.slzhibo.library.ui.view.dialog;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
//import android.support.annotation.NonNull;
//import android.support.v7.widget.GridLayoutManager;
//import android.support.v7.widget.LinearLayoutManager;
//import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.blankj.utilcode.util.LogUtils;
import com.slzhibo.library.R;
import com.slzhibo.library.http.ApiRetrofit;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.bean.HttpResultPageModel;
import com.slzhibo.library.http.function.HttpResultFunction;
import com.slzhibo.library.http.function.ServerResultFunction;
import com.slzhibo.library.model.HJProductDetailEntity;
import com.slzhibo.library.model.HJProductEntity;
import com.slzhibo.library.model.MyAccountEntity;
import com.slzhibo.library.ui.activity.home.VodPlayerActivity;
import com.slzhibo.library.ui.adapter.HJProductDetailAdapter;
import com.slzhibo.library.ui.adapter.HJProductRecommendAdapter;
import com.slzhibo.library.ui.interfaces.OnHJProductCallback;
import com.slzhibo.library.ui.interfaces.impl.SimpleOnHJProductCallback;
import com.slzhibo.library.ui.view.dialog.base.BaseBottomDialogFragment;
import com.slzhibo.library.ui.view.dialog.base.BaseRxDialogFragment;
import com.slzhibo.library.ui.view.divider.RVDividerProductDetail;
import com.slzhibo.library.ui.view.emptyview.RecyclerIncomeEmptyView;
import com.slzhibo.library.ui.view.headview.HJProductDetailHeadView;
import com.slzhibo.library.ui.view.headview.HJProductListHeadView;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.SmartRefreshLayout;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshLayout;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.listener.OnRefreshLoadMoreListener;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.NumberUtils;
import com.slzhibo.library.utils.UserInfoManager;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.live.SimpleRxObserver;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

public class HJProductRecommendDialog extends BaseBottomDialogFragment {
    private String anchorId;
    private String currentProductId;
    private String currentProductPrice;
    private HJProductDetailHeadView detailHeadView;
    private int detailPageNum = 1;
    private boolean isCurrentProductBuy = false;
    private ImageView iv_close;
    private HJProductListHeadView listHeadView;
    private OnHJProductCallback onHJProductCallback;
    private final int pageSize = 100;
    private HJProductBuyDialog productBuyDialog;
    private HJProductDetailAdapter productDetailAdapter;
    private HJProductRecommendAdapter productListAdapter;
    private SmartRefreshLayout refreshLayoutDetail;
    private SmartRefreshLayout refreshLayoutList;
    private RecyclerView rvProductDetail;
    private RecyclerView rvProductList;
    private String shelfId;
    private boolean sortTypeFlag = true;
    private TextView tvDialogTitle;
    private TextView tvProductDetail;

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseRxDialogFragment
    public float getDimAmount() {
        return 0.0f;
    }

    /* access modifiers changed from: protected */
    @Override // com.slzhibo.library.ui.view.dialog.base.BaseBottomDialogFragment
    public double getHeightScale() {
        return 0.7d;
    }

    static /* synthetic */ int access$608(HJProductRecommendDialog hJProductRecommendDialog) {
        int i = hJProductRecommendDialog.detailPageNum;
        hJProductRecommendDialog.detailPageNum = i + 1;
        return i;
    }

    public static HJProductRecommendDialog newInstance(String str, String str2, HJProductEntity hJProductEntity, OnHJProductCallback onHJProductCallback2) {
        Bundle bundle = new Bundle();
        HJProductRecommendDialog hJProductRecommendDialog = new HJProductRecommendDialog();
        bundle.putString(ConstantUtils.RESULT_ID, str);
        bundle.putString(ConstantUtils.RESULT_FLAG, str2);
        bundle.putParcelable(ConstantUtils.RESULT_ITEM, hJProductEntity);
        hJProductRecommendDialog.setArguments(bundle);
        hJProductRecommendDialog.setOnHJProductCallback(onHJProductCallback2);
        return hJProductRecommendDialog;
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseRxDialogFragment
    public void getBundle(Bundle bundle) {
        super.getBundle(bundle);
        this.shelfId = bundle.getString(ConstantUtils.RESULT_ID);
        this.anchorId = bundle.getString(ConstantUtils.RESULT_FLAG);
        HJProductEntity hJProductEntity = (HJProductEntity) bundle.getParcelable(ConstantUtils.RESULT_ITEM);
    }

    /* access modifiers changed from: protected */
    @Override // com.slzhibo.library.ui.view.dialog.base.BaseBottomDialogFragment
    public int getLayoutRes() {
        return R.layout.fq_dialog_hj_product_recommend;
    }

    /* access modifiers changed from: protected */
    @Override // com.slzhibo.library.ui.view.dialog.base.BaseBottomDialogFragment
    public void initView(View view) {
        this.tvDialogTitle = (TextView) view.findViewById(R.id.tv_dialog_title);
        this.tvProductDetail = (TextView) view.findViewById(R.id.tv_product_detail);
        this.iv_close = (ImageView) view.findViewById(R.id.iv_close);
        this.refreshLayoutList = (SmartRefreshLayout) view.findViewById(R.id.refreshLayout_list);
        this.rvProductList = (RecyclerView) view.findViewById(R.id.rv_product_list);
        this.refreshLayoutDetail = (SmartRefreshLayout) view.findViewById(R.id.refreshLayout_detail);
        this.rvProductDetail = (RecyclerView) view.findViewById(R.id.rv_product_detail);
        initProductDetailAdapter();
        initProductListAdapter();
        initContentView(1);
    }

    /* access modifiers changed from: protected */
    @Override // com.slzhibo.library.ui.view.dialog.base.BaseBottomDialogFragment
    public void initListener(View view) {
        super.initListener(view);
        this.iv_close.setOnClickListener(new View.OnClickListener() {
            /* class com.slzhibo.library.ui.view.dialog.HJProductRecommendDialog.AnonymousClass1 */

            public void onClick(View view) {
                HJProductRecommendDialog.this.dismiss();
            }
        });
        this.tvProductDetail.setOnClickListener(new View.OnClickListener() {
            /* class com.slzhibo.library.ui.view.dialog.HJProductRecommendDialog.AnonymousClass2 */

            public void onClick(View view) {
                HJProductRecommendDialog.this.initContentView(1);
            }
        });
        this.productListAdapter.setOnItemChildClickListener(new BaseQuickAdapter.OnItemChildClickListener() {
            /* class com.slzhibo.library.ui.view.dialog.HJProductRecommendDialog.AnonymousClass3 */

            @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemChildClickListener
            public void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                HJProductEntity hJProductEntity = (HJProductEntity) baseQuickAdapter.getItem(i);
                if (hJProductEntity != null && view.getId() == R.id.tv_action) {
                    HJProductRecommendDialog.this.toProductDetail(hJProductEntity);
                }
            }
        });
        this.productListAdapter.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() {
            /* class com.slzhibo.library.ui.view.dialog.HJProductRecommendDialog.AnonymousClass4 */

            @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener
            public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                HJProductEntity hJProductEntity = (HJProductEntity) baseQuickAdapter.getItem(i);
                if (hJProductEntity != null) {
                    HJProductRecommendDialog.this.toProductDetail(hJProductEntity);
                }
            }
        });
        this.productDetailAdapter.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() {
            /* class com.slzhibo.library.ui.view.dialog.HJProductRecommendDialog.AnonymousClass5 */

            @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener
            public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                HJProductDetailEntity hJProductDetailEntity = (HJProductDetailEntity) baseQuickAdapter.getItem(i);
                if (hJProductDetailEntity != null) {
                    if (!HJProductRecommendDialog.this.isCurrentProductBuy) {
                        HJProductRecommendDialog.this.showBuyDialog();
                        return;
                    }
                    Intent intent = new Intent(( HJProductRecommendDialog.this).mContext, VodPlayerActivity.class);
                    intent.putExtra(ConstantUtils.RESULT_ITEM, hJProductDetailEntity);
                    HJProductRecommendDialog.this.startActivity(intent);
                }
            }
        });
        this.refreshLayoutList.setOnRefreshLoadMoreListener(new OnRefreshLoadMoreListener() {
            /* class com.slzhibo.library.ui.view.dialog.HJProductRecommendDialog.AnonymousClass6 */

            @Override // com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.listener.OnLoadMoreListener
            public void onLoadMore(@NonNull RefreshLayout refreshLayout) {
                HJProductRecommendDialog hJProductRecommendDialog = HJProductRecommendDialog.this;
                hJProductRecommendDialog.pageNum++;
                hJProductRecommendDialog.sendProductListRequest(false);
            }

            @Override // com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.listener.OnRefreshListener
            public void onRefresh(@NonNull RefreshLayout refreshLayout) {
                refreshLayout.resetNoMoreData();
                HJProductRecommendDialog.this.sendProductListRequest(true);
                refreshLayout.finishRefresh();
            }
        });
        this.refreshLayoutDetail.setOnRefreshLoadMoreListener(new OnRefreshLoadMoreListener() {
            /* class com.slzhibo.library.ui.view.dialog.HJProductRecommendDialog.AnonymousClass7 */

            @Override // com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.listener.OnLoadMoreListener
            public void onLoadMore(@NonNull RefreshLayout refreshLayout) {
                HJProductRecommendDialog.access$608(HJProductRecommendDialog.this);
                HJProductRecommendDialog.this.sendProductDetailRequest(false);
            }

            @Override // com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.listener.OnRefreshListener
            public void onRefresh(@NonNull RefreshLayout refreshLayout) {
                refreshLayout.resetNoMoreData();
                HJProductRecommendDialog.this.sendProductInfoRequest();
                refreshLayout.finishRefresh();
            }
        });
    }

    @Override // android.support.v4.app.Fragment, com.slzhibo.library.utils.rxlifecycle2.components.support.RxDialogFragment
    public void onResume() {
        super.onResume();
        initContentView(1);
        sendProductListRequest(true);
    }

    @Override // android.support.v4.app.DialogFragment, com.slzhibo.library.ui.view.dialog.base.BaseRxDialogFragment
    public void dismiss() {
        dismissDialogFragment(this.productBuyDialog);
        super.dismiss();
    }

    public void setOnHJProductCallback(OnHJProductCallback onHJProductCallback2) {
        this.onHJProductCallback = onHJProductCallback2;
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    @SuppressLint("WrongConstant")
    private void initContentView(int i) {
        int i2 = 0;
        this.refreshLayoutList.setVisibility(i == 1 ? View.VISIBLE : View.INVISIBLE);
        this.refreshLayoutDetail.setVisibility(i == 2 ? View.VISIBLE : View.INVISIBLE);
        this.tvDialogTitle.setVisibility(i == 1 ? View.VISIBLE : View.INVISIBLE);
        this.iv_close.setVisibility(i == 1 ? View.VISIBLE : View.INVISIBLE);
        TextView textView = this.tvProductDetail;
        if (i != 2) {
            i2 = 4;
        }
        textView.setVisibility(i2);
    }

    private void initProductListAdapter() {
        this.listHeadView = new HJProductListHeadView(this.mContext);
        this.rvProductList.setLayoutManager(new LinearLayoutManager(this.mContext));
        this.productListAdapter = new HJProductRecommendAdapter(R.layout.fq_item_list_hj_live_product);
        this.rvProductList.setAdapter(this.productListAdapter);
        this.productListAdapter.bindToRecyclerView(this.rvProductList);
        this.productListAdapter.setEmptyView(new RecyclerIncomeEmptyView(this.mContext, 65));
        this.productListAdapter.addHeaderView(this.listHeadView);
    }

    private void initProductDetailAdapter() {
        this.detailHeadView = new HJProductDetailHeadView(this.mContext);
        this.productDetailAdapter = new HJProductDetailAdapter(R.layout.fq_item_list_hj_live_product_content);
        this.rvProductDetail.setLayoutManager(new GridLayoutManager(this.mContext, 2));
        this.rvProductDetail.setHasFixedSize(true);
        this.rvProductDetail.addItemDecoration(new RVDividerProductDetail(this.mContext, R.color.fq_colorBgPrimary_2));
        this.rvProductDetail.setAdapter(this.productDetailAdapter);
        this.productDetailAdapter.bindToRecyclerView(this.rvProductDetail);
        this.productDetailAdapter.addHeaderView(this.detailHeadView);
        this.productDetailAdapter.setEmptyView(new RecyclerIncomeEmptyView(this.mContext, 65));
        this.productDetailAdapter.setHeaderAndEmpty(true);
        this.detailHeadView.setSubscribeClickListener(new View.OnClickListener() {
            /* class com.slzhibo.library.ui.view.dialog.HJProductRecommendDialog.AnonymousClass8 */

            public void onClick(View view) {
                HJProductRecommendDialog.this.sendBuyRequest();
            }
        });
        this.detailHeadView.setSortTypeClickListener(new View.OnClickListener() {
            /* class com.slzhibo.library.ui.view.dialog.HJProductRecommendDialog.AnonymousClass9 */

            public void onClick(View view) {
                HJProductRecommendDialog hJProductRecommendDialog = HJProductRecommendDialog.this;
                hJProductRecommendDialog.sortTypeFlag = !hJProductRecommendDialog.sortTypeFlag;
                HJProductRecommendDialog.this.detailHeadView.setSortTypeText(HJProductRecommendDialog.this.sortTypeFlag);
                HJProductRecommendDialog.this.sendProductDetailRequest(true);
            }
        });
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void toProductDetail(HJProductEntity hJProductEntity) {
        this.currentProductId = hJProductEntity.productId;
        this.sortTypeFlag = true;
        this.detailHeadView.setSortTypeText(true);
        this.tvProductDetail.setText(hJProductEntity.productName);
        initContentView(2);
        sendProductInfoRequest();
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    public void showBuyDialog() {
        SimpleOnHJProductCallback simpleOnHJProductCallback = new SimpleOnHJProductCallback() { // from class: com.slzhibo.library.ui.view.dialog.HJProductRecommendDialog.10
            @Override // com.slzhibo.library.ui.interfaces.impl.SimpleOnHJProductCallback, com.slzhibo.library.ui.interfaces.OnHJProductCallback
            public void onBuyProductClickListener() {
                super.onBuyProductClickListener();
                HJProductRecommendDialog.this.sendBuyRequest();
            }
        };
        if (this.productBuyDialog == null) {
            this.productBuyDialog = HJProductBuyDialog.newInstance(simpleOnHJProductCallback);
            this.productBuyDialog.show(getChildFragmentManager());
            return;
        }
        this.productBuyDialog.setArguments(new Bundle());
        this.productBuyDialog.setOnHJProductCallback(simpleOnHJProductCallback);
        showDialogFragment(this.productBuyDialog);
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void sendProductListRequest(boolean z) {
        if (z) {
            this.pageNum = 1;
        }
        ApiRetrofit.getInstance().getApiService().userProductListService(new RequestParams().getPageListByShelfIdParams(this.shelfId, this.pageNum, this.pageSize)).map(new ServerResultFunction<List<HJProductEntity>>() {
            /* class com.slzhibo.library.ui.view.dialog.HJProductRecommendDialog.AnonymousClass13 */
        }).flatMap(new Function<List<HJProductEntity>, ObservableSource<List<HJProductEntity>>>() {
            /* class com.slzhibo.library.ui.view.dialog.HJProductRecommendDialog.AnonymousClass12 */

            public ObservableSource<List<HJProductEntity>> apply(List<HJProductEntity> list) throws Exception {
                return Observable.just(HJProductRecommendDialog.this.formatSortProductListByHot(list));
            }
        }).onErrorResumeNext(new HttpResultFunction()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SimpleRxObserver<List<HJProductEntity>>(this.mContext) {
            /* class com.slzhibo.library.ui.view.dialog.HJProductRecommendDialog.AnonymousClass11 */

            @Override // io.reactivex.Observer, com.slzhibo.library.utils.live.SimpleRxObserver
            public void onSubscribe(Disposable disposable) {
            }

            public void accept(List<HJProductEntity> list) {
                HJProductRecommendDialog.this.productListAdapter.setNewData(list);
                HJProductRecommendDialog.this.listHeadView.initData(list.size());
            }

            @Override // io.reactivex.Observer, com.slzhibo.library.utils.live.SimpleRxObserver
            public void onError(Throwable th) {
                super.onError(th);
            }
        });
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    public void sendProductDetailRequest(final boolean z) {
        if (z) {
            this.detailPageNum = 1;
        }
        ApiRetrofit.getInstance().getApiService().userProductDetailListService(new RequestParams().getProductDetailListParams(this.currentProductId, this.sortTypeFlag ? "1" : "2", this.detailPageNum)).map(new ServerResultFunction<HttpResultPageModel<HJProductDetailEntity>>() { // from class: com.slzhibo.library.ui.view.dialog.HJProductRecommendDialog.15
        }).onErrorResumeNext(new HttpResultFunction()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SimpleRxObserver<HttpResultPageModel<HJProductDetailEntity>>(this.mContext) { // from class: com.slzhibo.library.ui.view.dialog.HJProductRecommendDialog.14
            @Override // com.slzhibo.library.utils.live.SimpleRxObserver, io.reactivex.Observer
            public void onSubscribe(Disposable disposable) {
            }

            public void accept(HttpResultPageModel<HJProductDetailEntity> httpResultPageModel) {
                if (httpResultPageModel != null) {
                    List<HJProductDetailEntity> list = httpResultPageModel.dataList;
                    if (z) {
                        HJProductRecommendDialog.this.productDetailAdapter.setNewData(list);
                        HJProductRecommendDialog.this.detailHeadView.updateTotalNum(httpResultPageModel.totalRowsCount);
                    } else {
                        HJProductRecommendDialog.this.productDetailAdapter.addData((Collection) list);
                    }
                    AppUtils.updateRefreshLayoutFinishStatus(HJProductRecommendDialog.this.refreshLayoutDetail, httpResultPageModel.isMorePage(), z);
                }
            }

            @Override // com.slzhibo.library.utils.live.SimpleRxObserver, io.reactivex.Observer
            public void onError(Throwable th) {
                super.onError(th);
                if (!z) {
                    HJProductRecommendDialog.this.refreshLayoutDetail.finishLoadMore();
                }
            }
        });
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void sendBuyRequest() {
        if (isRestrictionUser()) {
            ApiRetrofit.getInstance().getApiService().userProductBuyService(new RequestParams().getBuyProductParams(this.currentProductId, this.currentProductPrice)).map(new ServerResultFunction<MyAccountEntity>() {
                /* class com.slzhibo.library.ui.view.dialog.HJProductRecommendDialog.AnonymousClass17 */
            }).onErrorResumeNext(new HttpResultFunction()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).compose(bindToLifecycle()).subscribe(new SimpleRxObserver<MyAccountEntity>(this.mContext) {
                /* class com.slzhibo.library.ui.view.dialog.HJProductRecommendDialog.AnonymousClass16 */

                @Override // io.reactivex.Observer, com.slzhibo.library.utils.live.SimpleRxObserver
                public void onSubscribe(Disposable disposable) {
                    super.onSubscribe(disposable);
                    HJProductRecommendDialog.this.showLoadingDialog(true);
                }

                public void accept(MyAccountEntity myAccountEntity) {
                    HJProductRecommendDialog.this.dismissLoadingDialog();
                    HJProductRecommendDialog.this.showToast(R.string.fq_hj_buy_success_tips);
                    HJProductRecommendDialog.this.isCurrentProductBuy = true;
                    HJProductRecommendDialog.this.updateBuyProductItemStatus(true);
                    HJProductRecommendDialog.this.detailHeadView.updateProductBuyStatus(true);
                    if (HJProductRecommendDialog.this.onHJProductCallback != null) {
                        HJProductRecommendDialog.this.onHJProductCallback.onBuyProductSuccessCallback(myAccountEntity);
                    }
                }

                @Override // com.slzhibo.library.utils.live.SimpleRxObserver
                public void onError(int i, String str) {
                    super.onError(i, str);
                    HJProductRecommendDialog.this.dismissLoadingDialog();
                    if (AppUtils.isBalanceNotEnoughToRecharge(( HJProductRecommendDialog.this).mContext, i)) {
                    }
                }
            });
        }
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void sendProductInfoRequest() {
        ApiRetrofit.getInstance().getApiService().productInfoService(new RequestParams().getProductIdParams(this.currentProductId)).map(new ServerResultFunction<HJProductEntity>() {
            /* class com.slzhibo.library.ui.view.dialog.HJProductRecommendDialog.AnonymousClass19 */
        }).onErrorResumeNext(new HttpResultFunction()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).compose(bindToLifecycle()).subscribe(new SimpleRxObserver<HJProductEntity>(this.mContext) {
            /* class com.slzhibo.library.ui.view.dialog.HJProductRecommendDialog.AnonymousClass18 */

            @Override // io.reactivex.Observer, com.slzhibo.library.utils.live.SimpleRxObserver
            public void onSubscribe(Disposable disposable) {
                super.onSubscribe(disposable);
            }

            public void accept(HJProductEntity hJProductEntity) {
                HJProductRecommendDialog.this.currentProductPrice = hJProductEntity.getPurchasedPrice();
                if (TextUtils.equals(HJProductRecommendDialog.this.anchorId, UserInfoManager.getInstance().getUserId())) {
                    HJProductRecommendDialog.this.isCurrentProductBuy = true;
                } else {
                    HJProductRecommendDialog.this.isCurrentProductBuy = hJProductEntity.isProductPurchasedFlag();
                }
                HJProductRecommendDialog.this.detailHeadView.initData(hJProductEntity, HJProductRecommendDialog.this.isCurrentProductBuy);
                HJProductRecommendDialog.this.sendProductDetailRequest(true);
            }
        });
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    public void updateBuyProductItemStatus(final boolean z) {
        Observable.just(this.productListAdapter.getData()).map(new Function() { // from class: com.slzhibo.library.ui.view.dialog.-$$Lambda$HJProductRecommendDialog$v0mkP4Y1LqWqHfxIaW447qJP3m4
            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) throws Exception {
                return HJProductRecommendDialog.this.lambda$updateBuyProductItemStatus$0$HJProductRecommendDialog(z, (List) obj);
            }
        }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SimpleRxObserver<Boolean>() { // from class: com.slzhibo.library.ui.view.dialog.HJProductRecommendDialog.20
            public void accept(Boolean bool) {
                HJProductRecommendDialog.this.productListAdapter.notifyDataSetChanged();
            }
        });
    }

    public /* synthetic */ Boolean lambda$updateBuyProductItemStatus$0$HJProductRecommendDialog(boolean z, List list) throws Exception {
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            HJProductEntity hJProductEntity = (HJProductEntity) it2.next();
            if (TextUtils.equals(this.currentProductId, hJProductEntity.productId)) {
                hJProductEntity.setProductPurchasedStatus(z);
            }
        }
        return true;
    }

    public void updateHotProductItemStatus(final String str, final boolean z) {
        Observable.just(this.productListAdapter.getData()).flatMap(new Function<List<HJProductEntity>, ObservableSource<List<HJProductEntity>>>() {
            /* class com.slzhibo.library.ui.view.dialog.HJProductRecommendDialog.AnonymousClass22 */

            public ObservableSource<List<HJProductEntity>> apply(List<HJProductEntity> list) throws Exception {
                for (HJProductEntity hJProductEntity : list) {
                    if (!z) {
                        hJProductEntity.setHotFlag(false);
                    } else hJProductEntity.setHotFlag(TextUtils.equals(str, hJProductEntity.productId));
                }
                if (z) {
                    list = HJProductRecommendDialog.this.formatSortProductListByHot(list);
                }
                if (!z) {
                    Collections.sort(list, new Comparator<HJProductEntity>() {
                        /* class com.slzhibo.library.ui.view.dialog.HJProductRecommendDialog.AnonymousClass22.AnonymousClass1 */

                        public int compare(HJProductEntity hJProductEntity, HJProductEntity hJProductEntity2) {
                            int string2int = NumberUtils.string2int(hJProductEntity.sequence) - NumberUtils.string2int(hJProductEntity2.sequence);
                            if (string2int > 0) {
                                return 1;
                            }
                            return string2int < 0 ? -1 : 0;
                        }
                    });
                }
                return Observable.just(list);
            }
        }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer<List<HJProductEntity>>() {
            /* class com.slzhibo.library.ui.view.dialog.HJProductRecommendDialog.AnonymousClass21 */

            public void accept(List<HJProductEntity> list) throws Exception {
                HJProductRecommendDialog.this.productListAdapter.replaceData(list);
            }
        });
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private List<HJProductEntity> formatSortProductListByHot(List<HJProductEntity> list) {
        ArrayList arrayList = new ArrayList();
        if (list != null && !list.isEmpty()) {
            int i = 0;
            while (i < list.size()) {
                i++;
                list.get(i).sequence = String.valueOf(i);
            }
            HJProductEntity hotProductItem = getHotProductItem(list);
            if (hotProductItem == null) {
                return list;
            }
            arrayList.add(hotProductItem);
            for (HJProductEntity hJProductEntity : list) {
                if (!hJProductEntity.isHotFlag()) {
                    arrayList.add(hJProductEntity);
                }
            }
            LogUtils.json(arrayList);
        }
        return arrayList;
    }

    private HJProductEntity getHotProductItem(List<HJProductEntity> list) {
        if (list == null || list.isEmpty()) {
            return null;
        }
        for (HJProductEntity hJProductEntity : list) {
            if (hJProductEntity.isHotFlag()) {
                return hJProductEntity;
            }
        }
        return null;
    }
}
