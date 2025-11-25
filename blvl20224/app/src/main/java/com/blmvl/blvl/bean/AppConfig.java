package com.blmvl.blvl.bean;

import android.text.TextUtils;
import com.alibaba.fastjson.JSON;
import e.c.a.h.a;
import e.c.a.i.d;
import e.c.a.k.b0;
import java.util.List;

/* loaded from: classes.dex */
public class AppConfig {
    public static AppConfig mInstance;
    public ConfigBean mConfigBean;

    public static AppConfig getInstance() {
        if (mInstance == null) {
            synchronized (AppConfig.class) {
                if (mInstance == null) {
                    mInstance = new AppConfig();
                }
            }
        }
        return mInstance;
    }

    public ConfigBean getConfig() {
        String g2 = b0.D().g();
        if (!TextUtils.isEmpty(g2)) {
            this.mConfigBean = (ConfigBean) JSON.parseObject(g2, ConfigBean.class);
        }
        return this.mConfigBean;
    }

    public List<PaySortBean> getPaySortList() {
        return getConfig().getPaySort();
    }

    public void getConfig(a<ConfigBean> aVar) {
        if (aVar != null) {
            ConfigBean config = getConfig();
            if (config != null) {
                aVar.a(config);
            } else {
                d.a(aVar);
            }
        }
    }
}
