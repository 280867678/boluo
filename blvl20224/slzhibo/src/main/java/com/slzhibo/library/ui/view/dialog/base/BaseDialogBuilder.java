package com.slzhibo.library.ui.view.dialog.base;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.ui.view.dialog.base.BaseDialogBuilder;

/* loaded from: classes2.dex */
public class BaseDialogBuilder {

    /* renamed from: e  reason: collision with root package name */
    public static String f4615e = "titleRes";

    /* renamed from: f  reason: collision with root package name */
    public static String f4616f = "contentRes";

    /* renamed from: g  reason: collision with root package name */
    public static String f4617g = "positiveBtnRes";

    /* renamed from: a  reason: collision with root package name */
    public int f4618a;

    /* renamed from: b  reason: collision with root package name */
    public int f4619b;

    /* renamed from: c  reason: collision with root package name */
    public int f4620c;

    /* renamed from: d  reason: collision with root package name */
    public View.OnClickListener f4621d;

    /* loaded from: classes2.dex */
    public static class BaseDialog extends BaseDialogFragment {

        /* renamed from: b  reason: collision with root package name */
        public View.OnClickListener f4622b;

        public /* synthetic */ void a(View view) {
            View.OnClickListener onClickListener = this.f4622b;
            if (onClickListener != null) {
                onClickListener.onClick(view);
            }
            dismiss();
        }

        public /* synthetic */ void b(View view) {
            dismiss();
        }

        @Override // com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment
        public int getLayoutRes() {
            return R$layout.fq_dialog_base;
        }

        @Override // com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment
        public void initView(View view) {
            TextView textView = (TextView) view.findViewById(R$id.tv_sure);
            Bundle arguments = getArguments();
            if (arguments != null) {
                int i2 = arguments.getInt(BaseDialogBuilder.f4615e, 0);
                int i3 = arguments.getInt(BaseDialogBuilder.f4616f, 0);
                int i4 = arguments.getInt(BaseDialogBuilder.f4617g, 0);
                if (i2 != 0) {
                    ((TextView) view.findViewById(R$id.tv_title)).setText(i2);
                }
                if (i3 != 0) {
                    ((TextView) view.findViewById(R$id.tv_content)).setText(i3);
                }
                if (i4 != 0) {
                    textView.setText(i4);
                }
            }
            textView.setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.f.b.c4.b
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    BaseDialog.this.a(view2);
                }
            });
            view.findViewById(R$id.tv_cancel).setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.f.b.c4.a
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    BaseDialog.this.b(view2);
                }
            });
        }

        public void setPositiveBtnClickListener(View.OnClickListener onClickListener) {
            this.f4622b = onClickListener;
        }
    }

    public BaseDialog a() {
        BaseDialog baseDialog = new BaseDialog();
        Bundle bundle = new Bundle();
        bundle.putInt(f4615e, this.f4618a);
        bundle.putInt(f4616f, this.f4619b);
        bundle.putInt(f4617g, this.f4620c);
        baseDialog.setArguments(bundle);
        baseDialog.setPositiveBtnClickListener(this.f4621d);
        return baseDialog;
    }

    public BaseDialogBuilder b(int i2) {
        this.f4620c = i2;
        return this;
    }

    public BaseDialogBuilder c(int i2) {
        this.f4618a = i2;
        return this;
    }

    public BaseDialogBuilder a(int i2) {
        this.f4619b = i2;
        return this;
    }

    public BaseDialogBuilder a(View.OnClickListener onClickListener) {
        this.f4621d = onClickListener;
        return this;
    }
}
