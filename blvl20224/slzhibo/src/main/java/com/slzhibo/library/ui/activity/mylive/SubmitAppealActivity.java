package com.slzhibo.library.ui.activity.mylive;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.support.annotation.NonNull;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import com.slzhibo.library.R$array;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.base.BaseActivity;
import com.slzhibo.library.model.MenuEntity;
import com.slzhibo.library.model.UploadFileEntity;
import com.slzhibo.library.ui.activity.mylive.SubmitAppealActivity;
import com.slzhibo.library.ui.view.dialog.LoadingDialog;
import com.slzhibo.library.ui.view.dialog.base.BaseDialogBuilder;
import com.slzhibo.library.ui.view.widget.ActionSheetView;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.ucrop.UCrop;
import e.t.a.h.d.q.m;
import e.t.a.h.e.h1;
import e.t.a.h.f.g.z0;
import e.t.a.h.f.k.t.d;
import e.t.a.h.f.k.t.e;
import e.t.a.i.i;
import e.t.a.i.v;
import java.io.File;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public class SubmitAppealActivity extends BaseActivity<h1> implements z0 {
    public TextView A;
    public String n;
    public String o;
    public LoadingDialog v;
    public e.t.a.h.f.k.w.e.d.b w;
    public View x;
    public EditText z;
    public String p = "";
    public File[] q = new File[3];
    public File[] r = new File[3];
    public String[] s = {"", "", ""};
    public int t = -1;
    public String u = "";
    public ImageView[] y = new ImageView[3];

    /* loaded from: classes2.dex */
    public class a implements TextWatcher {
        public a() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
            TextView textView = SubmitAppealActivity.this.A;
            SubmitAppealActivity submitAppealActivity = SubmitAppealActivity.this;
            textView.setText(submitAppealActivity.getString(R$string.fq_hd_current_max_length, new Object[]{Integer.valueOf(submitAppealActivity.z.length())}));
        }
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public int B() {
        return R$layout.fq_activity_appeal_detail;
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void C() {
        super.C();
        this.f3102e.keyboardEnable(true).init();
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void G() {
        super.G();
        v.a().a(this.y[0], 800, new v.c() { // from class: e.t.a.h.a.c.t2
            @Override // e.t.a.i.v.c
            public final void a(Object obj) {
                SubmitAppealActivity.this.a(obj);
            }
        });
        v.a().a(this.x, 800, new v.c() { // from class: e.t.a.h.a.c.r2
            @Override // e.t.a.i.v.c
            public final void a(Object obj) {
                SubmitAppealActivity.this.b(obj);
            }
        });
        this.z.addTextChangedListener(new a());
    }

    @Override // e.t.a.h.f.g.z0
    public void J() {
        j(R$string.fq_pic_upload_fail);
        dismissDialog();
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public View Q() {
        return findViewById(R$id.fl_content_view);
    }

    public final void dismissDialog() {
        LoadingDialog loadingDialog = this.v;
        if (loadingDialog != null && loadingDialog.isShowing()) {
            this.v.dismiss();
        }
    }

    public final void h0() {
        File[] fileArr = this.r;
        if (fileArr[0] == null || !fileArr[0].exists()) {
            m0();
            return;
        }
        LoadingDialog loadingDialog = this.v;
        if (loadingDialog != null) {
            loadingDialog.show();
        }
        ((h1) this.f3101d).a(this.r[0].getAbsolutePath(), 0);
    }

    public final String i0() {
        return this.f3100c.getPackageName() + ".provider";
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void initView(Bundle bundle) {
        i(R$string.fq_hd_appeal_center);
        Intent intent = getIntent();
        String stringExtra = intent.getStringExtra(ConstantUtils.KEY_ANCHOR_NAME);
        String stringExtra2 = intent.getStringExtra(ConstantUtils.KEY_ANCHOR_ID);
        String stringExtra3 = intent.getStringExtra(ConstantUtils.KEY_WINNING_TIME);
        String stringExtra4 = intent.getStringExtra(ConstantUtils.KEY_DRAW_TYPE);
        String stringExtra5 = intent.getStringExtra(ConstantUtils.KEY_LIVE_ID);
        String stringExtra6 = intent.getStringExtra(ConstantUtils.KEY_PRIZE_NAME);
        this.o = intent.getStringExtra(ConstantUtils.KEY_RECORD_ID);
        this.n = intent.getStringExtra(ConstantUtils.KEY_DRAW_ID);
        ((TextView) findViewById(R$id.tv_prize_name)).setText(stringExtra6);
        ((TextView) findViewById(R$id.tv_live_name)).setText(stringExtra5);
        ((TextView) findViewById(R$id.tv_winning_time)).setText(i.c(stringExtra3, "yyyy-MM-dd HH:mm"));
        ((TextView) findViewById(R$id.tv_live_draw_type)).setText(j(stringExtra4));
        ((TextView) findViewById(R$id.tv_user_name)).setText(getString(R$string.fq_hd_name_id, new Object[]{stringExtra, stringExtra2}));
        findViewById(R$id.ll_appeal_status).setVisibility(8);
        findViewById(R$id.tv_appeal_desc).setVisibility(8);
        this.z = (EditText) findViewById(R$id.et_appeal_content);
        this.A = (TextView) findViewById(R$id.tv_current_max_length);
        this.A.setText(getString(R$string.fq_hd_current_max_length, new Object[]{Integer.valueOf(this.z.length())}));
        ((TextView) findViewById(R$id.tv_upload_label)).setText(R$string.fq_hd_appeal_image2);
        this.x = findViewById(R$id.tv_submit_appeal);
        this.y[0] = (ImageView) findViewById(R$id.iv_appeal_img0);
        this.y[1] = (ImageView) findViewById(R$id.iv_appeal_img1);
        this.y[2] = (ImageView) findViewById(R$id.iv_appeal_img2);
        this.y[0].setVisibility(0);
        this.y[0].setImageResource(R$drawable.fq_ic_hd_add);
        this.y[1].setVisibility(8);
        this.y[1].setImageResource(R$drawable.fq_ic_hd_add);
        this.y[2].setVisibility(8);
        this.y[2].setImageResource(R$drawable.fq_ic_hd_add);
        j0();
        if (this.v == null) {
            this.v = new LoadingDialog(this.f3100c, getString(R$string.hint_text_dialog_loading_data));
        }
    }

    public final String j(String str) {
        if ("1".equals(str)) {
            return getString(R$string.fq_hd_gift_lottery);
        }
        return getString(R$string.fq_hd_gift_lottery);
    }

    public final void j0() {
        this.w = new e.t.a.h.f.k.w.e.d.b(this.f3099b);
        this.w.a(new e.t.a.h.f.k.w.e.a.a(true, i0()));
        this.u = AppUtils.getUploadPicPath();
        int i2 = 0;
        while (true) {
            File[] fileArr = this.q;
            if (i2 < fileArr.length) {
                String str = this.u;
                fileArr[i2] = new File(str, "tempImg" + i2 + ".jpg");
                i2++;
            } else {
                return;
            }
        }
    }

    public final boolean k(String str) {
        if (str == null || TextUtils.isEmpty(str)) {
            return false;
        }
        String[] split = str.split("\\.");
        String lowerCase = split[split.length - 1].toLowerCase();
        return lowerCase.equals("jpg") || lowerCase.equals("jpeg") || lowerCase.equals("png");
    }

    public final boolean k0() {
        File[] fileArr = this.r;
        return fileArr[0] != null && fileArr[0].exists();
    }

    public void l0() {
        Uri c2 = this.w.c();
        if (c2 == null) {
            j(R$string.fq_pic_take_fail);
        } else {
            a(c2);
        }
    }

    public final void m0() {
        this.p = this.z.getText().toString();
        if (this.p.isEmpty()) {
            dismissDialog();
            j(R$string.fq_hd_appeal_content_can_not_be_empty);
            return;
        }
        h1 h1Var = (h1) this.f3101d;
        String str = this.n;
        String str2 = this.o;
        String str3 = this.p;
        String[] strArr = this.s;
        h1Var.a(str, str2, str3, strArr[0], strArr[1], strArr[2], true);
    }

    public final void n0() {
    }

    @Override // android.support.v4.app.FragmentActivity, android.app.Activity
    public void onActivityResult(int i2, int i3, Intent intent) {
        super.onActivityResult(i2, i3, intent);
        if (i3 == -1) {
            if (i2 == 69) {
                a(this.q[this.t]);
            } else if (i2 == 908) {
                l0();
            } else if (i2 == 909) {
                a(intent);
            }
        }
    }

    @Override // android.view.Window.Callback
    public void onPointerCaptureChanged(boolean z) {
    }

    @Override // e.t.a.h.f.g.z0
    public void t() {
        dismissDialog();
        j(R$string.fq_hd_submit_appeal_success);
        finish();
    }

    public /* synthetic */ void b(Object obj) {
        this.p = this.z.getText().toString();
        if (TextUtils.isEmpty(this.p)) {
            j(R$string.fq_hd_appeal_content_can_not_be_empty);
        } else if (!k0()) {
            j(R$string.fq_hd_no_image_empty_tips);
        } else {
            BaseDialogBuilder baseDialogBuilder = new BaseDialogBuilder();
            baseDialogBuilder.c(R$string.fq_hd_submit_appeal);
            baseDialogBuilder.a(R$string.fq_hd_submit_appeal_content);
            baseDialogBuilder.b(R$string.fq_hd_sure_submit);
            baseDialogBuilder.a(new View.OnClickListener() { // from class: e.t.a.h.a.c.s2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    SubmitAppealActivity.this.a(view);
                }
            });
            baseDialogBuilder.a().show(getSupportFragmentManager());
        }
    }

    @Override // e.t.a.h.f.g.z0
    public void g(int i2, String str) {
        dismissDialog();
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public h1 z() {
        return new h1(this.f3100c, this);
    }

    public /* synthetic */ void a(Object obj) {
        this.t = 0;
        a((ActionSheetView.ActionSheetOperateListener) new m(this, this.w));
    }

    public /* synthetic */ void a(View view) {
        h0();
    }

    public final void a(@NonNull Uri uri) {
        UCrop.of(uri, Uri.fromFile(this.q[this.t])).withAspectRatio(1.0f, 1.0f).withMaxResultSize(1080, 1080).start(this.f3099b);
    }

    /* loaded from: classes2.dex */
    public class b implements e {
        public b() {
        }

        @Override // e.t.a.h.f.k.t.e
        public void a(File file) {
            SubmitAppealActivity.this.r[SubmitAppealActivity.this.t] = file;
            GlideUtils.loadRoundCornersImage(SubmitAppealActivity.this.f3100c, SubmitAppealActivity.this.y[SubmitAppealActivity.this.t], file, 4);
            if (SubmitAppealActivity.this.t == 0 || SubmitAppealActivity.this.t == 1) {
                final int i2 = SubmitAppealActivity.this.t + 1;
                ImageView imageView = SubmitAppealActivity.this.y[i2];
                imageView.setVisibility(0);
                v.a().a(imageView, 800, new v.c() { // from class: e.t.a.h.a.c.q2
                    @Override // e.t.a.i.v.c
                    public final void a(Object obj) {
                        b.this.a(i2, obj);
                    }
                });
            }
            SubmitAppealActivity.this.n0();
        }

        @Override // e.t.a.h.f.k.t.e
        public void onError(Throwable th) {
            SubmitAppealActivity.this.j(R$string.fq_pic_compress_fail);
        }

        @Override // e.t.a.h.f.k.t.e
        public void onStart() {
        }

        public /* synthetic */ void a(int i2, Object obj) {
            SubmitAppealActivity.this.t = i2;
            SubmitAppealActivity submitAppealActivity = SubmitAppealActivity.this;
            submitAppealActivity.a((ActionSheetView.ActionSheetOperateListener) new m(submitAppealActivity, submitAppealActivity.w));
        }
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
            if (!k(e.t.a.h.f.k.w.a.a(intent).get(0))) {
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

    public final void a(File file) {
        if (file == null || !file.exists()) {
            j(R$string.fq_pic_compress_fail);
            return;
        }
        try {
            d.b c2 = d.c(this);
            c2.a(file);
            c2.a(50);
            c2.a(this.u);
            c2.a(new b());
            c2.b();
        } catch (Exception e2) {
            e2.printStackTrace();
            j(R$string.fq_pic_compress_fail);
        }
    }

    @Override // e.t.a.h.f.g.z0
    public void a(UploadFileEntity uploadFileEntity, int i2) {
        this.s[i2] = uploadFileEntity.getFilename();
        int i3 = i2 + 1;
        File[] fileArr = this.r;
        if (i3 >= fileArr.length || fileArr[i3] == null) {
            m0();
        } else if (fileArr[i3] != null && fileArr[i3].exists()) {
            ((h1) this.f3101d).a(this.r[i3].getAbsolutePath(), i3);
        }
    }
}
