package com.slzhibo.library.utils.live;

import com.slzhibo.library.model.HJProductContentEntity;

import java.util.ArrayList;
import java.util.List;

/* renamed from: e.t.a.i.k0.m */
/* loaded from: classes2.dex */
public class ProductEntityManage {

    /* renamed from: a */
    public List<HJProductContentEntity> f20233a;

    /* renamed from: b */
    public List<HJProductContentEntity> f20234b;

    /* renamed from: c */
    public List<String> f20235c;

    /* renamed from: d */
    public List<String> f20236d;

    /* renamed from: e */
    public List<HJProductContentEntity> f20237e;

    /* compiled from: ProductEntityManage.java */
    /* renamed from: e.t.a.i.k0.m$b */
    /* loaded from: classes2.dex */
    public static class C6030b {

        /* renamed from: a */
        public static final ProductEntityManage f20238a = new ProductEntityManage();
    }

    /* renamed from: g */
    public static ProductEntityManage m1257g() {
        return C6030b.f20238a;
    }

    /* renamed from: a */
    public void m1267a(String str) {
        if (!this.f20236d.contains(str)) {
            this.f20236d.add(str);
        }
    }

    /* renamed from: b */
    public void m1264b(List<HJProductContentEntity> list) {
        this.f20233a.clear();
        this.f20233a.addAll(list);
    }

    /* renamed from: c */
    public List<HJProductContentEntity> m1263c() {
        return this.f20233a;
    }

    /* renamed from: d */
    public void m1260d(List<HJProductContentEntity> list) {
        this.f20234b.clear();
        this.f20234b.addAll(list);
    }

    /* renamed from: e */
    public List<String> m1259e() {
        return this.f20235c;
    }

    /* renamed from: f */
    public List<HJProductContentEntity> m1258f() {
        return this.f20234b;
    }

    public ProductEntityManage() {
        this.f20233a = new ArrayList();
        this.f20234b = new ArrayList();
        this.f20235c = new ArrayList();
        this.f20236d = new ArrayList();
        this.f20237e = new ArrayList();
    }

    /* renamed from: c */
    public void m1262c(List<HJProductContentEntity> list) {
        if (list != null) {
            this.f20235c.clear();
            for (HJProductContentEntity hJProductContentEntity : list) {
                if (hJProductContentEntity.isUploadCompleteBoolean()) {
                    this.f20235c.add(hJProductContentEntity.uploadId);
                }
            }
        }
    }

    /* renamed from: a */
    public void m1266a(List<HJProductContentEntity> list) {
        if (list != null) {
            for (HJProductContentEntity hJProductContentEntity : list) {
                if (hJProductContentEntity.isUploadCompleteBoolean()) {
                    this.f20237e.add(hJProductContentEntity);
                }
            }
        }
    }

    /* renamed from: b */
    public List<String> m1265b() {
        return this.f20236d;
    }

    /* renamed from: d */
    public List<HJProductContentEntity> m1261d() {
        return this.f20237e;
    }

    /* renamed from: a */
    public void m1268a() {
        List<HJProductContentEntity> list = this.f20233a;
        if (list != null) {
            list.clear();
        }
        List<HJProductContentEntity> list2 = this.f20234b;
        if (list2 != null) {
            list2.clear();
        }
    }
}
