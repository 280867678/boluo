package com.slzhibo.library.ui.view.ijkplayer;

import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Bitmap;
import android.media.AudioManager;
import android.net.Uri;
import android.os.Build;
import android.support.annotation.NonNull;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.MediaController;
import android.widget.TextView;
import com.tomato.ijk.media.player.IMediaPlayer;
import com.tomato.ijk.media.player.IjkMediaPlayer;
import com.tomato.ijk.media.player.IjkTimedText;
import com.tomato.ijk.media.player.misc.ITrackInfo;
import e.t.a.h.f.f.b;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* loaded from: classes2.dex */
public class IjkVideoView extends FrameLayout implements MediaController.MediaPlayerControl {
    public static final int[] O = {0, 1, 2, 4, 5};
    public long A;
    public TextView B;

    /* renamed from: c  reason: collision with root package name */
    public Uri f4839c;

    /* renamed from: d  reason: collision with root package name */
    public Map<String, String> f4840d;

    /* renamed from: i  reason: collision with root package name */
    public int f4845i;
    public int j;
    public int k;
    public int l;
    public int m;
    public e.t.a.h.f.f.a n;
    public j o;
    public int p;
    public int q;
    public Context v;
    public e.t.a.h.f.f.b w;
    public int x;
    public int y;
    public long z;

    /* renamed from: b  reason: collision with root package name */
    public String f4838b = "IjkVideoView";

    /* renamed from: e  reason: collision with root package name */
    public int f4841e = 0;

    /* renamed from: f  reason: collision with root package name */
    public int f4842f = 0;

    /* renamed from: g  reason: collision with root package name */
    public b.AbstractC0133b f4843g = null;

    /* renamed from: h  reason: collision with root package name */
    public IMediaPlayer f4844h = null;
    public boolean r = true;
    public boolean s = true;
    public boolean t = true;
    public boolean u = false;
    public IMediaPlayer.OnVideoSizeChangedListener C = new a();
    public IMediaPlayer.OnPreparedListener D = new b();
    public IMediaPlayer.OnCompletionListener E = new c();
    public IMediaPlayer.OnInfoListener F = new d();
    public IMediaPlayer.OnErrorListener G = new e();
    public IMediaPlayer.OnBufferingUpdateListener H = new f();
    public IMediaPlayer.OnSeekCompleteListener I = new g();
    public IMediaPlayer.OnTimedTextListener J = new h();
    public b.a K = new i();
    public int L = O[1];
    public List<Integer> M = new ArrayList();
    public int N = 0;

    /* loaded from: classes2.dex */
    public class a implements IMediaPlayer.OnVideoSizeChangedListener {
        public a() {
        }

        @Override // com.tomato.ijk.media.player.IMediaPlayer.OnVideoSizeChangedListener
        public void onVideoSizeChanged(IMediaPlayer iMediaPlayer, int i2, int i3, int i4, int i5) {
            IjkVideoView.this.f4845i = iMediaPlayer.getVideoWidth();
            IjkVideoView.this.j = iMediaPlayer.getVideoHeight();
            IjkVideoView.this.x = iMediaPlayer.getVideoSarNum();
            IjkVideoView.this.y = iMediaPlayer.getVideoSarDen();
            if (IjkVideoView.this.f4845i != 0 && IjkVideoView.this.j != 0) {
                if (IjkVideoView.this.w != null) {
                    IjkVideoView.this.w.setVideoSize(IjkVideoView.this.f4845i, IjkVideoView.this.j);
                    IjkVideoView.this.w.setVideoSampleAspectRatio(IjkVideoView.this.x, IjkVideoView.this.y);
                }
                IjkVideoView.this.requestLayout();
            }
        }
    }

    /* loaded from: classes2.dex */
    public class b implements IMediaPlayer.OnPreparedListener {
        public b() {
        }

        @Override // com.tomato.ijk.media.player.IMediaPlayer.OnPreparedListener
        public void onPrepared(IMediaPlayer iMediaPlayer) {
            IjkVideoView.this.z = System.currentTimeMillis();
            IjkVideoView.this.f4841e = 2;
            if (IjkVideoView.this.o != null) {
                IjkVideoView.this.o.onPrepared(IjkVideoView.this.f4844h);
            }
            if (IjkVideoView.this.n != null) {
                IjkVideoView.this.n.setEnabled(true);
            }
            IjkVideoView.this.f4845i = iMediaPlayer.getVideoWidth();
            IjkVideoView.this.j = iMediaPlayer.getVideoHeight();
            int i2 = IjkVideoView.this.q;
            if (i2 != 0) {
                IjkVideoView.this.seekTo(i2);
            }
            if (IjkVideoView.this.f4845i == 0 || IjkVideoView.this.j == 0) {
                if (IjkVideoView.this.f4842f == 3) {
                    IjkVideoView.this.start();
                }
            } else if (IjkVideoView.this.w != null) {
                IjkVideoView.this.w.setVideoSize(IjkVideoView.this.f4845i, IjkVideoView.this.j);
                IjkVideoView.this.w.setVideoSampleAspectRatio(IjkVideoView.this.x, IjkVideoView.this.y);
                if (IjkVideoView.this.w.shouldWaitForResize() && (IjkVideoView.this.k != IjkVideoView.this.f4845i || IjkVideoView.this.l != IjkVideoView.this.j)) {
                    return;
                }
                if (IjkVideoView.this.f4842f == 3) {
                    IjkVideoView.this.start();
                    if (IjkVideoView.this.n != null) {
                        IjkVideoView.this.n.show();
                    }
                } else if (IjkVideoView.this.isPlaying()) {
                } else {
                    if ((i2 != 0 || IjkVideoView.this.getCurrentPosition() > 0) && IjkVideoView.this.n != null) {
                        IjkVideoView.this.n.show(0);
                    }
                }
            }
        }
    }

    /* loaded from: classes2.dex */
    public class c implements IMediaPlayer.OnCompletionListener {
        public c() {
        }

        @Override // com.tomato.ijk.media.player.IMediaPlayer.OnCompletionListener
        public void onCompletion(IMediaPlayer iMediaPlayer) {
            IjkVideoView.this.f4841e = 5;
            IjkVideoView.this.f4842f = 5;
            if (IjkVideoView.this.n != null) {
                IjkVideoView.this.n.hide();
            }
            if (IjkVideoView.this.o != null) {
                IjkVideoView.this.o.onCompletion(IjkVideoView.this.f4844h);
            }
        }
    }

    /* loaded from: classes2.dex */
    public class d implements IMediaPlayer.OnInfoListener {
        public d() {
        }

        @Override // com.tomato.ijk.media.player.IMediaPlayer.OnInfoListener
        public boolean onInfo(IMediaPlayer iMediaPlayer, int i2, int i3) {
            if (IjkVideoView.this.o != null) {
                IjkVideoView.this.o.onInfo(iMediaPlayer, i2, i3);
            }
            if (i2 == 3) {
                Log.d(IjkVideoView.this.f4838b, "MEDIA_INFO_VIDEO_RENDERING_START:");
                return true;
            } else if (i2 == 901) {
                Log.d(IjkVideoView.this.f4838b, "MEDIA_INFO_UNSUPPORTED_SUBTITLE:");
                return true;
            } else if (i2 == 902) {
                Log.d(IjkVideoView.this.f4838b, "MEDIA_INFO_SUBTITLE_TIMED_OUT:");
                return true;
            } else if (i2 == 10001) {
                IjkVideoView.this.m = i3;
                String str = IjkVideoView.this.f4838b;
                Log.d(str, "MEDIA_INFO_VIDEO_ROTATION_CHANGED: " + i3);
                if (IjkVideoView.this.w == null) {
                    return true;
                }
                IjkVideoView.this.w.setVideoRotation(i3);
                return true;
            } else if (i2 != 10002) {
                switch (i2) {
                    case 700:
                        Log.d(IjkVideoView.this.f4838b, "MEDIA_INFO_VIDEO_TRACK_LAGGING:");
                        return true;
                    case 701:
                        Log.d(IjkVideoView.this.f4838b, "MEDIA_INFO_BUFFERING_START:");
                        return true;
                    case 702:
                        Log.d(IjkVideoView.this.f4838b, "MEDIA_INFO_BUFFERING_END:");
                        return true;
                    case 703:
                        String str2 = IjkVideoView.this.f4838b;
                        Log.d(str2, "MEDIA_INFO_NETWORK_BANDWIDTH: " + i3);
                        return true;
                    default:
                        switch (i2) {
                            case 800:
                                Log.d(IjkVideoView.this.f4838b, "MEDIA_INFO_BAD_INTERLEAVING:");
                                return true;
                            case 801:
                                Log.d(IjkVideoView.this.f4838b, "MEDIA_INFO_NOT_SEEKABLE:");
                                return true;
                            case 802:
                                Log.d(IjkVideoView.this.f4838b, "MEDIA_INFO_METADATA_UPDATE:");
                                return true;
                            default:
                                return true;
                        }
                }
            } else {
                Log.d(IjkVideoView.this.f4838b, "MEDIA_INFO_AUDIO_RENDERING_START:");
                return true;
            }
        }
    }

    /* loaded from: classes2.dex */
    public class e implements IMediaPlayer.OnErrorListener {
        public e() {
        }

        @Override // com.tomato.ijk.media.player.IMediaPlayer.OnErrorListener
        public boolean onError(IMediaPlayer iMediaPlayer, int i2, int i3) {
            String str = IjkVideoView.this.f4838b;
            Log.d(str, "Error: " + i2 + "," + i3);
            IjkVideoView.this.f4841e = -1;
            IjkVideoView.this.f4842f = -1;
            if (IjkVideoView.this.n != null) {
                IjkVideoView.this.n.hide();
            }
            if (IjkVideoView.this.o == null || IjkVideoView.this.o.onError(IjkVideoView.this.f4844h, i2, i3)) {
            }
            return true;
        }
    }

    /* loaded from: classes2.dex */
    public class f implements IMediaPlayer.OnBufferingUpdateListener {
        public f() {
        }

        @Override // com.tomato.ijk.media.player.IMediaPlayer.OnBufferingUpdateListener
        public void onBufferingUpdate(IMediaPlayer iMediaPlayer, int i2) {
            IjkVideoView.this.p = i2;
        }
    }

    /* loaded from: classes2.dex */
    public class g implements IMediaPlayer.OnSeekCompleteListener {
        public g() {
        }

        @Override // com.tomato.ijk.media.player.IMediaPlayer.OnSeekCompleteListener
        public void onSeekComplete(IMediaPlayer iMediaPlayer) {
            IjkVideoView.this.A = System.currentTimeMillis();
        }
    }

    /* loaded from: classes2.dex */
    public class h implements IMediaPlayer.OnTimedTextListener {
        public h() {
        }

        @Override // com.tomato.ijk.media.player.IMediaPlayer.OnTimedTextListener
        public void onTimedText(IMediaPlayer iMediaPlayer, IjkTimedText ijkTimedText) {
            if (ijkTimedText != null) {
                IjkVideoView.this.B.setText(ijkTimedText.getText());
            }
        }
    }

    /* loaded from: classes2.dex */
    public static class j implements IMediaPlayer.OnPreparedListener, IMediaPlayer.OnCompletionListener, IMediaPlayer.OnErrorListener, IMediaPlayer.OnInfoListener {
        @Override // com.tomato.ijk.media.player.IMediaPlayer.OnCompletionListener
        public void onCompletion(IMediaPlayer iMediaPlayer) {
        }

        @Override // com.tomato.ijk.media.player.IMediaPlayer.OnErrorListener
        public boolean onError(IMediaPlayer iMediaPlayer, int i2, int i3) {
            throw null;
        }

        @Override // com.tomato.ijk.media.player.IMediaPlayer.OnInfoListener
        public boolean onInfo(IMediaPlayer iMediaPlayer, int i2, int i3) {
            throw null;
        }

        @Override // com.tomato.ijk.media.player.IMediaPlayer.OnPreparedListener
        public void onPrepared(IMediaPlayer iMediaPlayer) {
        }
    }

    public IjkVideoView(Context context) {
        super(context);
        a(context);
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public boolean canPause() {
        return this.r;
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public boolean canSeekBackward() {
        return this.s;
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public boolean canSeekForward() {
        return this.t;
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public int getAudioSessionId() {
        return 0;
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public int getBufferPercentage() {
        if (this.f4844h != null) {
            return this.p;
        }
        return 0;
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public int getCurrentPosition() {
        if (d()) {
            return (int) this.f4844h.getCurrentPosition();
        }
        return 0;
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public int getDuration() {
        if (d()) {
            return (int) this.f4844h.getDuration();
        }
        return -1;
    }

    @TargetApi(15)
    public Bitmap getShortcut() {
        Bitmap bitmap;
        e.t.a.h.f.f.b bVar = this.w;
        if (!(bVar instanceof TextureRenderView)) {
            return null;
        }
        TextureRenderView textureRenderView = (TextureRenderView) bVar;
        try {
            bitmap = textureRenderView.getBitmap();
        } catch (OutOfMemoryError unused) {
            bitmap = null;
        }
        if (bitmap == null) {
            return bitmap;
        }
        Bitmap createBitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), textureRenderView.getTransform(null), true);
        bitmap.recycle();
        return createBitmap;
    }

    public ITrackInfo[] getTrackInfo() {
        IMediaPlayer iMediaPlayer = this.f4844h;
        if (iMediaPlayer == null) {
            return null;
        }
        return iMediaPlayer.getTrackInfo();
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public boolean isPlaying() {
        return d() && this.f4844h.isPlaying();
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i2, KeyEvent keyEvent) {
        boolean z = (i2 == 4 || i2 == 24 || i2 == 25 || i2 == 164 || i2 == 82 || i2 == 5 || i2 == 6) ? false : true;
        if (d() && z && this.n != null) {
            if (i2 == 79 || i2 == 85) {
                if (this.f4844h.isPlaying()) {
                    pause();
                    this.n.show();
                } else {
                    start();
                    this.n.hide();
                }
                return true;
            } else if (i2 == 126) {
                if (!this.f4844h.isPlaying()) {
                    start();
                    this.n.hide();
                }
                return true;
            } else if (i2 == 86 || i2 == 127) {
                if (this.f4844h.isPlaying()) {
                    pause();
                    this.n.show();
                }
                return true;
            } else {
                h();
            }
        }
        return super.onKeyDown(i2, keyEvent);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!d() || this.n == null) {
            return false;
        }
        h();
        return false;
    }

    @Override // android.view.View
    public boolean onTrackballEvent(MotionEvent motionEvent) {
        if (!d() || this.n == null) {
            return false;
        }
        h();
        return false;
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public void pause() {
        if (d() && this.f4844h.isPlaying()) {
            this.f4844h.pause();
            this.f4841e = 4;
        }
        this.f4842f = 4;
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public void seekTo(int i2) {
        if (d()) {
            System.currentTimeMillis();
            this.f4844h.seekTo(i2);
            this.q = 0;
            return;
        }
        this.q = i2;
    }

    public void setMediaController(e.t.a.h.f.f.a aVar) {
        e.t.a.h.f.f.a aVar2 = this.n;
        if (aVar2 != null) {
            aVar2.hide();
        }
        this.n = aVar;
        a();
    }

    public void setMute(boolean z) {
        this.u = z;
        IMediaPlayer iMediaPlayer = this.f4844h;
        if (iMediaPlayer == null) {
            return;
        }
        if (z) {
            iMediaPlayer.setVolume(0.0f, 0.0f);
        } else {
            iMediaPlayer.setVolume(1.0f, 1.0f);
        }
    }

    public void setOnPlayStateListener(j jVar) {
        this.o = jVar;
    }

    public void setRender(int i2) {
        if (i2 == 0) {
            setRenderView(null);
        } else if (i2 == 1) {
            setRenderView(new SurfaceRenderView(getContext()));
        } else if (i2 != 2) {
            Log.e(this.f4838b, String.format(Locale.getDefault(), "invalid render %d\n", Integer.valueOf(i2)));
        } else {
            TextureRenderView textureRenderView = new TextureRenderView(getContext());
            if (this.f4844h != null) {
                textureRenderView.getSurfaceHolder().bindToMediaPlayer(this.f4844h);
                textureRenderView.setVideoSize(this.f4844h.getVideoWidth(), this.f4844h.getVideoHeight());
                textureRenderView.setVideoSampleAspectRatio(this.f4844h.getVideoSarNum(), this.f4844h.getVideoSarDen());
                textureRenderView.setAspectRatio(this.L);
            }
            setRenderView(textureRenderView);
        }
    }

    public void setRenderView(e.t.a.h.f.f.b bVar) {
        int i2;
        int i3;
        if (this.w != null) {
            IMediaPlayer iMediaPlayer = this.f4844h;
            if (iMediaPlayer != null) {
                iMediaPlayer.setDisplay(null);
            }
            View view = this.w.getView();
            this.w.b(this.K);
            this.w = null;
            removeView(view);
        }
        if (bVar != null) {
            this.w = bVar;
            bVar.setAspectRatio(this.L);
            int i4 = this.f4845i;
            if (i4 > 0 && (i3 = this.j) > 0) {
                bVar.setVideoSize(i4, i3);
            }
            int i5 = this.x;
            if (i5 > 0 && (i2 = this.y) > 0) {
                bVar.setVideoSampleAspectRatio(i5, i2);
            }
            View view2 = this.w.getView();
            view2.setLayoutParams(new LayoutParams(-2, -2, 17));
            addView(view2);
            this.w.a(this.K);
            this.w.setVideoRotation(this.m);
        }
    }

    public void setVideoPath(String str) {
        setVideoURI(Uri.parse(str));
    }

    public void setVideoURI(Uri uri) {
        a(uri, (Map<String, String>) null);
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public void start() {
        if (d()) {
            this.f4844h.start();
            this.f4841e = 3;
        }
        this.f4842f = 3;
    }

    public final void c() {
        this.M.clear();
        this.M.add(1);
        this.M.get(this.N).intValue();
        setRender(2);
    }

    public final boolean d() {
        int i2;
        return (this.f4844h == null || (i2 = this.f4841e) == -1 || i2 == 0 || i2 == 1) ? false : true;
    }

    @TargetApi(23)
    public final void e() {
        if (this.f4839c != null && this.f4843g != null) {
            a(false);
            ((AudioManager) this.v.getSystemService("audio")).requestAudioFocus(null, 3, 1);
            try {
                this.f4844h = b();
                getContext();
                this.f4844h.setOnPreparedListener(this.D);
                this.f4844h.setOnVideoSizeChangedListener(this.C);
                this.f4844h.setOnCompletionListener(this.E);
                this.f4844h.setOnErrorListener(this.G);
                this.f4844h.setOnInfoListener(this.F);
                this.f4844h.setOnBufferingUpdateListener(this.H);
                this.f4844h.setOnSeekCompleteListener(this.I);
                this.f4844h.setOnTimedTextListener(this.J);
                this.p = 0;
                this.f4839c.getScheme();
                if (Build.VERSION.SDK_INT >= 14) {
                    this.f4844h.setDataSource(this.v, this.f4839c, this.f4840d);
                } else {
                    this.f4844h.setDataSource(this.f4839c.toString());
                }
                a(this.f4844h, this.f4843g);
                this.f4844h.setAudioStreamType(3);
                this.f4844h.setScreenOnWhilePlaying(true);
                System.currentTimeMillis();
                this.f4844h.prepareAsync();
                setMute(this.u);
                this.f4841e = 1;
                a();
            } catch (IOException e2) {
                String str = this.f4838b;
                Log.w(str, "Unable to open content: " + this.f4839c, e2);
                this.f4841e = -1;
                this.f4842f = -1;
                this.G.onError(this.f4844h, 1, 0);
            } catch (IllegalArgumentException e3) {
                String str2 = this.f4838b;
                Log.w(str2, "Unable to open content: " + this.f4839c, e3);
                this.f4841e = -1;
                this.f4842f = -1;
                this.G.onError(this.f4844h, 1, 0);
            }
        }
    }

    public void f() {
        IMediaPlayer iMediaPlayer = this.f4844h;
        if (iMediaPlayer != null) {
            iMediaPlayer.setDisplay(null);
        }
    }

    public void g() {
        IMediaPlayer iMediaPlayer = this.f4844h;
        if (iMediaPlayer != null) {
            iMediaPlayer.stop();
            this.f4844h.release();
            this.f4844h = null;
            this.f4841e = 0;
            this.f4842f = 0;
            ((AudioManager) this.v.getSystemService("audio")).abandonAudioFocus(null);
        }
    }

    public final void h() {
        if (this.n.isShowing()) {
            this.n.hide();
        } else {
            this.n.show();
        }
    }

    public IMediaPlayer b() {
        if (this.f4839c == null) {
            return null;
        }
        IjkMediaPlayer ijkMediaPlayer = new IjkMediaPlayer();
        IjkMediaPlayer.native_setLogLevel(3);
        ijkMediaPlayer.setOption(4, "mediacodec", 0L);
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

    public final void a(Context context) {
        this.v = context.getApplicationContext();
        c();
        this.f4845i = 0;
        this.j = 0;
        setFocusable(true);
        setFocusableInTouchMode(true);
        requestFocus();
        this.f4841e = 0;
        this.f4842f = 0;
        this.B = new TextView(context);
        this.B.setTextSize(24.0f);
        this.B.setGravity(17);
        addView(this.B, new LayoutParams(-1, -2, 80));
    }

    /* loaded from: classes2.dex */
    public class i implements b.a {
        public i() {
        }

        @Override // e.t.a.h.f.f.b.a
        public void a(@NonNull b.AbstractC0133b bVar, int i2, int i3, int i4) {
            if (bVar.getRenderView() != IjkVideoView.this.w) {
                Log.e(IjkVideoView.this.f4838b, "onSurfaceChanged: unmatched render callback\n");
                return;
            }
            IjkVideoView.this.k = i3;
            IjkVideoView.this.l = i4;
            boolean z = true;
            boolean z2 = IjkVideoView.this.f4842f == 3;
            if (IjkVideoView.this.w.shouldWaitForResize() && !(IjkVideoView.this.f4845i == i3 && IjkVideoView.this.j == i4)) {
                z = false;
            }
            if (IjkVideoView.this.f4844h != null && z2 && z) {
                if (IjkVideoView.this.q != 0) {
                    IjkVideoView ijkVideoView = IjkVideoView.this;
                    ijkVideoView.seekTo(ijkVideoView.q);
                }
                IjkVideoView.this.start();
            }
        }

        @Override // e.t.a.h.f.f.b.a
        public void a(@NonNull b.AbstractC0133b bVar, int i2, int i3) {
            if (bVar.getRenderView() != IjkVideoView.this.w) {
                Log.e(IjkVideoView.this.f4838b, "onSurfaceCreated: unmatched render callback\n");
                return;
            }
            IjkVideoView.this.f4843g = bVar;
            if (IjkVideoView.this.f4844h != null) {
                IjkVideoView ijkVideoView = IjkVideoView.this;
                ijkVideoView.a(ijkVideoView.f4844h, bVar);
                return;
            }
            IjkVideoView.this.e();
        }

        @Override // e.t.a.h.f.f.b.a
        public void a(@NonNull b.AbstractC0133b bVar) {
            if (bVar.getRenderView() != IjkVideoView.this.w) {
                Log.e(IjkVideoView.this.f4838b, "onSurfaceDestroyed: unmatched render callback\n");
                return;
            }
            IjkVideoView.this.f4843g = null;
            IjkVideoView.this.f();
        }
    }

    public final void a(Uri uri, Map<String, String> map) {
        this.f4839c = uri;
        this.f4840d = map;
        this.q = 0;
        e();
        requestLayout();
        invalidate();
    }

    public IjkVideoView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a(context);
    }

    public final void a() {
        e.t.a.h.f.f.a aVar;
        if (this.f4844h != null && (aVar = this.n) != null) {
            aVar.setMediaPlayer(this);
            this.n.setAnchorView(getParent() instanceof View ? (View) getParent() : this);
            this.n.setEnabled(d());
        }
    }

    public final void a(IMediaPlayer iMediaPlayer, b.AbstractC0133b bVar) {
        if (iMediaPlayer != null) {
            if (bVar == null) {
                iMediaPlayer.setDisplay(null);
            } else {
                bVar.bindToMediaPlayer(iMediaPlayer);
            }
        }
    }

    public void a(boolean z) {
        IMediaPlayer iMediaPlayer = this.f4844h;
        if (iMediaPlayer != null) {
            iMediaPlayer.reset();
            this.f4844h.release();
            this.f4844h = null;
            this.f4841e = 0;
            if (z) {
                this.f4842f = 0;
            }
            ((AudioManager) this.v.getSystemService("audio")).abandonAudioFocus(null);
        }
    }

    public void a(String str) {
        setVideoPath(str);
        setRender(2);
        start();
    }

    public IjkVideoView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        a(context);
    }
}
