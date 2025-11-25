package com.slzhibo.library.ui.view.dialog.confirm;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import com.slzhibo.library.R;
import com.slzhibo.library.ui.activity.home.AnchorAuthActivity;
import com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment;

public class AnchorAuthDialog extends BaseDialogFragment {
    private void setAuthListener(View.OnClickListener onClickListener) {
    }

    public static AnchorAuthDialog newInstance() {
        Bundle bundle = new Bundle();
        AnchorAuthDialog anchorAuthDialog = new AnchorAuthDialog();
        anchorAuthDialog.setArguments(bundle);
        return anchorAuthDialog;
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment
    public int getLayoutRes() {
        return R.layout.fq_dialog_auth_tips;
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment
    public void initView(View view) {
        TextView textView = (TextView) view.findViewById(R.id.tv_sure);
        textView.setText(R.string.fq_btn_go_auth);
        view.findViewById(R.id.tv_cancel).setOnClickListener(new View.OnClickListener() {
            /* class com.slzhibo.library.ui.view.dialog.confirm.$$Lambda$AnchorAuthDialog$tMOCete9t9OXIQjyIh5mzNFqCrI */

            public final void onClick(View view) {
                AnchorAuthDialog.this.lambda$initView$0$AnchorAuthDialog(view);
            }
        });
        textView.setOnClickListener(new View.OnClickListener() {
            /* class com.slzhibo.library.ui.view.dialog.confirm.$$Lambda$AnchorAuthDialog$241991UUZGbS3vIKtDouQKT1EJ0 */

            public final void onClick(View view) {
                AnchorAuthDialog.this.lambda$initView$1$AnchorAuthDialog(view);
            }
        });
    }

    public /* synthetic */ void lambda$initView$0$AnchorAuthDialog(View view) {
        dismiss();
    }

    public /* synthetic */ void lambda$initView$1$AnchorAuthDialog(View view) {
        dismiss();
        Context context = this.mContext;
        context.startActivity(new Intent(context, AnchorAuthActivity.class));
    }
}
