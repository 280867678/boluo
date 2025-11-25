package com.slzhibo.library.utils.permission.request;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.List;

/* loaded from: classes12.dex */
public abstract class RationaleDialog extends Dialog {
    @Nullable
    public abstract View getNegativeButton();

    @NonNull
    public abstract List<String> getPermissionsToRequest();

    @NonNull
    public abstract View getPositiveButton();

    public RationaleDialog(@NonNull Context context) {
        super(context);
    }

    public RationaleDialog(@NonNull Context context, int i) {
        super(context, i);
    }

    protected RationaleDialog(@NonNull Context context, boolean z, @Nullable OnCancelListener onCancelListener) {
        super(context, z, onCancelListener);
    }
}
