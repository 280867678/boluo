package com.slzhibo.library.ui.view.dialog.alert;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment;
import com.slzhibo.library.ui.view.widget.svga.SVGAImageView;
import com.slzhibo.library.ui.view.widget.svga.SVGAParser;
import com.slzhibo.library.utils.GlideUtils;
import e.t.a.f.o;
import e.t.a.i.c0;

/* loaded from: classes2.dex */
public class ComposeSuccessDialog extends BaseDialogFragment implements View.OnClickListener {

    /* renamed from: b  reason: collision with root package name */
    public ImageView f4607b;

    /* renamed from: c  reason: collision with root package name */
    public SVGAParser f4608c;

    /* renamed from: d  reason: collision with root package name */
    public SVGAImageView f4609d;

    public static ComposeSuccessDialog a(String str) {
        Bundle bundle = new Bundle();
        ComposeSuccessDialog composeSuccessDialog = new ComposeSuccessDialog();
        bundle.putString("CODE_KEY", str);
        composeSuccessDialog.setArguments(bundle);
        return composeSuccessDialog;
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment
    public int getLayoutRes() {
        return R$layout.fq_dialog_compose_suc_tips;
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment
    public double getWidthScale() {
        return 0.8d;
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment
    public void initView(View view) {
        String string = getArguments().getString("CODE_KEY");
        this.f4609d = (SVGAImageView) view.findViewById(R$id.iv_svga);
        this.f4608c = new SVGAParser(getContext());
        this.f4607b = (ImageView) view.findViewById(R$id.iv_gift_icon);
        ImageView imageView = (ImageView) view.findViewById(R$id.iv_text);
        if (!TextUtils.isEmpty(string)) {
            q();
            GlideUtils.loadImage(getContext(), this.f4607b, string);
        }
        view.findViewById(R$id.tv_start).setOnClickListener(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        dismiss();
    }

    @Override // com.slzhibo.library.utils.rxlifecycle2.components.support.RxDialogFragment, android.support.v4.app.DialogFragment, android.support.v4.app.Fragment
    public void onDetach() {
        super.onDetach();
        SVGAImageView sVGAImageView = this.f4609d;
        if (sVGAImageView != null) {
            sVGAImageView.a(true);
        }
    }

    public final void q() {
        c0.b(o.b().a("lottery_anim_compose.svga"), this.f4609d, this.f4608c);
    }
}
