package com.blmvl.blvl.activity;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.support.annotation.NonNull;
import android.support.v7.widget.DividerItemDecoration;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.alibaba.fastjson.JSON;
import com.blmvl.blvl.adapter.SelectCountryCodeAdapter;
import com.blmvl.blvl.bean.CountryCodeBean;
import com.blmvl.blvl.view.indexbar.widget.IndexBar;
import com.blmvl.blvl.view.suspension.SuspensionDecoration;
import com.comod.baselib.list.BaseListViewAdapter;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import e.c.a.k.a0;
import e.c.a.k.v;
import e.f.a.d.m0;
import e.r.a.a.a.j;
import e.r.a.a.e.d;
import java.util.ArrayList;
import java.util.List;
import me.pzyhe.gdlrup.R;

/* loaded from: classes.dex */
public class SelectCountryCodeActivity extends AbsActivity implements d, BaseListViewAdapter.a<CountryCodeBean> {

    /* renamed from: b  reason: collision with root package name */
    public RecyclerView f457b;

    /* renamed from: c  reason: collision with root package name */
    public SelectCountryCodeAdapter f458c;

    /* renamed from: d  reason: collision with root package name */
    public IndexBar f459d;

    /* renamed from: e  reason: collision with root package name */
    public TextView f460e;

    /* renamed from: f  reason: collision with root package name */
    public SuspensionDecoration f461f;

    /* renamed from: g  reason: collision with root package name */
    public SmartRefreshLayout f462g;

    /* renamed from: h  reason: collision with root package name */
    public String f463h;

    /* loaded from: classes.dex */
    public class a extends e.c.a.i.a {
        public a() {
        }

        @Override // e.c.a.i.a
        public void onError() {
            super.onError();
            SelectCountryCodeActivity.this.f462g.d();
        }

        @Override // e.c.a.i.a
        public void onException(int i2, String str) {
            super.onException(i2, str);
            if (!TextUtils.isEmpty(str)) {
                m0.c(SelectCountryCodeActivity.this, str);
            }
            SelectCountryCodeActivity.this.f462g.d();
        }

        @Override // e.c.a.i.a
        public void onNetworkError() {
            super.onNetworkError();
            SelectCountryCodeActivity.this.f462g.d();
        }

        @Override // e.c.a.i.a
        public void onSuccess(String str, String str2, boolean z, boolean z2) {
            super.onSuccess(str, str2, z, z2);
            try {
                SelectCountryCodeActivity.this.f462g.d();
                if (!TextUtils.isEmpty(str)) {
                    List<CountryCodeBean> parseArray = JSON.parseArray(str, CountryCodeBean.class);
                    for (CountryCodeBean countryCodeBean : parseArray) {
                        if (String.valueOf(countryCodeBean.getValue()).equals(SelectCountryCodeActivity.this.f463h)) {
                            countryCodeBean.setSelected(true);
                        } else {
                            countryCodeBean.setSelected(false);
                        }
                    }
                    SelectCountryCodeActivity.this.f458c.refreshAddItems(parseArray);
                    SelectCountryCodeActivity.this.f459d.setmSourceDatas(SelectCountryCodeActivity.this.f458c.getItems()).invalidate();
                    SelectCountryCodeActivity.this.f461f.setmDatas(SelectCountryCodeActivity.this.f458c.getItems());
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    public final void G() {
        e.c.a.i.d.g(new a());
    }

    public final void N() {
        d(getResources().getString(R.string.select_country_code));
        c(getResources().getString(R.string.str_confirm));
        this.f463h = getIntent().getStringExtra("country_code");
        this.f457b = (RecyclerView) findViewById(R.id.recyclerView);
        this.f457b.setHasFixedSize(true);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this);
        this.f457b.setLayoutManager(linearLayoutManager);
        this.f458c = new SelectCountryCodeAdapter();
        this.f461f = new SuspensionDecoration(this, this.f458c.getItems());
        this.f457b.addItemDecoration(this.f461f);
        this.f457b.addItemDecoration(new DividerItemDecoration(this, 1));
        this.f457b.setAdapter(this.f458c);
        this.f460e = (TextView) findViewById(R.id.tvSideBarHint);
        this.f459d = (IndexBar) findViewById(R.id.indexBar);
        this.f459d.setmPressedShowTextView(this.f460e).setNeedRealIndex(true).setmLayoutManager(linearLayoutManager);
        this.f462g = (SmartRefreshLayout) findViewById(R.id.smartRefreshLayout);
        this.f462g.a(this);
        this.f462g.a(a0.b(this));
        this.f458c.setOnItemClickListener(this);
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    public void subTitleClick(View view) {
        super.subTitleClick(view);
        if (TextUtils.isEmpty(this.f463h)) {
            m0.c(this, getString(R.string.str_please_select_country_code));
            return;
        }
        Intent intent = new Intent();
        intent.putExtra("country_code", this.f463h);
        setResult(-1, intent);
        finish();
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    public int z() {
        return R.layout.activity_select_country_code;
    }

    @Override // e.r.a.a.e.d
    public void b(@NonNull j jVar) {
        G();
    }

    public static void a(Activity activity, String str, int i2) {
        Intent intent = new Intent(activity, SelectCountryCodeActivity.class);
        intent.putExtra("country_code", str);
        activity.startActivityForResult(intent, i2);
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    public void a(Bundle bundle) {
        N();
        this.f462g.a();
        v.a("BL_SELECT_COUNTRY_CODE_PAGE");
    }

    public void a(View view, CountryCodeBean countryCodeBean, int i2) {
        try {
            ArrayList arrayList = (ArrayList) this.f458c.getItems();
            if (!(arrayList == null || arrayList.isEmpty())) {
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    CountryCodeBean countryCodeBean2 = (CountryCodeBean) arrayList.get(i3);
                    if (i3 == i2) {
                        this.f463h = String.valueOf(countryCodeBean2.getValue());
                        countryCodeBean2.setSelected(true);
                    } else {
                        countryCodeBean2.setSelected(false);
                    }
                }
                this.f458c.notifyDataSetChanged();
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }
}
