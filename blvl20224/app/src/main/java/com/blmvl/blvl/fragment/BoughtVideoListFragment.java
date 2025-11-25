package com.blmvl.blvl.fragment;

import android.os.Bundle;
import android.support.v7.widget.GridLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.blmvl.blvl.bean.VideoBean;
import com.blmvl.blvl.event.ChangeVideoEvent;
import com.blmvl.blvl.event.FollowEvent;
import com.blmvl.blvl.event.PositionChangeEvent;
import com.comod.baselib.list.BaseListViewAdapter;
import com.comod.baselib.util.GridSpacingItemDecoration;
import com.slzhibo.library.utils.litepal.parser.LitePalParser;
import e.c.a.e.t;
import e.c.a.k.u;
import e.c.a.k.v;
import e.f.a.b.d;
import e.f.a.d.a0;
import e.f.a.d.n;
import h.a.a.c;
import h.a.a.l;
import java.util.ArrayList;
import java.util.List;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes.dex */
public class BoughtVideoListFragment extends AbsLazyListFragment<VideoBean> {

    /* loaded from: classes.dex */
    public class a implements BaseListViewAdapter.a<VideoBean> {
        public a() {
        }

        public void a(View view, VideoBean videoBean, int i2) {
            try {
                if (a0.a(videoBean)) {
                    u.a().a(BoughtVideoListFragment.this.getContext(), videoBean.getId());
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    public static BoughtVideoListFragment newInstance() {
        BoughtVideoListFragment boughtVideoListFragment = new BoughtVideoListFragment();
        Bundle bundle = new Bundle();
        bundle.putInt("key_load_method", 1);
        boughtVideoListFragment.setArguments(bundle);
        return boughtVideoListFragment;
    }

    @Override // com.blmvl.blvl.fragment.AbsLazyListFragment
    public RecyclerView.LayoutManager A() {
        return new GridLayoutManager(getContext(), 2);
    }

    @Override // com.blmvl.blvl.fragment.AbsLazyListFragment
    public String I() {
        return "getBoughtVideoData";
    }

    @Override // com.blmvl.blvl.fragment.AbsLazyListFragment
    public List<VideoBean> a(String str) {
        try {
            if (!TextUtils.isEmpty(str)) {
                JSONObject parseObject = JSON.parseObject(str);
                if (parseObject.containsKey(LitePalParser.NODE_LIST)) {
                    String string = parseObject.getString(LitePalParser.NODE_LIST);
                    if (!TextUtils.isEmpty(string)) {
                        return JSON.parseArray(string, VideoBean.class);
                    }
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        return new ArrayList();
    }

    @Override // com.blmvl.blvl.fragment.AbsLazyListFragment
    public d<VideoBean> b(int i2) {
        return new t();
    }

    @Override // com.blmvl.blvl.fragment.AbsLazyListFragment, com.comod.baselib.fragment.AbsLazyFragment
    public void initView(View view) {
        super.initView(view);
        try {
            if (this.k != null) {
                this.k.setOnItemClickListener(new a());
            }
            c.d().c(this);
            v.a("BL_BOUGHT_COIN_VIDEO_LIST_PAGE");
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @l(threadMode = ThreadMode.MAIN)
    public void onChangeVideoEvent(ChangeVideoEvent changeVideoEvent) {
        ArrayList arrayList;
        try {
            if (!(this.k == null || (arrayList = (ArrayList) this.k.getItems()) == null || arrayList.isEmpty())) {
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    if (arrayList.get(i2) != null && ((VideoBean) arrayList.get(i2)).getId() == changeVideoEvent.getVid()) {
                        this.k.setItem(i2, changeVideoEvent.getItem());
                    }
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @Override // com.blmvl.blvl.fragment.AbsLazyListFragment, android.support.v4.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        c.d().d(this);
    }

    @l(threadMode = ThreadMode.MAIN)
    public void onFollowEvent(FollowEvent followEvent) {
        try {
            if (!(this.k == null || this.k.getItems().isEmpty())) {
                for (int i2 = 0; i2 < this.k.getItems().size(); i2++) {
                    VideoBean videoBean = (VideoBean) this.k.getItems().get(i2);
                    if (videoBean != null && videoBean.getUser().getUid() == followEvent.getToUid()) {
                        videoBean.getUser().setIs_attention(followEvent.getIsAttention());
                        this.k.notifyItemChanged(i2);
                    }
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @l(threadMode = ThreadMode.MAIN)
    public void onPositionChangeEvent(PositionChangeEvent positionChangeEvent) {
        try {
            if (positionChangeEvent.getFrom() == 5) {
                this.f721h.smoothScrollToPosition(positionChangeEvent.getPosition());
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @Override // com.blmvl.blvl.fragment.AbsLazyListFragment
    public String w() {
        return "/api/ChargeVideo/maiguo";
    }

    @Override // com.blmvl.blvl.fragment.AbsLazyListFragment
    public RecyclerView.ItemDecoration x() {
        return new GridSpacingItemDecoration(2, n.a(getContext(), 10), true, true, true);
    }
}
