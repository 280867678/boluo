package com.slzhibo.library.ui.view.widget.svga.entities;

import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import com.alipay.sdk.sys.a;
import com.slzhibo.library.ui.view.widget.svga.proto.ShapeEntity;
import com.slzhibo.library.ui.view.widget.svga.proto.Transform;
import com.slzhibo.library.utils.litepal.util.Const;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONObject;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001:\u0002()B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0006\u0010\"\u001a\u00020#J\u0010\u0010$\u001a\u00020#2\u0006\u0010\u0002\u001a\u00020\u0005H\u0002J\u0010\u0010$\u001a\u00020#2\u0006\u0010\u0002\u001a\u00020\u0003H\u0002J\u0010\u0010%\u001a\u00020#2\u0006\u0010\u0002\u001a\u00020\u0005H\u0002J\u0010\u0010%\u001a\u00020#2\u0006\u0010\u0002\u001a\u00020\u0003H\u0002J\u0010\u0010&\u001a\u00020#2\u0006\u0010\u0002\u001a\u00020\u0005H\u0002J\u0010\u0010&\u001a\u00020#2\u0006\u0010\u0002\u001a\u00020\u0003H\u0002J\u0010\u0010'\u001a\u00020#2\u0006\u0010\u0002\u001a\u00020\u0005H\u0002J\u0010\u0010'\u001a\u00020#2\u0006\u0010\u0002\u001a\u00020\u0003H\u0002R:\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u0001\u0018\u00010\b2\u0014\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u0001\u0018\u00010\b@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\r\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b\r\u0010\u000fR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\"\u0010\u0017\u001a\u0004\u0018\u00010\u00162\b\u0010\u0007\u001a\u0004\u0018\u00010\u0016@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\"\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\b\u0010\u0007\u001a\u0004\u0018\u00010\u001a@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u001e\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u0007\u001a\u00020\u001e@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b \u0010!¨\u0006*"}, d2 = {"Lcom/slzhibo/library/ui/view/widget/svga/entities/SVGAVideoShapeEntity;", "", "obj", "Lorg/json/JSONObject;", "(Lorg/json/JSONObject;)V", "Lcom/slzhibo/library/ui/view/widget/svga/proto/ShapeEntity;", "(Lcom/slzhibo/library/ui/view/widget/svga/proto/ShapeEntity;)V", "<set-?>", "", "", "args", "getArgs", "()Ljava/util/Map;", "isKeep", "", "()Z", "shapePath", "Landroid/graphics/Path;", "getShapePath", "()Landroid/graphics/Path;", "setShapePath", "(Landroid/graphics/Path;)V", "Lcom/slzhibo/library/ui/view/widget/svga/entities/SVGAVideoShapeEntity$Styles;", "styles", "getStyles", "()Lcom/slzhibo/library/ui/view/widget/svga/entities/SVGAVideoShapeEntity$Styles;", "Landroid/graphics/Matrix;", "transform", "getTransform", "()Landroid/graphics/Matrix;", "Lcom/slzhibo/library/ui/view/widget/svga/entities/SVGAVideoShapeEntity$Type;", "type", "getType", "()Lcom/slzhibo/library/ui/view/widget/svga/entities/SVGAVideoShapeEntity$Type;", "buildPath", "", "parseArgs", "parseStyles", "parseTransform", "parseType", "Styles", "Type", "TomatoLiveLibrary_zmRelease"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes11.dex */
public final class SVGAVideoShapeEntity {
    @Nullable
    private Map<String, ? extends Object> args;
    @Nullable
    private Path shapePath;
    @Nullable
    private Styles styles;
    @Nullable
    private Matrix transform;
    @NotNull
    private Type type = Type.shape;

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/slzhibo/library/ui/view/widget/svga/entities/SVGAVideoShapeEntity$Type;", "", "(Ljava/lang/String;I)V", "shape", "rect", "ellipse", Const.Config.CASES_KEEP, "TomatoLiveLibrary_zmRelease"}, k = 1, mv = {1, 4, 0})
    /* loaded from: classes11.dex */
    public enum Type {
        shape,
        rect,
        ellipse,
        keep
    }

    @Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 4, 0})
    /* loaded from: classes11.dex */
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0 = new int[ShapeEntity.ShapeType.values().length];
        public static final /* synthetic */ int[] $EnumSwitchMapping$1 = new int[ShapeEntity.ShapeStyle.LineCap.values().length];
        public static final /* synthetic */ int[] $EnumSwitchMapping$2 = new int[ShapeEntity.ShapeStyle.LineJoin.values().length];

        static {
            $EnumSwitchMapping$0[ShapeEntity.ShapeType.SHAPE.ordinal()] = 1;
            $EnumSwitchMapping$0[ShapeEntity.ShapeType.RECT.ordinal()] = 2;
            $EnumSwitchMapping$0[ShapeEntity.ShapeType.ELLIPSE.ordinal()] = 3;
            $EnumSwitchMapping$0[ShapeEntity.ShapeType.KEEP.ordinal()] = 4;
            $EnumSwitchMapping$1[ShapeEntity.ShapeStyle.LineCap.LineCap_BUTT.ordinal()] = 1;
            $EnumSwitchMapping$1[ShapeEntity.ShapeStyle.LineCap.LineCap_ROUND.ordinal()] = 2;
            $EnumSwitchMapping$1[ShapeEntity.ShapeStyle.LineCap.LineCap_SQUARE.ordinal()] = 3;
            $EnumSwitchMapping$2[ShapeEntity.ShapeStyle.LineJoin.LineJoin_BEVEL.ordinal()] = 1;
            $EnumSwitchMapping$2[ShapeEntity.ShapeStyle.LineJoin.LineJoin_MITER.ordinal()] = 2;
            $EnumSwitchMapping$2[ShapeEntity.ShapeStyle.LineJoin.LineJoin_ROUND.ordinal()] = 3;
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0014\n\u0002\b\u000e\n\u0002\u0010\u0007\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R$\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0004@@X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR$\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\n@@X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR$\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0003\u001a\u00020\u0010@@X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R$\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\n@@X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\r\"\u0004\b\u0018\u0010\u000fR$\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0004@@X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0007\"\u0004\b\u001b\u0010\tR$\u0010\u001c\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0004@@X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0007\"\u0004\b\u001e\u0010\tR$\u0010 \u001a\u00020\u001f2\u0006\u0010\u0003\u001a\u00020\u001f@@X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$¨\u0006%"}, d2 = {"Lcom/slzhibo/library/ui/view/widget/svga/entities/SVGAVideoShapeEntity$Styles;", "", "()V", "<set-?>", "", "fill", "getFill", "()I", "setFill$TomatoLiveLibrary_zmRelease", "(I)V", "", "lineCap", "getLineCap", "()Ljava/lang/String;", "setLineCap$TomatoLiveLibrary_zmRelease", "(Ljava/lang/String;)V", "", "lineDash", "getLineDash", "()[F", "setLineDash$TomatoLiveLibrary_zmRelease", "([F)V", "lineJoin", "getLineJoin", "setLineJoin$TomatoLiveLibrary_zmRelease", "miterLimit", "getMiterLimit", "setMiterLimit$TomatoLiveLibrary_zmRelease", "stroke", "getStroke", "setStroke$TomatoLiveLibrary_zmRelease", "", "strokeWidth", "getStrokeWidth", "()F", "setStrokeWidth$TomatoLiveLibrary_zmRelease", "(F)V", "TomatoLiveLibrary_zmRelease"}, k = 1, mv = {1, 4, 0})
    /* loaded from: classes11.dex */
    public static final class Styles {
        private int fill;
        private int miterLimit;
        private int stroke;
        private float strokeWidth;
        @NotNull
        private String lineCap = "butt";
        @NotNull
        private String lineJoin = "miter";
        @NotNull
        private float[] lineDash = new float[0];

        public final int getFill() {
            return this.fill;
        }

        public final void setFill$TomatoLiveLibrary_zmRelease(int i) {
            this.fill = i;
        }

        public final int getStroke() {
            return this.stroke;
        }

        public final void setStroke$TomatoLiveLibrary_zmRelease(int i) {
            this.stroke = i;
        }

        public final float getStrokeWidth() {
            return this.strokeWidth;
        }

        public final void setStrokeWidth$TomatoLiveLibrary_zmRelease(float f) {
            this.strokeWidth = f;
        }

        @NotNull
        public final String getLineCap() {
            return this.lineCap;
        }

        public final void setLineCap$TomatoLiveLibrary_zmRelease(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.lineCap = str;
        }

        @NotNull
        public final String getLineJoin() {
            return this.lineJoin;
        }

        public final void setLineJoin$TomatoLiveLibrary_zmRelease(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.lineJoin = str;
        }

        public final int getMiterLimit() {
            return this.miterLimit;
        }

        public final void setMiterLimit$TomatoLiveLibrary_zmRelease(int i) {
            this.miterLimit = i;
        }

        @NotNull
        public final float[] getLineDash() {
            return this.lineDash;
        }

        public final void setLineDash$TomatoLiveLibrary_zmRelease(@NotNull float[] fArr) {
            Intrinsics.checkNotNullParameter(fArr, "<set-?>");
            this.lineDash = fArr;
        }
    }

    @NotNull
    public final Type getType() {
        return this.type;
    }

    @Nullable
    public final Map<String, Object> getArgs() {
        return this.args;
    }

    @Nullable
    public final Styles getStyles() {
        return this.styles;
    }

    @Nullable
    public final Matrix getTransform() {
        return this.transform;
    }

    public SVGAVideoShapeEntity(@NotNull JSONObject obj) {
        Intrinsics.checkNotNullParameter(obj, "obj");
        parseType(obj);
        parseArgs(obj);
        parseStyles(obj);
        parseTransform(obj);
    }

    public SVGAVideoShapeEntity(@NotNull ShapeEntity obj) {
        Intrinsics.checkNotNullParameter(obj, "obj");
        parseType(obj);
        parseArgs(obj);
        parseStyles(obj);
        parseTransform(obj);
    }

    public final boolean isKeep() {
        return this.type == Type.keep;
    }

    @Nullable
    public final Path getShapePath() {
        return this.shapePath;
    }

    public final void setShapePath(@Nullable Path path) {
        this.shapePath = path;
    }

    private final void parseType(JSONObject jSONObject) {
        boolean equals;
        boolean equals2;
        boolean equals3;
        boolean equals4;
        String optString = jSONObject.optString("type");
        equals = StringsKt__StringsJVMKt.equals(optString, "shape", true);
        if (equals) {
            this.type = Type.shape;
            return;
        }
        equals2 = StringsKt__StringsJVMKt.equals(optString, "rect", true);
        if (equals2) {
            this.type = Type.rect;
            return;
        }
        equals3 = StringsKt__StringsJVMKt.equals(optString, "ellipse", true);
        if (equals3) {
            this.type = Type.ellipse;
            return;
        }
        equals4 = StringsKt__StringsJVMKt.equals(optString, Const.Config.CASES_KEEP, true);
        if (equals4) {
            this.type = Type.keep;
        }
    }

    private final void parseType(ShapeEntity shapeEntity) {
        Type type;
        ShapeEntity.ShapeType shapeType = shapeEntity.type;
        if (shapeType != null) {
            int i = WhenMappings.$EnumSwitchMapping$0[shapeType.ordinal()];
            if (i == 1) {
                type = Type.shape;
            } else if (i == 2) {
                type = Type.rect;
            } else if (i == 3) {
                type = Type.ellipse;
            } else if (i == 4) {
                type = Type.keep;
            } else {
                throw new NoWhenBranchMatchedException();
            }
            this.type = type;
        }
    }

    private final void parseArgs(JSONObject jSONObject) {
        HashMap hashMap = new HashMap();
        JSONObject optJSONObject = jSONObject.optJSONObject("args");
        if (optJSONObject != null) {
            Iterator<String> keys = optJSONObject.keys();
            Intrinsics.checkNotNullExpressionValue(keys, "values.keys()");
            while (keys.hasNext()) {
                String next = keys.next();
                hashMap.put(next, optJSONObject.get(next));
            }
            this.args = hashMap;
        }
    }

    private final void parseArgs(ShapeEntity shapeEntity) {
        String str;
        HashMap hashMap = new HashMap();
        ShapeEntity.ShapeArgs shapeArgs = shapeEntity.shape;
        if (!(shapeArgs == null || (str = shapeArgs.d) == null)) {
            hashMap.put("d", str);
        }
        ShapeEntity.EllipseArgs ellipseArgs = shapeEntity.ellipse;
        float f = 0.0f;
        if (ellipseArgs != null) {
            Float f2 = ellipseArgs.x;
            hashMap.put("x", Float.valueOf(f2 != null ? f2.floatValue() : 0.0f));
            Float f3 = ellipseArgs.y;
            hashMap.put("y", Float.valueOf(f3 != null ? f3.floatValue() : 0.0f));
            Float f4 = ellipseArgs.radiusX;
            hashMap.put("radiusX", Float.valueOf(f4 != null ? f4.floatValue() : 0.0f));
            Float f5 = ellipseArgs.radiusY;
            hashMap.put("radiusY", Float.valueOf(f5 != null ? f5.floatValue() : 0.0f));
        }
        ShapeEntity.RectArgs rectArgs = shapeEntity.rect;
        if (rectArgs != null) {
            Float f6 = rectArgs.x;
            hashMap.put("x", Float.valueOf(f6 != null ? f6.floatValue() : 0.0f));
            Float f7 = rectArgs.y;
            hashMap.put("y", Float.valueOf(f7 != null ? f7.floatValue() : 0.0f));
            Float f8 = rectArgs.width;
            hashMap.put("width", Float.valueOf(f8 != null ? f8.floatValue() : 0.0f));
            Float f9 = rectArgs.height;
            hashMap.put("height", Float.valueOf(f9 != null ? f9.floatValue() : 0.0f));
            Float f10 = rectArgs.cornerRadius;
            if (f10 != null) {
                f = f10.floatValue();
            }
            hashMap.put("cornerRadius", Float.valueOf(f));
        }
        this.args = hashMap;
    }

    private final void parseStyles(JSONObject jSONObject) {
        JSONObject optJSONObject = jSONObject.optJSONObject("styles");
        if (optJSONObject != null) {
            Styles styles = new Styles();
            JSONArray optJSONArray = optJSONObject.optJSONArray("fill");
            if (optJSONArray != null && optJSONArray.length() == 4) {
                double optDouble = optJSONArray.optDouble(3);
                double d = 255;
                Double.isNaN(d);
                double optDouble2 = optJSONArray.optDouble(0);
                Double.isNaN(d);
                int i = (int) (optDouble2 * d);
                double optDouble3 = optJSONArray.optDouble(1);
                Double.isNaN(d);
                double optDouble4 = optJSONArray.optDouble(2);
                Double.isNaN(d);
                styles.setFill$TomatoLiveLibrary_zmRelease(Color.argb((int) (optDouble * d), i, (int) (optDouble3 * d), (int) (optDouble4 * d)));
            }
            JSONArray optJSONArray2 = optJSONObject.optJSONArray("stroke");
            if (optJSONArray2 != null && optJSONArray2.length() == 4) {
                double optDouble5 = optJSONArray2.optDouble(3);
                double d2 = 255;
                Double.isNaN(d2);
                int i2 = (int) (optDouble5 * d2);
                double optDouble6 = optJSONArray2.optDouble(0);
                Double.isNaN(d2);
                double optDouble7 = optJSONArray2.optDouble(1);
                Double.isNaN(d2);
                double optDouble8 = optJSONArray2.optDouble(2);
                Double.isNaN(d2);
                styles.setStroke$TomatoLiveLibrary_zmRelease(Color.argb(i2, (int) (optDouble6 * d2), (int) (optDouble7 * d2), (int) (optDouble8 * d2)));
            }
            styles.setStrokeWidth$TomatoLiveLibrary_zmRelease((float) optJSONObject.optDouble("strokeWidth", 0.0d));
            String optString = optJSONObject.optString("lineCap", "butt");
            Intrinsics.checkNotNullExpressionValue(optString, "it.optString(\"lineCap\", \"butt\")");
            styles.setLineCap$TomatoLiveLibrary_zmRelease(optString);
            String optString2 = optJSONObject.optString("lineJoin", "miter");
            Intrinsics.checkNotNullExpressionValue(optString2, "it.optString(\"lineJoin\", \"miter\")");
            styles.setLineJoin$TomatoLiveLibrary_zmRelease(optString2);
            styles.setMiterLimit$TomatoLiveLibrary_zmRelease(optJSONObject.optInt("miterLimit", 0));
            JSONArray optJSONArray3 = optJSONObject.optJSONArray("lineDash");
            if (optJSONArray3 != null) {
                styles.setLineDash$TomatoLiveLibrary_zmRelease(new float[optJSONArray3.length()]);
                int length = optJSONArray3.length();
                for (int i3 = 0; i3 < length; i3++) {
                    styles.getLineDash()[i3] = (float) optJSONArray3.optDouble(i3, 0.0d);
                }
            }
            this.styles = styles;
        }
    }

    private final void parseStyles(ShapeEntity shapeEntity) {
        ShapeEntity.ShapeStyle shapeStyle = shapeEntity.styles;
        if (shapeStyle != null) {
            Styles styles = new Styles();
            ShapeEntity.ShapeStyle.RGBAColor rGBAColor = shapeStyle.fill;
            float f = 0.0f;
            if (rGBAColor != null) {
                Float f2 = rGBAColor.a;
                float f3 = 255;
                int floatValue = (int) ((f2 != null ? f2.floatValue() : 0.0f) * f3);
                Float f4 = rGBAColor.r;
                int floatValue2 = (int) ((f4 != null ? f4.floatValue() : 0.0f) * f3);
                Float f5 = rGBAColor.g;
                int floatValue3 = (int) ((f5 != null ? f5.floatValue() : 0.0f) * f3);
                Float f6 = rGBAColor.b;
                styles.setFill$TomatoLiveLibrary_zmRelease(Color.argb(floatValue, floatValue2, floatValue3, (int) ((f6 != null ? f6.floatValue() : 0.0f) * f3)));
            }
            ShapeEntity.ShapeStyle.RGBAColor rGBAColor2 = shapeStyle.stroke;
            if (rGBAColor2 != null) {
                Float f7 = rGBAColor2.a;
                float f8 = 255;
                int floatValue4 = (int) ((f7 != null ? f7.floatValue() : 0.0f) * f8);
                Float f9 = rGBAColor2.r;
                int floatValue5 = (int) ((f9 != null ? f9.floatValue() : 0.0f) * f8);
                Float f10 = rGBAColor2.g;
                int floatValue6 = (int) ((f10 != null ? f10.floatValue() : 0.0f) * f8);
                Float f11 = rGBAColor2.b;
                styles.setStroke$TomatoLiveLibrary_zmRelease(Color.argb(floatValue4, floatValue5, floatValue6, (int) ((f11 != null ? f11.floatValue() : 0.0f) * f8)));
            }
            Float f12 = shapeStyle.strokeWidth;
            styles.setStrokeWidth$TomatoLiveLibrary_zmRelease(f12 != null ? f12.floatValue() : 0.0f);
            ShapeEntity.ShapeStyle.LineCap lineCap = shapeStyle.lineCap;
            if (lineCap != null) {
                int i = WhenMappings.$EnumSwitchMapping$1[lineCap.ordinal()];
                if (i == 1) {
                    styles.setLineCap$TomatoLiveLibrary_zmRelease("butt");
                } else if (i == 2) {
                    styles.setLineCap$TomatoLiveLibrary_zmRelease("round");
                } else if (i == 3) {
                    styles.setLineCap$TomatoLiveLibrary_zmRelease("square");
                }
            }
            ShapeEntity.ShapeStyle.LineJoin lineJoin = shapeStyle.lineJoin;
            if (lineJoin != null) {
                int i2 = WhenMappings.$EnumSwitchMapping$2[lineJoin.ordinal()];
                if (i2 == 1) {
                    styles.setLineJoin$TomatoLiveLibrary_zmRelease("bevel");
                } else if (i2 == 2) {
                    styles.setLineJoin$TomatoLiveLibrary_zmRelease("miter");
                } else if (i2 == 3) {
                    styles.setLineJoin$TomatoLiveLibrary_zmRelease("round");
                }
            }
            Float f13 = shapeStyle.miterLimit;
            if (f13 != null) {
                f = f13.floatValue();
            }
            styles.setMiterLimit$TomatoLiveLibrary_zmRelease((int) f);
            styles.setLineDash$TomatoLiveLibrary_zmRelease(new float[3]);
            Float f14 = shapeStyle.lineDashI;
            if (f14 != null) {
                styles.getLineDash()[0] = f14.floatValue();
            }
            Float f15 = shapeStyle.lineDashII;
            if (f15 != null) {
                styles.getLineDash()[1] = f15.floatValue();
            }
            Float f16 = shapeStyle.lineDashIII;
            if (f16 != null) {
                styles.getLineDash()[2] = f16.floatValue();
            }
            this.styles = styles;
        }
    }

    private final void parseTransform(JSONObject jSONObject) {
        JSONObject optJSONObject = jSONObject.optJSONObject("transform");
        if (optJSONObject != null) {
            Matrix matrix = new Matrix();
            double optDouble = optJSONObject.optDouble("a", 1.0d);
            double optDouble2 = optJSONObject.optDouble("b", 0.0d);
            float f = (float) 0.0d;
            matrix.setValues(new float[]{(float) optDouble, (float) optJSONObject.optDouble("c", 0.0d), (float) optJSONObject.optDouble("tx", 0.0d), (float) optDouble2, (float) optJSONObject.optDouble("d", 1.0d), (float) optJSONObject.optDouble(a.g, 0.0d), f, f, (float) 1.0d});
            this.transform = matrix;
        }
    }

    private final void parseTransform(ShapeEntity shapeEntity) {
        Transform transform = shapeEntity.transform;
        if (transform != null) {
            Matrix matrix = new Matrix();
            float[] fArr = new float[9];
            Float f = transform.a;
            float floatValue = f != null ? f.floatValue() : 1.0f;
            Float f2 = transform.b;
            float floatValue2 = f2 != null ? f2.floatValue() : 0.0f;
            Float f3 = transform.c;
            float floatValue3 = f3 != null ? f3.floatValue() : 0.0f;
            Float f4 = transform.d;
            float floatValue4 = f4 != null ? f4.floatValue() : 1.0f;
            Float f5 = transform.tx;
            float floatValue5 = f5 != null ? f5.floatValue() : 0.0f;
            Float f6 = transform.ty;
            float floatValue6 = f6 != null ? f6.floatValue() : 0.0f;
            fArr[0] = floatValue;
            fArr[1] = floatValue3;
            fArr[2] = floatValue5;
            fArr[3] = floatValue2;
            fArr[4] = floatValue4;
            fArr[5] = floatValue6;
            fArr[6] = 0.0f;
            fArr[7] = 0.0f;
            fArr[8] = 1.0f;
            matrix.setValues(fArr);
            this.transform = matrix;
        }
    }

    public final void buildPath() {
        if (this.shapePath == null) {
            SVGAVideoShapeEntityKt.getSharedPath().reset();
            Type type = this.type;
            Object obj = null;
            if (type == Type.shape) {
                Map<String, ? extends Object> map = this.args;
                Object obj2 = map != null ? map.get("d") : null;
                if (!(obj2 instanceof String)) {
                    obj2 = null;
                }
                String str = (String) obj2;
                if (str != null) {
                    new SVGAPathEntity(str).buildPath(SVGAVideoShapeEntityKt.getSharedPath());
                }
            } else if (type == Type.ellipse) {
                Map<String, ? extends Object> map2 = this.args;
                Object obj3 = map2 != null ? map2.get("x") : null;
                if (!(obj3 instanceof Number)) {
                    obj3 = null;
                }
                Number number = (Number) obj3;
                if (number != null) {
                    Map<String, ? extends Object> map3 = this.args;
                    Object obj4 = map3 != null ? map3.get("y") : null;
                    if (!(obj4 instanceof Number)) {
                        obj4 = null;
                    }
                    Number number2 = (Number) obj4;
                    if (number2 != null) {
                        Map<String, ? extends Object> map4 = this.args;
                        Object obj5 = map4 != null ? map4.get("radiusX") : null;
                        if (!(obj5 instanceof Number)) {
                            obj5 = null;
                        }
                        Number number3 = (Number) obj5;
                        if (number3 != null) {
                            Map<String, ? extends Object> map5 = this.args;
                            Object obj6 = map5 != null ? map5.get("radiusY") : null;
                            if (obj6 instanceof Number) {
                                obj = obj6;
                            }
                            Number number4 = (Number) obj;
                            if (number4 != null) {
                                float floatValue = number.floatValue();
                                float floatValue2 = number2.floatValue();
                                float floatValue3 = number3.floatValue();
                                float floatValue4 = number4.floatValue();
                                SVGAVideoShapeEntityKt.getSharedPath().addOval(new RectF(floatValue - floatValue3, floatValue2 - floatValue4, floatValue + floatValue3, floatValue2 + floatValue4), Path.Direction.CW);
                            } else {
                                return;
                            }
                        } else {
                            return;
                        }
                    } else {
                        return;
                    }
                } else {
                    return;
                }
            } else if (type == Type.rect) {
                Map<String, ? extends Object> map6 = this.args;
                Object obj7 = map6 != null ? map6.get("x") : null;
                if (!(obj7 instanceof Number)) {
                    obj7 = null;
                }
                Number number5 = (Number) obj7;
                if (number5 != null) {
                    Map<String, ? extends Object> map7 = this.args;
                    Object obj8 = map7 != null ? map7.get("y") : null;
                    if (!(obj8 instanceof Number)) {
                        obj8 = null;
                    }
                    Number number6 = (Number) obj8;
                    if (number6 != null) {
                        Map<String, ? extends Object> map8 = this.args;
                        Object obj9 = map8 != null ? map8.get("width") : null;
                        if (!(obj9 instanceof Number)) {
                            obj9 = null;
                        }
                        Number number7 = (Number) obj9;
                        if (number7 != null) {
                            Map<String, ? extends Object> map9 = this.args;
                            Object obj10 = map9 != null ? map9.get("height") : null;
                            if (!(obj10 instanceof Number)) {
                                obj10 = null;
                            }
                            Number number8 = (Number) obj10;
                            if (number8 != null) {
                                Map<String, ? extends Object> map10 = this.args;
                                Object obj11 = map10 != null ? map10.get("cornerRadius") : null;
                                if (obj11 instanceof Number) {
                                    obj = obj11;
                                }
                                Number number9 = (Number) obj;
                                if (number9 != null) {
                                    float floatValue5 = number5.floatValue();
                                    float floatValue6 = number6.floatValue();
                                    float floatValue7 = number7.floatValue();
                                    float floatValue8 = number8.floatValue();
                                    float floatValue9 = number9.floatValue();
                                    SVGAVideoShapeEntityKt.getSharedPath().addRoundRect(new RectF(floatValue5, floatValue6, floatValue7 + floatValue5, floatValue8 + floatValue6), floatValue9, floatValue9, Path.Direction.CW);
                                } else {
                                    return;
                                }
                            } else {
                                return;
                            }
                        } else {
                            return;
                        }
                    } else {
                        return;
                    }
                } else {
                    return;
                }
            }
            this.shapePath = new Path();
            Path path = this.shapePath;
            if (path != null) {
                path.set(SVGAVideoShapeEntityKt.getSharedPath());
            }
        }
    }
}
