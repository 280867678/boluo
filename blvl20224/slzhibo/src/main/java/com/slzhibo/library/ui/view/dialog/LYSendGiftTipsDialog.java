package com.slzhibo.library.ui.view.dialog;

import android.os.Bundle;
import android.view.View;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.TextView;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.SysConfigInfoManager;

/* loaded from: classes2.dex */
public class LYSendGiftTipsDialog extends BaseDialogFragment {

    /* renamed from: b  reason: collision with root package name */
    public TextView f4228b;

    /* renamed from: c  reason: collision with root package name */
    public CheckBox f4229c;

    /* renamed from: d  reason: collision with root package name */
    public String f4230d;

    /* renamed from: e  reason: collision with root package name */
    public int f4231e;

    /* renamed from: f  reason: collision with root package name */
    public View.OnClickListener f4232f;

    /* loaded from: classes2.dex */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            LYSendGiftTipsDialog.this.dismiss();
        }
    }

    /* loaded from: classes2.dex */
    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            LYSendGiftTipsDialog.this.dismiss();
            if (LYSendGiftTipsDialog.this.f4232f != null) {
                LYSendGiftTipsDialog.this.f4232f.onClick(view);
            }
        }
    }

    /* loaded from: classes2.dex */
    public class c implements CompoundButton.OnCheckedChangeListener {
        public c() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
            SysConfigInfoManager.getInstance().setLYSendGiftPrompt(LYSendGiftTipsDialog.this.f4231e, z);
        }
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseRxDialogFragment
    public void getBundle(Bundle bundle) {
        super.getBundle(bundle);
        this.f4230d = bundle.getString(ConstantUtils.RESULT_ITEM);
        this.f4231e = bundle.getInt(ConstantUtils.RESULT_FLAG, 0);
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment
    public int getLayoutRes() {
        return R$layout.fq_dialog_ly_send_gift_tips;
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment
    public void initListener(View view) {
        super.initListener(view);
        view.findViewById(R$id.tv_cancel).setOnClickListener(new a());
        view.findViewById(R$id.tv_sure).setOnClickListener(new b());
        this.f4229c.setOnCheckedChangeListener(new c());
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment
    public void initView(View view) {
        this.f4228b = (TextView) view.findViewById(R$id.tv_content);
        this.f4229c = (CheckBox) view.findViewById(R$id.cb_not_remind);
    }

    @Override // com.slzhibo.library.utils.rxlifecycle2.components.support.RxDialogFragment, android.support.v4.app.Fragment
    public void onResume() {
        super.onResume();
        this.f4228b.setText(this.f4230d);
        this.f4229c.setChecked(SysConfigInfoManager.getInstance().isLYSendGiftPrompt(this.f4231e));
    }

    public void setOnSureListener(View.OnClickListener onClickListener) {
        this.f4232f = onClickListener;
    }

    public static LYSendGiftTipsDialog a(String str, int i2, View.OnClickListener onClickListener) {
        Bundle bundle = new Bundle();
        LYSendGiftTipsDialog lYSendGiftTipsDialog = new LYSendGiftTipsDialog();
        lYSendGiftTipsDialog.setArguments(bundle);
        bundle.putString(ConstantUtils.RESULT_ITEM, str);
        bundle.putInt(ConstantUtils.RESULT_FLAG, i2);
        lYSendGiftTipsDialog.setOnSureListener(onClickListener);
        return lYSendGiftTipsDialog;
    }
}
