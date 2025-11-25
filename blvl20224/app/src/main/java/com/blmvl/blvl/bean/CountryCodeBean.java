package com.blmvl.blvl.bean;

import com.blmvl.blvl.view.indexbar.bean.BaseIndexPinyinBean;
import java.io.Serializable;

/* loaded from: classes.dex */
public class CountryCodeBean extends BaseIndexPinyinBean implements Serializable {
    public boolean isSelected = false;
    public String label;
    public String name;
    public int value;

    public String getLabel() {
        return this.label;
    }

    public String getName() {
        return this.name;
    }

    @Override // com.blmvl.blvl.view.indexbar.bean.BaseIndexPinyinBean
    public String getTarget() {
        return this.label;
    }

    public int getValue() {
        return this.value;
    }

    public boolean isSelected() {
        return this.isSelected;
    }

    public void setLabel(String str) {
        this.label = str;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setSelected(boolean z) {
        this.isSelected = z;
    }

    public void setValue(int i2) {
        this.value = i2;
    }
}
