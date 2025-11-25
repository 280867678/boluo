package com.blmvl.blvl.activity;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.alibaba.fastjson.JSON;
import com.blmvl.blvl.bean.UserBean;
import com.blmvl.blvl.event.FollowEvent;
import com.lzy.okgo.model.HttpParams;
import e.c.a.e.w1;
import e.c.a.k.v;
import e.f.a.b.d;
import e.f.a.d.s;
import h.a.a.c;
import h.a.a.l;
import java.util.ArrayList;
import java.util.List;
import me.pzyhe.gdlrup.R;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes.dex */
public class FollowActivity extends AbsListActivity<UserBean> {
    public int k;

    public static void a(Context context, int i2) {
        Bundle bundle = new Bundle();
        bundle.putInt("uid", i2);
        s.a(context, FollowActivity.class, bundle);
    }

    @Override // com.blmvl.blvl.activity.AbsListActivity
    public String N() {
        return "/api/users/followed";
    }

    @Override // com.blmvl.blvl.activity.AbsListActivity
    public String c0() {
        return "getFollowList";
    }

    @Override // com.blmvl.blvl.activity.AbsListActivity
    public List<UserBean> h(String str) {
        try {
            if (!TextUtils.isEmpty(str)) {
                return JSON.parseArray(str, UserBean.class);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        return new ArrayList();
    }

    @Override // com.blmvl.blvl.activity.AbsListActivity
    public d<UserBean> m(int i2) {
        return new w1();
    }

    @Override // com.blmvl.blvl.activity.AbsListActivity, com.blmvl.blvl.activity.AbsActivity, android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        c.d().d(this);
    }

    @l(threadMode = ThreadMode.MAIN)
    public void onFollowEvent(FollowEvent followEvent) {
        try {
            ArrayList arrayList = (ArrayList) this.f187h.getItems();
            if (!(arrayList == null || arrayList.isEmpty())) {
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    if (((UserBean) arrayList.get(i2)).getUid() == followEvent.getToUid()) {
                        ((UserBean) arrayList.get(i2)).setIs_attention(followEvent.getIsAttention());
                        this.f187h.notifyItemChanged(i2);
                        return;
                    }
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @Override // com.blmvl.blvl.activity.AbsListActivity, com.blmvl.blvl.activity.AbsActivity
    public void a(Bundle bundle) {
        d(getString(R.string.str_follow));
        this.k = getIntent().getExtras().getInt("uid", -1);
        if (this.k != -1) {
            c.d().c(this);
            super.a(bundle);
            v.a("BL_FOLLOW_PAGE");
        }
    }

    @Override // com.blmvl.blvl.activity.AbsListActivity
    public void a(HttpParams httpParams) {
        httpParams.put("uid", this.k, new boolean[0]);
    }
}
