package com.slzhibo.library.ui.view.dialog;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.http.ApiRetrofit;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.function.HttpResultFunction;
import com.slzhibo.library.http.function.ServerResultFunction;
import com.slzhibo.library.model.H5WebDataEntity;
import com.slzhibo.library.ui.view.dialog.CommonRuleTipsDialog;
import com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment;
import com.slzhibo.library.ui.view.widget.Html5WebView;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.live.SimpleRxObserver;
import com.tencent.smtt.sdk.WebView;
import f.a.q;
import f.a.r;

/* loaded from: classes2.dex */
public class CommonRuleTipsDialog extends BaseDialogFragment {

    /* renamed from: b  reason: collision with root package name */
    public double f4108b = 0.23d;

    /* loaded from: classes2.dex */
    public class a extends SimpleRxObserver<H5WebDataEntity> {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ Html5WebView f4109b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(CommonRuleTipsDialog commonRuleTipsDialog, Context context, Html5WebView html5WebView) {
            super(context);
            this.f4109b = html5WebView;
        }

        /* renamed from: a */
        public void accept(H5WebDataEntity h5WebDataEntity) {
            if (h5WebDataEntity != null) {
                this.f4109b.a(h5WebDataEntity.value);
            }
        }
    }

    /* loaded from: classes2.dex */
    public class b extends ServerResultFunction<H5WebDataEntity> {
        public b(CommonRuleTipsDialog commonRuleTipsDialog) {
        }
    }

    /* loaded from: classes2.dex */
    public class c extends Html5WebView.b {
        public c() {
        }

        @Override // com.slzhibo.library.ui.view.widget.Html5WebView.b, com.tencent.smtt.sdk.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            if (str.startsWith("http") && str.startsWith("https")) {
                AppUtils.onSysWebView(CommonRuleTipsDialog.this.mContext, str);
            }
            return true;
        }

        public /* synthetic */ c(CommonRuleTipsDialog commonRuleTipsDialog, a aVar) {
            this();
        }
    }

    public /* synthetic */ void b(View view) {
        dismiss();
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseRxDialogFragment
    public void getBundle(Bundle bundle) {
        super.getBundle(bundle);
        this.f4108b = bundle.getDouble("HEIGHT_SCALE", 0.23d);
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment
    public double getHeightScale() {
        return this.f4108b;
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment
    public int getLayoutRes() {
        return R$layout.fq_dialog_common_rule_tips;
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment
    public double getWidthScale() {
        return 0.75d;
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment
    public void initView(View view) {
        TextView textView = (TextView) view.findViewById(R$id.tv_know);
        ImageView imageView = (ImageView) view.findViewById(R$id.iv_close);
        LinearLayout linearLayout = (LinearLayout) view.findViewById(R$id.ll_know_bg);
        Html5WebView html5WebView = (Html5WebView) view.findViewById(R$id.tv_content);
        boolean argumentsBoolean = getArgumentsBoolean("IS_KNOW_KEY", false);
        ((TextView) view.findViewById(R$id.tv_title)).setText(getArgumentsString("TITLE_KEY"));
        imageView.setVisibility(argumentsBoolean ? 4 : 0);
        linearLayout.setVisibility(argumentsBoolean ? 0 : 8);
        String argumentsString = getArgumentsString("KNOW_STR", null);
        if (!TextUtils.isEmpty(argumentsString)) {
            textView.setText(argumentsString);
        }
        html5WebView.setWebViewClient(new c(this, null));
        html5WebView.getSettings().setLoadWithOverviewMode(false);
        html5WebView.getSettings().setUseWideViewPort(false);
        html5WebView.setHorizontalScrollBarEnabled(false);
        html5WebView.setVerticalScrollBarEnabled(false);
        ApiRetrofit.getInstance().getApiService().getAppParamConfigService(new RequestParams().getCodeParams(getArgumentsString("CODE_KEY"))).c(new b(this)).d(new HttpResultFunction()).b(f.a.f0.b.b()).a(f.a.x.c.a.a()).a((q) bindToLifecycle()).a((r) new a(this, this.mContext, html5WebView));
        imageView.setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.f.b.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                CommonRuleTipsDialog.this.a(view2);
            }
        });
        linearLayout.setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.f.b.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                CommonRuleTipsDialog.this.b(view2);
            }
        });
    }

    public static CommonRuleTipsDialog a(String str, String str2) {
        Bundle bundle = new Bundle();
        CommonRuleTipsDialog commonRuleTipsDialog = new CommonRuleTipsDialog();
        bundle.putString("CODE_KEY", str);
        bundle.putString("TITLE_KEY", str2);
        commonRuleTipsDialog.setArguments(bundle);
        return commonRuleTipsDialog;
    }

    public static CommonRuleTipsDialog a(String str, String str2, boolean z, double d2) {
        return a(str, str2, z, null, d2);
    }

    public static CommonRuleTipsDialog a(String str, String str2, boolean z, String str3, double d2) {
        Bundle bundle = new Bundle();
        CommonRuleTipsDialog commonRuleTipsDialog = new CommonRuleTipsDialog();
        bundle.putString("CODE_KEY", str);
        bundle.putString("TITLE_KEY", str2);
        bundle.putString("KNOW_STR", str3);
        bundle.putBoolean("IS_KNOW_KEY", z);
        bundle.putDouble("HEIGHT_SCALE", d2);
        commonRuleTipsDialog.setArguments(bundle);
        return commonRuleTipsDialog;
    }

    public /* synthetic */ void a(View view) {
        dismiss();
    }
}
