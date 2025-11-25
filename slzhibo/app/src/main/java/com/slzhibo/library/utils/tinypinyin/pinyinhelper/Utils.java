package com.slzhibo.library.utils.tinypinyin.pinyinhelper;

import com.slzhibo.library.utils.tinypinyin.ahocorasick.trie.Trie;
import java.util.List;
import java.util.TreeSet;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes12.dex */
public final class Utils {
    private Utils() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Trie dictsToTrie(List<PinyinDict> list) {
        TreeSet<String> treeSet = new TreeSet();
        Trie.TrieBuilder builder = Trie.builder();
        if (list == null) {
            return null;
        }
        for (PinyinDict pinyinDict : list) {
            if (!(pinyinDict == null || pinyinDict.words() == null)) {
                treeSet.addAll(pinyinDict.words());
            }
        }
        if (treeSet.size() <= 0) {
            return null;
        }
        for (String str : treeSet) {
            builder.addKeyword(str);
        }
        return builder.build();
    }
}
