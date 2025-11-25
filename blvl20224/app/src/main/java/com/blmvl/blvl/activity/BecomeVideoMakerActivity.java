package com.blmvl.blvl.activity;

import android.os.Bundle;
import android.support.v4.app.NotificationCompat;
import android.support.v7.widget.RecyclerView;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.widget.TextView;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.blmvl.blvl.adapter.VideoMakerConditionsAdapter;
import com.blmvl.blvl.bean.AppUser;
import com.blmvl.blvl.bean.UserBean;
import com.blmvl.blvl.bean.VideoMakerConditionsBean;
import com.blmvl.blvl.event.VideoMakerApplySuccessEvent;
import e.c.a.i.d;
import e.f.a.d.d0;
import e.f.a.d.m0;
import e.f.a.d.s;
import e.k.a.g;
import h.a.a.c;
import java.util.List;
import me.pzyhe.gdlrup.R;

/* loaded from: classes.dex */
public class BecomeVideoMakerActivity extends AbsActivity implements View.OnClickListener {

    /* renamed from: b  reason: collision with root package name */
    public TextView f196b;

    /* renamed from: c  reason: collision with root package name */
    public TextView f197c;

    /* renamed from: d  reason: collision with root package name */
    public TextView f198d;

    /* renamed from: e  reason: collision with root package name */
    public RecyclerView f199e;

    /* renamed from: f  reason: collision with root package name */
    public VideoMakerConditionsAdapter f200f;

    /* renamed from: g  reason: collision with root package name */
    public TextView f201g;

    /* renamed from: h  reason: collision with root package name */
    public TextView f202h;

    /* renamed from: i  reason: collision with root package name */
    public TextView f203i;
    public TextView j;
    public TextView k;

    /* loaded from: classes.dex */
    public class a extends e.c.a.i.a {
        public a() {
        }

        @Override // e.c.a.i.a
        public void onSuccess(String str, String str2, boolean z, boolean z2) {
            List<VideoMakerConditionsBean> parseArray;
            super.onSuccess(str, str2, z, z2);
            try {
                if (!(TextUtils.isEmpty(str) || (parseArray = JSON.parseArray(str, VideoMakerConditionsBean.class)) == null || parseArray.isEmpty())) {
                    BecomeVideoMakerActivity.this.f200f.refreshAddItems(parseArray);
                    BecomeVideoMakerActivity.this.f201g.setVisibility(0);
                    for (VideoMakerConditionsBean videoMakerConditionsBean : parseArray) {
                        if (videoMakerConditionsBean.getReached() == 1) {
                            BecomeVideoMakerActivity.this.f201g.setEnabled(true);
                            return;
                        }
                    }
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    /* loaded from: classes.dex */
    public class b extends e.c.a.i.a {
        public b() {
        }

        @Override // e.c.a.i.a
        public void onError() {
            super.onError();
            BecomeVideoMakerActivity becomeVideoMakerActivity = BecomeVideoMakerActivity.this;
            m0.c(becomeVideoMakerActivity, becomeVideoMakerActivity.getString(R.string.str_apply_fail));
        }

        @Override // e.c.a.i.a
        public void onException(int i2, String str) {
            super.onException(i2, str);
            if (!TextUtils.isEmpty(str)) {
                m0.c(BecomeVideoMakerActivity.this, str);
                return;
            }
            BecomeVideoMakerActivity becomeVideoMakerActivity = BecomeVideoMakerActivity.this;
            m0.c(becomeVideoMakerActivity, becomeVideoMakerActivity.getString(R.string.str_apply_fail));
        }

        @Override // e.c.a.i.a
        public void onSuccess(String str, String str2, boolean z, boolean z2) {
            super.onSuccess(str, str2, z, z2);
            try {
                if (!TextUtils.isEmpty(str)) {
                    JSONObject parseObject = JSON.parseObject(str);
                    int intValue = parseObject.getIntValue("status");
                    UserBean user = AppUser.getInstance().getUser();
                    if (user != null) {
                        user.setAuth_status(intValue);
                    }
                    AppUser.getInstance().setUser(user);
                    String string = parseObject.getString(NotificationCompat.CATEGORY_MESSAGE);
                    if (!TextUtils.isEmpty(string)) {
                        m0.c(BecomeVideoMakerActivity.this, string);
                    }
                    c.d().a(new VideoMakerApplySuccessEvent());
                    s.a(BecomeVideoMakerActivity.this, VideoMakerApplySubmitResultActivity.class);
                }
                BecomeVideoMakerActivity.this.finish();
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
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
        d.a(new b());
    }

    public final void N() {
        d.w(new a());
    }

    public final void Q() {
        this.f196b = (TextView) findViewById(R.id.tv_privilege_1);
        this.f197c = (TextView) findViewById(R.id.tv_privilege_2);
        this.f198d = (TextView) findViewById(R.id.tv_privilege_3);
        TextView textView = (TextView) findViewById(R.id.tv_privilege_4);
        this.f199e = (RecyclerView) findViewById(R.id.recyclerView);
        this.f201g = (TextView) findViewById(R.id.btn_apply);
        this.f201g.setText("申請成為UP主");
        this.f201g.setVisibility(8);
        this.f201g.setEnabled(false);
        this.f201g.setOnClickListener(this);
        this.f202h = (TextView) findViewById(R.id.tv_what_video_maker);
        this.f202h.setText("什麼是菠蘿UP主？");
        this.f203i = (TextView) findViewById(R.id.tv_video_maker_privilege_hint);
        this.f203i.setText("菠蘿UP主是官方認證的優質視頻發布者，UP主享有特權：");
        this.j = (TextView) findViewById(R.id.tv_how_become_video_maker_hint);
        this.j.setText("如何成為菠蘿UP主？");
        this.k = (TextView) findViewById(R.id.tv_meet_to_conditions_hint);
        this.k.setText("滿足以下條件即可申請成為菠蘿UP主");
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        G();
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    public int z() {
        return R.layout.activity_becocme_video_maker;
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    public void a(Bundle bundle) {
        i(R.mipmap.ic_back_white);
        C();
        Q();
        String string = getString(R.string.str_privilege_1_hint);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) string);
        spannableStringBuilder.setSpan(new ForegroundColorSpan(-3041452), 16, string.length(), 33);
        this.f196b.setText(spannableStringBuilder);
        String string2 = getString(R.string.str_privilege_2_hint);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
        spannableStringBuilder2.append((CharSequence) string2);
        spannableStringBuilder2.setSpan(new ForegroundColorSpan(-3041452), 4, 7, 33);
        this.f197c.setText(spannableStringBuilder2);
        String string3 = getString(R.string.str_privilege_3_hint);
        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
        spannableStringBuilder3.append((CharSequence) string3);
        spannableStringBuilder3.setSpan(new ForegroundColorSpan(-3041452), 2, string3.length(), 33);
        this.f198d.setText(spannableStringBuilder3);
        this.f199e.setLayoutManager(d0.a(this));
        this.f200f = new VideoMakerConditionsAdapter();
        this.f199e.setAdapter(this.f200f);
        N();
    }
}
