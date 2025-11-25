package com.slzhibo.library.ui.view.sticker.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import com.slzhibo.library.R$drawable;

/* loaded from: classes2.dex */
public class IMGStickerImageView extends IMGStickerView {
    public ImageView m;

    public IMGStickerImageView(Context context) {
        super(context);
    }

    @Override // com.slzhibo.library.ui.view.sticker.view.IMGStickerView
    public View a(Context context) {
        this.m = new ImageView(context);
        this.m.setImageResource(R$drawable.fq_ic_home_top_avatar_def);
        return this.m;
    }

    public IMGStickerImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public IMGStickerImageView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
    }
}
