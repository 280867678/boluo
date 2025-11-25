package com.slzhibo.library.ui.view.widget.matisse.engine.impl;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.widget.ImageView;
import com.slzhibo.library.ui.view.widget.matisse.engine.ImageEngine;
import com.slzhibo.library.utils.GlideUtils;

/* loaded from: classes11.dex */
public class GlideEngine implements ImageEngine {
    @Override // com.slzhibo.library.ui.view.widget.matisse.engine.ImageEngine
    public boolean supportAnimatedGif() {
        return true;
    }

    @Override // com.slzhibo.library.ui.view.widget.matisse.engine.ImageEngine
    public void loadThumbnail(Context context, int i, Drawable drawable, ImageView imageView, Uri uri) {
        GlideUtils.loadImage(context, imageView, uri, drawable, i, i);
    }

    @Override // com.slzhibo.library.ui.view.widget.matisse.engine.ImageEngine
    public void loadGifThumbnail(Context context, int i, Drawable drawable, ImageView imageView, Uri uri) {
        GlideUtils.loadImage(context, imageView, uri, drawable, i, i);
    }

    @Override // com.slzhibo.library.ui.view.widget.matisse.engine.ImageEngine
    public void loadImage(Context context, int i, int i2, ImageView imageView, Uri uri) {
        GlideUtils.loadMatisseImage(context, imageView, uri, i, i2);
    }

    @Override // com.slzhibo.library.ui.view.widget.matisse.engine.ImageEngine
    public void loadGifImage(Context context, int i, int i2, ImageView imageView, Uri uri) {
        GlideUtils.loadMatisseGifImage(context, imageView, uri, i, i2);
    }
}
