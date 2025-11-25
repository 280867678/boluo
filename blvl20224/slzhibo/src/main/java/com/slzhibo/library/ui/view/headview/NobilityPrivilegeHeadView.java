package com.slzhibo.library.ui.view.headview;

import android.content.Context;
import android.content.Intent;
import android.util.AttributeSet;
import android.view.View;
import android.widget.CheckBox;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.model.MyNobilityEntity;
import com.slzhibo.library.ui.activity.noble.NobleHiddenInRankListActivity;
import com.slzhibo.library.ui.activity.noble.NobleRecommendActivity;
import com.slzhibo.library.ui.view.headview.NobilityPrivilegeHeadView;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.NumberUtils;
import com.slzhibo.library.utils.UserInfoManager;
import e.t.a.i.i;

/* loaded from: classes2.dex */
public class NobilityPrivilegeHeadView extends RelativeLayout {

    /* renamed from: b  reason: collision with root package name */
    public ImageView f4797b;

    /* renamed from: c  reason: collision with root package name */
    public ImageView f4798c;

    /* renamed from: d  reason: collision with root package name */
    public ImageView f4799d;

    /* renamed from: e  reason: collision with root package name */
    public TextView f4800e;

    /* renamed from: f  reason: collision with root package name */
    public TextView f4801f;

    /* renamed from: g  reason: collision with root package name */
    public TextView f4802g;

    /* renamed from: h  reason: collision with root package name */
    public TextView f4803h;

    /* renamed from: i  reason: collision with root package name */
    public FrameLayout f4804i;
    public CheckBox j;
    public View k;
    public View l;
    public LinearLayout m;
    public LinearLayout n;
    public LinearLayout o;
    public LinearLayout p;
    public Context q;
    public String r;
    public String s;
    public boolean t;
    public a u;

    /* loaded from: classes2.dex */
    public interface a {
        void a(boolean z);
    }

    public NobilityPrivilegeHeadView(Context context) {
        this(context, null);
    }

    public final void a() {
        this.n.setOnClickListener(new OnClickListener() { // from class: e.t.a.h.f.e.i
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                NobilityPrivilegeHeadView.this.a(view);
            }
        });
        this.o.setOnClickListener(new OnClickListener() { // from class: e.t.a.h.f.e.h
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                NobilityPrivilegeHeadView.this.b(view);
            }
        });
        this.j.setOnClickListener(new OnClickListener() { // from class: e.t.a.h.f.e.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                NobilityPrivilegeHeadView.this.c(view);
            }
        });
    }

    public final void b() {
        RelativeLayout.inflate(getContext(), R$layout.fq_layout_head_view_nobility_privilege, this);
        this.f4797b = (ImageView) findViewById(R$id.iv_top_bg);
        this.f4798c = (ImageView) findViewById(R$id.iv_top_badge);
        this.f4799d = (ImageView) findViewById(R$id.iv_avatar);
        this.f4800e = (TextView) findViewById(R$id.tv_badge_name);
        this.f4801f = (TextView) findViewById(R$id.tv_nick_name);
        this.f4802g = (TextView) findViewById(R$id.tv_end_time);
        this.f4804i = (FrameLayout) findViewById(R$id.fl_avatar_bg);
        this.f4803h = (TextView) findViewById(R$id.tv_lave);
        this.k = findViewById(R$id.v_divider_2);
        this.l = findViewById(R$id.v_divider_3);
        this.m = (LinearLayout) findViewById(R$id.ll_tips_bg_1);
        this.n = (LinearLayout) findViewById(R$id.ll_noble_rank_hidden);
        this.o = (LinearLayout) findViewById(R$id.ll_noble_recommend);
        this.p = (LinearLayout) findViewById(R$id.ll_setting_bg);
        this.j = (CheckBox) findViewById(R$id.cb_box);
        findViewById(R$id.tv_renewal_fee).setOnClickListener(new OnClickListener() { // from class: e.t.a.h.f.e.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                NobilityPrivilegeHeadView.this.d(view);
            }
        });
        a();
    }

    public /* synthetic */ void c(View view) {
        a aVar = this.u;
        if (aVar != null) {
            aVar.a(this.j.isChecked());
        }
    }

    public /* synthetic */ void d(View view) {
        AppUtils.toNobilityOpenActivity(this.q, null);
    }

    public a getOnEnterHideListener() {
        return this.u;
    }

    public void setOnEnterHideListener(a aVar) {
        this.u = aVar;
    }

    public NobilityPrivilegeHeadView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.q = context;
        b();
    }

    public void d() {
        this.j.toggle();
    }

    public boolean c() {
        return this.j.isChecked();
    }

    public /* synthetic */ void a(View view) {
        Intent intent = new Intent(this.q, NobleHiddenInRankListActivity.class);
        intent.putExtra(ConstantUtils.RESULT_FLAG, this.t);
        this.q.startActivity(intent);
    }

    public void a(MyNobilityEntity myNobilityEntity) {
        this.t = myNobilityEntity.isRankHideBoolean();
        this.r = myNobilityEntity.recommendNumber;
        this.s = myNobilityEntity.endTime;
        int string2int = NumberUtils.string2int(myNobilityEntity.nobilityType);
        this.f4797b.setImageResource(AppUtils.getNobilityCardBgDrawableRes(string2int));
        this.f4804i.setBackgroundResource(AppUtils.getNobilityAvatarBgDrawableRes(string2int));
        this.f4798c.setImageResource(AppUtils.getNobilityBadgeDrawableRes(string2int));
        this.f4801f.setText(UserInfoManager.getInstance().getUserNickname());
        this.f4800e.setText(AppUtils.getNobilityBadgeName(this.q, string2int));
        this.f4802g.setText(this.q.getString(R$string.fq_nobility_expire_date, a(myNobilityEntity.endTime)));
        GlideUtils.loadAvatar(getContext(), this.f4799d, UserInfoManager.getInstance().getAvatar(), R$drawable.fq_ic_placeholder_avatar);
        this.j.setChecked(myNobilityEntity.isEnterHideBoolean());
        this.f4803h.setText(this.q.getString(R$string.fq_nobility_top_live_lave, myNobilityEntity.recommendNumber));
        if (string2int == 1 || string2int == 2 || string2int == 3 || string2int == 4) {
            this.p.setVisibility(8);
            return;
        }
        this.p.setVisibility(0);
        if (string2int == 5) {
            this.m.setVisibility(0);
        } else if (string2int == 6) {
            this.m.setVisibility(0);
            this.n.setVisibility(0);
            this.k.setVisibility(0);
        } else if (string2int == 7) {
            this.m.setVisibility(0);
            this.n.setVisibility(0);
            this.o.setVisibility(0);
            this.k.setVisibility(0);
            this.l.setVisibility(0);
        }
    }

    public /* synthetic */ void b(View view) {
        Intent intent = new Intent(this.q, NobleRecommendActivity.class);
        intent.putExtra("recommend_number", this.r);
        intent.putExtra("recommend_end_time", this.s);
        this.q.startActivity(intent);
    }

    public final String a(String str) {
        return i.c(str, "yyyy-MM-dd");
    }
}
