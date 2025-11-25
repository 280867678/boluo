package com.slzhibo.library.ui.view.dialog;

import android.content.DialogInterface;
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
import com.slzhibo.library.utils.NumberUtils;
import e.t.a.h.d.j;
import f.a.a0.e;
import f.a.m;
import java.util.concurrent.TimeUnit;

/* loaded from: classes2.dex */
public class PayLiveTipsDialog extends BaseDialogFragment {

    /* renamed from: b  reason: collision with root package name */
    public j f4347b;

    /* renamed from: c  reason: collision with root package name */
    public f.a.y.a f4348c;

    /* loaded from: classes2.dex */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (PayLiveTipsDialog.this.f4347b != null) {
                PayLiveTipsDialog.this.dismiss();
                PayLiveTipsDialog.this.f4347b.a();
            }
        }
    }

    /* loaded from: classes2.dex */
    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (PayLiveTipsDialog.this.f4347b != null) {
                PayLiveTipsDialog.this.dismiss();
                PayLiveTipsDialog.this.f4347b.a(view);
            }
        }
    }

    /* loaded from: classes2.dex */
    public class c implements e<Long> {
        public c() {
        }

        /* renamed from: a */
        public void accept(Long l) throws Exception {
            if (PayLiveTipsDialog.this.f4347b != null) {
                PayLiveTipsDialog.this.f4347b.b();
            }
        }
    }

    public final void b(long j) {
        f.a.y.b b2 = m.e(j, TimeUnit.SECONDS).b(f.a.f0.b.b()).a(f.a.x.c.a.a()).b(new c());
        f.a.y.a aVar = this.f4348c;
        if (aVar != null) {
            aVar.b(b2);
        }
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment
    public boolean getCancelOutside() {
        return true;
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment
    public int getLayoutRes() {
        return R$layout.fq_dialog_auth_tips;
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment
    public void initView(View view) {
        if (this.f4348c == null) {
            this.f4348c = new f.a.y.a();
        }
        String argumentsString = getArgumentsString("LIVE_TIME");
        String argumentsString2 = getArgumentsString("LIVE_PRICE");
        b(NumberUtils.string2long(argumentsString, 60L) + 5);
        TextView textView = (TextView) view.findViewById(R$id.tv_content);
        TextView textView2 = (TextView) view.findViewById(R$id.tv_sure);
        TextView textView3 = (TextView) view.findViewById(R$id.tv_cancel);
        textView3.setText(R$string.fq_pay_deal_with_later);
        textView2.setText(R$string.fq_pay_enter_room_tips);
        textView2.setEnabled(true);
        textView.setTextColor(ContextCompat.getColor(this.mContext, R$color.fq_text_black));
        textView.setText(Html.fromHtml(this.mContext.getString(R$string.fq_pay_live_tips_dialog_title, argumentsString, argumentsString2)));
        textView3.setOnClickListener(new a());
        textView2.setOnClickListener(new b());
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseRxDialogFragment, android.support.v4.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        super.onDismiss(dialogInterface);
        j jVar = this.f4347b;
        if (jVar != null) {
            jVar.a();
        }
    }

    public void q() {
        f.a.y.a aVar = this.f4348c;
        if (aVar != null) {
            aVar.a();
        }
    }

    public static PayLiveTipsDialog a(String str, String str2, j jVar) {
        Bundle bundle = new Bundle();
        PayLiveTipsDialog payLiveTipsDialog = new PayLiveTipsDialog();
        payLiveTipsDialog.setArguments(bundle);
        bundle.putString("LIVE_TIME", str);
        bundle.putString("LIVE_PRICE", str2);
        payLiveTipsDialog.a(jVar);
        return payLiveTipsDialog;
    }

    public void a(j jVar) {
        this.f4347b = jVar;
    }
}
