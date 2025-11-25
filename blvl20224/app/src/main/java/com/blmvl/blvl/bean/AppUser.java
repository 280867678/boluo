package com.blmvl.blvl.bean;

import android.text.TextUtils;
import com.alibaba.fastjson.JSON;
import e.c.a.h.a;
import e.c.a.i.d;
import e.c.a.k.b0;

/* loaded from: classes.dex */
public class AppUser {
    public static AppUser mInstance;
    public UserBean mUserBean;

    public static AppUser getInstance() {
        if (mInstance == null) {
            synchronized (AppUser.class) {
                if (mInstance == null) {
                    mInstance = new AppUser();
                }
            }
        }
        return mInstance;
    }

    public UserBean getUser() {
        String r = b0.D().r();
        if (!TextUtils.isEmpty(r)) {
            this.mUserBean = (UserBean) JSON.parseObject(r, UserBean.class);
        }
        return this.mUserBean;
    }

    public boolean hasMsg() {
        UserBean userBean = this.mUserBean;
        return userBean != null && userBean.getMessage_tip() > 0;
    }

    public boolean isRealVip() {
        UserBean userBean = this.mUserBean;
        return userBean != null && userBean.getIs_vip() == 1 && this.mUserBean.getVip_level() > 0;
    }

    public void setUser(UserBean userBean) {
        b0.D().j(JSON.toJSONString(userBean));
    }

    public void getUser(a<UserBean> aVar) {
        if (aVar != null) {
            try {
                UserBean user = getUser();
                if (user != null) {
                    aVar.a(user);
                } else {
                    d.b(aVar);
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }
}
