package com.slzhibo.library.ui.view.widget.bgabanner.transformer;

import androidx.core.view.ViewCompat;
import android.view.View;

/* loaded from: classes3.dex */
public class StackPageTransformer extends BGAPageTransformer {
    @Override // com.slzhibo.library.ui.view.widget.bgabanner.transformer.BGAPageTransformer
    public void handleInvisiblePage(View view, float f) {
    }

    @Override // com.slzhibo.library.ui.view.widget.bgabanner.transformer.BGAPageTransformer
    public void handleLeftPage(View view, float f) {
    }

    @Override // com.slzhibo.library.ui.view.widget.bgabanner.transformer.BGAPageTransformer
    public void handleRightPage(View view, float f) {
        ViewCompat.setTranslationX(view, (-view.getWidth()) * f);
    }
}
