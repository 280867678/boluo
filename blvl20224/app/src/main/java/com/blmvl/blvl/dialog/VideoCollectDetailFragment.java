package com.blmvl.blvl.dialog;

import android.os.Bundle;
import android.support.v4.app.DialogFragment;
import android.support.v4.app.Fragment;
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
import com.blmvl.blvl.activity.HomePageActivity;
import com.blmvl.blvl.adapter.VideoCollectVideoListAdapter;
import com.blmvl.blvl.bean.VideoBean;
import com.blmvl.blvl.bean.VideoCollectBean;
import com.comod.baselib.fragment.AbsFragment;
import com.comod.baselib.list.BaseListViewAdapter;
import com.comod.baselib.view.CustomTextView;
import com.makeramen.roundedimageview.RoundedImageView;
import e.c.a.i.d;
import e.c.a.k.n;
import e.c.a.k.s;
import e.c.a.k.u;
import e.f.a.d.a0;
import e.f.a.d.m0;
import e.f.a.d.q0;
import e.f.a.d.z;
import me.pzyhe.gdlrup.R;

/* loaded from: classes.dex */
public class VideoCollectDetailFragment extends AbsFragment implements View.OnClickListener, BaseListViewAdapter.a<VideoBean> {

    /* renamed from: b  reason: collision with root package name */
    public RoundedImageView f703b;

    /* renamed from: c  reason: collision with root package name */
    public TextView f704c;

    /* renamed from: d  reason: collision with root package name */
    public RoundedImageView f705d;

    /* renamed from: e  reason: collision with root package name */
    public TextView f706e;

    /* renamed from: f  reason: collision with root package name */
    public CustomTextView f707f;

    /* renamed from: g  reason: collision with root package name */
    public TextView f708g;

    /* renamed from: h  reason: collision with root package name */
    public LinearLayout f709h;

    /* renamed from: i  reason: collision with root package name */
    public RecyclerView f710i;
    public VideoCollectVideoListAdapter j;
    public ImageView k;
    public TextView l;
    public int m;
    public LinearLayout n;
    public View o;
    public VideoCollectBean p;

    /* loaded from: classes.dex */
    public class a extends e.c.a.i.a {
        public a() {
        }

        @Override // e.c.a.i.a
        public void onError() {
            super.onError();
            VideoCollectDetailFragment.this.t();
            VideoCollectDetailFragment.this.o.setVisibility(8);
        }

        @Override // e.c.a.i.a
        public void onException(int i2, String str) {
            super.onException(i2, str);
            if (!TextUtils.isEmpty(str)) {
                m0.c(VideoCollectDetailFragment.this.getContext(), str);
            }
            VideoCollectDetailFragment.this.t();
            VideoCollectDetailFragment.this.o.setVisibility(8);
        }

        @Override // e.c.a.i.a
        public void onNetworkError() {
            super.onNetworkError();
            VideoCollectDetailFragment.this.t();
            VideoCollectDetailFragment.this.o.setVisibility(8);
        }

        @Override // e.c.a.i.a
        public void onSuccess(String str, String str2, boolean z, boolean z2) {
            super.onSuccess(str, str2, z, z2);
            try {
                VideoCollectDetailFragment.this.o.setVisibility(8);
                VideoCollectDetailFragment.this.a(str);
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    /* loaded from: classes.dex */
    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            HomePageActivity.a(VideoCollectDetailFragment.this.getContext(), VideoCollectDetailFragment.this.p.getInfo().getUser().getUid());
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
                m0.c(VideoCollectDetailFragment.this.getContext(), str);
            }
        }

        @Override // e.c.a.i.a
        public void onSuccess(String str, String str2, boolean z, boolean z2) {
            int i2;
            super.onSuccess(str, str2, z, z2);
            try {
                String string = JSON.parseObject(str).getString("status");
                int like_count = VideoCollectDetailFragment.this.p.getInfo().getLike_count();
                if (string.equals("set")) {
                    VideoCollectDetailFragment.this.c(1);
                    i2 = like_count + 1;
                } else {
                    VideoCollectDetailFragment.this.c(0);
                    i2 = like_count - 1;
                }
                VideoCollectDetailFragment.this.p.getInfo().setLike_count(i2);
                VideoCollectDetailFragment.this.b(i2);
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    public static VideoCollectDetailFragment d(int i2) {
        VideoCollectDetailFragment videoCollectDetailFragment = new VideoCollectDetailFragment();
        Bundle bundle = new Bundle();
        bundle.putInt("VIDEO_COLLECT_ID", i2);
        videoCollectDetailFragment.setArguments(bundle);
        return videoCollectDetailFragment;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        v();
    }

    @Override // com.comod.baselib.fragment.AbsFragment
    public int r() {
        return R.layout.fragment_video_collect_detail;
    }

    public final void t() {
        Fragment parentFragment = getParentFragment();
        if (parentFragment != null) {
            ((DialogFragment) parentFragment).dismiss();
        }
    }

    public final void v() {
        d.k(this.m, new c());
    }

    public final void c(int i2) {
        if (i2 == 1) {
            this.k.setImageResource(R.mipmap.ic_collect_liked);
            this.l.setText(getResources().getString(R.string.str_liked));
            return;
        }
        this.k.setImageResource(R.mipmap.ic_collect_like);
        this.l.setText(getResources().getString(R.string.str_like_collect));
    }

    public final void b(View view) {
        try {
            this.f703b = (RoundedImageView) view.findViewById(R.id.img_cover);
            this.f704c = (TextView) view.findViewById(R.id.tv_collect_title);
            this.f705d = (RoundedImageView) view.findViewById(R.id.img_avatar);
            this.f706e = (TextView) view.findViewById(R.id.tv_name);
            this.f707f = (CustomTextView) view.findViewById(R.id.tv_num);
            this.f708g = (TextView) view.findViewById(R.id.tv_intro);
            this.f709h = (LinearLayout) view.findViewById(R.id.layout_like_collect);
            this.f709h.setOnClickListener(this);
            this.f710i = (RecyclerView) view.findViewById(R.id.recyclerView);
            LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext());
            linearLayoutManager.setOrientation(1);
            this.f710i.setLayoutManager(linearLayoutManager);
            this.j = new VideoCollectVideoListAdapter();
            this.f710i.setAdapter(this.j);
            this.j.setOnItemClickListener(this);
            this.k = (ImageView) view.findViewById(R.id.img_like_tag);
            this.l = (TextView) view.findViewById(R.id.tv_like_hint);
            this.n = (LinearLayout) view.findViewById(R.id.layout_user_info);
            this.o = view.findViewById(R.id.view_loading);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @Override // com.comod.baselib.fragment.AbsFragment
    public void a(View view) {
        try {
            this.m = getArguments().getInt("VIDEO_COLLECT_ID", -1);
            if (this.m != -1) {
                b(view);
                a(this.m);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public final void a(int i2) {
        this.o.setVisibility(0);
        d.j(i2, new a());
    }

    public final void a(String str) {
        try {
            if (!TextUtils.isEmpty(str)) {
                this.p = (VideoCollectBean) JSON.parseObject(str, VideoCollectBean.class);
                if (this.p != null) {
                    if (this.p.getInfo() != null) {
                        s.b(q0.a(this.p.getInfo().getImage_url()), this.f703b, (int) R.drawable.bg_cover_default_horizontal);
                        this.f704c.setText(n.a(this.p.getInfo().getTitle()));
                        s.b(getContext(), this.p.getInfo().getUser().getAvatar_url(), this.f705d);
                        this.f706e.setText(this.p.getInfo().getUser().getNickname());
                        b(this.p.getInfo().getLike_count());
                        String format = String.format("合集简介：%s", this.p.getInfo().getDesp());
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                        spannableStringBuilder.append((CharSequence) format);
                        spannableStringBuilder.setSpan(new ForegroundColorSpan(-10066330), 5, format.length(), 33);
                        this.f708g.setText(spannableStringBuilder);
                        this.n.setOnClickListener(new b());
                    }
                    if (this.p.getList() != null) {
                        this.j.refreshAddItems(this.p.getList());
                    }
                    c(this.p.getInfo().getIs_like());
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public final void b(int i2) {
        this.f707f.setText(String.format("%s人喜欢ㆍ共%s集", z.a(i2, 1), String.valueOf(this.p.getInfo().getVideo_count())));
    }

    /* renamed from: b */
    public void a(View view, VideoBean videoBean, int i2) {
        try {
            if (a0.a(videoBean)) {
                u.a().a(getContext(), videoBean.getId());
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }
}
