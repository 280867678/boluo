package com.slzhibo.library.ui.activity.mylive;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.base.BaseActivity;
import com.slzhibo.library.model.LivePreNoticeEntity;
import com.slzhibo.library.ui.activity.mylive.LivePreNoticeActivity;
import com.slzhibo.library.ui.view.dialog.confirm.SureCancelDialog;
import com.slzhibo.library.utils.live.SimpleRxObserver;
import e.t.a.h.a.c.f1;
import e.t.a.h.e.i0;
import e.t.a.h.f.g.c0;
import e.t.a.i.j;
import f.a.r;

/* loaded from: classes2.dex */
public class LivePreNoticeActivity extends BaseActivity<i0> implements c0 {
    public EditText n;
    public TextView o;
    public TextView p;
    public TextView q;

    /* loaded from: classes2.dex */
    public class a extends SimpleRxObserver<Boolean> {
        public a() {
        }

        /* renamed from: a */
        public void accept(Boolean bool) {
            LivePreNoticeActivity.this.q.setEnabled(bool.booleanValue());
        }
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public int B() {
        return R$layout.fq_activity_live_pre_notice;
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void G() {
        super.G();
        e.t.a.h.f.k.a0.d.a.a(this.n).c(f1.f12094b).a(bindToLifecycle()).a((r) new a());
        this.q.setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.a.c.e1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LivePreNoticeActivity.this.a(view);
            }
        });
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void initView(Bundle bundle) {
        i(R$string.fq_my_live_pre_notice);
        this.n = (EditText) findViewById(R$id.et_content);
        this.o = (TextView) findViewById(R$id.tv_current_pre);
        this.p = (TextView) findViewById(R$id.tv_new_pre);
        this.q = (TextView) findViewById(R$id.tv_save);
        ((i0) this.f3101d).i();
    }

    @Override // e.t.a.h.f.g.c0
    public void p() {
        j(R$string.fq_submit_suc);
        this.n.setText("");
        ((i0) this.f3101d).i();
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public i0 z() {
        return new i0(this.f3100c, this);
    }

    public /* synthetic */ void a(View view) {
        final String trim = this.n.getText().toString().trim();
        if (j.a(trim)) {
            j(R$string.fq_no_emoji_search);
        } else if (trim.length() < 5) {
            j(R$string.fq_my_live_pre_notice_chat_short_tips);
        } else if (trim.length() > 25) {
            j(R$string.fq_my_live_pre_notice_chat_long_tips);
        } else {
            SureCancelDialog.a(getString(R$string.fq_my_live_sure_submit_pre_notice), new View.OnClickListener() { // from class: e.t.a.h.a.c.g1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    LivePreNoticeActivity.this.a(trim, view2);
                }
            }).show(getSupportFragmentManager());
        }
    }

    public /* synthetic */ void a(String str, View view) {
        ((i0) this.f3101d).a(str);
    }

    @Override // e.t.a.h.f.g.c0
    public void a(LivePreNoticeEntity livePreNoticeEntity) {
        if (livePreNoticeEntity != null) {
            if (!TextUtils.isEmpty(livePreNoticeEntity.useLiveHerald)) {
                this.o.setText(getString(R$string.fq_my_live_current_pre_notice_tips, new Object[]{livePreNoticeEntity.useLiveHerald}));
            } else {
                this.o.setText(R$string.fq_my_live_no_current_pre_notice_tips);
            }
            if (!TextUtils.isEmpty(livePreNoticeEntity.auditLiveHerald)) {
                this.p.setText(getString(R$string.fq_my_live_new_pre_notice_tips, new Object[]{livePreNoticeEntity.auditLiveHerald}));
            }
        }
    }
}
