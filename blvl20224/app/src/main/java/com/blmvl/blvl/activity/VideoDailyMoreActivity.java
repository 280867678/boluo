package com.blmvl.blvl.activity;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.alibaba.fastjson.JSON;
import com.blmvl.blvl.activity.VideoDailyMoreActivity;
import com.blmvl.blvl.bean.VideoBean;
import com.blmvl.blvl.bean.VideoDailyMoreBean;
import com.blmvl.blvl.bean.VideoDailyMoreInfoBean;
import com.comod.baselib.list.BaseListViewAdapter;
import com.lzy.okgo.model.HttpParams;
import com.lzy.okgo.model.Progress;
import e.c.a.e.b2;
import e.c.a.e.m2;
import e.c.a.e.n2;
import e.c.a.f.b0;
import e.c.a.k.v;
import e.c.a.k.z;
import e.f.a.b.d;
import e.f.a.d.a0;
import e.f.a.d.k;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import me.pzyhe.gdlrup.R;

/* loaded from: classes.dex */
public class VideoDailyMoreActivity extends AbsActivity implements View.OnClickListener {

    /* renamed from: b  reason: collision with root package name */
    public ImageView f581b;

    /* renamed from: c  reason: collision with root package name */
    public TextView f582c;

    /* renamed from: d  reason: collision with root package name */
    public TextView f583d;

    /* renamed from: e  reason: collision with root package name */
    public FrameLayout f584e;

    /* renamed from: f  reason: collision with root package name */
    public String f585f;

    /* renamed from: g  reason: collision with root package name */
    public z f586g;

    /* renamed from: h  reason: collision with root package name */
    public boolean f587h = true;

    public final void G() {
        try {
            this.f581b = (ImageView) findViewById(R.id.img_back);
            this.f581b.setOnClickListener(this);
            this.f582c = (TextView) findViewById(R.id.tv_title);
            ImageView imageView = (ImageView) findViewById(R.id.img_calendar);
            this.f583d = (TextView) findViewById(R.id.tv_date);
            this.f584e = (FrameLayout) findViewById(R.id.layout_calendar);
            this.f584e.setOnClickListener(this);
            this.f582c.setText(getString(R.string.str_daily_recommend));
            this.f586g = new a(this, this);
            v.a("BL_DAILY_VIDEO_MORE_PAGE");
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public /* synthetic */ void h(String str) {
        if (k.a(str)) {
            str = k.a();
        }
        this.f585f = str;
        this.f587h = false;
        if (a0.a(this.f586g)) {
            this.f586g.c(1);
            this.f586g.a(false);
            this.f586g.A();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == R.id.img_back) {
            finish();
        } else if (view.getId() == R.id.layout_calendar) {
            try {
                b0 b0Var = new b0(this);
                b0Var.setOnPickerListener(new b0.a() { // from class: e.c.a.c.c2
                    @Override // e.c.a.f.b0.a
                    public final void a(String str) {
                        VideoDailyMoreActivity.this.h(str);
                    }
                });
                b0Var.show();
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    @Override // com.blmvl.blvl.activity.AbsActivity, android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        if (a0.a(this.f586g)) {
            this.f586g.C();
        }
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    public int z() {
        return R.layout.activity_video_daily_more;
    }

    public static void a(Context context) {
        context.startActivity(new Intent(context, VideoDailyMoreActivity.class));
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    public void a(Bundle bundle) {
        G();
    }

    /* loaded from: classes.dex */
    public class a extends z {
        public a(Context context, Activity activity) {
            super(context, activity);
        }

        @Override // e.c.a.k.z
        public void D() {
            VideoDailyMoreActivity.this.f585f = "";
            VideoDailyMoreActivity.this.f587h = true;
        }

        @Override // e.c.a.k.z
        public List<BaseListViewAdapter.c> a(String str) {
            VideoDailyMoreBean videoDailyMoreBean = (VideoDailyMoreBean) JSON.parseObject(str, VideoDailyMoreBean.class);
            ArrayList arrayList = new ArrayList();
            if (videoDailyMoreBean != null) {
                if (j() == 1 && a0.a(videoDailyMoreBean.getInfo()) && !TextUtils.isEmpty(videoDailyMoreBean.getInfo().getDay())) {
                    try {
                        Date parse = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).parse(videoDailyMoreBean.getInfo().getDay());
                        if (a0.a(parse)) {
                            VideoDailyMoreActivity.this.f583d.setText(new SimpleDateFormat("dd", Locale.getDefault()).format(parse));
                            if (VideoDailyMoreActivity.this.f587h) {
                                VideoDailyMoreActivity.this.f582c.setText(VideoDailyMoreActivity.this.getString(R.string.str_daily_recommend));
                            } else {
                                VideoDailyMoreActivity.this.f582c.setText(String.format("%s推荐", new SimpleDateFormat("MM月dd日", Locale.getDefault()).format(parse)));
                            }
                        }
                    } catch (ParseException e2) {
                        e2.printStackTrace();
                    }
                }
                if (e.f.a.d.v.b(videoDailyMoreBean.getList())) {
                    if (VideoDailyMoreActivity.this.f587h && a0.a(videoDailyMoreBean.getInfo())) {
                        VideoDailyMoreInfoBean info = videoDailyMoreBean.getInfo();
                        info.setViewRenderType(1);
                        arrayList.add(info);
                    }
                    List<VideoBean> list = videoDailyMoreBean.getList();
                    for (VideoBean videoBean : list) {
                        videoBean.setViewRenderType(2);
                    }
                    arrayList.addAll(list);
                }
            }
            return arrayList;
        }

        @Override // e.c.a.k.z
        public d b(int i2) {
            if (i2 == 1) {
                return new n2();
            }
            if (i2 == 3) {
                return new m2();
            }
            return new b2();
        }

        @Override // e.c.a.k.z
        public String b() {
            return "/api/dailyvideo/list";
        }

        @Override // e.c.a.k.z
        public int c() {
            return R.layout.layout_list_big_cover_view_default;
        }

        @Override // e.c.a.k.z
        public String p() {
            return "getVideoDailyMore";
        }

        @Override // e.c.a.k.z
        public boolean v() {
            return VideoDailyMoreActivity.this.f587h;
        }

        @Override // e.c.a.k.z
        public void a(HttpParams httpParams) {
            httpParams.put(Progress.DATE, VideoDailyMoreActivity.this.f585f, new boolean[0]);
        }
    }
}
