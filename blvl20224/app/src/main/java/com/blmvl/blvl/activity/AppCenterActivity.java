package com.blmvl.blvl.activity;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.support.annotation.NonNull;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import com.alibaba.fastjson.JSON;
import com.blmvl.blvl.adapter.AppCenterAdapter;
import com.blmvl.blvl.bean.AppCenterBean;
import com.blmvl.blvl.bean.AppCenterItemBean;
import com.blmvl.blvl.bean.AppCenterTitleBean;
import com.blmvl.blvl.bean.BannerDataBean;
import com.comod.baselib.view.MultipleStatusLayout;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import e.c.a.k.a0;
import e.c.a.k.v;
import e.f.a.d.m0;
import e.r.a.a.a.j;
import e.r.a.a.e.d;
import java.util.List;
import me.pzyhe.gdlrup.R;

/* loaded from: classes.dex */
public class AppCenterActivity extends AbsActivity implements d {

    /* renamed from: b  reason: collision with root package name */
    public RecyclerView f192b;

    /* renamed from: c  reason: collision with root package name */
    public SmartRefreshLayout f193c;

    /* renamed from: d  reason: collision with root package name */
    public AppCenterAdapter f194d;

    /* loaded from: classes.dex */
    public class a extends e.c.a.i.a {
        public a() {
        }

        @Override // e.c.a.i.a
        public void onError() {
            super.onError();
            AppCenterActivity.this.f193c.d();
        }

        @Override // e.c.a.i.a
        public void onException(int i2, String str) {
            super.onException(i2, str);
            AppCenterActivity.this.f193c.d();
            if (!TextUtils.isEmpty(str)) {
                m0.c(AppCenterActivity.this, str);
            }
        }

        @Override // e.c.a.i.a
        public void onNetworkError() {
            super.onNetworkError();
            AppCenterActivity.this.f193c.d();
        }

        @Override // e.c.a.i.a
        public void onSuccess(String str, String str2, boolean z, boolean z2) {
            super.onSuccess(str, str2, z, z2);
            try {
                AppCenterActivity.this.f193c.d();
                AppCenterActivity.this.f194d.clear();
                AppCenterBean appCenterBean = (AppCenterBean) JSON.parseObject(str, AppCenterBean.class);
                BannerDataBean bannerDataBean = new BannerDataBean();
                bannerDataBean.setViewRenderType(1);
                bannerDataBean.setAdBannerBeans(appCenterBean.getBanner());
                AppCenterActivity.this.f194d.addItem(bannerDataBean);
                AppCenterTitleBean appCenterTitleBean = new AppCenterTitleBean();
                appCenterTitleBean.setName(AppCenterActivity.this.getString(R.string.str_everyone_play));
                appCenterTitleBean.setViewRenderType(2);
                AppCenterActivity.this.f194d.addItem(appCenterTitleBean);
                List<AppCenterItemBean> apps = appCenterBean.getApps();
                for (AppCenterItemBean appCenterItemBean : apps) {
                    appCenterItemBean.setViewRenderType(3);
                }
                AppCenterActivity.this.f194d.addItems(apps);
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    public final void G() {
        this.f193c = (SmartRefreshLayout) findViewById(R.id.smartRefreshLayout);
        this.f193c.a(a0.b(this));
        this.f193c.a(this);
        MultipleStatusLayout multipleStatusLayout = (MultipleStatusLayout) findViewById(R.id.multipleStatusLayout);
        this.f192b = (RecyclerView) findViewById(R.id.recyclerView);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this);
        linearLayoutManager.setOrientation(1);
        this.f192b.setLayoutManager(linearLayoutManager);
        this.f194d = new AppCenterAdapter();
        this.f192b.setAdapter(this.f194d);
        this.f193c.a();
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    public int z() {
        return R.layout.activity_app_center;
    }

    public static void a(Context context) {
        context.startActivity(new Intent(context, AppCenterActivity.class));
    }

    @Override // e.r.a.a.e.d
    public void b(@NonNull j jVar) {
        e.c.a.i.d.b(new a());
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    public void a(Bundle bundle) {
        d(getString(R.string.str_app_center));
        G();
        v.a("BL_APP_CENTER_PAGE");
    }
}
