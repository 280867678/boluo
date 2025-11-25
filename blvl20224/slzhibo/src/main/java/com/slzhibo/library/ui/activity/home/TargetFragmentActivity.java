package com.slzhibo.library.ui.activity.home;

import android.os.Bundle;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.base.BaseActivity;
import com.slzhibo.library.base.BaseFragment;
import com.slzhibo.library.ui.fragment.HomeAttentionFragment;
import com.slzhibo.library.ui.fragment.HomeHotFragment;
import com.slzhibo.library.ui.fragment.LiveHomeFragment;
import com.slzhibo.library.ui.view.widget.titlebar.BGATitleBar;
import com.slzhibo.library.utils.ConstantUtils;

/* loaded from: classes2.dex */
public class TargetFragmentActivity extends BaseActivity {
    public BGATitleBar n;
    public String o;

    /* loaded from: classes2.dex */
    public class a implements BGATitleBar.e {
        public a() {
        }

        @Override // com.slzhibo.library.ui.view.widget.titlebar.BGATitleBar.e
        public void a() {
            TargetFragmentActivity.this.onBackPressed();
        }

        @Override // com.slzhibo.library.ui.view.widget.titlebar.BGATitleBar.e
        public void b() {
        }

        @Override // com.slzhibo.library.ui.view.widget.titlebar.BGATitleBar.e
        public void c() {
        }

        @Override // com.slzhibo.library.ui.view.widget.titlebar.BGATitleBar.e
        public void d() {
        }
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public int B() {
        return R$layout.fq_activity_target_fragment;
    }

    public final void h0() {
        this.n.c(R$drawable.fq_ic_title_back);
        this.n.d(k(this.o));
        this.n.a(new a());
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void initView(Bundle bundle) {
        this.o = getIntent().getStringExtra(ConstantUtils.RESULT_FLAG);
        LinearLayout linearLayout = (LinearLayout) findViewById(R$id.ll_title_top_bg);
        this.n = (BGATitleBar) findViewById(R$id.tb_prepare_title_bar);
        FrameLayout frameLayout = (FrameLayout) findViewById(R$id.fl_content_view);
        h0();
        BaseFragment j = j(this.o);
        if (j != null) {
            getSupportFragmentManager().beginTransaction().replace(R$id.fl_content_view, j).commitAllowingStateLoss();
        }
    }

    public final BaseFragment j(String str) {
        char c2;
        int hashCode = str.hashCode();
        if (hashCode == -353951458) {
            if (str.equals(ConstantUtils.ROUTER_TYPE_ATTENTION)) {
                c2 = 0;
            }
            c2 = 65535;
        } else if (hashCode != 96673) {
            if (hashCode == 989204668 && str.equals("recommend")) {
                c2 = 1;
            }
            c2 = 65535;
        } else {
            if (str.equals("all")) {
                c2 = 2;
            }
            c2 = 65535;
        }
        if (c2 == 0) {
            return HomeAttentionFragment.newInstance(true);
        }
        if (c2 == 1) {
            return HomeHotFragment.newInstance(true);
        }
        if (c2 != 2) {
            return null;
        }
        return LiveHomeFragment.newInstance();
    }

    public final String k(String str) {
        char c2;
        int hashCode = str.hashCode();
        if (hashCode == -353951458) {
            if (str.equals(ConstantUtils.ROUTER_TYPE_ATTENTION)) {
                c2 = 0;
            }
            c2 = 65535;
        } else if (hashCode != 96673) {
            if (hashCode == 989204668 && str.equals("recommend")) {
                c2 = 1;
            }
            c2 = 65535;
        } else {
            if (str.equals("all")) {
                c2 = 2;
            }
            c2 = 65535;
        }
        if (c2 == 0) {
            return getString(R$string.fq_home_attention);
        }
        if (c2 != 1) {
            return c2 != 2 ? "" : getString(R$string.fq_home_all);
        }
        return getString(R$string.fq_home_hot);
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public e.t.a.e.a z() {
        return null;
    }
}
