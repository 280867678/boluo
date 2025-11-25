package com.slzhibo.library.ui.activity.home;

import android.text.TextUtils;
import io.reactivex.functions.Function;

/* compiled from: lambda */
/* renamed from: com.slzhibo.library.ui.activity.home.-$$Lambda$AnchorAuthActivity$WCVsx5JF_xqPab4aRvy768Phg6c  reason: invalid class name */
/* loaded from: classes8.dex */
public final /* synthetic */ class $$Lambda$AnchorAuthActivity$WCVsx5JF_xqPab4aRvy768Phg6c implements Function {
    public static final /* synthetic */ $$Lambda$AnchorAuthActivity$WCVsx5JF_xqPab4aRvy768Phg6c INSTANCE = new $$Lambda$AnchorAuthActivity$WCVsx5JF_xqPab4aRvy768Phg6c();

    private /* synthetic */ $$Lambda$AnchorAuthActivity$WCVsx5JF_xqPab4aRvy768Phg6c() {
    }

    @Override // io.reactivex.functions.Function
    public final Object apply(Object obj) {
        Boolean valueOf;
        CharSequence charSequence = (CharSequence) obj;
        valueOf = Boolean.valueOf(!TextUtils.isEmpty(charSequence));
        return valueOf;
    }
}
