package com.slzhibo.library.utils.tinypinyin.ahocorasick.trie;

/* loaded from: classes12.dex */
public class PayloadMatchToken<T> extends PayloadToken<T> {
    private final PayloadEmit<T> emit;

    @Override // com.slzhibo.library.utils.tinypinyin.ahocorasick.trie.PayloadToken
    public boolean isMatch() {
        return true;
    }

    public PayloadMatchToken(String str, PayloadEmit<T> payloadEmit) {
        super(str);
        this.emit = payloadEmit;
    }

    @Override // com.slzhibo.library.utils.tinypinyin.ahocorasick.trie.PayloadToken
    public PayloadEmit<T> getEmit() {
        return this.emit;
    }
}
