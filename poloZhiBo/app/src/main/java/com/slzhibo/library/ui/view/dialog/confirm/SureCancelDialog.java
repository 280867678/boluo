package com.slzhibo.library.ui.view.dialog.confirm;

import android.os.Bundle;
//import android.support.annotation.ColorRes;
//import android.support.v4.content.ContextCompat;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;

import androidx.annotation.ColorRes;
import androidx.core.content.ContextCompat;

import com.slzhibo.library.R$color;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment;
import com.slzhibo.library.utils.ConstantUtils;

/* loaded from: classes2.dex */
public class SureCancelDialog extends BaseDialogFragment {
    private View.OnClickListener onCancelListener;
    private View.OnClickListener onSureListener;

    public static SureCancelDialog newInstance(String str, View.OnClickListener onClickListener) {
        Bundle bundle = new Bundle();
        SureCancelDialog sureCancelDialog = new SureCancelDialog();
        sureCancelDialog.setArguments(bundle);
        bundle.putString("tips", str);
        sureCancelDialog.setOnSureListener(onClickListener);
        return sureCancelDialog;
    }

    public static SureCancelDialog newInstance(String str, String str2, String str3, View.OnClickListener onClickListener) {
        return newInstance(str, str2, null, str3, R$color.fq_text_black, onClickListener);
    }

    public static SureCancelDialog newInstance(String str, String str2, @ColorRes int i, View.OnClickListener onClickListener) {
        return newInstance(str, str2, null, null, i, onClickListener);
    }

    public static SureCancelDialog newInstance(String str, String str2, String str3, String str4, View.OnClickListener onClickListener) {
        return newInstance(str, str2, str3, str4, R$color.fq_text_gray, onClickListener);
    }

    public static SureCancelDialog newInstance(String str, String str2, String str3, String str4, @ColorRes int i, View.OnClickListener onClickListener) {
        return newInstance(str, str2, str3, str4, i, null, onClickListener);
    }

    public static SureCancelDialog newInstance(String str, String str2, String str3, String str4, @ColorRes int i, View.OnClickListener onClickListener, View.OnClickListener onClickListener2) {
        return newInstance(str, str2, str3, str4, i, false, onClickListener, onClickListener2);
    }

    public static SureCancelDialog newInstance(String str, String str2, String str3, String str4, @ColorRes int i, boolean z, View.OnClickListener onClickListener, View.OnClickListener onClickListener2) {
        Bundle bundle = new Bundle();
        SureCancelDialog sureCancelDialog = new SureCancelDialog();
        sureCancelDialog.setArguments(bundle);
        bundle.putString(ConstantUtils.WEB_VIEW_TITLE, str);
        bundle.putString("tips", str2);
        bundle.putString("btnCancel", str3);
        bundle.putString("btnSure", str4);
        bundle.putInt("content_color", i);
        bundle.putBoolean("isCancelBtnRedColor", z);
        sureCancelDialog.setOnCancelListener(onClickListener);
        sureCancelDialog.setOnSureListener(onClickListener2);
        return sureCancelDialog;
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment
    public int getLayoutRes() {
        return R$layout.fq_dialog_auth_tips;
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment
    public void initView(View view) {
        TextView textView = (TextView) view.findViewById(R$id.tv_title);
        TextView textView2 = (TextView) view.findViewById(R$id.tv_content);
        TextView textView3 = (TextView) view.findViewById(R$id.tv_sure);
        TextView textView4 = (TextView) view.findViewById(R$id.tv_cancel);
        String argumentsString = getArgumentsString(ConstantUtils.WEB_VIEW_TITLE);
        String argumentsString2 = getArgumentsString("tips");
        String argumentsString3 = getArgumentsString("btnCancel");
        String argumentsString4 = getArgumentsString("btnSure");
        if (getArgumentsBoolean("isCancelBtnRedColor", false)) {
            textView4.setTextColor(ContextCompat.getColor(this.mContext, R$color.fq_colorRed));
            textView3.setTextColor(ContextCompat.getColor(this.mContext, R$color.fq_text_black));
        } else {
            textView4.setTextColor(ContextCompat.getColor(this.mContext, R$color.fq_text_black));
            textView3.setTextColor(ContextCompat.getColor(this.mContext, R$color.fq_colorRed));
        }
        if (getArgumentsInt("content_color", -1) != -1) {
            textView2.setTextColor(ContextCompat.getColor(this.mContext, getArgumentsInt("content_color")));
        }
        if (!TextUtils.isEmpty(argumentsString)) {
            textView.setText(argumentsString);
        }
        textView2.setText(argumentsString2);
        if (!TextUtils.isEmpty(argumentsString4)) {
            textView3.setText(argumentsString4);
        } else {
            textView3.setText(getString(R$string.fq_btn_sure));
        }
        if (!TextUtils.isEmpty(argumentsString3)) {
            textView4.setText(argumentsString3);
        }
        textView4.setOnClickListener(new View.OnClickListener() { // from class: com.slzhibo.library.ui.view.dialog.confirm.-$$Lambda$SureCancelDialog$5qtvawUYmPhsOyPo4iWGHMAzLPk
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                SureCancelDialog.this.lambda$initView$0$SureCancelDialog(view2);
            }
        });
        textView3.setOnClickListener(new View.OnClickListener() { // from class: com.slzhibo.library.ui.view.dialog.confirm.-$$Lambda$SureCancelDialog$jkx8IcCoKkZiXBrao8MjNbK7H7Q
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                SureCancelDialog.this.lambda$initView$1$SureCancelDialog(view2);
            }
        });
    }

    public /* synthetic */ void lambda$initView$0$SureCancelDialog(View view) {
        dismiss();
        View.OnClickListener onClickListener = this.onCancelListener;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
    }

    public /* synthetic */ void lambda$initView$1$SureCancelDialog(View view) {
        if (this.onSureListener != null) {
            dismiss();
            this.onSureListener.onClick(view);
        }
    }

    public void setOnSureListener(View.OnClickListener onClickListener) {
        this.onSureListener = onClickListener;
    }

    public void setOnCancelListener(View.OnClickListener onClickListener) {
        this.onCancelListener = onClickListener;
    }
}
