package com.slzhibo.library.utils.tinypinyin.ahocorasick.trie;

/* loaded from: classes12.dex */
public abstract class PayloadToken<T> {
    private String fragment;

    public abstract PayloadEmit<T> getEmit();

    public abstract boolean isMatch();

    public PayloadToken(String str) {
        this.fragment = str;
    }

    public String getFragment() {
        return this.fragment;
    }
}
