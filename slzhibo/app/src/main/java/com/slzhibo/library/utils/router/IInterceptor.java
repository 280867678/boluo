package com.slzhibo.library.utils.router;

import android.content.Context;
import android.content.Intent;
import com.slzhibo.library.utils.router.callbacks.InterceptorCallback;

/* loaded from: classes12.dex */
public interface IInterceptor {
    void process(String str, Intent intent, Context context, InterceptorCallback interceptorCallback);
}
