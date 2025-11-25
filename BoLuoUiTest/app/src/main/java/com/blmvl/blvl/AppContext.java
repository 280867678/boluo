package com.blmvl.blvl;


import static com.google.android.exoplayer2.util.Util.inferContentType;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;

import androidx.annotation.Nullable;
import androidx.multidex.MultiDex;

import com.blmvl.blvl.GreenDao.DaoMaster;
import com.blmvl.blvl.GreenDao.DaoSession;
import com.blmvl.blvl.service.UploadService;
import com.blmvl.blvl.util.CustomHttpDataSource;
import com.comod.baselib.BaseAppContext;
import com.flurry.android.FlurryAgent;
import com.google.android.exoplayer2.MediaItem;
import com.google.android.exoplayer2.source.MediaSource;
import com.google.android.exoplayer2.source.hls.HlsMediaSource;
import com.google.android.exoplayer2.upstream.DataSource;
import com.google.android.exoplayer2.upstream.DefaultBandwidthMeter;
import com.google.android.exoplayer2.upstream.DefaultDataSourceFactory;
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
//import p068e.p171j.p172a.p173a.p218v0.AbstractC4625j;
import tv.danmaku.ijk.media.exo2.Exo2PlayerManager;
import tv.danmaku.ijk.media.exo2.ExoMediaSourceInterceptListener;
import tv.danmaku.ijk.media.exo2.ExoPlayerCacheManager;
import tv.danmaku.ijk.media.exo2.ExoSourceManager;

public class AppContext extends BaseAppContext {

    /* renamed from: e */
    public static AppContext f336e;

    /* renamed from: f */
    public static Stack<Activity> f337f = new Stack<>();

    /* renamed from: d */
    public DaoSession f338d;

    /* renamed from: com.blmvl.blvl.AppContext$a */
    public class C0589a implements ExoMediaSourceInterceptListener {
        public C0589a(AppContext appContext) {
        }

        /* renamed from: a */
//        public static /* synthetic */ AbstractC4625j m333a(int i) {
//            return new CustomHttpDataSource("dd", null);
//        }

        @Override // p545tv.danmaku.ijk.media.exo2.ExoMediaSourceInterceptListener
        public MediaSource getMediaSource(String str, boolean z, boolean z2, boolean z3, File file) {
            if (!str.contains(".m3u8")) {
                return null;
            }
            DataSource.Factory m=new CustomHttpDataSource.Factory();
            return new HlsMediaSource.Factory(m).createMediaSource(MediaItem.fromUri(Uri.parse(str)));
//            return new MediaSource.Factory(m).createMediaSource(Uri.parse(str));
        }

        @Override
        public DataSource.Factory getHttpDataSourceFactory(String s, @Nullable TransferListener transferListener, int i, int i1, Map<String, String> map, boolean b) {
            return null;
        }
    }



    /* renamed from: a */
    public static AppContext m327a() {
        return f336e;
    }

    @Override // com.comod.baselib.BaseAppContext
    public void attachBaseContext(Context context) {
        MultiDex.install(this);
        super.attachBaseContext(context);
    }

    @Override // com.comod.baselib.BaseAppContext
    /* renamed from: b */
    public void mo11465b(Activity activity) {
        if (activity != null) {
            try {
                if (f337f != null) {
                    f337f.remove(activity);
                }
                if (!activity.isFinishing()) {
                    activity.finish();
                }
            } catch (Throwable th) {
//                L.m15779a(th.toString());
            }
        }
    }

    /* renamed from: c */
    public DaoSession mo11466c() {
        return this.f338d;
    }

    /* renamed from: d */
    public final void mo11467d() {
        this.f338d = new DaoMaster(new DaoMaster.DevOpenHelper(this, "boluo_vl.db").getWritableDatabase()).newSession();
    }

    @Override // com.comod.baselib.BaseAppContext
    public void onCreate() {
        super.onCreate();
        f336e = this;
        new FlurryAgent.Builder().withLogEnabled(true).build(this, "N4C76RRY8FSFNZ83F3MP");
        PlayerFactory.setPlayManager(Exo2PlayerManager.class);
        CacheFactory.setCacheManager(ExoPlayerCacheManager.class);
        GSYVideoType.setShowType(0);
        ExoSourceManager.setExoMediaSourceInterceptListener(new C0589a(this));
        mo11467d();
        startService(new Intent(this, UploadService.class));
    }

    @Override // com.comod.baselib.BaseAppContext
    public void onLowMemory() {
        super.onLowMemory();
    }

    @Override // com.comod.baselib.BaseAppContext
    public void onTrimMemory(int i) {
        super.onTrimMemory(i);
    }

    @Override // com.comod.baselib.BaseAppContext
    /* renamed from: a */
    public void mo11462a(Activity activity) {
        try {
            if (f337f == null) {
                f337f = new Stack<>();
            }
            f337f.add(activity);
        } catch (Throwable th) {
//            L.m15779a(th.toString());
        }
    }

    /* renamed from: b */
    public void mo11464b() {
        Stack<Activity> stack = f337f;
        if (!(stack == null || stack.isEmpty())) {
            int size = f337f.size();
            for (int i = 0; i < size; i++) {
                if (f337f.get(i) != null) {
                    try {
                        Activity activity = f337f.get(i);
                        if (!activity.isFinishing()) {
                            activity.finish();
                        }
                    } catch (Exception e) {
//                        L.m15779a(e.toString());
                    }
                }
            }
            f337f.clear();
        }
    }
}