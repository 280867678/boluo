package com.example.boluouitest2zhibo.Fragment.xinlei.utils;



import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.slzhibo.library.utils.LogManager;
import com.slzhibo.library.utils.SysConfigInfoManager;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;

import tv.danmaku.ijk.media.player.IMediaPlayer;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* loaded from: classes6.dex */
public class H265CheckPlayManage {
    private IMediaPlayer ijkMediaPlayer = createPlayer();

    public void startCheckPlay(Context context) {
        if (this.ijkMediaPlayer != null) {
            LogManager.m1188t("H265CheckPlayManage>>");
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
                    LogManager.m1188t("H265CheckPlayManage 拉流监听 :" + i + ",extra = " + i2);
                    if (i == 3 || i == 10002) {
                        SysConfigInfoManager.getInstance().setEnableH265checkPlay(true);
                    }
                    return true;
                }
            });
            this.ijkMediaPlayer.setOnErrorListener(new IMediaPlayer.OnErrorListener() { // from class: com.slzhibo.library.utils.live.H265CheckPlayManage.3
                @Override // com.tomato.ijk.media.player.IMediaPlayer.OnErrorListener
                public boolean onError(IMediaPlayer iMediaPlayer, int i, int i2) {
                    LogManager.m1188t("H265CheckPlayManage onError ===> what = " + i + ",extra = " + i2);
                    SysConfigInfoManager.getInstance().setEnableH265checkPlay(false);
                    return true;
                }
            });
            this.ijkMediaPlayer.setOnCompletionListener(new IMediaPlayer.OnCompletionListener() { // from class: com.slzhibo.library.utils.live.H265CheckPlayManage.4
                @Override // com.tomato.ijk.media.player.IMediaPlayer.OnCompletionListener
                public void onCompletion(IMediaPlayer iMediaPlayer) {
                    LogManager.m1188t("H265CheckPlayManage onCompletion >>> ");
                    H265CheckPlayManage.this.stopCheckPlay();
                }
            });
        }
    }

    public void stopCheckPlay() {
        IMediaPlayer iMediaPlayer = this.ijkMediaPlayer;
        if (iMediaPlayer != null && iMediaPlayer.isPlaying()) {
            LogManager.m1188t("H265CheckPlayManage stopCheckPlay ");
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
    */
    private void copyFileIfNeed(Context context, String str) {
        InputStream inputStream;
        IOException e;
        File file = null;
        InputStream open = null;
        FileOutputStream fileOutputStream = null;
        try {
            try {
                file = new File(context.getFilesDir(), str);
                open = context.getAssets().open(str);
                try {
                } catch (Throwable th) {
                    th = th;
                    inputStream = open;
                }
            } catch (IOException e3) {
                e3.printStackTrace();
                return;
            }
        } catch (Throwable th2) {
//            th = th2;
            inputStream = null;
        }
        try {
            if (file.length() != open.available()) {
                FileOutputStream fileOutputStream2 = new FileOutputStream(file);
                try {
                    byte[] bArr = new byte[1024];
                    for (int read = open.read(bArr); read > 0; read = open.read(bArr)) {
                        fileOutputStream2.write(bArr, 0, read);
                    }
                    fileOutputStream2.flush();
                    try {
                        fileOutputStream2.close();
                    } catch (IOException e5) {
                        e5.printStackTrace();
                    }
                } catch (IOException e6) {
                    e = e6;
                    inputStream = open;
                    fileOutputStream = fileOutputStream2;
                    try {
                        e.printStackTrace();
                        if (fileOutputStream != null) {
                            try {
                                fileOutputStream.close();
                            } catch (IOException e7) {
                                e7.printStackTrace();
                            }
                        }
                        if (inputStream != null) {
                            inputStream.close();
                        }
                        return;
                    } catch (Throwable th3) {
//                        th = th3;
                        if (fileOutputStream != null) {
                            try {
                                fileOutputStream.close();
                            } catch (IOException e8) {
                                e8.printStackTrace();
                            }
                        }
                        if (inputStream != null) {
                            try {
                                inputStream.close();
                            } catch (IOException e9) {
                                e9.printStackTrace();
                            }
                        }
//                        throw th;
                    }
                } catch (Throwable th4) {
//                    th = th4;
                    inputStream = open;
                    fileOutputStream = fileOutputStream2;
                    if (fileOutputStream != null) {
                    }
                    if (inputStream != null) {
                    }
//                    throw th;
                }
                if (open != null) {
                    open.close();
                }
            } else if (open != null) {
                try {
                    open.close();
                } catch (IOException e10) {
                    e10.printStackTrace();
                }
            }
        } catch (IOException ioException) {
            ioException.printStackTrace();
        }
    }
}

