package com.blmvl.blvl.fragment;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.support.annotation.NonNull;
import android.support.v4.content.ContextCompat;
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
import com.blmvl.blvl.adapter.WorkManageAdapter;
import com.blmvl.blvl.bean.VideoBean;
import com.blmvl.blvl.bean.VideoShelfEvent;
import com.blmvl.blvl.bean.VideoTopEvent;
import com.blmvl.blvl.event.ChangeVideoEvent;
import com.blmvl.blvl.event.PositionChangeEvent;
import com.blmvl.blvl.fragment.WorkManageFragment;
import com.blmvl.blvl.view.CenterAlignImageSpan;
import com.comod.baselib.fragment.AbsLazyFragment;
import com.comod.baselib.list.BaseListViewAdapter;
import com.comod.baselib.view.MultipleStatusLayout;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import e.c.a.f.s0;
import e.c.a.k.a0;
import e.c.a.k.h;
import e.c.a.k.p;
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
public class WorkManageFragment extends AbsLazyFragment implements e.r.a.a.e.d, e, WorkManageAdapter.a {

    /* renamed from: e  reason: collision with root package name */
    public RecyclerView f912e;

    /* renamed from: f  reason: collision with root package name */
    public SmartRefreshLayout f913f;

    /* renamed from: g  reason: collision with root package name */
    public WorkManageAdapter f914g;

    /* renamed from: h  reason: collision with root package name */
    public MultipleStatusLayout f915h;

    /* renamed from: i  reason: collision with root package name */
    public boolean f916i = false;
    public int j = 1;
    public boolean k = true;
    public String l;
    public int m;
    public int n;
    public EditText o;
    public String p;

    /* loaded from: classes.dex */
    public class a extends RecyclerView.OnScrollListener {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ LinearLayoutManager f917a;

        public a(LinearLayoutManager linearLayoutManager) {
            this.f917a = linearLayoutManager;
        }

        @Override // android.support.v7.widget.RecyclerView.OnScrollListener
        public void onScrollStateChanged(@NonNull RecyclerView recyclerView, int i2) {
            super.onScrollStateChanged(recyclerView, i2);
        }

        @Override // android.support.v7.widget.RecyclerView.OnScrollListener
        public void onScrolled(@NonNull RecyclerView recyclerView, int i2, int i3) {
            super.onScrolled(recyclerView, i2, i3);
            try {
                if (WorkManageFragment.this.f914g.getItemCount() - this.f917a.findLastVisibleItemPosition() < 4) {
                    WorkManageFragment.this.A();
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
            e.c.a.i.d.b(WorkManageFragment.this.l);
            WorkManageFragment.this.w();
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
                e.c.a.i.d.b(WorkManageFragment.this.l);
                WorkManageFragment.this.a("");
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
            WorkManageFragment.this.v();
            if (WorkManageFragment.this.f914g.getItemCount() == 0) {
                WorkManageFragment.this.f915h.d();
            }
        }

        @Override // e.c.a.i.a
        public void onException(int i2, String str) {
            super.onException(i2, str);
            WorkManageFragment.this.v();
            if (!TextUtils.isEmpty(str)) {
                m0.c(WorkManageFragment.this.getContext(), str);
            }
            if (WorkManageFragment.this.f914g.getItemCount() == 0) {
                WorkManageFragment.this.f915h.d();
            }
        }

        @Override // e.c.a.i.a
        public void onNetworkError() {
            super.onNetworkError();
            WorkManageFragment.this.v();
            if (WorkManageFragment.this.f914g.getItemCount() == 0) {
                WorkManageFragment.this.f915h.f();
            }
        }

        @Override // e.c.a.i.a
        public void onSuccess(String str, String str2, boolean z, boolean z2) {
            super.onSuccess(str, str2, z, z2);
            try {
                WorkManageFragment.this.v();
                if (!TextUtils.isEmpty(str)) {
                    List parseArray = JSON.parseArray(str, VideoBean.class);
                    if (parseArray == null || parseArray.isEmpty()) {
                        if (WorkManageFragment.this.j == 1) {
                            WorkManageFragment.this.f914g.clear();
                        }
                        WorkManageFragment.this.f913f.d(false);
                        WorkManageFragment.this.f913f.g();
                        WorkManageFragment.this.k = false;
                    } else {
                        if (WorkManageFragment.this.j == 1) {
                            WorkManageFragment.this.f914g.refreshAddItems(parseArray);
                        } else {
                            WorkManageFragment.this.f914g.addItems(parseArray);
                        }
                        WorkManageFragment.g(WorkManageFragment.this);
                    }
                }
                if (WorkManageFragment.this.f914g.getItemCount() == 0) {
                    WorkManageFragment.this.f915h.c();
                }
            } catch (Exception e2) {
                e2.printStackTrace();
                if (WorkManageFragment.this.f914g.getItemCount() == 0) {
                    WorkManageFragment.this.f915h.d();
                }
            }
        }
    }

    public static /* synthetic */ int g(WorkManageFragment workManageFragment) {
        int i2 = workManageFragment.j;
        workManageFragment.j = i2 + 1;
        return i2;
    }

    public final void A() {
        if (!this.f916i && this.k) {
            this.f916i = true;
            x();
        }
    }

    public final void D() {
        if (!this.f916i) {
            this.f916i = true;
            this.j = 1;
            this.f913f.d(true);
            this.f913f.g();
            this.k = true;
            x();
        }
    }

    public final void E() {
        if (this.m == 1) {
            this.o.setVisibility(0);
            String format = String.format("  %s", getResources().getString(R.string.str_personal_video_search_hint));
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(format);
            Drawable drawable = ContextCompat.getDrawable((Context) Objects.requireNonNull(getContext()), R.mipmap.ic_search);
            if (drawable != null) {
                drawable.setBounds(0, 0, n.a(getContext(), 12), n.a(getContext(), 12));
                spannableStringBuilder.setSpan(new CenterAlignImageSpan(drawable, 1), 0, 1, 17);
            }
            spannableStringBuilder.setSpan(new ForegroundColorSpan(-5000269), 2, format.length(), 33);
            this.o.setHint(spannableStringBuilder);
        } else {
            this.o.setVisibility(8);
        }
        this.o.setOnEditorActionListener(new b());
        this.o.addTextChangedListener(new c());
    }

    @Override // com.comod.baselib.fragment.AbsLazyFragment
    public void initView(View view) {
        try {
            if (getArguments() != null) {
                this.m = getArguments().getInt("type");
                if (this.m == 1) {
                    this.l = "/api/works/release";
                    this.n = 18;
                    v.a("BL_WORK_MANAGE_RELEASE_PAGE");
                } else if (this.m == 2) {
                    this.l = "/api/works/wait";
                    v.a("BL_WORK_MANAGE_WAIT_PAGE");
                } else if (this.m == 3) {
                    this.l = "/api/works/reject";
                    v.a("BL_WORK_MANAGE_REJECT_PAGE");
                } else if (this.m == 4) {
                    this.l = "/api/works/hide";
                    this.n = 19;
                    v.a("BL_WORK_MANAGE_HIDE_PAGE");
                }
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
            if (!(this.f914g == null || this.f914g.getItems() == null || (arrayList = (ArrayList) this.f914g.getItems()) == null || arrayList.isEmpty())) {
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    if (arrayList.get(i2) != null && ((VideoBean) arrayList.get(i2)).getId() == changeVideoEvent.getVid()) {
                        this.f914g.setItem(i2, changeVideoEvent.getItem());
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
        e.c.a.i.d.b(this.l);
        h.f8579a = "";
        h.a.a.c.d().d(this);
    }

    @Override // com.comod.baselib.fragment.AbsLazyFragment
    public void onLazyLoad() {
        SmartRefreshLayout smartRefreshLayout = this.f913f;
        if (smartRefreshLayout != null) {
            smartRefreshLayout.a();
        }
    }

    @l(threadMode = ThreadMode.MAIN)
    public void onPositionChangeEvent(PositionChangeEvent positionChangeEvent) {
        try {
            if (positionChangeEvent.getFrom() == this.n) {
                this.f912e.smoothScrollToPosition(positionChangeEvent.getPosition());
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @l(threadMode = ThreadMode.MAIN)
    public void onVideoShelfEvent(VideoShelfEvent videoShelfEvent) {
        try {
            if (videoShelfEvent.getType() == this.m) {
                this.f914g.clearItems();
                D();
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @l(threadMode = ThreadMode.MAIN)
    public void onVideoTopEvent(VideoTopEvent videoTopEvent) {
        ArrayList arrayList;
        try {
            if (!(videoTopEvent.getType() != this.m || (arrayList = (ArrayList) this.f914g.getItems()) == null || arrayList.isEmpty())) {
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    if (((VideoBean) arrayList.get(i2)).getId() == videoTopEvent.getId()) {
                        ((VideoBean) arrayList.get(i2)).setIs_top(videoTopEvent.getTop());
                        this.f914g.notifyItemChanged(i2);
                        return;
                    }
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @Override // com.comod.baselib.fragment.AbsFragment
    public int r() {
        return R.layout.fragment_work_manage;
    }

    public final void v() {
        this.f916i = false;
        this.f913f.d();
        this.f913f.b();
    }

    public final void w() {
        String trim = this.o.getText().toString().trim();
        if (TextUtils.isEmpty(trim)) {
            m0.c(getContext(), ((Context) Objects.requireNonNull(getContext())).getResources().getString(R.string.key_word_empty_hint));
        } else {
            a(trim);
        }
    }

    public final void x() {
        this.f915h.a();
        e.c.a.i.d.a(this.l, this.p, this.j, new d());
    }

    public final void b(View view) {
        this.f912e = (RecyclerView) view.findViewById(R.id.recyclerView);
        this.f913f = (SmartRefreshLayout) view.findViewById(R.id.smartRefreshLayout);
        this.f913f.a(a0.b(getContext()));
        this.f913f.a(a0.a(getContext()));
        this.f913f.a((e.r.a.a.e.d) this);
        this.f913f.a((e.r.a.a.e.b) this);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext());
        linearLayoutManager.setOrientation(1);
        this.f912e.setLayoutManager(linearLayoutManager);
        this.f914g = new WorkManageAdapter();
        this.f914g.a(this.m);
        this.f914g.setOnMoreClickListener(this);
        this.f912e.setAdapter(this.f914g);
        this.f912e.addOnScrollListener(new a(linearLayoutManager));
        this.f914g.setOnItemClickListener(new BaseListViewAdapter.a() { // from class: e.c.a.g.q0
            @Override // com.comod.baselib.list.BaseListViewAdapter.a
            public final void a(View view2, Object obj, int i2) {
                WorkManageFragment.this.b(view2, (VideoBean) obj, i2);
            }
        });
        this.f915h = (MultipleStatusLayout) view.findViewById(R.id.multipleStatusLayout);
        this.f915h.setOnRetryClickListener(new View.OnClickListener() { // from class: e.c.a.g.r0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                WorkManageFragment.this.c(view2);
            }
        });
        this.o = (EditText) view.findViewById(R.id.et_search);
        E();
    }

    public /* synthetic */ void c(View view) {
        this.f913f.a();
    }

    public static WorkManageFragment a(int i2) {
        WorkManageFragment workManageFragment = new WorkManageFragment();
        Bundle bundle = new Bundle();
        bundle.putInt("type", i2);
        workManageFragment.setArguments(bundle);
        return workManageFragment;
    }

    public final void a(String str) {
        this.p = str;
        h.f8579a = str;
        r.a((Context) Objects.requireNonNull(getContext()), this.o);
        this.f912e.smoothScrollToPosition(0);
        this.f913f.a();
    }

    @Override // e.r.a.a.e.b
    public void a(@NonNull j jVar) {
        A();
    }

    @Override // com.blmvl.blvl.adapter.WorkManageAdapter.a
    public void a(View view, VideoBean videoBean, int i2) {
        try {
            p.a(getContext(), new s0((Context) Objects.requireNonNull(getActivity()), videoBean, this.m));
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public /* synthetic */ void b(View view, VideoBean videoBean, int i2) {
        try {
            if (videoBean.getStatus() != 1) {
                m0.c(getContext(), getContext().getString(R.string.str_can_not_view_video));
            } else if (e.f.a.d.a0.a(videoBean)) {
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
