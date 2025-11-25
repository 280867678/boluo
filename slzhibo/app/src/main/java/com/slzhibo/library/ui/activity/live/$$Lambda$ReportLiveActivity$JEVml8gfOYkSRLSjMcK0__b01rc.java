package com.slzhibo.library.ui.activity.live;

import android.text.TextUtils;
import io.reactivex.functions.Function;

/* compiled from: lambda */
/* renamed from: com.slzhibo.library.ui.activity.live.-$$Lambda$ReportLiveActivity$JEVml8gfOYkSRLSjMcK0__b01rc  reason: invalid class name */
/* loaded from: classes8.dex */
public final /* synthetic */ class $$Lambda$ReportLiveActivity$JEVml8gfOYkSRLSjMcK0__b01rc implements Function {
    public static final /* synthetic */ $$Lambda$ReportLiveActivity$JEVml8gfOYkSRLSjMcK0__b01rc INSTANCE = new $$Lambda$ReportLiveActivity$JEVml8gfOYkSRLSjMcK0__b01rc();

    private /* synthetic */ $$Lambda$ReportLiveActivity$JEVml8gfOYkSRLSjMcK0__b01rc() {
    }

    @Override // io.reactivex.functions.Function
    public final Object apply(Object obj) {
        Boolean valueOf;
        CharSequence charSequence = (CharSequence) obj;
        valueOf = Boolean.valueOf(!TextUtils.isEmpty(charSequence));
        return valueOf;
    }
}
