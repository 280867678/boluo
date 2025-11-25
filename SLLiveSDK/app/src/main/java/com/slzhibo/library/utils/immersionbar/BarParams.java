package com.slzhibo.library.utils.immersionbar;

//import android.support.annotation.ColorInt;
//import android.support.annotation.FloatRange;
import android.view.View;

import androidx.annotation.ColorInt;
import androidx.annotation.FloatRange;

import com.slzhibo.library.utils.ConstantUtils;
import java.util.HashMap;
import java.util.Map;

public class BarParams implements Cloneable {
    @FloatRange(from = 0.0d, to = ConstantUtils.COMPONENTS_HEIGHT_PROPORTION)
    public float autoNavigationBarDarkModeAlpha = 0.0f;
    public boolean autoNavigationBarDarkModeEnable = false;
    @FloatRange(from = 0.0d, to = ConstantUtils.COMPONENTS_HEIGHT_PROPORTION)
    public float autoStatusBarDarkModeAlpha = 0.0f;
    public boolean autoStatusBarDarkModeEnable = false;
    public boolean barEnable = true;
    public BarHide barHide = BarHide.FLAG_SHOW_BAR;
    @FloatRange(from = 0.0d, to = ConstantUtils.COMPONENTS_HEIGHT_PROPORTION)
    public float contentAlpha = 0.0f;
    @ColorInt
    public int contentColor = 0;
    @ColorInt
    public int contentColorTransform = -16777216;
    public int defaultNavigationBarColor = -16777216;
    public boolean fits = false;
    public boolean fitsLayoutOverlapEnable = true;
    @ColorInt
    public int flymeOSStatusBarFontColor;
    @ColorInt
    public int flymeOSStatusBarFontTempColor;
    public boolean fullScreen = false;
    public boolean hideNavigationBar = false;
    public boolean isSupportActionBar = false;
    public boolean keyboardEnable = false;
    public int keyboardMode = 18;
    @FloatRange(from = 0.0d, to = ConstantUtils.COMPONENTS_HEIGHT_PROPORTION)
    public float navigationBarAlpha = 0.0f;
    @ColorInt
    public int navigationBarColor = -16777216;
    @ColorInt
    public int navigationBarColorTransform = -16777216;
    public boolean navigationBarDarkIcon = false;
    public boolean navigationBarEnable = true;
    @FloatRange(from = 0.0d, to = ConstantUtils.COMPONENTS_HEIGHT_PROPORTION)
    public float navigationBarTempAlpha = 0.0f;
    public boolean navigationBarWithEMUI3Enable = true;
    public boolean navigationBarWithKitkatEnable = true;
    OnBarListener onBarListener;
    OnKeyboardListener onKeyboardListener;
    OnNavigationBarListener onNavigationBarListener;
    @FloatRange(from = 0.0d, to = ConstantUtils.COMPONENTS_HEIGHT_PROPORTION)
    public float statusBarAlpha = 0.0f;
    @ColorInt
    public int statusBarColor = 0;
    public boolean statusBarColorEnabled = true;
    @ColorInt
    public int statusBarColorTransform = -16777216;
    public boolean statusBarDarkFont = false;
    @FloatRange(from = 0.0d, to = ConstantUtils.COMPONENTS_HEIGHT_PROPORTION)
    public float statusBarTempAlpha = 0.0f;
    public View statusBarView;
    public View titleBarView;
    @FloatRange(from = 0.0d, to = ConstantUtils.COMPONENTS_HEIGHT_PROPORTION)
    public float viewAlpha = 0.0f;
    Map<View, Map<Integer, Integer>> viewMap = new HashMap();

    /* access modifiers changed from: protected */
    @Override // java.lang.Object
    public BarParams clone() {
        try {
            return (BarParams) super.clone();
        } catch (CloneNotSupportedException unused) {
            return null;
        }
    }
}
