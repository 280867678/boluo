package com.slzhibo.library.ui.view.custom;

import android.content.Context;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;

/* loaded from: classes2.dex */
public class AddressInfoView extends RelativeLayout {

    /* renamed from: b  reason: collision with root package name */
    public Context f3668b;

    /* renamed from: c  reason: collision with root package name */
    public TextView f3669c;

    /* renamed from: d  reason: collision with root package name */
    public TextView f3670d;

    public AddressInfoView(Context context) {
        super(context);
        this.f3668b = context;
        a();
    }

    public final void a() {
        RelativeLayout.inflate(this.f3668b, R$layout.fq_hd_address_info_view, this);
        this.f3669c = (TextView) findViewById(R$id.tv_address);
        this.f3670d = (TextView) findViewById(R$id.tv_has_given_prize);
    }

    public void setText(String str) {
        this.f3669c.setText(str);
    }

    public void showHasGivePrizeBtn(OnClickListener onClickListener) {
        this.f3670d.setVisibility(0);
        this.f3670d.setOnClickListener(onClickListener);
    }
}
