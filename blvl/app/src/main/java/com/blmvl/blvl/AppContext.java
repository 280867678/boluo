package com.blmvl.blvl;

import android.app.Activity;
import android.content.Context;

import java.util.Stack;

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
        public static /* synthetic */ AbstractC4620j m333a(int i) {
            return new CustomHttpDataSource("dd", null);
        }

        @Override // p545tv.danmaku.ijk.media.exo2.ExoMediaSourceInterceptListener
        public MediaSource getMediaSource(String str, boolean z, boolean z2, boolean z3, File file) {
            if (!str.contains(".m3u8")) {
                return null;
            }
            return new HlsMediaSource.C4539b(lambda.f12169a).mo36757a(Uri.parse(str));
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
                L.m15772a(th.toString());
            }
        }
    }

    /* renamed from: c */
    public DaoSession mo11466c() {
        return this.f338d;
    }

    /* renamed from: d */
    public final void mo11467d() {
        this.f338d = new DaoMaster(new DaoMaster.C4076a(this, "boluo_vl.db").getWritableDatabase()).mo34432a();
    }

    @Override // com.comod.baselib.BaseAppContext
    public void onCreate() {
        super.onCreate();
        f336e = this;
        new FlurryAgent.Builder().withLogEnabled(true).build(this, "N4C76RRY8FSFNZ83F3MP");
        PlayerFactory.m21358a(Exo2PlayerManager.class);
        CacheFactory.m21285a(ExoPlayerCacheManager.class);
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
            L.m15772a(th.toString());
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
                        L.m15772a(e.toString());
                    }
                }
            }
            f337f.clear();
        }
    }
}
