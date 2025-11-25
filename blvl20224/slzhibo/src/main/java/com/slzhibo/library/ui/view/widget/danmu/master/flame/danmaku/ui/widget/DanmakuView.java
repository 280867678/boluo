package com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.ui.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.os.Build;
import android.os.HandlerThread;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.android.DanmakuContext;
import e.t.a.h.f.k.n.a.a.a.a.c;
import e.t.a.h.f.k.n.a.a.a.a.d;
import e.t.a.h.f.k.n.a.a.a.a.f;
import e.t.a.h.f.k.n.a.a.a.a.g;
import e.t.a.h.f.k.n.a.a.a.b.a.l;
import e.t.a.h.f.k.n.a.a.a.b.c.a;
import e.t.a.h.f.k.n.a.a.a.b.d.b;
import java.util.LinkedList;
import java.util.Locale;

/* loaded from: classes2.dex */
public class DanmakuView extends View implements f, g {

    /* renamed from: b  reason: collision with root package name */
    public c.d f5107b;

    /* renamed from: c  reason: collision with root package name */
    public HandlerThread f5108c;

    /* renamed from: d  reason: collision with root package name */
    public volatile c f5109d;

    /* renamed from: e  reason: collision with root package name */
    public boolean f5110e;

    /* renamed from: g  reason: collision with root package name */
    public f.a f5112g;

    /* renamed from: h  reason: collision with root package name */
    public float f5113h;

    /* renamed from: i  reason: collision with root package name */
    public float f5114i;
    public e.t.a.h.f.k.n.a.a.a.c.a.a j;
    public boolean k;
    public long q;
    public LinkedList<Long> r;
    public boolean s;

    /* renamed from: f  reason: collision with root package name */
    public boolean f5111f = true;
    public boolean l = true;
    public int m = 0;
    public Object n = new Object();
    public boolean o = false;
    public boolean p = false;
    public int t = 0;
    public Runnable u = new a();

    /* loaded from: classes2.dex */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            c cVar = DanmakuView.this.f5109d;
            if (cVar != null) {
                DanmakuView.b(DanmakuView.this);
                if (DanmakuView.this.t > 4 || DanmakuView.super.isShown()) {
                    cVar.p();
                } else {
                    cVar.postDelayed(this, DanmakuView.this.t * 100);
                }
            }
        }
    }

    public DanmakuView(Context context) {
        super(context);
        h();
    }

    public static /* synthetic */ int b(DanmakuView danmakuView) {
        int i2 = danmakuView.t;
        danmakuView.t = i2 + 1;
        return i2;
    }

    @Override // e.t.a.h.f.k.n.a.a.a.a.g
    public void clear() {
        if (b()) {
            if (!this.l || Thread.currentThread().getId() == this.q) {
                this.s = true;
                n();
                return;
            }
            l();
        }
    }

    public void f() {
        if (this.f5109d != null) {
            this.f5109d.a();
        }
    }

    public final float g() {
        long a2 = b.a();
        this.r.addLast(Long.valueOf(a2));
        Long peekFirst = this.r.peekFirst();
        if (peekFirst == null) {
            return 0.0f;
        }
        float longValue = (float) (a2 - peekFirst.longValue());
        if (this.r.size() > 50) {
            this.r.removeFirst();
        }
        if (longValue > 0.0f) {
            return (this.r.size() * 1000) / longValue;
        }
        return 0.0f;
    }

    public DanmakuContext getConfig() {
        if (this.f5109d == null) {
            return null;
        }
        return this.f5109d.c();
    }

    public long getCurrentTime() {
        if (this.f5109d != null) {
            return this.f5109d.d();
        }
        return 0L;
    }

    @Override // e.t.a.h.f.k.n.a.a.a.a.f
    public l getCurrentVisibleDanmakus() {
        if (this.f5109d != null) {
            return this.f5109d.e();
        }
        return null;
    }

    @Override // e.t.a.h.f.k.n.a.a.a.a.f
    public f.a getOnDanmakuClickListener() {
        return this.f5112g;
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
        return this.f5113h;
    }

    @Override // e.t.a.h.f.k.n.a.a.a.a.f
    public float getYOff() {
        return this.f5114i;
    }

    public final void h() {
        this.q = Thread.currentThread().getId();
        setBackgroundColor(0);
        setDrawingCacheBackgroundColor(0);
        d.a(true, false);
        this.j = e.t.a.h.f.k.n.a.a.a.c.a.a.a(this);
    }

    public boolean i() {
        if (this.f5109d != null) {
            return this.f5109d.h();
        }
        return false;
    }

    @Override // android.view.View, e.t.a.h.f.k.n.a.a.a.a.g
    @SuppressLint({"NewApi"})
    public boolean isHardwareAccelerated() {
        if (Build.VERSION.SDK_INT >= 11) {
            return super.isHardwareAccelerated();
        }
        return false;
    }

    @Override // android.view.View
    public boolean isShown() {
        return this.l && super.isShown();
    }

    public boolean j() {
        return this.f5109d != null && this.f5109d.g();
    }

    public void k() {
        if (this.l) {
            n();
            synchronized (this.n) {
                while (!this.o && this.f5109d != null) {
                    try {
                        this.n.wait(200L);
                    } catch (InterruptedException unused) {
                        if (!this.l || this.f5109d == null || this.f5109d.h()) {
                            break;
                        }
                        Thread.currentThread().interrupt();
                    }
                }
                this.o = false;
            }
        }
    }

    public final void l() {
        this.s = true;
        k();
    }

    public void m() {
        if (this.f5109d != null) {
            this.f5109d.removeCallbacks(this.u);
            this.f5109d.j();
        }
    }

    @SuppressLint({"NewApi"})
    public final void n() {
        this.p = true;
        if (Build.VERSION.SDK_INT >= 16) {
            postInvalidateOnAnimation();
        } else {
            postInvalidate();
        }
    }

    public final void o() {
        if (this.f5109d == null) {
            this.f5109d = new c(a(this.m), this, this.l);
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        if (this.l || this.p) {
            if (this.s) {
                d.a(canvas);
                this.s = false;
            } else if (this.f5109d != null) {
                a.b a2 = this.f5109d.a(canvas);
                if (this.k) {
                    if (this.r == null) {
                        this.r = new LinkedList<>();
                    }
                    d.a(canvas, String.format(Locale.getDefault(), "fps %.2f,time:%d s,cache:%d,miss:%d", Float.valueOf(g()), Long.valueOf(getCurrentTime() / 1000), Long.valueOf(a2.r), Long.valueOf(a2.s)));
                }
            }
            this.p = false;
            v();
            return;
        }
        super.onDraw(canvas);
    }

    @Override // android.view.View
    public void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        super.onLayout(z, i2, i3, i4, i5);
        if (this.f5109d != null) {
            this.f5109d.a(i4 - i2, i5 - i3);
        }
        this.f5110e = true;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean a2 = this.j.a(motionEvent);
        return !a2 ? super.onTouchEvent(motionEvent) : a2;
    }

    public void p() {
        t();
        LinkedList<Long> linkedList = this.r;
        if (linkedList != null) {
            linkedList.clear();
        }
    }

    public void q() {
        t();
        s();
    }

    public void r() {
        if (this.f5109d != null && this.f5109d.g()) {
            this.t = 0;
            this.f5109d.post(this.u);
        } else if (this.f5109d == null) {
            q();
        }
    }

    public void s() {
        a(0L);
    }

    public void setCallback(c.d dVar) {
        this.f5107b = dVar;
        if (this.f5109d != null) {
            this.f5109d.a(dVar);
        }
    }

    public void setDrawingThreadType(int i2) {
        this.m = i2;
    }

    @Override // e.t.a.h.f.k.n.a.a.a.a.f
    public void setOnDanmakuClickListener(f.a aVar) {
        this.f5112g = aVar;
    }

    public void t() {
        u();
    }

    public final synchronized void u() {
        if (this.f5109d != null) {
            c cVar = this.f5109d;
            this.f5109d = null;
            v();
            if (cVar != null) {
                cVar.l();
            }
            HandlerThread handlerThread = this.f5108c;
            this.f5108c = null;
            if (handlerThread != null) {
                try {
                    handlerThread.join();
                } catch (InterruptedException e2) {
                    e2.printStackTrace();
                }
                handlerThread.quit();
            }
        }
    }

    public final void v() {
        synchronized (this.n) {
            this.o = true;
            this.n.notifyAll();
        }
    }

    public synchronized Looper a(int i2) {
        if (this.f5108c != null) {
            this.f5108c.quit();
            this.f5108c = null;
        }
        if (i2 != 1) {
            int i3 = i2 != 2 ? i2 != 3 ? 0 : 19 : -8;
            this.f5108c = new HandlerThread("DFM Handler Thread #" + i3, i3);
            this.f5108c.start();
            return this.f5108c.getLooper();
        }
        return Looper.getMainLooper();
    }

    public void b(e.t.a.h.f.k.n.a.a.a.b.a.d dVar) {
        if (this.f5109d != null) {
            this.f5109d.a(dVar);
        }
    }

    @Override // e.t.a.h.f.k.n.a.a.a.a.g
    public boolean c() {
        return this.f5111f;
    }

    public void setOnDanmakuClickListener(f.a aVar, float f2, float f3) {
        this.f5112g = aVar;
        this.f5113h = f2;
        this.f5114i = f3;
    }

    public void b(boolean z) {
        this.k = z;
    }

    @Override // e.t.a.h.f.k.n.a.a.a.a.g
    public boolean b() {
        return this.f5110e;
    }

    public void a(e.t.a.h.f.k.n.a.a.a.b.b.a aVar, DanmakuContext danmakuContext) {
        o();
        this.f5109d.a(danmakuContext);
        this.f5109d.a(aVar);
        this.f5109d.a(this.f5107b);
        this.f5109d.k();
    }

    public DanmakuView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        h();
    }

    @Override // e.t.a.h.f.k.n.a.a.a.a.g
    public long a() {
        if (!this.f5110e) {
            return 0L;
        }
        if (!isShown()) {
            return -1L;
        }
        long a2 = b.a();
        k();
        return b.a() - a2;
    }

    public void a(long j) {
        c cVar = this.f5109d;
        if (cVar == null) {
            o();
            cVar = this.f5109d;
        } else {
            cVar.removeCallbacksAndMessages(null);
        }
        if (cVar != null) {
            cVar.obtainMessage(1, Long.valueOf(j)).sendToTarget();
        }
    }

    public DanmakuView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        h();
    }

    public void a(boolean z) {
        this.f5111f = z;
    }
}
