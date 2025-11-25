package com.slzhibo.library.http.function;

import com.slzhibo.library.http.bean.HttpResultModel;
import com.slzhibo.library.http.exception.ServerException;
import io.reactivex.functions.Function;

/* loaded from: classes2.dex */
public class ServerResultFunction<T> implements Function<HttpResultModel<T>, T> {
    @Override // io.reactivex.functions.Function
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
