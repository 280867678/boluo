package com.blmvl.blvl.activity;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.alibaba.fastjson.JSON;
import com.blmvl.blvl.activity.VideoCreatorActivity;
import com.blmvl.blvl.adapter.VideoCreatorAdapter;
import com.blmvl.blvl.bean.AppUser;
import com.blmvl.blvl.bean.VideoBean;
import com.blmvl.blvl.bean.VideoCreatorRecommendBean;
import com.blmvl.blvl.event.ChangeVideoEvent;
import com.blmvl.blvl.event.FollowEvent;
import com.blmvl.blvl.event.PositionChangeEvent;
import com.blmvl.blvl.fragment.VideoCreatorRankFragment;
import com.comod.baselib.adapter.CommonPagerAdapter;
import com.comod.baselib.list.BaseListViewAdapter;
import com.comod.baselib.view.MyViewPager;
import com.comod.view.magicindicator.MagicIndicator;
import com.comod.view.magicindicator.buildins.commonnavigator.CommonNavigator;
import com.comod.view.magicindicator.buildins.commonnavigator.indicators.LineGradientPagerIndicator;
import com.comod.view.magicindicator.ext.titles.ScaleTransitionPagerTitleView;
import com.makeramen.roundedimageview.RoundedImageView;
import e.c.a.c.t2;
import e.c.a.i.d;
import e.c.a.k.h0;
import e.c.a.k.n;
import e.c.a.k.s;
import e.c.a.k.u;
import e.c.a.k.v;
import e.f.a.d.a0;
import e.f.a.d.m0;
import e.f.b.a.e.c.a.c;
import e.k.a.g;
import h.a.a.l;
import java.util.ArrayList;
import java.util.List;
import me.pzyhe.gdlrup.R;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes.dex */
public class VideoCreatorActivity extends AbsActivity {

    /* renamed from: b  reason: collision with root package name */
    public ImageView f571b;

    /* renamed from: c  reason: collision with root package name */
    public RoundedImageView f572c;

    /* renamed from: d  reason: collision with root package name */
    public TextView f573d;

    /* renamed from: e  reason: collision with root package name */
    public TextView f574e;

    /* renamed from: f  reason: collision with root package name */
    public TextView f575f;

    /* renamed from: g  reason: collision with root package name */
    public RecyclerView f576g;

    /* renamed from: h  reason: collision with root package name */
    public VideoCreatorAdapter f577h;

    /* renamed from: i  reason: collision with root package name */
    public MagicIndicator f578i;
    public MyViewPager j;
    public List<String> k = null;
    public LinearLayout l;
    public int m;
    public TextView n;
    public ImageView o;
    public VideoCreatorRecommendBean p;

    /* loaded from: classes.dex */
    public class a extends e.c.a.i.a {
        public a() {
        }

        public /* synthetic */ void a(View view) {
            VideoCreatorActivity videoCreatorActivity = VideoCreatorActivity.this;
            HomePageActivity.a(videoCreatorActivity, videoCreatorActivity.p.getAuthor().getUid());
        }

        public /* synthetic */ void b(View view) {
            try {
                d.a(VideoCreatorActivity.this.p.getAuthor().getUid(), new t2(this));
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }

        @Override // e.c.a.i.a
        public void onError() {
            super.onError();
        }

        @Override // e.c.a.i.a
        public void onException(int i2, String str) {
            super.onException(i2, str);
            if (!TextUtils.isEmpty(str)) {
                m0.c(VideoCreatorActivity.this, str);
            }
        }

        @Override // e.c.a.i.a
        public void onNetworkError() {
            super.onNetworkError();
        }

        @Override // e.c.a.i.a
        public void onSuccess(String str, String str2, boolean z, boolean z2) {
            super.onSuccess(str, str2, z, z2);
            try {
                VideoCreatorActivity.this.p = (VideoCreatorRecommendBean) JSON.parseObject(str, VideoCreatorRecommendBean.class);
                if (VideoCreatorActivity.this.p != null) {
                    if (VideoCreatorActivity.this.p.getAuthor() != null) {
                        VideoCreatorActivity.this.l.setVisibility(0);
                        s.b(VideoCreatorActivity.this, VideoCreatorActivity.this.p.getAuthor().getThumb(), VideoCreatorActivity.this.f572c);
                        VideoCreatorActivity.this.f573d.setText(VideoCreatorActivity.this.p.getAuthor().getNickname());
                        VideoCreatorActivity.this.f574e.setText(n.b(VideoCreatorActivity.this.p.getAuthor().getPerson_signnatrue()));
                        VideoCreatorActivity.this.l.setOnClickListener(new View.OnClickListener() { // from class: e.c.a.c.x1
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                a.this.a(view);
                            }
                        });
                        h0.b(VideoCreatorActivity.this.o, VideoCreatorActivity.this.p.getAuthor());
                        if (VideoCreatorActivity.this.p.getAuthor().getUid() == AppUser.getInstance().getUser().getUid()) {
                            VideoCreatorActivity.this.f575f.setVisibility(8);
                        } else {
                            VideoCreatorActivity.this.f575f.setVisibility(0);
                            VideoCreatorActivity.this.f575f.setOnClickListener(new View.OnClickListener() { // from class: e.c.a.c.y1
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    a.this.b(view);
                                }
                            });
                            VideoCreatorActivity.this.l(VideoCreatorActivity.this.p.getAuthor().getIs_attention());
                        }
                    }
                    if (VideoCreatorActivity.this.p.getMv_list() != null && !VideoCreatorActivity.this.p.getMv_list().isEmpty()) {
                        VideoCreatorActivity.this.n.setVisibility(0);
                        VideoCreatorActivity.this.f576g.setVisibility(0);
                        VideoCreatorActivity.this.f577h.refreshAddItems(VideoCreatorActivity.this.p.getMv_list());
                    }
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    /* loaded from: classes.dex */
    public class b extends e.f.b.a.e.c.a.a {
        public b() {
        }

        @Override // e.f.b.a.e.c.a.a
        public int a() {
            if (VideoCreatorActivity.this.k == null) {
                return 0;
            }
            return VideoCreatorActivity.this.k.size();
        }

        @Override // e.f.b.a.e.c.a.a
        public e.f.b.a.e.c.a.d a(Context context, final int i2) {
            ScaleTransitionPagerTitleView scaleTransitionPagerTitleView = new ScaleTransitionPagerTitleView(context);
            scaleTransitionPagerTitleView.setText((CharSequence) VideoCreatorActivity.this.k.get(i2));
            scaleTransitionPagerTitleView.setTextSize(16.0f);
            scaleTransitionPagerTitleView.setNormalColor(VideoCreatorActivity.this.getResources().getColor(R.color.color_80fff));
            scaleTransitionPagerTitleView.setSelectedColor(VideoCreatorActivity.this.getResources().getColor(R.color.white));
            scaleTransitionPagerTitleView.setOnClickListener(new View.OnClickListener() { // from class: e.c.a.c.z1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    b.this.a(i2, view);
                }
            });
            return scaleTransitionPagerTitleView;
        }

        public /* synthetic */ void a(int i2, View view) {
            VideoCreatorActivity.this.j.setCurrentItem(i2);
        }

        @Override // e.f.b.a.e.c.a.a
        public c a(Context context) {
            LineGradientPagerIndicator lineGradientPagerIndicator = new LineGradientPagerIndicator(context);
            lineGradientPagerIndicator.setMode(2);
            lineGradientPagerIndicator.setLineHeight(e.f.b.a.e.b.a(context, 3.0d));
            lineGradientPagerIndicator.setLineWidth(e.f.b.a.e.b.a(context, 18.0d));
            lineGradientPagerIndicator.setRoundRadius(e.f.b.a.e.b.a(context, 3.0d));
            lineGradientPagerIndicator.setStartInterpolator(new AccelerateInterpolator());
            lineGradientPagerIndicator.setEndInterpolator(new DecelerateInterpolator(1.5f));
            lineGradientPagerIndicator.setGradientColorList(new int[]{VideoCreatorActivity.this.getResources().getColor(R.color.color_cb4aed), VideoCreatorActivity.this.getResources().getColor(R.color.color_5d3ef9)});
            lineGradientPagerIndicator.setGradientPositionList(new float[]{0.0f, 1.0f});
            return lineGradientPagerIndicator;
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
        ArrayList arrayList = new ArrayList();
        arrayList.add(VideoCreatorRankFragment.a(1));
        arrayList.add(VideoCreatorRankFragment.a(2));
        arrayList.add(VideoCreatorRankFragment.a(3));
        this.j.setAdapter(new CommonPagerAdapter(getSupportFragmentManager(), arrayList));
    }

    public final void N() {
        this.k = new ArrayList();
        this.k.add(n.a((int) R.string.str_get_like));
        this.k.add(n.a((int) R.string.str_upload));
        this.k.add(n.a((int) R.string.str_income));
    }

    public final void Q() {
        d.t(new a());
    }

    public final void R() {
        try {
            CommonNavigator commonNavigator = new CommonNavigator(this);
            commonNavigator.setAdjustMode(true);
            commonNavigator.setAdapter(new b());
            this.f578i.setNavigator(commonNavigator);
            e.f.b.a.c.a(this.f578i, this.j);
            this.j.setCurrentItem(this.m);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public final void U() {
        this.f571b = (ImageView) findViewById(R.id.img_back);
        this.f571b.setOnClickListener(new View.OnClickListener() { // from class: e.c.a.c.a2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                VideoCreatorActivity.this.a(view);
            }
        });
        this.f572c = (RoundedImageView) findViewById(R.id.img_avatar);
        this.f573d = (TextView) findViewById(R.id.tv_name);
        this.f574e = (TextView) findViewById(R.id.tv_hint);
        this.f575f = (TextView) findViewById(R.id.btn_follow);
        this.f575f.setVisibility(8);
        this.f576g = (RecyclerView) findViewById(R.id.recyclerView);
        this.o = (ImageView) findViewById(R.id.img_mark);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this);
        linearLayoutManager.setOrientation(0);
        this.f576g.setLayoutManager(linearLayoutManager);
        this.f577h = new VideoCreatorAdapter();
        this.f576g.setAdapter(this.f577h);
        this.f577h.setOnItemClickListener(new BaseListViewAdapter.a() { // from class: e.c.a.c.b2
            @Override // com.comod.baselib.list.BaseListViewAdapter.a
            public final void a(View view, Object obj, int i2) {
                VideoCreatorActivity.this.a(view, (VideoBean) obj, i2);
            }
        });
        this.f576g.setVisibility(8);
        this.f578i = (MagicIndicator) findViewById(R.id.indicator);
        this.j = (MyViewPager) findViewById(R.id.viewPager);
        this.l = (LinearLayout) findViewById(R.id.layout_user_info);
        this.l.setVisibility(8);
        this.n = (TextView) findViewById(R.id.tv_masterpiece);
        this.n.setVisibility(8);
    }

    @l(threadMode = ThreadMode.MAIN)
    public void onChangeVideoEvent(ChangeVideoEvent changeVideoEvent) {
        ArrayList arrayList;
        try {
            if (!(this.f577h == null || this.f577h.getItems() == null || (arrayList = (ArrayList) this.f577h.getItems()) == null || arrayList.isEmpty())) {
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    if (arrayList.get(i2) != null && ((VideoBean) arrayList.get(i2)).getId() == changeVideoEvent.getVid()) {
                        this.f577h.setItem(i2, changeVideoEvent.getItem());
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
        h.a.a.c.d().d(this);
    }

    @l(threadMode = ThreadMode.MAIN)
    public void onFollowEvent(FollowEvent followEvent) {
        try {
            if (this.p != null && followEvent.getToUid() == this.p.getAuthor().getUid()) {
                l(followEvent.getIsAttention());
            }
            if (!(this.f577h == null || this.f577h.getItems().isEmpty())) {
                for (int i2 = 0; i2 < this.f577h.getItems().size(); i2++) {
                    VideoBean videoBean = (VideoBean) this.f577h.getItems().get(i2);
                    if (videoBean != null && videoBean.getUser().getUid() == followEvent.getToUid()) {
                        videoBean.getUser().setIs_attention(followEvent.getIsAttention());
                        this.f577h.notifyItemChanged(i2);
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
            if (positionChangeEvent.getFrom() == 2) {
                this.f576g.smoothScrollToPosition(positionChangeEvent.getPosition());
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    public int z() {
        return R.layout.activity_video_creator;
    }

    public final void l(int i2) {
        if (i2 == 1) {
            this.f575f.setSelected(true);
            this.f575f.setText(getString(R.string.following));
            this.f575f.setTextColor(getResources().getColor(R.color.color_80fff));
            return;
        }
        this.f575f.setSelected(false);
        this.f575f.setText(getString(R.string.follow));
        this.f575f.setTextColor(getResources().getColor(R.color.color_9829ce));
    }

    public static void a(Context context, int i2) {
        Intent intent = new Intent(context, VideoCreatorActivity.class);
        intent.putExtra("index", i2);
        context.startActivity(intent);
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    public void a(Bundle bundle) {
        try {
            this.m = getIntent().getIntExtra("index", 0);
            U();
            N();
            G();
            R();
            Q();
            h.a.a.c.d().c(this);
            v.a("BL_VIDEO_CREATOR_PAGE");
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public /* synthetic */ void a(View view) {
        finish();
    }

    public /* synthetic */ void a(View view, VideoBean videoBean, int i2) {
        try {
            if (a0.a(videoBean)) {
                u.a().a(this, videoBean.getId());
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }
}
