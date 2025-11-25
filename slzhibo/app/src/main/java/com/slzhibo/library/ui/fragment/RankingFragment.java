package com.slzhibo.library.ui.fragment;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.slzhibo.library.R;
import com.slzhibo.library.base.BaseFragment;
import com.slzhibo.library.model.AnchorEntity;
import com.slzhibo.library.model.event.AttentionEvent;
import com.slzhibo.library.ui.adapter.RankingAdapter;
import com.slzhibo.library.ui.interfaces.impl.SimpleUserCardCallback;
import com.slzhibo.library.ui.presenter.RankingFragmentPresenter;
import com.slzhibo.library.ui.view.dialog.RankingAllDialog;
import com.slzhibo.library.ui.view.emptyview.RecyclerIncomeEmptyView;
import com.slzhibo.library.ui.view.headview.RankingHeadView;
import com.slzhibo.library.ui.view.iview.IRankingFragmentView;
import com.slzhibo.library.ui.view.widget.StateView;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.SmartRefreshLayout;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshLayout;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.listener.OnRefreshListener;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.DBUtils;
import com.slzhibo.library.utils.LogEventUtils;
import com.slzhibo.library.utils.ShowUserCardManager;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import java.util.ArrayList;
import java.util.List;
import org.greenrobot.eventbus.EventBus;

/* loaded from: classes10.dex */
public class RankingFragment extends BaseFragment<RankingFragmentPresenter> implements IRankingFragmentView {
    private boolean isShowAllRanking;
    private RankingAdapter mAdapter;
    private RankingHeadView mHeadView;
    private RecyclerView mRecyclerView;
    private SmartRefreshLayout mSmartRefreshLayout;
    private String rankingName;
    private int rankingType;
    private RelativeLayout rlBottomTopBg;
    private ShowUserCardManager showUserCardManager;
    private TextView tvBottomAllTop;

    @Override // com.slzhibo.library.base.BaseFragment
    public boolean isLazyLoad() {
        return true;
    }

    @Override // com.slzhibo.library.ui.view.iview.IRankingFragmentView
    public void onDataListFail(boolean z) {
    }

    @Override // com.slzhibo.library.base.BaseView
    public void onResultError(int i) {
    }

    public static RankingFragment newInstance(int i, String str, boolean z) {
        Bundle bundle = new Bundle();
        RankingFragment rankingFragment = new RankingFragment();
        bundle.putInt(ConstantUtils.RESULT_ID, i);
        bundle.putString(ConstantUtils.RESULT_ITEM, str);
        bundle.putBoolean(ConstantUtils.RESULT_FLAG, z);
        rankingFragment.setArguments(bundle);
        return rankingFragment;
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public void getBundle(Bundle bundle) {
        super.getBundle(bundle);
        this.rankingType = bundle.getInt(ConstantUtils.RESULT_ID, 4);
        this.rankingName = bundle.getString(ConstantUtils.RESULT_ITEM);
        this.isShowAllRanking = bundle.getBoolean(ConstantUtils.RESULT_FLAG, false);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.slzhibo.library.base.BaseFragment
    public RankingFragmentPresenter createPresenter() {
        return new RankingFragmentPresenter(this.mContext, this);
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public int getLayoutId() {
        return R.layout.fq_fragment_ranking;
    }

    @Override // com.slzhibo.library.base.BaseFragment
    protected View injectStateView(View view) {
        return view.findViewById(R.id.fl_content_view);
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public void initView(View view, @Nullable Bundle bundle) {
        this.mRecyclerView = (RecyclerView) view.findViewById(R.id.recycler_view);
        this.mSmartRefreshLayout = (SmartRefreshLayout) view.findViewById(R.id.refreshLayout);
        this.rlBottomTopBg = (RelativeLayout) view.findViewById(R.id.rl_bottom_top_bg);
        this.tvBottomAllTop = (TextView) view.findViewById(R.id.tv_bottom_top);
        this.tvBottomAllTop.getPaint().setFlags(8);
        this.tvBottomAllTop.getPaint().setAntiAlias(true);
        initAdapter();
        this.rlBottomTopBg.setVisibility(this.isShowAllRanking ? 0 : 4);
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public void onLazyLoad() {
        sendRequest(true);
    }

    private void sendRequest(boolean z) {
        if (this.rankingType == 4) {
            ((RankingFragmentPresenter) this.mPresenter).getCharmTopList(this.mStateView, this.rankingName, z, true);
        } else {
            ((RankingFragmentPresenter) this.mPresenter).getStrengthTopList(this.mStateView, this.rankingName, z, true);
        }
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public void initListener(View view) {
        super.initListener(view);
        this.mStateView.setOnRetryClickListener(new StateView.OnRetryClickListener() { // from class: com.slzhibo.library.ui.fragment.-$$Lambda$RankingFragment$NGK9SeOSyHiOF6jy9XdpFkIjNDc
            @Override // com.slzhibo.library.ui.view.widget.StateView.OnRetryClickListener
            public final void onRetryClick() {
                RankingFragment.this.lambda$initListener$0$RankingFragment();
            }
        });
        this.mSmartRefreshLayout.setOnRefreshListener(new OnRefreshListener() { // from class: com.slzhibo.library.ui.fragment.-$$Lambda$RankingFragment$-OSxv-7zKlvAMPyk4x3LOgOc90o
            @Override // com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.listener.OnRefreshListener
            public final void onRefresh(RefreshLayout refreshLayout) {
                RankingFragment.this.lambda$initListener$1$RankingFragment(refreshLayout);
            }
        });
        this.mAdapter.setOnItemChildClickListener(new BaseQuickAdapter.OnItemChildClickListener() { // from class: com.slzhibo.library.ui.fragment.-$$Lambda$RankingFragment$643FEfrXBMZIzedvrOcO3oQFnlc
            @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemChildClickListener
            public final void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view2, int i) {
                RankingFragment.this.lambda$initListener$2$RankingFragment(baseQuickAdapter, view2, i);
            }
        });
        this.mAdapter.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.slzhibo.library.ui.fragment.-$$Lambda$RankingFragment$Z6ctSjNkkNvwvCOtxLXiHFRhU2s
            @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view2, int i) {
                RankingFragment.this.lambda$initListener$3$RankingFragment(baseQuickAdapter, view2, i);
            }
        });
        this.mHeadView.setOnUserCardCallback(new SimpleUserCardCallback() { // from class: com.slzhibo.library.ui.fragment.RankingFragment.1
            @Override // com.slzhibo.library.ui.interfaces.impl.SimpleUserCardCallback, com.slzhibo.library.ui.interfaces.OnUserCardCallback
            public void onAnchorItemClickListener(AnchorEntity anchorEntity) {
                if (anchorEntity != null) {
                    if (RankingFragment.this.rankingType == 5) {
                        RankingFragment.this.showUserCard(anchorEntity);
                    } else {
                        RankingFragment.this.toLiveActivity(anchorEntity);
                    }
                }
            }

            @Override // com.slzhibo.library.ui.interfaces.impl.SimpleUserCardCallback, com.slzhibo.library.ui.interfaces.OnUserCardCallback
            public void onAttentionAnchorListener(View view2, AnchorEntity anchorEntity) {
                if (AppUtils.isAttentionUser(((BaseFragment) RankingFragment.this).mContext, anchorEntity.userId) && RankingFragment.this.rankingType != 5) {
                    RankingFragment.this.attentionAnchor(anchorEntity, view2);
                }
            }
        });
        this.tvBottomAllTop.setOnClickListener(new View.OnClickListener() { // from class: com.slzhibo.library.ui.fragment.-$$Lambda$RankingFragment$kW5VEA9o5Aq210afE6IioXVNO6M
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                RankingFragment.this.lambda$initListener$4$RankingFragment(view2);
            }
        });
    }

    public /* synthetic */ void lambda$initListener$0$RankingFragment() {
        sendRequest(true);
    }

    public /* synthetic */ void lambda$initListener$1$RankingFragment(RefreshLayout refreshLayout) {
        sendRequest(false);
        this.mSmartRefreshLayout.finishRefresh();
    }

    public /* synthetic */ void lambda$initListener$2$RankingFragment(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        AnchorEntity anchorEntity;
        if (view.getId() == R.id.tv_attention && (anchorEntity = (AnchorEntity) baseQuickAdapter.getItem(i)) != null && AppUtils.isAttentionUser(this.mContext, anchorEntity.userId)) {
            attentionAnchor(anchorEntity, view);
        }
    }

    public /* synthetic */ void lambda$initListener$3$RankingFragment(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        AnchorEntity anchorEntity = (AnchorEntity) baseQuickAdapter.getItem(i);
        if (this.rankingType == 5) {
            showUserCard(anchorEntity);
        } else if (anchorEntity != null && !TextUtils.isEmpty(anchorEntity.nickname)) {
            toLiveActivity(anchorEntity);
        }
    }

    public /* synthetic */ void lambda$initListener$4$RankingFragment(View view) {
        RankingAllDialog.newInstance(this.rankingType, new SimpleUserCardCallback() { // from class: com.slzhibo.library.ui.fragment.RankingFragment.2
            @Override // com.slzhibo.library.ui.interfaces.impl.SimpleUserCardCallback, com.slzhibo.library.ui.interfaces.OnUserCardCallback
            public void onAnchorItemClickListener(AnchorEntity anchorEntity) {
                if (anchorEntity != null) {
                    if (RankingFragment.this.rankingType == 5) {
                        RankingFragment.this.showUserCard(anchorEntity);
                    } else {
                        RankingFragment.this.toLiveActivity(anchorEntity);
                    }
                }
            }

            @Override // com.slzhibo.library.ui.interfaces.impl.SimpleUserCardCallback, com.slzhibo.library.ui.interfaces.OnUserCardCallback
            public void onAttentionAnchorListener(View view2, AnchorEntity anchorEntity) {
                if (AppUtils.isAttentionUser(((BaseFragment) RankingFragment.this).mContext, anchorEntity.userId) && RankingFragment.this.rankingType != 5) {
                    RankingFragment.this.attentionAnchor(anchorEntity, view2);
                }
            }
        }).show(getChildFragmentManager());
    }

    private void initAdapter() {
        ((DefaultItemAnimator) this.mRecyclerView.getItemAnimator()).setSupportsChangeAnimations(false);
        this.mHeadView = new RankingHeadView(this.mContext);
        this.mRecyclerView.setLayoutManager(new LinearLayoutManager(this.mContext));
        this.mAdapter = new RankingAdapter(R.layout.fq_item_list_live_top_new, this.rankingType);
        this.mRecyclerView.setAdapter(this.mAdapter);
        this.mAdapter.bindToRecyclerView(this.mRecyclerView);
        this.mAdapter.addHeaderView(this.mHeadView);
        this.mAdapter.setEmptyView(new RecyclerIncomeEmptyView(this.mContext, 42));
    }

    @Override // com.slzhibo.library.ui.view.iview.IRankingFragmentView
    public void onDataListSuccess(List<AnchorEntity> list, boolean z) {
        if (list != null) {
            this.mHeadView.initData(list, this.rankingType);
            if (list.size() == 1) {
                this.mAdapter.setNewData(getEmptyAnchorList());
            } else if (list.size() >= 1) {
                this.mAdapter.setNewData(list.subList(1, list.size()));
            }
        }
    }

    @Override // com.slzhibo.library.ui.view.iview.IRankingFragmentView
    public void onAttentionSuccess() {
        EventBus.getDefault().postSticky(new AttentionEvent());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void attentionAnchor(AnchorEntity anchorEntity, View view) {
        boolean z = !AppUtils.isAttentionAnchor(anchorEntity.userId) ? 1 : 0;
        showToast(z ? R.string.fq_text_attention_success : R.string.fq_text_attention_cancel_success);
        view.setSelected(z);
        DBUtils.attentionAnchor(anchorEntity.userId, z);
        ((RankingFragmentPresenter) this.mPresenter).attentionAnchor(anchorEntity.userId, z ? 1 : 0);
        LogEventUtils.uploadFollow(anchorEntity.openId, anchorEntity.appId, getString(R.string.fq_home_hot), anchorEntity.expGrade, anchorEntity.nickname, getString(R.string.fq_live_enter_source_ranking), z, anchorEntity.liveId);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showUserCard(AnchorEntity anchorEntity) {
        if (this.showUserCardManager == null) {
            this.showUserCardManager = new ShowUserCardManager(this.mContext, getChildFragmentManager());
        }
        this.showUserCardManager.showUserCard(anchorEntity);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void toLiveActivity(AnchorEntity anchorEntity) {
        AppUtils.startSLLiveActivity(this.mContext, AppUtils.formatLiveEntity(anchorEntity), "2", getString(R.string.fq_live_enter_source_ranking));
    }

    private List<AnchorEntity> getEmptyAnchorList() {
        ArrayList arrayList = new ArrayList();
        AnchorEntity anchorEntity = new AnchorEntity();
        anchorEntity.nickname = null;
        arrayList.add(anchorEntity);
        return arrayList;
    }
}
