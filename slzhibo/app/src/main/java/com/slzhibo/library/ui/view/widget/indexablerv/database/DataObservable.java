package com.slzhibo.library.ui.view.widget.indexablerv.database;

import android.database.Observable;

/* loaded from: classes11.dex */
public class DataObservable extends Observable<DataObserver> {
    public void notifyInited() {
        synchronized (((Observable) this).mObservers) {
            for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                ((DataObserver) ((Observable) this).mObservers.get(size)).onInited();
            }
        }
    }

    public void notifyChanged() {
        synchronized (((Observable) this).mObservers) {
            for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                ((DataObserver) ((Observable) this).mObservers.get(size)).onChanged();
            }
        }
    }

    public void notifySetListener(int i) {
        synchronized (((Observable) this).mObservers) {
            for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                ((DataObserver) ((Observable) this).mObservers.get(size)).onSetListener(i);
            }
        }
    }
}
