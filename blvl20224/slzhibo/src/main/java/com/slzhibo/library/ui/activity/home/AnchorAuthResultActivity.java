package com.slzhibo.library.ui.activity.home;

import android.os.Bundle;
import android.support.annotation.DrawableRes;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.base.BaseActivity;
import com.slzhibo.library.model.AnchorEntity;
import com.slzhibo.library.model.LiveHelperAppConfigEntity;
import com.slzhibo.library.ui.activity.home.AnchorAuthResultActivity;
import com.slzhibo.library.ui.view.dialog.CommonRuleTipsDialog;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import e.t.a.h.e.i;
import f.a.m;
import f.a.r;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* loaded from: classes2.dex */
public class AnchorAuthResultActivity extends BaseActivity<i> implements e.t.a.h.f.g.a {
    public LinearLayout A;
    public ImageView B;
    public TextView C;
    public int D;
    public String E;
    public String F;
    public List<LiveHelperAppConfigEntity.ChannelConfigEntity> G;
    public ImageView n;
    public TextView o;
    public TextView p;
    public TextView q;
    public TextView r;
    public LinearLayout s;
    public TextView t;
    public LinearLayout u;
    public ImageView v;
    public TextView w;
    public LinearLayout x;
    public ImageView y;
    public TextView z;

    /* loaded from: classes2.dex */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            AnchorAuthResultActivity.this.n(0);
        }
    }

    /* loaded from: classes2.dex */
    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            AnchorAuthResultActivity.this.n(1);
        }
    }

    /* loaded from: classes2.dex */
    public class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            AnchorAuthResultActivity.this.n(2);
        }
    }

    /* loaded from: classes2.dex */
    public class d implements r<Long> {
        public d() {
        }

        /* renamed from: a */
        public void onNext(Long l) {
            ((i) AnchorAuthResultActivity.this.f3101d).i();
        }

        @Override // f.a.r
        public void onComplete() {
        }

        @Override // f.a.r
        public void onError(Throwable th) {
        }

        @Override // f.a.r
        public void onSubscribe(f.a.y.b bVar) {
        }
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public int B() {
        return R$layout.fq_activity_identy_result;
    }

    public /* synthetic */ void b(View view) {
        a(AnchorAuthActivity.class);
        finish();
    }

    public final void h0() {
        int i2 = this.D;
        int i3 = 4;
        if (i2 == -1) {
            this.n.setImageResource(R$drawable.fq_identy_failure);
            this.o.setText(R$string.fq_complete_identy);
            this.p.setVisibility(0);
            this.p.setText(R$string.fq_identity_information_does_not_match);
            this.r.setVisibility(0);
            this.s.setVisibility(0);
            this.q.setVisibility(4);
            this.t.setVisibility(4);
        } else if (i2 == 0) {
            this.n.setImageResource(R$drawable.fq_anchor_identy);
            this.o.setText(R$string.fq_complete_identy);
            this.p.setVisibility(0);
            this.p.setText(R$string.fq_wait_identy);
            this.r.setVisibility(4);
            this.s.setVisibility(0);
            this.q.setVisibility(4);
            this.t.setVisibility(4);
        } else if (i2 == 1) {
            this.n.setImageResource(R$drawable.fq_identy_succ);
            this.o.setText(R$string.fq_already_identy);
            this.p.setVisibility(0);
            this.p.setText(R$string.fq_anchor_auth_success_tips);
            this.r.setVisibility(4);
            this.s.setVisibility(4);
            this.q.setVisibility(0);
            TextView textView = this.t;
            if (AppUtils.isEnableLiveHelperJump()) {
                i3 = 0;
            }
            textView.setVisibility(i3);
        }
    }

    public final void i0() {
        m.e(5L, TimeUnit.SECONDS).a(bindToLifecycle()).a(f.a.x.c.a.a()).a((r) new d());
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void initView(Bundle bundle) {
        i(R$string.fq_anchor_identy);
        this.n = (ImageView) findViewById(R$id.iv_auth_logo);
        this.o = (TextView) findViewById(R$id.tv_result_info);
        this.p = (TextView) findViewById(R$id.tv_fail_info);
        this.q = (TextView) findViewById(R$id.tv_start_live);
        this.r = (TextView) findViewById(R$id.tv_re_auth);
        this.s = (LinearLayout) findViewById(R$id.ll_contact_bg);
        this.t = (TextView) findViewById(R$id.tv_download_tips);
        this.u = (LinearLayout) findViewById(R$id.ll_contact_item_bg_1);
        this.v = (ImageView) findViewById(R$id.iv_contact_logo);
        this.w = (TextView) findViewById(R$id.tv_contact_title);
        this.x = (LinearLayout) findViewById(R$id.ll_contact_item_bg_2);
        this.y = (ImageView) findViewById(R$id.iv_contact_logo_2);
        this.z = (TextView) findViewById(R$id.tv_contact_title_2);
        this.A = (LinearLayout) findViewById(R$id.ll_contact_item_bg_3);
        this.B = (ImageView) findViewById(R$id.iv_contact_logo_3);
        this.C = (TextView) findViewById(R$id.tv_contact_title_3);
        this.D = getIntent().getIntExtra(ConstantUtils.AUTH_TYPE, 0);
        h0();
        if (this.D == 0) {
            ((i) this.f3101d).i();
        }
        if (this.D != 1) {
            ((i) this.f3101d).j();
            CommonRuleTipsDialog.a(ConstantUtils.APP_PARAM_AUTH_PROMPT, getString(R$string.fq_contact_warm_tips), true, 0.32d).show(getSupportFragmentManager());
        }
        this.q.setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.a.a.h
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AnchorAuthResultActivity.this.a(view);
            }
        });
        this.r.setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.a.a.i
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AnchorAuthResultActivity.this.b(view);
            }
        });
        this.u.setOnClickListener(new a());
        this.x.setOnClickListener(new b());
        this.A.setOnClickListener(new c());
    }

    @Override // e.t.a.h.f.g.a
    public void k() {
        i0();
    }

    public final String l(int i2) {
        LiveHelperAppConfigEntity.ChannelConfigEntity k = k(i2);
        return k == null ? "" : k.channelName;
    }

    @DrawableRes
    public final int m(int i2) {
        LiveHelperAppConfigEntity.ChannelConfigEntity k = k(i2);
        if (k == null) {
            return R$drawable.fq_ic_placeholder_avatar;
        }
        String str = k.channelType;
        char c2 = 65535;
        int hashCode = str.hashCode();
        if (hashCode != -982438873) {
            if (hashCode != -792723642) {
                if (hashCode == 3616 && str.equals("qq")) {
                    c2 = 1;
                }
            } else if (str.equals("weChat")) {
                c2 = 0;
            }
        } else if (str.equals("potato")) {
            c2 = 2;
        }
        if (c2 == 0) {
            return R$drawable.fq_ic_contact_logo_wechat;
        }
        if (c2 == 1) {
            return R$drawable.fq_ic_contact_logo_qq;
        }
        if (c2 != 2) {
            return R$drawable.fq_ic_placeholder_avatar;
        }
        return R$drawable.fq_ic_contact_logo_potato;
    }

    public final void n(int i2) {
        LiveHelperAppConfigEntity.ChannelConfigEntity k = k(i2);
        if (k != null) {
            AppUtils.onSysWebView(this.f3100c, k.channelUrl);
        }
    }

    @Override // e.t.a.h.f.g.a
    public void r() {
    }

    public final LiveHelperAppConfigEntity.ChannelConfigEntity k(int i2) {
        List<LiveHelperAppConfigEntity.ChannelConfigEntity> list = this.G;
        if (list == null || list.isEmpty()) {
            return null;
        }
        return this.G.get(i2);
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public i z() {
        return new i(this.f3100c, this);
    }

    public /* synthetic */ void a(View view) {
        AppUtils.toLiveHelperApp(this.f3100c, this.F, this.E, getSupportFragmentManager());
    }

    @Override // e.t.a.h.f.g.a
    public void b(LiveHelperAppConfigEntity liveHelperAppConfigEntity) {
        if (liveHelperAppConfigEntity == null) {
            this.s.setVisibility(4);
            return;
        }
        this.E = liveHelperAppConfigEntity.startLiveAppDownloadUrl;
        this.F = liveHelperAppConfigEntity.androidPackageName;
        this.G = liveHelperAppConfigEntity.customerChannelConfigs;
        List<LiveHelperAppConfigEntity.ChannelConfigEntity> list = this.G;
        if (list == null || list.isEmpty()) {
            this.s.setVisibility(4);
            return;
        }
        this.s.setVisibility(0);
        if (this.G.size() >= 3) {
            this.u.setVisibility(0);
            this.w.setText(l(0));
            this.v.setImageResource(m(0));
            this.x.setVisibility(0);
            this.z.setText(l(1));
            this.y.setImageResource(m(1));
            this.A.setVisibility(0);
            this.C.setText(l(2));
            this.B.setImageResource(m(2));
        } else if (this.G.size() >= 2) {
            this.u.setVisibility(0);
            this.w.setText(l(0));
            this.v.setImageResource(m(0));
            this.x.setVisibility(0);
            this.z.setText(l(1));
            this.y.setImageResource(m(1));
            this.A.setVisibility(8);
        } else {
            this.u.setVisibility(0);
            this.w.setText(l(0));
            this.v.setImageResource(m(0));
            this.x.setVisibility(8);
            this.A.setVisibility(8);
        }
    }

    @Override // e.t.a.h.f.g.a
    public void a(AnchorEntity anchorEntity) {
        this.D = anchorEntity.isChecked;
        h0();
        int i2 = this.D;
        if (i2 != 1 && i2 != -1) {
            i0();
        }
    }
}
