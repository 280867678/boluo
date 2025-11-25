package com.slzhibo.library.utils.adapter.entity;

import java.util.List;

/* loaded from: classes12.dex */
public interface IExpandable<T> {
    int getLevel();

    List<T> getSubItems();

    boolean isExpanded();

    void setExpanded(boolean z);
}
