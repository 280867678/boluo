package com.slzhibo.library.ui.view.widget.matisse.internal.entity;

import android.content.Context;
//import android.support.v4.app.FragmentActivity;
import android.widget.Toast;

import androidx.fragment.app.FragmentActivity;

import com.slzhibo.library.ui.view.widget.matisse.internal.ui.widget.IncapableDialog;

public class IncapableCause {
    private final int mForm = 0;
    private final String mMessage;
    private String mTitle;

    public IncapableCause(String str) {
        this.mMessage = str;
    }

    public static void handleCause(Context context, IncapableCause incapableCause) {
        if (incapableCause != null) {
            int i = incapableCause.mForm;
            if (i == 1) {
                IncapableDialog.newInstance(incapableCause.mTitle, incapableCause.mMessage).show(((FragmentActivity) context).getSupportFragmentManager(), IncapableDialog.class.getName());
            } else if (i != 2) {
                Toast.makeText(context, incapableCause.mMessage, Toast.LENGTH_SHORT).show();
            }
        }
    }
}
