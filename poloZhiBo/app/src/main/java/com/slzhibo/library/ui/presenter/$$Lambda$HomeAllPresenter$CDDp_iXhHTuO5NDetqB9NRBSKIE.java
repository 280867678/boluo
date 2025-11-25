package com.slzhibo.library.ui.presenter;

import com.slzhibo.library.http.bean.HttpResultPageModel;
import com.slzhibo.library.utils.AppUtils;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.functions.Function;

/* compiled from: lambda */
/* renamed from: com.slzhibo.library.ui.presenter.-$$Lambda$HomeAllPresenter$CDDp_iXhHTuO5NDetqB9NRBSKIE  reason: invalid class name */
/* loaded from: classes2.dex */
public final /* synthetic */ class $$Lambda$HomeAllPresenter$CDDp_iXhHTuO5NDetqB9NRBSKIE implements Function {
    public static final /* synthetic */ $$Lambda$HomeAllPresenter$CDDp_iXhHTuO5NDetqB9NRBSKIE INSTANCE = new $$Lambda$HomeAllPresenter$CDDp_iXhHTuO5NDetqB9NRBSKIE();

    private /* synthetic */ $$Lambda$HomeAllPresenter$CDDp_iXhHTuO5NDetqB9NRBSKIE() {
    }

    @Override // io.reactivex.functions.Function
    public final Object apply(Object obj) {
        ObservableSource just;
        just = Observable.just(AppUtils.formatHttpResultPageModel((HttpResultPageModel) obj));
        return just;
    }
}
