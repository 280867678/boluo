package com.slzhibo.library.utils.tinypinyin.ahocorasick.trie.handler;

import com.slzhibo.library.utils.tinypinyin.ahocorasick.trie.Emit;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes12.dex */
public class DefaultEmitHandler implements StatefulEmitHandler {
    private final List<Emit> emits = new ArrayList();

    @Override // com.slzhibo.library.utils.tinypinyin.ahocorasick.trie.handler.EmitHandler
    public boolean emit(Emit emit) {
        this.emits.add(emit);
        return true;
    }

    @Override // com.slzhibo.library.utils.tinypinyin.ahocorasick.trie.handler.StatefulEmitHandler
    public List<Emit> getEmits() {
        return this.emits;
    }
}
