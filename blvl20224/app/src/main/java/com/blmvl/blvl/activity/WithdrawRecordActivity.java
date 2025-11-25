package com.blmvl.blvl.activity;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.alibaba.fastjson.JSON;
import com.blmvl.blvl.bean.WithdrawRecordBean;
import e.c.a.e.y2;
import e.c.a.k.v;
import e.f.a.b.d;
import e.f.a.d.s;
import java.util.ArrayList;
import java.util.List;
import me.pzyhe.gdlrup.R;

/* loaded from: classes.dex */
public class WithdrawRecordActivity extends AbsListActivity<WithdrawRecordBean> {
    public static void a(Context context) {
        s.a(context, WithdrawRecordActivity.class);
    }

    @Override // com.blmvl.blvl.activity.AbsListActivity
    public String N() {
        return "/api/users/myWithDrawList";
    }

    @Override // com.blmvl.blvl.activity.AbsListActivity
    public String c0() {
        return "getWithDrawRecord";
    }

    @Override // com.blmvl.blvl.activity.AbsListActivity
    public List<WithdrawRecordBean> h(String str) {
        try {
            if (!TextUtils.isEmpty(str)) {
                return JSON.parseArray(str, WithdrawRecordBean.class);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        return new ArrayList();
    }

    @Override // com.blmvl.blvl.activity.AbsListActivity
    public d<WithdrawRecordBean> m(int i2) {
        return new y2();
    }

    @Override // com.blmvl.blvl.activity.AbsListActivity, com.blmvl.blvl.activity.AbsActivity
    public int z() {
        return R.layout.activity_withdraw_record;
    }

    @Override // com.blmvl.blvl.activity.AbsListActivity, com.blmvl.blvl.activity.AbsActivity
    public void a(Bundle bundle) {
        d(getString(R.string.str_withdraw_record));
        super.a(bundle);
        v.a("BL_WITHDRAW_RECORD_PAGE");
    }
}
