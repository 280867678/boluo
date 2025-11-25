package com.slzhibo.library.ui.view.dialog;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.ui.view.dialog.LotteryNoticeCenterDialog;
import com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment;

/* loaded from: classes2.dex */
public class LotteryNoticeCenterDialog extends BaseDialogFragment {
    public static LotteryNoticeCenterDialog newInstance() {
        Bundle bundle = new Bundle();
        LotteryNoticeCenterDialog lotteryNoticeCenterDialog = new LotteryNoticeCenterDialog();
        lotteryNoticeCenterDialog.setArguments(bundle);
        return lotteryNoticeCenterDialog;
    }

    public /* synthetic */ void a(View view) {
        dismiss();
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment
    public double getHeightScale() {
        return 0.48d;
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment
    public int getLayoutRes() {
        return R$layout.fq_dialog_lottery_notice;
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment
    public double getWidthScale() {
        return 0.65d;
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment
    public void initListener(View view) {
        super.initListener(view);
        view.findViewById(R$id.iv_close).setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.f.b.z1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                LotteryNoticeCenterDialog.this.a(view2);
            }
        });
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment
    public void initView(View view) {
        ((TextView) view.findViewById(R$id.tv_title)).setText(R$string.fq_turntable_revision_tips);
        ((TextView) view.findViewById(R$id.tv_desc)).setText(R$string.fq_turntable_guide_notice_tips);
    }
}
