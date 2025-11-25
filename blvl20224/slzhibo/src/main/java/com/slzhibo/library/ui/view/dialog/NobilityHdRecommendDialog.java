package com.slzhibo.library.ui.view.dialog;

import android.text.Html;
import android.view.View;
import android.widget.TextView;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.ui.view.dialog.NobilityHdRecommendDialog;
import com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment;
import com.slzhibo.library.utils.AppUtils;
import e.t.a.i.u;
import java.util.concurrent.TimeUnit;

/* loaded from: classes2.dex */
public class NobilityHdRecommendDialog extends BaseDialogFragment {

    /* loaded from: classes2.dex */
    public class a implements u.d {
        public a() {
        }

        @Override // e.t.a.i.u.d
        public void a(long j) {
            NobilityHdRecommendDialog.this.dismiss();
        }
    }

    public /* synthetic */ void a(View view) {
        dismiss();
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment
    public int getLayoutRes() {
        return R$layout.fq_dialog_hd_recommend;
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment
    public double getWidthScale() {
        return 1.0d;
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment
    public void initListener(View view) {
        super.initListener(view);
        view.findViewById(R$id.iv_close).setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.f.b.d2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                NobilityHdRecommendDialog.this.a(view2);
            }
        });
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment
    public void initView(View view) {
        TextView textView = (TextView) view.findViewById(R$id.tv_tips);
        String argumentsString = getArgumentsString("userName");
        String argumentsString2 = getArgumentsString("recommendTime");
        String formatUserNickName = AppUtils.formatUserNickName(argumentsString);
        if (getArgumentsBoolean("isAnonymous")) {
            textView.setText(Html.fromHtml(getString(R$string.fq_nobility_hd_recommend_tips_1, argumentsString2)));
        } else {
            textView.setText(Html.fromHtml(getString(R$string.fq_nobility_hd_recommend_tips_2, formatUserNickName, argumentsString2)));
        }
        u.a().a(this.mContext, 6L, TimeUnit.SECONDS, new a());
    }
}
