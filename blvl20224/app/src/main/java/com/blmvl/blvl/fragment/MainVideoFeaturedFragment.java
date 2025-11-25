package com.blmvl.blvl.fragment;

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import com.blmvl.blvl.activity.PostVideoActivity;
import com.blmvl.blvl.activity.SearchActivity;
import com.blmvl.blvl.fragment.MainVideoFeaturedFragment;
import com.comod.baselib.fragment.AbsLazyFragment;
import e.c.a.e.a1;
import e.c.a.e.o0;
import e.c.a.e.v0;
import e.c.a.e.w0;
import e.c.a.e.w2;
import e.c.a.k.z;
import e.f.a.b.d;
import e.f.a.d.a0;
import java.util.ArrayList;
import java.util.List;
import me.pzyhe.gdlrup.R;

/* loaded from: classes.dex */
public class MainVideoFeaturedFragment extends AbsLazyFragment {

    /* renamed from: e  reason: collision with root package name */
    public LinearLayout f794e;

    /* renamed from: f  reason: collision with root package name */
    public LinearLayout f795f;

    /* renamed from: g  reason: collision with root package name */
    public z f796g;

    /* loaded from: classes.dex */
    public class a extends z {
        public a(Context context, View view) {
            super(context, view);
        }

        @Override // e.c.a.k.z
        public List a(String str) {
            ArrayList arrayList = new ArrayList();
            try {
                MainVideoFeaturedFragment.this.b(str, arrayList);
            } catch (Exception e2) {
                e2.printStackTrace();
            }
            return arrayList;
        }

        @Override // e.c.a.k.z
        public d b(int i2) {
            if (i2 == 1) {
                return new w0();
            }
            if (i2 == 2) {
                return new w2();
            }
            if (i2 == 3) {
                return new a1();
            }
            if (i2 == 4 || i2 == 5 || i2 == 6) {
                return new v0();
            }
            if (i2 == 7) {
                return new o0();
            }
            return new v0();
        }

        @Override // e.c.a.k.z
        public String b() {
            return "/api/mvnew/home";
        }

        @Override // e.c.a.k.z
        public int c() {
            return 0;
        }

        @Override // e.c.a.k.z
        public String p() {
            return "getFeaturedVideo";
        }

        @Override // e.c.a.k.z
        public boolean v() {
            return false;
        }
    }

    public static MainVideoFeaturedFragment newInstance() {
        return new MainVideoFeaturedFragment();
    }

    public final void b(View view) {
        this.f796g = new a(getContext(), view);
    }

    public /* synthetic */ void c(View view) {
        PostVideoActivity.a(getContext());
    }

    public /* synthetic */ void d(View view) {
        SearchActivity.a(getContext());
    }

    @Override // com.comod.baselib.fragment.AbsLazyFragment
    public void initView(View view) {
        this.f794e = (LinearLayout) view.findViewById(R.id.layout_search);
        this.f795f = (LinearLayout) view.findViewById(R.id.layout_post);
        this.f795f.setOnClickListener(new View.OnClickListener() { // from class: e.c.a.g.o
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                MainVideoFeaturedFragment.this.c(view2);
            }
        });
        this.f794e.setOnClickListener(new View.OnClickListener() { // from class: e.c.a.g.p
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                MainVideoFeaturedFragment.this.d(view2);
            }
        });
        b(view);
    }

    @Override // android.support.v4.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        if (a0.a(this.f796g)) {
            this.f796g.C();
        }
    }

    @Override // com.comod.baselib.fragment.AbsLazyFragment
    public void onLazyLoad() {
        if (a0.a(this.f796g)) {
            this.f796g.E();
        }
    }

    @Override // com.comod.baselib.fragment.AbsFragment
    public int r() {
        return R.layout.fragment_main_video;
    }

    /* JADX WARN: Code restructure failed: missing block: B:45:0x0112, code lost:
        if (r9 == 1) goto L_0x0131;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0114, code lost:
        if (r9 == 2) goto L_0x0117;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0117, code lost:
        r8 = new com.blmvl.blvl.bean.FeaturedVideoBean();
        r8.setViewRenderType(5);
        r8.setItemList(r7.getItem().toJavaList(com.blmvl.blvl.bean.VideoBean.class));
        r14.add(r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0131, code lost:
        r8 = new com.blmvl.blvl.bean.FeaturedVideoBean();
        r8.setViewRenderType(6);
        r8.setItemList(r7.getItem().toJavaList(com.blmvl.blvl.bean.VideoBean.class));
        r14.add(r8);
     */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00a8 A[Catch: Exception -> 0x0170, TryCatch #0 {Exception -> 0x0170, blocks: (B:3:0x0008, B:5:0x0013, B:7:0x001d, B:8:0x0031, B:10:0x0038, B:12:0x0042, B:13:0x0056, B:15:0x005e, B:17:0x0068, B:19:0x00a2, B:21:0x00a8, B:22:0x00b2, B:24:0x00b8, B:26:0x00d0, B:28:0x00da, B:35:0x00f3, B:38:0x00fd, B:41:0x0107, B:48:0x0117, B:49:0x0131, B:50:0x014b, B:52:0x0166), top: B:57:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:67:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void b(String r13, List r14) {
        /*
            Method dump skipped, instructions count: 373
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.blmvl.blvl.fragment.MainVideoFeaturedFragment.b(java.lang.String, java.util.List):void");
    }
}
