package com.slzhibo.library.ui.activity.home;

import android.annotation.SuppressLint;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
//import android.support.v4.content.ContextCompat;
//import android.support.v7.widget.DefaultItemAnimator;
//import android.support.v7.widget.LinearLayoutManager;
//import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
//import com.slzhibo.library.R$drawable;
//import com.slzhibo.library.R$id;
//import com.slzhibo.library.R$layout;
//import com.slzhibo.library.R$string;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.slzhibo.library.R;
import com.slzhibo.library.base.BaseActivity;
import com.slzhibo.library.model.AnchorEntity;
import com.slzhibo.library.model.UserEntity;
import com.slzhibo.library.model.event.AttentionEvent;
import com.slzhibo.library.model.event.BaseEvent;
import com.slzhibo.library.model.event.LiveTopAttentionEvent;
import com.slzhibo.library.ui.adapter.RankingAdapter;
import com.slzhibo.library.ui.interfaces.impl.SimpleUserCardCallback;
import com.slzhibo.library.ui.presenter.RankingPresenter;
import com.slzhibo.library.ui.view.dialog.NobilityOpenTipsDialog;
import com.slzhibo.library.ui.view.dialog.RankingAllDialog;
import com.slzhibo.library.ui.view.dialog.UserAchieveDialog;
import com.slzhibo.library.ui.view.dialog.UserNobilityAvatarDialog;
import com.slzhibo.library.ui.view.dialog.UserNormalAvatarDialog;
import com.slzhibo.library.ui.view.headview.RankingHeadView;
import com.slzhibo.library.ui.view.iview.IRankingView;
import com.slzhibo.library.ui.view.widget.LoadingView;
import com.slzhibo.library.ui.view.widget.StateView;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.SmartRefreshLayout;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshLayout;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.listener.OnRefreshListener;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.DBUtils;
import com.slzhibo.library.utils.LogEventUtils;
import com.slzhibo.library.utils.UserInfoManager;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import java.util.ArrayList;
import java.util.List;
import org.greenrobot.eventbus.EventBus;

public class RankingActivity extends BaseActivity<RankingPresenter> implements IRankingView {
    private int dayTagValue = 1;
    private LoadingView ivLoadingView;
    private SparseArray<List<AnchorEntity>> listMap = new SparseArray<>();
    private LinearLayout llContentBg;
    private LinearLayout llEmptyView;
    private RankingAdapter mAdapter;
    private RankingHeadView mHeadView;
    private RecyclerView mRecyclerView;
    private SmartRefreshLayout mSmartRefreshLayout;
    private RelativeLayout rlBottomTopBg;
    private int topTagValue = 4;
    private TextView tvCharmTop;
    private TextView tvDayTop;
    private TextView tvMonthTop;
    private TextView tvStrengthTop;
    private TextView tvWeekTop;

    @Override // com.slzhibo.library.base.BaseActivity
    public boolean isAutoRefreshDataEnable() {
        return true;
    }

    /* access modifiers changed from: protected */
    @Override // com.slzhibo.library.base.BaseActivity
    public RankingPresenter createPresenter() {
        return new RankingPresenter(this.mContext, this);
    }

    /* access modifiers changed from: protected */
    @Override // com.slzhibo.library.base.BaseActivity
    public int getLayoutId() {
        return R.layout.fq_activity_ranking;
    }

    /* access modifiers changed from: protected */
    @Override // com.slzhibo.library.base.BaseActivity
    public View injectStateView() {
        return findViewById(R.id.fl_content_view);
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void initView(Bundle bundle) {
        setActivityTitle(R.string.fq_home_top);
        this.tvDayTop = (TextView) findViewById(R.id.tv_day_top);
        this.tvMonthTop = (TextView) findViewById(R.id.tv_month_top);
        this.tvWeekTop = (TextView) findViewById(R.id.tv_all_top);
        this.tvCharmTop = (TextView) findViewById(R.id.tv_charm_top);
        this.tvStrengthTop = (TextView) findViewById(R.id.tv_strength_top);
        this.mRecyclerView = (RecyclerView) findViewById(R.id.recycler_view);
        this.llEmptyView = (LinearLayout) findViewById(R.id.ll_empty_view);
        this.ivLoadingView = (LoadingView) findViewById(R.id.iv_loading);
        this.llContentBg = (LinearLayout) findViewById(R.id.ll_content_bg);
        TextView textView = (TextView) findViewById(R.id.tv_bottom_top);
        this.mSmartRefreshLayout = (SmartRefreshLayout) findViewById(R.id.refreshLayout);
        this.rlBottomTopBg = (RelativeLayout) findViewById(R.id.rl_bottom_top_bg);
        textView.getPaint().setFlags(Paint.UNDERLINE_TEXT_FLAG);
        textView.getPaint().setAntiAlias(true);
        initAdapter();
        setTextViewDrawable(4);
        ((RankingPresenter) this.mPresenter).getRankConfig(this.ivLoadingView, this.llContentBg);
    }

    private void initAdapter() {
        ((DefaultItemAnimator) this.mRecyclerView.getItemAnimator()).setSupportsChangeAnimations(false);
        this.mHeadView = new RankingHeadView(this.mContext);
        this.mRecyclerView.setLayoutManager(new LinearLayoutManager(this.mContext));
        this.mAdapter = new RankingAdapter(R.layout.fq_item_list_live_top_new, 4);
        this.mRecyclerView.setAdapter(this.mAdapter);
        this.mAdapter.bindToRecyclerView(this.mRecyclerView);
        this.mAdapter.addHeaderView(this.mHeadView);
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void initListener() {
        super.initListener();
        this.tvCharmTop.setOnClickListener(new View.OnClickListener() {
            /* class com.slzhibo.library.ui.activity.home.$$Lambda$RankingActivity$hFX0_580KvAmybdfkcFfJ0tp7Iw */

            public final void onClick(View view) {
                RankingActivity.this.lambda$initListener$0$RankingActivity(view);
            }
        });
        this.tvStrengthTop.setOnClickListener(new View.OnClickListener() {
            /* class com.slzhibo.library.ui.activity.home.$$Lambda$RankingActivity$eKwcJK0ozRqlMaE6tsp9WDR3sI */

            public final void onClick(View view) {
                RankingActivity.this.lambda$initListener$1$RankingActivity(view);
            }
        });
        this.tvDayTop.setOnClickListener(new View.OnClickListener() {
            /* class com.slzhibo.library.ui.activity.home.$$Lambda$RankingActivity$u6cz91acwb9QBla5Pe76NTTsrzY */

            public final void onClick(View view) {
                RankingActivity.this.lambda$initListener$2$RankingActivity(view);
            }
        });
        this.tvMonthTop.setOnClickListener(new View.OnClickListener() {
            /* class com.slzhibo.library.ui.activity.home.$$Lambda$RankingActivity$M4amQYJZ7FFYZAkKAe65nrfyTE */

            public final void onClick(View view) {
                RankingActivity.this.lambda$initListener$3$RankingActivity(view);
            }
        });
        this.tvWeekTop.setOnClickListener(new View.OnClickListener() {
            /* class com.slzhibo.library.ui.activity.home.$$Lambda$RankingActivity$AWwSebMsfjHzef8yv9qXsUg8wo */

            public final void onClick(View view) {
                RankingActivity.this.lambda$initListener$4$RankingActivity(view);
            }
        });
        this.mSmartRefreshLayout.setOnRefreshListener(new OnRefreshListener() {
            /* class com.slzhibo.library.ui.activity.home.$$Lambda$RankingActivity$SFXlsLSrwDheAYb2ti783IcLn0 */

            @Override // com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.listener.OnRefreshListener
            public final void onRefresh(RefreshLayout refreshLayout) {
                RankingActivity.this.lambda$initListener$5$RankingActivity(refreshLayout);
            }
        });
        this.mStateView.setOnRetryClickListener(new StateView.OnRetryClickListener() {
            /* class com.slzhibo.library.ui.activity.home.$$Lambda$RankingActivity$sG4B0_FhH10voSQBGmqV4ndQsU */

            @Override // com.slzhibo.library.ui.view.widget.StateView.OnRetryClickListener
            public final void onRetryClick() {
                RankingActivity.this.lambda$initListener$6$RankingActivity();
            }
        });
        this.mAdapter.setOnItemChildClickListener(new BaseQuickAdapter.OnItemChildClickListener() {
            /* class com.slzhibo.library.ui.activity.home.$$Lambda$RankingActivity$oV0IOCnk7VNcZYk7NyP88Uy3lXU */

            @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemChildClickListener
            public final void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                RankingActivity.this.lambda$initListener$7$RankingActivity(baseQuickAdapter, view, i);
            }
        });
        this.mAdapter.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() {
            /* class com.slzhibo.library.ui.activity.home.$$Lambda$RankingActivity$0pQU7zgtaW8UwbR6GGEPH4FHD4 */

            @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                RankingActivity.this.lambda$initListener$8$RankingActivity(baseQuickAdapter, view, i);
            }
        });
        this.mHeadView.setOnUserCardCallback(new SimpleUserCardCallback() {
            /* class com.slzhibo.library.ui.activity.home.RankingActivity.AnonymousClass1 */

            @Override // com.slzhibo.library.ui.interfaces.impl.SimpleUserCardCallback, com.slzhibo.library.ui.interfaces.OnUserCardCallback
            public void onAnchorItemClickListener(AnchorEntity anchorEntity) {
                if (anchorEntity != null) {
                    if (RankingActivity.this.topTagValue == 5) {
                        RankingActivity.this.showUserCard(anchorEntity);
                    } else {
                        RankingActivity.this.toLiveActivity(anchorEntity);
                    }
                }
            }

            @Override // com.slzhibo.library.ui.interfaces.impl.SimpleUserCardCallback, com.slzhibo.library.ui.interfaces.OnUserCardCallback
            public void onAttentionAnchorListener(View view, AnchorEntity anchorEntity) {
                if (AppUtils.isAttentionUser(( RankingActivity.this).mContext, anchorEntity.userId) && RankingActivity.this.topTagValue != 5) {
                    RankingActivity.this.attentionAnchor(anchorEntity, view);
                }
            }
        });
        findViewById(R.id.tv_bottom_top).setOnClickListener(new View.OnClickListener() {
            /* class com.slzhibo.library.ui.activity.home.$$Lambda$RankingActivity$lt8CfPP_UlBzFkaxRNuGJN2yHqs */

            public final void onClick(View view) {
                RankingActivity.this.lambda$initListener$9$RankingActivity(view);
            }
        });
    }

    public /* synthetic */ void lambda$initListener$0$RankingActivity(View view) {
        setTextViewDrawable(4);
        this.mAdapter.setType(4);
        sendRequest(true, false);
    }

    public /* synthetic */ void lambda$initListener$1$RankingActivity(View view) {
        setTextViewDrawable(5);
        this.mAdapter.setType(5);
        sendRequest(true, false);
    }

    public /* synthetic */ void lambda$initListener$2$RankingActivity(View view) {
        hideTopTagView(1, true, false);
    }

    public /* synthetic */ void lambda$initListener$3$RankingActivity(View view) {
        hideTopTagView(2, true, false);
    }

    public /* synthetic */ void lambda$initListener$4$RankingActivity(View view) {
        hideTopTagView(3, true, false);
    }

    public /* synthetic */ void lambda$initListener$5$RankingActivity(RefreshLayout refreshLayout) {
        removeData();
        sendRequest(false, false);
        this.mSmartRefreshLayout.finishRefresh();
    }

    public /* synthetic */ void lambda$initListener$6$RankingActivity() {
        this.listMap.clear();
        sendRequest(true, false);
    }

    public /* synthetic */ void lambda$initListener$7$RankingActivity(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        AnchorEntity anchorEntity;
        if (view.getId() == R.id.tv_attention && (anchorEntity = (AnchorEntity) baseQuickAdapter.getItem(i)) != null && AppUtils.isAttentionUser(this.mContext, anchorEntity.userId)) {
            attentionAnchor(anchorEntity, view);
        }
    }

    public /* synthetic */ void lambda$initListener$8$RankingActivity(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        AnchorEntity anchorEntity = (AnchorEntity) baseQuickAdapter.getItem(i);
        if (this.topTagValue == 5) {
            showUserCard(anchorEntity);
        } else if (anchorEntity != null) {
            toLiveActivity(anchorEntity);
        }
    }

    public /* synthetic */ void lambda$initListener$9$RankingActivity(View view) {
        RankingAllDialog.newInstance(this.topTagValue, new SimpleUserCardCallback() {
            /* class com.slzhibo.library.ui.activity.home.RankingActivity.AnonymousClass2 */

            @Override // com.slzhibo.library.ui.interfaces.impl.SimpleUserCardCallback, com.slzhibo.library.ui.interfaces.OnUserCardCallback
            public void onAnchorItemClickListener(AnchorEntity anchorEntity) {
                if (anchorEntity != null) {
                    if (RankingActivity.this.topTagValue == 5) {
                        RankingActivity.this.showUserCard(anchorEntity);
                    } else {
                        RankingActivity.this.toLiveActivity(anchorEntity);
                    }
                }
            }

            @Override // com.slzhibo.library.ui.interfaces.impl.SimpleUserCardCallback, com.slzhibo.library.ui.interfaces.OnUserCardCallback
            public void onAttentionAnchorListener(View view, AnchorEntity anchorEntity) {
                if (AppUtils.isAttentionUser(( RankingActivity.this).mContext, anchorEntity.userId) && RankingActivity.this.topTagValue != 5) {
                    RankingActivity.this.attentionAnchor(anchorEntity, view);
                }
            }
        }).show(getSupportFragmentManager());
    }

    private void hideTopTagView(int i, boolean z, boolean z2) {
        this.dayTagValue = i;
        boolean z3 = false;
        this.tvDayTop.setSelected(i == 1);
        this.tvMonthTop.setSelected(i == 2);
        TextView textView = this.tvWeekTop;
        if (i == 3) {
            z3 = true;
        }
        textView.setSelected(z3);
        setTagTextViewDrawable(i);
        sendRequest(z, z2);
    }

    private void setTagTextViewDrawable(int i) {
        Drawable drawable = ContextCompat.getDrawable(this.mContext, R.drawable.fq_shape_top_tag_red_divider);
        this.tvDayTop.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, i == 1 ? drawable : null);
        this.tvMonthTop.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, i == 2 ? drawable : null);
        TextView textView = this.tvWeekTop;
        if (i != 3) {
            drawable = null;
        }
        textView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, drawable);
    }

    private void sendRequest(boolean z, boolean z2) {
        boolean z3 = z && !z2;
        if (this.topTagValue == 4) {
            List<AnchorEntity> charmDataList = getCharmDataList(this.dayTagValue);
            if (charmDataList != null) {
                initDataList(charmDataList);
                return;
            }
            RankingPresenter t = this.mPresenter;
            if (t != null) {
                ((RankingPresenter) t).getCharmTopList(this.mStateView, getDateType(), this.dayTagValue, z3, z2);
                return;
            }
            return;
        }
        List<AnchorEntity> strengthDataList = getStrengthDataList(this.dayTagValue);
        if (strengthDataList != null) {
            initDataList(strengthDataList);
            return;
        }
        RankingPresenter t2 = this.mPresenter;
        if (t2 != null) {
            ((RankingPresenter) t2).getStrengthTopList(this.mStateView, getDateType(), this.dayTagValue, z3, z2);
        }
    }

    private void setTextViewDrawable(int i) {
        this.topTagValue = i;
        boolean z = true;
        this.tvCharmTop.setSelected(i == 4);
        TextView textView = this.tvStrengthTop;
        if (i != 5) {
            z = false;
        }
        textView.setSelected(z);
    }

    private String getDateType() {
        int i = this.dayTagValue;
        if (i == 1) {
            return ConstantUtils.TOP_DAY;
        }
        if (i != 2) {
            return i != 3 ? ConstantUtils.TOP_DAY : ConstantUtils.TOP_WEEK;
        }
        return ConstantUtils.TOP_MONTH;
    }

    @Override // com.slzhibo.library.base.BaseView
    public void onResultError(int i) {
        showContentView();
    }

    @Override // com.slzhibo.library.ui.view.iview.IRankingView
    public void onCharmTopListSuccess(List<AnchorEntity> list, int i, boolean z) {
        if (z) {
            showContentView();
        }
        if (list != null) {
            putCharmDataList(list, i);
            initDataList(list);
        }
    }

    @Override // com.slzhibo.library.ui.view.iview.IRankingView
    public void onStrengthTopListSuccess(List<AnchorEntity> list, int i, boolean z) {
        if (z) {
            showContentView();
        }
        if (list != null) {
            putStrengthDataList(list, i);
            initDataList(list);
        }
    }

    @Override // com.slzhibo.library.ui.view.iview.IRankingView
    public void onAttentionSuccess() {
        EventBus.getDefault().postSticky(new AttentionEvent());
    }

    @Override // com.slzhibo.library.ui.view.iview.IRankingView
    public void onRankConfigSuccess(List<String> list) {
        if (list == null || list.isEmpty()) {
            this.tvDayTop.setVisibility(View.VISIBLE);
            this.tvWeekTop.setVisibility(View.VISIBLE);
            this.tvMonthTop.setVisibility(View.VISIBLE);
            hideTopTagView(1, false, true);
            return;
        }
        for (String str : list) {
            char c = 65535;
            switch (str.hashCode()) {
                case 96673:
                    if (str.equals("all")) {
                        c = 3;
                        break;
                    }
                    break;
                case 99228:
                    if (str.equals(ConstantUtils.TOP_DAY)) {
                        c = 0;
                        break;
                    }
                    break;
                case 3645428:
                    if (str.equals(ConstantUtils.TOP_WEEK)) {
                        c = 1;
                        break;
                    }
                    break;
                case 104080000:
                    if (str.equals(ConstantUtils.TOP_MONTH)) {
                        c = 2;
                        break;
                    }
                    break;
            }
            if (c == 0) {
                this.tvDayTop.setVisibility(View.VISIBLE);
            } else if (c == 1) {
                this.tvWeekTop.setVisibility(View.VISIBLE);
            } else if (c == 2) {
                this.tvMonthTop.setVisibility(View.VISIBLE);
            } else if (c == 3) {
                this.rlBottomTopBg.setVisibility(View.VISIBLE);
            }
        }
        hideTopTagView(formatTopValue(list), false, true);
    }

    @Override // com.slzhibo.library.ui.view.iview.IRankingView
    public void onRankConfigFail() {
        this.tvDayTop.setVisibility(View.VISIBLE);
        this.tvWeekTop.setVisibility(View.VISIBLE);
        this.tvMonthTop.setVisibility(View.VISIBLE);
        hideTopTagView(1, false, true);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:17:0x0044, code lost:
        if (r7.equals(com.slzhibo.library.utils.ConstantUtils.TOP_DAY) != false) goto L_0x0048;
     */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x004a  */
    private int formatTopValue(List<String> list) {
        if (list != null && !list.isEmpty()) {
            char c = 0;
            String str = list.get(0);
            int hashCode = str.hashCode();
            if (hashCode != 99228) {
                if (hashCode != 3645428) {
                    if (hashCode == 104080000 && str.equals(ConstantUtils.TOP_MONTH)) {
                        c = 2;
                        if (c != 0) {
                            if (c == 1) {
                                return 3;
                            }
                            if (c != 2) {
                                return 1;
                            }
                            return 2;
                        }
                    }
                } else if (str.equals(ConstantUtils.TOP_WEEK)) {
                    c = 1;
                    if (c != 0) {
                    }
                }
            }
            c = 65535;
            if (c != 0) {
            }
        }
        return 1;
    }

    @SuppressLint("WrongConstant")
    private void initDataList(List<AnchorEntity> list) {
        if (list != null) {
            this.mHeadView.initData(list, this.topTagValue);
            if (list.size() >= 1) {
                this.mAdapter.setNewData(list.subList(1, list.size()));
            }
            int i = 0;
            this.llEmptyView.setVisibility(list.size() == 0 ? View.VISIBLE : View.INVISIBLE);
            RecyclerView recyclerView = this.mRecyclerView;
            if (list.size() == 0) {
                i = 4;
            }
            recyclerView.setVisibility(i);
        }
    }

    private void putCharmDataList(List<AnchorEntity> list, int i) {
        if (i == 1) {
            this.listMap.put(11, list);
        } else if (i == 2) {
            this.listMap.put(12, list);
        } else if (i == 3) {
            this.listMap.put(13, list);
        }
    }

    private void putStrengthDataList(List<AnchorEntity> list, int i) {
        if (i == 1) {
            this.listMap.put(21, list);
        } else if (i == 2) {
            this.listMap.put(22, list);
        } else if (i == 3) {
            this.listMap.put(23, list);
        }
    }

    private List<AnchorEntity> getCharmDataList(int i) {
        if (i == 1) {
            return this.listMap.get(11);
        }
        if (i == 2) {
            return this.listMap.get(12);
        }
        if (i != 3) {
            return new ArrayList();
        }
        return this.listMap.get(13);
    }

    private List<AnchorEntity> getStrengthDataList(int i) {
        if (i == 1) {
            return this.listMap.get(21);
        }
        if (i == 2) {
            return this.listMap.get(22);
        }
        if (i != 3) {
            return new ArrayList();
        }
        return this.listMap.get(23);
    }

    private void removeData() {
        if (this.topTagValue == 4) {
            int i = this.dayTagValue;
            if (i == 1) {
                this.listMap.remove(11);
            } else if (i == 2) {
                this.listMap.remove(12);
            } else if (i == 3) {
                this.listMap.remove(13);
            }
        } else {
            int i2 = this.dayTagValue;
            if (i2 == 1) {
                this.listMap.remove(21);
            } else if (i2 == 2) {
                this.listMap.remove(22);
            } else if (i2 == 3) {
                this.listMap.remove(23);
            }
        }
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void onEventMainThreadSticky(BaseEvent baseEvent) {
        super.onEventMainThreadSticky(baseEvent);
        if (baseEvent instanceof LiveTopAttentionEvent) {
            removeData();
            sendRequest(false, false);
        }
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

    @Override // com.slzhibo.library.base.BaseActivity
    public void onAutoRefreshData() {
        super.onAutoRefreshData();
        removeData();
        sendRequest(false, false);
    }

    private void showContentView() {
        this.ivLoadingView.setVisibility(View.INVISIBLE);
        this.llContentBg.setVisibility(View.VISIBLE);
        this.ivLoadingView.stopLoading();
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void attentionAnchor(AnchorEntity anchorEntity, View view) {
        boolean z = !AppUtils.isAttentionAnchor(anchorEntity.userId) ? 1 : 0;
        showToast(z ? R.string.fq_text_attention_success : R.string.fq_text_attention_cancel_success);
        view.setSelected(z);
        DBUtils.attentionAnchor(anchorEntity.userId, z);
        ((RankingPresenter) this.mPresenter).attentionAnchor(anchorEntity.userId, z ? 1 : 0);
        LogEventUtils.uploadFollow(anchorEntity.openId, anchorEntity.appId, getString(R.string.fq_home_hot), anchorEntity.expGrade, anchorEntity.name, getString(R.string.fq_live_enter_source_ranking), z, anchorEntity.liveId);
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void showUserCard(AnchorEntity anchorEntity) {
        if (anchorEntity.isRankHideBoolean() && !TextUtils.equals(anchorEntity.userId, UserInfoManager.getInstance().getUserId())) {
            NobilityOpenTipsDialog.newInstance(13, new View.OnClickListener() {
                /* class com.slzhibo.library.ui.activity.home.$$Lambda$RankingActivity$wcUnQA1PA0VVdMzo4IhqF8ZwTWU */

                public final void onClick(View view) {
                    RankingActivity.this.lambda$showUserCard$10$RankingActivity(view);
                }
            }).show(getSupportFragmentManager());
        } else if (AppUtils.isNobilityUser(anchorEntity.nobilityType)) {
            UserNobilityAvatarDialog.newInstance(anchorEntity, 2, false, false, false, new SimpleUserCardCallback() {
                /* class com.slzhibo.library.ui.activity.home.RankingActivity.AnonymousClass3 */

                @Override // com.slzhibo.library.ui.interfaces.impl.SimpleUserCardCallback, com.slzhibo.library.ui.interfaces.OnUserCardCallback
                public void onClickNobilityListener(View view) {
                    AppUtils.toNobilityOpenActivity(( RankingActivity.this).mContext, null);
                }

                @Override // com.slzhibo.library.ui.interfaces.impl.SimpleUserCardCallback, com.slzhibo.library.ui.interfaces.OnUserCardCallback
                public void onUserAchieveListener(UserEntity userEntity, String str) {
                    super.onUserAchieveListener(userEntity, str);
                    UserAchieveDialog.newInstance(userEntity, str).show(RankingActivity.this.getSupportFragmentManager());
                }
            }).show(getSupportFragmentManager());
        } else {
            UserNormalAvatarDialog.newInstance(anchorEntity, 2, false, false, false, new SimpleUserCardCallback() {
                /* class com.slzhibo.library.ui.activity.home.RankingActivity.AnonymousClass4 */

                @Override // com.slzhibo.library.ui.interfaces.impl.SimpleUserCardCallback, com.slzhibo.library.ui.interfaces.OnUserCardCallback
                public void onUserAchieveListener(UserEntity userEntity, String str) {
                    super.onUserAchieveListener(userEntity, str);
                    UserAchieveDialog.newInstance(userEntity, str).show(RankingActivity.this.getSupportFragmentManager());
                }

                @Override // com.slzhibo.library.ui.interfaces.impl.SimpleUserCardCallback, com.slzhibo.library.ui.interfaces.OnUserCardCallback
                public void onGiftWallClickListener(AnchorEntity anchorEntity) {
                    super.onGiftWallClickListener(anchorEntity);
                }
            }).show(getSupportFragmentManager());
        }
    }

    public /* synthetic */ void lambda$showUserCard$10$RankingActivity(View view) {
        AppUtils.toNobilityOpenActivity(this.mContext, null);
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void toLiveActivity(AnchorEntity anchorEntity) {
        AppUtils.startSLLiveActivity(this.mContext, AppUtils.formatLiveEntity(anchorEntity), "2", getString(R.string.fq_live_enter_source_ranking));
    }
}
