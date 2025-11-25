package com.slzhibo.library.utils.rxjava2adapter;

import retrofit2.Response;

/* loaded from: classes3.dex */
public final class Result<T> {
    public static <T> Result<T> error(Throwable th) {
        if (th != null) {
            return new Result<>(null, th);
        }
        throw new NullPointerException("error == null");
    }

    public static <T> Result<T> response(Response<T> response) {
        if (response != null) {
            return new Result<>(response, null);
        }
        throw new NullPointerException("response == null");
    }

    private Result(Response<T> response, Throwable th) {
    }
}
