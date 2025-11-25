package com.slzhibo.library.http.exception;

/* loaded from: classes2.dex */
public class ApiException extends Exception {
    public int code;
    public String msg;

    public ApiException(Throwable th, int i2) {
        super(th);
        this.code = i2;
    }

    public int getCode() {
        return this.code;
    }

    public String getMsg() {
        return this.msg;
    }

    public void setCode(int i2) {
        this.code = i2;
    }

    public void setMsg(String str) {
        this.msg = str;
    }

    public ApiException(int i2, String str) {
        this.code = i2;
        this.msg = str;
    }
}
