package com.example.boluouitest2zhibo.util;

import android.app.Dialog;
import android.content.Context;
import android.text.TextUtils;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.example.boluouitest2zhibo.DialogUtil.C4326m;
import com.example.boluouitest2zhibo.R;
import com.example.boluouitest2zhibo.ToastUtil.ToastUtil;
import com.example.boluouitest2zhibo.httpUtil.HttpCallback;
import com.example.boluouitest2zhibo.httpUtil.HttpUtil;

public class GameJumpUtil {

    /* renamed from: a */
    public static void m9432a(Context context, int i) {
        Dialog a = C4326m.m9109a(context);
        C4326m.m9108a(context, a);
//        /api/game/enter
        HttpUtil.m9698e(i, new C4245a(a, context));
    }

    /* compiled from: GameJumpUtil.java */
    /* renamed from: e.c.a.k.r$a */
    /* loaded from: classes.dex */
    public static class C4245a extends HttpCallback {

        /* renamed from: a */
        public final /* synthetic */ Dialog f13053a;

        /* renamed from: b */
        public final /* synthetic */ Context f13054b;

        public C4245a(Dialog dialog, Context context) {
            this.f13053a = dialog;
            this.f13054b = context;
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onError() {
            super.onError();
            C4326m.m9110a(this.f13053a);
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onException(int i, String str) {
            super.onException(i, str);
            C4326m.m9110a(this.f13053a);
            if (!TextUtils.isEmpty(str)) {
                ToastUtil.m9104a(str);
            }
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onNetworkError() {
            super.onNetworkError();
            C4326m.m9110a(this.f13053a);
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onSuccess(String str, String str2, boolean z, boolean z2) {
            super.onSuccess(str, str2, z, z2);
            C4326m.m9110a(this.f13053a);
            if (!TextUtils.isEmpty(str)) {
                JSONObject parseObject = JSON.parseObject(str);
                if (parseObject.containsKey("url")) {
                    String string = parseObject.getString("url");
                    if (!TextUtils.isEmpty(string)) {
//                        GameWebViewActivity.m21126a(this.f13054b, string);
                        ToastUtil.m9102c(f13053a.getContext(), "GameWebViewActivity.m21126a(this.f13054b, string)\n"+string);
                    }
                }
            }
        }
    }

}
