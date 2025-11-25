package com.slzhibo.library.ui.view.headview;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.support.v4.content.ContextCompat;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.slzhibo.library.R$color;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.model.AnchorEntity;
import com.slzhibo.library.ui.view.custom.AnchorGradeView;
import com.slzhibo.library.ui.view.custom.UserGradeView;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.UserInfoManager;
import e.t.a.h.d.m;
import java.util.List;

/* loaded from: classes2.dex */
public class RankingHeadView extends RelativeLayout implements View.OnClickListener {

    /* renamed from: b  reason: collision with root package name */
    public ImageView f4815b;

    /* renamed from: c  reason: collision with root package name */
    public ImageView f4816c;

    /* renamed from: d  reason: collision with root package name */
    public ImageView f4817d;

    /* renamed from: e  reason: collision with root package name */
    public TextView f4818e;

    /* renamed from: f  reason: collision with root package name */
    public TextView f4819f;

    /* renamed from: g  reason: collision with root package name */
    public UserGradeView f4820g;

    /* renamed from: h  reason: collision with root package name */
    public AnchorGradeView f4821h;

    /* renamed from: i  reason: collision with root package name */
    public ImageView f4822i;
    public ImageView j;
    public LinearLayout k;
    public LinearLayout l;
    public TextView m;
    public RelativeLayout n;
    public List<AnchorEntity> o;
    public m p;

    public RankingHeadView(Context context) {
        this(context, null);
    }

    public final void a() {
        RelativeLayout.inflate(getContext(), R$layout.fq_layout_head_view_ranking, this);
        this.f4815b = (ImageView) findViewById(R$id.iv_avatar);
        this.f4816c = (ImageView) findViewById(R$id.iv_gender_sex);
        this.f4817d = (ImageView) findViewById(R$id.iv_live);
        this.f4818e = (TextView) findViewById(R$id.tv_nick_name);
        this.f4819f = (TextView) findViewById(R$id.tv_num);
        this.f4820g = (UserGradeView) findViewById(R$id.grade_view);
        this.f4821h = (AnchorGradeView) findViewById(R$id.anchor_grade_view);
        this.f4822i = (ImageView) findViewById(R$id.iv_attention);
        this.j = (ImageView) findViewById(R$id.iv_badge);
        this.k = (LinearLayout) findViewById(R$id.ll_mystery_bg);
        this.l = (LinearLayout) findViewById(R$id.ll_grade_bg);
        this.m = (TextView) findViewById(R$id.tv_me);
        this.n = (RelativeLayout) findViewById(R$id.rl_content_bg);
        this.f4815b.setOnClickListener(this);
        this.f4822i.setOnClickListener(this);
    }

    public m getOnUserCardCallback() {
        return this.p;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        m mVar;
        m mVar2;
        if (this.o != null) {
            if (view.getId() == R$id.iv_avatar) {
                if (this.o.size() >= 1 && (mVar2 = this.p) != null) {
                    mVar2.a(this.o.get(0));
                }
            } else if (view.getId() == R$id.iv_attention && this.o.size() >= 1 && (mVar = this.p) != null) {
                mVar.a(view, this.o.get(0));
            }
        }
    }

    public void setOnUserCardCallback(m mVar) {
        this.p = mVar;
    }

    public RankingHeadView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public RankingHeadView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        a();
    }

    public void a(List<AnchorEntity> list, int i2) {
        this.o = list;
        if (list != null && list.size() > 0) {
            int i3 = 0;
            AnchorEntity anchorEntity = list.get(0);
            int i4 = 8;
            if (i2 != 5 || !anchorEntity.isRankHideBoolean()) {
                this.n.setBackground(new ColorDrawable(ContextCompat.getColor(getContext(), R$color.fq_color_transparent)));
                this.l.setVisibility(0);
                this.k.setVisibility(4);
                GlideUtils.loadAvatar(getContext(), this.f4815b, anchorEntity.avatar);
                this.f4822i.setVisibility(i2 == 4 ? 0 : 4);
                this.f4822i.setSelected(anchorEntity.isAttention());
                this.f4818e.setText(anchorEntity.nickname);
                this.f4819f.setText(a(i2, i2 == 4 ? anchorEntity.income : anchorEntity.expend));
                this.j.setVisibility(AppUtils.isNobilityUser(anchorEntity.nobilityType) ? 0 : 8);
                this.j.setImageResource(AppUtils.getNobilityBadgeMsgDrawableRes(anchorEntity.nobilityType));
                this.f4821h.setVisibility(i2 == 4 ? 0 : 8);
                UserGradeView userGradeView = this.f4820g;
                if (i2 != 4) {
                    i4 = 0;
                }
                userGradeView.setVisibility(i4);
                this.f4821h.a(anchorEntity.expGrade);
                this.f4820g.a(anchorEntity.expGrade);
                this.f4816c.setImageResource(AppUtils.getGenderRes(anchorEntity.sex));
                if (i2 == 4) {
                    ImageView imageView = this.f4817d;
                    if (!AppUtils.isLiving(anchorEntity.liveStatus)) {
                        i3 = 4;
                    }
                    imageView.setVisibility(i3);
                    GlideUtils.loadLivingGif(getContext(), this.f4817d);
                    return;
                }
                this.f4817d.setVisibility(4);
                return;
            }
            this.n.setBackground(ContextCompat.getDrawable(getContext(), R$drawable.fq_shape_nobility_stealth_top_bg));
            this.k.setVisibility(0);
            this.f4822i.setVisibility(4);
            this.l.setVisibility(8);
            this.f4815b.setImageResource(R$drawable.fq_ic_nobility_top_stealth);
            TextView textView = this.m;
            if (!TextUtils.equals(anchorEntity.userId, UserInfoManager.getInstance().getUserId())) {
                i3 = 8;
            }
            textView.setVisibility(i3);
            this.f4818e.setText(R$string.fq_mystery_man);
            this.f4817d.setVisibility(4);
            this.f4819f.setText(a(i2, i2 == 4 ? anchorEntity.income : anchorEntity.expend));
        }
    }

    public final String a(int i2, String str) {
        StringBuilder sb = new StringBuilder();
        if (i2 == 4) {
            sb.append(getContext().getString(R$string.fq_sl_money_gain, str));
        } else {
            sb.append(getContext().getString(R$string.fq_sl_money_reward, str));
        }
        return sb.toString();
    }
}
