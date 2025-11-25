package com.slzhibo.library.utils;

import android.os.Build;
import android.os.LocaleList;
import android.text.TextUtils;
import com.youdao.sdk.app.Language;
import com.youdao.sdk.app.LanguageUtils;
import com.youdao.sdk.common.Constants;
import com.youdao.sdk.ydonlinetranslate.Translator;
import com.youdao.sdk.ydtranslate.Translate;
import com.youdao.sdk.ydtranslate.TranslateErrorCode;
import com.youdao.sdk.ydtranslate.TranslateListener;
import com.youdao.sdk.ydtranslate.TranslateParameters;
import java.util.List;
import java.util.Locale;

/* loaded from: classes3.dex */
public class TranslationUtils {

    /* loaded from: classes3.dex */
    public interface OnTransListener {
        void onSuc(String str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String listStr(List<String> list) {
        StringBuilder sb = new StringBuilder();
        if (list != null) {
            for (String str : list) {
                sb.append(str);
            }
        }
        return sb.toString();
    }

    public static void translationFromText(final String str, final OnTransListener onTransListener) {
        Language langByName = LanguageUtils.getLangByName(Language.AUTO.getName());
        Translator.getInstance(new TranslateParameters.Builder().source("youdao").from(langByName).to(LanguageUtils.getLangByName(getLocalLanguage())).sound(Constants.SOUND_OUTPUT_MP3).voice(Constants.VOICE_BOY_UK).timeout(3000).build()).lookup(str, "requestId", new TranslateListener() { // from class: com.slzhibo.library.utils.TranslationUtils.1
            private String meansStr;
            private String translateStr;

            @Override // com.youdao.sdk.ydtranslate.TranslateListener
            public void onResult(List<Translate> list, List<String> list2, List<TranslateErrorCode> list3, String str2) {
            }

            @Override // com.youdao.sdk.ydtranslate.TranslateListener
            public void onResult(Translate translate, String str2, String str3) {
                if (OnTransListener.this != null) {
                    try {
                        this.translateStr = TranslationUtils.listStr(translate.getTranslations());
                        this.meansStr = TranslationUtils.listStr(translate.getExplains());
                        if (!TextUtils.isEmpty(this.translateStr) || !TextUtils.isEmpty(this.meansStr)) {
                            OnTransListener.this.onSuc(TextUtils.isEmpty(this.translateStr) ? this.meansStr : this.translateStr);
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            }

            @Override // com.youdao.sdk.ydtranslate.TranslateListener
            public void onError(TranslateErrorCode translateErrorCode, String str2) {
                OnTransListener onTransListener2 = OnTransListener.this;
                if (onTransListener2 != null) {
                    onTransListener2.onSuc(str);
                }
            }
        });
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x005b, code lost:
        if (r1.equals("zh-CN") != false) goto L_0x00b2;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static String getLocalLanguage() {
        Locale locale;
        String name = Language.CHINESE.getName();
        char c = 0;
        if (Build.VERSION.SDK_INT >= 24) {
            locale = LocaleList.getDefault().get(0);
        } else {
            locale = Locale.getDefault();
        }
        String str = locale.getLanguage() + "-" + locale.getCountry();
        switch (str.hashCode()) {
            case 96598594:
                if (str.equals("en-US")) {
                    c = 4;
                    break;
                }
                c = 65535;
                break;
            case 96747053:
                if (str.equals("es-ES")) {
                    c = '\t';
                    break;
                }
                c = 65535;
                break;
            case 97640813:
                if (str.equals("fr-FR")) {
                    c = 6;
                    break;
                }
                c = 65535;
                break;
            case 100828572:
                if (str.equals("ja-JP")) {
                    c = 3;
                    break;
                }
                c = 65535;
                break;
            case 102169200:
                if (str.equals("ko-KR")) {
                    c = 5;
                    break;
                }
                c = 65535;
                break;
            case 106935917:
                if (str.equals("pt-PT")) {
                    c = '\b';
                    break;
                }
                c = 65535;
                break;
            case 108812813:
                if (str.equals("ru-RU")) {
                    c = 7;
                    break;
                }
                c = 65535;
                break;
            case 112149522:
                if (str.equals("vi-VN")) {
                    c = '\n';
                    break;
                }
                c = 65535;
                break;
            case 115813226:
                break;
            case 115813378:
                if (str.equals("zh-HK")) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            case 115813762:
                if (str.equals("zh-TW")) {
                    c = 2;
                    break;
                }
                c = 65535;
                break;
            default:
                c = 65535;
                break;
        }
        switch (c) {
            case 0:
                return Language.CHINESE.getName();
            case 1:
            case 2:
                return Language.TraditionalChinese.getName();
            case 3:
                return Language.JAPANESE.getName();
            case 4:
                return Language.ENGLISH.getName();
            case 5:
                return Language.KOREAN.getName();
            case 6:
                return Language.FRENCH.getName();
            case 7:
                return Language.RUSSIAN.getName();
            case '\b':
                return Language.PORTUGUESE.getName();
            case '\t':
                return Language.SPANISH.getName();
            case '\n':
                return Language.Vietnamese.getName();
            default:
                return name;
        }
    }
}
