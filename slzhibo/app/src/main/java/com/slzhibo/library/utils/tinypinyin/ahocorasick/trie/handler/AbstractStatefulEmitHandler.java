package com.slzhibo.library.utils.tinypinyin.ahocorasick.trie.handler;

import com.slzhibo.library.utils.tinypinyin.ahocorasick.trie.Emit;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes12.dex */
public abstract class AbstractStatefulEmitHandler implements StatefulEmitHandler {
    private final List<Emit> emits = new ArrayList();

    public void addEmit(Emit emit) {
        this.emits.add(emit);
    }

    @Override // com.slzhibo.library.utils.tinypinyin.ahocorasick.trie.handler.StatefulEmitHandler
    public List<Emit> getEmits() {
        return this.emits;
    }
}
