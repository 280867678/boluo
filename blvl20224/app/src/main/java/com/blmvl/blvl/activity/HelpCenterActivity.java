package com.blmvl.blvl.activity;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.alibaba.fastjson.JSON;
import com.blmvl.blvl.activity.HelpCenterActivity;
import com.blmvl.blvl.bean.CommonProblemBean;
import e.c.a.e.n0;
import e.c.a.k.b0;
import e.c.a.k.v;
import e.c.a.k.z;
import e.f.a.b.d;
import e.f.a.d.a0;
import e.f.a.d.s;
import java.util.ArrayList;
import java.util.List;
import me.pzyhe.gdlrup.R;

/* loaded from: classes.dex */
public class HelpCenterActivity extends AbsActivity {

    /* renamed from: b  reason: collision with root package name */
    public TextView f310b;

    /* renamed from: c  reason: collision with root package name */
    public TextView f311c;

    /* renamed from: d  reason: collision with root package name */
    public z f312d;

    /* loaded from: classes.dex */
    public class a extends z {
        public a(HelpCenterActivity helpCenterActivity, Context context, Activity activity) {
            super(context, activity);
        }

        @Override // e.c.a.k.z
        public List a(String str) {
            try {
                if (!TextUtils.isEmpty(str)) {
                    return JSON.parseArray(str, CommonProblemBean.class);
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
            return new ArrayList();
        }

        @Override // e.c.a.k.z
        public d b(int i2) {
            return new n0();
        }

        @Override // e.c.a.k.z
        public String b() {
            return "/api/helper/list";
        }

        @Override // e.c.a.k.z
        public String p() {
            return "getHelpData";
        }
    }

    public static void a(Context context) {
        s.a(context, HelpCenterActivity.class);
    }

    public final void G() {
        this.f311c = (TextView) findViewById(R.id.btn_game_customer_service);
        this.f310b = (TextView) findViewById(R.id.btn_contact);
        this.f311c.setVisibility(8);
        this.f310b.setOnClickListener(new View.OnClickListener() { // from class: e.c.a.c.x
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                HelpCenterActivity.this.a(view);
            }
        });
        if (b0.D().C() == 1) {
            this.f311c.setVisibility(0);
            this.f311c.setOnClickListener(new View.OnClickListener() { // from class: e.c.a.c.w
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    HelpCenterActivity.this.b(view);
                }
            });
        }
        this.f312d = new a(this, this, this);
    }

    public /* synthetic */ void b(View view) {
        CustomerServiceActivity.a(this, 1);
    }

    @Override // com.blmvl.blvl.activity.AbsActivity, android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        if (a0.a(this.f312d)) {
            this.f312d.C();
        }
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    public int z() {
        return R.layout.activity_help_center;
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    public void a(Bundle bundle) {
        d(getString(R.string.str_online_customer_service));
        G();
        v.a("BL_HELP_CENTER_PAGE");
    }

    public /* synthetic */ void a(View view) {
        CustomerServiceActivity.a(this, 0);
    }
}
