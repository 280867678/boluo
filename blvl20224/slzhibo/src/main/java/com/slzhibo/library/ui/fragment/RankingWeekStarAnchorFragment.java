package com.slzhibo.library.ui.fragment;

import android.os.Bundle;
import android.support.annotation.Nullable;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.base.BaseFragment;
import com.slzhibo.library.model.AnchorEntity;
import com.slzhibo.library.model.LiveEntity;
import com.slzhibo.library.model.UserEntity;
import com.slzhibo.library.model.WeekStarAnchorEntity;
import com.slzhibo.library.model.event.BaseEvent;
import com.slzhibo.library.model.event.ShowCurrentTopEvent;
import com.slzhibo.library.model.event.WeekStarAnchorEvent;
import com.slzhibo.library.ui.adapter.WeekStarRankingAnchorAdapter;
import com.slzhibo.library.ui.fragment.RankingWeekStarAnchorFragment;
import com.slzhibo.library.ui.view.emptyview.RecyclerIncomeEmptyView;
import com.slzhibo.library.ui.view.widget.WrapContentHeightViewPager;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.NumberUtils;
import com.slzhibo.library.utils.SysConfigInfoManager;
import com.slzhibo.library.utils.UserInfoManager;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import e.t.a.h.d.m;
import e.t.a.h.e.m1;
import e.t.a.h.f.g.e1;
import h.a.a.c;
import java.util.List;

/* loaded from: classes2.dex */
public class RankingWeekStarAnchorFragment extends BaseFragment<m1> implements e1 {

    /* renamed from: b  reason: collision with root package name */
    public RecyclerView f3615b;

    /* renamed from: c  reason: collision with root package name */
    public LinearLayout f3616c;

    /* renamed from: d  reason: collision with root package name */
    public TextView f3617d;

    /* renamed from: e  reason: collision with root package name */
    public TextView f3618e;

    /* renamed from: f  reason: collision with root package name */
    public TextView f3619f;

    /* renamed from: g  reason: collision with root package name */
    public TextView f3620g;

    /* renamed from: h  reason: collision with root package name */
    public TextView f3621h;

    /* renamed from: i  reason: collision with root package name */
    public TextView f3622i;
    public ImageView j;
    public ImageView k;
    public TextView l;
    public TextView m;
    public LinearLayout n;
    public WeekStarRankingAnchorAdapter p;
    public List<WeekStarAnchorEntity> q;
    public String r;
    public AnchorEntity s;
    public WrapContentHeightViewPager o = null;
    public boolean t = false;
    public boolean u = true;
    public String v = "--";
    public m w = null;

    /* loaded from: classes2.dex */
    public class a implements BaseQuickAdapter.OnItemClickListener {
        public a() {
        }

        @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener
        public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i2) {
            WeekStarAnchorEntity weekStarAnchorEntity = (WeekStarAnchorEntity) baseQuickAdapter.getItem(i2);
            if (weekStarAnchorEntity != null) {
                if (RankingWeekStarAnchorFragment.this.u) {
                    LiveEntity formatLiveEntity = AppUtils.formatLiveEntity(weekStarAnchorEntity);
                    if (formatLiveEntity != null && !TextUtils.isEmpty(formatLiveEntity.liveId)) {
                        AppUtils.startSLLiveActivity(RankingWeekStarAnchorFragment.this.mContext, formatLiveEntity, "2", RankingWeekStarAnchorFragment.this.getString(R$string.fq_live_enter_source_week_star_ranking));
                        return;
                    }
                    return;
                }
                RankingWeekStarAnchorFragment.this.f(weekStarAnchorEntity);
            }
        }
    }

    @Override // e.t.a.h.f.g.e1
    public void U() {
        e(null);
    }

    @Override // e.t.a.h.f.g.e1
    public void a(boolean z) {
    }

    public final UserEntity c(WeekStarAnchorEntity weekStarAnchorEntity) {
        UserEntity userEntity = new UserEntity();
        userEntity.setUserId(weekStarAnchorEntity.userId);
        userEntity.setAvatar(weekStarAnchorEntity.avatar);
        userEntity.setName(weekStarAnchorEntity.name);
        userEntity.setSex(weekStarAnchorEntity.sex);
        userEntity.setExpGrade(weekStarAnchorEntity.expGrade);
        userEntity.setGuardType(NumberUtils.string2int(weekStarAnchorEntity.guardType));
        userEntity.setRole(weekStarAnchorEntity.role);
        userEntity.setNobilityType(weekStarAnchorEntity.nobilityType);
        userEntity.setLiveId(weekStarAnchorEntity.liveId);
        userEntity.setOpenId(weekStarAnchorEntity.openId);
        userEntity.setAppId(weekStarAnchorEntity.appId);
        userEntity.setLiveStatus(weekStarAnchorEntity.isLiving);
        userEntity.isRankHide = weekStarAnchorEntity.isRankHide;
        return userEntity;
    }

    public final String d(WeekStarAnchorEntity weekStarAnchorEntity) {
        return this.t ? this.mContext.getString(R$string.fq_week_star_send, weekStarAnchorEntity.giftNum) : this.mContext.getString(R$string.fq_week_star_receive, weekStarAnchorEntity.anchorStarGiftNum);
    }

    public final void e(WeekStarAnchorEntity weekStarAnchorEntity) {
        int i2 = 8;
        if (this.t && AppUtils.isVisitor()) {
            this.f3617d.setText(this.v);
            this.f3618e.setText(R$string.fq_not_login_user);
            this.f3620g.setText(R$string.fq_not_ranking);
            this.f3619f.setVisibility(8);
            this.f3621h.setVisibility(8);
            this.k.setVisibility(8);
            GlideUtils.loadAvatar(this.mContext, this.j, R$drawable.fq_ic_placeholder_avatar_white);
        } else if (weekStarAnchorEntity != null) {
            String a2 = a(weekStarAnchorEntity.rank);
            boolean equals = TextUtils.equals(a2, this.v);
            this.f3617d.setText(a2);
            if (!equals) {
                this.f3618e.setText(AppUtils.formatUserNickName(this.t ? weekStarAnchorEntity.name : weekStarAnchorEntity.anchorName));
                this.f3619f.setText(AppUtils.formatUserNickName(weekStarAnchorEntity.name));
                this.f3620g.setText(equals ? getString(R$string.fq_not_ranking) : d(weekStarAnchorEntity));
                int i3 = 0;
                this.f3621h.setText(this.mContext.getString(R$string.fq_week_star_assists, weekStarAnchorEntity.userStarGiftNum));
                this.f3619f.setVisibility((this.t || equals) ? 8 : 0);
                TextView textView = this.f3621h;
                if (!this.t && !equals) {
                    i2 = 0;
                }
                textView.setVisibility(i2);
                ImageView imageView = this.k;
                if (!AppUtils.isLiving(weekStarAnchorEntity.liveStatus)) {
                    i3 = 4;
                }
                imageView.setVisibility(i3);
                GlideUtils.loadAvatar(this.mContext, this.j, weekStarAnchorEntity.avatar);
                GlideUtils.loadLivingGif(this.mContext, this.k);
            } else if (this.t) {
                t();
            } else {
                r();
            }
        } else if (this.t) {
            t();
        } else {
            r();
        }
    }

    public final void f(WeekStarAnchorEntity weekStarAnchorEntity) {
        if (this.w != null) {
            if (!this.t) {
                AnchorEntity b2 = b(weekStarAnchorEntity);
                if (b2 != null && !TextUtils.isEmpty(b2.liveId)) {
                    this.w.a(b2);
                }
            } else if (AppUtils.isLiving(weekStarAnchorEntity.liveStatus)) {
                AnchorEntity b3 = b(weekStarAnchorEntity);
                if (b3 != null && !TextUtils.isEmpty(b3.liveId)) {
                    this.w.a(b3);
                }
            } else {
                if (TextUtils.equals(weekStarAnchorEntity.role, "1")) {
                    weekStarAnchorEntity.role = "2";
                }
                this.w.a(c(weekStarAnchorEntity));
            }
        }
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public void getBundle(Bundle bundle) {
        super.getBundle(bundle);
        this.r = bundle.getString(ConstantUtils.RESULT_ID);
        this.s = (AnchorEntity) bundle.getParcelable(ConstantUtils.RESULT_ITEM);
        boolean z = false;
        this.t = bundle.getBoolean(ConstantUtils.RESULT_FLAG, false);
        if (this.w == null) {
            z = true;
        }
        this.u = z;
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public int getLayoutId() {
        return R$layout.fq_fragment_ranking_week_star_anchor;
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public void initListener(View view) {
        super.initListener(view);
        this.p.setOnItemClickListener(new a());
        this.f3622i.setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.c.q0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                RankingWeekStarAnchorFragment.this.a(view2);
            }
        });
        this.m.setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.c.p0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                RankingWeekStarAnchorFragment.this.b(view2);
            }
        });
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public void initView(View view, @Nullable Bundle bundle) {
        WrapContentHeightViewPager wrapContentHeightViewPager;
        if (this.u && (wrapContentHeightViewPager = this.o) != null) {
            wrapContentHeightViewPager.setViewForPosition(view, getArguments().getInt(ConstantUtils.RESULT_COUNT, 0));
        }
        this.f3615b = (RecyclerView) view.findViewById(R$id.recycler_view);
        this.f3616c = (LinearLayout) view.findViewById(R$id.ll_bottom_bg);
        this.f3617d = (TextView) view.findViewById(R$id.tv_index);
        this.f3618e = (TextView) view.findViewById(R$id.tv_ranking_anchor);
        this.f3619f = (TextView) view.findViewById(R$id.tv_ranking_user);
        this.f3620g = (TextView) view.findViewById(R$id.tv_receive_count);
        this.f3621h = (TextView) view.findViewById(R$id.tv_contribution_count);
        this.f3622i = (TextView) view.findViewById(R$id.tv_current_top_10);
        this.j = (ImageView) view.findViewById(R$id.iv_ranking_avatar);
        this.k = (ImageView) view.findViewById(R$id.iv_ranking_live);
        this.l = (TextView) view.findViewById(R$id.tv_loading);
        this.m = (TextView) view.findViewById(R$id.tv_fail);
        this.n = (LinearLayout) view.findViewById(R$id.ll_content_view);
        q();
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
    public void onEventMainThread(BaseEvent baseEvent) {
        super.onEventMainThread(baseEvent);
        if (baseEvent instanceof ShowCurrentTopEvent) {
            if (this.q != null) {
                this.f3622i.setVisibility(8);
                this.p.setNewData(this.q);
            }
        } else if ((baseEvent instanceof WeekStarAnchorEvent) && !TextUtils.isEmpty(this.r) && TextUtils.equals(this.r, ((WeekStarAnchorEvent) baseEvent).markId)) {
            a(true, false);
        }
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public void onLazyLoad() {
        if (TextUtils.isEmpty(this.r)) {
            ((m1) this.mPresenter).a(this.n, this.l, this.m, true, true);
            return;
        }
        a(true, true);
        if (!this.u) {
            AnchorEntity anchorEntity = this.s;
            ((m1) this.mPresenter).a(this.t, this.r, anchorEntity == null ? "" : anchorEntity.userId);
        }
    }

    public final void q() {
        this.f3615b.setLayoutManager(new LinearLayoutManager(this.mContext));
        this.p = new WeekStarRankingAnchorAdapter(R$layout.fq_item_list_week_star_ranking, this.t);
        this.f3615b.setAdapter(this.p);
        this.p.bindToRecyclerView(this.f3615b);
        this.p.setEmptyView(new RecyclerIncomeEmptyView(this.mContext, 42));
    }

    public final void r() {
        if (this.s != null) {
            this.f3617d.setText(a(-1));
            this.f3618e.setText(AppUtils.formatUserNickName(this.s.nickname));
            this.f3620g.setText(R$string.fq_not_ranking);
            this.f3619f.setVisibility(8);
            this.f3621h.setVisibility(8);
            this.k.setVisibility(8);
            GlideUtils.loadAvatar(this.mContext, this.j, this.s.avatar);
        }
    }

    public final void t() {
        this.f3617d.setText(a(-1));
        this.f3618e.setText(AppUtils.formatUserNickName(UserInfoManager.getInstance().getUserNickname()));
        this.f3620g.setText(R$string.fq_not_ranking);
        this.f3619f.setVisibility(8);
        this.f3621h.setVisibility(8);
        this.k.setVisibility(8);
        GlideUtils.loadAvatar(this.mContext, this.j, UserInfoManager.getInstance().getAvatar());
    }

    public /* synthetic */ void b(View view) {
        a(true, true);
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public m1 createPresenter() {
        return new m1(this.mContext, this);
    }

    public static RankingWeekStarAnchorFragment a(String str, boolean z, int i2, WrapContentHeightViewPager wrapContentHeightViewPager) {
        Bundle bundle = new Bundle();
        RankingWeekStarAnchorFragment rankingWeekStarAnchorFragment = new RankingWeekStarAnchorFragment();
        bundle.putString(ConstantUtils.RESULT_ID, str);
        bundle.putBoolean(ConstantUtils.RESULT_FLAG, z);
        bundle.putInt(ConstantUtils.RESULT_COUNT, i2);
        rankingWeekStarAnchorFragment.setArguments(bundle);
        rankingWeekStarAnchorFragment.a(wrapContentHeightViewPager);
        return rankingWeekStarAnchorFragment;
    }

    public final AnchorEntity b(WeekStarAnchorEntity weekStarAnchorEntity) {
        AnchorEntity anchorEntity = new AnchorEntity();
        anchorEntity.liveId = weekStarAnchorEntity.liveId;
        anchorEntity.userId = weekStarAnchorEntity.anchorId;
        anchorEntity.avatar = weekStarAnchorEntity.avatar;
        anchorEntity.sex = weekStarAnchorEntity.sex;
        anchorEntity.nickname = weekStarAnchorEntity.anchorName;
        anchorEntity.expGrade = weekStarAnchorEntity.expGrade;
        return anchorEntity;
    }

    public static RankingWeekStarAnchorFragment a(AnchorEntity anchorEntity, String str, boolean z, m mVar) {
        Bundle bundle = new Bundle();
        RankingWeekStarAnchorFragment rankingWeekStarAnchorFragment = new RankingWeekStarAnchorFragment();
        bundle.putString(ConstantUtils.RESULT_ID, str);
        bundle.putParcelable(ConstantUtils.RESULT_ITEM, anchorEntity);
        bundle.putBoolean(ConstantUtils.RESULT_FLAG, z);
        rankingWeekStarAnchorFragment.setArguments(bundle);
        rankingWeekStarAnchorFragment.a(mVar);
        return rankingWeekStarAnchorFragment;
    }

    public /* synthetic */ void a(View view) {
        this.f3622i.setVisibility(8);
        SysConfigInfoManager.getInstance().setEnableShowCurrentTop10(true);
        c.d().a(new ShowCurrentTopEvent());
    }

    @Override // e.t.a.h.f.g.e1
    public void a(List<WeekStarAnchorEntity> list, boolean z) {
        if (list != null) {
            int i2 = 0;
            if (this.w != null) {
                this.p.setNewData(list);
            } else if (SysConfigInfoManager.getInstance().isEnableShowCurrentTop10()) {
                this.f3622i.setVisibility(8);
                this.p.setNewData(list);
            } else if (list.size() > 5) {
                this.q = list;
                this.f3622i.setVisibility(0);
                this.p.setNewData(list.subList(0, 5));
            } else {
                this.f3622i.setVisibility(8);
                this.p.setNewData(list);
            }
            LinearLayout linearLayout = this.f3616c;
            if (this.u || TextUtils.isEmpty(this.r) || list.isEmpty()) {
                i2 = 8;
            }
            linearLayout.setVisibility(i2);
        }
    }

    @Override // e.t.a.h.f.g.e1
    public void a(WeekStarAnchorEntity weekStarAnchorEntity) {
        e(weekStarAnchorEntity);
    }

    public final void a(boolean z, boolean z2) {
        ((m1) this.mPresenter).a(this.u, this.t, this.r, this.n, this.l, this.m, z, z2);
    }

    public void a(m mVar) {
        this.w = mVar;
    }

    public void a(WrapContentHeightViewPager wrapContentHeightViewPager) {
        this.o = wrapContentHeightViewPager;
    }

    public final String a(int i2) {
        if (i2 <= 0) {
            return this.v;
        }
        return i2 > 99 ? "99+" : String.valueOf(i2);
    }
}
