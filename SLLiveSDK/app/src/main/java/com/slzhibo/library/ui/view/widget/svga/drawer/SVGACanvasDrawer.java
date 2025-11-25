package com.slzhibo.library.ui.view.widget.svga.drawer;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.Shader;
import android.media.SoundPool;
import android.os.Build;
import android.text.BoringLayout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.widget.ImageView;
import com.slzhibo.library.ui.view.widget.svga.IClickAreaListener;
import com.slzhibo.library.ui.view.widget.svga.SVGADynamicEntity;
import com.slzhibo.library.ui.view.widget.svga.SVGAVideoEntity;
import com.slzhibo.library.ui.view.widget.svga.drawer.SGVADrawer;
import com.slzhibo.library.ui.view.widget.svga.entities.SVGAPathEntity;
import com.slzhibo.library.ui.view.widget.svga.entities.SVGAVideoShapeEntity;
import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.TypeCastException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* compiled from: SVGACanvasDrawer.kt */
public final class SVGACanvasDrawer extends SGVADrawer {
    private Boolean[] beginIndexList;
    private final HashMap<String, Bitmap> drawTextCache = new HashMap<>();
    private final SVGADynamicEntity dynamicItem;
    private Boolean[] endIndexList;
    private final float[] matrixScaleTempValues = new float[16];
    private final PathCache pathCache = new PathCache();
    private final ShareValues sharedValues = new ShareValues();

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public SVGACanvasDrawer(SVGAVideoEntity sVGAVideoEntity, SVGADynamicEntity sVGADynamicEntity) {
        super(sVGAVideoEntity);
        Intrinsics.checkParameterIsNotNull(sVGAVideoEntity, "videoItem");
        Intrinsics.checkParameterIsNotNull(sVGADynamicEntity, "dynamicItem");
        this.dynamicItem = sVGADynamicEntity;
    }

    @Override // com.slzhibo.library.ui.view.widget.svga.drawer.SGVADrawer
    public void drawFrame(Canvas canvas, int i, ImageView.ScaleType scaleType) {
        boolean z;
        int i2;
        T t;
        int i3;
        SGVADrawer.SVGADrawerSprite sVGADrawerSprite;
        Intrinsics.checkParameterIsNotNull(canvas, "canvas");
        Intrinsics.checkParameterIsNotNull(scaleType, "scaleType");
        super.drawFrame(canvas, i, scaleType);
        playAudio(i);
        this.pathCache.onSizeChanged(canvas);
        List<SGVADrawer.SVGADrawerSprite> requestFrameSprites$SLLiveLibrary_release = requestFrameSprites$SLLiveLibrary_release(i);
        if (requestFrameSprites$SLLiveLibrary_release.size() > 0) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Object obj = null;
            this.beginIndexList = null;
            this.endIndexList = null;
            boolean z2 = false;
            String imageKey = requestFrameSprites$SLLiveLibrary_release.get(0).getImageKey();
            int i4 = 2;
            if (imageKey != null) {
                z = StringsKt__StringsJVMKt.endsWith$default(imageKey, ".matte", false, 2, null);
            } else {
                z = false;
            }
            int i5 = -1;
            int i6 = 0;
            for (T t2 : requestFrameSprites$SLLiveLibrary_release) {
                int i7 = i6 + 1;
                if (i6 >= 0) {
                    T t3 = t2;
                    String imageKey2 = t3.getImageKey();
                    if (imageKey2 != null) {
                        if (!z || Build.VERSION.SDK_INT < 21) {
                            drawSprite(t3, canvas, i);
                        } else if (StringsKt__StringsJVMKt.endsWith$default(imageKey2, ".matte", z2, i4, obj)) {
                            linkedHashMap.put(imageKey2, t3);
                        }
                        i6 = i7;
                        obj = null;
                        z2 = false;
                        i4 = 2;
                    }
                    if (!isMatteBegin(i6, requestFrameSprites$SLLiveLibrary_release)) {
                        t = t3;
                        i2 = i6;
                        i3 = -1;
                    } else if (Build.VERSION.SDK_INT >= 21) {
                        t = t3;
                        i2 = i6;
                        i3 = -1;
                        i5 = canvas.saveLayer(0.0f, 0.0f, (float) canvas.getWidth(), (float) canvas.getHeight(), null);
                    } else {
                        t = t3;
                        i2 = i6;
                        i3 = -1;
                        canvas.save();
                    }
                    drawSprite(t, canvas, i);
                    if (isMatteEnd(i2, requestFrameSprites$SLLiveLibrary_release) && (sVGADrawerSprite = (SGVADrawer.SVGADrawerSprite) linkedHashMap.get(t.getMatteKey())) != null) {
                        Canvas shareMatteCanvas = this.sharedValues.shareMatteCanvas(canvas.getWidth(), canvas.getHeight());
                        if (shareMatteCanvas != null) {
                            drawSprite(sVGADrawerSprite, shareMatteCanvas, i);
                        }
                        canvas.drawBitmap(this.sharedValues.sharedMatteBitmap(), 0.0f, 0.0f, this.sharedValues.shareMattePaint());
                        if (i5 != i3) {
                            canvas.restoreToCount(i5);
                        } else {
                            canvas.restore();
                        }
                    }
                    i6 = i7;
                    obj = null;
                    z2 = false;
                    i4 = 2;
                } else {
                    CollectionsKt.throwIndexOverflow();
                    throw null;
                }
            }
        }
    }

    private final boolean isMatteBegin(int i, List<SGVADrawer.SVGADrawerSprite> list) {
        Boolean bool;
        String matteKey;
        SGVADrawer.SVGADrawerSprite sVGADrawerSprite;
        if (this.beginIndexList == null) {
            int size = list.size();
            Boolean[] boolArr = new Boolean[size];
            for (int i2 = 0; i2 < size; i2++) {
                boolArr[i2] = false;
            }
            int i3 = 0;
            for (T t : list) {
                int i4 = i3 + 1;
                if (i3 >= 0) {
                    T t2 = t;
                    String imageKey = t2.getImageKey();
                    if ((imageKey == null || !(StringsKt__StringsJVMKt.endsWith$default(imageKey, ".matte", false, 2, null))) && (matteKey = t2.getMatteKey()) != null && matteKey.length() > 0 && (sVGADrawerSprite = list.get(i3 - 1)) != null) {
                        if (sVGADrawerSprite.getMatteKey() == null || sVGADrawerSprite.getMatteKey().length() == 0) {
                            boolArr[i3] = true;
                        } else if (!Intrinsics.areEqual(sVGADrawerSprite.getMatteKey(), t2.getMatteKey())) {
                            boolArr[i3] = true;
                        }
                    }
                    i3 = i4;
                } else {
                    CollectionsKt.throwIndexOverflow();
                    throw null;
                }
            }
            this.beginIndexList = boolArr;
        }
        Boolean[] boolArr2 = this.beginIndexList;
        if (boolArr2 == null || (bool = boolArr2[i]) == null) {
            return false;
        }
        return bool.booleanValue();
    }

    private final boolean isMatteEnd(int i, List<SGVADrawer.SVGADrawerSprite> list) {
        Boolean bool;
        String matteKey;
        if (this.endIndexList == null) {
            int size = list.size();
            Boolean[] boolArr = new Boolean[size];
            for (int i2 = 0; i2 < size; i2++) {
                boolArr[i2] = false;
            }
            int i3 = 0;
            for (T t : list) {
                int i4 = i3 + 1;
                if (i3 >= 0) {
                    T t2 = t;
                    String imageKey = t2.getImageKey();
                    if ((imageKey == null || !(StringsKt__StringsJVMKt.endsWith$default(imageKey, ".matte", false, 2, null))) && (matteKey = t2.getMatteKey()) != null && matteKey.length() > 0) {
                        if (i3 == list.size() - 1) {
                            boolArr[i3] = true;
                        } else {
                            SGVADrawer.SVGADrawerSprite sVGADrawerSprite = list.get(i4);
                            if (sVGADrawerSprite != null) {
                                if (sVGADrawerSprite.getMatteKey() == null || sVGADrawerSprite.getMatteKey().length() == 0) {
                                    boolArr[i3] = true;
                                } else if (!Intrinsics.areEqual(sVGADrawerSprite.getMatteKey(), t2.getMatteKey())) {
                                    boolArr[i3] = true;
                                }
                            }
                        }
                    }
                    i3 = i4;
                } else {
                    CollectionsKt.throwIndexOverflow();
                    throw null;
                }
            }
            this.endIndexList = boolArr;
        }
        Boolean[] boolArr2 = this.endIndexList;
        if (boolArr2 == null || (bool = boolArr2[i]) == null) {
            return false;
        }
        return bool.booleanValue();
    }

    private final void playAudio(int i) {
        SoundPool soundPool$SLLiveLibrary_release;
        Integer soundID;
        for (T t : getVideoItem().getAudioList$SLLiveLibrary_release()) {
            if (!(t.getStartFrame() != i || (soundPool$SLLiveLibrary_release = getVideoItem().getSoundPool$SLLiveLibrary_release()) == null || (soundID = t.getSoundID()) == null)) {
                t.setPlayID(Integer.valueOf(soundPool$SLLiveLibrary_release.play(soundID.intValue(), 1.0f, 1.0f, 1, 0, 1.0f)));
            }
            if (t.getEndFrame() <= i) {
                Integer playID = t.getPlayID();
                if (playID != null) {
                    int intValue = playID.intValue();
                    SoundPool soundPool$SLLiveLibrary_release2 = getVideoItem().getSoundPool$SLLiveLibrary_release();
                    if (soundPool$SLLiveLibrary_release2 != null) {
                        soundPool$SLLiveLibrary_release2.stop(intValue);
                    }
                }
                t.setPlayID(null);
            }
        }
    }

    private final Matrix shareFrameMatrix(Matrix matrix) {
        Matrix sharedMatrix = this.sharedValues.sharedMatrix();
        sharedMatrix.postScale(getScaleInfo().getScaleFx(), getScaleInfo().getScaleFy());
        sharedMatrix.postTranslate(getScaleInfo().getTranFx(), getScaleInfo().getTranFy());
        sharedMatrix.preConcat(matrix);
        return sharedMatrix;
    }

    private final void drawSprite(SGVADrawer.SVGADrawerSprite sVGADrawerSprite, Canvas canvas, int i) {
        drawImage(sVGADrawerSprite, canvas);
        drawShape(sVGADrawerSprite, canvas);
        drawDynamic(sVGADrawerSprite, canvas, i);
    }

    private final void drawImage(SGVADrawer.SVGADrawerSprite sVGADrawerSprite, Canvas canvas) {
        String imageKey = sVGADrawerSprite.getImageKey();
        if (imageKey != null && !Intrinsics.areEqual(this.dynamicItem.getDynamicHidden$SLLiveLibrary_release().get(imageKey), true)) {
            String str = StringsKt__StringsJVMKt.replace$default(imageKey, ".matte", "", false, 4, null);
            Bitmap bitmap = this.dynamicItem.getDynamicImage$SLLiveLibrary_release().get(str);
            if (bitmap == null) {
                bitmap = getVideoItem().getImageMap$SLLiveLibrary_release().get(str);
            }
            if (bitmap != null) {
                Matrix shareFrameMatrix = shareFrameMatrix(sVGADrawerSprite.getFrameEntity().getTransform());
                Paint sharedPaint = this.sharedValues.sharedPaint();
                sharedPaint.setAntiAlias(getVideoItem().getAntiAlias());
                sharedPaint.setFilterBitmap(getVideoItem().getAntiAlias());
                sharedPaint.setAlpha((int) (sVGADrawerSprite.getFrameEntity().getAlpha() * ((double) 255)));
                if (sVGADrawerSprite.getFrameEntity().getMaskPath() != null) {
                    SVGAPathEntity maskPath = sVGADrawerSprite.getFrameEntity().getMaskPath();
                    if (maskPath != null) {
                        canvas.save();
                        Path sharedPath = this.sharedValues.sharedPath();
                        maskPath.buildPath(sharedPath);
                        sharedPath.transform(shareFrameMatrix);
                        canvas.clipPath(sharedPath);
                        shareFrameMatrix.preScale((float) (sVGADrawerSprite.getFrameEntity().getLayout().getWidth() / ((double) bitmap.getWidth())), (float) (sVGADrawerSprite.getFrameEntity().getLayout().getWidth() / ((double) bitmap.getWidth())));
                        if (!bitmap.isRecycled()) {
                            canvas.drawBitmap(bitmap, shareFrameMatrix, sharedPaint);
                        }
                        canvas.restore();
                    } else {
                        return;
                    }
                } else {
                    shareFrameMatrix.preScale((float) (sVGADrawerSprite.getFrameEntity().getLayout().getWidth() / ((double) bitmap.getWidth())), (float) (sVGADrawerSprite.getFrameEntity().getLayout().getWidth() / ((double) bitmap.getWidth())));
                    if (!bitmap.isRecycled()) {
                        canvas.drawBitmap(bitmap, shareFrameMatrix, sharedPaint);
                    }
                }
                IClickAreaListener iClickAreaListener = this.dynamicItem.getDynamicIClickArea$SLLiveLibrary_release().get(imageKey);
                if (iClickAreaListener != null) {
                    float[] fArr = {0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f};
                    shareFrameMatrix.getValues(fArr);
                    iClickAreaListener.onResponseArea(imageKey, (int) fArr[2], (int) fArr[5], (int) ((((float) bitmap.getWidth()) * fArr[0]) + fArr[2]), (int) ((((float) bitmap.getHeight()) * fArr[4]) + fArr[5]));
                }
                drawTextOnBitmap(canvas, bitmap, sVGADrawerSprite, shareFrameMatrix);
            }
        }
    }

    private final void drawTextOnBitmap(Canvas canvas, Bitmap bitmap, SGVADrawer.SVGADrawerSprite sVGADrawerSprite, Matrix matrix) {
        Bitmap bitmap2;
        StaticLayout staticLayout;
        int i;
        TextPaint textPaint;
        if (this.dynamicItem.isTextDirty$SLLiveLibrary_release()) {
            this.drawTextCache.clear();
            this.dynamicItem.setTextDirty$SLLiveLibrary_release(false);
        }
        String imageKey = sVGADrawerSprite.getImageKey();
        if (imageKey != null) {
            String str = this.dynamicItem.getDynamicText$SLLiveLibrary_release().get(imageKey);
            if (str == null || (textPaint = this.dynamicItem.getDynamicTextPaint$SLLiveLibrary_release().get(imageKey)) == null) {
                bitmap2 = null;
            } else {
                bitmap2 = this.drawTextCache.get(imageKey);
                if (bitmap2 == null) {
                    bitmap2 = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
                    Rect rect = new Rect(0, 0, bitmap.getWidth(), bitmap.getHeight());
                    if (bitmap2 != null) {
                        Canvas canvas2 = new Canvas(bitmap2);
                        Intrinsics.checkExpressionValueIsNotNull(textPaint, "drawingTextPaint");
                        textPaint.setAntiAlias(true);
                        textPaint.setStyle(Paint.Style.FILL);
                        textPaint.setTextAlign(Paint.Align.CENTER);
                        Paint.FontMetrics fontMetrics = textPaint.getFontMetrics();
                        float f = (float) 2;
                        canvas2.drawText(str, (float) rect.centerX(), (((float) rect.centerY()) - (fontMetrics.top / f)) - (fontMetrics.bottom / f), textPaint);
                        HashMap<String, Bitmap> hashMap = this.drawTextCache;
                        if (bitmap2 != null) {
                            hashMap.put(imageKey, bitmap2);
                        } else {
                            throw new TypeCastException("null cannot be cast to non-null type android.graphics.Bitmap");
                        }
                    } else {
                        Intrinsics.throwNpe();
                        throw null;
                    }
                }
            }
            BoringLayout boringLayout = this.dynamicItem.getDynamicBoringLayoutText$SLLiveLibrary_release().get(imageKey);
            if (boringLayout != null && (bitmap2 = this.drawTextCache.get(imageKey)) == null) {
                Intrinsics.checkExpressionValueIsNotNull(boringLayout, "it");
                TextPaint paint = boringLayout.getPaint();
                Intrinsics.checkExpressionValueIsNotNull(paint, "it.paint");
                paint.setAntiAlias(true);
                bitmap2 = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
                if (bitmap2 != null) {
                    Canvas canvas3 = new Canvas(bitmap2);
                    canvas3.translate(0.0f, (float) ((bitmap.getHeight() - boringLayout.getHeight()) / 2));
                    boringLayout.draw(canvas3);
                    HashMap<String, Bitmap> hashMap2 = this.drawTextCache;
                    if (bitmap2 != null) {
                        hashMap2.put(imageKey, bitmap2);
                    } else {
                        throw new TypeCastException("null cannot be cast to non-null type android.graphics.Bitmap");
                    }
                } else {
                    Intrinsics.throwNpe();
                    throw null;
                }
            }
            StaticLayout staticLayout2 = this.dynamicItem.getDynamicStaticLayoutText$SLLiveLibrary_release().get(imageKey);
            if (staticLayout2 != null && (bitmap2 = this.drawTextCache.get(imageKey)) == null) {
                Intrinsics.checkExpressionValueIsNotNull(staticLayout2, "it");
                TextPaint paint2 = staticLayout2.getPaint();
                Intrinsics.checkExpressionValueIsNotNull(paint2, "it.paint");
                paint2.setAntiAlias(true);
                if (Build.VERSION.SDK_INT >= 23) {
                    try {
                        Field declaredField = StaticLayout.class.getDeclaredField("mMaximumVisibleLineCount");
                        Intrinsics.checkExpressionValueIsNotNull(declaredField, "field");
                        declaredField.setAccessible(true);
                        i = declaredField.getInt(staticLayout2);
                    } catch (Exception unused) {
                        i = Integer.MAX_VALUE;
                    }
                    staticLayout = StaticLayout.Builder.obtain(staticLayout2.getText(), 0, staticLayout2.getText().length(), staticLayout2.getPaint(), bitmap.getWidth()).setAlignment(staticLayout2.getAlignment()).setMaxLines(i).setEllipsize(TextUtils.TruncateAt.END).build();
                } else {
                    staticLayout = new StaticLayout(staticLayout2.getText(), 0, staticLayout2.getText().length(), staticLayout2.getPaint(), bitmap.getWidth(), staticLayout2.getAlignment(), staticLayout2.getSpacingMultiplier(), staticLayout2.getSpacingAdd(), false);
                }
                Bitmap createBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
                if (createBitmap != null) {
                    Canvas canvas4 = new Canvas(createBitmap);
                    int height = bitmap.getHeight();
                    Intrinsics.checkExpressionValueIsNotNull(staticLayout, "layout");
                    canvas4.translate(0.0f, (float) ((height - staticLayout.getHeight()) / 2));
                    staticLayout.draw(canvas4);
                    HashMap<String, Bitmap> hashMap3 = this.drawTextCache;
                    if (createBitmap != null) {
                        hashMap3.put(imageKey, createBitmap);
                        bitmap2 = createBitmap;
                    } else {
                        throw new TypeCastException("null cannot be cast to non-null type android.graphics.Bitmap");
                    }
                } else {
                    Intrinsics.throwNpe();
                    throw null;
                }
            }
            if (bitmap2 != null) {
                Paint sharedPaint = this.sharedValues.sharedPaint();
                sharedPaint.setAntiAlias(getVideoItem().getAntiAlias());
                sharedPaint.setAlpha((int) (sVGADrawerSprite.getFrameEntity().getAlpha() * ((double) 255)));
                if (sVGADrawerSprite.getFrameEntity().getMaskPath() != null) {
                    SVGAPathEntity maskPath = sVGADrawerSprite.getFrameEntity().getMaskPath();
                    if (maskPath != null) {
                        canvas.save();
                        canvas.concat(matrix);
                        canvas.clipRect(0, 0, bitmap.getWidth(), bitmap.getHeight());
                        Shader.TileMode tileMode = Shader.TileMode.REPEAT;
                        sharedPaint.setShader(new BitmapShader(bitmap2, tileMode, tileMode));
                        Path sharedPath = this.sharedValues.sharedPath();
                        maskPath.buildPath(sharedPath);
                        canvas.drawPath(sharedPath, sharedPaint);
                        canvas.restore();
                        return;
                    }
                    return;
                }
                sharedPaint.setFilterBitmap(getVideoItem().getAntiAlias());
                canvas.drawBitmap(bitmap2, matrix, sharedPaint);
            }
        }
    }

    private final void drawShape(SGVADrawer.SVGADrawerSprite sVGADrawerSprite, Canvas canvas) {
        float[] lineDash;
        String lineJoin;
        String lineCap;
        int fill;
        Matrix shareFrameMatrix = shareFrameMatrix(sVGADrawerSprite.getFrameEntity().getTransform());
        for (T t : sVGADrawerSprite.getFrameEntity().getShapes()) {
            t.buildPath();
            if (t.getShapePath() != null) {
                Paint sharedPaint = this.sharedValues.sharedPaint();
                sharedPaint.reset();
                sharedPaint.setAntiAlias(getVideoItem().getAntiAlias());
                double d = (double) 255;
                sharedPaint.setAlpha((int) (sVGADrawerSprite.getFrameEntity().getAlpha() * d));
                Path sharedPath = this.sharedValues.sharedPath();
                sharedPath.reset();
                sharedPath.addPath(this.pathCache.buildPath(t));
                Matrix sharedMatrix2 = this.sharedValues.sharedMatrix2();
                sharedMatrix2.reset();
                Matrix transform = t.getTransform();
                if (transform != null) {
                    sharedMatrix2.postConcat(transform);
                }
                sharedMatrix2.postConcat(shareFrameMatrix);
                sharedPath.transform(sharedMatrix2);
                SVGAVideoShapeEntity.Styles styles = t.getStyles();
                if (!(styles == null || (fill = styles.getFill()) == 0)) {
                    sharedPaint.setStyle(Paint.Style.FILL);
                    sharedPaint.setColor(fill);
                    sharedPaint.setAlpha(Math.min(255, Math.max(0, (int) (sVGADrawerSprite.getFrameEntity().getAlpha() * d))));
                    if (sVGADrawerSprite.getFrameEntity().getMaskPath() != null) {
                        canvas.save();
                    }
                    SVGAPathEntity maskPath = sVGADrawerSprite.getFrameEntity().getMaskPath();
                    if (maskPath != null) {
                        Path sharedPath2 = this.sharedValues.sharedPath2();
                        maskPath.buildPath(sharedPath2);
                        sharedPath2.transform(shareFrameMatrix);
                        canvas.clipPath(sharedPath2);
                    }
                    canvas.drawPath(sharedPath, sharedPaint);
                    if (sVGADrawerSprite.getFrameEntity().getMaskPath() != null) {
                        canvas.restore();
                    }
                }
                SVGAVideoShapeEntity.Styles styles2 = t.getStyles();
                if (styles2 != null) {
                    float f = (float) 0;
                    if (styles2.getStrokeWidth() > f) {
                        sharedPaint.setStyle(Paint.Style.STROKE);
                        SVGAVideoShapeEntity.Styles styles3 = t.getStyles();
                        if (styles3 != null) {
                            sharedPaint.setColor(styles3.getStroke());
                            sharedPaint.setAlpha(Math.min(255, Math.max(0, (int) (sVGADrawerSprite.getFrameEntity().getAlpha() * d))));
                        }
                        float matrixScale = matrixScale(shareFrameMatrix);
                        SVGAVideoShapeEntity.Styles styles4 = t.getStyles();
                        if (styles4 != null) {
                            sharedPaint.setStrokeWidth(styles4.getStrokeWidth() * matrixScale);
                        }
                        SVGAVideoShapeEntity.Styles styles5 = t.getStyles();
                        if (!(styles5 == null || (lineCap = styles5.getLineCap()) == null)) {
                            if (StringsKt__StringsJVMKt.equals(lineCap, "butt", true)) {
                                sharedPaint.setStrokeCap(Paint.Cap.BUTT);
                            } else if (StringsKt__StringsJVMKt.equals(lineCap, "round", true)) {
                                sharedPaint.setStrokeCap(Paint.Cap.ROUND);
                            } else if (StringsKt__StringsJVMKt.equals(lineCap, "square", true)) {
                                sharedPaint.setStrokeCap(Paint.Cap.SQUARE);
                            }
                        }
                        SVGAVideoShapeEntity.Styles styles6 = t.getStyles();
                        if (!(styles6 == null || (lineJoin = styles6.getLineJoin()) == null)) {
                            if (StringsKt__StringsJVMKt.equals(lineJoin, "miter", true)) {
                                sharedPaint.setStrokeJoin(Paint.Join.MITER);
                            } else if (StringsKt__StringsJVMKt.equals(lineJoin, "round", true)) {
                                sharedPaint.setStrokeJoin(Paint.Join.ROUND);
                            } else if (StringsKt__StringsJVMKt.equals(lineJoin, "bevel", true)) {
                                sharedPaint.setStrokeJoin(Paint.Join.BEVEL);
                            }
                        }
                        SVGAVideoShapeEntity.Styles styles7 = t.getStyles();
                        if (styles7 != null) {
                            sharedPaint.setStrokeMiter(((float) styles7.getMiterLimit()) * matrixScale);
                        }
                        SVGAVideoShapeEntity.Styles styles8 = t.getStyles();
                        if (styles8 != null && (lineDash = styles8.getLineDash()) != null && lineDash.length == 3 && (lineDash[0] > f || lineDash[1] > f)) {
                            float[] fArr = new float[2];
                            float f2 = 1.0f;
                            if (lineDash[0] >= 1.0f) {
                                f2 = lineDash[0];
                            }
                            fArr[0] = f2 * matrixScale;
                            float f3 = 0.1f;
                            if (lineDash[1] >= 0.1f) {
                                f3 = lineDash[1];
                            }
                            fArr[1] = f3 * matrixScale;
                            sharedPaint.setPathEffect(new DashPathEffect(fArr, lineDash[2] * matrixScale));
                        }
                        if (sVGADrawerSprite.getFrameEntity().getMaskPath() != null) {
                            canvas.save();
                        }
                        SVGAPathEntity maskPath2 = sVGADrawerSprite.getFrameEntity().getMaskPath();
                        if (maskPath2 != null) {
                            Path sharedPath22 = this.sharedValues.sharedPath2();
                            maskPath2.buildPath(sharedPath22);
                            sharedPath22.transform(shareFrameMatrix);
                            canvas.clipPath(sharedPath22);
                        }
                        canvas.drawPath(sharedPath, sharedPaint);
                        if (sVGADrawerSprite.getFrameEntity().getMaskPath() != null) {
                            canvas.restore();
                        }
                    }
                }
            }
        }
    }

    private final float matrixScale(Matrix matrix) {
        matrix.getValues(this.matrixScaleTempValues);
        float[] fArr = this.matrixScaleTempValues;
        if (fArr[0] == 0.0f) {
            return 0.0f;
        }
        double d = (double) fArr[0];
        double d2 = (double) fArr[3];
        double d3 = (double) fArr[1];
        double d4 = (double) fArr[4];
        if (d * d4 == d2 * d3) {
            return 0.0f;
        }
        double sqrt = Math.sqrt((d * d) + (d2 * d2));
        double d5 = d / sqrt;
        double d6 = d2 / sqrt;
        double d7 = (d5 * d3) + (d6 * d4);
        double d8 = d3 - (d5 * d7);
        double d9 = d4 - (d7 * d6);
        double sqrt2 = Math.sqrt((d8 * d8) + (d9 * d9));
        if (d5 * (d9 / sqrt2) < d6 * (d8 / sqrt2)) {
            sqrt = -sqrt;
        }
        return Math.abs(getScaleInfo().getRatioX() ? (float) sqrt : (float) sqrt2);
    }

    private final void drawDynamic(SGVADrawer.SVGADrawerSprite sVGADrawerSprite, Canvas canvas, int i) {
        String imageKey = sVGADrawerSprite.getImageKey();
        if (imageKey != null) {
            Function2<Canvas, Integer, Boolean> function2 = this.dynamicItem.getDynamicDrawer$SLLiveLibrary_release().get(imageKey);
            if (function2 != null) {
                Matrix shareFrameMatrix = shareFrameMatrix(sVGADrawerSprite.getFrameEntity().getTransform());
                canvas.save();
                canvas.concat(shareFrameMatrix);
                function2.invoke(canvas, Integer.valueOf(i));
                canvas.restore();
            }
            Function4<Canvas, Integer, Integer, Integer, Boolean> function4 = this.dynamicItem.getDynamicDrawerSized$SLLiveLibrary_release().get(imageKey);
            if (function4 != null) {
                Matrix shareFrameMatrix2 = shareFrameMatrix(sVGADrawerSprite.getFrameEntity().getTransform());
                canvas.save();
                canvas.concat(shareFrameMatrix2);
                function4.invoke(canvas, Integer.valueOf(i), Integer.valueOf((int) sVGADrawerSprite.getFrameEntity().getLayout().getWidth()), Integer.valueOf((int) sVGADrawerSprite.getFrameEntity().getLayout().getHeight()));
                canvas.restore();
            }
        }
    }

    /* compiled from: SVGACanvasDrawer.kt */
    public static final class ShareValues {
        private Canvas shareMatteCanvas;
        private final Paint shareMattePaint = new Paint();
        private final Matrix sharedMatrix = new Matrix();
        private final Matrix sharedMatrix2 = new Matrix();
        private Bitmap sharedMatteBitmap;
        private final Paint sharedPaint = new Paint();
        private final Path sharedPath = new Path();
        private final Path sharedPath2 = new Path();

        public final Paint sharedPaint() {
            this.sharedPaint.reset();
            return this.sharedPaint;
        }

        public final Path sharedPath() {
            this.sharedPath.reset();
            return this.sharedPath;
        }

        public final Path sharedPath2() {
            this.sharedPath2.reset();
            return this.sharedPath2;
        }

        public final Matrix sharedMatrix() {
            this.sharedMatrix.reset();
            return this.sharedMatrix;
        }

        public final Matrix sharedMatrix2() {
            this.sharedMatrix2.reset();
            return this.sharedMatrix2;
        }

        public final Paint shareMattePaint() {
            this.shareMattePaint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
            return this.shareMattePaint;
        }

        public final Bitmap sharedMatteBitmap() {
            Bitmap bitmap = this.sharedMatteBitmap;
            if (bitmap != null) {
                return bitmap;
            }
            throw new TypeCastException("null cannot be cast to non-null type android.graphics.Bitmap");
        }

        public final Canvas shareMatteCanvas(int i, int i2) {
            if (this.shareMatteCanvas == null) {
                this.sharedMatteBitmap = Bitmap.createBitmap(i, i2, Bitmap.Config.ALPHA_8);
            }
            Bitmap bitmap = this.sharedMatteBitmap;
            if (bitmap != null) {
                return new Canvas(bitmap);
            }
            return null;
        }
    }

    /* compiled from: SVGACanvasDrawer.kt */
    public static final class PathCache {
        private final HashMap<SVGAVideoShapeEntity, Path> cache = new HashMap<>();
        private int canvasHeight;
        private int canvasWidth;

        public final void onSizeChanged(Canvas canvas) {
            Intrinsics.checkParameterIsNotNull(canvas, "canvas");
            if (!(this.canvasWidth == canvas.getWidth() && this.canvasHeight == canvas.getHeight())) {
                this.cache.clear();
            }
            this.canvasWidth = canvas.getWidth();
            this.canvasHeight = canvas.getHeight();
        }

        public final Path buildPath(SVGAVideoShapeEntity sVGAVideoShapeEntity) {
            Intrinsics.checkParameterIsNotNull(sVGAVideoShapeEntity, "shape");
            if (!this.cache.containsKey(sVGAVideoShapeEntity)) {
                Path path = new Path();
                Path shapePath = sVGAVideoShapeEntity.getShapePath();
                if (shapePath != null) {
                    path.set(shapePath);
                }
                this.cache.put(sVGAVideoShapeEntity, path);
            }
            Path path2 = this.cache.get(sVGAVideoShapeEntity);
            if (path2 != null) {
                return path2;
            }
            Intrinsics.throwNpe();
            throw null;
        }
    }
}
