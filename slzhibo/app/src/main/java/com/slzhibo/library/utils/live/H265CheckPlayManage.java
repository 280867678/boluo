package com.slzhibo.library.utils.live;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.slzhibo.library.utils.LogManager;
import com.slzhibo.library.utils.SysConfigInfoManager;
import com.tomato.ijk.media.player.IMediaPlayer;
import com.tomato.ijk.media.player.IjkMediaPlayer;
import java.io.File;

/* loaded from: classes12.dex */
public class H265CheckPlayManage {
    private IMediaPlayer ijkMediaPlayer = createPlayer();

    public void startCheckPlay(Context context) {
        if (this.ijkMediaPlayer != null) {
            LogManager.t("H265CheckPlayManage>>");
            try {
                this.ijkMediaPlayer.setDataSource(context, Uri.parse(getModelFilePath(context, "hevc.flv")));
                this.ijkMediaPlayer.prepareAsync();
                setMute(true);
                this.ijkMediaPlayer.setOnPreparedListener(new IMediaPlayer.OnPreparedListener() { // from class: com.slzhibo.library.utils.live.H265CheckPlayManage.1
                    @Override // com.tomato.ijk.media.player.IMediaPlayer.OnPreparedListener
                    public void onPrepared(IMediaPlayer iMediaPlayer) {
                        H265CheckPlayManage.this.ijkMediaPlayer.start();
                    }
                });
            } catch (Exception unused) {
            }
            this.ijkMediaPlayer.setOnInfoListener(new IMediaPlayer.OnInfoListener() { // from class: com.slzhibo.library.utils.live.H265CheckPlayManage.2
                @Override // com.tomato.ijk.media.player.IMediaPlayer.OnInfoListener
                public boolean onInfo(IMediaPlayer iMediaPlayer, int i, int i2) {
                    LogManager.t("H265CheckPlayManage 拉流监听 :" + i + ",extra = " + i2);
                    if (i == 3 || i == 10002) {
                        SysConfigInfoManager.getInstance().setEnableH265checkPlay(true);
                    }
                    return true;
                }
            });
            this.ijkMediaPlayer.setOnErrorListener(new IMediaPlayer.OnErrorListener() { // from class: com.slzhibo.library.utils.live.H265CheckPlayManage.3
                @Override // com.tomato.ijk.media.player.IMediaPlayer.OnErrorListener
                public boolean onError(IMediaPlayer iMediaPlayer, int i, int i2) {
                    LogManager.t("H265CheckPlayManage onError ===> what = " + i + ",extra = " + i2);
                    SysConfigInfoManager.getInstance().setEnableH265checkPlay(false);
                    return true;
                }
            });
            this.ijkMediaPlayer.setOnCompletionListener(new IMediaPlayer.OnCompletionListener() { // from class: com.slzhibo.library.utils.live.H265CheckPlayManage.4
                @Override // com.tomato.ijk.media.player.IMediaPlayer.OnCompletionListener
                public void onCompletion(IMediaPlayer iMediaPlayer) {
                    LogManager.t("H265CheckPlayManage onCompletion >>> ");
                    H265CheckPlayManage.this.stopCheckPlay();
                }
            });
        }
    }

    public void stopCheckPlay() {
        IMediaPlayer iMediaPlayer = this.ijkMediaPlayer;
        if (iMediaPlayer != null && iMediaPlayer.isPlaying()) {
            LogManager.t("H265CheckPlayManage stopCheckPlay ");
            this.ijkMediaPlayer.stop();
            this.ijkMediaPlayer.release();
            this.ijkMediaPlayer = null;
        }
    }

    private void setMute(boolean z) {
        IMediaPlayer iMediaPlayer = this.ijkMediaPlayer;
        if (iMediaPlayer == null) {
            return;
        }
        if (z) {
            iMediaPlayer.setVolume(0.0f, 0.0f);
        } else {
            iMediaPlayer.setVolume(1.0f, 1.0f);
        }
    }

    private IMediaPlayer createPlayer() {
        IjkMediaPlayer ijkMediaPlayer = new IjkMediaPlayer();
        IjkMediaPlayer.native_setLogLevel(3);
        ijkMediaPlayer.setOption(4, "mediacodec", 1L);
        ijkMediaPlayer.setOption(4, "mediacodec_all_videos", 1L);
        ijkMediaPlayer.setOption(4, "mediacodec_hevc", 1L);
        ijkMediaPlayer.setOption(4, "opensles", 0L);
        if (TextUtils.isEmpty("")) {
            ijkMediaPlayer.setOption(4, "overlay-format", 842225234L);
        } else {
            ijkMediaPlayer.setOption(4, "overlay-format", "");
        }
        ijkMediaPlayer.setOption(4, "framedrop", 1L);
        ijkMediaPlayer.setOption(4, "start-on-prepared", 0L);
        ijkMediaPlayer.setOption(1, "http-detect-range-support", 0L);
        ijkMediaPlayer.setOption(1, "analyzemaxduration", 100L);
        ijkMediaPlayer.setOption(1, "probesize", 10240L);
        ijkMediaPlayer.setOption(1, "flush_packets", 1L);
        ijkMediaPlayer.setOption(4, "packet-buffering", 0L);
        ijkMediaPlayer.setOption(2, "skip_loop_filter", 0L);
        return ijkMediaPlayer;
    }

    public String getModelFilePath(Context context, String str) {
        copyFileIfNeed(context, str);
        return context.getFilesDir().getAbsolutePath() + File.separator + str;
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x0093 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0089 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void copyFileIfNeed(Context r8, String r9) {
        /*
            r7 = this;
            r0 = 0
            java.io.File r1 = new java.io.File     // Catch: all -> 0x0069, IOException -> 0x006c
            java.io.File r2 = r8.getFilesDir()     // Catch: all -> 0x0069, IOException -> 0x006c
            r1.<init>(r2, r9)     // Catch: all -> 0x0069, IOException -> 0x006c
            android.content.res.AssetManager r8 = r8.getAssets()     // Catch: all -> 0x0069, IOException -> 0x006c
            java.io.InputStream r8 = r8.open(r9)     // Catch: all -> 0x0069, IOException -> 0x006c
            long r2 = r1.length()     // Catch: all -> 0x005f, IOException -> 0x0064
            int r9 = r8.available()     // Catch: all -> 0x005f, IOException -> 0x0064
            long r4 = (long) r9
            int r9 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r9 != 0) goto L_0x002a
            if (r8 == 0) goto L_0x0029
            r8.close()     // Catch: IOException -> 0x0025
            goto L_0x0029
        L_0x0025:
            r8 = move-exception
            r8.printStackTrace()
        L_0x0029:
            return
        L_0x002a:
            java.io.FileOutputStream r9 = new java.io.FileOutputStream     // Catch: all -> 0x005f, IOException -> 0x0064
            r9.<init>(r1)     // Catch: all -> 0x005f, IOException -> 0x0064
            r0 = 1024(0x400, float:1.435E-42)
            byte[] r0 = new byte[r0]     // Catch: all -> 0x0053, IOException -> 0x0059
            int r1 = r8.read(r0)     // Catch: all -> 0x0053, IOException -> 0x0059
        L_0x0037:
            if (r1 <= 0) goto L_0x0042
            r2 = 0
            r9.write(r0, r2, r1)     // Catch: all -> 0x0053, IOException -> 0x0059
            int r1 = r8.read(r0)     // Catch: all -> 0x0053, IOException -> 0x0059
            goto L_0x0037
        L_0x0042:
            r9.flush()     // Catch: all -> 0x0053, IOException -> 0x0059
            r9.close()     // Catch: IOException -> 0x0049
            goto L_0x004d
        L_0x0049:
            r9 = move-exception
            r9.printStackTrace()
        L_0x004d:
            if (r8 == 0) goto L_0x0085
            r8.close()     // Catch: IOException -> 0x0081
            goto L_0x0085
        L_0x0053:
            r0 = move-exception
            r6 = r9
            r9 = r8
            r8 = r0
            r0 = r6
            goto L_0x0087
        L_0x0059:
            r0 = move-exception
            r6 = r9
            r9 = r8
            r8 = r0
            r0 = r6
            goto L_0x006e
        L_0x005f:
            r9 = move-exception
            r6 = r9
            r9 = r8
            r8 = r6
            goto L_0x0087
        L_0x0064:
            r9 = move-exception
            r6 = r9
            r9 = r8
            r8 = r6
            goto L_0x006e
        L_0x0069:
            r8 = move-exception
            r9 = r0
            goto L_0x0087
        L_0x006c:
            r8 = move-exception
            r9 = r0
        L_0x006e:
            r8.printStackTrace()     // Catch: all -> 0x0086
            if (r0 == 0) goto L_0x007b
            r0.close()     // Catch: IOException -> 0x0077
            goto L_0x007b
        L_0x0077:
            r8 = move-exception
            r8.printStackTrace()
        L_0x007b:
            if (r9 == 0) goto L_0x0085
            r9.close()     // Catch: IOException -> 0x0081
            goto L_0x0085
        L_0x0081:
            r8 = move-exception
            r8.printStackTrace()
        L_0x0085:
            return
        L_0x0086:
            r8 = move-exception
        L_0x0087:
            if (r0 == 0) goto L_0x0091
            r0.close()     // Catch: IOException -> 0x008d
            goto L_0x0091
        L_0x008d:
            r0 = move-exception
            r0.printStackTrace()
        L_0x0091:
            if (r9 == 0) goto L_0x009b
            r9.close()     // Catch: IOException -> 0x0097
            goto L_0x009b
        L_0x0097:
            r9 = move-exception
            r9.printStackTrace()
        L_0x009b:
            goto L_0x009d
        L_0x009c:
            throw r8
        L_0x009d:
            goto L_0x009c
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.utils.live.H265CheckPlayManage.copyFileIfNeed(android.content.Context, java.lang.String):void");
    }
}
