package com.slzhibo.library.ui.view.dialog.confirm;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment;
import com.slzhibo.library.ui.view.dialog.confirm.TransDialog;

/* loaded from: classes2.dex */
public class TransDialog extends BaseDialogFragment {

    /* renamed from: b  reason: collision with root package name */
    public View.OnClickListener f4629b;

    public static TransDialog a(View.OnClickListener onClickListener) {
        Bundle bundle = new Bundle();
        TransDialog transDialog = new TransDialog();
        transDialog.setArguments(bundle);
        transDialog.setTransListener(onClickListener);
        return transDialog;
    }

    private void setTransListener(View.OnClickListener onClickListener) {
        this.f4629b = onClickListener;
    }

    public /* synthetic */ void b(View view) {
        if (this.f4629b != null) {
            dismiss();
            this.f4629b.onClick(view);
        }
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment
    public int getLayoutRes() {
        return R$layout.fq_dialog_auth_tips;
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment
    public void initView(View view) {
        ((TextView) view.findViewById(R$id.tv_title)).setText(R$string.fq_open_translation_tips);
        ((TextView) view.findViewById(R$id.tv_content)).setText(R$string.fq_text_list_trans_tips);
        ((TextView) view.findViewById(R$id.tv_sure)).setText(R$string.fq_open_translation);
        view.findViewById(R$id.tv_cancel).setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.f.b.d4.m
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                TransDialog.this.a(view2);
            }
        });
        view.findViewById(R$id.tv_sure).setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.f.b.d4.n
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                TransDialog.this.b(view2);
            }
        });
    }

    public /* synthetic */ void a(View view) {
        dismiss();
    }
}
