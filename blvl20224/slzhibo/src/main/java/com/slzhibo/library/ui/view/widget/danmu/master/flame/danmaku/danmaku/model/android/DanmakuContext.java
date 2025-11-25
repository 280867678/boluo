package com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.android;

import e.t.a.h.f.k.n.a.a.a.b.a.c;
import e.t.a.h.f.k.n.a.a.a.b.a.j;
import e.t.a.h.f.k.n.a.a.a.b.a.r.b;
import e.t.a.h.f.k.n.a.a.a.b.a.r.d;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* loaded from: classes2.dex */
public class DanmakuContext implements Cloneable {

    /* renamed from: e  reason: collision with root package name */
    public e.t.a.h.f.k.n.a.a.a.b.a.a f5086e;

    /* renamed from: f  reason: collision with root package name */
    public List<WeakReference<a>> f5087f;

    /* renamed from: i  reason: collision with root package name */
    public b f5090i;
    public boolean j;
    public boolean k;

    /* renamed from: b  reason: collision with root package name */
    public int f5083b = c.f13349a;

    /* renamed from: c  reason: collision with root package name */
    public float f5084c = 1.0f;

    /* renamed from: d  reason: collision with root package name */
    public float f5085d = 1.0f;

    /* renamed from: g  reason: collision with root package name */
    public boolean f5088g = false;

    /* renamed from: h  reason: collision with root package name */
    public boolean f5089h = false;
    public e.t.a.h.f.k.n.a.a.a.b.a.b l = new e.t.a.h.f.k.n.a.a.a.b.a.r.a();
    public j m = new j();
    public e.t.a.h.f.k.n.a.a.a.a.b n = new e.t.a.h.f.k.n.a.a.a.a.b();
    public d o = d.c();
    public e.t.a.h.f.k.n.a.a.a.b.a.r.c p = e.t.a.h.f.k.n.a.a.a.b.a.r.c.f13406i;
    public byte q = 0;

    /* loaded from: classes2.dex */
    public enum DanmakuConfigTag {
        FT_DANMAKU_VISIBILITY,
        FB_DANMAKU_VISIBILITY,
        L2R_DANMAKU_VISIBILITY,
        R2L_DANMAKU_VISIBILIY,
        SPECIAL_DANMAKU_VISIBILITY,
        TYPEFACE,
        TRANSPARENCY,
        SCALE_TEXTSIZE,
        MAXIMUM_NUMS_IN_SCREEN,
        DANMAKU_STYLE,
        DANMAKU_BOLD,
        COLOR_VALUE_WHITE_LIST,
        USER_ID_BLACK_LIST,
        USER_HASH_BLACK_LIST,
        SCROLL_SPEED_FACTOR,
        BLOCK_GUEST_DANMAKU,
        DUPLICATE_MERGING_ENABLED,
        MAXIMUN_LINES,
        OVERLAPPING_ENABLE,
        ALIGN_BOTTOM,
        DANMAKU_MARGIN,
        DANMAKU_SYNC;

        public boolean isVisibilityRelatedTag() {
            return equals(FT_DANMAKU_VISIBILITY) || equals(FB_DANMAKU_VISIBILITY) || equals(L2R_DANMAKU_VISIBILITY) || equals(R2L_DANMAKU_VISIBILIY) || equals(SPECIAL_DANMAKU_VISIBILITY) || equals(COLOR_VALUE_WHITE_LIST) || equals(USER_ID_BLACK_LIST);
        }
    }

    /* loaded from: classes2.dex */
    public interface a {
        boolean a(DanmakuContext danmakuContext, DanmakuConfigTag danmakuConfigTag, Object... objArr);
    }

    public DanmakuContext() {
        new ArrayList();
        new ArrayList();
        new ArrayList();
        new ArrayList();
    }

    public static DanmakuContext h() {
        return new DanmakuContext();
    }

    public e.t.a.h.f.k.n.a.a.a.b.a.b a() {
        return this.l;
    }

    public DanmakuContext b(float f2) {
        if (this.f5084c != f2) {
            this.f5084c = f2;
            this.l.i();
            this.l.b(f2);
            this.m.e();
            this.m.h();
            a(DanmakuConfigTag.SCALE_TEXTSIZE, Float.valueOf(f2));
        }
        return this;
    }

    public DanmakuContext c(float f2) {
        if (this.f5085d != f2) {
            this.f5085d = f2;
            this.o.a(f2);
            this.m.e();
            this.m.h();
            a(DanmakuConfigTag.SCROLL_SPEED_FACTOR, Float.valueOf(f2));
        }
        return this;
    }

    public Object clone() throws CloneNotSupportedException {
        return super.clone();
    }

    public boolean d() {
        return this.j;
    }

    public boolean e() {
        return this.k;
    }

    public DanmakuContext f() {
        this.l = new e.t.a.h.f.k.n.a.a.a.b.a.r.a();
        this.m = new j();
        this.n.a();
        this.o = d.c();
        return this;
    }

    public void g() {
        List<WeakReference<a>> list = this.f5087f;
        if (list != null) {
            list.clear();
            this.f5087f = null;
        }
    }

    public DanmakuContext a(float f2) {
        int i2 = (int) (c.f13349a * f2);
        if (i2 != this.f5083b) {
            this.f5083b = i2;
            this.l.a(i2);
            a(DanmakuConfigTag.TRANSPARENCY, Float.valueOf(f2));
        }
        return this;
    }

    public final <T> void a(String str, T t, boolean z) {
        this.n.a(str, z).a(t);
    }

    public boolean c() {
        return this.f5088g;
    }

    public DanmakuContext b(boolean z) {
        if (this.f5088g != z) {
            this.f5088g = z;
            this.m.c();
            a(DanmakuConfigTag.DUPLICATE_MERGING_ENABLED, Boolean.valueOf(z));
        }
        return this;
    }

    public DanmakuContext a(boolean z) {
        this.l.b(z);
        a(DanmakuConfigTag.DANMAKU_BOLD, Boolean.valueOf(z));
        return this;
    }

    public DanmakuContext a(Map<Integer, Boolean> map) {
        this.k = map != null;
        if (map == null) {
            this.n.c("1019_Filter", false);
        } else {
            a("1019_Filter", map, false);
        }
        this.m.c();
        a(DanmakuConfigTag.OVERLAPPING_ENABLE, map);
        return this;
    }

    public boolean b() {
        return this.f5089h;
    }

    public DanmakuContext b(Map<Integer, Integer> map) {
        this.j = map != null;
        if (map == null) {
            this.n.c("1018_Filter", false);
        } else {
            a("1018_Filter", map, false);
        }
        this.m.c();
        a(DanmakuConfigTag.MAXIMUN_LINES, map);
        return this;
    }

    public DanmakuContext a(b bVar, b.a aVar) {
        this.f5090i = bVar;
        b bVar2 = this.f5090i;
        if (bVar2 != null) {
            bVar2.a(aVar);
            this.l.a(this.f5090i);
        }
        return this;
    }

    public DanmakuContext a(e.t.a.h.f.k.n.a.a.a.b.a.a aVar) {
        this.f5086e = aVar;
        return this;
    }

    public void a(a aVar) {
        if (aVar == null || this.f5087f == null) {
            this.f5087f = Collections.synchronizedList(new ArrayList());
        }
        for (WeakReference<a> weakReference : this.f5087f) {
            if (aVar.equals(weakReference.get())) {
                return;
            }
        }
        this.f5087f.add(new WeakReference<>(aVar));
    }

    public final void a(DanmakuConfigTag danmakuConfigTag, Object... objArr) {
        List<WeakReference<a>> list = this.f5087f;
        if (list != null) {
            for (WeakReference<a> weakReference : list) {
                a aVar = weakReference.get();
                if (aVar != null) {
                    aVar.a(this, danmakuConfigTag, objArr);
                }
            }
        }
    }
}
