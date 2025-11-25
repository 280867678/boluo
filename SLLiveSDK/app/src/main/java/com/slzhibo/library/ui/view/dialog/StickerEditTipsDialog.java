package com.slzhibo.library.ui.view.dialog;

import android.view.View;
import android.widget.TextView;

import com.slzhibo.library.R;
import com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment;

public class StickerEditTipsDialog extends BaseDialogFragment {
    private View.OnClickListener authListener;

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment
    public int getLayoutRes() {
        return R.layout.fq_dialog_auth_tips;
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment
    public void initView(View view) {
        TextView textView = (TextView) view.findViewById(R.id.tv_cancel);
        TextView textView2 = (TextView) view.findViewById(R.id.tv_sure);
        ((TextView) view.findViewById(R.id.tv_content)).setText(R.string.fq_sticker_add_edit_dialog_tips);
        textView.setText(R.string.fq_waiver_exit);
        textView2.setText(R.string.fq_think_again);
        textView2.setOnClickListener(new View.OnClickListener() {
            /* class com.slzhibo.library.ui.view.dialog.$$Lambda$StickerEditTipsDialog$4VCyoO9gXBPNX7qHWU5xATKJs0k */

            public final void onClick(View view) {
                StickerEditTipsDialog.this.lambda$initView$0$StickerEditTipsDialog(view);
            }
        });
        textView.setOnClickListener(new View.OnClickListener() {
            /* class com.slzhibo.library.ui.view.dialog.$$Lambda$StickerEditTipsDialog$Xn2kYnJ7sdxhAcqCRWcuA2qUyDs */

            public final void onClick(View view) {
                StickerEditTipsDialog.this.lambda$initView$1$StickerEditTipsDialog(view);
            }
        });
    }

    public /* synthetic */ void lambda$initView$0$StickerEditTipsDialog(View view) {
        dismiss();
    }

    public /* synthetic */ void lambda$initView$1$StickerEditTipsDialog(View view) {
        if (this.authListener != null) {
            dismiss();
            this.authListener.onClick(view);
        }
    }

    private void setSureListener(View.OnClickListener onClickListener) {
        this.authListener = onClickListener;
    }
}
