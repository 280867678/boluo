package com.slzhibo.library.analytics;

import android.os.Process;

import org.json.JSONObject;

import java.io.PrintWriter;
import java.io.StringWriter;

import p067e.slzhibo.library.analytics.data.DbAdapter;
import p067e.slzhibo.library.analytics.util.SensorsDataTimer;

/* renamed from: e.t.a.d.o */
/* loaded from: classes2.dex */
public class SensorsDataExceptionHandler implements Thread.UncaughtExceptionHandler {

    /* renamed from: c */
    public static SensorsDataExceptionHandler f17559c = null;

    /* renamed from: d */
    public static boolean f17560d = false;

    /* renamed from: b */
    public Thread.UncaughtExceptionHandler f17561b = Thread.getDefaultUncaughtExceptionHandler();

    /* compiled from: SensorsDataExceptionHandler.java */
    /* renamed from: e.t.a.d.o$a */
    /* loaded from: classes2.dex */
    public class C4789a implements SensorsDataAPI.AbstractC1925g {

        /* renamed from: a */
        public final /* synthetic */ Throwable f17562a;

        public C4789a(SensorsDataExceptionHandler oVar, Throwable th) {
            this.f17562a = th;
        }

        @Override // com.slzhibo.library.analytics.SensorsDataAPI.AbstractC1925g
        /* renamed from: a */
        public void mo4506a(SensorsDataAPI sensorsDataAPI) {
            if (SensorsDataExceptionHandler.f17560d) {
                try {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        StringWriter stringWriter = new StringWriter();
                        PrintWriter printWriter = new PrintWriter(stringWriter);
                        this.f17562a.printStackTrace(printWriter);
                        for (Throwable cause = this.f17562a.getCause(); cause != null; cause = cause.getCause()) {
                            cause.printStackTrace(printWriter);
                        }
                        printWriter.close();
                        jSONObject.put("appCrashedReason", stringWriter.toString());
                    } catch (Exception unused) {
                    }
                    sensorsDataAPI.mo4550a("AppCrashed", jSONObject);
                } catch (Exception unused2) {
                }
            }
            SensorsDataTimer.m4438c().m4439b();
            DbAdapter.m4475i().m4491a(System.currentTimeMillis());
            DbAdapter.m4475i().m4492a(0);
            sensorsDataAPI.mo4537i();
        }
    }

    public SensorsDataExceptionHandler() {
        Thread.setDefaultUncaughtExceptionHandler(this);
    }

    /* renamed from: c */
    public static void m4508c() {
        f17560d = true;
    }

    /* renamed from: d */
    public static synchronized void m4507d() {
        synchronized (SensorsDataExceptionHandler.class) {
            if (f17559c == null) {
                f17559c = new SensorsDataExceptionHandler();
            }
        }
    }

    /* renamed from: a */
    public final void m4510a() {
        try {
            Process.killProcess(Process.myPid());
            System.exit(10);
        } catch (Exception unused) {
        }
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th) {
        try {
            SensorsDataAPI.m18462a(new C4789a(this, th));
            try {
                Thread.sleep(3000L);
            } catch (InterruptedException unused) {
            }
            if (this.f17561b != null) {
                this.f17561b.uncaughtException(thread, th);
            } else {
                m4510a();
            }
        } catch (Exception unused2) {
        }
    }
}
