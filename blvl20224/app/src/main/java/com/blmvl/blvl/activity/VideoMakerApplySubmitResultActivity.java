package com.blmvl.blvl.activity;

import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.widget.TextView;
import com.blmvl.blvl.activity.VideoMakerApplySubmitResultActivity;
import com.blmvl.blvl.bean.AppUser;
import e.k.a.g;
import me.pzyhe.gdlrup.R;

/* loaded from: classes.dex */
public class VideoMakerApplySubmitResultActivity extends AbsActivity {

    /* renamed from: b  reason: collision with root package name */
    public TextView f608b;

    /* renamed from: c  reason: collision with root package name */
    public TextView f609c;

    /* renamed from: d  reason: collision with root package name */
    public TextView f610d;

    /* renamed from: e  reason: collision with root package name */
    public TextView f611e;

    /* renamed from: f  reason: collision with root package name */
    public TextView f612f;

    /* renamed from: g  reason: collision with root package name */
    public TextView f613g;

    /* renamed from: h  reason: collision with root package name */
    public TextView f614h;

    /* renamed from: i  reason: collision with root package name */
    public TextView f615i;

    @Override // com.blmvl.blvl.activity.AbsActivity
    public void B() {
        g b2 = g.b(this);
        b2.D();
        b2.b(true, 0.2f);
        b2.c(R.color.white);
        b2.w();
    }

    public final void G() {
        this.f608b = (TextView) findViewById(R.id.btn_finish);
        this.f609c = (TextView) findViewById(R.id.tv_title);
        this.f610d = (TextView) findViewById(R.id.tv_sub_title);
        this.f611e = (TextView) findViewById(R.id.tv_privilege_1);
        this.f612f = (TextView) findViewById(R.id.tv_privilege_2);
        this.f613g = (TextView) findViewById(R.id.tv_privilege_3);
        TextView textView = (TextView) findViewById(R.id.tv_privilege_4);
        this.f608b.setOnClickListener(new View.OnClickListener() { // from class: e.c.a.c.j2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                VideoMakerApplySubmitResultActivity.this.a(view);
            }
        });
        this.f614h = (TextView) findViewById(R.id.tv_what_video_maker);
        this.f615i = (TextView) findViewById(R.id.tv_video_maker_privilege_hint);
        this.f614h.setText("什麼是菠蘿UP主？");
        this.f615i.setText("菠蘿UP主是官方認證的優質視頻發布者，UP主享有特權：");
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    public void a(Bundle bundle) {
        G();
        try {
            String string = getString(R.string.str_privilege_1_hint);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) string);
            spannableStringBuilder.setSpan(new ForegroundColorSpan(-3041452), 16, string.length(), 33);
            this.f611e.setText(spannableStringBuilder);
            String string2 = getString(R.string.str_privilege_2_hint);
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            spannableStringBuilder2.append((CharSequence) string2);
            spannableStringBuilder2.setSpan(new ForegroundColorSpan(-3041452), 4, 7, 33);
            this.f612f.setText(spannableStringBuilder2);
            String string3 = getString(R.string.str_privilege_3_hint);
            SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
            spannableStringBuilder3.append((CharSequence) string3);
            spannableStringBuilder3.setSpan(new ForegroundColorSpan(-3041452), 2, string3.length(), 33);
            this.f613g.setText(spannableStringBuilder3);
            int auth_status = AppUser.getInstance().getUser().getAuth_status();
            if (auth_status == 1) {
                this.f609c.setText("申請已提交，正在審核中");
                this.f610d.setText("請耐心等待官方審核消息或可直接聯繫官方客服");
            } else if (auth_status == 3) {
                this.f609c.setText("賬號已被禁用");
                this.f610d.setText("有疑問可聯繫官方客服");
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    public int z() {
        return R.layout.activity_video_maker_home_apply_submit_result;
    }

    public /* synthetic */ void a(View view) {
        finish();
    }
}
