package com.slzhibo.library.ui.view.dialog;

import android.annotation.SuppressLint;
import android.content.Context;
//import android.support.v4.content.ContextCompat;
//import android.support.v7.widget.DefaultItemAnimator;
//import android.support.v7.widget.GridLayoutManager;
//import android.support.v7.widget.LinearLayoutManager;
//import android.support.v7.widget.RecyclerView;
import android.text.Html;
import android.text.TextUtils;
import android.view.View;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.slzhibo.library.R;
import com.slzhibo.library.download.GiftDownLoadManager;
import com.slzhibo.library.http.ApiRetrofit;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.function.HttpResultFunction;
import com.slzhibo.library.http.function.ServerResultFunction;
import com.slzhibo.library.model.GiftDownloadItemEntity;
import com.slzhibo.library.model.QMInteractTaskConfigEntity;
import com.slzhibo.library.model.QMInteractTaskEntity;
import com.slzhibo.library.ui.adapter.HdGiftSelectAdapter;
import com.slzhibo.library.ui.adapter.QMInteractTaskAdapter;
import com.slzhibo.library.ui.adapter.QMTagAdapter;
import com.slzhibo.library.ui.adapter.QMTaskTagAdapter;
import com.slzhibo.library.ui.view.dialog.base.BaseBottomDialogFragment;
import com.slzhibo.library.ui.view.divider.RVDividerGiftAdapter;
import com.slzhibo.library.ui.view.emptyview.QMTaskListEmptyView;
import com.slzhibo.library.ui.view.widget.flexbox.FlexboxItemDecoration;
import com.slzhibo.library.ui.view.widget.flexbox.FlexboxLayoutManager;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.EmojiFilter;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.NumberUtils;
import com.slzhibo.library.utils.SoftKeyboardUtils;
import com.slzhibo.library.utils.StringUtils;
import com.slzhibo.library.utils.UserInfoManager;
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
import java.util.List;

public class QMInteractDialog extends BaseBottomDialogFragment {
    private int contentType = 1;
    private EditText etCountName;
    private EditText etCustomTaskName;
    private EditText etLowestGiftPrice;
    private EditText etTaskName;
    private FrameLayout flHdTaskContentBg;
    private View flTaskTagEmpty;
    private String giftMarkId;
    private String giftNum = "";
    private HdGiftSelectAdapter giftSelectAdapter;
    private String giftUrl;
    private QMInteractTaskEntity interactTaskEditEntity;
    private int interactTaskEditPosition = -1;
    private ImageView ivCustomTaskAdd;
    private ImageView ivDialogBg;
    private ImageView ivTaskTagEmpty;
    private LinearLayout llAddEditTaskBg;
    private LinearLayout llPublishBg;
    private LinearLayout llQmTaskContentBg;
    private LinearLayout llTagSelectBg;
    private LinearLayout llTaskEditBg;
    private QMInteractTaskAdapter qmHDTaskListAdapter;
    private QMTagAdapter qmRecommendTagAdapter;
    private QMTaskListEmptyView qmTaskEmptyView;
    private QMTaskTagAdapter qmTaskTagAdapter;
    private RelativeLayout rlTaskListBg;
    private RecyclerView rvGift;
    private RecyclerView rvRecommendTag;
    private RecyclerView rvTaskList;
    private RecyclerView rvTaskTagList;
    private final List<String> taskDeleteIds = new ArrayList();
    private String taskId;
    private String taskName;
    private String thresholdGiftPrice = "6";
    private TextView tvAddTask;
    private TextView tvGiftName;
    private TextView tvHdTask;
    private TextView tvLowestGiftPrice;
    private TextView tvLowestGiftPriceTips;
    private TextView tvQmTask;
    private TextView tvSubmit;
    private TextView tvTagEdit;
    private TextView tvTaskName;

    /* access modifiers changed from: protected */
    @Override // com.slzhibo.library.ui.view.dialog.base.BaseBottomDialogFragment
    public int getLayoutRes() {
        return R.layout.fq_dialog_qm_interact;
    }

    /* access modifiers changed from: protected */
    @Override // com.slzhibo.library.ui.view.dialog.base.BaseBottomDialogFragment
    public void initView(View view) {
        this.ivDialogBg = (ImageView) view.findViewById(R.id.iv_dialog_bg);
        this.flHdTaskContentBg = (FrameLayout) view.findViewById(R.id.fl_hd_task_content_bg);
        this.llQmTaskContentBg = (LinearLayout) view.findViewById(R.id.ll_qm_task_content_bg);
        this.rlTaskListBg = (RelativeLayout) view.findViewById(R.id.rl_task_list_bg);
        this.rvTaskList = (RecyclerView) view.findViewById(R.id.rv_task_list);
        this.llPublishBg = (LinearLayout) view.findViewById(R.id.ll_publish_bg);
        this.llAddEditTaskBg = (LinearLayout) view.findViewById(R.id.ll_add_edit_task_bg);
        this.tvAddTask = (TextView) view.findViewById(R.id.tv_add_task);
        this.llTaskEditBg = (LinearLayout) view.findViewById(R.id.ll_task_edit_bg);
        this.etTaskName = (EditText) view.findViewById(R.id.et_task_name);
        this.rvRecommendTag = (RecyclerView) view.findViewById(R.id.rv_recommend_tag);
        this.tvGiftName = (TextView) view.findViewById(R.id.tv_gift_name);
        this.etCountName = (EditText) view.findViewById(R.id.et_count_name);
        this.tvSubmit = (TextView) view.findViewById(R.id.tv_submit);
        this.rvGift = (RecyclerView) view.findViewById(R.id.rv_gift);
        this.tvHdTask = (TextView) view.findViewById(R.id.tv_hd_task);
        this.tvQmTask = (TextView) view.findViewById(R.id.tv_qm_task);
        this.llTagSelectBg = (LinearLayout) view.findViewById(R.id.ll_tag_select_bg);
        this.tvTaskName = (TextView) view.findViewById(R.id.tv_task_name);
        this.tvTagEdit = (TextView) view.findViewById(R.id.tv_tag_edit);
        this.rvTaskTagList = (RecyclerView) view.findViewById(R.id.rv_task_tag_list);
        this.etCustomTaskName = (EditText) view.findViewById(R.id.et_custom_task_name);
        this.ivCustomTaskAdd = (ImageView) view.findViewById(R.id.iv_custom_task_add);
        this.tvLowestGiftPrice = (TextView) view.findViewById(R.id.tv_lowest_gift_price);
        this.etLowestGiftPrice = (EditText) view.findViewById(R.id.et_lowest_gift_price);
        this.tvLowestGiftPriceTips = (TextView) view.findViewById(R.id.tv_lowest_gift_price_tips);
        this.flTaskTagEmpty = view.findViewById(R.id.fl_task_tag_empty);
        this.ivTaskTagEmpty = (ImageView) view.findViewById(R.id.iv_task_tag_empty);
        this.tvLowestGiftPrice.setText(this.mContext.getString(R.string.fq_qm_lowest_gift_price));
        TextView textView = this.tvLowestGiftPriceTips;
        Context context = this.mContext;
        int i = R.string.fq_qm_lowest_gift_price_tips;
        textView.setText(Html.fromHtml(context.getString(i, 1 + " - " + 3000)));
        GlideUtils.loadRoundCornersImage(this.mContext, this.ivDialogBg, R.drawable.fq_ic_qm_dialog_bg, 10, RoundedCornersTransformation.CornerType.TOP);
        GlideUtils.loadRoundCornersImage(this.mContext, this.ivTaskTagEmpty, R.drawable.fq_ic_qm_task_tag_empty, 10, RoundedCornersTransformation.CornerType.ALL);
        showContentVie(1);
        initHDTaskListAdapter();
        initGiftSelectedAdapter();
        initRecommendTagAdapter();
        initTaskTagAdapter();
        changeTaskTabView(7);
        sendChargeTaskListRequest();
        sendGetTaskConfigRequest();
    }

    /* access modifiers changed from: protected */
    @Override // com.slzhibo.library.ui.view.dialog.base.BaseBottomDialogFragment
    public void initListener(View view) {
        super.initListener(view);
        this.qmTaskEmptyView.setTaskAddListener(new View.OnClickListener() {
            /* class com.slzhibo.library.ui.view.dialog.QMInteractDialog.AnonymousClass1 */

            public void onClick(View view) {
                QMInteractDialog.this.showContentVie(3);
            }
        });
        view.findViewById(R.id.tv_add_new_task).setOnClickListener(new View.OnClickListener() {
            /* class com.slzhibo.library.ui.view.dialog.QMInteractDialog.AnonymousClass2 */

            public void onClick(View view) {
                QMInteractDialog.this.showContentVie(3);
            }
        });
        this.tvHdTask.setOnClickListener(new View.OnClickListener() {
            /* class com.slzhibo.library.ui.view.dialog.QMInteractDialog.AnonymousClass3 */

            public void onClick(View view) {
                QMInteractDialog.this.changeTaskTabView(7);
            }
        });
        this.tvQmTask.setOnClickListener(new View.OnClickListener() {
            /* class com.slzhibo.library.ui.view.dialog.QMInteractDialog.AnonymousClass4 */

            public void onClick(View view) {
                QMInteractDialog.this.changeTaskTabView(8);
            }
        });
        view.findViewById(R.id.tv_publish).setOnClickListener(new View.OnClickListener() {
            /* class com.slzhibo.library.ui.view.dialog.QMInteractDialog.AnonymousClass5 */

            public void onClick(View view) {
                List publishTaskId = QMInteractDialog.this.getPublishTaskId();
                if (publishTaskId.isEmpty()) {
                    QMInteractDialog.this.showToast(R.string.fq_qm_interact_task_empty_tips);
                } else if (publishTaskId.size() > 3) {
                    QMInteractDialog.this.showToast(R.string.fq_qm_interact_task_max_tips);
                } else {
                    QMInteractDialog.this.sendChargeTaskPublishRequest();
                }
            }
        });
        view.findViewById(R.id.iv_back).setOnClickListener(new View.OnClickListener() {
            /* class com.slzhibo.library.ui.view.dialog.QMInteractDialog.AnonymousClass6 */

            public void onClick(View view) {
                SoftKeyboardUtils.hideDialogSoftKeyboard(QMInteractDialog.this.getDialog());
                if (QMInteractDialog.this.rvGift.getVisibility() == View.VISIBLE) {
                    QMInteractDialog.this.tvAddTask.setText(QMInteractDialog.this.contentType == 4 ? R.string.fq_qm_edit_interact_task : R.string.fq_qm_add_interact_task);
                    QMInteractDialog.this.llTaskEditBg.setVisibility(View.VISIBLE);
                    QMInteractDialog.this.rvGift.setVisibility(View.INVISIBLE);
                    return;
                }
                QMInteractDialog.this.showContentVie(1);
            }
        });
        this.tvGiftName.setOnClickListener(new View.OnClickListener() {
            /* class com.slzhibo.library.ui.view.dialog.QMInteractDialog.AnonymousClass7 */

            public void onClick(View view) {
                QMInteractDialog.this.tvAddTask.setText(R.string.fq_qm_add_gift_title);
                QMInteractDialog.this.llTaskEditBg.setVisibility(View.INVISIBLE);
                QMInteractDialog.this.rvGift.setVisibility(View.VISIBLE);
            }
        });
        this.giftSelectAdapter.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() {
            /* class com.slzhibo.library.ui.view.dialog.QMInteractDialog.AnonymousClass8 */

            @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener
            public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                GiftDownloadItemEntity giftDownloadItemEntity = (GiftDownloadItemEntity) baseQuickAdapter.getItem(i);
                if (giftDownloadItemEntity != null) {
                    QMInteractDialog.this.giftSelectAdapter.setCheckItem(i);
                    QMInteractDialog.this.giftUrl = giftDownloadItemEntity.imgurl;
                    QMInteractDialog.this.giftMarkId = giftDownloadItemEntity.markId;
                    QMInteractDialog.this.tvGiftName.setText(QMInteractDialog.this.giftSelectAdapter.getGiftTips(giftDownloadItemEntity));
                    QMInteractDialog.this.tvAddTask.setText(QMInteractDialog.this.contentType == 4 ? R.string.fq_qm_edit_interact_task : R.string.fq_qm_add_interact_task);
                    QMInteractDialog.this.llTaskEditBg.setVisibility(View.VISIBLE);
                    QMInteractDialog.this.rvGift.setVisibility(View.INVISIBLE);
                }
            }
        });
        this.tvSubmit.setOnClickListener(new View.OnClickListener() {
            /* class com.slzhibo.library.ui.view.dialog.QMInteractDialog.AnonymousClass9 */

            public void onClick(View view) {
                QMInteractDialog qMInteractDialog = QMInteractDialog.this;
                qMInteractDialog.taskName = qMInteractDialog.etTaskName.getText().toString().trim();
                QMInteractDialog qMInteractDialog2 = QMInteractDialog.this;
                qMInteractDialog2.giftNum = qMInteractDialog2.etCountName.getText().toString().trim();
                if (TextUtils.isEmpty(QMInteractDialog.this.taskName) || QMInteractDialog.this.taskName.length() < 2 || QMInteractDialog.this.taskName.length() > 10) {
                    QMInteractDialog.this.showToast(R.string.fq_qm_task_input_tips);
                } else if (EmojiFilter.containsEmoji(QMInteractDialog.this.taskName)) {
                    QMInteractDialog.this.showToast(R.string.fq_qm_input_emoji_tips);
                } else if (TextUtils.isEmpty(QMInteractDialog.this.giftMarkId)) {
                    QMInteractDialog.this.showToast(R.string.fq_qm_select_gift_tips);
                } else if (TextUtils.isEmpty(QMInteractDialog.this.giftNum)) {
                    QMInteractDialog.this.showToast(R.string.fq_qm_input_gift_num_tips);
                } else if (NumberUtils.string2long(QMInteractDialog.this.giftNum) > 9999) {
                    QMInteractDialog.this.showToast(R.string.fq_qm_count_empty_tips);
                } else {
                    QMInteractDialog qMInteractDialog3 = QMInteractDialog.this;
                    qMInteractDialog3.sendChargeTaskUpdateRequest(qMInteractDialog3.taskId);
                }
            }
        });
        this.qmHDTaskListAdapter.setOnItemChildClickListener(new BaseQuickAdapter.OnItemChildClickListener() {
            /* class com.slzhibo.library.ui.view.dialog.QMInteractDialog.AnonymousClass10 */

            @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemChildClickListener
            public void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                QMInteractTaskEntity qMInteractTaskEntity = (QMInteractTaskEntity) baseQuickAdapter.getItem(i);
                if (qMInteractTaskEntity != null) {
                    int id = view.getId();
                    if (id == R.id.iv_more) {
                        qMInteractTaskEntity.isEdit = true;
                        baseQuickAdapter.setData(i, qMInteractTaskEntity);
                    } else if (id == R.id.iv_edit) {
                        qMInteractTaskEntity.isEdit = false;
                        baseQuickAdapter.setData(i, qMInteractTaskEntity);
                        QMInteractDialog.this.interactTaskEditPosition = i;
                        QMInteractDialog.this.showContentVie(4);
                        QMInteractDialog.this.editHdTaskDetail(qMInteractTaskEntity);
                    } else if (id == R.id.iv_check) {
                        qMInteractTaskEntity.isSelected = !qMInteractTaskEntity.isSelected;
                        baseQuickAdapter.setData(i, qMInteractTaskEntity);
                    } else if (id == R.id.iv_delete) {
                        qMInteractTaskEntity.isEdit = false;
                        baseQuickAdapter.setData(i, qMInteractTaskEntity);
                        QMInteractDialog.this.sendChargeTaskDelRequest(qMInteractTaskEntity.taskId, i);
                    }
                }
            }
        });
        this.qmHDTaskListAdapter.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() {
            /* class com.slzhibo.library.ui.view.dialog.QMInteractDialog.AnonymousClass11 */

            @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener
            public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                QMInteractTaskEntity qMInteractTaskEntity = (QMInteractTaskEntity) baseQuickAdapter.getItem(i);
                if (qMInteractTaskEntity != null) {
                    qMInteractTaskEntity.isSelected = !qMInteractTaskEntity.isSelected;
                    baseQuickAdapter.setData(i, qMInteractTaskEntity);
                }
            }
        });
        this.qmRecommendTagAdapter.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() {
            /* class com.slzhibo.library.ui.view.dialog.QMInteractDialog.AnonymousClass12 */

            @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener
            public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                QMInteractTaskEntity qMInteractTaskEntity = (QMInteractTaskEntity) baseQuickAdapter.getItem(i);
                if (qMInteractTaskEntity != null) {
                    QMInteractDialog.this.qmRecommendTagAdapter.setCheckItem(i);
                    QMInteractDialog.this.changeSelectTaskTag(qMInteractTaskEntity.taskName);
                }
            }
        });
        view.findViewById(R.id.iv_tag_close).setOnClickListener(new View.OnClickListener() {
            /* class com.slzhibo.library.ui.view.dialog.QMInteractDialog.AnonymousClass13 */

            public void onClick(View view) {
                QMInteractDialog.this.changeSelectTaskTag(null);
            }
        });
        this.tvTagEdit.setOnClickListener(new View.OnClickListener() {
            /* class com.slzhibo.library.ui.view.dialog.QMInteractDialog.AnonymousClass14 */

            public void onClick(View view) {
                if (QMInteractDialog.this.qmTaskTagAdapter.isEdit()) {
                    QMInteractDialog.this.tvTagEdit.setText(R.string.fq_qm_edit);
                    QMInteractDialog.this.qmTaskTagAdapter.setEdit(false);
                    QMInteractDialog.this.sendTaskConfigDelRequest();
                    return;
                }
                QMInteractDialog.this.tvTagEdit.setText(R.string.fq_qm_done);
                QMInteractDialog.this.qmTaskTagAdapter.setEdit(true);
                if (QMInteractDialog.this.taskDeleteIds != null) {
                    QMInteractDialog.this.taskDeleteIds.clear();
                }
            }
        });
        this.qmTaskTagAdapter.setOnItemChildClickListener(new BaseQuickAdapter.OnItemChildClickListener() {
            /* class com.slzhibo.library.ui.view.dialog.QMInteractDialog.AnonymousClass15 */

            @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemChildClickListener
            public void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                QMInteractTaskEntity qMInteractTaskEntity = (QMInteractTaskEntity) baseQuickAdapter.getItem(i);
                if (qMInteractTaskEntity != null && view.getId() == R.id.iv_task_delete) {
                    QMInteractDialog.this.taskDeleteIds.add(qMInteractTaskEntity.taskId);
                    baseQuickAdapter.remove(i);
                    QMInteractDialog.this.setTaskTagEmptyView();
                }
            }
        });
        this.ivCustomTaskAdd.setOnClickListener(new View.OnClickListener() {
            /* class com.slzhibo.library.ui.view.dialog.QMInteractDialog.AnonymousClass16 */

            public void onClick(View view) {
                QMInteractDialog.this.sendTaskConfigAddRequest();
            }
        });
        this.etLowestGiftPrice.setOnFocusChangeListener(new View.OnFocusChangeListener() {
            /* class com.slzhibo.library.ui.view.dialog.QMInteractDialog.AnonymousClass17 */

            public void onFocusChange(View view, boolean z) {
                if (!z) {
                    QMInteractDialog.this.sendConfigGiftThresholdRequest();
                }
            }
        });
    }

    @Override // android.support.v4.app.Fragment, com.slzhibo.library.utils.rxlifecycle2.components.support.RxDialogFragment
    public void onResume() {
        super.onResume();
        QMTaskTagAdapter qMTaskTagAdapter = this.qmTaskTagAdapter;
        if (qMTaskTagAdapter != null && qMTaskTagAdapter.isEdit()) {
            this.tvTagEdit.setText(R.string.fq_qm_edit);
            this.qmTaskTagAdapter.setEdit(false);
        }
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    @SuppressLint("WrongConstant")
    private void showContentVie(int i) {
        this.contentType = i;
        int i2 = 0;
        this.rlTaskListBg.setVisibility(i == 1 ? View.VISIBLE : View.INVISIBLE);
        this.llAddEditTaskBg.setVisibility((i == 3 || i == 4 || i == 5) ? View.VISIBLE : View.INVISIBLE);
        this.llTaskEditBg.setVisibility((i == 3 || i == 4) ? View.VISIBLE : View.INVISIBLE);
        RecyclerView recyclerView = this.rvGift;
        if (i != 5) {
            i2 = 4;
        }
        recyclerView.setVisibility(i2);
        this.tvAddTask.setText(i == 4 ? R.string.fq_qm_edit_interact_task : R.string.fq_qm_add_interact_task);
        if (i == 3) {
            resetHdTask();
        }
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    @SuppressLint("WrongConstant")
    private void changeTaskTabView(int i) {
        int i2 = 0;
        boolean z = i == 7;
        this.tvHdTask.setTextColor(ContextCompat.getColor(this.mContext, z ? R.color.fq_qm_primary : R.color.fq_qm_gray));
        this.tvHdTask.setBackgroundResource(z ? R.drawable.fq_qm_tab_white_bg : 0);
        this.tvQmTask.setTextColor(ContextCompat.getColor(this.mContext, !z ? R.color.fq_qm_primary : R.color.fq_qm_gray));
        this.tvQmTask.setBackgroundResource(!z ? R.drawable.fq_qm_tab_white_bg : 0);
        this.flHdTaskContentBg.setVisibility(z ? View.VISIBLE : View.INVISIBLE);
        LinearLayout linearLayout = this.llQmTaskContentBg;
        if (z) {
            i2 = 4;
        }
        linearLayout.setVisibility(i2);
        SoftKeyboardUtils.hideDialogSoftKeyboard(getDialog());
    }

    private void initHDTaskListAdapter() {
        this.qmTaskEmptyView = new QMTaskListEmptyView(this.mContext, 57);
        ((DefaultItemAnimator) this.rvTaskList.getItemAnimator()).setSupportsChangeAnimations(false);
        this.rvTaskList.setLayoutManager(new LinearLayoutManager(this.mContext));
        this.qmHDTaskListAdapter = new QMInteractTaskAdapter(R.layout.fq_item_list_qm_hd_task);
        this.rvTaskList.setAdapter(this.qmHDTaskListAdapter);
        this.qmHDTaskListAdapter.bindToRecyclerView(this.rvTaskList);
        this.qmHDTaskListAdapter.setEmptyView(this.qmTaskEmptyView);
    }

    private void initRecommendTagAdapter() {
        ((DefaultItemAnimator) this.rvRecommendTag.getItemAnimator()).setSupportsChangeAnimations(false);
        FlexboxLayoutManager flexboxLayoutManager = new FlexboxLayoutManager(this.mContext);
        flexboxLayoutManager.setFlexDirection(0);
        flexboxLayoutManager.setFlexWrap(1);
        flexboxLayoutManager.setJustifyContent(0);
        flexboxLayoutManager.setAlignItems(4);
        new FlexboxItemDecoration(this.mContext).setDrawable(ContextCompat.getDrawable(this.mContext, R.drawable.fq_qm_list_item_divider));
        this.rvRecommendTag.setLayoutManager(flexboxLayoutManager);
        this.qmRecommendTagAdapter = new QMTagAdapter(R.layout.fq_item_list_qm_recommend_tag);
        this.rvRecommendTag.setAdapter(this.qmRecommendTagAdapter);
        this.qmRecommendTagAdapter.bindToRecyclerView(this.rvRecommendTag);
    }

    private void initTaskTagAdapter() {
        ((DefaultItemAnimator) this.rvTaskTagList.getItemAnimator()).setSupportsChangeAnimations(false);
        FlexboxLayoutManager flexboxLayoutManager = new FlexboxLayoutManager(this.mContext);
        flexboxLayoutManager.setFlexDirection(0);
        flexboxLayoutManager.setFlexWrap(1);
        flexboxLayoutManager.setJustifyContent(0);
        flexboxLayoutManager.setAlignItems(4);
        new FlexboxItemDecoration(this.mContext).setDrawable(ContextCompat.getDrawable(this.mContext, R.drawable.fq_qm_list_item_divider));
        this.rvTaskTagList.setLayoutManager(flexboxLayoutManager);
        this.qmTaskTagAdapter = new QMTaskTagAdapter(R.layout.fq_item_list_qm_status_tag);
        this.rvTaskTagList.setAdapter(this.qmTaskTagAdapter);
        this.qmTaskTagAdapter.bindToRecyclerView(this.rvTaskTagList);
    }

    private void initGiftSelectedAdapter() {
        this.giftSelectAdapter = new HdGiftSelectAdapter(R.layout.fq_item_grid_hd_gift_select, true);
        GridLayoutManager gridLayoutManager = new GridLayoutManager(this.mContext, 4);
        RVDividerGiftAdapter rVDividerGiftAdapter = new RVDividerGiftAdapter(this.mContext, R.color.fq_qm_primary_light, true);
        this.rvGift.setAdapter(this.giftSelectAdapter);
        this.rvGift.setLayoutManager(gridLayoutManager);
        this.rvGift.addItemDecoration(rVDividerGiftAdapter);
        this.giftSelectAdapter.bindToRecyclerView(this.rvGift);
        sendGiftRequest(false);
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void sendChargeTaskListRequest() {
        ApiRetrofit.getInstance().getApiService().chargeTaskListService(new RequestParams().getDefaultParams()).map(new ServerResultFunction<List<QMInteractTaskEntity>>() {
            /* class com.slzhibo.library.ui.view.dialog.QMInteractDialog.AnonymousClass19 */
        }).onErrorResumeNext(new HttpResultFunction()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).compose(bindToLifecycle()).subscribe(new SimpleRxObserver<List<QMInteractTaskEntity>>(this.mContext) {
            /* class com.slzhibo.library.ui.view.dialog.QMInteractDialog.AnonymousClass18 */

            @Override // io.reactivex.Observer, com.slzhibo.library.utils.live.SimpleRxObserver
            public void onSubscribe(Disposable disposable) {
                super.onSubscribe(disposable);
            }

            public void accept(List<QMInteractTaskEntity> list) {
                QMInteractDialog.this.qmHDTaskListAdapter.setNewData(list);
                QMInteractDialog.this.llPublishBg.setVisibility(QMInteractDialog.this.qmHDTaskListAdapter.getData().isEmpty() ? View.INVISIBLE : View.VISIBLE);
            }

            @Override // io.reactivex.Observer, com.slzhibo.library.utils.live.SimpleRxObserver
            public void onError(Throwable th) {
                super.onError(th);
            }
        });
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void sendChargeTaskUpdateRequest(final String str) {
        ApiRetrofit.getInstance().getApiService().chargeTaskUpdateService(new RequestParams().getInteractTaskUpdateParams(str, this.taskName, this.giftMarkId, this.giftUrl, this.giftNum)).map(new ServerResultFunction<QMInteractTaskEntity>() {
            /* class com.slzhibo.library.ui.view.dialog.QMInteractDialog.AnonymousClass21 */
        }).onErrorResumeNext(new HttpResultFunction()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).compose(bindToLifecycle()).subscribe(new SimpleRxObserver<QMInteractTaskEntity>(this.mContext) {
            /* class com.slzhibo.library.ui.view.dialog.QMInteractDialog.AnonymousClass20 */

            @Override // io.reactivex.Observer, com.slzhibo.library.utils.live.SimpleRxObserver
            public void onSubscribe(Disposable disposable) {
                super.onSubscribe(disposable);
            }

            public void accept(QMInteractTaskEntity qMInteractTaskEntity) {
                SoftKeyboardUtils.hideDialogSoftKeyboard(QMInteractDialog.this.getDialog());
                QMInteractDialog.this.showContentVie(1);
                if (TextUtils.isEmpty(str)) {
                    QMInteractDialog.this.showToast(R.string.fq_qm_add_interact_task_success);
                    if (qMInteractTaskEntity != null) {
                        QMInteractDialog.this.llPublishBg.setVisibility(View.VISIBLE);
                        QMInteractTaskEntity qMInteractTaskEntity2 = new QMInteractTaskEntity();
                        qMInteractTaskEntity2.taskId = qMInteractTaskEntity.taskId;
                        qMInteractTaskEntity2.giftNum = QMInteractDialog.this.giftNum;
                        qMInteractTaskEntity2.giftMarkId = QMInteractDialog.this.giftMarkId;
                        qMInteractTaskEntity2.taskName = QMInteractDialog.this.taskName;
                        qMInteractTaskEntity2.giftUrl = QMInteractDialog.this.giftUrl;
                        QMInteractDialog.this.qmHDTaskListAdapter.addData(0, qMInteractTaskEntity2);
                        return;
                    }
                    QMInteractDialog.this.sendChargeTaskListRequest();
                    return;
                }
                QMInteractDialog.this.showToast(R.string.fq_qm_edit_interact_task_success);
                if (QMInteractDialog.this.interactTaskEditEntity != null) {
                    QMInteractDialog.this.interactTaskEditEntity.giftNum = QMInteractDialog.this.giftNum;
                    QMInteractDialog.this.interactTaskEditEntity.giftMarkId = QMInteractDialog.this.giftMarkId;
                    QMInteractDialog.this.interactTaskEditEntity.taskName = QMInteractDialog.this.taskName;
                    QMInteractDialog.this.interactTaskEditEntity.giftUrl = QMInteractDialog.this.giftUrl;
                    if (QMInteractDialog.this.interactTaskEditPosition >= 0) {
                        QMInteractDialog.this.qmHDTaskListAdapter.setData(QMInteractDialog.this.interactTaskEditPosition, QMInteractDialog.this.interactTaskEditEntity);
                        return;
                    }
                    return;
                }
                QMInteractDialog.this.sendChargeTaskListRequest();
            }

            @Override // io.reactivex.Observer, com.slzhibo.library.utils.live.SimpleRxObserver
            public void onError(Throwable th) {
                super.onError(th);
            }
        });
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void sendChargeTaskDelRequest(String str, final int i) {
        ApiRetrofit.getInstance().getApiService().chargeTaskDelService(new RequestParams().getTaskIdParams(str)).map(new ServerResultFunction<Object>() {
            /* class com.slzhibo.library.ui.view.dialog.QMInteractDialog.AnonymousClass23 */
        }).onErrorResumeNext(new HttpResultFunction()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).compose(bindToLifecycle()).subscribe(new SimpleRxObserver<Object>(this.mContext) {
            /* class com.slzhibo.library.ui.view.dialog.QMInteractDialog.AnonymousClass22 */

            @Override // io.reactivex.Observer, com.slzhibo.library.utils.live.SimpleRxObserver
            public void onSubscribe(Disposable disposable) {
                super.onSubscribe(disposable);
                QMInteractDialog.this.showLoadingDialog(true);
            }

            @Override // com.slzhibo.library.utils.live.SimpleRxObserver
            public void accept(Object obj) {
                QMInteractDialog.this.showToast(R.string.fq_qm_task_delete_success_tips);
                QMInteractDialog.this.dismissLoadingDialog();
                QMInteractDialog.this.qmHDTaskListAdapter.remove(i);
                QMInteractDialog.this.llPublishBg.setVisibility(QMInteractDialog.this.qmHDTaskListAdapter.getData().isEmpty() ? View.INVISIBLE : View.VISIBLE);
            }

            @Override // io.reactivex.Observer, com.slzhibo.library.utils.live.SimpleRxObserver
            public void onError(Throwable th) {
                super.onError(th);
                QMInteractDialog.this.dismissLoadingDialog();
            }
        });
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void sendChargeTaskPublishRequest() {
        ApiRetrofit.getInstance().getApiService().chargeTaskPublishService(new RequestParams().getTaskIdParams(getTaskPublishIDs())).map(new ServerResultFunction<Object>() {
            /* class com.slzhibo.library.ui.view.dialog.QMInteractDialog.AnonymousClass25 */
        }).onErrorResumeNext(new HttpResultFunction()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).compose(bindToLifecycle()).subscribe(new SimpleRxObserver<Object>(this.mContext) {
            /* class com.slzhibo.library.ui.view.dialog.QMInteractDialog.AnonymousClass24 */

            @Override // io.reactivex.Observer, com.slzhibo.library.utils.live.SimpleRxObserver
            public void onSubscribe(Disposable disposable) {
                super.onSubscribe(disposable);
            }

            @Override // com.slzhibo.library.utils.live.SimpleRxObserver
            public void accept(Object obj) {
                QMInteractDialog.this.showToast(R.string.fq_qm_interact_task_publish_success);
                QMInteractDialog.this.resetHDTaskListAdapter();
                QMInteractDialog.this.dismiss();
            }

            @Override // com.slzhibo.library.utils.live.SimpleRxObserver
            public void onError(int i, String str) {
                super.onError(i, str);
                if (TextUtils.equals(String.valueOf(i), ConstantUtils.GIFT_NEED_UPDATE)) {
                    QMInteractDialog.this.dismiss();
                    QMInteractDialog.this.sendGiftRequest(true);
                }
            }
        });
    }

    private void sendGetTaskConfigRequest() {
        ApiRetrofit.getInstance().getApiService().getTaskConfigService(new RequestParams().getAnchorIdParams(UserInfoManager.getInstance().getUserId())).map(new ServerResultFunction<QMInteractTaskConfigEntity>() {
            /* class com.slzhibo.library.ui.view.dialog.QMInteractDialog.AnonymousClass27 */
        }).onErrorResumeNext(new HttpResultFunction()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).compose(bindToLifecycle()).subscribe(new SimpleRxObserver<QMInteractTaskConfigEntity>(this.mContext) {
            /* class com.slzhibo.library.ui.view.dialog.QMInteractDialog.AnonymousClass26 */

            @Override // io.reactivex.Observer, com.slzhibo.library.utils.live.SimpleRxObserver
            public void onSubscribe(Disposable disposable) {
                super.onSubscribe(disposable);
            }

            public void accept(QMInteractTaskConfigEntity qMInteractTaskConfigEntity) {
                List<QMInteractTaskEntity> list;
                if (qMInteractTaskConfigEntity != null && (list = qMInteractTaskConfigEntity.intimateTaskAnchorList) != null) {
                    QMInteractDialog.this.thresholdGiftPrice = qMInteractTaskConfigEntity.threshold;
                    QMInteractDialog.this.etLowestGiftPrice.setText(QMInteractDialog.this.thresholdGiftPrice);
                    QMInteractDialog.this.etLowestGiftPrice.setHint(QMInteractDialog.this.thresholdGiftPrice);
                    QMInteractDialog.this.qmTaskTagAdapter.setNewData(list);
                    QMInteractDialog.this.qmRecommendTagAdapter.setNewData(list);
                    QMInteractDialog.this.setTaskTagEmptyView();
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
    private void sendTaskConfigAddRequest() {
        if (this.qmTaskTagAdapter.getData().size() >= 9) {
            showToast(R.string.fq_qm_custom_task_max_add);
            return;
        }
        final String trim = this.etCustomTaskName.getText().toString().trim();
        if (TextUtils.isEmpty(trim) || trim.length() < 2 || trim.length() > 6) {
            showToast(R.string.fq_qm_custom_task_max_word_hint);
        } else if (EmojiFilter.containsEmoji(trim)) {
            showToast(R.string.fq_qm_input_emoji_tips);
        } else if (isRepeatCustomTask(trim)) {
            showToast(R.string.fq_qm_custom_repeat_task_tips);
        } else {
            ApiRetrofit.getInstance().getApiService().taskConfigAddService(new RequestParams().getTaskNameTagParams(trim)).map(new ServerResultFunction<QMInteractTaskEntity>() {
                /* class com.slzhibo.library.ui.view.dialog.QMInteractDialog.AnonymousClass29 */
            }).onErrorResumeNext(new HttpResultFunction()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).compose(bindToLifecycle()).subscribe(new SimpleRxObserver<QMInteractTaskEntity>(this.mContext) {
                /* class com.slzhibo.library.ui.view.dialog.QMInteractDialog.AnonymousClass28 */

                @Override // io.reactivex.Observer, com.slzhibo.library.utils.live.SimpleRxObserver
                public void onSubscribe(Disposable disposable) {
                    super.onSubscribe(disposable);
                }

                public void accept(QMInteractTaskEntity qMInteractTaskEntity) {
                    if (qMInteractTaskEntity != null) {
                        SoftKeyboardUtils.hideDialogSoftKeyboard(QMInteractDialog.this.getDialog());
                        QMInteractTaskEntity qMInteractTaskEntity2 = new QMInteractTaskEntity();
                        qMInteractTaskEntity2.taskId = qMInteractTaskEntity.taskId;
                        qMInteractTaskEntity2.taskName = trim;
                        QMInteractDialog.this.qmTaskTagAdapter.addData(0, qMInteractTaskEntity2);
                        QMInteractDialog.this.etCustomTaskName.setText("");
                        QMInteractDialog.this.setTaskTagEmptyView();
                    }
                }

                @Override // io.reactivex.Observer, com.slzhibo.library.utils.live.SimpleRxObserver
                public void onError(Throwable th) {
                    super.onError(th);
                }
            });
        }
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void sendTaskConfigDelRequest() {
        List<String> list = this.taskDeleteIds;
        if (list != null && !list.isEmpty()) {
            ApiRetrofit.getInstance().getApiService().taskConfigDelService(new RequestParams().getTaskTagDelParams(this.taskDeleteIds)).map(new ServerResultFunction<Object>() {
                /* class com.slzhibo.library.ui.view.dialog.QMInteractDialog.AnonymousClass31 */
            }).onErrorResumeNext(new HttpResultFunction()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).compose(bindToLifecycle()).subscribe(new SimpleRxObserver<Object>(this.mContext) {
                /* class com.slzhibo.library.ui.view.dialog.QMInteractDialog.AnonymousClass30 */

                @Override // io.reactivex.Observer, com.slzhibo.library.utils.live.SimpleRxObserver
                public void onSubscribe(Disposable disposable) {
                    super.onSubscribe(disposable);
                }

                @Override // com.slzhibo.library.utils.live.SimpleRxObserver
                public void accept(Object obj) {
                    QMInteractDialog.this.updateRecommendTagAdapter();
                    if (QMInteractDialog.this.taskDeleteIds != null) {
                        QMInteractDialog.this.taskDeleteIds.clear();
                    }
                }

                @Override // io.reactivex.Observer, com.slzhibo.library.utils.live.SimpleRxObserver
                public void onError(Throwable th) {
                    super.onError(th);
                }
            });
        }
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void sendConfigGiftThresholdRequest() {
        String trim = this.etLowestGiftPrice.getText().toString().trim();
        if (!TextUtils.isEmpty(trim)) {
            ApiRetrofit.getInstance().getApiService().configGiftThresholdService(new RequestParams().getConfigGiftThresholdParams(trim)).map(new ServerResultFunction<Object>() {
                /* class com.slzhibo.library.ui.view.dialog.QMInteractDialog.AnonymousClass33 */
            }).onErrorResumeNext(new HttpResultFunction()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).compose(bindToLifecycle()).subscribe(new SimpleRxObserver<Object>(this.mContext) {
                /* class com.slzhibo.library.ui.view.dialog.QMInteractDialog.AnonymousClass32 */

                @Override // io.reactivex.Observer, com.slzhibo.library.utils.live.SimpleRxObserver
                public void onSubscribe(Disposable disposable) {
                    super.onSubscribe(disposable);
                }

                @Override // com.slzhibo.library.utils.live.SimpleRxObserver
                public void accept(Object obj) {
                    QMInteractDialog.this.showToast(R.string.fq_qm_lowest_gift_price_set_success);
                }

                @Override // io.reactivex.Observer, com.slzhibo.library.utils.live.SimpleRxObserver
                public void onError(Throwable th) {
                    super.onError(th);
                    QMInteractDialog.this.showToast(R.string.fq_qm_lowest_gift_price_set_fail);
                }
            });
        }
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void updateRecommendTagAdapter() {
        List<QMInteractTaskEntity> data = this.qmRecommendTagAdapter.getData();
        for (QMInteractTaskEntity qMInteractTaskEntity : data) {
            for (String str : this.taskDeleteIds) {
                if (TextUtils.equals(qMInteractTaskEntity.taskId, str)) {
                    data.remove(qMInteractTaskEntity);
                }
            }
        }
        this.qmRecommendTagAdapter.setNewData(data);
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    @SuppressLint("WrongConstant")
    private void setTaskTagEmptyView() {
        int i = 0;
        this.rvTaskTagList.setVisibility(!this.qmTaskTagAdapter.getData().isEmpty() ? View.VISIBLE : View.INVISIBLE);
        View view = this.flTaskTagEmpty;
        if (!this.qmTaskTagAdapter.getData().isEmpty()) {
            i = 4;
        }
        view.setVisibility(i);
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void sendGiftRequest(boolean z) {
        List<GiftDownloadItemEntity> localDownloadListFilterLuckyScoreGift = GiftDownLoadManager.getInstance().getLocalDownloadListFilterLuckyScoreGift();
        if (z || localDownloadListFilterLuckyScoreGift == null || localDownloadListFilterLuckyScoreGift.isEmpty()) {
            ApiRetrofit.getInstance().getApiService().giftListV2(new RequestParams().getDefaultParams()).map(new ServerResultFunction<List<GiftDownloadItemEntity>>() {
                /* class com.slzhibo.library.ui.view.dialog.QMInteractDialog.AnonymousClass37 */
            }).flatMap(new Function<List<GiftDownloadItemEntity>, ObservableSource<List<GiftDownloadItemEntity>>>() {
                /* class com.slzhibo.library.ui.view.dialog.QMInteractDialog.AnonymousClass36 */

                public ObservableSource<List<GiftDownloadItemEntity>> apply(List<GiftDownloadItemEntity> list) throws Exception {
                    GiftDownLoadManager.getInstance().setLocalDownloadList(list);
                    return Observable.just(QMInteractDialog.this.formatListFilterLuckyScoreGift(list));
                }
            }).onErrorResumeNext(new HttpResultFunction<List<GiftDownloadItemEntity>>() {
                /* class com.slzhibo.library.ui.view.dialog.QMInteractDialog.AnonymousClass35 */
            }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SimpleRxObserver<List<GiftDownloadItemEntity>>(this.mContext) {
                /* class com.slzhibo.library.ui.view.dialog.QMInteractDialog.AnonymousClass34 */

                public void accept(List<GiftDownloadItemEntity> list) {
                    if (list != null) {
                        QMInteractDialog.this.giftSelectAdapter.setNewData(list);
                        QMInteractDialog.this.giftSelectAdapter.setCheckItem(-1);
                        QMInteractDialog.this.giftUrl = "";
                        QMInteractDialog.this.giftMarkId = "";
                        QMInteractDialog.this.tvGiftName.setText("");
                    }
                }
            });
        } else {
            Observable.just(GiftDownLoadManager.getInstance().getLocalDownloadListFilterLuckyScoreGift()).flatMap(new Function<List<GiftDownloadItemEntity>, ObservableSource<List<GiftDownloadItemEntity>>>() {
                /* class com.slzhibo.library.ui.view.dialog.QMInteractDialog.AnonymousClass39 */

                public ObservableSource<List<GiftDownloadItemEntity>> apply(List<GiftDownloadItemEntity> list) throws Exception {
                    return Observable.just(QMInteractDialog.this.formatGiftList(list));
                }
            }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer<List<GiftDownloadItemEntity>>() {
                /* class com.slzhibo.library.ui.view.dialog.QMInteractDialog.AnonymousClass38 */

                public void accept(List<GiftDownloadItemEntity> list) throws Exception {
                    if (list != null) {
                        QMInteractDialog.this.giftSelectAdapter.setNewData(list);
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

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void editHdTaskDetail(QMInteractTaskEntity qMInteractTaskEntity) {
        List data;
        if (qMInteractTaskEntity != null) {
            changeSelectTaskTag(qMInteractTaskEntity.taskName);
            this.interactTaskEditEntity = qMInteractTaskEntity;
            this.taskId = qMInteractTaskEntity.taskId;
            this.giftUrl = qMInteractTaskEntity.giftUrl;
            this.giftNum = qMInteractTaskEntity.giftNum;
            this.giftMarkId = qMInteractTaskEntity.giftMarkId;
            String str = "";
            int i = 0;
            if (!TextUtils.isEmpty(this.giftMarkId)) {
                List data2 = this.giftSelectAdapter.getData();
                GiftDownloadItemEntity giftDownloadItemEntity = null;
                int i2 = 0;
                while (true) {
                    if (i2 >= data2.size()) {
                        i2 = -1;
                        break;
                    }
                    giftDownloadItemEntity = (GiftDownloadItemEntity) data2.get(i2);
                    if (giftDownloadItemEntity != null && TextUtils.equals(this.giftMarkId, giftDownloadItemEntity.markId)) {
                        break;
                    }
                    i2++;
                }
                if (giftDownloadItemEntity == null || i2 <= -1) {
                    this.giftSelectAdapter.setCheckItem(-1);
                    this.tvGiftName.setText(str);
                } else {
                    this.giftSelectAdapter.setCheckItem(i2);
                    this.tvGiftName.setText(this.giftSelectAdapter.getGiftTips(giftDownloadItemEntity));
                }
            }
            if (!TextUtils.isEmpty(this.taskName) && (data = this.qmRecommendTagAdapter.getData()) != null && !data.isEmpty()) {
                while (true) {
                    if (i >= data.size()) {
                        i = -1;
                        break;
                    } else if (TextUtils.equals(this.taskName, ((QMInteractTaskEntity) data.get(i)).taskName)) {
                        break;
                    } else {
                        i++;
                    }
                }
                this.qmRecommendTagAdapter.setCheckItem(i);
            }
            EditText editText = this.etCountName;
            if (!TextUtils.isEmpty(this.giftNum)) {
                str = this.giftNum;
            }
            editText.setText(str);
        }
    }

    private void resetHdTask() {
        this.taskId = "";
        this.giftMarkId = "";
        this.giftNum = "";
        this.giftUrl = "";
        this.taskName = "";
        this.etTaskName.setText("");
        this.etCountName.setText("");
        this.tvGiftName.setText("");
        this.interactTaskEditEntity = null;
        this.interactTaskEditPosition = -1;
        this.qmRecommendTagAdapter.setCheckItem(-1);
        this.giftSelectAdapter.setCheckItem(-1);
        changeSelectTaskTag(null);
        List<String> list = this.taskDeleteIds;
        if (list != null) {
            list.clear();
        }
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void resetHDTaskListAdapter() {
        for (QMInteractTaskEntity qMInteractTaskEntity : this.qmHDTaskListAdapter.getData()) {
            qMInteractTaskEntity.isSelected = false;
        }
        this.qmHDTaskListAdapter.notifyDataSetChanged();
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private List<String> getPublishTaskId() {
        ArrayList arrayList = new ArrayList();
        for (QMInteractTaskEntity qMInteractTaskEntity : this.qmHDTaskListAdapter.getData()) {
            if (qMInteractTaskEntity.isSelected) {
                arrayList.add(qMInteractTaskEntity.taskId);
            }
        }
        return arrayList;
    }

    private boolean isRepeatCustomTask(String str) {
        List<QMInteractTaskEntity> data = this.qmTaskTagAdapter.getData();
        if (data == null || data.isEmpty()) {
            return false;
        }
        for (QMInteractTaskEntity qMInteractTaskEntity : data) {
            if (TextUtils.equals(str, qMInteractTaskEntity.taskName)) {
                return true;
            }
        }
        return false;
    }

    private String getTaskPublishIDs() {
        ArrayList arrayList = new ArrayList();
        for (QMInteractTaskEntity qMInteractTaskEntity : this.qmHDTaskListAdapter.getData()) {
            if (qMInteractTaskEntity.isSelected) {
                arrayList.add(qMInteractTaskEntity.taskId);
            }
        }
        return StringUtils.getCommaSpliceStrByList(arrayList);
    }
}
