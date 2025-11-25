package com.slzhibo.library.ui.view.sticker.core.sticker;

import android.graphics.Matrix;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.blankj.utilcode.util.ScreenUtils;

public class IMGStickerMoveHelper {
    private static final Matrix M = new Matrix();
    private final View mView;
    private float mX;
    private float mY;

    public IMGStickerMoveHelper(View view) {
        this.mView = view;
    }

    public boolean onTouch(View view, MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.mX = motionEvent.getX();
            this.mY = motionEvent.getY();
            M.reset();
            M.setRotate(view.getRotation());
            return true;
        } else if (actionMasked != 2) {
            return false;
        } else {
            ViewGroup viewGroup = (ViewGroup) view.getParent();
            float[] fArr = {motionEvent.getX() - this.mX, motionEvent.getY() - this.mY};
            M.mapPoints(fArr);
            if (((float) view.getLeft()) + this.mView.getTranslationX() + fArr[0] >= 0.0f && ((float) view.getLeft()) + this.mView.getTranslationX() + fArr[0] + ((float) (view.getRight() - view.getLeft())) <= ((float) viewGroup.getWidth())) {
                view.setTranslationX(this.mView.getTranslationX() + fArr[0]);
            } else if (((float) view.getLeft()) + this.mView.getTranslationX() + fArr[0] < 0.0f) {
                if (fArr[0] >= 0.0f) {
                    view.setTranslationX(this.mView.getTranslationX() + fArr[0]);
                }
            } else if (((float) view.getLeft()) + this.mView.getTranslationX() + fArr[0] + ((float) (view.getRight() - view.getLeft())) > ((float) viewGroup.getWidth()) && fArr[0] <= 0.0f) {
                view.setTranslationX(this.mView.getTranslationX() + fArr[0]);
            }
            if (((float) view.getTop()) + this.mView.getTranslationY() + fArr[1] >= ((float) ((ScreenUtils.getScreenHeight() / 10) + 0)) && ((((float) view.getTop()) + (this.mView.getTranslationY() + fArr[1])) + ((float) view.getBottom())) - ((float) view.getTop()) <= ((float) (viewGroup.getHeight() - (ScreenUtils.getScreenHeight() / 10)))) {
                view.setTranslationY(this.mView.getTranslationY() + fArr[1]);
            } else if (((float) view.getTop()) + this.mView.getTranslationY() + fArr[1] < 0.0f) {
                if (fArr[1] >= ((float) ((ScreenUtils.getScreenHeight() / 10) + 0))) {
                    view.setTranslationY(this.mView.getTranslationY() + fArr[1]);
                }
            } else if (((((float) view.getTop()) + (this.mView.getTranslationY() + fArr[1])) + ((float) view.getBottom())) - ((float) view.getTop()) > ((float) (viewGroup.getHeight() - (ScreenUtils.getScreenHeight() / 10))) && fArr[1] <= 0.0f) {
                view.setTranslationY(this.mView.getTranslationY() + fArr[1]);
            }
            return true;
        }
    }
}
