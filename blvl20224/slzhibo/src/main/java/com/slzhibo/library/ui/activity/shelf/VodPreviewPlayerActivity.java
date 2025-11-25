package com.slzhibo.library.ui.activity.shelf;

import android.content.Intent;
import android.os.Bundle;
import android.support.v4.view.ViewPager;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.base.BaseActivity;
import com.slzhibo.library.model.HJProductContentEntity;
import com.slzhibo.library.ui.adapter.PreviewVideoAdapter;
import e.t.a.i.k0.m;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public class VodPreviewPlayerActivity extends BaseActivity implements ViewPager.OnPageChangeListener {
    public ViewPager n;
    public PreviewVideoAdapter o;
    public int p = -1;
    public TextView q;
    public List<HJProductContentEntity> r;
    public List<HJProductContentEntity> s;
    public int t;
    public boolean u;
    public int v;
    public boolean w;

    /* loaded from: classes2.dex */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            VodPreviewPlayerActivity.this.onBackPressed();
        }
    }

    /* loaded from: classes2.dex */
    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            VodPreviewPlayerActivity.this.q.setSelected(!VodPreviewPlayerActivity.this.q.isSelected());
            VodPreviewPlayerActivity vodPreviewPlayerActivity = VodPreviewPlayerActivity.this;
            HJProductContentEntity a2 = vodPreviewPlayerActivity.o.a(vodPreviewPlayerActivity.n.getCurrentItem());
            if (VodPreviewPlayerActivity.this.q.isSelected()) {
                VodPreviewPlayerActivity.this.r.add(a2);
                a2.selectStatus = 1;
                VodPreviewPlayerActivity.this.q.setText(String.valueOf(VodPreviewPlayerActivity.this.u ? VodPreviewPlayerActivity.this.v + VodPreviewPlayerActivity.this.r.indexOf(a2) + 1 : VodPreviewPlayerActivity.this.r.indexOf(a2) + 1));
                return;
            }
            a2.selectStatus = 0;
            VodPreviewPlayerActivity.this.r.remove(a2);
            VodPreviewPlayerActivity.this.q.setText("");
        }
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public int B() {
        return R$layout.fq_hj_activity_player_view;
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void G() {
        super.G();
        findViewById(R$id.app_video_finish).setOnClickListener(new a());
        this.q.setOnClickListener(new b());
    }

    public final void h0() {
        this.w = getIntent().getBooleanExtra("hide_index", false);
        this.n.addOnPageChangeListener(this);
        this.o = new PreviewVideoAdapter(getSupportFragmentManager(), null);
        this.n.setAdapter(this.o);
        this.s = m.g().c();
        this.u = getIntent().getBooleanExtra("APPEND_MODE", false);
        if (this.u) {
            this.r = new ArrayList();
            this.v = getIntent().getIntExtra("START_INDEX", 0);
        } else {
            i0();
        }
        this.o.a(this.s);
        this.o.notifyDataSetChanged();
        this.t = getIntent().getIntExtra("pos", 0);
        this.n.setCurrentItem(this.t);
    }

    public final void i0() {
        if (!this.w) {
            this.r = new ArrayList();
            for (HJProductContentEntity hJProductContentEntity : this.s) {
                if (hJProductContentEntity.isSelect()) {
                    this.r.add(hJProductContentEntity);
                }
            }
        }
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void initData() {
        super.initData();
        if (this.w) {
            this.q.setVisibility(8);
            return;
        }
        HJProductContentEntity a2 = this.o.a(this.t);
        if (this.r.contains(a2)) {
            this.q.setText(String.valueOf(this.r.indexOf(a2) + 1));
            this.q.setSelected(true);
            return;
        }
        this.q.setText("");
        this.q.setSelected(false);
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void initView(Bundle bundle) {
        this.n = (ViewPager) findViewById(R$id.vp);
        this.q = (TextView) findViewById(R$id.tv_index);
        h0();
    }

    @Override // android.support.v4.app.FragmentActivity, android.app.Activity
    public void onBackPressed() {
        if (!this.w) {
            m.g().d(this.r);
            Intent intent = new Intent();
            intent.putExtra("APPEND_MODE", this.u);
            setResult(-1, intent);
        }
        super.onBackPressed();
    }

    @Override // android.support.v4.view.ViewPager.OnPageChangeListener
    public void onPageScrollStateChanged(int i2) {
    }

    @Override // android.support.v4.view.ViewPager.OnPageChangeListener
    public void onPageScrolled(int i2, float f2, int i3) {
    }

    @Override // android.support.v4.view.ViewPager.OnPageChangeListener
    public void onPageSelected(int i2) {
        if (this.p == -1) {
            ((VodPlayerFragment) this.o.instantiateItem((ViewGroup) this.n, 0)).q();
            if (!this.w) {
                HJProductContentEntity a2 = this.o.a(i2);
                if (this.r.contains(a2)) {
                    this.q.setText(String.valueOf(this.u ? this.v + this.r.indexOf(a2) + 1 : this.r.indexOf(a2) + 1));
                    this.q.setSelected(true);
                } else {
                    this.q.setText("");
                    this.q.setSelected(false);
                }
            }
        }
        int i3 = this.p;
        if (!(i3 == -1 || i3 == i2)) {
            ((VodPlayerFragment) this.o.instantiateItem((ViewGroup) this.n, i3)).q();
            if (!this.w) {
                HJProductContentEntity a3 = this.o.a(i2);
                if (this.r.contains(a3)) {
                    this.q.setText(String.valueOf(this.u ? this.v + this.r.indexOf(a3) + 1 : this.r.indexOf(a3) + 1));
                    this.q.setSelected(true);
                } else {
                    this.q.setText("");
                    this.q.setSelected(false);
                }
            }
        }
        this.p = i2;
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public e.t.a.e.a z() {
        return null;
    }
}
