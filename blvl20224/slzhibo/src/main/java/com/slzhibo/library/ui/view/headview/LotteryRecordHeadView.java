package com.slzhibo.library.ui.view.headview;

import android.content.Context;
import android.support.annotation.Nullable;
import android.support.v4.content.ContextCompat;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.slzhibo.library.R$color;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.ui.view.headview.LotteryRecordHeadView;
import com.slzhibo.library.utils.AppUtils;
import e.t.a.h.f.k.x.d.h;
import e.t.a.h.f.k.x.h.c;
import e.t.a.i.i;
import java.util.Calendar;
import java.util.Date;

/* loaded from: classes2.dex */
public class LotteryRecordHeadView extends LinearLayout {

    /* renamed from: b  reason: collision with root package name */
    public Context f4783b;

    /* renamed from: c  reason: collision with root package name */
    public TextView f4784c;

    /* renamed from: d  reason: collision with root package name */
    public c f4785d;

    /* renamed from: e  reason: collision with root package name */
    public b f4786e;

    /* loaded from: classes2.dex */
    public class a implements OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (LotteryRecordHeadView.this.f4785d != null) {
                LotteryRecordHeadView.this.f4785d.n();
            }
        }
    }

    /* loaded from: classes2.dex */
    public interface b {
        void a(Date date);
    }

    public LotteryRecordHeadView(Context context) {
        super(context);
        a(context);
    }

    public void setOnDateSelectedListener(b bVar) {
        this.f4786e = bVar;
    }

    public final void a(Context context) {
        this.f4783b = context;
        LinearLayout.inflate(context, R$layout.fq_layout_head_view_lottery_record, this);
        this.f4784c = (TextView) findViewById(R$id.tv_date);
        a();
        setOnClickListener(new a());
    }

    public LotteryRecordHeadView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        a(context);
    }

    public final void a() {
        Calendar instance = Calendar.getInstance();
        Calendar instance2 = Calendar.getInstance();
        instance2.set(2017, 0, 1);
        Calendar instance3 = Calendar.getInstance();
        instance3.set(2030, 11, 1);
        this.f4784c.setText(i.c("yyyy年MM月dd日"));
        e.t.a.h.f.k.x.b.b bVar = new e.t.a.h.f.k.x.b.b(this.f4783b, new h() { // from class: e.t.a.h.f.e.e
            @Override // e.t.a.h.f.k.x.d.h
            public final void a(Date date, View view) {
                LotteryRecordHeadView.this.a(date, view);
            }
        });
        bVar.a(new boolean[]{true, true, true, false, false, false});
        bVar.a(this.f4783b.getString(R$string.fq_btn_cancel));
        bVar.b(this.f4783b.getString(R$string.fq_done));
        bVar.c(true);
        bVar.a(false);
        bVar.f(ContextCompat.getColor(this.f4783b, R$color.fq_text_black));
        bVar.d(ContextCompat.getColor(this.f4783b, R$color.fq_colorRed));
        bVar.b(ContextCompat.getColor(this.f4783b, R$color.fq_text_black));
        bVar.e(ContextCompat.getColor(this.f4783b, R$color.fq_colorWhite));
        bVar.a(ContextCompat.getColor(this.f4783b, R$color.fq_colorWhite));
        bVar.c(20);
        bVar.a(instance);
        bVar.a(instance2, instance3);
        bVar.a(a(0), a(1), a(2), a(3), a(4), a(5));
        bVar.b(true);
        this.f4785d = bVar.a();
        if (e.b.a.b.b.b()) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f4785d.e().getLayoutParams();
            layoutParams.bottomMargin = e.b.a.b.b.a();
            this.f4785d.e().setLayoutParams(layoutParams);
        }
    }

    public /* synthetic */ void a(Date date, View view) {
        this.f4784c.setText(i.a(date, "yyyy年MM月dd日"));
        b bVar = this.f4786e;
        if (bVar != null) {
            bVar.a(date);
        }
    }

    public final String a(int i2) {
        return AppUtils.getTimePickerTimeLabel(this.f4783b, i2);
    }
}
