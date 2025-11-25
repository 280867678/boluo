package com.blmvl.blvl;


import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
//import android.support.multidex.MultiDex;

import androidx.annotation.Nullable;
import androidx.multidex.MultiDex;

import com.blmvl.blvl.comd.BaseAppContext;
import com.blmvl.blvl.service.UploadService;
//import com.comod.baselib.BaseAppContext;
import com.flurry.android.FlurryAgent;
import com.google.android.exoplayer2.source.MediaSource;
import com.google.android.exoplayer2.source.hls.HlsMediaSource;
import com.google.android.exoplayer2.upstream.DataSource;
import com.google.android.exoplayer2.upstream.TransferListener;
import com.shuyu.gsyvideoplayer.cache.CacheFactory;
import com.shuyu.gsyvideoplayer.player.PlayerFactory;
import com.shuyu.gsyvideoplayer.utils.GSYVideoType;

import java.io.File;
import java.util.Map;
import java.util.Stack;

//import p068e.p104c.p105a.lambda;
//import p068e.p104c.p105a.p107d.DaoMaster;
//import p068e.p104c.p105a.p107d.DaoSession;
//import p068e.p104c.p105a.p114k.CustomHttpDataSource;
//import p068e.p131f.p132a.p136d.L;
//import p068e.p171j.p172a.p173a.p197r0.MediaSource;
//import p068e.p171j.p172a.p173a.p197r0.p202k0.HlsMediaSource;
//import p068e.p171j.p172a.p173a.p218v0.AbstractC4631j;
//import p068e.p292s.p293a.p295e.CacheFactory;
//import p068e.p292s.p293a.p298h.PlayerFactory;
import tv.danmaku.ijk.media.exo2.Exo2PlayerManager;
import tv.danmaku.ijk.media.exo2.ExoMediaSourceInterceptListener;
import tv.danmaku.ijk.media.exo2.ExoPlayerCacheManager;
import tv.danmaku.ijk.media.exo2.ExoSourceManager;

/* loaded from: classes4.dex */
public class AppContext extends BaseAppContext {

    /* renamed from: e */
    public static AppContext f337e;

    /* renamed from: f */
    public static Stack<Activity> f338f = new Stack<>();

    /* renamed from: d */
    public DaoSession f339d;

    /* renamed from: com.blmvl.blvl.AppContext$a */
    /* loaded from: classes4.dex */
    public class C0592a implements ExoMediaSourceInterceptListener {
        public C0592a(AppContext appContext) {
        }

        /* renamed from: a */
        public static /* synthetic */ AbstractC4631j m21294a(int i) {
            return new CustomHttpDataSource("dd", null);
        }

        @Override // tv.danmaku.ijk.media.exo2.ExoMediaSourceInterceptListener
        public MediaSource getMediaSource(String str, boolean z, boolean z2, boolean z3, File file) {
            if (!str.contains(".m3u8")) {
                return null;
            }
            return new HlsMediaSource.Factory(lambda.f12159a).m7290a(Uri.parse(str));
        }

        @Override
        public DataSource.Factory getHttpDataSourceFactory(String s, @Nullable TransferListener transferListener, int i, int i1, Map<String, String> map, boolean b) {
            return null;
        }
    }

    /* renamed from: a */
    public static AppContext m21298a() {
        return f337e;
    }

    @Override // com.comod.baselib.BaseAppContext, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        MultiDex.install(this);
        super.attachBaseContext(context);
    }

    @Override // com.comod.baselib.BaseAppContext
    /* renamed from: b */
    public void mo11465b(Activity activity) {
        if (activity != null) {
            try {
                if (f338f != null) {
                    f338f.remove(activity);
                }
                if (!activity.isFinishing()) {
                    activity.finish();
                }
            } catch (Throwable th) {
//                L.m9086a(th.toString());
            }
        }
    }

    /* renamed from: c */
    public DaoSession m21296c() {
        return this.f339d;
    }

    /* renamed from: d */
    public final void m21295d() {
        this.f339d = new DaoMaster(new DaoMaster.C4087a(this, "boluo_vl.db").getWritableDatabase()).m10185a();
    }

    @Override // com.comod.baselib.BaseAppContext, android.app.Application
    public void onCreate() {
        super.onCreate();
        f337e = this;
        new FlurryAgent.Builder().withLogEnabled(true).build(this, "N4C76RRY8FSFNZ83F3MP");
        PlayerFactory.setPlayManager(Exo2PlayerManager.class);
        CacheFactory.setCacheManager(ExoPlayerCacheManager.class);
        GSYVideoType.setShowType(0);
        ExoSourceManager.setExoMediaSourceInterceptListener(new C0592a(this));
        m21295d();
        startService(new Intent(this, UploadService.class));
    }

    @Override // com.comod.baselib.BaseAppContext, android.app.Application, android.content.ComponentCallbacks
    public void onLowMemory() {
        super.onLowMemory();
    }

    @Override // com.comod.baselib.BaseAppContext, android.app.Application, android.content.ComponentCallbacks2
    public void onTrimMemory(int i) {
        super.onTrimMemory(i);
    }

    @Override // com.comod.baselib.BaseAppContext
    /* renamed from: a */
    public void mo11462a(Activity activity) {
        try {
            if (f338f == null) {
                f338f = new Stack<>();
            }
            f338f.add(activity);
        } catch (Throwable th) {
//            L.m9086a(th.toString());
        }
    }

    /* renamed from: b */
    public void m21297b() {
        Stack<Activity> stack = f338f;
        if (!(stack == null || stack.isEmpty())) {
            int size = f338f.size();
            for (int i = 0; i < size; i++) {
                if (f338f.get(i) != null) {
                    try {
                        Activity activity = f338f.get(i);
                        if (!activity.isFinishing()) {
                            activity.finish();
                        }
                    } catch (Exception e) {
//                        L.m9086a(e.toString());
                    }
                }
            }
            f338f.clear();
        }
    }
}
