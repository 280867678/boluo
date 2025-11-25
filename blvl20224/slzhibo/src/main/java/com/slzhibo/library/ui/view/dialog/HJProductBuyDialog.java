package com.slzhibo.library.ui.view.dialog;

import android.os.Bundle;
import android.view.View;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.ui.view.dialog.HJProductBuyDialog;
import com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment;
import e.t.a.h.d.d;
import e.t.a.i.v;

/* loaded from: classes2.dex */
public class HJProductBuyDialog extends BaseDialogFragment {

    /* renamed from: b  reason: collision with root package name */
    public d f4190b;

    /* loaded from: classes2.dex */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            HJProductBuyDialog.this.dismiss();
        }
    }

    /* loaded from: classes2.dex */
    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            HJProductBuyDialog.this.dismiss();
        }
    }

    public static HJProductBuyDialog b(d dVar) {
        Bundle bundle = new Bundle();
        HJProductBuyDialog hJProductBuyDialog = new HJProductBuyDialog();
        hJProductBuyDialog.setArguments(bundle);
        hJProductBuyDialog.a(dVar);
        return hJProductBuyDialog;
    }

    public /* synthetic */ void a(Object obj) {
        if (this.f4190b != null) {
            dismiss();
            this.f4190b.a();
        }
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseRxDialogFragment
    public void getBundle(Bundle bundle) {
        super.getBundle(bundle);
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment
    public int getLayoutRes() {
        return R$layout.fq_dialog_hj_product_buy;
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment
    public double getWidthScale() {
        return 0.0d;
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment
    public void initView(View view) {
        view.findViewById(R$id.iv_close).setOnClickListener(new a());
        view.findViewById(R$id.tv_think).setOnClickListener(new b());
        v.a().a(view.findViewById(R$id.iv_buy), 500, new v.c() { // from class: e.t.a.h.f.b.d1
            @Override // e.t.a.i.v.c
            public final void a(Object obj) {
                HJProductBuyDialog.this.a(obj);
            }
        });
    }

    public void a(d dVar) {
        this.f4190b = dVar;
    }
}
