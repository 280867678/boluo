package com.slzhibo.library.ui.activity.mylive;

import android.os.Bundle;
import android.text.Html;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.base.BaseActivity;
import com.slzhibo.library.model.UserEntity;
import com.slzhibo.library.ui.view.widget.StateView;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.NumberUtils;
import e.t.a.h.e.i1;
import e.t.a.h.f.g.a1;
import java.text.NumberFormat;

/* loaded from: classes2.dex */
public class UserGradeActivity extends BaseActivity<i1> implements a1 {
    public ImageView n;
    public ImageView o;
    public TextView p;
    public TextView q;
    public TextView r;
    public TextView s;
    public TextView t;
    public LinearLayout u;
    public ProgressBar v;

    /* loaded from: classes2.dex */
    public class a implements StateView.e {
        public a() {
        }

        @Override // com.slzhibo.library.ui.view.widget.StateView.e
        public void a() {
            ((i1) UserGradeActivity.this.f3101d).a(UserGradeActivity.this.f3103f, true);
        }
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public int B() {
        return R$layout.fq_activity_user_grade;
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void G() {
        super.G();
        this.f3103f.setOnRetryClickListener(new a());
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public View Q() {
        return findViewById(R$id.fl_content_view);
    }

    public final String c(UserEntity userEntity) {
        int string2int = NumberUtils.string2int(userEntity.nextGradeExp, 0) - NumberUtils.string2int(userEntity.exp, 0);
        if (string2int < 0) {
            string2int = Math.abs(string2int);
        }
        return d(userEntity) ? getString(R$string.fq_my_live_grade_current_experience_tips, new Object[]{String.valueOf(userEntity.exp)}) : getString(R$string.fq_my_live_grade_experience_tips, new Object[]{String.valueOf(string2int), String.valueOf(k(userEntity.expGrade))});
    }

    public final boolean d(UserEntity userEntity) {
        return j(userEntity.expGrade) >= 120;
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void initView(Bundle bundle) {
        i(R$string.fq_my_live_user_grade);
        this.n = (ImageView) findViewById(R$id.iv_avatar);
        this.o = (ImageView) findViewById(R$id.iv_grade);
        this.p = (TextView) findViewById(R$id.tv_nick_name);
        this.q = (TextView) findViewById(R$id.tv_grade);
        this.r = (TextView) findViewById(R$id.tv_experience);
        this.s = (TextView) findViewById(R$id.tv_lv);
        this.t = (TextView) findViewById(R$id.tv_percentage);
        this.u = (LinearLayout) findViewById(R$id.rl_grade_bg);
        this.v = (ProgressBar) findViewById(R$id.progressBar);
        ((TextView) findViewById(R$id.tv_send_gift_tips)).setText(getString(R$string.fq_my_live_send_gift_tips, new Object[]{AppUtils.getLiveMoneyUnitStr(this.f3100c)}));
        ((i1) this.f3101d).a(this.f3103f, true);
    }

    public final int j(String str) {
        return NumberUtils.string2int(AppUtils.formatExpGrade(str), 1);
    }

    public final void k(int i2) {
        AppUtils.formatTvNumTypeface(this.f3100c, this.q, "");
        this.q.setText(String.valueOf(i2));
        this.u.setBackgroundResource(AppUtils.getUserGradeBackgroundResource(false, i2));
        this.o.setImageResource(AppUtils.getUserGradeIconResource(false, i2));
    }

    @Override // e.t.a.h.f.g.a1
    public void a(UserEntity userEntity) {
        GlideUtils.loadAvatar(this.f3100c, this.n, userEntity.avatar, R$drawable.fq_ic_placeholder_avatar_white);
        this.p.setText(userEntity.name);
        this.r.setText(Html.fromHtml(c(userEntity)));
        this.s.setText(String.format(getString(R$string.fq_lv), AppUtils.formatExpGrade(userEntity.expGrade)));
        this.v.setMax(NumberUtils.string2int(userEntity.nextGradeExp, 100));
        this.v.setProgress(NumberUtils.string2int(userEntity.exp, 1));
        k(NumberUtils.string2int(AppUtils.formatExpGrade(userEntity.expGrade)));
        if (d(userEntity)) {
            this.t.setText("∞");
            return;
        }
        NumberFormat percentInstance = NumberFormat.getPercentInstance();
        percentInstance.setMinimumFractionDigits(1);
        double string2Double = NumberUtils.string2Double(userEntity.exp) / NumberUtils.string2Double(userEntity.nextGradeExp);
        if (Double.isNaN(string2Double) || Double.isInfinite(string2Double)) {
            this.t.setText("0%");
        } else if (this.v.getProgress() >= this.v.getMax()) {
            this.t.setText("100%");
        } else {
            this.t.setText(percentInstance.format(string2Double));
        }
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public i1 z() {
        return new i1(this.f3100c, this);
    }

    public final int k(String str) {
        int j = j(str) + 1;
        if (j > 120) {
            return 120;
        }
        return j;
    }
}
