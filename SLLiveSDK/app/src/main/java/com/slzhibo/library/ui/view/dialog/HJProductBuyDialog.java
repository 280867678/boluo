package com.slzhibo.library.ui.view.dialog;

import android.os.Bundle;
import android.view.View;

import com.slzhibo.library.R;
import com.slzhibo.library.ui.interfaces.OnHJProductCallback;
import com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment;
import com.slzhibo.library.utils.RxViewUtils;

public class HJProductBuyDialog extends BaseDialogFragment {
    private OnHJProductCallback onHJProductCallback;

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment
    public double getWidthScale() {
        return 0.0d;
    }

    public static HJProductBuyDialog newInstance(OnHJProductCallback onHJProductCallback2) {
        Bundle bundle = new Bundle();
        HJProductBuyDialog hJProductBuyDialog = new HJProductBuyDialog();
        hJProductBuyDialog.setArguments(bundle);
        hJProductBuyDialog.setOnHJProductCallback(onHJProductCallback2);
        return hJProductBuyDialog;
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseRxDialogFragment
    public void getBundle(Bundle bundle) {
        super.getBundle(bundle);
    }

    /* access modifiers changed from: protected */
    @Override // com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment
    public int getLayoutRes() {
        return R.layout.fq_dialog_hj_product_buy;
    }

    /* access modifiers changed from: protected */
    @Override // com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment
    public void initView(View view) {
        view.findViewById(R.id.iv_close).setOnClickListener(new View.OnClickListener() {
            /* class com.slzhibo.library.ui.view.dialog.HJProductBuyDialog.AnonymousClass1 */

            public void onClick(View view) {
                HJProductBuyDialog.this.dismiss();
            }
        });
        view.findViewById(R.id.tv_think).setOnClickListener(new View.OnClickListener() {
            /* class com.slzhibo.library.ui.view.dialog.HJProductBuyDialog.AnonymousClass2 */

            public void onClick(View view) {
                HJProductBuyDialog.this.dismiss();
            }
        });
        RxViewUtils.getInstance().throttleFirst(view.findViewById(R.id.iv_buy), 500, new RxViewUtils.RxViewAction() {
            /* class com.slzhibo.library.ui.view.dialog.$$Lambda$HJProductBuyDialog$0kS58AE2Q6oYgj1y47c22tHQAQ */

            @Override // com.slzhibo.library.utils.RxViewUtils.RxViewAction
            public final void action(Object obj) {
                HJProductBuyDialog.this.lambda$initView$0$HJProductBuyDialog(obj);
            }
        });
    }

    public /* synthetic */ void lambda$initView$0$HJProductBuyDialog(Object obj) {
        if (this.onHJProductCallback != null) {
            dismiss();
            this.onHJProductCallback.onBuyProductClickListener();
        }
    }

    public void setOnHJProductCallback(OnHJProductCallback onHJProductCallback2) {
        this.onHJProductCallback = onHJProductCallback2;
    }
}
