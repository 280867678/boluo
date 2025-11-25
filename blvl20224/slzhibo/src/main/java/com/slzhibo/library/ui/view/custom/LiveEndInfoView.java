package com.slzhibo.library.ui.view.custom;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.support.annotation.Nullable;
import android.support.v4.content.ContextCompat;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.slzhibo.library.R$color;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.model.AnchorEntity;
import com.slzhibo.library.model.LiveEndEntity;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.NumberUtils;
import com.slzhibo.library.utils.SysConfigInfoManager;
import e.t.a.i.e0;
import e.t.a.i.i;

/* loaded from: classes2.dex */
public class LiveEndInfoView extends RelativeLayout implements View.OnClickListener {

    /* renamed from: b  reason: collision with root package name */
    public Context f3847b;

    /* renamed from: c  reason: collision with root package name */
    public ImageView f3848c;

    /* renamed from: d  reason: collision with root package name */
    public TextView f3849d;

    /* renamed from: e  reason: collision with root package name */
    public TextView f3850e;

    /* renamed from: f  reason: collision with root package name */
    public TextView f3851f;

    /* renamed from: g  reason: collision with root package name */
    public TextView f3852g;

    /* renamed from: h  reason: collision with root package name */
    public TextView f3853h;

    /* renamed from: i  reason: collision with root package name */
    public TextView f3854i;
    public TextView j;
    public UserNickNameGradeView k;
    public AnchorEntity l;
    public a m;

    /* loaded from: classes2.dex */
    public interface a {
        void a();

        void a(View view);

        void b();
    }

    public LiveEndInfoView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f3847b = context;
        a();
    }

    private void setHeadImg(String str) {
        Context context = this.f3847b;
        GlideUtils.loadAvatar(context, this.f3848c, str, 6, ContextCompat.getColor(context, R$color.fq_colorWhite));
    }

    private void setTvId(String str) {
        this.f3849d.setText(this.f3847b.getString(R$string.fq_live_room_id, str));
    }

    private void setTvLastEndTime(String str) {
        this.f3851f.setText(this.f3847b.getString(R$string.fq_last_live_state_time, i.e(str)));
    }

    private void setTvWatchNum(String str) {
        this.f3852g.setText(str);
    }

    public final void a() {
        int i2 = 0;
        setPadding(0, (int) e0.a(26.0f), 0, 0);
        setBackground(new ColorDrawable(Color.parseColor("#B3000000")));
        RelativeLayout.inflate(this.f3847b, R$layout.fq_live_end_cover, this);
        this.f3848c = (ImageView) findViewById(R$id.iv_anchor_head);
        this.k = (UserNickNameGradeView) findViewById(R$id.user_nickname);
        this.f3849d = (TextView) findViewById(R$id.tv_anchor_id);
        this.f3850e = (TextView) findViewById(R$id.tv_attention_anchor);
        this.f3851f = (TextView) findViewById(R$id.tv_live_end_tips);
        this.f3852g = (TextView) findViewById(R$id.tv_personal);
        this.f3853h = (TextView) findViewById(R$id.tv_time);
        this.f3854i = (TextView) findViewById(R$id.tv_live_pre);
        this.j = (TextView) findViewById(R$id.tv_homepage);
        this.f3850e.setOnClickListener(this);
        this.j.setOnClickListener(this);
        findViewById(R$id.tv_home).setOnClickListener(this);
        findViewById(R$id.iv_end_back).setOnClickListener(this);
        TextView textView = this.j;
        if (!SysConfigInfoManager.getInstance().isEnableAnchorHomepage()) {
            i2 = 8;
        }
        textView.setVisibility(i2);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        a aVar;
        a aVar2;
        a aVar3;
        int id = view.getId();
        if (id == R$id.tv_home && (aVar3 = this.m) != null) {
            aVar3.a();
        }
        if (id == R$id.iv_end_back && (aVar2 = this.m) != null) {
            aVar2.b();
        }
        if (id == R$id.tv_attention_anchor && (aVar = this.m) != null) {
            aVar.a(view);
        }
        if (id == R$id.tv_homepage) {
            AppUtils.onUserHomepageListener(this.f3847b, this.l);
        }
    }

    public void setLiveEndClickListener(a aVar) {
        this.m = aVar;
    }

    public void setTvAttentionText(boolean z) {
        this.f3850e.setText(this.f3847b.getString(z ? R$string.fq_home_btn_attention_yes : R$string.fq_home_attention));
        this.f3850e.setSelected(z);
    }

    public void a(LiveEndEntity liveEndEntity) {
        int i2;
        Context context;
        if (liveEndEntity != null) {
            this.l = new AnchorEntity();
            AnchorEntity anchorEntity = this.l;
            anchorEntity.userId = liveEndEntity.userId;
            anchorEntity.avatar = liveEndEntity.avatar;
            anchorEntity.nickname = liveEndEntity.nickname;
            anchorEntity.sex = liveEndEntity.sex;
            anchorEntity.expGrade = liveEndEntity.expGrade;
            anchorEntity.role = liveEndEntity.role;
            anchorEntity.guardType = liveEndEntity.guardType;
            anchorEntity.nobilityType = liveEndEntity.nobilityType;
            anchorEntity.openId = liveEndEntity.openId;
            anchorEntity.appId = liveEndEntity.appId;
            this.k.a(liveEndEntity.nickname, R$color.fq_colorWhite, liveEndEntity.sex, liveEndEntity.expGrade, liveEndEntity.nobilityType);
            setHeadImg(liveEndEntity.avatar);
            setTvLastEndTime(liveEndEntity.startTime);
            setTvWatchNum(TextUtils.isEmpty(liveEndEntity.maxPopularity) ? "0" : AppUtils.formatOnlineUserCount(liveEndEntity.maxPopularity));
            a(liveEndEntity.startTime, liveEndEntity.endTime);
            setTvId(liveEndEntity.liveId);
            TextView textView = this.f3850e;
            if (liveEndEntity.isAttention()) {
                context = this.f3847b;
                i2 = R$string.fq_home_btn_attention_yes;
            } else {
                context = this.f3847b;
                i2 = R$string.fq_home_attention;
            }
            textView.setText(context.getString(i2));
            this.f3850e.setSelected(liveEndEntity.isAttention());
            if (!TextUtils.isEmpty(liveEndEntity.herald)) {
                this.f3854i.setVisibility(0);
                this.f3854i.setText(this.f3847b.getString(R$string.fq_anchor_live_end_pre_notice_tips, i.b(NumberUtils.string2long(liveEndEntity.publishTime) * 1000), liveEndEntity.herald));
                return;
            }
            this.f3854i.setVisibility(8);
        }
    }

    public final void a(String str, String str2) {
        long string2long = NumberUtils.string2long(str2) - NumberUtils.string2long(str);
        String f2 = i.f(1000 * string2long);
        if (string2long < 0) {
            f2 = "00:00";
        }
        this.f3853h.setText(f2);
    }
}
