package com.slzhibo.library.http.utils;

import com.slzhibo.library.http.exception.ApiException;
import com.slzhibo.library.http.utils.RetryWithDelayUtils;
import f.a.a0.h;
import f.a.m;
import f.a.p;
import java.util.concurrent.TimeUnit;

/* loaded from: classes2.dex */
public class RetryWithDelayUtils implements h<m<? extends Throwable>, m<?>> {
    public int maxRetries;
    public int retryCount = 0;
    public int retryDelaySecond;

    public RetryWithDelayUtils(int i2, int i3) {
        this.maxRetries = i2;
        this.retryDelaySecond = i3;
    }

    public /* synthetic */ p a(Throwable th) throws Exception {
        int code;
        if ((th instanceof ApiException) && ((code = ((ApiException) th).getCode()) == 101001 || code == 200023 || code == 200163 || code == 300004 || code == 300006 || code == 200164 || code == 200165 || code == 200166 || code == 200171 || code == 1100000 || code == 200169)) {
            return m.a(th);
        }
        int i2 = this.retryCount + 1;
        this.retryCount = i2;
        if (i2 <= this.maxRetries) {
            return m.e(this.retryDelaySecond, TimeUnit.SECONDS);
        }
        return m.a(th);
    }

    public m<?> apply(m<? extends Throwable> mVar) {
        return mVar.a(new h() { // from class: e.t.a.g.m.a
            @Override // f.a.a0.h
            public final Object apply(Object obj) {
                return RetryWithDelayUtils.this.a((Throwable) obj);
            }
        });
    }
}
