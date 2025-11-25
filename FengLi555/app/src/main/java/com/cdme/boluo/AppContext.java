package com.cdme.boluo;

import android.app.Activity;
import android.app.Application;
import android.net.Uri;

import androidx.annotation.Nullable;

import com.cdme.boluo.Utils.MyDefaultHttpDataSource;
import com.google.android.exoplayer2.MediaItem;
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

import tv.danmaku.ijk.media.exo2.Exo2PlayerManager;
import tv.danmaku.ijk.media.exo2.ExoMediaSourceInterceptListener;
import tv.danmaku.ijk.media.exo2.ExoPlayerCacheManager;
import tv.danmaku.ijk.media.exo2.ExoSourceManager;

public class AppContext extends Application {
    public static AppContext f336e;

    public void onCreate() {
        super.onCreate();

        PlayerFactory.setPlayManager(Exo2PlayerManager.class);
        CacheFactory.setCacheManager(ExoPlayerCacheManager.class);
        GSYVideoType.setShowType(0);
        ExoSourceManager.setExoMediaSourceInterceptListener(new ExoMediaSourceInterceptListener() {
            @Override
            public MediaSource getMediaSource(String dataSource, boolean preview, boolean cacheEnable, boolean isLooping, File cacheDir) {
                if (!dataSource.contains(".m3u8")) {
                    return null;
                }
                DataSource.Factory m=new MyDefaultHttpDataSource.Factory();
                return new HlsMediaSource.Factory(m).createMediaSource(MediaItem.fromUri(Uri.parse(dataSource)));
            }

            @Override
            public DataSource.Factory getHttpDataSourceFactory(String s, @Nullable TransferListener transferListener, int i, int i1, Map<String, String> map, boolean b) {
                return null;
            }
        });
        f336e = this;
    }

//    public class C0589a implements ExoMediaSourceInterceptListener {
//        public C0589a(AppContext appContext) {
//        }
//
//        /* renamed from: a */
//        public static /* synthetic */ AbstractC4620j m333a(int i) {
//            return new CustomHttpDataSource("dd", null);
//        }
//
//        @Override // p545tv.danmaku.ijk.media.exo2.ExoMediaSourceInterceptListener
//        public MediaSource getMediaSource(String str, boolean z, boolean z2, boolean z3, File file) {
//            if (!str.contains(".m3u8")) {
//                return null;
//            }
//            return new HlsMediaSource.C4539b(lambda.f12169a).mo36757a(Uri.parse(str));
//        }
//
//        @Override
//        public DataSource.Factory getHttpDataSourceFactory(String s, @Nullable TransferListener transferListener, int i, int i1, Map<String, String> map, boolean b) {
//            return null;
//        }
//    }


    public static AppContext m21299a() {
        return f336e;
    }

}
