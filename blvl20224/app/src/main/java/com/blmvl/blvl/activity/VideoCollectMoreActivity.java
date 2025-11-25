package com.blmvl.blvl.activity;

import android.os.Bundle;
import android.support.v7.widget.GridLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import com.alibaba.fastjson.JSON;
import com.blmvl.blvl.bean.MainVideoBodySetItemBean;
import com.comod.baselib.util.GridSpacingItemDecoration;
import e.c.a.e.y0;
import e.f.a.b.d;
import e.f.a.d.n;
import java.util.ArrayList;
import java.util.List;
import me.pzyhe.gdlrup.R;

/* loaded from: classes.dex */
public class VideoCollectMoreActivity extends AbsListActivity<MainVideoBodySetItemBean> {
    @Override // com.blmvl.blvl.activity.AbsListActivity
    public String N() {
        return "/api/topic/list";
    }

    @Override // com.blmvl.blvl.activity.AbsListActivity
    public RecyclerView.ItemDecoration Q() {
        return new GridSpacingItemDecoration(3, n.a(this, 8), true, true, true);
    }

    @Override // com.blmvl.blvl.activity.AbsListActivity
    public RecyclerView.LayoutManager R() {
        return new GridLayoutManager(this, 3);
    }

    @Override // com.blmvl.blvl.activity.AbsListActivity, com.blmvl.blvl.activity.AbsActivity
    public void a(Bundle bundle) {
        super.a(bundle);
        d(getString(R.string.str_set));
    }

    @Override // com.blmvl.blvl.activity.AbsListActivity
    public String c0() {
        return "getVideoCollectMore";
    }

    @Override // com.blmvl.blvl.activity.AbsListActivity
    public boolean d0() {
        return true;
    }

    @Override // com.blmvl.blvl.activity.AbsListActivity
    public List<MainVideoBodySetItemBean> h(String str) {
        try {
            if (!TextUtils.isEmpty(str)) {
                return JSON.parseArray(str, MainVideoBodySetItemBean.class);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        return new ArrayList();
    }

    @Override // com.blmvl.blvl.activity.AbsListActivity
    public d<MainVideoBodySetItemBean> m(int i2) {
        return new y0();
    }
}
