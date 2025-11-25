package com.slzhibo.library.ui.view.dialog;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment;
import com.slzhibo.library.utils.ConstantUtils;

/* loaded from: classes2.dex */
public class YYNoticeManageDialog extends BaseDialogFragment {
    private String linkNotice;
    private String liveTitle;
    private TextView tvLiveTitle;
    private TextView tvNoticeContent;

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment
    public double getWidthScale() {
        return 0.8d;
    }

    public static YYNoticeManageDialog newInstance(String str, String str2, String str3) {
        Bundle bundle = new Bundle();
        YYNoticeManageDialog yYNoticeManageDialog = new YYNoticeManageDialog();
        bundle.putString(ConstantUtils.RESULT_ID, str);
        bundle.putString(ConstantUtils.RESULT_ITEM, str2);
        bundle.putString(ConstantUtils.RESULT_FLAG, str3);
        yYNoticeManageDialog.setArguments(bundle);
        return yYNoticeManageDialog;
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseRxDialogFragment
    public void getBundle(Bundle bundle) {
        super.getBundle(bundle);
        bundle.getString(ConstantUtils.RESULT_ID);
        this.liveTitle = bundle.getString(ConstantUtils.RESULT_ITEM);
        this.linkNotice = bundle.getString(ConstantUtils.RESULT_FLAG);
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment
    protected int getLayoutRes() {
        return R$layout.fq_dialog_yy_notice_manage;
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment
    protected void initView(View view) {
        this.tvLiveTitle = (TextView) view.findViewById(R$id.tv_live_title);
        this.tvNoticeContent = (TextView) view.findViewById(R$id.tv_notice_content);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment
    public void initListener(View view) {
        super.initListener(view);
        view.findViewById(R$id.iv_close).setOnClickListener(new View.OnClickListener() { // from class: com.slzhibo.library.ui.view.dialog.YYNoticeManageDialog.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                YYNoticeManageDialog.this.dismiss();
            }
        });
    }

    @Override // com.slzhibo.library.utils.rxlifecycle2.components.support.RxDialogFragment, android.support.v4.app.Fragment
    public void onResume() {
        super.onResume();
        String str = "";
        this.tvLiveTitle.setText(TextUtils.isEmpty(this.liveTitle) ? str : this.liveTitle);
        TextView textView = this.tvNoticeContent;
        if (!TextUtils.isEmpty(this.linkNotice)) {
            str = this.linkNotice;
        }
        textView.setText(str);
    }
}
