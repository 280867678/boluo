package com.slzhibo.library.ui.presenter;

import com.slzhibo.library.http.bean.HttpResultPageModel;
import io.reactivex.functions.BiFunction;
import java.util.List;

/* compiled from: lambda */
/* renamed from: com.slzhibo.library.ui.presenter.-$$Lambda$HomeAllPresenter$i3y4UUEzegyLlBX0lqRC0zlDsLI  reason: invalid class name */
/* loaded from: classes3.dex */
public final /* synthetic */ class $$Lambda$HomeAllPresenter$i3y4UUEzegyLlBX0lqRC0zlDsLI implements BiFunction {
    public static final /* synthetic */ $$Lambda$HomeAllPresenter$i3y4UUEzegyLlBX0lqRC0zlDsLI INSTANCE = new $$Lambda$HomeAllPresenter$i3y4UUEzegyLlBX0lqRC0zlDsLI();

    private /* synthetic */ $$Lambda$HomeAllPresenter$i3y4UUEzegyLlBX0lqRC0zlDsLI() {
    }

    @Override // io.reactivex.functions.BiFunction
    public final Object apply(Object obj, Object obj2) {
        HttpResultPageModel httpResultPageModel = (HttpResultPageModel) obj;
        HomeAllPresenter.lambda$initObservableZip$2(httpResultPageModel, (List) obj2);
        return httpResultPageModel;
    }
}
