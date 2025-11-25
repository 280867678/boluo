package com.blmvl.blvl.activity;

import android.app.Dialog;
import android.os.Bundle;
import android.support.v4.app.NotificationCompat;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.text.Editable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.blmvl.blvl.activity.GameWithdrawActivity;
import com.blmvl.blvl.adapter.GameHintAdapter;
import com.blmvl.blvl.bean.GameHintBean;
import com.blmvl.blvl.bean.PreWithdrawInfoBean;
import com.comod.baselib.util.SpacesItemDecoration;
import e.c.a.i.d;
import e.f.a.d.a0;
import e.f.a.d.m;
import e.f.a.d.m0;
import e.f.a.d.n;
import e.f.a.d.q0;
import e.f.a.d.s;
import e.f.a.d.v;
import java.util.ArrayList;
import java.util.List;
import me.pzyhe.gdlrup.R;

/* loaded from: classes.dex */
public class GameWithdrawActivity extends AbsActivity implements TextWatcher {

    /* renamed from: b  reason: collision with root package name */
    public RecyclerView f298b;

    /* renamed from: c  reason: collision with root package name */
    public TextView f299c;

    /* renamed from: d  reason: collision with root package name */
    public GameHintAdapter f300d;

    /* renamed from: e  reason: collision with root package name */
    public TextView f301e;

    /* renamed from: f  reason: collision with root package name */
    public EditText f302f;

    /* renamed from: g  reason: collision with root package name */
    public FrameLayout f303g;

    /* renamed from: h  reason: collision with root package name */
    public EditText f304h;

    /* renamed from: i  reason: collision with root package name */
    public EditText f305i;
    public TextView j;
    public TextView k;
    public double l;

    /* loaded from: classes.dex */
    public class a extends e.c.a.i.a {
        public a() {
        }

        @Override // e.c.a.i.a
        public void onError() {
            super.onError();
            GameWithdrawActivity.this.finish();
        }

        @Override // e.c.a.i.a
        public void onException(int i2, String str) {
            super.onException(i2, str);
            GameWithdrawActivity.this.finish();
        }

        @Override // e.c.a.i.a
        public void onNetworkError() {
            super.onNetworkError();
            GameWithdrawActivity.this.finish();
        }

        @Override // e.c.a.i.a
        public void onSuccess(String str, String str2, boolean z, boolean z2) {
            super.onSuccess(str, str2, z, z2);
            GameWithdrawActivity.this.f303g.setVisibility(8);
            if (!TextUtils.isEmpty(str)) {
                PreWithdrawInfoBean preWithdrawInfoBean = (PreWithdrawInfoBean) JSON.parseObject(str, PreWithdrawInfoBean.class);
                if (a0.a(preWithdrawInfoBean)) {
                    GameWithdrawActivity.this.f301e.setText(String.format("账户余额：%s元", q0.a(preWithdrawInfoBean.getBalance())));
                    GameWithdrawActivity.this.l = Double.parseDouble(preWithdrawInfoBean.getBalance());
                    if (v.b(preWithdrawInfoBean.getRules())) {
                        GameWithdrawActivity.this.f299c.setVisibility(0);
                        GameWithdrawActivity.this.f298b.setVisibility(0);
                        List<String> rules = preWithdrawInfoBean.getRules();
                        ArrayList arrayList = new ArrayList();
                        for (int i2 = 0; i2 < rules.size(); i2++) {
                            GameHintBean gameHintBean = new GameHintBean();
                            gameHintBean.setTips(rules.get(i2));
                            arrayList.add(gameHintBean);
                        }
                        GameWithdrawActivity.this.f300d.refreshAddItems(arrayList);
                        return;
                    }
                    GameWithdrawActivity.this.f299c.setVisibility(8);
                    GameWithdrawActivity.this.f298b.setVisibility(8);
                }
            }
        }
    }

    /* loaded from: classes.dex */
    public class b extends e.c.a.i.a {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ Dialog f307a;

        public b(Dialog dialog) {
            this.f307a = dialog;
        }

        @Override // e.c.a.i.a
        public void onError() {
            super.onError();
            m.a(this.f307a);
        }

        @Override // e.c.a.i.a
        public void onException(int i2, String str) {
            super.onException(i2, str);
            m.a(this.f307a);
            if (!TextUtils.isEmpty(str)) {
                m0.a(str);
            }
        }

        @Override // e.c.a.i.a
        public void onNetworkError() {
            super.onNetworkError();
            m.a(this.f307a);
        }

        @Override // e.c.a.i.a
        public void onSuccess(String str, String str2, boolean z, boolean z2) {
            super.onSuccess(str, str2, z, z2);
            m.a(this.f307a);
            if (!TextUtils.isEmpty(str)) {
                JSONObject parseObject = JSON.parseObject(str);
                if (parseObject.containsKey(NotificationCompat.CATEGORY_MESSAGE)) {
                    String string = parseObject.getString(NotificationCompat.CATEGORY_MESSAGE);
                    if (!TextUtils.isEmpty(string)) {
                        m0.a(string);
                    } else {
                        m0.a(q0.a((int) R.string.str_withdraw_apply_success));
                    }
                } else {
                    m0.a(q0.a((int) R.string.str_withdraw_apply_success));
                }
            } else {
                m0.a(q0.a((int) R.string.str_withdraw_apply_success));
            }
            GameWithdrawActivity.this.finish();
        }
    }

    public final void G() {
        this.j.setEnabled(!TextUtils.isEmpty(this.f302f.getText().toString().trim()) && !TextUtils.isEmpty(this.f304h.getText().toString().trim()) && !TextUtils.isEmpty(this.f305i.getText().toString().trim()));
    }

    public final void N() {
        String trim = this.f302f.getText().toString().trim();
        if (TextUtils.isEmpty(trim)) {
            this.f302f.setError(q0.a((int) R.string.str_input_withdraw_amount));
            this.f302f.requestFocus();
            return;
        }
        String trim2 = this.f304h.getText().toString().trim();
        if (TextUtils.isEmpty(trim2)) {
            this.f304h.setError(q0.a((int) R.string.str_input_bank_account));
            this.f304h.requestFocus();
            return;
        }
        String trim3 = this.f305i.getText().toString().trim();
        if (TextUtils.isEmpty(trim3)) {
            this.f305i.setError(q0.a((int) R.string.str_input_account_user_name));
            this.f305i.requestFocus();
            return;
        }
        a(trim2, trim3, trim);
    }

    public final void Q() {
        d.j(new a());
    }

    public final void R() {
        this.f299c = (TextView) findViewById(R.id.tv_hint);
        this.f298b = (RecyclerView) findViewById(R.id.hintRecyclerView);
        this.f298b.setNestedScrollingEnabled(false);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this);
        linearLayoutManager.setOrientation(1);
        this.f298b.setLayoutManager(linearLayoutManager);
        this.f298b.addItemDecoration(new SpacesItemDecoration(n.a(this, 12)));
        this.f300d = new GameHintAdapter();
        this.f298b.setAdapter(this.f300d);
        this.f299c.setVisibility(8);
        this.f298b.setVisibility(8);
        this.f301e = (TextView) findViewById(R.id.tv_balance);
        this.f303g = (FrameLayout) findViewById(R.id.layout_loading);
        this.f302f = (EditText) findViewById(R.id.et_withdraw_amount);
        this.f304h = (EditText) findViewById(R.id.et_bank_account);
        this.f305i = (EditText) findViewById(R.id.et_user_name);
        this.f302f.addTextChangedListener(this);
        this.f304h.addTextChangedListener(this);
        this.f305i.addTextChangedListener(this);
        this.k = (TextView) findViewById(R.id.tv_arrive_amount);
        this.j = (TextView) findViewById(R.id.btn_confirm);
        this.j.setOnClickListener(new View.OnClickListener() { // from class: e.c.a.c.v
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                GameWithdrawActivity.this.a(view);
            }
        });
        this.k.setText("暂无到账金额");
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
        G();
        try {
            String trim = this.f302f.getText().toString().trim();
            if (trim.length() > 0) {
                double parseDouble = Double.parseDouble(trim);
                if (parseDouble > this.l) {
                    parseDouble = this.l;
                    String valueOf = String.valueOf(parseDouble);
                    this.f302f.setText(valueOf);
                    this.f302f.setSelection(valueOf.length());
                } else if (parseDouble == 0.0d && trim.length() > 1) {
                    this.f302f.setText("0");
                    this.f302f.setSelection(1);
                }
                String format = String.format("到账合计：¥%s元", Double.valueOf(parseDouble));
                int indexOf = format.indexOf("：");
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                spannableStringBuilder.append((CharSequence) format);
                spannableStringBuilder.setSpan(new ForegroundColorSpan(-833711), indexOf + 1, format.length() - 1, 33);
                this.k.setText(spannableStringBuilder);
                return;
            }
            this.k.setText("暂无到账金额");
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    public void subTitleClick(View view) {
        super.subTitleClick(view);
        s.a(this, GameWithdrawRecordActivity.class);
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    public int z() {
        return R.layout.activity_game_withdraw;
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    public void a(Bundle bundle) {
        d(getString(R.string.str_withdraw));
        c(getString(R.string.str_withdraw_record));
        R();
        Q();
    }

    public /* synthetic */ void a(View view) {
        N();
    }

    public final void a(String str, String str2, String str3) {
        Dialog a2 = m.a(this);
        m.a(this, a2);
        d.b(str, str2, str3, new b(a2));
    }
}
