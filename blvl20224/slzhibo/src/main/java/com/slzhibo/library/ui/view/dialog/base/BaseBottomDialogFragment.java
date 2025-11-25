package com.slzhibo.library.ui.view.dialog.base;

import android.app.Dialog;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.support.annotation.LayoutRes;
import android.support.annotation.NonNull;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import com.slzhibo.library.R$style;

/* loaded from: classes2.dex */
public abstract class BaseBottomDialogFragment extends BaseRxDialogFragment {

    /* renamed from: b  reason: collision with root package name */
    public View f4611b;

    /* renamed from: c  reason: collision with root package name */
    public Dialog f4612c;

    /* renamed from: d  reason: collision with root package name */
    public Window f4613d;

    /* renamed from: e  reason: collision with root package name */
    public double f4614e = 0.8d;

    public void c(boolean z) {
        Dialog dialog = this.f4612c;
        if (dialog != null) {
            dialog.setCancelable(z);
            this.f4612c.setCanceledOnTouchOutside(z);
        }
    }

    public boolean getCancelOutside() {
        return true;
    }

    public double getHeightScale() {
        return 0.0d;
    }

    @LayoutRes
    public abstract int getLayoutRes();

    public void initListener(View view) {
    }

    public abstract void initView(View view);

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseRxDialogFragment, com.slzhibo.library.utils.rxlifecycle2.components.support.RxDialogFragment, android.support.v4.app.DialogFragment, android.support.v4.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(1, R$style.fq_BottomDialog);
    }

    @Override // android.support.v4.app.Fragment
    public View onCreateView(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        super.onCreateView(layoutInflater, viewGroup, bundle);
        this.f4612c = getDialog();
        this.f4613d = this.f4612c.getWindow();
        Window window = this.f4613d;
        if (window != null) {
            window.requestFeature(1);
            this.f4613d.setBackgroundDrawable(new ColorDrawable(0));
        }
        View view = this.f4611b;
        if (view != null) {
            ViewGroup viewGroup2 = (ViewGroup) view.getParent();
            if (viewGroup2 != null) {
                viewGroup2.removeView(this.f4611b);
            }
        } else {
            this.f4611b = layoutInflater.inflate(getLayoutRes(), viewGroup, false);
            initView(this.f4611b);
            initListener(this.f4611b);
        }
        return this.f4611b;
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseRxDialogFragment, com.slzhibo.library.utils.rxlifecycle2.components.support.RxDialogFragment, android.support.v4.app.DialogFragment, android.support.v4.app.Fragment
    public void onStart() {
        if (this.f4612c != null) {
            Window window = this.f4613d;
            if (window != null) {
                window.setLayout(-1, q());
                this.f4613d.setDimAmount(getDimAmount());
                this.f4613d.setGravity(80);
            }
            c(getCancelOutside());
        }
        super.onStart();
    }

    public int q() {
        int i2;
        if (getHeightScale() <= 0.0d || (i2 = this.mHeightPixels) <= 0) {
            return -2;
        }
        double d2 = i2;
        double heightScale = getHeightScale();
        Double.isNaN(d2);
        return (int) (d2 * heightScale);
    }
}
