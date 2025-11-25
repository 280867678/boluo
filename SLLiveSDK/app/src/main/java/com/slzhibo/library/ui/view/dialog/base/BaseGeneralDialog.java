package com.slzhibo.library.ui.view.dialog.base;

import android.app.Dialog;
import android.content.Context;
//import android.support.annotation.LayoutRes;
//import android.support.annotation.NonNull;
import android.view.MotionEvent;
import android.view.View;
import android.view.Window;

import androidx.annotation.LayoutRes;
import androidx.annotation.NonNull;

import com.blankj.utilcode.util.ScreenUtils;
import com.slzhibo.library.R;
import com.slzhibo.library.utils.SoftKeyboardUtils;

public abstract class BaseGeneralDialog extends Dialog {
    protected Context mContext;
    protected int mHeightPixels;
    protected int mWidthPixels;
    protected Window mWindow;

    /* access modifiers changed from: protected */
    public boolean getCancelOutside() {
        return true;
    }

    public float getDimAmount() {
        return 0.7f;
    }

    public int getGravityType() {
        return 80;
    }

    /* access modifiers changed from: protected */
    public double getHeightScale() {
        return 0.0d;
    }

    /* access modifiers changed from: protected */
    @LayoutRes
    public abstract int getLayoutRes();

    /* access modifiers changed from: protected */
    public double getWidthScale() {
        return 0.0d;
    }

    /* access modifiers changed from: protected */
    public abstract void initView();

    /* access modifiers changed from: protected */
    public boolean isDynamicSetWindowHeight() {
        return false;
    }

    public BaseGeneralDialog(@NonNull Context context) {
        this(context, R.style.fq_GeneralBottomDialogStyle);
    }

    public BaseGeneralDialog(@NonNull Context context, int i) {
        super(context, i);
        this.mContext = context;
        this.mWidthPixels = ScreenUtils.getScreenWidth();
        this.mHeightPixels = ScreenUtils.getScreenHeight();
        setContentView(getLayoutRes());
        initWindowInfo();
        initView();
        initListener();
    }

    /* access modifiers changed from: protected */
    public void initListener() {
        initSoftInputListener();
    }

    public void show() {
        Window window = this.mWindow;
        if (window != null) {
            window.setFlags(8, 8);
            super.show();
            this.mWindow.clearFlags(8);
        }
    }

    public void dismiss() {
        SoftKeyboardUtils.hideDialogSoftKeyboard(this);
        try {
            super.dismiss();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void setWindowHeightByProportion(double d) {
        if (this.mWindow != null) {
            int i = -2;
            if (d > 0.0d) {
                i = (int) (((double) this.mWidthPixels) / d);
            }
            this.mWindow.setLayout(-1, i);
        }
    }

    /* access modifiers changed from: protected */
    public int getDialogHeight() {
        int i;
        if (getHeightScale() <= 0.0d || (i = this.mHeightPixels) <= 0) {
            return -2;
        }
        return (int) (((double) i) * getHeightScale());
    }

    /* access modifiers changed from: protected */
    public void setDialogCancelable(boolean z) {
        setCancelable(z);
        setCanceledOnTouchOutside(z);
    }

    private void initWindowInfo() {
        int i;
        this.mWindow = getWindow();
        if (this.mWindow != null) {
            int i2 = -1;
            if (getWidthScale() > 0.0d && (i = this.mWidthPixels) > 0) {
                i2 = (int) (((double) i) * getWidthScale());
            }
            if (!isDynamicSetWindowHeight()) {
                this.mWindow.setLayout(i2, getDialogHeight());
            }
            this.mWindow.setDimAmount(getDimAmount());
            this.mWindow.setGravity(getGravityType());
            this.mWindow.setSoftInputMode(16);
            this.mWindow.addFlags(2);
        }
        setDialogCancelable(getCancelOutside());
    }

    private void initSoftInputListener() {
        Window window = this.mWindow;
        if (window != null) {
            window.getDecorView().setOnTouchListener(new View.OnTouchListener() {
                /* class com.slzhibo.library.ui.view.dialog.base.$$Lambda$BaseGeneralDialog$8OFZ78j3RDRoFYmeF4_gKsiWY */

                public final boolean onTouch(View view, MotionEvent motionEvent) {
                    return BaseGeneralDialog.this.lambda$initSoftInputListener$0$BaseGeneralDialog(view, motionEvent);
                }
            });
        }
    }

    public /* synthetic */ boolean lambda$initSoftInputListener$0$BaseGeneralDialog(View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() != 0 || getCurrentFocus() == null || getCurrentFocus().getWindowToken() == null) {
            return false;
        }
        SoftKeyboardUtils.hideDialogSoftKeyboard(this);
        return false;
    }
}
