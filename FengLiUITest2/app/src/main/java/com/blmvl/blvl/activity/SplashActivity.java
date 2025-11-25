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
import com.blmvl.blvl.R;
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
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import p068e.p104c.p105a.p109f.UpgradeDialog;
import p068e.p104c.p105a.p111h.CommonCallback;
import p068e.p104c.p105a.p112i.HttpUtil;
import p068e.p104c.p105a.p114k.CustomDialogUtil;
import p068e.p104c.p105a.p114k.CustomWordUtil;
import p068e.p104c.p105a.p114k.DialogUtil;
import p068e.p104c.p105a.p114k.LogUtil;
import p068e.p104c.p105a.p114k.SpUtil;
import p068e.p131f.p132a.p135c.OnFinishListener;
import p068e.p131f.p132a.p136d.L;
import p068e.p131f.p132a.p136d.NetworkUtil;
import p068e.p131f.p132a.p136d.SystemUtil;
import p068e.p131f.p132a.p136d.ToastUtil;
import p068e.p131f.p132a.p136d.VersionUtil;
import p068e.p131f.p132a.p136d.WebViewUtil;
import p068e.p249k.p250a.ImmersionBar;
import p068e.p261n.p262a.GlideApp;
import pub.devrel.easypermissions.EasyPermissions;

/* loaded from: classes4.dex */
public class SplashActivity extends AbsActivity implements EasyPermissions.PermissionCallbacks {

    /* renamed from: b */
    public ImageView f779b;

    /* renamed from: c */
    public CountDownProgressView f780c;

    /* renamed from: d */
    public TextView f781d;

    /* renamed from: e */
    public RelativeLayout f782e;

    /* renamed from: f */
    public List<String> f783f;

    /* renamed from: g */
    public Handler f784g;

    /* renamed from: h */
    public Dialog f785h;

    /* renamed from: i */
    public UpgradeDialog f786i;

    /* renamed from: j */
    public CountDownTimerC0687f f787j;

    /* renamed from: k */
    public UpgradeDialog.AbstractC4151b f788k = new C0683c();

    /* renamed from: com.blmvl.blvl.activity.SplashActivity$a */
    /* loaded from: classes4.dex */
    public class C0681a extends StringCallback {
        public C0681a() {
        }

        @Override // com.lzy.okgo.callback.Callback
        public void onSuccess(Response<String> response) {
            if (response != null) {
                String body = response.body();
                if (!TextUtils.isEmpty(body)) {
                    String[] split = body.split(",");
                    if (split.length > 0) {
                        for (int i = 0; i < split.length; i++) {
                            split[i] = split[i].replaceAll(IOUtils.LINE_SEPARATOR_UNIX, "");
                        }
                        SplashActivity.this.m20843a(split, 0, 2);
                    }
                }
            }
        }
    }

    /* renamed from: com.blmvl.blvl.activity.SplashActivity$b */
    /* loaded from: classes4.dex */
    public class C0682b extends CommonCallback<ConfigBean> {
        public C0682b() {
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo9803a(ConfigBean configBean) {
            try {
                if (configBean != null) {
                    SplashActivity.this.m20846a(configBean);
                    if (configBean.getVersion() == null || VersionUtil.m9104c(AppContext.m21298a(), configBean.getVersion().getVersion())) {
                        SplashActivity.this.m20856Q();
                        return;
                    }
                    if (SplashActivity.this.f786i == null) {
                        SplashActivity.this.f786i = new UpgradeDialog(SplashActivity.this, configBean.getVersion());
                    }
                    SplashActivity.this.f786i.m9900a(SplashActivity.this.f788k);
                    DialogUtil.m9464a(SplashActivity.this, SplashActivity.this.f786i);
                    return;
                }
                SplashActivity.this.m20857N();
            } catch (Exception e) {
                e.printStackTrace();
                SplashActivity.this.m20857N();
            }
        }
    }

    /* renamed from: com.blmvl.blvl.activity.SplashActivity$c */
    /* loaded from: classes4.dex */
    public class C0683c implements UpgradeDialog.AbstractC4151b {
        public C0683c() {
        }

        @Override // p068e.p104c.p105a.p109f.UpgradeDialog.AbstractC4151b
        /* renamed from: a */
        public void mo9889a(String str) {
        }

        @Override // p068e.p104c.p105a.p109f.UpgradeDialog.AbstractC4151b
        public void onCancel() {
            DialogUtil.m9466a(SplashActivity.this.f786i);
            SplashActivity.this.m20856Q();
        }
    }

    /* renamed from: com.blmvl.blvl.activity.SplashActivity$d */
    /* loaded from: classes4.dex */
    public class C0684d extends CommonCallback<UserBean> {
        public C0684d() {
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo9803a(UserBean userBean) {
            LiveBaseInfoBean liveBaseInfoBean;
            try {
                if (userBean != null) {
                    String r = SpUtil.m9580D().m9529r();
                    if (!TextUtils.isEmpty(r)) {
                        JSONObject parseObject = JSON.parseObject(r);
                        if (parseObject.containsKey("zbInfo")) {
                            String string = parseObject.getString("zbInfo");
                            if (!TextUtils.isEmpty(string) && (liveBaseInfoBean = (LiveBaseInfoBean) JSON.parseObject(string, LiveBaseInfoBean.class)) != null) {
                                SplashActivity.this.m20845a(liveBaseInfoBean);
                            }
                        }
                    }
                    SplashActivity.this.m20819k0();
                    SplashActivity.this.m20820j0();
                    return;
                }
                SplashActivity.this.m20857N();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* renamed from: com.blmvl.blvl.activity.SplashActivity$e */
    /* loaded from: classes4.dex */
    public class C0685e implements SLLiveSDK.SLLiveSDKCallbackListener {

        /* renamed from: com.blmvl.blvl.activity.SplashActivity$e$a */
        /* loaded from: classes4.dex */
        public class C0686a extends CommonCallback<UserBean> {
            public C0686a(C0685e eVar) {
            }

            /* renamed from: a  reason: avoid collision after fix types in other method */
            public void mo9803a(UserBean userBean) {
            }
        }

        public C0685e(SplashActivity splashActivity) {
        }

        @Override // com.slzhibo.library.SLLiveSDK.SLLiveSDKCallbackListener
        public void onAdClickListener(Context context, String str) {
            L.m9086a("----------onAdClickListener--------");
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
        public void onAppCommonCallbackListener(Context context, int i, SLLiveSDK.OnCommonCallbackListener onCommonCallbackListener) {
        }

        @Override // com.slzhibo.library.SLLiveSDK.SLLiveSDKCallbackListener
        public boolean onEnterLivePermissionListener(Context context, int i) {
            if (i != 1) {
                return false;
            }
            CustomDialogUtil.m9490a(context);
            return false;
        }

        @Override // com.slzhibo.library.SLLiveSDK.SLLiveSDKCallbackListener
        public void onGiftRechargeListener(Context context) {
            L.m9086a("----------onGiftRechargeListener--------");
            CoinRechargeActivity.m21239a(context);
        }

        @Override // com.slzhibo.library.SLLiveSDK.SLLiveSDKCallbackListener
        public void onIncomeWithdrawalListener(Context context) {
            L.m9086a("----------onIncomeWithdrawalListener--------");
        }

        @Override // com.slzhibo.library.SLLiveSDK.SLLiveSDKCallbackListener
        public void onLiveGameJSListener(Context context, String str) {
        }

        @Override // com.slzhibo.library.SLLiveSDK.SLLiveSDKCallbackListener
        public void onLoginListener(Context context) {
            L.m9086a("----------onLoginListener--------");
            HttpUtil.m9741b(new C0686a(this));
        }

        @Override // com.slzhibo.library.SLLiveSDK.SLLiveSDKCallbackListener
        public void onScoreListener(Context context) {
        }

        @Override // com.slzhibo.library.SLLiveSDK.SLLiveSDKCallbackListener
        public void onUserHomepageListener(Context context, UserEntity userEntity) {
            if (userEntity != null) {
                try {
                    HomePageActivity.m21101a(context, Integer.parseInt(userEntity.getUserId()));
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }

        @Override // com.slzhibo.library.SLLiveSDK.SLLiveSDKCallbackListener
        public void onUserOfflineListener(Context context) {
            L.m9086a("----------onUserOfflineListener--------");
        }
    }

    /* renamed from: com.blmvl.blvl.activity.SplashActivity$f */
    /* loaded from: classes4.dex */
    public class CountDownTimerC0687f extends CountDownTimer {
        public CountDownTimerC0687f(long j, long j2) {
            super(j, j2);
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
            SplashActivity.this.f781d.setText(SplashActivity.this.getResources().getString(R.string.enter_app));
        }

        @Override // android.os.CountDownTimer
        public void onTick(long j) {
            SplashActivity.this.f781d.setText(String.format("%sS", String.valueOf(((int) ((j - 1) / 1000)) + 1)));
        }
    }

    /* renamed from: com.blmvl.blvl.activity.SplashActivity$g */
    /* loaded from: classes4.dex */
    public class HandlerC0688g extends Handler {
        public HandlerC0688g() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            int i = message.what;
            if (i == 0) {
                SplashActivity.this.m20838b0();
            } else if (i == 1) {
                try {
                    int i2 = message.arg1 + 1;
                    String[] strArr = (String[]) message.obj;
                    if (i2 < strArr.length) {
                        SplashActivity.this.m20843a(strArr, i2, i);
                    } else {
                        SplashActivity.this.m20842a0();
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                    SplashActivity.this.m20842a0();
                }
            } else if (i == 2) {
                try {
                    int i3 = message.arg1 + 1;
                    String[] strArr2 = (String[]) message.obj;
                    if (i3 < strArr2.length) {
                        SplashActivity.this.m20843a(strArr2, i3, i);
                    }
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            } else if (i == 3) {
                SplashActivity.this.m20855R();
            }
        }

        public /* synthetic */ HandlerC0688g(SplashActivity splashActivity, C0681a aVar) {
            this();
        }
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    /* renamed from: B */
    public void mo20622B() {
        ImmersionBar b = ImmersionBar.m5085b(this);
        b.m5112D();
        b.m5092a(BarHide.FLAG_HIDE_BAR);
        b.m5106J();
        b.m5083b(true);
        b.m5052w();
    }

    /* renamed from: G */
    public final void m20858G() {
        m20853V();
    }

    /* renamed from: N */
    public final void m20857N() {
        ToastUtil.m9109c(this, getResources().getString(R.string.get_data_fail));
        DialogUtil.m9466a(this.f785h);
    }

    /* renamed from: Q */
    public final void m20856Q() {
        HttpUtil.m9741b(new C0684d());
    }

    /* renamed from: R */
    public final void m20855R() {
        HttpUtil.m9770a(new C0682b());
    }

    /* renamed from: U */
    public final void m20854U() {
        new Thread(new Runnable() { // from class: e.c.a.c.j1
            @Override // java.lang.Runnable
            public final void run() {
                SplashActivity.this.m20831e0();
            }
        }).start();
    }

    /* renamed from: V */
    public final void m20853V() {
        try {
            String[] strArr = {"android.permission.READ_PHONE_STATE", "android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.READ_EXTERNAL_STORAGE"};
            if (EasyPermissions.m28a(this, strArr)) {
                m20854U();
            } else {
                EasyPermissions.m29a(this, getString(R.string.need_grant_permission_hint), 2000, strArr);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: a0 */
    public final void m20842a0() {
        OkGo.get("https://raw.githubusercontent.com/little-5/backup/master/polo.txt").execute(new C0681a());
    }

    /* renamed from: b0 */
    public final void m20838b0() {
        String q = SpUtil.m9580D().m9530q();
        if (!TextUtils.isEmpty(q)) {
            String[] split = q.split(",");
            if (split.length > 0) {
                m20843a(split, 0, 1);
            } else {
                m20842a0();
            }
        } else {
            m20842a0();
        }
    }

    /* renamed from: c0 */
    public final void m20835c0() {
        final OpenScreenAdBean openScreenAdBean;
        try {
            String n = SpUtil.m9580D().m9533n();
            if (!TextUtils.isEmpty(n) && (openScreenAdBean = (OpenScreenAdBean) JSON.parseObject(n, OpenScreenAdBean.class)) != null) {
                String local_path = openScreenAdBean.getLocal_path();
                if (!TextUtils.isEmpty(local_path)) {
                    File file = new File(local_path);
                    if (file.exists()) {
                        GlideApp.m4961a(AppContext.m21298a()).load(file).placeholder((int) R.mipmap.launch_screen).diskCacheStrategy(DiskCacheStrategy.ALL).into(this.f779b);
                    }
                }
                this.f779b.setOnClickListener(new View.OnClickListener() { // from class: e.c.a.c.f1
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        SplashActivity.this.m20844a(openScreenAdBean, view);
                    }
                });
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: d0 */
    public final void m20833d0() {
        this.f779b = (ImageView) findViewById(R.id.img_splash);
        this.f780c = (CountDownProgressView) findViewById(R.id.progressView);
        this.f781d = (TextView) findViewById(R.id.tv_count_down);
        this.f782e = (RelativeLayout) findViewById(R.id.rl_enter);
        this.f782e.setEnabled(false);
        this.f781d.setEnabled(false);
        this.f781d.setOnClickListener(new View.OnClickListener() { // from class: e.c.a.c.k1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SplashActivity.this.m20852a(view);
            }
        });
        this.f782e.setOnClickListener(new View.OnClickListener() { // from class: e.c.a.c.g1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SplashActivity.this.m20841b(view);
            }
        });
        this.f782e.setVisibility(8);
    }

    /* renamed from: e0 */
    public /* synthetic */ void m20831e0() {
        try {
            String e = SystemUtil.m9125e(this);
            String i = SpUtil.m9580D().m9542i();
            if (!TextUtils.isEmpty(i)) {
                if (TextUtils.isEmpty(e)) {
                    SystemUtil.m9131a(i, this);
                    e = i;
                }
            } else if (TextUtils.isEmpty(e)) {
                e = SystemUtil.m9132a(this);
            }
            SpUtil.m9580D().m9551e(e);
            this.f784g.sendEmptyMessage(3);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* renamed from: f0 */
    public /* synthetic */ void m20829f0() {
        try {
            m20821i0();
        } catch (Exception unused) {
            m20821i0();
        }
    }

    /* renamed from: g0 */
    public /* synthetic */ void m20827g0() {
        this.f782e.setEnabled(true);
        this.f781d.setEnabled(true);
    }

    /* renamed from: h0 */
    public final void m20824h0() {
        if (NetworkUtil.m9077a(this)) {
            DialogUtil.m9464a(this, this.f785h);
            new Thread(new Runnable() { // from class: e.c.a.c.i1
                @Override // java.lang.Runnable
                public final void run() {
                    SplashActivity.this.m20829f0();
                }
            }).start();
            return;
        }
        DialogUtil.m9466a(this.f785h);
        ToastUtil.m9109c(this, CustomWordUtil.m9470a((int) R.string.network_exception));
    }

    /* renamed from: i0 */
    public final void m20821i0() {
        Handler handler = this.f784g;
        if (handler != null) {
            Message obtainMessage = handler.obtainMessage();
            obtainMessage.what = 0;
            this.f784g.sendMessage(obtainMessage);
        }
    }

    /* renamed from: j0 */
    public final void m20820j0() {
        try {
            this.f782e.setVisibility(0);
            this.f787j = new CountDownTimerC0687f(3000L, 1000L);
            this.f787j.start();
            this.f780c.m20149a(3000L, new OnFinishListener() { // from class: e.c.a.c.h1
                @Override // p068e.p131f.p132a.p135c.OnFinishListener
                public final void onFinish() {
                    SplashActivity.this.m20827g0();
                }
            });
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: k0 */
    public final void m20819k0() {
        DialogUtil.m9466a(this.f785h);
    }

    @Override // android.support.p001v4.app.FragmentActivity, android.app.Activity, android.support.p001v4.app.ActivityCompat.OnRequestPermissionsResultCallback
    public void onRequestPermissionsResult(int i, @NonNull String[] strArr, @NonNull int[] iArr) {
        super.onRequestPermissionsResult(i, strArr, iArr);
        try {
            EasyPermissions.m30a(i, strArr, iArr, this);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    /* renamed from: z */
    public int mo20590z() {
        return R.layout.activity_splash;
    }

    /* renamed from: b */
    public /* synthetic */ void m20841b(View view) {
        try {
            MainActivity.m21035a(this);
            finish();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: c */
    public final void m20836c(String[] strArr, int i, int i2) {
        Handler handler = this.f784g;
        if (handler != null) {
            Message obtainMessage = handler.obtainMessage();
            obtainMessage.what = i2;
            obtainMessage.arg1 = i;
            obtainMessage.obj = strArr;
            this.f784g.sendMessage(obtainMessage);
        }
    }

    /* renamed from: h */
    public final void m20825h(String str) {
        try {
            if (this.f783f != null) {
                this.f783f.add(str);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: i */
    public final void m20822i(String str) throws IOException {
        L.m9086a("线路检测url后----->" + str);
        OkGo.get(str).execute();
        SpUtil.m9580D().m9567b(str);
        runOnUiThread(new Runnable() { // from class: e.c.a.c.a
            @Override // java.lang.Runnable
            public final void run() {
                SplashActivity.this.m20858G();
            }
        });
    }

    /* renamed from: b */
    public /* synthetic */ void m20839b(String[] strArr, int i, int i2) {
        if (strArr != null && strArr.length != 0) {
            String str = strArr[i];
            try {
                if (!TextUtils.isEmpty(str)) {
                    m20822i(str);
                } else {
                    m20836c(strArr, i, i2);
                }
            } catch (Exception e) {
                e.printStackTrace();
                m20836c(strArr, i, i2);
                if (!TextUtils.isEmpty(str)) {
                    m20825h(str);
                }
            }
        }
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    /* renamed from: a */
    public void mo20594a(Bundle bundle) {
        m20833d0();
        this.f784g = new HandlerC0688g(this, null);
        this.f783f = new ArrayList();
        this.f785h = DialogUtil.m9465a(this);
        m20835c0();
        m20824h0();
        LogUtil.m9417a("BL_SPLASH_PAGE");
    }

    /* renamed from: a */
    public /* synthetic */ void m20852a(View view) {
        try {
            MainActivity.m21035a(this);
            finish();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // pub.devrel.easypermissions.EasyPermissions.PermissionCallbacks
    /* renamed from: b */
    public void mo22b(int i, @NonNull List<String> list) {
        if (i == 2000) {
            try {
                if (list.size() == 3) {
                    m20854U();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* renamed from: a */
    public /* synthetic */ void m20844a(OpenScreenAdBean openScreenAdBean, View view) {
        try {
            String jump_url = openScreenAdBean.getJump_url();
            if (!TextUtils.isEmpty(jump_url)) {
                WebViewUtil.m9094a(this, jump_url);
            }
            LogUtil.m9417a("BL_OPEN_SCREEN_AD_CLICK");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: a */
    public final void m20843a(final String[] strArr, final int i, final int i2) {
        new Thread(new Runnable() { // from class: e.c.a.c.l1
            @Override // java.lang.Runnable
            public final void run() {
                SplashActivity.this.m20839b(strArr, i, i2);
            }
        }).start();
    }

    @Override // pub.devrel.easypermissions.EasyPermissions.PermissionCallbacks
    /* renamed from: a */
    public void mo23a(int i, @NonNull List<String> list) {
        if (i == 2000) {
            try {
                ToastUtil.m9109c(this, getString(R.string.refuse_grant_permission_hint));
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* renamed from: a */
    public final void m20846a(ConfigBean configBean) {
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
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: a */
    public final void m20845a(LiveBaseInfoBean liveBaseInfoBean) {
        SLLiveSDK.getSingleton().initSDK(AppContext.m21298a(), liveBaseInfoBean.getApp_id(), liveBaseInfoBean.getApp_key(), liveBaseInfoBean.getApp_name(), liveBaseInfoBean.getBase_api_url(), liveBaseInfoBean.getUpload_url(), liveBaseInfoBean.getDownload_url(), liveBaseInfoBean.getBranch_channel_id(), "", true, false, true, liveBaseInfoBean.getGame_channel(), "", liveBaseInfoBean.getReport_url(), new C0685e(this));
    }
}
