package com.slzhibo.library.ui.view.custom;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.text.Html;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.ui.activity.home.WebViewActivity;
import com.slzhibo.library.ui.view.custom.LivePayEnterView;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.NumberUtils;
import e.b.a.b.s;
import e.t.a.h.d.j;
import e.t.a.i.i;
import e.t.a.i.v;
import f.a.a0.e;
import f.a.f;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes2.dex */
public class LivePayEnterView extends RelativeLayout {

    /* renamed from: b  reason: collision with root package name */
    public TextView f3865b;

    /* renamed from: c  reason: collision with root package name */
    public TextView f3866c;

    /* renamed from: d  reason: collision with root package name */
    public TextView f3867d;

    /* renamed from: e  reason: collision with root package name */
    public TextView f3868e;

    /* renamed from: f  reason: collision with root package name */
    public TextView f3869f;

    /* renamed from: g  reason: collision with root package name */
    public TextView f3870g;

    /* renamed from: h  reason: collision with root package name */
    public TextView f3871h;

    /* renamed from: i  reason: collision with root package name */
    public TextView f3872i;
    public long j = 10;
    public AtomicBoolean k = new AtomicBoolean(false);
    public f.a.y.b l;
    public j m;

    /* loaded from: classes2.dex */
    public class a implements v.c {
        public a() {
        }

        @Override // e.t.a.i.v.c
        public void a(Object obj) {
            if (LivePayEnterView.this.m != null) {
                LivePayEnterView.this.m.a(LivePayEnterView.this.f3867d);
            }
        }
    }

    /* loaded from: classes2.dex */
    public class b implements f.a.a0.a {
        public b() {
        }

        @Override // f.a.a0.a
        public void run() throws Exception {
            LivePayEnterView.this.a(true);
        }
    }

    /* loaded from: classes2.dex */
    public class c implements e<Long> {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ long f3875b;

        public c(long j) {
            this.f3875b = j;
        }

        /* renamed from: a */
        public void accept(Long l) throws Exception {
            long longValue = this.f3875b - l.longValue();
            LivePayEnterView.this.j = longValue;
            LivePayEnterView.this.f3866c.setText(LivePayEnterView.this.getContext().getString(R$string.fq_pay_exit_room_tips, String.valueOf(longValue)));
        }
    }

    /* loaded from: classes2.dex */
    public class d implements e<h.b.c> {
        public d(LivePayEnterView livePayEnterView) {
        }

        /* renamed from: a */
        public void accept(h.b.c cVar) throws Exception {
        }
    }

    public LivePayEnterView(Context context) {
        super(context);
        a(context);
    }

    public void d() {
        a();
        this.k.set(false);
    }

    public void e() {
        this.k.set(true);
        f();
    }

    public void f() {
        if (this.k.get()) {
            a(this.j);
        }
    }

    public void setOnPayLiveEnterCallback(j jVar) {
        this.m = jVar;
    }

    public final void b() {
        v.a().a(this.f3867d, 1000, new a());
        this.f3866c.setOnClickListener(new OnClickListener() { // from class: e.t.a.h.f.a.d0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LivePayEnterView.this.a(view);
            }
        });
        v.a().a(this.f3868e, 500, new v.c() { // from class: e.t.a.h.f.a.e0
            @Override // e.t.a.i.v.c
            public final void a(Object obj) {
                LivePayEnterView.this.a(obj);
            }
        });
    }

    public void c() {
        if (this.k.get()) {
            a();
        }
    }

    public final void a(Context context) {
        setBackground(new ColorDrawable(Color.parseColor("#B8000000")));
        RelativeLayout.inflate(context, R$layout.fq_layout_pay_tickets_enter_view, this);
        this.f3865b = (TextView) findViewById(R$id.tv_tickets_price);
        this.f3866c = (TextView) findViewById(R$id.tv_exit);
        this.f3867d = (TextView) findViewById(R$id.tv_enter);
        this.f3869f = (TextView) findViewById(R$id.tv_history_score);
        this.f3870g = (TextView) findViewById(R$id.tv_total_count);
        this.f3871h = (TextView) findViewById(R$id.tv_live_time);
        this.f3868e = (TextView) findViewById(R$id.tv_rule_desc);
        this.f3872i = (TextView) findViewById(R$id.tv_pay_end_live_time);
        b();
    }

    public LivePayEnterView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a(context);
    }

    public void a(String str, String str2, String str3, String str4, String str5, String str6) {
        String str7 = AppUtils.getLiveMoneyUnitStr(getContext()) + AppUtils.formatDisplayPrice(str2, false);
        this.f3865b.setText(Html.fromHtml(getContext().getString(R$string.fq_current_live_tickets_room_price_tips, str7, str7)));
        TextView textView = this.f3869f;
        Context context = getContext();
        int i2 = R$string.fq_pay_history_score;
        Object[] objArr = new Object[1];
        if (TextUtils.isEmpty(str4)) {
            str4 = getContext().getString(R$string.fq_pay_history_score_empty);
        }
        objArr[0] = str4;
        textView.setText(context.getString(i2, objArr));
        this.f3870g.setText(getContext().getString(R$string.fq_pay_live_total_count, str5));
        this.f3871h.setText(getContext().getString(R$string.fq_pay_live_time, i.d(NumberUtils.string2long(str3))));
        this.f3872i.setText(R$string.fq_yh_end_live_time_tips_2);
        if (!TextUtils.isEmpty(str6) && str6.contains(",")) {
            String[] split = str6.split(",");
            if (split.length > 1) {
                this.f3872i.setVisibility(0);
                this.f3872i.setText(getContext().getString(R$string.fq_yh_end_live_time_tips, split[0], split[1]));
            }
        }
        this.j = 10L;
        this.k.set(true);
        a(this.j);
    }

    public /* synthetic */ void a(View view) {
        if (this.m != null) {
            d();
            this.m.b();
        }
    }

    public /* synthetic */ void a(Object obj) {
        Intent intent = new Intent(getContext(), WebViewActivity.class);
        intent.putExtra(ConstantUtils.WEB_VIEW_FROM_SERVICE, true);
        intent.putExtra("url", ConstantUtils.APP_PARAM_PAY_LIVE);
        intent.putExtra("title", getContext().getString(R$string.fq_week_star_rule_desc));
        getContext().startActivity(intent);
    }

    public final void a(long j) {
        if (j <= 0) {
            a(true);
            return;
        }
        a();
        this.f3866c.setText(getContext().getString(R$string.fq_pay_exit_room_tips, String.valueOf(j)));
        this.l = f.a(1L, j, 1L, 1L, TimeUnit.SECONDS).a(f.a.x.c.a.a()).b(new d(this)).a(new c(j)).a(new b()).d();
    }

    public final void a(boolean z) {
        if (this.m != null) {
            if (z) {
                s.a(getContext().getString(R$string.fq_pay_live_timeout_toast));
            }
            this.m.b();
        }
    }

    public final void a() {
        f.a.y.b bVar = this.l;
        if (bVar != null && !bVar.isDisposed()) {
            this.l.dispose();
        }
    }
}
