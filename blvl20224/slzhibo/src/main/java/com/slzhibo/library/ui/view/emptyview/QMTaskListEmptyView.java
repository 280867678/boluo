package com.slzhibo.library.ui.view.emptyview;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.support.v4.content.ContextCompat;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;

/* loaded from: classes2.dex */
public class QMTaskListEmptyView extends FrameLayout {

    /* renamed from: b  reason: collision with root package name */
    public int f4695b;

    public QMTaskListEmptyView(Context context, int i2) {
        this(context, null, i2);
    }

    public final void a() {
        FrameLayout.inflate(getContext(), R$layout.fq_layout_empty_view_qm_task, this);
        LinearLayout linearLayout = (LinearLayout) findViewById(R$id.ll_hd_task_bg);
        TextView textView = (TextView) findViewById(R$id.tv_task_list);
        TextView textView2 = (TextView) findViewById(R$id.tv_empty_add);
        FrameLayout frameLayout = (FrameLayout) findViewById(R$id.fl_btn_bg);
        switch (this.f4695b) {
            case 57:
                linearLayout.setVisibility(0);
                textView.setVisibility(4);
                frameLayout.setBackgroundResource(R$drawable.fq_qm_primary_btn_frame);
                textView2.setText(R$string.fq_qm_add_new_task);
                textView2.setCompoundDrawablesWithIntrinsicBounds(ContextCompat.getDrawable(getContext(), R$drawable.fq_ic_qm_task_add), (Drawable) null, (Drawable) null, (Drawable) null);
                return;
            case 58:
                linearLayout.setVisibility(4);
                textView.setVisibility(0);
                return;
            case 59:
                linearLayout.setVisibility(0);
                textView.setVisibility(4);
                frameLayout.setBackgroundResource(R$drawable.fq_qm_primary_btn_selector);
                textView2.setText(R$string.fq_qm_send_qm_invitation);
                textView2.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
                return;
            default:
                return;
        }
    }

    public void setTaskAddListener(OnClickListener onClickListener) {
        findViewById(R$id.tv_empty_add).setOnClickListener(onClickListener);
    }

    public QMTaskListEmptyView(Context context, AttributeSet attributeSet, int i2) {
        this(context, attributeSet, 0, i2);
    }

    public QMTaskListEmptyView(Context context, AttributeSet attributeSet, int i2, int i3) {
        super(context, attributeSet, i2);
        this.f4695b = i3;
        a();
    }
}
