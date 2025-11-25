package com.blmvl.blvl.activity;

import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.support.v4.app.NotificationCompat;
import android.text.TextUtils;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.blmvl.blvl.activity.EditProfileActivity;
import com.blmvl.blvl.bean.AppUser;
import com.blmvl.blvl.bean.UserBean;
import com.blmvl.blvl.event.UserInfoChangeEvent;
import com.luck.picture.lib.PictureSelector;
import com.luck.picture.lib.config.PictureMimeType;
import com.lzy.okgo.OkGo;
import com.lzy.okgo.callback.StringCallback;
import com.lzy.okgo.model.Response;
import com.lzy.okgo.request.PostRequest;
import com.makeramen.roundedimageview.RoundedImageView;
import e.c.a.k.e0;
import e.c.a.k.n;
import e.c.a.k.p;
import e.c.a.k.s;
import e.c.a.k.v;
import e.f.a.d.c0;
import e.f.a.d.m0;
import java.io.File;
import me.pzyhe.gdlrup.R;

/* loaded from: classes.dex */
public class EditProfileActivity extends AbsActivity {

    /* renamed from: b  reason: collision with root package name */
    public ImageView f264b;

    /* renamed from: c  reason: collision with root package name */
    public TextView f265c;

    /* renamed from: d  reason: collision with root package name */
    public RoundedImageView f266d;

    /* renamed from: e  reason: collision with root package name */
    public RelativeLayout f267e;

    /* renamed from: f  reason: collision with root package name */
    public EditText f268f;

    /* renamed from: g  reason: collision with root package name */
    public EditText f269g;

    /* renamed from: h  reason: collision with root package name */
    public UserBean f270h;

    /* renamed from: i  reason: collision with root package name */
    public Dialog f271i;
    public c0 j;
    public Runnable k = new Runnable() { // from class: e.c.a.c.s2
        @Override // java.lang.Runnable
        public final void run() {
            EditProfileActivity.this.V();
        }
    };

    /* loaded from: classes.dex */
    public class a implements p.b {
        public a() {
        }

        @Override // e.c.a.k.p.d
        public void a(Dialog dialog, String str) {
            EditProfileActivity.this.U();
        }

        @Override // e.c.a.k.p.b
        public void b() {
            EditProfileActivity.this.finish();
        }
    }

    /* loaded from: classes.dex */
    public class b extends e.c.a.h.a<UserBean> {
        public b() {
        }

        public void a(UserBean userBean) {
            EditProfileActivity.this.f270h = userBean;
            EditProfileActivity.this.a(userBean);
        }
    }

    /* loaded from: classes.dex */
    public class c extends StringCallback {
        public c() {
        }

        @Override // com.lzy.okgo.callback.AbsCallback, com.lzy.okgo.callback.Callback
        public void onError(Response<String> response) {
            super.onError(response);
            EditProfileActivity.this.a0();
        }

        @Override // com.lzy.okgo.callback.Callback
        public void onSuccess(Response<String> response) {
            try {
                JSONObject parseObject = JSON.parseObject(response.body());
                if (parseObject == null || !parseObject.containsKey("code") || parseObject.getInteger("code").intValue() != 1) {
                    EditProfileActivity.this.a0();
                } else {
                    String string = parseObject.getString(NotificationCompat.CATEGORY_MESSAGE);
                    if (!TextUtils.isEmpty(string)) {
                        EditProfileActivity.this.h(string);
                    } else {
                        EditProfileActivity.this.a0();
                    }
                }
            } catch (Exception unused) {
                EditProfileActivity.this.a0();
            }
        }
    }

    /* loaded from: classes.dex */
    public class d extends e.c.a.i.a {
        public d() {
        }

        @Override // e.c.a.i.a
        public void onError() {
            super.onError();
            EditProfileActivity.this.a0();
        }

        @Override // e.c.a.i.a
        public void onException(int i2, String str) {
            super.onException(i2, str);
            if (!TextUtils.isEmpty(str)) {
                m0.c(EditProfileActivity.this, str);
            }
            EditProfileActivity.this.a0();
        }

        @Override // e.c.a.i.a
        public void onNetworkError() {
            super.onNetworkError();
            EditProfileActivity.this.a0();
        }

        @Override // e.c.a.i.a
        public void onSuccess(String str, String str2, boolean z, boolean z2) {
            try {
                p.a(EditProfileActivity.this.f271i);
                m0.c(EditProfileActivity.this, EditProfileActivity.this.getString(R.string.edit_profile_avatar_success));
                UserBean user = AppUser.getInstance().getUser();
                if (user != null) {
                    user.setAvatar_url(JSON.parseObject(str).getString(NotificationCompat.CATEGORY_MESSAGE));
                }
                AppUser.getInstance().setUser(user);
                h.a.a.c.d().a(new UserInfoChangeEvent());
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    /* loaded from: classes.dex */
    public class e extends e.c.a.i.a {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ String f276a;

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ String f277b;

        public e(String str, String str2) {
            this.f276a = str;
            this.f277b = str2;
        }

        @Override // e.c.a.i.a
        public void onError() {
            super.onError();
            p.a(EditProfileActivity.this.f271i);
        }

        @Override // e.c.a.i.a
        public void onException(int i2, String str) {
            super.onException(i2, str);
            try {
                p.a(EditProfileActivity.this.f271i);
                if (!TextUtils.isEmpty(str)) {
                    m0.c(EditProfileActivity.this, str);
                } else {
                    m0.c(EditProfileActivity.this, n.a((int) R.string.mod_fail));
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }

        @Override // e.c.a.i.a
        public void onNetworkError() {
            super.onNetworkError();
            p.a(EditProfileActivity.this.f271i);
        }

        @Override // e.c.a.i.a
        public void onSuccess(String str, String str2, boolean z, boolean z2) {
            try {
                p.a(EditProfileActivity.this.f271i);
                UserBean user = AppUser.getInstance().getUser();
                user.setNickname(this.f276a);
                user.setPerson_signnatrue(this.f277b);
                AppUser.getInstance().setUser(user);
                m0.c(EditProfileActivity.this, EditProfileActivity.this.getString(R.string.mod_success));
                h.a.a.c.d().a(new UserInfoChangeEvent());
                EditProfileActivity.this.finish();
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    public final void G() {
        if (R()) {
            p.a(this, getString(R.string.str_personal_info_update_hint), n.a((int) R.string.str_no_save), n.a((int) R.string.str_save), true, false, new a());
        } else {
            finish();
        }
    }

    public final void N() {
        e.c.a.i.d.b(new b());
    }

    public final void Q() {
        this.f264b = (ImageView) findViewById(R.id.img_back);
        TextView textView = (TextView) findViewById(R.id.tv_title);
        this.f265c = (TextView) findViewById(R.id.tv_sub_title);
        this.f266d = (RoundedImageView) findViewById(R.id.img_avatar);
        this.f267e = (RelativeLayout) findViewById(R.id.layout_avatar);
        this.f268f = (EditText) findViewById(R.id.et_name);
        LinearLayout linearLayout = (LinearLayout) findViewById(R.id.layout_name);
        this.f269g = (EditText) findViewById(R.id.et_sign);
        LinearLayout linearLayout2 = (LinearLayout) findViewById(R.id.layout_sign);
    }

    public final boolean R() {
        try {
            String trim = this.f268f.getText().toString().trim();
            String trim2 = this.f269g.getText().toString().trim();
            if (trim.equals(this.f270h.getNickname())) {
                if (trim2.equals(this.f270h.getPerson_signnatrue())) {
                    return false;
                }
            }
            return true;
        } catch (Exception e2) {
            e2.printStackTrace();
            return false;
        }
    }

    public final void U() {
        String trim = this.f268f.getText().toString().trim();
        if (TextUtils.isEmpty(trim)) {
            m0.c(this, getString(R.string.str_name_empty_hint));
            return;
        }
        String trim2 = this.f269g.getText().toString().trim();
        this.f271i = p.a(this, n.a((int) R.string.str_modifying));
        p.a(this, this.f271i);
        e.c.a.i.d.g(trim, trim2, new e(trim, trim2));
    }

    public final void V() {
        PictureSelector.create(this).openGallery(PictureMimeType.ofImage()).maxSelectNum(1).minSelectNum(1).imageSpanCount(4).selectionMode(1).previewImage(true).isCamera(true).isZoomAnim(true).enableCrop(true).compress(true).synOrAsy(true).isGif(false).freeStyleCropEnabled(true).circleDimmedLayer(true).showCropFrame(false).showCropGrid(false).minimumCompressSize(100).forResult(188);
    }

    public final void a0() {
        p.a(this.f271i);
        m0.c(this, getString(R.string.edit_profile_avatar_fail));
    }

    public final void h(String str) {
        e.c.a.i.d.b(str, new d());
    }

    @Override // android.support.v4.app.FragmentActivity, android.app.Activity
    public void onActivityResult(int i2, int i3, Intent intent) {
        super.onActivityResult(i2, i3, intent);
        if (i3 == -1 && i2 == 188) {
            try {
                String cutPath = PictureSelector.obtainMultipleResult(intent).get(0).getCutPath();
                s.c(this, cutPath, this.f266d);
                a(new File(cutPath));
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    @Override // com.blmvl.blvl.activity.AbsActivity, android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        e.c.a.i.d.b("updateAvatar");
        e.c.a.i.d.b("updateUserInfo");
        super.onDestroy();
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    public int z() {
        return R.layout.activity_edit_profile;
    }

    public /* synthetic */ void c(View view) {
        this.j.a(new String[]{"android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.CAMERA", "android.permission.READ_PHONE_STATE"}, this.k);
    }

    public /* synthetic */ void b(View view) {
        G();
    }

    public static void a(Context context) {
        context.startActivity(new Intent(context, EditProfileActivity.class));
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    public void a(Bundle bundle) {
        try {
            d(n.a((int) R.string.edit_profile));
            c(n.a((int) R.string.str_save));
            Q();
            this.j = new c0(this);
            this.f265c = (TextView) findViewById(R.id.tv_sub_title);
            this.f265c.setOnClickListener(new View.OnClickListener() { // from class: e.c.a.c.o
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    EditProfileActivity.this.a(view);
                }
            });
            this.f264b = (ImageView) findViewById(R.id.img_back);
            this.f264b.setOnClickListener(new View.OnClickListener() { // from class: e.c.a.c.n
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    EditProfileActivity.this.b(view);
                }
            });
            this.f267e.setOnClickListener(new View.OnClickListener() { // from class: e.c.a.c.p
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    EditProfileActivity.this.c(view);
                }
            });
            N();
            v.a("BL_EDIT_PROFILE_PAGE");
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public /* synthetic */ void a(View view) {
        U();
    }

    public final void a(UserBean userBean) {
        if (userBean != null) {
            try {
                s.b(this, userBean.getAvatar_url(), this.f266d);
                this.f268f.setText(userBean.getNickname());
                this.f269g.setText(userBean.getPerson_signnatrue());
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    public final void a(File file) {
        String b2 = e0.b();
        if (!TextUtils.isEmpty(b2)) {
            this.f271i = p.a(this, n.a((int) R.string.str_setting_ing));
            p.a(this, this.f271i);
            ((PostRequest) OkGo.post(b2).params(e0.a(file))).execute(new c());
        }
    }
}
