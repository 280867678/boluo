package com.blmvl.blvl.fragment;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import com.alibaba.fastjson.JSON;
import com.blmvl.blvl.bean.VideoBean;
import com.comod.baselib.fragment.AbsLazyFragment;
import com.lzy.okgo.model.HttpParams;
import com.lzy.okgo.model.Progress;
import e.c.a.e.t2;
import e.c.a.k.v;
import e.c.a.k.z;
import e.f.a.b.d;
import e.f.a.d.a0;
import java.util.ArrayList;
import java.util.List;
import me.pzyhe.gdlrup.R;

/* loaded from: classes.dex */
public class TagVideoListFragment extends AbsLazyFragment {

    /* renamed from: e  reason: collision with root package name */
    public String f856e;

    /* renamed from: f  reason: collision with root package name */
    public String f857f;

    /* renamed from: g  reason: collision with root package name */
    public z f858g;

    @Override // com.comod.baselib.fragment.AbsLazyFragment
    public void initView(View view) {
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f856e = arguments.getString(Progress.TAG, "");
            if (!TextUtils.isEmpty(this.f856e)) {
                this.f857f = arguments.getString("type", "newest");
                if (this.f857f.equals("newest")) {
                    v.a("BL_TAG_NEWEST_VIDEO_LIST_PAGE");
                } else if (this.f857f.equals("hottest")) {
                    v.a("BL_TAG_HOTTEST_VIDEO_LIST_PAGE");
                }
                this.f858g = new a(getContext(), view);
            }
        }
    }

    @Override // android.support.v4.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        if (a0.a(this.f858g)) {
            this.f858g.C();
        }
    }

    @Override // com.comod.baselib.fragment.AbsLazyFragment
    public void onLazyLoad() {
        if (a0.a(this.f858g)) {
            this.f858g.E();
        }
    }

    @Override // com.comod.baselib.fragment.AbsFragment
    public int r() {
        return R.layout.layout_abs_recyclerview_list;
    }

    public static TagVideoListFragment a(String str, String str2) {
        TagVideoListFragment tagVideoListFragment = new TagVideoListFragment();
        Bundle bundle = new Bundle();
        bundle.putString(Progress.TAG, str);
        bundle.putString("type", str2);
        tagVideoListFragment.setArguments(bundle);
        return tagVideoListFragment;
    }

    /* loaded from: classes.dex */
    public class a extends z {
        public a(Context context, View view) {
            super(context, view);
        }

        @Override // e.c.a.k.z
        public List<VideoBean> a(String str) {
            try {
                if (!TextUtils.isEmpty(str)) {
                    return JSON.parseArray(str, VideoBean.class);
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
            return new ArrayList();
        }

        @Override // e.c.a.k.z
        public d<VideoBean> b(int i2) {
            return new t2();
        }

        @Override // e.c.a.k.z
        public String b() {
            return "/api/mv/listOfTag";
        }

        @Override // e.c.a.k.z
        public int c() {
            return R.layout.item_video_mid_video_default;
        }

        @Override // e.c.a.k.z
        public String p() {
            return TagVideoListFragment.this.f857f;
        }

        @Override // e.c.a.k.z
        public void a(HttpParams httpParams) {
            super.a(httpParams);
            httpParams.put(Progress.TAG, TagVideoListFragment.this.f856e, new boolean[0]);
            httpParams.put("type", TagVideoListFragment.this.f857f, new boolean[0]);
        }
    }
}
