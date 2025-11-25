package com.slzhibo.library.utils.tinypinyin.ahocorasick.trie;

import com.slzhibo.library.utils.tinypinyin.ahocorasick.trie.PayloadTrie;
import com.slzhibo.library.utils.tinypinyin.ahocorasick.trie.handler.EmitHandler;
import com.slzhibo.library.utils.tinypinyin.ahocorasick.trie.handler.PayloadEmitDelegateHandler;
import com.slzhibo.library.utils.tinypinyin.ahocorasick.trie.handler.StatefulEmitHandler;
import com.slzhibo.library.utils.tinypinyin.ahocorasick.trie.handler.StatefulPayloadEmitDelegateHandler;
import com.slzhibo.library.utils.tinypinyin.ahocorasick.trie.handler.StatefulPayloadEmitHandler;
import java.util.ArrayList;
import java.util.Collection;

/* loaded from: classes12.dex */
public class Trie {
    private final PayloadTrie<String> payloadTrie;

    private Trie(PayloadTrie<String> payloadTrie) {
        this.payloadTrie = payloadTrie;
    }

    public Collection<Token> tokenize(String str) {
        return asTokens(this.payloadTrie.tokenize(str));
    }

    private static Collection<Token> asTokens(Collection<PayloadToken<String>> collection) {
        ArrayList arrayList = new ArrayList();
        for (PayloadToken<String> payloadToken : collection) {
            arrayList.add(new DefaultToken(payloadToken));
        }
        return arrayList;
    }

    private static Collection<Emit> asEmits(Collection<PayloadEmit<String>> collection) {
        ArrayList arrayList = new ArrayList();
        for (PayloadEmit<String> payloadEmit : collection) {
            arrayList.add(asEmit(payloadEmit));
        }
        return arrayList;
    }

    private static Emit asEmit(PayloadEmit<String> payloadEmit) {
        return new Emit(payloadEmit.getStart(), payloadEmit.getEnd(), payloadEmit.getKeyword());
    }

    public Collection<Emit> parseText(CharSequence charSequence) {
        return asEmits(this.payloadTrie.parseText(charSequence));
    }

    public Collection<Emit> parseText(CharSequence charSequence, StatefulEmitHandler statefulEmitHandler) {
        return asEmits(this.payloadTrie.parseText(charSequence, (StatefulPayloadEmitHandler<String>) new StatefulPayloadEmitDelegateHandler(statefulEmitHandler)));
    }

    public boolean containsMatch(CharSequence charSequence) {
        return firstMatch(charSequence) != null;
    }

    public void parseText(CharSequence charSequence, EmitHandler emitHandler) {
        this.payloadTrie.parseText(charSequence, new PayloadEmitDelegateHandler(emitHandler));
    }

    public Emit firstMatch(CharSequence charSequence) {
        PayloadEmit<String> firstMatch = this.payloadTrie.firstMatch(charSequence);
        if (firstMatch == null) {
            return null;
        }
        return new Emit(firstMatch.getStart(), firstMatch.getEnd(), firstMatch.getKeyword());
    }

    public static TrieBuilder builder() {
        return new TrieBuilder();
    }

    /* loaded from: classes12.dex */
    public static class TrieBuilder {
        private final PayloadTrie.PayloadTrieBuilder<String> delegate;

        private TrieBuilder() {
            this.delegate = PayloadTrie.builder();
        }

        public TrieBuilder ignoreCase() {
            this.delegate.ignoreCase();
            return this;
        }

        public TrieBuilder ignoreOverlaps() {
            this.delegate.ignoreOverlaps();
            return this;
        }

        public TrieBuilder addKeyword(String str) {
            this.delegate.addKeyword(str, null);
            return this;
        }

        public TrieBuilder addKeywords(String... strArr) {
            for (String str : strArr) {
                this.delegate.addKeyword(str, null);
            }
            return this;
        }

        public TrieBuilder addKeywords(Collection<String> collection) {
            for (String str : collection) {
                this.delegate.addKeyword(str, null);
            }
            return this;
        }

        public TrieBuilder onlyWholeWords() {
            this.delegate.onlyWholeWords();
            return this;
        }

        public TrieBuilder onlyWholeWordsWhiteSpaceSeparated() {
            this.delegate.onlyWholeWordsWhiteSpaceSeparated();
            return this;
        }

        public TrieBuilder stopOnHit() {
            this.delegate.stopOnHit();
            return this;
        }

        public Trie build() {
            return new Trie(this.delegate.build());
        }

        public TrieBuilder caseInsensitive() {
            return ignoreCase();
        }

        public TrieBuilder removeOverlaps() {
            return ignoreOverlaps();
        }
    }
}
