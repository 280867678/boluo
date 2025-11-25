package com.slzhibo.library.ui.view.dialog.confirm;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment;
import com.slzhibo.library.ui.view.dialog.confirm.NetworkPromptDialog;

/* loaded from: classes2.dex */
public class NetworkPromptDialog extends BaseDialogFragment {

    /* renamed from: b  reason: collision with root package name */
    public View.OnClickListener f4625b;

    /* renamed from: c  reason: collision with root package name */
    public View.OnClickListener f4626c;

    public static NetworkPromptDialog a(String str, String str2, String str3, View.OnClickListener onClickListener, View.OnClickListener onClickListener2) {
        Bundle bundle = new Bundle();
        NetworkPromptDialog networkPromptDialog = new NetworkPromptDialog();
        networkPromptDialog.setArguments(bundle);
        bundle.putString("tips", str);
        bundle.putString("sureStr", str2);
        bundle.putString("cancelStr", str3);
        networkPromptDialog.setCancelListener(onClickListener2);
        networkPromptDialog.setSureListener(onClickListener);
        return networkPromptDialog;
    }

    private void setCancelListener(View.OnClickListener onClickListener) {
        this.f4626c = onClickListener;
    }

    private void setSureListener(View.OnClickListener onClickListener) {
        this.f4625b = onClickListener;
    }

    public /* synthetic */ void b(View view) {
        if (this.f4625b != null) {
            dismiss();
            this.f4625b.onClick(view);
        }
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment
    public int getLayoutRes() {
        return R$layout.fq_dialog_auth_tips;
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment
    public void initView(View view) {
        TextView textView = (TextView) view.findViewById(R$id.tv_cancel);
        TextView textView2 = (TextView) view.findViewById(R$id.tv_sure);
        ((TextView) view.findViewById(R$id.tv_content)).setText(getArgumentsString("tips"));
        textView.setText(getArgumentsString("cancelStr"));
        textView2.setText(getArgumentsString("sureStr"));
        textView.setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.f.b.d4.h
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                NetworkPromptDialog.this.a(view2);
            }
        });
        textView2.setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.f.b.d4.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                NetworkPromptDialog.this.b(view2);
            }
        });
    }

    public /* synthetic */ void a(View view) {
        if (this.f4626c != null) {
            dismiss();
            this.f4626c.onClick(view);
        }
    }
}
