package com.slzhibo.library.ui.presenter;

import com.slzhibo.library.http.bean.HttpResultPageModel;
import com.slzhibo.library.utils.AppUtils;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.functions.Function;

/* compiled from: lambda */
/* renamed from: com.slzhibo.library.ui.presenter.-$$Lambda$HomeAllPresenter$3$Sqb3Ub79pbL_GNuSvFeBVDgr4Y0  reason: invalid class name */
/* loaded from: classes3.dex */
public final /* synthetic */ class $$Lambda$HomeAllPresenter$3$Sqb3Ub79pbL_GNuSvFeBVDgr4Y0 implements Function {
    public static final /* synthetic */ $$Lambda$HomeAllPresenter$3$Sqb3Ub79pbL_GNuSvFeBVDgr4Y0 INSTANCE = new $$Lambda$HomeAllPresenter$3$Sqb3Ub79pbL_GNuSvFeBVDgr4Y0();

    private /* synthetic */ $$Lambda$HomeAllPresenter$3$Sqb3Ub79pbL_GNuSvFeBVDgr4Y0() {
    }

    @Override // io.reactivex.functions.Function
    public final Object apply(Object obj) {
        ObservableSource just;
        just = Observable.just(AppUtils.formatHttpResultPageModel((HttpResultPageModel) obj));
        return just;
    }
}
