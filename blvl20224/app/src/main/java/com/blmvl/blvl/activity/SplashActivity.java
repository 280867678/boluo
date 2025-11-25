package com.blmvl.blvl.activity;

import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.os.Handler;
import android.os.Message;
import android.support.annotation.NonNull;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.blmvl.blvl.AppContext;
import com.blmvl.blvl.activity.SplashActivity;
import com.blmvl.blvl.bean.ConfigBean;
import com.blmvl.blvl.bean.LiveBaseInfoBean;
import com.blmvl.blvl.bean.OpenScreenAdBean;
import com.blmvl.blvl.bean.UserBean;
import com.blmvl.blvl.service.DownloadAdImgService;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.comod.baselib.view.CountDownProgressView;
import com.gyf.immersionbar.BarHide;
import com.lzy.okgo.OkGo;
import com.lzy.okgo.callback.StringCallback;
import com.lzy.okgo.model.Response;
import com.slzhibo.library.SLLiveSDK;
import com.slzhibo.library.model.UserEntity;
import com.tencent.qcloud.core.util.IOUtils;
import e.c.a.f.n0;
import e.c.a.k.b0;
import e.c.a.k.j;
import e.c.a.k.n;
import e.c.a.k.p;
import e.c.a.k.v;
import e.c.a.k.x;
import e.f.a.d.j0;
import e.f.a.d.m0;
import e.f.a.d.p0;
import e.f.a.d.t;
import e.f.a.d.y;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import me.pzyhe.gdlrup.R;
import pub.devrel.easypermissions.EasyPermissions;

/* loaded from: classes.dex */
public class SplashActivity extends AbsActivity implements EasyPermissions.PermissionCallbacks {

    /* renamed from: b  reason: collision with root package name */
    public ImageView f497b;

    /* renamed from: c  reason: collision with root package name */
    public CountDownProgressView f498c;

    /* renamed from: d  reason: collision with root package name */
    public TextView f499d;

    /* renamed from: e  reason: collision with root package name */
    public RelativeLayout f500e;

    /* renamed from: f  reason: collision with root package name */
    public List<String> f501f;

    /* renamed from: g  reason: collision with root package name */
    public Handler f502g;

    /* renamed from: h  reason: collision with root package name */
    public Dialog f503h;

    /* renamed from: i  reason: collision with root package name */
    public n0 f504i;
    public f j;
    public n0.b k = new c();

    /* loaded from: classes.dex */
    public class a extends StringCallback {
        public a() {
        }

        @Override // com.lzy.okgo.callback.Callback
        public void onSuccess(Response<String> response) {
            if (response != null) {
                String body = response.body();
                if (!TextUtils.isEmpty(body)) {
                    String[] split = body.split(",");
                    if (split.length > 0) {
                        for (int i2 = 0; i2 < split.length; i2++) {
                            split[i2] = split[i2].replaceAll(IOUtils.LINE_SEPARATOR_UNIX, "");
                        }
                        SplashActivity.this.a(split, 0, 2);
                    }
                }
            }
        }
    }

    /* loaded from: classes.dex */
    public class b extends e.c.a.h.a<ConfigBean> {
        public b() {
        }

        public void a(ConfigBean configBean) {
            try {
                if (configBean != null) {
                    SplashActivity.this.a(configBean);
                    if (configBean.getVersion() == null || e.f.a.d.n0.c(AppContext.a(), configBean.getVersion().getVersion())) {
                        SplashActivity.this.Q();
                        return;
                    }
                    if (SplashActivity.this.f504i == null) {
                        SplashActivity.this.f504i = new n0(SplashActivity.this, configBean.getVersion());
                    }
                    SplashActivity.this.f504i.a(SplashActivity.this.k);
                    p.a(SplashActivity.this, SplashActivity.this.f504i);
                    return;
                }
                SplashActivity.this.N();
            } catch (Exception e2) {
                e2.printStackTrace();
                SplashActivity.this.N();
            }
        }
    }

    /* loaded from: classes.dex */
    public class c implements n0.b {
        public c() {
        }

        @Override // e.c.a.f.n0.b
        public void a(String str) {
        }

        @Override // e.c.a.f.n0.b
        public void onCancel() {
            p.a(SplashActivity.this.f504i);
            SplashActivity.this.Q();
        }
    }

    /* loaded from: classes.dex */
    public class d extends e.c.a.h.a<UserBean> {
        public d() {
        }

        public void a(UserBean userBean) {
            LiveBaseInfoBean liveBaseInfoBean;
            try {
                if (userBean != null) {
                    String r = b0.D().r();
                    if (!TextUtils.isEmpty(r)) {
                        JSONObject parseObject = JSON.parseObject(r);
                        if (parseObject.containsKey("zbInfo")) {
                            String string = parseObject.getString("zbInfo");
                            if (!TextUtils.isEmpty(string) && (liveBaseInfoBean = (LiveBaseInfoBean) JSON.parseObject(string, LiveBaseInfoBean.class)) != null) {
                                SplashActivity.this.a(liveBaseInfoBean);
                            }
                        }
                    }
                    SplashActivity.this.k0();
                    SplashActivity.this.j0();
                } else {
                    SplashActivity.this.N();
                }
                x.b().a((x.b) null);
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    /* loaded from: classes.dex */
    public class e implements SLLiveSDK.SLLiveSDKCallbackListener {

        /* loaded from: classes.dex */
        public class a extends e.c.a.h.a<UserBean> {
            public a(e eVar) {
            }

            public void a(UserBean userBean) {
            }
        }

        public e(SplashActivity splashActivity) {
        }

        @Override // com.slzhibo.library.SLLiveSDK.SLLiveSDKCallbackListener
        public void onAdClickListener(Context context, String str) {
            t.a("----------onAdClickListener--------");
        }

        @Override // com.slzhibo.library.SLLiveSDK.SLLiveSDKCallbackListener
        public void onAdvChannelHitsListener(Context context, String str, String str2) {
        }

        @Override // com.slzhibo.library.SLLiveSDK.SLLiveSDKCallbackListener
        public void onAdvChannelListener(Context context, String str, SLLiveSDK.OnAdvChannelCallbackListener onAdvChannelCallbackListener) {
        }

        @Override // com.slzhibo.library.SLLiveSDK.SLLiveSDKCallbackListener
        public void onAdvChannelLiveNoticeListener(Context context, SLLiveSDK.OnAdvChannelCallbackListener onAdvChannelCallbackListener) {
        }

        @Override // com.slzhibo.library.SLLiveSDK.SLLiveSDKCallbackListener
        public void onAppCommonCallbackListener(Context context, int i2, SLLiveSDK.OnCommonCallbackListener onCommonCallbackListener) {
        }

        @Override // com.slzhibo.library.SLLiveSDK.SLLiveSDKCallbackListener
        public boolean onEnterLivePermissionListener(Context context, int i2) {
            if (i2 != 1) {
                return false;
            }
            j.a(context);
            return false;
        }

        @Override // com.slzhibo.library.SLLiveSDK.SLLiveSDKCallbackListener
        public void onGiftRechargeListener(Context context) {
            t.a("----------onGiftRechargeListener--------");
            CoinRechargeActivity.a(context);
        }

        @Override // com.slzhibo.library.SLLiveSDK.SLLiveSDKCallbackListener
        public void onIncomeWithdrawalListener(Context context) {
            t.a("----------onIncomeWithdrawalListener--------");
        }

        @Override // com.slzhibo.library.SLLiveSDK.SLLiveSDKCallbackListener
        public void onLiveGameJSListener(Context context, String str) {
        }

        @Override // com.slzhibo.library.SLLiveSDK.SLLiveSDKCallbackListener
        public void onLoginListener(Context context) {
            t.a("----------onLoginListener--------");
            e.c.a.i.d.b(new a(this));
        }

        @Override // com.slzhibo.library.SLLiveSDK.SLLiveSDKCallbackListener
        public void onScoreListener(Context context) {
        }

        @Override // com.slzhibo.library.SLLiveSDK.SLLiveSDKCallbackListener
        public void onUserHomepageListener(Context context, UserEntity userEntity) {
            if (userEntity != null) {
                try {
                    HomePageActivity.a(context, Integer.parseInt(userEntity.getUserId()));
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            }
        }

        @Override // com.slzhibo.library.SLLiveSDK.SLLiveSDKCallbackListener
        public void onUserOfflineListener(Context context) {
            t.a("----------onUserOfflineListener--------");
        }
    }

    /* loaded from: classes.dex */
    public class f extends CountDownTimer {
        public f(long j, long j2) {
            super(j, j2);
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
            SplashActivity.this.f499d.setText(SplashActivity.this.getResources().getString(R.string.enter_app));
        }

        @Override // android.os.CountDownTimer
        public void onTick(long j) {
            SplashActivity.this.f499d.setText(String.format("%sS", String.valueOf(((int) ((j - 1) / 1000)) + 1)));
        }
    }

    /* loaded from: classes.dex */
    public class g extends Handler {
        public g() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            int i2 = message.what;
            if (i2 == 0) {
                SplashActivity.this.b0();
            } else if (i2 == 1) {
                try {
                    int i3 = message.arg1 + 1;
                    String[] strArr = (String[]) message.obj;
                    if (i3 < strArr.length) {
                        SplashActivity.this.a(strArr, i3, i2);
                    } else {
                        SplashActivity.this.a0();
                    }
                } catch (Exception e2) {
                    e2.printStackTrace();
                    SplashActivity.this.a0();
                }
            } else if (i2 == 2) {
                try {
                    int i4 = message.arg1 + 1;
                    String[] strArr2 = (String[]) message.obj;
                    if (i4 < strArr2.length) {
                        SplashActivity.this.a(strArr2, i4, i2);
                    }
                } catch (Exception e3) {
                    e3.printStackTrace();
                }
            } else if (i2 == 3) {
                SplashActivity.this.R();
            }
        }

        public /* synthetic */ g(SplashActivity splashActivity, a aVar) {
            this();
        }
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    public void B() {
        e.k.a.g b2 = e.k.a.g.b(this);
        b2.D();
        b2.a(BarHide.FLAG_HIDE_BAR);
        b2.J();
        b2.b(true);
        b2.w();
    }

    public final void G() {
        V();
    }

    public final void N() {
        m0.c(this, getResources().getString(R.string.get_data_fail));
        p.a(this.f503h);
    }

    public final void Q() {
        e.c.a.i.d.b(new d());
    }

    public final void R() {
        e.c.a.i.d.a(new b());
    }

    public final void U() {
        new Thread(new Runnable() { // from class: e.c.a.c.k1
            @Override // java.lang.Runnable
            public final void run() {
                SplashActivity.this.e0();
            }
        }).start();
    }

    public final void V() {
        try {
            String[] strArr = {"android.permission.READ_PHONE_STATE", "android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.READ_EXTERNAL_STORAGE"};
            if (EasyPermissions.a(this, strArr)) {
                U();
            } else {
                EasyPermissions.a(this, getString(R.string.need_grant_permission_hint), 2000, strArr);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public final void a0() {
        OkGo.get("https://raw.githubusercontent.com/little-5/backup/master/polo.txt").execute(new a());
    }

    public final void b0() {
        String q = b0.D().q();
        if (!TextUtils.isEmpty(q)) {
            String[] split = q.split(",");
            if (split.length > 0) {
                a(split, 0, 1);
            } else {
                a0();
            }
        } else {
            a0();
        }
    }

    public final void c0() {
        final OpenScreenAdBean openScreenAdBean;
        try {
            String n = b0.D().n();
            if (!TextUtils.isEmpty(n) && (openScreenAdBean = (OpenScreenAdBean) JSON.parseObject(n, OpenScreenAdBean.class)) != null) {
                String local_path = openScreenAdBean.getLocal_path();
                if (!TextUtils.isEmpty(local_path)) {
                    File file = new File(local_path);
                    if (file.exists()) {
                        e.n.a.b.a(AppContext.a()).load(file).placeholder((int) R.mipmap.launch_screen).diskCacheStrategy(DiskCacheStrategy.ALL).into(this.f497b);
                    }
                }
                this.f497b.setOnClickListener(new View.OnClickListener() { // from class: e.c.a.c.g1
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        SplashActivity.this.a(openScreenAdBean, view);
                    }
                });
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public final void d0() {
        this.f497b = (ImageView) findViewById(R.id.img_splash);
        this.f498c = (CountDownProgressView) findViewById(R.id.progressView);
        this.f499d = (TextView) findViewById(R.id.tv_count_down);
        this.f500e = (RelativeLayout) findViewById(R.id.rl_enter);
        this.f500e.setEnabled(false);
        this.f499d.setEnabled(false);
        this.f499d.setOnClickListener(new View.OnClickListener() { // from class: e.c.a.c.l1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SplashActivity.this.a(view);
            }
        });
        this.f500e.setOnClickListener(new View.OnClickListener() { // from class: e.c.a.c.h1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SplashActivity.this.b(view);
            }
        });
        this.f500e.setVisibility(8);
    }

    public /* synthetic */ void e0() {
        try {
            String e2 = j0.e(this);
            String i2 = b0.D().i();
            if (!TextUtils.isEmpty(i2)) {
                if (TextUtils.isEmpty(e2)) {
                    j0.a(i2, this);
                    e2 = i2;
                }
            } else if (TextUtils.isEmpty(e2)) {
                e2 = j0.a(this);
            }
            b0.D().e(e2);
            this.f502g.sendEmptyMessage(3);
        } catch (Exception e3) {
            e3.printStackTrace();
        }
    }

    public /* synthetic */ void f0() {
        try {
            i0();
        } catch (Exception unused) {
            i0();
        }
    }

    public /* synthetic */ void g0() {
        this.f500e.setEnabled(true);
        this.f499d.setEnabled(true);
    }

    public final void h0() {
        if (y.a(this)) {
            p.a(this, this.f503h);
            new Thread(new Runnable() { // from class: e.c.a.c.j1
                @Override // java.lang.Runnable
                public final void run() {
                    SplashActivity.this.f0();
                }
            }).start();
            return;
        }
        p.a(this.f503h);
        m0.c(this, n.a((int) R.string.network_exception));
    }

    public final void i0() {
        Handler handler = this.f502g;
        if (handler != null) {
            Message obtainMessage = handler.obtainMessage();
            obtainMessage.what = 0;
            this.f502g.sendMessage(obtainMessage);
        }
    }

    public final void j0() {
        try {
            this.f500e.setVisibility(0);
            this.j = new f(3000L, 1000L);
            this.j.start();
            this.f498c.a(3000L, new e.f.a.c.b() { // from class: e.c.a.c.i1
                @Override // e.f.a.c.b
                public final void onFinish() {
                    SplashActivity.this.g0();
                }
            });
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public final void k0() {
        p.a(this.f503h);
    }

    @Override // android.support.v4.app.FragmentActivity, android.app.Activity, android.support.v4.app.ActivityCompat.OnRequestPermissionsResultCallback
    public void onRequestPermissionsResult(int i2, @NonNull String[] strArr, @NonNull int[] iArr) {
        super.onRequestPermissionsResult(i2, strArr, iArr);
        try {
            EasyPermissions.a(i2, strArr, iArr, this);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    public int z() {
        return R.layout.activity_splash;
    }

    public /* synthetic */ void b(View view) {
        try {
            MainActivity.a(this);
            finish();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public final void c(String[] strArr, int i2, int i3) {
        Handler handler = this.f502g;
        if (handler != null) {
            Message obtainMessage = handler.obtainMessage();
            obtainMessage.what = i3;
            obtainMessage.arg1 = i2;
            obtainMessage.obj = strArr;
            this.f502g.sendMessage(obtainMessage);
        }
    }

    public final void h(String str) {
        try {
            if (this.f501f != null) {
                this.f501f.add(str);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public final void i(String str) throws IOException {
        t.a("线路检测url后----->" + str);
        OkGo.get(str).execute();
        b0.D().b(str);
        runOnUiThread(new Runnable() { // from class: e.c.a.c.a
            @Override // java.lang.Runnable
            public final void run() {
                SplashActivity.this.G();
            }
        });
    }

    public /* synthetic */ void b(String[] strArr, int i2, int i3) {
        if (strArr != null && strArr.length != 0) {
            String str = strArr[i2];
            try {
                if (!TextUtils.isEmpty(str)) {
                    i(str);
                } else {
                    c(strArr, i2, i3);
                }
            } catch (Exception e2) {
                e2.printStackTrace();
                c(strArr, i2, i3);
                if (!TextUtils.isEmpty(str)) {
                    h(str);
                }
            }
        }
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    public void a(Bundle bundle) {
        d0();
        this.f502g = new g(this, null);
        this.f501f = new ArrayList();
        this.f503h = p.a(this);
        c0();
        h0();
        v.a("BL_SPLASH_PAGE");
    }

    public /* synthetic */ void a(View view) {
        try {
            MainActivity.a(this);
            finish();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @Override // pub.devrel.easypermissions.EasyPermissions.PermissionCallbacks
    public void b(int i2, @NonNull List<String> list) {
        if (i2 == 2000) {
            try {
                if (list.size() == 3) {
                    U();
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    public /* synthetic */ void a(OpenScreenAdBean openScreenAdBean, View view) {
        try {
            String jump_url = openScreenAdBean.getJump_url();
            if (!TextUtils.isEmpty(jump_url)) {
                p0.a(this, jump_url);
            }
            v.a("BL_OPEN_SCREEN_AD_CLICK");
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public final void a(final String[] strArr, final int i2, final int i3) {
        new Thread(new Runnable() { // from class: e.c.a.c.m1
            @Override // java.lang.Runnable
            public final void run() {
                SplashActivity.this.b(strArr, i2, i3);
            }
        }).start();
    }

    @Override // pub.devrel.easypermissions.EasyPermissions.PermissionCallbacks
    public void a(int i2, @NonNull List<String> list) {
        if (i2 == 2000) {
            try {
                m0.c(this, getString(R.string.refuse_grant_permission_hint));
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    public final void a(ConfigBean configBean) {
        try {
            String openScreenAdImg = configBean.getOpenScreenAdImg();
            if (!TextUtils.isEmpty(openScreenAdImg)) {
                String openScreenAdUrl = configBean.getOpenScreenAdUrl();
                int openScreenAdType = configBean.getOpenScreenAdType();
                OpenScreenAdBean openScreenAdBean = new OpenScreenAdBean();
                openScreenAdBean.setImg_url(openScreenAdImg);
                openScreenAdBean.setJump_url(openScreenAdUrl);
                openScreenAdBean.setType(String.valueOf(openScreenAdType));
                Intent intent = new Intent(this, DownloadAdImgService.class);
                intent.putExtra("open_screen_ad", openScreenAdBean);
                startService(intent);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public final void a(LiveBaseInfoBean liveBaseInfoBean) {
        SLLiveSDK.getSingleton().initSDK(AppContext.a(), liveBaseInfoBean.getApp_id(), liveBaseInfoBean.getApp_key(), liveBaseInfoBean.getApp_name(), liveBaseInfoBean.getBase_api_url(), liveBaseInfoBean.getUpload_url(), liveBaseInfoBean.getDownload_url(), liveBaseInfoBean.getBranch_channel_id(), "", true, false, true, liveBaseInfoBean.getGame_channel(), "", liveBaseInfoBean.getReport_url(), new e(this));
    }
}
