package com.slzhibo.library.ui.view.dialog;

import android.text.Html;
import android.view.View;
import android.widget.TextView;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.model.PopularCardEntity;
import com.slzhibo.library.ui.view.dialog.UsePopularCardDialog;
import com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment;

/* loaded from: classes2.dex */
public class UsePopularCardDialog extends BaseDialogFragment implements View.OnClickListener {

    /* renamed from: b  reason: collision with root package name */
    public a f4486b;

    /* renamed from: c  reason: collision with root package name */
    public PopularCardEntity f4487c;

    /* loaded from: classes2.dex */
    public interface a {
        void c();
    }

    public /* synthetic */ void a(View view) {
        if (this.f4486b != null) {
            dismiss();
            this.f4486b.c();
        }
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment
    public int getLayoutRes() {
        return R$layout.fq_dialog_use_popular_card_tips;
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment
    public void initView(View view) {
        TextView textView = (TextView) view.findViewById(R$id.tv_cancel);
        TextView textView2 = (TextView) view.findViewById(R$id.tv_content_tips);
        PopularCardEntity popularCardEntity = this.f4487c;
        if (popularCardEntity != null) {
            textView2.setText(Html.fromHtml(getString(R$string.fq_use_popular_car_content, popularCardEntity.addition, popularCardEntity.duration)));
        }
        textView.setOnClickListener(this);
        view.findViewById(R$id.tv_start).setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.f.b.y2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                UsePopularCardDialog.this.a(view2);
            }
        });
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        dismiss();
    }
}
