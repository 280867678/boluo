package com.slzhibo.library.ui.activity.mylive;

import android.content.Context;
import android.os.Bundle;
import android.support.v4.content.ContextCompat;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.slzhibo.library.R$color;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.base.BaseActivity;
import com.slzhibo.library.model.AnchorEntity;
import com.slzhibo.library.ui.activity.mylive.AnchorGradeActivity;
import com.slzhibo.library.ui.view.custom.AnchorGradeView;
import com.slzhibo.library.ui.view.widget.StateView;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.NumberUtils;
import e.t.a.h.e.j;
import e.t.a.h.f.g.c;

/* loaded from: classes2.dex */
public class AnchorGradeActivity extends BaseActivity<j> implements c {
    public TextView n;
    public TextView o;
    public TextView p;
    public TextView q;
    public ImageView r;
    public AnchorGradeView s;
    public AnchorGradeView t;

    @Override // com.slzhibo.library.base.BaseActivity
    public int B() {
        return R$layout.fq_activity_anchor_grade;
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void G() {
        super.G();
        this.f3103f.setOnRetryClickListener(new StateView.e() { // from class: e.t.a.h.a.c.a
            @Override // com.slzhibo.library.ui.view.widget.StateView.e
            public final void a() {
                AnchorGradeActivity.this.h0();
            }
        });
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public View Q() {
        return findViewById(R$id.fl_content_view);
    }

    @Override // e.t.a.h.f.g.c
    public void b(AnchorEntity anchorEntity) {
        if (anchorEntity != null) {
            Context context = this.f3100c;
            GlideUtils.loadAvatar(context, this.r, anchorEntity.avatar, 6, ContextCompat.getColor(context, R$color.fq_colorWhite));
            this.n.setText(anchorEntity.nickname);
            this.o.setText(e(anchorEntity));
            this.p.setText(d(anchorEntity));
            this.q.setText(f(anchorEntity));
            if (AppUtils.isMaxGradeForAnchor(anchorEntity.expGrade)) {
                this.t.setVisibility(4);
                this.s.a(j(String.valueOf(30)));
            } else {
                this.t.setVisibility(0);
                this.s.a(j(anchorEntity.expGrade));
            }
            this.t.a(k(anchorEntity.expGrade));
        }
    }

    public final String d(AnchorEntity anchorEntity) {
        return AppUtils.isMaxGradeForAnchor(anchorEntity.expGrade) ? getString(R$string.fq_my_live_grade_current_exp, new Object[]{String.valueOf(30), AppUtils.formatExp(anchorEntity.exp)}) : getString(R$string.fq_my_live_grade_current_exp, new Object[]{AppUtils.formatExpGrade(anchorEntity.expGrade), AppUtils.formatExp(anchorEntity.exp)});
    }

    public final String e(AnchorEntity anchorEntity) {
        if (AppUtils.isMaxGradeForAnchor(anchorEntity.expGrade)) {
            return getString(R$string.fq_my_live_grade_current_next_exp_tips, new Object[]{String.valueOf(anchorEntity.exp)});
        }
        int string2int = NumberUtils.string2int(anchorEntity.nextGradeExp, 0) - NumberUtils.string2int(anchorEntity.exp, 0);
        if (string2int < 0) {
            string2int = Math.abs(string2int);
        }
        return getString(R$string.fq_my_live_grade_next_exp_tips, new Object[]{String.valueOf(string2int), String.valueOf(k(anchorEntity.expGrade))});
    }

    public final String f(AnchorEntity anchorEntity) {
        if (AppUtils.isMaxGradeForAnchor(anchorEntity.expGrade)) {
            return "";
        }
        return getString(R$string.fq_my_live_grade_current_exp, new Object[]{String.valueOf(k(anchorEntity.expGrade)), AppUtils.formatExp(anchorEntity.nextGradeExp)});
    }

    public /* synthetic */ void h0() {
        ((j) this.f3101d).a(this.f3103f, true);
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void initView(Bundle bundle) {
        i(R$string.fq_my_live_anchor_grade);
        this.n = (TextView) findViewById(R$id.tv_nick_name);
        this.o = (TextView) findViewById(R$id.tv_experience);
        this.p = (TextView) findViewById(R$id.tv_current_lv);
        this.q = (TextView) findViewById(R$id.tv_next_lv);
        this.r = (ImageView) findViewById(R$id.iv_avatar);
        this.s = (AnchorGradeView) findViewById(R$id.current_grade_view);
        this.t = (AnchorGradeView) findViewById(R$id.next_grade_view);
        ((j) this.f3101d).a(this.f3103f, true);
    }

    public final int j(String str) {
        return NumberUtils.string2int(AppUtils.formatExpGrade(str), 1);
    }

    public final int k(String str) {
        int j = j(str) + 1;
        if (j > 30) {
            return 30;
        }
        return j;
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public j z() {
        return new j(this.f3100c, this);
    }
}
