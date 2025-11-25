package com.slzhibo.library.ui.view.dialog.confirm;

import android.os.Bundle;
import android.support.v4.content.ContextCompat;
import android.text.Html;
import android.view.View;
import android.widget.TextView;
import com.slzhibo.library.R$color;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment;
import com.slzhibo.library.ui.view.dialog.confirm.MyLiveBannedDialog;

/* loaded from: classes2.dex */
public class MyLiveBannedDialog extends BaseDialogFragment {

    /* renamed from: b  reason: collision with root package name */
    public View.OnClickListener f4624b;

    public static MyLiveBannedDialog a(String str, View.OnClickListener onClickListener) {
        Bundle bundle = new Bundle();
        MyLiveBannedDialog myLiveBannedDialog = new MyLiveBannedDialog();
        myLiveBannedDialog.setArguments(bundle);
        bundle.putString("tips", str);
        myLiveBannedDialog.setAuthListener(onClickListener);
        return myLiveBannedDialog;
    }

    private void setAuthListener(View.OnClickListener onClickListener) {
        this.f4624b = onClickListener;
    }

    public /* synthetic */ void b(View view) {
        if (this.f4624b != null) {
            dismiss();
            this.f4624b.onClick(view);
        }
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment
    public int getLayoutRes() {
        return R$layout.fq_dialog_auth_tips;
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment
    public void initView(View view) {
        TextView textView = (TextView) view.findViewById(R$id.tv_content);
        TextView textView2 = (TextView) view.findViewById(R$id.tv_sure);
        textView.setTextColor(ContextCompat.getColor(this.mContext, R$color.fq_text_black));
        textView.setText(Html.fromHtml(getString(R$string.fq_my_live_banned_dialog_tips, getArgumentsString("tips"))));
        textView2.setText(getString(R$string.fq_btn_sure));
        view.findViewById(R$id.tv_cancel).setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.f.b.d4.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                MyLiveBannedDialog.this.a(view2);
            }
        });
        textView2.setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.f.b.d4.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                MyLiveBannedDialog.this.b(view2);
            }
        });
    }

    public /* synthetic */ void a(View view) {
        dismiss();
    }
}
