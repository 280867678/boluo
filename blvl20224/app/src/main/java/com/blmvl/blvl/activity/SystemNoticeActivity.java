package com.blmvl.blvl.activity;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.alibaba.fastjson.JSON;
import com.blmvl.blvl.bean.SystemNoticeBean;
import e.c.a.e.x1;
import e.c.a.k.v;
import e.f.a.b.d;
import e.f.a.d.s;
import java.util.ArrayList;
import java.util.List;
import me.pzyhe.gdlrup.R;

/* loaded from: classes.dex */
public class SystemNoticeActivity extends AbsListActivity<SystemNoticeBean> {
    public static void a(Context context) {
        s.a(context, SystemNoticeActivity.class);
    }

    @Override // com.blmvl.blvl.activity.AbsListActivity
    public String N() {
        return "/api/message/list";
    }

    @Override // com.blmvl.blvl.activity.AbsListActivity
    public String c0() {
        return "getSystemNoticeList";
    }

    @Override // com.blmvl.blvl.activity.AbsListActivity
    public List<SystemNoticeBean> h(String str) {
        try {
            if (!TextUtils.isEmpty(str)) {
                return JSON.parseArray(str, SystemNoticeBean.class);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        return new ArrayList();
    }

    @Override // com.blmvl.blvl.activity.AbsListActivity
    public d<SystemNoticeBean> m(int i2) {
        return new x1();
    }

    @Override // com.blmvl.blvl.activity.AbsListActivity, com.blmvl.blvl.activity.AbsActivity
    public void a(Bundle bundle) {
        super.a(bundle);
        d(getResources().getString(R.string.str_system_notice));
        this.f185f.setBackgroundColor(getResources().getColor(R.color.color_f5));
        v.a("BL_SYSTEM_NOTICE_PAGE");
    }
}
