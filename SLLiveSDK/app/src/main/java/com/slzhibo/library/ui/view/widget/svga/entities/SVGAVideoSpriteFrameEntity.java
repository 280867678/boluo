package com.slzhibo.library.ui.view.widget.svga.entities;

import android.graphics.Matrix;
import com.slzhibo.library.ui.view.widget.svga.proto.FrameEntity;
import com.slzhibo.library.ui.view.widget.svga.proto.Layout;
import com.slzhibo.library.ui.view.widget.svga.proto.ShapeEntity;
import com.slzhibo.library.ui.view.widget.svga.proto.Transform;
import com.slzhibo.library.ui.view.widget.svga.utils.SVGARect;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: SVGAVideoSpriteFrameEntity.kt */
public final class SVGAVideoSpriteFrameEntity {
    private final double alpha;
    private SVGARect layout = new SVGARect(0.0d, 0.0d, 0.0d, 0.0d);
    private SVGAPathEntity maskPath;
    private List<SVGAVideoShapeEntity> shapes = CollectionsKt__CollectionsKt.emptyList();
    private final Matrix transform = new Matrix();

    public final double getAlpha() {
        return this.alpha;
    }

    public final SVGARect getLayout() {
        return this.layout;
    }

    public final Matrix getTransform() {
        return this.transform;
    }

    public final SVGAPathEntity getMaskPath() {
        return this.maskPath;
    }

    public final List<SVGAVideoShapeEntity> getShapes() {
        return this.shapes;
    }

    public final void setShapes(List<SVGAVideoShapeEntity> list) {
        Intrinsics.checkParameterIsNotNull(list, "<set-?>");
        this.shapes = list;
    }

    public SVGAVideoSpriteFrameEntity(JSONObject jSONObject) {
        boolean z;
        int i;
        Intrinsics.checkParameterIsNotNull(jSONObject, "obj");
        this.alpha = jSONObject.optDouble("alpha", 0.0d);
        JSONObject optJSONObject = jSONObject.optJSONObject("layout");
        if (optJSONObject != null) {
            this.layout = new SVGARect(optJSONObject.optDouble("x", 0.0d), optJSONObject.optDouble("y", 0.0d), optJSONObject.optDouble("width", 0.0d), optJSONObject.optDouble("height", 0.0d));
        }
        JSONObject optJSONObject2 = jSONObject.optJSONObject("transform");
        if (optJSONObject2 != null) {
            double optDouble = optJSONObject2.optDouble("a", 1.0d);
            double optDouble2 = optJSONObject2.optDouble("b", 0.0d);
            i = 0;
            z = true;
            float f = (float) 0.0d;
            this.transform.setValues(new float[]{(float) optDouble, (float) optJSONObject2.optDouble("c", 0.0d), (float) optJSONObject2.optDouble("tx", 0.0d), (float) optDouble2, (float) optJSONObject2.optDouble("d", 1.0d), (float) optJSONObject2.optDouble("ty", 0.0d), f, f, (float) 1.0d});
        } else {
            i = 0;
            z = true;
        }
        String optString = jSONObject.optString("clipPath");
        if (optString != null) {
            if (optString.length() > 0 && z) {
                this.maskPath = new SVGAPathEntity(optString);
            }
        }
        JSONArray optJSONArray = jSONObject.optJSONArray("shapes");
        if (optJSONArray != null) {
            ArrayList arrayList = new ArrayList();
            int length = optJSONArray.length();
            while (i < length) {
                JSONObject optJSONObject3 = optJSONArray.optJSONObject(i);
                if (optJSONObject3 != null) {
                    arrayList.add(new SVGAVideoShapeEntity(optJSONObject3));
                }
                i++;
            }
            this.shapes = CollectionsKt___CollectionsKt.toList(arrayList);
        }
    }

    public SVGAVideoSpriteFrameEntity(FrameEntity frameEntity) {
        Intrinsics.checkParameterIsNotNull(frameEntity, "obj");
        Float f = frameEntity.alpha;
        this.alpha = (double) (f != null ? f.floatValue() : 0.0f);
        Layout layout2 = frameEntity.layout;
        if (layout2 != null) {
            Float f2 = layout2.x;
            double floatValue = (double) (f2 != null ? f2.floatValue() : 0.0f);
            Float f3 = layout2.y;
            double floatValue2 = (double) (f3 != null ? f3.floatValue() : 0.0f);
            Float f4 = layout2.width;
            double floatValue3 = (double) (f4 != null ? f4.floatValue() : 0.0f);
            Float f5 = layout2.height;
            this.layout = new SVGARect(floatValue, floatValue2, floatValue3, (double) (f5 != null ? f5.floatValue() : 0.0f));
        }
        Transform transform2 = frameEntity.transform;
        boolean z = true;
        if (transform2 != null) {
            float[] fArr = new float[9];
            Float f6 = transform2.f659a;
            float floatValue4 = f6 != null ? f6.floatValue() : 1.0f;
            Float f7 = transform2.f660b;
            float floatValue5 = f7 != null ? f7.floatValue() : 0.0f;
            Float f8 = transform2.c;
            float floatValue6 = f8 != null ? f8.floatValue() : 0.0f;
            Float f9 = transform2.d;
            float floatValue7 = f9 != null ? f9.floatValue() : 1.0f;
            Float f10 = transform2.tx;
            float floatValue8 = f10 != null ? f10.floatValue() : 0.0f;
            Float f11 = transform2.ty;
            float floatValue9 = f11 != null ? f11.floatValue() : 0.0f;
            fArr[0] = floatValue4;
            fArr[1] = floatValue6;
            fArr[2] = floatValue8;
            fArr[3] = floatValue5;
            fArr[4] = floatValue7;
            fArr[5] = floatValue9;
            fArr[6] = 0.0f;
            fArr[7] = 0.0f;
            fArr[8] = 1.0f;
            this.transform.setValues(fArr);
        }
        String str = frameEntity.clipPath;
        if (str != null) {
            str = !(str.length() > 0 && z) ? null : str;
            if (str != null) {
                this.maskPath = new SVGAPathEntity(str);
            }
        }
        List<ShapeEntity> list = frameEntity.shapes;
        Intrinsics.checkExpressionValueIsNotNull(list, "obj.shapes");
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        for (T t : list) {
            Intrinsics.checkExpressionValueIsNotNull(t, "it");
            arrayList.add(new SVGAVideoShapeEntity((ShapeEntity) t));
        }
        this.shapes = arrayList;
    }
}
