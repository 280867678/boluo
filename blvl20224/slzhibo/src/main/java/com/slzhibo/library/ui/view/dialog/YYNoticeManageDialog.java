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

    /* renamed from: b  reason: collision with root package name */
    public TextView f4600b;

    /* renamed from: c  reason: collision with root package name */
    public TextView f4601c;

    /* renamed from: d  reason: collision with root package name */
    public String f4602d;

    /* renamed from: e  reason: collision with root package name */
    public String f4603e;

    /* loaded from: classes2.dex */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            YYNoticeManageDialog.this.dismiss();
        }
    }

    public static YYNoticeManageDialog a(String str, String str2, String str3) {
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
        this.f4602d = bundle.getString(ConstantUtils.RESULT_ITEM);
        this.f4603e = bundle.getString(ConstantUtils.RESULT_FLAG);
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment
    public int getLayoutRes() {
        return R$layout.fq_dialog_yy_notice_manage;
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment
    public double getWidthScale() {
        return 0.8d;
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment
    public void initListener(View view) {
        super.initListener(view);
        view.findViewById(R$id.iv_close).setOnClickListener(new a());
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment
    public void initView(View view) {
        this.f4600b = (TextView) view.findViewById(R$id.tv_live_title);
        this.f4601c = (TextView) view.findViewById(R$id.tv_notice_content);
    }

    @Override // com.slzhibo.library.utils.rxlifecycle2.components.support.RxDialogFragment, android.support.v4.app.Fragment
    public void onResume() {
        super.onResume();
        String str = "";
        this.f4600b.setText(TextUtils.isEmpty(this.f4602d) ? str : this.f4602d);
        TextView textView = this.f4601c;
        if (!TextUtils.isEmpty(this.f4603e)) {
            str = this.f4603e;
        }
        textView.setText(str);
    }
}
