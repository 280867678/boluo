package com.blmvl.blvl.util;

import android.text.TextUtils;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.blmvl.blvl.AppContext;
import com.blmvl.blvl.bean.AppUser;
import com.blmvl.blvl.bean.ConfigBean;
import com.blmvl.blvl.bean.UserBean;
import com.blmvl.blvl.bean.slbean.UserEntity;
import com.blmvl.blvl.bean.slbean.utils.UserInfoManager;
import com.bumptech.glide.load.resource.drawable.ResourceDrawableDecoder;
import com.lzy.okgo.cache.CacheEntity;
import com.lzy.okgo.model.HttpParams;
import com.lzy.okgo.request.PostRequest;
import com.slzhibo.library.utils.litepal.parser.LitePalParser.LitePalParser;
import com.zhy.http.okhttp.utils.L;

import java.util.List;
import java.util.Map;

public class HttpUtil {





    public static void m9766a(CommonCallback<ConfigBean> aVar) {
//        ((PostRequest) C4220b.m9794b().m9793b("/api/home/getConfig", "getConfigInfo").params(m9700e())).execute(new C4221a(aVar));
    }

    public static HttpParams m9700e() {
        HttpParams a = m9789a();
        m9767a(a);
        return a;
    }

    public static HttpParams m9767a(HttpParams httpParams) {
        try {
            JSONObject jSONObject = new JSONObject();
            for (Map.Entry<String, List<String>> entry : httpParams.urlParamsMap.entrySet()) {
                jSONObject.put(entry.getKey(), (Object) entry.getValue().get(0));
            }
            httpParams.urlParamsMap.clear();
            JSONObject parseObject = JSON.parseObject(HttpParamUtil.m9791a(jSONObject.toJSONString()));
            httpParams.put("timestamp", parseObject.getString("timestamp"), new boolean[0]);
            httpParams.put(CacheEntity.DATA, parseObject.getString(CacheEntity.DATA), new boolean[0]);
            httpParams.put("sign", parseObject.getString("sign"), new boolean[0]);
            L.e("請求參數加密後=====" + httpParams.toString());
        } catch (Exception e) {
            e.printStackTrace();
        }
        return httpParams;
    }


    public static HttpParams m9789a() {
        HttpParams httpParams = new HttpParams();
        httpParams.put("oauth_type", "android", new boolean[0]);
        httpParams.put("oauth_id", SpUtil.m9573D().m9535i(), new boolean[0]);
        httpParams.put(LitePalParser.NODE_VERSION, VersionUtil.m9100a(AppContext.m327a()), new boolean[0]);
        if (AppUser.getInstance().getUser() == null || TextUtils.isEmpty(AppUser.getInstance().getUser().getToken())) {
            httpParams.put("token", "", new boolean[0]);
        } else {
            httpParams.put("token", AppUser.getInstance().getUser().getToken(), new boolean[0]);
        }
        httpParams.put("new_player", "fx", new boolean[0]);
        httpParams.put("bundle_id", AppContext.m327a().getPackageName(), new boolean[0]);
        return httpParams;
    }





    /* renamed from: b */
    public static void m9737b(CommonCallback<UserBean> aVar) {
        ((PostRequest) C4220b.m9794b().m9793b("/api/users/getBaseInfo", "getBaseInfo").params(m9745b())).execute(new C4222b(aVar));
    }

    /* renamed from: b */
    public static HttpParams m9745b() {
        HttpParams a = m9789a();
        m9767a(a);
        return a;
    }






    /* compiled from: HttpUtil.java */
    /* renamed from: e.c.a.i.d$b */
    /* loaded from: classes.dex */
    public static class C4222b extends HttpCallback {

        /* renamed from: a */
        public final /* synthetic */ CommonCallback f12976a;

        public C4222b(CommonCallback aVar) {
            this.f12976a = aVar;
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onError() {
            super.onError();
            CommonCallback aVar = this.f12976a;
            if (aVar != null) {
                aVar.mo9799a(null);
            }
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onException(int i, String str) {
            super.onException(i, str);
            CommonCallback aVar = this.f12976a;
            if (aVar != null) {
                aVar.mo9799a(null);
            }
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onNetworkError() {
            super.onNetworkError();
            CommonCallback aVar = this.f12976a;
            if (aVar != null) {
                aVar.mo9799a(null);
            }
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onSuccess(String str, String str2, boolean z, boolean z2) {
            super.onSuccess(str, str2, z, z2);
            try {
                SpUtil.m9573D().m9532j(str);
                JSONObject parseObject = JSON.parseObject(str);
                if (parseObject != null) {
                    int intValue = parseObject.getIntValue("can_watch");
                    if (intValue >= 0) {
                        SpUtil.m9573D().m9553c(intValue);
                    }
                    long longValue = parseObject.getLongValue("expired_at");
                    if (longValue > 0) {
                        SpUtil.m9573D().m9570a(longValue);
                    }
                    SpUtil.m9573D().m9564a(parseObject.getBooleanValue("isCanWatchLive"));
                    SpUtil.m9573D().m9550c(parseObject.getBooleanValue("isRealUser"));
                }
                UserBean userBean = (UserBean) JSON.parseObject(str, UserBean.class);
                if (userBean != null) {
                    if (this.f12976a != null) {
                        this.f12976a.mo9799a(userBean);
                        HttpUtil.m9706d(str);
                    }
                } else if (this.f12976a != null) {
                    this.f12976a.mo9799a(null);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* renamed from: d */
    public static void m9706d(String str) {
        try {
            JSONObject parseObject = JSON.parseObject(str);
            String string = parseObject.getString("zbToken");
            String string2 = parseObject.getString("zbUid");
            UserBean userBean = (UserBean) JSON.parseObject(str, UserBean.class);
            UserEntity userEntity = new UserEntity();
            userEntity.setUserId(string2);
            userEntity.setName(userBean.getNickname());
            userEntity.setAvatar(userBean.getAvatar_url());
            userEntity.setToken(string);
            userEntity.setIsRisk("0");
            userEntity.setSex(String.valueOf(userBean.getSexType()));
            UserInfoManager.getInstance().loadUserInfo(userEntity);
//            SLLiveSDK.getSingleton().loginSDK(AppContext.m21299a(), new C4223c());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }



}
