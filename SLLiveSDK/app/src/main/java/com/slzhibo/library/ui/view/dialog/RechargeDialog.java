package com.slzhibo.library.ui.view.dialog;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;

import com.slzhibo.library.R;
import com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment;

public class RechargeDialog extends BaseDialogFragment {
    private View.OnClickListener rechargeListener;

    public static RechargeDialog newInstance(String str, View.OnClickListener onClickListener) {
        Bundle bundle = new Bundle();
        bundle.putString("tips", str);
        RechargeDialog rechargeDialog = new RechargeDialog();
        rechargeDialog.setRechargeListener(onClickListener);
        rechargeDialog.setArguments(bundle);
        return rechargeDialog;
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment
    public int getLayoutRes() {
        return R.layout.fq_dialog_auth_tips;
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment
    public void initView(View view) {
        TextView textView = (TextView) view.findViewById(R.id.tv_content);
        String argumentsString = getArgumentsString("tips");
        if (!TextUtils.isEmpty(argumentsString)) {
            textView.setText(argumentsString);
        } else {
            textView.setText(R.string.fq_money_not_enough);
        }
        view.findViewById(R.id.tv_sure).setOnClickListener(new View.OnClickListener() {
            /* class com.slzhibo.library.ui.view.dialog.$$Lambda$RechargeDialog$esw7yt8eo9dIAWrRg8PrPINKoA */

            public final void onClick(View view) {
                RechargeDialog.this.lambda$initView$0$RechargeDialog(view);
            }
        });
        view.findViewById(R.id.tv_cancel).setOnClickListener(new View.OnClickListener() {
            /* class com.slzhibo.library.ui.view.dialog.$$Lambda$RechargeDialog$qoOGSEdvTaqobNyMwsXGSuta8M */

            public final void onClick(View view) {
                RechargeDialog.this.lambda$initView$1$RechargeDialog(view);
            }
        });
    }

    public /* synthetic */ void lambda$initView$0$RechargeDialog(View view) {
        dismiss();
        View.OnClickListener onClickListener = this.rechargeListener;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
    }

    public /* synthetic */ void lambda$initView$1$RechargeDialog(View view) {
        dismiss();
    }

    private void setRechargeListener(View.OnClickListener onClickListener) {
        this.rechargeListener = onClickListener;
    }
}
