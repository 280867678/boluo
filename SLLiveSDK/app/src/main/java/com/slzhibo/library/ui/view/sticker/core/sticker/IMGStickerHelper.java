package com.slzhibo.library.ui.view.sticker.core.sticker;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.view.View;
import com.slzhibo.library.ui.view.sticker.core.sticker.IMGSticker;
import com.slzhibo.library.ui.view.sticker.core.sticker.IMGStickerPortrait;

public class IMGStickerHelper<StickerView extends View & IMGSticker> implements IMGStickerPortrait, IMGStickerPortrait.Callback {
    private boolean isShowing = false;
    private IMGStickerPortrait.Callback mCallback;
    private RectF mFrame;
    private final StickerView mView;

    public IMGStickerHelper(StickerView stickerview) {
        this.mView = stickerview;
    }

    @Override // com.slzhibo.library.ui.view.sticker.core.sticker.IMGStickerPortrait
    public boolean show() {
        if (isShowing()) {
            return false;
        }
        this.isShowing = true;
        onShowing(this.mView);
        return true;
    }

    public boolean remove() {
        return onRemove(this.mView);
    }

    @Override // com.slzhibo.library.ui.view.sticker.core.sticker.IMGStickerPortrait
    public boolean dismiss() {
        if (!isShowing()) {
            return false;
        }
        this.isShowing = false;
        onDismiss(this.mView);
        return true;
    }

    @Override // com.slzhibo.library.ui.view.sticker.core.sticker.IMGStickerPortrait
    public boolean isShowing() {
        return this.isShowing;
    }

    @Override
    public void onSticker(Canvas canvas) {

    }

    @Override // com.slzhibo.library.ui.view.sticker.core.sticker.IMGStickerPortrait
    public RectF getFrame() {
        if (this.mFrame == null) {
            this.mFrame = new RectF(0.0f, 0.0f, (float) this.mView.getWidth(), (float) this.mView.getHeight());
            float x = this.mView.getX() + this.mView.getPivotX();
            float y = this.mView.getY() + this.mView.getPivotY();
            Matrix matrix = new Matrix();
            matrix.setTranslate(this.mView.getX(), this.mView.getY());
            matrix.postScale(this.mView.getScaleX(), this.mView.getScaleY(), x, y);
            matrix.mapRect(this.mFrame);
        }
        return this.mFrame;
    }

    @Override // com.slzhibo.library.ui.view.sticker.core.sticker.IMGStickerPortrait
    public void unregisterCallback(IMGStickerPortrait.Callback callback) {
        this.mCallback = null;
    }

    @Override // com.slzhibo.library.ui.view.sticker.core.sticker.IMGStickerPortrait.Callback
    public <V extends View & IMGSticker> boolean onRemove(V v) {
        IMGStickerPortrait.Callback callback = this.mCallback;
        return callback != null && callback.onRemove(v);
    }

    @Override // com.slzhibo.library.ui.view.sticker.core.sticker.IMGStickerPortrait.Callback
    public <V extends View & IMGSticker> void onDismiss(V v) {
        this.mFrame = null;
        v.invalidate();
        IMGStickerPortrait.Callback callback = this.mCallback;
        if (callback != null) {
            callback.onDismiss(v);
        }
    }

    @Override // com.slzhibo.library.ui.view.sticker.core.sticker.IMGStickerPortrait.Callback
    public <V extends View & IMGSticker> void onShowing(V v) {
        v.invalidate();
        IMGStickerPortrait.Callback callback = this.mCallback;
        if (callback != null) {
            callback.onShowing(v);
        }
    }
}
