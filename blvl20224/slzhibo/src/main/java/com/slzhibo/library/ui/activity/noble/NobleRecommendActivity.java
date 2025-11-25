package com.slzhibo.library.ui.activity.noble;

import android.content.Intent;
import android.os.Bundle;
import android.text.Html;
import android.text.TextUtils;
import android.view.View;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.base.BaseActivity;
import com.slzhibo.library.model.AnchorEntity;
import com.slzhibo.library.model.MyNobilityEntity;
import com.slzhibo.library.model.event.BaseEvent;
import com.slzhibo.library.model.event.NobilityOpenEvent;
import com.slzhibo.library.ui.activity.noble.NobleRecommendActivity;
import com.slzhibo.library.ui.view.dialog.NobilityGoldUseDescDialog;
import com.slzhibo.library.ui.view.dialog.RecommendDialog;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.NumberUtils;
import e.b.a.b.r;
import e.t.a.h.e.u0;
import e.t.a.h.f.g.s0;
import h.a.a.c;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes2.dex */
public class NobleRecommendActivity extends BaseActivity<u0> implements s0 {
    public TextView n;
    public TextView o;
    public TextView p;
    public TextView q;
    public EditText r;
    public TextView s;
    public TextView t;
    public TextView u;
    public LinearLayout v;
    public AnchorEntity w;
    public AtomicInteger x = new AtomicInteger(0);

    @Override // com.slzhibo.library.base.BaseActivity
    public int B() {
        return R$layout.fq_activity_nobility_recommended_top;
    }

    @Override // e.t.a.h.f.g.s0
    public void E() {
        c.d().a(new NobilityOpenEvent());
        j(R$string.fq_text_recommend_success);
        this.x.decrementAndGet();
        this.n.setText(Html.fromHtml(getString(R$string.fq_text_remain_recommend_times, new Object[]{String.valueOf(this.x)})));
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void G() {
        this.o.setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.a.d.o
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                NobleRecommendActivity.this.a(view);
            }
        });
        this.p.setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.a.d.m
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                NobleRecommendActivity.this.b(view);
            }
        });
        this.q.setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.a.d.q
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                NobleRecommendActivity.this.c(view);
            }
        });
        findViewById(R$id.tv_watch_record).setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.a.d.r
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                NobleRecommendActivity.this.d(view);
            }
        });
        findViewById(R$id.iv_help).setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.a.d.n
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                NobleRecommendActivity.this.e(view);
            }
        });
    }

    public /* synthetic */ void a(View view) {
        k("RECOMMEND_ANONYMOUS");
    }

    public /* synthetic */ void b(View view) {
        k("RECOMMEND_PUBLIC");
    }

    public /* synthetic */ void c(View view) {
        if (this.x.get() == 0) {
            RecommendDialog.a("RECOMMEND_FAIL_2", getString(R$string.fq_text_recommend_count_fail_title_tips), getString(R$string.fq_text_recommend_count_fail_tips)).a(new RecommendDialog.a() { // from class: e.t.a.h.a.d.k
                @Override // com.slzhibo.library.ui.view.dialog.RecommendDialog.a
                public final void a() {
                    NobleRecommendActivity.this.h0();
                }
            }).show(getSupportFragmentManager());
        } else if (TextUtils.isEmpty(this.r.getText().toString().trim())) {
            j(R$string.fq_text_input_live_no);
        } else {
            ((u0) this.f3101d).a(this.r.getText().toString());
        }
    }

    public /* synthetic */ void d(View view) {
        a(NobilityRecommendHistoryActivity.class);
    }

    public /* synthetic */ void e(View view) {
        NobilityGoldUseDescDialog.a("typeRecommend").show(getSupportFragmentManager());
    }

    @Override // e.t.a.h.f.g.s0
    public void f() {
    }

    public /* synthetic */ void h0() {
        AppUtils.toNobilityOpenActivity(this.f3100c, null);
    }

    public /* synthetic */ void i0() {
        AppUtils.toNobilityOpenActivity(this.f3100c, null);
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void initView(Bundle bundle) {
        Intent intent = getIntent();
        this.x.set(NumberUtils.string2int(intent.getStringExtra("recommend_number")));
        String stringExtra = intent.getStringExtra("recommend_end_time");
        i(R$string.fq_text_recommended_top);
        this.u = (TextView) findViewById(R$id.fq_noble_recommend_expire);
        this.u.setText(Html.fromHtml(getString(R$string.fq_text_expired_time, new Object[]{r.c(NumberUtils.string2long(stringExtra) * 1000)})));
        this.n = (TextView) findViewById(R$id.fq_noble_recommend_count);
        this.n.setText(Html.fromHtml(getString(R$string.fq_text_remain_recommend_times, new Object[]{String.valueOf(this.x)})));
        this.o = (TextView) findViewById(R$id.fq_tv_recommend_anonymous);
        this.p = (TextView) findViewById(R$id.fq_tv_recommend_public);
        this.q = (TextView) findViewById(R$id.fq_noble_recommend_search_anchor);
        this.r = (EditText) findViewById(R$id.fq_et_search);
        this.s = (TextView) findViewById(R$id.fq_text_search_item);
        this.t = (TextView) findViewById(R$id.tv_living);
        this.v = (LinearLayout) findViewById(R$id.ll_search_bg);
    }

    public /* synthetic */ void j(String str) {
        ((u0) this.f3101d).a(str, this.w.liveId);
    }

    public final void k(String str) {
        if (TextUtils.isEmpty(this.r.getText().toString().trim())) {
            j(R$string.fq_text_input_live_no);
        } else if (this.w == null) {
            j(R$string.fq_text_recommend_search_empty);
        } else if (this.x.get() == 0) {
            RecommendDialog.a("RECOMMEND_FAIL_2", getString(R$string.fq_text_recommend_count_fail_title_tips), getString(R$string.fq_text_recommend_count_fail_tips)).a(new RecommendDialog.a() { // from class: e.t.a.h.a.d.p
                @Override // com.slzhibo.library.ui.view.dialog.RecommendDialog.a
                public final void a() {
                    NobleRecommendActivity.this.i0();
                }
            }).show(getSupportFragmentManager());
        } else {
            final String str2 = str.equals("RECOMMEND_PUBLIC") ? "0" : "1";
            RecommendDialog.a(str, this.w.nickname).a(new RecommendDialog.a() { // from class: e.t.a.h.a.d.l
                @Override // com.slzhibo.library.ui.view.dialog.RecommendDialog.a
                public final void a() {
                    NobleRecommendActivity.this.j(str2);
                }
            }).show(getSupportFragmentManager());
        }
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void onEventMainThread(BaseEvent baseEvent) {
        super.onEventMainThread(baseEvent);
        if (baseEvent instanceof NobilityOpenEvent) {
            ((u0) this.f3101d).i();
        }
    }

    @Override // e.t.a.h.f.g.s0
    public void a(MyNobilityEntity myNobilityEntity) {
        this.x.set(NumberUtils.string2int(myNobilityEntity.recommendNumber));
        this.n.setText(Html.fromHtml(getString(R$string.fq_text_remain_recommend_times, new Object[]{String.valueOf(this.x)})));
        this.u.setText(Html.fromHtml(getString(R$string.fq_text_expired_time, new Object[]{r.c(NumberUtils.string2long(myNobilityEntity.endTime) * 1000)})));
    }

    @Override // e.t.a.h.f.g.s0
    public void b(AnchorEntity anchorEntity) {
        int i2 = 0;
        this.v.setVisibility(0);
        if (TextUtils.isEmpty(anchorEntity.nickname)) {
            this.w = null;
            this.s.setText(R$string.fq_text_recommend_search_empty);
            this.t.setVisibility(4);
            return;
        }
        this.w = anchorEntity;
        this.s.setText(this.f3100c.getString(R$string.fq_text_live_id, anchorEntity.expGrade, anchorEntity.nickname));
        TextView textView = this.t;
        if (!TextUtils.equals(anchorEntity.liveStatus, "1")) {
            i2 = 4;
        }
        textView.setVisibility(i2);
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public u0 z() {
        return new u0(this.f3100c, this);
    }

    @Override // e.t.a.h.f.g.s0
    public void c(int i2, String str) {
        String str2;
        String str3;
        switch (i2) {
            case ConstantUtils.NOBILITY_RECOMMEND_STATUS_ERROR_CODE /* 200111 */:
                str2 = getString(R$string.fq_text_recommend_count_fail_title_tips_2);
                str = getString(R$string.fq_text_recommend_is_not_living);
                str3 = "RECOMMEND_FAIL";
                break;
            case ConstantUtils.NOBILITY_RECOMMEND_USED_ERROR_CODE /* 200112 */:
                str2 = getString(R$string.fq_text_recommend_count_fail_title_tips_3);
                str3 = "RECOMMEND_FAIL_3";
                break;
            default:
                return;
        }
        RecommendDialog.a(str3, str2, str).show(getSupportFragmentManager());
    }
}
