package com.slzhibo.library.ui.activity.noble;

import android.os.Bundle;
import android.view.View;
import android.widget.CheckBox;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.base.BaseActivity;
import com.slzhibo.library.model.event.NobilityOpenEvent;
import com.slzhibo.library.ui.activity.noble.NobleHiddenInRankListActivity;
import com.slzhibo.library.utils.ConstantUtils;
import e.b.a.b.s;
import e.t.a.h.e.w0;
import e.t.a.h.f.g.t;
import h.a.a.c;

/* loaded from: classes2.dex */
public class NobleHiddenInRankListActivity extends BaseActivity<w0> implements t {
    public CheckBox n;

    @Override // com.slzhibo.library.base.BaseActivity
    public int B() {
        return R$layout.fq_activity_nobility_rank_hidden;
    }

    @Override // e.t.a.h.f.g.t
    public void I() {
        c.d().a(new NobilityOpenEvent());
    }

    public /* synthetic */ void a(View view) {
        ((w0) this.f3101d).a(this.n.isChecked());
    }

    @Override // e.t.a.h.f.g.t
    public void b(String str) {
        s.a(str);
        this.n.toggle();
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void initView(Bundle bundle) {
        i(R$string.fq_nobility_privilege_hidden_in_rank_list);
        this.n = (CheckBox) findViewById(R$id.cb_box);
        this.n.setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.a.d.j
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                NobleHiddenInRankListActivity.this.a(view);
            }
        });
        this.n.setChecked(getIntent().getBooleanExtra(ConstantUtils.RESULT_FLAG, false));
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public w0 z() {
        return new w0(this, this);
    }
}
