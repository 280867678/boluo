package com.slzhibo.library.ui.view.dialog;

import android.content.Context;
import android.support.annotation.ColorRes;
import android.support.v4.content.ContextCompat;
import android.support.v7.widget.GridLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.util.DisplayMetrics;
import android.view.View;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.ui.adapter.LabelMenuAdapter;
import com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment;
import com.slzhibo.library.ui.view.divider.decoration.Y_DividerItemDecoration;
import e.t.a.h.f.c.a.c;

/* loaded from: classes2.dex */
public class LabelDialog extends BaseDialogFragment {

    /* renamed from: b  reason: collision with root package name */
    public RecyclerView f4236b;

    /* renamed from: c  reason: collision with root package name */
    public LabelMenuAdapter f4237c;

    /* loaded from: classes2.dex */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            LabelDialog.this.dismiss();
        }
    }

    /* loaded from: classes2.dex */
    public static class b extends Y_DividerItemDecoration {

        /* renamed from: a  reason: collision with root package name */
        public final Context f4239a;

        /* renamed from: b  reason: collision with root package name */
        public int f4240b;

        public /* synthetic */ b(Context context, int i2, a aVar) {
            this(context, i2);
        }

        @Override // com.slzhibo.library.ui.view.divider.decoration.Y_DividerItemDecoration
        public e.t.a.h.f.c.a.b getDivider(int i2) {
            int i3 = i2 % 2;
            if (i3 == 0 || i3 == 1) {
                c cVar = new c();
                cVar.a(true, ContextCompat.getColor(this.f4239a, this.f4240b), 20.0f, 0.0f, 0.0f);
                return cVar.a();
            }
            c cVar2 = new c();
            cVar2.a(true, ContextCompat.getColor(this.f4239a, this.f4240b), 20.0f, 0.0f, 0.0f);
            return cVar2.a();
        }

        public b(Context context, @ColorRes int i2) {
            super(context);
            this.f4239a = context;
            this.f4240b = i2;
        }
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment
    public int getLayoutRes() {
        return R$layout.fq_dialog_layout_label;
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment
    public void initView(View view) {
        this.f4236b = (RecyclerView) view.findViewById(R$id.recycler_view);
        q();
        view.findViewById(R$id.rl_label_root).setOnClickListener(new a());
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment, com.slzhibo.library.ui.view.dialog.base.BaseRxDialogFragment, com.slzhibo.library.utils.rxlifecycle2.components.support.RxDialogFragment, android.support.v4.app.DialogFragment, android.support.v4.app.Fragment
    public void onStart() {
        super.onStart();
        if (((BaseDialogFragment) this).mDialog != null) {
            getActivity().getWindowManager().getDefaultDisplay().getMetrics(new DisplayMetrics());
            ((BaseDialogFragment) this).mDialog.getWindow().setLayout(-1, -1);
            ((BaseDialogFragment) this).mDialog.setCancelable(false);
            ((BaseDialogFragment) this).mDialog.getWindow().setDimAmount(0.5f);
            ((BaseDialogFragment) this).mDialog.setCanceledOnTouchOutside(false);
        }
    }

    public final void q() {
        this.f4236b.setLayoutManager(new GridLayoutManager(this.mContext, 2));
        this.f4236b.addItemDecoration(new b(this.mContext, 17170445, null));
        LabelMenuAdapter labelMenuAdapter = this.f4237c;
        if (labelMenuAdapter != null) {
            this.f4236b.setAdapter(labelMenuAdapter);
        }
    }
}
