package com.blmvl.blvl.activity;

import android.content.Context;
import android.content.Intent;
import android.graphics.Rect;
import android.os.Bundle;
import android.support.annotation.NonNull;
import android.support.v7.widget.DefaultItemAnimator;
import android.support.v7.widget.GridLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import com.alibaba.fastjson.JSON;
import com.blmvl.blvl.adapter.CreateCourseAdapter;
import com.blmvl.blvl.bean.CreateCourseBean;
import com.blmvl.blvl.bean.CreateCourseItemBean;
import com.comod.baselib.view.MultipleStatusLayout;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import e.c.a.k.a0;
import e.c.a.k.v;
import e.f.a.d.m0;
import e.f.a.d.n;
import e.r.a.a.a.j;
import e.r.a.a.e.d;
import me.pzyhe.gdlrup.R;

/* loaded from: classes.dex */
public class CreateCourseActivity extends AbsActivity implements d {

    /* renamed from: b  reason: collision with root package name */
    public RecyclerView f233b;

    /* renamed from: c  reason: collision with root package name */
    public CreateCourseAdapter f234c;

    /* renamed from: d  reason: collision with root package name */
    public SmartRefreshLayout f235d;

    /* renamed from: e  reason: collision with root package name */
    public MultipleStatusLayout f236e;

    /* loaded from: classes.dex */
    public class a extends RecyclerView.ItemDecoration {

        /* renamed from: a  reason: collision with root package name */
        public int f237a = 0;

        public a() {
        }

        @Override // android.support.v7.widget.RecyclerView.ItemDecoration
        public void getItemOffsets(@NonNull Rect rect, @NonNull View view, @NonNull RecyclerView recyclerView, @NonNull RecyclerView.State state) {
            super.getItemOffsets(rect, view, recyclerView, state);
            try {
                int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
                CreateCourseAdapter createCourseAdapter = (CreateCourseAdapter) recyclerView.getAdapter();
                if (createCourseAdapter != null) {
                    int itemViewType = createCourseAdapter.getItemViewType(childAdapterPosition);
                    int i2 = 0;
                    int i3 = childAdapterPosition - 1;
                    if (i3 >= 0) {
                        i2 = createCourseAdapter.getItemViewType(i3);
                    }
                    if (itemViewType == 2) {
                        if (i2 != 2) {
                            this.f237a = childAdapterPosition;
                        }
                        if ((childAdapterPosition - this.f237a) % 2 == 0) {
                            rect.left = n.a(CreateCourseActivity.this, 15);
                            rect.right = n.a(CreateCourseActivity.this, 15) / 2;
                            return;
                        }
                        rect.left = n.a(CreateCourseActivity.this, 15) / 2;
                        rect.right = n.a(CreateCourseActivity.this, 15);
                    } else if (itemViewType == 3) {
                        rect.left = n.a(CreateCourseActivity.this, 15);
                        rect.right = n.a(CreateCourseActivity.this, 15);
                        rect.bottom = n.a(CreateCourseActivity.this, 15);
                    }
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    /* loaded from: classes.dex */
    public class b extends GridLayoutManager.SpanSizeLookup {
        public b() {
        }

        @Override // android.support.v7.widget.GridLayoutManager.SpanSizeLookup
        public int getSpanSize(int i2) {
            return CreateCourseActivity.this.f234c.getItemViewType(i2) == 2 ? 1 : 2;
        }
    }

    /* loaded from: classes.dex */
    public class c extends e.c.a.i.a {
        public c() {
        }

        @Override // e.c.a.i.a
        public void onError() {
            super.onError();
            try {
                if (CreateCourseActivity.this.f234c.getItemCount() == 0) {
                    CreateCourseActivity.this.f236e.d();
                }
                CreateCourseActivity.this.f235d.d();
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }

        @Override // e.c.a.i.a
        public void onException(int i2, String str) {
            super.onException(i2, str);
            try {
                CreateCourseActivity.this.f235d.d();
                if (CreateCourseActivity.this.f234c.getItemCount() == 0) {
                    CreateCourseActivity.this.f236e.d();
                }
                if (!TextUtils.isEmpty(str)) {
                    m0.c(CreateCourseActivity.this, str);
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }

        @Override // e.c.a.i.a
        public void onNetworkError() {
            super.onNetworkError();
            try {
                if (CreateCourseActivity.this.f234c.getItemCount() == 0) {
                    CreateCourseActivity.this.f236e.f();
                }
                CreateCourseActivity.this.f235d.d();
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }

        @Override // e.c.a.i.a
        public void onSuccess(String str, String str2, boolean z, boolean z2) {
            super.onSuccess(str, str2, z, z2);
            try {
                CreateCourseActivity.this.f235d.d();
                CreateCourseActivity.this.f234c.clear();
                for (CreateCourseBean createCourseBean : JSON.parseArray(str, CreateCourseBean.class)) {
                    createCourseBean.setViewRenderType(1);
                    CreateCourseActivity.this.f234c.addItem(createCourseBean);
                    for (CreateCourseItemBean createCourseItemBean : createCourseBean.getItem()) {
                        if (createCourseBean.getType().equals("raiders")) {
                            createCourseItemBean.setViewRenderType(2);
                        } else {
                            createCourseItemBean.setViewRenderType(3);
                        }
                        CreateCourseActivity.this.f234c.addItem(createCourseItemBean);
                    }
                }
                if (CreateCourseActivity.this.f234c.getItemCount() == 0) {
                    CreateCourseActivity.this.f236e.c();
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    public final void G() {
        this.f236e.a();
        e.c.a.i.d.h(new c());
    }

    public final void N() {
        this.f233b = (RecyclerView) findViewById(R.id.recyclerView);
        this.f233b.setItemAnimator(new DefaultItemAnimator());
        GridLayoutManager gridLayoutManager = new GridLayoutManager(this, 2);
        this.f233b.setLayoutManager(gridLayoutManager);
        this.f233b.addItemDecoration(new a());
        this.f234c = new CreateCourseAdapter();
        this.f233b.setAdapter(this.f234c);
        gridLayoutManager.setSpanSizeLookup(new b());
        this.f236e = (MultipleStatusLayout) findViewById(R.id.multipleStatusLayout);
        this.f235d = (SmartRefreshLayout) findViewById(R.id.smartRefreshLayout);
        this.f235d.a(a0.b(this));
        this.f235d.a(this);
        this.f235d.a();
        v.a("BL_CREATE_COURSE_PAGE");
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    public int z() {
        return R.layout.activity_create_course;
    }

    public static void a(Context context) {
        context.startActivity(new Intent(context, CreateCourseActivity.class));
    }

    @Override // e.r.a.a.e.d
    public void b(@NonNull j jVar) {
        G();
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    public void a(Bundle bundle) {
        d(getString(R.string.str_create_course));
        N();
    }
}
