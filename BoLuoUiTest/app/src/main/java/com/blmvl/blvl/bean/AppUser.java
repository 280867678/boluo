package com.blmvl.blvl.bean;



import android.text.TextUtils;
import com.alibaba.fastjson.JSON;
import com.blmvl.blvl.util.CommonCallback;
import com.blmvl.blvl.util.HttpUtil;
import com.blmvl.blvl.util.SpUtil;

//import p068e.p104c.p105a.p111h.CommonCallback;
//import p068e.p104c.p105a.p112i.HttpUtil;
//import p068e.p104c.p105a.p114k.SpUtil;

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
        String r = SpUtil.m9573D().m9522r();
        if (!TextUtils.isEmpty(r)) {
            this.mUserBean = (UserBean) JSON.parseObject(r, UserBean.class);
        }
        return this.mUserBean;
    }

    public boolean hasMsg() {
        UserBean userBean = this.mUserBean;
        if (userBean == null || userBean.getMessage_tip() <= 0) {
            return false;
        }
        return true;
    }

    public boolean isRealVip() {
        UserBean userBean = this.mUserBean;
        if (userBean == null || userBean.getIs_vip() != 1 || this.mUserBean.getVip_level() <= 0) {
            return false;
        }
        return true;
    }

    public void setUser(UserBean userBean) {
        SpUtil.m9573D().m9532j(JSON.toJSONString(userBean));
    }

    public void getUser(CommonCallback<UserBean> aVar) {
        if (aVar != null) {
            try {
                UserBean user = getUser();
                if (user != null) {
                    aVar.mo9799a(user);
                } else {
                    HttpUtil.m9737b(aVar);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
