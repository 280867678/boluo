package com.slzhibo.library.ui.view.dialog;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.ui.view.dialog.RechargeDialog;
import com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment;

/* loaded from: classes2.dex */
public class RechargeDialog extends BaseDialogFragment {

    /* renamed from: b  reason: collision with root package name */
    public View.OnClickListener f4476b;

    public static RechargeDialog a(String str, View.OnClickListener onClickListener) {
        Bundle bundle = new Bundle();
        bundle.putString("tips", str);
        RechargeDialog rechargeDialog = new RechargeDialog();
        rechargeDialog.setRechargeListener(onClickListener);
        rechargeDialog.setArguments(bundle);
        return rechargeDialog;
    }

    private void setRechargeListener(View.OnClickListener onClickListener) {
        this.f4476b = onClickListener;
    }

    public /* synthetic */ void b(View view) {
        dismiss();
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment
    public int getLayoutRes() {
        return R$layout.fq_dialog_auth_tips;
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment
    public void initView(View view) {
        TextView textView = (TextView) view.findViewById(R$id.tv_content);
        String argumentsString = getArgumentsString("tips");
        if (!TextUtils.isEmpty(argumentsString)) {
            textView.setText(argumentsString);
        } else {
            textView.setText(R$string.fq_money_not_enough);
        }
        view.findViewById(R$id.tv_sure).setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.f.b.o2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                RechargeDialog.this.a(view2);
            }
        });
        view.findViewById(R$id.tv_cancel).setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.f.b.p2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                RechargeDialog.this.b(view2);
            }
        });
    }

    public /* synthetic */ void a(View view) {
        dismiss();
        View.OnClickListener onClickListener = this.f4476b;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
    }
}
