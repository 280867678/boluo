package com.blmvl.blvl.activity;

import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.support.v4.app.NotificationCompat;
import android.text.Editable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.alibaba.fastjson.JSON;
import com.blmvl.blvl.bean.PromoteIncomeInfoBean;
import com.blmvl.blvl.bean.VideoIncomeInfoBean;
import com.blmvl.blvl.bean.WithdrawAccountBean;
import com.blmvl.blvl.event.DelWithdrawAccountEvent;
import com.blmvl.blvl.event.SelectWithdrawAccountEvent;
import com.comod.baselib.view.CustomTextView;
import e.c.a.i.d;
import e.c.a.k.n;
import e.c.a.k.p;
import e.c.a.k.v;
import e.f.a.d.m0;
import h.a.a.c;
import h.a.a.l;
import me.pzyhe.gdlrup.R;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes.dex */
public class WithdrawActivity extends AbsActivity implements View.OnClickListener, TextWatcher {

    /* renamed from: b  reason: collision with root package name */
    public TextView f650b;

    /* renamed from: c  reason: collision with root package name */
    public FrameLayout f651c;

    /* renamed from: d  reason: collision with root package name */
    public int f652d = -1;

    /* renamed from: e  reason: collision with root package name */
    public LinearLayout f653e;

    /* renamed from: f  reason: collision with root package name */
    public CustomTextView f654f;

    /* renamed from: g  reason: collision with root package name */
    public LinearLayout f655g;

    /* renamed from: h  reason: collision with root package name */
    public EditText f656h;

    /* renamed from: i  reason: collision with root package name */
    public TextView f657i;
    public TextView j;
    public int k;
    public String l;
    public CustomTextView m;
    public double n;
    public double o;
    public int p;
    public Dialog q;
    public TextView r;
    public TextView s;
    public WithdrawAccountBean t;

    /* loaded from: classes.dex */
    public class a extends e.c.a.i.a {
        public a() {
        }

        @Override // e.c.a.i.a
        public void onError() {
            super.onError();
            try {
                WithdrawActivity.this.f650b.setEnabled(true);
                p.a(WithdrawActivity.this.q);
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }

        @Override // e.c.a.i.a
        public void onException(int i2, String str) {
            super.onException(i2, str);
            try {
                WithdrawActivity.this.f650b.setEnabled(true);
                p.a(WithdrawActivity.this.q);
                if (!TextUtils.isEmpty(str)) {
                    m0.c(WithdrawActivity.this, str);
                } else {
                    m0.c(WithdrawActivity.this, n.a((int) R.string.str_withdraw_fail));
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }

        @Override // e.c.a.i.a
        public void onNetworkError() {
            super.onNetworkError();
            try {
                WithdrawActivity.this.f650b.setEnabled(true);
                p.a(WithdrawActivity.this.q);
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }

        @Override // e.c.a.i.a
        public void onSuccess(String str, String str2, boolean z, boolean z2) {
            try {
                p.a(WithdrawActivity.this.q);
                if (!TextUtils.isEmpty(str)) {
                    String string = JSON.parseObject(str).getString(NotificationCompat.CATEGORY_MESSAGE);
                    if (!TextUtils.isEmpty(string)) {
                        m0.c(WithdrawActivity.this, string);
                    }
                }
                WithdrawApplySuccessActivity.a(WithdrawActivity.this);
                WithdrawActivity.this.finish();
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    public final void G() {
        try {
            this.f650b = (TextView) findViewById(R.id.btn_confirm_withdraw);
            this.f650b.setOnClickListener(this);
            this.f651c = (FrameLayout) findViewById(R.id.layout_select_withdraw_account);
            this.f651c.setOnClickListener(this);
            this.f653e = (LinearLayout) findViewById(R.id.layout_select_withdraw_account_default);
            this.f655g = (LinearLayout) findViewById(R.id.layout_account);
            this.f654f = (CustomTextView) findViewById(R.id.account);
            Q();
            this.f656h = (EditText) findViewById(R.id.et_withdraw_amount);
            this.f657i = (TextView) findViewById(R.id.tv_withdraw_amount);
            this.j = (TextView) findViewById(R.id.tv_withdraw_rules);
            this.m = (CustomTextView) findViewById(R.id.tv_can_withdraw);
            if (this.k == 1) {
                VideoIncomeInfoBean videoIncomeInfoBean = (VideoIncomeInfoBean) JSON.parseObject(this.l, VideoIncomeInfoBean.class);
                this.j.setText(videoIncomeInfoBean.getRule());
                this.m.setText(videoIncomeInfoBean.getCan_withdraw());
                this.n = Double.parseDouble(videoIncomeInfoBean.getCan_withdraw());
                this.o = Double.parseDouble(videoIncomeInfoBean.getRate());
                this.p = 3;
            } else {
                PromoteIncomeInfoBean promoteIncomeInfoBean = (PromoteIncomeInfoBean) JSON.parseObject(this.l, PromoteIncomeInfoBean.class);
                this.j.setText(promoteIncomeInfoBean.getRule());
                this.m.setText(promoteIncomeInfoBean.getCan_withdraw());
                this.n = Double.parseDouble(promoteIncomeInfoBean.getCan_withdraw());
                this.o = Double.parseDouble(promoteIncomeInfoBean.getRate());
                this.p = 2;
            }
            this.f657i.setText(String.format("提現比例%s%% (含通道手續費)", String.valueOf(this.o * 100.0d)));
            this.f656h.addTextChangedListener(this);
            this.r = (TextView) findViewById(R.id.tv_hint);
            this.r.requestFocus();
            this.s = (TextView) findViewById(R.id.tv_balance_hint);
            this.s.setText("菠蘿幣餘額(1菠蘿幣=1元)");
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public final void N() {
        this.f653e.setVisibility(8);
        this.f655g.setVisibility(0);
    }

    public final void Q() {
        this.f653e.setVisibility(0);
        this.f655g.setVisibility(8);
    }

    public final void R() {
        WithdrawAccountBean withdrawAccountBean;
        String trim = this.f656h.getText().toString().trim();
        if (TextUtils.isEmpty(trim)) {
            m0.c(this, "請輸入需要提現的菠蘿幣");
        } else if (this.f652d == -1 || (withdrawAccountBean = this.t) == null || TextUtils.isEmpty(withdrawAccountBean.getAccount()) || TextUtils.isEmpty(this.t.getName())) {
            m0.c(this, getString(R.string.str_select_withdraw_account));
        } else {
            p.a(this, this.q);
            this.f650b.setEnabled(false);
            d.a(this.p, 1, this.t.getAccount(), this.t.getName(), trim, new a());
        }
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == R.id.layout_select_withdraw_account) {
            WithdrawAccountActivity.a(this, this.f652d);
        } else if (view.getId() == R.id.btn_confirm_withdraw) {
            R();
        }
    }

    @l(threadMode = ThreadMode.MAIN)
    public void onDelWithdrawAccountEvent(DelWithdrawAccountEvent delWithdrawAccountEvent) {
        if (delWithdrawAccountEvent != null) {
            try {
                if (delWithdrawAccountEvent.getBean() != null && this.f652d == delWithdrawAccountEvent.getBean().getId()) {
                    this.f652d = -1;
                    Q();
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    @Override // com.blmvl.blvl.activity.AbsActivity, android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        c.d().d(this);
    }

    @l(threadMode = ThreadMode.MAIN)
    public void onSelectWithdrawAccountEvent(SelectWithdrawAccountEvent selectWithdrawAccountEvent) {
        if (selectWithdrawAccountEvent != null) {
            try {
                if (selectWithdrawAccountEvent.getBean() != null) {
                    this.f652d = selectWithdrawAccountEvent.getBean().getId();
                    if (this.f652d != -1) {
                        this.t = selectWithdrawAccountEvent.getBean();
                        N();
                        this.f654f.setText(selectWithdrawAccountEvent.getBean().getAccount());
                    } else {
                        Q();
                    }
                }
            } catch (Exception e2) {
                e2.printStackTrace();
                return;
            }
        }
        Q();
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
        try {
            String charSequence2 = charSequence.toString();
            if (charSequence2.length() > 0) {
                double parseDouble = Double.parseDouble(charSequence2);
                if (parseDouble > this.n) {
                    parseDouble = this.n;
                    String valueOf = String.valueOf(parseDouble);
                    this.f656h.setText(valueOf);
                    this.f656h.setSelection(valueOf.length());
                } else if (parseDouble == 0.0d && charSequence2.length() > 1) {
                    this.f656h.setText("0");
                    this.f656h.setSelection(1);
                }
                String format = String.format("提現比例%s%% (含通道手續費)，實際到賬金額¥%s元", String.valueOf(this.o * 100.0d), String.valueOf(parseDouble * this.o));
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                spannableStringBuilder.append((CharSequence) format);
                spannableStringBuilder.setSpan(new ForegroundColorSpan(-3041452), format.indexOf("，") + 1, format.length(), 33);
                this.f657i.setText(spannableStringBuilder);
                return;
            }
            this.f657i.setText(String.format("提現比例%s%% (含通道手續費)", String.valueOf(this.o * 100.0d)));
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    public void subTitleClick(View view) {
        super.subTitleClick(view);
        WithdrawRecordActivity.a(this);
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    public int z() {
        return R.layout.activity_withdraw;
    }

    public static void a(Context context, int i2, String str) {
        Intent intent = new Intent(context, WithdrawActivity.class);
        intent.putExtra("key_income_obj", str);
        intent.putExtra("key_income_type", i2);
        context.startActivity(intent);
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    public void a(Bundle bundle) {
        d(getString(R.string.str_withdraw));
        c(getString(R.string.str_withdraw_record));
        c.d().c(this);
        this.l = getIntent().getStringExtra("key_income_obj");
        this.k = getIntent().getIntExtra("key_income_type", 0);
        if (this.k == 0 || TextUtils.isEmpty(this.l)) {
            finish();
            return;
        }
        G();
        this.q = p.a(this, getString(R.string.str_withdraw_ing));
        v.a("BL_WITHDRAW_PAGE");
    }
}
