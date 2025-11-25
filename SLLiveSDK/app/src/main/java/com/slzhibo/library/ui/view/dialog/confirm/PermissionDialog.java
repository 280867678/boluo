package com.slzhibo.library.ui.view.dialog.confirm;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
//import android.support.constraint.solver.widgets.analyzer.BasicMeasure;
//import android.support.v4.app.FragmentManager;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;

import androidx.constraintlayout.solver.widgets.analyzer.BasicMeasure;
import androidx.fragment.app.FragmentManager;

import com.slzhibo.library.R;
import com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment;

public class PermissionDialog extends BaseDialogFragment {
    @Override // com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment
    public boolean getCancelOutside() {
        return false;
    }

    public static PermissionDialog newInstance(String str) {
        Bundle bundle = new Bundle();
        bundle.putString("TIP_KEY", str);
        PermissionDialog permissionDialog = new PermissionDialog();
        permissionDialog.setArguments(bundle);
        return permissionDialog;
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment
    public int getLayoutRes() {
        return R.layout.fq_dialog_auth_tips;
    }

    /* JADX WARNING: Removed duplicated region for block: B:17:0x005a  */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x0091  */
    @Override // com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment
    public void initView(View view) {
        char c;
        String str = "Fuck: PermissionDialog39";
        String str2 = "Fuck: PermissionDialog39";
        TextView textView = (TextView) view.findViewById(R.id.tv_title);
        TextView textView2 = (TextView) view.findViewById(R.id.tv_content);
        TextView textView3 = (TextView) view.findViewById(R.id.tv_sure);
        String argumentsString = getArgumentsString("TIP_KEY");
        int hashCode = argumentsString.hashCode();
        if (hashCode != -2034687759) {
            if (hashCode != -1525739423) {
                if (hashCode == 1773023843 && argumentsString.equals("MIC_TIP")) {
                    c = 1;
                    if (c != 0) {
                        str2 = getString(R.string.fq_camera_bannd);
                        str = getString(R.string.fq_permission_camera_allow, this.mContext.getString(R.string.fq_live_sdk_app_name));
                    } else if (c == 1) {
                        str2 = getString(R.string.fq_mic_bannd);
                        str = getString(R.string.fq_permission_mic_allow, this.mContext.getString(R.string.fq_live_sdk_app_name));
                    } else if (c == 2) {
                        str2 = getString(R.string.fq_no_permission_location);
                        str = getString(R.string.fq_permission_location_allow, this.mContext.getString(R.string.fq_live_sdk_app_name));
                    } else {
                        return;
                    }
                    textView.setText(str2);
                    textView2.setText(str);
                    textView3.setText(R.string.fq_goto_setting);
                    textView3.setOnClickListener(new View.OnClickListener() {
                        /* class com.slzhibo.library.ui.view.dialog.confirm.$$Lambda$PermissionDialog$4nwYgj8wLZnKgW7kzv4ck4ntokU */

                        public final void onClick(View view) {
                            PermissionDialog.this.lambda$initView$0$PermissionDialog(view);
                        }
                    });
                    view.findViewById(R.id.tv_cancel).setOnClickListener(new View.OnClickListener() {
                        /* class com.slzhibo.library.ui.view.dialog.confirm.$$Lambda$PermissionDialog$BJwRq6SzVvis6YNAm0rLlCXYs */

                        public final void onClick(View view) {
                            PermissionDialog.this.lambda$initView$1$PermissionDialog(view);
                        }
                    });
                }
            } else if (argumentsString.equals("CAMERA_TIP")) {
                c = 0;
                if (c != 0) {
                }
                textView.setText(str2);
                textView2.setText(str);
                textView3.setText(R.string.fq_goto_setting);
                textView3.setOnClickListener(new View.OnClickListener() {
                    /* class com.slzhibo.library.ui.view.dialog.confirm.$$Lambda$PermissionDialog$4nwYgj8wLZnKgW7kzv4ck4ntokU */

                    public final void onClick(View view) {
                        PermissionDialog.this.lambda$initView$0$PermissionDialog(view);
                    }
                });
                view.findViewById(R.id.tv_cancel).setOnClickListener(new View.OnClickListener() {
                    /* class com.slzhibo.library.ui.view.dialog.confirm.$$Lambda$PermissionDialog$BJwRq6SzVvis6YNAm0rLlCXYs */

                    public final void onClick(View view) {
                        PermissionDialog.this.lambda$initView$1$PermissionDialog(view);
                    }
                });
            }
        } else if (argumentsString.equals("LOCATION_TIP")) {
            c = 2;
            if (c != 0) {
            }
            textView.setText(str2);
            textView2.setText(str);
            textView3.setText(R.string.fq_goto_setting);
            textView3.setOnClickListener(new View.OnClickListener() {
                /* class com.slzhibo.library.ui.view.dialog.confirm.$$Lambda$PermissionDialog$4nwYgj8wLZnKgW7kzv4ck4ntokU */

                public final void onClick(View view) {
                    PermissionDialog.this.lambda$initView$0$PermissionDialog(view);
                }
            });
            view.findViewById(R.id.tv_cancel).setOnClickListener(new View.OnClickListener() {
                /* class com.slzhibo.library.ui.view.dialog.confirm.$$Lambda$PermissionDialog$BJwRq6SzVvis6YNAm0rLlCXYs */

                public final void onClick(View view) {
                    PermissionDialog.this.lambda$initView$1$PermissionDialog(view);
                }
            });
        }
        c = 65535;
        if (c != 0) {
        }
        textView.setText(str2);
        textView2.setText(str);
        textView3.setText(R.string.fq_goto_setting);
        textView3.setOnClickListener(new View.OnClickListener() {
            /* class com.slzhibo.library.ui.view.dialog.confirm.$$Lambda$PermissionDialog$4nwYgj8wLZnKgW7kzv4ck4ntokU */

            public final void onClick(View view) {
                PermissionDialog.this.lambda$initView$0$PermissionDialog(view);
            }
        });
        view.findViewById(R.id.tv_cancel).setOnClickListener(new View.OnClickListener() {
            /* class com.slzhibo.library.ui.view.dialog.confirm.$$Lambda$PermissionDialog$BJwRq6SzVvis6YNAm0rLlCXYs */

            public final void onClick(View view) {
                PermissionDialog.this.lambda$initView$1$PermissionDialog(view);
            }
        });
    }

    public /* synthetic */ void lambda$initView$0$PermissionDialog(View view) {
        dismiss();
        Intent intent = new Intent();
        intent.setAction("android.settings.APPLICATION_DETAILS_SETTINGS");
        intent.addCategory("android.intent.category.DEFAULT");
        intent.setData(Uri.parse("package:" + this.mDialogActivity.getPackageName()));
        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
        intent.addFlags(Intent.FLAG_ACTIVITY_NO_HISTORY);
        intent.addFlags(Intent.FLAG_ACTIVITY_EXCLUDE_FROM_RECENTS);
        startActivity(intent);
        this.mDialogActivity.finish();
    }

    public /* synthetic */ void lambda$initView$1$PermissionDialog(View view) {
        dismiss();
        if (!TextUtils.equals(getArgumentsString("TIP_KEY"), "LOCATION_TIP")) {
            getActivity().finish();
        }
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseRxDialogFragment
    public void show(FragmentManager fragmentManager) {
        super.show(fragmentManager, getArgumentsString("TIP_KEY"));
    }
}
