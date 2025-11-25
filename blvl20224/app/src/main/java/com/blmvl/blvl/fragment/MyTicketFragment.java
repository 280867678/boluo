package com.blmvl.blvl.fragment;

import android.content.Context;
import android.os.Bundle;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import com.alibaba.fastjson.JSON;
import com.blmvl.blvl.bean.MyTicketBean;
import com.comod.baselib.fragment.AbsLazyFragment;
import com.comod.baselib.util.SpacesItemDecoration;
import com.lzy.okgo.model.HttpParams;
import e.c.a.e.h1;
import e.c.a.k.z;
import e.f.a.b.d;
import e.f.a.d.a0;
import e.f.a.d.c;
import e.f.a.d.n;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import me.pzyhe.gdlrup.R;

/* loaded from: classes.dex */
public class MyTicketFragment extends AbsLazyFragment {

    /* renamed from: e  reason: collision with root package name */
    public z f803e;

    /* renamed from: f  reason: collision with root package name */
    public String f804f;

    /* renamed from: g  reason: collision with root package name */
    public String f805g;

    /* loaded from: classes.dex */
    public class a extends z<MyTicketBean> {
        public a(Context context, View view) {
            super(context, view);
        }

        @Override // e.c.a.k.z
        public List<MyTicketBean> a(String str) {
            ArrayList arrayList = new ArrayList();
            try {
                return !TextUtils.isEmpty(str) ? JSON.parseArray(str, MyTicketBean.class) : arrayList;
            } catch (Exception e2) {
                e2.printStackTrace();
                return arrayList;
            }
        }

        @Override // e.c.a.k.z
        public d<MyTicketBean> b(int i2) {
            return new h1();
        }

        @Override // e.c.a.k.z
        public int c() {
            return R.layout.item_my_ticket_default;
        }

        @Override // e.c.a.k.z
        public RecyclerView.ItemDecoration e() {
            return new SpacesItemDecoration(n.a((Context) Objects.requireNonNull(MyTicketFragment.this.getContext()), 12));
        }

        @Override // e.c.a.k.z
        public String p() {
            return MyTicketFragment.this.f805g;
        }

        @Override // e.c.a.k.z
        public boolean s() {
            return true;
        }

        @Override // e.c.a.k.z
        public String b() {
            return c.a("/api/users/myMvTicket");
        }

        @Override // e.c.a.k.z
        public void a(HttpParams httpParams) {
            httpParams.put("type", MyTicketFragment.this.f804f, new boolean[0]);
        }
    }

    @Override // com.comod.baselib.fragment.AbsLazyFragment
    public void initView(View view) {
        if (getArguments() != null) {
            int i2 = getArguments().getInt("key_type");
            if (i2 == 1) {
                this.f804f = "all";
                this.f805g = "getALLMyTicket";
            } else if (i2 == 2) {
                this.f804f = "used";
                this.f805g = "getUsedMyTicket";
            } else if (i2 == 3) {
                this.f804f = "timeout";
                this.f805g = "getExpiredMyTicket";
            }
            this.f803e = new a(getContext(), view);
        }
    }

    @Override // android.support.v4.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        if (a0.a(this.f803e)) {
            this.f803e.C();
        }
    }

    @Override // com.comod.baselib.fragment.AbsLazyFragment
    public void onLazyLoad() {
        if (a0.a(this.f803e)) {
            this.f803e.E();
        }
    }

    @Override // com.comod.baselib.fragment.AbsFragment
    public int r() {
        return R.layout.layout_abs_recyclerview;
    }

    public static MyTicketFragment a(int i2) {
        MyTicketFragment myTicketFragment = new MyTicketFragment();
        Bundle bundle = new Bundle();
        bundle.putInt("key_type", i2);
        myTicketFragment.setArguments(bundle);
        return myTicketFragment;
    }
}
