package com.slzhibo.library.ui.view.headview;

import android.content.Context;
import android.support.annotation.Nullable;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;

/* loaded from: classes3.dex */
public class HJProductListHeadView extends LinearLayout {
    private TextView tvPublicationNum;

    public HJProductListHeadView(Context context) {
        super(context);
        initView(context);
    }

    public HJProductListHeadView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        initView(context);
    }

    private void initView(Context context) {
        LinearLayout.inflate(context, R$layout.fq_layout_head_view_hj_product_list, this);
        this.tvPublicationNum = (TextView) findViewById(R$id.tv_publication_num);
    }

    public void initData(int i) {
        this.tvPublicationNum.setText(getContext().getString(R$string.fq_hj_anchor_publication, String.valueOf(i)));
    }
}
