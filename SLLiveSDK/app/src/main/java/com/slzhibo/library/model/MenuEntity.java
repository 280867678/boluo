package com.slzhibo.library.model;

//import android.support.annotation.DrawableRes;
import androidx.annotation.DrawableRes;

import com.slzhibo.library.base.BaseActivity;
import java.io.Serializable;

public class MenuEntity implements Serializable {
    private Class<? extends BaseActivity> cls;
    private boolean isChecked = false;
    public boolean isSelected = false;
    public String menuDesc;
    public String menuID;
    public int menuIcon;
    public String menuTitle;
    public int menuType;
    public int position = 0;

    public boolean isSelected() {
        return this.isSelected;
    }

    public void setSelected(boolean z) {
        this.isSelected = z;
    }

    public MenuEntity() {
    }

    public MenuEntity(String str) {
        this.menuTitle = str;
    }

    public MenuEntity(String str, int i) {
        this.menuTitle = str;
        this.menuIcon = i;
    }

    public MenuEntity(String str, int i, boolean z) {
        this.menuTitle = str;
        this.menuIcon = i;
        this.isSelected = z;
    }

    public MenuEntity(String str, int i, boolean z, int i2) {
        this.menuTitle = str;
        this.menuIcon = i;
        this.isSelected = z;
        this.menuType = i2;
    }

    public MenuEntity(String str, String str2) {
        this.menuTitle = str;
        this.menuDesc = str2;
    }

    public MenuEntity(String str, String str2, int i) {
        this.menuTitle = str;
        this.menuDesc = str2;
        this.menuIcon = i;
    }

    public MenuEntity(String str, int i, Class<? extends BaseActivity> cls2) {
        this.menuTitle = str;
        this.menuIcon = i;
        this.cls = cls2;
    }

    public MenuEntity(String str, int i, int i2, Class<? extends BaseActivity> cls2) {
        this.menuTitle = str;
        this.menuIcon = i;
        this.menuType = i2;
        this.cls = cls2;
    }

    public String getMenuTitle() {
        return this.menuTitle;
    }

    public void setMenuTitle(String str) {
        this.menuTitle = str;
    }

    @DrawableRes
    public int getMenuIcon() {
        return this.menuIcon;
    }

    public void setMenuIcon(int i) {
        this.menuIcon = i;
    }

    public Class<? extends BaseActivity> getCls() {
        return this.cls;
    }

    public void setCls(Class<? extends BaseActivity> cls2) {
        this.cls = cls2;
    }

    public int getMenuType() {
        return this.menuType;
    }

    public void setMenuType(int i) {
        this.menuType = i;
    }

    public boolean isChecked() {
        return this.isChecked;
    }

    public void setChecked(boolean z) {
        this.isChecked = z;
    }

    public String getMenuDesc() {
        return this.menuDesc;
    }

    public void setMenuDesc(String str) {
        this.menuDesc = str;
    }

    public String getMenuID() {
        return this.menuID;
    }

    public void setMenuID(String str) {
        this.menuID = str;
    }
}
