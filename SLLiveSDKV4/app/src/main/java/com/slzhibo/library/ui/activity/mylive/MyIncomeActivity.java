package com.slzhibo.library.ui.activity.mylive;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.base.BaseActivity;
import com.slzhibo.library.ui.presenter.MyIncomePresenter;
import com.slzhibo.library.ui.view.iview.IMyIncomeView;

/* loaded from: classes3.dex */
public class MyIncomeActivity extends BaseActivity<MyIncomePresenter> implements IMyIncomeView {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void lambda$initListener$0(View view) {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void lambda$initListener$1(View view) {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.slzhibo.library.base.BaseActivity
    public MyIncomePresenter createPresenter() {
        return new MyIncomePresenter(this.mContext, this);
    }

    @Override // com.slzhibo.library.base.BaseActivity
    protected int getLayoutId() {
        return R$layout.fq_activity_my_income;
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void initView(Bundle bundle) {
        setActivityTitle(R$string.fq_my_live_my_income);
        TextView textView = (TextView) findViewById(R$id.tv_number);
        ((MyIncomePresenter) this.mPresenter).initData();
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void initListener() {
        super.initListener();
        findViewById(R$id.tv_convert).setOnClickListener($$Lambda$MyIncomeActivity$f69FmkFcqQ7ik3TTYso_wgTiWL8.INSTANCE);
        findViewById(R$id.tv_withdraw).setOnClickListener($$Lambda$MyIncomeActivity$lfYpkh5R_1e3qVYjlNOWjbQww_M.INSTANCE);
    }
}
