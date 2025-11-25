package com.slzhibo.library.ui.view.widget.indexablerv;

import com.slzhibo.library.ui.view.widget.indexablerv.IndexableEntity;
import java.util.Comparator;

/* loaded from: classes11.dex */
class InitialComparator<T extends IndexableEntity> implements Comparator<EntityWrapper<T>> {
    @Override // java.util.Comparator
    public /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
        return compare((EntityWrapper) ((EntityWrapper) obj), (EntityWrapper) ((EntityWrapper) obj2));
    }

    public int compare(EntityWrapper<T> entityWrapper, EntityWrapper<T> entityWrapper2) {
        return entityWrapper.getIndex().compareTo(entityWrapper2.getIndex());
    }
}
