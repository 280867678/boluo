package com.blmvl.blvl.fragment;

import android.os.Bundle;
import android.support.v7.widget.GridLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.blmvl.blvl.bean.CoinVideoTabBean;
import com.blmvl.blvl.bean.VideoBean;
import com.blmvl.blvl.event.ChangeVideoEvent;
import com.blmvl.blvl.event.ChangeVideoListEvent;
import com.blmvl.blvl.event.FollowEvent;
import com.blmvl.blvl.event.PositionChangeEvent;
import com.blmvl.blvl.fragment.CoinVideoListFragment;
import com.comod.baselib.list.BaseListViewAdapter;
import com.comod.baselib.util.GridSpacingItemDecoration;
import com.lzy.okgo.model.HttpParams;
import com.lzy.okgo.model.Progress;
import com.slzhibo.library.utils.litepal.parser.LitePalParser;
import e.c.a.e.b2;
import e.c.a.k.u;
import e.c.a.k.v;
import e.f.a.b.d;
import e.f.a.d.a0;
import e.f.a.d.m0;
import e.f.a.d.n;
import h.a.a.c;
import h.a.a.l;
import java.util.ArrayList;
import java.util.List;
import me.pzyhe.gdlrup.R;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes.dex */
public class CoinVideoListFragment extends AbsLazyListFragment<VideoBean> {
    public CoinVideoTabBean o;
    public String p;
    public String q;
    public int r;

    public static CoinVideoListFragment a(CoinVideoTabBean coinVideoTabBean, int i2) {
        CoinVideoListFragment coinVideoListFragment = new CoinVideoListFragment();
        Bundle bundle = new Bundle();
        bundle.putParcelable("data_bean", coinVideoTabBean);
        bundle.putInt("from_type", i2);
        coinVideoListFragment.setArguments(bundle);
        return coinVideoListFragment;
    }

    @Override // com.blmvl.blvl.fragment.AbsLazyListFragment
    public RecyclerView.LayoutManager A() {
        return new GridLayoutManager(getContext(), 2);
    }

    @Override // com.blmvl.blvl.fragment.AbsLazyListFragment
    public String I() {
        return this.p;
    }

    @Override // com.blmvl.blvl.fragment.AbsLazyListFragment
    public d<VideoBean> b(int i2) {
        return new b2();
    }

    @Override // com.blmvl.blvl.fragment.AbsLazyListFragment, com.comod.baselib.fragment.AbsLazyFragment
    public void initView(View view) {
        super.initView(view);
        try {
            if (this.k != null) {
                this.k.setOnItemClickListener(new BaseListViewAdapter.a() { // from class: e.c.a.g.c
                    @Override // com.comod.baselib.list.BaseListViewAdapter.a
                    public final void a(View view2, Object obj, int i2) {
                        CoinVideoListFragment.this.b(view2, (VideoBean) obj, i2);
                    }
                });
            }
            v.a("BL_COIN_VIDEO_LIST_PAGE");
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @l(threadMode = ThreadMode.MAIN)
    public void onChangeVideoEvent(ChangeVideoEvent changeVideoEvent) {
        try {
            ArrayList arrayList = (ArrayList) this.k.getItems();
            if (!(arrayList == null || arrayList.isEmpty())) {
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    VideoBean videoBean = (VideoBean) arrayList.get(i2);
                    if (videoBean != null && videoBean.getId() == changeVideoEvent.getVid()) {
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
            if (positionChangeEvent.getFrom() == this.r) {
                this.f721h.smoothScrollToPosition(positionChangeEvent.getPosition());
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @Override // com.blmvl.blvl.fragment.AbsLazyListFragment
    public String w() {
        return this.p;
    }

    @Override // com.blmvl.blvl.fragment.AbsLazyListFragment
    public RecyclerView.ItemDecoration x() {
        return new GridSpacingItemDecoration(2, n.a(getContext(), 10), true, true, true);
    }

    public /* synthetic */ void b(View view, VideoBean videoBean, int i2) {
        try {
            if (a0.a(videoBean)) {
                u.a().a(getContext(), videoBean.getId());
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @Override // com.blmvl.blvl.fragment.AbsLazyListFragment
    public void b(List<VideoBean> list) {
        super.b(list);
        try {
            c.d().a(new ChangeVideoListEvent(this.r, list));
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @Override // com.blmvl.blvl.fragment.AbsLazyListFragment
    public void a(Bundle bundle) {
        super.a(bundle);
        this.o = (CoinVideoTabBean) bundle.getParcelable("data_bean");
        this.r = bundle.getInt("from_type");
        CoinVideoTabBean coinVideoTabBean = this.o;
        if (coinVideoTabBean != null) {
            String type = coinVideoTabBean.getType();
            char c2 = 65535;
            int hashCode = type.hashCode();
            if (hashCode != -1268958287) {
                if (hashCode != 114586) {
                    if (hashCode == 989204668 && type.equals("recommend")) {
                        c2 = 1;
                    }
                } else if (type.equals(Progress.TAG)) {
                    c2 = 2;
                }
            } else if (type.equals("follow")) {
                c2 = 0;
            }
            if (c2 == 0) {
                this.p = "/api/ChargeVideo/chargeForFollow";
            } else if (c2 == 1) {
                this.p = "/api/Chargevideo/recommend";
            } else if (c2 != 2) {
                m0.c(getContext(), getResources().getString(R.string.the_current_version_lower));
                return;
            } else {
                this.p = "/api/Chargevideo/tag";
                this.q = this.o.getParams();
            }
            c.d().c(this);
        }
    }

    @Override // com.blmvl.blvl.fragment.AbsLazyListFragment
    public void a(HttpParams httpParams) {
        super.a(httpParams);
        if (!TextUtils.isEmpty(this.q)) {
            httpParams.put(Progress.TAG, this.q, new boolean[0]);
        }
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
}
