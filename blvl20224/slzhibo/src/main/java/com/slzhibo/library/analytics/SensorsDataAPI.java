package com.slzhibo.library.analytics;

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
import e.t.a.d.i;
import e.t.a.d.k;
import e.t.a.d.l;
import e.t.a.d.n;
import e.t.a.d.o;
import e.t.a.d.p;
import e.t.a.d.q;
import e.t.a.d.r;
import e.t.a.d.s;
import e.t.a.d.t;
import e.t.a.d.u;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public class SensorsDataAPI implements e.t.a.d.g {
    public static final Map<Context, SensorsDataAPI> u = new HashMap();
    public static boolean v = false;
    public static r w;
    public static i x;

    /* renamed from: a  reason: collision with root package name */
    public final Context f3064a;

    /* renamed from: b  reason: collision with root package name */
    public final e.t.a.d.b f3065b;

    /* renamed from: c  reason: collision with root package name */
    public final e.t.a.d.v.g.g f3066c;

    /* renamed from: d  reason: collision with root package name */
    public final e.t.a.d.v.g.e f3067d;

    /* renamed from: e  reason: collision with root package name */
    public final Map<String, e.t.a.d.e> f3068e;

    /* renamed from: f  reason: collision with root package name */
    public boolean f3069f;

    /* renamed from: g  reason: collision with root package name */
    public boolean f3070g;

    /* renamed from: h  reason: collision with root package name */
    public String f3071h;

    /* renamed from: i  reason: collision with root package name */
    public JSONObject f3072i;
    public boolean j;
    public boolean k;
    public List<Integer> l;
    public String m;
    public t n;
    public u o;
    public s p;
    public n q;
    public e.t.a.d.w.b r;
    public l s;
    public e.t.a.d.d t;

    /* loaded from: classes2.dex */
    public enum AutoTrackEventType {
        APP_START(1),
        APP_END(2),
        APP_CLICK(4),
        APP_VIEW_SCREEN(8);
        
        public final int eventValue;

        AutoTrackEventType(int i2) {
            this.eventValue = i2;
        }

        public static AutoTrackEventType autoTrackEventTypeFromEventName(String str) {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            char c2 = 65535;
            switch (str.hashCode()) {
                case 401582162:
                    if (str.equals("AppViewScreen")) {
                        c2 = 3;
                        break;
                    }
                    break;
                case 1206381575:
                    if (str.equals("AppClick")) {
                        c2 = 2;
                        break;
                    }
                    break;
                case 1221389025:
                    if (str.equals("AppStart")) {
                        c2 = 0;
                        break;
                    }
                    break;
                case 1967735578:
                    if (str.equals("AppEnd")) {
                        c2 = 1;
                        break;
                    }
                    break;
            }
            if (c2 == 0) {
                return APP_START;
            }
            if (c2 == 1) {
                return APP_END;
            }
            if (c2 == 2) {
                return APP_CLICK;
            }
            if (c2 != 3) {
                return null;
            }
            return APP_VIEW_SCREEN;
        }

        public static boolean isAutoTrackType(String str) {
            if (!TextUtils.isEmpty(str)) {
                char c2 = 65535;
                switch (str.hashCode()) {
                    case 401582162:
                        if (str.equals("AppViewScreen")) {
                            c2 = 3;
                            break;
                        }
                        break;
                    case 1206381575:
                        if (str.equals("AppClick")) {
                            c2 = 2;
                            break;
                        }
                        break;
                    case 1221389025:
                        if (str.equals("AppStart")) {
                            c2 = 0;
                            break;
                        }
                        break;
                    case 1967735578:
                        if (str.equals("AppEnd")) {
                            c2 = 1;
                            break;
                        }
                        break;
                }
                if (c2 == 0 || c2 == 1 || c2 == 2 || c2 == 3) {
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

    /* loaded from: classes2.dex */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            SensorsDataAPI.this.f3065b.b();
        }
    }

    /* loaded from: classes2.dex */
    public class b implements Runnable {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ String f3074b;

        /* renamed from: c  reason: collision with root package name */
        public final /* synthetic */ JSONObject f3075c;

        public b(String str, JSONObject jSONObject) {
            this.f3074b = str;
            this.f3075c = jSONObject;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                SensorsDataAPI.this.a(EventType.TRACK, this.f3074b, this.f3075c);
            } catch (Exception unused) {
            }
        }
    }

    /* loaded from: classes2.dex */
    public class c implements Runnable {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ String f3077b;

        public c(String str) {
            this.f3077b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                SensorsDataAPI.this.a(EventType.TRACK, this.f3077b, null);
            } catch (Exception unused) {
            }
        }
    }

    /* loaded from: classes2.dex */
    public class d implements Runnable {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ String f3079b;

        /* renamed from: c  reason: collision with root package name */
        public final /* synthetic */ TimeUnit f3080c;

        /* renamed from: d  reason: collision with root package name */
        public final /* synthetic */ long f3081d;

        public d(String str, TimeUnit timeUnit, long j) {
            this.f3079b = str;
            this.f3080c = timeUnit;
            this.f3081d = j;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                SensorsDataAPI.this.a(this.f3079b);
                synchronized (SensorsDataAPI.this.f3068e) {
                    SensorsDataAPI.this.f3068e.put(this.f3079b, new e.t.a.d.e(this.f3080c, this.f3081d));
                }
            } catch (Exception unused) {
            }
        }
    }

    /* loaded from: classes2.dex */
    public class e implements Runnable {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ String f3083b;

        /* renamed from: c  reason: collision with root package name */
        public final /* synthetic */ JSONObject f3084c;

        public e(String str, JSONObject jSONObject) {
            this.f3083b = str;
            this.f3084c = jSONObject;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                SensorsDataAPI.this.a(EventType.TRACK, this.f3083b, this.f3084c);
            } catch (Exception unused) {
            }
        }
    }

    /* loaded from: classes2.dex */
    public class f implements Runnable {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ String f3086b;

        /* renamed from: c  reason: collision with root package name */
        public final /* synthetic */ JSONObject f3087c;

        public f(String str, JSONObject jSONObject) {
            this.f3086b = str;
            this.f3087c = jSONObject;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (!TextUtils.isEmpty(this.f3086b) || this.f3087c != null) {
                    JSONObject jSONObject = new JSONObject();
                    SensorsDataAPI.this.f3072i = this.f3087c;
                    if (SensorsDataAPI.this.f3071h != null) {
                        jSONObject.put("referrer", SensorsDataAPI.this.f3071h);
                    }
                    jSONObject.put("url", this.f3086b);
                    SensorsDataAPI.this.f3071h = this.f3086b;
                    if (this.f3087c != null) {
                        SensorsDataUtils.a(this.f3087c, jSONObject);
                    }
                    SensorsDataAPI.this.a("AppViewScreen", jSONObject);
                }
            } catch (Exception unused) {
            }
        }
    }

    /* loaded from: classes2.dex */
    public interface g {
        void a(SensorsDataAPI sensorsDataAPI);
    }

    public SensorsDataAPI() {
        new ArrayList();
        DebugMode debugMode = DebugMode.DEBUG_OFF;
        this.j = true;
        this.k = false;
        this.f3064a = null;
        this.f3065b = null;
        this.f3066c = null;
        this.f3067d = null;
        this.f3068e = null;
        this.m = null;
    }

    public static boolean s() {
        r rVar = w;
        if (rVar == null) {
            return false;
        }
        return rVar.d();
    }

    public static SensorsDataAPI t() {
        if (s()) {
            return new k();
        }
        synchronized (u) {
            if (u.size() > 0) {
                Iterator<SensorsDataAPI> it = u.values().iterator();
                if (it.hasNext()) {
                    return it.next();
                }
            }
            return new k();
        }
    }

    public final void a(String str) throws InvalidDataException {
    }

    public void a(boolean z) {
    }

    public void b(String str) {
    }

    public void d(String str) {
        this.n.a(new c(str));
    }

    public void e() {
        try {
            r a2 = SensorsDataUtils.a(this.f3067d.a());
            if (a2 == null) {
                a2 = new r();
            }
            if (a2.c()) {
                a(DebugMode.DEBUG_OFF);
            }
            if (a2.a() != 0) {
                a(a2.a());
            }
            if (a2.d()) {
                try {
                    h();
                } catch (Exception unused) {
                }
            }
            w = a2;
        } catch (Exception unused2) {
        }
    }

    public void f() {
        if (this.k) {
            this.f3071h = null;
        }
    }

    public void g() {
        this.f3065b.a();
    }

    public void h() {
        this.f3065b.b();
    }

    public void i() {
        this.n.a(new a());
    }

    public int j() {
        return x.f11732c;
    }

    public int k() {
        return x.f11736g;
    }

    public long l() {
        return x.f11734e;
    }

    public int m() {
        if (e.t.a.d.v.a.i() == null) {
            return 30000;
        }
        return e.t.a.d.v.a.i().h();
    }

    public boolean n() {
        if (s()) {
            return false;
        }
        r rVar = w;
        if (rVar != null) {
            if (rVar.b() == 0) {
                return false;
            }
            if (w.b() > 0) {
                return true;
            }
        }
        return this.f3070g;
    }

    public boolean o() {
        return x.f11738i;
    }

    public boolean p() {
        return this.j;
    }

    public void q() {
        try {
            if (this.p != null) {
                this.p.enable();
            }
        } catch (Exception unused) {
        }
    }

    public void r() {
        try {
            if (this.p != null) {
                this.p.disable();
            }
        } catch (Exception unused) {
        }
    }

    public void c(int i2) {
        x.c(i2);
    }

    public final void d() {
        if (x.f11731b) {
            o.c();
        }
        if (x.f11730a != 0) {
            this.f3070g = true;
        }
        a(false);
        b(x.f11735f);
        if (!TextUtils.isEmpty(x.f11737h)) {
            b(x.f11737h);
        }
    }

    public void b(boolean z) {
        try {
            if (z) {
                if (this.p == null) {
                    this.p = new s(this.f3064a, 3);
                }
                this.p.enable();
            } else if (this.p != null) {
                this.p.disable();
                this.p = null;
            }
        } catch (Exception unused) {
        }
    }

    @Deprecated
    public void c(String str, JSONObject jSONObject) {
        this.n.a(new f(str, jSONObject));
    }

    public void c() {
        e.t.a.d.e value;
        synchronized (this.f3068e) {
            try {
                for (Map.Entry<String, e.t.a.d.e> entry : this.f3068e.entrySet()) {
                    if (entry != null && !"AppEnd".equals(entry.getKey().toString()) && (value = entry.getValue()) != null && !value.d()) {
                        value.b(((value.b() + SystemClock.elapsedRealtime()) - value.c()) - m());
                        value.c(SystemClock.elapsedRealtime());
                    }
                }
            } catch (Exception unused) {
            }
        }
    }

    public static SensorsDataAPI a(Context context) {
        if (s()) {
            return new k();
        }
        if (context == null) {
            return new k();
        }
        synchronized (u) {
            SensorsDataAPI sensorsDataAPI = u.get(context.getApplicationContext());
            if (sensorsDataAPI != null) {
                return sensorsDataAPI;
            }
            return new k();
        }
    }

    public boolean b(int i2) {
        r rVar = w;
        if (rVar == null || rVar.b() == -1) {
            int i3 = x.f11730a;
            return (i2 | i3) != i3;
        } else if (w.b() == 0) {
            return true;
        } else {
            return w.a(i2);
        }
    }

    public String e(String str) {
        try {
            String format = String.format("%s_%s_%s", str, UUID.randomUUID().toString().replace("-", "_"), "SATimer");
            b(format, TimeUnit.SECONDS);
            b(str, TimeUnit.SECONDS);
            return format;
        } catch (Exception unused) {
            return "";
        }
    }

    public SensorsDataAPI(Context context, DebugMode debugMode) {
        new ArrayList();
        DebugMode debugMode2 = DebugMode.DEBUG_OFF;
        this.j = true;
        this.k = false;
        this.f3064a = context;
        a(debugMode);
        String packageName = context.getApplicationContext().getPackageName();
        this.l = new ArrayList();
        new ArrayList();
        new ArrayList();
        e.t.a.d.v.d.a(context);
        this.f3066c = (e.t.a.d.v.g.g) e.t.a.d.v.d.a("super_properties");
        this.f3067d = (e.t.a.d.v.g.e) e.t.a.d.v.d.a("sensorsdata_sdk_configuration");
        this.n = t.b();
        this.o = new u();
        new Thread(this.o, "SA.TaskQueueThread").start();
        o.d();
        c(packageName);
        e.t.a.d.v.a.a(context, packageName);
        this.f3065b = e.t.a.d.b.a(this.f3064a);
        SensorsDataUtils.a(this.f3064a);
        e();
        if (Build.VERSION.SDK_INT >= 14) {
            Application application = (Application) context.getApplicationContext();
            this.s = new l(this, context);
            application.registerActivityLifecycleCallbacks(this.s);
            application.registerActivityLifecycleCallbacks(e.t.a.d.c.a());
        }
        this.f3068e = new HashMap();
        this.r = new e.t.a.d.w.a(context);
    }

    public static void a(Context context, i iVar) {
        if (context == null || iVar == null) {
            throw new NullPointerException("Context、SAConfigOptions 不可以为 null");
        }
        x = iVar;
        SensorsDataAPI a2 = a(context, DebugMode.DEBUG_OFF);
        if (!a2.f3069f) {
            a2.d();
        }
    }

    @Deprecated
    public void b(String str, TimeUnit timeUnit) {
        a(str, timeUnit);
    }

    public void b(String str, JSONObject jSONObject) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (str != null) {
            synchronized (this.f3068e) {
                e.t.a.d.e eVar = this.f3068e.get(str);
                if (eVar != null) {
                    eVar.a(elapsedRealtime);
                }
            }
        }
        this.n.a(new e(str, jSONObject));
    }

    public final void c(String str) {
        Bundle bundle;
        try {
            bundle = this.f3064a.getApplicationContext().getPackageManager().getApplicationInfo(str, 128).metaData;
        } catch (PackageManager.NameNotFoundException unused) {
            bundle = null;
        }
        if (bundle == null) {
            bundle = new Bundle();
        }
        if (x == null) {
            this.f3069f = false;
            x = new i();
        } else {
            this.f3069f = true;
        }
        if (x.f11731b) {
            o.c();
        }
        i iVar = x;
        if (iVar.f11732c == 0) {
            iVar.c(bundle.getInt("com.sensorsdata.analytics.android.FlushInterval", 15000));
        }
        i iVar2 = x;
        if (iVar2.f11733d == 0) {
            iVar2.b(bundle.getInt("com.sensorsdata.analytics.android.FlushBulkSize", 100));
        }
        i iVar3 = x;
        if (iVar3.f11734e == 0) {
            iVar3.a(33554432L);
        }
        this.f3070g = bundle.getBoolean("com.sensorsdata.analytics.android.AutoTrack", false);
        int i2 = x.f11730a;
        if (i2 != 0) {
            a(i2);
            this.f3070g = true;
        }
        b(x.f11735f);
        if (!TextUtils.isEmpty(x.f11737h)) {
            b(x.f11737h);
        }
        bundle.getBoolean("com.sensorsdata.analytics.android.ShowDebugInfoView", true);
        bundle.getBoolean("com.sensorsdata.analytics.android.DisableDefaultRemoteConfig", false);
        this.m = SensorsDataUtils.e(this.f3064a);
        if (TextUtils.isEmpty(this.m)) {
            this.m = bundle.getString("com.sensorsdata.analytics.android.MainProcessName");
        }
        v = SensorsDataUtils.b(this.f3064a, this.m);
        bundle.getBoolean("com.sensorsdata.analytics.android.DisableTrackDeviceId", false);
    }

    public static SensorsDataAPI a(Context context, DebugMode debugMode) {
        SensorsDataAPI sensorsDataAPI;
        if (context == null) {
            return new k();
        }
        synchronized (u) {
            Context applicationContext = context.getApplicationContext();
            sensorsDataAPI = u.get(applicationContext);
            if (sensorsDataAPI == null) {
                sensorsDataAPI = new SensorsDataAPI(applicationContext, debugMode);
                u.put(applicationContext, sensorsDataAPI);
            }
        }
        return sensorsDataAPI;
    }

    public void b() {
        e.t.a.d.e value;
        synchronized (this.f3068e) {
            try {
                for (Map.Entry<String, e.t.a.d.e> entry : this.f3068e.entrySet()) {
                    if (!(entry == null || (value = entry.getValue()) == null)) {
                        value.c(SystemClock.elapsedRealtime());
                    }
                }
            } catch (Exception unused) {
            }
        }
    }

    public static void a(g gVar) {
        synchronized (u) {
            for (SensorsDataAPI sensorsDataAPI : u.values()) {
                gVar.a(sensorsDataAPI);
            }
        }
    }

    public final void a(int i2) {
        if (i2 > 0 && i2 <= 15) {
            try {
                this.f3070g = true;
                x.a(i2 | x.f11730a);
            } catch (Exception unused) {
            }
        }
    }

    @Override // e.t.a.d.w.b
    public void a() {
        this.r.a();
    }

    public boolean a(Class<?> cls) {
        if (cls == null) {
            return false;
        }
        List<Integer> list = this.l;
        return ((list == null || !list.contains(Integer.valueOf(cls.hashCode()))) && cls.getAnnotation(q.class) == null && cls.getAnnotation(p.class) == null) ? false : true;
    }

    public boolean a(AutoTrackEventType autoTrackEventType) {
        if (autoTrackEventType == null) {
            return false;
        }
        return b(autoTrackEventType.eventValue);
    }

    public void a(String str, JSONObject jSONObject) {
        this.n.a(new b(str, jSONObject));
    }

    @Deprecated
    public void a(String str, TimeUnit timeUnit) {
        this.n.a(new d(str, timeUnit, SystemClock.elapsedRealtime()));
    }

    public void a(e.t.a.d.d dVar) {
        this.t = dVar;
        this.s.a(dVar);
    }

    public void a(DebugMode debugMode) {
        if (debugMode == DebugMode.DEBUG_OFF) {
            a(false);
        } else {
            a(true);
        }
    }

    public final void a(EventType eventType, String str, JSONObject jSONObject) {
        e.t.a.d.e eVar;
        JSONObject a2;
        JSONObject a3;
        try {
            if (!TextUtils.isEmpty(str)) {
                synchronized (this.f3068e) {
                    eVar = this.f3068e.get(str);
                    this.f3068e.remove(str);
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
                    if (!(this.t == null || (a3 = this.t.a(str)) == null)) {
                        SensorsDataUtils.a(a3, jSONObject2);
                    }
                } catch (Exception unused) {
                }
                synchronized (this.f3066c) {
                    SensorsDataUtils.a(this.f3066c.a(), jSONObject2);
                }
                try {
                    if (!(this.q == null || (a2 = this.q.a()) == null)) {
                        SensorsDataUtils.a(a2, jSONObject2);
                    }
                } catch (Exception unused2) {
                }
                try {
                    if (TextUtils.isEmpty(jSONObject2.optString("carrier"))) {
                        String c2 = SensorsDataUtils.c(this.f3064a);
                        if (!TextUtils.isEmpty(c2)) {
                            jSONObject2.put("carrier", c2);
                        }
                    }
                } catch (Exception unused3) {
                }
                if (eVar != null) {
                    try {
                        Double valueOf = Double.valueOf(eVar.a());
                        if (valueOf.doubleValue() > 0.0d) {
                            jSONObject.put(LocalMediaLoader.DURATION, valueOf);
                        }
                    } catch (Exception unused4) {
                    }
                }
                if (this.t != null) {
                    this.t.a(str, jSONObject);
                }
                jSONObject2.put("eventId", str);
                jSONObject2.put(CacheEntity.DATA, jSONObject);
                this.f3065b.a(jSONObject2);
            } catch (JSONException unused5) {
                throw new InvalidDataException("Unexpected property");
            }
        } catch (Exception unused6) {
        }
    }

    public void a(e.t.a.d.f fVar) {
        e.t.a.d.b.a(this.f3064a).a(fVar);
    }
}
