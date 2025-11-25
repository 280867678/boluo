package com.blmvl.blvl.activity;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.support.annotation.NonNull;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.widget.TextView;
import com.alibaba.fastjson.JSON;
import com.blmvl.blvl.adapter.IncomeDetailAdapter;
import com.blmvl.blvl.bean.VideoBean;
import com.blmvl.blvl.bean.VideoIncomeDetailBean;
import com.comod.baselib.view.CustomTextView;
import com.comod.baselib.view.MultipleStatusLayout;
import com.makeramen.roundedimageview.RoundedImageView;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import e.c.a.k.a0;
import e.c.a.k.n;
import e.c.a.k.s;
import e.c.a.k.v;
import e.f.a.d.m0;
import e.f.a.d.z;
import e.r.a.a.a.j;
import e.r.a.a.e.b;
import e.r.a.a.e.d;
import e.r.a.a.e.e;
import java.util.List;
import me.pzyhe.gdlrup.R;

/* loaded from: classes.dex */
public class IncomeDetailActivity extends AbsActivity implements d, e {

    /* renamed from: b  reason: collision with root package name */
    public RoundedImageView f324b;

    /* renamed from: c  reason: collision with root package name */
    public CustomTextView f325c;

    /* renamed from: d  reason: collision with root package name */
    public CustomTextView f326d;

    /* renamed from: e  reason: collision with root package name */
    public RecyclerView f327e;

    /* renamed from: f  reason: collision with root package name */
    public SmartRefreshLayout f328f;

    /* renamed from: g  reason: collision with root package name */
    public IncomeDetailAdapter f329g;

    /* renamed from: h  reason: collision with root package name */
    public VideoBean f330h;

    /* renamed from: i  reason: collision with root package name */
    public TextView f331i;
    public TextView j;
    public boolean k = false;
    public int l = 1;
    public boolean m = true;
    public MultipleStatusLayout n;

    /* loaded from: classes.dex */
    public class a extends e.c.a.i.a {
        public a() {
        }

        @Override // e.c.a.i.a
        public void onError() {
            super.onError();
            IncomeDetailActivity.this.G();
            if (IncomeDetailActivity.this.f329g.getItemCount() == 0) {
                IncomeDetailActivity.this.n.d();
            }
        }

        @Override // e.c.a.i.a
        public void onException(int i2, String str) {
            super.onException(i2, str);
            if (!TextUtils.isEmpty(str)) {
                m0.c(IncomeDetailActivity.this, str);
            }
            IncomeDetailActivity.this.G();
            if (IncomeDetailActivity.this.f329g.getItemCount() == 0) {
                IncomeDetailActivity.this.n.d();
            }
        }

        @Override // e.c.a.i.a
        public void onNetworkError() {
            super.onNetworkError();
            IncomeDetailActivity.this.G();
            if (IncomeDetailActivity.this.f329g.getItemCount() == 0) {
                IncomeDetailActivity.this.n.f();
            }
        }

        @Override // e.c.a.i.a
        public void onSuccess(String str, String str2, boolean z, boolean z2) {
            super.onSuccess(str, str2, z, z2);
            try {
                IncomeDetailActivity.this.G();
                if (!TextUtils.isEmpty(str)) {
                    List parseArray = JSON.parseArray(str, VideoIncomeDetailBean.class);
                    if (parseArray == null || parseArray.isEmpty()) {
                        IncomeDetailActivity.this.f328f.d(false);
                        IncomeDetailActivity.this.f328f.f(true);
                        IncomeDetailActivity.this.m = false;
                    } else {
                        if (IncomeDetailActivity.this.l == 1) {
                            IncomeDetailActivity.this.f329g.refreshAddItems(parseArray);
                        } else {
                            IncomeDetailActivity.this.f329g.addItems(parseArray);
                        }
                        IncomeDetailActivity.c(IncomeDetailActivity.this);
                    }
                }
                if (IncomeDetailActivity.this.f329g.getItemCount() == 0) {
                    IncomeDetailActivity.this.n.c();
                }
            } catch (Exception e2) {
                e2.printStackTrace();
                if (IncomeDetailActivity.this.f329g.getItemCount() == 0) {
                    IncomeDetailActivity.this.n.d();
                }
            }
        }
    }

    public static /* synthetic */ int c(IncomeDetailActivity incomeDetailActivity) {
        int i2 = incomeDetailActivity.l;
        incomeDetailActivity.l = i2 + 1;
        return i2;
    }

    public final void G() {
        this.k = false;
        this.f328f.d();
        this.f328f.b();
    }

    public final void N() {
        this.f324b = (RoundedImageView) findViewById(R.id.img_cover);
        this.f325c = (CustomTextView) findViewById(R.id.tv_play_num);
        this.f326d = (CustomTextView) findViewById(R.id.tv_video_duration);
        this.f331i = (TextView) findViewById(R.id.tv_total);
        this.j = (TextView) findViewById(R.id.tv_video_title);
        if (!TextUtils.isEmpty(this.f330h.getTitle())) {
            this.j.setText(this.f330h.getTitle());
        } else {
            this.j.setText("");
        }
        if (!TextUtils.isEmpty(this.f330h.getDuration_str())) {
            this.f326d.setText(this.f330h.getDuration_str());
        } else {
            this.f326d.setText("");
        }
        this.f331i.setText(String.format("%s%s", String.valueOf(this.f330h.getCoins() * this.f330h.getCount_pay()), "菠蘿幣"));
        this.f325c.setText(String.format("%s%s", z.a(this.f330h.getRating(), 1), getString(R.string.str_play_count_hint)));
        s.b(n.a(this.f330h.getCover_thumb_url()), this.f324b, (int) R.drawable.bg_cover_default_horizontal);
        this.f327e = (RecyclerView) findViewById(R.id.recyclerView);
        this.f328f = (SmartRefreshLayout) findViewById(R.id.smartRefreshLayout);
        this.f328f.a(a0.b(this));
        this.f328f.a(a0.a(this));
        this.f328f.a((d) this);
        this.f328f.a((b) this);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this);
        linearLayoutManager.setOrientation(1);
        this.f327e.setLayoutManager(linearLayoutManager);
        this.f329g = new IncomeDetailAdapter();
        this.f327e.setAdapter(this.f329g);
        this.f328f.a();
        this.n = (MultipleStatusLayout) findViewById(R.id.multipleStatusLayout);
    }

    public final void Q() {
        this.n.a();
        e.c.a.i.d.d(this.f330h.getId(), this.l, new a());
    }

    public final void R() {
        if (!this.k && this.m) {
            this.k = true;
            Q();
        }
    }

    public final void U() {
        if (!this.k) {
            this.k = true;
            this.l = 1;
            this.f328f.d(true);
            this.f328f.f(false);
            this.m = true;
            Q();
        }
    }

    @Override // com.blmvl.blvl.activity.AbsActivity, android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        e.c.a.i.d.b("getVideoIncomeDetail");
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    public int z() {
        return R.layout.activity_income_detail;
    }

    @Override // e.r.a.a.e.d
    public void b(@NonNull j jVar) {
        U();
    }

    public static void a(Context context, VideoBean videoBean) {
        Intent intent = new Intent(context, IncomeDetailActivity.class);
        intent.putExtra("key_video_data", videoBean);
        context.startActivity(intent);
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    public void a(Bundle bundle) {
        try {
            d(getString(R.string.str_income_detail));
            this.f330h = (VideoBean) getIntent().getParcelableExtra("key_video_data");
            if (this.f330h == null) {
                finish();
                return;
            }
            N();
            v.a("BL_VIDEO_INCOME_DETAIL_PAGE");
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @Override // e.r.a.a.e.b
    public void a(@NonNull j jVar) {
        R();
    }
}
