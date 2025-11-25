package com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.ui.widget;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.SurfaceTexture;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.TextureView;
import android.view.View;
import com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.android.DanmakuContext;
import e.t.a.h.f.k.n.a.a.a.a.c;
import e.t.a.h.f.k.n.a.a.a.a.d;
import e.t.a.h.f.k.n.a.a.a.a.f;
import e.t.a.h.f.k.n.a.a.a.a.g;
import e.t.a.h.f.k.n.a.a.a.b.a.l;
import e.t.a.h.f.k.n.a.a.a.b.c.a;
import e.t.a.h.f.k.n.a.a.a.b.d.b;
import e.t.a.h.f.k.n.a.a.a.c.a.a;
import java.util.LinkedList;
import java.util.Locale;

@SuppressLint({"NewApi"})
/* loaded from: classes2.dex */
public class DanmakuTextureView extends TextureView implements f, g, TextureView.SurfaceTextureListener {

    /* renamed from: b  reason: collision with root package name */
    public c f5099b;

    /* renamed from: c  reason: collision with root package name */
    public boolean f5100c;

    /* renamed from: e  reason: collision with root package name */
    public f.a f5102e;

    /* renamed from: f  reason: collision with root package name */
    public float f5103f;

    /* renamed from: g  reason: collision with root package name */
    public float f5104g;

    /* renamed from: h  reason: collision with root package name */
    public a f5105h;

    /* renamed from: i  reason: collision with root package name */
    public boolean f5106i;
    public LinkedList<Long> k;

    /* renamed from: d  reason: collision with root package name */
    public boolean f5101d = true;
    public boolean j = true;

    public DanmakuTextureView(Context context) {
        super(context);
        e();
    }

    @Override // e.t.a.h.f.k.n.a.a.a.a.g
    public synchronized long a() {
        if (!this.f5100c) {
            return 0L;
        }
        long a2 = b.a();
        if (!isShown()) {
            return -1L;
        }
        Canvas lockCanvas = lockCanvas();
        if (lockCanvas != null) {
            if (this.f5099b != null) {
                a.b a3 = this.f5099b.a(lockCanvas);
                if (this.f5106i) {
                    if (this.k == null) {
                        this.k = new LinkedList<>();
                    }
                    b.a();
                    d.a(lockCanvas, String.format(Locale.getDefault(), "fps %.2f,time:%d s,cache:%d,miss:%d", Float.valueOf(d()), Long.valueOf(getCurrentTime() / 1000), Long.valueOf(a3.r), Long.valueOf(a3.s)));
                }
            }
            if (this.f5100c) {
                unlockCanvasAndPost(lockCanvas);
            }
        }
        return b.a() - a2;
    }

    @Override // e.t.a.h.f.k.n.a.a.a.a.g
    public boolean b() {
        return this.f5100c;
    }

    @Override // e.t.a.h.f.k.n.a.a.a.a.g
    public boolean c() {
        return this.f5101d;
    }

    @Override // e.t.a.h.f.k.n.a.a.a.a.g
    public synchronized void clear() {
        if (b()) {
            Canvas lockCanvas = lockCanvas();
            if (lockCanvas != null) {
                d.a(lockCanvas);
                unlockCanvasAndPost(lockCanvas);
            }
        }
    }

    public final float d() {
        long a2 = b.a();
        this.k.addLast(Long.valueOf(a2));
        Long peekFirst = this.k.peekFirst();
        if (peekFirst == null) {
            return 0.0f;
        }
        float longValue = (float) (a2 - peekFirst.longValue());
        if (this.k.size() > 50) {
            this.k.removeFirst();
        }
        if (longValue > 0.0f) {
            return (this.k.size() * 1000) / longValue;
        }
        return 0.0f;
    }

    @TargetApi(11)
    public final void e() {
        setLayerType(2, null);
        setOpaque(false);
        setWillNotCacheDrawing(true);
        setDrawingCacheEnabled(false);
        setWillNotDraw(true);
        setSurfaceTextureListener(this);
        d.a(true, true);
        this.f5105h = e.t.a.h.f.k.n.a.a.a.c.a.a.a(this);
    }

    public DanmakuContext getConfig() {
        c cVar = this.f5099b;
        if (cVar == null) {
            return null;
        }
        return cVar.c();
    }

    public long getCurrentTime() {
        c cVar = this.f5099b;
        if (cVar != null) {
            return cVar.d();
        }
        return 0L;
    }

    @Override // e.t.a.h.f.k.n.a.a.a.a.f
    public l getCurrentVisibleDanmakus() {
        c cVar = this.f5099b;
        if (cVar != null) {
            return cVar.e();
        }
        return null;
    }

    @Override // e.t.a.h.f.k.n.a.a.a.a.f
    public f.a getOnDanmakuClickListener() {
        return this.f5102e;
    }

    public View getView() {
        return this;
    }

    @Override // e.t.a.h.f.k.n.a.a.a.a.g
    public int getViewHeight() {
        return super.getHeight();
    }

    @Override // e.t.a.h.f.k.n.a.a.a.a.g
    public int getViewWidth() {
        return super.getWidth();
    }

    @Override // e.t.a.h.f.k.n.a.a.a.a.f
    public float getXOff() {
        return this.f5103f;
    }

    @Override // e.t.a.h.f.k.n.a.a.a.a.f
    public float getYOff() {
        return this.f5104g;
    }

    @Override // android.view.View, e.t.a.h.f.k.n.a.a.a.a.g
    public boolean isHardwareAccelerated() {
        return false;
    }

    @Override // android.view.View
    public boolean isShown() {
        return this.j && super.isShown();
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i2, int i3) {
        this.f5100c = true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public synchronized boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        this.f5100c = false;
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i2, int i3) {
        c cVar = this.f5099b;
        if (cVar != null) {
            cVar.a(i2, i3);
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean a2 = this.f5105h.a(motionEvent);
        return !a2 ? super.onTouchEvent(motionEvent) : a2;
    }

    public void setCallback(c.d dVar) {
        c cVar = this.f5099b;
        if (cVar != null) {
            cVar.a(dVar);
        }
    }

    public void setDrawingThreadType(int i2) {
    }

    @Override // e.t.a.h.f.k.n.a.a.a.a.f
    public void setOnDanmakuClickListener(f.a aVar) {
        this.f5102e = aVar;
    }

    public void setOnDanmakuClickListener(f.a aVar, float f2, float f3) {
        this.f5102e = aVar;
        this.f5103f = f2;
        this.f5104g = f3;
    }

    public DanmakuTextureView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        e();
    }

    public DanmakuTextureView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        e();
    }
}
