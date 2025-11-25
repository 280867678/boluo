package com.slzhibo.library.ui.view.dialog.alert;

import android.os.Bundle;
import android.text.Html;
import android.view.View;
import android.widget.TextView;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.ui.view.dialog.alert.ChatTipDialog;
import com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment;

/* loaded from: classes2.dex */
public class ChatTipDialog extends BaseDialogFragment {
    public static ChatTipDialog a(String str) {
        Bundle bundle = new Bundle();
        bundle.putString("content", str);
        bundle.putBoolean("isRedTips", false);
        ChatTipDialog chatTipDialog = new ChatTipDialog();
        chatTipDialog.setArguments(bundle);
        return chatTipDialog;
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment
    public boolean getCancelOutside() {
        return false;
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment
    public int getLayoutRes() {
        return R$layout.fq_chat_tip_dialog;
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment
    public void initListener(View view) {
        super.initListener(view);
        view.findViewById(R$id.ll_button).setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.f.b.b4.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ChatTipDialog.this.a(view2);
            }
        });
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment
    public void initView(View view) {
        ((TextView) view.findViewById(R$id.tv_sure)).setText(R$string.fq_know);
        TextView textView = (TextView) view.findViewById(R$id.tv_tips);
        String argumentsString = getArgumentsString("content");
        if (getArgumentsBoolean("isRedTips", false)) {
            textView.setText(Html.fromHtml(argumentsString));
        } else {
            textView.setText(argumentsString);
        }
    }

    public static ChatTipDialog a(String str, boolean z) {
        Bundle bundle = new Bundle();
        bundle.putString("content", str);
        bundle.putBoolean("isRedTips", z);
        ChatTipDialog chatTipDialog = new ChatTipDialog();
        chatTipDialog.setArguments(bundle);
        return chatTipDialog;
    }

    public /* synthetic */ void a(View view) {
        dismiss();
    }
}
