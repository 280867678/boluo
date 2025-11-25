package com.slzhibo.library.http.exception;

//package com.slzhibo.library.http.exception;

/* loaded from: classes2.dex */
public class ServerException extends RuntimeException {
    public int code;
    public String msg;

    public ServerException(int i, String str) {
        this.code = i;
        this.msg = str;
    }

    public int getCode() {
        return this.code;
    }

    public String getMsg() {
        return this.msg;
    }
}

