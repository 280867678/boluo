package com.slzhibo.library.ui.activity.mylive;

import android.content.Intent;
import android.os.Bundle;
import android.support.v4.content.ContextCompat;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.base.BaseActivity;
import com.slzhibo.library.model.AppealInfoEntity;
import com.slzhibo.library.ui.activity.mylive.AppealDetailActivity;
import com.slzhibo.library.ui.adapter.AppealHistoryAdapter;
import com.slzhibo.library.ui.view.dialog.base.BaseDialogBuilder;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.GlideUtils;
import e.t.a.h.e.l;
import e.t.a.h.f.g.e;
import e.t.a.i.i;

/* loaded from: classes2.dex */
public class AppealDetailActivity extends BaseActivity<l> implements e {
    public String n;
    public ImageView[] o = new ImageView[3];
    public TextView p;
    public int q;

    @Override // com.slzhibo.library.base.BaseActivity
    public int B() {
        return R$layout.fq_activity_appeal_detail;
    }

    @Override // e.t.a.h.f.g.e
    public void L() {
        j(R$string.fq_hd_cancel_appeal_failure);
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public View Q() {
        return findViewById(R$id.fl_content_view);
    }

    @Override // e.t.a.h.f.g.e
    public void X() {
        j(R$string.fq_hd_cancel_appeal_success);
        finish();
    }

    public /* synthetic */ void a(View view) {
        BaseDialogBuilder baseDialogBuilder = new BaseDialogBuilder();
        baseDialogBuilder.c(R$string.fq_hd_cancel_appeal);
        baseDialogBuilder.a(R$string.fq_hd_cancel_appeal_content);
        baseDialogBuilder.b(R$string.fq_hd_sure_submit);
        baseDialogBuilder.a(new View.OnClickListener() { // from class: e.t.a.h.a.c.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                AppealDetailActivity.this.b(view2);
            }
        });
        baseDialogBuilder.a().show(getSupportFragmentManager());
    }

    @Override // e.t.a.h.f.g.e
    public void b(int i2, String str) {
    }

    public /* synthetic */ void b(View view) {
        ((l) this.f3101d).a(this.n);
    }

    public final void h0() {
        ((l) this.f3101d).a(this.f3103f, this.n, true);
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void initView(Bundle bundle) {
        Intent intent = getIntent();
        this.n = intent.getStringExtra(ConstantUtils.RESULT_ID);
        this.q = intent.getIntExtra(ConstantUtils.RESULT_FLAG, 0);
        if (k(this.q)) {
            a(R$string.fq_hd_appeal_detail, R$string.fq_hd_cancel_appeal, new View.OnClickListener() { // from class: e.t.a.h.a.c.b
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    AppealDetailActivity.this.a(view);
                }
            });
        } else {
            i(R$string.fq_hd_appeal_detail);
        }
        findViewById(R$id.et_appeal_content).setVisibility(8);
        findViewById(R$id.tv_current_max_length).setVisibility(8);
        findViewById(R$id.tv_appeal_tip).setVisibility(8);
        findViewById(R$id.tv_submit_appeal).setVisibility(8);
        this.p = (TextView) findViewById(R$id.tv_placeholder_tip);
        this.p.setVisibility(0);
        this.o[0] = (ImageView) findViewById(R$id.iv_appeal_img0);
        this.o[0].setImageResource(R$drawable.fq_hd_ic_no_img_placeholder);
        this.o[1] = (ImageView) findViewById(R$id.iv_appeal_img1);
        this.o[2] = (ImageView) findViewById(R$id.iv_appeal_img2);
        h0();
    }

    public final String j(String str) {
        if ("1".equals(str)) {
            return getString(R$string.fq_hd_gift_lottery);
        }
        return getString(R$string.fq_hd_gift_lottery);
    }

    public final boolean k(int i2) {
        return i2 == 1 || i2 == 2;
    }

    public final boolean b(AppealInfoEntity appealInfoEntity) {
        return (appealInfoEntity.getImage1() != null && !appealInfoEntity.getImage1().isEmpty()) || (appealInfoEntity.getImage2() != null && !appealInfoEntity.getImage2().isEmpty()) || (appealInfoEntity.getImage3() != null && !appealInfoEntity.getImage3().isEmpty());
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public l z() {
        return new l(this.f3100c, this);
    }

    @Override // e.t.a.h.f.g.e
    public void a(AppealInfoEntity appealInfoEntity) {
        ((TextView) findViewById(R$id.tv_prize_name)).setText(appealInfoEntity.getPrizeName());
        ((TextView) findViewById(R$id.tv_live_name)).setText(appealInfoEntity.getLiveId());
        ((TextView) findViewById(R$id.tv_winning_time)).setText(i.c(appealInfoEntity.getWinningTime(), "yyyy-MM-dd HH:mm"));
        ((TextView) findViewById(R$id.tv_live_draw_type)).setText(j(appealInfoEntity.getLiveDrawType()));
        ((TextView) findViewById(R$id.tv_user_name)).setText(getString(R$string.fq_hd_name_id, new Object[]{appealInfoEntity.getAnchorName(), appealInfoEntity.getAnchorOpenId()}));
        TextView textView = (TextView) findViewById(R$id.tv_appeal_status);
        textView.setText(AppealHistoryAdapter.a(this.f3100c, appealInfoEntity.getAppealStatus()));
        textView.setTextColor(ContextCompat.getColor(this.f3100c, AppealHistoryAdapter.a(appealInfoEntity.getAppealStatus())));
        ((TextView) findViewById(R$id.tv_appeal_desc)).setText(appealInfoEntity.getAppealDesc());
        if (b(appealInfoEntity)) {
            this.p.setVisibility(8);
        }
        if (appealInfoEntity.getImage1() != null && !appealInfoEntity.getImage1().isEmpty()) {
            GlideUtils.loadRoundCornersImage(this.f3100c, (ImageView) findViewById(R$id.iv_appeal_img0), appealInfoEntity.getImage1(), 4);
        }
        if (appealInfoEntity.getImage2() != null && !appealInfoEntity.getImage2().isEmpty()) {
            GlideUtils.loadRoundCornersImage(this.f3100c, (ImageView) findViewById(R$id.iv_appeal_img1), appealInfoEntity.getImage2(), 4);
        }
        if (appealInfoEntity.getImage3() != null && !appealInfoEntity.getImage3().isEmpty()) {
            GlideUtils.loadRoundCornersImage(this.f3100c, (ImageView) findViewById(R$id.iv_appeal_img2), appealInfoEntity.getImage3(), 4);
        }
    }
}
