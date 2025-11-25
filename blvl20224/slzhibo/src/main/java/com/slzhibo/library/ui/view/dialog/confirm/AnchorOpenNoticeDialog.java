package com.slzhibo.library.ui.view.dialog.confirm;

import android.support.v4.content.ContextCompat;
import android.view.View;
import android.widget.TextView;
import com.slzhibo.library.R$color;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment;
import com.slzhibo.library.ui.view.dialog.confirm.AnchorOpenNoticeDialog;
import e.t.a.h.d.a;

/* loaded from: classes2.dex */
public class AnchorOpenNoticeDialog extends BaseDialogFragment {

    /* renamed from: b  reason: collision with root package name */
    public a f4623b;

    public /* synthetic */ void a(View view) {
        dismiss();
        a aVar = this.f4623b;
        if (aVar != null) {
            aVar.a(view);
        }
    }

    public /* synthetic */ void b(View view) {
        dismiss();
        a aVar = this.f4623b;
        if (aVar != null) {
            aVar.b(view);
        }
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment
    public boolean getCancelOutside() {
        return false;
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment
    public int getLayoutRes() {
        return R$layout.fq_dialog_auth_tips;
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment
    public double getWidthScale() {
        return 0.75d;
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment
    public void initView(View view) {
        TextView textView = (TextView) view.findViewById(R$id.tv_content);
        TextView textView2 = (TextView) view.findViewById(R$id.tv_sure);
        TextView textView3 = (TextView) view.findViewById(R$id.tv_cancel);
        ((TextView) view.findViewById(R$id.tv_title)).setText(R$string.fq_achieve_open_notice);
        textView.setText(R$string.fq_achieve_open_notice_content);
        textView.setTextColor(ContextCompat.getColor(this.mContext, R$color.fq_text_black));
        textView2.setText(R$string.fq_achieve_no_use);
        textView3.setText(this.mContext.getString(R$string.fq_achieve_use, getArgumentsString("COUNT_KEY")));
        textView2.setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.f.b.d4.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                AnchorOpenNoticeDialog.this.a(view2);
            }
        });
        textView3.setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.f.b.d4.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                AnchorOpenNoticeDialog.this.b(view2);
            }
        });
    }
}
