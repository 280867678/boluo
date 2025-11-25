package com.slzhibo.library.ui.view.headview;

import android.content.Context;
import android.support.annotation.Nullable;
import android.support.v4.content.ContextCompat;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.slzhibo.library.R$color;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.utils.AppUtils;
import e.t.a.h.f.k.x.d.h;
import e.t.a.i.i;
import java.util.Calendar;
import java.util.Date;

/* loaded from: classes2.dex */
public class IncomeListHeadView extends LinearLayout {

    /* renamed from: b  reason: collision with root package name */
    public Context f4751b;

    /* renamed from: c  reason: collision with root package name */
    public TextView f4752c;

    /* renamed from: d  reason: collision with root package name */
    public TextView f4753d;

    /* renamed from: e  reason: collision with root package name */
    public TextView f4754e;

    /* renamed from: f  reason: collision with root package name */
    public TextView f4755f;

    /* renamed from: g  reason: collision with root package name */
    public TextView f4756g;

    /* renamed from: h  reason: collision with root package name */
    public TextView f4757h;

    /* renamed from: i  reason: collision with root package name */
    public RelativeLayout f4758i;
    public int j;
    public boolean k = true;
    public Date l;
    public e.t.a.h.f.k.x.h.c m;
    public f n;
    public g o;

    /* loaded from: classes2.dex */
    public class a implements OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (IncomeListHeadView.this.m != null) {
                IncomeListHeadView.this.m.n();
            }
        }
    }

    /* loaded from: classes2.dex */
    public class b implements OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (IncomeListHeadView.this.m != null) {
                IncomeListHeadView.this.m.n();
            }
        }
    }

    /* loaded from: classes2.dex */
    public class c implements OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            IncomeListHeadView.this.a(true);
            if (IncomeListHeadView.this.o != null) {
                if (IncomeListHeadView.this.l == null) {
                    IncomeListHeadView.this.l = Calendar.getInstance().getTime();
                }
                IncomeListHeadView.this.o.a(IncomeListHeadView.this.l, IncomeListHeadView.this.k);
            }
        }
    }

    /* loaded from: classes2.dex */
    public class d implements OnClickListener {
        public d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            IncomeListHeadView.this.a(false);
            if (IncomeListHeadView.this.o != null) {
                if (IncomeListHeadView.this.l == null) {
                    IncomeListHeadView.this.l = Calendar.getInstance().getTime();
                }
                IncomeListHeadView.this.o.a(IncomeListHeadView.this.l, IncomeListHeadView.this.k);
            }
        }
    }

    /* loaded from: classes2.dex */
    public class e implements h {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ boolean f4763a;

        public e(boolean z) {
            this.f4763a = z;
        }

        @Override // e.t.a.h.f.k.x.d.h
        public void a(Date date, View view) {
            IncomeListHeadView.this.l = date;
            if (this.f4763a) {
                IncomeListHeadView.this.f4754e.setText(i.a(date, "yyyy年MM月dd日"));
                if (IncomeListHeadView.this.o != null) {
                    IncomeListHeadView.this.o.a(date, IncomeListHeadView.this.k);
                    return;
                }
                return;
            }
            IncomeListHeadView.this.f4753d.setText(i.a(date, "yyyy年MM月dd日"));
            if (IncomeListHeadView.this.n != null) {
                IncomeListHeadView.this.n.a(date);
            }
        }
    }

    /* loaded from: classes2.dex */
    public interface f {
        void a(Date date);
    }

    /* loaded from: classes2.dex */
    public interface g {
        void a(Date date, boolean z);
    }

    public IncomeListHeadView(Context context) {
        super(context);
        a(context);
    }

    public void setCurrentGold(String str) {
        if (this.j == 7) {
            this.f4752c.setText(str);
        } else {
            this.f4752c.setText(AppUtils.formatDisplayPrice(str, true));
        }
    }

    public void setOnDateSelectedListener(f fVar) {
        this.n = fVar;
    }

    public void setOnPropsDateSelectedListener(g gVar) {
        this.o = gVar;
    }

    public void setSelectDate(String str) {
        String[] split = str.split("-");
        this.f4753d.setText(String.format("%s年%s月%s日", split[0], split[1], split[2]));
        this.f4754e.setText(String.format("%s年%s月%s日", split[0], split[1], split[2]));
        this.l = i.a(str).getTime();
        this.m.a(i.a(str));
    }

    public final void b(boolean z) {
        Calendar instance = Calendar.getInstance();
        Calendar instance2 = Calendar.getInstance();
        instance2.set(2017, 0, 1);
        Calendar instance3 = Calendar.getInstance();
        instance3.set(2030, 11, 1);
        if (z) {
            this.f4754e.setText(i.c("yyyy年MM月dd日"));
        } else {
            this.f4753d.setText(i.c("yyyy年MM月dd日"));
        }
        e.t.a.h.f.k.x.b.b bVar = new e.t.a.h.f.k.x.b.b(this.f4751b, new e(z));
        bVar.a(new boolean[]{true, true, true, false, false, false});
        bVar.a(this.f4751b.getString(R$string.fq_btn_cancel));
        bVar.b(this.f4751b.getString(R$string.fq_done));
        bVar.c(true);
        bVar.a(false);
        bVar.f(ContextCompat.getColor(this.f4751b, R$color.fq_text_black));
        bVar.d(ContextCompat.getColor(this.f4751b, R$color.fq_colorRed));
        bVar.b(ContextCompat.getColor(this.f4751b, R$color.fq_text_black));
        bVar.e(ContextCompat.getColor(this.f4751b, R$color.fq_colorWhite));
        bVar.a(ContextCompat.getColor(this.f4751b, R$color.fq_colorWhite));
        bVar.c(20);
        bVar.a(instance);
        bVar.a(instance2, instance3);
        bVar.a(a(0), a(1), a(2), a(3), a(4), a(5));
        this.m = bVar.a();
        if (e.b.a.b.b.b()) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.m.e().getLayoutParams();
            layoutParams.bottomMargin = e.b.a.b.b.a();
            this.m.e().setLayoutParams(layoutParams);
        }
    }

    public IncomeListHeadView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        a(context);
    }

    public final void a(Context context) {
        this.f4751b = context;
        LinearLayout.inflate(context, R$layout.fq_layout_head_view_income, this);
        this.f4752c = (TextView) findViewById(R$id.tv_gold);
        this.f4753d = (TextView) findViewById(R$id.tv_calendar);
        this.f4754e = (TextView) findViewById(R$id.tv_calendar_props);
        this.f4755f = (TextView) findViewById(R$id.tv_free);
        this.f4756g = (TextView) findViewById(R$id.tv_settle);
        this.f4757h = (TextView) findViewById(R$id.tv_unit);
        this.f4758i = (RelativeLayout) findViewById(R$id.rl_props_bg);
        this.f4753d.setOnClickListener(new a());
        this.f4754e.setOnClickListener(new b());
        this.f4755f.setOnClickListener(new c());
        this.f4756g.setOnClickListener(new d());
    }

    public void a(int i2, boolean z) {
        this.j = i2;
        int i3 = 4;
        boolean z2 = i2 == 4;
        this.f4758i.setVisibility(z2 ? 0 : 4);
        TextView textView = this.f4753d;
        if (!z2) {
            i3 = 0;
        }
        textView.setVisibility(i3);
        a(true);
        b(z2);
        if (i2 == 7) {
            this.f4757h.setVisibility(0);
            if (z) {
                this.f4757h.setText(R$string.fq_score);
            } else {
                this.f4757h.setText(R$string.fq_popularity);
            }
        } else {
            this.f4757h.setVisibility(8);
        }
    }

    public final void a(boolean z) {
        this.k = z;
        this.f4755f.setSelected(z);
        this.f4756g.setSelected(!z);
    }

    public final String a(int i2) {
        return AppUtils.getTimePickerTimeLabel(this.f4751b, i2);
    }
}
