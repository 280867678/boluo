package com.blmvl.blvl;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.support.multidex.MultiDex;
import com.blmvl.blvl.service.UploadService;
import com.comod.baselib.BaseAppContext;
import com.flurry.android.FlurryAgent;
import com.shuyu.gsyvideoplayer.utils.GSYVideoType;
import e.c.a.d.a;
import e.c.a.d.b;
import e.c.a.k.k;
import e.f.a.d.t;
import e.j.a.a.r0.k0.l;
import e.j.a.a.r0.z;
import e.j.a.a.v0.j;
import e.s.a.h.c;
import java.io.File;
import java.util.Stack;
import tv.danmaku.ijk.media.exo2.Exo2PlayerManager;
import tv.danmaku.ijk.media.exo2.ExoMediaSourceInterceptListener;
import tv.danmaku.ijk.media.exo2.ExoPlayerCacheManager;
import tv.danmaku.ijk.media.exo2.ExoSourceManager;

/* loaded from: classes.dex */
public class AppContext extends BaseAppContext {

    /* renamed from: e  reason: collision with root package name */
    public static AppContext f178e;

    /* renamed from: f  reason: collision with root package name */
    public static Stack<Activity> f179f = new Stack<>();

    /* renamed from: d  reason: collision with root package name */
    public b f180d;

    /* loaded from: classes.dex */
    public class a implements ExoMediaSourceInterceptListener {
        public a(AppContext appContext) {
        }

        public static /* synthetic */ j a(int i2) {
            return new k("dd", null);
        }

        @Override // tv.danmaku.ijk.media.exo2.ExoMediaSourceInterceptListener
        public z getMediaSource(String str, boolean z, boolean z2, boolean z3, File file) {
            if (!str.contains(".m3u8")) {
                return null;
            }
            return new l.b(e.c.a.a.f7927a).a(Uri.parse(str));
        }
    }

    public static AppContext a() {
        return f178e;
    }

    @Override // com.comod.baselib.BaseAppContext, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        MultiDex.install(this);
        super.attachBaseContext(context);
    }

    @Override // com.comod.baselib.BaseAppContext
    public void b(Activity activity) {
        if (activity != null) {
            try {
                if (f179f != null) {
                    f179f.remove(activity);
                }
                if (!activity.isFinishing()) {
                    activity.finish();
                }
            } catch (Throwable th) {
                t.a(th.toString());
            }
        }
    }

    public b c() {
        return this.f180d;
    }

    public final void d() {
        this.f180d = new e.c.a.d.a(new a.C0074a(this, "boluo_vl.db").getWritableDatabase()).a();
    }

    @Override // com.comod.baselib.BaseAppContext, android.app.Application
    public void onCreate() {
        super.onCreate();
        f178e = this;
        new FlurryAgent.Builder().withLogEnabled(true).build(this, "N4C76RRY8FSFNZ83F3MP");
        c.a(Exo2PlayerManager.class);
        e.s.a.e.a.a(ExoPlayerCacheManager.class);
        GSYVideoType.setShowType(0);
        ExoSourceManager.setExoMediaSourceInterceptListener(new a(this));
        d();
        startService(new Intent(this, UploadService.class));
    }

    @Override // com.comod.baselib.BaseAppContext, android.app.Application, android.content.ComponentCallbacks
    public void onLowMemory() {
        super.onLowMemory();
    }

    @Override // com.comod.baselib.BaseAppContext, android.app.Application, android.content.ComponentCallbacks2
    public void onTrimMemory(int i2) {
        super.onTrimMemory(i2);
    }

    @Override // com.comod.baselib.BaseAppContext
    public void a(Activity activity) {
        try {
            if (f179f == null) {
                f179f = new Stack<>();
            }
            f179f.add(activity);
        } catch (Throwable th) {
            t.a(th.toString());
        }
    }

    public void b() {
        Stack<Activity> stack = f179f;
        if (!(stack == null || stack.isEmpty())) {
            int size = f179f.size();
            for (int i2 = 0; i2 < size; i2++) {
                if (f179f.get(i2) != null) {
                    try {
                        Activity activity = f179f.get(i2);
                        if (!activity.isFinishing()) {
                            activity.finish();
                        }
                    } catch (Exception e2) {
                        t.a(e2.toString());
                    }
                }
            }
            f179f.clear();
        }
    }
}
