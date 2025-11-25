package com.slzhibo.library.ui.activity.shelf;

import android.content.Intent;
import android.os.Bundle;
import android.support.v4.content.ContextCompat;
import android.text.Html;
import android.text.TextUtils;
import android.view.View;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.TextView;
import com.slzhibo.library.R$color;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.base.BaseActivity;
import com.slzhibo.library.model.HJShopEntity;
import com.slzhibo.library.ui.activity.home.WebViewActivity;
import com.slzhibo.library.ui.view.widget.StateView;
import com.slzhibo.library.utils.ConstantUtils;
import e.t.a.h.e.v;
import e.t.a.h.f.g.o;

/* loaded from: classes2.dex */
public class HJApplyOpenActivity extends BaseActivity<v> implements o {
    public TextView n;
    public TextView o;
    public TextView p;
    public TextView q;
    public TextView r;
    public TextView s;
    public TextView t;
    public CheckBox u;
    public View v;
    public View w;
    public boolean x = false;

    /* loaded from: classes2.dex */
    public class a implements CompoundButton.OnCheckedChangeListener {
        public a() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
            HJApplyOpenActivity.this.s.setEnabled(HJApplyOpenActivity.this.x && z);
        }
    }

    /* loaded from: classes2.dex */
    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Intent intent = new Intent(HJApplyOpenActivity.this.f3100c, WebViewActivity.class);
            intent.putExtra(ConstantUtils.WEB_VIEW_FROM_SERVICE, true);
            intent.putExtra("url", ConstantUtils.APP_PARAM_PRODUCT_MANAGE_DESC);
            intent.putExtra("title", HJApplyOpenActivity.this.getString(R$string.fq_hj_product_manage_protocol_title));
            HJApplyOpenActivity.this.f3100c.startActivity(intent);
        }
    }

    /* loaded from: classes2.dex */
    public class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ((v) HJApplyOpenActivity.this.f3101d).i();
        }
    }

    /* loaded from: classes2.dex */
    public class d implements StateView.e {
        public d() {
        }

        @Override // com.slzhibo.library.ui.view.widget.StateView.e
        public void a() {
            ((v) HJApplyOpenActivity.this.f3101d).a(HJApplyOpenActivity.this.f3103f, true);
        }
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public int B() {
        return R$layout.fq_hj_activity_apply_open;
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void G() {
        super.G();
        this.u.setOnCheckedChangeListener(new a());
        this.r.setOnClickListener(new b());
        this.s.setOnClickListener(new c());
        this.f3103f.setOnRetryClickListener(new d());
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public View Q() {
        return findViewById(R$id.fl_content_view);
    }

    @Override // e.t.a.h.f.g.o
    public void W() {
        j(R$string.fq_submit_suc);
        setResult(-1);
        finish();
    }

    @Override // e.t.a.h.f.g.o
    public void Y() {
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void initView(Bundle bundle) {
        i(R$string.fq_hj_product_title);
        this.n = (TextView) findViewById(R$id.tv_fans_tips);
        this.o = (TextView) findViewById(R$id.tv_fans_status);
        this.p = (TextView) findViewById(R$id.tv_time_tips);
        this.q = (TextView) findViewById(R$id.tv_time_status);
        this.s = (TextView) findViewById(R$id.tv_apply_open);
        this.r = (TextView) findViewById(R$id.tv_protocol);
        this.t = (TextView) findViewById(R$id.tv_status);
        this.u = (CheckBox) findViewById(R$id.cb_protocol);
        this.v = findViewById(R$id.rl_content_bg);
        this.w = findViewById(R$id.rl_verify_bg);
        this.r.setText(Html.fromHtml(getString(R$string.fq_hj_open_product_protocol)));
        ((v) this.f3101d).a(this.f3103f, true);
    }

    @Override // e.t.a.h.f.g.o
    public void q() {
    }

    @Override // e.t.a.h.f.g.o
    public void a(HJShopEntity hJShopEntity) {
        boolean z = false;
        if (TextUtils.isEmpty(hJShopEntity.id)) {
            this.v.setVisibility(0);
            this.w.setVisibility(4);
            this.n.setText(getString(R$string.fq_hj_reach_all_condition_tips_1, new Object[]{String.valueOf(hJShopEntity.limitFollowerCount)}));
            this.p.setText(getString(R$string.fq_hj_reach_all_condition_tips_2, new Object[]{String.valueOf(hJShopEntity.formatLimitLiveDurationStr())}));
            a(this.o, hJShopEntity.isFillFansFlag());
            a(this.q, hJShopEntity.isFillDurationFlag());
            this.x = hJShopEntity.isApplyOpenFlag();
            if (this.x && this.u.isChecked()) {
                z = true;
            }
            this.s.setEnabled(z);
            return;
        }
        this.v.setVisibility(4);
        this.w.setVisibility(0);
        this.t.setText(TextUtils.equals("2", hJShopEntity.status) ? R$string.fq_hj_apply_reject : R$string.fq_hj_apply_verify);
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public v z() {
        return new v(this.f3100c, this);
    }

    public final void a(TextView textView, boolean z) {
        textView.setTextColor(ContextCompat.getColor(this.f3100c, z ? R$color.fq_hj_status_green : R$color.fq_colorRed));
        textView.setText(z ? R$string.fq_hj_open_status_1 : R$string.fq_hj_open_status_2);
    }
}
