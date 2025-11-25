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
import com.blmvl.blvl.activity.WriteInviteCodeActivity;
import com.blmvl.blvl.bean.UserBean;
import e.c.a.i.d;
import e.c.a.k.n;
import e.c.a.k.p;
import e.c.a.k.v;
import e.f.a.d.m0;
import e.f.a.d.s;
import me.pzyhe.gdlrup.R;

/* loaded from: classes.dex */
public class WriteInviteCodeActivity extends AbsActivity implements TextWatcher {

    /* renamed from: b  reason: collision with root package name */
    public EditText f668b;

    /* renamed from: c  reason: collision with root package name */
    public TextView f669c;

    /* renamed from: d  reason: collision with root package name */
    public Dialog f670d;

    /* loaded from: classes.dex */
    public class a extends e.c.a.i.a {
        public a() {
        }

        @Override // e.c.a.i.a
        public void onError() {
            super.onError();
            p.a(WriteInviteCodeActivity.this.f670d);
        }

        @Override // e.c.a.i.a
        public void onException(int i2, String str) {
            super.onException(i2, str);
            p.a(WriteInviteCodeActivity.this.f670d);
            if (!TextUtils.isEmpty(str)) {
                m0.c(WriteInviteCodeActivity.this, str);
            } else {
                m0.c(WriteInviteCodeActivity.this, n.a((int) R.string.write_fail));
            }
        }

        @Override // e.c.a.i.a
        public void onNetworkError() {
            super.onNetworkError();
            p.a(WriteInviteCodeActivity.this.f670d);
        }

        @Override // e.c.a.i.a
        public void onSuccess(String str, String str2, boolean z, boolean z2) {
            super.onSuccess(str, str2, z, z2);
            try {
                p.a(WriteInviteCodeActivity.this.f670d);
                if (!TextUtils.isEmpty(str2)) {
                    m0.c(WriteInviteCodeActivity.this, str2);
                } else {
                    m0.c(WriteInviteCodeActivity.this, n.a((int) R.string.write_success));
                }
                WriteInviteCodeActivity.this.G();
                WriteInviteCodeActivity.this.finish();
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    /* loaded from: classes.dex */
    public class b extends e.c.a.h.a<UserBean> {
        public b(WriteInviteCodeActivity writeInviteCodeActivity) {
        }

        public void a(UserBean userBean) {
        }
    }

    public final void G() {
        d.b(new b(this));
    }

    public final void N() {
        this.f668b = (EditText) findViewById(R.id.edit_code);
        this.f669c = (TextView) findViewById(R.id.btn_confirm);
        d(getResources().getString(R.string.write_invite_code));
        this.f668b.addTextChangedListener(this);
        this.f669c.setOnClickListener(new View.OnClickListener() { // from class: e.c.a.c.o2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WriteInviteCodeActivity.this.a(view);
            }
        });
        this.f670d = p.a(this, getResources().getString(R.string.loading));
        v.a("BL_WRITE_INVITE_CODE_PAGE");
    }

    public final void Q() {
        this.f669c.setEnabled(!TextUtils.isEmpty(this.f668b.getText().toString().trim()));
    }

    public final void R() {
        try {
            String trim = this.f668b.getText().toString().trim();
            if (TextUtils.isEmpty(trim)) {
                m0.c(this, getResources().getString(R.string.write_invite_code));
                return;
            }
            p.a(this, this.f670d);
            d.d(trim, new a());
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

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
        Q();
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    public int z() {
        return R.layout.activity_write_invite_code;
    }

    public static void a(Context context) {
        s.a(context, WriteInviteCodeActivity.class);
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    public void a(Bundle bundle) {
        N();
    }

    public /* synthetic */ void a(View view) {
        R();
    }
}
