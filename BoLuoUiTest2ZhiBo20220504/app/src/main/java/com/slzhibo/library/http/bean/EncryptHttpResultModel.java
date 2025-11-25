package com.slzhibo.library.http.bean;

import com.slzhibo.library.http.utils.EncryptUtil;

import java.io.Serializable;

import com.slzhibo.library.utils.CommonTransferUtils;

/* loaded from: classes2.dex */
public class EncryptHttpResultModel implements Serializable {
    public int code = 0;
    public EncryptMode data = null;
    public String msg;
    public int status;

    /* loaded from: classes2.dex */
    public static class EncryptMode implements Serializable {
        public String data;
        public String key;

        public String getJsonData() throws Exception {
            return EncryptUtil.DESDecrypt(EncryptUtil.RSADecrypt(CommonTransferUtils.m1583a().f20072c, this.key), this.data);
        }
    }

    public int getCode() {
        return this.code;
    }

    public String getJsonData() {
        try {
            return this.data.getJsonData();
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }

    public String getMessage() {
        return this.msg;
    }

    public int getStatus() {
        return this.status;
    }

    public boolean isSuccess() {
        return this.code == 100001 || this.status == 1;
    }

    public void setMessage(String str) {
        this.msg = str;
    }

    public void setStatus(int i) {
        this.status = i;
    }
}
