package com.slzhibo.library.utils.adapter.entity;

import java.util.List;

public interface IExpandable<T> {
    int getLevel();

    List<T> getSubItems();

    boolean isExpanded();

    void setExpanded(boolean z);
}
