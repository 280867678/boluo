package com.slzhibo.library.ui.activity.mylive;

import android.text.TextUtils;
import io.reactivex.functions.Function;

/* renamed from: com.slzhibo.library.ui.activity.mylive.-$$Lambda$LivePreNoticeActivity$HgPf54Y4C_qwJVJju0kunQpsb7A  reason: invalid class name */
/* compiled from: lambda */
public final /* synthetic */ class $$Lambda$LivePreNoticeActivity$HgPf54Y4C_qwJVJju0kunQpsb7A implements Function {
    public static final /* synthetic */ $$Lambda$LivePreNoticeActivity$HgPf54Y4C_qwJVJju0kunQpsb7A INSTANCE = new $$Lambda$LivePreNoticeActivity$HgPf54Y4C_qwJVJju0kunQpsb7A();

    private /* synthetic */ $$Lambda$LivePreNoticeActivity$HgPf54Y4C_qwJVJju0kunQpsb7A() {
    }

    @Override // io.reactivex.functions.Function
    public final Object apply(Object obj) {
        CharSequence charSequence = (CharSequence) obj;
        return Boolean.valueOf(!TextUtils.isEmpty(charSequence));
    }
}
