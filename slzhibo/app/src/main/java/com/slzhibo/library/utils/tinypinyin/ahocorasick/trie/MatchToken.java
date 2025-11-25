package com.slzhibo.library.utils.tinypinyin.ahocorasick.trie;

/* loaded from: classes12.dex */
public class MatchToken extends Token {
    private final Emit emit;

    @Override // com.slzhibo.library.utils.tinypinyin.ahocorasick.trie.Token
    public boolean isMatch() {
        return true;
    }

    public MatchToken(String str, Emit emit) {
        super(str);
        this.emit = emit;
    }

    @Override // com.slzhibo.library.utils.tinypinyin.ahocorasick.trie.Token
    public Emit getEmit() {
        return this.emit;
    }
}
