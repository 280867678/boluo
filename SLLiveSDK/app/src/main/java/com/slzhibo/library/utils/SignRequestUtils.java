package com.slzhibo.library.utils;

import android.text.TextUtils;
import com.j256.ormlite.stmt.query.SimpleComparison;
import com.slzhibo.library.http.RequestParams;
import java.util.Map;
import java.util.TreeMap;
import okhttp3.Request;

public class SignRequestUtils {
    public static String signRequest(Request request, TreeMap<String, Object> treeMap, String str) {
        TreeMap treeMap2 = new TreeMap($$Lambda$TEfSBt3hRUlBSSARfPEHsJesTtE.INSTANCE);
        treeMap2.putAll(treeMap);
        treeMap2.put("timeStampStr", request.header("timeStampStr"));
        treeMap2.put("randomStr", request.header("randomStr"));
        treeMap2.put("deviceId", request.header("deviceId"));
        StringBuilder sb = new StringBuilder();
        for (Object entrys : treeMap2.entrySet()) {
            Map.Entry entry = (Map.Entry)entrys;
            String str2 = (String) entry.getKey();
            Object value = entry.getValue();
            if (!TextUtils.equals(RequestParams.PAGE_SIZE, str2) && !TextUtils.equals(RequestParams.PAGE_NUMBER, str2) && value != null) {
                sb.append(str2);
                sb.append(SimpleComparison.EQUAL_TO_OPERATION);
                sb.append(value);
                sb.append("&");
            }
        }
        if (sb.indexOf("&") != -1) {
            sb.deleteCharAt(sb.lastIndexOf("&"));
        }
        return MD5Utils.hash(CommonTransferUtils.getSingleton().SIGN_API_KEY + "_" + sb.toString().toUpperCase());
    }

    public static String getRandomString() {
        return StringUtils.getRandomString(16);
    }

    public static String getTimestampString() {
        return String.valueOf(System.currentTimeMillis() / 1000);
    }
}
