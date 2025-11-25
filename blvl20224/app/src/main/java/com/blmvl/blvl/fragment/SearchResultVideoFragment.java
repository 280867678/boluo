package com.blmvl.blvl.fragment;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import com.alibaba.fastjson.JSON;
import com.blmvl.blvl.bean.VideoBean;
import com.blmvl.blvl.event.ChangeVideoEvent;
import com.blmvl.blvl.event.FollowEvent;
import com.blmvl.blvl.event.PositionChangeEvent;
import com.comod.baselib.fragment.AbsLazyFragment;
import com.comod.baselib.list.BaseListViewAdapter;
import com.lzy.okgo.model.HttpParams;
import com.slzhibo.library.utils.litepal.parser.LitePalParser;
import e.c.a.e.t1;
import e.c.a.k.v;
import e.c.a.k.z;
import e.f.a.b.d;
import e.f.a.d.a0;
import e.f.a.d.c;
import h.a.a.l;
import java.util.ArrayList;
import java.util.List;
import me.pzyhe.gdlrup.R;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes.dex */
public class SearchResultVideoFragment extends AbsLazyFragment {

    /* renamed from: e  reason: collision with root package name */
    public String f851e;

    /* renamed from: f  reason: collision with root package name */
    public z f852f;

    /* loaded from: classes.dex */
    public class a extends z {
        public a(Context context, View view) {
            super(context, view);
        }

        @Override // e.c.a.k.z
        public List a(String str) {
            try {
                if (!TextUtils.isEmpty(str)) {
                    return JSON.parseArray(JSON.parseObject(str).getString(LitePalParser.NODE_LIST), VideoBean.class);
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
            return new ArrayList();
        }

        @Override // e.c.a.k.z
        public d b(int i2) {
            return new t1(SearchResultVideoFragment.this.f851e);
        }

        @Override // e.c.a.k.z
        public int c() {
            return R.layout.item_video_mid_video_default;
        }

        @Override // e.c.a.k.z
        public String p() {
            return "getSearchVideoList";
        }

        @Override // e.c.a.k.z
        public String b() {
            return c.a("/api/search/mv");
        }

        @Override // e.c.a.k.z
        public void a(HttpParams httpParams) {
            super.a(httpParams);
            httpParams.put("kwy", SearchResultVideoFragment.this.f851e, new boolean[0]);
        }
    }

    @Override // com.comod.baselib.fragment.AbsLazyFragment
    public void initView(View view) {
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f851e = arguments.getString("keyword");
            this.f852f = new a(getContext(), view);
            h.a.a.c.d().c(this);
            v.a("BL_SEARCH_RESULT_VIDEO_PAGE");
        }
    }

    @l(threadMode = ThreadMode.MAIN)
    public void onChangeVideoEvent(ChangeVideoEvent changeVideoEvent) {
        try {
            BaseListViewAdapter h2 = this.f852f.h();
            ArrayList arrayList = (ArrayList) h2.getItems();
            if (!(arrayList == null || arrayList.isEmpty())) {
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    if (arrayList.get(i2) != null && ((VideoBean) arrayList.get(i2)).getId() == changeVideoEvent.getVid()) {
                        h2.setItem(i2, changeVideoEvent.getItem());
                    }
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @Override // android.support.v4.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        if (a0.a(this.f852f)) {
            this.f852f.C();
        }
        h.a.a.c.d().d(this);
    }

    @l(threadMode = ThreadMode.MAIN)
    public void onFollowEvent(FollowEvent followEvent) {
        try {
            BaseListViewAdapter h2 = this.f852f.h();
            if (!(h2 == null || h2.getItems().isEmpty())) {
                for (int i2 = 0; i2 < h2.getItems().size(); i2++) {
                    VideoBean videoBean = (VideoBean) h2.getItems().get(i2);
                    if (videoBean != null && videoBean.getUser().getUid() == followEvent.getToUid()) {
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
        if (a0.a(this.f852f)) {
            this.f852f.E();
        }
    }

    @l(threadMode = ThreadMode.MAIN)
    public void onPositionChangeEvent(PositionChangeEvent positionChangeEvent) {
        try {
            if (positionChangeEvent.getFrom() == 1) {
                int position = positionChangeEvent.getPosition();
                if (a0.a(this.f852f)) {
                    this.f852f.m().smoothScrollToPosition(position);
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @Override // com.comod.baselib.fragment.AbsFragment
    public int r() {
        return R.layout.layout_abs_recyclerview_list;
    }

    public static SearchResultVideoFragment a(String str) {
        SearchResultVideoFragment searchResultVideoFragment = new SearchResultVideoFragment();
        Bundle bundle = new Bundle();
        bundle.putString("keyword", str);
        searchResultVideoFragment.setArguments(bundle);
        return searchResultVideoFragment;
    }
}
