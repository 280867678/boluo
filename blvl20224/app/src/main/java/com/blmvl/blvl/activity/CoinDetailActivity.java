package com.blmvl.blvl.activity;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.alibaba.fastjson.JSON;
import com.blmvl.blvl.bean.CoinDetailBean;
import e.c.a.e.v;
import e.f.a.b.d;
import e.f.a.d.s;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public class CoinDetailActivity extends AbsListActivity<CoinDetailBean> {
    public static void a(Context context) {
        s.a(context, CoinDetailActivity.class);
    }

    @Override // com.blmvl.blvl.activity.AbsListActivity
    public String N() {
        return "/api/users/consume_log";
    }

    @Override // com.blmvl.blvl.activity.AbsListActivity
    public String c0() {
        return "getCoinDetail";
    }

    @Override // com.blmvl.blvl.activity.AbsListActivity
    public List<CoinDetailBean> h(String str) {
        try {
            if (!TextUtils.isEmpty(str)) {
                return JSON.parseArray(str, CoinDetailBean.class);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        return new ArrayList();
    }

    @Override // com.blmvl.blvl.activity.AbsListActivity
    public d<CoinDetailBean> m(int i2) {
        return new v();
    }

    @Override // com.blmvl.blvl.activity.AbsListActivity, com.blmvl.blvl.activity.AbsActivity
    public void a(Bundle bundle) {
        d("鑽石明細");
        super.a(bundle);
        e.c.a.k.v.a("BL_COIN_DETAIL_PAGE");
    }
}
