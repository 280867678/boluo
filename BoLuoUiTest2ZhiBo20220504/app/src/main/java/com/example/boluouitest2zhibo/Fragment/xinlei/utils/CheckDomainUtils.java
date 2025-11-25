package com.example.boluouitest2zhibo.Fragment.xinlei.utils;

//package com.seven.movie.commonservice.net.domain;

import android.text.TextUtils;
import android.util.Log;

import com.example.boluouitest2zhibo.Fragment.xinlei.LiveManager.SessionManager;

import com.example.boluouitest2zhibo.Fragment.xinlei.bean.Domain;
import com.google.gson.Gson;

import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.Response;


/* loaded from: classes10.dex */
public class CheckDomainUtils {
    private static int BLOG_COUNT = 0;
    private static int DOMAIN_INDEX = 0;
    private static HttpUtil httpUtil = null;
    private static boolean isChecking = false;

    static /* synthetic */ int access$004() {
        int i = BLOG_COUNT + 1;
        BLOG_COUNT = i;
        return i;
    }

    static /* synthetic */ int access$304() {
        int i = DOMAIN_INDEX + 1;
        DOMAIN_INDEX = i;
        return i;
    }

    public static boolean needCheckDomain() {
        return PackInfoManager.getDomainFromNative() != null;
    }

    public static void replaceApiDomain() {
        if (needCheckDomain()) {
            List<String> api_url = PackInfoManager.getDomainFromNative().getAPI_URL();
            String lastDomain = PackInfoManager.getLastDomain();
            int i = 0;
            while (true) {
                if (i >= api_url.size()) {
                    i = -1;
                    break;
                } else if (TextUtils.equals(lastDomain, api_url.get(i))) {
                    break;
                } else {
                    i++;
                }
            }
            if (i == -1 || i == api_url.size() - 1) {
                Domain domainFromNative = PackInfoManager.getDomainFromNative();
                PackInfoManager.setGlobalDomain(domainFromNative.getAPI_URL().get(0));
                pullDomainAfter10M(domainFromNative.getDOMAIN_URL());
                return;
            }
            PackInfoManager.setGlobalDomain(api_url.get(i + 1));
        }
    }

    public static boolean getAskDomain(boolean z) {
        String lastDomain = PackInfoManager.getLastDomain();
        if (!z) {
            return true;
        }
        if (lastDomain == null) {
            return false;
        }
        List<String> api_url = PackInfoManager.getDomainFromNative().getAPI_URL();
        int i = 0;
        while (true) {
            if (i >= api_url.size()) {
                i = -1;
                break;
            } else if (TextUtils.equals(lastDomain, api_url.get(i))) {
                break;
            } else {
                i++;
            }
        }
        if (i == -1) {
            PackInfoManager.setGlobalDomain(api_url.get(0));
            return true;
        } else if (i == api_url.size() - 1) {
            return false;
        } else {
            PackInfoManager.setGlobalDomain(api_url.get(i + 1));
            return true;
        }
    }

    public static boolean getAskDomain() {
        String lastDomain = PackInfoManager.getLastDomain();
        if (lastDomain == null) {
            return false;
        }
        List<String> api_url = PackInfoManager.getDomainFromNative().getAPI_URL();
        int i = 0;
        while (true) {
            if (i >= api_url.size()) {
                i = -1;
                break;
            } else if (TextUtils.equals(lastDomain, api_url.get(i))) {
                break;
            } else {
                i++;
            }
        }
        if (i == -1) {
            PackInfoManager.setGlobalDomain(api_url.get(0));
            return true;
        } else if (i == api_url.size() - 1) {
            return false;
        } else {
            PackInfoManager.setGlobalDomain(api_url.get(i + 1));
            return true;
        }
    }

    public static void replaceApi(List<String> list) {
        Domain domainFromNative;
        if (!ArrayUtils.isEmpty(list) && (domainFromNative = PackInfoManager.getDomainFromNative()) != null) {
            domainFromNative.setAPI_URL(list);
            SessionManager.getDefault().setDomainStr(new Gson().toJson(domainFromNative));
        }
    }

    public static void pullDomainAfter10M(List<String> list) {
        if (!isChecking && canRetry()) {
            Initialize();
            pullDomainFromDomain(list);
        }
    }

    public static boolean canRetry() {
        long lastDomainTime = SessionManager.getDefault().getLastDomainTime();
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis - lastDomainTime <= 600000) {
            return false;
        }
        SessionManager.getDefault().setLastDomainTime(currentTimeMillis);
        return true;
    }

    public static void pullDomainFromBlog(final List<String> list) {
        if (needCheckDomain()) {
            for (int i = 0; i < list.size(); i++) {
                String trim = list.get(i).trim();
                Log.e("blog==", list.size() + "----初始化获取全局domain---->" + trim);
                httpUtil.downFile(trim, new Callback() { // from class: com.seven.movie.commonservice.net.domain.CheckDomainUtils.1
                    @Override // okhttp3.Callback
                    public void onFailure(Call call, IOException iOException) {
                        if (CheckDomainUtils.access$004() == list.size()) {
                            int unused = CheckDomainUtils.BLOG_COUNT = 0;
                            CheckDomainUtils.createDomain();
                        }
                    }

                    @Override // okhttp3.Callback
                    public void onResponse(Call call, Response response) {
                        if (response.isSuccessful()) {
                            CheckDomainUtils.setGloableDomain(response);
                        } else {
                            onFailure(null, null);
                        }
                    }
                });
            }
        }
    }

    public static void pullDomainFromDomain(final List<String> list) {
        if (list != null && !list.isEmpty()) {
            isChecking = true;
            httpUtil = HttpUtil.getInstance();
            final int size = list.size();
            String str = list.get(DOMAIN_INDEX);
            Log.e("blog==domain", list.size() + "----初始化获取全局domain---->" + str);
            httpUtil.downFile(str, new Callback() { // from class: com.seven.movie.commonservice.net.domain.CheckDomainUtils.2
                @Override // okhttp3.Callback
                public void onFailure(Call call, IOException iOException) {
                    if (CheckDomainUtils.access$304() < size) {
                        CheckDomainUtils.pullDomainFromDomain(list);
                        return;
                    }
                    int unused = CheckDomainUtils.DOMAIN_INDEX = 0;
                    CheckDomainUtils.pullDomainFromBlog(PackInfoManager.getDomainFromNative().getBLOG_URL());
                }

                @Override // okhttp3.Callback
                public void onResponse(Call call, Response response) {
                    if (response.isSuccessful()) {
                        CheckDomainUtils.setGloableDomain(response);
                    } else {
                        onFailure(null, null);
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void createDomain() {
        StringBuilder sb;
        StringBuilder sb2;
        String[] split = new SimpleDateFormat("yyyy-MM-dd").format(new Date()).toString().split("-");
        Integer valueOf = Integer.valueOf(Integer.parseInt(split[0]));
        Integer valueOf2 = Integer.valueOf(Integer.parseInt(split[1]));
        Integer valueOf3 = Integer.valueOf(Integer.parseInt(split[2]));
        if (valueOf3.intValue() > 10) {
            sb = new StringBuilder();
            sb.append("");
        } else {
            sb = new StringBuilder();
            sb.append("0");
        }
        sb.append(valueOf3);
        String sb3 = sb.toString();
        if (valueOf2.intValue() > 10) {
            sb2 = new StringBuilder();
            sb2.append("");
        } else {
            sb2 = new StringBuilder();
            sb2.append("0");
        }
        sb2.append(valueOf2);
        String str = "mahua_android" + valueOf + "" + sb2.toString() + "" + sb3;
        String str2 = "http://www." + AesUtil.encryptToHex(str, AesUtil.getKey()).substring(0, 32) + ".com";
        Log.e("blog==createDomain ", "----初始化获取全局domain---->" + str2);
        HttpUtil.getInstance().downFile(str2, new Callback() { // from class: com.seven.movie.commonservice.net.domain.CheckDomainUtils.3
            @Override // okhttp3.Callback
            public void onFailure(Call call, IOException iOException) {
                CheckDomainUtils.Initialize();
            }

            @Override // okhttp3.Callback
            public void onResponse(Call call, Response response) {
                if (response.isSuccessful()) {
                    CheckDomainUtils.setGloableDomain(response);
                } else {
                    onFailure(null, null);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void setGloableDomain(Response response) {
        String str;
        String str2;
        Initialize();
        try {
            str = response.body().string();
        } catch (IOException e) {
            e.printStackTrace();
            str = null;
        }
        if (RunEnv.getInstance().isMd()) {
            str2 = AesUtil.getSubUtilSimple(str, "==madouBegin==([0-9a-f]+)==madouEnd==");
        } else if (RunEnv.getInstance().isYt()) {
            str2 = AesUtil.getSubUtilSimple(str, "==yingtaoBegin==([0-9a-f]+)==yingtaoEnd==");
        } else {
            str2 = RunEnv.getInstance().isHlw() ? AesUtil.getSubUtilSimple(str, "==huluwaBegin==([0-9a-f]+)==huluwaEnd==") : "";
        }
        String decryptHex = AesUtil.decryptHex(str2, AesUtil.getKey());
        Domain convert2Domain = PackInfoManager.convert2Domain(decryptHex);
        if (convert2Domain != null) {
            SessionManager.getDefault().setDomainStr(decryptHex);
            PackInfoManager.setGlobalDomain(convert2Domain.getAPI_URL().get(0));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void Initialize() {
        isChecking = false;
        httpUtil = null;
        BLOG_COUNT = 0;
        DOMAIN_INDEX = 0;
    }
}

