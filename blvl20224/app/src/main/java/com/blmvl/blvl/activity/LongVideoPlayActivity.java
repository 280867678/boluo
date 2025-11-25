package com.blmvl.blvl.activity;

import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.alibaba.fastjson.JSON;
import com.blmvl.blvl.activity.LongVideoPlayActivity;
import com.blmvl.blvl.bean.AppUser;
import com.blmvl.blvl.bean.UserBean;
import com.blmvl.blvl.bean.VideoBean;
import com.blmvl.blvl.dialog.VideoCommentDialog;
import com.blmvl.blvl.event.ChangeVideoEvent;
import com.blmvl.blvl.videoplayer.LongVideoPlayer;
import com.comod.baselib.view.flow.AutoFlowLayout;
import com.like.LikeButton;
import com.makeramen.roundedimageview.RoundedImageView;
import com.shuyu.gsyvideoplayer.utils.OrientationUtils;
import com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer;
import e.c.a.f.a0;
import e.c.a.f.r0;
import e.c.a.k.n;
import e.c.a.k.p;
import e.c.a.k.s;
import e.c.a.k.v;
import e.f.a.d.m0;
import e.f.a.d.z;
import e.k.a.g;
import e.q.c.a;
import java.util.List;
import me.pzyhe.gdlrup.R;

/* loaded from: classes.dex */
public class LongVideoPlayActivity extends AbsActivity implements View.OnClickListener, e.o.c {

    /* renamed from: b  reason: collision with root package name */
    public LongVideoPlayer f333b;

    /* renamed from: c  reason: collision with root package name */
    public LikeButton f334c;

    /* renamed from: d  reason: collision with root package name */
    public TextView f335d;

    /* renamed from: e  reason: collision with root package name */
    public LinearLayout f336e;

    /* renamed from: f  reason: collision with root package name */
    public TextView f337f;

    /* renamed from: g  reason: collision with root package name */
    public LinearLayout f338g;

    /* renamed from: h  reason: collision with root package name */
    public AutoFlowLayout f339h;

    /* renamed from: i  reason: collision with root package name */
    public TextView f340i;
    public TextView j;
    public VideoBean k;
    public OrientationUtils l;
    public boolean m = false;
    public boolean n = true;
    public e.s.a.d.a o;
    public ImageView p;
    public RoundedImageView q;
    public ImageView r;

    /* loaded from: classes.dex */
    public class a extends e.c.a.h.a<Integer> {
        public a() {
        }

        public void a(Integer num) {
            try {
                int intValue = num.intValue();
                if (intValue == 1) {
                    m0.c(LongVideoPlayActivity.this, LongVideoPlayActivity.this.getResources().getString(R.string.following));
                }
                LongVideoPlayActivity.this.k.getUser().setIs_attention(intValue);
                LongVideoPlayActivity.this.r.setVisibility(intValue == 1 ? 8 : 0);
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    /* loaded from: classes.dex */
    public class b extends e.s.a.f.b {
        public b() {
        }

        @Override // e.s.a.f.b, e.s.a.f.h
        public void i(String str, Object... objArr) {
            super.i(str, objArr);
            try {
                if (LongVideoPlayActivity.this.l != null) {
                    LongVideoPlayActivity.this.l.backToProtVideo();
                }
                LongVideoPlayer longVideoPlayer = (LongVideoPlayer) objArr[1];
                if (longVideoPlayer != null) {
                    longVideoPlayer.setVideoData(LongVideoPlayActivity.this.k);
                    longVideoPlayer.getLockView().setVisibility(8);
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }

        @Override // e.s.a.f.b, e.s.a.f.h
        public void l(String str, Object... objArr) {
            super.l(str, objArr);
            try {
                if (LongVideoPlayActivity.this.l != null) {
                    LongVideoPlayActivity.this.l.setEnable(true);
                }
                LongVideoPlayActivity.this.m = true;
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }

        @Override // e.s.a.f.b, e.s.a.f.h
        public void m(String str, Object... objArr) {
            super.m(str, objArr);
            try {
                LongVideoPlayer longVideoPlayer = (LongVideoPlayer) objArr[1];
                if (longVideoPlayer != null) {
                    longVideoPlayer.setVideoData(LongVideoPlayActivity.this.k);
                    longVideoPlayer.getLockView().setVisibility(0);
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    /* loaded from: classes.dex */
    public class c extends e.f.a.e.d.a<String> {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ List f343b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(List list, List list2) {
            super(list);
            this.f343b = list2;
        }

        @Override // e.f.a.e.d.a
        public View a(int i2) {
            try {
                View inflate = LayoutInflater.from(LongVideoPlayActivity.this).inflate(R.layout.item_index_tag_bg, (ViewGroup) null, false);
                TextView textView = (TextView) inflate.findViewById(R.id.text_tag);
                if (!TextUtils.isEmpty(((String) this.f343b.get(i2)).trim())) {
                    textView.setText(String.format("#%s", ((String) this.f343b.get(i2)).trim()));
                }
                return inflate;
            } catch (Exception e2) {
                e2.printStackTrace();
                return null;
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
            LongVideoPlayActivity.this.finish();
        }

        @Override // e.c.a.i.a
        public void onException(int i2, String str) {
            super.onException(i2, str);
            try {
                if (!TextUtils.isEmpty(str)) {
                    m0.c(LongVideoPlayActivity.this, str);
                }
                LongVideoPlayActivity.this.finish();
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }

        @Override // e.c.a.i.a
        public void onNetworkError() {
            super.onNetworkError();
            LongVideoPlayActivity.this.finish();
        }

        @Override // e.c.a.i.a
        public void onSuccess(String str, String str2, boolean z, boolean z2) {
            super.onSuccess(str, str2, z, z2);
            try {
                LongVideoPlayActivity.this.k = (VideoBean) JSON.parseObject(str, VideoBean.class);
                if (LongVideoPlayActivity.this.k != null) {
                    LongVideoPlayActivity.this.V();
                    String play_url = LongVideoPlayActivity.this.k.getPlay_url();
                    if (!TextUtils.isEmpty(play_url)) {
                        LongVideoPlayActivity.this.f333b.setUp(play_url, true, "");
                        LongVideoPlayActivity.this.f333b.startPlayLogic();
                    } else {
                        LongVideoPlayActivity.this.finish();
                    }
                } else {
                    LongVideoPlayActivity.this.finish();
                }
            } catch (Exception e2) {
                e2.printStackTrace();
                LongVideoPlayActivity.this.finish();
            }
        }
    }

    /* loaded from: classes.dex */
    public class e extends e.c.a.i.a {
        public e() {
        }

        @Override // e.c.a.i.a
        public void onSuccess(String str, String str2, boolean z, boolean z2) {
            super.onSuccess(str, str2, z, z2);
            LongVideoPlayActivity.this.k.setIs_like(1);
            LongVideoPlayActivity.this.k.setLike(LongVideoPlayActivity.this.k.getLike() + 1);
            LongVideoPlayActivity.this.f335d.setText(z.a(String.valueOf(LongVideoPlayActivity.this.k.getLike()), 2));
            h.a.a.c.d().a(new ChangeVideoEvent(LongVideoPlayActivity.this.k.getId(), LongVideoPlayActivity.this.k));
        }
    }

    /* loaded from: classes.dex */
    public class f extends e.c.a.i.a {
        public f() {
        }

        @Override // e.c.a.i.a
        public void onSuccess(String str, String str2, boolean z, boolean z2) {
            super.onSuccess(str, str2, z, z2);
            LongVideoPlayActivity.this.k.setIs_like(0);
            if (LongVideoPlayActivity.this.k.getLike() > 0) {
                LongVideoPlayActivity.this.k.setLike(LongVideoPlayActivity.this.k.getLike() - 1);
            }
            LongVideoPlayActivity.this.f335d.setText(z.a(String.valueOf(LongVideoPlayActivity.this.k.getLike()), 2));
            h.a.a.c.d().a(new ChangeVideoEvent(LongVideoPlayActivity.this.k.getId(), LongVideoPlayActivity.this.k));
        }
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    public void B() {
        super.B();
        g b2 = g.b(this);
        b2.D();
        b2.g(R.color.black);
        b2.c(R.color.black);
        b2.w();
    }

    public final void G() {
        try {
            e.c.a.i.d.a(this.k.getUser().getUid(), new a());
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public final void N() {
        VideoBean videoBean = this.k;
        if (videoBean == null) {
            finish();
        } else {
            e.c.a.i.d.a(videoBean.getId(), new d());
        }
    }

    public final void Q() {
        try {
            this.f339h.a();
            if (this.k.getTags_list() != null && !this.k.getTags_list().isEmpty()) {
                final List<String> subList = this.k.getTags_list().subList(0, Math.min(this.k.getTags_list().size(), 4));
                this.f339h.setAdapter(new c(subList, subList));
                this.f339h.setOnItemClickListener(new AutoFlowLayout.c() { // from class: e.c.a.c.e0
                    @Override // com.comod.baselib.view.flow.AutoFlowLayout.c
                    public final void a(int i2, View view) {
                        LongVideoPlayActivity.this.a(subList, i2, view);
                    }
                });
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public final void R() {
        try {
            this.f333b = (LongVideoPlayer) findViewById(R.id.videoPlayer);
            this.f333b.setLooping(true);
            this.f333b.setShowPauseCover(true);
            this.l = new OrientationUtils(this, this.f333b);
            this.l.setEnable(false);
            this.o = new e.s.a.d.a();
            this.o.setCacheWithPlay(true).setFullHideActionBar(true).setFullHideStatusBar(true).setIsTouchWiget(false).setRotateViewAuto(false).setLockLand(true).setShowFullAnimation(false).setNeedLockFull(true).setEnlargeImageRes(R.mipmap.ic_screen_change).setShrinkImageRes(R.mipmap.ic_screen_change).setLockClickListener(new e.s.a.f.g() { // from class: e.c.a.c.d0
                @Override // e.s.a.f.g
                public final void a(View view, boolean z) {
                    LongVideoPlayActivity.this.a(view, z);
                }
            }).setVideoAllCallBack(new b()).build((StandardGSYVideoPlayer) this.f333b);
            this.f333b.getFullscreenButton().setOnClickListener(new View.OnClickListener() { // from class: e.c.a.c.f0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    LongVideoPlayActivity.this.a(view);
                }
            });
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public final void U() {
        try {
            getWindow().setFlags(8192, 8192);
            this.k = (VideoBean) getIntent().getParcelableExtra("key_video");
            if (this.k == null) {
                finish();
                return;
            }
            R();
            this.f334c = (LikeButton) findViewById(R.id.likeBtn);
            this.f334c.setOnLikeListener(this);
            this.f335d = (TextView) findViewById(R.id.text_like_num);
            this.f336e = (LinearLayout) findViewById(R.id.image_msg);
            this.f336e.setOnClickListener(this);
            this.f337f = (TextView) findViewById(R.id.text_comment_num);
            this.f338g = (LinearLayout) findViewById(R.id.image_share);
            this.f338g.setOnClickListener(this);
            this.f339h = (AutoFlowLayout) findViewById(R.id.layout_tags);
            this.f340i = (TextView) findViewById(R.id.text_name);
            this.j = (TextView) findViewById(R.id.text_video_desc);
            this.p = (ImageView) findViewById(R.id.img_more);
            this.p.setOnClickListener(this);
            this.q = (RoundedImageView) findViewById(R.id.img_avatar);
            this.r = (ImageView) findViewById(R.id.image_following);
            this.r.setOnClickListener(this);
            V();
            v.a("BL_LONG_VIDEO_PAGE");
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public final void V() {
        try {
            if (this.k != null) {
                this.f333b.setVideoData(this.k);
                this.f335d.setText(z.a(this.k.getLike(), 2));
                this.f337f.setText(z.a(this.k.getComment(), 2));
                this.j.setText(n.a(this.k.getTitle()));
                int i2 = 0;
                this.f334c.setLiked(Boolean.valueOf(this.k.getIs_like() == 1));
                Q();
                if (this.k.getUser() != null) {
                    this.f340i.setText(String.format("@%s", n.a(this.k.getUser().getNickname())));
                    s.b(this, n.a(this.k.getUser().getAvatar_url()), this.q);
                    if (this.k.getUser().getUid() == AppUser.getInstance().getUser().getUid()) {
                        this.r.setVisibility(8);
                    } else {
                        ImageView imageView = this.r;
                        if (this.k.getUser().getIs_attention() == 1) {
                            i2 = 8;
                        }
                        imageView.setVisibility(i2);
                    }
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public final void a0() {
        try {
            if (this.k != null) {
                VideoCommentDialog videoCommentDialog = new VideoCommentDialog(this, this.k);
                a.C0114a aVar = new a.C0114a(this);
                aVar.a((Boolean) false);
                aVar.a(videoCommentDialog);
                videoCommentDialog.o();
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public final void b0() {
        try {
            if (this.m && !this.n) {
                this.f333b.startWindowFullscreen(this, true, true);
                if (this.l != null && this.l.getIsLand() != 1) {
                    this.l.resolveByClick();
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public final void c0() {
        try {
            if (this.k != null) {
                p.a(this, new r0(this, this.k.getTitle(), this.k.getCover_thumb_url()));
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @Override // android.support.v4.app.FragmentActivity, android.app.Activity
    public void onBackPressed() {
        OrientationUtils orientationUtils = this.l;
        if (orientationUtils != null) {
            orientationUtils.backToProtVideo();
        }
        if (!e.s.a.c.b(this)) {
            super.onBackPressed();
        }
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x0029 -> B:25:0x0053). Please submit an issue!!! */
    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        try {
            int id = view.getId();
            if (id == R.id.image_msg) {
                try {
                    UserBean user = AppUser.getInstance().getUser();
                    if (user == null || !user.isRealVip()) {
                        m0.c(this, n.a((int) R.string.become_member_to_comment_hint));
                    } else {
                        a0();
                    }
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            } else if (id == R.id.image_share) {
                c0();
            } else if (id == R.id.img_more) {
                p.a(this, new a0(this, this.k));
            } else if (id == R.id.image_following) {
                G();
            }
        } catch (Exception e3) {
            e3.printStackTrace();
        }
    }

    @Override // android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        try {
            if (this.m && !this.n && this.f333b != null && this.l != null) {
                this.f333b.onConfigurationChanged(this, configuration, this.l, true, true);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @Override // com.blmvl.blvl.activity.AbsActivity, android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        try {
            if (this.m) {
                this.f333b.getCurrentPlayer().release();
            }
            if (this.l != null) {
                this.l.releaseListener();
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @Override // android.support.v4.app.FragmentActivity, android.app.Activity
    public void onPause() {
        LongVideoPlayer longVideoPlayer = this.f333b;
        if (longVideoPlayer != null) {
            longVideoPlayer.getCurrentPlayer().onVideoPause();
        }
        super.onPause();
        this.n = true;
    }

    @Override // android.support.v4.app.FragmentActivity, android.app.Activity
    public void onResume() {
        LongVideoPlayer longVideoPlayer = this.f333b;
        if (longVideoPlayer != null) {
            longVideoPlayer.getCurrentPlayer().onVideoResume();
        }
        super.onResume();
        this.n = false;
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    public int z() {
        return R.layout.activity_long_video_play;
    }

    @Override // e.o.c
    public void b(LikeButton likeButton) {
        try {
            if (this.k != null && this.k.getIs_like() == 1) {
                e.c.a.i.d.a(this, 0, this.k.getId(), new f());
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    public void a(Bundle bundle) {
        U();
        UserBean user = AppUser.getInstance().getUser();
        if (this.k.getUser().getUid() == user.getUid()) {
            N();
        } else if (this.k.getCoins() > 0) {
            if (this.k.getIs_pay() == 1) {
                N();
            } else {
                finish();
            }
        } else if (user.getIs_vip() == 1) {
            N();
        } else {
            finish();
        }
    }

    public static void a(Context context, VideoBean videoBean) {
        Intent intent = new Intent(context, LongVideoPlayActivity.class);
        intent.putExtra("key_video", videoBean);
        context.startActivity(intent);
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
            if (this.l != null) {
                this.l.setEnable(!z);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public /* synthetic */ void a(View view) {
        b0();
    }

    public /* synthetic */ void a(List list, int i2, View view) {
        try {
            if (i2 < list.size()) {
                TagVideoActivity.a(this, (String) list.get(i2));
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @Override // e.o.c
    public void a(LikeButton likeButton) {
        try {
            if (this.k != null && this.k.getIs_like() == 0) {
                e.c.a.i.d.a(this, 1, this.k.getId(), new e());
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }
}
