package com.slzhibo.library.ui.activity.live;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.support.v7.widget.GridLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.text.Html;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.base.BaseActivity;
import com.slzhibo.library.http.ApiService;
import com.slzhibo.library.model.AnchorEntity;
import com.slzhibo.library.model.ReportTypeEntity;
import com.slzhibo.library.ui.activity.live.ReportLiveActivity;
import com.slzhibo.library.ui.adapter.ReportTypeAdapter;
import com.slzhibo.library.ui.view.dialog.alert.WarnDialog;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.UserInfoManager;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.immersionbar.ImmersionBar;
import com.slzhibo.library.utils.live.SimpleRxObserver;
import e.b.a.b.g;
import e.t.a.h.a.b.e;
import e.t.a.h.a.b.h;
import e.t.a.h.e.a1;
import e.t.a.h.f.g.t0;
import e.t.a.i.a0;
import e.t.a.i.b0;
import e.t.a.i.j;
import e.t.a.i.k;
import e.t.a.i.v;
import f.a.r;
import java.util.List;

/* loaded from: classes2.dex */
public class ReportLiveActivity extends BaseActivity<a1> implements t0 {
    public Bitmap A;
    public TextView n;
    public TextView o;
    public TextView p;
    public TextView q;
    public TextView r;
    public EditText s;
    public EditText t;
    public ImageView u;
    public ImageView v;
    public RecyclerView w;
    public String x;
    public AnchorEntity y;
    public ReportTypeAdapter z;

    /* loaded from: classes2.dex */
    public class a extends SimpleRxObserver<Integer> {
        public a() {
        }

        /* renamed from: a */
        public void accept(Integer num) {
            ReportLiveActivity.this.n.setText(num + "/100");
        }
    }

    /* loaded from: classes2.dex */
    public class b extends SimpleRxObserver<Boolean> {
        public b() {
        }

        /* renamed from: a */
        public void accept(Boolean bool) {
            ReportLiveActivity.this.r.setEnabled(bool.booleanValue());
        }
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public int B() {
        return R$layout.fq_activity_report_live;
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void C() {
        this.f3102e = ImmersionBar.with(this);
        this.f3102e.transparentStatusBar().statusBarView(findViewById(R$id.title_top_view)).keyboardEnable(true).statusBarDarkFont(true, ImmersionBar.isSupportStatusBarDarkFont() ? 0.0f : 0.2f).init();
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void G() {
        super.G();
        this.z.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: e.t.a.h.a.b.g
            @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i2) {
                ReportLiveActivity.this.a(baseQuickAdapter, view, i2);
            }
        });
        e.t.a.h.f.k.a0.d.a.a(this.s).c(h.f11948b).a(bindToLifecycle()).a((r) new a());
        e.t.a.h.f.k.a0.d.a.a(this.t).c(e.f11932b).a(bindToLifecycle()).a((r) new b());
        v.a().a(this.v, 500, new v.c() { // from class: e.t.a.h.a.b.f
            @Override // e.t.a.i.v.c
            public final void a(Object obj) {
                ReportLiveActivity.this.a(obj);
            }
        });
        v.a().a(this.r, 500, new v.c() { // from class: e.t.a.h.a.b.c
            @Override // e.t.a.i.v.c
            public final void a(Object obj) {
                ReportLiveActivity.this.b(obj);
            }
        });
    }

    public final String h0() {
        return AppUtils.getApiURl() + ApiService.BASE_TL_REPORT_SERVER_URL + "verifyCode?" + b0.a(5);
    }

    public final void i0() {
        this.z = new ReportTypeAdapter(R$layout.fq_item_grid_report_type);
        this.w.setLayoutManager(new GridLayoutManager(this.f3100c, 3));
        this.w.setAdapter(this.z);
        this.z.bindToRecyclerView(this.w);
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void initView(Bundle bundle) {
        this.n = (TextView) findViewById(R$id.tv_number);
        this.o = (TextView) findViewById(R$id.tv_report);
        this.p = (TextView) findViewById(R$id.tv_reported);
        this.q = (TextView) findViewById(R$id.tv_live_title);
        this.r = (TextView) findViewById(R$id.tv_submit);
        this.s = (EditText) findViewById(R$id.et_content);
        this.t = (EditText) findViewById(R$id.et_code);
        this.u = (ImageView) findViewById(R$id.iv_img);
        this.v = (ImageView) findViewById(R$id.iv_code_img);
        this.w = (RecyclerView) findViewById(R$id.recycler_view);
        i(R$string.fq_report_live_content);
        i0();
        ((a1) this.f3101d).i();
        this.y = (AnchorEntity) getIntent().getParcelableExtra(ConstantUtils.RESULT_ITEM);
        if (this.y != null) {
            this.o.setText(Html.fromHtml(getString(R$string.fq_report_personal, new Object[]{UserInfoManager.getInstance().getUserNickname()})));
            TextView textView = this.p;
            int i2 = R$string.fq_reported;
            AnchorEntity anchorEntity = this.y;
            textView.setText(Html.fromHtml(getString(i2, new Object[]{anchorEntity.nickname, anchorEntity.liveId})));
            this.q.setText(Html.fromHtml(getString(R$string.fq_report_live_title, new Object[]{this.y.topic})));
        }
        GlideUtils.loadImage(this.f3100c, this.v, h0());
        this.A = g.a(AppUtils.getScreenshotPath());
        Bitmap bitmap = this.A;
        if (bitmap != null) {
            this.u.setImageBitmap(bitmap);
        } else {
            this.u.setImageResource(R$drawable.fq_ic_placeholder_screen);
        }
    }

    @Override // e.t.a.h.f.g.t0
    public void l(List<ReportTypeEntity> list) {
        if (list != null && !list.isEmpty()) {
            this.x = list.get(0).code;
            this.z.setNewData(list);
            this.z.a(0);
        }
    }

    @Override // android.support.v4.app.FragmentActivity, android.app.Activity
    public void onBackPressed() {
        a0.a(this.f3099b);
        super.onBackPressed();
    }

    @Override // com.slzhibo.library.base.BaseActivity, com.slzhibo.library.utils.rxlifecycle2.components.support.RxAppCompatActivity, android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        k.c(AppUtils.getScreenshotPath());
        Bitmap bitmap = this.A;
        if (bitmap != null && !bitmap.isRecycled()) {
            this.A.recycle();
            this.A = null;
        }
    }

    public /* synthetic */ void a(BaseQuickAdapter baseQuickAdapter, View view, int i2) {
        ReportTypeEntity reportTypeEntity = (ReportTypeEntity) baseQuickAdapter.getItem(i2);
        if (reportTypeEntity != null) {
            this.x = reportTypeEntity.code;
            this.z.a(i2);
        }
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public a1 z() {
        return new a1(this.f3100c, this);
    }

    public /* synthetic */ void b(Object obj) {
        if (this.y != null) {
            String trim = this.t.getText().toString().trim();
            String str = this.y.userId;
            String trim2 = this.s.getText().toString().trim();
            if (j.a(trim2) || j.a(trim)) {
                j(R$string.fq_input_content_emoji_tips);
            } else {
                ((a1) this.f3101d).a(str, this.x, trim2, trim);
            }
        }
    }

    @Override // e.t.a.h.f.g.t0
    public void l() {
        k.c(AppUtils.getScreenshotPath());
        WarnDialog.a("REPORT_TIP", new View.OnClickListener() { // from class: e.t.a.h.a.b.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ReportLiveActivity.this.a(view);
            }
        }).show(getSupportFragmentManager());
    }

    public /* synthetic */ void a(Object obj) {
        GlideUtils.loadImage(this.f3100c, this.v, h0());
    }

    public /* synthetic */ void a(View view) {
        finish();
    }
}
