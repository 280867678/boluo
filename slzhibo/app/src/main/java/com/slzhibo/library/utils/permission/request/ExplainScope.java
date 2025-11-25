package com.slzhibo.library.utils.permission.request;

import androidx.annotation.NonNull;
import java.util.List;

/* loaded from: classes12.dex */
public class ExplainScope {
    private ChainTask chainTask;
    private PermissionBuilder pb;

    /* JADX INFO: Access modifiers changed from: package-private */
    public ExplainScope(PermissionBuilder permissionBuilder, ChainTask chainTask) {
        this.pb = permissionBuilder;
        this.chainTask = chainTask;
    }

    public void showRequestReasonDialog(List<String> list, String str, String str2, String str3) {
        this.pb.showHandlePermissionDialog(this.chainTask, true, list, str, str2, str3);
    }

    public void showRequestReasonDialog(List<String> list, String str, String str2) {
        showRequestReasonDialog(list, str, str2, null);
    }

    public void showRequestReasonDialog(@NonNull RationaleDialog rationaleDialog) {
        this.pb.showHandlePermissionDialog(this.chainTask, true, rationaleDialog);
    }
}
