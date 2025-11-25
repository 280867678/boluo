package com.slzhibo.library.ui.view.widget.guideview;

import android.graphics.Bitmap;
import android.support.annotation.IntRange;
import android.view.View;
import e.t.a.h.f.k.q.c;
import e.t.a.h.f.k.q.e;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public class GuideBuilder {

    /* renamed from: b  reason: collision with root package name */
    public boolean f5193b;

    /* renamed from: d  reason: collision with root package name */
    public b f5195d;

    /* renamed from: e  reason: collision with root package name */
    public a f5196e;

    /* renamed from: c  reason: collision with root package name */
    public List<c> f5194c = new ArrayList();

    /* renamed from: a  reason: collision with root package name */
    public Configuration f5192a = new Configuration();

    /* loaded from: classes2.dex */
    public enum SlideState {
        UP,
        DOWN
    }

    /* loaded from: classes2.dex */
    public interface a {
        void a(SlideState slideState);
    }

    /* loaded from: classes2.dex */
    public interface b {
        void onDismiss();

        void onShown();
    }

    public GuideBuilder a(@IntRange(from = 0, to = 255) int i2) {
        if (!this.f5193b) {
            if (i2 < 0 || i2 > 255) {
                i2 = 0;
            }
            this.f5192a.j = i2;
            return this;
        }
        throw new BuildException("Already created. rebuild a new one.");
    }

    public GuideBuilder b(int i2) {
        if (!this.f5193b) {
            this.f5192a.n = i2;
            return this;
        }
        throw new BuildException("Already created. rebuild a new one.");
    }

    public GuideBuilder a(View view) {
        if (!this.f5193b) {
            this.f5192a.f5184b = view;
            return this;
        }
        throw new BuildException("Already created. rebuild a new one.");
    }

    public GuideBuilder a(Bitmap bitmap) {
        this.f5192a.f5185c = bitmap;
        return this;
    }

    public GuideBuilder a(c cVar) {
        if (!this.f5193b) {
            this.f5194c.add(cVar);
            return this;
        }
        throw new BuildException("Already created, rebuild a new one.");
    }

    public GuideBuilder a(b bVar) {
        if (!this.f5193b) {
            this.f5195d = bVar;
            return this;
        }
        throw new BuildException("Already created, rebuild a new one.");
    }

    public e a() {
        e eVar = new e();
        eVar.a((c[]) this.f5194c.toArray(new c[this.f5194c.size()]));
        eVar.a(this.f5192a);
        eVar.setCallback(this.f5195d);
        eVar.setOnSlideListener(this.f5196e);
        this.f5194c = null;
        this.f5192a = null;
        this.f5195d = null;
        this.f5193b = true;
        return eVar;
    }
}
