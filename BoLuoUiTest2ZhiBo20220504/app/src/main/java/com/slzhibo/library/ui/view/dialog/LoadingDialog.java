package com.slzhibo.library.ui.view.dialog;

//package com.slzhibo.library.ui.view.dialog;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
//import android.support.annotation.NonNull;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.Window;
import android.widget.TextView;

import androidx.annotation.NonNull;

import com.example.boluouitest2zhibo.R;
//import com.slzhibo.library.R$id;
//import com.slzhibo.library.R$layout;
//import com.slzhibo.library.R$style;

/* renamed from: com.slzhibo.library.ui.view.dialog.LoadingDialog */
/* loaded from: classes2.dex */
public class LoadingDialog extends Dialog {
    public boolean cancelFlag;
    public Context mContext;
    public String tips;

    public LoadingDialog(@NonNull Context context) {
        this(context, (String) null);
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        try {
            super.dismiss();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        Activity ownerActivity;
        super.onCreate(bundle);
        View inflate = View.inflate(this.mContext, R.layout.fq_dialog_loading, null);
        TextView textView = (TextView) inflate.findViewById(R.id.tv_tips);
        if (!TextUtils.isEmpty(this.tips)) {
            textView.setText(this.tips);
        }
        Window window = getWindow();
        if (!(window == null || (ownerActivity = getOwnerActivity()) == null)) {
            DisplayMetrics displayMetrics = new DisplayMetrics();
            ownerActivity.getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
            double d = displayMetrics.widthPixels;
            Double.isNaN(d);
            window.setLayout((int) (d * 0.7d), -2);
            window.setGravity(17);
            window.setDimAmount(0.7f);
        }
        setCancelable(this.cancelFlag);
        setCanceledOnTouchOutside(this.cancelFlag);
        setContentView(inflate);
    }

    public LoadingDialog(@NonNull Context context, boolean z) {
        this(context, null, z);
    }

    public LoadingDialog(@NonNull Context context, String str) {
        this(context, str, true);
    }

    public LoadingDialog(@NonNull Context context, String str, boolean z) {
        super(context, R.style.fq_GeneralDialogStyle);
        this.cancelFlag = true;
        this.tips = str;
        this.mContext = context;
        this.cancelFlag = z;
    }
}

