package com.slzhibo.library.ui.view.ijkplayer;

import android.annotation.TargetApi;
import android.content.Context;
import android.os.Build;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import com.tomato.ijk.media.player.IMediaPlayer;
import com.tomato.ijk.media.player.ISurfaceTextureHolder;
import e.t.a.h.f.f.b;
import e.t.a.h.f.f.c;
import java.lang.ref.WeakReference;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes2.dex */
public class SurfaceRenderView extends SurfaceView implements e.t.a.h.f.f.b {

    /* renamed from: b  reason: collision with root package name */
    public c f4855b;

    /* renamed from: c  reason: collision with root package name */
    public b f4856c;

    /* loaded from: classes2.dex */
    public static final class a implements b.AbstractC0133b {

        /* renamed from: a  reason: collision with root package name */
        public SurfaceRenderView f4857a;

        /* renamed from: b  reason: collision with root package name */
        public SurfaceHolder f4858b;

        public a(@NonNull SurfaceRenderView surfaceRenderView, @Nullable SurfaceHolder surfaceHolder) {
            this.f4857a = surfaceRenderView;
            this.f4858b = surfaceHolder;
        }

        @Override // e.t.a.h.f.f.b.AbstractC0133b
        public void bindToMediaPlayer(IMediaPlayer iMediaPlayer) {
            if (iMediaPlayer != null) {
                if (Build.VERSION.SDK_INT >= 16 && (iMediaPlayer instanceof ISurfaceTextureHolder)) {
                    ((ISurfaceTextureHolder) iMediaPlayer).setSurfaceTexture(null);
                }
                iMediaPlayer.setDisplay(this.f4858b);
            }
        }

        @Override // e.t.a.h.f.f.b.AbstractC0133b
        @NonNull
        public e.t.a.h.f.f.b getRenderView() {
            return this.f4857a;
        }
    }

    /* loaded from: classes2.dex */
    public static final class b implements SurfaceHolder.Callback {

        /* renamed from: b  reason: collision with root package name */
        public SurfaceHolder f4859b;

        /* renamed from: c  reason: collision with root package name */
        public boolean f4860c;

        /* renamed from: d  reason: collision with root package name */
        public int f4861d;

        /* renamed from: e  reason: collision with root package name */
        public int f4862e;

        /* renamed from: f  reason: collision with root package name */
        public int f4863f;

        /* renamed from: g  reason: collision with root package name */
        public WeakReference<SurfaceRenderView> f4864g;

        /* renamed from: h  reason: collision with root package name */
        public Map<b.a, Object> f4865h = new ConcurrentHashMap();

        public b(@NonNull SurfaceRenderView surfaceRenderView) {
            this.f4864g = new WeakReference<>(surfaceRenderView);
        }

        public void a(@NonNull b.a aVar) {
            a aVar2;
            this.f4865h.put(aVar, aVar);
            if (this.f4859b != null) {
                aVar2 = new a(this.f4864g.get(), this.f4859b);
                aVar.a(aVar2, this.f4862e, this.f4863f);
            } else {
                aVar2 = null;
            }
            if (this.f4860c) {
                if (aVar2 == null) {
                    aVar2 = new a(this.f4864g.get(), this.f4859b);
                }
                aVar.a(aVar2, this.f4861d, this.f4862e, this.f4863f);
            }
        }

        public void b(@NonNull b.a aVar) {
            this.f4865h.remove(aVar);
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceChanged(SurfaceHolder surfaceHolder, int i2, int i3, int i4) {
            this.f4859b = surfaceHolder;
            this.f4860c = true;
            this.f4861d = i2;
            this.f4862e = i3;
            this.f4863f = i4;
            a aVar = new a(this.f4864g.get(), this.f4859b);
            for (b.a aVar2 : this.f4865h.keySet()) {
                aVar2.a(aVar, i2, i3, i4);
            }
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceCreated(SurfaceHolder surfaceHolder) {
            this.f4859b = surfaceHolder;
            this.f4860c = false;
            this.f4861d = 0;
            this.f4862e = 0;
            this.f4863f = 0;
            a aVar = new a(this.f4864g.get(), this.f4859b);
            for (b.a aVar2 : this.f4865h.keySet()) {
                aVar2.a(aVar, 0, 0);
            }
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
            this.f4859b = null;
            this.f4860c = false;
            this.f4861d = 0;
            this.f4862e = 0;
            this.f4863f = 0;
            a aVar = new a(this.f4864g.get(), this.f4859b);
            for (b.a aVar2 : this.f4865h.keySet()) {
                aVar2.a(aVar);
            }
        }
    }

    public SurfaceRenderView(Context context) {
        super(context);
        a(context);
    }

    public final void a(Context context) {
        this.f4855b = new c(this);
        this.f4856c = new b(this);
        getHolder().addCallback(this.f4856c);
        getHolder().setType(0);
    }

    @Override // e.t.a.h.f.f.b
    public void b(b.a aVar) {
        this.f4856c.b(aVar);
    }

    @Override // e.t.a.h.f.f.b
    public View getView() {
        return this;
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName(SurfaceRenderView.class.getName());
    }

    @Override // android.view.View
    @TargetApi(14)
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (Build.VERSION.SDK_INT >= 14) {
            accessibilityNodeInfo.setClassName(SurfaceRenderView.class.getName());
        }
    }

    @Override // android.view.SurfaceView, android.view.View
    public void onMeasure(int i2, int i3) {
        this.f4855b.a(i2, i3);
        setMeasuredDimension(this.f4855b.b(), this.f4855b.a());
    }

    @Override // e.t.a.h.f.f.b
    public void setAspectRatio(int i2) {
        this.f4855b.a(i2);
        requestLayout();
    }

    @Override // e.t.a.h.f.f.b
    public void setVideoRotation(int i2) {
        Log.e("", "SurfaceView doesn't support rotation (" + i2 + ")!\n");
    }

    @Override // e.t.a.h.f.f.b
    public void setVideoSampleAspectRatio(int i2, int i3) {
        if (i2 > 0 && i3 > 0) {
            this.f4855b.b(i2, i3);
            requestLayout();
        }
    }

    @Override // e.t.a.h.f.f.b
    public void setVideoSize(int i2, int i3) {
        if (i2 > 0 && i3 > 0) {
            this.f4855b.c(i2, i3);
            getHolder().setFixedSize(i2, i3);
            requestLayout();
        }
    }

    @Override // e.t.a.h.f.f.b
    public boolean shouldWaitForResize() {
        return true;
    }

    public SurfaceRenderView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a(context);
    }

    public SurfaceRenderView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        a(context);
    }

    @Override // e.t.a.h.f.f.b
    public void a(b.a aVar) {
        this.f4856c.a(aVar);
    }
}
