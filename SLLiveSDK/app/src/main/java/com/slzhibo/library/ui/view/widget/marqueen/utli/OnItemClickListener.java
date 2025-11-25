package com.slzhibo.library.ui.view.widget.marqueen.utli;

import android.view.View;

public interface OnItemClickListener<V extends View, E> {
    void onItemClickListener(V v, E e, int i);
}
