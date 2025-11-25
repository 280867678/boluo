package com.blmvl.blvl.activity;

import android.content.Context;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.alibaba.fastjson.JSON;
import com.blmvl.blvl.activity.PromoteEarnActivity;
import com.blmvl.blvl.bean.PromoteEarnInfoBean;
import com.comod.baselib.view.CustomTextView;
import e.c.a.i.d;
import e.c.a.k.v;
import e.f.a.d.m0;
import e.f.a.d.s;
import e.f.a.d.z;
import me.pzyhe.gdlrup.R;

/* loaded from: classes.dex */
public class PromoteEarnActivity extends AbsActivity {

    /* renamed from: b  reason: collision with root package name */
    public CustomTextView f397b;

    /* renamed from: c  reason: collision with root package name */
    public CustomTextView f398c;

    /* renamed from: d  reason: collision with root package name */
    public CustomTextView f399d;

    /* renamed from: e  reason: collision with root package name */
    public ImageView f400e;

    /* renamed from: f  reason: collision with root package name */
    public ImageView f401f;

    /* renamed from: g  reason: collision with root package name */
    public ImageView f402g;

    /* renamed from: h  reason: collision with root package name */
    public TextView f403h;

    /* loaded from: classes.dex */
    public class a extends e.c.a.i.a {
        public a() {
        }

        @Override // e.c.a.i.a
        public void onError() {
            super.onError();
        }

        @Override // e.c.a.i.a
        public void onException(int i2, String str) {
            super.onException(i2, str);
            if (!TextUtils.isEmpty(str)) {
                m0.c(PromoteEarnActivity.this, str);
            }
        }

        @Override // e.c.a.i.a
        public void onNetworkError() {
            super.onNetworkError();
        }

        @Override // e.c.a.i.a
        public void onSuccess(String str, String str2, boolean z, boolean z2) {
            PromoteEarnInfoBean promoteEarnInfoBean;
            super.onSuccess(str, str2, z, z2);
            try {
                if (!TextUtils.isEmpty(str) && (promoteEarnInfoBean = (PromoteEarnInfoBean) JSON.parseObject(str, PromoteEarnInfoBean.class)) != null) {
                    PromoteEarnActivity.this.f397b.setText(z.a(promoteEarnInfoBean.getTotal_invited_num(), 2));
                    PromoteEarnActivity.this.f398c.setText(z.a(promoteEarnInfoBean.getTotal_invited_reg_num(), 2));
                    PromoteEarnActivity.this.f399d.setText(z.a(promoteEarnInfoBean.getTotal_tui_coins(), 2));
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    public final void G() {
        d.o(new a());
    }

    public final void N() {
        try {
            this.f397b = (CustomTextView) findViewById(R.id.tv_invite_num);
            this.f398c = (CustomTextView) findViewById(R.id.tv_register_num);
            this.f399d = (CustomTextView) findViewById(R.id.tv_total_income);
            this.f400e = (ImageView) findViewById(R.id.img_income_detail);
            this.f401f = (ImageView) findViewById(R.id.img_promote_record);
            this.f402g = (ImageView) findViewById(R.id.img_go_promote);
            this.f400e.setOnClickListener(new View.OnClickListener() { // from class: e.c.a.c.q0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    PromoteEarnActivity.this.a(view);
                }
            });
            this.f401f.setOnClickListener(new View.OnClickListener() { // from class: e.c.a.c.p0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    PromoteEarnActivity.this.b(view);
                }
            });
            this.f402g.setOnClickListener(new View.OnClickListener() { // from class: e.c.a.c.r0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    PromoteEarnActivity.this.c(view);
                }
            });
            this.f403h = (TextView) findViewById(R.id.tv_invite_hint);
            String string = getString(R.string.str_promote_earn_hint);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) string);
            spannableStringBuilder.setSpan(new ForegroundColorSpan(-1547254), 11, string.length(), 33);
            this.f403h.setText(spannableStringBuilder);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    public int z() {
        return R.layout.activity_promote_earn;
    }

    public static void a(Context context) {
        s.a(context, PromoteEarnActivity.class);
    }

    public /* synthetic */ void b(View view) {
        InviteRecordActivity.a(this);
    }

    public /* synthetic */ void c(View view) {
        MyQRCodeActivity.a(this);
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    public void a(Bundle bundle) {
        d(getString(R.string.str_invite_earn));
        N();
        G();
        v.a("BL_PROMOTE_EARN_PAGE");
    }

    public /* synthetic */ void a(View view) {
        MyIncomeActivity.a(this, 1);
    }
}
