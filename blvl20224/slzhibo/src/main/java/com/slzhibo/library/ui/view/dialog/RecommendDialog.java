package com.slzhibo.library.ui.view.dialog;

import android.os.Bundle;
import android.support.v4.app.FragmentManager;
import android.text.Html;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.ui.view.dialog.RecommendDialog;
import com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment;

/* loaded from: classes2.dex */
public class RecommendDialog extends BaseDialogFragment {

    /* renamed from: b  reason: collision with root package name */
    public a f4477b;

    /* loaded from: classes2.dex */
    public interface a {
        void a();
    }

    public static RecommendDialog a(String str, String str2) {
        Bundle bundle = new Bundle();
        bundle.putString("KEY_DIALOG_TYPE", str);
        bundle.putString("KEY_ANCHOR_NAME", str2);
        RecommendDialog recommendDialog = new RecommendDialog();
        recommendDialog.setArguments(bundle);
        return recommendDialog;
    }

    public /* synthetic */ void b(View view) {
        dismiss();
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment
    public int getLayoutRes() {
        return R$layout.fq_dialog_recommend;
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment
    public void initView(View view) {
        String str;
        TextView textView = (TextView) view.findViewById(R$id.fq_recommend_anchor_name);
        String argumentsString = getArgumentsString("KEY_ANCHOR_NAME");
        if (!TextUtils.isEmpty(argumentsString)) {
            textView.setVisibility(0);
            textView.setText(argumentsString);
        } else {
            textView.setVisibility(8);
        }
        TextView textView2 = (TextView) view.findViewById(R$id.fq_dialog_recommend_content);
        TextView textView3 = (TextView) view.findViewById(R$id.fq_btn_recommend_sure);
        TextView textView4 = (TextView) view.findViewById(R$id.fq_btn_recommend_cancel);
        TextView textView5 = (TextView) view.findViewById(R$id.fq_recommend_title);
        View findViewById = view.findViewById(R$id.v_divider);
        String argumentsString2 = getArgumentsString("KEY_DIALOG_TYPE");
        char c2 = 65535;
        switch (argumentsString2.hashCode()) {
            case -1984918422:
                if (argumentsString2.equals("RECOMMEND_ANONYMOUS")) {
                    c2 = 0;
                    break;
                }
                break;
            case 43958356:
                if (argumentsString2.equals("RECOMMEND_FAIL_2")) {
                    c2 = 3;
                    break;
                }
                break;
            case 43958357:
                if (argumentsString2.equals("RECOMMEND_FAIL_3")) {
                    c2 = 4;
                    break;
                }
                break;
            case 348511084:
                if (argumentsString2.equals("RECOMMEND_PUBLIC")) {
                    c2 = 1;
                    break;
                }
                break;
            case 1112893665:
                if (argumentsString2.equals("RECOMMEND_FAIL")) {
                    c2 = 2;
                    break;
                }
                break;
        }
        if (c2 == 0) {
            str = getString(R$string.fq_text_dialog_recommend_title_anonymous);
            textView4.setVisibility(0);
            findViewById.setVisibility(0);
        } else if (c2 != 1) {
            if (c2 == 2) {
                textView4.setVisibility(8);
                findViewById.setVisibility(8);
                str = getArgumentsString("KEY_TITLE");
                textView2.setText(getArgumentsString("KEY_CONTENT"));
                textView3.setText(getString(R$string.fq_btn_sure));
            } else if (c2 == 3) {
                String argumentsString3 = getArgumentsString("KEY_TITLE");
                textView4.setVisibility(0);
                findViewById.setVisibility(0);
                textView2.setText(getArgumentsString("KEY_CONTENT"));
                textView3.setText(getString(R$string.fq_text_renewal));
                str = argumentsString3;
            } else if (c2 == 4) {
                textView4.setVisibility(8);
                findViewById.setVisibility(8);
                str = getArgumentsString("KEY_TITLE");
                textView2.setText(Html.fromHtml(this.mContext.getString(R$string.fq_text_recommend_fail_tips_time_end, getArgumentsString("KEY_CONTENT"))));
                textView3.setText(getString(R$string.fq_btn_sure));
            } else {
                return;
            }
            textView5.setText(str);
            textView3.setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.f.b.q2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    RecommendDialog.this.a(view2);
                }
            });
            textView4.setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.f.b.r2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    RecommendDialog.this.b(view2);
                }
            });
        } else {
            str = getString(R$string.fq_text_dialog_recommend_title_public);
            textView4.setVisibility(0);
            findViewById.setVisibility(0);
        }
        textView5.setText(str);
        textView3.setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.f.b.q2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                RecommendDialog.this.a(view2);
            }
        });
        textView4.setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.f.b.r2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                RecommendDialog.this.b(view2);
            }
        });
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseRxDialogFragment
    public void show(FragmentManager fragmentManager) {
        super.show(fragmentManager, getArgumentsString("KEY_DIALOG_TYPE"));
    }

    public static RecommendDialog a(String str, String str2, String str3) {
        Bundle bundle = new Bundle();
        bundle.putString("KEY_DIALOG_TYPE", str);
        bundle.putString("KEY_TITLE", str2);
        bundle.putString("KEY_CONTENT", str3);
        RecommendDialog recommendDialog = new RecommendDialog();
        recommendDialog.setArguments(bundle);
        return recommendDialog;
    }

    public /* synthetic */ void a(View view) {
        dismiss();
        a aVar = this.f4477b;
        if (aVar != null) {
            aVar.a();
        }
    }

    public RecommendDialog a(a aVar) {
        this.f4477b = aVar;
        return this;
    }
}
