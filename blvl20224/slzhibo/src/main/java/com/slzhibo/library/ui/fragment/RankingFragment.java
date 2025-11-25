package com.slzhibo.library.ui.fragment;

import android.os.Bundle;
import android.support.annotation.Nullable;
import android.support.v7.widget.DefaultItemAnimator;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.base.BaseFragment;
import com.slzhibo.library.model.AnchorEntity;
import com.slzhibo.library.model.UserEntity;
import com.slzhibo.library.model.event.AttentionEvent;
import com.slzhibo.library.ui.adapter.RankingAdapter;
import com.slzhibo.library.ui.fragment.RankingFragment;
import com.slzhibo.library.ui.view.dialog.GiftWallDialog;
import com.slzhibo.library.ui.view.dialog.NobilityOpenTipsDialog;
import com.slzhibo.library.ui.view.dialog.RankingAllDialog;
import com.slzhibo.library.ui.view.dialog.UserAchieveDialog;
import com.slzhibo.library.ui.view.dialog.UserNobilityAvatarDialog;
import com.slzhibo.library.ui.view.dialog.UserNormalAvatarDialog;
import com.slzhibo.library.ui.view.dialog.base.BaseRxDialogFragment;
import com.slzhibo.library.ui.view.emptyview.RecyclerIncomeEmptyView;
import com.slzhibo.library.ui.view.headview.RankingHeadView;
import com.slzhibo.library.ui.view.widget.StateView;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.SmartRefreshLayout;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshLayout;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.listener.OnRefreshListener;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.UserInfoManager;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import e.t.a.h.c.m1;
import e.t.a.h.d.q.k;
import e.t.a.h.e.x0;
import e.t.a.h.f.g.p0;
import e.t.a.i.h;
import e.t.a.i.o;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public class RankingFragment extends BaseFragment<x0> implements p0 {

    /* renamed from: b  reason: collision with root package name */
    public RecyclerView f3594b;

    /* renamed from: c  reason: collision with root package name */
    public SmartRefreshLayout f3595c;

    /* renamed from: d  reason: collision with root package name */
    public RelativeLayout f3596d;

    /* renamed from: e  reason: collision with root package name */
    public TextView f3597e;

    /* renamed from: f  reason: collision with root package name */
    public RankingAdapter f3598f;

    /* renamed from: g  reason: collision with root package name */
    public RankingHeadView f3599g;

    /* renamed from: h  reason: collision with root package name */
    public int f3600h;

    /* renamed from: i  reason: collision with root package name */
    public String f3601i;
    public boolean j;
    public GiftWallDialog k;
    public UserNobilityAvatarDialog l;
    public UserNormalAvatarDialog m;
    public UserAchieveDialog n;
    public Bundle o;

    /* loaded from: classes2.dex */
    public class b extends k {
        public b() {
        }

        @Override // e.t.a.h.d.q.k, e.t.a.h.d.m
        public void a(View view) {
            AppUtils.toNobilityOpenActivity(RankingFragment.this.mContext, null);
        }

        @Override // e.t.a.h.d.q.k, e.t.a.h.d.m
        public void b(AnchorEntity anchorEntity) {
            super.b(anchorEntity);
            RankingFragment.this.b(anchorEntity);
        }

        @Override // e.t.a.h.d.q.k, e.t.a.h.d.m
        public void a(UserEntity userEntity, String str) {
            super.a(userEntity, str);
            UserAchieveDialog.a(userEntity, str).show(RankingFragment.this.getFragmentManager());
        }
    }

    /* loaded from: classes2.dex */
    public class c extends k {
        public c() {
        }

        @Override // e.t.a.h.d.q.k, e.t.a.h.d.m
        public void a(UserEntity userEntity, String str) {
            super.a(userEntity, str);
            RankingFragment.this.a(userEntity, str);
        }

        @Override // e.t.a.h.d.q.k, e.t.a.h.d.m
        public void b(AnchorEntity anchorEntity) {
            super.b(anchorEntity);
            RankingFragment.this.b(anchorEntity);
        }
    }

    public final void e(AnchorEntity anchorEntity) {
        AppUtils.startSLLiveActivity(this.mContext, AppUtils.formatLiveEntity(anchorEntity), "2", getString(R$string.fq_live_enter_source_ranking));
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public void getBundle(Bundle bundle) {
        super.getBundle(bundle);
        this.f3600h = bundle.getInt(ConstantUtils.RESULT_ID, 4);
        this.f3601i = bundle.getString(ConstantUtils.RESULT_ITEM);
        this.j = bundle.getBoolean(ConstantUtils.RESULT_FLAG, false);
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public int getLayoutId() {
        return R$layout.fq_fragment_ranking;
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public void initListener(View view) {
        super.initListener(view);
        this.mStateView.setOnRetryClickListener(new StateView.e() { // from class: e.t.a.h.c.k0
            @Override // com.slzhibo.library.ui.view.widget.StateView.e
            public final void a() {
                RankingFragment.this.t();
            }
        });
        this.f3595c.setOnRefreshListener(new OnRefreshListener() { // from class: e.t.a.h.c.i0
            @Override // com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.listener.OnRefreshListener
            public final void onRefresh(RefreshLayout refreshLayout) {
                RankingFragment.this.a(refreshLayout);
            }
        });
        this.f3598f.setOnItemChildClickListener(new BaseQuickAdapter.OnItemChildClickListener() { // from class: e.t.a.h.c.j0
            @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemChildClickListener
            public final void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view2, int i2) {
                RankingFragment.this.a(baseQuickAdapter, view2, i2);
            }
        });
        this.f3598f.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: e.t.a.h.c.m0
            @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view2, int i2) {
                RankingFragment.this.b(baseQuickAdapter, view2, i2);
            }
        });
        this.f3599g.setOnUserCardCallback(new a());
        this.f3597e.setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.c.n0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                RankingFragment.this.a(view2);
            }
        });
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public void initView(View view, @Nullable Bundle bundle) {
        this.f3594b = (RecyclerView) view.findViewById(R$id.recycler_view);
        this.f3595c = (SmartRefreshLayout) view.findViewById(R$id.refreshLayout);
        this.f3596d = (RelativeLayout) view.findViewById(R$id.rl_bottom_top_bg);
        this.f3597e = (TextView) view.findViewById(R$id.tv_bottom_top);
        this.f3597e.getPaint().setFlags(8);
        this.f3597e.getPaint().setAntiAlias(true);
        r();
        this.f3596d.setVisibility(this.j ? 0 : 4);
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public View injectStateView(View view) {
        return view.findViewById(R$id.fl_content_view);
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public boolean isLazyLoad() {
        return true;
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public void onLazyLoad() {
        c(true);
    }

    @Override // e.t.a.e.b
    public void onResultError(int i2) {
    }

    public final List<AnchorEntity> q() {
        ArrayList arrayList = new ArrayList();
        AnchorEntity anchorEntity = new AnchorEntity();
        anchorEntity.nickname = null;
        arrayList.add(anchorEntity);
        return arrayList;
    }

    public final void r() {
        ((DefaultItemAnimator) this.f3594b.getItemAnimator()).setSupportsChangeAnimations(false);
        this.f3599g = new RankingHeadView(this.mContext);
        this.f3594b.setLayoutManager(new LinearLayoutManager(this.mContext));
        this.f3598f = new RankingAdapter(R$layout.fq_item_list_live_top_new, this.f3600h);
        this.f3594b.setAdapter(this.f3598f);
        this.f3598f.bindToRecyclerView(this.f3594b);
        this.f3598f.addHeaderView(this.f3599g);
        this.f3598f.setEmptyView(new RecyclerIncomeEmptyView(this.mContext, 42));
    }

    public final void showDialogFragment(BaseRxDialogFragment baseRxDialogFragment) {
        if (baseRxDialogFragment != null && !baseRxDialogFragment.isAdded()) {
            baseRxDialogFragment.show(getChildFragmentManager());
        }
    }

    public /* synthetic */ void t() {
        c(true);
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public x0 createPresenter() {
        return new x0(this.mContext, this);
    }

    /* loaded from: classes2.dex */
    public class a extends k {
        public a() {
        }

        @Override // e.t.a.h.d.q.k, e.t.a.h.d.m
        public void a(AnchorEntity anchorEntity) {
            if (anchorEntity != null) {
                if (RankingFragment.this.f3600h == 5) {
                    RankingFragment.this.c(anchorEntity);
                } else {
                    RankingFragment.this.e(anchorEntity);
                }
            }
        }

        @Override // e.t.a.h.d.q.k, e.t.a.h.d.m
        public void a(View view, AnchorEntity anchorEntity) {
            if (AppUtils.isAttentionUser(RankingFragment.this.mContext, anchorEntity.userId) && RankingFragment.this.f3600h != 5) {
                RankingFragment.this.a(anchorEntity, view);
            }
        }
    }

    public /* synthetic */ void b(BaseQuickAdapter baseQuickAdapter, View view, int i2) {
        AnchorEntity anchorEntity = (AnchorEntity) baseQuickAdapter.getItem(i2);
        if (this.f3600h == 5) {
            c(anchorEntity);
        } else if (anchorEntity != null && !TextUtils.isEmpty(anchorEntity.nickname)) {
            e(anchorEntity);
        }
    }

    public final void c(boolean z) {
        if (this.f3600h == 4) {
            ((x0) this.mPresenter).a(this.mStateView, this.f3601i, z, true);
        } else {
            ((x0) this.mPresenter).b(this.mStateView, this.f3601i, z, true);
        }
    }

    public static RankingFragment a(int i2, String str, boolean z) {
        Bundle bundle = new Bundle();
        RankingFragment rankingFragment = new RankingFragment();
        bundle.putInt(ConstantUtils.RESULT_ID, i2);
        bundle.putString(ConstantUtils.RESULT_ITEM, str);
        bundle.putBoolean(ConstantUtils.RESULT_FLAG, z);
        rankingFragment.setArguments(bundle);
        return rankingFragment;
    }

    public final void c(AnchorEntity anchorEntity) {
        if (anchorEntity.isRankHideBoolean() && !TextUtils.equals(anchorEntity.userId, UserInfoManager.getInstance().getUserId())) {
            NobilityOpenTipsDialog.a(13, new View.OnClickListener() { // from class: e.t.a.h.c.l0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    RankingFragment.this.b(view);
                }
            }).show(getChildFragmentManager());
        } else if (AppUtils.isNobilityUser(anchorEntity.nobilityType)) {
            if (this.l == null) {
                this.l = UserNobilityAvatarDialog.a(anchorEntity, 2, false, false, false, new b());
                this.l.show(getChildFragmentManager());
                return;
            }
            this.o = new Bundle();
            this.o.putBoolean(ConstantUtils.BUNDLE_VALUE_MANAGER, false);
            this.o.putBoolean(ConstantUtils.BUNDLE_VALUE_IMPRESSION, false);
            this.o.putBoolean(ConstantUtils.BUNDLE_VALUE_REPORT, false);
            this.o.putInt(ConstantUtils.BUNDLE_VALUE_LIVE_TYPE, 2);
            this.o.putParcelable(ConstantUtils.RESULT_ITEM, anchorEntity);
            this.l.setArguments(this.o);
            showDialogFragment(this.l);
        } else if (this.m == null) {
            this.m = UserNormalAvatarDialog.a(anchorEntity, 2, false, false, false, new c());
            this.m.show(getChildFragmentManager());
        } else {
            this.o = new Bundle();
            this.o.putBoolean(ConstantUtils.BUNDLE_VALUE_MANAGER, false);
            this.o.putBoolean(ConstantUtils.BUNDLE_VALUE_IMPRESSION, false);
            this.o.putBoolean(ConstantUtils.BUNDLE_VALUE_REPORT, false);
            this.o.putInt(ConstantUtils.BUNDLE_VALUE_LIVE_TYPE, 2);
            this.o.putParcelable(ConstantUtils.RESULT_ITEM, anchorEntity);
            this.m.setArguments(this.o);
            showDialogFragment(this.m);
        }
    }

    public /* synthetic */ void b(View view) {
        AppUtils.toNobilityOpenActivity(this.mContext, null);
    }

    public final void b(AnchorEntity anchorEntity) {
        if (this.k == null) {
            this.k = GiftWallDialog.a(anchorEntity, true);
            this.k.show(getChildFragmentManager());
            return;
        }
        this.o = new Bundle();
        this.o.putParcelable(ConstantUtils.RESULT_ITEM, anchorEntity);
        this.o.putBoolean(ConstantUtils.RESULT_FLAG, true);
        this.k.setArguments(this.o);
        showDialogFragment(this.k);
    }

    public /* synthetic */ void a(RefreshLayout refreshLayout) {
        c(false);
        this.f3595c.finishRefresh();
    }

    public /* synthetic */ void a(BaseQuickAdapter baseQuickAdapter, View view, int i2) {
        AnchorEntity anchorEntity;
        if (view.getId() == R$id.tv_attention && (anchorEntity = (AnchorEntity) baseQuickAdapter.getItem(i2)) != null && AppUtils.isAttentionUser(this.mContext, anchorEntity.userId)) {
            a(anchorEntity, view);
        }
    }

    public /* synthetic */ void a(View view) {
        RankingAllDialog.a(this.f3600h, new m1(this)).show(getChildFragmentManager());
    }

    @Override // e.t.a.h.f.g.p0
    public void a(List<AnchorEntity> list, boolean z) {
        if (list != null) {
            this.f3599g.a(list, this.f3600h);
            if (list.size() == 1) {
                this.f3598f.setNewData(q());
            } else if (list.size() >= 1) {
                this.f3598f.setNewData(list.subList(1, list.size()));
            }
        }
    }

    @Override // e.t.a.h.f.g.p0
    public void a() {
        h.a.a.c.d().b(new AttentionEvent());
    }

    public final void a(AnchorEntity anchorEntity, View view) {
        boolean z = !AppUtils.isAttentionAnchor(anchorEntity.userId) ? 1 : 0;
        showToast(z ? R$string.fq_text_attention_success : R$string.fq_text_attention_cancel_success);
        view.setSelected(z);
        h.a(anchorEntity.userId, z);
        ((x0) this.mPresenter).a(anchorEntity.userId, z ? 1 : 0);
        o.a(anchorEntity.openId, anchorEntity.appId, getString(R$string.fq_home_hot), anchorEntity.expGrade, anchorEntity.nickname, getString(R$string.fq_live_enter_source_ranking), z, anchorEntity.liveId);
    }

    public final void a(UserEntity userEntity, String str) {
        if (this.n == null) {
            this.n = UserAchieveDialog.a(userEntity, str, true);
            this.n.show(getChildFragmentManager());
            return;
        }
        this.o = new Bundle();
        this.o.putParcelable(ConstantUtils.RESULT_ITEM, userEntity);
        this.o.putString(ConstantUtils.RESULT_COUNT, str);
        this.o.putBoolean(ConstantUtils.RESULT_FLAG, true);
        this.n.setArguments(this.o);
        showDialogFragment(this.n);
    }
}
