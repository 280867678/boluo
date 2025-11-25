package com.slzhibo.library.ui.activity.shelf;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.support.annotation.NonNull;
import android.support.v4.content.ContextCompat;
import android.text.Html;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import com.slzhibo.library.R$array;
import com.slzhibo.library.R$color;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.base.BaseActivity;
import com.slzhibo.library.model.HJProductEntity;
import com.slzhibo.library.model.MenuEntity;
import com.slzhibo.library.model.UploadFileEntity;
import com.slzhibo.library.ui.activity.home.WebViewActivity;
import com.slzhibo.library.ui.view.dialog.confirm.SureCancelDialog;
import com.slzhibo.library.ui.view.widget.ActionSheetView;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.NumberUtils;
import com.slzhibo.library.utils.SysConfigInfoManager;
import com.slzhibo.library.utils.live.SimpleRxObserver;
import com.slzhibo.library.utils.ucrop.UCrop;
import e.t.a.h.e.w;
import e.t.a.h.f.g.p;
import e.t.a.h.f.k.t.d;
import f.a.q;
import f.a.r;
import java.io.File;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public class HJProductAddActivity extends BaseActivity<w> implements p {
    public CheckBox A;
    public CheckBox B;
    public ImageView C;
    public e.t.a.h.f.k.w.e.d.b E;
    public String F;
    public File H;
    public List<String> I;
    public List<String> J;
    public EditText n;
    public EditText o;
    public EditText p;
    public EditText q;
    public TextView r;
    public TextView s;
    public TextView t;
    public TextView u;
    public TextView v;
    public TextView w;
    public TextView x;
    public TextView y;
    public CheckBox z;
    public HJProductEntity D = null;
    public String G = "";

    /* loaded from: classes2.dex */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            HJProductAddActivity hJProductAddActivity = HJProductAddActivity.this;
            hJProductAddActivity.a(new e.t.a.h.d.q.m(hJProductAddActivity, hJProductAddActivity.E));
        }
    }

    /* loaded from: classes2.dex */
    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (TextUtils.isEmpty(HJProductAddActivity.this.F)) {
                HJProductAddActivity.this.j(R$string.fq_hj_upload_img_tips);
            } else if (!HJProductAddActivity.this.B.isChecked()) {
                HJProductAddActivity.this.j(R$string.fq_hj_product_manage_protocol_tips);
            } else {
                HJProductEntity h0 = HJProductAddActivity.this.h0();
                if (NumberUtils.string2long(h0.promotionPrice) > NumberUtils.string2long(h0.price)) {
                    HJProductAddActivity.this.j(R$string.fq_hj_promotion_more_than_price_tips);
                } else if (HJProductAddActivity.this.D != null) {
                    ((w) HJProductAddActivity.this.f3101d).a(HJProductAddActivity.this.j0(), HJProductAddActivity.this.I, HJProductAddActivity.this.J);
                } else if (HJProductAddActivity.this.I == null || HJProductAddActivity.this.I.isEmpty()) {
                    HJProductAddActivity.this.j(R$string.fq_hj_add_product_content_empty_tips);
                } else {
                    ((w) HJProductAddActivity.this.f3101d).a(h0, HJProductAddActivity.this.I);
                }
            }
        }
    }

    /* loaded from: classes2.dex */
    public class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Intent intent = new Intent(HJProductAddActivity.this.f3100c, WebViewActivity.class);
            intent.putExtra(ConstantUtils.WEB_VIEW_FROM_SERVICE, true);
            intent.putExtra("url", ConstantUtils.APP_PARAM_PRODUCT_MANAGE_DESC);
            intent.putExtra("title", HJProductAddActivity.this.getString(R$string.fq_hj_product_manage_protocol_title));
            HJProductAddActivity.this.f3100c.startActivity(intent);
        }
    }

    /* loaded from: classes2.dex */
    public class d implements View.OnClickListener {
        public d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            boolean z = HJProductAddActivity.this.D != null;
            String trim = HJProductAddActivity.this.n.getText().toString().trim();
            Intent intent = new Intent(HJProductAddActivity.this, ProductContentActivity.class);
            String str = "";
            if (TextUtils.isEmpty(trim)) {
                trim = str;
            }
            intent.putExtra("name", trim);
            if (HJProductAddActivity.this.D != null) {
                str = HJProductAddActivity.this.D.id;
            }
            intent.putExtra("product_id", str);
            intent.putExtra("modify_mode", z);
            HJProductAddActivity.this.startActivityForResult(intent, 16);
        }
    }

    /* loaded from: classes2.dex */
    public class e implements e.t.a.h.f.k.t.e {
        public e() {
        }

        @Override // e.t.a.h.f.k.t.e
        public void a(File file) {
            GlideUtils.loadRoundCornersImage(HJProductAddActivity.this.f3100c, HJProductAddActivity.this.C, file, 6);
            ((w) HJProductAddActivity.this.f3101d).b(file.getAbsolutePath());
        }

        @Override // e.t.a.h.f.k.t.e
        public void onError(Throwable th) {
            HJProductAddActivity.this.j(R$string.fq_pic_compress_fail);
        }

        @Override // e.t.a.h.f.k.t.e
        public void onStart() {
        }
    }

    /* loaded from: classes2.dex */
    public class f implements View.OnClickListener {
        public f() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            e.t.a.i.k0.m.g().d().clear();
            HJProductAddActivity.super.onBackPressed();
        }
    }

    /* loaded from: classes2.dex */
    public class g implements CompoundButton.OnCheckedChangeListener {
        public g() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
            HJProductAddActivity.this.f(z);
            if (z) {
                HJProductAddActivity.this.w.setEnabled(HJProductAddActivity.this.l0() && !TextUtils.isEmpty(HJProductAddActivity.this.q.getText().toString().trim()));
                return;
            }
            HJProductAddActivity.this.w.setEnabled(HJProductAddActivity.this.l0());
        }
    }

    /* loaded from: classes2.dex */
    public class h implements CompoundButton.OnCheckedChangeListener {
        public h(HJProductAddActivity hJProductAddActivity) {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
            SysConfigInfoManager.getInstance().setCheckedProductProtocol(z);
        }
    }

    /* loaded from: classes2.dex */
    public class i extends SimpleRxObserver<Integer> {
        public i() {
        }

        /* renamed from: a */
        public void accept(Integer num) {
            int intValue = num.intValue();
            if (num.intValue() <= 0) {
                intValue = 0;
            }
            TextView textView = HJProductAddActivity.this.r;
            textView.setText(intValue + "/20");
        }
    }

    /* loaded from: classes2.dex */
    public class j implements f.a.a0.h<CharSequence, Integer> {
        public j(HJProductAddActivity hJProductAddActivity) {
        }

        /* renamed from: a */
        public Integer apply(CharSequence charSequence) throws Exception {
            return Integer.valueOf(charSequence.toString().trim().length());
        }
    }

    /* loaded from: classes2.dex */
    public class k extends SimpleRxObserver<Integer> {
        public k() {
        }

        /* renamed from: a */
        public void accept(Integer num) {
            int intValue = num.intValue();
            if (num.intValue() <= 0) {
                intValue = 0;
            }
            TextView textView = HJProductAddActivity.this.s;
            textView.setText(intValue + "/50");
        }
    }

    /* loaded from: classes2.dex */
    public class l implements f.a.a0.h<CharSequence, Integer> {
        public l(HJProductAddActivity hJProductAddActivity) {
        }

        /* renamed from: a */
        public Integer apply(CharSequence charSequence) throws Exception {
            return Integer.valueOf(charSequence.toString().trim().length());
        }
    }

    /* loaded from: classes2.dex */
    public class m implements TextView.OnEditorActionListener {
        public m(HJProductAddActivity hJProductAddActivity) {
        }

        @Override // android.widget.TextView.OnEditorActionListener
        public boolean onEditorAction(TextView textView, int i2, KeyEvent keyEvent) {
            return keyEvent.getKeyCode() == 66;
        }
    }

    /* loaded from: classes2.dex */
    public class n implements f.a.a0.e<Boolean> {
        public n() {
        }

        /* renamed from: a */
        public void accept(Boolean bool) throws Exception {
            HJProductAddActivity.this.w.setEnabled(bool.booleanValue());
        }
    }

    /* loaded from: classes2.dex */
    public class o implements f.a.a0.f<CharSequence, CharSequence, CharSequence, CharSequence, Boolean> {
        public o() {
        }

        public Boolean a(CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, CharSequence charSequence4) throws Exception {
            boolean z = false;
            boolean z2 = !TextUtils.isEmpty(charSequence.toString().trim()) && !TextUtils.isEmpty(charSequence2.toString().trim()) && !TextUtils.isEmpty(charSequence3);
            boolean z3 = HJProductAddActivity.this.z.isChecked() ? !TextUtils.isEmpty(charSequence4) : true;
            if (z2 && z3) {
                z = true;
            }
            return Boolean.valueOf(z);
        }
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public int B() {
        return R$layout.fq_hj_activity_product_add;
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void G() {
        super.G();
        this.z.setOnCheckedChangeListener(new g());
        this.B.setOnCheckedChangeListener(new h(this));
        e.t.a.h.f.k.a0.d.a.a(this.n).c(new j(this)).b(f.a.x.c.a.a()).a(f.a.x.c.a.a()).a((r) new i());
        e.t.a.h.f.k.a0.d.a.a(this.o).c(new l(this)).b(f.a.x.c.a.a()).a(f.a.x.c.a.a()).a((r) new k());
        this.o.setOnEditorActionListener(new m(this));
        f.a.m.a(e.t.a.h.f.k.a0.d.a.a(this.n), e.t.a.h.f.k.a0.d.a.a(this.o), e.t.a.h.f.k.a0.d.a.a(this.p), e.t.a.h.f.k.a0.d.a.a(this.q), new o()).a(f.a.x.c.a.a()).a((q) bindToLifecycle()).b(new n());
        this.C.setOnClickListener(new a());
        this.w.setOnClickListener(new b());
        this.x.setOnClickListener(new c());
        this.v.setOnClickListener(new d());
    }

    @Override // e.t.a.h.f.g.p
    public void H() {
        e.t.a.i.k0.m.g().d().clear();
        j(R$string.fq_submit_suc);
        setResult(-1);
        finish();
    }

    @Override // e.t.a.h.f.g.p
    public void T() {
    }

    public final HJProductEntity h0() {
        HJProductEntity hJProductEntity = new HJProductEntity();
        hJProductEntity.name = this.n.getText().toString().trim();
        hJProductEntity.description = this.o.getText().toString().trim();
        hJProductEntity.price = j(this.p.getText().toString().trim());
        String str = "1";
        hJProductEntity.isPromotion = this.z.isChecked() ? str : "0";
        hJProductEntity.promotionPrice = j(this.q.getText().toString().trim());
        if (!this.A.isChecked()) {
            str = "0";
        }
        hJProductEntity.isPutAway = str;
        hJProductEntity.image = this.F;
        return hJProductEntity;
    }

    public final String i0() {
        return this.f3100c.getPackageName() + ".provider";
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void initView(Bundle bundle) {
        i(R$string.fq_hj_live_product_manage);
        this.D = (HJProductEntity) getIntent().getParcelableExtra(ConstantUtils.RESULT_ITEM);
        this.n = (EditText) findViewById(R$id.et_product_name);
        this.o = (EditText) findViewById(R$id.et_product_desc);
        this.p = (EditText) findViewById(R$id.et_product_price);
        this.q = (EditText) findViewById(R$id.et_promotion_price);
        this.r = (TextView) findViewById(R$id.tv_name_num);
        this.s = (TextView) findViewById(R$id.tv_desc_num);
        this.t = (TextView) findViewById(R$id.tv_promotion_price_title);
        this.u = (TextView) findViewById(R$id.tv_content_manage_title);
        this.v = (TextView) findViewById(R$id.tv_content_manage);
        this.w = (TextView) findViewById(R$id.tv_submit_modify);
        this.z = (CheckBox) findViewById(R$id.cb_promotion);
        this.A = (CheckBox) findViewById(R$id.cb_up_shelf);
        this.B = (CheckBox) findViewById(R$id.cb_protocol);
        this.C = (ImageView) findViewById(R$id.iv_product_cover);
        this.x = (TextView) findViewById(R$id.tv_protocol);
        this.y = (TextView) findViewById(R$id.tv_promotion_price_tips);
        this.I = new ArrayList();
        this.J = new ArrayList();
        this.x.setText(Html.fromHtml(getString(R$string.fq_hj_product_manage_protocol)));
        this.B.setChecked(SysConfigInfoManager.getInstance().isCheckedProductProtocol());
        k0();
        HJProductEntity hJProductEntity = this.D;
        if (hJProductEntity != null) {
            this.F = hJProductEntity.image;
            boolean isPromotionFlag = hJProductEntity.isPromotionFlag();
            this.n.setText(this.D.name);
            this.o.setText(this.D.description);
            this.p.setText(AppUtils.formatDisplayPrice(this.D.price, false));
            this.z.setChecked(isPromotionFlag);
            this.A.setChecked(this.D.isPutAwayFlag());
            GlideUtils.loadRoundCornersImage(this.f3100c, this.C, this.D.image, 6, R$drawable.fq_ic_hj_cover_default);
            ((w) this.f3101d).a(this.D.id);
            f(isPromotionFlag);
            if (isPromotionFlag) {
                this.q.setText(AppUtils.formatDisplayPrice(this.D.promotionPrice, false));
            } else {
                this.q.setText("");
            }
        } else {
            f(false);
            k(0);
        }
    }

    public final HJProductEntity j0() {
        HJProductEntity h0 = h0();
        h0.id = this.D.id;
        return h0;
    }

    public final void k0() {
        this.E = new e.t.a.h.f.k.w.e.d.b(this.f3099b);
        this.E.a(new e.t.a.h.f.k.w.e.a.a(true, i0()));
        this.G = AppUtils.getUploadPicPath();
        this.H = new File(this.G, "tempProductImg.jpg");
    }

    public final boolean l0() {
        return !TextUtils.isEmpty(this.n.getText().toString().trim()) && !TextUtils.isEmpty(this.o.getText().toString().trim()) && !TextUtils.isEmpty(this.p.getText().toString().trim());
    }

    public final boolean m0() {
        String trim = this.n.getText().toString().trim();
        String trim2 = this.o.getText().toString().trim();
        String trim3 = this.p.getText().toString().trim();
        String trim4 = this.q.getText().toString().trim();
        List<String> list = this.I;
        boolean z = list != null && !list.isEmpty();
        if (this.D == null) {
            return !TextUtils.isEmpty(trim) || !TextUtils.isEmpty(trim2) || !TextUtils.isEmpty(trim3) || !TextUtils.isEmpty(trim4) || this.z.isChecked() || this.A.isChecked() || !TextUtils.isEmpty(this.F) || z;
        }
        String str = "1";
        String str2 = this.z.isChecked() ? str : "0";
        if (!this.A.isChecked()) {
            str = "0";
        }
        String formatDisplayPrice = AppUtils.formatDisplayPrice(this.D.price, false);
        AppUtils.formatDisplayPrice(this.D.promotionPrice, false);
        return !TextUtils.equals(trim, this.D.name) || !TextUtils.equals(trim2, this.D.description) || !TextUtils.equals(trim3, formatDisplayPrice) || !TextUtils.equals(str2, this.D.isPromotion) || !TextUtils.equals(str, this.D.isPutAway) || !TextUtils.equals(this.F, this.D.image) || z;
    }

    public void n0() {
        Uri c2 = this.E.c();
        if (c2 == null) {
            j(R$string.fq_pic_take_fail);
        } else {
            a(c2);
        }
    }

    @Override // android.support.v4.app.FragmentActivity, android.app.Activity
    public void onActivityResult(int i2, int i3, Intent intent) {
        super.onActivityResult(i2, i3, intent);
        if (i3 == -1) {
            if (i2 == 16) {
                this.I = e.t.a.i.k0.m.g().e();
                this.J = e.t.a.i.k0.m.g().b();
                int size = this.I.size();
                if (size > 0) {
                    this.v.setText(getString(R$string.fq_hj_current_add_count, new Object[]{String.valueOf(size)}));
                }
                if (size == 0) {
                    this.v.setHint(R$string.fq_hj_add_manage_content);
                    this.v.setText("");
                }
            } else if (i2 == 69) {
                a(this.H);
            } else if (i2 == 908) {
                n0();
            } else if (i2 == 909) {
                a(intent);
            }
        }
    }

    @Override // android.support.v4.app.FragmentActivity, android.app.Activity
    public void onBackPressed() {
        if (m0()) {
            SureCancelDialog.a(null, this.f3100c.getString(R$string.fq_hj_product_change_back_tips), this.f3100c.getString(R$string.fq_btn_cancel), this.f3100c.getString(R$string.fq_btn_confirm), R$color.fq_text_black, true, null, new f()).show(getSupportFragmentManager());
            return;
        }
        e.t.a.i.k0.m.g().d().clear();
        super.onBackPressed();
    }

    @Override // e.t.a.h.f.g.p
    public void d(int i2) {
        k(i2);
    }

    public final void f(boolean z) {
        this.t.setTextColor(ContextCompat.getColor(this.f3100c, z ? R$color.fq_text_black : R$color.fq_text_gray));
        this.q.setEnabled(z);
        int i2 = 8;
        this.y.setVisibility(z ? 8 : 0);
        EditText editText = this.q;
        if (z) {
            i2 = 0;
        }
        editText.setVisibility(i2);
    }

    public final String j(String str) {
        double d2;
        double string2Double = NumberUtils.string2Double(str);
        if (SysConfigInfoManager.getInstance().isEnableExchangeProportion()) {
            d2 = NumberUtils.mul(string2Double, 100.0d);
        } else {
            d2 = new BigDecimal(Double.toString(NumberUtils.mul(string2Double, 100.0d))).divide(new BigDecimal(10)).doubleValue();
        }
        return String.valueOf(new Double(d2).longValue());
    }

    public final void k(int i2) {
        this.u.setText(Html.fromHtml(getString(R$string.fq_hj_add_product_content_manage, new Object[]{String.valueOf(i2)})));
    }

    @Override // e.t.a.h.f.g.p
    public void o() {
        j(R$string.fq_pic_upload_fail);
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public w z() {
        return new w(this.f3100c, this);
    }

    public final boolean k(String str) {
        if (str == null || TextUtils.isEmpty(str)) {
            return false;
        }
        String[] split = str.split("\\.");
        String lowerCase = split[split.length - 1].toLowerCase();
        return lowerCase.equals("jpg") || lowerCase.equals("jpeg") || lowerCase.equals("png");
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

    public final void a(@NonNull Uri uri) {
        UCrop.of(uri, Uri.fromFile(this.H)).withAspectRatio(1.0f, 1.0f).withMaxResultSize(1080, 1080).start(this.f3099b);
    }

    public final void a(File file) {
        if (file == null || !file.exists()) {
            j(R$string.fq_pic_compress_fail);
            return;
        }
        try {
            d.b c2 = e.t.a.h.f.k.t.d.c(this);
            c2.a(file);
            c2.a(50);
            c2.a(this.G);
            c2.a(new e());
            c2.b();
        } catch (Exception e2) {
            e2.printStackTrace();
            j(R$string.fq_pic_compress_fail);
        }
    }

    @Override // e.t.a.h.f.g.p
    public void a(UploadFileEntity uploadFileEntity) {
        if (uploadFileEntity == null) {
            j(R$string.fq_pic_upload_fail);
        } else {
            this.F = uploadFileEntity.getFilename();
        }
    }
}
