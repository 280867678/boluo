package com.slzhibo.library.ui.view.headview;

import android.content.Context;
import android.support.v4.content.ContextCompat;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.slzhibo.library.R$color;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.model.AnchorEntity;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.NumberUtils;
import e.t.a.i.b0;
import java.util.List;

/* loaded from: classes2.dex */
public class LotteryAnchorTopHeadView extends LinearLayout {

    /* renamed from: b  reason: collision with root package name */
    public Context f4772b;

    /* renamed from: c  reason: collision with root package name */
    public TextView f4773c;

    /* renamed from: d  reason: collision with root package name */
    public TextView f4774d;

    /* renamed from: e  reason: collision with root package name */
    public TextView f4775e;

    /* renamed from: f  reason: collision with root package name */
    public TextView f4776f;

    /* renamed from: g  reason: collision with root package name */
    public TextView f4777g;

    /* renamed from: h  reason: collision with root package name */
    public TextView f4778h;

    /* renamed from: i  reason: collision with root package name */
    public ImageView f4779i;
    public ImageView j;
    public ImageView k;
    public ImageView l;
    public ImageView m;
    public ImageView n;
    public List<AnchorEntity> o;
    public d p;

    /* loaded from: classes2.dex */
    public class a implements OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (LotteryAnchorTopHeadView.this.o != null && !LotteryAnchorTopHeadView.this.o.isEmpty() && LotteryAnchorTopHeadView.this.o.size() >= 1 && LotteryAnchorTopHeadView.this.p != null) {
                LotteryAnchorTopHeadView.this.p.a((AnchorEntity) LotteryAnchorTopHeadView.this.o.get(0));
            }
        }
    }

    /* loaded from: classes2.dex */
    public class b implements OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (LotteryAnchorTopHeadView.this.o != null && !LotteryAnchorTopHeadView.this.o.isEmpty() && LotteryAnchorTopHeadView.this.o.size() >= 2 && LotteryAnchorTopHeadView.this.p != null) {
                LotteryAnchorTopHeadView.this.p.a((AnchorEntity) LotteryAnchorTopHeadView.this.o.get(1));
            }
        }
    }

    /* loaded from: classes2.dex */
    public class c implements OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (LotteryAnchorTopHeadView.this.o != null && !LotteryAnchorTopHeadView.this.o.isEmpty() && LotteryAnchorTopHeadView.this.o.size() >= 3 && LotteryAnchorTopHeadView.this.p != null) {
                LotteryAnchorTopHeadView.this.p.a((AnchorEntity) LotteryAnchorTopHeadView.this.o.get(2));
            }
        }
    }

    /* loaded from: classes2.dex */
    public interface d {
        void a(AnchorEntity anchorEntity);
    }

    public LotteryAnchorTopHeadView(Context context) {
        this(context, null);
    }

    private AnchorEntity getEmptyItem() {
        return new AnchorEntity();
    }

    public d getOnAvatarClickListener() {
        return this.p;
    }

    public void setOnAvatarClickListener(d dVar) {
        this.p = dVar;
    }

    public LotteryAnchorTopHeadView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public final void a() {
        LinearLayout.inflate(getContext(), R$layout.fq_layout_head_view_lottery_top_anchor, this);
        this.f4773c = (TextView) findViewById(R$id.tv_anchor_name);
        this.f4774d = (TextView) findViewById(R$id.tv_anchor_name_second);
        this.f4775e = (TextView) findViewById(R$id.tv_anchor_name_third);
        this.f4776f = (TextView) findViewById(R$id.tv_contribution);
        this.f4777g = (TextView) findViewById(R$id.tv_contribution_second);
        this.f4778h = (TextView) findViewById(R$id.tv_contribution_third);
        this.f4779i = (ImageView) findViewById(R$id.iv_avatar);
        this.j = (ImageView) findViewById(R$id.iv_avatar_second);
        this.k = (ImageView) findViewById(R$id.iv_avatar_third);
        this.l = (ImageView) findViewById(R$id.iv_label_live);
        this.m = (ImageView) findViewById(R$id.iv_label_live_second);
        this.n = (ImageView) findViewById(R$id.iv_label_live_third);
        this.f4779i.setOnClickListener(new a());
        this.j.setOnClickListener(new b());
        this.k.setOnClickListener(new c());
    }

    public LotteryAnchorTopHeadView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.f4772b = context;
        a();
    }

    public void a(List<AnchorEntity> list) {
        if (list != null && !list.isEmpty()) {
            this.o = list;
            if (list.size() >= 3) {
                a(this.f4779i, this.f4773c, this.f4776f, this.l, list.get(0));
                a(this.j, this.f4774d, this.f4777g, this.m, list.get(1));
                a(this.k, this.f4775e, this.f4778h, this.n, list.get(2));
            } else if (list.size() >= 2) {
                a(this.f4779i, this.f4773c, this.f4776f, this.l, list.get(0));
                a(this.j, this.f4774d, this.f4777g, this.m, list.get(1));
                a(this.k, this.f4775e, this.f4778h, this.n, getEmptyItem());
            } else {
                a(this.f4779i, this.f4773c, this.f4776f, this.l, list.get(0));
                a(this.j, this.f4774d, this.f4777g, this.m, getEmptyItem());
                a(this.k, this.f4775e, this.f4778h, this.n, getEmptyItem());
            }
        }
    }

    public final void a(ImageView imageView, TextView textView, TextView textView2, ImageView imageView2, AnchorEntity anchorEntity) {
        if (TextUtils.isEmpty(anchorEntity.avatar)) {
            imageView.setImageResource(R$drawable.fq_ic_placeholder_avatar_white);
        } else {
            Context context = this.f4772b;
            GlideUtils.loadAvatar(context, imageView, anchorEntity.avatar, 6, ContextCompat.getColor(context, R$color.fq_colorWhite));
        }
        if (TextUtils.isEmpty(anchorEntity.nickname)) {
            textView.setText(R$string.fq_text_list_empty_waiting);
        } else {
            textView.setText(b0.a(anchorEntity.nickname, 5));
        }
        int i2 = 0;
        if (TextUtils.isEmpty(anchorEntity.count)) {
            textView2.setText("");
        } else {
            long string2long = NumberUtils.string2long(anchorEntity.count);
            if (string2long > 10000) {
                textView2.setText(this.f4772b.getString(R$string.fq_number_unit_ten_thousand, AppUtils.formatTenThousandUnit(String.valueOf(string2long))));
            } else {
                textView2.setText(this.f4772b.getString(R$string.fq_number_unit_one, NumberUtils.formatThreeNumStr(String.valueOf(string2long))));
            }
        }
        if (TextUtils.isEmpty(anchorEntity.liveStatus)) {
            imageView2.setVisibility(4);
            return;
        }
        imageView2.setImageResource(R$drawable.fq_ic_lottery_top_head_living);
        if (!AppUtils.isLiving(anchorEntity.liveStatus)) {
            i2 = 4;
        }
        imageView2.setVisibility(i2);
    }
}
