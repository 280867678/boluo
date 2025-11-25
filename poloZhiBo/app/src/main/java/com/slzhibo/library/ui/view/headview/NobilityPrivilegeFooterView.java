package com.slzhibo.library.ui.view.headview;

import android.content.Context;
import android.support.annotation.Nullable;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import com.slzhibo.library.R$layout;

/* loaded from: classes2.dex */
public class NobilityPrivilegeFooterView extends LinearLayout {
    public NobilityPrivilegeFooterView(Context context) {
        super(context);
        initView(context);
    }

    public NobilityPrivilegeFooterView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        initView(context);
    }

    private void initView(Context context) {
        LinearLayout.inflate(context, R$layout.fq_layout_footer_view_nobility_privilege, this);
    }
}
