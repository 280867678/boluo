package com.slzhibo.library.ui.view.headview;

import android.content.Context;
import android.support.annotation.Nullable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.slzhibo.library.R$array;
import com.slzhibo.library.R$color;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.model.AwardDetailEntity;
import e.t.a.i.i;

/* loaded from: classes2.dex */
public class LeaveMsgHeadView extends LinearLayout {

    /* renamed from: b  reason: collision with root package name */
    public TextView f4765b;

    /* renamed from: c  reason: collision with root package name */
    public TextView f4766c;

    /* renamed from: d  reason: collision with root package name */
    public TextView f4767d;

    /* renamed from: e  reason: collision with root package name */
    public TextView f4768e;

    /* renamed from: f  reason: collision with root package name */
    public TextView f4769f;

    /* renamed from: g  reason: collision with root package name */
    public TextView f4770g;

    /* renamed from: h  reason: collision with root package name */
    public Context f4771h;

    public LeaveMsgHeadView(Context context) {
        super(context);
        a(context);
    }

    public final void a(Context context) {
        this.f4771h = context;
        LinearLayout.inflate(context, R$layout.fq_layout_head_view_leave_msg, this);
        this.f4766c = (TextView) findViewById(R$id.tv_prize_name);
        this.f4767d = (TextView) findViewById(R$id.tv_first_line);
        this.f4768e = (TextView) findViewById(R$id.tv_second_line);
        this.f4765b = (TextView) findViewById(R$id.tv_add_receive_address);
        this.f4769f = (TextView) findViewById(R$id.tv_tips);
        this.f4770g = (TextView) findViewById(R$id.tv_time);
    }

    public void setAddressOnClickListener(OnClickListener onClickListener) {
        if (onClickListener != null) {
            this.f4765b.setOnClickListener(onClickListener);
        }
    }

    public LeaveMsgHeadView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        a(context);
    }

    public void a(boolean z, AwardDetailEntity awardDetailEntity) {
        String[] stringArray = getContext().getResources().getStringArray(R$array.fq_write_address_award_tips);
        this.f4769f.setText(z ? stringArray[0] : stringArray[1]);
        a(z, awardDetailEntity.getWinningStatus());
        this.f4770g.setText(a(awardDetailEntity));
        if (z) {
            this.f4766c.setText(awardDetailEntity.getPrizeName());
            this.f4767d.setText(this.f4771h.getString(R$string.fq_hd_room_id, awardDetailEntity.getAnchorName(), awardDetailEntity.getLiveId()));
            this.f4768e.setText(R$string.fq_hd_receive_award_type);
            return;
        }
        this.f4766c.setText(awardDetailEntity.getPrizeName());
        this.f4767d.setText(this.f4771h.getString(R$string.fq_hd_award_detail, awardDetailEntity.getPartDetail()));
        this.f4768e.setText(this.f4771h.getString(R$string.fq_hd_award_type, awardDetailEntity.getDrawTypeDesc()));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public void a(boolean z, String str) {
        char c2;
        String[] stringArray = getContext().getResources().getStringArray(R$array.fq_write_address_tips);
        String[] stringArray2 = getContext().getResources().getStringArray(R$array.fq_write_address_tips_2);
        switch (str.hashCode()) {
            case 48:
                if (str.equals("0")) {
                    c2 = 0;
                    break;
                }
                c2 = 65535;
                break;
            case 49:
                if (str.equals("1")) {
                    c2 = 1;
                    break;
                }
                c2 = 65535;
                break;
            case 50:
                if (str.equals("2")) {
                    c2 = 2;
                    break;
                }
                c2 = 65535;
                break;
            case 51:
                if (str.equals("3")) {
                    c2 = 3;
                    break;
                }
                c2 = 65535;
                break;
            default:
                c2 = 65535;
                break;
        }
        if (c2 == 0) {
            this.f4765b.setBackgroundResource(z ? R$drawable.fq_hd_award_detail_address_bg : R$drawable.fq_hd_award_detail_address_bg2);
            this.f4765b.setTextColor(getResources().getColor(z ? R$color.fq_hd_lottery_primary : R$color.fq_add_address_color));
            this.f4765b.setText(z ? stringArray[0] : stringArray2[0]);
            this.f4765b.setEnabled(true);
        } else if (c2 == 1) {
            this.f4765b.setBackgroundResource(R$drawable.fq_hd_award_detail_address_bg2);
            this.f4765b.setTextColor(getResources().getColor(R$color.fq_add_address_color));
            this.f4765b.setText(z ? stringArray[1] : stringArray2[1]);
            this.f4765b.setEnabled(!z);
        } else if (c2 == 2) {
            this.f4765b.setBackgroundResource(z ? R$drawable.fq_hd_award_detail_address_bg2 : R$drawable.fq_hd_award_detail_address_bg3);
            this.f4765b.setTextColor(getResources().getColor(z ? R$color.fq_add_address_color : R$color.fq_add_address_color_gray));
            this.f4765b.setText(z ? stringArray[2] : stringArray2[2]);
            this.f4765b.setEnabled(false);
        } else if (c2 == 3) {
            this.f4765b.setBackgroundResource(R$drawable.fq_hd_award_detail_address_bg3);
            this.f4765b.setTextColor(getResources().getColor(R$color.fq_add_address_color_gray));
            this.f4765b.setText(z ? stringArray[3] : stringArray2[3]);
            this.f4765b.setEnabled(false);
        }
    }

    public final String a(AwardDetailEntity awardDetailEntity) {
        return i.a(awardDetailEntity.getWinningTime(), "MM月dd日 HH:mm");
    }
}
