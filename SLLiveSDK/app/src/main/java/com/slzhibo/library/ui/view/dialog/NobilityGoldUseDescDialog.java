package com.slzhibo.library.ui.view.dialog;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import com.slzhibo.library.R;
import com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment;

public class NobilityGoldUseDescDialog extends BaseDialogFragment {
    @Override // com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment
    public double getWidthScale() {
        return 0.65d;
    }

    public static NobilityGoldUseDescDialog newInstance(String str) {
        Bundle bundle = new Bundle();
        NobilityGoldUseDescDialog nobilityGoldUseDescDialog = new NobilityGoldUseDescDialog();
        bundle.putString("typeTips", str);
        nobilityGoldUseDescDialog.setArguments(bundle);
        return nobilityGoldUseDescDialog;
    }

    /* access modifiers changed from: protected */
    @Override // com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment
    public int getLayoutRes() {
        return R.layout.fq_dialog_nobility_gold_use_desc;
    }

    /* access modifiers changed from: protected */
    /* JADX WARNING: Removed duplicated region for block: B:12:0x0041  */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x004f  */
    @Override // com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment
    public void initView(View view) {
        char c;
        TextView textView = (TextView) view.findViewById(R.id.tv_title);
        TextView textView2 = (TextView) view.findViewById(R.id.tv_desc);
        String argumentsString = getArgumentsString("typeTips");
        int hashCode = argumentsString.hashCode();
        if (hashCode != -676702534) {
            if (hashCode == -305782110 && argumentsString.equals("typeRecommend")) {
                c = 1;
                if (c == 0) {
                    String[] stringArray = this.mContext.getResources().getStringArray(R.array.fq_nobility_money_use_tips);
                    textView.setText(stringArray[0]);
                    StringBuilder sb = new StringBuilder();
                    for (int i = 1; i < stringArray.length; i++) {
                        sb.append(stringArray[i]);
                    }
                    textView2.setText(sb.toString());
                    return;
                } else if (c == 1) {
                    textView.setText(R.string.fq_text_nobility_recommend_hot_count_title);
                    textView2.setText(R.string.fq_text_nobility_recommend_hot_count_tips);
                    return;
                } else {
                    return;
                }
            }
        } else if (argumentsString.equals("typeGold")) {
            c = 0;
            if (c == 0) {
            }
        }
        c = 65535;
        if (c == 0) {
        }
    }

    /* access modifiers changed from: protected */
    @Override // com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment
    public void initListener(View view) {
        super.initListener(view);
        view.findViewById(R.id.iv_close).setOnClickListener(new View.OnClickListener() {
            /* class com.slzhibo.library.ui.view.dialog.$$Lambda$NobilityGoldUseDescDialog$V2bxzybped4ekZzd7ZOwg_rYvY */

            public final void onClick(View view) {
                NobilityGoldUseDescDialog.this.lambda$initListener$0$NobilityGoldUseDescDialog(view);
            }
        });
    }

    public /* synthetic */ void lambda$initListener$0$NobilityGoldUseDescDialog(View view) {
        dismiss();
    }
}
