package com.blmvl.blvl.fragment;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.blmvl.blvl.bean.BannerDataBean;
import com.blmvl.blvl.bean.HomeTabItem;
import com.blmvl.blvl.bean.VideoBean;
import com.blmvl.blvl.event.FollowEvent;
import com.comod.baselib.bean.AdBannerBean;
import com.comod.baselib.fragment.AbsLazyFragment;
import com.comod.baselib.list.BaseListViewAdapter;
import com.lzy.okgo.model.HttpParams;
import com.slzhibo.library.utils.litepal.parser.LitePalParser;
import e.c.a.e.b2;
import e.c.a.e.v2;
import e.c.a.k.z;
import e.f.a.b.d;
import e.f.a.d.a0;
import e.f.a.d.q0;
import e.f.a.d.v;
import h.a.a.c;
import h.a.a.l;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import me.pzyhe.gdlrup.R;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes.dex */
public class VideoSortFragment extends AbsLazyFragment {

    /* renamed from: e  reason: collision with root package name */
    public z f910e;

    /* renamed from: f  reason: collision with root package name */
    public HomeTabItem f911f;

    public final void b(View view) {
        this.f910e = new a(getContext(), view);
    }

    @Override // com.comod.baselib.fragment.AbsLazyFragment
    public void initView(View view) {
        if (getArguments() != null) {
            this.f911f = (HomeTabItem) getArguments().getParcelable("data_bean");
            if (this.f911f != null) {
                b(view);
                c.d().c(this);
            }
        }
    }

    @Override // android.support.v4.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        if (a0.a(this.f910e)) {
            this.f910e.C();
        }
        c.d().d(this);
    }

    @l(threadMode = ThreadMode.MAIN)
    public void onFollowEvent(FollowEvent followEvent) {
        VideoBean videoBean;
        try {
            BaseListViewAdapter h2 = this.f910e.h();
            if (!(h2 == null || h2.getItems().isEmpty())) {
                List items = h2.getItems();
                for (int i2 = 0; i2 < items.size(); i2++) {
                    if (((BaseListViewAdapter.c) items.get(i2)).getViewRenderType() == 2 && (videoBean = (VideoBean) h2.getItems().get(i2)) != null && videoBean.getUser().getUid() == followEvent.getToUid()) {
                        videoBean.getUser().setIs_attention(followEvent.getIsAttention());
                        h2.notifyItemChanged(i2);
                    }
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @Override // com.comod.baselib.fragment.AbsLazyFragment
    public void onLazyLoad() {
        if (a0.a(this.f910e)) {
            this.f910e.E();
        }
    }

    @Override // com.comod.baselib.fragment.AbsFragment
    public int r() {
        return R.layout.layout_abs_recyclerview_list;
    }

    /* loaded from: classes.dex */
    public class a extends z {
        public a(Context context, View view) {
            super(context, view);
        }

        @Override // e.c.a.k.z
        public List a(String str) {
            ArrayList arrayList = new ArrayList();
            try {
                VideoSortFragment.this.b(str, arrayList);
            } catch (Exception e2) {
                e2.printStackTrace();
            }
            return arrayList;
        }

        @Override // e.c.a.k.z
        public d b(int i2) {
            if (i2 == 1) {
                return new v2();
            }
            return new b2();
        }

        @Override // e.c.a.k.z
        public int c() {
            return R.layout.layout_list_big_cover_view_default;
        }

        @Override // e.c.a.k.z
        public String p() {
            return String.format("%s", q0.a(VideoSortFragment.this.f911f.getType()));
        }

        @Override // e.c.a.k.z
        public boolean s() {
            return true;
        }

        @Override // e.c.a.k.z
        public String b() {
            return e.f.a.d.c.a(q0.a(VideoSortFragment.this.f911f.getApi()));
        }

        @Override // e.c.a.k.z
        public void a(HttpParams httpParams) {
            super.a(httpParams);
            try {
                if (!(VideoSortFragment.this.f911f == null || TextUtils.isEmpty(VideoSortFragment.this.f911f.getParams()))) {
                    for (Map.Entry entry : ((HashMap) JSON.parseObject(VideoSortFragment.this.f911f.getParams(), HashMap.class)).entrySet()) {
                        httpParams.put((String) entry.getKey(), ((Integer) entry.getValue()).intValue(), new boolean[0]);
                    }
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    public final void b(String str, List list) {
        try {
            if (!TextUtils.isEmpty(str)) {
                JSONObject parseObject = JSON.parseObject(str);
                if (parseObject.containsKey("banner")) {
                    String string = parseObject.getString("banner");
                    if (!TextUtils.isEmpty(string)) {
                        List<AdBannerBean> parseArray = JSON.parseArray(string, AdBannerBean.class);
                        if (!v.a(parseArray)) {
                            BannerDataBean bannerDataBean = new BannerDataBean();
                            bannerDataBean.setViewRenderType(1);
                            bannerDataBean.setAdBannerBeans(parseArray);
                            list.add(bannerDataBean);
                        }
                    }
                }
                if (parseObject.containsKey(LitePalParser.NODE_LIST)) {
                    String string2 = parseObject.getString(LitePalParser.NODE_LIST);
                    if (!TextUtils.isEmpty(string2)) {
                        List<VideoBean> parseArray2 = JSON.parseArray(string2, VideoBean.class);
                        if (!v.a(parseArray2)) {
                            for (VideoBean videoBean : parseArray2) {
                                videoBean.setViewRenderType(2);
                            }
                            list.addAll(parseArray2);
                        }
                    }
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public static VideoSortFragment a(HomeTabItem homeTabItem) {
        VideoSortFragment videoSortFragment = new VideoSortFragment();
        Bundle bundle = new Bundle();
        bundle.putParcelable("data_bean", homeTabItem);
        videoSortFragment.setArguments(bundle);
        return videoSortFragment;
    }
}
