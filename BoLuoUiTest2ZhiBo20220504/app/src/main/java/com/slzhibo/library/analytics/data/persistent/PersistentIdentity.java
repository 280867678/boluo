package com.slzhibo.library.analytics.data.persistent;

import android.annotation.SuppressLint;
import android.content.SharedPreferences;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;

@SuppressLint({"CommitPrefEdits"})
/* renamed from: e.t.a.d.v.g.d */
/* loaded from: classes2.dex */
public abstract class PersistentIdentity<T> {

    /* renamed from: a */
    public final Future<SharedPreferences> f17594a;

    /* renamed from: b */
    public final AbstractC4794a f17595b;

    /* renamed from: c */
    public final String f17596c;

    /* renamed from: d */
    public T f17597d;

    /* compiled from: PersistentIdentity.java */
    /* renamed from: e.t.a.d.v.g.d$a */
    /* loaded from: classes2.dex */
    public interface AbstractC4794a<T> {
        /* renamed from: a */
        String mo4455a(T t);

        T create();

        T load(String str);
    }

    public PersistentIdentity(Future<SharedPreferences> future, String str, AbstractC4794a<T> aVar) {
        this.f17594a = future;
        this.f17595b = aVar;
        this.f17596c = str;
    }

    /* renamed from: a */
    public T m4459a() {
        if (this.f17597d == null) {
            synchronized (this.f17594a) {
                String str = null;
                try {
                    SharedPreferences sharedPreferences = this.f17594a.get();
                    if (sharedPreferences != null) {
                        str = sharedPreferences.getString(this.f17596c, null);
                    }
                } catch (InterruptedException | ExecutionException unused) {
                }
                if (str == null) {
                    this.f17597d = (T) this.f17595b.create();
                } else {
                    this.f17597d = (T) this.f17595b.load(str);
                }
            }
        }
        return this.f17597d;
    }

    /* renamed from: a */
    public void m4458a(T t) {
        this.f17597d = t;
        synchronized (this.f17594a) {
            SharedPreferences sharedPreferences = null;
            try {
                sharedPreferences = this.f17594a.get();
            } catch (InterruptedException | ExecutionException unused) {
            }
            if (sharedPreferences != null) {
                SharedPreferences.Editor edit = sharedPreferences.edit();
                if (this.f17597d == null) {
                    this.f17597d = (T) this.f17595b.create();
                }
                edit.putString(this.f17596c, this.f17595b.mo4455a(this.f17597d));
                edit.apply();
            }
        }
    }
}
