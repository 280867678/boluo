package com.blmvl.blvl.fragment;

import android.content.Context;
import android.os.Bundle;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import com.alibaba.fastjson.JSON;
import com.blmvl.blvl.bean.VideoBean;
import com.blmvl.blvl.event.ChangeVideoEvent;
import com.blmvl.blvl.event.ChangeVideoListEvent;
import com.blmvl.blvl.event.FollowEvent;
import com.blmvl.blvl.event.PositionChangeEvent;
import com.comod.baselib.list.BaseListViewAdapter;
import com.comod.baselib.util.SpacesItemDecoration;
import com.slzhibo.library.utils.litepal.parser.LitePalParser;
import e.c.a.e.b2;
import e.c.a.k.u;
import e.c.a.k.v;
import e.f.a.b.d;
import e.f.a.d.a0;
import e.f.a.d.n;
import h.a.a.c;
import h.a.a.l;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes.dex */
public class LatestUploadFragment extends AbsLazyListFragment<VideoBean> implements BaseListViewAdapter.a<VideoBean> {
    public static LatestUploadFragment c(int i2) {
        LatestUploadFragment latestUploadFragment = new LatestUploadFragment();
        Bundle bundle = new Bundle();
        bundle.putInt("key_load_method", i2);
        latestUploadFragment.setArguments(bundle);
        return latestUploadFragment;
    }

    @Override // com.blmvl.blvl.fragment.AbsLazyListFragment
    public String I() {
        return "getLatestUploadVideoList";
    }

    @Override // com.blmvl.blvl.fragment.AbsLazyListFragment
    public d<VideoBean> b(int i2) {
        return new b2();
    }

    @Override // com.blmvl.blvl.fragment.AbsLazyListFragment, com.comod.baselib.fragment.AbsLazyFragment
    public void initView(View view) {
        super.initView(view);
        c.d().c(this);
        this.k.setOnItemClickListener(this);
        v.a("BL_LATEST_UPLOAD_VIDEO_BROWSE");
    }

    @l(threadMode = ThreadMode.MAIN)
    public void onChangePositionEvent(PositionChangeEvent positionChangeEvent) {
        try {
            if (positionChangeEvent.getFrom() == 3) {
                this.f721h.smoothScrollToPosition(positionChangeEvent.getPosition());
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @l(threadMode = ThreadMode.MAIN)
    public void onChangeVideoEvent(ChangeVideoEvent changeVideoEvent) {
        ArrayList arrayList;
        try {
            if (!(this.k == null || this.k.getItems() == null || (arrayList = (ArrayList) this.k.getItems()) == null || arrayList.isEmpty())) {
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

    @Override // com.blmvl.blvl.fragment.AbsLazyListFragment
    public String w() {
        return "/api/mv/listOfLatest";
    }

    @Override // com.blmvl.blvl.fragment.AbsLazyListFragment
    public RecyclerView.ItemDecoration x() {
        return new SpacesItemDecoration(n.a((Context) Objects.requireNonNull(getContext()), 10), 0);
    }

    @Override // com.blmvl.blvl.fragment.AbsLazyListFragment
    public List<VideoBean> a(String str) {
        try {
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(JSON.parseObject(str).getString(LitePalParser.NODE_LIST))) {
                return JSON.parseArray(JSON.parseObject(str).getString(LitePalParser.NODE_LIST), VideoBean.class);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        return new ArrayList();
    }

    @Override // com.blmvl.blvl.fragment.AbsLazyListFragment
    public void b(List<VideoBean> list) {
        super.b(list);
        c.d().a(new ChangeVideoListEvent(3, list));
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
