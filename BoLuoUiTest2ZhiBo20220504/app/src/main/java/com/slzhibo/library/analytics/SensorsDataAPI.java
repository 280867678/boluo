package com.slzhibo.library.analytics;

//package com.slzhibo.library.analytics;

import android.app.Application;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import com.luck.picture.lib.model.LocalMediaLoader;
import com.lzy.okgo.cache.CacheEntity;
import com.slzhibo.library.analytics.exceptions.InvalidDataException;
import com.slzhibo.library.analytics.util.SensorsDataUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;
import org.json.JSONObject;
import com.slzhibo.library.analytics.AnalyticsMessages;
import com.slzhibo.library.analytics.AppSateManager;
import com.slzhibo.library.analytics.CustomProperties;
import com.slzhibo.library.analytics.EventTimer;
import com.slzhibo.library.analytics.GetAnalyticsDataListener;
import com.slzhibo.library.analytics.ISensorsDataAPI;
import com.slzhibo.library.analytics.SAConfigOptions;
import com.slzhibo.library.analytics.SensorsDataAPIEmptyImplementation;
import com.slzhibo.library.analytics.SensorsDataActivityLifecycleCallbacks;
import com.slzhibo.library.analytics.SensorsDataDynamicSuperProperties;
import com.slzhibo.library.analytics.SensorsDataExceptionHandler;
import com.slzhibo.library.analytics.SensorsDataIgnoreTrackAppViewScreen;
import com.slzhibo.library.analytics.SensorsDataIgnoreTrackAppViewScreenAndAppClick;
import com.slzhibo.library.analytics.SensorsDataSDKRemoteConfig;
import com.slzhibo.library.analytics.SensorsDataScreenOrientationDetector;
import com.slzhibo.library.analytics.TrackTaskManager;
import com.slzhibo.library.analytics.TrackTaskManagerThread;
import com.slzhibo.library.analytics.data.DbAdapter;
import com.slzhibo.library.analytics.data.PersistentLoader;
import com.slzhibo.library.analytics.data.persistent.PersistentRemoteSDKConfig;
import com.slzhibo.library.analytics.data.persistent.PersistentSuperProperties;
import com.slzhibo.library.analytics.internal.FragmentAPI;
import com.slzhibo.library.analytics.internal.IFragmentAPI;

/* loaded from: classes2.dex */
public class SensorsDataAPI implements ISensorsDataAPI {

    /* renamed from: u */
    public static final Map<Context, SensorsDataAPI> f4547u = new HashMap();

    /* renamed from: v */
    public static boolean f4548v = false;

    /* renamed from: w */
    public static SensorsDataSDKRemoteConfig f4549w;

    /* renamed from: x */
    public static SAConfigOptions f4550x;

    /* renamed from: a */
    public final Context f4551a;

    /* renamed from: b */
    public final AnalyticsMessages f4552b;

    /* renamed from: c */
    public final PersistentSuperProperties f4553c;

    /* renamed from: d */
    public final PersistentRemoteSDKConfig f4554d;

    /* renamed from: e */
    public final Map<String, EventTimer> f4555e;

    /* renamed from: f */
    public boolean f4556f;

    /* renamed from: g */
    public boolean f4557g;

    /* renamed from: h */
    public String f4558h;

    /* renamed from: i */
    public JSONObject f4559i;

    /* renamed from: j */
    public boolean f4560j;

    /* renamed from: k */
    public boolean f4561k;

    /* renamed from: l */
    public List<Integer> f4562l;

    /* renamed from: m */
    public String f4563m;

    /* renamed from: n */
    public TrackTaskManager f4564n;

    /* renamed from: o */
    public TrackTaskManagerThread f4565o;

    /* renamed from: p */
    public SensorsDataScreenOrientationDetector f4566p;

    /* renamed from: q */
    public SensorsDataDynamicSuperProperties f4567q;

    /* renamed from: r */
    public IFragmentAPI f4568r;

    /* renamed from: s */
    public SensorsDataActivityLifecycleCallbacks f4569s;

    /* renamed from: t */
    public CustomProperties f4570t;

    /* loaded from: classes2.dex */
    public enum AutoTrackEventType {
        APP_START(1),
        APP_END(2),
        APP_CLICK(4),
        APP_VIEW_SCREEN(8);

        public final int eventValue;

        AutoTrackEventType(int i) {
            this.eventValue = i;
        }

        public static AutoTrackEventType autoTrackEventTypeFromEventName(String str) {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            char c = 65535;
            switch (str.hashCode()) {
                case 401582162:
                    if (str.equals("AppViewScreen")) {
                        c = 3;
                        break;
                    }
                    break;
                case 1206381575:
                    if (str.equals("AppClick")) {
                        c = 2;
                        break;
                    }
                    break;
                case 1221389025:
                    if (str.equals("AppStart")) {
                        c = 0;
                        break;
                    }
                    break;
                case 1967735578:
                    if (str.equals("AppEnd")) {
                        c = 1;
                        break;
                    }
                    break;
            }
            if (c == 0) {
                return APP_START;
            }
            if (c == 1) {
                return APP_END;
            }
            if (c == 2) {
                return APP_CLICK;
            }
            if (c != 3) {
                return null;
            }
            return APP_VIEW_SCREEN;
        }

        public static boolean isAutoTrackType(String str) {
            if (!TextUtils.isEmpty(str)) {
                char c = 65535;
                switch (str.hashCode()) {
                    case 401582162:
                        if (str.equals("AppViewScreen")) {
                            c = 3;
                            break;
                        }
                        break;
                    case 1206381575:
                        if (str.equals("AppClick")) {
                            c = 2;
                            break;
                        }
                        break;
                    case 1221389025:
                        if (str.equals("AppStart")) {
                            c = 0;
                            break;
                        }
                        break;
                    case 1967735578:
                        if (str.equals("AppEnd")) {
                            c = 1;
                            break;
                        }
                        break;
                }
                if (c == 0 || c == 1 || c == 2 || c == 3) {
                    return true;
                }
            }
            return false;
        }

        public int getEventValue() {
            return this.eventValue;
        }
    }

    /* loaded from: classes2.dex */
    public enum DebugMode {
        DEBUG_OFF(false, false),
        DEBUG_ONLY(true, false),
        DEBUG_AND_TRACK(true, true);

        public final boolean debugMode;
        public final boolean debugWriteData;

        DebugMode(boolean z, boolean z2) {
            this.debugMode = z;
            this.debugWriteData = z2;
        }

        public boolean isDebugMode() {
            return this.debugMode;
        }

        public boolean isDebugWriteData() {
            return this.debugWriteData;
        }
    }

    /* renamed from: com.slzhibo.library.analytics.SensorsDataAPI$a */
    /* loaded from: classes2.dex */
    public class RunnableC1919a implements Runnable {
        public RunnableC1919a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            SensorsDataAPI.this.f4552b.m4577b();
        }
    }

    /* renamed from: com.slzhibo.library.analytics.SensorsDataAPI$b */
    /* loaded from: classes2.dex */
    public class RunnableC1920b implements Runnable {

        /* renamed from: b */
        public final /* synthetic */ String f4572b;

        /* renamed from: c */
        public final /* synthetic */ JSONObject f4573c;

        public RunnableC1920b(String str, JSONObject jSONObject) {
            this.f4572b = str;
            this.f4573c = jSONObject;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                SensorsDataAPI.this.m18464a(EventType.TRACK, this.f4572b, this.f4573c);
            } catch (Exception unused) {
            }
        }
    }

    /* renamed from: com.slzhibo.library.analytics.SensorsDataAPI$c */
    /* loaded from: classes2.dex */
    public class RunnableC1921c implements Runnable {

        /* renamed from: b */
        public final /* synthetic */ String f4575b;

        public RunnableC1921c(String str) {
            this.f4575b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                SensorsDataAPI.this.m18464a(EventType.TRACK, this.f4575b, null);
            } catch (Exception unused) {
            }
        }
    }

    /* renamed from: com.slzhibo.library.analytics.SensorsDataAPI$d */
    /* loaded from: classes2.dex */
    public class RunnableC1922d implements Runnable {

        /* renamed from: b */
        public final /* synthetic */ String f4577b;

        /* renamed from: c */
        public final /* synthetic */ TimeUnit f4578c;

        /* renamed from: d */
        public final /* synthetic */ long f4579d;

        public RunnableC1922d(String str, TimeUnit timeUnit, long j) {
            this.f4577b = str;
            this.f4578c = timeUnit;
            this.f4579d = j;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                SensorsDataAPI.this.m18455a(this.f4577b);
                synchronized (SensorsDataAPI.this.f4555e) {
                    SensorsDataAPI.this.f4555e.put(this.f4577b, new EventTimer(this.f4578c, this.f4579d));
                }
            } catch (Exception unused) {
            }
        }
    }

    /* renamed from: com.slzhibo.library.analytics.SensorsDataAPI$e */
    /* loaded from: classes2.dex */
    public class RunnableC1923e implements Runnable {

        /* renamed from: b */
        public final /* synthetic */ String f4581b;

        /* renamed from: c */
        public final /* synthetic */ JSONObject f4582c;

        public RunnableC1923e(String str, JSONObject jSONObject) {
            this.f4581b = str;
            this.f4582c = jSONObject;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                SensorsDataAPI.this.m18464a(EventType.TRACK, this.f4581b, this.f4582c);
            } catch (Exception unused) {
            }
        }
    }

    /* renamed from: com.slzhibo.library.analytics.SensorsDataAPI$f */
    /* loaded from: classes2.dex */
    public class RunnableC1924f implements Runnable {

        /* renamed from: b */
        public final /* synthetic */ String f4584b;

        /* renamed from: c */
        public final /* synthetic */ JSONObject f4585c;

        public RunnableC1924f(String str, JSONObject jSONObject) {
            this.f4584b = str;
            this.f4585c = jSONObject;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (!TextUtils.isEmpty(this.f4584b) || this.f4585c != null) {
                    JSONObject jSONObject = new JSONObject();
                    SensorsDataAPI.this.f4559i = this.f4585c;
                    if (SensorsDataAPI.this.f4558h != null) {
                        jSONObject.put("referrer", SensorsDataAPI.this.f4558h);
                    }
                    jSONObject.put("url", this.f4584b);
                    SensorsDataAPI.this.f4558h = this.f4584b;
                    if (this.f4585c != null) {
                        SensorsDataUtils.m18426a(this.f4585c, jSONObject);
                    }
                    SensorsDataAPI.this.mo4550a("AppViewScreen", jSONObject);
                }
            } catch (Exception unused) {
            }
        }
    }

    /* renamed from: com.slzhibo.library.analytics.SensorsDataAPI$g */
    /* loaded from: classes2.dex */
    public interface AbstractC1925g {
        /* renamed from: a */
        void mo4506a(SensorsDataAPI sensorsDataAPI);
    }

    public SensorsDataAPI() {
        new ArrayList();
        DebugMode debugMode = DebugMode.DEBUG_OFF;
        this.f4560j = true;
        this.f4561k = false;
        this.f4551a = null;
        this.f4552b = null;
        this.f4553c = null;
        this.f4554d = null;
        this.f4555e = null;
        this.f4563m = null;
    }

    /* renamed from: s */
    public static boolean m18442s() {
        SensorsDataSDKRemoteConfig rVar = f4549w;
        if (rVar == null) {
            return false;
        }
        return rVar.m4497d();
    }

    /* renamed from: t */
    public static SensorsDataAPI m18441t() {
        if (m18442s()) {
            return new SensorsDataAPIEmptyImplementation();
        }
        synchronized (f4547u) {
            if (f4547u.size() > 0) {
                Iterator<SensorsDataAPI> it = f4547u.values().iterator();
                if (it.hasNext()) {
                    return it.next();
                }
            }
            return new SensorsDataAPIEmptyImplementation();
        }
    }

    /* renamed from: a */
    public final void m18455a(String str) throws InvalidDataException {
    }

    /* renamed from: a */
    public void mo4549a(boolean z) {
    }

    /* renamed from: b */
    public void mo4548b(String str) {
    }

    /* renamed from: d */
    public void mo4542d(String str) {
        this.f4564n.m4495a(new RunnableC1921c(str));
    }

    /* renamed from: e */
    public void m18446e() {
        try {
            SensorsDataSDKRemoteConfig a = SensorsDataUtils.m18429a(this.f4554d.m4459a());
            if (a == null) {
                a = new SensorsDataSDKRemoteConfig();
            }
            if (a.m4498c()) {
                m18463a(DebugMode.DEBUG_OFF);
            }
            if (a.m4505a() != 0) {
                m18468a(a.m4505a());
            }
            if (a.m4497d()) {
                try {
                    mo4538h();
                } catch (Exception unused) {
                }
            }
            f4549w = a;
        } catch (Exception unused2) {
        }
    }

    /* renamed from: f */
    public void mo4540f() {
        if (this.f4561k) {
            this.f4558h = null;
        }
    }

    /* renamed from: g */
    public void mo4539g() {
        this.f4552b.m4582a();
    }

    /* renamed from: h */
    public void mo4538h() {
        this.f4552b.m4577b();
    }

    /* renamed from: i */
    public void mo4537i() {
        this.f4564n.m4495a(new RunnableC1919a());
    }

    /* renamed from: j */
    public int mo4536j() {
        return f4550x.f17518c;
    }

    /* renamed from: k */
    public int m18445k() {
        return f4550x.f17522g;
    }

    /* renamed from: l */
    public long mo4535l() {
        return f4550x.f17520e;
    }

    /* renamed from: m */
    public int mo4534m() {
        if (DbAdapter.m4475i() == null) {
            return 30000;
        }
        return DbAdapter.m4475i().m4476h();
    }

    /* renamed from: n */
    public boolean mo4533n() {
        if (m18442s()) {
            return false;
        }
        SensorsDataSDKRemoteConfig rVar = f4549w;
        if (rVar != null) {
            if (rVar.m4501b() == 0) {
                return false;
            }
            if (f4549w.m4501b() > 0) {
                return true;
            }
        }
        return this.f4557g;
    }

    /* renamed from: o */
    public boolean m18444o() {
        return f4550x.f17524i;
    }

    /* renamed from: p */
    public boolean m18443p() {
        return this.f4560j;
    }

    /* renamed from: q */
    public void mo4532q() {
        try {
            if (this.f4566p != null) {
                this.f4566p.enable();
            }
        } catch (Exception unused) {
        }
    }

    /* renamed from: r */
    public void mo4531r() {
        try {
            if (this.f4566p != null) {
                this.f4566p.disable();
            }
        } catch (Exception unused) {
        }
    }

    /* renamed from: c */
    public void mo4544c(int i) {
        f4550x.m4556c(i);
    }

    /* renamed from: d */
    public final void m18447d() {
        if (f4550x.f17517b) {
            SensorsDataExceptionHandler.m4508c();
        }
        if (f4550x.f17516a != 0) {
            this.f4557g = true;
        }
        mo4549a(false);
        mo4545b(f4550x.f17521f);
        if (!TextUtils.isEmpty(f4550x.f17523h)) {
            mo4548b(f4550x.f17523h);
        }
    }

    /* renamed from: b */
    public void mo4545b(boolean z) {
        try {
            if (z) {
                if (this.f4566p == null) {
                    this.f4566p = new SensorsDataScreenOrientationDetector(this.f4551a, 3);
                }
                this.f4566p.enable();
            } else if (this.f4566p != null) {
                this.f4566p.disable();
                this.f4566p = null;
            }
        } catch (Exception unused) {
        }
    }

    @Deprecated
    /* renamed from: c */
    public void mo4543c(String str, JSONObject jSONObject) {
        this.f4564n.m4495a(new RunnableC1924f(str, jSONObject));
    }

    /* renamed from: c */
    public void m18450c() {
        EventTimer value;
        synchronized (this.f4555e) {
            try {
                for (Map.Entry<String, EventTimer> entry : this.f4555e.entrySet()) {
                    if (entry != null && !"AppEnd".equals(entry.getKey().toString()) && (value = entry.getValue()) != null && !value.m4564d()) {
                        value.m4567b(((value.m4568b() + SystemClock.elapsedRealtime()) - value.m4566c()) - mo4534m());
                        value.m4565c(SystemClock.elapsedRealtime());
                    }
                }
            } catch (Exception unused) {
            }
        }
    }

    /* renamed from: a */
    public static SensorsDataAPI m18467a(Context context) {
        if (m18442s()) {
            return new SensorsDataAPIEmptyImplementation();
        }
        if (context == null) {
            return new SensorsDataAPIEmptyImplementation();
        }
        synchronized (f4547u) {
            SensorsDataAPI sensorsDataAPI = f4547u.get(context.getApplicationContext());
            if (sensorsDataAPI != null) {
                return sensorsDataAPI;
            }
            return new SensorsDataAPIEmptyImplementation();
        }
    }

    /* renamed from: b */
    public boolean m18453b(int i) {
        SensorsDataSDKRemoteConfig rVar = f4549w;
        if (rVar == null || rVar.m4501b() == -1) {
            int i2 = f4550x.f17516a;
            return (i | i2) != i2;
        } else if (f4549w.m4501b() == 0) {
            return true;
        } else {
            return f4549w.m4504a(i);
        }
    }

    /* renamed from: e */
    public String mo4541e(String str) {
        try {
            String format = String.format("%s_%s_%s", str, UUID.randomUUID().toString().replace("-", "_"), "SATimer");
            mo4547b(format, TimeUnit.SECONDS);
            mo4547b(str, TimeUnit.SECONDS);
            return format;
        } catch (Exception unused) {
            return "";
        }
    }

    public SensorsDataAPI(Context context, DebugMode debugMode) {
        new ArrayList();
        DebugMode debugMode2 = DebugMode.DEBUG_OFF;
        this.f4560j = true;
        this.f4561k = false;
        this.f4551a = context;
        m18463a(debugMode);
        String packageName = context.getApplicationContext().getPackageName();
        this.f4562l = new ArrayList();
        new ArrayList();
        new ArrayList();
        PersistentLoader.m4465a(context);
        this.f4553c = (PersistentSuperProperties) PersistentLoader.m4464a("super_properties");
        this.f4554d = (PersistentRemoteSDKConfig) PersistentLoader.m4464a("sensorsdata_sdk_configuration");
        this.f4564n = TrackTaskManager.m4494b();
        this.f4565o = new TrackTaskManagerThread();
        new Thread(this.f4565o, "SA.TaskQueueThread").start();
        SensorsDataExceptionHandler.m4507d();
        m18448c(packageName);
        DbAdapter.m4489a(context, packageName);
        this.f4552b = AnalyticsMessages.m4581a(this.f4551a);
        SensorsDataUtils.m18433a(this.f4551a);
        m18446e();
        if (Build.VERSION.SDK_INT >= 14) {
            Application application = (Application) context.getApplicationContext();
            this.f4569s = new SensorsDataActivityLifecycleCallbacks(this, context);
            application.registerActivityLifecycleCallbacks(this.f4569s);
            application.registerActivityLifecycleCallbacks(AppSateManager.m4572a());
        }
        this.f4555e = new HashMap();
        this.f4568r = new FragmentAPI(context);
    }

    /* renamed from: a */
    public static void m18465a(Context context, SAConfigOptions iVar) {
        if (context == null || iVar == null) {
            throw new NullPointerException("Context、SAConfigOptions 不可以为 null");
        }
        f4550x = iVar;
        SensorsDataAPI a = m18466a(context, DebugMode.DEBUG_OFF);
        if (!a.f4556f) {
            a.m18447d();
        }
    }

    @Deprecated
    /* renamed from: b */
    public void mo4547b(String str, TimeUnit timeUnit) {
        mo4551a(str, timeUnit);
    }

    /* renamed from: b */
    public void mo4546b(String str, JSONObject jSONObject) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (str != null) {
            synchronized (this.f4555e) {
                EventTimer eVar = this.f4555e.get(str);
                if (eVar != null) {
                    eVar.m4569a(elapsedRealtime);
                }
            }
        }
        this.f4564n.m4495a(new RunnableC1923e(str, jSONObject));
    }

    /* renamed from: c */
    public final void m18448c(String str) {
        Bundle bundle;
        try {
            bundle = this.f4551a.getApplicationContext().getPackageManager().getApplicationInfo(str, PackageManager.GET_META_DATA).metaData;
        } catch (PackageManager.NameNotFoundException unused) {
            bundle = null;
        }
        if (bundle == null) {
            bundle = new Bundle();
        }
        if (f4550x == null) {
            this.f4556f = false;
            f4550x = new SAConfigOptions();
        } else {
            this.f4556f = true;
        }
        if (f4550x.f17517b) {
            SensorsDataExceptionHandler.m4508c();
        }
        SAConfigOptions iVar = f4550x;
        if (iVar.f17518c == 0) {
            iVar.m4556c(bundle.getInt("com.sensorsdata.analytics.android.FlushInterval", 15000));
        }
        SAConfigOptions iVar2 = f4550x;
        if (iVar2.f17519d == 0) {
            iVar2.m4557b(bundle.getInt("com.sensorsdata.analytics.android.FlushBulkSize", 100));
        }
        SAConfigOptions iVar3 = f4550x;
        if (iVar3.f17520e == 0) {
            iVar3.m4558a(33554432L);
        }
        this.f4557g = bundle.getBoolean("com.sensorsdata.analytics.android.AutoTrack", false);
        int i = f4550x.f17516a;
        if (i != 0) {
            m18468a(i);
            this.f4557g = true;
        }
        mo4545b(f4550x.f17521f);
        if (!TextUtils.isEmpty(f4550x.f17523h)) {
            mo4548b(f4550x.f17523h);
        }
        bundle.getBoolean("com.sensorsdata.analytics.android.ShowDebugInfoView", true);
        bundle.getBoolean("com.sensorsdata.analytics.android.DisableDefaultRemoteConfig", false);
        this.f4563m = SensorsDataUtils.m18419e(this.f4551a);
        if (TextUtils.isEmpty(this.f4563m)) {
            this.f4563m = bundle.getString("com.sensorsdata.analytics.android.MainProcessName");
        }
        f4548v = SensorsDataUtils.m18422b(this.f4551a, this.f4563m);
        bundle.getBoolean("com.sensorsdata.analytics.android.DisableTrackDeviceId", false);
    }

    /* renamed from: a */
    public static SensorsDataAPI m18466a(Context context, DebugMode debugMode) {
        SensorsDataAPI sensorsDataAPI;
        if (context == null) {
            return new SensorsDataAPIEmptyImplementation();
        }
        synchronized (f4547u) {
            Context applicationContext = context.getApplicationContext();
            sensorsDataAPI = f4547u.get(applicationContext);
            if (sensorsDataAPI == null) {
                sensorsDataAPI = new SensorsDataAPI(applicationContext, debugMode);
                f4547u.put(applicationContext, sensorsDataAPI);
            }
        }
        return sensorsDataAPI;
    }

    /* renamed from: b */
    public void m18454b() {
        EventTimer value;
        synchronized (this.f4555e) {
            try {
                for (Map.Entry<String, EventTimer> entry : this.f4555e.entrySet()) {
                    if (!(entry == null || (value = entry.getValue()) == null)) {
                        value.m4565c(SystemClock.elapsedRealtime());
                    }
                }
            } catch (Exception unused) {
            }
        }
    }

    /* renamed from: a */
    public static void m18462a(AbstractC1925g gVar) {
        synchronized (f4547u) {
            for (SensorsDataAPI sensorsDataAPI : f4547u.values()) {
                gVar.mo4506a(sensorsDataAPI);
            }
        }
    }

    /* renamed from: a */
    public final void m18468a(int i) {
        if (i > 0 && i <= 15) {
            try {
                this.f4557g = true;
                f4550x.m4559a(i | f4550x.f17516a);
            } catch (Exception unused) {
            }
        }
    }

    @Override // com.p304t.p305a.p306d.p309w.IFragmentAPI
    /* renamed from: a */
    public void mo4453a() {
        this.f4568r.mo4453a();
    }

    /* renamed from: a */
    public boolean mo4552a(Class<?> cls) {
        if (cls == null) {
            return false;
        }
        List<Integer> list = this.f4562l;
        return ((list == null || !list.contains(Integer.valueOf(cls.hashCode()))) && cls.getAnnotation(SensorsDataIgnoreTrackAppViewScreenAndAppClick.class) == null && cls.getAnnotation(SensorsDataIgnoreTrackAppViewScreen.class) == null) ? false : true;
    }

    /* renamed from: a */
    public boolean mo4553a(AutoTrackEventType autoTrackEventType) {
        if (autoTrackEventType == null) {
            return false;
        }
        return m18453b(autoTrackEventType.eventValue);
    }

    /* renamed from: a */
    public void mo4550a(String str, JSONObject jSONObject) {
        this.f4564n.m4495a(new RunnableC1920b(str, jSONObject));
    }

    @Deprecated
    /* renamed from: a */
    public void mo4551a(String str, TimeUnit timeUnit) {
        this.f4564n.m4495a(new RunnableC1922d(str, timeUnit, SystemClock.elapsedRealtime()));
    }

    /* renamed from: a */
    public void m18457a(CustomProperties dVar) {
        this.f4570t = dVar;
        this.f4569s.m4527a(dVar);
    }

    /* renamed from: a */
    public void m18463a(DebugMode debugMode) {
        if (debugMode == DebugMode.DEBUG_OFF) {
            mo4549a(false);
        } else {
            mo4549a(true);
        }
    }

    /* renamed from: a */
    public final void m18464a(EventType eventType, String str, JSONObject jSONObject) {
        EventTimer eVar;
        JSONObject a;
        JSONObject a2;
        try {
            if (!TextUtils.isEmpty(str)) {
                synchronized (this.f4555e) {
                    eVar = this.f4555e.get(str);
                    this.f4555e.remove(str);
                }
                if (str.endsWith("_SATimer") && str.length() > 45) {
                    str = str.substring(0, str.length() - 45);
                }
            } else {
                eVar = null;
            }
            try {
                JSONObject jSONObject2 = new JSONObject();
                try {
                    if (!(this.f4570t == null || (a2 = this.f4570t.mo1096a(str)) == null)) {
                        SensorsDataUtils.m18426a(a2, jSONObject2);
                    }
                } catch (Exception unused) {
                }
                synchronized (this.f4553c) {
                    SensorsDataUtils.m18426a(this.f4553c.m4459a(), jSONObject2);
                }
                try {
                    if (!(this.f4567q == null || (a = this.f4567q.m4511a()) == null)) {
                        SensorsDataUtils.m18426a(a, jSONObject2);
                    }
                } catch (Exception unused2) {
                }
                try {
                    if (TextUtils.isEmpty(jSONObject2.optString("carrier"))) {
                        String c = SensorsDataUtils.m18421c(this.f4551a);
                        if (!TextUtils.isEmpty(c)) {
                            jSONObject2.put("carrier", c);
                        }
                    }
                } catch (Exception unused3) {
                }
                if (eVar != null) {
                    try {
                        Double valueOf = Double.valueOf(eVar.m4570a());
                        if (valueOf.doubleValue() > 0.0d) {
                            jSONObject.put("duration", valueOf);
                        }
                    } catch (Exception unused4) {
                    }
                }
                if (this.f4570t != null) {
                    this.f4570t.mo1095a(str, jSONObject);
                }
                jSONObject2.put("eventId", str);
                jSONObject2.put(CacheEntity.DATA, jSONObject);
                this.f4552b.m4578a(jSONObject2);
            } catch (JSONException unused5) {
                throw new InvalidDataException("Unexpected property");
            }
        } catch (Exception unused6) {
        }
    }

    /* renamed from: a */
    public void m18456a(GetAnalyticsDataListener fVar) {
        AnalyticsMessages.m4581a(this.f4551a).m4579a(fVar);
    }
}

