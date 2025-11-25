package com.slzhibo.library.ui.view.widget.indexablerv.database;

import android.database.Observable;

/* loaded from: classes11.dex */
public class IndexBarDataObservable extends Observable<IndexBarDataObserver> {
    public void notifyChanged() {
        synchronized (((Observable) this).mObservers) {
            for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                ((IndexBarDataObserver) ((Observable) this).mObservers.get(size)).onChanged();
            }
        }
    }
}
