package com.blmvl.blvl.activity;

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import android.support.v4.app.FragmentManager;
import android.support.v4.view.ViewPager;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.alibaba.fastjson.JSON;
import com.blmvl.blvl.activity.VideoDetailInfoActivity;
import com.blmvl.blvl.bean.VideoBean;
import com.blmvl.blvl.bean.VideoDetailBean;
import com.blmvl.blvl.event.CurSelectVideoIdEvent;
import com.blmvl.blvl.fragment.VideoCommentDetailInfoFragment;
import com.blmvl.blvl.fragment.VideoDetailInfoFragment;
import com.blmvl.blvl.videoplayer.HVideoPlayer;
import com.shuyu.gsyvideoplayer.utils.OrientationUtils;
import com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer;
import e.c.a.k.l;
import e.c.a.k.m;
import e.c.a.k.n;
import e.f.a.d.a0;
import e.f.a.d.g;
import e.f.a.d.s;
import e.f.b.a.e.c.a.d;
import java.util.ArrayList;
import java.util.List;
import me.pzyhe.gdlrup.R;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes.dex */
public class VideoDetailInfoActivity extends AbsActivity {

    /* renamed from: b  reason: collision with root package name */
    public HVideoPlayer f588b;

    /* renamed from: c  reason: collision with root package name */
    public LinearLayout f589c;

    /* renamed from: f  reason: collision with root package name */
    public OrientationUtils f592f;

    /* renamed from: g  reason: collision with root package name */
    public e.s.a.d.a f593g;

    /* renamed from: h  reason: collision with root package name */
    public VideoBean f594h;
    public VideoDetailInfoFragment j;
    public VideoCommentDetailInfoFragment k;

    /* renamed from: d  reason: collision with root package name */
    public boolean f590d = false;

    /* renamed from: e  reason: collision with root package name */
    public boolean f591e = true;

    /* renamed from: i  reason: collision with root package name */
    public boolean f595i = false;

    /* loaded from: classes.dex */
    public class a extends g {
        public a(VideoDetailInfoActivity videoDetailInfoActivity, Context context, Activity activity, List list, List list2, List list3, FragmentManager fragmentManager) {
            super(context, activity, list, list2, list3, fragmentManager);
        }

        @Override // e.f.a.d.g
        public d a(Context context, int i2, ViewPager viewPager, List<String> list, List<Integer> list2) {
            return m.a(context, i2, list, viewPager);
        }

        @Override // e.f.a.d.g
        public boolean a() {
            return false;
        }

        @Override // e.f.a.d.g
        public e.f.b.a.e.c.a.c c(Context context) {
            return m.b(context);
        }
    }

    /* loaded from: classes.dex */
    public class b extends e.c.a.i.a {
        public b() {
        }

        @Override // e.c.a.i.a
        public void onError() {
            super.onError();
            VideoDetailInfoActivity.this.f595i = false;
            VideoDetailInfoActivity.this.finish();
        }

        @Override // e.c.a.i.a
        public void onException(int i2, String str) {
            super.onException(i2, str);
            VideoDetailInfoActivity.this.f595i = false;
            VideoDetailInfoActivity.this.finish();
        }

        @Override // e.c.a.i.a
        public void onNetworkError() {
            super.onNetworkError();
            VideoDetailInfoActivity.this.f595i = false;
            VideoDetailInfoActivity.this.finish();
        }

        @Override // e.c.a.i.a
        public void onSuccess(String str, String str2, boolean z, boolean z2) {
            super.onSuccess(str, str2, z, z2);
            VideoDetailInfoActivity.this.f595i = false;
            try {
                if (!TextUtils.isEmpty(str)) {
                    VideoDetailBean videoDetailBean = (VideoDetailBean) JSON.parseObject(str, VideoDetailBean.class);
                    VideoDetailInfoActivity.this.f594h = videoDetailBean.getRow();
                    if (a0.a(VideoDetailInfoActivity.this.f594h)) {
                        VideoDetailInfoActivity.this.f594h.setMy_ticket_number(videoDetailBean.getMy_ticket_number());
                        VideoDetailInfoActivity.this.a(VideoDetailInfoActivity.this.f594h);
                        if (VideoDetailInfoActivity.this.j != null) {
                            VideoDetailInfoActivity.this.j.c(videoDetailBean);
                        }
                        if (VideoDetailInfoActivity.this.k != null) {
                            VideoDetailInfoActivity.this.k.a(videoDetailBean.getRow());
                        }
                    }
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    /* loaded from: classes.dex */
    public class c extends e.s.a.f.b {
        public c() {
        }

        @Override // e.s.a.f.b, e.s.a.f.h
        public void i(String str, Object... objArr) {
            super.i(str, objArr);
            try {
                if (VideoDetailInfoActivity.this.f592f != null) {
                    VideoDetailInfoActivity.this.f592f.backToProtVideo();
                }
                HVideoPlayer hVideoPlayer = (HVideoPlayer) objArr[1];
                if (hVideoPlayer != null) {
                    hVideoPlayer.setVideoData(VideoDetailInfoActivity.this.f594h, false);
                    hVideoPlayer.getLockView().setVisibility(8);
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }

        @Override // e.s.a.f.b, e.s.a.f.h
        public void l(String str, Object... objArr) {
            super.l(str, objArr);
            try {
                if (VideoDetailInfoActivity.this.f592f != null) {
                    VideoDetailInfoActivity.this.f592f.setEnable(true);
                }
                VideoDetailInfoActivity.this.f590d = true;
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }

        @Override // e.s.a.f.b, e.s.a.f.h
        public void m(String str, Object... objArr) {
            super.m(str, objArr);
            try {
                HVideoPlayer hVideoPlayer = (HVideoPlayer) objArr[1];
                if (hVideoPlayer != null) {
                    hVideoPlayer.setVideoData(VideoDetailInfoActivity.this.f594h, false);
                    hVideoPlayer.getLockView().setVisibility(0);
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    public void B() {
        e.k.a.g b2 = e.k.a.g.b(this);
        b2.D();
        b2.a(true, R.color.black);
        b2.g(R.color.black);
        b2.c(R.color.white);
        b2.w();
    }

    public final void G() {
        try {
            this.f588b = (HVideoPlayer) findViewById(R.id.videoPlayer);
            l.a(this, this.f588b);
            this.f588b.setLooping(true);
            this.f588b.setShowPauseCover(true);
            this.f592f = new OrientationUtils(this, this.f588b);
            this.f592f.setEnable(false);
            this.f593g = new e.s.a.d.a();
            this.f593g.setCacheWithPlay(true).setFullHideActionBar(true).setFullHideStatusBar(true).setIsTouchWiget(false).setRotateViewAuto(false).setLockLand(true).setAutoFullWithSize(true).setShowFullAnimation(false).setNeedLockFull(true).setEnlargeImageRes(R.mipmap.ic_enter_fullscreen).setShrinkImageRes(R.mipmap.ic_exit_fullscreen).setLockClickListener(new e.s.a.f.g() { // from class: e.c.a.c.e2
                @Override // e.s.a.f.g
                public final void a(View view, boolean z) {
                    VideoDetailInfoActivity.this.a(view, z);
                }
            }).setVideoAllCallBack(new c()).build((StandardGSYVideoPlayer) this.f588b);
            this.f588b.getFullscreenButton().setOnClickListener(new View.OnClickListener() { // from class: e.c.a.c.d2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    VideoDetailInfoActivity.this.a(view);
                }
            });
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public final void N() {
        try {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            arrayList.add(n.a((int) R.string.str_detail));
            arrayList.add(n.a((int) R.string.str_comment));
            this.j = new VideoDetailInfoFragment();
            arrayList2.add(this.j);
            this.k = new VideoCommentDetailInfoFragment();
            arrayList2.add(this.k);
            new a(this, this, this, arrayList, arrayList2, null, getSupportFragmentManager());
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public final void Q() {
        this.f589c = (LinearLayout) findViewById(R.id.layout_complaint);
        this.f589c.setOnClickListener(new View.OnClickListener() { // from class: e.c.a.c.f2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                VideoDetailInfoActivity.this.b(view);
            }
        });
    }

    public final void R() {
        try {
            if (a0.a(this.f594h)) {
                e.f.a.d.m.a(this, new e.c.a.f.a0(this, this.f594h));
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public final void U() {
        try {
            if (this.f590d && !this.f591e) {
                this.f588b.startWindowFullscreen(this, true, true);
                if (this.f592f != null && this.f592f.getIsLand() != 1) {
                    this.f592f.resolveByClick();
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public final void l(int i2) {
        if (!this.f595i) {
            if (i2 == -1) {
                finish();
                return;
            }
            this.f595i = true;
            e.c.a.i.d.b(i2, new b());
        }
    }

    @Override // android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        try {
            if (this.f590d && !this.f591e && this.f588b != null && this.f592f != null) {
                this.f588b.onConfigurationChanged(this, configuration, this.f592f, true, true);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @h.a.a.l(threadMode = ThreadMode.MAIN)
    public void onCurSelectVideoIdEvent(CurSelectVideoIdEvent curSelectVideoIdEvent) {
        try {
            l(curSelectVideoIdEvent.getVideoId());
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @Override // com.blmvl.blvl.activity.AbsActivity, android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        try {
            if (this.f590d) {
                this.f588b.getCurrentPlayer().release();
            }
            if (this.f592f != null) {
                this.f592f.releaseListener();
            }
            h.a.a.c.d().d(this);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @Override // android.support.v4.app.FragmentActivity, android.app.Activity
    public void onPause() {
        HVideoPlayer hVideoPlayer = this.f588b;
        if (hVideoPlayer != null) {
            hVideoPlayer.getCurrentPlayer().onVideoPause();
        }
        super.onPause();
        this.f591e = true;
    }

    @Override // android.support.v4.app.FragmentActivity, android.app.Activity
    public void onResume() {
        HVideoPlayer hVideoPlayer = this.f588b;
        if (hVideoPlayer != null) {
            hVideoPlayer.getCurrentPlayer().onVideoResume();
        }
        super.onResume();
        this.f591e = false;
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    public int z() {
        return R.layout.activity_video_detail_info;
    }

    public static void a(Context context) {
        s.a(context, VideoDetailInfoActivity.class);
    }

    public /* synthetic */ void b(View view) {
        R();
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    public void a(Bundle bundle) {
        getWindow().setFlags(8192, 8192);
        Q();
        G();
        N();
        h.a.a.c.d().c(this);
    }

    public final void a(VideoBean videoBean) {
        if (!TextUtils.isEmpty(videoBean.getPlay_url())) {
            this.f588b.setVideoData(videoBean, true);
        } else {
            finish();
        }
    }

    public /* synthetic */ void a(View view, boolean z) {
        try {
            if (view instanceof ImageView) {
                if (z) {
                    ((ImageView) view).setImageResource(R.mipmap.ic_lock);
                } else {
                    ((ImageView) view).setImageResource(R.mipmap.ic_unlock);
                }
            }
            if (this.f592f != null) {
                this.f592f.setEnable(!z);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public /* synthetic */ void a(View view) {
        U();
    }
}
