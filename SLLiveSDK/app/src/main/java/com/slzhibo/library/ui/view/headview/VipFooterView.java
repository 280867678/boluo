package com.slzhibo.library.ui.view.headview;

import android.content.Context;
//import android.support.annotation.Nullable;
import android.util.AttributeSet;
import android.widget.LinearLayout;

import androidx.annotation.Nullable;

import com.slzhibo.library.R;

public class VipFooterView extends LinearLayout {
    public VipFooterView(Context context) {
        super(context);
        initView(context);
    }

    public VipFooterView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        initView(context);
    }

    private void initView(Context context) {
        LinearLayout.inflate(context, R.layout.fq_layout_footer_view_vip, this);
    }
}
