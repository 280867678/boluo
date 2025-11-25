package com.slzhibo.library.utils.emoji;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes2.dex */
public class EmojiTrie {

    /* renamed from: a  reason: collision with root package name */
    public b f5850a = new b();

    /* loaded from: classes2.dex */
    public enum Matches {
        EXACTLY,
        POSSIBLY,
        IMPOSSIBLE;

        public boolean exactMatch() {
            return this == EXACTLY;
        }

        public boolean impossibleMatch() {
            return this == IMPOSSIBLE;
        }
    }

    /* loaded from: classes2.dex */
    public class b {

        /* renamed from: a  reason: collision with root package name */
        public Map<Character, b> f5851a;

        /* renamed from: b  reason: collision with root package name */
        public e.t.a.i.h0.b f5852b;

        public b() {
            this.f5851a = new HashMap();
        }

        public final boolean c(char c2) {
            return this.f5851a.containsKey(Character.valueOf(c2));
        }

        public final b b(char c2) {
            return this.f5851a.get(Character.valueOf(c2));
        }

        public final void a(e.t.a.i.h0.b bVar) {
            this.f5852b = bVar;
        }

        public final boolean b() {
            return this.f5852b != null;
        }

        public final e.t.a.i.h0.b a() {
            return this.f5852b;
        }

        public final void a(char c2) {
            this.f5851a.put(Character.valueOf(c2), new b());
        }
    }

    public EmojiTrie(Collection<e.t.a.i.h0.b> collection) {
        char[] charArray;
        for (e.t.a.i.h0.b bVar : collection) {
            b bVar2 = this.f5850a;
            for (char c2 : bVar.c().toCharArray()) {
                if (!bVar2.c(c2)) {
                    bVar2.a(c2);
                }
                bVar2 = bVar2.b(c2);
            }
            bVar2.a(bVar);
        }
    }

    public Matches a(char[] cArr) {
        if (cArr == null) {
            return Matches.POSSIBLY;
        }
        b bVar = this.f5850a;
        for (char c2 : cArr) {
            if (!bVar.c(c2)) {
                return Matches.IMPOSSIBLE;
            }
            bVar = bVar.b(c2);
        }
        return bVar.b() ? Matches.EXACTLY : Matches.POSSIBLY;
    }

    public e.t.a.i.h0.b a(String str) {
        char[] charArray;
        b bVar = this.f5850a;
        for (char c2 : str.toCharArray()) {
            if (!bVar.c(c2)) {
                return null;
            }
            bVar = bVar.b(c2);
        }
        return bVar.a();
    }
}
