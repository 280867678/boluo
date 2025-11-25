package com.slzhibo.library.ui.fragment;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.support.annotation.Nullable;
import android.support.v4.content.ContextCompat;
import android.support.v4.view.ViewPager;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import com.slzhibo.library.R$color;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.base.BaseFragment;
import com.slzhibo.library.model.LabelEntity;
import com.slzhibo.library.model.event.BaseEvent;
import com.slzhibo.library.model.event.LabelMenuEvent;
import com.slzhibo.library.model.event.ListDataUpdateEvent;
import com.slzhibo.library.ui.activity.home.SearchActivity;
import com.slzhibo.library.ui.adapter.HomeMenuTagAdapter;
import com.slzhibo.library.ui.fragment.LiveHomeFragment;
import com.slzhibo.library.ui.view.dialog.alert.LiveKickOutDialog;
import com.slzhibo.library.ui.view.dialog.alert.TokenInvalidDialog;
import com.slzhibo.library.ui.view.widget.ScaleTransitionPagerTitleView;
import com.slzhibo.library.ui.view.widget.StateView;
import com.slzhibo.library.ui.view.widget.magicindicator.MagicIndicator;
import com.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.CommonNavigator;
import com.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.indicators.LinePagerIndicator;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.SysConfigInfoManager;
import com.slzhibo.library.utils.immersionbar.ImmersionBar;
import e.b.a.b.m;
import e.t.a.h.e.d0;
import e.t.a.h.f.g.y;
import e.t.a.h.f.k.u.e.c.a.d;
import e.t.a.i.o;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public class LiveHomeFragment extends BaseFragment<d0> implements y {
    public CommonNavigator commonNavigator;
    public e.t.a.h.f.k.u.e.c.a.a commonNavigatorAdapter;
    public ImageView ivSearch;
    public ViewPager mViewPager;
    public MagicIndicator magicIndicator;
    public HomeMenuTagAdapter menuTagAdapter;
    public b myKickOutBroadCastReceiver;
    public c myTokenInvalidBroadCastReceiver;
    public List<BaseFragment> fragmentList = new ArrayList();
    public List<LabelEntity> labelList = new ArrayList();
    public boolean isEnableImmersionBar = true;

    /* loaded from: classes2.dex */
    public class a extends e.t.a.h.f.k.u.e.c.a.a {
        public a() {
        }

        @Override // e.t.a.h.f.k.u.e.c.a.a
        public int a() {
            if (LiveHomeFragment.this.fragmentList == null) {
                return 0;
            }
            return LiveHomeFragment.this.fragmentList.size();
        }

        @Override // e.t.a.h.f.k.u.e.c.a.a
        public d a(Context context, final int i2) {
            String str = ((LabelEntity) LiveHomeFragment.this.labelList.get(i2)).name;
            ScaleTransitionPagerTitleView scaleTransitionPagerTitleView = new ScaleTransitionPagerTitleView(context);
            scaleTransitionPagerTitleView.setText(str);
            scaleTransitionPagerTitleView.setTextSize(20.0f);
            scaleTransitionPagerTitleView.setNormalColor(LiveHomeFragment.this.getTabTextNormalColorRes());
            scaleTransitionPagerTitleView.setSelectedColor(LiveHomeFragment.this.getTabTextSelectedColorRes());
            if (TextUtils.equals(str, LiveHomeFragment.this.getString(R$string.fq_ly_interactive_tag))) {
                scaleTransitionPagerTitleView.setBackground(ContextCompat.getDrawable(LiveHomeFragment.this.mContext, R$drawable.fq_ic_ly_home_decorate));
            } else {
                scaleTransitionPagerTitleView.setBackground(null);
            }
            scaleTransitionPagerTitleView.setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.c.e0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    a.this.a(i2, view);
                }
            });
            return scaleTransitionPagerTitleView;
        }

        public /* synthetic */ void a(int i2, View view) {
            LiveHomeFragment.this.mViewPager.setCurrentItem(i2, false);
        }

        @Override // e.t.a.h.f.k.u.e.c.a.a
        public e.t.a.h.f.k.u.e.c.a.c a(Context context) {
            return LiveHomeFragment.this.getIPagerIndicator(context);
        }
    }

    /* loaded from: classes2.dex */
    public class b extends BroadcastReceiver {
        public b() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent != null && TextUtils.equals(intent.getAction(), ConstantUtils.LIVE_KICK_OUT_ACTION)) {
                LiveHomeFragment.this.showKickOutDialog(intent.getStringExtra(ConstantUtils.RESULT_ITEM));
            }
        }

        public /* synthetic */ b(LiveHomeFragment liveHomeFragment, a aVar) {
            this();
        }
    }

    /* loaded from: classes2.dex */
    public class c extends BroadcastReceiver {
        public c() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent != null && TextUtils.equals(intent.getAction(), ConstantUtils.LIVE_TOKEN_INVALID_ACTION)) {
                LiveHomeFragment.this.showTokenInvalidDialog();
            }
        }

        public /* synthetic */ c(LiveHomeFragment liveHomeFragment, a aVar) {
            this();
        }
    }

    private void addFragment(BaseFragment baseFragment, String str) {
        if (this.fragmentList == null) {
            this.fragmentList = new ArrayList();
        }
        if (this.labelList == null) {
            this.labelList = new ArrayList();
        }
        if (baseFragment != null && !baseFragment.isAdded()) {
            this.fragmentList.add(baseFragment);
            this.labelList.add(new LabelEntity(str));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public e.t.a.h.f.k.u.e.c.a.c getIPagerIndicator(Context context) {
        LinePagerIndicator linePagerIndicator = new LinePagerIndicator(context);
        linePagerIndicator.setColors(Integer.valueOf(ContextCompat.getColor(context, R$color.fq_tab_menu_text_select_color)));
        linePagerIndicator.setLineHeight(e.b.a.b.d.a(2.0f));
        linePagerIndicator.setRoundRadius(e.t.a.h.f.k.u.e.b.a(context, 3.0d));
        linePagerIndicator.setLineWidth(e.b.a.b.d.a(18.0f));
        linePagerIndicator.setMode(2);
        return linePagerIndicator;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getTabTextNormalColorRes() {
        return ContextCompat.getColor(this.mContext, R$color.fq_tab_menu_text_color);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getTabTextSelectedColorRes() {
        return ContextCompat.getColor(this.mContext, R$color.fq_tab_menu_text_select_color);
    }

    private void initFragmentLabelList(List<LabelEntity> list) {
        List<BaseFragment> list2 = this.fragmentList;
        if (list2 != null) {
            list2.clear();
        }
        List<LabelEntity> list3 = this.labelList;
        if (list3 != null) {
            list3.clear();
        }
        if (SysConfigInfoManager.getInstance().isEnableFeeTag()) {
            addFragment(HomeSortFragment.a(2), getString(R$string.fq_home_fee_tag));
        }
        addFragment(HomeAttentionFragment.newInstance(), getString(R$string.fq_home_attention));
        addFragment(HomeHotFragment.newInstance(true), getString(R$string.fq_home_hot));
        addFragment(HomeAllFragment.newInstance(), getString(R$string.fq_home_all));
        if (SysConfigInfoManager.getInstance().isEnableBluetooth()) {
            addFragment(HomeSortFragment.a(3), getString(R$string.fq_ly_interactive_tag));
        }
        if (list != null && list.size() > 0) {
            for (LabelEntity labelEntity : list) {
                addFragment(HomeSortFragment.a(labelEntity.name), labelEntity.name);
            }
        }
    }

    private void initTitleBarStyle(View view) {
        if (this.isEnableImmersionBar) {
            try {
                ImmersionBar.with(this).titleBar(view.findViewById(R$id.title_top_view)).statusBarDarkFont(true).init();
            } catch (Exception unused) {
            }
        }
    }

    private void initViewPager() {
        this.menuTagAdapter = new HomeMenuTagAdapter(this.fragmentList, this.labelList, getChildFragmentManager());
        this.commonNavigator = new CommonNavigator(this.mContext);
        this.commonNavigatorAdapter = new a();
        this.commonNavigator.setAdapter(this.commonNavigatorAdapter);
        this.magicIndicator.setNavigator(this.commonNavigator);
        e.t.a.h.f.k.u.c.a(this.magicIndicator, this.mViewPager);
        this.mViewPager.setAdapter(this.menuTagAdapter);
    }

    public static LiveHomeFragment newInstance() {
        return newInstance(true);
    }

    private void notifyDataSetChangedViewPager() {
        int i2 = (!SysConfigInfoManager.getInstance().isEnableFeeTag() || !TextUtils.equals(this.labelList.get(0).name, getString(R$string.fq_home_fee_tag))) ? 1 : 2;
        this.commonNavigatorAdapter.b();
        this.menuTagAdapter.notifyDataSetChanged();
        this.mViewPager.setOffscreenPageLimit(this.fragmentList.size());
        this.mViewPager.setCurrentItem(i2, false);
        h.a.a.c.d().a(new ListDataUpdateEvent());
    }

    private void registerKickDialogReceiver() {
        IntentFilter intentFilter = new IntentFilter(ConstantUtils.LIVE_KICK_OUT_ACTION);
        this.myKickOutBroadCastReceiver = new b(this, null);
        this.mContext.registerReceiver(this.myKickOutBroadCastReceiver, intentFilter);
    }

    private void registerTokenDialogReceiver() {
        IntentFilter intentFilter = new IntentFilter(ConstantUtils.LIVE_TOKEN_INVALID_ACTION);
        this.myTokenInvalidBroadCastReceiver = new c(this, null);
        this.mContext.registerReceiver(this.myTokenInvalidBroadCastReceiver, intentFilter);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showKickOutDialog(String str) {
        LiveKickOutDialog.a(str).show(getChildFragmentManager());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showTokenInvalidDialog() {
        TokenInvalidDialog.newInstance().show(getChildFragmentManager());
    }

    private void unRegisterKickDialogReceiver() {
        b bVar = this.myKickOutBroadCastReceiver;
        if (bVar != null) {
            this.mContext.unregisterReceiver(bVar);
        }
    }

    private void unRegisterTokenDialogReceiver() {
        c cVar = this.myTokenInvalidBroadCastReceiver;
        if (cVar != null) {
            this.mContext.unregisterReceiver(cVar);
        }
    }

    public /* synthetic */ void a(View view) {
        startActivity(SearchActivity.class);
        o.e();
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public void getBundle(Bundle bundle) {
        super.getBundle(bundle);
        this.isEnableImmersionBar = bundle.getBoolean(ConstantUtils.RESULT_FLAG, true);
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public int getLayoutId() {
        return R$layout.fq_fragment_live_home;
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public void initListener(View view) {
        this.mStateView.setOnRetryClickListener(new StateView.e() { // from class: e.t.a.h.c.f0
            @Override // com.slzhibo.library.ui.view.widget.StateView.e
            public final void a() {
                LiveHomeFragment.this.q();
            }
        });
        this.ivSearch.setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.c.g0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                LiveHomeFragment.this.a(view2);
            }
        });
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public void initView(View view, @Nullable Bundle bundle) {
        initTitleBarStyle(view);
        this.ivSearch = (ImageView) view.findViewById(R$id.iv_search);
        this.magicIndicator = (MagicIndicator) view.findViewById(R$id.magic_indicator);
        this.mViewPager = (ViewPager) view.findViewById(R$id.view_pager);
        initViewPager();
        ((d0) this.mPresenter).c(this.mStateView, true, bindToLifecycle());
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public View injectStateView(View view) {
        return view.findViewById(R$id.fl_content_view);
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public void onEventMainThreadSticky(BaseEvent baseEvent) {
        super.onEventMainThreadSticky(baseEvent);
        if (baseEvent instanceof LabelMenuEvent) {
            ((d0) this.mPresenter).a(this.mStateView, false, bindToLifecycle());
        }
    }

    @Override // com.slzhibo.library.base.BaseFragment, com.slzhibo.library.utils.rxlifecycle2.components.support.RxFragment, android.support.v4.app.Fragment
    public void onPause() {
        super.onPause();
        unRegisterKickDialogReceiver();
        unRegisterTokenDialogReceiver();
    }

    @Override // e.t.a.e.b
    public void onResultError(int i2) {
    }

    @Override // com.slzhibo.library.base.BaseFragment, com.slzhibo.library.utils.rxlifecycle2.components.support.RxFragment, android.support.v4.app.Fragment
    public void onResume() {
        super.onResume();
        registerKickDialogReceiver();
        registerTokenDialogReceiver();
    }

    @Override // e.t.a.h.f.g.y
    public void onTagListFail() {
        try {
            initFragmentLabelList(null);
            m.a().b(ConstantUtils.LIVE_LABEL_MENU, false);
            notifyDataSetChangedViewPager();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @Override // e.t.a.h.f.g.y
    public void onTagListSuccess(List<LabelEntity> list) {
        try {
            initFragmentLabelList(list);
            m.a().b(ConstantUtils.LIVE_LABEL_MENU, true);
            notifyDataSetChangedViewPager();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public /* synthetic */ void q() {
        ((d0) this.mPresenter).c(this.mStateView, true, bindToLifecycle());
    }

    public static LiveHomeFragment newInstance(boolean z) {
        Bundle bundle = new Bundle();
        LiveHomeFragment liveHomeFragment = new LiveHomeFragment();
        bundle.putBoolean(ConstantUtils.RESULT_FLAG, z);
        liveHomeFragment.setArguments(bundle);
        return liveHomeFragment;
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public d0 createPresenter() {
        return new d0(this.mContext, this);
    }
}
