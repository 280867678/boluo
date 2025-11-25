package com.slzhibo.library.utils.emoji;

import com.slzhibo.library.SLLiveSDK;
import com.slzhibo.library.utils.emoji.EmojiTrie;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: classes3.dex */
public class EmojiManager {
    private static final Map<String, Emoji> EMOJIS_BY_ALIAS = new HashMap();
    private static final Map<String, Set<Emoji>> EMOJIS_BY_TAG = new HashMap();
    private static final EmojiTrie EMOJI_TRIE;

    static {
        try {
            InputStream open = SLLiveSDK.getSingleton().getApplication().getAssets().open("emojis.json");
            List<Emoji> loadEmojis = EmojiLoader.loadEmojis(open);
            for (Emoji emoji : loadEmojis) {
                for (String str : emoji.getTags()) {
                    if (EMOJIS_BY_TAG.get(str) == null) {
                        EMOJIS_BY_TAG.put(str, new HashSet());
                    }
                    EMOJIS_BY_TAG.get(str).add(emoji);
                }
                for (String str2 : emoji.getAliases()) {
                    EMOJIS_BY_ALIAS.put(str2, emoji);
                }
            }
            EMOJI_TRIE = new EmojiTrie(loadEmojis);
            open.close();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public static Emoji getByUnicode(String str) {
        if (str == null) {
            return null;
        }
        return EMOJI_TRIE.getEmoji(str);
    }

    public static EmojiTrie.Matches isEmoji(char[] cArr) {
        return EMOJI_TRIE.isEmoji(cArr);
    }
}
