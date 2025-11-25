package com.blmvl.blvl.fragment;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.blmvl.blvl.activity.CreateVideoCollectActivity;
import com.blmvl.blvl.activity.VideoCollectDetailEditActivity;
import com.blmvl.blvl.bean.VideoCollectInfoBean;
import com.blmvl.blvl.event.CreateVideoCollectSuccessEvent;
import com.blmvl.blvl.fragment.VideoCollectListManageFragment;
import com.comod.baselib.list.BaseListViewAdapter;
import com.slzhibo.library.utils.litepal.parser.LitePalParser;
import e.c.a.e.c2;
import e.c.a.f.p0;
import e.c.a.k.p;
import e.f.a.b.d;
import h.a.a.c;
import h.a.a.l;
import java.util.ArrayList;
import java.util.List;
import me.pzyhe.gdlrup.R;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes.dex */
public class VideoCollectListManageFragment extends AbsLazyListFragment<VideoCollectInfoBean> {
    public LinearLayout o;

    public static VideoCollectListManageFragment newInstance() {
        VideoCollectListManageFragment videoCollectListManageFragment = new VideoCollectListManageFragment();
        Bundle bundle = new Bundle();
        bundle.putInt("key_load_method", 1);
        videoCollectListManageFragment.setArguments(bundle);
        return videoCollectListManageFragment;
    }

    @Override // com.blmvl.blvl.fragment.AbsLazyListFragment
    public String I() {
        return "get_video_collect_list";
    }

    @Override // com.blmvl.blvl.fragment.AbsLazyListFragment
    public List<VideoCollectInfoBean> a(String str) {
        ArrayList arrayList = new ArrayList();
        try {
            if (TextUtils.isEmpty(str)) {
                return arrayList;
            }
            JSONObject parseObject = JSON.parseObject(str);
            return parseObject.containsKey(LitePalParser.NODE_LIST) ? JSON.parseArray(parseObject.getString(LitePalParser.NODE_LIST), VideoCollectInfoBean.class) : arrayList;
        } catch (Exception e2) {
            e2.printStackTrace();
            return arrayList;
        }
    }

    @Override // com.blmvl.blvl.fragment.AbsLazyListFragment
    public d<VideoCollectInfoBean> b(int i2) {
        return new c2(new c2.a() { // from class: e.c.a.g.z
            @Override // e.c.a.e.c2.a
            public final void a(View view, VideoCollectInfoBean videoCollectInfoBean, int i3) {
                VideoCollectListManageFragment.this.a(view, videoCollectInfoBean, i3);
            }
        });
    }

    @Override // com.blmvl.blvl.fragment.AbsLazyListFragment
    public void c(View view) {
        super.c(view);
        d(view);
        c.d().c(this);
    }

    public final void d(View view) {
        this.o = (LinearLayout) view.findViewById(R.id.btn_create_video_collect);
        this.o.setOnClickListener(new View.OnClickListener() { // from class: e.c.a.g.b0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                VideoCollectListManageFragment.this.e(view2);
            }
        });
        this.k.setOnItemClickListener(new BaseListViewAdapter.a() { // from class: e.c.a.g.y
            @Override // com.comod.baselib.list.BaseListViewAdapter.a
            public final void a(View view2, Object obj, int i2) {
                VideoCollectListManageFragment.this.b(view2, (VideoCollectInfoBean) obj, i2);
            }
        });
    }

    public /* synthetic */ void e(View view) {
        CreateVideoCollectActivity.a(getContext());
    }

    @l(threadMode = ThreadMode.MAIN)
    public void onCreateVideoCollectSuccessEvent(CreateVideoCollectSuccessEvent createVideoCollectSuccessEvent) {
        try {
            W();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @Override // com.blmvl.blvl.fragment.AbsLazyListFragment, android.support.v4.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        c.d().d(this);
    }

    @Override // com.blmvl.blvl.fragment.AbsLazyListFragment, com.comod.baselib.fragment.AbsFragment
    public int r() {
        return R.layout.fragment_video_collect_manage;
    }

    @Override // com.blmvl.blvl.fragment.AbsLazyListFragment
    public String w() {
        return "/api/usertopic/listOfTopic";
    }

    public /* synthetic */ void b(View view, VideoCollectInfoBean videoCollectInfoBean, int i2) {
        if (videoCollectInfoBean != null) {
            try {
                VideoCollectDetailEditActivity.a(getContext(), videoCollectInfoBean.getId());
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    public /* synthetic */ void a(View view, VideoCollectInfoBean videoCollectInfoBean, int i2) {
        p0 p0Var = new p0(getContext(), videoCollectInfoBean);
        p0Var.a(new p0.c() { // from class: e.c.a.g.a0
            @Override // e.c.a.f.p0.c
            public final void a(VideoCollectInfoBean videoCollectInfoBean2) {
                VideoCollectListManageFragment.this.a(videoCollectInfoBean2);
            }
        });
        p.a(getContext(), p0Var);
    }

    public /* synthetic */ void a(VideoCollectInfoBean videoCollectInfoBean) {
        try {
            W();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }
}
