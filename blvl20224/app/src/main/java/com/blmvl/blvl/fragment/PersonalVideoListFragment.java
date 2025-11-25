package com.blmvl.blvl.fragment;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.support.annotation.NonNull;
import android.support.v4.content.ContextCompat;
import android.support.v7.widget.GridLayoutManager;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.text.Editable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.style.ForegroundColorSpan;
import android.view.KeyEvent;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import com.alibaba.fastjson.JSON;
import com.blmvl.blvl.adapter.PersonalVideoAdapter;
import com.blmvl.blvl.adapter.VideoMidCoverAdapter;
import com.blmvl.blvl.bean.VideoBean;
import com.blmvl.blvl.event.ChangeVideoEvent;
import com.blmvl.blvl.event.PersonalSearchEvent;
import com.blmvl.blvl.event.PositionChangeEvent;
import com.blmvl.blvl.fragment.PersonalVideoListFragment;
import com.blmvl.blvl.view.CenterAlignImageSpan;
import com.comod.baselib.fragment.AbsLazyFragment;
import com.comod.baselib.list.BaseListViewAdapter;
import com.comod.baselib.util.GridSpacingItemDecoration;
import com.comod.baselib.view.MultipleStatusLayout;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import e.c.a.k.a0;
import e.c.a.k.u;
import e.c.a.k.v;
import e.f.a.d.m0;
import e.f.a.d.n;
import e.f.a.d.r;
import e.r.a.a.a.j;
import e.r.a.a.e.e;
import h.a.a.l;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import me.pzyhe.gdlrup.R;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes.dex */
public class PersonalVideoListFragment extends AbsLazyFragment implements e.r.a.a.e.d, e {

    /* renamed from: e  reason: collision with root package name */
    public RecyclerView f806e;

    /* renamed from: f  reason: collision with root package name */
    public SmartRefreshLayout f807f;

    /* renamed from: g  reason: collision with root package name */
    public String f808g;

    /* renamed from: h  reason: collision with root package name */
    public MultipleStatusLayout f809h;
    public BaseListViewAdapter l;
    public int m;
    public int n;
    public int o;
    public EditText p;

    /* renamed from: i  reason: collision with root package name */
    public boolean f810i = false;
    public int j = 1;
    public boolean k = true;
    public String q = "";
    public LinearLayoutManager r = null;

    /* loaded from: classes.dex */
    public class a extends RecyclerView.OnScrollListener {
        public a() {
        }

        @Override // android.support.v7.widget.RecyclerView.OnScrollListener
        public void onScrollStateChanged(@NonNull RecyclerView recyclerView, int i2) {
            super.onScrollStateChanged(recyclerView, i2);
        }

        @Override // android.support.v7.widget.RecyclerView.OnScrollListener
        public void onScrolled(@NonNull RecyclerView recyclerView, int i2, int i3) {
            super.onScrolled(recyclerView, i2, i3);
            try {
                if (PersonalVideoListFragment.this.l.getItemCount() - PersonalVideoListFragment.this.r.findLastVisibleItemPosition() < 6) {
                    PersonalVideoListFragment.this.A();
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    /* loaded from: classes.dex */
    public class b implements TextView.OnEditorActionListener {
        public b() {
        }

        @Override // android.widget.TextView.OnEditorActionListener
        public boolean onEditorAction(TextView textView, int i2, KeyEvent keyEvent) {
            if (i2 != 3) {
                return false;
            }
            e.c.a.i.d.b(PersonalVideoListFragment.this.f808g);
            PersonalVideoListFragment.this.w();
            h.a.a.c.d().a(new PersonalSearchEvent());
            return true;
        }
    }

    /* loaded from: classes.dex */
    public class c implements TextWatcher {
        public c() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
            if (TextUtils.isEmpty(charSequence.toString())) {
                e.c.a.i.d.b(PersonalVideoListFragment.this.f808g);
                PersonalVideoListFragment.this.a("");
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
            PersonalVideoListFragment.this.v();
            if (PersonalVideoListFragment.this.l.getItemCount() == 0) {
                PersonalVideoListFragment.this.f809h.d();
            }
        }

        @Override // e.c.a.i.a
        public void onException(int i2, String str) {
            super.onException(i2, str);
            if (!TextUtils.isEmpty(str)) {
                m0.c(PersonalVideoListFragment.this.getContext(), str);
            }
            PersonalVideoListFragment.this.v();
            if (PersonalVideoListFragment.this.l.getItemCount() == 0) {
                PersonalVideoListFragment.this.f809h.d();
            }
        }

        @Override // e.c.a.i.a
        public void onNetworkError() {
            super.onNetworkError();
            PersonalVideoListFragment.this.v();
            if (PersonalVideoListFragment.this.l.getItemCount() == 0) {
                PersonalVideoListFragment.this.f809h.f();
            }
        }

        @Override // e.c.a.i.a
        public void onSuccess(String str, String str2, boolean z, boolean z2) {
            super.onSuccess(str, str2, z, z2);
            try {
                PersonalVideoListFragment.this.v();
                if (!TextUtils.isEmpty(str)) {
                    List parseArray = JSON.parseArray(str, VideoBean.class);
                    if (parseArray == null || parseArray.isEmpty()) {
                        if (PersonalVideoListFragment.this.j == 1) {
                            PersonalVideoListFragment.this.l.clear();
                        }
                        PersonalVideoListFragment.this.f807f.d(false);
                        PersonalVideoListFragment.this.f807f.g();
                        PersonalVideoListFragment.this.k = false;
                    } else {
                        if (PersonalVideoListFragment.this.j == 1) {
                            PersonalVideoListFragment.this.l.refreshAddItems(parseArray);
                        } else {
                            PersonalVideoListFragment.this.l.addItems(parseArray);
                        }
                        PersonalVideoListFragment.j(PersonalVideoListFragment.this);
                    }
                }
                if (PersonalVideoListFragment.this.l.getItemCount() == 0) {
                    PersonalVideoListFragment.this.f809h.c();
                } else {
                    PersonalVideoListFragment.this.p.setVisibility(0);
                }
            } catch (Exception e2) {
                e2.printStackTrace();
                if (PersonalVideoListFragment.this.l.getItemCount() == 0) {
                    PersonalVideoListFragment.this.f809h.d();
                }
            }
        }
    }

    public static /* synthetic */ int j(PersonalVideoListFragment personalVideoListFragment) {
        int i2 = personalVideoListFragment.j;
        personalVideoListFragment.j = i2 + 1;
        return i2;
    }

    public final void A() {
        if (!this.f810i && this.k) {
            this.f810i = true;
            x();
        }
    }

    public final void D() {
        if (!this.f810i) {
            this.f810i = true;
            this.j = 1;
            this.f807f.d(true);
            this.f807f.g();
            this.k = true;
            x();
        }
    }

    public final void E() {
        String format = String.format("  %s", getResources().getString(R.string.str_personal_video_search_hint));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(format);
        Drawable drawable = ContextCompat.getDrawable((Context) Objects.requireNonNull(getContext()), R.mipmap.ic_search);
        if (drawable != null) {
            drawable.setBounds(0, 0, n.a(getContext(), 12), n.a(getContext(), 12));
            spannableStringBuilder.setSpan(new CenterAlignImageSpan(drawable, 1), 0, 1, 17);
        }
        spannableStringBuilder.setSpan(new ForegroundColorSpan(-5000269), 2, format.length(), 33);
        this.p.setHint(spannableStringBuilder);
        this.p.setOnEditorActionListener(new b());
        this.p.addTextChangedListener(new c());
    }

    @Override // com.comod.baselib.fragment.AbsLazyFragment
    public void initView(View view) {
        try {
            if (getArguments() != null) {
                this.o = getArguments().getInt("key_type_video");
                if (this.o == 1) {
                    this.f808g = "/api/users/videos";
                    this.n = 13;
                    v.a("BL_PERSONAL_VIDEO_LIST_PAGE");
                } else if (this.o == 2) {
                    this.f808g = "/api/users/likes";
                    this.n = 14;
                    v.a("BL_PERSONAL_VIDEO_LIKE_LIST_PAGE");
                }
                this.m = getArguments().getInt("key_uid");
                b(view);
                h.a.a.c.d().c(this);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @l(threadMode = ThreadMode.MAIN)
    public void onChangeVideoEvent(ChangeVideoEvent changeVideoEvent) {
        ArrayList arrayList;
        try {
            if (this.o == 2) {
                D();
            } else if (this.l != null && (arrayList = (ArrayList) this.l.getItems()) != null && !arrayList.isEmpty()) {
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    if (arrayList.get(i2) != null && ((VideoBean) arrayList.get(i2)).getId() == changeVideoEvent.getVid()) {
                        this.l.setItem(i2, changeVideoEvent.getItem());
                    }
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @Override // android.support.v4.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        h.a.a.c.d().d(this);
        e.c.a.i.d.b(this.f808g);
    }

    @Override // com.comod.baselib.fragment.AbsLazyFragment
    public void onLazyLoad() {
        SmartRefreshLayout smartRefreshLayout = this.f807f;
        if (smartRefreshLayout != null) {
            smartRefreshLayout.a();
        }
    }

    @l(threadMode = ThreadMode.MAIN)
    public void onPositionChangeEvent(PositionChangeEvent positionChangeEvent) {
        try {
            if (positionChangeEvent.getFrom() == this.n) {
                this.f806e.smoothScrollToPosition(positionChangeEvent.getPosition());
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @Override // com.comod.baselib.fragment.AbsFragment
    public int r() {
        return R.layout.fragment_personal_video;
    }

    public final void v() {
        this.f810i = false;
        this.f807f.d();
        this.f807f.b();
    }

    public final void w() {
        String trim = this.p.getText().toString().trim();
        if (TextUtils.isEmpty(trim)) {
            m0.c(getContext(), getContext().getResources().getString(R.string.key_word_empty_hint));
        } else {
            a(trim);
        }
    }

    public final void x() {
        this.f809h.a();
        e.c.a.i.d.b(this.f808g, String.valueOf(this.m), this.q, this.j, new d());
    }

    public final void b(View view) {
        try {
            this.f806e = (RecyclerView) view.findViewById(R.id.recyclerView);
            this.f807f = (SmartRefreshLayout) view.findViewById(R.id.smartRefreshLayout);
            this.f807f.a(a0.b(getContext()));
            this.f807f.a(a0.a(getContext()));
            this.f807f.a((e.r.a.a.e.b) this);
            this.f807f.a((e.r.a.a.e.d) this);
            if (this.o == 1) {
                this.r = new GridLayoutManager(getContext(), 2);
                this.f806e.setLayoutManager(this.r);
                this.f806e.addItemDecoration(new GridSpacingItemDecoration(2, n.a((Context) Objects.requireNonNull(getContext()), 10), true, true, true));
                this.l = new PersonalVideoAdapter(this.o);
                this.f806e.setAdapter(this.l);
            } else if (this.o == 2) {
                this.r = new LinearLayoutManager(getContext());
                this.r.setOrientation(1);
                this.f806e.setLayoutManager(this.r);
                this.l = new VideoMidCoverAdapter();
                this.f806e.setAdapter(this.l);
            }
            this.f809h = (MultipleStatusLayout) view.findViewById(R.id.multipleStatusLayout);
            this.f809h.setOnRetryClickListener(new View.OnClickListener() { // from class: e.c.a.g.r
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    PersonalVideoListFragment.this.c(view2);
                }
            });
            this.f806e.addOnScrollListener(new a());
            this.l.setOnItemClickListener(new BaseListViewAdapter.a() { // from class: e.c.a.g.s
                @Override // com.comod.baselib.list.BaseListViewAdapter.a
                public final void a(View view2, Object obj, int i2) {
                    PersonalVideoListFragment.this.b(view2, (VideoBean) obj, i2);
                }
            });
            this.p = (EditText) view.findViewById(R.id.et_search);
            this.p.setVisibility(8);
            E();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public /* synthetic */ void c(View view) {
        this.f807f.a();
    }

    public static PersonalVideoListFragment a(int i2, int i3) {
        PersonalVideoListFragment personalVideoListFragment = new PersonalVideoListFragment();
        Bundle bundle = new Bundle();
        bundle.putInt("key_type_video", i2);
        bundle.putInt("key_uid", i3);
        personalVideoListFragment.setArguments(bundle);
        return personalVideoListFragment;
    }

    public final void a(String str) {
        this.q = str;
        r.a((Context) Objects.requireNonNull(getContext()), this.p);
        this.f806e.smoothScrollToPosition(0);
        this.f807f.a();
    }

    @Override // e.r.a.a.e.b
    public void a(@NonNull j jVar) {
        A();
    }

    public /* synthetic */ void b(View view, VideoBean videoBean, int i2) {
        try {
            if (e.f.a.d.a0.a(videoBean)) {
                u.a().a(getContext(), videoBean.getId());
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @Override // e.r.a.a.e.d
    public void b(@NonNull j jVar) {
        D();
    }
}
