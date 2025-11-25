package com.slzhibo.library.ui.fragment;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.support.annotation.Nullable;
import android.support.v4.content.ContextCompat;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.text.Html;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.slzhibo.library.R$color;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.base.BaseFragment;
import com.slzhibo.library.model.ChatPreviewEntity;
import com.slzhibo.library.model.IconEntity;
import com.slzhibo.library.model.MedalEntity;
import com.slzhibo.library.ui.adapter.WearCenterSpeakMedalListAdapter;
import com.slzhibo.library.ui.adapter.WearCenterSpeakPrefixListAdapter;
import com.slzhibo.library.ui.fragment.WearCenterSpeakMedalFragment;
import com.slzhibo.library.ui.view.custom.UserGradeView;
import com.slzhibo.library.ui.view.dialog.confirm.SureCancelDialog;
import com.slzhibo.library.ui.view.divider.RVDividerHorizontalLinear;
import com.slzhibo.library.ui.view.divider.RVDividerLinear;
import com.slzhibo.library.ui.view.emptyview.RecyclerWearCenterEmptyView;
import com.slzhibo.library.ui.view.widget.StateView;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import e.b.a.b.g;
import e.t.a.h.e.l1;
import e.t.a.h.f.g.d1;
import e.t.a.h.f.h.d;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;

/* loaded from: classes2.dex */
public class WearCenterSpeakMedalFragment extends BaseFragment<l1> implements d1 {
    public MedalEntity A = null;
    public MedalEntity B = null;

    /* renamed from: b  reason: collision with root package name */
    public UserGradeView f3658b;

    /* renamed from: c  reason: collision with root package name */
    public TextView f3659c;

    /* renamed from: d  reason: collision with root package name */
    public TextView f3660d;

    /* renamed from: e  reason: collision with root package name */
    public TextView f3661e;

    /* renamed from: f  reason: collision with root package name */
    public TextView f3662f;

    /* renamed from: g  reason: collision with root package name */
    public TextView f3663g;

    /* renamed from: h  reason: collision with root package name */
    public TextView f3664h;

    /* renamed from: i  reason: collision with root package name */
    public TextView f3665i;
    public TextView j;
    public TextView k;
    public TextView l;
    public TextView m;
    public TextView n;
    public TextView o;
    public RecyclerView p;
    public RecyclerView q;
    public ImageView r;
    public ImageView s;
    public WearCenterSpeakMedalListAdapter t;
    public WearCenterSpeakPrefixListAdapter u;
    public String v;
    public String w;
    public String x;
    public String y;
    public List<String> z;

    /* loaded from: classes2.dex */
    public class a implements View.OnClickListener {
        public a() {
        }

        public /* synthetic */ void a(View view) {
            ((l1) WearCenterSpeakMedalFragment.this.mPresenter).a("MEDAL_TYPE", WearCenterSpeakMedalFragment.this.x);
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            SureCancelDialog.a(WearCenterSpeakMedalFragment.this.getString(R$string.fq_achieve_cancel_wear), WearCenterSpeakMedalFragment.this.getString(R$string.fq_achieve_sure_remove_medal), R$color.fq_text_black, new View.OnClickListener() { // from class: e.t.a.h.c.e1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    a.this.a(view2);
                }
            }).show(WearCenterSpeakMedalFragment.this.getChildFragmentManager());
        }
    }

    /* loaded from: classes2.dex */
    public class b implements View.OnClickListener {
        public b() {
        }

        public /* synthetic */ void a(View view) {
            ((l1) WearCenterSpeakMedalFragment.this.mPresenter).a("PREFIX_TYPE", WearCenterSpeakMedalFragment.this.y);
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            SureCancelDialog.a(WearCenterSpeakMedalFragment.this.getString(R$string.fq_achieve_cancel_wear), WearCenterSpeakMedalFragment.this.getString(R$string.fq_achieve_sure_remove_prefix), R$color.fq_text_black, new View.OnClickListener() { // from class: e.t.a.h.c.f1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    b.this.a(view2);
                }
            }).show(WearCenterSpeakMedalFragment.this.getChildFragmentManager());
        }
    }

    public static WearCenterSpeakMedalFragment newInstance() {
        Bundle bundle = new Bundle();
        WearCenterSpeakMedalFragment wearCenterSpeakMedalFragment = new WearCenterSpeakMedalFragment();
        wearCenterSpeakMedalFragment.setArguments(bundle);
        return wearCenterSpeakMedalFragment;
    }

    @Override // e.t.a.h.f.g.d1
    public void Q() {
        showToast(R$string.fq_achieve_drop_wear_fail);
    }

    public final void e(boolean z) {
        c(z);
        if (!z) {
            this.f3662f.setText(Html.fromHtml(getString(R$string.fq_achieve_already_wear, "0")));
            return;
        }
        MedalEntity medalEntity = this.A;
        if (medalEntity == null) {
            c(false);
            this.f3662f.setText(Html.fromHtml(getString(R$string.fq_achieve_already_wear, "0")));
            return;
        }
        this.x = medalEntity.markId;
        this.f3662f.setText(Html.fromHtml(getString(R$string.fq_achieve_already_wear, "1")));
        GlideUtils.loadImage(this.mContext, this.r, this.A.markUrl, R$drawable.fq_ic_placeholder_avatar);
        this.n.setText(this.A.desc);
        if (TextUtils.isEmpty(this.A.getEndTimeStr())) {
            this.o.setText(R$string.fq_achieve_get_achieve_forever_valid);
        } else {
            this.o.setText(getString(R$string.fq_achieve_wear_center_end_time_2, this.A.getEndTimeStr()));
        }
    }

    public final void g(boolean z) {
        d(z);
        if (!z) {
            this.f3665i.setText(Html.fromHtml(getString(R$string.fq_achieve_already_wear, "0")));
            return;
        }
        MedalEntity medalEntity = this.B;
        if (medalEntity == null) {
            d(false);
            this.f3665i.setText(Html.fromHtml(getString(R$string.fq_achieve_already_wear, "0")));
            return;
        }
        this.y = medalEntity.markId;
        this.f3665i.setText(Html.fromHtml(getString(R$string.fq_achieve_already_wear, "1")));
        GlideUtils.loadImage(this.mContext, this.s, this.B.markUrl, R$drawable.fq_shape_default_cover_bg);
        this.l.setText(this.B.desc);
        if (TextUtils.isEmpty(this.B.getEndTimeStr())) {
            this.m.setText(R$string.fq_achieve_get_achieve_forever_valid);
        } else {
            this.m.setText(getString(R$string.fq_achieve_wear_center_end_time, this.B.getEndTimeStr()));
        }
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public int getLayoutId() {
        return R$layout.fq_achieve_fragment_speak_medal;
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public void initListener(View view) {
        super.initListener(view);
        this.mStateView.setOnRetryClickListener(new StateView.e() { // from class: e.t.a.h.c.k1
            @Override // com.slzhibo.library.ui.view.widget.StateView.e
            public final void a() {
                WearCenterSpeakMedalFragment.this.t();
            }
        });
        this.r.setOnClickListener(new a());
        this.s.setOnClickListener(new b());
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public void initView(View view, @Nullable Bundle bundle) {
        this.f3660d = (TextView) view.findViewById(R$id.tv_achieve_speak_medal_tip);
        this.f3661e = (TextView) view.findViewById(R$id.tv_achieve_speak_prefix_tip);
        this.r = (ImageView) view.findViewById(R$id.iv_achieve_wear_speak_medal);
        this.s = (ImageView) view.findViewById(R$id.iv_achieve_wear_speak_prefix);
        this.j = (TextView) view.findViewById(R$id.tv_empty_wear_medal);
        this.k = (TextView) view.findViewById(R$id.tv_empty_wear_prefix);
        this.p = (RecyclerView) view.findViewById(R$id.rv_achieve_speak_medal_list);
        this.q = (RecyclerView) view.findViewById(R$id.rv_achieve_speak_prefix_list);
        this.f3662f = (TextView) view.findViewById(R$id.tv_achieve_wear_speak_medal);
        this.f3665i = (TextView) view.findViewById(R$id.tv_achieve_wear_speak_prefix);
        this.f3663g = (TextView) view.findViewById(R$id.tv_achieve_have_speak_medal);
        this.f3664h = (TextView) view.findViewById(R$id.tv_achieve_have_speak_prefix);
        this.f3659c = (TextView) view.findViewById(R$id.tv_chat_text);
        this.l = (TextView) view.findViewById(R$id.tv_prefix_desc);
        this.m = (TextView) view.findViewById(R$id.tv_prefix_endTime);
        this.n = (TextView) view.findViewById(R$id.tv_medal_desc);
        this.o = (TextView) view.findViewById(R$id.tv_medal_endTime);
        this.f3658b = (UserGradeView) view.findViewById(R$id.user_grade_view);
        this.f3658b.setVisibility(8);
        r();
        q();
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public View injectStateView(View view) {
        return view.findViewById(R$id.fl_content_view);
    }

    public final void q() {
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this.mContext);
        linearLayoutManager.setOrientation(0);
        this.t = new WearCenterSpeakMedalListAdapter(R$layout.fq_achieve_item_wear_center_speak_medal_icon);
        this.p.setAdapter(this.t);
        this.p.setLayoutManager(linearLayoutManager);
        this.p.addItemDecoration(new RVDividerHorizontalLinear(this.mContext, R$color.fq_colorWhite, 12.0f, false));
        this.t.bindToRecyclerView(this.p);
        this.t.setEmptyView(new RecyclerWearCenterEmptyView(this.mContext, 47));
        this.t.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: e.t.a.h.c.j1
            @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i2) {
                WearCenterSpeakMedalFragment.this.a(baseQuickAdapter, view, i2);
            }
        });
        LinearLayoutManager linearLayoutManager2 = new LinearLayoutManager(this.mContext);
        linearLayoutManager2.setOrientation(1);
        this.u = new WearCenterSpeakPrefixListAdapter(R$layout.fq_achieve_item_wear_center_speak_prefix_icon);
        this.q.setAdapter(this.u);
        this.q.setLayoutManager(linearLayoutManager2);
        this.q.addItemDecoration(new RVDividerLinear(this.mContext, R$color.fq_colorWhite, 12.0f));
        this.u.bindToRecyclerView(this.q);
        this.u.setEmptyView(new RecyclerWearCenterEmptyView(this.mContext, 48));
        this.u.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: e.t.a.h.c.h1
            @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i2) {
                WearCenterSpeakMedalFragment.this.b(baseQuickAdapter, view, i2);
            }
        });
    }

    public final void r() {
        this.f3660d.setText(Html.fromHtml(getString(R$string.fq_achieve_speak_medal_tip)));
        this.f3661e.setText(Html.fromHtml(getString(R$string.fq_achieve_speak_prefix_tip)));
        ((l1) this.mPresenter).a(this.mStateView);
    }

    @Override // e.t.a.h.f.g.d1
    public void s() {
    }

    public /* synthetic */ void t() {
        ((l1) this.mPresenter).a(this.mStateView);
    }

    public final void v() {
        IconEntity a2 = a(this.f3658b);
        int length = a2.value.length();
        int length2 = this.v.length() + length + 3;
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(a2.value);
        stringBuffer.append(this.v);
        stringBuffer.append(" : 山川异域，风月同天！");
        a2.value = stringBuffer.toString();
        SpannableString spannableString = new SpannableString(a2.value);
        a(a2, spannableString);
        spannableString.setSpan(new ForegroundColorSpan(ContextCompat.getColor(this.mContext, R$color.fq_live_msg_audience_color)), length, length2, 33);
        spannableString.setSpan(new ForegroundColorSpan(ContextCompat.getColor(this.mContext, R$color.fq_live_msg_white_color)), length2, a2.value.length(), 33);
        this.f3659c.setText(spannableString);
    }

    public /* synthetic */ void a(BaseQuickAdapter baseQuickAdapter, View view, final int i2) {
        final MedalEntity medalEntity = (MedalEntity) baseQuickAdapter.getItem(i2);
        if (medalEntity != null) {
            if (this.A == null) {
                ((l1) this.mPresenter).a("MEDAL_TYPE", false, medalEntity, i2);
            } else {
                SureCancelDialog.a(getString(R$string.fq_achieve_replace_wear), getString(R$string.fq_achieve_sure_replace_medal), R$color.fq_text_black, new View.OnClickListener() { // from class: e.t.a.h.c.g1
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        WearCenterSpeakMedalFragment.this.a(medalEntity, i2, view2);
                    }
                }).show(getChildFragmentManager());
            }
        }
    }

    public /* synthetic */ void b(BaseQuickAdapter baseQuickAdapter, View view, final int i2) {
        final MedalEntity medalEntity = (MedalEntity) baseQuickAdapter.getItem(i2);
        if (medalEntity != null) {
            if (this.B == null) {
                ((l1) this.mPresenter).a("PREFIX_TYPE", false, medalEntity, i2);
            } else {
                SureCancelDialog.a(getString(R$string.fq_achieve_replace_wear), getString(R$string.fq_achieve_sure_replace_prefix), R$color.fq_text_black, new View.OnClickListener() { // from class: e.t.a.h.c.i1
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        WearCenterSpeakMedalFragment.this.b(medalEntity, i2, view2);
                    }
                }).show(getChildFragmentManager());
            }
        }
    }

    @Override // e.t.a.h.f.g.d1
    public void c(String str) {
        char c2;
        int hashCode = str.hashCode();
        if (hashCode != -701111097) {
            if (hashCode == -35620958 && str.equals("MEDAL_TYPE")) {
                c2 = 0;
            }
            c2 = 65535;
        } else {
            if (str.equals("PREFIX_TYPE")) {
                c2 = 1;
            }
            c2 = 65535;
        }
        if (c2 == 0) {
            e(false);
            MedalEntity medalEntity = this.A;
            if (medalEntity != null) {
                this.t.addData((WearCenterSpeakMedalListAdapter) medalEntity);
                this.f3663g.setText(getString(R$string.fq_achieve_already_have, String.valueOf(this.t.getData().size())));
                this.A = null;
            }
        } else if (c2 == 1) {
            g(false);
            MedalEntity medalEntity2 = this.B;
            if (medalEntity2 != null) {
                this.u.addData((WearCenterSpeakPrefixListAdapter) medalEntity2);
                this.f3664h.setText(getString(R$string.fq_achieve_already_have, String.valueOf(this.u.getData().size())));
                this.B = null;
            }
        }
        ((l1) this.mPresenter).i();
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public l1 createPresenter() {
        return new l1(this.mContext, this);
    }

    public void d(boolean z) {
        int i2 = 8;
        this.k.setVisibility(z ? 8 : 0);
        this.s.setVisibility(z ? 0 : 8);
        this.l.setVisibility(z ? 0 : 8);
        TextView textView = this.m;
        if (z) {
            i2 = 0;
        }
        textView.setVisibility(i2);
    }

    public /* synthetic */ void a(MedalEntity medalEntity, int i2, View view) {
        ((l1) this.mPresenter).a("MEDAL_TYPE", true, medalEntity, i2);
    }

    public /* synthetic */ void b(MedalEntity medalEntity, int i2, View view) {
        ((l1) this.mPresenter).a("PREFIX_TYPE", true, medalEntity, i2);
    }

    @Override // e.t.a.h.f.g.d1
    public void a(Map<String, Object> map) {
        for (String str : map.keySet()) {
            Object obj = map.get(str);
            char c2 = 65535;
            switch (str.hashCode()) {
                case 49:
                    if (str.equals("1")) {
                        c2 = 0;
                        break;
                    }
                    break;
                case 50:
                    if (str.equals("2")) {
                        c2 = 1;
                        break;
                    }
                    break;
                case 51:
                    if (str.equals("3")) {
                        c2 = 2;
                        break;
                    }
                    break;
                case 52:
                    if (str.equals("4")) {
                        c2 = 3;
                        break;
                    }
                    break;
                case 53:
                    if (str.equals("5")) {
                        c2 = 4;
                        break;
                    }
                    break;
            }
            if (c2 != 0) {
                if (c2 != 1) {
                    if (c2 != 2) {
                        if (c2 != 3) {
                            if (c2 == 4 && (obj instanceof Collection)) {
                                b(2, (List) obj);
                            }
                        } else if (obj instanceof Collection) {
                            b(1, (List) obj);
                        }
                    } else if (obj instanceof Collection) {
                        a(2, (List) obj);
                    }
                } else if (obj instanceof Collection) {
                    a(1, (List) obj);
                }
            } else if (obj instanceof ChatPreviewEntity) {
                a((ChatPreviewEntity) obj);
            }
        }
    }

    public void b(int i2, List<MedalEntity> list) {
        if (i2 != 1) {
            if (i2 == 2) {
                if (list == null) {
                    b(2);
                    return;
                }
                this.f3664h.setText(getString(R$string.fq_achieve_already_have, String.valueOf(list.size())));
                this.u.setNewData(list);
            }
        } else if (list == null || list.isEmpty()) {
            b(1);
        } else {
            this.B = list.get(0);
            g(true);
        }
    }

    public void c(boolean z) {
        int i2 = 8;
        this.j.setVisibility(z ? 8 : 0);
        this.r.setVisibility(z ? 0 : 8);
        this.n.setVisibility(z ? 0 : 8);
        TextView textView = this.o;
        if (z) {
            i2 = 0;
        }
        textView.setVisibility(i2);
    }

    public void b(int i2) {
        if (i2 == 1) {
            g(false);
        } else if (i2 == 2) {
            this.f3664h.setText(getString(R$string.fq_achieve_already_have, "0"));
        }
    }

    @Override // e.t.a.h.f.g.d1
    public void b(boolean z) {
        showToast(z ? R$string.fq_achieve_wear_replace_fail : R$string.fq_achieve_wear_fail);
    }

    @Override // e.t.a.h.f.g.d1
    public void a(ChatPreviewEntity chatPreviewEntity) {
        this.v = chatPreviewEntity.name;
        this.w = chatPreviewEntity.expGrade;
        this.z = chatPreviewEntity.markUrls;
        v();
    }

    public void a(int i2, List<MedalEntity> list) {
        if (i2 != 1) {
            if (i2 == 2) {
                if (list == null) {
                    a(2);
                    return;
                }
                this.f3663g.setText(getString(R$string.fq_achieve_already_have, String.valueOf(list.size())));
                this.t.setNewData(list);
            }
        } else if (list == null || list.isEmpty()) {
            a(1);
        } else {
            this.A = list.get(0);
            e(true);
        }
    }

    public void a(int i2) {
        if (i2 == 1) {
            e(false);
        } else if (i2 == 2) {
            this.f3663g.setText(getString(R$string.fq_achieve_already_have, "0"));
        }
    }

    @Override // e.t.a.h.f.g.d1
    public void a(String str, boolean z, MedalEntity medalEntity, int i2) {
        MedalEntity medalEntity2;
        MedalEntity medalEntity3;
        showToast(z ? R$string.fq_achieve_wear_replace_success : R$string.fq_achieve_wear_success);
        char c2 = 65535;
        int hashCode = str.hashCode();
        if (hashCode != -701111097) {
            if (hashCode == -35620958 && str.equals("MEDAL_TYPE")) {
                c2 = 0;
            }
        } else if (str.equals("PREFIX_TYPE")) {
            c2 = 1;
        }
        if (c2 == 0) {
            this.t.remove(i2);
            if (z && (medalEntity2 = this.A) != null) {
                this.t.addData((WearCenterSpeakMedalListAdapter) medalEntity2);
            }
            this.A = medalEntity;
            e(true);
            this.f3663g.setText(getString(R$string.fq_achieve_already_have, String.valueOf(this.t.getData().size())));
        } else if (c2 == 1) {
            this.u.remove(i2);
            if (z && (medalEntity3 = this.B) != null) {
                this.u.addData((WearCenterSpeakPrefixListAdapter) medalEntity3);
            }
            this.B = medalEntity;
            g(true);
            this.f3664h.setText(getString(R$string.fq_achieve_already_have, String.valueOf(this.u.getData().size())));
        }
        ((l1) this.mPresenter).i();
    }

    public final void a(IconEntity iconEntity, SpannableString spannableString) {
        List<String> list = iconEntity.urls;
        int i2 = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            String str = list.get(i3);
            int i4 = (i2 + 2) - 1;
            if (TextUtils.equals(str, ConstantUtils.EXP_GRADE_ICON_KEY)) {
                spannableString.setSpan(new d(iconEntity.userGradeDrawable), i2, i4, 33);
            } else {
                TextView textView = this.f3659c;
                if (textView != null) {
                    e.t.a.h.f.h.b bVar = new e.t.a.h.f.h.b(textView);
                    bVar.a(str);
                    bVar.a(e.b.a.b.d.a(22.0f));
                    spannableString.setSpan(bVar, i2, i4, 33);
                }
            }
            i2 = i4 + 1;
        }
    }

    public final Drawable a(Drawable drawable) {
        if (drawable == null) {
            return null;
        }
        drawable.setBounds(0, 0, drawable.getMinimumWidth(), drawable.getMinimumHeight());
        return drawable;
    }

    public final IconEntity a(UserGradeView userGradeView) {
        IconEntity iconEntity = new IconEntity();
        iconEntity.urls = new ArrayList();
        StringBuffer stringBuffer = new StringBuffer();
        for (int i2 = 0; i2 < this.z.size(); i2++) {
            String str = this.z.get(i2);
            if (TextUtils.equals(str, ConstantUtils.EXP_GRADE_ICON_KEY)) {
                userGradeView.a(this.w, true);
                Bitmap a2 = a((View) userGradeView);
                if (a2 != null) {
                    iconEntity.userGradeDrawable = a(g.a(a2));
                    if (iconEntity.userGradeDrawable != null) {
                        stringBuffer.append("  ");
                        iconEntity.urls.add(str);
                    }
                }
            } else if (!TextUtils.isEmpty(str)) {
                stringBuffer.append("  ");
                iconEntity.urls.add(str);
            }
        }
        iconEntity.value = stringBuffer.toString();
        return iconEntity;
    }

    public final Bitmap a(View view) {
        try {
            view.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
            view.layout(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight());
            view.buildDrawingCache();
            return Bitmap.createBitmap(view.getDrawingCache());
        } catch (Exception unused) {
            return null;
        }
    }
}
