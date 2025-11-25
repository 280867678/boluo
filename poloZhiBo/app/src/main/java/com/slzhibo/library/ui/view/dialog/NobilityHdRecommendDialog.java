package com.slzhibo.library.ui.view.dialog;

import android.text.Html;
import android.view.View;
import android.widget.TextView;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.RxTimerUtils;
import java.util.concurrent.TimeUnit;

/* loaded from: classes2.dex */
public class NobilityHdRecommendDialog extends BaseDialogFragment {
    @Override // com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment
    public double getWidthScale() {
        return 1.0d;
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment
    protected int getLayoutRes() {
        return R$layout.fq_dialog_hd_recommend;
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment
    protected void initView(View view) {
        TextView textView = (TextView) view.findViewById(R$id.tv_tips);
        String argumentsString = getArgumentsString("userName");
        String argumentsString2 = getArgumentsString("recommendTime");
        String formatUserNickName = AppUtils.formatUserNickName(argumentsString);
        if (getArgumentsBoolean("isAnonymous")) {
            textView.setText(Html.fromHtml(getString(R$string.fq_nobility_hd_recommend_tips_1, argumentsString2)));
        } else {
            textView.setText(Html.fromHtml(getString(R$string.fq_nobility_hd_recommend_tips_2, formatUserNickName, argumentsString2)));
        }
        RxTimerUtils.getInstance().timer(this.mContext, 6L, TimeUnit.SECONDS, new RxTimerUtils.RxTimerAction() { // from class: com.slzhibo.library.ui.view.dialog.NobilityHdRecommendDialog.1
            @Override // com.slzhibo.library.utils.RxTimerUtils.RxTimerAction
            public void action(long j) {
                NobilityHdRecommendDialog.this.dismiss();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment
    public void initListener(View view) {
        super.initListener(view);
        view.findViewById(R$id.iv_close).setOnClickListener(new View.OnClickListener() { // from class: com.slzhibo.library.ui.view.dialog.-$$Lambda$NobilityHdRecommendDialog$kbMNcWK99jOgq2QZMICWsZXR6gA
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                NobilityHdRecommendDialog.this.lambda$initListener$0$NobilityHdRecommendDialog(view2);
            }
        });
    }

    public /* synthetic */ void lambda$initListener$0$NobilityHdRecommendDialog(View view) {
        dismiss();
    }
}
