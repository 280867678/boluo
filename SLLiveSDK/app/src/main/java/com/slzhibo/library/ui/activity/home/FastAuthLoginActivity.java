package com.slzhibo.library.ui.activity.home;

import android.content.ComponentName;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import com.blankj.utilcode.util.AppUtils;
//import com.slzhibo.library.R$drawable;
//import com.slzhibo.library.R$id;
//import com.slzhibo.library.R$layout;
//import com.slzhibo.library.R$string;
import com.slzhibo.library.R;
import com.slzhibo.library.base.BaseActivity;
import com.slzhibo.library.base.BasePresenter;
import com.slzhibo.library.http.ApiRetrofit;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.function.HttpResultFunction;
import com.slzhibo.library.http.function.ServerResultFunction;
import com.slzhibo.library.model.FastLoginEntity;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.live.SimpleRxObserver;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;

public class FastAuthLoginActivity extends BaseActivity {
    private String accessToken;
    private ImageView ivTypeLogo;

    /* access modifiers changed from: protected */
    @Override // com.slzhibo.library.base.BaseActivity
    public BasePresenter createPresenter() {
        return null;
    }

    /* access modifiers changed from: protected */
    @Override // com.slzhibo.library.base.BaseActivity
    public int getLayoutId() {
        return R.layout.fq_activity_fast_auth_login;
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void initView(Bundle bundle) {
        this.accessToken = getIntent().getStringExtra(ConstantUtils.LOGIN_ACCESS_TOKEN);
        String stringExtra = getIntent().getStringExtra(ConstantUtils.LOGIN_TYPE_LOGO);
        this.ivTypeLogo = (ImageView) findViewById(R.id.iv_type_logo);
        if (!TextUtils.isEmpty(stringExtra)) {
            GlideUtils.loadAvatar(this.mContext, this.ivTypeLogo, stringExtra, R.drawable.fq_ic_login_sapgui);
        }
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void initListener() {
        super.initListener();
        findViewById(R.id.tv_auth_login).setOnClickListener(new View.OnClickListener() {
            /* class com.slzhibo.library.ui.activity.home.FastAuthLoginActivity.AnonymousClass1 */

            public void onClick(View view) {
                if (!TextUtils.isEmpty(FastAuthLoginActivity.this.accessToken)) {
                    FastAuthLoginActivity.this.initFastLoginRequest();
                } else {
                    FastAuthLoginActivity.this.dealFailLogin();
                }
            }
        });
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void initFastLoginRequest() {
        ApiRetrofit.getInstance().getApiService().authorizedLoginService(new RequestParams().getAuthorizedLoginParams(this.accessToken)).map(new ServerResultFunction<FastLoginEntity>() {
            /* class com.slzhibo.library.ui.activity.home.FastAuthLoginActivity.AnonymousClass3 */
        }).onErrorResumeNext(new HttpResultFunction()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SimpleRxObserver<FastLoginEntity>(false) {
            /* class com.slzhibo.library.ui.activity.home.FastAuthLoginActivity.AnonymousClass2 */

            @Override // io.reactivex.Observer, com.slzhibo.library.utils.live.SimpleRxObserver
            public void onSubscribe(Disposable disposable) {
                super.onSubscribe(disposable);
            }

            public void accept(FastLoginEntity fastLoginEntity) {
                if (fastLoginEntity != null) {
                    FastAuthLoginActivity.this.toStartLive(fastLoginEntity.accessToken);
                }
            }

            @Override // io.reactivex.Observer, com.slzhibo.library.utils.live.SimpleRxObserver
            public void onError(Throwable th) {
                super.onError(th);
                FastAuthLoginActivity.this.dealFailLogin();
            }
        });
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void toStartLive(String str) {
        if (AppUtils.isAppInstalled("com.livesdk.livebroadcast")) {
            try {
                Intent intent = new Intent();
                intent.setComponent(new ComponentName("com.livesdk.livebroadcast", "com.livesdk.login.library.LoginActivity"));
                intent.putExtra(ConstantUtils.LOGIN_ACCESS_TOKEN, str);
                startActivity(intent);
                finish();
            } catch (Exception e) {
                e.printStackTrace();
                dealFailLogin();
            }
        } else {
            dealFailLogin();
        }
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void dealFailLogin() {
        showToast(R.string.fq_fast_auth_login_error_tips);
        finish();
    }
}
