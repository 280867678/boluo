package com.slzhibo.library.ui.view.dialog;

import android.annotation.SuppressLint;
import android.content.Context;
//import android.support.annotation.ColorRes;
//import android.support.v4.content.ContextCompat;
//import android.support.v7.widget.GridLayoutManager;
//import android.support.v7.widget.RecyclerView;
import android.util.DisplayMetrics;
import android.view.View;

import androidx.annotation.ColorRes;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.slzhibo.library.R;
import com.slzhibo.library.ui.adapter.LabelMenuAdapter;
import com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment;
import com.slzhibo.library.ui.view.divider.decoration.Y_Divider;
import com.slzhibo.library.ui.view.divider.decoration.Y_DividerBuilder;
import com.slzhibo.library.ui.view.divider.decoration.Y_DividerItemDecoration;

public class LabelDialog extends BaseDialogFragment {
    private LabelMenuAdapter labelMenuAdapter;
    private RecyclerView recyclerView;

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment
    public int getLayoutRes() {
        return R.layout.fq_dialog_layout_label;
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment
    public void initView(View view) {
        this.recyclerView = (RecyclerView) view.findViewById(R.id.recycler_view);
        initAdapter();
        view.findViewById(R.id.rl_label_root).setOnClickListener(new View.OnClickListener() {
            /* class com.slzhibo.library.ui.view.dialog.LabelDialog.AnonymousClass1 */

            public void onClick(View view) {
                LabelDialog.this.dismiss();
            }
        });
    }

    @SuppressLint("ResourceType")
    private void initAdapter() {
        this.recyclerView.setLayoutManager(new GridLayoutManager(this.mContext, 2));
        this.recyclerView.addItemDecoration(new RVDividerDropGrid(this.mContext, 17170445));
        LabelMenuAdapter labelMenuAdapter2 = this.labelMenuAdapter;
        if (labelMenuAdapter2 != null) {
            this.recyclerView.setAdapter(labelMenuAdapter2);
        }
    }

    @Override // android.support.v4.app.Fragment, android.support.v4.app.DialogFragment, com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment, com.slzhibo.library.ui.view.dialog.base.BaseRxDialogFragment, com.slzhibo.library.utils.rxlifecycle2.components.support.RxDialogFragment
    public void onStart() {
        super.onStart();
        if (( this).mDialog != null) {
            getActivity().getWindowManager().getDefaultDisplay().getMetrics(new DisplayMetrics());
            ( this).mDialog.getWindow().setLayout(-1, -1);
            ( this).mDialog.setCancelable(false);
            ( this).mDialog.getWindow().setDimAmount(0.5f);
            ( this).mDialog.setCanceledOnTouchOutside(false);
        }
    }

    /* access modifiers changed from: private */
    public static class RVDividerDropGrid extends Y_DividerItemDecoration {
        private final int colorRes;
        private final Context context;

        private RVDividerDropGrid(Context context2, @ColorRes int i) {
            super(context2);
            this.context = context2;
            this.colorRes = i;
        }

        @Override // com.slzhibo.library.ui.view.divider.decoration.Y_DividerItemDecoration
        public Y_Divider getDivider(int i) {
            int i2 = i % 2;
            if (i2 == 0 || i2 == 1) {
                Y_DividerBuilder y_DividerBuilder = new Y_DividerBuilder();
                y_DividerBuilder.setBottomSideLine(true, ContextCompat.getColor(this.context, this.colorRes), 20.0f, 0.0f, 0.0f);
                return y_DividerBuilder.create();
            }
            Y_DividerBuilder y_DividerBuilder2 = new Y_DividerBuilder();
            y_DividerBuilder2.setBottomSideLine(true, ContextCompat.getColor(this.context, this.colorRes), 20.0f, 0.0f, 0.0f);
            return y_DividerBuilder2.create();
        }
    }
}
