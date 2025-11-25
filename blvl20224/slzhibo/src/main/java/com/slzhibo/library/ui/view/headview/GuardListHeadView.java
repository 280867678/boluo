package com.slzhibo.library.ui.view.headview;

import android.content.Context;
import android.support.annotation.Nullable;
import android.support.v4.content.ContextCompat;
import android.util.AttributeSet;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.slzhibo.library.R$color;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.model.AnchorEntity;
import com.slzhibo.library.ui.view.custom.UserGradeView;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.NumberUtils;
import java.util.List;

/* loaded from: classes2.dex */
public class GuardListHeadView extends LinearLayout {

    /* renamed from: b  reason: collision with root package name */
    public Context f4731b;

    /* renamed from: c  reason: collision with root package name */
    public ImageView f4732c;

    /* renamed from: d  reason: collision with root package name */
    public ImageView f4733d;

    /* renamed from: e  reason: collision with root package name */
    public TextView f4734e;

    /* renamed from: f  reason: collision with root package name */
    public TextView f4735f;

    /* renamed from: g  reason: collision with root package name */
    public UserGradeView f4736g;

    public GuardListHeadView(Context context) {
        super(context);
        a(context);
    }

    public final void a(Context context) {
        this.f4731b = context;
        LinearLayout.inflate(context, R$layout.fq_layout_head_view_guard_list, this);
        this.f4732c = (ImageView) findViewById(R$id.iv_avatar);
        this.f4734e = (TextView) findViewById(R$id.tv_name);
        this.f4735f = (TextView) findViewById(R$id.tv_money);
        this.f4733d = (ImageView) findViewById(R$id.iv_gender);
        this.f4736g = (UserGradeView) findViewById(R$id.user_grade);
    }

    public GuardListHeadView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        a(context);
    }

    public void a(List<AnchorEntity> list) {
        if (list != null && list.size() > 0) {
            AnchorEntity anchorEntity = list.get(0);
            if (NumberUtils.string2int(anchorEntity.contribution, 0) == 0) {
                this.f4734e.setTextColor(ContextCompat.getColor(this.f4731b, R$color.fq_text_gray));
                this.f4734e.setText(R$string.fq_text_list_empty_waiting);
                this.f4732c.setImageResource(R$drawable.fq_ic_guard_sofa);
                this.f4735f.setText("");
                this.f4733d.setVisibility(4);
                this.f4736g.setVisibility(4);
                return;
            }
            this.f4733d.setVisibility(0);
            this.f4736g.setVisibility(0);
            this.f4734e.setTextColor(ContextCompat.getColor(this.f4731b, R$color.fq_text_black));
            GlideUtils.loadAvatar(this.f4731b, this.f4732c, anchorEntity.avatar, R$drawable.fq_ic_placeholder_avatar);
            this.f4734e.setText(anchorEntity.nickname);
            this.f4733d.setImageResource(AppUtils.getGenderRes(anchorEntity.sex));
            this.f4735f.setText(this.f4731b.getString(R$string.fq_sl_money_reward, anchorEntity.contribution));
            this.f4736g.a(anchorEntity.expGrade);
        }
    }
}
