package com.slzhibo.library.ui.view.dialog;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import com.slzhibo.library.R$array;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.ui.view.dialog.NobilityGoldUseDescDialog;
import com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment;

/* loaded from: classes2.dex */
public class NobilityGoldUseDescDialog extends BaseDialogFragment {
    public static NobilityGoldUseDescDialog a(String str) {
        Bundle bundle = new Bundle();
        NobilityGoldUseDescDialog nobilityGoldUseDescDialog = new NobilityGoldUseDescDialog();
        bundle.putString("typeTips", str);
        nobilityGoldUseDescDialog.setArguments(bundle);
        return nobilityGoldUseDescDialog;
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment
    public int getLayoutRes() {
        return R$layout.fq_dialog_nobility_gold_use_desc;
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment
    public double getWidthScale() {
        return 0.65d;
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment
    public void initListener(View view) {
        super.initListener(view);
        view.findViewById(R$id.iv_close).setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.f.b.c2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                NobilityGoldUseDescDialog.this.a(view2);
            }
        });
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment
    public void initView(View view) {
        char c2;
        TextView textView = (TextView) view.findViewById(R$id.tv_title);
        TextView textView2 = (TextView) view.findViewById(R$id.tv_desc);
        String argumentsString = getArgumentsString("typeTips");
        int hashCode = argumentsString.hashCode();
        if (hashCode != -676702534) {
            if (hashCode == -305782110 && argumentsString.equals("typeRecommend")) {
                c2 = 1;
            }
            c2 = 65535;
        } else {
            if (argumentsString.equals("typeGold")) {
                c2 = 0;
            }
            c2 = 65535;
        }
        if (c2 == 0) {
            String[] stringArray = this.mContext.getResources().getStringArray(R$array.fq_nobility_money_use_tips);
            textView.setText(stringArray[0]);
            StringBuilder sb = new StringBuilder();
            for (int i2 = 1; i2 < stringArray.length; i2++) {
                sb.append(stringArray[i2]);
            }
            textView2.setText(sb.toString());
        } else if (c2 == 1) {
            textView.setText(R$string.fq_text_nobility_recommend_hot_count_title);
            textView2.setText(R$string.fq_text_nobility_recommend_hot_count_tips);
        }
    }

    public /* synthetic */ void a(View view) {
        dismiss();
    }
}
