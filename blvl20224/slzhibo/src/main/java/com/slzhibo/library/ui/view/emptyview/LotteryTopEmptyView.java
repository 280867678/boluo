package com.slzhibo.library.ui.view.emptyview;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;

/* loaded from: classes2.dex */
public class LotteryTopEmptyView extends LinearLayout {

    /* renamed from: b  reason: collision with root package name */
    public int f4693b;

    /* renamed from: c  reason: collision with root package name */
    public Context f4694c;

    public LotteryTopEmptyView(Context context) {
        this(context, null, 43);
    }

    private String getEmptyText() {
        int i2 = this.f4693b;
        if (i2 == 43) {
            return this.f4694c.getString(R$string.fq_lottery_anchor_top_empty_tips);
        }
        if (i2 != 44) {
            return this.f4694c.getString(R$string.fq_text_list_empty);
        }
        return this.f4694c.getString(R$string.fq_lottery_user_top_empty_tips);
    }

    public final void a() {
        LinearLayout.inflate(getContext(), R$layout.fq_layout_empty_view_lottery_top, this);
        TextView textView = (TextView) findViewById(R$id.tv_empty_btn);
        ImageView imageView = (ImageView) findViewById(R$id.iv_empty_img);
        ((TextView) findViewById(R$id.tv_empty_tips)).setText(getEmptyText());
        textView.setText(this.f4693b == 43 ? R$string.fq_lottery_goto : R$string.fq_lottery_me_try);
        imageView.setImageResource(this.f4693b == 43 ? R$drawable.fq_ic_empty_lottery_top_anchor : R$drawable.fq_ic_empty_lottery_top_user);
    }

    public void setOnEventListener(OnClickListener onClickListener) {
        findViewById(R$id.tv_empty_btn).setOnClickListener(onClickListener);
    }

    public LotteryTopEmptyView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 43);
    }

    public LotteryTopEmptyView(Context context, int i2) {
        this(context, null, i2);
    }

    public LotteryTopEmptyView(Context context, AttributeSet attributeSet, int i2) {
        this(context, attributeSet, 0, i2);
    }

    public LotteryTopEmptyView(Context context, AttributeSet attributeSet, int i2, int i3) {
        super(context, attributeSet, i2);
        this.f4694c = context;
        this.f4693b = i3;
        a();
    }
}
