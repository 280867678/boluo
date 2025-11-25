package com.slzhibo.library.ui.view.dialog;

import android.view.View;
import android.widget.TextView;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.ui.view.dialog.StickerEditTipsDialog;
import com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment;

/* loaded from: classes2.dex */
public class StickerEditTipsDialog extends BaseDialogFragment {

    /* renamed from: b  reason: collision with root package name */
    public View.OnClickListener f4480b;

    private void setSureListener(View.OnClickListener onClickListener) {
        this.f4480b = onClickListener;
    }

    public /* synthetic */ void a(View view) {
        dismiss();
    }

    public /* synthetic */ void b(View view) {
        if (this.f4480b != null) {
            dismiss();
            this.f4480b.onClick(view);
        }
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment
    public int getLayoutRes() {
        return R$layout.fq_dialog_auth_tips;
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment
    public void initView(View view) {
        TextView textView = (TextView) view.findViewById(R$id.tv_cancel);
        TextView textView2 = (TextView) view.findViewById(R$id.tv_sure);
        ((TextView) view.findViewById(R$id.tv_content)).setText(R$string.fq_sticker_add_edit_dialog_tips);
        textView.setText(R$string.fq_waiver_exit);
        textView2.setText(R$string.fq_think_again);
        textView2.setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.f.b.u2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                StickerEditTipsDialog.this.a(view2);
            }
        });
        textView.setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.f.b.v2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                StickerEditTipsDialog.this.b(view2);
            }
        });
    }
}
