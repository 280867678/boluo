package com.slzhibo.library.analytics.internal;

import android.content.Context;

import com.slzhibo.library.analytics.util.SensorsDataUtils;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;

/* renamed from: e.t.a.d.w.a */
/* loaded from: classes2.dex */
public class FragmentAPI implements IFragmentAPI {

    /* renamed from: a */
    public Set<Integer> f17598a;

    public FragmentAPI(Context context) {
        ArrayList<String> b = SensorsDataUtils.m18423b(context);
        if (b.size() > 0) {
            this.f17598a = new CopyOnWriteArraySet();
            Iterator<String> it = b.iterator();
            while (it.hasNext()) {
                this.f17598a.add(Integer.valueOf(it.next().hashCode()));
            }
        }
    }

    @Override // p067e.p304t.p305a.p306d.p309w.IFragmentAPI
    /* renamed from: a */
    public void mo4453a() {
    }
}
