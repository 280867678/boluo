package com.blmvl.blvl.activity;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.support.annotation.NonNull;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.alibaba.fastjson.JSON;
import com.blmvl.blvl.activity.VideoCollectActivity;
import com.blmvl.blvl.adapter.VideoCollectAdapter;
import com.blmvl.blvl.bean.VideoBean;
import com.blmvl.blvl.bean.VideoCollectBean;
import com.blmvl.blvl.event.ChangeVideoEvent;
import com.blmvl.blvl.event.FollowEvent;
import com.blmvl.blvl.event.PositionChangeEvent;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import e.c.a.k.a0;
import e.f.a.d.e0;
import e.f.a.d.m0;
import e.f.a.d.n;
import e.k.a.g;
import e.r.a.a.a.j;
import e.r.a.a.e.d;
import h.a.a.c;
import h.a.a.l;
import java.util.ArrayList;
import java.util.List;
import me.pzyhe.gdlrup.R;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes.dex */
public class VideoCollectActivity extends AbsActivity implements d, e.r.a.a.e.b {

    /* renamed from: b  reason: collision with root package name */
    public ImageView f550b;

    /* renamed from: c  reason: collision with root package name */
    public TextView f551c;

    /* renamed from: d  reason: collision with root package name */
    public RecyclerView f552d;

    /* renamed from: e  reason: collision with root package name */
    public SmartRefreshLayout f553e;

    /* renamed from: f  reason: collision with root package name */
    public LinearLayout f554f;

    /* renamed from: g  reason: collision with root package name */
    public View f555g;
    public int j;
    public VideoCollectAdapter k;
    public int l;

    /* renamed from: h  reason: collision with root package name */
    public int f556h = 0;

    /* renamed from: i  reason: collision with root package name */
    public int f557i = 0;
    public boolean m = false;
    public boolean n = true;
    public int o = 1;

    /* loaded from: classes.dex */
    public class a extends RecyclerView.OnScrollListener {
        public a() {
        }

        @Override // android.support.v7.widget.RecyclerView.OnScrollListener
        public void onScrollStateChanged(@NonNull RecyclerView recyclerView, int i2) {
            super.onScrollStateChanged(recyclerView, i2);
        }

        @Override // android.support.v7.widget.RecyclerView.OnScrollListener
        public void onScrolled(@NonNull RecyclerView recyclerView, int i2, int i3) {
            super.onScrolled(recyclerView, i2, i3);
            if (VideoCollectActivity.this.j == 2) {
                VideoCollectActivity.this.f556h += i3;
                int i4 = (int) (((VideoCollectActivity.this.f556h * 1.0f) / VideoCollectActivity.this.f557i) * 255.0f);
                if (i4 >= 255) {
                    i4 = 255;
                }
                if (i4 == 0) {
                    VideoCollectActivity.this.f551c.setTextColor(-1);
                    VideoCollectActivity.this.f550b.setImageResource(R.mipmap.ic_back_white);
                    g b2 = g.b(VideoCollectActivity.this);
                    b2.D();
                    b2.c(false);
                    b2.c(R.color.white);
                    b2.w();
                } else {
                    VideoCollectActivity.this.f551c.setTextColor(Color.argb(i4, 51, 51, 51));
                    VideoCollectActivity.this.f550b.setImageResource(R.mipmap.ic_back_black);
                    g b3 = g.b(VideoCollectActivity.this);
                    b3.D();
                    b3.b(true, 0.2f);
                    b3.c(R.color.white);
                    b3.w();
                }
                VideoCollectActivity.this.f554f.setBackgroundColor(Color.argb(i4, 255, 255, 255));
                VideoCollectActivity.this.f555g.setBackgroundColor(Color.argb(i4, 245, 245, 245));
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
            try {
                VideoCollectActivity.this.G();
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }

        @Override // e.c.a.i.a
        public void onException(int i2, String str) {
            super.onException(i2, str);
            try {
                VideoCollectActivity.this.G();
                if (!TextUtils.isEmpty(str)) {
                    m0.c(VideoCollectActivity.this, str);
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }

        @Override // e.c.a.i.a
        public void onNetworkError() {
            super.onNetworkError();
            try {
                VideoCollectActivity.this.G();
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }

        @Override // e.c.a.i.a
        public void onSuccess(String str, String str2, boolean z, boolean z2) {
            VideoCollectBean videoCollectBean;
            super.onSuccess(str, str2, z, z2);
            try {
                VideoCollectActivity.this.G();
                if (!TextUtils.isEmpty(str) && (videoCollectBean = (VideoCollectBean) JSON.parseObject(str, VideoCollectBean.class)) != null) {
                    int unused = VideoCollectActivity.this.o;
                    List<VideoBean> list = videoCollectBean.getList();
                    if (videoCollectBean.getList() == null || videoCollectBean.getList().isEmpty()) {
                        VideoCollectActivity.this.f553e.d(false);
                        VideoCollectActivity.this.f553e.g();
                        VideoCollectActivity.this.n = false;
                        return;
                    }
                    if (VideoCollectActivity.this.o == 1) {
                        VideoCollectActivity.this.k.refreshAddItems(list);
                    } else {
                        VideoCollectActivity.this.k.addItems(list);
                    }
                    VideoCollectActivity.k(VideoCollectActivity.this);
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    public static /* synthetic */ int k(VideoCollectActivity videoCollectActivity) {
        int i2 = videoCollectActivity.o;
        videoCollectActivity.o = i2 + 1;
        return i2;
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    public void B() {
        super.B();
        g b2 = g.b(this);
        b2.D();
        b2.b(true, 0.8f);
        b2.c(R.color.white);
        b2.w();
    }

    public final void G() {
        try {
            this.m = false;
            this.f553e.d();
            this.f553e.b();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public final void N() {
        if (getIntent() != null) {
            String stringExtra = getIntent().getStringExtra("key_title");
            this.l = getIntent().getIntExtra("key_id", -1);
            this.f554f = (LinearLayout) findViewById(R.id.layout_title);
            this.f554f.setPadding(0, e0.c(this), 0, 0);
            this.f555g = findViewById(R.id.line);
            this.f555g.setVisibility(8);
            this.f550b = (ImageView) findViewById(R.id.img_back);
            ImageView imageView = (ImageView) findViewById(R.id.img_cover);
            this.f550b.setOnClickListener(new View.OnClickListener() { // from class: e.c.a.c.w1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    VideoCollectActivity.this.a(view);
                }
            });
            this.f551c = (TextView) findViewById(R.id.tv_title);
            this.f552d = (RecyclerView) findViewById(R.id.recyclerView);
            LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this);
            linearLayoutManager.setOrientation(1);
            this.f552d.setLayoutManager(linearLayoutManager);
            this.f553e = (SmartRefreshLayout) findViewById(R.id.smartRefreshLayout);
            this.f553e.a(a0.b(this));
            this.f553e.a(a0.a(this));
            this.f553e.a((d) this);
            this.f553e.a((e.r.a.a.e.b) this);
            d(stringExtra);
            this.k = new VideoCollectAdapter();
            this.f552d.setAdapter(this.k);
            this.f552d.addOnScrollListener(new a());
            this.f553e.a();
            c.d().c(this);
        }
    }

    public final void Q() {
        if (!this.m && this.n) {
            this.m = true;
            l(this.l);
        }
    }

    public final void R() {
        if (!this.m) {
            this.m = true;
            this.o = 1;
            this.f553e.d(true);
            this.f553e.g();
            this.n = true;
            l(this.l);
        }
    }

    @l(threadMode = ThreadMode.MAIN)
    public void onChangeVideoEvent(ChangeVideoEvent changeVideoEvent) {
        ArrayList arrayList;
        try {
            if (!(this.k == null || this.k.getItems() == null || (arrayList = (ArrayList) this.k.getItems()) == null || arrayList.isEmpty())) {
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    if (arrayList.get(i2) != null && ((VideoBean) arrayList.get(i2)).getId() == changeVideoEvent.getVid()) {
                        this.k.setItem(i2, changeVideoEvent.getItem());
                    }
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @Override // com.blmvl.blvl.activity.AbsActivity, android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        c.d().d(this);
    }

    @l(threadMode = ThreadMode.MAIN)
    public void onFollowEvent(FollowEvent followEvent) {
        try {
            if (!(this.k == null || this.k.getItems().isEmpty())) {
                for (int i2 = 0; i2 < this.k.getItems().size(); i2++) {
                    VideoBean videoBean = (VideoBean) this.k.getItems().get(i2);
                    if (videoBean != null && videoBean.getUser().getUid() == followEvent.getToUid()) {
                        videoBean.getUser().setIs_attention(followEvent.getIsAttention());
                        this.k.notifyItemChanged(i2);
                    }
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @l(threadMode = ThreadMode.MAIN)
    public void onPositionChangeEvent(PositionChangeEvent positionChangeEvent) {
        try {
            if (positionChangeEvent.getFrom() == 17) {
                this.f552d.smoothScrollToPosition(positionChangeEvent.getPosition());
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    public int z() {
        return R.layout.activity_video_collect;
    }

    @Override // e.r.a.a.e.d
    public void b(@NonNull j jVar) {
        R();
    }

    public final void l(int i2) {
        e.c.a.i.d.b(i2, this.o, new b());
    }

    public static void a(Context context, String str, int i2) {
        try {
            Intent intent = new Intent(context, VideoCollectActivity.class);
            intent.putExtra("key_title", str);
            intent.putExtra("key_id", i2);
            context.startActivity(intent);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    public void a(Bundle bundle) {
        this.f557i = n.a(this, 100);
        N();
    }

    public /* synthetic */ void a(View view) {
        finish();
    }

    @Override // e.r.a.a.e.b
    public void a(@NonNull j jVar) {
        Q();
    }
}
