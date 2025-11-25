package com.blmvl.blvl.activity;

import android.os.Bundle;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.blmvl.blvl.activity.ShortVideoPlayActivity;
import com.blmvl.blvl.adapter.ShortVideoPlayAdapter;
import com.blmvl.blvl.bean.VideoBean;
import com.blmvl.blvl.event.ChangeVideoEvent;
import com.blmvl.blvl.event.ChangeVideoListEvent;
import com.blmvl.blvl.event.FollowEvent;
import com.blmvl.blvl.event.PayJumpEvent;
import com.blmvl.blvl.event.PositionChangeEvent;
import com.blmvl.blvl.videoplayer.ShortVideoPlayer;
import com.comod.baselib.list.BaseListViewAdapter;
import com.comod.baselib.view.CustomTextView;
import com.dingmouren.layoutmanagergroup.viewpager.ViewPagerLayoutManager;
import com.like.LikeButton;
import e.c.a.f.l0;
import e.c.a.i.d;
import e.c.a.k.g0;
import e.c.a.k.p;
import e.c.a.k.v;
import e.c.a.k.x;
import e.f.a.d.z;
import e.k.a.g;
import h.a.a.c;
import h.a.a.l;
import java.util.ArrayList;
import java.util.List;
import me.pzyhe.gdlrup.R;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes.dex */
public class ShortVideoPlayActivity extends AbsActivity implements e.h.a.c.a, ShortVideoPlayer.VideoListener {

    /* renamed from: b  reason: collision with root package name */
    public String f485b;

    /* renamed from: c  reason: collision with root package name */
    public int f486c;

    /* renamed from: d  reason: collision with root package name */
    public l0 f487d;

    /* renamed from: e  reason: collision with root package name */
    public ViewPagerLayoutManager f488e;

    /* renamed from: f  reason: collision with root package name */
    public RecyclerView f489f;

    /* renamed from: g  reason: collision with root package name */
    public ShortVideoPlayer f490g;

    /* renamed from: h  reason: collision with root package name */
    public ShortVideoPlayAdapter f491h;

    /* renamed from: i  reason: collision with root package name */
    public int f492i = 0;
    public VideoBean j;

    /* loaded from: classes.dex */
    public class a implements l0.a {
        public a() {
        }

        @Override // e.c.a.f.l0.a
        public void a() {
        }

        @Override // e.c.a.f.l0.a
        public void b() {
            try {
                MyQRCodeActivity.a(ShortVideoPlayActivity.this);
                v.a("BL_VIDEO_DIALOG_SHARE", ShortVideoPlayActivity.this.f485b);
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }

        @Override // e.c.a.f.l0.a
        public void c() {
            try {
                BuyMemberActivity.a(ShortVideoPlayActivity.this);
                v.a("BL_VIDEO_DIALOG_VIP", ShortVideoPlayActivity.this.f485b);
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    /* loaded from: classes.dex */
    public class b extends e.c.a.i.a {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ LikeButton f494a;

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ TextView f495b;

        public b(LikeButton likeButton, TextView textView) {
            this.f494a = likeButton;
            this.f495b = textView;
        }

        @Override // e.c.a.i.a
        public void onSuccess(String str, String str2, boolean z, boolean z2) {
            super.onSuccess(str, str2, z, z2);
            boolean z3 = true;
            ShortVideoPlayActivity.this.j.setIs_like(1);
            ShortVideoPlayActivity.this.j.setLike(ShortVideoPlayActivity.this.j.getLike() + 1);
            LikeButton likeButton = this.f494a;
            if (ShortVideoPlayActivity.this.j.getIs_like() != 1) {
                z3 = false;
            }
            likeButton.setLiked(Boolean.valueOf(z3));
            this.f495b.setText(z.a(String.valueOf(ShortVideoPlayActivity.this.j.getLike()), 2));
            c.d().a(new ChangeVideoEvent(ShortVideoPlayActivity.this.j.getId(), ShortVideoPlayActivity.this.j));
        }
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    public void B() {
        g b2 = g.b(this);
        b2.D();
        b2.g(R.color.black);
        b2.c(R.color.black);
        b2.w();
    }

    public final void G() {
        int i2 = this.f486c;
        if (i2 == 1) {
            this.f485b = "search_video_list";
        } else if (i2 == 2) {
            this.f485b = "video_creator_recommend_head";
        } else if (i2 == 3) {
            this.f485b = "latest_upload_video_list";
        } else if (i2 == 5) {
            this.f485b = "coin_paid_video_list";
        } else if (i2 == 6) {
            this.f485b = "discover_video_list";
        } else if (i2 == 7) {
            this.f485b = "main_video_list";
        } else if (i2 == 8) {
            this.f485b = "hot_play_video_list";
        } else if (i2 == 9) {
            this.f485b = "hot_buy_video_list";
        } else if (i2 == 10) {
            this.f485b = "daily_more_video_list";
        } else if (i2 == 11) {
            this.f485b = "video_hot_talk";
        } else if (i2 == 12) {
            this.f485b = "activity_ad_video";
        } else if (i2 == 13) {
            this.f485b = "personal_video_list";
        } else if (i2 == 14) {
            this.f485b = "personal_like_video_list";
        } else if (i2 == 15) {
            this.f485b = "tag_newest_video_list";
        } else if (i2 == 16) {
            this.f485b = "tag_hottest_video_list";
        } else if (i2 == 18) {
            this.f485b = "work_manage_release_video_list";
        } else if (i2 == 19) {
            this.f485b = "work_manage_hide_video_list";
        } else if (i2 == 17) {
            this.f485b = "collect_video_list";
        } else if (i2 == 20) {
            this.f485b = "video_collect_video_list";
        } else if (i2 >= 100) {
            this.f485b = "coin_video_list";
        }
        v.a("BL_VIDEO_DETAIL", this.f485b);
    }

    @Override // e.h.a.c.a
    public void M() {
        l(this.f492i);
    }

    public final void N() {
        this.f490g = new ShortVideoPlayer(this, 1);
        this.f490g.setListener(this);
    }

    public final void Q() {
        try {
            View childAt = this.f489f.getChildAt(0);
            d.a(this, 1, this.j.getId(), new b((LikeButton) childAt.findViewById(R.id.likeBtn), (TextView) childAt.findViewById(R.id.text_like_num)));
            v.a("BL_VIDEO_LIKE", this.f485b);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public final void R() {
        if (this.f487d == null) {
            this.f487d = new l0(this);
        }
        this.f487d.a(new a());
        p.a(this, this.f487d);
    }

    public final void c(List<VideoBean> list) {
        try {
            this.f489f = (RecyclerView) findViewById(R.id.recyclerView);
            this.f488e = new ViewPagerLayoutManager(this, 1);
            this.f489f.setLayoutManager(this.f488e);
            this.f491h = new ShortVideoPlayAdapter(this.f486c);
            this.f489f.setAdapter(this.f491h);
            this.f491h.refreshAddItems(list);
            this.f489f.scrollToPosition(this.f492i);
            this.f488e.setOnViewPagerListener(this);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public final void d(List<VideoBean> list) {
        try {
            ((ImageView) findViewById(R.id.img_back)).setOnClickListener(new View.OnClickListener() { // from class: e.c.a.c.f1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ShortVideoPlayActivity.this.a(view);
                }
            });
            N();
            c(list);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public final void l(int i2) {
        try {
            FrameLayout frameLayout = (FrameLayout) this.f489f.getChildAt(0).findViewById(R.id.container);
            ViewParent parent = this.f490g.getParent();
            if (parent instanceof FrameLayout) {
                ((FrameLayout) parent).removeView(this.f490g);
            }
            this.j = (VideoBean) this.f491h.getItem(i2);
            if (this.j != null) {
                frameLayout.addView(this.f490g);
                this.f490g.setLooping(true);
                String.valueOf(this.j.getId());
                this.j.getUser().getUid();
                if (x.b().b(this.j)) {
                    String play_url = this.j.getPlay_url();
                    if (!TextUtils.isEmpty(play_url)) {
                        this.f490g.setVideoData(this.j);
                        this.f490g.setUp(play_url, true, "");
                        this.f490g.startPlayLogic();
                        v.a("BL_VIDEO_PLAY", this.f485b);
                        return;
                    }
                    return;
                }
                this.f490g.setVideoData(this.j);
                v.a("BL_VIDEO_WATCH_TIMES_RUN_OUT", this.f485b);
                R();
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @Override // com.blmvl.blvl.videoplayer.ShortVideoPlayer.VideoListener
    public void likeOnclick() {
        try {
            if (this.j != null && this.j.getIs_like() != 1) {
                Q();
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @l(threadMode = ThreadMode.MAIN)
    public void onChangeVideoEvent(ChangeVideoEvent changeVideoEvent) {
        try {
            ArrayList arrayList = (ArrayList) this.f491h.getItems();
            if (!(arrayList == null || arrayList.isEmpty())) {
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    VideoBean videoBean = (VideoBean) arrayList.get(i2);
                    if (videoBean != null && videoBean.getId() == changeVideoEvent.getVid()) {
                        videoBean.setIs_like(changeVideoEvent.getItem().getIs_like());
                        videoBean.setLike(changeVideoEvent.getItem().getLike());
                        videoBean.setIs_pay(changeVideoEvent.getItem().getIs_pay());
                        if (videoBean.getId() == this.j.getId()) {
                            this.f491h.setItemWithoutNotify(i2, videoBean);
                            View childAt = this.f489f.getChildAt(0);
                            LikeButton likeButton = (LikeButton) childAt.findViewById(R.id.likeBtn);
                            CustomTextView customTextView = (CustomTextView) childAt.findViewById(R.id.text_like_num);
                            boolean z = true;
                            if (videoBean.getIs_like() != 1) {
                                z = false;
                            }
                            likeButton.setLiked(Boolean.valueOf(z));
                            customTextView.setText(z.a(videoBean.getLike(), 2));
                        } else {
                            this.f491h.setItem(i2, videoBean);
                        }
                    }
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @l(threadMode = ThreadMode.MAIN)
    public void onChangeVideoListEvent(ChangeVideoListEvent changeVideoListEvent) {
        if (changeVideoListEvent != null) {
            try {
                if (changeVideoListEvent.getFrom() == this.f486c && changeVideoListEvent.getVideoBeanList() != null && !changeVideoListEvent.getVideoBeanList().isEmpty()) {
                    List<VideoBean> videoBeanList = changeVideoListEvent.getVideoBeanList();
                    if (this.f491h != null) {
                        this.f491h.addItems(videoBeanList);
                    }
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    @Override // com.blmvl.blvl.activity.AbsActivity, android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        c.d().d(this);
        ShortVideoPlayer shortVideoPlayer = this.f490g;
        if (shortVideoPlayer != null) {
            shortVideoPlayer.release();
        }
    }

    @l(threadMode = ThreadMode.MAIN)
    public void onFollowEvent(FollowEvent followEvent) {
        ArrayList arrayList = (ArrayList) this.f491h.getItems();
        if (!(arrayList == null || arrayList.isEmpty())) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                if (((VideoBean) arrayList.get(i2)).getUser().getUid() == followEvent.getToUid()) {
                    ((VideoBean) arrayList.get(i2)).getUser().setIs_attention(followEvent.getIsAttention());
                    if (((VideoBean) arrayList.get(i2)).getId() == this.j.getId()) {
                        this.f491h.setItemWithoutNotify(i2, (BaseListViewAdapter.c) arrayList.get(i2));
                        ((ImageView) this.f489f.getChildAt(0).findViewById(R.id.image_following)).setVisibility(followEvent.getIsAttention() == 1 ? 8 : 0);
                    } else {
                        this.f491h.setItem(i2, (BaseListViewAdapter.c) arrayList.get(i2));
                    }
                }
            }
        }
    }

    @Override // android.support.v4.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        ShortVideoPlayer shortVideoPlayer = this.f490g;
        if (shortVideoPlayer != null) {
            shortVideoPlayer.isInPlayingState();
            this.f490g.onVideoPause();
        }
    }

    @l(threadMode = ThreadMode.MAIN)
    public void onPayJumpEvent(PayJumpEvent payJumpEvent) {
        if (payJumpEvent != null) {
            try {
                if (!TextUtils.isEmpty(payJumpEvent.getVid()) && Integer.parseInt(payJumpEvent.getVid()) == this.j.getId()) {
                    p.a(this, new e.c.a.f.z(this));
                    if (this.j != null && this.j.getIs_like() != 1) {
                        Q();
                    }
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    public int z() {
        return R.layout.activity_video_play;
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    public void a(Bundle bundle) {
        getWindow().setFlags(8192, 8192);
        this.f486c = getIntent().getIntExtra("key_from", -1);
        if (this.f486c == -1) {
            finish();
            return;
        }
        List<VideoBean> a2 = g0.a();
        if (a2 == null || a2.isEmpty()) {
            finish();
            return;
        }
        c.d().c(this);
        this.f492i = getIntent().getIntExtra("key_position", 0);
        d(a2);
        G();
    }

    public /* synthetic */ void a(View view) {
        finish();
    }

    @Override // e.h.a.c.a
    public void a(boolean z, int i2) {
        try {
            if (this.f492i == i2) {
                this.f490g.release();
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @Override // e.h.a.c.a
    public void a(int i2, boolean z) {
        if (this.f492i != i2) {
            this.f492i = i2;
            l(i2);
            c.d().a(new PositionChangeEvent(this.f486c, i2));
        }
    }
}
