package com.slzhibo.library.analytics;

import android.content.Context;
import android.view.OrientationEventListener;

/* renamed from: e.t.a.d.s */
/* loaded from: classes2.dex */
public class SensorsDataScreenOrientationDetector extends OrientationEventListener {
    public SensorsDataScreenOrientationDetector(Context context, int i) {
        super(context, i);
    }

    @Override // android.view.OrientationEventListener
    public void onOrientationChanged(int i) {
        if (i == -1 || i < 45 || i > 315) {
            return;
        }
        if (i > 45 && i < 135) {
        }
    }
}
