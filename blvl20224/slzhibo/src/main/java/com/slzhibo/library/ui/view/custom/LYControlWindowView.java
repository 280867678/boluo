package com.slzhibo.library.ui.view.custom;

import android.content.Context;
import android.support.annotation.Nullable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.http.ApiRetrofit;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.function.HttpResultFunction;
import com.slzhibo.library.http.function.ServerResultFunction;
import com.slzhibo.library.model.LYModelDataEntity;
import com.slzhibo.library.utils.live.SimpleRxObserver;
import e.b.a.b.n;
import e.t.a.i.b0;
import f.a.r;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* loaded from: classes2.dex */
public class LYControlWindowView extends RelativeLayout {

    /* renamed from: b  reason: collision with root package name */
    public int f3745b;

    /* renamed from: c  reason: collision with root package name */
    public int f3746c;

    /* renamed from: d  reason: collision with root package name */
    public Context f3747d;

    /* renamed from: e  reason: collision with root package name */
    public TextView f3748e;

    /* renamed from: f  reason: collision with root package name */
    public TextView f3749f;

    /* renamed from: g  reason: collision with root package name */
    public TextView f3750g;

    /* renamed from: h  reason: collision with root package name */
    public TextView f3751h;

    /* renamed from: i  reason: collision with root package name */
    public TextView f3752i;
    public List<LYModelDataEntity.Data> j;
    public String k;
    public f.a.y.b l;
    public long m;
    public e.t.a.h.d.f n;
    public f.a.y.a o;
    public float p;
    public float q;
    public float r;
    public float s;

    /* loaded from: classes2.dex */
    public class a implements f.a.a0.a {
        public a() {
        }

        @Override // f.a.a0.a
        public void run() throws Exception {
            LYControlWindowView.this.f3751h.setEnabled(true);
            LYControlWindowView.this.f3751h.setText(R$string.fq_ly_free_mode_send_start);
            if (LYControlWindowView.this.n != null) {
                LYControlWindowView.this.n.c();
            }
        }
    }

    /* loaded from: classes2.dex */
    public class b implements f.a.a0.e<Long> {
        public b() {
        }

        /* renamed from: a */
        public void accept(Long l) throws Exception {
            LYControlWindowView.this.f3751h.setText(LYControlWindowView.this.f3747d.getString(R$string.fq_ly_free_mode_send, String.valueOf(LYControlWindowView.this.m - l.longValue())));
        }
    }

    /* loaded from: classes2.dex */
    public class c implements f.a.a0.e<h.b.c> {
        public c() {
        }

        /* renamed from: a */
        public void accept(h.b.c cVar) throws Exception {
            LYControlWindowView.this.f3751h.setEnabled(false);
            LYControlWindowView.this.f3751h.setText(LYControlWindowView.this.f3747d.getString(R$string.fq_ly_free_mode_send, String.valueOf(LYControlWindowView.this.m)));
        }
    }

    /* loaded from: classes2.dex */
    public class d implements OnClickListener {
        public d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (LYControlWindowView.this.n != null) {
                LYControlWindowView.this.n.a(0, LYControlWindowView.this.a(0));
            }
        }
    }

    /* loaded from: classes2.dex */
    public class e implements OnClickListener {
        public e() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (LYControlWindowView.this.n != null) {
                LYControlWindowView.this.n.a(1, LYControlWindowView.this.a(1));
            }
        }
    }

    /* loaded from: classes2.dex */
    public class f implements OnClickListener {
        public f() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (LYControlWindowView.this.n != null) {
                LYControlWindowView.this.n.a(2, LYControlWindowView.this.a(2));
            }
        }
    }

    /* loaded from: classes2.dex */
    public class g implements OnClickListener {
        public g() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (LYControlWindowView.this.n != null) {
                LYControlWindowView.this.n.a(5, null);
            }
        }
    }

    /* loaded from: classes2.dex */
    public class h implements OnClickListener {
        public h() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (LYControlWindowView.this.n != null) {
                LYControlWindowView.this.setVisibility(4);
                LYControlWindowView.this.n.a(-2, null);
            }
        }
    }

    /* loaded from: classes2.dex */
    public class i implements OnClickListener {
        public i() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (LYControlWindowView.this.n != null) {
                LYControlWindowView.this.setVisibility(4);
                LYControlWindowView.this.n.b();
            }
        }
    }

    /* loaded from: classes2.dex */
    public class j implements OnClickListener {
        public j() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            LYControlWindowView.this.setVisibility(4);
            if (LYControlWindowView.this.n != null) {
                LYControlWindowView.this.n.onClose();
            }
        }
    }

    /* loaded from: classes2.dex */
    public class k extends SimpleRxObserver<LYModelDataEntity> {
        public k(Context context) {
            super(context);
        }

        /* renamed from: a */
        public void accept(LYModelDataEntity lYModelDataEntity) {
            LYControlWindowView.this.j = lYModelDataEntity.modelData;
            LYControlWindowView.this.f3748e.setText(LYControlWindowView.this.b(0));
            LYControlWindowView.this.f3749f.setText(LYControlWindowView.this.b(1));
            LYControlWindowView.this.f3750g.setText(LYControlWindowView.this.b(2));
            if (LYControlWindowView.this.j == null) {
                LYControlWindowView.this.f3748e.setVisibility(8);
                LYControlWindowView.this.f3749f.setVisibility(8);
                LYControlWindowView.this.f3750g.setVisibility(8);
            } else if (LYControlWindowView.this.j.size() >= 3) {
                LYControlWindowView.this.f3748e.setVisibility(0);
                LYControlWindowView.this.f3749f.setVisibility(0);
                LYControlWindowView.this.f3750g.setVisibility(0);
            } else if (LYControlWindowView.this.j.size() >= 2) {
                LYControlWindowView.this.f3748e.setVisibility(0);
                LYControlWindowView.this.f3749f.setVisibility(0);
                LYControlWindowView.this.f3750g.setVisibility(8);
            } else if (LYControlWindowView.this.j.size() >= 1) {
                LYControlWindowView.this.f3748e.setVisibility(0);
                LYControlWindowView.this.f3749f.setVisibility(8);
                LYControlWindowView.this.f3750g.setVisibility(8);
            } else {
                LYControlWindowView.this.f3748e.setVisibility(8);
                LYControlWindowView.this.f3749f.setVisibility(8);
                LYControlWindowView.this.f3750g.setVisibility(8);
            }
            LYControlWindowView.this.f3752i.setVisibility(0);
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, f.a.r
        public void onSubscribe(f.a.y.b bVar) {
            super.onSubscribe(bVar);
            LYControlWindowView.this.a(bVar);
        }
    }

    /* loaded from: classes2.dex */
    public class l extends ServerResultFunction<LYModelDataEntity> {
        public l(LYControlWindowView lYControlWindowView) {
        }
    }

    public LYControlWindowView(Context context) {
        this(context, null);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int x = (int) motionEvent.getX();
        int y = (int) motionEvent.getY();
        int action = motionEvent.getAction();
        boolean z = false;
        if (!(action == 0 || action == 1 || action != 2)) {
            int i2 = y - this.f3746c;
            if (Math.abs(x - this.f3745b) > 5 || Math.abs(i2) > 5) {
                z = true;
            }
        }
        this.f3745b = x;
        this.f3746c = y;
        return z;
    }

    @Override // android.view.View
    public void onSizeChanged(int i2, int i3, int i4, int i5) {
        super.onSizeChanged(i2, i3, i4, i5);
        this.p = n.b() - i3;
        this.q = 0.0f;
        this.s = 0.0f;
        this.r = n.a() - i2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0017, code lost:
        if (r5 != 3) goto L_0x0087;
     */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouchEvent(MotionEvent r5) {
        /*
            r4 = this;
            float r0 = r5.getX()
            int r0 = (int) r0
            float r1 = r5.getY()
            int r1 = (int) r1
            int r5 = r5.getAction()
            r2 = 1
            if (r5 == 0) goto L_0x007c
            if (r5 == r2) goto L_0x0073
            r3 = 2
            if (r5 == r3) goto L_0x001b
            r0 = 3
            if (r5 == r0) goto L_0x0073
            goto L_0x0087
        L_0x001b:
            int r5 = r4.f3745b
            int r0 = r0 - r5
            int r5 = r4.f3746c
            int r1 = r1 - r5
            float r5 = r4.getY()
            float r3 = r4.p
            int r5 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r5 < 0) goto L_0x0031
            if (r1 <= 0) goto L_0x0031
            r4.setY(r3)
            goto L_0x004a
        L_0x0031:
            float r5 = r4.getY()
            float r3 = r4.q
            int r5 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r5 > 0) goto L_0x0041
            if (r1 >= 0) goto L_0x0041
            r4.setY(r3)
            goto L_0x004a
        L_0x0041:
            float r5 = r4.getY()
            float r1 = (float) r1
            float r5 = r5 + r1
            r4.setY(r5)
        L_0x004a:
            float r5 = r4.getX()
            float r1 = r4.r
            int r5 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            if (r5 < 0) goto L_0x005a
            if (r0 <= 0) goto L_0x005a
            r4.setX(r1)
            goto L_0x0073
        L_0x005a:
            float r5 = r4.getX()
            float r1 = r4.s
            int r5 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            if (r5 > 0) goto L_0x006a
            if (r0 >= 0) goto L_0x006a
            r4.setX(r1)
            goto L_0x0073
        L_0x006a:
            float r5 = r4.getX()
            float r0 = (float) r0
            float r5 = r5 + r0
            r4.setX(r5)
        L_0x0073:
            android.view.ViewParent r5 = r4.getParent()
            r0 = 0
            r5.requestDisallowInterceptTouchEvent(r0)
            goto L_0x0087
        L_0x007c:
            android.view.ViewParent r5 = r4.getParent()
            r5.requestDisallowInterceptTouchEvent(r2)
            r4.f3745b = r0
            r4.f3746c = r1
        L_0x0087:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.ui.view.custom.LYControlWindowView.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void setCallback(e.t.a.h.d.f fVar) {
        this.n = fVar;
    }

    public LYControlWindowView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public void c() {
        setVisibility(4);
        a();
        List<LYModelDataEntity.Data> list = this.j;
        if (list != null) {
            list.clear();
        }
    }

    public final void d() {
        ApiRetrofit.getInstance().getApiService().modelDataListService(new RequestParams().getLiveId(this.k)).c(new l(this)).d(new HttpResultFunction()).b(f.a.f0.b.b()).a(f.a.x.c.a.a()).a((r) new k(this.f3747d));
    }

    public void e() {
        if (this.m > 0) {
            b();
            this.l = f.a.f.a(0L, this.m + 1, 0L, 1L, TimeUnit.SECONDS).a(f.a.x.c.a.a()).b(new c()).a(new b()).a(new a()).d();
            a(this.l);
        }
    }

    public LYControlWindowView(Context context, @Nullable AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.m = 300L;
        a(context);
    }

    public final String b(int i2) {
        LYModelDataEntity.Data a2 = a(i2);
        if (a2 != null) {
            return b0.a(a2.name, 4);
        }
        if (i2 == 0) {
            return this.f3747d.getString(R$string.fq_ly_mode_1);
        }
        if (i2 == 1) {
            return this.f3747d.getString(R$string.fq_ly_mode_2);
        }
        if (i2 != 2) {
            return this.f3747d.getString(R$string.fq_ly_mode_1);
        }
        return this.f3747d.getString(R$string.fq_ly_mode_3);
    }

    public final void a(Context context) {
        RelativeLayout.inflate(context, R$layout.fq_layout_ly_telecontrol_window_view, this);
        this.f3747d = context;
        this.f3748e = (TextView) findViewById(R$id.tv_window_model_1);
        this.f3749f = (TextView) findViewById(R$id.tv_window_model_2);
        this.f3750g = (TextView) findViewById(R$id.tv_window_model_3);
        this.f3752i = (TextView) findViewById(R$id.tv_window_model_custom);
        this.f3751h = (TextView) findViewById(R$id.tv_free_model_send);
        this.o = new f.a.y.a();
        this.f3748e.setOnClickListener(new d());
        this.f3749f.setOnClickListener(new e());
        this.f3750g.setOnClickListener(new f());
        this.f3751h.setOnClickListener(new g());
        this.f3752i.setOnClickListener(new h());
        findViewById(R$id.iv_show_model_dialog).setOnClickListener(new i());
        findViewById(R$id.iv_close).setOnClickListener(new j());
    }

    public final void b() {
        f.a.y.b bVar = this.l;
        if (bVar != null && !bVar.isDisposed()) {
            this.l.dispose();
        }
    }

    public void a(String str) {
        this.k = str;
        d();
    }

    public final LYModelDataEntity.Data a(int i2) {
        List<LYModelDataEntity.Data> list = this.j;
        if (list != null && !list.isEmpty()) {
            try {
                return this.j.get(i2);
            } catch (Exception unused) {
            }
        }
        return null;
    }

    public final void a() {
        f.a.y.a aVar = this.o;
        if (aVar != null) {
            aVar.a();
        }
    }

    public final void a(f.a.y.b bVar) {
        f.a.y.a aVar = this.o;
        if (aVar != null) {
            aVar.b(bVar);
        }
    }
}
