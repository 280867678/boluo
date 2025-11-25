package com.slzhibo.library.utils.tinypinyin.ahocorasick.trie;

import com.slzhibo.library.utils.tinypinyin.ahocorasick.interval.Interval;
import com.slzhibo.library.utils.tinypinyin.ahocorasick.interval.Intervalable;

/* loaded from: classes12.dex */
public class Emit extends Interval implements Intervalable {
    private final String keyword;

    public Emit(int i, int i2, String str) {
        super(i, i2);
        this.keyword = str;
    }

    public String getKeyword() {
        return this.keyword;
    }

    @Override // com.slzhibo.library.utils.tinypinyin.ahocorasick.interval.Interval
    public String toString() {
        return super.toString() + "=" + this.keyword;
    }
}
