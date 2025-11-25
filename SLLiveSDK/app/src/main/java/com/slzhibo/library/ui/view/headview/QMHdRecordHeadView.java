package com.slzhibo.library.ui.view.headview;

import android.content.Context;
//import android.support.annotation.Nullable;
import android.util.AttributeSet;
import android.widget.LinearLayout;

import androidx.annotation.Nullable;

import com.slzhibo.library.R;

public class QMHdRecordHeadView extends LinearLayout {
    public QMHdRecordHeadView(Context context) {
        super(context);
        initView(context);
    }

    public QMHdRecordHeadView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        initView(context);
    }

    private void initView(Context context) {
        LinearLayout.inflate(context, R.layout.fq_layout_head_view_qm_hd_record, this);
    }
}
