package com.blmvl.blvl.dialog;

import android.app.Dialog;
import android.content.Context;
import android.support.annotation.NonNull;
import android.support.v7.app.AppCompatActivity;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.alibaba.fastjson.JSON;
import com.blmvl.blvl.activity.BuyMemberActivity;
import com.blmvl.blvl.bean.AppUser;
import com.blmvl.blvl.bean.SaoTalkOptionBean;
import com.blmvl.blvl.bean.UserBean;
import com.blmvl.blvl.bean.VideoBean;
import com.blmvl.blvl.bean.VideoCommentBean;
import com.blmvl.blvl.dialog.CommentEditTextDialog;
import com.blmvl.blvl.dialog.VideoCommentDialog;
import com.comod.baselib.view.MultipleStatusLayout;
import com.lxj.xpopup.core.BottomPopupView;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import e.c.a.k.a0;
import e.c.a.k.n;
import e.c.a.k.p;
import e.c.a.k.v;
import e.f.a.d.m0;
import e.f.a.d.z;
import e.r.a.a.a.j;
import java.util.List;
import me.pzyhe.gdlrup.R;

/* loaded from: classes.dex */
public class VideoCommentDialog extends BottomPopupView implements e.r.a.a.e.d, e.r.a.a.e.b {
    public RecyclerView p;
    public SmartRefreshLayout q;
    public TextView s;
    public VideoBean t;
    public TextView u;
    public MultipleStatusLayout v;
    public int r = 1;
    public boolean w = false;
    public boolean x = true;

    /* loaded from: classes.dex */
    public class b implements p.c {
        public b() {
        }

        @Override // e.c.a.k.p.c
        public void a() {
        }

        @Override // e.c.a.k.p.d
        public void a(Dialog dialog, String str) {
            try {
                BuyMemberActivity.a(VideoCommentDialog.this.getContext());
                VideoCommentDialog.this.c();
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }

        @Override // e.c.a.k.p.b
        public void b() {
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
                m0.c(VideoCommentDialog.this.getContext(), str);
            }
        }

        @Override // e.c.a.i.a
        public void onSuccess(String str, String str2, boolean z, boolean z2) {
            super.onSuccess(str, str2, z, z2);
            try {
                m0.c(VideoCommentDialog.this.getContext(), VideoCommentDialog.this.getContext().getResources().getString(R.string.comment_success));
                VideoCommentDialog.this.s();
            } catch (Exception e2) {
                e2.printStackTrace();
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
            VideoCommentDialog.this.q();
        }

        @Override // e.c.a.i.a
        public void onException(int i2, String str) {
            super.onException(i2, str);
            VideoCommentDialog.this.q();
        }

        @Override // e.c.a.i.a
        public void onNetworkError() {
            super.onNetworkError();
            VideoCommentDialog.this.q();
        }

        @Override // e.c.a.i.a
        public void onSuccess(String str, String str2, boolean z, boolean z2) {
            super.onSuccess(str, str2, z, z2);
            try {
                VideoCommentDialog.this.q();
                List parseArray = JSON.parseArray(str, VideoCommentBean.class);
                if (parseArray == null || parseArray.isEmpty()) {
                    VideoCommentDialog.this.q.d(false);
                    VideoCommentDialog.this.q.g();
                    VideoCommentDialog.this.x = false;
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    public VideoCommentDialog(@NonNull Context context, VideoBean videoBean) {
        super(context);
        this.t = videoBean;
    }

    public void getCommentList() {
        try {
            this.v.a();
            e.c.a.i.d.c(this.t.getId(), this.r, new d());
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @Override // com.lxj.xpopup.core.BottomPopupView, com.lxj.xpopup.core.BasePopupView
    public int getImplLayoutId() {
        return R.layout.custom_bottom_comment_popup;
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public int getMaxHeight() {
        return (int) (e.q.c.f.c.b(getContext()) * 0.6f);
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public void l() {
        super.l();
        try {
            if (this.t != null) {
                this.s = (TextView) findViewById(R.id.text_comment);
                this.u = (TextView) findViewById(R.id.tv_context);
                this.p = (RecyclerView) findViewById(R.id.recyclerView);
                this.q = (SmartRefreshLayout) findViewById(R.id.smartRefreshLayout);
                this.q.a(a0.b(getContext()));
                this.q.a(a0.a(getContext()));
                findViewById(R.id.image_close).setOnClickListener(new View.OnClickListener() { // from class: e.c.a.f.u
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        VideoCommentDialog.this.a(view);
                    }
                });
                this.p.setLayoutManager(new LinearLayoutManager(getContext()));
                this.u.setOnClickListener(new View.OnClickListener() { // from class: e.c.a.f.s
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        VideoCommentDialog.this.b(view);
                    }
                });
                this.s.setText(String.format("%s條評論", z.a(this.t.getComment(), 1)));
                this.q.a((e.r.a.a.e.d) this);
                this.q.a((e.r.a.a.e.b) this);
                v.a("BL_DIALOG_VIDEO_COMMENT");
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public void n() {
        super.n();
        try {
            this.v = (MultipleStatusLayout) findViewById(R.id.multipleStatusLayout);
            this.v.a(R.layout.layout_empty_view, MultipleStatusLayout.q);
            this.v.b(R.layout.layout_error_view, MultipleStatusLayout.q);
            this.v.d(R.layout.layout_no_network_view, MultipleStatusLayout.q);
            this.v.a();
            this.v.setOnRetryClickListener(new View.OnClickListener() { // from class: e.c.a.f.t
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    VideoCommentDialog.this.c(view);
                }
            });
            this.q.a();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public final void q() {
        this.w = false;
        this.q.d();
        this.q.b();
    }

    public void r() {
        if (!this.w && this.x) {
            this.w = true;
            getCommentList();
        }
    }

    public final void s() {
        if (!this.w) {
            this.w = true;
            this.r = 1;
            this.q.d(true);
            this.q.g();
            this.x = true;
            getCommentList();
        }
    }

    public final void t() {
        p.a(getContext(), n.a((int) R.string.str_tips), n.a((int) R.string.become_member_to_comment_hint), n.a((int) R.string.no_need), n.a((int) R.string.str_become_vip), false, false, new b());
    }

    public /* synthetic */ void b(View view) {
        a(false, "");
    }

    public /* synthetic */ void c(View view) {
        s();
    }

    public /* synthetic */ void a(View view) {
        c();
    }

    @Override // e.r.a.a.e.d
    public void b(j jVar) {
        s();
    }

    public void a(boolean z, String str) {
        try {
            new CommentEditTextDialog(getContext(), z, str, new a()).show(((AppCompatActivity) getContext()).getSupportFragmentManager(), "dialog");
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* loaded from: classes.dex */
    public class a implements CommentEditTextDialog.b {
        public a() {
        }

        @Override // com.blmvl.blvl.dialog.CommentEditTextDialog.b
        public void a(String str) {
            try {
                if (!TextUtils.isEmpty(str)) {
                    UserBean user = AppUser.getInstance().getUser();
                    if (user == null || !user.isRealVip()) {
                        VideoCommentDialog.this.t();
                        e.q.c.f.b.a(VideoCommentDialog.this);
                    } else {
                        VideoCommentDialog.this.a(VideoCommentDialog.this.t.getId(), str, 0);
                    }
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }

        @Override // com.blmvl.blvl.dialog.CommentEditTextDialog.b
        public void a(SaoTalkOptionBean saoTalkOptionBean) {
            try {
                VideoCommentDialog.this.a(VideoCommentDialog.this.t.getId(), saoTalkOptionBean.getTips(), saoTalkOptionBean.getId());
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    public final void a(int i2, String str, int i3) {
        e.c.a.i.d.a(i2, str, i3, new c());
    }

    @Override // e.r.a.a.e.b
    public void a(j jVar) {
        r();
    }
}
