package com.slzhibo.library.ui.activity.mylive;

import android.graphics.drawable.Drawable;
import android.os.Bundle;
//import android.support.v7.widget.DefaultItemAnimator;
//import android.support.v7.widget.LinearLayoutManager;
//import android.support.v7.widget.RecyclerView;
import android.util.SparseArray;
import android.view.View;
import android.widget.TextView;

import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.slzhibo.library.R;
import com.slzhibo.library.R.drawable;
import com.slzhibo.library.R.id;
import com.slzhibo.library.R.layout;
import com.slzhibo.library.R.string;
import com.slzhibo.library.base.BaseActivity;
import com.slzhibo.library.model.AnchorEntity;
import com.slzhibo.library.ui.adapter.DedicateTopAdapter;
import com.slzhibo.library.ui.presenter.DedicateTopPresenter;
import com.slzhibo.library.ui.view.emptyview.RecyclerIncomeEmptyView;
import com.slzhibo.library.ui.view.iview.IDedicateTopView;
import com.slzhibo.library.ui.view.widget.StateView;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.SmartRefreshLayout;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshLayout;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.listener.OnRefreshListener;
import com.slzhibo.library.utils.ConstantUtils;
import java.util.ArrayList;
import java.util.List;

public class DedicateTopActivity extends BaseActivity<DedicateTopPresenter> implements IDedicateTopView {
    private int dayTagValue = 1;
    private SparseArray<List<AnchorEntity>> listMap = new SparseArray<>();
    private DedicateTopAdapter mAdapter;
    private RecyclerView mRecyclerView;
    private SmartRefreshLayout mSmartRefreshLayout;
    private TextView tvAllTop;
    private TextView tvDayTop;
    private TextView tvMonthTop;
    private TextView tvWeekTop;

    @Override // com.slzhibo.library.base.BaseActivity
    public boolean isAutoRefreshDataEnable() {
        return true;
    }

    /* access modifiers changed from: protected */
    @Override // com.slzhibo.library.base.BaseActivity
    public DedicateTopPresenter createPresenter() {
        return new DedicateTopPresenter(this.mContext, this);
    }

    /* access modifiers changed from: protected */
    @Override // com.slzhibo.library.base.BaseActivity
    public int getLayoutId() {
        return R.layout.fq_activity_dedicate_top;
    }

    /* access modifiers changed from: protected */
    @Override // com.slzhibo.library.base.BaseActivity
    public View injectStateView() {
        return findViewById(R.id.fl_content_view);
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void initView(Bundle bundle) {
        setActivityTitle(R.string.fq_my_live_dedicate);
        this.tvDayTop = (TextView) findViewById(R.id.tv_day_top);
        this.tvWeekTop = (TextView) findViewById(R.id.tv_week_top);
        this.tvMonthTop = (TextView) findViewById(R.id.tv_month_top);
        this.tvAllTop = (TextView) findViewById(R.id.tv_all_top);
        this.mRecyclerView = (RecyclerView) findViewById(R.id.recycler_view);
        this.mSmartRefreshLayout = (SmartRefreshLayout) findViewById(R.id.refreshLayout);
        initAdapter();
        hideTopTagView(1, true, true);
    }

    private void initAdapter() {
        ((DefaultItemAnimator) this.mRecyclerView.getItemAnimator()).setSupportsChangeAnimations(false);
        this.mRecyclerView.setLayoutManager(new LinearLayoutManager(this.mContext));
        this.mAdapter = new DedicateTopAdapter(R.layout.fq_item_list_dedicate_top);
        this.mRecyclerView.setAdapter(this.mAdapter);
        this.mAdapter.bindToRecyclerView(this.mRecyclerView);
        this.mAdapter.setEmptyView(new RecyclerIncomeEmptyView(this.mContext, 33));
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void initListener() {
        super.initListener();
        this.tvDayTop.setOnClickListener(new View.OnClickListener() {
            /* class com.slzhibo.library.ui.activity.mylive.$$Lambda$DedicateTopActivity$PteHjTskdAN8qFc0JfKYSLB9ASk */

            public final void onClick(View view) {
                DedicateTopActivity.this.lambda$initListener$0$DedicateTopActivity(view);
            }
        });
        this.tvMonthTop.setOnClickListener(new View.OnClickListener() {
            /* class com.slzhibo.library.ui.activity.mylive.$$Lambda$DedicateTopActivity$hu9BTC6euxQuvsx6vPd04XLq0 */

            public final void onClick(View view) {
                DedicateTopActivity.this.lambda$initListener$1$DedicateTopActivity(view);
            }
        });
        this.tvWeekTop.setOnClickListener(new View.OnClickListener() {
            /* class com.slzhibo.library.ui.activity.mylive.$$Lambda$DedicateTopActivity$CeI3sYvYU3nmzRRUStiJxNcvu4U */

            public final void onClick(View view) {
                DedicateTopActivity.this.lambda$initListener$2$DedicateTopActivity(view);
            }
        });
        this.tvAllTop.setOnClickListener(new View.OnClickListener() {
            /* class com.slzhibo.library.ui.activity.mylive.$$Lambda$DedicateTopActivity$dhfQ62Kjdk79OWs9yby8HYFA5Y */

            public final void onClick(View view) {
                DedicateTopActivity.this.lambda$initListener$3$DedicateTopActivity(view);
            }
        });
        this.mStateView.setOnRetryClickListener(new StateView.OnRetryClickListener() {
            /* class com.slzhibo.library.ui.activity.mylive.$$Lambda$DedicateTopActivity$FvXAdPbWWj8lXETscCeUiAh6HjM */

            @Override // com.slzhibo.library.ui.view.widget.StateView.OnRetryClickListener
            public final void onRetryClick() {
                DedicateTopActivity.this.lambda$initListener$4$DedicateTopActivity();
            }
        });
        this.mSmartRefreshLayout.setOnRefreshListener(new OnRefreshListener() {
            /* class com.slzhibo.library.ui.activity.mylive.$$Lambda$DedicateTopActivity$wQqtQOLc1Yv1dDY5zcoV68x01s */

            @Override // com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.listener.OnRefreshListener
            public final void onRefresh(RefreshLayout refreshLayout) {
                DedicateTopActivity.this.lambda$initListener$5$DedicateTopActivity(refreshLayout);
            }
        });
    }

    public /* synthetic */ void lambda$initListener$0$DedicateTopActivity(View view) {
        hideTopTagView(1, true, true);
    }

    public /* synthetic */ void lambda$initListener$1$DedicateTopActivity(View view) {
        hideTopTagView(4, true, true);
    }

    public /* synthetic */ void lambda$initListener$2$DedicateTopActivity(View view) {
        hideTopTagView(3, true, true);
    }

    public /* synthetic */ void lambda$initListener$3$DedicateTopActivity(View view) {
        hideTopTagView(2, true, true);
    }

    public /* synthetic */ void lambda$initListener$4$DedicateTopActivity() {
        this.listMap.clear();
        this.pageNum = 1;
        sendRequest(true, true);
    }

    public /* synthetic */ void lambda$initListener$5$DedicateTopActivity(RefreshLayout refreshLayout) {
        removeData();
        this.pageNum = 1;
        sendRequest(false, true);
        this.mSmartRefreshLayout.finishRefresh();
    }

    private void hideTopTagView(int i, boolean z, boolean z2) {
        this.dayTagValue = i;
        boolean z3 = false;
        this.tvDayTop.setSelected(i == 1);
        this.tvWeekTop.setSelected(i == 3);
        this.tvMonthTop.setSelected(i == 4);
        TextView textView = this.tvAllTop;
        if (i == 2) {
            z3 = true;
        }
        textView.setSelected(z3);
        setTextViewDrawable(i);
        sendRequest(z, z2);
    }

    private void setTextViewDrawable(int i) {
        Drawable drawable = getResources().getDrawable(R.drawable.fq_shape_top_tag_red_divider);
        this.tvDayTop.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, i == 1 ? drawable : null);
        this.tvMonthTop.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, i == 4 ? drawable : null);
        this.tvWeekTop.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, i == 3 ? drawable : null);
        TextView textView = this.tvAllTop;
        if (i != 2) {
            drawable = null;
        }
        textView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, drawable);
    }

    private void sendRequest(boolean z, boolean z2) {
        List<AnchorEntity> charmDataList = getCharmDataList(this.dayTagValue);
        if (charmDataList != null) {
            this.mAdapter.setNewData(charmDataList);
        } else {
            ((DedicateTopPresenter) this.mPresenter).getDataList(this.mStateView, getDateType(), this.pageNum, z, z2);
        }
    }

    private String getDateType() {
        int i = this.dayTagValue;
        if (i == 1) {
            return ConstantUtils.TOP_DAY;
        }
        if (i == 2) {
            return "all";
        }
        if (i != 3) {
            return i != 4 ? ConstantUtils.TOP_DAY : ConstantUtils.TOP_MONTH;
        }
        return ConstantUtils.TOP_WEEK;
    }

    @Override // com.slzhibo.library.ui.view.iview.IDedicateTopView
    public void onDataListSuccess(List<AnchorEntity> list, boolean z, boolean z2) {
        putCharmDataList(list, this.dayTagValue);
        this.mAdapter.setNewData(list);
    }

    private void putCharmDataList(List<AnchorEntity> list, int i) {
        if (this.listMap == null) {
            this.listMap = new SparseArray<>();
        }
        if (i == 1) {
            this.listMap.put(11, formatList(list));
        } else if (i == 2) {
            this.listMap.put(13, formatList(list));
        } else if (i == 3) {
            this.listMap.put(12, formatList(list));
        } else if (i == 4) {
            this.listMap.put(14, formatList(list));
        }
    }

    private List<AnchorEntity> formatList(List<AnchorEntity> list) {
        if (list == null) {
            return new ArrayList();
        }
        return list.isEmpty() ? new ArrayList() : list;
    }

    private List<AnchorEntity> getCharmDataList(int i) {
        SparseArray<List<AnchorEntity>> sparseArray = this.listMap;
        if (sparseArray == null) {
            return null;
        }
        if (i == 1) {
            return sparseArray.get(11);
        }
        if (i == 2) {
            return sparseArray.get(13);
        }
        if (i == 3) {
            return sparseArray.get(12);
        }
        if (i != 4) {
            return new ArrayList();
        }
        return sparseArray.get(14);
    }

    private void removeData() {
        SparseArray<List<AnchorEntity>> sparseArray = this.listMap;
        if (sparseArray != null) {
            int i = this.dayTagValue;
            if (i == 1) {
                sparseArray.remove(11);
            } else if (i == 2) {
                sparseArray.remove(13);
            } else if (i == 3) {
                sparseArray.remove(12);
            } else if (i == 4) {
                sparseArray.remove(14);
            }
        }
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void onAutoRefreshData() {
        super.onAutoRefreshData();
        removeData();
        this.pageNum = 1;
        sendRequest(false, true);
    }

    @Override // com.slzhibo.library.utils.rxlifecycle2.components.support.RxAppCompatActivity, com.slzhibo.library.base.BaseActivity, android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity
    public void onDestroy() {
        super.onDestroy();
        SparseArray<List<AnchorEntity>> sparseArray = this.listMap;
        if (sparseArray != null) {
            sparseArray.clear();
            this.listMap = null;
        }
    }

    @Override
    public void onResultError(int i) {

    }
}
