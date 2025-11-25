package com.slzhibo.library.ui.view.dialog;

import android.view.View;
import android.widget.ImageView;

import com.slzhibo.library.R;
import com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.transformations.RoundedCornersTransformation;

public class StickerHelpTipsDialog extends BaseDialogFragment {
    @Override // com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment
    public double getHeightScale() {
        return 0.8d;
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment
    public double getWidthScale() {
        return 0.8d;
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment
    public int getLayoutRes() {
        return R.layout.fq_dialog_sticker_help_tips;
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment
    public void initView(View view) {
        GlideUtils.loadRoundCornersImage(this.mContext, (ImageView) view.findViewById(R.id.iv_save_img), R.drawable.fq_ic_sticker_help_1, 6, RoundedCornersTransformation.CornerType.ALL);
        GlideUtils.loadRoundCornersImage(this.mContext, (ImageView) view.findViewById(R.id.iv_see_img), R.drawable.fq_ic_sticker_help_2, 6, RoundedCornersTransformation.CornerType.ALL);
        GlideUtils.loadRoundCornersImage(this.mContext, (ImageView) view.findViewById(R.id.iv_add_img), R.drawable.fq_ic_sticker_help_3, 6, RoundedCornersTransformation.CornerType.ALL);
        GlideUtils.loadRoundCornersImage(this.mContext, (ImageView) view.findViewById(R.id.iv_move_img), R.drawable.fq_ic_sticker_help_4, 6, RoundedCornersTransformation.CornerType.ALL);
        view.setOnClickListener(new View.OnClickListener() {
            /* class com.slzhibo.library.ui.view.dialog.$$Lambda$StickerHelpTipsDialog$q4mpXKzxdViojjwYNejRZnqqYE */

            public final void onClick(View view) {
                StickerHelpTipsDialog.this.lambda$initView$0$StickerHelpTipsDialog(view);
            }
        });
    }

    public /* synthetic */ void lambda$initView$0$StickerHelpTipsDialog(View view) {
        dismiss();
    }
}
