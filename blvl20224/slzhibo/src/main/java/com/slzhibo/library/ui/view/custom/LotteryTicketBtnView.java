package com.slzhibo.library.ui.view.custom;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import e.b.a.b.d;

/* loaded from: classes2.dex */
public class LotteryTicketBtnView extends RelativeLayout {

    /* renamed from: b  reason: collision with root package name */
    public ImageView f3918b;

    /* renamed from: c  reason: collision with root package name */
    public ImageView f3919c;

    /* renamed from: d  reason: collision with root package name */
    public TextView f3920d;

    /* renamed from: e  reason: collision with root package name */
    public LinearLayout f3921e;

    public LotteryTicketBtnView(Context context) {
        super(context);
        a(context);
    }

    public final void a(Context context) {
        RelativeLayout.inflate(context, R$layout.fq_layout_lottery_btn_view, this);
        this.f3918b = (ImageView) findViewById(R$id.iv_ticket);
        this.f3919c = (ImageView) findViewById(R$id.iv_small_ticket);
        this.f3920d = (TextView) findViewById(R$id.tv_ticket_name);
        this.f3921e = (LinearLayout) findViewById(R$id.ll_lottery_btn_bg);
        a(false);
    }

    public void setItemSelected(boolean z) {
        int i2 = 0;
        this.f3918b.setVisibility(z ? 0 : 4);
        ImageView imageView = this.f3919c;
        if (z) {
            i2 = 4;
        }
        imageView.setVisibility(i2);
        this.f3921e.setSelected(z);
    }

    public void setTicketName(String str) {
        this.f3920d.setText(str);
    }

    public LotteryTicketBtnView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a(context);
    }

    public void a(boolean z) {
        this.f3921e.setBackgroundResource(z ? R$drawable.fq_shape_lottery_btn_full_bg : R$drawable.fq_shape_lottery_btn_bg);
        this.f3921e.setPadding(d.a(16.0f), d.a(4.5f), d.a(20.0f), d.a(4.5f));
    }
}
