package com.slzhibo.library.ui.view.widget.indexablerv.database;

import android.database.Observable;

/* loaded from: classes11.dex */
public class HeaderFooterDataObservable extends Observable<HeaderFooterDataObserver> {
    public void notifyChanged() {
        synchronized (((Observable) this).mObservers) {
            for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                ((HeaderFooterDataObserver) ((Observable) this).mObservers.get(size)).onChanged();
            }
        }
    }

    public void notifyAdd(boolean z, Object obj, Object obj2) {
        synchronized (((Observable) this).mObservers) {
            for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                ((HeaderFooterDataObserver) ((Observable) this).mObservers.get(size)).onAdd(z, obj, obj2);
            }
        }
    }

    public void notifyRemove(boolean z, Object obj) {
        synchronized (((Observable) this).mObservers) {
            for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                ((HeaderFooterDataObserver) ((Observable) this).mObservers.get(size)).onRemove(z, obj);
            }
        }
    }
}
