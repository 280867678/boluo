package com.slzhibo.library.ui.view.dialog.alert;

import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.model.PropConfigEntity;
import com.slzhibo.library.ui.view.dialog.alert.ComposeDialog;
import com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment;

/* loaded from: classes2.dex */
public class ComposeDialog extends BaseDialogFragment implements View.OnClickListener {

    /* renamed from: b  reason: collision with root package name */
    public a f4605b;

    /* renamed from: c  reason: collision with root package name */
    public PropConfigEntity f4606c;

    /* loaded from: classes2.dex */
    public interface a {
        void a(PropConfigEntity propConfigEntity);
    }

    public static ComposeDialog a(PropConfigEntity propConfigEntity, boolean z, a aVar) {
        Bundle bundle = new Bundle();
        ComposeDialog composeDialog = new ComposeDialog();
        bundle.putBoolean("KEY_SUC", z);
        composeDialog.setArguments(bundle);
        composeDialog.c(propConfigEntity);
        composeDialog.a(aVar);
        return composeDialog;
    }

    public final void c(PropConfigEntity propConfigEntity) {
        this.f4606c = propConfigEntity;
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment
    public int getLayoutRes() {
        return R$layout.fq_dialog_compose_tips;
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment
    public void initView(View view) {
        TextView textView = (TextView) view.findViewById(R$id.tv_cancel);
        TextView textView2 = (TextView) view.findViewById(R$id.tv_tips);
        TextView textView3 = (TextView) view.findViewById(R$id.tv_content_tips);
        TextView textView4 = (TextView) view.findViewById(R$id.tv_start);
        LinearLayout linearLayout = (LinearLayout) view.findViewById(R$id.ll_root);
        TextView textView5 = (TextView) view.findViewById(R$id.tv_know);
        if (getArguments().getBoolean("KEY_SUC")) {
            linearLayout.setVisibility(0);
            textView5.setVisibility(8);
            textView2.setText(getString(R$string.fq_sure_compose, this.f4606c.propName));
            textView3.setText(getString(R$string.fq_compose_sure_tip, "50", this.f4606c.propName));
        } else {
            linearLayout.setVisibility(8);
            textView5.setVisibility(0);
            textView2.setText(R$string.fq_compose_fail_tips);
            textView3.setText(getString(R$string.fq_compose_tips, "50"));
        }
        textView5.setOnClickListener(this);
        textView.setOnClickListener(this);
        textView4.setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.f.b.b4.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ComposeDialog.this.a(view2);
            }
        });
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        dismiss();
    }

    public /* synthetic */ void a(View view) {
        if (this.f4605b != null) {
            dismiss();
            this.f4605b.a(this.f4606c);
        }
    }

    public final void a(a aVar) {
        this.f4605b = aVar;
    }
}
