package com.blmvl.blvl.activity;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.blmvl.blvl.adapter.VideoCoverAdapter;
import com.blmvl.blvl.event.UpdateVideoEvent;
import com.comod.baselib.bean.VideoEditInfo;
import com.comod.baselib.list.BaseListViewAdapter;
import com.gyf.immersionbar.BarHide;
import com.luck.picture.lib.tools.ScreenUtils;
import com.slzhibo.library.ui.view.widget.luban.Checker;
import e.c.a.b;
import e.c.a.k.s;
import e.c.a.k.v;
import e.f.a.d.b0;
import e.f.a.d.e0;
import e.f.a.d.h;
import e.f.a.d.n;
import e.f.a.d.o;
import e.f.a.d.p;
import e.f.a.d.q;
import e.k.a.g;
import h.a.a.c;
import java.io.File;
import java.lang.ref.WeakReference;
import me.pzyhe.gdlrup.R;

/* loaded from: classes.dex */
public class SelectVideoCoverActivity extends AbsActivity implements View.OnClickListener, BaseListViewAdapter.a<VideoEditInfo> {

    /* renamed from: b  reason: collision with root package name */
    public String f465b;

    /* renamed from: c  reason: collision with root package name */
    public p f466c;

    /* renamed from: d  reason: collision with root package name */
    public ImageView f467d;

    /* renamed from: e  reason: collision with root package name */
    public TextView f468e;

    /* renamed from: f  reason: collision with root package name */
    public ImageView f469f;

    /* renamed from: g  reason: collision with root package name */
    public RecyclerView f470g;

    /* renamed from: h  reason: collision with root package name */
    public int f471h;

    /* renamed from: i  reason: collision with root package name */
    public int f472i;
    public String j;
    public o k;
    public VideoCoverAdapter m;
    public String l = b.f7936i;
    public boolean n = true;
    public final a o = new a(this);

    /* loaded from: classes.dex */
    public class a extends Handler {

        /* renamed from: a  reason: collision with root package name */
        public final WeakReference<SelectVideoCoverActivity> f473a;

        public a(SelectVideoCoverActivity selectVideoCoverActivity) {
            this.f473a = new WeakReference<>(selectVideoCoverActivity);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            try {
                SelectVideoCoverActivity selectVideoCoverActivity = this.f473a.get();
                if (selectVideoCoverActivity != null && message.what == 0 && selectVideoCoverActivity.m != null) {
                    VideoEditInfo videoEditInfo = (VideoEditInfo) message.obj;
                    selectVideoCoverActivity.m.addItem(videoEditInfo);
                    if (SelectVideoCoverActivity.this.n) {
                        s.a(SelectVideoCoverActivity.this, videoEditInfo.path, SelectVideoCoverActivity.this.f469f);
                        SelectVideoCoverActivity.this.n = false;
                    }
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    public void B() {
        g b2 = g.b(this);
        b2.D();
        b2.a(BarHide.FLAG_HIDE_STATUS_BAR);
        b2.c(R.color.white);
        b2.w();
    }

    public final void G() {
        this.f467d = (ImageView) findViewById(R.id.btn_back);
        this.f468e = (TextView) findViewById(R.id.btn_confirm);
        this.f467d.setOnClickListener(this);
        this.f468e.setOnClickListener(this);
        this.f469f = (ImageView) findViewById(R.id.image_thumb);
        this.f470g = (RecyclerView) findViewById(R.id.recyclerView);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this);
        linearLayoutManager.setOrientation(0);
        this.f470g.setLayoutManager(linearLayoutManager);
        this.f466c = new p(this, this.f465b);
        this.f471h = this.f466c.a();
        this.f472i = this.f466c.c();
        int min = Math.min(e0.a(this) - n.a(this, 350), this.f471h);
        int i2 = (this.f472i * min) / this.f471h;
        ViewGroup.LayoutParams layoutParams = this.f469f.getLayoutParams();
        layoutParams.width = i2;
        layoutParams.height = min;
        this.f469f.setLayoutParams(layoutParams);
        this.m = new VideoCoverAdapter();
        this.f470g.setAdapter(this.m);
        this.m.setOnItemClickListener(this);
    }

    public final void initData() {
        this.k = new o(ScreenUtils.getScreenWidth(this) / 4, n.a(this, 55), this.o, this.f465b, this.l, 0L, Long.valueOf(this.f466c.b()).longValue(), 15);
        this.k.start();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        VideoCoverAdapter videoCoverAdapter;
        int id = view.getId();
        if (id == R.id.btn_back) {
            finish();
        } else if (id == R.id.btn_confirm && (videoCoverAdapter = this.m) != null && videoCoverAdapter.getItem(0) != null) {
            if (TextUtils.isEmpty(this.j)) {
                this.j = ((VideoEditInfo) this.m.getItem(0)).path;
            }
            String str = System.currentTimeMillis() + Checker.JPEG;
            q.a(this.j, b.j, str);
            UpdateVideoEvent updateVideoEvent = new UpdateVideoEvent();
            updateVideoEvent.height = this.f471h;
            updateVideoEvent.width = this.f472i;
            updateVideoEvent.thumbUrl = b.j + "/" + str;
            c.d().a(updateVideoEvent);
            finish();
        }
    }

    @Override // com.blmvl.blvl.activity.AbsActivity, android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        p pVar = this.f466c;
        if (pVar != null) {
            pVar.d();
        }
        o oVar = this.k;
        if (oVar != null) {
            oVar.a();
        }
        this.o.removeCallbacksAndMessages(null);
        if (!TextUtils.isEmpty(this.l)) {
            b0.a(new File(this.l));
        }
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    public int z() {
        return R.layout.activity_select_video_cover;
    }

    public static void a(Context context, String str) {
        Intent intent = new Intent(context, SelectVideoCoverActivity.class);
        intent.putExtra("videoUrl", str);
        context.startActivity(intent);
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    public void a(Bundle bundle) {
        this.f465b = getIntent().getStringExtra("videoUrl");
        if (Build.VERSION.SDK_INT >= 29) {
            this.f465b = h.a(this, Uri.parse(this.f465b));
        }
        if (!new File(this.f465b).exists()) {
            finish();
            return;
        }
        G();
        initData();
        v.a("BL_SELECT_VIDEO_COVER_PAGE");
    }

    public void a(View view, VideoEditInfo videoEditInfo, int i2) {
        this.j = videoEditInfo.path;
        s.c(this, this.j, this.f469f);
    }
}
