package com.slzhibo.library.analytics;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;

import com.slzhibo.library.analytics.data.DbAdapter;
import com.slzhibo.library.analytics.util.NetworkUtils;

import org.json.JSONObject;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

//import data.DbAdapter;
//import util.NetworkUtils;

/* renamed from: e.t.a.d.b */
/* loaded from: classes2.dex */
public class AnalyticsMessages {

    /* renamed from: e */
    public static final Map<Context, AnalyticsMessages> f17525e = new HashMap();

    /* renamed from: b */
    public final Context f17527b;

    /* renamed from: d */
    public GetAnalyticsDataListener f17529d;

    /* renamed from: c */
    public final DbAdapter f17528c = DbAdapter.m4475i();

    /* renamed from: a */
    public final C4784a f17526a = new C4784a();

    public AnalyticsMessages(Context context) {
        this.f17527b = context;
    }

    /* renamed from: c */
    public final void m4575c() {
        List<JSONObject> c;
        GetAnalyticsDataListener fVar;
        if (SensorsDataAPI.m18467a(this.f17527b).m18443p() && SensorsDataAPI.f4548v && NetworkUtils.m4446a(this.f17527b)) {
            if (!NetworkUtils.m4444a(NetworkUtils.m4443b(this.f17527b), SensorsDataAPI.m18467a(this.f17527b).m18445k())) {
                return;
            }
            synchronized (this.f17528c) {
                c = this.f17528c.m4481c();
            }
            if ((c != null || c.size() != 0) && (fVar = this.f17529d) != null) {
                fVar.mo1094a(c);
            }
        }
    }

    /* renamed from: a */
    public void m4579a(GetAnalyticsDataListener fVar) {
        this.f17529d = fVar;
    }

    /* renamed from: b */
    public void m4577b() {
        Message obtain = Message.obtain();
        obtain.what = 3;
        this.f17526a.m4574a(obtain);
    }

    /* renamed from: a */
    public static AnalyticsMessages m4581a(Context context) {
        AnalyticsMessages bVar;
        synchronized (f17525e) {
            Context applicationContext = context.getApplicationContext();
            if (!f17525e.containsKey(applicationContext)) {
                bVar = new AnalyticsMessages(applicationContext);
                f17525e.put(applicationContext, bVar);
            } else {
                bVar = f17525e.get(applicationContext);
            }
        }
        return bVar;
    }

    /* compiled from: AnalyticsMessages.java */
    /* renamed from: e.t.a.d.b$a */
    /* loaded from: classes2.dex */
    public class C4784a {

        /* renamed from: a */
        public final Object f17530a = new Object();

        /* renamed from: b */
        public Handler f17531b;

        /* compiled from: AnalyticsMessages.java */
        /* renamed from: e.t.a.d.b$a$a */
        /* loaded from: classes2.dex */
        public class HandlerC4785a extends Handler {
            public HandlerC4785a(Looper looper) {
                super(looper);
            }

            @Override // android.os.Handler
            public void handleMessage(Message message) {
                try {
                    if (message.what == 3) {
                        AnalyticsMessages.this.m4575c();
                    } else if (message.what == 4) {
                        AnalyticsMessages.this.f17528c.m4484b();
                    }
                } catch (Exception unused) {
                }
            }
        }

        public C4784a() {
            HandlerThread handlerThread = new HandlerThread("com.slzhibo.live.analytics.AnalyticsMessages.Worker", 1);
            handlerThread.start();
            this.f17531b = new HandlerC4785a(handlerThread.getLooper());
        }

        /* renamed from: a */
        public void m4574a(Message message) {
            synchronized (this.f17530a) {
                if (this.f17531b != null) {
                    this.f17531b.sendMessage(message);
                }
            }
        }

        /* renamed from: a */
        public void m4573a(Message message, long j) {
            synchronized (this.f17530a) {
                if (this.f17531b != null && !this.f17531b.hasMessages(message.what)) {
                    this.f17531b.sendMessageDelayed(message, j);
                }
            }
        }
    }

    /* renamed from: a */
    public void m4578a(JSONObject jSONObject) {
        try {
            synchronized (this.f17528c) {
                this.f17528c.m4485a(jSONObject);
                Message obtain = Message.obtain();
                obtain.what = 3;
                this.f17526a.m4573a(obtain, SensorsDataAPI.m18467a(this.f17527b).mo4536j());
            }
        } catch (Exception unused) {
        }
    }

    /* renamed from: a */
    public void m4582a() {
        Message obtain = Message.obtain();
        obtain.what = 4;
        this.f17526a.m4574a(obtain);
    }
}
