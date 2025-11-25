package com.blmvl.blvl.activity;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.alibaba.fastjson.JSON;
import com.blmvl.blvl.bean.InviteRecordBean;
import e.c.a.e.u0;
import e.c.a.k.v;
import e.f.a.b.d;
import e.f.a.d.s;
import java.util.ArrayList;
import java.util.List;
import me.pzyhe.gdlrup.R;

/* loaded from: classes.dex */
public class InviteRecordActivity extends AbsListActivity<InviteRecordBean> {
    public static void a(Context context) {
        s.a(context, InviteRecordActivity.class);
    }

    @Override // com.blmvl.blvl.activity.AbsListActivity
    public String N() {
        return "/api/proxy/userInviteList";
    }

    @Override // com.blmvl.blvl.activity.AbsListActivity
    public String c0() {
        return "getInviteRecordData";
    }

    @Override // com.blmvl.blvl.activity.AbsListActivity
    public List<InviteRecordBean> h(String str) {
        try {
            if (!TextUtils.isEmpty(str)) {
                return JSON.parseArray(str, InviteRecordBean.class);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        return new ArrayList();
    }

    @Override // com.blmvl.blvl.activity.AbsListActivity
    public d<InviteRecordBean> m(int i2) {
        return new u0();
    }

    @Override // com.blmvl.blvl.activity.AbsListActivity, com.blmvl.blvl.activity.AbsActivity
    public void a(Bundle bundle) {
        d(getString(R.string.str_invite_record));
        super.a(bundle);
        v.a("BL_INVITE_RECORD_PAGE");
    }
}
