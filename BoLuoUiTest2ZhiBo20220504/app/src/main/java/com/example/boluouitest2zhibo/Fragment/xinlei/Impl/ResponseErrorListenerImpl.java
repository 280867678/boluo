package com.example.boluouitest2zhibo.Fragment.xinlei.Impl;



import android.content.Context;
import android.net.ParseException;

import com.example.boluouitest2zhibo.Fragment.xinlei.entity.SessionUser;
import com.example.boluouitest2zhibo.Fragment.xinlei.utils.CheckDomainUtils;
import com.example.boluouitest2zhibo.Fragment.xinlei.utils.ShowToast;
import com.example.boluouitest2zhibo.Fragment.xinlei.utils.StringUtils;
import com.google.gson.JsonIOException;
import com.google.gson.JsonParseException;

import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import me.jessyan.rxerrorhandler.handler.listener.ResponseErrorListener;
import org.json.JSONException;
import retrofit2.HttpException;

/* loaded from: classes10.dex */
public class ResponseErrorListenerImpl implements ResponseErrorListener {
    @Override // me.jessyan.rxerrorhandler.handler.listener.ResponseErrorListener
    public void handleResponseError(Context context, Throwable th) {
        String str;
        if (th instanceof UnknownHostException) {
            str = "网络不可用";
        } else if (th instanceof SocketTimeoutException) {
            str = "请求网络超时";
        } else if (th instanceof NoNetworkException) {
            str = "没有网络连接";
        } else if (th instanceof HttpException) {
            str = convertStatusCode((HttpException) th);
        } else if ((th instanceof JsonParseException) || (th instanceof ParseException) || (th instanceof JSONException) || (th instanceof JsonIOException)) {
            str = "";
        } else {
            str = th instanceof SocketException ? "网络连接错误" : "网络错误";
        }
        CheckDomainUtils.replaceApiDomain();
        if (StringUtils.isNotEmpty(str)) {
            ShowToast.showShort(str);
        }
    }

    private String convertStatusCode(HttpException httpException) {
        String str;
        if (httpException.code() == 500) {
            str = "服务器发生错误";
        } else if (httpException.code() == 404) {
            str = "请求地址不存在";
        } else if (httpException.code() == 403) {
            str = "请求被服务器拒绝";
        } else if (httpException.code() == 401) {
            str = "未授权";
        } else {
            str = httpException.code() == 307 ? "请求被重定向到其他页面" : httpException.message();
        }
        if (String.valueOf(httpException.code()).startsWith(SessionUser.AUTH_LOU_FENG)) {
            return "";
        }
        return str + "(错误码：" + httpException.code() + ")";
    }
}

