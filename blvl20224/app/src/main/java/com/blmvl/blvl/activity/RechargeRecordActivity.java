package com.blmvl.blvl.activity;

import android.content.Context;
import android.os.Bundle;
import android.support.v7.widget.RecyclerView;
import com.alibaba.fastjson.JSON;
import com.blmvl.blvl.bean.RechargeRecordBean;
import com.blmvl.blvl.bean.RechargeRecordDataBean;
import com.comod.baselib.util.SpacesItemDecoration;
import e.c.a.e.p1;
import e.c.a.k.v;
import e.f.a.b.d;
import e.f.a.d.f;
import e.f.a.d.n;
import e.f.a.d.s;
import java.util.ArrayList;
import java.util.List;
import me.pzyhe.gdlrup.R;

/* loaded from: classes.dex */
public class RechargeRecordActivity extends AbsListActivity<RechargeRecordBean> {
    public static void a(Context context) {
        s.a(context, RechargeRecordActivity.class);
    }

    @Override // com.blmvl.blvl.activity.AbsListActivity
    public String N() {
        return "/api/users/orders";
    }

    @Override // com.blmvl.blvl.activity.AbsListActivity
    public RecyclerView.ItemDecoration Q() {
        return new SpacesItemDecoration(0, n.a(this, 10));
    }

    @Override // com.blmvl.blvl.activity.AbsListActivity
    public String c0() {
        return "getRechargeRecord";
    }

    @Override // com.blmvl.blvl.activity.AbsListActivity
    public List<RechargeRecordBean> h(String str) {
        try {
            RechargeRecordDataBean rechargeRecordDataBean = (RechargeRecordDataBean) JSON.parseObject(str, RechargeRecordDataBean.class);
            if (!(rechargeRecordDataBean == null || rechargeRecordDataBean.getList() == null || rechargeRecordDataBean.getList().isEmpty())) {
                return rechargeRecordDataBean.getList();
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        return new ArrayList();
    }

    @Override // com.blmvl.blvl.activity.AbsListActivity
    public d<RechargeRecordBean> m(int i2) {
        return new p1();
    }

    @Override // com.blmvl.blvl.activity.AbsListActivity, com.blmvl.blvl.activity.AbsActivity
    public void a(Bundle bundle) {
        d(e.c.a.k.n.a((int) R.string.str_recharge_record));
        super.a(bundle);
        this.f185f.setBackgroundColor(f.a(this, R.color.color_f5));
        v.a("BL_RECHARGE_RECORD_PAGE");
    }
}
