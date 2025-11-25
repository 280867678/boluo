package com.slzhibo.library.ui.view.ijkplayer;

import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.SurfaceTexture;
import android.os.Build;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import com.tomato.ijk.media.player.IMediaPlayer;
import com.tomato.ijk.media.player.ISurfaceTextureHolder;
import com.tomato.ijk.media.player.ISurfaceTextureHost;
import e.t.a.h.f.f.b;
import e.t.a.h.f.f.c;
import java.lang.ref.WeakReference;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@TargetApi(14)
/* loaded from: classes2.dex */
public class TextureRenderView extends TextureView implements e.t.a.h.f.f.b {

    /* renamed from: b  reason: collision with root package name */
    public c f4866b;

    /* renamed from: c  reason: collision with root package name */
    public b f4867c;

    /* loaded from: classes2.dex */
    public static final class a implements b.AbstractC0133b {

        /* renamed from: a  reason: collision with root package name */
        public TextureRenderView f4868a;

        /* renamed from: b  reason: collision with root package name */
        public SurfaceTexture f4869b;

        public a(@NonNull TextureRenderView textureRenderView, @Nullable SurfaceTexture surfaceTexture, @NonNull ISurfaceTextureHost iSurfaceTextureHost) {
            this.f4868a = textureRenderView;
            this.f4869b = surfaceTexture;
        }

        @Nullable
        public Surface a() {
            SurfaceTexture surfaceTexture = this.f4869b;
            if (surfaceTexture == null) {
                return null;
            }
            return new Surface(surfaceTexture);
        }

        @Override // e.t.a.h.f.f.b.AbstractC0133b
        @TargetApi(16)
        public void bindToMediaPlayer(IMediaPlayer iMediaPlayer) {
            if (iMediaPlayer != null) {
                if (Build.VERSION.SDK_INT < 16 || !(iMediaPlayer instanceof ISurfaceTextureHolder)) {
                    iMediaPlayer.setSurface(a());
                    return;
                }
                ISurfaceTextureHolder iSurfaceTextureHolder = (ISurfaceTextureHolder) iMediaPlayer;
                this.f4868a.f4867c.a(false);
                SurfaceTexture surfaceTexture = iSurfaceTextureHolder.getSurfaceTexture();
                if (surfaceTexture != null) {
                    this.f4868a.setSurfaceTexture(surfaceTexture);
                    return;
                }
                iSurfaceTextureHolder.setSurfaceTexture(this.f4869b);
                iSurfaceTextureHolder.setSurfaceTextureHost(this.f4868a.f4867c);
            }
        }

        @Override // e.t.a.h.f.f.b.AbstractC0133b
        @NonNull
        public e.t.a.h.f.f.b getRenderView() {
            return this.f4868a;
        }
    }

    /* loaded from: classes2.dex */
    public static final class b implements SurfaceTextureListener, ISurfaceTextureHost {

        /* renamed from: b  reason: collision with root package name */
        public SurfaceTexture f4870b;

        /* renamed from: c  reason: collision with root package name */
        public boolean f4871c;

        /* renamed from: d  reason: collision with root package name */
        public int f4872d;

        /* renamed from: e  reason: collision with root package name */
        public int f4873e;

        /* renamed from: i  reason: collision with root package name */
        public WeakReference<TextureRenderView> f4877i;

        /* renamed from: f  reason: collision with root package name */
        public boolean f4874f = true;

        /* renamed from: g  reason: collision with root package name */
        public boolean f4875g = false;

        /* renamed from: h  reason: collision with root package name */
        public boolean f4876h = false;
        public Map<b.a, Object> j = new ConcurrentHashMap();

        public b(@NonNull TextureRenderView textureRenderView) {
            this.f4877i = new WeakReference<>(textureRenderView);
        }

        public void b(@NonNull b.a aVar) {
            this.j.remove(aVar);
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i2, int i3) {
            this.f4870b = surfaceTexture;
            this.f4871c = false;
            this.f4872d = 0;
            this.f4873e = 0;
            a aVar = new a(this.f4877i.get(), surfaceTexture, this);
            for (b.a aVar2 : this.j.keySet()) {
                aVar2.a(aVar, 0, 0);
            }
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
            this.f4870b = surfaceTexture;
            this.f4871c = false;
            this.f4872d = 0;
            this.f4873e = 0;
            a aVar = new a(this.f4877i.get(), surfaceTexture, this);
            for (b.a aVar2 : this.j.keySet()) {
                aVar2.a(aVar);
            }
            Log.d("TextureRenderView", "onSurfaceTextureDestroyed: destroy: " + this.f4874f);
            return this.f4874f;
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i2, int i3) {
            this.f4870b = surfaceTexture;
            this.f4871c = true;
            this.f4872d = i2;
            this.f4873e = i3;
            a aVar = new a(this.f4877i.get(), surfaceTexture, this);
            for (b.a aVar2 : this.j.keySet()) {
                aVar2.a(aVar, 0, i2, i3);
            }
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        }

        @Override // com.tomato.ijk.media.player.ISurfaceTextureHost
        public void releaseSurfaceTexture(SurfaceTexture surfaceTexture) {
            if (surfaceTexture == null) {
                Log.d("TextureRenderView", "releaseSurfaceTexture: null");
            } else if (this.f4876h) {
                if (surfaceTexture != this.f4870b) {
                    Log.d("TextureRenderView", "releaseSurfaceTexture: didDetachFromWindow(): release different SurfaceTexture");
                    surfaceTexture.release();
                } else if (!this.f4874f) {
                    Log.d("TextureRenderView", "releaseSurfaceTexture: didDetachFromWindow(): release detached SurfaceTexture");
                    surfaceTexture.release();
                } else {
                    Log.d("TextureRenderView", "releaseSurfaceTexture: didDetachFromWindow(): already released by TextureView");
                }
            } else if (this.f4875g) {
                if (surfaceTexture != this.f4870b) {
                    Log.d("TextureRenderView", "releaseSurfaceTexture: willDetachFromWindow(): release different SurfaceTexture");
                    surfaceTexture.release();
                } else if (!this.f4874f) {
                    Log.d("TextureRenderView", "releaseSurfaceTexture: willDetachFromWindow(): re-attach SurfaceTexture to TextureView");
                    a(true);
                } else {
                    Log.d("TextureRenderView", "releaseSurfaceTexture: willDetachFromWindow(): will released by TextureView");
                }
            } else if (surfaceTexture != this.f4870b) {
                Log.d("TextureRenderView", "releaseSurfaceTexture: alive: release different SurfaceTexture");
                surfaceTexture.release();
            } else if (!this.f4874f) {
                Log.d("TextureRenderView", "releaseSurfaceTexture: alive: re-attach SurfaceTexture to TextureView");
                a(true);
            } else {
                Log.d("TextureRenderView", "releaseSurfaceTexture: alive: will released by TextureView");
            }
        }

        public void a(boolean z) {
            this.f4874f = z;
        }

        public void b() {
            Log.d("TextureRenderView", "willDetachFromWindow()");
            this.f4875g = true;
        }

        public void a(@NonNull b.a aVar) {
            a aVar2;
            this.j.put(aVar, aVar);
            if (this.f4870b != null) {
                aVar2 = new a(this.f4877i.get(), this.f4870b, this);
                aVar.a(aVar2, this.f4872d, this.f4873e);
            } else {
                aVar2 = null;
            }
            if (this.f4871c) {
                if (aVar2 == null) {
                    aVar2 = new a(this.f4877i.get(), this.f4870b, this);
                }
                aVar.a(aVar2, 0, this.f4872d, this.f4873e);
            }
        }

        public void a() {
            Log.d("TextureRenderView", "didDetachFromWindow()");
            this.f4876h = true;
        }
    }

    public TextureRenderView(Context context) {
        super(context);
        a(context);
    }

    @Override // e.t.a.h.f.f.b
    public void b(b.a aVar) {
        this.f4867c.b(aVar);
    }

    public b.AbstractC0133b getSurfaceHolder() {
        return new a(this, this.f4867c.f4870b, this.f4867c);
    }

    @Override // e.t.a.h.f.f.b
    public View getView() {
        return this;
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        this.f4867c.b();
        super.onDetachedFromWindow();
        this.f4867c.a();
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName(TextureRenderView.class.getName());
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(TextureRenderView.class.getName());
    }

    @Override // android.view.View
    public void onMeasure(int i2, int i3) {
        this.f4866b.a(i2, i3);
        setMeasuredDimension(this.f4866b.b(), this.f4866b.a());
    }

    @Override // e.t.a.h.f.f.b
    public void setAspectRatio(int i2) {
        this.f4866b.a(i2);
        requestLayout();
    }

    @Override // e.t.a.h.f.f.b
    public void setVideoRotation(int i2) {
        this.f4866b.b(i2);
        setRotation(i2);
    }

    @Override // e.t.a.h.f.f.b
    public void setVideoSampleAspectRatio(int i2, int i3) {
        if (i2 > 0 && i3 > 0) {
            this.f4866b.b(i2, i3);
            requestLayout();
        }
    }

    @Override // e.t.a.h.f.f.b
    public void setVideoSize(int i2, int i3) {
        if (i2 > 0 && i3 > 0) {
            this.f4866b.c(i2, i3);
            requestLayout();
        }
    }

    @Override // e.t.a.h.f.f.b
    public boolean shouldWaitForResize() {
        return false;
    }

    public final void a(Context context) {
        this.f4866b = new c(this);
        this.f4867c = new b(this);
        setSurfaceTextureListener(this.f4867c);
    }

    public TextureRenderView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a(context);
    }

    public TextureRenderView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        a(context);
    }

    @Override // e.t.a.h.f.f.b
    public void a(b.a aVar) {
        this.f4867c.a(aVar);
    }
}
