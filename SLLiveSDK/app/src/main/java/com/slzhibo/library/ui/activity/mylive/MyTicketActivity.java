package com.slzhibo.library.ui.activity.mylive;

import android.os.Bundle;
//import android.support.annotation.NonNull;
//import android.support.v4.content.ContextCompat;
//import android.support.v7.widget.LinearLayoutManager;
//import android.support.v7.widget.RecyclerView;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.blankj.utilcode.util.BarUtils;
//import com.slzhibo.library.R.color;
//import com.slzhibo.library.R.id;
//import com.slzhibo.library.R$layout;
//import com.slzhibo.library.R.string;
import com.slzhibo.library.R;
import com.slzhibo.library.base.BaseActivity;
import com.slzhibo.library.model.MyTicketEntity;
import com.slzhibo.library.ui.adapter.MyTicketAdapter;
import com.slzhibo.library.ui.presenter.MyTicketPresenter;
import com.slzhibo.library.ui.view.emptyview.RecyclerIncomeEmptyView;
import com.slzhibo.library.ui.view.iview.IMyTicketView;
import com.slzhibo.library.ui.view.widget.StateView;
import com.slzhibo.library.ui.view.widget.pickView.builder.TimePickerBuilder;
import com.slzhibo.library.ui.view.widget.pickView.interfaces.OnTimeSelectListener;
import com.slzhibo.library.ui.view.widget.pickView.view.TimePickerView;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.SmartRefreshLayout;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshLayout;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.listener.OnRefreshLoadMoreListener;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.DateUtils;
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;
import java.util.List;

public class MyTicketActivity extends BaseActivity<MyTicketPresenter> implements IMyTicketView {
    private boolean isGetRecord = true;
    private MyTicketAdapter mAdapter;
    private RecyclerView mRecyclerView;
    private SmartRefreshLayout mSmartRefreshLayout;
    private TimePickerView pvTime;
    private String selectDate = DateUtils.getCurrentDateTime("yyyy-MM-dd");
    private TextView tvCalendar;
    private TextView tvGetRecord;
    private TextView tvUseRecord;

    /* access modifiers changed from: protected */
    @Override // com.slzhibo.library.base.BaseActivity
    public MyTicketPresenter createPresenter() {
        return new MyTicketPresenter(this.mContext, this);
    }

    /* access modifiers changed from: protected */
    @Override // com.slzhibo.library.base.BaseActivity
    public int getLayoutId() {
        return R.layout.fq_activity_my_ticket;
    }

    /* access modifiers changed from: protected */
    @Override // com.slzhibo.library.base.BaseActivity
    public View injectStateView() {
        return findViewById(R.id.fl_content_view);
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void initView(Bundle bundle) {
        setActivityTitle(R.string.fq_lottery_my_ticket);
        this.tvGetRecord = (TextView) findViewById(R.id.tv_get_record);
        this.tvUseRecord = (TextView) findViewById(R.id.tv_use_record);
        this.tvCalendar = (TextView) findViewById(R.id.tv_calendar);
        this.mRecyclerView = (RecyclerView) findViewById(R.id.recycler_view);
        this.mSmartRefreshLayout = (SmartRefreshLayout) findViewById(R.id.refreshLayout);
        this.tvCalendar.setText(DateUtils.getCurrentDateTime("yyyy年MM月dd日"));
        initAdapter();
        initTimePickerView();
        initRecordStatus(true, true, true);
    }

    private void initAdapter() {
        this.mRecyclerView.setLayoutManager(new LinearLayoutManager(this.mContext));
        this.mAdapter = new MyTicketAdapter(R.layout.fq_item_list_lottery_my_ticket, this.isGetRecord);
        this.mRecyclerView.setAdapter(this.mAdapter);
        this.mAdapter.bindToRecyclerView(this.mRecyclerView);
        this.mAdapter.setEmptyView(new RecyclerIncomeEmptyView(this.mContext));
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void sendRequest(boolean z, boolean z2) {
        this.mSmartRefreshLayout.resetNoMoreData();
        ((MyTicketPresenter) this.mPresenter).getDataList(this.mStateView, this.selectDate, this.isGetRecord ? 1 : 2, this.pageNum, z, z2);
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void initListener() {
        super.initListener();
        this.mStateView.setOnRetryClickListener(new StateView.OnRetryClickListener() {
            /* class com.slzhibo.library.ui.activity.mylive.$$Lambda$MyTicketActivity$nh1B20nLlt8pXvAnqXxWnzR3MoY */

            @Override // com.slzhibo.library.ui.view.widget.StateView.OnRetryClickListener
            public final void onRetryClick() {
                MyTicketActivity.this.lambda$initListener$0$MyTicketActivity();
            }
        });
        this.tvGetRecord.setOnClickListener(new View.OnClickListener() {
            /* class com.slzhibo.library.ui.activity.mylive.$$Lambda$MyTicketActivity$nNLzMyKDWrRx8uXCXR1B90ShTPQ */

            public final void onClick(View view) {
                MyTicketActivity.this.lambda$initListener$1$MyTicketActivity(view);
            }
        });
        this.tvUseRecord.setOnClickListener(new View.OnClickListener() {
            /* class com.slzhibo.library.ui.activity.mylive.$$Lambda$MyTicketActivity$OG0x5_fkzYOMdztTebzcWHcC8JI */

            public final void onClick(View view) {
                MyTicketActivity.this.lambda$initListener$2$MyTicketActivity(view);
            }
        });
        this.tvCalendar.setOnClickListener(new View.OnClickListener() {
            /* class com.slzhibo.library.ui.activity.mylive.$$Lambda$MyTicketActivity$e0cvmU96kCYRmD0dz3U7953A5_I */

            public final void onClick(View view) {
                MyTicketActivity.this.lambda$initListener$3$MyTicketActivity(view);
            }
        });
        this.mSmartRefreshLayout.setOnRefreshLoadMoreListener(new OnRefreshLoadMoreListener() {
            /* class com.slzhibo.library.ui.activity.mylive.MyTicketActivity.AnonymousClass1 */

            @Override // com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.listener.OnRefreshListener
            public void onRefresh(@NonNull RefreshLayout refreshLayout) {
            }

            @Override // com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.listener.OnLoadMoreListener
            public void onLoadMore(@NonNull RefreshLayout refreshLayout) {
                MyTicketActivity myTicketActivity = MyTicketActivity.this;
                myTicketActivity.pageNum++;
                myTicketActivity.sendRequest(false, false);
            }
        });
    }

    public /* synthetic */ void lambda$initListener$0$MyTicketActivity() {
        sendRequest(true, true);
    }

    public /* synthetic */ void lambda$initListener$1$MyTicketActivity(View view) {
        initRecordStatus(true, false, true);
    }

    public /* synthetic */ void lambda$initListener$2$MyTicketActivity(View view) {
        initRecordStatus(false, false, true);
    }

    public /* synthetic */ void lambda$initListener$3$MyTicketActivity(View view) {
        TimePickerView timePickerView = this.pvTime;
        if (timePickerView != null) {
            timePickerView.show();
        }
    }

    @Override // com.slzhibo.library.ui.view.iview.IMyTicketView
    public void onDataListSuccess(List<MyTicketEntity> list, boolean z, boolean z2) {
        if (z2) {
            this.mAdapter.setNewData(list);
        } else {
            this.mAdapter.addData((Collection) list);
        }
        AppUtils.updateRefreshLayoutFinishStatus(this.mSmartRefreshLayout, z, z2);
    }

    @Override // com.slzhibo.library.ui.view.iview.IMyTicketView
    public void onDataListFail(boolean z) {
        if (!z) {
            this.mSmartRefreshLayout.finishLoadMore();
        }
    }

    private void initRecordStatus(boolean z, boolean z2, boolean z3) {
        this.pageNum = 1;
        this.isGetRecord = z;
        this.tvGetRecord.setSelected(z);
        this.tvUseRecord.setSelected(!z);
        this.mAdapter.setGetRecord(z);
        sendRequest(z2, z3);
    }

    private void initTimePickerView() {
        Calendar instance = Calendar.getInstance();
        Calendar instance2 = Calendar.getInstance();
        instance2.set(2017, 0, 1);
        Calendar instance3 = Calendar.getInstance();
        instance3.set(2030, 11, 1);
        TimePickerBuilder timePickerBuilder = new TimePickerBuilder(this.mContext, new OnTimeSelectListener() {
            /* class com.slzhibo.library.ui.activity.mylive.MyTicketActivity.AnonymousClass2 */

            @Override // com.slzhibo.library.ui.view.widget.pickView.interfaces.OnTimeSelectListener
            public void onTimeSelect(Date date, View view) {
                MyTicketActivity.this.tvCalendar.setText(DateUtils.dateToString(date, "yyyy年MM月dd日"));
                MyTicketActivity.this.selectDate = DateUtils.dateToString(date, "yyyy-MM-dd");
                MyTicketActivity myTicketActivity = MyTicketActivity.this;
                myTicketActivity.pageNum = 1;
                myTicketActivity.sendRequest(false, true);
            }
        });
        timePickerBuilder.setType(new boolean[]{true, true, true, false, false, false});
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

    private String getTimePickerTimeLabel(int i) {
        return AppUtils.getTimePickerTimeLabel(this.mContext, i);
    }

    @Override
    public void onResultError(int i) {
        
    }
}
