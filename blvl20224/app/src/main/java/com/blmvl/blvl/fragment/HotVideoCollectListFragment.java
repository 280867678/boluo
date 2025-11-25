package com.blmvl.blvl.fragment;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import com.alibaba.fastjson.JSON;
import com.blmvl.blvl.bean.VideoCollectInfoBean;
import com.comod.baselib.fragment.AbsLazyFragment;
import com.slzhibo.library.utils.litepal.parser.LitePalParser;
import e.c.a.e.r0;
import e.c.a.k.a0;
import e.c.a.k.z;
import e.f.a.b.d;
import e.r.a.a.a.g;
import java.util.ArrayList;
import java.util.List;
import me.pzyhe.gdlrup.R;

/* loaded from: classes.dex */
public class HotVideoCollectListFragment extends AbsLazyFragment {

    /* renamed from: e  reason: collision with root package name */
    public z f773e;

    /* loaded from: classes.dex */
    public class a extends z {
        public a(Context context, View view) {
            super(context, view);
        }

        @Override // e.c.a.k.z
        public List a(String str) {
            ArrayList arrayList = new ArrayList();
            try {
                if (TextUtils.isEmpty(str)) {
                    return arrayList;
                }
                String string = JSON.parseObject(str).getString(LitePalParser.NODE_LIST);
                return !TextUtils.isEmpty(string) ? JSON.parseArray(string, VideoCollectInfoBean.class) : arrayList;
            } catch (Exception e2) {
                e2.printStackTrace();
                return arrayList;
            }
        }

        @Override // e.c.a.k.z
        public d<VideoCollectInfoBean> b(int i2) {
            return new r0();
        }

        @Override // e.c.a.k.z
        public String b() {
            return "/api/usertopic/popular";
        }

        @Override // e.c.a.k.z
        public int c() {
            return R.layout.item_video_mid_video_default;
        }

        @Override // e.c.a.k.z
        public g o() {
            return a0.a(HotVideoCollectListFragment.this.getContext(), R.mipmap.icon_down_arrow_white, R.color.white, R.color.transparent);
        }

        @Override // e.c.a.k.z
        public String p() {
            return "get_hot_video_collect_list";
        }

        @Override // e.c.a.k.z
        public boolean v() {
            return false;
        }
    }

    public static HotVideoCollectListFragment newInstance() {
        return new HotVideoCollectListFragment();
    }

    @Override // com.comod.baselib.fragment.AbsLazyFragment
    public void initView(View view) {
        this.f773e = new a(getContext(), view);
    }

    @Override // android.support.v4.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        if (e.f.a.d.a0.a(this.f773e)) {
            this.f773e.C();
        }
    }

    @Override // com.comod.baselib.fragment.AbsLazyFragment
    public void onLazyLoad() {
        if (e.f.a.d.a0.a(this.f773e)) {
            this.f773e.E();
        }
    }

    @Override // com.comod.baselib.fragment.AbsFragment
    public int r() {
        return R.layout.layout_abs_recyclerview_list;
    }
}
