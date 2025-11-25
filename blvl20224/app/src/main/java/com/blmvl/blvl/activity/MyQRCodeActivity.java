package com.blmvl.blvl.activity;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.alibaba.fastjson.util.AntiCollisionHashMap;
import com.blmvl.blvl.activity.MyQRCodeActivity;
import com.blmvl.blvl.bean.AppUser;
import d.a.a.a.a;
import d.a.a.b.b;
import e.c.a.k.n;
import e.c.a.k.v;
import e.f.a.d.e0;
import e.f.a.d.m0;
import e.f.a.d.s;
import e.k.a.g;
import me.pzyhe.gdlrup.R;

/* loaded from: classes.dex */
public class MyQRCodeActivity extends AbsActivity implements View.OnClickListener {

    /* renamed from: b  reason: collision with root package name */
    public TextView f375b;

    /* renamed from: c  reason: collision with root package name */
    public TextView f376c;

    /* renamed from: d  reason: collision with root package name */
    public ImageView f377d;

    /* renamed from: e  reason: collision with root package name */
    public TextView f378e;

    /* renamed from: f  reason: collision with root package name */
    public TextView f379f;

    /* renamed from: g  reason: collision with root package name */
    public TextView f380g;

    /* renamed from: h  reason: collision with root package name */
    public int f381h = 0;

    /* renamed from: i  reason: collision with root package name */
    public int f382i = 0;
    public View j;

    public static void a(Context context) {
        s.a(context, MyQRCodeActivity.class);
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    public void B() {
        super.B();
        g b2 = g.b(this);
        b2.D();
        b2.c(false);
        b2.c(R.color.white);
        b2.w();
    }

    public final void G() {
        this.f375b = (TextView) findViewById(R.id.tv_sub_title);
        this.f376c = (TextView) findViewById(R.id.tv_aff_code);
        this.f377d = (ImageView) findViewById(R.id.img_aff_code);
        this.f378e = (TextView) findViewById(R.id.btn_save_img);
        this.f379f = (TextView) findViewById(R.id.btn_copy_link);
        this.f380g = (TextView) findViewById(R.id.btn_get_promote_method);
    }

    public /* synthetic */ void N() {
        b(this.j);
    }

    public final void Q() {
        try {
            String share_url = AppUser.getInstance().getUser().getShare_url();
            a(this.j, this.f381h, this.f382i);
            ((ImageView) this.j.findViewById(R.id.img_qr_code)).setImageBitmap(b.a(share_url, a.a(this, 80.0f), -16777216, BitmapFactory.decodeResource(getResources(), R.mipmap.ic_launcher)));
            new Handler().post(new Runnable() { // from class: e.c.a.c.l0
                @Override // java.lang.Runnable
                public final void run() {
                    MyQRCodeActivity.this.N();
                }
            });
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public final void R() {
        try {
            if (this.f381h == 0) {
                this.f381h = e0.b(this);
                this.f382i = e0.a(this);
            }
            if (this.j == null) {
                this.j = LayoutInflater.from(this).inflate(R.layout.view_save_share_img, (ViewGroup) null, false);
            }
            if (!(AppUser.getInstance() == null || AppUser.getInstance().getUser() == null)) {
                ((TextView) this.j.findViewById(R.id.tv_invite_code)).setText(String.format("%s：%s", getString(R.string.str_my_promote_code), AppUser.getInstance().getUser().getAff_code()));
                ((TextView) this.j.findViewById(R.id.tv_hint)).setText(String.format("%s%s", getString(R.string.str_invite_hint), AppUser.getInstance().getUser().getShare_url()));
            }
            Q();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public final void b(View view) {
        try {
            Bitmap a2 = a(view);
            if (e.c.a.k.g.a(a2, "boluo_" + System.currentTimeMillis() + ".png", this)) {
                m0.c(this, n.a((int) R.string.save_success));
            }
            view.destroyDrawingCache();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == R.id.tv_sub_title) {
            InviteRecordActivity.a(this);
        } else if (view.getId() == R.id.btn_get_promote_method) {
            PromoteMethodActivity.a(this);
        } else if (view.getId() == R.id.btn_copy_link) {
            try {
                ((ClipboardManager) getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("boluo_share", AppUser.getInstance().getUser().getShare_text()));
                m0.c(this, n.a((int) R.string.copy_success));
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        } else if (view.getId() == R.id.btn_save_img) {
            R();
        }
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    public int z() {
        return R.layout.activity_my_qrcode;
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    public void a(Bundle bundle) {
        try {
            G();
            i(R.mipmap.ic_back_white);
            a(R.color.color_4e3a48, true, false);
            k(R.color.white);
            j(R.color.white);
            d(getString(R.string.str_my_qrcode));
            c(getString(R.string.str_invite_record));
            this.f376c.setText(String.format("%s：%s", getString(R.string.str_my_promote_code), AppUser.getInstance().getUser().getAff_code()));
            this.f375b.setOnClickListener(this);
            this.f379f.setOnClickListener(this);
            this.f378e.setOnClickListener(this);
            this.f380g.setOnClickListener(this);
            this.f377d.setImageBitmap(b.a(AppUser.getInstance().getUser().getShare_url(), a.a(this, 100.0f), -16777216, BitmapFactory.decodeResource(getResources(), R.mipmap.ic_launcher)));
            v.a("BL_MY_QRCODE_PAGE");
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public final void a(View view, int i2, int i3) {
        try {
            view.layout(0, 0, i2, i3);
            view.measure(View.MeasureSpec.makeMeasureSpec(i2, AntiCollisionHashMap.MAXIMUM_CAPACITY), View.MeasureSpec.makeMeasureSpec(10000, Integer.MIN_VALUE));
            view.layout(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight());
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public final Bitmap a(View view) {
        int width = view.getWidth();
        int height = view.getHeight();
        Bitmap createBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        canvas.drawColor(-1);
        view.layout(0, 0, width, height);
        view.draw(canvas);
        return createBitmap;
    }
}
