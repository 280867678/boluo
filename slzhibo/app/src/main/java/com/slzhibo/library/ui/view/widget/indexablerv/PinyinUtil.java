package com.slzhibo.library.ui.view.widget.indexablerv;

import com.slzhibo.library.utils.tinypinyin.pinyinhelper.Pinyin;
import java.util.regex.Pattern;

/* loaded from: classes11.dex */
public class PinyinUtil {
    private static final String PATTERN_LETTER = "^[a-zA-Z].*+";
    private static final String PATTERN_POLYPHONE = "^#[a-zA-Z]+#.+";

    public static String getPingYin(String str) {
        return str == null ? "" : Pinyin.toPinyin(str, "").toLowerCase();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean matchingLetter(String str) {
        return Pattern.matches(PATTERN_LETTER, str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean matchingPolyphone(String str) {
        return Pattern.matches(PATTERN_POLYPHONE, str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String gePolyphoneInitial(String str) {
        return str.substring(1, 2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String getPolyphoneRealPinyin(String str) {
        return str.split("#")[1];
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String getPolyphoneRealHanzi(String str) {
        return str.split("#")[2];
    }
}
