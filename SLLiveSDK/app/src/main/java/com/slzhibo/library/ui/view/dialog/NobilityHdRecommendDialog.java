package com.slzhibo.library.ui.view.dialog;

import android.text.Html;
import android.view.View;
import android.widget.TextView;

import com.slzhibo.library.R;
import com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.RxTimerUtils;
import java.util.concurrent.TimeUnit;

public class NobilityHdRecommendDialog extends BaseDialogFragment {
    @Override // com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment
    public double getWidthScale() {
        return 1.0d;
    }

    /* access modifiers changed from: protected */
    @Override // com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment
    public int getLayoutRes() {
        return R.layout.fq_dialog_hd_recommend;
    }

    /* access modifiers changed from: protected */
    @Override // com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment
    public void initView(View view) {
        TextView textView = (TextView) view.findViewById(R.id.tv_tips);
        String argumentsString = getArgumentsString("userName");
        String argumentsString2 = getArgumentsString("recommendTime");
        String formatUserNickName = AppUtils.formatUserNickName(argumentsString);
        if (getArgumentsBoolean("isAnonymous")) {
            textView.setText(Html.fromHtml(getString(R.string.fq_nobility_hd_recommend_tips_1, argumentsString2)));
        } else {
            textView.setText(Html.fromHtml(getString(R.string.fq_nobility_hd_recommend_tips_2, formatUserNickName, argumentsString2)));
        }
        RxTimerUtils.getInstance().timer(this.mContext, 6, TimeUnit.SECONDS, new RxTimerUtils.RxTimerAction() {
            /* class com.slzhibo.library.ui.view.dialog.NobilityHdRecommendDialog.AnonymousClass1 */

            @Override // com.slzhibo.library.utils.RxTimerUtils.RxTimerAction
            public void action(long j) {
                NobilityHdRecommendDialog.this.dismiss();
            }
        });
    }

    /* access modifiers changed from: protected */
    @Override // com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment
    public void initListener(View view) {
        super.initListener(view);
        view.findViewById(R.id.iv_close).setOnClickListener(new View.OnClickListener() {
            /* class com.slzhibo.library.ui.view.dialog.$$Lambda$NobilityHdRecommendDialog$kbMNcWK99jOgq2QZMICWsZXR6gA */

            public final void onClick(View view) {
                NobilityHdRecommendDialog.this.lambda$initListener$0$NobilityHdRecommendDialog(view);
            }
        });
    }

    public /* synthetic */ void lambda$initListener$0$NobilityHdRecommendDialog(View view) {
        dismiss();
    }
}
