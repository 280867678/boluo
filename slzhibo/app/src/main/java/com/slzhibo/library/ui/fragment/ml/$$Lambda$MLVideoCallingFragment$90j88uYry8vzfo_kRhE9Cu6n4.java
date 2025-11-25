package com.slzhibo.library.ui.fragment.ml;

import android.view.View;
import com.slzhibo.library.utils.live.RTCController;

/* compiled from: lambda */
/* renamed from: com.slzhibo.library.ui.fragment.ml.-$$Lambda$MLVideoCallingFragment$90j88uYry8vzfo_-kRhE-9Cu6n4  reason: invalid class name */
/* loaded from: classes10.dex */
public final /* synthetic */ class $$Lambda$MLVideoCallingFragment$90j88uYry8vzfo_kRhE9Cu6n4 implements View.OnClickListener {
    public static final /* synthetic */ $$Lambda$MLVideoCallingFragment$90j88uYry8vzfo_kRhE9Cu6n4 INSTANCE = new $$Lambda$MLVideoCallingFragment$90j88uYry8vzfo_kRhE9Cu6n4();

    private /* synthetic */ $$Lambda$MLVideoCallingFragment$90j88uYry8vzfo_kRhE9Cu6n4() {
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        RTCController.getInstance().switchWindow();
    }
}
