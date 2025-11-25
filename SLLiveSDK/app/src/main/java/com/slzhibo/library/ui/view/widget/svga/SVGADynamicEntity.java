package com.slzhibo.library.ui.view.widget.svga;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.text.BoringLayout;
import android.text.StaticLayout;
import android.text.TextPaint;
import java.util.HashMap;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SVGADynamicEntity.kt */
public final class SVGADynamicEntity {
    private final HashMap<String, BoringLayout> dynamicBoringLayoutText = new HashMap<>();
    private final HashMap<String, Function2<Canvas, Integer, Boolean>> dynamicDrawer = new HashMap<>();
    private final HashMap<String, Function4<Canvas, Integer, Integer, Integer, Boolean>> dynamicDrawerSized = new HashMap<>();
    private final HashMap<String, Boolean> dynamicHidden = new HashMap<>();
    private final HashMap<String, IClickAreaListener> dynamicIClickArea = new HashMap<>();
    private final HashMap<String, Bitmap> dynamicImage = new HashMap<>();
    private final HashMap<String, StaticLayout> dynamicStaticLayoutText = new HashMap<>();
    private final HashMap<String, String> dynamicText = new HashMap<>();
    private final HashMap<String, TextPaint> dynamicTextPaint = new HashMap<>();
    private boolean isTextDirty;
    private final HashMap<String, int[]> mClickMap = new HashMap<>();

    public final HashMap<String, Boolean> getDynamicHidden$SLLiveLibrary_release() {
        return this.dynamicHidden;
    }

    public final HashMap<String, Bitmap> getDynamicImage$SLLiveLibrary_release() {
        return this.dynamicImage;
    }

    public final HashMap<String, String> getDynamicText$SLLiveLibrary_release() {
        return this.dynamicText;
    }

    public final HashMap<String, TextPaint> getDynamicTextPaint$SLLiveLibrary_release() {
        return this.dynamicTextPaint;
    }

    public final HashMap<String, StaticLayout> getDynamicStaticLayoutText$SLLiveLibrary_release() {
        return this.dynamicStaticLayoutText;
    }

    public final HashMap<String, BoringLayout> getDynamicBoringLayoutText$SLLiveLibrary_release() {
        return this.dynamicBoringLayoutText;
    }

    public final HashMap<String, Function2<Canvas, Integer, Boolean>> getDynamicDrawer$SLLiveLibrary_release() {
        return this.dynamicDrawer;
    }

    public final HashMap<String, int[]> getMClickMap$SLLiveLibrary_release() {
        return this.mClickMap;
    }

    public final HashMap<String, IClickAreaListener> getDynamicIClickArea$SLLiveLibrary_release() {
        return this.dynamicIClickArea;
    }

    public final HashMap<String, Function4<Canvas, Integer, Integer, Integer, Boolean>> getDynamicDrawerSized$SLLiveLibrary_release() {
        return this.dynamicDrawerSized;
    }

    public final boolean isTextDirty$SLLiveLibrary_release() {
        return this.isTextDirty;
    }

    public final void setTextDirty$SLLiveLibrary_release(boolean z) {
        this.isTextDirty = z;
    }

    public final void setDynamicImage(Bitmap bitmap, String str) {
        Intrinsics.checkParameterIsNotNull(bitmap, "bitmap");
        Intrinsics.checkParameterIsNotNull(str, "forKey");
        this.dynamicImage.put(str, bitmap);
    }

    public final void setDynamicText(String str, TextPaint textPaint, String str2) {
        Intrinsics.checkParameterIsNotNull(str, "text");
        Intrinsics.checkParameterIsNotNull(textPaint, "textPaint");
        Intrinsics.checkParameterIsNotNull(str2, "forKey");
        this.isTextDirty = true;
        this.dynamicText.put(str2, str);
        this.dynamicTextPaint.put(str2, textPaint);
    }
}
