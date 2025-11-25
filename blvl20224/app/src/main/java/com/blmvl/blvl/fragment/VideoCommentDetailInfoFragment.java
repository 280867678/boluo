package com.blmvl.blvl.fragment;

import android.app.Dialog;
import android.content.Context;
import android.support.transition.Transition;
import android.support.v7.app.AppCompatActivity;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.alibaba.fastjson.JSON;
import com.blmvl.blvl.activity.BuyMemberActivity;
import com.blmvl.blvl.bean.AppUser;
import com.blmvl.blvl.bean.SaoTalkOptionBean;
import com.blmvl.blvl.bean.UserBean;
import com.blmvl.blvl.bean.VideoBean;
import com.blmvl.blvl.bean.VideoCommentBean;
import com.blmvl.blvl.dialog.CommentEditTextDialog;
import com.blmvl.blvl.fragment.VideoCommentDetailInfoFragment;
import com.comod.baselib.fragment.AbsLazyFragment;
import com.lzy.okgo.model.HttpParams;
import e.c.a.e.i2;
import e.c.a.k.n;
import e.c.a.k.p;
import e.c.a.k.z;
import e.f.a.d.a0;
import e.f.a.d.m0;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import me.pzyhe.gdlrup.R;

/* loaded from: classes.dex */
public class VideoCommentDetailInfoFragment extends AbsLazyFragment {

    /* renamed from: e  reason: collision with root package name */
    public z f859e;

    /* renamed from: f  reason: collision with root package name */
    public VideoBean f860f;

    /* renamed from: g  reason: collision with root package name */
    public View f861g;

    /* renamed from: h  reason: collision with root package name */
    public LinearLayout f862h;

    /* renamed from: i  reason: collision with root package name */
    public TextView f863i;

    /* loaded from: classes.dex */
    public class c implements p.c {
        public c() {
        }

        @Override // e.c.a.k.p.c
        public void a() {
        }

        @Override // e.c.a.k.p.d
        public void a(Dialog dialog, String str) {
            try {
                BuyMemberActivity.a(VideoCommentDetailInfoFragment.this.getContext());
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }

        @Override // e.c.a.k.p.b
        public void b() {
        }
    }

    /* loaded from: classes.dex */
    public class d extends e.c.a.i.a {
        public d() {
        }

        @Override // e.c.a.i.a
        public void onException(int i2, String str) {
            super.onException(i2, str);
            if (!TextUtils.isEmpty(str)) {
                m0.c(VideoCommentDetailInfoFragment.this.getContext(), str);
            }
        }

        @Override // e.c.a.i.a
        public void onSuccess(String str, String str2, boolean z, boolean z2) {
            super.onSuccess(str, str2, z, z2);
            try {
                m0.c(VideoCommentDetailInfoFragment.this.getContext(), VideoCommentDetailInfoFragment.this.getString(R.string.comment_success));
                if (a0.a(VideoCommentDetailInfoFragment.this.f859e)) {
                    VideoCommentDetailInfoFragment.this.f859e.E();
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    @Override // com.comod.baselib.fragment.AbsLazyFragment
    public void initView(View view) {
        this.f861g = view;
        b(view);
    }

    @Override // com.comod.baselib.fragment.AbsLazyFragment
    public void onLazyLoad() {
    }

    @Override // com.comod.baselib.fragment.AbsFragment
    public int r() {
        return R.layout.layout_video_comment_detail_info;
    }

    public final void v() {
        p.a(getContext(), n.a((int) R.string.str_tips), n.a((int) R.string.become_member_to_comment_hint), n.a((int) R.string.no_need), n.a((int) R.string.str_become_vip), false, false, new c());
    }

    /* loaded from: classes.dex */
    public class a extends z<VideoCommentBean> {
        public a(Context context, View view) {
            super(context, view);
        }

        @Override // e.c.a.k.z
        public List<VideoCommentBean> a(String str) {
            ArrayList arrayList = new ArrayList();
            try {
                return !TextUtils.isEmpty(str) ? JSON.parseArray(str, VideoCommentBean.class) : arrayList;
            } catch (Exception e2) {
                e2.printStackTrace();
                return arrayList;
            }
        }

        @Override // e.c.a.k.z
        public e.f.a.b.d<VideoCommentBean> b(int i2) {
            i2 i2Var = new i2(new i2.c() { // from class: e.c.a.g.s0
                @Override // e.c.a.e.i2.c
                public final void a() {
                    a.this.E();
                }
            });
            i2Var.a(VideoCommentDetailInfoFragment.this.f860f);
            return i2Var;
        }

        @Override // e.c.a.k.z
        public String p() {
            return "getVideoCommentList";
        }

        @Override // e.c.a.k.z
        public boolean s() {
            return true;
        }

        @Override // e.c.a.k.z
        public String b() {
            return e.f.a.d.c.a("/api/comments/list");
        }

        @Override // e.c.a.k.z
        public void a(HttpParams httpParams) {
            super.a(httpParams);
            if (a0.a(VideoCommentDetailInfoFragment.this.f860f)) {
                httpParams.put(Transition.MATCH_ID_STR, VideoCommentDetailInfoFragment.this.f860f.getId(), new boolean[0]);
            }
        }
    }

    public final void b(View view) {
        this.f862h = (LinearLayout) view.findViewById(R.id.layout_comment);
        this.f862h.setOnClickListener(new View.OnClickListener() { // from class: e.c.a.g.c0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                VideoCommentDetailInfoFragment.this.c(view2);
            }
        });
        this.f863i = (TextView) view.findViewById(R.id.tv_comment_hint);
        UserBean user = AppUser.getInstance().getUser();
        if (user == null || !user.isRealVip()) {
            this.f863i.setText(getString(R.string.str_not_vip_comment_hint));
        } else {
            this.f863i.setText(getString(R.string.str_vip_comment_hint));
        }
    }

    public /* synthetic */ void c(View view) {
        a(false, "");
    }

    public void a(VideoBean videoBean) {
        this.f860f = videoBean;
        this.f859e = new a(getContext(), this.f861g);
        this.f859e.E();
    }

    public void a(boolean z, String str) {
        try {
            new CommentEditTextDialog((Context) Objects.requireNonNull(getContext()), z, str, new b()).show(((AppCompatActivity) Objects.requireNonNull(getActivity())).getSupportFragmentManager(), "dialog");
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* loaded from: classes.dex */
    public class b implements CommentEditTextDialog.b {
        public b() {
        }

        @Override // com.blmvl.blvl.dialog.CommentEditTextDialog.b
        public void a(String str) {
            try {
                if (!TextUtils.isEmpty(str)) {
                    UserBean user = AppUser.getInstance().getUser();
                    if (user == null || !user.isRealVip()) {
                        VideoCommentDetailInfoFragment.this.v();
                        e.q.c.f.b.a(VideoCommentDetailInfoFragment.this.f861g);
                    } else {
                        VideoCommentDetailInfoFragment.this.a(VideoCommentDetailInfoFragment.this.f860f.getId(), str, 0);
                    }
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }

        @Override // com.blmvl.blvl.dialog.CommentEditTextDialog.b
        public void a(SaoTalkOptionBean saoTalkOptionBean) {
            try {
                VideoCommentDetailInfoFragment.this.a(VideoCommentDetailInfoFragment.this.f860f.getId(), saoTalkOptionBean.getTips(), saoTalkOptionBean.getId());
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    public final void a(int i2, String str, int i3) {
        e.c.a.i.d.a(i2, str, i3, new d());
    }
}
