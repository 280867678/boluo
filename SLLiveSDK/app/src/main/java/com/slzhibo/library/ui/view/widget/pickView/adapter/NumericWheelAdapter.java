package com.slzhibo.library.ui.view.widget.pickView.adapter;

public class NumericWheelAdapter implements WheelAdapter {
    private final int maxValue;
    private final int minValue;

    public NumericWheelAdapter(int i, int i2) {
        this.minValue = i;
        this.maxValue = i2;
    }

    @Override // com.slzhibo.library.ui.view.widget.pickView.adapter.WheelAdapter
    public Object getItem(int i) {
        if (i < 0 || i >= getItemsCount()) {
            return 0;
        }
        return Integer.valueOf(this.minValue + i);
    }

    @Override // com.slzhibo.library.ui.view.widget.pickView.adapter.WheelAdapter
    public int getItemsCount() {
        return (this.maxValue - this.minValue) + 1;
    }
}
