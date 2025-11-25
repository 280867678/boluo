package com.slzhibo.library.utils.permission.request;

import androidx.annotation.NonNull;
import java.util.List;

/* loaded from: classes12.dex */
public class ForwardScope {
    private ChainTask chainTask;
    private PermissionBuilder pb;

    /* JADX INFO: Access modifiers changed from: package-private */
    public ForwardScope(PermissionBuilder permissionBuilder, ChainTask chainTask) {
        this.pb = permissionBuilder;
        this.chainTask = chainTask;
    }

    public void showForwardToSettingsDialog(List<String> list, String str, String str2, String str3) {
        this.pb.showHandlePermissionDialog(this.chainTask, false, list, str, str2, str3);
    }

    public void showForwardToSettingsDialog(List<String> list, String str, String str2) {
        showForwardToSettingsDialog(list, str, str2, null);
    }

    public void showForwardToSettingsDialog(@NonNull RationaleDialog rationaleDialog) {
        this.pb.showHandlePermissionDialog(this.chainTask, false, rationaleDialog);
    }
}
