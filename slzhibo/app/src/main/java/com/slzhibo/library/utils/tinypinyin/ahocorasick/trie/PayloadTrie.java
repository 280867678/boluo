package com.slzhibo.library.utils.tinypinyin.ahocorasick.trie;

import com.slzhibo.library.utils.tinypinyin.ahocorasick.interval.IntervalTree;
import com.slzhibo.library.utils.tinypinyin.ahocorasick.trie.handler.DefaultPayloadEmitHandler;
import com.slzhibo.library.utils.tinypinyin.ahocorasick.trie.handler.PayloadEmitHandler;
import com.slzhibo.library.utils.tinypinyin.ahocorasick.trie.handler.StatefulPayloadEmitHandler;
import java.util.Collection;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.LinkedBlockingDeque;

/* loaded from: classes12.dex */
public class PayloadTrie<T> {
    private final PayloadState<T> rootState = new PayloadState<>();
    private final TrieConfig trieConfig;

    protected PayloadTrie(TrieConfig trieConfig) {
        this.trieConfig = trieConfig;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addKeyword(String str, T t) {
        if (!str.isEmpty()) {
            addState(str).addEmit(new Payload<>(str, t));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addKeyword(String str) {
        if (!str.isEmpty()) {
            addState(str).addEmit(new Payload<>(str, null));
        }
    }

    private PayloadState<T> addState(String str) {
        PayloadState<T> rootState = getRootState();
        for (char c : str.toCharArray()) {
            Character valueOf = Character.valueOf(c);
            boolean isCaseInsensitive = isCaseInsensitive();
            char charValue = valueOf.charValue();
            if (isCaseInsensitive) {
                charValue = Character.toLowerCase(charValue);
            }
            rootState = rootState.addState(Character.valueOf(charValue));
        }
        return rootState;
    }

    public Collection<PayloadToken<T>> tokenize(String str) {
        LinkedList linkedList = new LinkedList();
        int i = -1;
        for (PayloadEmit<T> payloadEmit : parseText(str)) {
            if (payloadEmit.getStart() - i > 1) {
                linkedList.add(createFragment(payloadEmit, str, i));
            }
            linkedList.add(createMatch(payloadEmit, str));
            i = payloadEmit.getEnd();
        }
        if (str.length() - i > 1) {
            linkedList.add(createFragment(null, str, i));
        }
        return linkedList;
    }

    private PayloadToken<T> createFragment(PayloadEmit<T> payloadEmit, String str, int i) {
        return new PayloadFragmentToken(str.substring(i + 1, payloadEmit == null ? str.length() : payloadEmit.getStart()));
    }

    private PayloadToken<T> createMatch(PayloadEmit<T> payloadEmit, String str) {
        return new PayloadMatchToken(str.substring(payloadEmit.getStart(), payloadEmit.getEnd() + 1), payloadEmit);
    }

    public Collection<PayloadEmit<T>> parseText(CharSequence charSequence) {
        return parseText(charSequence, (StatefulPayloadEmitHandler) new DefaultPayloadEmitHandler());
    }

    public Collection<PayloadEmit<T>> parseText(CharSequence charSequence, StatefulPayloadEmitHandler<T> statefulPayloadEmitHandler) {
        parseText(charSequence, (PayloadEmitHandler) statefulPayloadEmitHandler);
        List<PayloadEmit<T>> emits = statefulPayloadEmitHandler.getEmits();
        if (!this.trieConfig.isAllowOverlaps()) {
            new IntervalTree(emits).removeOverlaps(emits);
        }
        return emits;
    }

    public boolean containsMatch(CharSequence charSequence) {
        return firstMatch(charSequence) != null;
    }

    public void parseText(CharSequence charSequence, PayloadEmitHandler<T> payloadEmitHandler) {
        PayloadState<T> rootState = getRootState();
        for (int i = 0; i < charSequence.length(); i++) {
            char charAt = charSequence.charAt(i);
            if (this.trieConfig.isCaseInsensitive()) {
                charAt = Character.toLowerCase(charAt);
            }
            rootState = getState(rootState, Character.valueOf(charAt));
            if (processEmits(charSequence, i, rootState.emit(), payloadEmitHandler) && this.trieConfig.isStopOnHit()) {
                return;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0058  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public PayloadEmit<T> firstMatch(CharSequence r8) {
        /*
            r7 = this;
            com.slzhibo.library.utils.tinypinyin.ahocorasick.trie.TrieConfig r0 = r7.trieConfig
            boolean r0 = r0.isAllowOverlaps()
            if (r0 != 0) goto L_0x001f
            java.util.Collection r8 = r7.parseText(r8)
            if (r8 == 0) goto L_0x0089
            boolean r0 = r8.isEmpty()
            if (r0 != 0) goto L_0x0089
            java.util.Iterator r8 = r8.iterator()
            java.lang.Object r8 = r8.next()
            com.slzhibo.library.utils.tinypinyin.ahocorasick.trie.PayloadEmit r8 = (com.slzhibo.library.utils.tinypinyin.ahocorasick.trie.PayloadEmit) r8
            return r8
        L_0x001f:
            com.slzhibo.library.utils.tinypinyin.ahocorasick.trie.PayloadState r0 = r7.getRootState()
            r1 = 0
        L_0x0024:
            int r2 = r8.length()
            if (r1 >= r2) goto L_0x0089
            char r2 = r8.charAt(r1)
            com.slzhibo.library.utils.tinypinyin.ahocorasick.trie.TrieConfig r3 = r7.trieConfig
            boolean r3 = r3.isCaseInsensitive()
            if (r3 == 0) goto L_0x003a
            char r2 = java.lang.Character.toLowerCase(r2)
        L_0x003a:
            java.lang.Character r2 = java.lang.Character.valueOf(r2)
            com.slzhibo.library.utils.tinypinyin.ahocorasick.trie.PayloadState r0 = r7.getState(r0, r2)
            java.util.Collection r2 = r0.emit()
            if (r2 == 0) goto L_0x0086
            boolean r3 = r2.isEmpty()
            if (r3 != 0) goto L_0x0086
            java.util.Iterator r2 = r2.iterator()
        L_0x0052:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L_0x0086
            java.lang.Object r3 = r2.next()
            com.slzhibo.library.utils.tinypinyin.ahocorasick.trie.Payload r3 = (com.slzhibo.library.utils.tinypinyin.ahocorasick.trie.Payload) r3
            com.slzhibo.library.utils.tinypinyin.ahocorasick.trie.PayloadEmit r4 = new com.slzhibo.library.utils.tinypinyin.ahocorasick.trie.PayloadEmit
            java.lang.String r5 = r3.getKeyword()
            int r5 = r5.length()
            int r5 = r1 - r5
            int r5 = r5 + 1
            java.lang.String r6 = r3.getKeyword()
            java.lang.Object r3 = r3.getData()
            r4.<init>(r5, r1, r6, r3)
            com.slzhibo.library.utils.tinypinyin.ahocorasick.trie.TrieConfig r3 = r7.trieConfig
            boolean r3 = r3.isOnlyWholeWords()
            if (r3 == 0) goto L_0x0085
            boolean r3 = r7.isPartialMatch(r8, r4)
            if (r3 != 0) goto L_0x0052
        L_0x0085:
            return r4
        L_0x0086:
            int r1 = r1 + 1
            goto L_0x0024
        L_0x0089:
            r8 = 0
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.utils.tinypinyin.ahocorasick.trie.PayloadTrie.firstMatch(java.lang.CharSequence):com.slzhibo.library.utils.tinypinyin.ahocorasick.trie.PayloadEmit");
    }

    private boolean isPartialMatch(CharSequence charSequence, PayloadEmit<T> payloadEmit) {
        if (payloadEmit.getStart() == 0 || !Character.isAlphabetic(charSequence.charAt(payloadEmit.getStart() - 1))) {
            return payloadEmit.getEnd() + 1 != charSequence.length() && Character.isAlphabetic(charSequence.charAt(payloadEmit.getEnd() + 1));
        }
        return true;
    }

    private boolean isPartialMatchWhiteSpaceSeparated(CharSequence charSequence, PayloadEmit<T> payloadEmit) {
        long length = charSequence.length();
        if (payloadEmit.getStart() == 0 || Character.isWhitespace(charSequence.charAt(payloadEmit.getStart() - 1))) {
            return ((long) (payloadEmit.getEnd() + 1)) != length && !Character.isWhitespace(charSequence.charAt(payloadEmit.getEnd() + 1));
        }
        return true;
    }

    private PayloadState<T> getState(PayloadState<T> payloadState, Character ch) {
        PayloadState<T> nextState = payloadState.nextState(ch);
        while (nextState == null) {
            payloadState = payloadState.failure();
            nextState = payloadState.nextState(ch);
        }
        return nextState;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void constructFailureStates() {
        LinkedBlockingDeque linkedBlockingDeque = new LinkedBlockingDeque();
        PayloadState<T> rootState = getRootState();
        for (PayloadState<T> payloadState : rootState.getStates()) {
            payloadState.setFailure(rootState);
            linkedBlockingDeque.add(payloadState);
        }
        while (!linkedBlockingDeque.isEmpty()) {
            PayloadState payloadState2 = (PayloadState) linkedBlockingDeque.remove();
            for (Character ch : payloadState2.getTransitions()) {
                PayloadState<T> nextState = payloadState2.nextState(ch);
                linkedBlockingDeque.add(nextState);
                PayloadState<T> failure = payloadState2.failure();
                while (failure.nextState(ch) == null) {
                    failure = failure.failure();
                }
                PayloadState<T> nextState2 = failure.nextState(ch);
                nextState.setFailure(nextState2);
                nextState.addEmit(nextState2.emit());
            }
        }
    }

    private boolean processEmits(CharSequence charSequence, int i, Collection<Payload<T>> collection, PayloadEmitHandler<T> payloadEmitHandler) {
        boolean z = false;
        for (Payload<T> payload : collection) {
            PayloadEmit<T> payloadEmit = new PayloadEmit<>((i - payload.getKeyword().length()) + 1, i, payload.getKeyword(), payload.getData());
            if (!this.trieConfig.isOnlyWholeWords() || !isPartialMatch(charSequence, payloadEmit)) {
                if (!this.trieConfig.isOnlyWholeWordsWhiteSpaceSeparated() || !isPartialMatchWhiteSpaceSeparated(charSequence, payloadEmit)) {
                    z = payloadEmitHandler.emit(payloadEmit) || z;
                    if (z && this.trieConfig.isStopOnHit()) {
                        break;
                    }
                }
            }
        }
        return z;
    }

    private boolean isCaseInsensitive() {
        return this.trieConfig.isCaseInsensitive();
    }

    private PayloadState<T> getRootState() {
        return this.rootState;
    }

    public static <T> PayloadTrieBuilder<T> builder() {
        return new PayloadTrieBuilder<>();
    }

    /* loaded from: classes12.dex */
    public static class PayloadTrieBuilder<T> {
        private final PayloadTrie<T> trie;
        private final TrieConfig trieConfig;

        private PayloadTrieBuilder() {
            this.trieConfig = new TrieConfig();
            this.trie = new PayloadTrie<>(this.trieConfig);
        }

        public PayloadTrieBuilder<T> ignoreCase() {
            this.trieConfig.setCaseInsensitive(true);
            return this;
        }

        public PayloadTrieBuilder<T> ignoreOverlaps() {
            this.trieConfig.setAllowOverlaps(false);
            return this;
        }

        public PayloadTrieBuilder<T> addKeyword(String str) {
            this.trie.addKeyword(str);
            return this;
        }

        public PayloadTrieBuilder<T> addKeyword(String str, T t) {
            this.trie.addKeyword(str, t);
            return this;
        }

        public PayloadTrieBuilder<T> addKeywords(Collection<Payload<T>> collection) {
            for (Payload<T> payload : collection) {
                this.trie.addKeyword(payload.getKeyword(), payload.getData());
            }
            return this;
        }

        public PayloadTrieBuilder<T> onlyWholeWords() {
            this.trieConfig.setOnlyWholeWords(true);
            return this;
        }

        public PayloadTrieBuilder<T> onlyWholeWordsWhiteSpaceSeparated() {
            this.trieConfig.setOnlyWholeWordsWhiteSpaceSeparated(true);
            return this;
        }

        public PayloadTrieBuilder<T> stopOnHit() {
            ((PayloadTrie) this.trie).trieConfig.setStopOnHit(true);
            return this;
        }

        public PayloadTrie<T> build() {
            this.trie.constructFailureStates();
            return this.trie;
        }

        @Deprecated
        public PayloadTrieBuilder<T> caseInsensitive() {
            return ignoreCase();
        }

        @Deprecated
        public PayloadTrieBuilder<T> removeOverlaps() {
            return ignoreOverlaps();
        }
    }
}
