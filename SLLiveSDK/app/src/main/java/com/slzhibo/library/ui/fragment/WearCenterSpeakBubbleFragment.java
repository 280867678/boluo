package com.slzhibo.library.ui.fragment;

import android.os.Bundle;
//import android.support.annotation.Nullable;
import android.view.View;

import androidx.annotation.Nullable;

import com.slzhibo.library.R;
//import com.slzhibo.library.R$layout;
import com.slzhibo.library.base.BaseFragment;
import com.slzhibo.library.ui.presenter.WearCenterPresenter;

public class WearCenterSpeakBubbleFragment extends BaseFragment {
    /* access modifiers changed from: protected */
    @Override // com.slzhibo.library.base.BaseFragment
    public WearCenterPresenter createPresenter() {
        return null;
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public void initView(View view, @Nullable Bundle bundle) {
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public int getLayoutId() {
        return R.layout.fq_achieve_fragment_speak_bubble;
    }

    /* access modifiers changed from: protected */
    @Override // com.slzhibo.library.base.BaseFragment
    public View injectStateView(View view) {
        return view.findViewById(R.id.fl_content_view);
    }
}
