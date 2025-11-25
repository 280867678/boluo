package com.slzhibo.library.ui.view.widget.matisse.internal.ui;

import android.content.Intent;
import android.os.Bundle;
import android.support.annotation.Nullable;
import android.support.v4.view.ViewPager;
import android.support.v4.view.animation.FastOutSlowInInterpolator;
import android.support.v7.app.AppCompatActivity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.ui.view.widget.matisse.internal.entity.Item;
import com.slzhibo.library.ui.view.widget.matisse.internal.ui.adapter.PreviewPagerAdapter;
import com.slzhibo.library.ui.view.widget.matisse.internal.ui.widget.CheckRadioView;
import com.slzhibo.library.ui.view.widget.matisse.internal.ui.widget.CheckView;
import com.slzhibo.library.ui.view.widget.matisse.internal.ui.widget.IncapableDialog;
import e.t.a.h.f.k.w.e.a.c;
import e.t.a.h.f.k.w.e.d.d;
import e.t.a.h.f.k.w.e.d.e;

/* loaded from: classes2.dex */
public abstract class BasePreviewActivity extends AppCompatActivity implements View.OnClickListener, ViewPager.OnPageChangeListener, e.t.a.h.f.k.w.f.b {

    /* renamed from: c  reason: collision with root package name */
    public c f5364c;

    /* renamed from: d  reason: collision with root package name */
    public ViewPager f5365d;

    /* renamed from: e  reason: collision with root package name */
    public PreviewPagerAdapter f5366e;

    /* renamed from: f  reason: collision with root package name */
    public CheckView f5367f;

    /* renamed from: g  reason: collision with root package name */
    public TextView f5368g;

    /* renamed from: h  reason: collision with root package name */
    public TextView f5369h;

    /* renamed from: i  reason: collision with root package name */
    public TextView f5370i;
    public LinearLayout k;
    public CheckRadioView l;
    public boolean m;
    public FrameLayout n;
    public FrameLayout o;

    /* renamed from: b  reason: collision with root package name */
    public final e.t.a.h.f.k.w.e.b.a f5363b = new e.t.a.h.f.k.w.e.b.a(this);
    public int j = -1;
    public boolean p = false;

    /* loaded from: classes2.dex */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            BasePreviewActivity basePreviewActivity = BasePreviewActivity.this;
            Item a2 = basePreviewActivity.f5366e.a(basePreviewActivity.f5365d.getCurrentItem());
            if (BasePreviewActivity.this.f5363b.d(a2)) {
                BasePreviewActivity.this.f5363b.e(a2);
                BasePreviewActivity basePreviewActivity2 = BasePreviewActivity.this;
                if (basePreviewActivity2.f5364c.f13643f) {
                    basePreviewActivity2.f5367f.setCheckedNum(Integer.MIN_VALUE);
                } else {
                    basePreviewActivity2.f5367f.setChecked(false);
                }
            } else if (BasePreviewActivity.this.a(a2)) {
                BasePreviewActivity.this.f5363b.a(a2);
                BasePreviewActivity basePreviewActivity3 = BasePreviewActivity.this;
                if (basePreviewActivity3.f5364c.f13643f) {
                    basePreviewActivity3.f5367f.setCheckedNum(basePreviewActivity3.f5363b.b(a2));
                } else {
                    basePreviewActivity3.f5367f.setChecked(true);
                }
            }
            BasePreviewActivity.this.B();
            BasePreviewActivity basePreviewActivity4 = BasePreviewActivity.this;
            e.t.a.h.f.k.w.f.c cVar = basePreviewActivity4.f5364c.r;
            if (cVar != null) {
                cVar.a(basePreviewActivity4.f5363b.c(), BasePreviewActivity.this.f5363b.b());
            }
        }
    }

    /* loaded from: classes2.dex */
    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int z = BasePreviewActivity.this.z();
            if (z > 0) {
                IncapableDialog.a("", BasePreviewActivity.this.getString(R$string.fq_matisse_error_over_original_count, new Object[]{Integer.valueOf(z), Integer.valueOf(BasePreviewActivity.this.f5364c.u)})).show(BasePreviewActivity.this.getSupportFragmentManager(), IncapableDialog.class.getName());
                return;
            }
            BasePreviewActivity basePreviewActivity = BasePreviewActivity.this;
            basePreviewActivity.m = true ^ basePreviewActivity.m;
            basePreviewActivity.l.setChecked(BasePreviewActivity.this.m);
            BasePreviewActivity basePreviewActivity2 = BasePreviewActivity.this;
            if (!basePreviewActivity2.m) {
                basePreviewActivity2.l.setColor(-1);
            }
            BasePreviewActivity basePreviewActivity3 = BasePreviewActivity.this;
            e.t.a.h.f.k.w.f.a aVar = basePreviewActivity3.f5364c.v;
            if (aVar != null) {
                aVar.a(basePreviewActivity3.m);
            }
        }
    }

    public final void B() {
        int d2 = this.f5363b.d();
        if (d2 == 0) {
            this.f5369h.setText(R$string.fq_matisse_button_sure_default);
            this.f5369h.setEnabled(false);
        } else if (d2 != 1 || !this.f5364c.e()) {
            this.f5369h.setEnabled(true);
            this.f5369h.setText(getString(R$string.fq_matisse_button_sure, new Object[]{Integer.valueOf(d2)}));
        } else {
            this.f5369h.setText(R$string.fq_matisse_button_sure_default);
            this.f5369h.setEnabled(true);
        }
        if (this.f5364c.s) {
            this.k.setVisibility(0);
            C();
            return;
        }
        this.k.setVisibility(8);
    }

    public final void C() {
        this.l.setChecked(this.m);
        if (!this.m) {
            this.l.setColor(-1);
        }
        if (z() > 0 && this.m) {
            IncapableDialog.a("", getString(R$string.fq_matisse_error_over_original_size, new Object[]{Integer.valueOf(this.f5364c.u)})).show(getSupportFragmentManager(), IncapableDialog.class.getName());
            this.l.setChecked(false);
            this.l.setColor(-1);
            this.m = false;
        }
    }

    public void f(boolean z) {
        Intent intent = new Intent();
        intent.putExtra("extra_result_bundle", this.f5363b.f());
        intent.putExtra("extra_result_apply", z);
        intent.putExtra("extra_result_original_enable", this.m);
        setResult(-1, intent);
    }

    @Override // android.support.v4.app.FragmentActivity, android.app.Activity
    public void onBackPressed() {
        f(false);
        super.onBackPressed();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == R$id.button_back) {
            onBackPressed();
        } else if (view.getId() == R$id.button_apply) {
            f(true);
            finish();
        }
    }

    @Override // android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity, android.support.v4.app.SupportActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        setTheme(c.g().f13641d);
        super.onCreate(bundle);
        if (!c.g().q) {
            setResult(0);
            finish();
            return;
        }
        setContentView(R$layout.fq_matisse_activity_media_preview);
        if (e.b()) {
            getWindow().addFlags(67108864);
        }
        this.f5364c = c.g();
        if (this.f5364c.a()) {
            setRequestedOrientation(this.f5364c.f13642e);
        }
        if (bundle == null) {
            this.f5363b.a(getIntent().getBundleExtra("extra_default_bundle"));
            this.m = getIntent().getBooleanExtra("extra_result_original_enable", false);
        } else {
            this.f5363b.a(bundle);
            this.m = bundle.getBoolean("checkState");
        }
        this.f5368g = (TextView) findViewById(R$id.button_back);
        this.f5369h = (TextView) findViewById(R$id.button_apply);
        this.f5370i = (TextView) findViewById(R$id.size);
        this.f5368g.setOnClickListener(this);
        this.f5369h.setOnClickListener(this);
        this.f5365d = (ViewPager) findViewById(R$id.pager);
        this.f5365d.addOnPageChangeListener(this);
        this.f5366e = new PreviewPagerAdapter(getSupportFragmentManager(), null);
        this.f5365d.setAdapter(this.f5366e);
        this.f5367f = (CheckView) findViewById(R$id.check_view);
        this.f5367f.setCountable(this.f5364c.f13643f);
        this.n = (FrameLayout) findViewById(R$id.bottom_toolbar);
        this.o = (FrameLayout) findViewById(R$id.top_toolbar);
        this.f5367f.setOnClickListener(new a());
        this.k = (LinearLayout) findViewById(R$id.originalLayout);
        this.l = (CheckRadioView) findViewById(R$id.original);
        this.k.setOnClickListener(new b());
        B();
    }

    @Override // android.support.v4.view.ViewPager.OnPageChangeListener
    public void onPageScrollStateChanged(int i2) {
    }

    @Override // android.support.v4.view.ViewPager.OnPageChangeListener
    public void onPageScrolled(int i2, float f2, int i3) {
    }

    @Override // android.support.v4.view.ViewPager.OnPageChangeListener
    public void onPageSelected(int i2) {
        PreviewPagerAdapter previewPagerAdapter = (PreviewPagerAdapter) this.f5365d.getAdapter();
        int i3 = this.j;
        if (!(i3 == -1 || i3 == i2)) {
            ((PreviewItemFragment) previewPagerAdapter.instantiateItem((ViewGroup) this.f5365d, i3)).q();
            Item a2 = previewPagerAdapter.a(i2);
            if (this.f5364c.f13643f) {
                int b2 = this.f5363b.b(a2);
                this.f5367f.setCheckedNum(b2);
                if (b2 > 0) {
                    this.f5367f.setEnabled(true);
                } else {
                    this.f5367f.setEnabled(true ^ this.f5363b.g());
                }
            } else {
                boolean d2 = this.f5363b.d(a2);
                this.f5367f.setChecked(d2);
                if (d2) {
                    this.f5367f.setEnabled(true);
                } else {
                    this.f5367f.setEnabled(true ^ this.f5363b.g());
                }
            }
            b(a2);
        }
        this.j = i2;
    }

    @Override // android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity, android.support.v4.app.SupportActivity, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        this.f5363b.b(bundle);
        bundle.putBoolean("checkState", this.m);
        super.onSaveInstanceState(bundle);
    }

    public final int z() {
        int d2 = this.f5363b.d();
        int i2 = 0;
        for (int i3 = 0; i3 < d2; i3++) {
            Item item = this.f5363b.a().get(i3);
            if (item.q() && d.a(item.f5344e) > this.f5364c.u) {
                i2++;
            }
        }
        return i2;
    }

    public void b(Item item) {
        if (item.p()) {
            this.f5370i.setVisibility(0);
            TextView textView = this.f5370i;
            textView.setText(d.a(item.f5344e) + "M");
        } else {
            this.f5370i.setVisibility(8);
        }
        if (item.r()) {
            this.k.setVisibility(8);
        } else if (this.f5364c.s) {
            this.k.setVisibility(0);
        }
    }

    @Override // e.t.a.h.f.k.w.f.b
    public void c() {
        if (this.f5364c.t) {
            if (this.p) {
                this.o.animate().setInterpolator(new FastOutSlowInInterpolator()).translationYBy(this.o.getMeasuredHeight()).start();
                this.n.animate().translationYBy(-this.n.getMeasuredHeight()).setInterpolator(new FastOutSlowInInterpolator()).start();
            } else {
                this.o.animate().setInterpolator(new FastOutSlowInInterpolator()).translationYBy(-this.o.getMeasuredHeight()).start();
                this.n.animate().setInterpolator(new FastOutSlowInInterpolator()).translationYBy(this.n.getMeasuredHeight()).start();
            }
            this.p = !this.p;
        }
    }

    public final boolean a(Item item) {
        e.t.a.h.f.k.w.e.a.b c2 = this.f5363b.c(item);
        e.t.a.h.f.k.w.e.a.b.a(this, c2);
        return c2 == null;
    }
}
