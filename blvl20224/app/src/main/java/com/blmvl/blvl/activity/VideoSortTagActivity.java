package com.blmvl.blvl.activity;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.support.v4.app.FragmentManager;
import android.support.v4.view.ViewPager;
import android.text.TextUtils;
import android.view.View;
import com.alibaba.fastjson.JSON;
import com.blmvl.blvl.bean.SortTagBean;
import com.blmvl.blvl.fragment.SortTagFragment;
import e.c.a.k.m;
import e.f.a.d.g;
import e.f.a.d.m0;
import e.f.a.d.s;
import e.f.a.d.v;
import e.f.b.a.e.c.a.c;
import e.f.b.a.e.c.a.d;
import java.util.ArrayList;
import java.util.List;
import me.pzyhe.gdlrup.R;

/* loaded from: classes.dex */
public class VideoSortTagActivity extends AbsActivity {

    /* renamed from: b  reason: collision with root package name */
    public View f629b;

    /* loaded from: classes.dex */
    public class a extends e.c.a.i.a {
        public a() {
        }

        @Override // e.c.a.i.a
        public void onError() {
            super.onError();
            VideoSortTagActivity.this.finish();
        }

        @Override // e.c.a.i.a
        public void onException(int i2, String str) {
            super.onException(i2, str);
            if (!TextUtils.isEmpty(str)) {
                m0.a(str);
            }
            VideoSortTagActivity.this.finish();
        }

        @Override // e.c.a.i.a
        public void onNetworkError() {
            super.onNetworkError();
            VideoSortTagActivity.this.finish();
        }

        @Override // e.c.a.i.a
        public void onSuccess(String str, String str2, boolean z, boolean z2) {
            super.onSuccess(str, str2, z, z2);
            VideoSortTagActivity.this.f629b.setVisibility(8);
            if (!TextUtils.isEmpty(str)) {
                VideoSortTagActivity.this.c(JSON.parseArray(str, SortTagBean.class));
            }
        }
    }

    /* loaded from: classes.dex */
    public class b extends g {
        public b(Context context, Activity activity, List list, List list2, List list3, FragmentManager fragmentManager) {
            super(context, activity, list, list2, list3, fragmentManager);
        }

        @Override // e.f.a.d.g
        public d a(Context context, int i2, ViewPager viewPager, List<String> list, List<Integer> list2) {
            return m.a(context, i2, list, viewPager);
        }

        @Override // e.f.a.d.g
        public boolean a() {
            return false;
        }

        @Override // e.f.a.d.g
        public c c(Context context) {
            return m.a(context, VideoSortTagActivity.this.getResources().getColor(R.color.color_fcd935));
        }
    }

    public final void G() {
        e.c.a.i.d.r(new a());
    }

    public final void c(List<SortTagBean> list) {
        if (v.b(list)) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            for (int i2 = 0; i2 < list.size(); i2++) {
                arrayList.add(list.get(i2).getTab_name());
                arrayList2.add(SortTagFragment.a(list.get(i2).getTags_ary()));
            }
            new b(this, this, arrayList, arrayList2, null, getSupportFragmentManager());
        }
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    public int z() {
        return R.layout.activity_video_sort_tag;
    }

    public static void a(Context context) {
        s.a(context, VideoSortTagActivity.class);
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    public void a(Bundle bundle) {
        d(getString(R.string.str_sort_tag));
        this.f629b = findViewById(R.id.view_loading);
        G();
    }
}
