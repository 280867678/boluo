package com.slzhibo.library.ui.activity.home;

import android.text.TextUtils;
import io.reactivex.functions.Function;

/* renamed from: com.slzhibo.library.ui.activity.home.-$$Lambda$AnchorAuthActivity$WCVsx5JF_xqPab4aRvy768Phg6c  reason: invalid class name */
/* compiled from: lambda */
public final /* synthetic */ class $$Lambda$AnchorAuthActivity$WCVsx5JF_xqPab4aRvy768Phg6c implements Function {
    public static final /* synthetic */ $$Lambda$AnchorAuthActivity$WCVsx5JF_xqPab4aRvy768Phg6c INSTANCE = new $$Lambda$AnchorAuthActivity$WCVsx5JF_xqPab4aRvy768Phg6c();

    private /* synthetic */ $$Lambda$AnchorAuthActivity$WCVsx5JF_xqPab4aRvy768Phg6c() {
    }

    @Override // io.reactivex.functions.Function
    public final Object apply(Object obj) {
        CharSequence charSequence = (CharSequence) obj;
        return Boolean.valueOf(!TextUtils.isEmpty(charSequence));
    }
}
