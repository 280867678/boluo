package com.slzhibo.library.ui.view.widget.matisse.internal.ui.widget;

import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.support.annotation.NonNull;
import androidx.core.app.DialogFragment;
import android.support.v7.app.AlertDialog;
import android.text.TextUtils;
import com.slzhibo.library.R$string;

/* loaded from: classes3.dex */
public class IncapableDialog extends DialogFragment {
    public static IncapableDialog newInstance(String str, String str2) {
        IncapableDialog incapableDialog = new IncapableDialog();
        Bundle bundle = new Bundle();
        bundle.putString(com.gen.mh.webapp_extensions.matisse.internal.ui.widget.IncapableDialog.EXTRA_TITLE, str);
        bundle.putString(com.gen.mh.webapp_extensions.matisse.internal.ui.widget.IncapableDialog.EXTRA_MESSAGE, str2);
        incapableDialog.setArguments(bundle);
        return incapableDialog;
    }

    @Override // android.support.v4.app.DialogFragment
    @NonNull
    public Dialog onCreateDialog(Bundle bundle) {
        String string = getArguments().getString(com.gen.mh.webapp_extensions.matisse.internal.ui.widget.IncapableDialog.EXTRA_TITLE);
        String string2 = getArguments().getString(com.gen.mh.webapp_extensions.matisse.internal.ui.widget.IncapableDialog.EXTRA_MESSAGE);
        AlertDialog.Builder builder = new AlertDialog.Builder(getActivity());
        if (!TextUtils.isEmpty(string)) {
            builder.setTitle(string);
        }
        if (!TextUtils.isEmpty(string2)) {
            builder.setMessage(string2);
        }
        builder.setPositiveButton(R$string.fq_matisse_button_ok, new DialogInterface.OnClickListener(this) { // from class: com.slzhibo.library.ui.view.widget.matisse.internal.ui.widget.IncapableDialog.1
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                dialogInterface.dismiss();
            }
        });
        return builder.create();
    }
}
