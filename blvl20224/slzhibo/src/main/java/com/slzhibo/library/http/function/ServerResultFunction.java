package com.slzhibo.library.http.function;

import com.slzhibo.library.http.bean.HttpResultModel;
import com.slzhibo.library.http.exception.ServerException;
import f.a.a0.h;

/* loaded from: classes2.dex */
public class ServerResultFunction<T> implements h<HttpResultModel<T>, T> {
    @Override // f.a.a0.h
    public /* bridge */ /* synthetic */ Object apply(Object obj) throws Exception {
        return apply((HttpResultModel) ((HttpResultModel) obj));
    }

    public T apply(HttpResultModel<T> httpResultModel) {
        if (httpResultModel.isSuccess()) {
            return httpResultModel.getData();
        }
        throw new ServerException(httpResultModel.getCode(), httpResultModel.getMessage());
    }
}
