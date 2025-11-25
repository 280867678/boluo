package com.slzhibo.library.analytics;

import android.annotation.TargetApi;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;

import com.luck.picture.lib.model.LocalMediaLoader;
import com.slzhibo.library.analytics.util.AopUtil;
import com.slzhibo.library.analytics.util.SensorsDataUtils;

import org.json.JSONObject;

import java.util.Locale;

import p067e.slzhibo.library.analytics.data.DbAdapter;
import p067e.slzhibo.library.analytics.data.DbParams;
import p067e.slzhibo.library.analytics.util.SASystemUtils;
import p067e.slzhibo.library.analytics.util.SensorsDataTimer;

@TargetApi(14)
/* renamed from: e.t.a.d.l */
/* loaded from: classes2.dex */
public class SensorsDataActivityLifecycleCallbacks implements Application.ActivityLifecycleCallbacks {

    /* renamed from: b */
    public final SensorsDataAPI f17542b;

    /* renamed from: c */
    public Context f17543c;

    /* renamed from: i */
    public boolean f17549i;

    /* renamed from: j */
    public int f17550j;

    /* renamed from: k */
    public int f17551k;

    /* renamed from: l */
    public Handler f17552l;

    /* renamed from: o */
    public CustomProperties f17555o;

    /* renamed from: d */
    public boolean f17544d = false;

    /* renamed from: g */
    public JSONObject f17547g = new JSONObject();

    /* renamed from: h */
    public JSONObject f17548h = new JSONObject();

    /* renamed from: m */
    public long f17553m = 0;

    /* renamed from: n */
    public Runnable f17554n = new RunnableC4786a();

    /* renamed from: f */
    public DbAdapter f17546f = DbAdapter.m4475i();

    /* renamed from: e */
    public int f17545e = this.f17546f.m4476h();

    /* compiled from: SensorsDataActivityLifecycleCallbacks.java */
    /* renamed from: e.t.a.d.l$a */
    /* loaded from: classes2.dex */
    public class RunnableC4786a implements Runnable {
        public RunnableC4786a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (SensorsDataActivityLifecycleCallbacks.this.f17542b.mo4533n() && SensorsDataActivityLifecycleCallbacks.this.m4519c()) {
                SensorsDataActivityLifecycleCallbacks.this.m4530a();
            }
        }
    }

    /* compiled from: SensorsDataActivityLifecycleCallbacks.java */
    /* renamed from: e.t.a.d.l$b */
    /* loaded from: classes2.dex */
    public class HandlerC4787b extends Handler {
        public HandlerC4787b(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (SensorsDataActivityLifecycleCallbacks.this.f17553m == 0 || SystemClock.elapsedRealtime() - SensorsDataActivityLifecycleCallbacks.this.f17553m >= SensorsDataActivityLifecycleCallbacks.this.f17545e) {
                SensorsDataActivityLifecycleCallbacks.this.f17553m = SystemClock.elapsedRealtime();
                if (message != null) {
                    Bundle data = message.getData();
                    long j = data.getLong("app_start_time");
                    long j2 = data.getLong("app_end_time");
                    String string = data.getString("app_end_data");
                    if (data.getBoolean("app_reset_state")) {
                        SensorsDataActivityLifecycleCallbacks.this.m4515e();
                    } else {
                        j2 += 10000;
                    }
                    SensorsDataActivityLifecycleCallbacks.this.m4528a(j, j2, string);
                }
            }
        }
    }

    /* compiled from: SensorsDataActivityLifecycleCallbacks.java */
    /* renamed from: e.t.a.d.l$c */
    /* loaded from: classes2.dex */
    public class C4788c extends ContentObserver {
        public C4788c(Handler handler) {
            super(handler);
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean z, Uri uri) {
            super.onChange(z, uri);
            try {
                if (DbParams.m4467g().m4468f().equals(uri)) {
                    SensorsDataActivityLifecycleCallbacks.this.f17545e = SensorsDataActivityLifecycleCallbacks.this.f17546f.m4476h();
                }
            } catch (Exception unused) {
            }
        }
    }

    public SensorsDataActivityLifecycleCallbacks(SensorsDataAPI sensorsDataAPI, Context context) {
        this.f17542b = sensorsDataAPI;
        this.f17543c = context;
        this.f17549i = this.f17542b.m18444o();
        m4521b();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        JSONObject b;
        try {
            if (this.f17542b.mo4533n() && !this.f17542b.mo4552a(activity.getClass()) && !this.f17542b.mo4553a(SensorsDataAPI.AutoTrackEventType.APP_VIEW_SCREEN)) {
                JSONObject jSONObject = new JSONObject();
                SensorsDataUtils.m18426a(this.f17547g, jSONObject);
                jSONObject.put("resumeFromBackground", SASystemUtils.m4442a(this.f17544d));
                if ((activity instanceof ScreenAutoTracker) && (b = ((ScreenAutoTracker) activity).m4554b()) != null) {
                    SensorsDataUtils.m18426a(b, jSONObject);
                }
                String a = SensorsDataUtils.m18430a((Object) activity);
                if (this.f17555o != null) {
                    String a2 = this.f17555o.mo1097a();
                    if (!TextUtils.isEmpty(a2) && !TextUtils.isEmpty(a) && !a.startsWith(a2)) {
                        return;
                    }
                }
                this.f17542b.mo4543c(a, jSONObject);
            }
        } catch (Exception unused) {
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        try {
            this.f17547g = AopUtil.m18438a(activity);
            if (this.f17555o != null) {
                String a = this.f17555o.mo1097a();
                if (!TextUtils.isEmpty(a) && !TextUtils.isEmpty(this.f17547g.optString("screenName")) && !this.f17547g.optString("screenName").startsWith(a)) {
                    this.f17547g.put("screenName", "unknown");
                    this.f17547g.put("title", "unknown");
                }
            }
            SensorsDataUtils.m18426a(this.f17547g, this.f17548h);
            if (this.f17549i) {
                this.f17550j = this.f17546f.m4480d();
                DbAdapter aVar = this.f17546f;
                int i = this.f17550j + 1;
                this.f17550j = i;
                aVar.m4492a(i);
            } else {
                this.f17550j++;
            }
            if (this.f17550j == 1) {
                this.f17552l.removeMessages(0);
                if (m4517d()) {
                    this.f17552l.sendMessage(m4522a(false));
                    try {
                        this.f17542b.m18454b();
                    } catch (Exception unused) {
                    }
                    if (this.f17544d) {
                        this.f17542b.m18446e();
                        this.f17542b.mo4532q();
                    }
                    try {
                        if (this.f17542b.mo4533n() && !this.f17542b.mo4553a(SensorsDataAPI.AutoTrackEventType.APP_START)) {
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("resumeFromBackground", SASystemUtils.m4442a(this.f17544d));
                            SensorsDataUtils.m18426a(this.f17547g, jSONObject);
                            this.f17542b.mo4550a("AppStart", jSONObject);
                        }
                        try {
                            this.f17546f.m4483b(SystemClock.elapsedRealtime());
                        } catch (Exception unused2) {
                            this.f17546f.m4483b(SystemClock.elapsedRealtime());
                        }
                    } catch (Exception unused3) {
                    }
                    this.f17544d = true;
                }
            }
            int i2 = this.f17551k;
            this.f17551k = i2 + 1;
            if (i2 == 0) {
                SensorsDataTimer.m4438c().m4440a(this.f17554n, 0L, 10000L);
            }
        } catch (Exception unused4) {
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        int i;
        try {
            this.f17551k--;
            if (this.f17551k == 0) {
                SensorsDataTimer.m4438c().m4439b();
            }
            if (this.f17542b.m18444o()) {
                this.f17550j = this.f17546f.m4480d();
                if (this.f17550j > 0) {
                    i = this.f17550j - 1;
                    this.f17550j = i;
                } else {
                    i = 0;
                }
                this.f17550j = i;
                this.f17546f.m4492a(this.f17550j);
            } else {
                this.f17550j--;
            }
            if (this.f17550j <= 0) {
                m4530a();
                this.f17552l.sendMessageDelayed(m4522a(true), this.f17545e);
            }
        } catch (Exception unused) {
        }
    }

    /* renamed from: b */
    public final void m4521b() {
        try {
            HandlerThread handlerThread = new HandlerThread("app_end_timer");
            handlerThread.start();
            this.f17552l = new HandlerC4787b(handlerThread.getLooper());
            this.f17543c.getContentResolver().registerContentObserver(DbParams.m4467g().m4468f(), false, new C4788c(this.f17552l));
        } catch (Exception unused) {
        }
    }

    /* renamed from: c */
    public final boolean m4519c() {
        return !this.f17542b.mo4553a(SensorsDataAPI.AutoTrackEventType.APP_END);
    }

    /* renamed from: d */
    public final boolean m4517d() {
        long j = 946656000000L;
        if (System.currentTimeMillis() > 946656000000L) {
            j = System.currentTimeMillis();
        }
        return Math.abs(j - this.f17546f.m4478f()) > ((long) this.f17545e);
    }

    /* renamed from: e */
    public final void m4515e() {
        try {
            this.f17542b.mo4531r();
            this.f17542b.m18450c();
            this.f17544d = true;
            this.f17542b.mo4540f();
        } catch (Exception unused) {
        }
    }

    /* renamed from: a */
    public final void m4528a(long j, long j2, String str) {
        try {
            if (this.f17542b.mo4533n() && m4519c() && !TextUtils.isEmpty(str)) {
                JSONObject jSONObject = new JSONObject(str);
                long optLong = jSONObject.optLong("event_timer");
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("screenName", jSONObject.optString("screenName"));
                jSONObject2.put("title", jSONObject.optString("title"));
                jSONObject2.put(LocalMediaLoader.DURATION, m4529a(j, optLong));
                this.f17542b.mo4550a("AppEnd", jSONObject2);
                this.f17546f.m4482b("");
                this.f17542b.mo4537i();
            }
        } catch (Exception unused) {
        }
    }

    /* renamed from: a */
    public final String m4529a(long j, long j2) {
        long j3 = j2 - j;
        try {
            if (j3 < 0 || j3 > 86400000) {
                return String.valueOf(0);
            }
            float f = ((float) j3) / 1000.0f;
            return f < 0.0f ? String.valueOf(0) : String.format(Locale.CHINA, "%.3f", Float.valueOf(f));
        } catch (Exception unused) {
            return String.valueOf(0);
        }
    }

    /* renamed from: a */
    public final void m4530a() {
        try {
            this.f17548h.put("event_timer", SystemClock.elapsedRealtime());
            this.f17546f.m4482b(this.f17548h.toString());
            this.f17546f.m4491a(System.currentTimeMillis());
        } catch (Exception unused) {
        }
    }

    /* renamed from: a */
    public final Message m4522a(boolean z) {
        Message obtain = Message.obtain(this.f17552l);
        obtain.what = 0;
        Bundle bundle = new Bundle();
        bundle.putLong("app_start_time", DbAdapter.m4475i().m4477g());
        bundle.putLong("app_end_time", DbAdapter.m4475i().m4478f());
        bundle.putString("app_end_data", DbAdapter.m4475i().m4479e());
        bundle.putBoolean("app_reset_state", z);
        obtain.setData(bundle);
        return obtain;
    }

    /* renamed from: a */
    public void m4527a(CustomProperties dVar) {
        this.f17555o = dVar;
    }
}
