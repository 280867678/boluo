package com.slzhibo.library.ui.view.custom;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.support.annotation.ColorRes;
import android.support.annotation.DrawableRes;
import android.support.v4.content.ContextCompat;
import android.text.Html;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.slzhibo.library.R$color;
import com.slzhibo.library.R$dimen;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.model.ImpressionEntity;
import com.slzhibo.library.model.UserCardEntity;
import com.slzhibo.library.ui.view.custom.UserCardFunctionView;
import com.slzhibo.library.ui.view.widget.tagview.TagContainerLayout;
import com.slzhibo.library.ui.view.widget.tagview.TagView;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.NumberUtils;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public class UserCardFunctionView extends LinearLayout {

    /* renamed from: b  reason: collision with root package name */
    public Context f3967b;

    /* renamed from: c  reason: collision with root package name */
    public RelativeLayout f3968c;

    /* renamed from: d  reason: collision with root package name */
    public FrameLayout f3969d;

    /* renamed from: e  reason: collision with root package name */
    public ImageView f3970e;

    /* renamed from: f  reason: collision with root package name */
    public TextView f3971f;

    /* renamed from: g  reason: collision with root package name */
    public TextView f3972g;

    /* renamed from: h  reason: collision with root package name */
    public RelativeLayout f3973h;

    /* renamed from: i  reason: collision with root package name */
    public ImageView f3974i;
    public TextView j;
    public TextView k;
    public RelativeLayout l;
    public TextView m;
    public ImageView n;
    public RelativeLayout o;
    public TextView p;
    public RelativeLayout q;
    public RelativeLayout r;
    public TextView s;
    public ImageView t;
    public ImageView u;
    public ImageView v;
    public TextView w;
    public TagContainerLayout x;
    public b y;
    public List<String> z;

    /* loaded from: classes2.dex */
    public class a implements TagView.c {
        public a() {
        }

        @Override // com.slzhibo.library.ui.view.widget.tagview.TagView.c
        public void a(int i2) {
        }

        @Override // com.slzhibo.library.ui.view.widget.tagview.TagView.c
        public void a(int i2, String str) {
        }

        @Override // com.slzhibo.library.ui.view.widget.tagview.TagView.c
        public void b(int i2, String str) {
            if (UserCardFunctionView.this.y != null && i2 == UserCardFunctionView.this.x.getTags().size() - 1) {
                UserCardFunctionView.this.y.c();
            }
        }

        @Override // com.slzhibo.library.ui.view.widget.tagview.TagView.c
        public void c(int i2, String str) {
        }
    }

    /* loaded from: classes2.dex */
    public interface b {
        void a();

        void b();

        void c();

        void d();
    }

    public UserCardFunctionView(Context context) {
        this(context, null);
    }

    public /* synthetic */ void c(View view) {
        b bVar = this.y;
        if (bVar != null) {
            bVar.a();
        }
    }

    @DrawableRes
    public final int d(int i2) {
        switch (i2) {
            case 1:
                return R$drawable.fq_ic_nobility_badge_msg_1;
            case 2:
                return R$drawable.fq_ic_nobility_badge_msg_2;
            case 3:
                return R$drawable.fq_ic_nobility_badge_msg_3;
            case 4:
                return R$drawable.fq_ic_nobility_badge_msg_4;
            case 5:
                return R$drawable.fq_ic_nobility_badge_msg_5;
            case 6:
                return R$drawable.fq_ic_nobility_badge_msg_6;
            case 7:
                return R$drawable.fq_ic_nobility_badge_msg_7;
            default:
                return -1;
        }
    }

    public final String e(int i2) {
        switch (i2) {
            case 1:
                return "5";
            case 2:
            case 3:
                return "6";
            case 4:
            case 5:
                return "8";
            case 6:
                return "10";
            case 7:
                return "14";
            default:
                return "0";
        }
    }

    public void setOnFunctionViewListener(b bVar) {
        this.y = bVar;
    }

    public UserCardFunctionView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a(context);
    }

    public final void a(Context context) {
        LinearLayout.inflate(context, R$layout.fq_layout_achieve_corner_user_grade_view, this);
        this.f3967b = context;
        this.f3968c = (RelativeLayout) findViewById(R$id.rl_grade_bg);
        this.f3969d = (FrameLayout) findViewById(R$id.fl_grade_bg);
        this.f3970e = (ImageView) findViewById(R$id.iv_grade);
        this.f3971f = (TextView) findViewById(R$id.tv_grade_type);
        this.f3972g = (TextView) findViewById(R$id.tv_grade);
        this.f3973h = (RelativeLayout) findViewById(R$id.rl_nobility_bg);
        this.f3974i = (ImageView) findViewById(R$id.iv_nobility_badge);
        this.j = (TextView) findViewById(R$id.tv_nobility_name);
        this.k = (TextView) findViewById(R$id.tv_nobility_desc);
        this.l = (RelativeLayout) findViewById(R$id.rl_guard_bg);
        this.m = (TextView) findViewById(R$id.tv_guard_num);
        this.n = (ImageView) findViewById(R$id.iv_guard_avatar);
        this.o = (RelativeLayout) findViewById(R$id.rl_gift_wall_bg);
        this.p = (TextView) findViewById(R$id.tv_gift_count);
        this.q = (RelativeLayout) findViewById(R$id.rl_achieve_bg);
        this.r = (RelativeLayout) findViewById(R$id.rl_achieve_count_bg);
        this.s = (TextView) findViewById(R$id.tv_achieve_empty);
        this.t = (ImageView) findViewById(R$id.iv_achieve_1);
        this.u = (ImageView) findViewById(R$id.iv_achieve_2);
        this.v = (ImageView) findViewById(R$id.iv_achieve_3);
        this.w = (TextView) findViewById(R$id.tv_achieve_count);
        this.x = (TagContainerLayout) findViewById(R$id.tag_impression);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(ContextCompat.getColor(getContext(), R$color.colorWhite));
        gradientDrawable.setShape(1);
        this.f3969d.setBackground(gradientDrawable);
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setColor(Color.parseColor("#A3D5FF"));
        gradientDrawable2.setCornerRadius(getResources().getDimensionPixelOffset(R$dimen.fq_achieve_radius_10));
        this.w.setBackground(gradientDrawable2);
        this.x.a(this.f3967b.getString(R$string.fq_achieve_add));
        this.p.setText(Html.fromHtml(this.f3967b.getString(R$string.fq_achieve_gift_wall_light, "0")));
        this.m.setText("0");
        this.q.setEnabled(false);
        this.l.setOnClickListener(new OnClickListener() { // from class: e.t.a.h.f.a.e1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                UserCardFunctionView.this.a(view);
            }
        });
        this.q.setOnClickListener(new OnClickListener() { // from class: e.t.a.h.f.a.f1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                UserCardFunctionView.this.b(view);
            }
        });
        this.o.setOnClickListener(new OnClickListener() { // from class: e.t.a.h.f.a.d1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                UserCardFunctionView.this.c(view);
            }
        });
        this.x.setOnTagClickListener(new a());
    }

    public /* synthetic */ void b(View view) {
        b bVar = this.y;
        if (bVar != null) {
            bVar.d();
        }
    }

    @ColorRes
    public final int c(int i2) {
        switch (AppUtils.getUserGradeInterval(i2)) {
            case 1:
                return R$color.fq_user_grade_second_color_1;
            case 2:
                return R$color.fq_user_grade_second_color_2;
            case 3:
                return R$color.fq_user_grade_second_color_3;
            case 4:
                return R$color.fq_user_grade_second_color_4;
            case 5:
                return R$color.fq_user_grade_second_color_5;
            case 6:
                return R$color.fq_user_grade_second_color_6;
            case 7:
                return R$color.fq_user_grade_second_color_7;
            case 8:
                return R$color.fq_user_grade_second_color_8;
            case 9:
                return R$color.fq_user_grade_second_color_9;
            default:
                return R$color.fq_user_grade_second_color_1;
        }
    }

    @DrawableRes
    public final int b(int i2) {
        switch (AppUtils.getAnchorGradeInterval(i2)) {
            case 1:
                return R$drawable.fq_ic_grade_anchor_1;
            case 2:
                return R$drawable.fq_ic_grade_anchor_2;
            case 3:
                return R$drawable.fq_ic_grade_anchor_3;
            case 4:
                return R$drawable.fq_ic_grade_anchor_4;
            case 5:
                return R$drawable.fq_ic_grade_anchor_5;
            case 6:
                return R$drawable.fq_ic_grade_anchor_6;
            default:
                return R$drawable.fq_ic_grade_anchor_1;
        }
    }

    public /* synthetic */ void a(View view) {
        b bVar = this.y;
        if (bVar != null) {
            bVar.b();
        }
    }

    public void a(boolean z, boolean z2, String str, UserCardEntity userCardEntity) {
        a(z, z2, str, -1, userCardEntity);
    }

    public void a(boolean z, boolean z2, String str, int i2, UserCardEntity userCardEntity) {
        int string2int = NumberUtils.string2int(str, 1);
        int i3 = 0;
        if (!TextUtils.isEmpty(str)) {
            this.f3968c.setVisibility(0);
            this.f3968c.setBackground(a(z, string2int));
        } else {
            this.f3968c.setVisibility(4);
        }
        this.f3972g.setText(str);
        this.f3971f.setText(z ? R$string.fq_my_live_anchor_grade : R$string.fq_my_live_user_grade);
        this.q.setVisibility(AppUtils.isEnableAchievement() ? 0 : 8);
        if (z) {
            this.l.setVisibility(0);
            this.f3973h.setVisibility(4);
            this.o.setVisibility(AppUtils.isEnableGiftWall() ? 0 : 8);
            TagContainerLayout tagContainerLayout = this.x;
            if (!z2) {
                i3 = 8;
            }
            tagContainerLayout.setVisibility(i3);
            this.f3970e.setImageResource(b(string2int));
        } else {
            this.l.setVisibility(4);
            this.o.setVisibility(4);
            this.x.setVisibility(8);
            this.f3970e.setImageResource(AppUtils.getUserGradeIconResource(false, string2int));
            if (AppUtils.isNobilityUser(i2)) {
                this.f3973h.setVisibility(0);
                this.j.setText(AppUtils.getNobilityBadgeName(this.f3967b, i2) + this.f3967b.getString(R$string.fq_nobility));
                this.k.setText(this.f3967b.getString(R$string.fq_nobility_privilege_desc_count, e(i2)));
                int d2 = d(i2);
                if (d2 != -1) {
                    this.f3974i.setImageResource(d2);
                }
            } else {
                this.f3973h.setVisibility(4);
            }
        }
        if (!AppUtils.isEnableAchievement() && !AppUtils.isEnableGiftWall()) {
            this.q.setVisibility(8);
            this.o.setVisibility(8);
        }
        a(userCardEntity);
    }

    public void a(UserCardEntity userCardEntity) {
        if (userCardEntity != null) {
            this.m.setText(userCardEntity.getGuardCount());
            if (TextUtils.isEmpty(userCardEntity.getGuardUrl())) {
                this.n.setImageResource(R$drawable.fq_ic_achieve_guard_shafa);
            } else {
                a(this.n, userCardEntity.getGuardUrl());
            }
            a(userCardEntity.getAchievementUrls(), userCardEntity.getAchievementTotalNum());
            this.p.setText(Html.fromHtml(this.f3967b.getString(R$string.fq_achieve_gift_wall_light, userCardEntity.userGiftWallNum)));
            this.z = a(userCardEntity.userImpression);
            this.x.setTags(this.z);
        }
    }

    public final void a(List<String> list, String str) {
        boolean z = list != null && !list.isEmpty();
        this.s.setVisibility(z ? 4 : 0);
        this.r.setVisibility(z ? 0 : 4);
        this.q.setEnabled(z);
        if (NumberUtils.string2int(str) > 3) {
            this.w.setVisibility(0);
            this.w.setText(str);
        } else {
            this.w.setVisibility(4);
        }
        if (z) {
            int size = list.size();
            if (size >= 3) {
                this.t.setVisibility(0);
                this.u.setVisibility(0);
                this.v.setVisibility(0);
                a(this.t, list.get(0));
                a(this.u, list.get(1));
                a(this.v, list.get(2));
            } else if (size >= 2) {
                this.t.setVisibility(0);
                this.u.setVisibility(0);
                this.v.setVisibility(4);
                this.w.setVisibility(4);
                a(this.t, list.get(0));
                a(this.u, list.get(1));
            } else {
                this.t.setVisibility(0);
                this.u.setVisibility(4);
                this.v.setVisibility(4);
                this.w.setVisibility(4);
                a(this.t, list.get(0));
            }
        }
    }

    public final GradientDrawable a(boolean z, int i2) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(getResources().getDimensionPixelOffset(R$dimen.fq_user_card_corner_radius));
        int userGradeInterval = AppUtils.getUserGradeInterval(i2);
        if (userGradeInterval == 10) {
            gradientDrawable.setOrientation(GradientDrawable.Orientation.LEFT_RIGHT);
            gradientDrawable.setColors(a(R$color.fq_user_grade_second_color_10_start, R$color.fq_user_grade_second_color_10_end));
        } else if (userGradeInterval == 11) {
            gradientDrawable.setOrientation(GradientDrawable.Orientation.LEFT_RIGHT);
            gradientDrawable.setColors(a(R$color.fq_user_grade_second_color_11_start, R$color.fq_user_grade_second_color_11_end));
        } else if (userGradeInterval == 12) {
            gradientDrawable.setOrientation(GradientDrawable.Orientation.LEFT_RIGHT);
            gradientDrawable.setColors(a(R$color.fq_user_grade_second_color_12_start, R$color.fq_user_grade_second_color_12_end));
        } else {
            gradientDrawable.setColor(ContextCompat.getColor(getContext(), z ? a(i2) : c(i2)));
        }
        return gradientDrawable;
    }

    @ColorRes
    public final int a(int i2) {
        switch (AppUtils.getAnchorGradeInterval(i2)) {
            case 1:
                return R$color.fq_user_grade_color_1;
            case 2:
                return R$color.fq_user_grade_color_2;
            case 3:
                return R$color.fq_user_grade_color_3;
            case 4:
                return R$color.fq_user_grade_color_4;
            case 5:
                return R$color.fq_user_grade_color_5;
            case 6:
                return R$color.fq_user_grade_color_6;
            default:
                return R$color.fq_user_grade_color_1;
        }
    }

    public final int[] a(@ColorRes int i2, @ColorRes int i3) {
        return new int[]{ContextCompat.getColor(getContext(), i2), ContextCompat.getColor(getContext(), i3)};
    }

    public final void a(ImageView imageView, String str) {
        GlideUtils.loadAvatar(this.f3967b, imageView, str, R$drawable.fq_ic_placeholder_avatar);
    }

    public final List<String> a(List<ImpressionEntity> list) {
        List<String> arrayList = new ArrayList<>();
        if (list != null) {
            for (ImpressionEntity impressionEntity : list) {
                arrayList.add(impressionEntity.impressionName);
            }
        }
        if (arrayList.size() > 3) {
            arrayList = arrayList.subList(0, 2);
        }
        arrayList.add(this.f3967b.getString(R$string.fq_achieve_add));
        return arrayList;
    }
}
