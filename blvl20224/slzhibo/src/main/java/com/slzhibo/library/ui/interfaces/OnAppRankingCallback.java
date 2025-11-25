package com.slzhibo.library.ui.interfaces;

import java.util.List;

/* loaded from: classes2.dex */
public interface OnAppRankingCallback {
    void onAppRankingFail();

    void onAppRankingSuccess(List<String> list, List<String> list2);
}
