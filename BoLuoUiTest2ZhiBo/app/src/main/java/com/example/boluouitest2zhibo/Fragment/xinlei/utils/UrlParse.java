package com.example.boluouitest2zhibo.Fragment.xinlei.utils;



import android.text.TextUtils;

import java.net.URL;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes10.dex */
public class UrlParse {
    public static String urlParamForKey(String str, String str2) {
        if (StringUtils.isEmpty(str) || StringUtils.isEmpty(str2)) {
            return "0";
        }
        Map<String, String> parseUrlParam = parseUrlParam(str);
        if (parseUrlParam.size() == 0) {
            return "0";
        }
        for (String str3 : parseUrlParam.keySet()) {
            if (str3.equals(str2)) {
                return parseUrlParam.get(str2);
            }
        }
        return "0";
    }

    public static Map<String, String> parseUrlParam(String str) {
        HashMap hashMap = new HashMap();
        if (StringUtils.isEmpty(str) || str.lastIndexOf("?") == -1) {
            return hashMap;
        }
        String fetchUrlParam = fetchUrlParam(str);
        String[] split = fetchUrlParam.split("&");
        if (split.length == 0) {
            String[] split2 = fetchUrlParam.split("=");
            if (split2.length != 2) {
                return hashMap;
            }
            hashMap.put(split2[0], split2[1]);
            return hashMap;
        }
        for (String str2 : split) {
            String[] split3 = str2.split("=");
            if (split3.length == 2) {
                hashMap.put(split3[0], split3[1]);
            }
        }
        return hashMap;
    }

    public static String fetchUrlNoParam(String str) {
        if (StringUtils.isEmpty(str)) {
            return "";
        }
        int lastIndexOf = str.lastIndexOf("?");
        return lastIndexOf == -1 ? str : str.substring(0, lastIndexOf);
    }

    public static String fetchUrlParam(String str) {
        if (StringUtils.isEmpty(str)) {
            return "";
        }
        int lastIndexOf = str.lastIndexOf("?");
        return lastIndexOf == -1 ? str : str.substring(lastIndexOf + 1);
    }

    public static String fetchUrlPath(String str) {
        if (!str.startsWith("http")) {
            return str;
        }
        try {
            URL url = new URL(str);
            String path = url.getPath();
            if (path.startsWith("/vback_m")) {
                path = path.substring(8);
            } else if (path.startsWith("/vback")) {
                path = path.substring(6);
            } else if (path.startsWith("/video")) {
                path = path.substring(6);
            }
            String query = url.getQuery();
            if (TextUtils.isEmpty(query)) {
                return path;
            }
            return path + "?" + query;
        } catch (Exception e) {
            e.printStackTrace();
            return str;
        }
    }

    public static String fetchPath(String str) {
        if (!str.startsWith("http") || !str.startsWith("HTTP")) {
            String fetchUrlNoParam = fetchUrlNoParam(str);
            return fetchUrlNoParam.startsWith("/mback") ? fetchUrlNoParam.substring(6) : fetchUrlNoParam;
        }
        try {
            String path = new URL(str).getPath();
            return path.startsWith("/mback") ? path.substring(6) : path;
        } catch (Exception e) {
            e.printStackTrace();
            return str;
        }
    }
}

