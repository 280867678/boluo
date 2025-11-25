package com.slzhibo.library.utils.live;

import android.text.TextUtils;

import com.slzhibo.library.model.LiveEntity;

import java.util.ArrayList;
import java.util.List;

/* renamed from: e.t.a.i.k0.k */
/* loaded from: classes2.dex */
public class LiveManagerUtils {

    /* renamed from: a */
    public List<LiveEntity> f20213a;

    /* renamed from: b */
    public LiveEntity f20214b;

    /* renamed from: c */
    public String f20215c;

    /* compiled from: LiveManagerUtils.java */
    /* renamed from: e.t.a.i.k0.k$b */
    /* loaded from: classes2.dex */
    public static class C6024b {

        /* renamed from: a */
        public static final LiveManagerUtils f20216a = new LiveManagerUtils();
    }

    /* renamed from: d */
    public static LiveManagerUtils m1312d() {
        return C6024b.f20216a;
    }

    /* renamed from: a */
    public void m1316a(String str, LiveEntity liveEntity) {
        this.f20215c = str;
        this.f20214b = liveEntity;
    }

    /* renamed from: b */
    public int m1314b() {
        if (TextUtils.isEmpty(this.f20215c)) {
            return 0;
        }
        for (int i = 0; i < m1313c().size(); i++) {
            if (TextUtils.equals(this.f20215c, m1313c().get(i).liveId)) {
                return i;
            }
        }
        return 0;
    }

    /* renamed from: c */
    public ArrayList<LiveEntity> m1313c() {
        List<LiveEntity> list = this.f20213a;
        return list == null ? new ArrayList<>() : (ArrayList) list;
    }

    public LiveManagerUtils() {
    }

    /* renamed from: a */
    public void m1315a(List<LiveEntity> list) {
        this.f20213a = list;
    }

    /* renamed from: a */
    public LiveEntity m1317a() {
        return this.f20214b;
    }
}
