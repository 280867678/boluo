package com.blmvl.blvl;



/* renamed from: h.a.b.j.c */
public final class LongHashMap<T> {

    /* renamed from: a */
    public C6263a<T>[] f21025a;

    /* renamed from: b */
    public int f21026b;

    /* renamed from: c */
    public int f21027c;

    /* renamed from: d */
    public int f21028d;

    /* renamed from: h.a.b.j.c$a */
    /* compiled from: LongHashMap */
    public static final class C6263a<T> {

        /* renamed from: a */
        public final long f21029a;

        /* renamed from: b */
        public T f21030b;

        /* renamed from: c */
        public C6263a<T> f21031c;

        public C6263a(long j, T t, C6263a<T> aVar) {
            this.f21029a = j;
            this.f21030b = t;
            this.f21031c = aVar;
        }
    }

    public LongHashMap() {
        this(16);
    }

    /* renamed from: a */
    public T mo41902a(long j) {
        for (C6263a<T> aVar = this.f21025a[((((int) j) ^ ((int) (j >>> 32))) & Integer.MAX_VALUE) % this.f21026b]; aVar != null; aVar = aVar.f21031c) {
            if (aVar.f21029a == j) {
                return aVar.f21030b;
            }
        }
        return null;
    }

    /* renamed from: b */
    public T mo41905b(long j) {
        int i = ((((int) j) ^ ((int) (j >>> 32))) & Integer.MAX_VALUE) % this.f21026b;
        C6263a<T> aVar = this.f21025a[i];
        C6263a<T> aVar2 = null;
        while (aVar != null) {
            C6263a<T> aVar3 = aVar.f21031c;
            if (aVar.f21029a == j) {
                if (aVar2 == null) {
                    this.f21025a[i] = aVar3;
                } else {
                    aVar2.f21031c = aVar3;
                }
                this.f21028d--;
                return aVar.f21030b;
            }
            aVar2 = aVar;
            aVar = aVar3;
        }
        return null;
    }

    public LongHashMap(int i) {
        this.f21026b = i;
        this.f21027c = (i * 4) / 3;
        this.f21025a = new C6263a[i];
    }

    /* renamed from: a */
    public T mo41903a(long j, T t) {
        int i = ((((int) j) ^ ((int) (j >>> 32))) & Integer.MAX_VALUE) % this.f21026b;
        C6263a<T> aVar = this.f21025a[i];
        for (C6263a<T> aVar2 = aVar; aVar2 != null; aVar2 = aVar2.f21031c) {
            if (aVar2.f21029a == j) {
                T t2 = aVar2.f21030b;
                aVar2.f21030b = t;
                return t2;
            }
        }
        this.f21025a[i] = new C6263a<>(j, t, aVar);
        this.f21028d++;
        if (this.f21028d <= this.f21027c) {
            return null;
        }
        mo41906b(this.f21026b * 2);
        return null;
    }

    /* renamed from: b */
    public void mo41906b(int i) {
        C6263a<T>[] aVarArr = new C6263a[i];
        int length = this.f21025a.length;
        for (int i2 = 0; i2 < length; i2++) {
            C6263a<T> aVar = this.f21025a[i2];
            while (aVar != null) {
                long j = aVar.f21029a;
                int i3 = ((((int) (j >>> 32)) ^ ((int) j)) & Integer.MAX_VALUE) % i;
                C6263a<T> aVar2 = aVar.f21031c;
                aVar.f21031c = aVarArr[i3];
                aVarArr[i3] = aVar;
                aVar = aVar2;
            }
        }
        this.f21025a = aVarArr;
        this.f21026b = i;
        this.f21027c = (i * 4) / 3;
    }

    /* renamed from: a */
    public void mo41904a(int i) {
        mo41906b((i * 5) / 3);
    }
}
