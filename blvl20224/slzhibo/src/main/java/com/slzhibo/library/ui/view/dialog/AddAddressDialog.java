package com.slzhibo.library.ui.view.dialog;

import android.text.TextUtils;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.ui.view.dialog.AddAddressDialog;
import com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment;
import com.slzhibo.library.utils.live.SimpleRxObserver;
import f.a.a0.h;
import f.a.q;
import f.a.r;

/* loaded from: classes2.dex */
public class AddAddressDialog extends BaseDialogFragment {

    /* renamed from: b  reason: collision with root package name */
    public c f4068b;

    /* renamed from: c  reason: collision with root package name */
    public int f4069c = 150;

    /* loaded from: classes2.dex */
    public class a extends SimpleRxObserver<Integer> {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ TextView f4070b;

        public a(TextView textView) {
            this.f4070b = textView;
        }

        /* renamed from: a */
        public void accept(Integer num) {
            this.f4070b.setText(AddAddressDialog.this.a(num.intValue()));
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, f.a.r
        public void onSubscribe(f.a.y.b bVar) {
            super.onSubscribe(bVar);
            this.f4070b.setText(AddAddressDialog.this.a(0));
        }
    }

    /* loaded from: classes2.dex */
    public class b implements h<CharSequence, Integer> {
        public b(AddAddressDialog addAddressDialog) {
        }

        /* renamed from: a */
        public Integer apply(CharSequence charSequence) throws Exception {
            return Integer.valueOf(charSequence.length());
        }
    }

    /* loaded from: classes2.dex */
    public interface c {
        void a(String str);
    }

    private void setListener(c cVar) {
        this.f4068b = cVar;
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment
    public int getLayoutRes() {
        return R$layout.fq_dialog_hd_add_address;
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment
    public void initView(View view) {
        final EditText editText = (EditText) view.findViewById(R$id.et_address);
        view.findViewById(R$id.tv_cancel).setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.f.b.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                AddAddressDialog.this.a(view2);
            }
        });
        view.findViewById(R$id.tv_sure).setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.f.b.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                AddAddressDialog.this.a(editText, view2);
            }
        });
        e.t.a.h.f.k.a0.d.a.a(editText).c(new b(this)).b(f.a.x.c.a.a()).a(f.a.x.c.a.a()).a((q) bindToLifecycle()).a((r) new a((TextView) view.findViewById(R$id.tv_num)));
    }

    public static AddAddressDialog a(c cVar) {
        AddAddressDialog addAddressDialog = new AddAddressDialog();
        addAddressDialog.setListener(cVar);
        return addAddressDialog;
    }

    public /* synthetic */ void a(View view) {
        dismiss();
    }

    public /* synthetic */ void a(EditText editText, View view) {
        String trim = editText.getText().toString().trim();
        if (TextUtils.isEmpty(trim)) {
            showToast(R$string.fq_hd_add_address_empty_tips);
        } else if (this.f4068b != null) {
            dismiss();
            this.f4068b.a(trim);
        }
    }

    public final String a(int i2) {
        return i2 + "/" + this.f4069c;
    }
}
