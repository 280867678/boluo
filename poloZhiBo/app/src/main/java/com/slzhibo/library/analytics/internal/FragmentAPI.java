package com.slzhibo.library.analytics.internal;

import android.content.Context;
import com.slzhibo.library.analytics.util.SensorsDataUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;

/* loaded from: classes2.dex */
public class FragmentAPI implements IFragmentAPI {
    private Set<Integer> mAutoTrackFragments;

    @Override // com.slzhibo.library.analytics.internal.IFragmentAPI
    public void trackFragmentAppViewScreen() {
    }

    public FragmentAPI(Context context) {
        ArrayList<String> autoTrackFragments = SensorsDataUtils.getAutoTrackFragments(context);
        if (autoTrackFragments.size() > 0) {
            this.mAutoTrackFragments = new CopyOnWriteArraySet();
            Iterator<String> it2 = autoTrackFragments.iterator();
            while (it2.hasNext()) {
                this.mAutoTrackFragments.add(Integer.valueOf(it2.next().hashCode()));
            }
        }
    }
}
