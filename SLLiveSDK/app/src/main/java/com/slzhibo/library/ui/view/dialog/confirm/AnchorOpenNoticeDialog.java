package com.slzhibo.library.ui.view.dialog.confirm;

//import android.support.v4.content.ContextCompat;
import android.view.View;
import android.widget.TextView;

import androidx.core.content.ContextCompat;

import com.slzhibo.library.R;
import com.slzhibo.library.ui.interfaces.CommonConfirmClickListener;
import com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment;

public class AnchorOpenNoticeDialog extends BaseDialogFragment {
    private CommonConfirmClickListener openListener;

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment
    public boolean getCancelOutside() {
        return false;
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment
    public double getWidthScale() {
        return 0.75d;
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment
    public int getLayoutRes() {
        return R.layout.fq_dialog_auth_tips;
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment
    public void initView(View view) {
        TextView textView = (TextView) view.findViewById(R.id.tv_content);
        TextView textView2 = (TextView) view.findViewById(R.id.tv_sure);
        TextView textView3 = (TextView) view.findViewById(R.id.tv_cancel);
        ((TextView) view.findViewById(R.id.tv_title)).setText(R.string.fq_achieve_open_notice);
        textView.setText(R.string.fq_achieve_open_notice_content);
        textView.setTextColor(ContextCompat.getColor(this.mContext, R.color.fq_text_black));
        textView2.setText(R.string.fq_achieve_no_use);
        textView3.setText(this.mContext.getString(R.string.fq_achieve_use, getArgumentsString("COUNT_KEY")));
        textView2.setOnClickListener(new View.OnClickListener() {
            /* class com.slzhibo.library.ui.view.dialog.confirm.$$Lambda$AnchorOpenNoticeDialog$jwxyByPZUSv4AogNqNoU02b4DUc */

            public final void onClick(View view) {
                AnchorOpenNoticeDialog.this.lambda$initView$0$AnchorOpenNoticeDialog(view);
            }
        });
        textView3.setOnClickListener(new View.OnClickListener() {
            /* class com.slzhibo.library.ui.view.dialog.confirm.$$Lambda$AnchorOpenNoticeDialog$ZmQuyBXPdoOgm77OpLJj76VhGNE */

            public final void onClick(View view) {
                AnchorOpenNoticeDialog.this.lambda$initView$1$AnchorOpenNoticeDialog(view);
            }
        });
    }

    public /* synthetic */ void lambda$initView$0$AnchorOpenNoticeDialog(View view) {
        dismiss();
        CommonConfirmClickListener commonConfirmClickListener = this.openListener;
        if (commonConfirmClickListener != null) {
            commonConfirmClickListener.onCancel(view);
        }
    }

    public /* synthetic */ void lambda$initView$1$AnchorOpenNoticeDialog(View view) {
        dismiss();
        CommonConfirmClickListener commonConfirmClickListener = this.openListener;
        if (commonConfirmClickListener != null) {
            commonConfirmClickListener.onSure(view);
        }
    }
}
