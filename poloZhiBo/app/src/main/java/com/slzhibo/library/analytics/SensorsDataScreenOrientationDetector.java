package com.slzhibo.library.analytics;

import android.content.Context;
import android.view.OrientationEventListener;

/* loaded from: classes2.dex */
public class SensorsDataScreenOrientationDetector extends OrientationEventListener {
    @Override // android.view.OrientationEventListener
    public void onOrientationChanged(int i) {
        if (i == -1 || i < 45 || i > 315) {
            return;
        }
        if (i > 45 && i < 135) {
        }
    }

    public SensorsDataScreenOrientationDetector(Context context, int i) {
        super(context, i);
    }
}
