package com.blmvl.blvl.activity;

import android.os.Bundle;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.alibaba.fastjson.JSON;
import com.blmvl.blvl.adapter.VideoMakerRuleAdapter;
import com.blmvl.blvl.bean.VideoMakerHomePageBean;
import com.comod.baselib.view.CustomTextView;
import com.makeramen.roundedimageview.RoundedImageView;
import e.c.a.i.d;
import e.c.a.k.n;
import e.c.a.k.s;
import e.f.a.d.d0;
import e.f.a.d.m0;
import e.k.a.g;
import me.pzyhe.gdlrup.R;

/* loaded from: classes.dex */
public class VideoMakerHomePageActivity extends AbsActivity {

    /* renamed from: b  reason: collision with root package name */
    public LinearLayout f616b;

    /* renamed from: c  reason: collision with root package name */
    public RoundedImageView f617c;

    /* renamed from: d  reason: collision with root package name */
    public TextView f618d;

    /* renamed from: e  reason: collision with root package name */
    public CustomTextView f619e;

    /* renamed from: f  reason: collision with root package name */
    public CustomTextView f620f;

    /* renamed from: g  reason: collision with root package name */
    public RecyclerView f621g;

    /* renamed from: h  reason: collision with root package name */
    public TextView f622h;

    /* renamed from: i  reason: collision with root package name */
    public VideoMakerRuleAdapter f623i;
    public TextView j;
    public LinearLayout k;

    /* loaded from: classes.dex */
    public class a extends e.c.a.i.a {
        public a() {
        }

        @Override // e.c.a.i.a
        public void onException(int i2, String str) {
            super.onException(i2, str);
            if (!TextUtils.isEmpty(str)) {
                m0.c(VideoMakerHomePageActivity.this, str);
            }
        }

        @Override // e.c.a.i.a
        public void onSuccess(String str, String str2, boolean z, boolean z2) {
            super.onSuccess(str, str2, z, z2);
            try {
                if (!TextUtils.isEmpty(str)) {
                    VideoMakerHomePageActivity.this.a((VideoMakerHomePageBean) JSON.parseObject(str, VideoMakerHomePageBean.class));
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    /* loaded from: classes.dex */
    public class b implements View.OnClickListener {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ VideoMakerHomePageBean f625b;

        public b(VideoMakerHomePageBean videoMakerHomePageBean) {
            this.f625b = videoMakerHomePageBean;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            PlainTextActivity.a(VideoMakerHomePageActivity.this, this.f625b.getWarn_tips_detail(), this.f625b.getWarn_tips());
        }
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    public void B() {
        super.B();
        g b2 = g.b(this);
        b2.D();
        b2.c(false);
        b2.c(R.color.white);
        b2.w();
    }

    public final void G() {
        d.x(new a());
    }

    public final void N() {
        this.f616b = (LinearLayout) findViewById(R.id.layout_violation_notice);
        this.f616b.setVisibility(8);
        this.f617c = (RoundedImageView) findViewById(R.id.img_avatar);
        this.f618d = (TextView) findViewById(R.id.tv_name);
        this.f619e = (CustomTextView) findViewById(R.id.tv_cur_rate);
        this.f620f = (CustomTextView) findViewById(R.id.tv_next_rate);
        this.f621g = (RecyclerView) findViewById(R.id.recyclerView);
        this.f621g.setLayoutManager(d0.a(this));
        this.f623i = new VideoMakerRuleAdapter();
        this.f621g.setAdapter(this.f623i);
        this.f622h = (TextView) findViewById(R.id.tv_warn_tips);
        this.f622h.setText("UP主違規處罰公告");
        this.j = (TextView) findViewById(R.id.tv_video_maker_level);
        this.k = (LinearLayout) findViewById(R.id.layout_video_maker_level);
        this.k.setVisibility(8);
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    public int z() {
        return R.layout.activity_video_maker_home_page;
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    public void a(Bundle bundle) {
        i(R.mipmap.ic_back_white);
        C();
        N();
        G();
    }

    public final void a(VideoMakerHomePageBean videoMakerHomePageBean) {
        try {
            s.b(this, videoMakerHomePageBean.getAvatar_url(), this.f617c);
            this.f618d.setText(n.a(videoMakerHomePageBean.getNickname()));
            this.f619e.setText(n.a(videoMakerHomePageBean.getAuth_rate()));
            this.f620f.setText(n.a(videoMakerHomePageBean.getNext_rate()));
            if (!TextUtils.isEmpty(videoMakerHomePageBean.getWarn_tips())) {
                this.f616b.setVisibility(0);
                this.f622h.setText(videoMakerHomePageBean.getWarn_tips());
                if (!TextUtils.isEmpty(videoMakerHomePageBean.getWarn_tips_detail())) {
                    this.f616b.setOnClickListener(new b(videoMakerHomePageBean));
                }
            }
            if (videoMakerHomePageBean.getAuth_level() > 0) {
                this.k.setVisibility(0);
                this.j.setText(String.format("UP主等級LV%s", String.valueOf(videoMakerHomePageBean.getAuth_level())));
            } else {
                this.k.setVisibility(8);
            }
            this.f623i.refreshAddItems(videoMakerHomePageBean.getRate_rule());
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }
}
