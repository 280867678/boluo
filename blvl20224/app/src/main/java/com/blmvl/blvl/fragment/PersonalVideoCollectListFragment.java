package com.blmvl.blvl.fragment;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.blmvl.blvl.activity.VideoCollectDetailActivity;
import com.blmvl.blvl.bean.VideoCollectInfoBean;
import com.blmvl.blvl.fragment.PersonalVideoCollectListFragment;
import com.comod.baselib.list.BaseListViewAdapter;
import com.lzy.okgo.model.HttpParams;
import com.slzhibo.library.utils.litepal.parser.LitePalParser;
import e.c.a.e.j1;
import e.c.a.k.v;
import e.f.a.b.d;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public class PersonalVideoCollectListFragment extends AbsLazyListFragment<VideoCollectInfoBean> {
    public String o;
    public int p;
    public int q;
    public String r;

    public static PersonalVideoCollectListFragment a(int i2, int i3) {
        PersonalVideoCollectListFragment personalVideoCollectListFragment = new PersonalVideoCollectListFragment();
        Bundle bundle = new Bundle();
        bundle.putInt("key_load_method", 1);
        bundle.putInt("key_type_collect", i2);
        bundle.putInt("key_uid", i3);
        personalVideoCollectListFragment.setArguments(bundle);
        return personalVideoCollectListFragment;
    }

    @Override // com.blmvl.blvl.fragment.AbsLazyListFragment
    public String I() {
        return this.o;
    }

    @Override // com.blmvl.blvl.fragment.AbsLazyListFragment
    public d<VideoCollectInfoBean> b(int i2) {
        return new j1(this.p);
    }

    @Override // com.blmvl.blvl.fragment.AbsLazyListFragment
    public void c(View view) {
        super.c(view);
        d(view);
    }

    public final void d(View view) {
        this.k.setOnItemClickListener(new BaseListViewAdapter.a() { // from class: e.c.a.g.q
            @Override // com.comod.baselib.list.BaseListViewAdapter.a
            public final void a(View view2, Object obj, int i2) {
                PersonalVideoCollectListFragment.this.a(view2, (VideoCollectInfoBean) obj, i2);
            }
        });
    }

    @Override // com.blmvl.blvl.fragment.AbsLazyListFragment
    public String w() {
        return this.r;
    }

    @Override // com.blmvl.blvl.fragment.AbsLazyListFragment
    public void a(Bundle bundle) {
        super.a(bundle);
        this.p = getArguments().getInt("key_type_collect");
        int i2 = this.p;
        if (i2 == 1) {
            this.r = "/api/usertopic/listOfTopic";
            this.o = "get_video_collect_list";
            v.a("BL_PERSONAL_VIDEO_COLLECT_LIST_PAGE");
        } else if (i2 == 2) {
            this.r = "/api/usertopic/likeOfTopic";
            this.o = "get_like_video_collect_list";
            v.a("BL_PERSONAL_VIDEO_COLLECT_LIKE_LIST_PAGE");
        }
        this.q = getArguments().getInt("key_uid");
    }

    @Override // com.blmvl.blvl.fragment.AbsLazyListFragment
    public List<VideoCollectInfoBean> a(String str) {
        List<VideoCollectInfoBean> arrayList = new ArrayList<>();
        try {
            if (!TextUtils.isEmpty(str)) {
                Object parse = JSON.parse(str);
                if (parse instanceof JSONObject) {
                    JSONObject parseObject = JSON.parseObject(str);
                    if (parseObject.containsKey(LitePalParser.NODE_LIST)) {
                        arrayList = JSON.parseArray(parseObject.getString(LitePalParser.NODE_LIST), VideoCollectInfoBean.class);
                    }
                } else if (parse instanceof JSONArray) {
                    arrayList = JSON.parseArray(str, VideoCollectInfoBean.class);
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        return arrayList;
    }

    @Override // com.blmvl.blvl.fragment.AbsLazyListFragment
    public void a(HttpParams httpParams) {
        super.a(httpParams);
        httpParams.put("uid", this.q, new boolean[0]);
    }

    public /* synthetic */ void a(View view, VideoCollectInfoBean videoCollectInfoBean, int i2) {
        if (videoCollectInfoBean != null) {
            try {
                VideoCollectDetailActivity.a(getContext(), videoCollectInfoBean.getId());
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }
}
