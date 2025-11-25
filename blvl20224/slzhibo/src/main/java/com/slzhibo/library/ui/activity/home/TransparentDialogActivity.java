package com.slzhibo.library.ui.activity.home;

import android.os.Build;
import android.os.Bundle;
import android.support.v7.app.AppCompatActivity;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.ui.view.dialog.alert.WarnDialog;
import com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment;
import com.slzhibo.library.ui.view.dialog.base.BaseRxDialogFragment;
import com.slzhibo.library.ui.view.dialog.confirm.AnchorAuthDialog;
import com.slzhibo.library.utils.ConstantUtils;

/* loaded from: classes2.dex */
public class TransparentDialogActivity extends AppCompatActivity {

    /* renamed from: b  reason: collision with root package name */
    public BaseDialogFragment f3143b;

    /* loaded from: classes2.dex */
    public class a implements BaseRxDialogFragment.a {
        public a() {
        }

        @Override // com.slzhibo.library.ui.view.dialog.base.BaseRxDialogFragment.a
        public void a(BaseRxDialogFragment baseRxDialogFragment) {
            TransparentDialogActivity.this.finish();
        }
    }

    public final BaseDialogFragment c(String str) {
        char c2;
        int hashCode = str.hashCode();
        if (hashCode != 2688678) {
            if (hashCode == 695832093 && str.equals("AnchorAuth")) {
                c2 = 0;
            }
            c2 = 65535;
        } else {
            if (str.equals("Warn")) {
                c2 = 1;
            }
            c2 = 65535;
        }
        if (c2 == 0) {
            return AnchorAuthDialog.newInstance();
        }
        if (c2 != 1) {
            return null;
        }
        return WarnDialog.a("FROZEN_TIP");
    }

    @Override // android.app.Activity
    public void finish() {
        super.finish();
        if (Build.VERSION.SDK_INT >= 16) {
            overridePendingTransition(0, 0);
        }
    }

    @Override // android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity, android.support.v4.app.SupportActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getWindow().addFlags(67108864);
        setContentView(R$layout.fq_activity_transparent_dialog);
        this.f3143b = c(getIntent().getStringExtra(ConstantUtils.RESULT_FLAG));
        BaseDialogFragment baseDialogFragment = this.f3143b;
        if (baseDialogFragment != null) {
            baseDialogFragment.show(getSupportFragmentManager());
            this.f3143b.setOnDismissListener(new a());
        }
    }
}
