package com.slzhibo.library.ui.activity.home;

import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.support.annotation.NonNull;
import android.support.v4.content.ContextCompat;
import android.text.TextUtils;
import android.view.View;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.slzhibo.library.R$array;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.base.BaseActivity;
import com.slzhibo.library.model.CountryCodeEntity;
import com.slzhibo.library.model.MenuEntity;
import com.slzhibo.library.model.UploadFileEntity;
import com.slzhibo.library.ui.activity.home.AnchorAuthActivity;
import com.slzhibo.library.ui.view.dialog.CommonRuleTipsDialog;
import com.slzhibo.library.ui.view.dialog.LoadingDialog;
import com.slzhibo.library.ui.view.widget.ActionSheetView;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.live.SimpleRxObserver;
import com.slzhibo.library.utils.ucrop.UCrop;
import e.t.a.h.a.a.j;
import e.t.a.h.e.h;
import e.t.a.h.f.b.t3;
import e.t.a.h.f.k.t.d;
import e.t.a.i.b0;
import e.t.a.i.h0.f;
import e.t.a.i.k;
import e.t.a.i.o;
import f.a.m;
import f.a.q;
import f.a.r;
import f.a.y.b;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* loaded from: classes2.dex */
public class AnchorAuthActivity extends BaseActivity<h> implements e.t.a.h.f.g.b, View.OnClickListener {
    public File A;
    public File B;
    public LoadingDialog F;
    public List<CountryCodeEntity> H;
    public e.t.a.h.f.k.w.e.d.b I;
    public EditText n;
    public EditText o;
    public EditText p;
    public EditText q;
    public TextView r;
    public TextView s;
    public TextView t;
    public FrameLayout u;
    public FrameLayout v;
    public ImageView w;
    public ImageView x;
    public File y;
    public File z;
    public boolean C = true;
    public String D = "";
    public String E = "";
    public String G = "86";

    /* loaded from: classes2.dex */
    public class a extends SimpleRxObserver<Object> {
        public a() {
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver
        public void accept(Object obj) {
            AnchorAuthActivity.this.h0();
        }
    }

    /* loaded from: classes2.dex */
    public class b extends SimpleRxObserver<Boolean> {
        public b() {
        }

        /* renamed from: a */
        public void accept(Boolean bool) {
            if (AnchorAuthActivity.this.A != null && AnchorAuthActivity.this.A.exists() && AnchorAuthActivity.this.B != null && AnchorAuthActivity.this.B.exists()) {
                AnchorAuthActivity.this.s.setEnabled(bool.booleanValue());
            }
        }
    }

    /* loaded from: classes2.dex */
    public class c implements r<Boolean> {
        public c() {
        }

        /* renamed from: a */
        public void onNext(Boolean bool) {
            AnchorAuthActivity.this.r.setEnabled(bool.booleanValue());
        }

        @Override // f.a.r
        public void onComplete() {
        }

        @Override // f.a.r
        public void onError(Throwable th) {
        }

        @Override // f.a.r
        public void onSubscribe(f.a.y.b bVar) {
        }
    }

    /* loaded from: classes2.dex */
    public class d implements r<Long> {
        public d() {
        }

        /* renamed from: a */
        public void onNext(Long l) {
            AnchorAuthActivity.this.r.setText(AnchorAuthActivity.this.getString(R$string.fq_second, new Object[]{String.valueOf(l)}));
        }

        @Override // f.a.r
        public void onComplete() {
            AnchorAuthActivity.this.r.setText(R$string.fq_get_code);
            AnchorAuthActivity.this.r.setEnabled(true);
        }

        @Override // f.a.r
        public void onError(Throwable th) {
        }

        @Override // f.a.r
        public void onSubscribe(f.a.y.b bVar) {
        }
    }

    /* loaded from: classes2.dex */
    public class e implements e.t.a.h.f.k.t.e {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ Boolean f3122a;

        public e(Boolean bool) {
            this.f3122a = bool;
        }

        @Override // e.t.a.h.f.k.t.e
        public void a(File file) {
            if (this.f3122a.booleanValue()) {
                AnchorAuthActivity.this.A = file;
                AnchorAuthActivity.this.u.setVisibility(4);
                AnchorAuthActivity.this.w.setVisibility(0);
                GlideUtils.loadRoundCornersImage(AnchorAuthActivity.this.f3100c, AnchorAuthActivity.this.w, AnchorAuthActivity.this.A, 6);
                AnchorAuthActivity.this.m0();
                return;
            }
            AnchorAuthActivity.this.B = file;
            AnchorAuthActivity.this.v.setVisibility(4);
            AnchorAuthActivity.this.x.setVisibility(0);
            GlideUtils.loadRoundCornersImage(AnchorAuthActivity.this.f3100c, AnchorAuthActivity.this.x, AnchorAuthActivity.this.B, 6);
            AnchorAuthActivity.this.m0();
        }

        @Override // e.t.a.h.f.k.t.e
        public void onError(Throwable th) {
            AnchorAuthActivity.this.j(R$string.fq_pic_compress_fail);
        }

        @Override // e.t.a.h.f.k.t.e
        public void onStart() {
        }
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public int B() {
        return R$layout.fq_activity_anchor_identy;
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void C() {
        super.C();
        this.f3102e.keyboardEnable(true).init();
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void G() {
        super.G();
        this.w.setOnClickListener(this);
        this.x.setOnClickListener(this);
        this.r.setOnClickListener(this);
        this.u.setOnClickListener(this);
        this.v.setOnClickListener(this);
        e.t.a.h.f.k.a0.c.a.a(this.s).c(3L, TimeUnit.SECONDS).a((r<? super Object>) new a());
        m.a(e.t.a.h.f.k.a0.d.a.a(this.n), e.t.a.h.f.k.a0.d.a.a(this.o), e.t.a.h.f.k.a0.d.a.a(this.p), e.t.a.h.f.k.a0.d.a.a(this.q), e.t.a.h.a.a.c.f11874a).b(f.a.x.c.a.a()).a(f.a.x.c.a.a()).a((q) bindToLifecycle()).a((r) new b());
        e.t.a.h.f.k.a0.d.a.a(this.p).c(e.t.a.h.a.a.d.f11876b).a(bindToLifecycle()).a((r) new c());
        this.t.setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.a.a.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AnchorAuthActivity.this.a(view);
            }
        });
    }

    @Override // e.t.a.h.f.g.b
    public void P() {
        o.a(b0.b(this.p.getText().toString().trim()), 0);
    }

    public final void dismissDialog() {
        LoadingDialog loadingDialog = this.F;
        if (loadingDialog != null && loadingDialog.isShowing()) {
            this.F.dismiss();
        }
    }

    public final void h0() {
        File file;
        File file2 = this.A;
        if (file2 != null && file2.exists() && (file = this.B) != null && file.exists()) {
            LoadingDialog loadingDialog = this.F;
            if (loadingDialog != null) {
                loadingDialog.show();
            }
            ((h) this.f3101d).a(this.A.getAbsolutePath(), true);
        }
    }

    public final String i0() {
        return this.f3100c.getPackageName() + ".provider";
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void initView(Bundle bundle) {
        i(R$string.fq_anchor_identy);
        this.x = (ImageView) findViewById(R$id.iv_up_idcrad_back);
        this.w = (ImageView) findViewById(R$id.iv_up_idcrad_front);
        this.n = (EditText) findViewById(R$id.edit_name);
        this.o = (EditText) findViewById(R$id.edit_idcard);
        this.p = (EditText) findViewById(R$id.edit_phone);
        this.q = (EditText) findViewById(R$id.edit_code);
        this.r = (TextView) findViewById(R$id.tv_send_code);
        this.s = (TextView) findViewById(R$id.tv_commit_info);
        this.t = (TextView) findViewById(R$id.tv_country_code);
        this.u = (FrameLayout) findViewById(R$id.fl_id_card_front);
        this.v = (FrameLayout) findViewById(R$id.fl_id_card_back);
        j0();
        if (this.F == null) {
            this.F = new LoadingDialog(this.f3100c, getString(R$string.hint_text_dialog_loading_data));
        }
        CommonRuleTipsDialog.a(ConstantUtils.APP_PARAM_AUTH_PROMPT, getString(R$string.fq_contact_warm_tips), true, 0.32d).show(getSupportFragmentManager());
    }

    public final void j0() {
        this.I = new e.t.a.h.f.k.w.e.d.b(this.f3099b);
        this.I.a(new e.t.a.h.f.k.w.e.a.a(true, i0()));
        this.E = AppUtils.getUploadPicPath();
        this.y = new File(this.E, "tempFrontImg.jpg");
        this.z = new File(this.E, "tempBackImg.jpg");
    }

    public void k0() {
        Uri c2 = this.I.c();
        if (c2 == null) {
            j(R$string.fq_pic_take_fail);
        } else {
            a(c2);
        }
    }

    public final void l0() {
        m.a(0L, 1L, TimeUnit.SECONDS).d(61L).c(new f.a.a0.h() { // from class: e.t.a.h.a.a.a
            @Override // f.a.a0.h
            public final Object apply(Object obj) {
                return AnchorAuthActivity.this.a((Long) obj);
            }
        }).a(f.a.x.c.a.a()).a(new f.a.a0.e() { // from class: e.t.a.h.a.a.e
            @Override // f.a.a0.e
            public final void accept(Object obj) {
                AnchorAuthActivity.this.a((b) obj);
            }
        }).a((q) bindToLifecycle()).a((r) new d());
    }

    @Override // e.t.a.h.f.g.b
    public void m(List<CountryCodeEntity> list) {
        if (list != null) {
            this.H = list;
            c(list);
        }
    }

    public final void m0() {
        File file;
        File file2;
        String trim = this.n.getText().toString().trim();
        String trim2 = this.o.getText().toString().trim();
        String b2 = b0.b(this.p.getText().toString().trim());
        String trim3 = this.q.getText().toString().trim();
        String b3 = f.b(trim);
        String b4 = f.b(trim2);
        if (TextUtils.isEmpty(b3) || TextUtils.isEmpty(b4) || TextUtils.isEmpty(b2) || TextUtils.isEmpty(trim3) || (file = this.A) == null || !file.exists() || (file2 = this.B) == null || !file2.exists()) {
            this.s.setEnabled(false);
        } else {
            this.s.setEnabled(true);
        }
    }

    @Override // android.support.v4.app.FragmentActivity, android.app.Activity
    public void onActivityResult(int i2, int i3, Intent intent) {
        super.onActivityResult(i2, i3, intent);
        if (i3 != -1) {
            return;
        }
        if (i2 != 69) {
            if (i2 != 908) {
                if (i2 == 909 && i3 == -1) {
                    a(intent);
                }
            } else if (i3 == -1) {
                k0();
            }
        } else if (i3 == -1) {
            a(this.C ? this.y : this.z, Boolean.valueOf(this.C));
        } else if (i3 == 96) {
            j(R$string.fq_pic_cut_fail);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id = view.getId();
        if (id == R$id.iv_up_idcrad_front || id == R$id.fl_id_card_front) {
            this.C = true;
            a(new e.t.a.h.d.q.m(this, this.I));
        } else if (id == R$id.iv_up_idcrad_back || id == R$id.fl_id_card_back) {
            this.C = false;
            a(new e.t.a.h.d.q.m(this, this.I));
        } else if (id != R$id.tv_send_code) {
        } else {
            if (TextUtils.isEmpty(this.G)) {
                j(R$string.fq_choose_phone_encode);
                return;
            }
            ((h) this.f3101d).a(b0.b(this.p.getText().toString().trim()), this.G);
        }
    }

    @Override // e.t.a.e.b
    public void onResultError(int i2) {
        o.e("0");
        runOnUiThread(new j(this));
    }

    @Override // e.t.a.h.f.g.b
    public void v() {
        runOnUiThread(new j(this));
        o.e("1");
        j(R$string.fq_submit_suc);
        k.a(this.E);
        Intent intent = new Intent(this.f3100c, AnchorAuthResultActivity.class);
        intent.putExtra(ConstantUtils.AUTH_TYPE, 0);
        startActivity(intent);
        finish();
    }

    @Override // e.t.a.h.f.g.b
    public void x() {
        l0();
        o.a(b0.b(this.p.getText().toString().trim()), 1);
    }

    public final void c(List<CountryCodeEntity> list) {
        t3.a(this.f3100c, list, new t3.i() { // from class: e.t.a.h.a.a.f
            @Override // e.t.a.h.f.b.t3.i
            public final void a(CountryCodeEntity countryCodeEntity, int i2) {
                AnchorAuthActivity.this.a(countryCodeEntity, i2);
            }
        }).setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: e.t.a.h.a.a.g
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                AnchorAuthActivity.this.a(dialogInterface);
            }
        });
    }

    @Override // e.t.a.h.f.g.b
    public void d(boolean z) {
        j(R$string.fq_pic_upload_fail);
        dismissDialog();
    }

    public final void f(boolean z) {
        this.t.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, ContextCompat.getDrawable(this.f3100c, z ? R$drawable.fq_ic_code_arrow_up : R$drawable.fq_ic_code_arrow_down), (Drawable) null);
    }

    public final boolean j(String str) {
        if (str == null || TextUtils.isEmpty(str)) {
            return false;
        }
        String[] split = str.split("\\.");
        String lowerCase = split[split.length - 1].toLowerCase();
        return lowerCase.equals("jpg") || lowerCase.equals("jpeg") || lowerCase.equals("png");
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public h z() {
        return new h(this.f3100c, this);
    }

    public /* synthetic */ void a(View view) {
        f(true);
        List<CountryCodeEntity> list = this.H;
        if (list == null || list.size() <= 0) {
            ((h) this.f3101d).i();
        } else {
            c(this.H);
        }
    }

    public /* synthetic */ Long a(Long l) throws Exception {
        return Long.valueOf(60 - l.longValue());
    }

    public /* synthetic */ void a(f.a.y.b bVar) throws Exception {
        j(R$string.fq_code_send_suc);
        this.r.setEnabled(false);
    }

    public final void a(@NonNull Uri uri) {
        UCrop.of(uri, Uri.fromFile(this.C ? this.y : this.z)).withAspectRatio(1.0f, 1.0f).withMaxResultSize(1080, 1080).start(this.f3099b);
    }

    public final void a(ActionSheetView.ActionSheetOperateListener actionSheetOperateListener) {
        String[] stringArray = this.f3100c.getResources().getStringArray(R$array.take_photo_text);
        ArrayList arrayList = new ArrayList();
        for (String str : stringArray) {
            arrayList.add(new MenuEntity(str));
        }
        ActionSheetView.showOperateCancelDialog(this.f3100c, arrayList, actionSheetOperateListener);
    }

    public void a(Intent intent) {
        if (intent != null) {
            if (!j(e.t.a.h.f.k.w.a.a(intent).get(0))) {
                j(R$string.fq_pic_format_error);
                return;
            }
            Uri uri = e.t.a.h.f.k.w.a.b(intent).get(0);
            if (uri == null) {
                j(R$string.fq_pic_format_error);
            } else {
                a(uri);
            }
        }
    }

    public final void a(File file, Boolean bool) {
        if (file == null || !file.exists()) {
            j(R$string.fq_pic_compress_fail);
            return;
        }
        try {
            d.b c2 = e.t.a.h.f.k.t.d.c(this);
            c2.a(file);
            c2.a(50);
            c2.a(this.E);
            c2.a(new e(bool));
            c2.b();
        } catch (Exception e2) {
            e2.printStackTrace();
            j(R$string.fq_pic_compress_fail);
        }
    }

    @Override // e.t.a.h.f.g.b
    public void a(UploadFileEntity uploadFileEntity, boolean z) {
        if (z) {
            this.D = uploadFileEntity.getFilename();
            ((h) this.f3101d).a(this.B.getAbsolutePath(), false);
            return;
        }
        String trim = this.n.getText().toString().trim();
        String trim2 = this.o.getText().toString().trim();
        String b2 = b0.b(this.p.getText().toString().trim());
        String trim3 = this.q.getText().toString().trim();
        ((h) this.f3101d).a(f.b(trim), f.b(trim2), b2, trim3, this.D, uploadFileEntity.getFilename(), this.G);
    }

    public /* synthetic */ void a(CountryCodeEntity countryCodeEntity, int i2) {
        this.G = countryCodeEntity.countryCode;
        this.t.setText(String.format(getString(R$string.fq_add), countryCodeEntity.countryCode));
    }

    public /* synthetic */ void a(DialogInterface dialogInterface) {
        f(false);
    }
}
