package com.blmvl.blvl.activity;

import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.support.v4.app.NotificationCompat;
import android.support.v7.widget.GridLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.text.Editable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.blmvl.blvl.activity.CreateVideoCollectActivity;
import com.blmvl.blvl.adapter.CreateVideoCollectAdapter;
import com.blmvl.blvl.bean.CollectConfigBean;
import com.blmvl.blvl.bean.UserBean;
import com.blmvl.blvl.bean.VideoBean;
import com.blmvl.blvl.bean.VideoCollectInfoBean;
import com.blmvl.blvl.event.CreateVideoCollectSuccessEvent;
import com.comod.baselib.list.BaseListViewAdapter;
import com.comod.baselib.util.GridSpacingItemDecoration;
import com.comod.baselib.view.CustomTextView;
import com.luck.picture.lib.PictureSelector;
import com.luck.picture.lib.config.PictureMimeType;
import com.lzy.okgo.OkGo;
import com.lzy.okgo.callback.StringCallback;
import com.lzy.okgo.model.Response;
import com.lzy.okgo.request.PostRequest;
import com.makeramen.roundedimageview.RoundedImageView;
import e.c.a.f.q0;
import e.c.a.k.b0;
import e.c.a.k.e0;
import e.c.a.k.p;
import e.c.a.k.s;
import e.f.a.d.c0;
import e.f.a.d.m0;
import e.f.a.d.n;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import me.pzyhe.gdlrup.R;

/* loaded from: classes.dex */
public class CreateVideoCollectActivity extends AbsActivity implements View.OnClickListener, TextWatcher, BaseListViewAdapter.a<BaseListViewAdapter.c> {

    /* renamed from: b  reason: collision with root package name */
    public TextView f241b;

    /* renamed from: c  reason: collision with root package name */
    public EditText f242c;

    /* renamed from: d  reason: collision with root package name */
    public RoundedImageView f243d;

    /* renamed from: e  reason: collision with root package name */
    public ImageView f244e;

    /* renamed from: f  reason: collision with root package name */
    public TextView f245f;

    /* renamed from: g  reason: collision with root package name */
    public LinearLayout f246g;

    /* renamed from: h  reason: collision with root package name */
    public CustomTextView f247h;

    /* renamed from: i  reason: collision with root package name */
    public EditText f248i;
    public TextView j;
    public RecyclerView k;
    public c0 l;
    public String m;
    public CreateVideoCollectAdapter n;
    public String o;
    public String p;
    public String q;
    public Dialog s;
    public int r = 0;
    public Runnable t = new Runnable() { // from class: e.c.a.c.q1
        @Override // java.lang.Runnable
        public final void run() {
            CreateVideoCollectActivity.this.U();
        }
    };

    /* loaded from: classes.dex */
    public class a extends e.c.a.h.a<UserBean> {
        public a() {
        }

        public void a(UserBean userBean) {
            CreateVideoCollectActivity.this.a(userBean);
        }
    }

    /* loaded from: classes.dex */
    public class b implements p.b {
        public b() {
        }

        @Override // e.c.a.k.p.d
        public void a(Dialog dialog, String str) {
            CreateVideoCollectActivity.this.a0();
        }

        @Override // e.c.a.k.p.b
        public void b() {
        }
    }

    /* loaded from: classes.dex */
    public class c extends StringCallback {
        public c() {
        }

        @Override // com.lzy.okgo.callback.AbsCallback, com.lzy.okgo.callback.Callback
        public void onError(Response<String> response) {
            super.onError(response);
            CreateVideoCollectActivity.this.b0();
        }

        @Override // com.lzy.okgo.callback.Callback
        public void onSuccess(Response<String> response) {
            try {
                JSONObject parseObject = JSON.parseObject(response.body());
                if (parseObject == null || !parseObject.containsKey("code") || parseObject.getInteger("code").intValue() != 1) {
                    CreateVideoCollectActivity.this.b0();
                } else {
                    String string = parseObject.getString(NotificationCompat.CATEGORY_MESSAGE);
                    if (!TextUtils.isEmpty(string)) {
                        CreateVideoCollectActivity.this.h(string);
                    } else {
                        CreateVideoCollectActivity.this.b0();
                    }
                }
            } catch (Exception unused) {
                CreateVideoCollectActivity.this.b0();
            }
        }
    }

    /* loaded from: classes.dex */
    public class d extends e.c.a.i.a {
        public d() {
        }

        @Override // e.c.a.i.a
        public void onError() {
            super.onError();
            p.a(CreateVideoCollectActivity.this.s);
            CreateVideoCollectActivity createVideoCollectActivity = CreateVideoCollectActivity.this;
            m0.c(createVideoCollectActivity, createVideoCollectActivity.getString(R.string.str_create_fail));
        }

        @Override // e.c.a.i.a
        public void onException(int i2, String str) {
            super.onException(i2, str);
            p.a(CreateVideoCollectActivity.this.s);
            if (!TextUtils.isEmpty(str)) {
                m0.c(CreateVideoCollectActivity.this, str);
                return;
            }
            CreateVideoCollectActivity createVideoCollectActivity = CreateVideoCollectActivity.this;
            m0.c(createVideoCollectActivity, createVideoCollectActivity.getString(R.string.str_create_fail));
        }

        @Override // e.c.a.i.a
        public void onNetworkError() {
            super.onNetworkError();
            p.a(CreateVideoCollectActivity.this.s);
        }

        @Override // e.c.a.i.a
        public void onSuccess(String str, String str2, boolean z, boolean z2) {
            VideoCollectInfoBean videoCollectInfoBean;
            super.onSuccess(str, str2, z, z2);
            try {
                p.a(CreateVideoCollectActivity.this.s);
                if (!TextUtils.isEmpty(str2)) {
                    m0.c(CreateVideoCollectActivity.this, str2);
                } else {
                    m0.c(CreateVideoCollectActivity.this, CreateVideoCollectActivity.this.getString(R.string.str_create_success));
                }
                h.a.a.c.d().a(new CreateVideoCollectSuccessEvent());
                if (!TextUtils.isEmpty(str) && (videoCollectInfoBean = (VideoCollectInfoBean) JSON.parseObject(str, VideoCollectInfoBean.class)) != null) {
                    VideoCollectDetailEditActivity.a(CreateVideoCollectActivity.this, videoCollectInfoBean.getId());
                }
                CreateVideoCollectActivity.this.finish();
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    public final BaseListViewAdapter.c G() {
        BaseListViewAdapter.c cVar = new BaseListViewAdapter.c();
        cVar.setViewRenderType(1);
        return cVar;
    }

    public final void N() {
        try {
            CollectConfigBean collectConfigBean = (CollectConfigBean) JSON.parseObject(JSON.parseObject(b0.D().r()).getString("topic_cfg"), CollectConfigBean.class);
            int total_free = collectConfigBean.getTotal_free();
            int over_free = collectConfigBean.getOver_free();
            int amount = collectConfigBean.getAmount();
            if (over_free > 0) {
                this.r = 0;
            } else {
                this.r = 1;
            }
            String format = String.format("%s/%s", String.valueOf(over_free), String.valueOf(total_free));
            String format2 = String.format("免費創建合集數:%s，超過後每次創建合集收費%s%s", format, String.valueOf(amount), "鑽石");
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) format2);
            spannableStringBuilder.setSpan(new ForegroundColorSpan(-34816), 8, format.length() + 8, 33);
            this.f241b = (TextView) findViewById(R.id.tv_create_hint);
            this.f241b.setText(spannableStringBuilder);
            this.f242c = (EditText) findViewById(R.id.et_collect_title);
            this.f243d = (RoundedImageView) findViewById(R.id.img_collect_cover);
            this.f244e = (ImageView) findViewById(R.id.img_img_add);
            this.f245f = (TextView) findViewById(R.id.tv_add_cover);
            this.f246g = (LinearLayout) findViewById(R.id.layout_add_cover);
            this.f246g.setOnClickListener(this);
            this.f247h = (CustomTextView) findViewById(R.id.tv_text_num);
            this.f248i = (EditText) findViewById(R.id.et_collect_intro);
            this.f248i.addTextChangedListener(this);
            this.f247h.setText(String.format("%s/%s", String.valueOf(0), 150));
            this.j = (TextView) findViewById(R.id.tv_collect_video_hint);
            l(0);
            this.k = (RecyclerView) findViewById(R.id.recyclerView);
            this.k.setLayoutManager(new GridLayoutManager(this, 2));
            this.k.addItemDecoration(new GridSpacingItemDecoration(2, n.a(this, 12), true, true, true));
            this.n = new CreateVideoCollectAdapter();
            this.k.setAdapter(this.n);
            this.n.clear();
            this.n.addItem(G());
            this.n.setOnItemClickListener(this);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public final void Q() {
        s.c(this, this.m, this.f243d);
        R();
    }

    public final void R() {
        try {
            if (!TextUtils.isEmpty(this.m)) {
                this.f244e.setImageResource(R.mipmap.ic_plus_white);
                this.f245f.setTextColor(getResources().getColor(R.color.white));
                this.f245f.setText(getResources().getString(R.string.str_replace_cover));
                this.f246g.setBackgroundResource(R.drawable.bg_rectangle_color_80000_corner_5);
            } else {
                this.f244e.setImageResource(R.mipmap.ic_plus_black);
                this.f245f.setTextColor(getResources().getColor(R.color.primary_text_color));
                this.f245f.setText(getResources().getString(R.string.str_add_cover));
                this.f246g.setBackgroundColor(getResources().getColor(R.color.transparent));
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public final void U() {
        PictureSelector.create(this).openGallery(PictureMimeType.ofImage()).maxSelectNum(1).minSelectNum(1).imageSpanCount(4).selectionMode(1).previewImage(true).previewVideo(true).isCamera(true).isZoomAnim(true).enableCrop(true).compress(true).synOrAsy(true).isGif(false).freeStyleCropEnabled(true).circleDimmedLayer(false).showCropFrame(true).showCropGrid(true).minimumCompressSize(100).forResult(1000);
    }

    public final void V() {
        this.l.a(new String[]{"android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.CAMERA", "android.permission.READ_PHONE_STATE"}, this.t);
    }

    public final void a0() {
        String b2 = e0.b();
        if (TextUtils.isEmpty(b2)) {
            b0();
            return;
        }
        p.a(this, this.s);
        ((PostRequest) ((PostRequest) OkGo.post(b2).params(e0.b(new File(this.m)))).tag("uploadVideoCollectCover")).execute(new c());
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
    }

    public final void b0() {
        m0.c(this, getString(R.string.str_upload_cover_fail));
        p.a(this.s);
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
    }

    public /* synthetic */ void d(List list) {
        if (list != null) {
            try {
                if (!list.isEmpty()) {
                    this.n.clear();
                    this.n.addItem(G());
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        ((VideoBean) it.next()).setViewRenderType(2);
                    }
                    this.n.addItems(list);
                    l(list.size());
                    this.o = c(list);
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    public final void h(String str) {
        e.c.a.i.d.a(this.p, this.q, str, this.o, this.r, new d());
    }

    public final void l(int i2) {
        this.j.setText(String.format("%s(%s/%s)", getString(R.string.str_video_collect_content), String.valueOf(i2), String.valueOf(20)));
    }

    @Override // android.support.v4.app.FragmentActivity, android.app.Activity
    public void onActivityResult(int i2, int i3, Intent intent) {
        super.onActivityResult(i2, i3, intent);
        if (i3 == -1 && i2 == 1000) {
            try {
                this.m = PictureSelector.obtainMultipleResult(intent).get(0).getCutPath();
                Q();
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        V();
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
        this.f247h.setText(String.format("%s/%s", String.valueOf(charSequence != null ? charSequence.toString().length() : 0), 150));
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    public void subTitleClick(View view) {
        super.subTitleClick(view);
        this.p = this.f242c.getText().toString();
        if (TextUtils.isEmpty(this.p)) {
            m0.c(this, getString(R.string.str_add_video_collect_title_hint));
        } else if (TextUtils.isEmpty(this.m)) {
            m0.c(this, getString(R.string.str_add_video_collect_cover_hint));
        } else {
            this.q = this.f248i.getText().toString();
            if (TextUtils.isEmpty(this.q)) {
                m0.c(this, getString(R.string.str_add_video_collect_info_hint));
            } else if (TextUtils.isEmpty(this.o)) {
                m0.c(this, getString(R.string.str_add_video_collect_video_hint));
            } else if (this.r == 1) {
                p.a(this, getString(R.string.str_add_video_collect_count_out_hint), getString(R.string.str_no_need), getString(R.string.str_go_on_create_video_collect_hint), new b());
            } else {
                a0();
            }
        }
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    public int z() {
        return R.layout.activity_create_video_collect;
    }

    public final String c(List<VideoBean> list) {
        if (list == null || list.isEmpty()) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        for (int i2 = 0; i2 < list.size(); i2++) {
            if (list.get(i2) != null) {
                sb.append(list.get(i2).getId());
                if (i2 != list.size() - 1) {
                    sb.append(",");
                }
            }
        }
        return sb.toString();
    }

    public static void a(Context context) {
        e.f.a.d.s.a(context, CreateVideoCollectActivity.class);
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    public void a(Bundle bundle) {
        e.c.a.i.d.b(new a());
    }

    public final void a(UserBean userBean) {
        if (userBean.getAuth_status() != 4) {
            finish();
            m0.c(this, getString(R.string.str_create_video_collect_hint));
            return;
        }
        d(getResources().getString(R.string.str_create_video_collect));
        c(getString(R.string.str_finish));
        j(getResources().getColor(R.color.color_1a));
        N();
        this.s = p.a(this, getString(R.string.str_creating));
        this.l = new c0(this);
    }

    public void a(View view, BaseListViewAdapter.c cVar, int i2) {
        try {
            if (cVar.getViewRenderType() == 1) {
                ArrayList arrayList = new ArrayList();
                if (!(this.n == null || this.n.getItems() == null || this.n.getItems().isEmpty())) {
                    List items = this.n.getItems();
                    for (int i3 = 0; i3 < items.size(); i3++) {
                        if (((BaseListViewAdapter.c) items.get(i3)).getViewRenderType() == 2) {
                            arrayList.add((VideoBean) items.get(i3));
                        }
                    }
                }
                q0 q0Var = new q0(this, 1, arrayList);
                q0Var.setOnConfirmListener(new q0.d() { // from class: e.c.a.c.k
                    @Override // e.c.a.f.q0.d
                    public final void a(List list) {
                        CreateVideoCollectActivity.this.d(list);
                    }
                });
                p.a(this, q0Var);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }
}
