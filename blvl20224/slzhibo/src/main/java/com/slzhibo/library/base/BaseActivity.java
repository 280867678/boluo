package com.slzhibo.library.base;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Bundle;
import android.support.annotation.DrawableRes;
import android.support.annotation.LayoutRes;
import android.support.annotation.Nullable;
import android.support.annotation.StringRes;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.R$id;
import com.slzhibo.library.model.event.BaseEvent;
import com.slzhibo.library.service.NetworkChangeReceiver;
import com.slzhibo.library.ui.activity.live.SLLiveActivity;
import com.slzhibo.library.ui.view.dialog.alert.LiveKickOutDialog;
import com.slzhibo.library.ui.view.dialog.alert.TokenInvalidDialog;
import com.slzhibo.library.ui.view.widget.StateView;
import com.slzhibo.library.ui.view.widget.titlebar.BGATitleBar;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.immersionbar.ImmersionBar;
import com.slzhibo.library.utils.language.MultiLanguageUtil;
import com.slzhibo.library.utils.rxlifecycle2.components.support.RxAppCompatActivity;
import e.b.a.b.s;
import e.t.a.e.a;
import e.t.a.i.a0;
import f.a.a0.e;
import f.a.m;
import h.a.a.l;
import java.util.concurrent.TimeUnit;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes.dex */
public abstract class BaseActivity<T extends e.t.a.e.a> extends RxAppCompatActivity implements NetworkChangeReceiver.a {
    public static boolean m = false;

    /* renamed from: b  reason: collision with root package name */
    public Activity f3099b;

    /* renamed from: c  reason: collision with root package name */
    public Context f3100c;

    /* renamed from: d  reason: collision with root package name */
    public T f3101d;

    /* renamed from: e  reason: collision with root package name */
    public ImmersionBar f3102e;

    /* renamed from: f  reason: collision with root package name */
    public StateView f3103f;

    /* renamed from: g  reason: collision with root package name */
    public NetworkChangeReceiver f3104g;

    /* renamed from: h  reason: collision with root package name */
    public int f3105h = 1;

    /* renamed from: i  reason: collision with root package name */
    public b f3106i;
    public c j;
    public f.a.y.a k;
    public View l;

    /* loaded from: classes2.dex */
    public class a implements e<Long> {
        public a() {
        }

        /* renamed from: a */
        public void accept(Long l) throws Exception {
            BaseActivity.this.U();
        }
    }

    /* loaded from: classes2.dex */
    public class b extends BroadcastReceiver {
        public b() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent != null && TextUtils.equals(intent.getAction(), ConstantUtils.LIVE_KICK_OUT_ACTION)) {
                BaseActivity.this.h(intent.getStringExtra(ConstantUtils.RESULT_ITEM));
            }
        }

        public /* synthetic */ b(BaseActivity baseActivity, a aVar) {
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
                BaseActivity.this.d0();
            }
        }

        public /* synthetic */ c(BaseActivity baseActivity, a aVar) {
            this();
        }
    }

    /* loaded from: classes2.dex */
    public class d implements BGATitleBar.e {

        /* renamed from: a  reason: collision with root package name */
        public BGATitleBar f3110a;

        /* renamed from: b  reason: collision with root package name */
        public View.OnClickListener f3111b;

        /* renamed from: c  reason: collision with root package name */
        public View.OnClickListener f3112c;

        public d() {
        }

        @Override // com.slzhibo.library.ui.view.widget.titlebar.BGATitleBar.e
        public void a() {
            BaseActivity.this.onBackPressed();
        }

        @Override // com.slzhibo.library.ui.view.widget.titlebar.BGATitleBar.e
        public void b() {
        }

        @Override // com.slzhibo.library.ui.view.widget.titlebar.BGATitleBar.e
        public void c() {
            BGATitleBar bGATitleBar;
            View.OnClickListener onClickListener = this.f3111b;
            if (onClickListener != null && (bGATitleBar = this.f3110a) != null) {
                onClickListener.onClick(bGATitleBar.getRightCtv());
            }
        }

        @Override // com.slzhibo.library.ui.view.widget.titlebar.BGATitleBar.e
        public void d() {
            BGATitleBar bGATitleBar;
            View.OnClickListener onClickListener = this.f3112c;
            if (onClickListener != null && (bGATitleBar = this.f3110a) != null) {
                onClickListener.onClick(bGATitleBar.getRightSecondaryCtv());
            }
        }

        public d(BGATitleBar bGATitleBar, View.OnClickListener onClickListener) {
            this.f3110a = bGATitleBar;
            this.f3111b = onClickListener;
        }
    }

    @LayoutRes
    public abstract int B();

    public void C() {
        View findViewById = findViewById(R$id.title_top_view);
        float f2 = 0.0f;
        if (findViewById == null) {
            this.f3102e = ImmersionBar.with(this);
            ImmersionBar immersionBar = this.f3102e;
            if (!ImmersionBar.isSupportStatusBarDarkFont()) {
                f2 = 0.2f;
            }
            immersionBar.statusBarDarkFont(true, f2).init();
            return;
        }
        this.f3102e = ImmersionBar.with(this);
        ImmersionBar titleBar = this.f3102e.titleBar(findViewById);
        if (!ImmersionBar.isSupportStatusBarDarkFont()) {
            f2 = 0.2f;
        }
        titleBar.statusBarDarkFont(true, f2).init();
    }

    public void G() {
    }

    public final void N() {
        if (this.f3099b instanceof SLLiveActivity) {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
            this.f3104g = new NetworkChangeReceiver();
            this.f3104g.a(this);
            registerReceiver(this.f3104g, intentFilter);
        }
    }

    public View Q() {
        return null;
    }

    public boolean R() {
        return false;
    }

    public void U() {
    }

    public final void V() {
        f.a.y.a aVar = this.k;
        if (aVar != null) {
            aVar.a();
            this.k = null;
        }
    }

    public final void a0() {
        b0();
        c0();
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        super.attachBaseContext(MultiLanguageUtil.getInstance().attachBaseContext(context));
    }

    public void b(Class<? extends Activity> cls) {
        if (AppUtils.isLogin(this.f3100c)) {
            startActivity(new Intent(this, cls));
        }
    }

    public final void b0() {
        IntentFilter intentFilter = new IntentFilter(ConstantUtils.LIVE_KICK_OUT_ACTION);
        this.f3106i = new b(this, null);
        registerReceiver(this.f3106i, intentFilter);
    }

    public void c(Class<? extends Activity> cls) {
        if (AppUtils.isConsumptionPermissionUser(this.f3100c)) {
            startActivity(new Intent(this, cls));
        }
    }

    public final void c0() {
        IntentFilter intentFilter = new IntentFilter(ConstantUtils.LIVE_TOKEN_INVALID_ACTION);
        this.j = new c(this, null);
        registerReceiver(this.j, intentFilter);
    }

    public void d(String str) {
        BGATitleBar bGATitleBar = (BGATitleBar) findViewById(R$id.tb_prepare_title_bar);
        if (bGATitleBar != null) {
            bGATitleBar.c(R$drawable.fq_ic_title_back);
            bGATitleBar.d(str);
            setTitle(str);
            bGATitleBar.a(new d());
        }
    }

    public final void d0() {
        if (!AppUtils.isRunBackground(this.f3100c)) {
            TokenInvalidDialog.newInstance().show(getSupportFragmentManager());
        }
    }

    public final void e0() {
        f0();
        g0();
    }

    public final void f0() {
        b bVar = this.f3106i;
        if (bVar != null) {
            unregisterReceiver(bVar);
        }
    }

    public final void g0() {
        c cVar = this.j;
        if (cVar != null) {
            unregisterReceiver(cVar);
        }
    }

    @Override // android.support.v7.app.AppCompatActivity, android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        Resources resources = super.getResources();
        if (resources.getConfiguration().fontScale != 1.0f) {
            Configuration configuration = new Configuration();
            configuration.setToDefaults();
            resources.updateConfiguration(configuration, resources.getDisplayMetrics());
        }
        return resources;
    }

    @Override // com.slzhibo.library.service.NetworkChangeReceiver.a
    public void h(int i2) {
    }

    public final void h(String str) {
        if (!AppUtils.isRunBackground(this.f3100c)) {
            LiveKickOutDialog.a(str).show(getSupportFragmentManager());
        }
    }

    public void i(String str) {
        s.a(str);
    }

    public void initData() {
    }

    public abstract void initView(Bundle bundle);

    public void j(@StringRes int i2) {
        i(getString(i2));
    }

    @Override // android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        if (configuration.fontScale != 1.0f) {
            getResources();
        }
        super.onConfigurationChanged(configuration);
    }

    @Override // com.slzhibo.library.utils.rxlifecycle2.components.support.RxAppCompatActivity, android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity, android.support.v4.app.SupportActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        getWindow().setFlags(8192, 8192);
        super.onCreate(bundle);
        a(bundle);
    }

    @Override // com.slzhibo.library.utils.rxlifecycle2.components.support.RxAppCompatActivity, android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        h.a.a.c.d().d(this);
        V();
        e0();
        NetworkChangeReceiver networkChangeReceiver = this.f3104g;
        if (networkChangeReceiver != null) {
            unregisterReceiver(networkChangeReceiver);
        }
        T t = this.f3101d;
        if (t != null) {
            t.b();
        }
    }

    @l(threadMode = ThreadMode.MAIN)
    public void onEventMainThread(BaseEvent baseEvent) {
    }

    @l(sticky = true, threadMode = ThreadMode.MAIN)
    public void onEventMainThreadSticky(BaseEvent baseEvent) {
    }

    @Override // com.slzhibo.library.utils.rxlifecycle2.components.support.RxAppCompatActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        if (R()) {
            if (this.k == null) {
                this.k = new f.a.y.a();
            }
            this.k.b(m.a(300L, 300L, TimeUnit.SECONDS).a(f.a.x.c.a.a()).b(new a()));
        }
    }

    @Override // com.slzhibo.library.utils.rxlifecycle2.components.support.RxAppCompatActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        if (R()) {
            V();
        }
    }

    @Override // com.slzhibo.library.utils.rxlifecycle2.components.support.RxAppCompatActivity, android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onStart() {
        try {
            super.onStart();
        } catch (Exception unused) {
        }
    }

    public abstract T z();

    public void i(@StringRes int i2) {
        d(getString(i2));
    }

    public final void a(Bundle bundle) {
        getClass().getSimpleName();
        this.f3099b = this;
        this.f3100c = this;
        h.a.a.c.d().c(this);
        getLayoutInflater();
        this.l = LayoutInflater.from(this).inflate(B(), (ViewGroup) null);
        setContentView(this.l);
        a0.b(this);
        N();
        this.f3103f = Q() != null ? StateView.e(Q()) : StateView.a(this);
        C();
        this.f3101d = z();
        initView(bundle);
        initData();
        G();
        a0();
    }

    public void c(String str) {
        BGATitleBar bGATitleBar = (BGATitleBar) findViewById(R$id.tb_prepare_title_bar);
        if (bGATitleBar != null) {
            bGATitleBar.c(str);
        }
    }

    public void a(Class<? extends Activity> cls) {
        startActivity(new Intent(this, cls));
    }

    public void a(@DrawableRes int i2, String str) {
        a(i2, str, "", null);
    }

    public void a(@DrawableRes int i2, String str, String str2, View.OnClickListener onClickListener) {
        BGATitleBar bGATitleBar = (BGATitleBar) findViewById(R$id.tb_prepare_title_bar);
        if (bGATitleBar != null) {
            bGATitleBar.c(i2);
            bGATitleBar.d(str);
            bGATitleBar.c(str2);
            bGATitleBar.a(new d(bGATitleBar, onClickListener));
        }
    }

    public void a(String str, String str2, View.OnClickListener onClickListener) {
        BGATitleBar bGATitleBar = (BGATitleBar) findViewById(R$id.tb_prepare_title_bar);
        if (bGATitleBar != null) {
            bGATitleBar.c(R$drawable.fq_ic_title_back);
            bGATitleBar.d(str);
            setTitle(str);
            bGATitleBar.c(str2);
            bGATitleBar.a(new d(bGATitleBar, onClickListener));
        }
    }

    public void a(String str, @DrawableRes int i2, View.OnClickListener onClickListener) {
        BGATitleBar bGATitleBar = (BGATitleBar) findViewById(R$id.tb_prepare_title_bar);
        if (bGATitleBar != null) {
            bGATitleBar.c(R$drawable.fq_ic_title_back);
            bGATitleBar.d(str);
            setTitle(str);
            bGATitleBar.e(i2);
            bGATitleBar.a(new d(bGATitleBar, onClickListener));
        }
    }

    public void a(@StringRes int i2, @StringRes int i3, View.OnClickListener onClickListener) {
        a(getString(i2), getString(i3), onClickListener);
    }
}
