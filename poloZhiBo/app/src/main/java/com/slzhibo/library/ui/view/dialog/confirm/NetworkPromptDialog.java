package com.slzhibo.library.ui.view.dialog.confirm;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment;

/* loaded from: classes2.dex */
public class NetworkPromptDialog extends BaseDialogFragment {
    private View.OnClickListener cancelListener;
    private View.OnClickListener sureListener;

    public static NetworkPromptDialog newInstance(String str, String str2, String str3, View.OnClickListener onClickListener, View.OnClickListener onClickListener2) {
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
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.slzhibo.library.ui.view.dialog.confirm.-$$Lambda$NetworkPromptDialog$VUibBWb7yKd9B4f-Rq11A-zHKoE
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                NetworkPromptDialog.this.lambda$initView$0$NetworkPromptDialog(view2);
            }
        });
        textView2.setOnClickListener(new View.OnClickListener() { // from class: com.slzhibo.library.ui.view.dialog.confirm.-$$Lambda$NetworkPromptDialog$0M9Yf_iXf9W4K7pAnC2x05NzqJg
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                NetworkPromptDialog.this.lambda$initView$1$NetworkPromptDialog(view2);
            }
        });
    }

    public /* synthetic */ void lambda$initView$0$NetworkPromptDialog(View view) {
        if (this.cancelListener != null) {
            dismiss();
            this.cancelListener.onClick(view);
        }
    }

    public /* synthetic */ void lambda$initView$1$NetworkPromptDialog(View view) {
        if (this.sureListener != null) {
            dismiss();
            this.sureListener.onClick(view);
        }
    }

    private void setSureListener(View.OnClickListener onClickListener) {
        this.sureListener = onClickListener;
    }

    private void setCancelListener(View.OnClickListener onClickListener) {
        this.cancelListener = onClickListener;
    }
}
