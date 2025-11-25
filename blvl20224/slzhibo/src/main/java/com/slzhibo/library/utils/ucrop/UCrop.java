package com.slzhibo.library.utils.ucrop;

import android.annotation.TargetApi;
import android.app.Activity;
import android.app.Fragment;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.support.annotation.ColorInt;
import android.support.annotation.DrawableRes;
import android.support.annotation.FloatRange;
import android.support.annotation.IntRange;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import com.slzhibo.library.utils.ucrop.model.AspectRatio;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;

/* loaded from: classes2.dex */
public class UCrop {
    public static final String EXTRA_ASPECT_RATIO_X = "com.lslive.sdk.demo.AspectRatioX";
    public static final String EXTRA_ASPECT_RATIO_Y = "com.lslive.sdk.demo.AspectRatioY";
    public static final String EXTRA_ERROR = "com.lslive.sdk.demo.Error";
    public static final String EXTRA_INPUT_URI = "com.lslive.sdk.demo.InputUri";
    public static final String EXTRA_MAX_SIZE_X = "com.lslive.sdk.demo.MaxSizeX";
    public static final String EXTRA_MAX_SIZE_Y = "com.lslive.sdk.demo.MaxSizeY";
    public static final String EXTRA_OUTPUT_CROP_ASPECT_RATIO = "com.lslive.sdk.demo.CropAspectRatio";
    public static final String EXTRA_OUTPUT_IMAGE_HEIGHT = "com.lslive.sdk.demo.ImageHeight";
    public static final String EXTRA_OUTPUT_IMAGE_WIDTH = "com.lslive.sdk.demo.ImageWidth";
    public static final String EXTRA_OUTPUT_OFFSET_X = "com.lslive.sdk.demo.OffsetX";
    public static final String EXTRA_OUTPUT_OFFSET_Y = "com.lslive.sdk.demo.OffsetY";
    public static final String EXTRA_OUTPUT_URI = "com.lslive.sdk.demo.OutputUri";
    public static final String EXTRA_PREFIX = "com.lslive.sdk.demo";
    public static final int MIN_SIZE = 10;
    public static final int REQUEST_CROP = 69;
    public static final int RESULT_ERROR = 96;
    public Intent mCropIntent = new Intent();
    public Bundle mCropOptionsBundle = new Bundle();

    /* loaded from: classes2.dex */
    public static class Options {
        public static final String EXTRA_ALLOWED_GESTURES = "com.lslive.sdk.demo.AllowedGestures";
        public static final String EXTRA_ASPECT_RATIO_OPTIONS = "com.lslive.sdk.demo.AspectRatioOptions";
        public static final String EXTRA_ASPECT_RATIO_SELECTED_BY_DEFAULT = "com.lslive.sdk.demo.AspectRatioSelectedByDefault";
        public static final String EXTRA_CIRCLE_DIMMED_LAYER = "com.lslive.sdk.demo.CircleDimmedLayer";
        public static final String EXTRA_COMPRESSION_FORMAT_NAME = "com.lslive.sdk.demo.CompressionFormatName";
        public static final String EXTRA_COMPRESSION_QUALITY = "com.lslive.sdk.demo.CompressionQuality";
        public static final String EXTRA_CROP_FRAME_COLOR = "com.lslive.sdk.demo.CropFrameColor";
        public static final String EXTRA_CROP_FRAME_STROKE_WIDTH = "com.lslive.sdk.demo.CropFrameStrokeWidth";
        public static final String EXTRA_CROP_GRID_COLOR = "com.lslive.sdk.demo.CropGridColor";
        public static final String EXTRA_CROP_GRID_COLUMN_COUNT = "com.lslive.sdk.demo.CropGridColumnCount";
        public static final String EXTRA_CROP_GRID_ROW_COUNT = "com.lslive.sdk.demo.CropGridRowCount";
        public static final String EXTRA_CROP_GRID_STROKE_WIDTH = "com.lslive.sdk.demo.CropGridStrokeWidth";
        public static final String EXTRA_DIMMED_LAYER_COLOR = "com.lslive.sdk.demo.DimmedLayerColor";
        public static final String EXTRA_FREE_STYLE_CROP = "com.lslive.sdk.demo.FreeStyleCrop";
        public static final String EXTRA_HIDE_BOTTOM_CONTROLS = "com.lslive.sdk.demo.HideBottomControls";
        public static final String EXTRA_IMAGE_TO_CROP_BOUNDS_ANIM_DURATION = "com.lslive.sdk.demo.ImageToCropBoundsAnimDuration";
        public static final String EXTRA_MAX_BITMAP_SIZE = "com.lslive.sdk.demo.MaxBitmapSize";
        public static final String EXTRA_MAX_SCALE_MULTIPLIER = "com.lslive.sdk.demo.MaxScaleMultiplier";
        public static final String EXTRA_SHOW_CROP_FRAME = "com.lslive.sdk.demo.ShowCropFrame";
        public static final String EXTRA_SHOW_CROP_GRID = "com.lslive.sdk.demo.ShowCropGrid";
        public static final String EXTRA_STATUS_BAR_COLOR = "com.lslive.sdk.demo.StatusBarColor";
        public static final String EXTRA_TOOL_BAR_COLOR = "com.lslive.sdk.demo.ToolbarColor";
        public static final String EXTRA_UCROP_COLOR_WIDGET_ACTIVE = "com.lslive.sdk.demo.UcropColorWidgetActive";
        public static final String EXTRA_UCROP_LOGO_COLOR = "com.lslive.sdk.demo.UcropLogoColor";
        public static final String EXTRA_UCROP_ROOT_VIEW_BACKGROUND_COLOR = "com.lslive.sdk.demo.UcropRootViewBackgroundColor";
        public static final String EXTRA_UCROP_TITLE_TEXT_TOOLBAR = "com.lslive.sdk.demo.UcropToolbarTitleText";
        public static final String EXTRA_UCROP_WIDGET_CANCEL_DRAWABLE = "com.lslive.sdk.demo.UcropToolbarCancelDrawable";
        public static final String EXTRA_UCROP_WIDGET_COLOR_TOOLBAR = "com.lslive.sdk.demo.UcropToolbarWidgetColor";
        public static final String EXTRA_UCROP_WIDGET_CROP_DRAWABLE = "com.lslive.sdk.demo.UcropToolbarCropDrawable";
        public final Bundle mOptionBundle = new Bundle();

        @NonNull
        public Bundle getOptionBundle() {
            return this.mOptionBundle;
        }

        public void setActiveWidgetColor(@ColorInt int i2) {
            this.mOptionBundle.putInt(EXTRA_UCROP_COLOR_WIDGET_ACTIVE, i2);
        }

        public void setAllowedGestures(int i2, int i3, int i4) {
            this.mOptionBundle.putIntArray(EXTRA_ALLOWED_GESTURES, new int[]{i2, i3, i4});
        }

        public void setAspectRatioOptions(int i2, AspectRatio... aspectRatioArr) {
            if (i2 <= aspectRatioArr.length) {
                this.mOptionBundle.putInt(EXTRA_ASPECT_RATIO_SELECTED_BY_DEFAULT, i2);
                this.mOptionBundle.putParcelableArrayList(EXTRA_ASPECT_RATIO_OPTIONS, new ArrayList<>(Arrays.asList(aspectRatioArr)));
                return;
            }
            throw new IllegalArgumentException(String.format(Locale.US, "Index [selectedByDefault = %d] cannot be higher than aspect ratio options count [count = %d].", Integer.valueOf(i2), Integer.valueOf(aspectRatioArr.length)));
        }

        public void setCircleDimmedLayer(boolean z) {
            this.mOptionBundle.putBoolean(EXTRA_CIRCLE_DIMMED_LAYER, z);
        }

        public void setCompressionFormat(@NonNull Bitmap.CompressFormat compressFormat) {
            this.mOptionBundle.putString(EXTRA_COMPRESSION_FORMAT_NAME, compressFormat.name());
        }

        public void setCompressionQuality(@IntRange(from = 0) int i2) {
            this.mOptionBundle.putInt(EXTRA_COMPRESSION_QUALITY, i2);
        }

        public void setCropFrameColor(@ColorInt int i2) {
            this.mOptionBundle.putInt(EXTRA_CROP_FRAME_COLOR, i2);
        }

        public void setCropFrameStrokeWidth(@IntRange(from = 0) int i2) {
            this.mOptionBundle.putInt(EXTRA_CROP_FRAME_STROKE_WIDTH, i2);
        }

        public void setCropGridColor(@ColorInt int i2) {
            this.mOptionBundle.putInt(EXTRA_CROP_GRID_COLOR, i2);
        }

        public void setCropGridColumnCount(@IntRange(from = 0) int i2) {
            this.mOptionBundle.putInt(EXTRA_CROP_GRID_COLUMN_COUNT, i2);
        }

        public void setCropGridRowCount(@IntRange(from = 0) int i2) {
            this.mOptionBundle.putInt(EXTRA_CROP_GRID_ROW_COUNT, i2);
        }

        public void setCropGridStrokeWidth(@IntRange(from = 0) int i2) {
            this.mOptionBundle.putInt(EXTRA_CROP_GRID_STROKE_WIDTH, i2);
        }

        public void setDimmedLayerColor(@ColorInt int i2) {
            this.mOptionBundle.putInt(EXTRA_DIMMED_LAYER_COLOR, i2);
        }

        public void setFreeStyleCropEnabled(boolean z) {
            this.mOptionBundle.putBoolean(EXTRA_FREE_STYLE_CROP, z);
        }

        public void setHideBottomControls(boolean z) {
            this.mOptionBundle.putBoolean(EXTRA_HIDE_BOTTOM_CONTROLS, z);
        }

        public void setImageToCropBoundsAnimDuration(@IntRange(from = 10) int i2) {
            this.mOptionBundle.putInt(EXTRA_IMAGE_TO_CROP_BOUNDS_ANIM_DURATION, i2);
        }

        public void setLogoColor(@ColorInt int i2) {
            this.mOptionBundle.putInt(EXTRA_UCROP_LOGO_COLOR, i2);
        }

        public void setMaxBitmapSize(@IntRange(from = 10) int i2) {
            this.mOptionBundle.putInt(EXTRA_MAX_BITMAP_SIZE, i2);
        }

        public void setMaxScaleMultiplier(@FloatRange(from = 1.0d, fromInclusive = false) float f2) {
            this.mOptionBundle.putFloat(EXTRA_MAX_SCALE_MULTIPLIER, f2);
        }

        public void setRootViewBackgroundColor(@ColorInt int i2) {
            this.mOptionBundle.putInt(EXTRA_UCROP_ROOT_VIEW_BACKGROUND_COLOR, i2);
        }

        public void setShowCropFrame(boolean z) {
            this.mOptionBundle.putBoolean(EXTRA_SHOW_CROP_FRAME, z);
        }

        public void setShowCropGrid(boolean z) {
            this.mOptionBundle.putBoolean(EXTRA_SHOW_CROP_GRID, z);
        }

        public void setStatusBarColor(@ColorInt int i2) {
            this.mOptionBundle.putInt(EXTRA_STATUS_BAR_COLOR, i2);
        }

        public void setToolbarCancelDrawable(@DrawableRes int i2) {
            this.mOptionBundle.putInt(EXTRA_UCROP_WIDGET_CANCEL_DRAWABLE, i2);
        }

        public void setToolbarColor(@ColorInt int i2) {
            this.mOptionBundle.putInt(EXTRA_TOOL_BAR_COLOR, i2);
        }

        public void setToolbarCropDrawable(@DrawableRes int i2) {
            this.mOptionBundle.putInt(EXTRA_UCROP_WIDGET_CROP_DRAWABLE, i2);
        }

        public void setToolbarTitle(@Nullable String str) {
            this.mOptionBundle.putString(EXTRA_UCROP_TITLE_TEXT_TOOLBAR, str);
        }

        public void setToolbarWidgetColor(@ColorInt int i2) {
            this.mOptionBundle.putInt(EXTRA_UCROP_WIDGET_COLOR_TOOLBAR, i2);
        }

        public void useSourceImageAspectRatio() {
            this.mOptionBundle.putFloat(UCrop.EXTRA_ASPECT_RATIO_X, 0.0f);
            this.mOptionBundle.putFloat(UCrop.EXTRA_ASPECT_RATIO_Y, 0.0f);
        }

        public void withAspectRatio(float f2, float f3) {
            this.mOptionBundle.putFloat(UCrop.EXTRA_ASPECT_RATIO_X, f2);
            this.mOptionBundle.putFloat(UCrop.EXTRA_ASPECT_RATIO_Y, f3);
        }

        public void withMaxResultSize(@IntRange(from = 10) int i2, @IntRange(from = 10) int i3) {
            this.mOptionBundle.putInt(UCrop.EXTRA_MAX_SIZE_X, i2);
            this.mOptionBundle.putInt(UCrop.EXTRA_MAX_SIZE_Y, i3);
        }
    }

    public UCrop(@NonNull Uri uri, @NonNull Uri uri2) {
        this.mCropOptionsBundle.putParcelable(EXTRA_INPUT_URI, uri);
        this.mCropOptionsBundle.putParcelable(EXTRA_OUTPUT_URI, uri2);
    }

    @Nullable
    public static Throwable getError(@NonNull Intent intent) {
        return (Throwable) intent.getSerializableExtra(EXTRA_ERROR);
    }

    @Nullable
    public static Uri getOutput(@NonNull Intent intent) {
        return (Uri) intent.getParcelableExtra(EXTRA_OUTPUT_URI);
    }

    public static float getOutputCropAspectRatio(@NonNull Intent intent) {
        return ((Float) intent.getParcelableExtra(EXTRA_OUTPUT_CROP_ASPECT_RATIO)).floatValue();
    }

    public static int getOutputImageHeight(@NonNull Intent intent) {
        return intent.getIntExtra(EXTRA_OUTPUT_IMAGE_HEIGHT, -1);
    }

    public static int getOutputImageWidth(@NonNull Intent intent) {
        return intent.getIntExtra(EXTRA_OUTPUT_IMAGE_WIDTH, -1);
    }

    public static UCrop of(@NonNull Uri uri, @NonNull Uri uri2) {
        return new UCrop(uri, uri2);
    }

    public UCropFragment getFragment() {
        return UCropFragment.newInstance(this.mCropOptionsBundle);
    }

    public Intent getIntent(@NonNull Context context) {
        this.mCropIntent.setClass(context, UCropActivity.class);
        this.mCropIntent.putExtras(this.mCropOptionsBundle);
        return this.mCropIntent;
    }

    public void start(@NonNull Activity activity) {
        start(activity, 69);
    }

    public UCrop useSourceImageAspectRatio() {
        this.mCropOptionsBundle.putFloat(EXTRA_ASPECT_RATIO_X, 0.0f);
        this.mCropOptionsBundle.putFloat(EXTRA_ASPECT_RATIO_Y, 0.0f);
        return this;
    }

    public UCrop withAspectRatio(float f2, float f3) {
        this.mCropOptionsBundle.putFloat(EXTRA_ASPECT_RATIO_X, f2);
        this.mCropOptionsBundle.putFloat(EXTRA_ASPECT_RATIO_Y, f3);
        return this;
    }

    public UCrop withMaxResultSize(@IntRange(from = 10) int i2, @IntRange(from = 10) int i3) {
        if (i2 < 10) {
            i2 = 10;
        }
        if (i3 < 10) {
            i3 = 10;
        }
        this.mCropOptionsBundle.putInt(EXTRA_MAX_SIZE_X, i2);
        this.mCropOptionsBundle.putInt(EXTRA_MAX_SIZE_Y, i3);
        return this;
    }

    public UCrop withOptions(@NonNull Options options) {
        this.mCropOptionsBundle.putAll(options.getOptionBundle());
        return this;
    }

    public UCropFragment getFragment(Bundle bundle) {
        this.mCropOptionsBundle = bundle;
        return getFragment();
    }

    public void start(@NonNull Activity activity, int i2) {
        activity.startActivityForResult(getIntent(activity), i2);
    }

    public void start(@NonNull Context context, @NonNull Fragment fragment) {
        start(context, fragment, 69);
    }

    public void start(@NonNull Context context, @NonNull android.support.v4.app.Fragment fragment) {
        start(context, fragment, 69);
    }

    @TargetApi(11)
    public void start(@NonNull Context context, @NonNull Fragment fragment, int i2) {
        fragment.startActivityForResult(getIntent(context), i2);
    }

    public void start(@NonNull Context context, @NonNull android.support.v4.app.Fragment fragment, int i2) {
        fragment.startActivityForResult(getIntent(context), i2);
    }
}
