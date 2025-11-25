package com.slzhibo.library.ui.view.dialog;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Bundle;
//import android.support.v4.content.ContextCompat;
//import android.support.v7.widget.DefaultItemAnimator;
//import android.support.v7.widget.GridLayoutManager;
//import android.support.v7.widget.LinearLayoutManager;
//import android.support.v7.widget.RecyclerView;
import android.text.Html;
import android.text.TextUtils;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.blankj.utilcode.util.ConvertUtils;
import com.slzhibo.library.R;
import com.slzhibo.library.download.GiftDownLoadManager;
import com.slzhibo.library.http.ApiRetrofit;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.function.HttpResultFunction;
import com.slzhibo.library.http.function.ServerResultFunction;
import com.slzhibo.library.model.GiftDownloadItemEntity;
import com.slzhibo.library.model.H5WebDataEntity;
import com.slzhibo.library.model.QMInteractTaskConfigEntity;
import com.slzhibo.library.model.QMInteractTaskEntity;
import com.slzhibo.library.ui.adapter.HdGiftSelectAdapter;
import com.slzhibo.library.ui.adapter.QMInteractRecordAdapter;
import com.slzhibo.library.ui.adapter.QMTagAdapter;
import com.slzhibo.library.ui.interfaces.OnQMInteractCallback;
import com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment;
import com.slzhibo.library.ui.view.dialog.base.BaseRxDialogFragment;
import com.slzhibo.library.ui.view.divider.RVDividerGiftAdapter;
import com.slzhibo.library.ui.view.divider.RVDividerLinear;
import com.slzhibo.library.ui.view.emptyview.QMTaskListEmptyView;
import com.slzhibo.library.ui.view.headview.QMHdRecordHeadView;
import com.slzhibo.library.ui.view.widget.Html5WebView;
import com.slzhibo.library.ui.view.widget.flexbox.FlexboxItemDecoration;
import com.slzhibo.library.ui.view.widget.flexbox.FlexboxLayoutManager;
import com.slzhibo.library.ui.view.widget.rxbinding2.widget.RxTextView;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.EmojiFilter;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.NumberUtils;
import com.slzhibo.library.utils.RxViewUtils;
import com.slzhibo.library.utils.StringUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.live.SimpleRxObserver;
import com.slzhibo.library.utils.transformations.RoundedCornersTransformation;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class QMInteractUserDialog extends BaseDialogFragment {
    private String anchorId;
    private int contentType = 1;
    private EditText etGiftNum;
    private EditText etTaskName;
    private View flTaskTagEmpty;
    private String giftMarkId;
    private String giftNum;
    private String giftPrice;
    private HdGiftSelectAdapter giftSelectAdapter;
    private ImageView ivBack;
    private ImageView ivDialogBg;
    private ImageView ivGiftRight;
    private ImageView ivTaskTagEmpty;
    private View llTabRecordBg;
    private LinearLayout llTagSelectBg;
    private View llTaskSendBg;
    private long lowestGiftPrice = 600;
    private SpinnerDialog moreSpinnerDialog;
    private OnQMInteractCallback onQMInteractCallback;
    private QMInteractRecordAdapter qmInteractRecordAdapter;
    private QMTagAdapter qmRecommendTagAdapter;
    private View rlTaskTagBg;
    private RecyclerView rvGiftList;
    private RecyclerView rvRecordList;
    private RecyclerView rvTaskTagList;
    private String taskName;
    private TextView tvGiftName;
    private TextView tvGiftPriceTips;
    private TextView tvNowPractice;
    private TextView tvSendInvitation;
    private TextView tvTabTitle;
    private TextView tvTaskName;
    private Html5WebView webView;

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment
    public double getWidthScale() {
        return 0.8d;
    }

    public static QMInteractUserDialog newInstance(String str, String str2, OnQMInteractCallback onQMInteractCallback2) {
        Bundle bundle = new Bundle();
        bundle.putString(ConstantUtils.RESULT_ID, str);
        bundle.putString(ConstantUtils.RESULT_ITEM, str2);
        QMInteractUserDialog qMInteractUserDialog = new QMInteractUserDialog();
        qMInteractUserDialog.setArguments(bundle);
        qMInteractUserDialog.setOnQMInteractCallback(onQMInteractCallback2);
        return qMInteractUserDialog;
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseRxDialogFragment
    public void getBundle(Bundle bundle) {
        super.getBundle(bundle);
        bundle.getString(ConstantUtils.RESULT_ID);
        this.anchorId = bundle.getString(ConstantUtils.RESULT_ITEM);
    }

    /* access modifiers changed from: protected */
    @Override // com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment
    public int getLayoutRes() {
        return R.layout.fq_dialog_qm_interact_user;
    }

    /* access modifiers changed from: protected */
    @Override // com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment
    public void initView(View view) {
        this.ivDialogBg = (ImageView) view.findViewById(R.id.iv_dialog_bg);
        this.llTaskSendBg = view.findViewById(R.id.ll_task_send_bg);
        this.llTabRecordBg = view.findViewById(R.id.ll_tab_record_bg);
        this.etTaskName = (EditText) view.findViewById(R.id.et_task_name);
        this.llTagSelectBg = (LinearLayout) view.findViewById(R.id.ll_tag_select_bg);
        this.tvTaskName = (TextView) view.findViewById(R.id.tv_task_name);
        this.rlTaskTagBg = view.findViewById(R.id.rl_task_tag_bg);
        TextView textView = (TextView) view.findViewById(R.id.tv_task_change);
        this.rvTaskTagList = (RecyclerView) view.findViewById(R.id.rv_task_tag_list);
        this.flTaskTagEmpty = view.findViewById(R.id.fl_task_tag_empty);
        this.ivTaskTagEmpty = (ImageView) view.findViewById(R.id.iv_task_tag_empty);
        this.tvGiftName = (TextView) view.findViewById(R.id.tv_gift_name);
        this.etGiftNum = (EditText) view.findViewById(R.id.et_gift_num);
        this.ivGiftRight = (ImageView) view.findViewById(R.id.iv_gift_right);
        this.tvGiftPriceTips = (TextView) view.findViewById(R.id.tv_gift_price_tips);
        this.tvSendInvitation = (TextView) view.findViewById(R.id.tv_send_invitation);
        this.tvTabTitle = (TextView) view.findViewById(R.id.tv_tab_title);
        this.rvGiftList = (RecyclerView) view.findViewById(R.id.rv_gift_list);
        this.rvRecordList = (RecyclerView) view.findViewById(R.id.rv_record_list);
        this.tvNowPractice = (TextView) view.findViewById(R.id.tv_now_practice);
        this.webView = (Html5WebView) view.findViewById(R.id.web_view);
        this.ivBack = (ImageView) view.findViewById(R.id.iv_back);
        this.webView.getSettings().setLoadWithOverviewMode(false);
        this.webView.getSettings().setUseWideViewPort(false);
        GlideUtils.loadRoundCornersImage(this.mContext, this.ivDialogBg, R.drawable.fq_ic_qm_dialog_bg, 10, RoundedCornersTransformation.CornerType.ALL);
        GlideUtils.loadRoundCornersImage(this.mContext, this.ivTaskTagEmpty, R.drawable.fq_ic_qm_task_tag_empty, 10, RoundedCornersTransformation.CornerType.ALL);
        showContentView(1);
        initGiftSelectedAdapter();
        initRecommendTagAdapter();
        initRecordListAdapter();
        initMorePopDialog();
        sendGetTaskConfigRequest();
    }

    /* access modifiers changed from: protected */
    @Override // com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment
    public void initListener(View view) {
        super.initListener(view);
        this.ivBack.setOnClickListener(new View.OnClickListener() {
            /* class com.slzhibo.library.ui.view.dialog.QMInteractUserDialog.AnonymousClass1 */

            public void onClick(View view) {
                QMInteractUserDialog.this.showContentView(1);
            }
        });
        this.tvNowPractice.setOnClickListener(new View.OnClickListener() {
            /* class com.slzhibo.library.ui.view.dialog.QMInteractUserDialog.AnonymousClass2 */

            public void onClick(View view) {
                QMInteractUserDialog.this.showContentView(1);
            }
        });
        view.findViewById(R.id.tv_more).setOnClickListener(new View.OnClickListener() {
            /* class com.slzhibo.library.ui.view.dialog.QMInteractUserDialog.AnonymousClass3 */

            public void onClick(View view) {
                if (QMInteractUserDialog.this.moreSpinnerDialog != null) {
                    QMInteractUserDialog.this.moreSpinnerDialog.showPopupWindow(view);
                }
            }
        });
        view.findViewById(R.id.iv_dialog_close).setOnClickListener(new View.OnClickListener() {
            /* class com.slzhibo.library.ui.view.dialog.QMInteractUserDialog.AnonymousClass4 */

            public void onClick(View view) {
                QMInteractUserDialog.this.dismiss();
            }
        });
        this.tvGiftName.setOnClickListener(new View.OnClickListener() {
            /* class com.slzhibo.library.ui.view.dialog.QMInteractUserDialog.AnonymousClass5 */

            public void onClick(View view) {
                QMInteractUserDialog.this.showContentView(2);
            }
        });
        this.giftSelectAdapter.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() {
            /* class com.slzhibo.library.ui.view.dialog.QMInteractUserDialog.AnonymousClass6 */

            @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener
            public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                GiftDownloadItemEntity giftDownloadItemEntity = (GiftDownloadItemEntity) baseQuickAdapter.getItem(i);
                if (giftDownloadItemEntity != null) {
                    QMInteractUserDialog.this.giftSelectAdapter.setCheckItem(i);
                    QMInteractUserDialog.this.giftPrice = giftDownloadItemEntity.price;
                    QMInteractUserDialog.this.giftMarkId = giftDownloadItemEntity.markId;
                    QMInteractUserDialog.this.tvGiftName.setText(QMInteractUserDialog.this.giftSelectAdapter.getGiftTips(giftDownloadItemEntity));
                    QMInteractUserDialog.this.showContentView(1);
                    QMInteractUserDialog.this.ivGiftRight.setVisibility(NumberUtils.mul(NumberUtils.string2Double(QMInteractUserDialog.this.giftPrice), NumberUtils.string2Double(QMInteractUserDialog.this.etGiftNum.getText().toString().trim())) >= ((double) QMInteractUserDialog.this.lowestGiftPrice) ? View.VISIBLE : View.INVISIBLE);
                }
            }
        });
        RxTextView.textChanges(this.etGiftNum).map(new Function<CharSequence, Boolean>() {
            /* class com.slzhibo.library.ui.view.dialog.QMInteractUserDialog.AnonymousClass8 */

            public Boolean apply(CharSequence charSequence) throws Exception {
                boolean z = false;
                if (TextUtils.isEmpty(QMInteractUserDialog.this.giftMarkId) || TextUtils.isEmpty(QMInteractUserDialog.this.giftPrice)) {
                    return false;
                }
                if (NumberUtils.mul(NumberUtils.string2Double(QMInteractUserDialog.this.giftPrice), NumberUtils.string2Double(charSequence.toString())) >= ((double) QMInteractUserDialog.this.lowestGiftPrice)) {
                    z = true;
                }
                return Boolean.valueOf(z);
            }
        }).subscribeOn(AndroidSchedulers.mainThread()).observeOn(AndroidSchedulers.mainThread()).compose(bindToLifecycle()).subscribe(new Consumer<Boolean>() {
            /* class com.slzhibo.library.ui.view.dialog.QMInteractUserDialog.AnonymousClass7 */

            public void accept(Boolean bool) throws Exception {
                QMInteractUserDialog.this.ivGiftRight.setVisibility(bool.booleanValue() ? View.VISIBLE : View.INVISIBLE);
            }
        });
        RxViewUtils.getInstance().throttleFirst(this.tvSendInvitation, 500, new RxViewUtils.RxViewAction() {
            /* class com.slzhibo.library.ui.view.dialog.$$Lambda$QMInteractUserDialog$0xRmK25wOJJ6SVoRDfIskIRfi8 */

            @Override // com.slzhibo.library.utils.RxViewUtils.RxViewAction
            public final void action(Object obj) {
                QMInteractUserDialog.this.lambda$initListener$0$QMInteractUserDialog(obj);
            }
        });
        this.qmRecommendTagAdapter.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() {
            /* class com.slzhibo.library.ui.view.dialog.QMInteractUserDialog.AnonymousClass9 */

            @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener
            public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                QMInteractTaskEntity qMInteractTaskEntity = (QMInteractTaskEntity) baseQuickAdapter.getItem(i);
                if (qMInteractTaskEntity != null) {
                    QMInteractUserDialog.this.qmRecommendTagAdapter.setCheckItem(i);
                    QMInteractUserDialog.this.changeSelectTaskTag(qMInteractTaskEntity.taskName);
                }
            }
        });
        view.findViewById(R.id.iv_tag_close).setOnClickListener(new View.OnClickListener() {
            /* class com.slzhibo.library.ui.view.dialog.QMInteractUserDialog.AnonymousClass10 */

            public void onClick(View view) {
                QMInteractUserDialog.this.changeSelectTaskTag(null);
            }
        });
    }

    public /* synthetic */ void lambda$initListener$0$QMInteractUserDialog(Object obj) {
        this.taskName = this.etTaskName.getText().toString().trim();
        this.giftNum = this.etGiftNum.getText().toString().trim();
        if (TextUtils.isEmpty(this.taskName) || this.taskName.length() < 2 || this.taskName.length() > 15) {
            showToast(R.string.fq_qm_task_empty_tips_2_hint);
        } else if (EmojiFilter.containsEmoji(this.taskName)) {
            showToast(R.string.fq_qm_input_emoji_tips);
        } else if (TextUtils.isEmpty(this.giftMarkId)) {
            showToast(R.string.fq_qm_select_gift_tips);
        } else if (TextUtils.isEmpty(this.giftNum)) {
            showToast(R.string.fq_qm_input_gift_num_tips);
        } else if (NumberUtils.string2long(this.giftNum) > 9999) {
            showToast(R.string.fq_qm_count_empty_tips);
        } else if (NumberUtils.mul(NumberUtils.string2Double(this.giftPrice), NumberUtils.string2Double(this.etGiftNum.getText().toString().trim())) < ((double) this.lowestGiftPrice)) {
            showToast(R.string.fq_qm_conform_lowest_gift_price_tips);
        } else {
            OnQMInteractCallback onQMInteractCallback2 = this.onQMInteractCallback;
            if (onQMInteractCallback2 != null) {
                onQMInteractCallback2.onSendInvitationListener(this.taskName, this.giftMarkId, this.giftPrice, this.giftNum);
            }
        }
    }

    public void setOnQMInteractCallback(OnQMInteractCallback onQMInteractCallback2) {
        this.onQMInteractCallback = onQMInteractCallback2;
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    @SuppressLint("WrongConstant")
    private void showContentView(int i) {
        SpinnerDialog spinnerDialog;
        this.contentType = i;
        int i2 = 0;
        this.llTaskSendBg.setVisibility(i == 1 ? View.VISIBLE : View.INVISIBLE);
        this.llTabRecordBg.setVisibility((i == 2 || i == 3 || i == 4) ? View.VISIBLE : View.INVISIBLE);
        this.rvGiftList.setVisibility(i == 2 ? View.VISIBLE : View.INVISIBLE);
        this.rvRecordList.setVisibility(i == 3 ? View.VISIBLE : View.INVISIBLE);
        this.webView.setVisibility(i == 4 ? View.VISIBLE : View.INVISIBLE);
        TextView textView = this.tvNowPractice;
        if (!(i == 4 || i == 3)) {
            i2 = 4;
        }
        textView.setVisibility(i2);
        if (this.llTabRecordBg.getVisibility() == View.VISIBLE) {
            this.tvTabTitle.setText(getTabTitle());
        }
        if (i == 1 && (spinnerDialog = this.moreSpinnerDialog) != null) {
            spinnerDialog.setSpinnerItemSelected(-1);
        }
    }

    private String getTabTitle() {
        int i = this.contentType;
        if (i == 2) {
            this.ivBack.setImageResource(R.drawable.fq_ic_qm_back_red);
            this.tvTabTitle.setTextColor(ContextCompat.getColor(this.mContext, R.color.fq_qm_primary));
            return this.mContext.getString(R.string.fq_qm_add_gift_title);
        } else if (i == 3) {
            this.ivBack.setImageResource(R.drawable.fq_ic_achieve_back_black);
            this.tvTabTitle.setTextColor(ContextCompat.getColor(this.mContext, R.color.fq_text_black));
            return this.mContext.getString(R.string.fq_qm_hd_record_title);
        } else if (i != 4) {
            this.ivBack.setImageResource(R.drawable.fq_ic_achieve_back_black);
            this.tvTabTitle.setTextColor(ContextCompat.getColor(this.mContext, R.color.fq_text_black));
            return "";
        } else {
            this.ivBack.setImageResource(R.drawable.fq_ic_achieve_back_black);
            this.tvTabTitle.setTextColor(ContextCompat.getColor(this.mContext, R.color.fq_text_black));
            return this.mContext.getString(R.string.fq_qm_play_desc_title);
        }
    }

    private void initMorePopDialog() {
        this.moreSpinnerDialog = new SpinnerDialog(this, Arrays.asList(this.mContext.getResources().getStringArray(R.array.fq_qm_more_menu)));
        this.moreSpinnerDialog.setBackground(0);
        this.moreSpinnerDialog.setWidth(ConvertUtils.dp2px(86.0f));
        this.moreSpinnerDialog.setOnSpinnerItemClickListener(new SpinnerDialog.OnSpinnerItemClickListener() {
            /* class com.slzhibo.library.ui.view.dialog.QMInteractUserDialog.AnonymousClass11 */

            @Override // com.slzhibo.library.ui.view.dialog.SpinnerDialog.OnSpinnerItemClickListener
            public void onItemClick(String str, int i) {
                if (i == 0) {
                    QMInteractUserDialog.this.showContentView(4);
                    QMInteractUserDialog.this.sendDescRequest();
                } else if (i == 1) {
                    QMInteractUserDialog.this.showContentView(3);
                    QMInteractUserDialog.this.sendHDRecordRequest();
                }
            }
        });
    }

    private void initGiftSelectedAdapter() {
        this.giftSelectAdapter = new HdGiftSelectAdapter(R.layout.fq_item_grid_hd_gift_select, true);
        GridLayoutManager gridLayoutManager = new GridLayoutManager(this.mContext, 4);
        RVDividerGiftAdapter rVDividerGiftAdapter = new RVDividerGiftAdapter(this.mContext, R.color.fq_qm_primary_light);
        this.rvGiftList.setAdapter(this.giftSelectAdapter);
        this.rvGiftList.setLayoutManager(gridLayoutManager);
        this.rvGiftList.addItemDecoration(rVDividerGiftAdapter);
        this.giftSelectAdapter.bindToRecyclerView(this.rvGiftList);
        sendGiftRequest(false);
    }

    private void initRecordListAdapter() {
        ((DefaultItemAnimator) this.rvRecordList.getItemAnimator()).setSupportsChangeAnimations(false);
        this.rvRecordList.setLayoutManager(new LinearLayoutManager(this.mContext));
        this.rvRecordList.addItemDecoration(new RVDividerLinear(this.mContext, R.color.fq_colorWhite, 15.0f));
        this.qmInteractRecordAdapter = new QMInteractRecordAdapter(R.layout.fq_item_list_qm_hd_record);
        this.rvRecordList.setAdapter(this.qmInteractRecordAdapter);
        this.qmInteractRecordAdapter.bindToRecyclerView(this.rvRecordList);
        this.qmInteractRecordAdapter.addHeaderView(new QMHdRecordHeadView(this.mContext));
        this.qmInteractRecordAdapter.setEmptyView(new QMTaskListEmptyView(this.mContext, 58));
    }

    private void initRecommendTagAdapter() {
        ((DefaultItemAnimator) this.rvTaskTagList.getItemAnimator()).setSupportsChangeAnimations(false);
        FlexboxLayoutManager flexboxLayoutManager = new FlexboxLayoutManager(this.mContext);
        flexboxLayoutManager.setFlexDirection(0);
        flexboxLayoutManager.setFlexWrap(1);
        flexboxLayoutManager.setJustifyContent(0);
        flexboxLayoutManager.setAlignItems(4);
        new FlexboxItemDecoration(this.mContext).setDrawable(ContextCompat.getDrawable(this.mContext, R.drawable.fq_qm_list_item_divider));
        this.rvTaskTagList.setLayoutManager(flexboxLayoutManager);
        this.qmRecommendTagAdapter = new QMTagAdapter(R.layout.fq_item_list_qm_recommend_tag);
        this.rvTaskTagList.setAdapter(this.qmRecommendTagAdapter);
        this.qmRecommendTagAdapter.bindToRecyclerView(this.rvTaskTagList);
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void changeSelectTaskTag(String str) {
        this.taskName = str;
        if (TextUtils.isEmpty(str)) {
            this.llTagSelectBg.setVisibility(View.GONE);
            this.etTaskName.setVisibility(View.VISIBLE);
            this.etTaskName.setText("");
            this.etTaskName.setEnabled(true);
            this.tvTaskName.setText("");
            this.qmRecommendTagAdapter.setCheckItem(-1);
            return;
        }
        this.llTagSelectBg.setVisibility(View.VISIBLE);
        this.etTaskName.setVisibility(View.GONE);
        this.etTaskName.setEnabled(false);
        this.etTaskName.setText(str);
        this.tvTaskName.setText(str);
    }

    public void resetTask() {
        this.taskName = "";
        this.giftNum = "";
        this.etTaskName.setText("");
        this.etGiftNum.setText("");
        this.qmRecommendTagAdapter.setCheckItem(-1);
        this.ivGiftRight.setVisibility(View.INVISIBLE);
        this.llTagSelectBg.setVisibility(View.GONE);
        this.etTaskName.setVisibility(View.VISIBLE);
        setDefGiftInfo();
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void setDefGiftInfo() {
        List data = this.giftSelectAdapter.getData();
        if (data == null || data.isEmpty()) {
            this.giftSelectAdapter.setCheckItem(-1);
            this.giftMarkId = "";
            this.giftPrice = "";
            this.tvGiftName.setText("");
            return;
        }
        GiftDownloadItemEntity giftDownloadItemEntity = (GiftDownloadItemEntity) data.get(0);
        this.giftSelectAdapter.setCheckItem(0);
        this.giftPrice = giftDownloadItemEntity.price;
        this.giftMarkId = giftDownloadItemEntity.markId;
        TextView textView = this.tvGiftName;
        textView.setText(StringUtils.formatStrLen(giftDownloadItemEntity.name, 5) + "   " + AppUtils.getLiveMoneyUnitStr(this.mContext, AppUtils.formatDisplayPrice(giftDownloadItemEntity.price, false)));
    }

    private void sendGetTaskConfigRequest() {
        ApiRetrofit.getInstance().getApiService().getTaskConfigService(new RequestParams().getAnchorIdParams(this.anchorId)).map(new ServerResultFunction<QMInteractTaskConfigEntity>() {
            /* class com.slzhibo.library.ui.view.dialog.QMInteractUserDialog.AnonymousClass13 */
        }).onErrorResumeNext(new HttpResultFunction()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).compose(bindToLifecycle()).subscribe(new SimpleRxObserver<QMInteractTaskConfigEntity>(this.mContext) {
            /* class com.slzhibo.library.ui.view.dialog.QMInteractUserDialog.AnonymousClass12 */

            @Override // io.reactivex.Observer, com.slzhibo.library.utils.live.SimpleRxObserver
            public void onSubscribe(Disposable disposable) {
                super.onSubscribe(disposable);
            }

            public void accept(QMInteractTaskConfigEntity qMInteractTaskConfigEntity) {
                List<QMInteractTaskEntity> list;
                if (qMInteractTaskConfigEntity != null && (list = qMInteractTaskConfigEntity.intimateTaskAnchorList) != null) {
                    QMInteractUserDialog.this.lowestGiftPrice = NumberUtils.string2long(qMInteractTaskConfigEntity.threshold) * 100;
                    TextView textView = QMInteractUserDialog.this.tvGiftPriceTips;
                    Context context = ( QMInteractUserDialog.this).mContext;
                    int i = R.string.fq_qm_target_gift_price_tips;
                    textView.setText(Html.fromHtml(context.getString(i, AppUtils.formatDisplayPrice(String.valueOf(QMInteractUserDialog.this.lowestGiftPrice), false) + ( QMInteractUserDialog.this).mContext.getString(R.string.fq_qm_gift_price_unit))));
                    QMInteractUserDialog.this.qmRecommendTagAdapter.setNewData(list);
                    QMInteractUserDialog.this.setTaskTagEmptyView();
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
    private void sendHDRecordRequest() {
        ApiRetrofit.getInstance().getApiService().userRecordListService(new RequestParams().getDefaultParams()).map(new ServerResultFunction<List<QMInteractTaskEntity>>() {
            /* class com.slzhibo.library.ui.view.dialog.QMInteractUserDialog.AnonymousClass15 */
        }).onErrorResumeNext(new HttpResultFunction()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).compose(bindToLifecycle()).subscribe(new SimpleRxObserver<List<QMInteractTaskEntity>>(this.mContext) {
            /* class com.slzhibo.library.ui.view.dialog.QMInteractUserDialog.AnonymousClass14 */

            @Override // io.reactivex.Observer, com.slzhibo.library.utils.live.SimpleRxObserver
            public void onSubscribe(Disposable disposable) {
                super.onSubscribe(disposable);
            }

            public void accept(List<QMInteractTaskEntity> list) {
                if (list != null) {
                    QMInteractUserDialog.this.qmInteractRecordAdapter.setNewData(list);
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
    private void sendDescRequest() {
        ApiRetrofit.getInstance().getApiService().getAppParamConfigService(new RequestParams().getCodeParams(ConstantUtils.APP_PARAM_QM_RULE)).map(new ServerResultFunction<H5WebDataEntity>() {
            /* class com.slzhibo.library.ui.view.dialog.QMInteractUserDialog.AnonymousClass17 */
        }).onErrorResumeNext(new HttpResultFunction()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).compose(bindToLifecycle()).subscribe(new SimpleRxObserver<H5WebDataEntity>(this.mContext) {
            /* class com.slzhibo.library.ui.view.dialog.QMInteractUserDialog.AnonymousClass16 */

            @Override // io.reactivex.Observer, com.slzhibo.library.utils.live.SimpleRxObserver
            public void onSubscribe(Disposable disposable) {
                super.onSubscribe(disposable);
            }

            public void accept(H5WebDataEntity h5WebDataEntity) {
                if (h5WebDataEntity != null) {
                    QMInteractUserDialog.this.webView.loadDataWithUrl(h5WebDataEntity.value);
                }
            }

            @Override // io.reactivex.Observer, com.slzhibo.library.utils.live.SimpleRxObserver
            public void onError(Throwable th) {
                super.onError(th);
            }
        });
    }

    public void sendGiftRequest(boolean z) {
        List<GiftDownloadItemEntity> localDownloadListFilterLuckyScoreGift = GiftDownLoadManager.getInstance().getLocalDownloadListFilterLuckyScoreGift();
        if (z || localDownloadListFilterLuckyScoreGift == null || localDownloadListFilterLuckyScoreGift.isEmpty()) {
            ApiRetrofit.getInstance().getApiService().giftListV2(new RequestParams().getDefaultParams()).map(new ServerResultFunction<List<GiftDownloadItemEntity>>() {
                /* class com.slzhibo.library.ui.view.dialog.QMInteractUserDialog.AnonymousClass21 */
            }).flatMap(new Function<List<GiftDownloadItemEntity>, ObservableSource<List<GiftDownloadItemEntity>>>() {
                /* class com.slzhibo.library.ui.view.dialog.QMInteractUserDialog.AnonymousClass20 */

                public ObservableSource<List<GiftDownloadItemEntity>> apply(List<GiftDownloadItemEntity> list) throws Exception {
                    GiftDownLoadManager.getInstance().setLocalDownloadList(list);
                    return Observable.just(QMInteractUserDialog.this.formatListFilterLuckyScoreGift(list));
                }
            }).onErrorResumeNext(new HttpResultFunction<List<GiftDownloadItemEntity>>() {
                /* class com.slzhibo.library.ui.view.dialog.QMInteractUserDialog.AnonymousClass19 */
            }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SimpleRxObserver<List<GiftDownloadItemEntity>>(this.mContext) {
                /* class com.slzhibo.library.ui.view.dialog.QMInteractUserDialog.AnonymousClass18 */

                public void accept(List<GiftDownloadItemEntity> list) {
                    if (list != null) {
                        QMInteractUserDialog.this.giftSelectAdapter.setNewData(list);
                        QMInteractUserDialog.this.setDefGiftInfo();
                    }
                }
            });
        } else {
            Observable.just(GiftDownLoadManager.getInstance().getLocalDownloadListFilterLuckyScoreGift()).flatMap(new Function<List<GiftDownloadItemEntity>, ObservableSource<List<GiftDownloadItemEntity>>>() {
                /* class com.slzhibo.library.ui.view.dialog.QMInteractUserDialog.AnonymousClass23 */

                public ObservableSource<List<GiftDownloadItemEntity>> apply(List<GiftDownloadItemEntity> list) throws Exception {
                    return Observable.just(QMInteractUserDialog.this.formatGiftList(list));
                }
            }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer<List<GiftDownloadItemEntity>>() {
                /* class com.slzhibo.library.ui.view.dialog.QMInteractUserDialog.AnonymousClass22 */

                public void accept(List<GiftDownloadItemEntity> list) throws Exception {
                    if (list != null) {
                        QMInteractUserDialog.this.giftSelectAdapter.setNewData(list);
                        QMInteractUserDialog.this.setDefGiftInfo();
                    }
                }
            });
        }
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private List<GiftDownloadItemEntity> formatListFilterLuckyScoreGift(List<GiftDownloadItemEntity> list) {
        try {
            ArrayList arrayList = new ArrayList();
            for (GiftDownloadItemEntity giftDownloadItemEntity : list) {
                if (!giftDownloadItemEntity.isLuckyGift()) {
                    if (!giftDownloadItemEntity.isScoreGift()) {
                        arrayList.add(giftDownloadItemEntity);
                    }
                }
            }
            return formatGiftList(arrayList);
        } catch (Exception unused) {
            return null;
        }
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private List<GiftDownloadItemEntity> formatGiftList(List<GiftDownloadItemEntity> list) {
        int size;
        ArrayList arrayList = new ArrayList(list);
        if (arrayList.isEmpty() || (size = arrayList.size() % 4) <= 0) {
            return arrayList;
        }
        int i = 4 - size;
        for (int i2 = 0; i2 < i; i2++) {
            arrayList.add(null);
        }
        return arrayList;
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    @SuppressLint("WrongConstant")
    private void setTaskTagEmptyView() {
        int i = 4;
        this.rlTaskTagBg.setVisibility(this.qmRecommendTagAdapter.getData().isEmpty() ? View.INVISIBLE : View.VISIBLE);
        View view = this.flTaskTagEmpty;
        if (this.qmRecommendTagAdapter.getData().isEmpty()) {
            i = 0;
        }
        view.setVisibility(i);
    }
}
