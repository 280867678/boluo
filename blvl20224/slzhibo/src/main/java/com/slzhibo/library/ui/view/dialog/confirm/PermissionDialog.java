package com.slzhibo.library.ui.view.dialog.confirm;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.support.v4.app.FragmentManager;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.alibaba.fastjson.asm.Label;
import com.alibaba.fastjson.util.AntiCollisionHashMap;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment;
import com.slzhibo.library.ui.view.dialog.confirm.PermissionDialog;

/* loaded from: classes2.dex */
public class PermissionDialog extends BaseDialogFragment {
    public static PermissionDialog a(String str) {
        Bundle bundle = new Bundle();
        bundle.putString("TIP_KEY", str);
        PermissionDialog permissionDialog = new PermissionDialog();
        permissionDialog.setArguments(bundle);
        return permissionDialog;
    }

    public /* synthetic */ void b(View view) {
        dismiss();
        if (!TextUtils.equals(getArgumentsString("TIP_KEY"), "LOCATION_TIP")) {
            getActivity().finish();
        }
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment
    public boolean getCancelOutside() {
        return false;
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment
    public int getLayoutRes() {
        return R$layout.fq_dialog_auth_tips;
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment
    public void initView(View view) {
        char c2;
        String str;
        String str2;
        TextView textView = (TextView) view.findViewById(R$id.tv_title);
        TextView textView2 = (TextView) view.findViewById(R$id.tv_content);
        TextView textView3 = (TextView) view.findViewById(R$id.tv_sure);
        String argumentsString = getArgumentsString("TIP_KEY");
        int hashCode = argumentsString.hashCode();
        if (hashCode == -2034687759) {
            if (argumentsString.equals("LOCATION_TIP")) {
                c2 = 2;
            }
            c2 = 65535;
        } else if (hashCode != -1525739423) {
            if (hashCode == 1773023843 && argumentsString.equals("MIC_TIP")) {
                c2 = 1;
            }
            c2 = 65535;
        } else {
            if (argumentsString.equals("CAMERA_TIP")) {
                c2 = 0;
            }
            c2 = 65535;
        }
        if (c2 == 0) {
            str2 = getString(R$string.fq_camera_bannd);
            str = getString(R$string.fq_permission_camera_allow, this.mContext.getString(R$string.fq_live_sdk_app_name));
        } else if (c2 == 1) {
            str2 = getString(R$string.fq_mic_bannd);
            str = getString(R$string.fq_permission_mic_allow, this.mContext.getString(R$string.fq_live_sdk_app_name));
        } else if (c2 == 2) {
            str2 = getString(R$string.fq_no_permission_location);
            str = getString(R$string.fq_permission_location_allow, this.mContext.getString(R$string.fq_live_sdk_app_name));
        } else {
            return;
        }
        textView.setText(str2);
        textView2.setText(str);
        textView3.setText(R$string.fq_goto_setting);
        textView3.setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.f.b.d4.i
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                PermissionDialog.this.a(view2);
            }
        });
        view.findViewById(R$id.tv_cancel).setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.f.b.d4.j
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                PermissionDialog.this.b(view2);
            }
        });
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseRxDialogFragment
    public void show(FragmentManager fragmentManager) {
        super.show(fragmentManager, getArgumentsString("TIP_KEY"));
    }

    public /* synthetic */ void a(View view) {
        dismiss();
        Intent intent = new Intent();
        intent.setAction("android.settings.APPLICATION_DETAILS_SETTINGS");
        intent.addCategory("android.intent.category.DEFAULT");
        intent.setData(Uri.parse("package:" + this.mDialogActivity.getPackageName()));
        intent.addFlags(Label.FORWARD_REFERENCE_TYPE_SHORT);
        intent.addFlags(AntiCollisionHashMap.MAXIMUM_CAPACITY);
        intent.addFlags(8388608);
        startActivity(intent);
        this.mDialogActivity.finish();
    }
}
