package com.example.boluouitest2zhibo.Fragment.xinlei;

import android.os.Bundle;
import android.view.View;

import androidx.annotation.Nullable;

import com.alibaba.android.arouter.facade.annotation.Route;
import com.example.boluouitest2zhibo.Fragment.bus.StartupLive;
import com.example.boluouitest2zhibo.Fragment.xinlei.LiveManager.SessionManager;
import com.example.boluouitest2zhibo.Fragment.xinlei.base.presenter.HLiveHomePresenter;
import com.example.boluouitest2zhibo.Fragment.xinlei.base.view.ILiveHomeView;
import com.example.boluouitest2zhibo.Fragment.xinlei.utils.RouterHub;
import com.gyf.immersionbar.ImmersionBar;
import com.slzhibo.library.SLLiveSDK;
import com.slzhibo.library.ui.view.widget.StateView;

@Route(path = RouterHub.Live.HOME)
public class HLiveHomeFragment extends MLLiveHomeFragment implements ILiveHomeView {
    private HLiveHomePresenter mPresenter;

    @Override // com.slzhibo.library.base.BaseFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(@Nullable Bundle bundle) {
        super.onActivityCreated(bundle);
        this.mPresenter = new HLiveHomePresenter(getActivity(), this);
        if (SessionManager.getDefault().isSystemStartup()) {
            SLLiveSDK.getSingleton().loadOperationActivityDialog(this.mContext);
        }
    }

    @Override // com.slzhibo.library.p115ui.fragment.MLLiveHomeFragment, com.slzhibo.library.base.BaseFragment
    public void initView(View view, @Nullable Bundle bundle) {
        super.initView(view, bundle);
        if (StartupLive.INSTANCE.isStartupLive()) {
            lambda$initListener$0$MLLiveHomeFragment();
        } else {
            showLiveInitLoading();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onHiddenChanged(boolean z) {
        super.onHiddenChanged(z);
        if (!z) {
            initImmersionBar();
        }
    }

    public void initImmersionBar() {
        ImmersionBar.with(getActivity()).statusBarDarkFont(true).init();
    }

    @Override // com.slzhibo.library.base.BaseFragment, com.slzhibo.library.utils.rxlifecycle2.components.support.RxFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        this.mPresenter.updateLiveConfig();
    }

    @Override // com.seven.movie.live.mvp.contract.ILiveHomeView
    public void showLiveInitLoading() {
        StateView stateView = this.mStateView;
        if (stateView != null) {
            stateView.showLoading();
        }
    }

    @Override // com.seven.movie.live.mvp.contract.ILiveHomeView
    public void hiddenLiveIntLoading() {
        lambda$initListener$0$MLLiveHomeFragment();
    }

    @Override // com.slzhibo.library.base.BaseFragment, com.slzhibo.library.utils.rxlifecycle2.components.support.RxFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this.mPresenter.onDestroy();
    }
}
