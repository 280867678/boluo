package com.blmvl.blvl.activity;

import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.support.annotation.NonNull;
import android.support.v4.app.NotificationCompat;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.blmvl.blvl.activity.CustomerServiceActivity;
import com.blmvl.blvl.adapter.FeedbackListAdapter;
import com.blmvl.blvl.bean.FeedbackInfoBean;
import com.luck.picture.lib.PictureSelector;
import com.luck.picture.lib.config.PictureMimeType;
import com.lzy.okgo.OkGo;
import com.lzy.okgo.callback.StringCallback;
import com.lzy.okgo.model.Response;
import com.lzy.okgo.request.PostRequest;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import e.c.a.k.a0;
import e.c.a.k.e0;
import e.c.a.k.n;
import e.c.a.k.p;
import e.c.a.k.v;
import e.f.a.d.c0;
import e.f.a.d.m0;
import e.f.a.d.s;
import e.k.a.g;
import e.r.a.a.a.j;
import e.r.a.a.e.d;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import me.pzyhe.gdlrup.R;

/* loaded from: classes.dex */
public class CustomerServiceActivity extends AbsActivity implements d {

    /* renamed from: b  reason: collision with root package name */
    public RecyclerView f253b;

    /* renamed from: c  reason: collision with root package name */
    public SmartRefreshLayout f254c;

    /* renamed from: d  reason: collision with root package name */
    public ImageView f255d;

    /* renamed from: e  reason: collision with root package name */
    public EditText f256e;

    /* renamed from: f  reason: collision with root package name */
    public ImageView f257f;

    /* renamed from: g  reason: collision with root package name */
    public c0 f258g;

    /* renamed from: h  reason: collision with root package name */
    public Dialog f259h;

    /* renamed from: i  reason: collision with root package name */
    public FeedbackListAdapter f260i;
    public boolean j = false;
    public int k = 1;
    public int l = 0;
    public final Runnable m = new Runnable() { // from class: e.c.a.c.q2
        @Override // java.lang.Runnable
        public final void run() {
            CustomerServiceActivity.this.V();
        }
    };

    /* loaded from: classes.dex */
    public class a extends StringCallback {
        public a() {
        }

        @Override // com.lzy.okgo.callback.AbsCallback, com.lzy.okgo.callback.Callback
        public void onError(Response<String> response) {
            super.onError(response);
            CustomerServiceActivity.this.c0();
        }

        @Override // com.lzy.okgo.callback.Callback
        public void onSuccess(Response<String> response) {
            try {
                JSONObject parseObject = JSON.parseObject(response.body());
                if (parseObject == null || !parseObject.containsKey("code") || parseObject.getInteger("code").intValue() != 1) {
                    CustomerServiceActivity.this.c0();
                } else {
                    String string = parseObject.getString(NotificationCompat.CATEGORY_MESSAGE);
                    if (!TextUtils.isEmpty(string)) {
                        CustomerServiceActivity.this.h(string);
                    } else {
                        CustomerServiceActivity.this.c0();
                    }
                }
            } catch (Exception unused) {
                CustomerServiceActivity.this.c0();
            }
        }
    }

    /* loaded from: classes.dex */
    public class b extends e.c.a.i.a {
        public b() {
        }

        @Override // e.c.a.i.a
        public void onError() {
            super.onError();
            p.a(CustomerServiceActivity.this.f259h);
        }

        @Override // e.c.a.i.a
        public void onException(int i2, String str) {
            super.onException(i2, str);
            if (!TextUtils.isEmpty(str)) {
                m0.c(CustomerServiceActivity.this, str);
            }
            p.a(CustomerServiceActivity.this.f259h);
        }

        @Override // e.c.a.i.a
        public void onNetworkError() {
            super.onNetworkError();
            p.a(CustomerServiceActivity.this.f259h);
        }

        @Override // e.c.a.i.a
        public void onSuccess(String str, String str2, boolean z, boolean z2) {
            super.onSuccess(str, str2, z, z2);
            try {
                p.a(CustomerServiceActivity.this.f259h);
                if (!TextUtils.isEmpty(str)) {
                    JSONObject parseObject = JSON.parseObject(str);
                    if (parseObject != null) {
                        String string = parseObject.getString(NotificationCompat.CATEGORY_MESSAGE);
                        if (!TextUtils.isEmpty(string)) {
                            m0.c(CustomerServiceActivity.this, string);
                        } else {
                            m0.c(CustomerServiceActivity.this, CustomerServiceActivity.this.getString(R.string.str_feedback_success));
                        }
                    } else {
                        m0.c(CustomerServiceActivity.this, CustomerServiceActivity.this.getString(R.string.str_feedback_success));
                    }
                } else {
                    m0.c(CustomerServiceActivity.this, CustomerServiceActivity.this.getString(R.string.str_feedback_success));
                }
                CustomerServiceActivity.this.f256e.setText("");
                CustomerServiceActivity.this.U();
            } catch (Exception e2) {
                e2.printStackTrace();
                CustomerServiceActivity.this.f256e.setText("");
            }
        }
    }

    /* loaded from: classes.dex */
    public class c extends e.c.a.i.a {
        public c() {
        }

        @Override // e.c.a.i.a
        public void onError() {
            super.onError();
            CustomerServiceActivity.this.G();
        }

        @Override // e.c.a.i.a
        public void onException(int i2, String str) {
            super.onException(i2, str);
            if (!TextUtils.isEmpty(str)) {
                m0.c(CustomerServiceActivity.this, str);
            }
            CustomerServiceActivity.this.G();
        }

        @Override // e.c.a.i.a
        public void onNetworkError() {
            super.onNetworkError();
            CustomerServiceActivity.this.G();
        }

        @Override // e.c.a.i.a
        public void onSuccess(String str, String str2, boolean z, boolean z2) {
            super.onSuccess(str, str2, z, z2);
            try {
                CustomerServiceActivity.this.G();
                List<FeedbackInfoBean> parseArray = JSON.parseArray(str, FeedbackInfoBean.class);
                ArrayList arrayList = new ArrayList();
                if (parseArray != null && !parseArray.isEmpty()) {
                    for (FeedbackInfoBean feedbackInfoBean : parseArray) {
                        if (!TextUtils.isEmpty(feedbackInfoBean.getContent())) {
                            FeedbackInfoBean feedbackInfoBean2 = new FeedbackInfoBean();
                            feedbackInfoBean2.setAddtime_str(feedbackInfoBean.getAddtime_str());
                            feedbackInfoBean2.setContent(feedbackInfoBean.getContent());
                            feedbackInfoBean2.setCreated_at_str(feedbackInfoBean.getCreated_at_str());
                            feedbackInfoBean2.setId(feedbackInfoBean.getId());
                            feedbackInfoBean2.setReply_content(feedbackInfoBean.getReply_content());
                            feedbackInfoBean2.setStatus(feedbackInfoBean.getStatus());
                            feedbackInfoBean2.setThumb_full(feedbackInfoBean.getThumb_full());
                            feedbackInfoBean2.setUptime_str(feedbackInfoBean.getUptime_str());
                            feedbackInfoBean2.setViewRenderType(2);
                            arrayList.add(feedbackInfoBean2);
                        }
                        if (!TextUtils.isEmpty(feedbackInfoBean.getThumb_full())) {
                            FeedbackInfoBean feedbackInfoBean3 = new FeedbackInfoBean();
                            feedbackInfoBean3.setAddtime_str(feedbackInfoBean.getAddtime_str());
                            feedbackInfoBean3.setContent(feedbackInfoBean.getContent());
                            feedbackInfoBean3.setCreated_at_str(feedbackInfoBean.getCreated_at_str());
                            feedbackInfoBean3.setId(feedbackInfoBean.getId());
                            feedbackInfoBean3.setReply_content(feedbackInfoBean.getReply_content());
                            feedbackInfoBean3.setStatus(feedbackInfoBean.getStatus());
                            feedbackInfoBean3.setThumb_full(feedbackInfoBean.getThumb_full());
                            feedbackInfoBean3.setUptime_str(feedbackInfoBean.getUptime_str());
                            feedbackInfoBean3.setViewRenderType(3);
                            arrayList.add(feedbackInfoBean3);
                        }
                        if (!TextUtils.isEmpty(feedbackInfoBean.getReply_content())) {
                            FeedbackInfoBean feedbackInfoBean4 = new FeedbackInfoBean();
                            feedbackInfoBean4.setAddtime_str(feedbackInfoBean.getAddtime_str());
                            feedbackInfoBean4.setContent(feedbackInfoBean.getContent());
                            feedbackInfoBean4.setCreated_at_str(feedbackInfoBean.getCreated_at_str());
                            feedbackInfoBean4.setId(feedbackInfoBean.getId());
                            feedbackInfoBean4.setReply_content(feedbackInfoBean.getReply_content());
                            feedbackInfoBean4.setStatus(feedbackInfoBean.getStatus());
                            feedbackInfoBean4.setThumb_full(feedbackInfoBean.getThumb_full());
                            feedbackInfoBean4.setUptime_str(feedbackInfoBean.getUptime_str());
                            feedbackInfoBean4.setViewRenderType(1);
                            arrayList.add(feedbackInfoBean4);
                        }
                    }
                }
                if (!arrayList.isEmpty()) {
                    if (CustomerServiceActivity.this.k == 1) {
                        CustomerServiceActivity.this.f260i.refreshAddItems(arrayList);
                    } else {
                        CustomerServiceActivity.this.f260i.addItems(0, arrayList);
                    }
                    CustomerServiceActivity.g(CustomerServiceActivity.this);
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    public static /* synthetic */ int g(CustomerServiceActivity customerServiceActivity) {
        int i2 = customerServiceActivity.k;
        customerServiceActivity.k = i2 + 1;
        return i2;
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    public void B() {
        g b2 = g.b(this);
        b2.D();
        b2.g(R.color.white);
        b2.c(true);
        b2.c(R.color.white);
        b2.w();
    }

    public final void G() {
        this.j = false;
        this.f254c.d();
    }

    public final void N() {
        this.f258g = new c0(this);
        this.f253b = (RecyclerView) findViewById(R.id.recyclerView);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this);
        linearLayoutManager.setOrientation(1);
        this.f253b.setLayoutManager(linearLayoutManager);
        this.f254c = (SmartRefreshLayout) findViewById(R.id.smartRefreshLayout);
        this.f254c.a(a0.b(this));
        this.f254c.a(this);
        this.f260i = new FeedbackListAdapter();
        this.f253b.setAdapter(this.f260i);
        this.f255d = (ImageView) findViewById(R.id.img_select);
        this.f255d.setOnClickListener(new View.OnClickListener() { // from class: e.c.a.c.m
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CustomerServiceActivity.this.a(view);
            }
        });
        this.f256e = (EditText) findViewById(R.id.et_content);
        this.f257f = (ImageView) findViewById(R.id.img_send);
        this.f257f.setOnClickListener(new View.OnClickListener() { // from class: e.c.a.c.l
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CustomerServiceActivity.this.b(view);
            }
        });
        this.f259h = p.a(this, n.a((int) R.string.str_submitting));
        U();
    }

    public final void Q() {
        e.c.a.i.d.a(this.k, this.l, new c());
    }

    public final void R() {
        if (!this.j) {
            this.j = true;
            Q();
        }
    }

    public final void U() {
        if (!this.j) {
            this.j = true;
            this.k = 1;
            Q();
        }
    }

    public final void V() {
        try {
            PictureSelector.create(this).openGallery(PictureMimeType.ofImage()).theme(2131821110).maxSelectNum(1).minSelectNum(1).imageSpanCount(4).selectionMode(1).previewImage(true).previewVideo(true).enablePreviewAudio(true).isCamera(true).isZoomAnim(true).enableCrop(true).compress(true).synOrAsy(true).isGif(false).freeStyleCropEnabled(true).circleDimmedLayer(false).showCropFrame(false).showCropGrid(false).minimumCompressSize(100).forResult(188);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public final void a0() {
        this.f258g.a(new String[]{"android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.CAMERA", "android.permission.READ_PHONE_STATE"}, this.m);
    }

    public final void b0() {
        String trim = this.f256e.getText().toString().trim();
        if (TextUtils.isEmpty(trim) || trim.length() < 5) {
            m0.c(this, n.a((int) R.string.str_customer_service_content_empty_hint));
        } else {
            b("", trim);
        }
    }

    public final void c0() {
        p.a(this.f259h);
        m0.c(this, getString(R.string.str_upload_img_fail));
    }

    @Override // android.support.v4.app.FragmentActivity, android.app.Activity
    public void onActivityResult(int i2, int i3, Intent intent) {
        super.onActivityResult(i2, i3, intent);
        if (i3 == -1 && i2 == 188) {
            try {
                String cutPath = PictureSelector.obtainMultipleResult(intent).get(0).getCutPath();
                if (!TextUtils.isEmpty(cutPath)) {
                    a(new File(cutPath));
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    @Override // com.blmvl.blvl.activity.AbsActivity, android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        e.c.a.i.d.b("onlineFeedbackList");
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    public int z() {
        return R.layout.activity_customer_service;
    }

    public /* synthetic */ void b(View view) {
        b0();
    }

    public final void h(String str) {
        b(str, "");
    }

    public static void a(Context context, int i2) {
        Bundle bundle = new Bundle();
        bundle.putInt("type", i2);
        s.a(context, CustomerServiceActivity.class, bundle);
    }

    public final void b(String str, String str2) {
        p.a(this, this.f259h);
        e.c.a.i.d.b(str, str2, this.l, new b());
    }

    @Override // e.r.a.a.e.d
    public void b(@NonNull j jVar) {
        R();
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    public void a(Bundle bundle) {
        d("菠蘿客服");
        this.l = getIntent().getExtras().getInt("type", 0);
        N();
        v.a("BL_CUSTOMER_SERVICE_PAGE");
    }

    public /* synthetic */ void a(View view) {
        a0();
    }

    public final void a(File file) {
        String b2 = e0.b();
        p.a(this, this.f259h);
        ((PostRequest) OkGo.post(b2).params(e0.b(file))).execute(new a());
    }
}
