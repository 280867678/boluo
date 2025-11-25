package com.slzhibo.library.utils.tinypinyin.ahocorasick.trie.handler;

import com.slzhibo.library.utils.tinypinyin.ahocorasick.trie.Emit;
import com.slzhibo.library.utils.tinypinyin.ahocorasick.trie.PayloadEmit;

/* loaded from: classes12.dex */
public class PayloadEmitDelegateHandler implements PayloadEmitHandler<String> {
    private EmitHandler handler;

    public PayloadEmitDelegateHandler(EmitHandler emitHandler) {
        this.handler = emitHandler;
    }

    @Override // com.slzhibo.library.utils.tinypinyin.ahocorasick.trie.handler.PayloadEmitHandler
    public boolean emit(PayloadEmit<String> payloadEmit) {
        return this.handler.emit(new Emit(payloadEmit.getStart(), payloadEmit.getEnd(), payloadEmit.getKeyword()));
    }
}
