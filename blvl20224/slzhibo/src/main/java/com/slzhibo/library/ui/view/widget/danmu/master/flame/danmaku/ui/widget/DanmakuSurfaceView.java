package com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.ui.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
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

/* loaded from: classes2.dex */
public class DanmakuSurfaceView extends SurfaceView implements f, g, SurfaceHolder.Callback {

    /* renamed from: b  reason: collision with root package name */
    public SurfaceHolder f5091b;

    /* renamed from: c  reason: collision with root package name */
    public c f5092c;

    /* renamed from: d  reason: collision with root package name */
    public boolean f5093d;

    /* renamed from: f  reason: collision with root package name */
    public f.a f5095f;

    /* renamed from: g  reason: collision with root package name */
    public float f5096g;

    /* renamed from: h  reason: collision with root package name */
    public float f5097h;

    /* renamed from: i  reason: collision with root package name */
    public a f5098i;
    public boolean j;
    public LinkedList<Long> l;

    /* renamed from: e  reason: collision with root package name */
    public boolean f5094e = true;
    public boolean k = true;

    public DanmakuSurfaceView(Context context) {
        super(context);
        e();
    }

    @Override // e.t.a.h.f.k.n.a.a.a.a.g
    public long a() {
        if (!this.f5093d) {
            return 0L;
        }
        if (!isShown()) {
            return -1L;
        }
        long a2 = b.a();
        Canvas lockCanvas = this.f5091b.lockCanvas();
        if (lockCanvas != null) {
            c cVar = this.f5092c;
            if (cVar != null) {
                a.b a3 = cVar.a(lockCanvas);
                if (this.j) {
                    if (this.l == null) {
                        this.l = new LinkedList<>();
                    }
                    b.a();
                    d.a(lockCanvas, String.format(Locale.getDefault(), "fps %.2f,time:%d s,cache:%d,miss:%d", Float.valueOf(d()), Long.valueOf(getCurrentTime() / 1000), Long.valueOf(a3.r), Long.valueOf(a3.s)));
                }
            }
            if (this.f5093d) {
                this.f5091b.unlockCanvasAndPost(lockCanvas);
            }
        }
        return b.a() - a2;
    }

    @Override // e.t.a.h.f.k.n.a.a.a.a.g
    public boolean b() {
        return this.f5093d;
    }

    @Override // e.t.a.h.f.k.n.a.a.a.a.g
    public boolean c() {
        return this.f5094e;
    }

    @Override // e.t.a.h.f.k.n.a.a.a.a.g
    public void clear() {
        Canvas lockCanvas;
        if (b() && (lockCanvas = this.f5091b.lockCanvas()) != null) {
            d.a(lockCanvas);
            this.f5091b.unlockCanvasAndPost(lockCanvas);
        }
    }

    public final float d() {
        long a2 = b.a();
        this.l.addLast(Long.valueOf(a2));
        Long peekFirst = this.l.peekFirst();
        if (peekFirst == null) {
            return 0.0f;
        }
        float longValue = (float) (a2 - peekFirst.longValue());
        if (this.l.size() > 50) {
            this.l.removeFirst();
        }
        if (longValue > 0.0f) {
            return (this.l.size() * 1000) / longValue;
        }
        return 0.0f;
    }

    public final void e() {
        setZOrderMediaOverlay(true);
        setWillNotCacheDrawing(true);
        setDrawingCacheEnabled(false);
        setWillNotDraw(true);
        this.f5091b = getHolder();
        this.f5091b.addCallback(this);
        this.f5091b.setFormat(-2);
        d.a(true, true);
        this.f5098i = e.t.a.h.f.k.n.a.a.a.c.a.a.a(this);
    }

    public DanmakuContext getConfig() {
        c cVar = this.f5092c;
        if (cVar == null) {
            return null;
        }
        return cVar.c();
    }

    public long getCurrentTime() {
        c cVar = this.f5092c;
        if (cVar != null) {
            return cVar.d();
        }
        return 0L;
    }

    @Override // e.t.a.h.f.k.n.a.a.a.a.f
    public l getCurrentVisibleDanmakus() {
        c cVar = this.f5092c;
        if (cVar != null) {
            return cVar.e();
        }
        return null;
    }

    @Override // e.t.a.h.f.k.n.a.a.a.a.f
    public f.a getOnDanmakuClickListener() {
        return this.f5095f;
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
        return this.f5096g;
    }

    @Override // e.t.a.h.f.k.n.a.a.a.a.f
    public float getYOff() {
        return this.f5097h;
    }

    @Override // android.view.View, e.t.a.h.f.k.n.a.a.a.a.g
    public boolean isHardwareAccelerated() {
        return false;
    }

    @Override // android.view.View
    public boolean isShown() {
        return this.k && super.isShown();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean a2 = this.f5098i.a(motionEvent);
        return !a2 ? super.onTouchEvent(motionEvent) : a2;
    }

    public void setCallback(c.d dVar) {
        c cVar = this.f5092c;
        if (cVar != null) {
            cVar.a(dVar);
        }
    }

    public void setDrawingThreadType(int i2) {
    }

    @Override // e.t.a.h.f.k.n.a.a.a.a.f
    public void setOnDanmakuClickListener(f.a aVar) {
        this.f5095f = aVar;
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceChanged(SurfaceHolder surfaceHolder, int i2, int i3, int i4) {
        c cVar = this.f5092c;
        if (cVar != null) {
            cVar.a(i3, i4);
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceCreated(SurfaceHolder surfaceHolder) {
        this.f5093d = true;
        Canvas lockCanvas = surfaceHolder.lockCanvas();
        if (lockCanvas != null) {
            d.a(lockCanvas);
            surfaceHolder.unlockCanvasAndPost(lockCanvas);
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        this.f5093d = false;
    }

    public void setOnDanmakuClickListener(f.a aVar, float f2, float f3) {
        this.f5095f = aVar;
        this.f5096g = f2;
        this.f5097h = f3;
    }

    public DanmakuSurfaceView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        e();
    }

    public DanmakuSurfaceView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        e();
    }
}
