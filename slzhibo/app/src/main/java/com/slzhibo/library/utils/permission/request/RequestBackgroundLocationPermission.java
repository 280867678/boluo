package com.slzhibo.library.utils.permission.request;

import com.slzhibo.library.utils.permission.PermissionX;
import com.slzhibo.library.utils.permission.callback.ExplainReasonCallbackWithBeforeParam;
import com.yanzhenjie.permission.Permission;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes12.dex */
public class RequestBackgroundLocationPermission extends BaseTask {
    public static final String ACCESS_BACKGROUND_LOCATION = "android.permission.ACCESS_BACKGROUND_LOCATION";

    @Override // com.slzhibo.library.utils.permission.request.BaseTask, com.slzhibo.library.utils.permission.request.ChainTask
    public /* bridge */ /* synthetic */ void finish() {
        super.finish();
    }

    @Override // com.slzhibo.library.utils.permission.request.BaseTask, com.slzhibo.library.utils.permission.request.ChainTask
    public /* bridge */ /* synthetic */ ExplainScope getExplainScope() {
        return super.getExplainScope();
    }

    @Override // com.slzhibo.library.utils.permission.request.BaseTask, com.slzhibo.library.utils.permission.request.ChainTask
    public /* bridge */ /* synthetic */ ForwardScope getForwardScope() {
        return super.getForwardScope();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public RequestBackgroundLocationPermission(PermissionBuilder permissionBuilder) {
        super(permissionBuilder);
    }

    @Override // com.slzhibo.library.utils.permission.request.ChainTask
    public void request() {
        PermissionBuilder permissionBuilder = this.pb;
        if (permissionBuilder.requireBackgroundLocationPermission) {
            boolean isGranted = PermissionX.isGranted(permissionBuilder.activity, Permission.ACCESS_FINE_LOCATION);
            boolean isGranted2 = PermissionX.isGranted(this.pb.activity, Permission.ACCESS_COARSE_LOCATION);
            if (isGranted || isGranted2) {
                PermissionBuilder permissionBuilder2 = this.pb;
                if (permissionBuilder2.explainReasonCallback == null && permissionBuilder2.explainReasonCallbackWithBeforeParam == null) {
                    requestAgain(null);
                    return;
                }
                ArrayList arrayList = new ArrayList();
                arrayList.add(ACCESS_BACKGROUND_LOCATION);
                PermissionBuilder permissionBuilder3 = this.pb;
                ExplainReasonCallbackWithBeforeParam explainReasonCallbackWithBeforeParam = permissionBuilder3.explainReasonCallbackWithBeforeParam;
                if (explainReasonCallbackWithBeforeParam != null) {
                    explainReasonCallbackWithBeforeParam.onExplainReason(this.explainReasonScope, arrayList, true);
                    return;
                } else {
                    permissionBuilder3.explainReasonCallback.onExplainReason(this.explainReasonScope, arrayList);
                    return;
                }
            }
        }
        finish();
    }

    @Override // com.slzhibo.library.utils.permission.request.ChainTask
    public void requestAgain(List<String> list) {
        this.pb.requestAccessBackgroundLocationNow(this);
    }
}
