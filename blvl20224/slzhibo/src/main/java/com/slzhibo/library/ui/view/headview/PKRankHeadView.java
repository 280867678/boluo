package com.slzhibo.library.ui.view.headview;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.model.AnchorEntity;
import com.slzhibo.library.ui.view.custom.UserGradeView;
import com.slzhibo.library.ui.view.headview.PKRankHeadView;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.NumberUtils;
import com.slzhibo.library.utils.UserInfoManager;
import e.t.a.h.d.m;
import e.t.a.i.b0;
import java.util.List;

/* loaded from: classes2.dex */
public class PKRankHeadView extends LinearLayout {
    public TextView A;
    public ImageView B;
    public ImageView C;
    public ImageView D;
    public UserGradeView E;
    public FrameLayout F;
    public LinearLayout G;
    public TextView H;
    public List<AnchorEntity> I;
    public m J;

    /* renamed from: b  reason: collision with root package name */
    public ImageView f4806b;

    /* renamed from: c  reason: collision with root package name */
    public TextView f4807c;

    /* renamed from: d  reason: collision with root package name */
    public LinearLayout f4808d;

    /* renamed from: e  reason: collision with root package name */
    public TextView f4809e;

    /* renamed from: f  reason: collision with root package name */
    public ImageView f4810f;

    /* renamed from: g  reason: collision with root package name */
    public ImageView f4811g;

    /* renamed from: h  reason: collision with root package name */
    public ImageView f4812h;

    /* renamed from: i  reason: collision with root package name */
    public UserGradeView f4813i;
    public FrameLayout j;
    public LinearLayout k;
    public TextView l;
    public ImageView m;
    public TextView n;
    public LinearLayout o;
    public TextView p;
    public ImageView q;
    public ImageView r;
    public ImageView s;
    public UserGradeView t;
    public FrameLayout u;
    public LinearLayout v;
    public TextView w;
    public ImageView x;
    public TextView y;
    public LinearLayout z;

    public PKRankHeadView(Context context) {
        super(context);
        a(context);
    }

    public final void a(Context context) {
        LinearLayout.inflate(context, R$layout.fq_layout_head_view_pk_rank, this);
        this.f4806b = (ImageView) findViewById(R$id.iv_avatar_1);
        this.f4807c = (TextView) findViewById(R$id.tv_nick_name_1);
        this.f4808d = (LinearLayout) findViewById(R$id.ll_mystery_bg_1);
        this.f4809e = (TextView) findViewById(R$id.tv_mystery_me_1);
        this.f4810f = (ImageView) findViewById(R$id.iv_gender_1);
        this.f4813i = (UserGradeView) findViewById(R$id.grade_view_1);
        this.f4811g = (ImageView) findViewById(R$id.iv_badge_1);
        this.f4812h = (ImageView) findViewById(R$id.iv_guard_1);
        this.j = (FrameLayout) findViewById(R$id.fl_sex_grade_bg_1);
        this.k = (LinearLayout) findViewById(R$id.ll_grade_bg_1);
        this.l = (TextView) findViewById(R$id.tv_contribution_1);
        this.m = (ImageView) findViewById(R$id.iv_avatar_2);
        this.n = (TextView) findViewById(R$id.tv_nick_name_2);
        this.o = (LinearLayout) findViewById(R$id.ll_mystery_bg_2);
        this.p = (TextView) findViewById(R$id.tv_mystery_me_2);
        this.q = (ImageView) findViewById(R$id.iv_gender_2);
        this.t = (UserGradeView) findViewById(R$id.grade_view_2);
        this.r = (ImageView) findViewById(R$id.iv_badge_2);
        this.s = (ImageView) findViewById(R$id.iv_guard_2);
        this.u = (FrameLayout) findViewById(R$id.fl_sex_grade_bg_2);
        this.v = (LinearLayout) findViewById(R$id.ll_grade_bg_2);
        this.w = (TextView) findViewById(R$id.tv_contribution_2);
        this.x = (ImageView) findViewById(R$id.iv_avatar_3);
        this.y = (TextView) findViewById(R$id.tv_nick_name_3);
        this.z = (LinearLayout) findViewById(R$id.ll_mystery_bg_3);
        this.A = (TextView) findViewById(R$id.tv_mystery_me_3);
        this.B = (ImageView) findViewById(R$id.iv_gender_3);
        this.E = (UserGradeView) findViewById(R$id.grade_view_3);
        this.C = (ImageView) findViewById(R$id.iv_badge_3);
        this.D = (ImageView) findViewById(R$id.iv_guard_3);
        this.F = (FrameLayout) findViewById(R$id.fl_sex_grade_bg_3);
        this.G = (LinearLayout) findViewById(R$id.ll_grade_bg_3);
        this.H = (TextView) findViewById(R$id.tv_contribution_3);
        this.f4806b.setOnClickListener(new OnClickListener() { // from class: e.t.a.h.f.e.j
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PKRankHeadView.this.a(view);
            }
        });
        this.m.setOnClickListener(new OnClickListener() { // from class: e.t.a.h.f.e.k
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PKRankHeadView.this.b(view);
            }
        });
        this.x.setOnClickListener(new OnClickListener() { // from class: e.t.a.h.f.e.l
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PKRankHeadView.this.c(view);
            }
        });
    }

    public /* synthetic */ void b(View view) {
        m mVar;
        List<AnchorEntity> list = this.I;
        if (list != null && list.size() >= 2 && (mVar = this.J) != null) {
            mVar.a(this.I.get(1));
        }
    }

    public /* synthetic */ void c(View view) {
        m mVar;
        List<AnchorEntity> list = this.I;
        if (list != null && list.size() >= 3 && (mVar = this.J) != null) {
            mVar.a(this.I.get(2));
        }
    }

    public m getOnUserCardCallback() {
        return this.J;
    }

    public void setOnUserCardCallback(m mVar) {
        this.J = mVar;
    }

    public PKRankHeadView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a(context);
    }

    public /* synthetic */ void a(View view) {
        m mVar;
        List<AnchorEntity> list = this.I;
        if (list != null && list.size() >= 1 && (mVar = this.J) != null) {
            mVar.a(this.I.get(0));
        }
    }

    public void a(List<AnchorEntity> list) {
        this.I = list;
        if (list == null || list.isEmpty()) {
            a(this.f4806b, this.f4807c, this.f4808d, this.f4809e, this.f4810f, this.f4811g, this.f4813i, this.j, this.k, this.l, this.f4812h, null);
            a(this.m, this.n, this.o, this.p, this.q, this.r, this.t, this.u, this.v, this.w, this.s, null);
            a(this.x, this.y, this.z, this.A, this.B, this.C, this.E, this.F, this.G, this.H, this.D, null);
        } else if (list.size() >= 3) {
            a(this.f4806b, this.f4807c, this.f4808d, this.f4809e, this.f4810f, this.f4811g, this.f4813i, this.j, this.k, this.l, this.f4812h, list.get(0));
            a(this.m, this.n, this.o, this.p, this.q, this.r, this.t, this.u, this.v, this.w, this.s, list.get(1));
            a(this.x, this.y, this.z, this.A, this.B, this.C, this.E, this.F, this.G, this.H, this.D, list.get(2));
        } else if (list.size() >= 2) {
            a(this.f4806b, this.f4807c, this.f4808d, this.f4809e, this.f4810f, this.f4811g, this.f4813i, this.j, this.k, this.l, this.f4812h, list.get(0));
            a(this.m, this.n, this.o, this.p, this.q, this.r, this.t, this.u, this.v, this.w, this.s, list.get(1));
            a(this.x, this.y, this.z, this.A, this.B, this.C, this.E, this.F, this.G, this.H, this.D, null);
        } else {
            a(this.f4806b, this.f4807c, this.f4808d, this.f4809e, this.f4810f, this.f4811g, this.f4813i, this.j, this.k, this.l, this.f4812h, list.get(0));
            a(this.m, this.n, this.o, this.p, this.q, this.r, this.t, this.u, this.v, this.w, this.s, null);
            a(this.x, this.y, this.z, this.A, this.B, this.C, this.E, this.F, this.G, this.H, this.D, null);
        }
    }

    public final void a(ImageView imageView, TextView textView, LinearLayout linearLayout, TextView textView2, ImageView imageView2, ImageView imageView3, UserGradeView userGradeView, FrameLayout frameLayout, LinearLayout linearLayout2, TextView textView3, ImageView imageView4, AnchorEntity anchorEntity) {
        if (anchorEntity == null) {
            imageView.setImageResource(R$drawable.fq_ic_pk_rank_sofa);
            textView.setText("-");
            frameLayout.setVisibility(4);
            textView3.setVisibility(4);
            return;
        }
        frameLayout.setVisibility(0);
        textView3.setVisibility(0);
        int i2 = 8;
        if (anchorEntity.isRankHideBoolean()) {
            linearLayout2.setVisibility(8);
            linearLayout.setVisibility(0);
            imageView.setImageResource(R$drawable.fq_ic_nobility_top_stealth);
            if (TextUtils.equals(anchorEntity.userId, UserInfoManager.getInstance().getUserId())) {
                i2 = 0;
            }
            textView2.setVisibility(i2);
            textView.setText(R$string.fq_mystery_man);
            textView3.setText(getContext().getString(R$string.fq_sl_money_reward, anchorEntity.fp));
            return;
        }
        linearLayout2.setVisibility(0);
        linearLayout.setVisibility(8);
        textView.setText(b0.a(anchorEntity.name, 7));
        GlideUtils.loadAvatar(getContext(), imageView, anchorEntity.avatar);
        userGradeView.a(anchorEntity.expGrade);
        imageView2.setImageResource(AppUtils.getGenderRes(anchorEntity.sex));
        imageView3.setVisibility(AppUtils.isNobilityUser(anchorEntity.nobilityType) ? 0 : 8);
        imageView3.setImageResource(AppUtils.getNobilityBadgeMsgDrawableRes(anchorEntity.nobilityType));
        if (AppUtils.isGuardUser(NumberUtils.string2int(anchorEntity.guardType))) {
            i2 = 0;
        }
        imageView4.setVisibility(i2);
        imageView4.setImageResource(AppUtils.isYearGuard(anchorEntity.guardType) ? R$drawable.fq_ic_live_msg_year_guard_big : R$drawable.fq_ic_live_msg_mouth_guard_big);
        textView3.setText(getContext().getString(R$string.fq_sl_money_reward, anchorEntity.fp));
    }
}
