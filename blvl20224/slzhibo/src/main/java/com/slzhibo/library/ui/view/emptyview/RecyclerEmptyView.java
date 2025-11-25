package com.slzhibo.library.ui.view.emptyview;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;

/* loaded from: classes2.dex */
public class RecyclerEmptyView extends LinearLayout {
    public int emptyType;
    public Context mContext;
    public TextView tvTextTips;

    public RecyclerEmptyView(Context context) {
        this(context, null, 0);
    }

    private String getEmptyText() {
        int i2 = this.emptyType;
        if (i2 == 30) {
            this.tvTextTips.setVisibility(8);
            return this.mContext.getString(R$string.fq_text_empty_tips_anchor);
        } else if (i2 != 31) {
            this.tvTextTips.setVisibility(0);
            return this.mContext.getString(R$string.fq_text_list_empty);
        } else {
            this.tvTextTips.setVisibility(8);
            return this.mContext.getString(R$string.fq_text_empty_tips_live);
        }
    }

    private void initView() {
        LinearLayout.inflate(getContext(), R$layout.fq_layout_empty_view, this);
        this.tvTextTips = (TextView) findViewById(R$id.tv_text_tips);
        ((TextView) findViewById(R$id.tv_empty_text)).setText(getEmptyText());
    }

    public RecyclerEmptyView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0);
    }

    public RecyclerEmptyView(Context context, int i2) {
        this(context, null, i2);
    }

    public RecyclerEmptyView(Context context, AttributeSet attributeSet, int i2) {
        this(context, attributeSet, 0, i2);
    }

    public RecyclerEmptyView(Context context, AttributeSet attributeSet, int i2, int i3) {
        super(context, attributeSet, i2);
        this.mContext = context;
        this.emptyType = i3;
        initView();
    }
}
