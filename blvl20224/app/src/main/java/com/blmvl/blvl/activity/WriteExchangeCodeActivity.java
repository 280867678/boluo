package com.blmvl.blvl.activity;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import com.blmvl.blvl.activity.WriteExchangeCodeActivity;
import e.c.a.i.d;
import e.c.a.k.n;
import e.c.a.k.p;
import e.c.a.k.v;
import e.f.a.d.m0;
import e.f.a.d.s;
import me.pzyhe.gdlrup.R;

/* loaded from: classes.dex */
public class WriteExchangeCodeActivity extends AbsActivity implements TextWatcher {

    /* renamed from: b  reason: collision with root package name */
    public EditText f664b;

    /* renamed from: c  reason: collision with root package name */
    public TextView f665c;

    /* renamed from: d  reason: collision with root package name */
    public Dialog f666d;

    /* loaded from: classes.dex */
    public class a extends e.c.a.i.a {
        public a() {
        }

        @Override // e.c.a.i.a
        public void onError() {
            super.onError();
            p.a(WriteExchangeCodeActivity.this.f666d);
        }

        @Override // e.c.a.i.a
        public void onException(int i2, String str) {
            super.onException(i2, str);
            p.a(WriteExchangeCodeActivity.this.f666d);
            if (!TextUtils.isEmpty(str)) {
                m0.c(WriteExchangeCodeActivity.this, str);
            } else {
                m0.c(WriteExchangeCodeActivity.this, n.a((int) R.string.exchange_fail));
            }
        }

        @Override // e.c.a.i.a
        public void onNetworkError() {
            super.onNetworkError();
            p.a(WriteExchangeCodeActivity.this.f666d);
        }

        @Override // e.c.a.i.a
        public void onSuccess(String str, String str2, boolean z, boolean z2) {
            super.onSuccess(str, str2, z, z2);
            p.a(WriteExchangeCodeActivity.this.f666d);
            WriteExchangeCodeActivity.this.finish();
            m0.c(WriteExchangeCodeActivity.this, n.a((int) R.string.exchange_success));
        }
    }

    public final void G() {
        this.f664b = (EditText) findViewById(R.id.edit_code);
        this.f665c = (TextView) findViewById(R.id.btn_confirm);
        d(getResources().getString(R.string.write_exchange_code));
        this.f664b.addTextChangedListener(this);
        this.f665c.setOnClickListener(new View.OnClickListener() { // from class: e.c.a.c.n2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WriteExchangeCodeActivity.this.a(view);
            }
        });
        this.f666d = p.a(this, getResources().getString(R.string.exchange_ing));
        v.a("BL_WRITE_EXCHANGE_CODE_PAGE");
    }

    public final void N() {
        this.f665c.setEnabled(!TextUtils.isEmpty(this.f664b.getText().toString().trim()));
    }

    public final void Q() {
        try {
            String trim = this.f664b.getText().toString().trim();
            if (TextUtils.isEmpty(trim)) {
                m0.c(this, getResources().getString(R.string.write_exchange_code));
                return;
            }
            p.a(this, this.f666d);
            d.c(trim, new a());
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
    }

    @Override // com.blmvl.blvl.activity.AbsActivity, android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        d.b("writeExchangeCode");
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
        N();
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    public int z() {
        return R.layout.activity_write_exchange_code;
    }

    public static void a(Context context) {
        s.a(context, WriteExchangeCodeActivity.class);
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    public void a(Bundle bundle) {
        G();
    }

    public /* synthetic */ void a(View view) {
        Q();
    }
}
