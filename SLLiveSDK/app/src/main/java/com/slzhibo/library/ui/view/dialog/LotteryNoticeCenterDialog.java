package com.slzhibo.library.ui.view.dialog;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import com.slzhibo.library.R;
import com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment;

public class LotteryNoticeCenterDialog extends BaseDialogFragment {
    @Override // com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment
    public double getHeightScale() {
        return 0.48d;
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment
    public double getWidthScale() {
        return 0.65d;
    }

    public static LotteryNoticeCenterDialog newInstance() {
        Bundle bundle = new Bundle();
        LotteryNoticeCenterDialog lotteryNoticeCenterDialog = new LotteryNoticeCenterDialog();
        lotteryNoticeCenterDialog.setArguments(bundle);
        return lotteryNoticeCenterDialog;
    }

    /* access modifiers changed from: protected */
    @Override // com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment
    public int getLayoutRes() {
        return R.layout.fq_dialog_lottery_notice;
    }

    /* access modifiers changed from: protected */
    @Override // com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment
    public void initView(View view) {
        ((TextView) view.findViewById(R.id.tv_title)).setText(R.string.fq_turntable_revision_tips);
        ((TextView) view.findViewById(R.id.tv_desc)).setText(R.string.fq_turntable_guide_notice_tips);
    }

    /* access modifiers changed from: protected */
    @Override // com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment
    public void initListener(View view) {
        super.initListener(view);
        view.findViewById(R.id.iv_close).setOnClickListener(new View.OnClickListener() {
            /* class com.slzhibo.library.ui.view.dialog.$$Lambda$LotteryNoticeCenterDialog$aN9IpOQwlc5C6vHcnAu4JeDk */

            public final void onClick(View view) {
                LotteryNoticeCenterDialog.this.lambda$initListener$0$LotteryNoticeCenterDialog(view);
            }
        });
    }

    public /* synthetic */ void lambda$initListener$0$LotteryNoticeCenterDialog(View view) {
        dismiss();
    }
}
