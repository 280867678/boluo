package com.slzhibo.library.ui.view.dialog.confirm;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.ui.activity.home.AnchorAuthActivity;
import com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment;
import com.slzhibo.library.ui.view.dialog.confirm.AnchorAuthDialog;

/* loaded from: classes2.dex */
public class AnchorAuthDialog extends BaseDialogFragment {
    public static AnchorAuthDialog newInstance() {
        Bundle bundle = new Bundle();
        AnchorAuthDialog anchorAuthDialog = new AnchorAuthDialog();
        anchorAuthDialog.setArguments(bundle);
        return anchorAuthDialog;
    }

    private void setAuthListener(View.OnClickListener onClickListener) {
    }

    public /* synthetic */ void a(View view) {
        dismiss();
    }

    public /* synthetic */ void b(View view) {
        dismiss();
        Context context = this.mContext;
        context.startActivity(new Intent(context, AnchorAuthActivity.class));
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment
    public int getLayoutRes() {
        return R$layout.fq_dialog_auth_tips;
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment
    public void initView(View view) {
        TextView textView = (TextView) view.findViewById(R$id.tv_sure);
        textView.setText(R$string.fq_btn_go_auth);
        view.findViewById(R$id.tv_cancel).setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.f.b.d4.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                AnchorAuthDialog.this.a(view2);
            }
        });
        textView.setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.f.b.d4.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                AnchorAuthDialog.this.b(view2);
            }
        });
    }
}
