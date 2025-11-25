package com.blmvl.blvl.activity;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.support.annotation.NonNull;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.view.View;
import android.widget.LinearLayout;
import com.blmvl.blvl.activity.UploadManageActivity;
import com.blmvl.blvl.adapter.UploadManageAdapter;
import com.blmvl.blvl.event.GetUploadTaskEvent;
import com.blmvl.blvl.service.UploadService;
import com.comod.baselib.util.SpacesItemDecoration;
import com.comod.baselib.view.MultipleStatusLayout;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import e.c.a.j.b;
import e.c.a.k.a0;
import e.c.a.k.u;
import e.c.a.k.v;
import e.f.a.d.n;
import e.f.a.d.s;
import e.r.a.a.a.j;
import e.r.a.a.e.d;
import h.a.a.c;
import h.a.a.l;
import me.pzyhe.gdlrup.R;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes.dex */
public class UploadManageActivity extends AbsActivity implements d {

    /* renamed from: b  reason: collision with root package name */
    public RecyclerView f530b;

    /* renamed from: c  reason: collision with root package name */
    public SmartRefreshLayout f531c;

    /* renamed from: d  reason: collision with root package name */
    public LinearLayout f532d;

    /* renamed from: e  reason: collision with root package name */
    public UploadManageAdapter f533e;

    /* renamed from: f  reason: collision with root package name */
    public MultipleStatusLayout f534f;

    public static void a(Context context) {
        s.a(context, UploadManageActivity.class);
    }

    public final void G() {
        try {
            this.f530b = (RecyclerView) findViewById(R.id.recyclerView);
            this.f531c = (SmartRefreshLayout) findViewById(R.id.smartRefreshLayout);
            this.f531c.a(a0.b(this));
            this.f531c.a(this);
            LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this);
            linearLayoutManager.setOrientation(1);
            this.f530b.setLayoutManager(linearLayoutManager);
            this.f530b.addItemDecoration(new SpacesItemDecoration(0, n.a(this, 12)));
            this.f534f = (MultipleStatusLayout) findViewById(R.id.multipleStatusLayout);
            this.f532d = (LinearLayout) findViewById(R.id.btn_post_video);
            this.f532d.setOnClickListener(new View.OnClickListener() { // from class: e.c.a.c.s1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    UploadManageActivity.this.a(view);
                }
            });
            this.f534f.setOnRetryClickListener(new View.OnClickListener() { // from class: e.c.a.c.r1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    UploadManageActivity.this.b(view);
                }
            });
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public final void N() {
        try {
            this.f534f.a();
            b a2 = UploadService.a();
            if (a2 == null) {
                startService(new Intent(this, UploadService.class));
            } else {
                this.f533e = new UploadManageAdapter(a2);
                this.f530b.setAdapter(this.f533e);
                this.f533e.refreshAddItems(a2.a());
            }
            this.f531c.d();
            if (this.f533e.getItemCount() == 0) {
                this.f534f.c();
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @Override // e.r.a.a.e.d
    public void b(@NonNull j jVar) {
        N();
    }

    @Override // com.blmvl.blvl.activity.AbsActivity, android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        c.d().d(this);
    }

    @l(threadMode = ThreadMode.MAIN)
    public void onGetUploadTaskEvent(GetUploadTaskEvent getUploadTaskEvent) {
        try {
            this.f531c.a();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @Override // android.support.v4.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        N();
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    public int z() {
        return R.layout.activity_upload_manage;
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    public void a(Bundle bundle) {
        d(getString(R.string.str_upload_management));
        G();
        c.d().c(this);
        v.a("BL_UPLOAD_MANAGE_PAGE");
    }

    public /* synthetic */ void b(View view) {
        try {
            if (this.f531c != null) {
                this.f531c.a();
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public /* synthetic */ void a(View view) {
        u.a().a(this);
    }
}
