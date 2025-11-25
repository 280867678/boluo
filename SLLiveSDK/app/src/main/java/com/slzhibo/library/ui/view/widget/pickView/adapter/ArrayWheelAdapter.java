package com.slzhibo.library.ui.view.widget.pickView.adapter;

import java.util.List;

public class ArrayWheelAdapter<T> implements WheelAdapter {
    private final List<T> items;

    public ArrayWheelAdapter(List<T> list) {
        this.items = list;
    }

    @Override // com.slzhibo.library.ui.view.widget.pickView.adapter.WheelAdapter
    public Object getItem(int i) {
        return (i < 0 || i >= this.items.size()) ? "" : this.items.get(i);
    }

    @Override // com.slzhibo.library.ui.view.widget.pickView.adapter.WheelAdapter
    public int getItemsCount() {
        return this.items.size();
    }
}
