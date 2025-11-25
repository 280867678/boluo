package com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.ui.widget;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.android.DanmakuContext;
import e.t.a.h.f.k.n.a.a.a.a.c;
import e.t.a.h.f.k.n.a.a.a.b.a.d;
import e.t.a.h.f.k.n.a.a.a.b.a.f;
import e.t.a.h.f.k.n.a.a.a.b.a.g;
import e.t.a.h.f.k.n.a.a.a.b.a.l;
import e.t.a.h.f.k.n.a.a.a.b.a.m;
import e.t.a.h.f.k.n.a.a.a.b.a.q;
import e.t.a.h.f.k.n.a.a.a.b.a.r.e;

/* loaded from: classes2.dex */
public class FakeDanmakuView extends DanmakuView implements c.d {
    public f B;
    public long C;
    public long E;
    public Bitmap F;
    public Canvas G;
    public f v;
    public boolean w;
    public b x;
    public int y = 0;
    public int z = 0;
    public float A = 1.0f;
    public long D = 16;
    public long H = 0;

    /* loaded from: classes2.dex */
    public class a extends e.t.a.h.f.k.n.a.a.a.b.b.a {

        /* renamed from: i  reason: collision with root package name */
        public final e.t.a.h.f.k.n.a.a.a.b.b.a f5116i;
        public final long j;
        public final long k;
        public float l;
        public float m;
        public int n;

        /* renamed from: com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.ui.widget.FakeDanmakuView$a$a  reason: collision with other inner class name */
        /* loaded from: classes2.dex */
        public class C0033a extends l.b<d, Object> {

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ l f5117a;

            public C0033a(l lVar) {
                this.f5117a = lVar;
            }

            public int a(d dVar) {
                long h2 = dVar.h();
                if (h2 < a.this.j) {
                    return 0;
                }
                if (h2 > a.this.k) {
                    return 1;
                }
                d a2 = a.this.f13460h.o.a(dVar.k(), a.this.f13460h);
                if (a2 != null) {
                    a2.c(dVar.h());
                    e.t.a.h.f.k.n.a.a.a.b.d.a.a(a2, dVar.f13353c);
                    a2.k = dVar.k;
                    a2.f13356f = dVar.f13356f;
                    a2.f13359i = dVar.f13359i;
                    if (dVar instanceof q) {
                        q qVar = (q) dVar;
                        a2.r = dVar.r;
                        a2.q = new g(qVar.e());
                        a2.f13357g = qVar.b0;
                        a2.f13358h = qVar.f13358h;
                        ((q) a2).W = qVar.W;
                        a.this.f13460h.o.a(a2, qVar.K, qVar.L, qVar.M, qVar.N, qVar.Q, qVar.R, a.this.l, a.this.m);
                        a.this.f13460h.o.a(a2, qVar.X, qVar.Y, a2.e());
                        return 0;
                    }
                    a2.a(a.this.f13454b);
                    a2.F = dVar.F;
                    a2.G = dVar.G;
                    a2.H = a.this.f13460h.m;
                    synchronized (this.f5117a.b()) {
                        this.f5117a.c(a2);
                    }
                }
                return 0;
            }
        }

        public a(FakeDanmakuView fakeDanmakuView, e.t.a.h.f.k.n.a.a.a.b.b.a aVar, long j, long j2) {
            this.f5116i = aVar;
            this.j = j;
            this.k = j2;
        }

        @Override // e.t.a.h.f.k.n.a.a.a.b.b.a
        public e.t.a.h.f.k.n.a.a.a.b.b.a a(m mVar) {
            super.a(mVar);
            e.t.a.h.f.k.n.a.a.a.b.b.a aVar = this.f5116i;
            if (!(aVar == null || aVar.b() == null)) {
                this.l = this.f13455c / this.f5116i.b().getWidth();
                this.m = this.f13456d / this.f5116i.b().getHeight();
                if (this.n <= 1) {
                    this.n = mVar.getWidth();
                }
            }
            return this;
        }

        @Override // e.t.a.h.f.k.n.a.a.a.b.b.a
        public float d() {
            return (((float) this.f13460h.o.f13419f) * 1.1f) / (((float) (this.n * 3800)) / 682.0f);
        }

        @Override // e.t.a.h.f.k.n.a.a.a.b.b.a
        public l e() {
            l lVar;
            e eVar = new e();
            try {
                lVar = this.f5116i.a().a(this.j, this.k);
            } catch (Exception unused) {
                lVar = this.f5116i.a();
            }
            if (lVar == null) {
                return eVar;
            }
            lVar.a(new C0033a(eVar));
            return eVar;
        }
    }

    /* loaded from: classes2.dex */
    public interface b {
        void a(int i2, String str);

        void a(long j);

        void a(long j, Bitmap bitmap);

        void a(DanmakuContext danmakuContext);
    }

    public FakeDanmakuView(Context context) {
        super(context);
    }

    /* JADX WARN: Code restructure failed: missing block: B:42:0x0097, code lost:
        if (r2 != null) goto L_0x0074;
     */
    @Override // com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.ui.widget.DanmakuView, e.t.a.h.f.k.n.a.a.a.a.g
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public long a() {
        /*
            r10 = this;
            boolean r0 = r10.w
            r1 = 0
            if (r0 == 0) goto L_0x0007
            return r1
        L_0x0007:
            android.graphics.Canvas r0 = r10.G
            if (r0 != 0) goto L_0x000c
            return r1
        L_0x000c:
            android.graphics.Bitmap r3 = r10.F
            if (r3 == 0) goto L_0x00b5
            boolean r4 = r3.isRecycled()
            if (r4 == 0) goto L_0x0018
            goto L_0x00b5
        L_0x0018:
            r1 = 0
            r3.eraseColor(r1)
            boolean r2 = r10.s
            if (r2 == 0) goto L_0x0026
            e.t.a.h.f.k.n.a.a.a.a.d.a(r0)
            r10.s = r1
            goto L_0x002f
        L_0x0026:
            e.t.a.h.f.k.n.a.a.a.a.c r2 = r10.f5109d
            if (r2 == 0) goto L_0x002f
            e.t.a.h.f.k.n.a.a.a.a.c r2 = r10.f5109d
            r2.a(r0)
        L_0x002f:
            com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.ui.widget.FakeDanmakuView$b r0 = r10.x
            if (r0 == 0) goto L_0x00b0
            e.t.a.h.f.k.n.a.a.a.b.a.f r2 = r10.B
            long r4 = r2.f13360a
            long r6 = r10.H     // Catch: all -> 0x007d, Exception -> 0x007f
            long r8 = r10.D     // Catch: all -> 0x007d, Exception -> 0x007f
            long r6 = r6 - r8
            int r2 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r2 < 0) goto L_0x0067
            float r2 = r10.A     // Catch: all -> 0x007d, Exception -> 0x007f
            r6 = 1065353216(0x3f800000, float:1.0)
            r7 = 1
            int r2 = (r2 > r6 ? 1 : (r2 == r6 ? 0 : -1))
            if (r2 != 0) goto L_0x004b
            r7 = 0
            goto L_0x005f
        L_0x004b:
            int r2 = r10.y     // Catch: all -> 0x007d, Exception -> 0x007f
            float r2 = (float) r2     // Catch: all -> 0x007d, Exception -> 0x007f
            float r6 = r10.A     // Catch: all -> 0x007d, Exception -> 0x007f
            float r2 = r2 * r6
            int r2 = (int) r2     // Catch: all -> 0x007d, Exception -> 0x007f
            int r6 = r10.z     // Catch: all -> 0x007d, Exception -> 0x007f
            float r6 = (float) r6     // Catch: all -> 0x007d, Exception -> 0x007f
            float r8 = r10.A     // Catch: all -> 0x007d, Exception -> 0x007f
            float r6 = r6 * r8
            int r6 = (int) r6     // Catch: all -> 0x007d, Exception -> 0x007f
            android.graphics.Bitmap r3 = android.graphics.Bitmap.createScaledBitmap(r3, r2, r6, r7)     // Catch: all -> 0x007d, Exception -> 0x007f
        L_0x005f:
            r0.a(r4, r3)     // Catch: all -> 0x007d, Exception -> 0x007f
            if (r7 == 0) goto L_0x0067
            r3.recycle()     // Catch: all -> 0x007d, Exception -> 0x007f
        L_0x0067:
            long r2 = r10.E
            int r6 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r6 < 0) goto L_0x00b0
            r10.p()
            e.t.a.h.f.k.n.a.a.a.b.a.f r2 = r10.v
            if (r2 == 0) goto L_0x0079
        L_0x0074:
            long r6 = r10.E
            r2.b(r6)
        L_0x0079:
            r0.a(r4)
            goto L_0x00b0
        L_0x007d:
            r1 = move-exception
            goto L_0x009a
        L_0x007f:
            r2 = move-exception
            r10.p()     // Catch: all -> 0x007d
            r3 = 101(0x65, float:1.42E-43)
            java.lang.String r2 = r2.getMessage()     // Catch: all -> 0x007d
            r0.a(r3, r2)     // Catch: all -> 0x007d
            long r2 = r10.E
            int r6 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r6 < 0) goto L_0x00b0
            r10.p()
            e.t.a.h.f.k.n.a.a.a.b.a.f r2 = r10.v
            if (r2 == 0) goto L_0x0079
            goto L_0x0074
        L_0x009a:
            long r2 = r10.E
            int r6 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r6 < 0) goto L_0x00af
            r10.p()
            e.t.a.h.f.k.n.a.a.a.b.a.f r2 = r10.v
            if (r2 == 0) goto L_0x00ac
            long r6 = r10.E
            r2.b(r6)
        L_0x00ac:
            r0.a(r4)
        L_0x00af:
            throw r1
        L_0x00b0:
            r10.p = r1
            r0 = 2
            return r0
        L_0x00b5:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.ui.widget.FakeDanmakuView.a():long");
    }

    @Override // e.t.a.h.f.k.n.a.a.a.a.c.d
    public void a(d dVar) {
    }

    @Override // com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.ui.widget.DanmakuView, e.t.a.h.f.k.n.a.a.a.a.g
    public boolean b() {
        return true;
    }

    @Override // e.t.a.h.f.k.n.a.a.a.a.c.d
    public void d() {
    }

    @Override // e.t.a.h.f.k.n.a.a.a.a.c.d
    public void e() {
    }

    @Override // com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.ui.widget.DanmakuView, e.t.a.h.f.k.n.a.a.a.a.g
    public int getViewHeight() {
        return this.z;
    }

    @Override // com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.ui.widget.DanmakuView, e.t.a.h.f.k.n.a.a.a.a.g
    public int getViewWidth() {
        return this.y;
    }

    @Override // com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.ui.widget.DanmakuView, android.view.View
    public boolean isShown() {
        return true;
    }

    @Override // com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.ui.widget.DanmakuView, android.view.View
    public void onDraw(Canvas canvas) {
    }

    @Override // com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.ui.widget.DanmakuView
    public void p() {
        this.w = true;
        super.p();
        this.F = null;
    }

    public void setOnFrameAvailableListener(b bVar) {
        this.x = bVar;
    }

    public void setTimeRange(long j, long j2) {
        this.H = j;
        this.C = Math.max(0L, j - 30000);
        this.E = j2;
    }

    @Override // com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.ui.widget.DanmakuView
    public void a(e.t.a.h.f.k.n.a.a.a.b.b.a aVar, DanmakuContext danmakuContext) {
        DanmakuContext danmakuContext2;
        a aVar2 = new a(this, aVar, this.C, this.E);
        try {
            danmakuContext2 = (DanmakuContext) danmakuContext.clone();
            danmakuContext2.f();
            danmakuContext2.f5083b = e.t.a.h.f.k.n.a.a.a.b.a.c.f13349a;
            danmakuContext2.a(danmakuContext.f5083b / e.t.a.h.f.k.n.a.a.a.b.a.c.f13349a);
            danmakuContext2.m.f13367c = danmakuContext.m.f13367c;
            danmakuContext2.a((e.t.a.h.f.k.n.a.a.a.b.a.a) null);
            danmakuContext2.g();
            danmakuContext2.m.b();
        } catch (CloneNotSupportedException e2) {
            e2.printStackTrace();
            danmakuContext2 = danmakuContext;
        }
        danmakuContext2.q = (byte) 1;
        b bVar = this.x;
        if (bVar != null) {
            bVar.a(danmakuContext2);
        }
        super.a(aVar2, danmakuContext2);
        this.f5109d.c(false);
        this.f5109d.a(true);
    }

    @Override // e.t.a.h.f.k.n.a.a.a.a.c.d
    public void a(f fVar) {
        this.v = fVar;
        fVar.b(this.B.f13360a);
        this.B.a(this.D);
        fVar.a(this.D);
    }
}
