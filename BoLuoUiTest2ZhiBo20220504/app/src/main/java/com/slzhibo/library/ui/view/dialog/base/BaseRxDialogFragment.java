package com.slzhibo.library.ui.view.dialog.base;

//package com.slzhibo.library.ui.view.dialog.base;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Build;
import android.os.Bundle;
//import android.support.annotation.Nullable;
//import android.support.annotation.StringRes;
//import android.support.p001v4.app.FragmentManager;
import android.view.MotionEvent;
import android.view.View;
import android.view.Window;

import androidx.annotation.Nullable;
import androidx.annotation.StringRes;
import androidx.fragment.app.FragmentManager;

import com.slzhibo.library.ui.view.dialog.LoadingDialog;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.rxlifecycle2.components.support.RxDialogFragment;


import com.blankj.utilcode.util.ScreenUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.slzhibo.library.utils.SoftKeyboardUtils;

/* renamed from: com.slzhibo.library.ui.view.dialog.base.BaseRxDialogFragment */
/* loaded from: classes2.dex */
public abstract class BaseRxDialogFragment extends RxDialogFragment {
    public Context mContext;
    public Activity mDialogActivity;
    public AbstractC2793a mDialogDismissListener;
    public int mHeightPixels;
    public int mWidthPixels;
    public final float DEFAULT_DIM = 0.5f;
    public LoadingDialog loadingDialog = null;
    public int pageNum = 1;

    /* renamed from: com.slzhibo.library.ui.view.dialog.base.BaseRxDialogFragment$a */
    /* loaded from: classes2.dex */
    public interface AbstractC2793a {
        /* renamed from: a */
        void mo4312a(BaseRxDialogFragment baseRxDialogFragment);
    }

    private void initSoftInputListener() {
        Window window;
        if (getDialog() != null && (window = getDialog().getWindow()) != null) {
            window.getDecorView().setOnTouchListener(new View.OnTouchListener() { // from class: e.t.a.h.f.b.c4.d
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view, MotionEvent motionEvent) {
                    return BaseRxDialogFragment.this.m14670a(view, motionEvent);
                }
            });
        }
    }

    /* renamed from: a */
    public /* synthetic */ boolean m14670a(View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() != 0 || getDialog().getCurrentFocus() == null || getDialog().getCurrentFocus().getWindowToken() == null) {
            return false;
        }
        SoftKeyboardUtils.m1631a(getDialog());
        return false;
    }

    @Override // android.support.p001v4.app.DialogFragment
    public void dismiss() {
        SoftKeyboardUtils.m1631a(getDialog());
        try {
            super.dismiss();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void dismissDialogFragment(BaseRxDialogFragment baseRxDialogFragment) {
        if (baseRxDialogFragment != null && baseRxDialogFragment.isAdded()) {
            baseRxDialogFragment.dismiss();
        }
    }

    public void dismissLoadingDialog() {
        try {
            if (this.loadingDialog != null && this.loadingDialog.isShowing()) {
                this.loadingDialog.dismiss();
            }
        } catch (Exception unused) {
        }
    }

    public boolean getArgumentsBoolean(String str) {
        return getArgumentsBoolean(str, false);
    }

    public double getArgumentsDouble(String str) {
        return getArgumentsDouble(str, 0.0d);
    }

    public float getArgumentsFloat(String str) {
        return getArgumentsFloat(str, 0.0f);
    }

    public int getArgumentsInt(String str) {
        return getArgumentsInt(str, 0);
    }

    public String getArgumentsString(String str) {
        return getArgumentsString(str, "");
    }

    public void getBundle(Bundle bundle) {
    }

    public float getDimAmount() {
        return 0.5f;
    }

    public String getFragmentTag() {
        return getClass().getSimpleName();
    }

    public boolean isRestrictionUser() {
        if (AppUtils.isConsumptionPermissionUser(this.mContext)) {
            return true;
        }
        dismiss();
        return false;
    }

    @Override // android.support.p001v4.app.DialogFragment, android.support.p001v4.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        onAttachToContext(context);
    }

    public void onAttachToContext(Context context) {
        this.mContext = context;
        this.mDialogActivity = getActivity() == null ? (Activity) context : getActivity();
        this.mWidthPixels = ScreenUtils.getScreenWidth();
        this.mHeightPixels = ScreenUtils.getScreenHeight();
    }

    @Override // com.slzhibo.library.utils.rxlifecycle2.components.support.RxDialogFragment, android.support.p001v4.app.DialogFragment, android.support.p001v4.app.Fragment
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        getBundle(getArguments());
    }

    @Override // com.slzhibo.library.utils.rxlifecycle2.components.support.RxDialogFragment, android.support.p001v4.app.DialogFragment, android.support.p001v4.app.Fragment
    public void onDestroyView() {
        if (getDialog() != null) {
            getDialog().setOnShowListener(null);
            getDialog().setOnCancelListener(null);
            getDialog().setOnDismissListener(null);
        }
        super.onDestroyView();
    }

    @Override // android.support.p001v4.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        super.onDismiss(dialogInterface);
        AbstractC2793a aVar = this.mDialogDismissListener;
        if (aVar != null) {
            aVar.mo4312a(this);
        }
    }

    @Override // com.slzhibo.library.utils.rxlifecycle2.components.support.RxDialogFragment, android.support.p001v4.app.DialogFragment, android.support.p001v4.app.Fragment
    public void onStart() {
        try {
            super.onStart();
        } catch (Exception unused) {
        }
    }

    @Override // com.slzhibo.library.utils.rxlifecycle2.components.support.RxDialogFragment, android.support.p001v4.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        initSoftInputListener();
    }

    public void setOnDismissListener(AbstractC2793a aVar) {
        this.mDialogDismissListener = aVar;
    }

    public void show(FragmentManager fragmentManager) {
        show(fragmentManager, getFragmentTag());
    }

    public void showDialogFragment(BaseRxDialogFragment baseRxDialogFragment) {
        if (baseRxDialogFragment != null && !baseRxDialogFragment.isAdded()) {
            baseRxDialogFragment.show(getChildFragmentManager());
        }
    }

    public void showLoadingDialog(boolean z) {
        showLoadingDialog(z, true);
    }

    public void showToast(String str) {
        ToastUtils.showShort(str);
    }

    public boolean getArgumentsBoolean(String str, boolean z) {
        return getArguments() == null ? z : getArguments().getBoolean(str, z);
    }

    public double getArgumentsDouble(String str, double d) {
        return getArguments() == null ? d : getArguments().getDouble(str, d);
    }

    public float getArgumentsFloat(String str, float f) {
        return getArguments() == null ? f : getArguments().getFloat(str, f);
    }

    public int getArgumentsInt(String str, int i) {
        return getArguments() == null ? i : getArguments().getInt(str, i);
    }

    public String getArgumentsString(String str, String str2) {
        return getArguments() == null ? str2 : getArguments().getString(str, str2);
    }

    @Override // android.support.p001v4.app.DialogFragment
    public void show(FragmentManager fragmentManager, String str) {
        try {
            fragmentManager.beginTransaction().remove(this).commit();
            super.show(fragmentManager, str);
        } catch (IllegalStateException unused) {
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void showLoadingDialog(boolean z, boolean z2) {
        LoadingDialog loadingDialog;
        Context context = this.mContext;
        if (context != null) {
            if (this.loadingDialog == null) {
                this.loadingDialog = new LoadingDialog(context, z2);
            }
            if (z && (loadingDialog = this.loadingDialog) != null && !loadingDialog.isShowing()) {
                this.loadingDialog.show();
            }
        }
    }

    public void showToast(@StringRes int i) {
        showToast(getString(i));
    }

    @Override // com.slzhibo.library.utils.rxlifecycle2.components.support.RxDialogFragment, android.support.p001v4.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        if (Build.VERSION.SDK_INT < 23) {
            onAttachToContext(activity);
        }
    }
}

