package com.example.boluouitest2zhibo.Fragment.xinlei.utils;



import android.util.Log;

import com.example.boluouitest2zhibo.Fragment.xinlei.LiveManager.SessionManager;

import com.example.boluouitest2zhibo.Fragment.xinlei.bean.Domain;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import me.jessyan.retrofiturlmanager.RetrofitUrlManager;

/* loaded from: classes10.dex */
public class PackInfoManager {
    private static String domain;

    public static String getDomain() {
        return domain;
    }

    public static void setDomain(String str) {
        domain = str;
    }

    public static String getLastDomain() {
        return SessionManager.getDefault().getApiUrl();
    }

    public static void initDomain() {
        String apiUrl = SessionManager.getDefault().getApiUrl();
        if (!StringUtils.isEmpty(apiUrl)) {
            try {
                RetrofitUrlManager.getInstance().setGlobalDomain(apiUrl);
            } catch (Exception e) {
                e.printStackTrace();
            }
        } else {
            Domain domainFromNative = getDomainFromNative();
            if (domainFromNative != null) {
                setGlobalDomain(domainFromNative.getAPI_URL().get(0));
            }
        }
    }

    public static void setGlobalDomain(String str) {
        Log.e("---", "----初始化获取全局domain---->" + str);
        try {
            if (CheckDomainUtils.needCheckDomain()) {
                SessionManager.getDefault().setApiUrl(str);
                RetrofitUrlManager.getInstance().setGlobalDomain(str);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static Domain getDomainFromNative() {
        try {
            String domainStr = SessionManager.getDefault().getDomainStr();
            if (StringUtils.isEmpty(domainStr)) {
                domainStr = domain;
            }
            return convert2Domain(domainStr);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public static Domain convert2Domain(String str) {
        return (Domain) new Gson().fromJson(str, new TypeToken<Domain>() { // from class: com.seven.movie.commonservice.net.domain.PackInfoManager.1
        }.getType());
    }
}

