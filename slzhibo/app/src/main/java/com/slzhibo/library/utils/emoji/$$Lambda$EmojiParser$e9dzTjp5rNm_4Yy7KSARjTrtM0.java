package com.slzhibo.library.utils.emoji;

import com.slzhibo.library.utils.emoji.EmojiParser;

/* compiled from: lambda */
/* renamed from: com.slzhibo.library.utils.emoji.-$$Lambda$EmojiParser$e9dzTjp5r-Nm_4Yy7KSARjTrtM0  reason: invalid class name */
/* loaded from: classes12.dex */
public final /* synthetic */ class $$Lambda$EmojiParser$e9dzTjp5rNm_4Yy7KSARjTrtM0 implements EmojiParser.EmojiTransformer {
    public static final /* synthetic */ $$Lambda$EmojiParser$e9dzTjp5rNm_4Yy7KSARjTrtM0 INSTANCE = new $$Lambda$EmojiParser$e9dzTjp5rNm_4Yy7KSARjTrtM0();

    private /* synthetic */ $$Lambda$EmojiParser$e9dzTjp5rNm_4Yy7KSARjTrtM0() {
    }

    @Override // com.slzhibo.library.utils.emoji.EmojiParser.EmojiTransformer
    public final String transform(EmojiParser.UnicodeCandidate unicodeCandidate) {
        return EmojiParser.lambda$removeAllEmojis$0(unicodeCandidate);
    }
}
