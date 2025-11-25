package com.blmvl.blvl.activity;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.support.design.widget.AppBarLayout;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.ViewFlipper;
import com.alibaba.fastjson.JSON;
import com.blmvl.blvl.activity.VideoHotRankActivity;
import com.blmvl.blvl.bean.VideoCommentBean;
import com.blmvl.blvl.bean.VideoWithCommentBean;
import com.blmvl.blvl.event.PositionChangeEvent;
import com.blmvl.blvl.fragment.HotVideoCollectListFragment;
import com.blmvl.blvl.fragment.VideoHotRankListFragment;
import com.comod.baselib.adapter.CommonPagerAdapter;
import com.comod.baselib.view.MyViewPager;
import com.comod.view.magicindicator.MagicIndicator;
import com.comod.view.magicindicator.buildins.commonnavigator.CommonNavigator;
import com.comod.view.magicindicator.buildins.commonnavigator.indicators.LineGradientPagerIndicator;
import com.comod.view.magicindicator.ext.titles.ScaleTransitionPagerTitleView;
import com.makeramen.roundedimageview.RoundedImageView;
import e.c.a.k.n;
import e.c.a.k.s;
import e.c.a.k.u;
import e.c.a.k.v;
import e.f.a.d.a0;
import e.f.b.a.e.c.a.c;
import e.f.b.a.e.c.a.d;
import e.k.a.g;
import h.a.a.l;
import java.util.ArrayList;
import java.util.List;
import me.pzyhe.gdlrup.R;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes.dex */
public class VideoHotRankActivity extends AbsActivity {

    /* renamed from: b  reason: collision with root package name */
    public ImageView f598b;

    /* renamed from: c  reason: collision with root package name */
    public TextView f599c;

    /* renamed from: d  reason: collision with root package name */
    public TextView f600d;

    /* renamed from: e  reason: collision with root package name */
    public MagicIndicator f601e;

    /* renamed from: f  reason: collision with root package name */
    public MyViewPager f602f;

    /* renamed from: g  reason: collision with root package name */
    public List<String> f603g = null;

    /* renamed from: h  reason: collision with root package name */
    public RoundedImageView f604h;

    /* renamed from: i  reason: collision with root package name */
    public ViewFlipper f605i;
    public FrameLayout j;
    public int k;
    public AppBarLayout l;

    /* loaded from: classes.dex */
    public class a extends e.c.a.i.a {
        public a() {
        }

        public /* synthetic */ void a(VideoWithCommentBean videoWithCommentBean, View view) {
            try {
                if (a0.a(videoWithCommentBean)) {
                    u.a().a(VideoHotRankActivity.this, videoWithCommentBean.getId());
                }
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
        }

        @Override // e.c.a.i.a
        public void onNetworkError() {
            super.onNetworkError();
        }

        @Override // e.c.a.i.a
        public void onSuccess(String str, String str2, boolean z, boolean z2) {
            super.onSuccess(str, str2, z, z2);
            try {
                List parseArray = JSON.parseArray(str, VideoWithCommentBean.class);
                if (!(parseArray == null || parseArray.isEmpty())) {
                    final VideoWithCommentBean videoWithCommentBean = (VideoWithCommentBean) parseArray.get(0);
                    if (videoWithCommentBean != null) {
                        if (!TextUtils.isEmpty(videoWithCommentBean.getTitle())) {
                            VideoHotRankActivity.this.f599c.setText(videoWithCommentBean.getTitle());
                        }
                        VideoHotRankActivity.this.f600d.setText(String.format("%s%s", String.valueOf(videoWithCommentBean.getComment()), VideoHotRankActivity.this.getString(R.string.str_hot_talk_hint)));
                        s.c(VideoHotRankActivity.this, videoWithCommentBean.getCover_thumb_url(), VideoHotRankActivity.this.f604h);
                        List<VideoCommentBean> comment_list = videoWithCommentBean.getComment_list();
                        VideoHotRankActivity.this.j.setOnClickListener(new View.OnClickListener() { // from class: e.c.a.c.g2
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                a.this.a(videoWithCommentBean, view);
                            }
                        });
                        if (!(comment_list == null || comment_list.isEmpty())) {
                            for (int i2 = 0; i2 < comment_list.size(); i2++) {
                                View inflate = LayoutInflater.from(VideoHotRankActivity.this).inflate(R.layout.layout_viewflipper_comment, (ViewGroup) null);
                                RoundedImageView roundedImageView = (RoundedImageView) inflate.findViewById(R.id.img_avatar);
                                TextView textView = (TextView) inflate.findViewById(R.id.tv_content);
                                if (comment_list.get(i2) != null) {
                                    String comment = comment_list.get(i2).getComment();
                                    String avatar_url = comment_list.get(i2).getUser().getAvatar_url();
                                    if (!TextUtils.isEmpty(comment)) {
                                        textView.setText(comment);
                                    }
                                    s.b(VideoHotRankActivity.this, avatar_url, roundedImageView);
                                }
                                VideoHotRankActivity.this.f605i.addView(inflate);
                            }
                        }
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
            if (VideoHotRankActivity.this.f603g == null) {
                return 0;
            }
            return VideoHotRankActivity.this.f603g.size();
        }

        @Override // e.f.b.a.e.c.a.a
        public d a(Context context, final int i2) {
            ScaleTransitionPagerTitleView scaleTransitionPagerTitleView = new ScaleTransitionPagerTitleView(context);
            scaleTransitionPagerTitleView.setText((CharSequence) VideoHotRankActivity.this.f603g.get(i2));
            scaleTransitionPagerTitleView.setTextSize(16.0f);
            scaleTransitionPagerTitleView.setNormalColor(VideoHotRankActivity.this.getResources().getColor(R.color.color_80fff));
            scaleTransitionPagerTitleView.setSelectedColor(VideoHotRankActivity.this.getResources().getColor(R.color.white));
            scaleTransitionPagerTitleView.setOnClickListener(new View.OnClickListener() { // from class: e.c.a.c.h2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    b.this.a(i2, view);
                }
            });
            return scaleTransitionPagerTitleView;
        }

        public /* synthetic */ void a(int i2, View view) {
            VideoHotRankActivity.this.f602f.setCurrentItem(i2);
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
            lineGradientPagerIndicator.setGradientColorList(new int[]{VideoHotRankActivity.this.getResources().getColor(R.color.color_cb4aed), VideoHotRankActivity.this.getResources().getColor(R.color.color_5d3ef9)});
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
        try {
            ArrayList arrayList = new ArrayList();
            arrayList.add(VideoHotRankListFragment.a(1, 1));
            arrayList.add(VideoHotRankListFragment.a(2, 1));
            arrayList.add(HotVideoCollectListFragment.newInstance());
            this.f602f.setAdapter(new CommonPagerAdapter(getSupportFragmentManager(), arrayList));
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public final void N() {
        this.f603g = new ArrayList();
        this.f603g.add(n.a((int) R.string.str_hot_like));
        this.f603g.add(n.a((int) R.string.str_hot_video_buy));
        this.f603g.add(n.a((int) R.string.str_hot_video_collect));
    }

    public final void Q() {
        e.c.a.i.d.u(new a());
    }

    public final void R() {
        try {
            CommonNavigator commonNavigator = new CommonNavigator(this);
            commonNavigator.setAdapter(new b());
            this.f601e.setNavigator(commonNavigator);
            e.f.b.a.c.a(this.f601e, this.f602f);
            this.f602f.setCurrentItem(this.k);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public final void U() {
        this.f598b = (ImageView) findViewById(R.id.img_back);
        this.f599c = (TextView) findViewById(R.id.tv_title);
        this.f600d = (TextView) findViewById(R.id.tv_hint);
        this.f601e = (MagicIndicator) findViewById(R.id.indicator);
        this.f602f = (MyViewPager) findViewById(R.id.viewPager);
        this.f598b.setOnClickListener(new View.OnClickListener() { // from class: e.c.a.c.i2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                VideoHotRankActivity.this.a(view);
            }
        });
        this.f604h = (RoundedImageView) findViewById(R.id.img_cover);
        this.f605i = (ViewFlipper) findViewById(R.id.vf_comment);
        this.j = (FrameLayout) findViewById(R.id.layout_hot_video);
        this.l = (AppBarLayout) findViewById(R.id.appBarLayout);
    }

    @l(threadMode = ThreadMode.MAIN)
    public void onChangePositionEvent(PositionChangeEvent positionChangeEvent) {
        try {
            if (positionChangeEvent.getFrom() == 8 || positionChangeEvent.getFrom() == 9) {
                this.l.setExpanded(false, true);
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

    @Override // com.blmvl.blvl.activity.AbsActivity
    public int z() {
        return R.layout.activity_video_hot_rank;
    }

    public static void a(Context context, int i2) {
        Intent intent = new Intent(context, VideoHotRankActivity.class);
        intent.putExtra("index", i2);
        context.startActivity(intent);
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    public void a(Bundle bundle) {
        this.k = getIntent().getIntExtra("index", 0);
        U();
        N();
        G();
        R();
        Q();
        h.a.a.c.d().c(this);
        v.a("BL_VIDEO_HOT_RANK_PAGE");
    }

    public /* synthetic */ void a(View view) {
        finish();
    }
}
