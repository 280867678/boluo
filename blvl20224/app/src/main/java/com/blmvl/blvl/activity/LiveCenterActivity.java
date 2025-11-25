package com.blmvl.blvl.activity;

import android.os.Bundle;
import android.widget.RelativeLayout;
import com.slzhibo.library.ui.activity.mylive.MyLiveActivity;
import e.k.a.g;
import me.pzyhe.gdlrup.R;

/* loaded from: classes.dex */
public class LiveCenterActivity extends MyLiveActivity {
    public RelativeLayout H;

    @Override // com.slzhibo.library.base.BaseActivity
    public void C() {
        g b2 = g.b(this);
        b2.D();
        b2.a(true);
        b2.g(R.color.white);
        b2.c(true);
        b2.c(R.color.white);
        b2.w();
    }

    @Override // com.slzhibo.library.ui.activity.mylive.MyLiveActivity, com.slzhibo.library.base.BaseActivity
    public void initView(Bundle bundle) {
        super.initView(bundle);
        this.H = (RelativeLayout) findViewById(R.id.rl_auth);
        this.H.setVisibility(8);
    }
}
