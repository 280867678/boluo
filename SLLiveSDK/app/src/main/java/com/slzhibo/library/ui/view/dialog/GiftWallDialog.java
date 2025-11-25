package com.slzhibo.library.ui.view.dialog;

import android.annotation.SuppressLint;
import android.os.Bundle;
//import android.support.v7.widget.GridLayoutManager;
//import android.support.v7.widget.LinearLayoutManager;
//import android.support.v7.widget.RecyclerView;
import android.text.Html;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.slzhibo.library.R;
import com.slzhibo.library.http.ApiRetrofit;
import com.slzhibo.library.http.ApiService;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.function.HttpResultFunction;
import com.slzhibo.library.http.function.ServerResultFunction;
import com.slzhibo.library.model.AnchorEntity;
import com.slzhibo.library.model.GiftWallEntity;
import com.slzhibo.library.model.H5WebDataEntity;
import com.slzhibo.library.ui.adapter.GiftWallAdapter;
import com.slzhibo.library.ui.adapter.GiftWallAnchorRankingAdapter;
import com.slzhibo.library.ui.view.dialog.base.BaseBottomDialogFragment;
import com.slzhibo.library.ui.view.dialog.base.BaseRxDialogFragment;
import com.slzhibo.library.ui.view.divider.RVDividerLinear;
import com.slzhibo.library.ui.view.emptyview.RecyclerIncomeEmptyView;
import com.slzhibo.library.ui.view.widget.Html5WebView;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.live.SimpleRxObserver;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.BiFunction;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.List;

public class GiftWallDialog extends BaseBottomDialogFragment {
    private String anchorAppId;
    private AnchorEntity anchorEntity;
    private String anchorId;
    private GiftWallAnchorRankingAdapter anchorRankingAdapter;
    private int contentType = 1;
    private List<GiftWallEntity.GiftWallGiftItemEntity> giftList = null;
    private GiftWallAdapter giftWallAdapter;
    private boolean isDimAmount = false;
    private ImageView ivAvatar;
    private ImageView ivClose;
    private ImageView ivHelp;
    private LinearLayout llGiftWallBg;
    private RecyclerView recyclerViewGift;
    private RecyclerView recyclerViewRanking;
    private TextView tvAnchorNickname;
    private TextView tvDialogTitle;
    private TextView tvLightCount;
    private TextView tvLoading;
    private TextView tvLoadingFail;
    private TextView tvRanking;
    private TextView tvRankingTop;
    private Html5WebView webViewDesc;

    /* access modifiers changed from: protected */
    @Override // com.slzhibo.library.ui.view.dialog.base.BaseBottomDialogFragment
    public double getHeightScale() {
        return 0.6d;
    }

    public static GiftWallDialog newInstance(AnchorEntity anchorEntity2) {
        Bundle bundle = new Bundle();
        bundle.putParcelable(ConstantUtils.RESULT_ITEM, anchorEntity2);
        GiftWallDialog giftWallDialog = new GiftWallDialog();
        giftWallDialog.setArguments(bundle);
        return giftWallDialog;
    }

    public static GiftWallDialog newInstance(AnchorEntity anchorEntity2, boolean z) {
        Bundle bundle = new Bundle();
        bundle.putParcelable(ConstantUtils.RESULT_ITEM, anchorEntity2);
        bundle.putBoolean(ConstantUtils.RESULT_FLAG, z);
        GiftWallDialog giftWallDialog = new GiftWallDialog();
        giftWallDialog.setArguments(bundle);
        return giftWallDialog;
    }

    /* access modifiers changed from: protected */
    @Override // com.slzhibo.library.ui.view.dialog.base.BaseBottomDialogFragment
    public int getLayoutRes() {
        return R.layout.fq_dialog_achieve_gift_wall_view;
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseRxDialogFragment
    public void getBundle(Bundle bundle) {
        super.getBundle(bundle);
        this.anchorEntity = (AnchorEntity) bundle.getParcelable(ConstantUtils.RESULT_ITEM);
        this.isDimAmount = bundle.getBoolean(ConstantUtils.RESULT_FLAG, false);
    }

    /* access modifiers changed from: protected */
    @Override // com.slzhibo.library.ui.view.dialog.base.BaseBottomDialogFragment
    public void initView(View view) {
        this.ivClose = (ImageView) view.findViewById(R.id.iv_close);
        this.ivHelp = (ImageView) view.findViewById(R.id.iv_help);
        this.ivAvatar = (ImageView) view.findViewById(R.id.iv_avatar);
        this.tvLoading = (TextView) view.findViewById(R.id.tv_loading);
        this.tvLoadingFail = (TextView) view.findViewById(R.id.tv_loading_fail);
        this.tvDialogTitle = (TextView) view.findViewById(R.id.tv_dialog_title);
        this.tvAnchorNickname = (TextView) view.findViewById(R.id.tv_anchor_nickname);
        this.tvLightCount = (TextView) view.findViewById(R.id.tv_light_count);
        this.tvRanking = (TextView) view.findViewById(R.id.tv_ranking);
        this.tvRankingTop = (TextView) view.findViewById(R.id.tv_ranking_top);
        this.llGiftWallBg = (LinearLayout) view.findViewById(R.id.ll_gift_wall_bg);
        this.recyclerViewGift = (RecyclerView) view.findViewById(R.id.recycler_view_gift);
        this.recyclerViewRanking = (RecyclerView) view.findViewById(R.id.recycler_view_ranking);
        this.webViewDesc = (Html5WebView) view.findViewById(R.id.web_view);
        this.webViewDesc.getSettings().setLoadWithOverviewMode(false);
        this.webViewDesc.getSettings().setUseWideViewPort(false);
        initGiftAdapter();
        initRankingAdapter();
    }

    @Override // android.support.v4.app.Fragment, com.slzhibo.library.utils.rxlifecycle2.components.support.RxDialogFragment
    public void onResume() {
        super.onResume();
        sendGiftRequest();
    }

    /* access modifiers changed from: protected */
    @Override // com.slzhibo.library.ui.view.dialog.base.BaseBottomDialogFragment
    public void initListener(View view) {
        super.initListener(view);
        this.ivClose.setOnClickListener(new View.OnClickListener() {
            /* class com.slzhibo.library.ui.view.dialog.$$Lambda$GiftWallDialog$tdOLXGgWenUo3slnc4MetZiZvg */

            public final void onClick(View view) {
                GiftWallDialog.this.lambda$initListener$0$GiftWallDialog(view);
            }
        });
        this.tvRankingTop.setOnClickListener(new View.OnClickListener() {
            /* class com.slzhibo.library.ui.view.dialog.$$Lambda$GiftWallDialog$nvRHSq3RKkr2KQ2O_UcdX6iXMo */

            public final void onClick(View view) {
                GiftWallDialog.this.lambda$initListener$1$GiftWallDialog(view);
            }
        });
        this.ivHelp.setOnClickListener(new View.OnClickListener() {
            /* class com.slzhibo.library.ui.view.dialog.$$Lambda$GiftWallDialog$9AIbt7JxB2OppgghCZ_zndrnds */

            public final void onClick(View view) {
                GiftWallDialog.this.lambda$initListener$2$GiftWallDialog(view);
            }
        });
        this.tvLoadingFail.setOnClickListener(new View.OnClickListener() {
            /* class com.slzhibo.library.ui.view.dialog.$$Lambda$GiftWallDialog$GaHigBEP_srMdqeQf_LfZV0vV3w */

            public final void onClick(View view) {
                GiftWallDialog.this.lambda$initListener$3$GiftWallDialog(view);
            }
        });
    }

    public /* synthetic */ void lambda$initListener$0$GiftWallDialog(View view) {
        if (this.contentType == 1) {
            dismiss();
            return;
        }
        this.contentType = 1;
        showContentView();
    }

    public /* synthetic */ void lambda$initListener$1$GiftWallDialog(View view) {
        sendAnchorRankingRequest();
    }

    public /* synthetic */ void lambda$initListener$2$GiftWallDialog(View view) {
        sendDescRequest();
    }

    public /* synthetic */ void lambda$initListener$3$GiftWallDialog(View view) {
        int i = this.contentType;
        if (i == 1) {
            sendGiftRequest();
        } else if (i == 2) {
            sendAnchorRankingRequest();
        } else if (i == 3) {
            sendDescRequest();
        }
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseRxDialogFragment
    public float getDimAmount() {
        if (this.isDimAmount) {
            return super.getDimAmount();
        }
        return 0.0f;
    }

    private void initGiftAdapter() {
        this.giftWallAdapter = new GiftWallAdapter(R.layout.fq_item_grid_achieve_gift_wall_view);
        this.recyclerViewGift.setLayoutManager(new GridLayoutManager(this.mContext, 4));
        this.recyclerViewGift.setHasFixedSize(true);
        this.recyclerViewGift.setAdapter(this.giftWallAdapter);
        this.giftWallAdapter.bindToRecyclerView(this.recyclerViewGift);
    }

    private void initRankingAdapter() {
        this.anchorRankingAdapter = new GiftWallAnchorRankingAdapter(R.layout.fq_item_list_achieve_anchor_ranking_view);
        this.recyclerViewRanking.setLayoutManager(new LinearLayoutManager(this.mContext));
        this.recyclerViewRanking.addItemDecoration(new RVDividerLinear(this.mContext, R.color.fq_color_transparent, 16.0f));
        this.recyclerViewRanking.setHasFixedSize(true);
        this.recyclerViewRanking.setAdapter(this.anchorRankingAdapter);
        this.anchorRankingAdapter.bindToRecyclerView(this.recyclerViewRanking);
        this.giftWallAdapter.setEmptyView(new RecyclerIncomeEmptyView(this.mContext, 100));
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    @SuppressLint("WrongConstant")
    private void showContentView() {
        int i = 4;
        this.tvLoading.setVisibility(View.INVISIBLE);
        this.tvLoadingFail.setVisibility(View.INVISIBLE);
        this.llGiftWallBg.setVisibility(this.contentType == 1 ? View.VISIBLE : View.INVISIBLE);
        this.recyclerViewRanking.setVisibility(this.contentType == 2 ? View.VISIBLE : View.INVISIBLE);
        this.webViewDesc.setVisibility(this.contentType == 3 ? View.VISIBLE : View.INVISIBLE);
        this.ivClose.setImageResource(this.contentType == 1 ? R.drawable.fq_ic_achieve_close_black : R.drawable.fq_ic_achieve_back_black);
        this.tvDialogTitle.setText(getDialogTitle(this.contentType));
        ImageView imageView = this.ivHelp;
        if (this.contentType == 1) {
            i = 0;
        }
        imageView.setVisibility(i);
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    @SuppressLint("WrongConstant")
    private void showLoading(int i) {
        this.contentType = i;
        int i2 = 0;
        this.tvLoading.setVisibility(View.VISIBLE);
        this.tvLoadingFail.setVisibility(View.INVISIBLE);
        this.llGiftWallBg.setVisibility(View.INVISIBLE);
        this.recyclerViewRanking.setVisibility(View.INVISIBLE);
        this.webViewDesc.setVisibility(View.INVISIBLE);
        this.ivClose.setImageResource(i == 1 ? R.drawable.fq_ic_achieve_close_black : R.drawable.fq_ic_achieve_back_black);
        this.tvDialogTitle.setText(getDialogTitle(i));
        ImageView imageView = this.ivHelp;
        if (i != 1) {
            i2 = 4;
        }
        imageView.setVisibility(i2);
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void showFailView() {
        this.tvLoadingFail.setVisibility(View.VISIBLE);
        this.tvLoading.setVisibility(View.INVISIBLE);
        this.llGiftWallBg.setVisibility(View.INVISIBLE);
        this.recyclerViewRanking.setVisibility(View.INVISIBLE);
        this.webViewDesc.setVisibility(View.INVISIBLE);
    }

    private void sendGiftRequest() {
        Observable observable;
        AnchorEntity anchorEntity = this.anchorEntity;
        String str = "";
        this.anchorId = anchorEntity == null ? str : anchorEntity.userId;
        AnchorEntity anchorEntity2 = this.anchorEntity;
        if (anchorEntity2 != null) {
            str = anchorEntity2.appId;
        }
        this.anchorAppId = str;
        ApiService apiService = ApiRetrofit.getInstance().getApiService();
        List<GiftWallEntity.GiftWallGiftItemEntity> list = this.giftList;
        if (list == null) {
            observable = apiService.getGiftWallListService(new RequestParams().getAppIdParams()).map(new ServerResultFunction<List<GiftWallEntity.GiftWallGiftItemEntity>>() { // from class: com.slzhibo.library.ui.view.dialog.GiftWallDialog.1
            }).onErrorResumeNext(new HttpResultFunction());
        } else {
            observable = Observable.just(list);
        }
        Observable.zip(observable, apiService.getGiftWallService(new RequestParams().getAnchorIdParams(this.anchorId)).map(new ServerResultFunction<GiftWallEntity>() { // from class: com.slzhibo.library.ui.view.dialog.GiftWallDialog.2
        }).onErrorResumeNext(new HttpResultFunction()), new BiFunction<List<GiftWallEntity.GiftWallGiftItemEntity>, GiftWallEntity, GiftWallEntity>() { // from class: com.slzhibo.library.ui.view.dialog.GiftWallDialog.4
            public GiftWallEntity apply(List<GiftWallEntity.GiftWallGiftItemEntity> list2, GiftWallEntity giftWallEntity) throws Exception {
                return GiftWallDialog.this.getGiftWallEntity(list2, giftWallEntity);
            }
        }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).compose(bindToLifecycle()).subscribe(new SimpleRxObserver<GiftWallEntity>(this.mContext) { // from class: com.slzhibo.library.ui.view.dialog.GiftWallDialog.3
            @Override // com.slzhibo.library.utils.live.SimpleRxObserver, io.reactivex.Observer
            public void onSubscribe(Disposable disposable) {
                super.onSubscribe(disposable);
                GiftWallDialog.this.showLoading(1);
            }

            public void accept(GiftWallEntity giftWallEntity) {
                if (giftWallEntity != null) {
                    GlideUtils.loadAvatar(( GiftWallDialog.this).mContext, GiftWallDialog.this.ivAvatar, giftWallEntity.avatar);
                    GiftWallDialog.this.tvAnchorNickname.setText(giftWallEntity.name);
                    GiftWallDialog.this.tvRanking.setText(GiftWallDialog.this.getString(R.string.fq_achieve_ranking_num, giftWallEntity.getRankStr()));
                    GiftWallDialog.this.tvLightCount.setText(Html.fromHtml(GiftWallDialog.this.getString(R.string.fq_achieve_gift_wall_light_color, String.valueOf(giftWallEntity.getGiftLightCount()))));
                    GiftWallDialog.this.giftWallAdapter.setNewData(giftWallEntity.giftList);
                    GiftWallDialog.this.showContentView();
                }
            }

            @Override // com.slzhibo.library.utils.live.SimpleRxObserver, io.reactivex.Observer
            public void onError(Throwable th) {
                super.onError(th);
                GiftWallDialog.this.showFailView();
            }
        });
    }

    private void sendAnchorRankingRequest() {
        ApiRetrofit.getInstance().getApiService().getGiftWallAnchorListService(new RequestParams().getAppIdParams(this.anchorAppId)).map(new ServerResultFunction<List<GiftWallEntity>>() {
            /* class com.slzhibo.library.ui.view.dialog.GiftWallDialog.AnonymousClass6 */
        }).onErrorResumeNext(new HttpResultFunction()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).compose(bindToLifecycle()).subscribe(new SimpleRxObserver<List<GiftWallEntity>>(this.mContext) {
            /* class com.slzhibo.library.ui.view.dialog.GiftWallDialog.AnonymousClass5 */

            @Override // io.reactivex.Observer, com.slzhibo.library.utils.live.SimpleRxObserver
            public void onSubscribe(Disposable disposable) {
                super.onSubscribe(disposable);
                GiftWallDialog.this.showLoading(2);
            }

            public void accept(List<GiftWallEntity> list) {
                if (list != null && !list.isEmpty()) {
                    GiftWallDialog.this.anchorRankingAdapter.setNewData(list);
                    GiftWallDialog.this.showContentView();
                }
            }

            @Override // io.reactivex.Observer, com.slzhibo.library.utils.live.SimpleRxObserver
            public void onError(Throwable th) {
                super.onError(th);
                GiftWallDialog.this.showFailView();
            }
        });
    }

    private void sendDescRequest() {
        ApiRetrofit.getInstance().getApiService().getAppParamConfigService(new RequestParams().getCodeParams(ConstantUtils.APP_PARAM_GIFT_WALL_RULE)).map(new ServerResultFunction<H5WebDataEntity>() {
            /* class com.slzhibo.library.ui.view.dialog.GiftWallDialog.AnonymousClass8 */
        }).onErrorResumeNext(new HttpResultFunction()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).compose(bindToLifecycle()).subscribe(new SimpleRxObserver<H5WebDataEntity>() {
            /* class com.slzhibo.library.ui.view.dialog.GiftWallDialog.AnonymousClass7 */

            @Override // io.reactivex.Observer, com.slzhibo.library.utils.live.SimpleRxObserver
            public void onSubscribe(Disposable disposable) {
                super.onSubscribe(disposable);
                GiftWallDialog.this.showLoading(3);
            }

            public void accept(H5WebDataEntity h5WebDataEntity) {
                if (h5WebDataEntity != null) {
                    GiftWallDialog.this.showContentView();
                    GiftWallDialog.this.webViewDesc.loadDataWithUrl(h5WebDataEntity.value);
                }
            }

            @Override // io.reactivex.Observer, com.slzhibo.library.utils.live.SimpleRxObserver
            public void onError(Throwable th) {
                super.onError(th);
                GiftWallDialog.this.showFailView();
            }
        });
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private GiftWallEntity getGiftWallEntity(List<GiftWallEntity.GiftWallGiftItemEntity> list, GiftWallEntity giftWallEntity) {
        String str;
        String str2;
        String str3;
        String str4;
        this.giftList = list;
        if (giftWallEntity == null) {
            GiftWallEntity giftWallEntity2 = new GiftWallEntity();
            AnchorEntity anchorEntity2 = this.anchorEntity;
            if (anchorEntity2 == null) {
                str3 = "";
            } else {
                str3 = anchorEntity2.avatar;
            }
            giftWallEntity2.avatar = str3;
            AnchorEntity anchorEntity3 = this.anchorEntity;
            if (anchorEntity3 == null) {
                str4 = "";
            } else {
                str4 = anchorEntity3.nickname;
            }
            giftWallEntity2.name = str4;
            giftWallEntity2.markIds = "";
            giftWallEntity2.rank = 0;
            giftWallEntity2.num = "0";
            giftWallEntity2.giftList = formatGiftWallListLight(list);
            return giftWallEntity2;
        } else if (TextUtils.isEmpty(giftWallEntity.markIds)) {
            GiftWallEntity giftWallEntity3 = new GiftWallEntity();
            AnchorEntity anchorEntity4 = this.anchorEntity;
            if (anchorEntity4 == null) {
                str = "";
            } else {
                str = anchorEntity4.avatar;
            }
            giftWallEntity3.avatar = str;
            AnchorEntity anchorEntity5 = this.anchorEntity;
            if (anchorEntity5 == null) {
                str2 = "";
            } else {
                str2 = anchorEntity5.nickname;
            }
            giftWallEntity3.name = str2;
            giftWallEntity3.markIds = "";
            giftWallEntity3.num = "0";
            giftWallEntity3.rank = giftWallEntity.rank;
            giftWallEntity3.giftList = formatGiftWallListLight(list);
            return giftWallEntity3;
        } else {
            GiftWallEntity giftWallEntity4 = new GiftWallEntity();
            AnchorEntity anchorEntity6 = this.anchorEntity;
            giftWallEntity4.avatar = anchorEntity6 == null ? giftWallEntity.avatar : anchorEntity6.avatar;
            AnchorEntity anchorEntity7 = this.anchorEntity;
            giftWallEntity4.name = anchorEntity7 == null ? giftWallEntity.name : anchorEntity7.nickname;
            giftWallEntity4.markIds = giftWallEntity.markIds;
            giftWallEntity4.rank = giftWallEntity.rank;
            giftWallEntity4.num = giftWallEntity.num;
            if (list == null || list.isEmpty()) {
                giftWallEntity4.giftList = new ArrayList();
                return giftWallEntity4;
            }
            String str5 = giftWallEntity4.markIds;
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            for (GiftWallEntity.GiftWallGiftItemEntity giftWallGiftItemEntity : list) {
                String str6 = giftWallGiftItemEntity.markId;
                boolean z = true;
                if (str5.contains(giftWallEntity4.getUnitCommaStr())) {
                    boolean z2 = false;
                    for (String str7 : TextUtils.split(str5, giftWallEntity4.getUnitCommaStr())) {
                        if (TextUtils.equals(str7, str6)) {
                            z2 = true;
                        }
                    }
                    z = z2;
                } else if (!TextUtils.equals(str5, str6)) {
                    z = false;
                }
                giftWallGiftItemEntity.isLight = z;
            }
            for (GiftWallEntity.GiftWallGiftItemEntity giftWallGiftItemEntity2 : list) {
                if (giftWallGiftItemEntity2.isLight) {
                    arrayList.add(giftWallGiftItemEntity2);
                } else {
                    arrayList2.add(giftWallGiftItemEntity2);
                }
            }
            ArrayList arrayList3 = new ArrayList();
            arrayList3.addAll(arrayList);
            arrayList3.addAll(arrayList2);
            giftWallEntity4.giftList = arrayList3;
            return giftWallEntity4;
        }
    }

    private List<GiftWallEntity.GiftWallGiftItemEntity> formatGiftWallListLight(List<GiftWallEntity.GiftWallGiftItemEntity> list) {
        if (list == null) {
            return new ArrayList();
        }
        for (GiftWallEntity.GiftWallGiftItemEntity giftWallGiftItemEntity : list) {
            giftWallGiftItemEntity.isLight = false;
        }
        return list;
    }

    private String getDialogTitle(int i) {
        if (i == 2) {
            return getString(R.string.fq_achieve_top_50);
        }
        if (i != 3) {
            return getString(R.string.fq_achieve_he_gift_wall);
        }
        return getString(R.string.fq_achieve_gift_wall_desc);
    }
}
