package com.slzhibo.library.ui.view.custom;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.ui.view.widget.bgabanner.TopBannerUtils;
import e.t.a.i.i;
import f.a.a0.e;
import f.a.f;
import f.a.m;
import java.util.concurrent.TimeUnit;

/* loaded from: classes2.dex */
public class HdLotteryWindowView extends RelativeLayout {

    /* renamed from: b  reason: collision with root package name */
    public Context f3728b;

    /* renamed from: c  reason: collision with root package name */
    public TextView f3729c;

    /* renamed from: d  reason: collision with root package name */
    public TextView f3730d;

    /* renamed from: e  reason: collision with root package name */
    public f.a.y.b f3731e;

    /* renamed from: f  reason: collision with root package name */
    public f.a.y.b f3732f;

    /* renamed from: g  reason: collision with root package name */
    public long f3733g;

    /* renamed from: h  reason: collision with root package name */
    public TopBannerUtils.d f3734h;

    /* loaded from: classes2.dex */
    public class a implements f.a.a0.a {
        public a(HdLotteryWindowView hdLotteryWindowView) {
        }

        @Override // f.a.a0.a
        public void run() throws Exception {
        }
    }

    /* loaded from: classes2.dex */
    public class b implements e<Long> {
        public b() {
        }

        /* renamed from: a */
        public void accept(Long l) throws Exception {
            HdLotteryWindowView.this.f3729c.setText(i.d(HdLotteryWindowView.this.f3733g - l.longValue()));
        }
    }

    /* loaded from: classes2.dex */
    public class c implements e<h.b.c> {
        public c(HdLotteryWindowView hdLotteryWindowView) {
        }

        /* renamed from: a */
        public void accept(h.b.c cVar) throws Exception {
        }
    }

    /* loaded from: classes2.dex */
    public class d implements e<Long> {
        public d() {
        }

        /* renamed from: a */
        public void accept(Long l) throws Exception {
            if (HdLotteryWindowView.this.f3732f != null && HdLotteryWindowView.this.f3734h != null) {
                HdLotteryWindowView.this.f3734h.a(HdLotteryWindowView.this);
            }
        }
    }

    public HdLotteryWindowView(Context context) {
        this(context, null);
    }

    public final void e() {
        if (this.f3733g > 0) {
            a();
            this.f3731e = f.a(0L, this.f3733g + 1, 0L, 1L, TimeUnit.SECONDS).a(f.a.x.c.a.a()).b(new c(this)).a(new b()).a(new a(this)).d();
        }
    }

    public final void f() {
        this.f3732f = m.e(30L, TimeUnit.SECONDS).b(f.a.f0.b.b()).a(f.a.x.c.a.a()).b(new d());
    }

    public final void g() {
        f.a.y.b bVar = this.f3732f;
        if (bVar != null && !bVar.isDisposed()) {
            this.f3732f.dispose();
            this.f3732f = null;
        }
    }

    public void setOnHdLotteryCallback(TopBannerUtils.d dVar) {
        this.f3734h = dVar;
    }

    public HdLotteryWindowView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f3733g = 0L;
        this.f3728b = context;
        b();
    }

    public void a(boolean z, long j) {
        g();
        setVisibility(0);
        this.f3733g = j;
        this.f3730d.setText(z ? R$string.fq_hd_gift_lottery : R$string.fq_hd_gift_password);
        e();
    }

    public final void b() {
        RelativeLayout.inflate(this.f3728b, R$layout.fq_layout_hd_window_view, this);
        this.f3729c = (TextView) findViewById(R$id.tv_lottery_time);
        this.f3730d = (TextView) findViewById(R$id.tv_lottery_type);
    }

    public void c() {
        a();
        this.f3733g = 0L;
        this.f3729c.setText(R$string.fq_hd_gift_lottery_open_tips);
        this.f3730d.setText(R$string.fq_hd_gift_lottery_result);
        f();
    }

    public void d() {
        setVisibility(4);
        a();
        g();
        this.f3733g = 0L;
        this.f3729c.setText("");
    }

    public void a() {
        f.a.y.b bVar = this.f3731e;
        if (bVar != null && !bVar.isDisposed()) {
            this.f3731e.dispose();
        }
    }
}
