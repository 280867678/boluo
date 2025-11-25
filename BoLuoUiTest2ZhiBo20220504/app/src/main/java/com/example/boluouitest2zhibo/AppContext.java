package com.example.boluouitest2zhibo;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.util.Log;

import androidx.annotation.Nullable;
import androidx.multidex.MultiDex;




import com.example.boluouitest2zhibo.comod.baselib.BaseAppContext;
import com.example.boluouitest2zhibo.greendao.db.DaoMaster;
import com.example.boluouitest2zhibo.greendao.db.DaoSession;
import com.example.boluouitest2zhibo.service.UploadService;
import com.google.android.exoplayer2.source.MediaSource;
import com.google.android.exoplayer2.source.hls.HlsMediaSource;
import com.google.android.exoplayer2.upstream.DataSource;
import com.google.android.exoplayer2.upstream.TransferListener;
//import com.shuyu.gsyvideoplayer.cache.CacheFactory;
//import com.shuyu.gsyvideoplayer.player.PlayerFactory;
//import com.shuyu.gsyvideoplayer.utils.GSYVideoType;

import java.io.File;
import java.util.Map;
import java.util.Stack;

//import tv.danmaku.ijk.media.exo2.Exo2PlayerManager;
//import tv.danmaku.ijk.media.exo2.ExoMediaSourceInterceptListener;
//import tv.danmaku.ijk.media.exo2.ExoPlayerCacheManager;
//import tv.danmaku.ijk.media.exo2.ExoSourceManager;

public class AppContext extends BaseAppContext {



    public static AppContext f336e;

    /* renamed from: f */
    public static Stack<Activity> f337f = new Stack<>();
    /* renamed from: d */
    public DaoSession f338d;

    @Override // com.comod.baselib.BaseAppContext, android.app.Application
    public void onCreate() {
        super.onCreate();
        f336e = this;
//        ARouter.init(this); // 尽可能早，推荐在Application中初始化
//        new FlurryAgent.Builder().withLogEnabled(true).build(this, "N4C76RRY8FSFNZ83F3MP");
//        PlayerFactory.setPlayManager(Exo2PlayerManager.class);
//        CacheFactory.setCacheManager(ExoPlayerCacheManager.class);
//        GSYVideoType.setShowType(0);
//        ExoSourceManager.setExoMediaSourceInterceptListener(new C0589a(this));
        m21296d();
        startService(new Intent(this, UploadService.class));
    }
    /* renamed from: d */
    public final void m21296d() {
//        DaoMaster.DevOpenHelper devOpenHelper = new DaoMaster.DevOpenHelper(this, "zbc_test.db");
//        SQLiteDatabase db = devOpenHelper.getWritableDatabase();
//        DaoMaster daoMaster = new DaoMaster(db);
//        daoSession = daoMaster.newSession();

        this.f338d = new DaoMaster(new DaoMaster.DevOpenHelper(this, "boluo_vl.db").getWritableDatabase()).newSession();
    }

    @Override // com.comod.baselib.BaseAppContext, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        MultiDex.install(this);
        super.attachBaseContext(context);
    }

    @Override // com.comod.baselib.BaseAppContext, android.app.Application, android.content.ComponentCallbacks
    public void onLowMemory() {
        super.onLowMemory();
    }

    @Override // com.comod.baselib.BaseAppContext, android.app.Application, android.content.ComponentCallbacks2
    public void onTrimMemory(int i) {
        super.onTrimMemory(i);
    }


    /* renamed from: com.blmvl.blvl.AppContext$a */
    /* loaded from: classes.dex */
//    public class C0589a implements ExoMediaSourceInterceptListener {
//        public C0589a(AppContext appContext) {
//        }
//
////        /* renamed from: a */
////        public static DataSource m21295a(int i) {
////            return new CustomHttpDataSource("dd", null);
////        }
//
//        @Override // tv.danmaku.ijk.media.exo2.ExoMediaSourceInterceptListener
//        public MediaSource getMediaSource(String str, boolean z, boolean z2, boolean z3, File file) {
//            if (!str.contains(".m3u8")) {
//                return null;
//            }
//            DataSource.Factory m=new CustomHttpDataSource.Factory();
//            return new HlsMediaSource.Factory(m).createMediaSource(Uri.parse(str));
//        }
//
//        @Override
//        public DataSource.Factory getHttpDataSourceFactory(String s, @Nullable TransferListener transferListener, int i, int i1, Map<String, String> map, boolean b) {
//            return null;
//        }
//    }





    /* renamed from: a */
    public static AppContext m21299a() {
        return f336e;
    }

    /* renamed from: c */
    public DaoSession m21297c() {
        return this.f338d;
    }

    @Override // com.comod.baselib.BaseAppContext
    /* renamed from: a */
    public void mo20166a(Activity activity) {
        try {
            if (f337f == null) {
                f337f = new Stack<>();
            }
            f337f.add(activity);
        } catch (Throwable th) {
            Log.e(th.toString(),"121");
        }
    }



    @Override // com.comod.baselib.BaseAppContext
    /* renamed from: b */
    public void mo20165b(Activity activity) {
        if (activity != null) {
            try {
                if (f337f != null) {
                    f337f.remove(activity);
                }
                if (!activity.isFinishing()) {
                    activity.finish();
                }
            } catch (Throwable th) {
                Log.e(th.toString(),"151");
            }
        }
    }



    /* renamed from: b */
    public void m21298b() {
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
                        Log.e(e.toString(),"159");
                    }
                }
            }
            f337f.clear();
        }
    }



}
