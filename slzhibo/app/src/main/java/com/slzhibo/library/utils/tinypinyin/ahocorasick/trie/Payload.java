package com.slzhibo.library.utils.tinypinyin.ahocorasick.trie;

/* loaded from: classes12.dex */
public class Payload<T> implements Comparable<Payload<T>> {
    private final T data;
    private final String keyword;

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return compareTo((Payload) ((Payload) obj));
    }

    public Payload(String str, T t) {
        this.keyword = str;
        this.data = t;
    }

    public String getKeyword() {
        return this.keyword;
    }

    public T getData() {
        return this.data;
    }

    public int compareTo(Payload<T> payload) {
        return this.keyword.compareTo(payload.getKeyword());
    }
}
