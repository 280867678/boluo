package com.example.boluouitest2zhibo.httpUtil;

import android.annotation.SuppressLint;
import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import android.widget.Toast;

import androidx.core.app.NotificationCompat;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.example.boluouitest2zhibo.AppContext;
import com.example.boluouitest2zhibo.Event.FollowEvent;
import com.example.boluouitest2zhibo.R;
import com.example.boluouitest2zhibo.ToastUtil.ToastUtil;
import com.example.boluouitest2zhibo.bean.AppUser;
import com.example.boluouitest2zhibo.bean.ConfigBean;
import com.example.boluouitest2zhibo.bean.UserBean;
import com.example.boluouitest2zhibo.service.UploadVideoBean;
import com.example.boluouitest2zhibo.util.CustomWordUtil;
import com.example.boluouitest2zhibo.util.HttpParamUtil;
import com.example.boluouitest2zhibo.util.SpUtil;
import com.example.boluouitest2zhibo.util.VersionUtil;
import com.lzy.okgo.cache.CacheEntity;
import com.lzy.okgo.model.HttpParams;
import com.lzy.okgo.request.PostRequest;
import com.slzhibo.library.SLLiveSDK;
import com.slzhibo.library.model.UserEntity;
import com.slzhibo.library.utils.UserInfoManager;

import org.greenrobot.eventbus.EventBus;

import java.util.List;
import java.util.Map;

public class HttpUtil {

    /* renamed from: a */
    public static void m9766a(CommonCallback<ConfigBean> aVar) {
        ((PostRequest) C4220b.m9794b().m9793b("/api/home/getConfig", "getConfigInfo").params(m9700e())).execute(new C4221a(aVar));
    }
    /* renamed from: e */
    public static HttpParams m9700e() {
        HttpParams a = m9789a();

        m9767a(a);
        return a;
    }

    /* renamed from: a */
    public static HttpParams m9789a() {
//        Log.e("getConfig:oauth_id:",SpUtil.m9573D().m9535i());
//        Log.e("getConfig:version:",VersionUtil.m9100a(AppContext.m21299a()));
////        Log.e("getConfig:token:",AppUser.getInstance().getUser().getToken());
//        Log.e("getConfig:bundle_id:",AppContext.m21299a().getPackageName());
//        Log.e("getConfig:237:",str);
//        Log.e("getConfig:237:",str);
//        Log.e("getConfig:237:",str);
        HttpParams httpParams = new HttpParams();
        httpParams.put("oauth_type", "android", new boolean[0]);
        httpParams.put("oauth_id", SpUtil.m9573D().m9535i(), new boolean[0]);

        httpParams.put("version", VersionUtil.m9100a(AppContext.m21299a()), new boolean[0]);



        if (AppUser.getInstance().getUser() == null || TextUtils.isEmpty(AppUser.getInstance().getUser().getToken())) {
            httpParams.put("token", "", new boolean[0]);
        } else {
            httpParams.put("token", AppUser.getInstance().getUser().getToken(), new boolean[0]);
//            Log.e("getConfig:token:",AppUser.getInstance().getUser().getToken());
        }
        httpParams.put("new_player", "fx", new boolean[0]);

        //////////////////////////////////////////////////////////////////////////////////////////

        httpParams.put("bundle_id", AppContext.m21299a().getPackageName(), new boolean[0]);
//        httpParams.put("bundle_id", "com.dnedu.blmv", new boolean[0]);

        return httpParams;
    }


    /* compiled from: HttpUtil.java */
    /* renamed from: e.c.a.i.d$a */
    /* loaded from: classes.dex */
    public static class C4221a extends HttpCallback {

        /* renamed from: a */
        public final /* synthetic */ CommonCallback f12975a;

        public C4221a(CommonCallback aVar) {
            this.f12975a = aVar;
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onError() {
            CommonCallback aVar = this.f12975a;
            if (aVar != null) {
                aVar.mo9799a(null);
            }
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onException(int i, String str) {
            super.onException(i, str);
            CommonCallback aVar = this.f12975a;
            if (aVar != null) {
                aVar.mo9799a(null);
            }
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onNetworkError() {
            super.onNetworkError();
            CommonCallback aVar = this.f12975a;
            if (aVar != null) {
                aVar.mo9799a(null);
            }
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onSuccess(String str, String str2, boolean z, boolean z2) {
            try {
                SpUtil.m9573D().m9552c(str);
                JSONObject parseObject = JSON.parseObject(str);
                Log.e("getConfig:::::::",parseObject.toString());
                if (parseObject != null) {
                    SpUtil.m9573D().m9571a(parseObject.getIntValue("watch_is_fee_count"));
                    int intValue = parseObject.getIntValue("watch_count");
                    if (intValue > 0) {
                        SpUtil.m9573D().m9548d(intValue);
                    }
                    long longValue = parseObject.getLongValue("timestamp");
                    long w = SpUtil.m9573D().m9517w();
                    SpUtil.m9573D().m9530k(parseObject.getString("feature_page_ads"));
                    if (longValue != w) {
                        SpUtil.m9573D().m9561b(longValue);
                        SpUtil.m9573D().m9549d();
                        SpUtil.m9573D().m9554c();
                    }
                    SpUtil.m9573D().m9562b(parseObject.getIntValue("game_bottom_nav_show"));
                }
                ConfigBean configBean = (ConfigBean) JSON.parseObject(str, ConfigBean.class);
                if (configBean != null && !TextUtils.isEmpty(configBean.getSpareUrls())) {
                    SpUtil.m9573D().m9534i(configBean.getSpareUrls());
                }
                if (this.f12975a != null) {
                    this.f12975a.mo9799a(configBean);
                }
            } catch (Exception e) {
                e.printStackTrace();
                CommonCallback aVar = this.f12975a;
                if (aVar != null) {
                    aVar.mo9799a(null);
                }
            }
        }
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
    /* renamed from: a */
    public static HttpParams m9767a(HttpParams httpParams) {
//        Log.e("getConfig:84getValue8484:","entry.getValue().get(0)1111111111111111111111");
        try {
            JSONObject jSONObject = new JSONObject();
            for (Map.Entry<String, List<String>> entry : httpParams.urlParamsMap.entrySet()) {
                jSONObject.put(entry.getKey(), (Object) entry.getValue().get(0));
//                Log.e("getConfig:84getKey8484:",entry.getKey());
//                Log.e("getConfig:84getValue8484:",entry.getValue().get(0));

            }
            httpParams.urlParamsMap.clear();
            JSONObject parseObject = JSON.parseObject(HttpParamUtil.m9791a(jSONObject.toJSONString()));
            httpParams.put("timestamp", parseObject.getString("timestamp"), new boolean[0]);
            httpParams.put(CacheEntity.DATA, parseObject.getString(CacheEntity.DATA), new boolean[0]);
            httpParams.put("sign", parseObject.getString("sign"), new boolean[0]);
            Log.e("請求參數加密後=====" , httpParams.toString());
        } catch (Exception e) {
            e.printStackTrace();
        }
        return httpParams;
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
            Log.e("getBaseInfo:",str);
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
                Log.e("HttpUtil:237:",str);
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

    /**
     * 直播信息
     * @param str
     */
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
            Log.e("直播信息:HttpUtil:m9706d:",str);
            Log.e("直播信息:HttpUtil:zbToken:",string);
            Log.e("直播信息:HttpUtil:zbUid:",string2);
            SLLiveSDK.getSingleton().loginSDK(AppContext.m21299a(), new C4223c());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* compiled from: HttpUtil.java */
    /* renamed from: e.c.a.i.d$c */
    /* loaded from: classes.dex */
    public static class C4223c implements SLLiveSDK.LiveSDKLoginCallbackListener {
        @Override // com.slzhibo.library.SLLiveSDK.LiveSDKLoginCallbackListener
        public void onLoginFailListener(Context context) {
            Log.e("HttpUtil:::::313::","---------onLoginFail---------public static class C4223c implements SLLiveSDK.LiveSDKLoginCallbackListener");
        }


        @Override // com.slzhibo.library.SLLiveSDK.LiveSDKLoginCallbackListener
        public void onLoginSuccessListener(Context context) {
            Log.e("HttpUtil:::::319::","---------onLoginSuccess---------public static class C4223c implements SLLiveSDK.LiveSDKLoginCallbackListener");
        }
    }






    /* renamed from: e */
    public static void m9694e(String str, String str2, HttpCallback aVar) {
        ((PostRequest) C4220b.m9794b().m9793b("/api/mv/watching", "submit_play_data").params(m9761a(str, SpUtil.m9573D().m9517w(), str2))).execute(aVar);
    }
    /* renamed from: a */
    public static HttpParams m9761a(String str, long j, String str2) {
        HttpParams a = m9789a();
        a.put("timestamp", j, new boolean[0]);
        a.put("id_log", str2, new boolean[0]);
        a.put("log", str, new boolean[0]);
        m9767a(a);
        return a;
    }

    /* renamed from: d */
    public static void m9705d(String str, HttpCallback aVar) {
        ((PostRequest) C4220b.m9794b().m9793b("/api/users/invitation", "writeInviteCode").params(m9681g(str))).execute(aVar);
    }
    /* renamed from: g */
    public static HttpParams m9681g(String str) {
        HttpParams a = m9789a();
        a.put("aff", str, new boolean[0]);
        m9767a(a);
        return a;
    }


    /* renamed from: e */
    public static void m9698e(int i, HttpCallback aVar) {
        ((PostRequest) C4220b.m9794b().m9793b("/api/game/enter", "getGameInfo").params(m9684g(i))).execute(aVar);
    }

    /* renamed from: g */
    public static HttpParams m9684g(int i) {
        HttpParams a = m9789a();
        a.put("id", i, new boolean[0]);
        m9767a(a);
        return a;
    }











    /* renamed from: d */
    public static void m9707d(HttpCallback aVar) {
        ((PostRequest) C4220b.m9794b().m9793b("/api/product/list", "getCoinRechargeList").params(m9725c())).execute(aVar);
    }

    /* renamed from: c */
    public static HttpParams m9725c() {
        HttpParams a = m9789a();
        a.put("type", 2, new boolean[0]);
        m9767a(a);
        return a;
    }



    /* renamed from: b */
    public static void m9735b(String str) {
        C4220b.m9794b().m9797a(str);
    }










    /* renamed from: a */

    /**
     *  HomePageActivity   onClick
     * @param i
     * @param aVar
     */
    public static void m9783a(int i, CommonCallback<Integer> aVar) {
        if (i == AppUser.getInstance().getUser().getUid()) {
            ToastUtil.m9102c(AppContext.m21299a(), CustomWordUtil.m9463a((int) R.string.cannot_follow_self));
        } else {
            ((PostRequest) C4220b.m9794b().m9793b("/api/users/following", "addAttention").params(m9654p(i))).execute(new C4224d(i, aVar));
        }
    }


    /* renamed from: p */
    public static HttpParams m9654p(int i) {
        HttpParams a = m9789a();
        a.put("to_uid", i, new boolean[0]);
        m9767a(a);
        return a;
    }

    /* compiled from: HttpUtil.java */
    /* renamed from: e.c.a.i.d$d */
    /* loaded from: classes.dex */
    public static class C4224d extends HttpCallback {

        /* renamed from: a */
        public final /* synthetic */ int f12977a;

        /* renamed from: b */
        public final /* synthetic */ CommonCallback f12978b;

        public C4224d(int i, CommonCallback aVar) {
            this.f12977a = i;
            this.f12978b = aVar;
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onException(int i, String str) {
            super.onException(i, str);
            if (!TextUtils.isEmpty(str)) {
                ToastUtil.m9102c(AppContext.m21299a(), str);
            }
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onSuccess(String str, String str2, boolean z, boolean z2) {

            try {
                JSONObject parseObject = JSON.parseObject(str);
                int intValue = parseObject.getIntValue("is_attention");
                String string = parseObject.getString(NotificationCompat.CATEGORY_MESSAGE);
                if (!TextUtils.isEmpty(string)) {
                    ToastUtil.m9102c(AppContext.m21299a(), string);
                }
//                EventBus.m309d().m320a(new FollowEvent(this.f12977a, intValue));
                EventBus.getDefault().post(new FollowEvent(this.f12977a, intValue));
                if (this.f12978b != null) {
                    this.f12978b.mo9799a(Integer.valueOf(intValue));
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }





    /* renamed from: i */
    public static void m9674i(int i, HttpCallback aVar) {
        ((PostRequest) C4220b.m9794b().m9793b("/api/users/getUserHome", "get_user_info").params(m9666l(i))).execute(aVar);
    }

    /* renamed from: l */
    public static HttpParams m9666l(int i) {
        HttpParams a = m9789a();
        a.put("to_uid", i, new boolean[0]);
        m9767a(a);
        return a;
    }
















    /* renamed from: a */
    public static void m9768a(UploadVideoBean uploadVideoBean, HttpCallback aVar) {
        ((PostRequest) C4220b.m9794b().m9793b("/api/mv/upload", "postVideo").params(m9769a(uploadVideoBean))).execute(aVar);
    }

    /* renamed from: a */
    public static HttpParams m9769a(UploadVideoBean uploadVideoBean) {
        HttpParams a = m9789a();
        a.put("title", uploadVideoBean.title, new boolean[0]);
        a.put("img_url", uploadVideoBean.thumbUrl, new boolean[0]);
        a.put("url", uploadVideoBean.videoUrl, new boolean[0]);
        a.put("tags", uploadVideoBean.tags, new boolean[0]);
        a.put("thumb_height", uploadVideoBean.thumbHeight, new boolean[0]);
        a.put("thumb_width", uploadVideoBean.thumbWidth, new boolean[0]);
        a.put("coins", uploadVideoBean.coins, new boolean[0]);
        m9767a(a);
        return a;
    }





}
