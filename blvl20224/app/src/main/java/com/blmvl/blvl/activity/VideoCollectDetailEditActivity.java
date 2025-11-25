package com.blmvl.blvl.activity;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.alibaba.fastjson.JSON;
import com.blmvl.blvl.activity.VideoCollectDetailEditActivity;
import com.blmvl.blvl.adapter.VideoCollectVideoListAdapter;
import com.blmvl.blvl.bean.VideoBean;
import com.blmvl.blvl.bean.VideoCollectBean;
import com.comod.baselib.list.BaseListViewAdapter;
import com.comod.baselib.view.CustomTextView;
import com.makeramen.roundedimageview.RoundedImageView;
import e.c.a.f.q0;
import e.c.a.i.d;
import e.c.a.k.n;
import e.c.a.k.p;
import e.c.a.k.s;
import e.c.a.k.u;
import e.f.a.d.a0;
import e.f.a.d.m0;
import e.f.a.d.z;
import java.util.ArrayList;
import java.util.List;
import me.pzyhe.gdlrup.R;

/* loaded from: classes.dex */
public class VideoCollectDetailEditActivity extends AbsActivity implements View.OnClickListener, BaseListViewAdapter.a<VideoBean> {

    /* renamed from: b  reason: collision with root package name */
    public RoundedImageView f560b;

    /* renamed from: c  reason: collision with root package name */
    public TextView f561c;

    /* renamed from: d  reason: collision with root package name */
    public RoundedImageView f562d;

    /* renamed from: e  reason: collision with root package name */
    public TextView f563e;

    /* renamed from: f  reason: collision with root package name */
    public CustomTextView f564f;

    /* renamed from: g  reason: collision with root package name */
    public TextView f565g;

    /* renamed from: h  reason: collision with root package name */
    public LinearLayout f566h;

    /* renamed from: i  reason: collision with root package name */
    public RecyclerView f567i;
    public VideoCollectVideoListAdapter j;
    public TextView k;
    public TextView l;
    public TextView m;
    public List<VideoBean> n = new ArrayList();
    public int o;
    public ImageView p;
    public TextView q;
    public Dialog r;
    public VideoCollectBean s;

    /* loaded from: classes.dex */
    public class a extends e.c.a.i.a {
        public a() {
        }

        @Override // e.c.a.i.a
        public void onError() {
            super.onError();
            p.a(VideoCollectDetailEditActivity.this.r);
        }

        @Override // e.c.a.i.a
        public void onException(int i2, String str) {
            super.onException(i2, str);
            if (!TextUtils.isEmpty(str)) {
                m0.c(VideoCollectDetailEditActivity.this, str);
            }
            p.a(VideoCollectDetailEditActivity.this.r);
        }

        @Override // e.c.a.i.a
        public void onNetworkError() {
            super.onNetworkError();
            p.a(VideoCollectDetailEditActivity.this.r);
        }

        @Override // e.c.a.i.a
        public void onSuccess(String str, String str2, boolean z, boolean z2) {
            super.onSuccess(str, str2, z, z2);
            try {
                VideoCollectDetailEditActivity.this.h(str);
                p.a(VideoCollectDetailEditActivity.this.r);
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    /* loaded from: classes.dex */
    public class b extends e.c.a.i.a {
        public b() {
        }

        @Override // e.c.a.i.a
        public void onException(int i2, String str) {
            super.onException(i2, str);
            if (!TextUtils.isEmpty(str)) {
                m0.c(VideoCollectDetailEditActivity.this, str);
            }
        }

        @Override // e.c.a.i.a
        public void onSuccess(String str, String str2, boolean z, boolean z2) {
            super.onSuccess(str, str2, z, z2);
            VideoCollectDetailEditActivity videoCollectDetailEditActivity = VideoCollectDetailEditActivity.this;
            videoCollectDetailEditActivity.l(videoCollectDetailEditActivity.o);
        }
    }

    /* loaded from: classes.dex */
    public class c extends e.c.a.i.a {
        public c() {
        }

        @Override // e.c.a.i.a
        public void onException(int i2, String str) {
            super.onException(i2, str);
            if (!TextUtils.isEmpty(str)) {
                m0.c(VideoCollectDetailEditActivity.this, str);
            }
        }

        @Override // e.c.a.i.a
        public void onSuccess(String str, String str2, boolean z, boolean z2) {
            int i2;
            super.onSuccess(str, str2, z, z2);
            try {
                String string = JSON.parseObject(str).getString("status");
                int like_count = VideoCollectDetailEditActivity.this.s.getInfo().getLike_count();
                if (string.equals("set")) {
                    VideoCollectDetailEditActivity.this.n(1);
                    i2 = like_count + 1;
                } else {
                    VideoCollectDetailEditActivity.this.n(0);
                    i2 = like_count - 1;
                }
                VideoCollectDetailEditActivity.this.s.getInfo().setLike_count(i2);
                VideoCollectDetailEditActivity.this.m(i2);
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    public final void G() {
        d(getString(R.string.str_video_collect_detail));
        this.f560b = (RoundedImageView) findViewById(R.id.img_cover);
        this.f561c = (TextView) findViewById(R.id.tv_collect_title);
        this.f562d = (RoundedImageView) findViewById(R.id.img_avatar);
        this.f563e = (TextView) findViewById(R.id.tv_name);
        this.f564f = (CustomTextView) findViewById(R.id.tv_num);
        this.f565g = (TextView) findViewById(R.id.tv_intro);
        this.f566h = (LinearLayout) findViewById(R.id.layout_like_collect);
        this.f566h.setOnClickListener(this);
        this.f567i = (RecyclerView) findViewById(R.id.recyclerView);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this);
        linearLayoutManager.setOrientation(1);
        this.f567i.setLayoutManager(linearLayoutManager);
        this.j = new VideoCollectVideoListAdapter();
        this.f567i.setAdapter(this.j);
        this.j.setOnItemClickListener(this);
        this.k = (TextView) findViewById(R.id.btn_add_video);
        this.k.setOnClickListener(this);
        this.l = (TextView) findViewById(R.id.btn_remove_video);
        this.l.setOnClickListener(this);
        this.m = (TextView) findViewById(R.id.btn_adjust_order);
        this.m.setOnClickListener(this);
        this.p = (ImageView) findViewById(R.id.img_like_tag);
        this.q = (TextView) findViewById(R.id.tv_like_hint);
    }

    public final void N() {
        d.k(this.o, new c());
    }

    public final void d(List<VideoBean> list) {
        d.a(this.o, c(list), new b());
    }

    public final void h(String str) {
        try {
            if (!TextUtils.isEmpty(str)) {
                this.s = (VideoCollectBean) JSON.parseObject(str, VideoCollectBean.class);
                if (this.s != null) {
                    if (this.s.getInfo() != null) {
                        s.b(this, this.s.getInfo().getImage_url(), this.f560b, R.drawable.bg_square_default);
                        this.f561c.setText(n.a(this.s.getInfo().getTitle()));
                        s.b(this, this.s.getInfo().getUser().getAvatar_url(), this.f562d);
                        this.f563e.setText(this.s.getInfo().getUser().getNickname());
                        m(this.s.getInfo().getLike_count());
                        String format = String.format("合集简介：%s", this.s.getInfo().getDesp());
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                        spannableStringBuilder.append((CharSequence) format);
                        spannableStringBuilder.setSpan(new ForegroundColorSpan(-10066330), 5, format.length(), 33);
                        this.f565g.setText(spannableStringBuilder);
                    }
                    if (this.s.getList() != null) {
                        this.n = this.s.getList();
                        this.j.refreshAddItems(this.n);
                    }
                    n(this.s.getInfo().getIs_like());
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public final void l(int i2) {
        p.a(this, this.r);
        d.j(i2, new a());
    }

    public final void m(int i2) {
        this.f564f.setText(String.format("%s人喜欢ㆍ共%s集", z.a(i2, 1), String.valueOf(this.s.getInfo().getVideo_count())));
    }

    public final void n(int i2) {
        if (i2 == 1) {
            this.p.setImageResource(R.mipmap.ic_collect_liked);
            this.q.setText(getResources().getString(R.string.str_liked));
            return;
        }
        this.p.setImageResource(R.mipmap.ic_collect_like);
        this.q.setText(getResources().getString(R.string.str_like_collect));
    }

    public final void o(int i2) {
        q0 q0Var = new q0(this, i2, this.n);
        q0Var.setOnConfirmListener(new q0.d() { // from class: e.c.a.c.p2
            @Override // e.c.a.f.q0.d
            public final void a(List list) {
                VideoCollectDetailEditActivity.this.d(list);
            }
        });
        p.a(this, q0Var);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        try {
            if (view.getId() == R.id.btn_add_video) {
                o(1);
            } else if (view.getId() == R.id.btn_remove_video) {
                o(2);
            } else if (view.getId() == R.id.btn_adjust_order) {
                o(3);
            } else if (view.getId() == R.id.layout_like_collect) {
                N();
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    public int z() {
        return R.layout.activity_video_collect_detail_edit;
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

    public static void a(Context context, int i2) {
        Bundle bundle = new Bundle();
        bundle.putInt("VIDEO_COLLECT_ID", i2);
        e.f.a.d.s.a(context, VideoCollectDetailEditActivity.class, bundle);
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    public void a(Bundle bundle) {
        this.o = getIntent().getExtras().getInt("VIDEO_COLLECT_ID", -1);
        if (this.o == -1) {
            finish();
            return;
        }
        G();
        this.r = p.a(this);
        l(this.o);
    }

    public void a(View view, VideoBean videoBean, int i2) {
        try {
            if (a0.a(videoBean)) {
                u.a().a(this, videoBean.getId());
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }
}
