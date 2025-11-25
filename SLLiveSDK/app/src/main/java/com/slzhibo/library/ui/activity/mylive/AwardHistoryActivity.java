package com.slzhibo.library.ui.activity.mylive;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
//import android.support.annotation.NonNull;
//import android.support.v4.content.ContextCompat;
//import android.support.v7.widget.LinearLayoutManager;
//import android.support.v7.widget.RecyclerView;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.blankj.utilcode.util.BarUtils;
import com.slzhibo.library.R.array;
import com.slzhibo.library.R.color;
import com.slzhibo.library.R;
import com.slzhibo.library.R.layout;
import com.slzhibo.library.R.string;
import com.slzhibo.library.base.BaseActivity;
import com.slzhibo.library.model.AwardHistoryEntity;
import com.slzhibo.library.model.event.AwardDetailEvent;
import com.slzhibo.library.model.event.BaseEvent;
import com.slzhibo.library.ui.adapter.AwardsHistoryAdapter;
import com.slzhibo.library.ui.presenter.AwardHistoryPresenter;
import com.slzhibo.library.ui.view.emptyview.RecyclerIncomeEmptyView;
import com.slzhibo.library.ui.view.iview.IAwardListView;
import com.slzhibo.library.ui.view.widget.StateView;
import com.slzhibo.library.ui.view.widget.pickView.builder.OptionsPickerBuilder;
import com.slzhibo.library.ui.view.widget.pickView.builder.TimePickerBuilder;
import com.slzhibo.library.ui.view.widget.pickView.interfaces.OnOptionsSelectListener;
import com.slzhibo.library.ui.view.widget.pickView.interfaces.OnTimeSelectListener;
import com.slzhibo.library.ui.view.widget.pickView.view.OptionsPickerView;
import com.slzhibo.library.ui.view.widget.pickView.view.TimePickerView;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.SmartRefreshLayout;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshLayout;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.listener.OnRefreshLoadMoreListener;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class AwardHistoryActivity extends BaseActivity<AwardHistoryPresenter> implements IAwardListView {
    private Date currentDate;
    private boolean isAwarded = true;
    private LinearLayout llSelectorBg;
    private AwardsHistoryAdapter mAdapter;
    private RecyclerView mRecyclerView;
    private SmartRefreshLayout mSmartRefreshLayout;
    private TextView mTvDatePick;
    private TextView mTvStatusPick;
    private OptionsPickerView<String> pvOptions;
    private TimePickerView pvTime;
    private RelativeLayout rlTipsShadowBg;
    private String winningStatus = "";
    private String winningTime;

    private String getStatusId(int i) {
        return i != 1 ? i != 2 ? i != 3 ? i != 4 ? "" : "3" : "2" : "1" : "0";
    }

    /* access modifiers changed from: protected */
    @Override // com.slzhibo.library.base.BaseActivity
    public AwardHistoryPresenter createPresenter() {
        return new AwardHistoryPresenter(this.mContext, this);
    }

    /* access modifiers changed from: protected */
    @Override // com.slzhibo.library.base.BaseActivity
    public int getLayoutId() {
        return R.layout.fq_activity_awards_history;
    }

    /* access modifiers changed from: protected */
    @Override // com.slzhibo.library.base.BaseActivity
    public View injectStateView() {
        return findViewById(R.id.fl_content_view);
    }

    @SuppressLint("WrongConstant")
    @Override // com.slzhibo.library.base.BaseActivity
    public void initView(Bundle bundle) {
        this.isAwarded = getIntent().getBooleanExtra(ConstantUtils.RESULT_FLAG, true);
        if (this.isAwarded) {
            setActivityRightTitle(R.string.fq_hd_awards_history, R.string.fq_hd_appeal_history, new View.OnClickListener() {
                /* class com.slzhibo.library.ui.activity.mylive.$$Lambda$AwardHistoryActivity$4wQ4uxAIMCKf_sTkS3BmShF_CZg */

                public final void onClick(View view) {
                    AwardHistoryActivity.this.lambda$initView$0$AwardHistoryActivity(view);
                }
            });
        } else {
            setActivityTitle(R.string.fq_my_live_give_awards);
        }
        this.llSelectorBg = (LinearLayout) findViewById(R.id.ll_selector);
        this.mTvDatePick = (TextView) findViewById(R.id.fq_tv_date_pick);
        this.mTvStatusPick = (TextView) findViewById(R.id.fq_tv_status_pick);
        this.rlTipsShadowBg = (RelativeLayout) findViewById(R.id.rl_tips_shadow_bg);
        this.mRecyclerView = (RecyclerView) findViewById(R.id.recycler_view);
        this.mSmartRefreshLayout = (SmartRefreshLayout) findViewById(R.id.refreshLayout);
        int i = 8;
        findViewById(R.id.v_divider).setVisibility(this.isAwarded ? View.GONE : View.VISIBLE);
        findViewById(R.id.v_divider_2).setVisibility(this.isAwarded ? View.GONE : View.VISIBLE);
        findViewById(R.id.v_top).setVisibility(!this.isAwarded ? View.GONE : View.VISIBLE);
        this.llSelectorBg.setVisibility(this.isAwarded ? View.GONE : View.VISIBLE);
        RelativeLayout relativeLayout = this.rlTipsShadowBg;
        if (this.isAwarded) {
            i = 0;
        }
        relativeLayout.setVisibility(i);
        this.mTvDatePick.setText(new SimpleDateFormat("yyyy年MM月", Locale.getDefault()).format(new Date()));
        initAdapter();
        initTimePickerView();
        initOptionsPickerView();
        sendRequest(true, true);
    }

    public /* synthetic */ void lambda$initView$0$AwardHistoryActivity(View view) {
        startActivity(AppealHistoryActivity.class);
    }

    private void initAdapter() {
        this.mRecyclerView.setLayoutManager(new LinearLayoutManager(this.mContext));
        this.mAdapter = new AwardsHistoryAdapter(this.isAwarded, R.layout.fq_item_list_awards_history);
        this.mRecyclerView.setAdapter(this.mAdapter);
        this.mAdapter.bindToRecyclerView(this.mRecyclerView);
        this.mAdapter.setEmptyView(new RecyclerIncomeEmptyView(this.mContext, this.isAwarded ? 54 : 53));
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void sendRequest(boolean z, boolean z2) {
        ((AwardHistoryPresenter) this.mPresenter).getDataList(this.isAwarded, this.winningTime, this.winningStatus, this.mStateView, this.pageNum, z, z2);
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void initListener() {
        super.initListener();
        this.mAdapter.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() {
            /* class com.slzhibo.library.ui.activity.mylive.AwardHistoryActivity.AnonymousClass1 */

            @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener
            public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                AwardHistoryEntity awardHistoryEntity = (AwardHistoryEntity) baseQuickAdapter.getItem(i);
                if (awardHistoryEntity != null) {
                    Intent intent = new Intent(( AwardHistoryActivity.this).mContext, AwardDetailActivity.class);
                    intent.putExtra(ConstantUtils.RESULT_ITEM, AwardHistoryActivity.this.isAwarded ? awardHistoryEntity.getAnchorName() : awardHistoryEntity.getUserName());
                    intent.putExtra(ConstantUtils.RESULT_ID, awardHistoryEntity.getWinningRecordId());
                    intent.putExtra(ConstantUtils.RESULT_FLAG, AwardHistoryActivity.this.isAwarded);
                    AwardHistoryActivity.this.startActivity(intent);
                }
            }
        });
        this.mStateView.setOnRetryClickListener(new StateView.OnRetryClickListener() {
            /* class com.slzhibo.library.ui.activity.mylive.$$Lambda$AwardHistoryActivity$hVC0maPJJPT0wnQE4A_k6oOBa8 */

            @Override // com.slzhibo.library.ui.view.widget.StateView.OnRetryClickListener
            public final void onRetryClick() {
                AwardHistoryActivity.this.lambda$initListener$1$AwardHistoryActivity();
            }
        });
        this.mSmartRefreshLayout.setOnRefreshLoadMoreListener(new OnRefreshLoadMoreListener() {
            /* class com.slzhibo.library.ui.activity.mylive.AwardHistoryActivity.AnonymousClass2 */

            @Override // com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.listener.OnLoadMoreListener
            public void onLoadMore(@NonNull RefreshLayout refreshLayout) {
                AwardHistoryActivity awardHistoryActivity = AwardHistoryActivity.this;
                awardHistoryActivity.pageNum++;
                awardHistoryActivity.sendRequest(false, false);
            }

            @Override // com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.listener.OnRefreshListener
            public void onRefresh(@NonNull RefreshLayout refreshLayout) {
                refreshLayout.resetNoMoreData();
                AwardHistoryActivity awardHistoryActivity = AwardHistoryActivity.this;
                awardHistoryActivity.pageNum = 1;
                awardHistoryActivity.sendRequest(false, true);
                refreshLayout.finishRefresh();
            }
        });
        this.mTvDatePick.setOnClickListener(new View.OnClickListener() {
            /* class com.slzhibo.library.ui.activity.mylive.$$Lambda$AwardHistoryActivity$4COtBpjrIi7dEXFWXpLfUKYbZ0E */

            public final void onClick(View view) {
                AwardHistoryActivity.this.lambda$initListener$2$AwardHistoryActivity(view);
            }
        });
        this.mTvStatusPick.setOnClickListener(new View.OnClickListener() {
            /* class com.slzhibo.library.ui.activity.mylive.$$Lambda$AwardHistoryActivity$dWqlRhtb_1Hj35AYL2lF5lWZXqQ */

            public final void onClick(View view) {
                AwardHistoryActivity.this.lambda$initListener$3$AwardHistoryActivity(view);
            }
        });
    }

    public /* synthetic */ void lambda$initListener$1$AwardHistoryActivity() {
        sendRequest(true, true);
    }

    public /* synthetic */ void lambda$initListener$2$AwardHistoryActivity(View view) {
        TimePickerView timePickerView = this.pvTime;
        if (timePickerView != null) {
            timePickerView.show();
        }
    }

    public /* synthetic */ void lambda$initListener$3$AwardHistoryActivity(View view) {
        OptionsPickerView<String> optionsPickerView = this.pvOptions;
        if (optionsPickerView != null) {
            optionsPickerView.show();
        }
    }

    @Override // com.slzhibo.library.ui.view.iview.IAwardListView
    public void onDataListSuccess(List<AwardHistoryEntity> list, boolean z, boolean z2) {
        if (z2) {
            this.mAdapter.setNewData(list);
            if (this.isAwarded) {
                this.rlTipsShadowBg.setVisibility(list.isEmpty() ? View.GONE : View.VISIBLE);
            }
        } else {
            this.mAdapter.addData((Collection) list);
        }
        AppUtils.updateRefreshLayoutFinishStatus(this.mSmartRefreshLayout, z, z2);
    }

    @Override // com.slzhibo.library.ui.view.iview.IAwardListView
    public void onDataListFail(boolean z) {
        if (!z) {
            this.mSmartRefreshLayout.finishLoadMore();
        }
    }

    private void initTimePickerView() {
        Calendar instance = Calendar.getInstance();
        Calendar instance2 = Calendar.getInstance();
        instance2.set(2017, 0, 1);
        Calendar instance3 = Calendar.getInstance();
        instance3.set(2030, 11, 1);
        TimePickerBuilder timePickerBuilder = new TimePickerBuilder(this.mContext, new OnTimeSelectListener() {
            /* class com.slzhibo.library.ui.activity.mylive.$$Lambda$AwardHistoryActivity$c_yhORywpWh1RperilqLAT0FjQ */

            @Override // com.slzhibo.library.ui.view.widget.pickView.interfaces.OnTimeSelectListener
            public final void onTimeSelect(Date date, View view) {
                AwardHistoryActivity.this.lambda$initTimePickerView$4$AwardHistoryActivity(date, view);
            }
        });
        timePickerBuilder.setType(new boolean[]{true, true, false, false, false, false});
        timePickerBuilder.setCancelText(this.mContext.getString(R.string.fq_btn_cancel));
        timePickerBuilder.setSubmitText(this.mContext.getString(R.string.fq_done));
        timePickerBuilder.setOutSideCancelable(true);
        timePickerBuilder.isCyclic(false);
        timePickerBuilder.setTitleColor(ContextCompat.getColor(this.mContext, R.color.fq_text_black));
        timePickerBuilder.setSubmitColor(ContextCompat.getColor(this.mContext, R.color.fq_colorRed));
        timePickerBuilder.setCancelColor(ContextCompat.getColor(this.mContext, R.color.fq_text_black));
        timePickerBuilder.setTitleBgColor(ContextCompat.getColor(this.mContext, R.color.fq_colorWhite));
        timePickerBuilder.setBgColor(ContextCompat.getColor(this.mContext, R.color.fq_colorWhite));
        timePickerBuilder.setContentTextSize(20);
        timePickerBuilder.setDate(instance);
        timePickerBuilder.setRangDate(instance2, instance3);
        timePickerBuilder.setLabel(getTimePickerTimeLabel(0), getTimePickerTimeLabel(1), getTimePickerTimeLabel(2), getTimePickerTimeLabel(3), getTimePickerTimeLabel(4), getTimePickerTimeLabel(5));
        this.pvTime = timePickerBuilder.build();
        if (BarUtils.isSupportNavBar()) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.pvTime.getDialogContainerLayout().getLayoutParams();
            layoutParams.bottomMargin = BarUtils.getNavBarHeight();
            this.pvTime.getDialogContainerLayout().setLayoutParams(layoutParams);
        }
    }

    public /* synthetic */ void lambda$initTimePickerView$4$AwardHistoryActivity(Date date, View view) {
        this.currentDate = date;
        this.mTvDatePick.setText(new SimpleDateFormat("yyyy年MM月", Locale.getDefault()).format(this.currentDate));
        this.winningTime = String.valueOf(this.currentDate.getTime());
        this.pageNum = 1;
        sendRequest(false, true);
    }

    private void initOptionsPickerView() {
        final ArrayList arrayList = new ArrayList();
        arrayList.add(getString(R.string.fq_hd_text_all));
        arrayList.addAll(Arrays.asList(getResources().getStringArray(R.array.fq_given_award_status)));
        OptionsPickerBuilder optionsPickerBuilder = new OptionsPickerBuilder(this.mContext, new OnOptionsSelectListener() { // from class: com.slzhibo.library.ui.activity.mylive.-$$Lambda$AwardHistoryActivity$tP-FFz3iajj9tZQZeTbYVZxgE1k
            @Override // com.slzhibo.library.ui.view.widget.pickView.interfaces.OnOptionsSelectListener
            public final void onOptionsSelect(int i, int i2, int i3, View view) {
                AwardHistoryActivity.this.lambda$initOptionsPickerView$5$AwardHistoryActivity(arrayList, i, i2, i3, view);
            }
        });
        optionsPickerBuilder.setCancelText(this.mContext.getString(R.string.fq_btn_cancel));
        optionsPickerBuilder.setSubmitText(this.mContext.getString(R.string.fq_done));
        optionsPickerBuilder.setOutSideCancelable(true);
        optionsPickerBuilder.setTitleColor(ContextCompat.getColor(this.mContext, R.color.fq_text_black));
        optionsPickerBuilder.setSubmitColor(ContextCompat.getColor(this.mContext, R.color.fq_colorRed));
        optionsPickerBuilder.setCancelColor(ContextCompat.getColor(this.mContext, R.color.fq_text_black));
        optionsPickerBuilder.setTitleBgColor(ContextCompat.getColor(this.mContext, R.color.fq_colorWhite));
        optionsPickerBuilder.setBgColor(ContextCompat.getColor(this.mContext, R.color.fq_colorWhite));
        optionsPickerBuilder.setContentTextSize(20);
        this.pvOptions = optionsPickerBuilder.build();
        this.pvOptions.setPicker(arrayList);
        if (BarUtils.isSupportNavBar()) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.pvOptions.getDialogContainerLayout().getLayoutParams();
            layoutParams.bottomMargin = BarUtils.getNavBarHeight();
            this.pvOptions.getDialogContainerLayout().setLayoutParams(layoutParams);
        }
    }

    public /* synthetic */ void lambda$initOptionsPickerView$5$AwardHistoryActivity(ArrayList arrayList, int i, int i2, int i3, View view) {
        this.mTvStatusPick.setText((CharSequence) arrayList.get(i));
        this.winningStatus = getStatusId(i);
        this.pageNum = 1;
        sendRequest(false, true);
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void onEventMainThread(BaseEvent baseEvent) {
        super.onEventMainThread(baseEvent);
        if (baseEvent instanceof AwardDetailEvent) {
            this.pageNum = 1;
            sendRequest(false, true);
        }
    }

    private String getTimePickerTimeLabel(int i) {
        return AppUtils.getTimePickerTimeLabel(this.mContext, i);
    }

    @Override
    public void onResultError(int i) {

    }
}
