package com.slzhibo.library.utils.tinypinyin.ahocorasick.interval;

import java.util.Comparator;

/* loaded from: classes12.dex */
public class IntervalableComparatorByPosition implements Comparator<Intervalable> {
    public int compare(Intervalable intervalable, Intervalable intervalable2) {
        return intervalable.getStart() - intervalable2.getStart();
    }
}
