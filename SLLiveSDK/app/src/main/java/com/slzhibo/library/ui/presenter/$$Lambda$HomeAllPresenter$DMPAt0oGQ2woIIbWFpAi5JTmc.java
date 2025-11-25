package com.slzhibo.library.ui.presenter;

import com.slzhibo.library.http.bean.HttpResultPageModel;
import com.slzhibo.library.utils.AppUtils;
import io.reactivex.Observable;
import io.reactivex.functions.Function;

/* renamed from: com.slzhibo.library.ui.presenter.-$$Lambda$HomeAllPresenter$DMPAt0-oGQ2woIIbWF-pAi5JTmc  reason: invalid class name */
/* compiled from: lambda */
public final /* synthetic */ class $$Lambda$HomeAllPresenter$DMPAt0oGQ2woIIbWFpAi5JTmc implements Function {
    public static final /* synthetic */ $$Lambda$HomeAllPresenter$DMPAt0oGQ2woIIbWFpAi5JTmc INSTANCE = new $$Lambda$HomeAllPresenter$DMPAt0oGQ2woIIbWFpAi5JTmc();

    private /* synthetic */ $$Lambda$HomeAllPresenter$DMPAt0oGQ2woIIbWFpAi5JTmc() {
    }

    @Override // io.reactivex.functions.Function
    public final Object apply(Object obj) {
        return Observable.just(AppUtils.formatHttpResultPageModel((HttpResultPageModel) obj));
    }
}
