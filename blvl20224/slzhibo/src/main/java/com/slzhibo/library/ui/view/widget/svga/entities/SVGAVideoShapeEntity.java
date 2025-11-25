package com.slzhibo.library.ui.view.widget.svga.entities;

import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import android.support.v4.graphics.drawable.IconCompat;
import com.slzhibo.library.ui.view.widget.svga.proto.ShapeEntity;
import com.slzhibo.library.ui.view.widget.svga.proto.Transform;
import com.slzhibo.library.utils.litepal.util.Const;
import e.e.a.a.d.c.b;
import e.t.a.h.f.k.b0.i.e;
import g.i.b.d;
import g.m.k;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: SVGAVideoShapeEntity.kt */
/* loaded from: classes2.dex */
public final class SVGAVideoShapeEntity {

    /* renamed from: a  reason: collision with root package name */
    public Type f5639a = Type.shape;

    /* renamed from: b  reason: collision with root package name */
    public Map<String, ? extends Object> f5640b;

    /* renamed from: c  reason: collision with root package name */
    public a f5641c;

    /* renamed from: d  reason: collision with root package name */
    public Matrix f5642d;

    /* renamed from: e  reason: collision with root package name */
    public Path f5643e;

    /* compiled from: SVGAVideoShapeEntity.kt */
    /* loaded from: classes2.dex */
    public enum Type {
        shape,
        rect,
        ellipse,
        keep
    }

    /* compiled from: SVGAVideoShapeEntity.kt */
    /* loaded from: classes2.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public int f5644a;

        /* renamed from: b  reason: collision with root package name */
        public int f5645b;

        /* renamed from: c  reason: collision with root package name */
        public float f5646c;

        /* renamed from: f  reason: collision with root package name */
        public int f5649f;

        /* renamed from: d  reason: collision with root package name */
        public String f5647d = "butt";

        /* renamed from: e  reason: collision with root package name */
        public String f5648e = "miter";

        /* renamed from: g  reason: collision with root package name */
        public float[] f5650g = new float[0];

        public final int a() {
            return this.f5644a;
        }

        public final String b() {
            return this.f5647d;
        }

        public final void c(int i2) {
            this.f5645b = i2;
        }

        public final String d() {
            return this.f5648e;
        }

        public final int e() {
            return this.f5649f;
        }

        public final int f() {
            return this.f5645b;
        }

        public final float g() {
            return this.f5646c;
        }

        public final void a(int i2) {
            this.f5644a = i2;
        }

        public final void b(String str) {
            d.b(str, "<set-?>");
            this.f5648e = str;
        }

        public final float[] c() {
            return this.f5650g;
        }

        public final void a(float f2) {
            this.f5646c = f2;
        }

        public final void b(int i2) {
            this.f5649f = i2;
        }

        public final void a(String str) {
            d.b(str, "<set-?>");
            this.f5647d = str;
        }

        public final void a(float[] fArr) {
            d.b(fArr, "<set-?>");
            this.f5650g = fArr;
        }
    }

    public SVGAVideoShapeEntity(JSONObject jSONObject) {
        d.b(jSONObject, IconCompat.EXTRA_OBJ);
        d(jSONObject);
        a(jSONObject);
        b(jSONObject);
        c(jSONObject);
    }

    public final void a(JSONObject jSONObject) {
        HashMap hashMap = new HashMap();
        JSONObject optJSONObject = jSONObject.optJSONObject("args");
        if (optJSONObject != null) {
            Iterator<String> keys = optJSONObject.keys();
            d.a((Object) keys, "values.keys()");
            while (keys.hasNext()) {
                String next = keys.next();
                Object obj = optJSONObject.get(next);
                if (obj != null) {
                    hashMap.put(next, obj);
                }
            }
            this.f5640b = hashMap;
        }
    }

    public final Path b() {
        return this.f5643e;
    }

    public final a c() {
        return this.f5641c;
    }

    public final Matrix d() {
        return this.f5642d;
    }

    public final boolean e() {
        return this.f5639a == Type.keep;
    }

    public final void b(JSONObject jSONObject) {
        JSONObject optJSONObject = jSONObject.optJSONObject("styles");
        if (optJSONObject != null) {
            a aVar = new a();
            JSONArray optJSONArray = optJSONObject.optJSONArray("fill");
            if (optJSONArray != null && optJSONArray.length() == 4) {
                double optDouble = optJSONArray.optDouble(3);
                double d2 = 255;
                Double.isNaN(d2);
                double optDouble2 = optJSONArray.optDouble(0);
                Double.isNaN(d2);
                int i2 = (int) (optDouble2 * d2);
                double optDouble3 = optJSONArray.optDouble(1);
                Double.isNaN(d2);
                double optDouble4 = optJSONArray.optDouble(2);
                Double.isNaN(d2);
                aVar.a(Color.argb((int) (optDouble * d2), i2, (int) (optDouble3 * d2), (int) (optDouble4 * d2)));
            }
            JSONArray optJSONArray2 = optJSONObject.optJSONArray("stroke");
            if (optJSONArray2 != null && optJSONArray2.length() == 4) {
                double optDouble5 = optJSONArray2.optDouble(3);
                double d3 = 255;
                Double.isNaN(d3);
                int i3 = (int) (optDouble5 * d3);
                double optDouble6 = optJSONArray2.optDouble(0);
                Double.isNaN(d3);
                double optDouble7 = optJSONArray2.optDouble(1);
                Double.isNaN(d3);
                double optDouble8 = optJSONArray2.optDouble(2);
                Double.isNaN(d3);
                aVar.c(Color.argb(i3, (int) (optDouble6 * d3), (int) (optDouble7 * d3), (int) (optDouble8 * d3)));
            }
            aVar.a((float) optJSONObject.optDouble("strokeWidth", 0.0d));
            String optString = optJSONObject.optString("lineCap", "butt");
            d.a((Object) optString, "it.optString(\"lineCap\", \"butt\")");
            aVar.a(optString);
            String optString2 = optJSONObject.optString("lineJoin", "miter");
            d.a((Object) optString2, "it.optString(\"lineJoin\", \"miter\")");
            aVar.b(optString2);
            aVar.b(optJSONObject.optInt("miterLimit", 0));
            JSONArray optJSONArray3 = optJSONObject.optJSONArray("lineDash");
            if (optJSONArray3 != null) {
                aVar.a(new float[optJSONArray3.length()]);
                int length = optJSONArray3.length();
                for (int i4 = 0; i4 < length; i4++) {
                    aVar.c()[i4] = (float) optJSONArray3.optDouble(i4, 0.0d);
                }
            }
            this.f5641c = aVar;
        }
    }

    public final void c(JSONObject jSONObject) {
        JSONObject optJSONObject = jSONObject.optJSONObject("transform");
        if (optJSONObject != null) {
            Matrix matrix = new Matrix();
            double optDouble = optJSONObject.optDouble("a", 1.0d);
            double optDouble2 = optJSONObject.optDouble(b.n, 0.0d);
            float f2 = (float) 0.0d;
            matrix.setValues(new float[]{(float) optDouble, (float) optJSONObject.optDouble("c", 0.0d), (float) optJSONObject.optDouble("tx", 0.0d), (float) optDouble2, (float) optJSONObject.optDouble(e.t.a.h.f.k.w.e.d.d.f13663a, 1.0d), (float) optJSONObject.optDouble("ty", 0.0d), f2, f2, (float) 1.0d});
            this.f5642d = matrix;
        }
    }

    public final void d(JSONObject jSONObject) {
        String optString = jSONObject.optString("type");
        if (optString == null) {
            return;
        }
        if (k.b(optString, "shape", true)) {
            this.f5639a = Type.shape;
        } else if (k.b(optString, "rect", true)) {
            this.f5639a = Type.rect;
        } else if (k.b(optString, "ellipse", true)) {
            this.f5639a = Type.ellipse;
        } else if (k.b(optString, Const.Config.CASES_KEEP, true)) {
            this.f5639a = Type.keep;
        }
    }

    public SVGAVideoShapeEntity(ShapeEntity shapeEntity) {
        d.b(shapeEntity, IconCompat.EXTRA_OBJ);
        d(shapeEntity);
        a(shapeEntity);
        b(shapeEntity);
        c(shapeEntity);
    }

    public final void d(ShapeEntity shapeEntity) {
        Type type;
        ShapeEntity.ShapeType shapeType = shapeEntity.type;
        if (shapeType != null) {
            int i2 = e.t.a.h.f.k.b0.i.d.f13197a[shapeType.ordinal()];
            if (i2 == 1) {
                type = Type.shape;
            } else if (i2 == 2) {
                type = Type.rect;
            } else if (i2 == 3) {
                type = Type.ellipse;
            } else if (i2 == 4) {
                type = Type.keep;
            } else {
                throw new NoWhenBranchMatchedException();
            }
            this.f5639a = type;
        }
    }

    public final void a(ShapeEntity shapeEntity) {
        String str;
        HashMap hashMap = new HashMap();
        ShapeEntity.ShapeArgs shapeArgs = shapeEntity.shape;
        if (!(shapeArgs == null || (str = shapeArgs.f5651d) == null)) {
            hashMap.put(e.t.a.h.f.k.w.e.d.d.f13663a, str);
        }
        ShapeEntity.EllipseArgs ellipseArgs = shapeEntity.ellipse;
        if (ellipseArgs != null) {
            Float f2 = ellipseArgs.x;
            if (f2 == null) {
                f2 = Float.valueOf(0.0f);
            }
            hashMap.put("x", f2);
            Float f3 = ellipseArgs.y;
            if (f3 == null) {
                f3 = Float.valueOf(0.0f);
            }
            hashMap.put("y", f3);
            Float f4 = ellipseArgs.radiusX;
            if (f4 == null) {
                f4 = Float.valueOf(0.0f);
            }
            hashMap.put("radiusX", f4);
            Float f5 = ellipseArgs.radiusY;
            if (f5 == null) {
                f5 = Float.valueOf(0.0f);
            }
            hashMap.put("radiusY", f5);
        }
        ShapeEntity.RectArgs rectArgs = shapeEntity.rect;
        if (rectArgs != null) {
            Float f6 = rectArgs.x;
            if (f6 == null) {
                f6 = Float.valueOf(0.0f);
            }
            hashMap.put("x", f6);
            Float f7 = rectArgs.y;
            if (f7 == null) {
                f7 = Float.valueOf(0.0f);
            }
            hashMap.put("y", f7);
            Float f8 = rectArgs.width;
            if (f8 == null) {
                f8 = Float.valueOf(0.0f);
            }
            hashMap.put("width", f8);
            Float f9 = rectArgs.height;
            if (f9 == null) {
                f9 = Float.valueOf(0.0f);
            }
            hashMap.put("height", f9);
            Float f10 = rectArgs.cornerRadius;
            if (f10 == null) {
                f10 = Float.valueOf(0.0f);
            }
            hashMap.put("cornerRadius", f10);
        }
        this.f5640b = hashMap;
    }

    public final void c(ShapeEntity shapeEntity) {
        Transform transform = shapeEntity.transform;
        if (transform != null) {
            Matrix matrix = new Matrix();
            float[] fArr = new float[9];
            Float f2 = transform.f5659a;
            float floatValue = f2 != null ? f2.floatValue() : 1.0f;
            Float f3 = transform.f5660b;
            float floatValue2 = f3 != null ? f3.floatValue() : 0.0f;
            Float f4 = transform.f5661c;
            float floatValue3 = f4 != null ? f4.floatValue() : 0.0f;
            Float f5 = transform.f5662d;
            float floatValue4 = f5 != null ? f5.floatValue() : 1.0f;
            Float f6 = transform.tx;
            float floatValue5 = f6 != null ? f6.floatValue() : 0.0f;
            Float f7 = transform.ty;
            float floatValue6 = f7 != null ? f7.floatValue() : 0.0f;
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
            this.f5642d = matrix;
        }
    }

    public final void b(ShapeEntity shapeEntity) {
        ShapeEntity.ShapeStyle shapeStyle = shapeEntity.styles;
        if (shapeStyle != null) {
            a aVar = new a();
            ShapeEntity.ShapeStyle.RGBAColor rGBAColor = shapeStyle.fill;
            float f2 = 0.0f;
            if (rGBAColor != null) {
                Float f3 = rGBAColor.f5653a;
                float f4 = 255;
                int floatValue = (int) ((f3 != null ? f3.floatValue() : 0.0f) * f4);
                Float f5 = rGBAColor.r;
                int floatValue2 = (int) ((f5 != null ? f5.floatValue() : 0.0f) * f4);
                Float f6 = rGBAColor.f5655g;
                int floatValue3 = (int) ((f6 != null ? f6.floatValue() : 0.0f) * f4);
                Float f7 = rGBAColor.f5654b;
                aVar.a(Color.argb(floatValue, floatValue2, floatValue3, (int) ((f7 != null ? f7.floatValue() : 0.0f) * f4)));
            }
            ShapeEntity.ShapeStyle.RGBAColor rGBAColor2 = shapeStyle.stroke;
            if (rGBAColor2 != null) {
                Float f8 = rGBAColor2.f5653a;
                float f9 = 255;
                int floatValue4 = (int) ((f8 != null ? f8.floatValue() : 0.0f) * f9);
                Float f10 = rGBAColor2.r;
                int floatValue5 = (int) ((f10 != null ? f10.floatValue() : 0.0f) * f9);
                Float f11 = rGBAColor2.f5655g;
                int floatValue6 = (int) ((f11 != null ? f11.floatValue() : 0.0f) * f9);
                Float f12 = rGBAColor2.f5654b;
                aVar.c(Color.argb(floatValue4, floatValue5, floatValue6, (int) ((f12 != null ? f12.floatValue() : 0.0f) * f9)));
            }
            Float f13 = shapeStyle.strokeWidth;
            aVar.a(f13 != null ? f13.floatValue() : 0.0f);
            ShapeEntity.ShapeStyle.LineCap lineCap = shapeStyle.lineCap;
            if (lineCap != null) {
                int i2 = e.t.a.h.f.k.b0.i.d.f13198b[lineCap.ordinal()];
                if (i2 == 1) {
                    aVar.a("butt");
                } else if (i2 == 2) {
                    aVar.a("round");
                } else if (i2 == 3) {
                    aVar.a("square");
                }
            }
            ShapeEntity.ShapeStyle.LineJoin lineJoin = shapeStyle.lineJoin;
            if (lineJoin != null) {
                int i3 = e.t.a.h.f.k.b0.i.d.f13199c[lineJoin.ordinal()];
                if (i3 == 1) {
                    aVar.b("bevel");
                } else if (i3 == 2) {
                    aVar.b("miter");
                } else if (i3 == 3) {
                    aVar.b("round");
                }
            }
            Float f14 = shapeStyle.miterLimit;
            if (f14 != null) {
                f2 = f14.floatValue();
            }
            aVar.b((int) f2);
            aVar.a(new float[3]);
            Float f15 = shapeStyle.lineDashI;
            if (f15 != null) {
                aVar.c()[0] = f15.floatValue();
            }
            Float f16 = shapeStyle.lineDashII;
            if (f16 != null) {
                aVar.c()[1] = f16.floatValue();
            }
            Float f17 = shapeStyle.lineDashIII;
            if (f17 != null) {
                aVar.c()[2] = f17.floatValue();
            }
            this.f5641c = aVar;
        }
    }

    public final void a() {
        if (this.f5643e == null) {
            e.a().reset();
            Type type = this.f5639a;
            Object obj = null;
            if (type == Type.shape) {
                Map<String, ? extends Object> map = this.f5640b;
                Object obj2 = map != null ? map.get(e.t.a.h.f.k.w.e.d.d.f13663a) : null;
                if (!(obj2 instanceof String)) {
                    obj2 = null;
                }
                String str = (String) obj2;
                if (str != null) {
                    new e.t.a.h.f.k.b0.i.b(str).a(e.a());
                }
            } else if (type == Type.ellipse) {
                Map<String, ? extends Object> map2 = this.f5640b;
                Object obj3 = map2 != null ? map2.get("x") : null;
                if (!(obj3 instanceof Number)) {
                    obj3 = null;
                }
                Number number = (Number) obj3;
                if (number != null) {
                    Map<String, ? extends Object> map3 = this.f5640b;
                    Object obj4 = map3 != null ? map3.get("y") : null;
                    if (!(obj4 instanceof Number)) {
                        obj4 = null;
                    }
                    Number number2 = (Number) obj4;
                    if (number2 != null) {
                        Map<String, ? extends Object> map4 = this.f5640b;
                        Object obj5 = map4 != null ? map4.get("radiusX") : null;
                        if (!(obj5 instanceof Number)) {
                            obj5 = null;
                        }
                        Number number3 = (Number) obj5;
                        if (number3 != null) {
                            Map<String, ? extends Object> map5 = this.f5640b;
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
                                e.a().addOval(new RectF(floatValue - floatValue3, floatValue2 - floatValue4, floatValue + floatValue3, floatValue2 + floatValue4), Path.Direction.CW);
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
                Map<String, ? extends Object> map6 = this.f5640b;
                Object obj7 = map6 != null ? map6.get("x") : null;
                if (!(obj7 instanceof Number)) {
                    obj7 = null;
                }
                Number number5 = (Number) obj7;
                if (number5 != null) {
                    Map<String, ? extends Object> map7 = this.f5640b;
                    Object obj8 = map7 != null ? map7.get("y") : null;
                    if (!(obj8 instanceof Number)) {
                        obj8 = null;
                    }
                    Number number6 = (Number) obj8;
                    if (number6 != null) {
                        Map<String, ? extends Object> map8 = this.f5640b;
                        Object obj9 = map8 != null ? map8.get("width") : null;
                        if (!(obj9 instanceof Number)) {
                            obj9 = null;
                        }
                        Number number7 = (Number) obj9;
                        if (number7 != null) {
                            Map<String, ? extends Object> map9 = this.f5640b;
                            Object obj10 = map9 != null ? map9.get("height") : null;
                            if (!(obj10 instanceof Number)) {
                                obj10 = null;
                            }
                            Number number8 = (Number) obj10;
                            if (number8 != null) {
                                Map<String, ? extends Object> map10 = this.f5640b;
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
                                    e.a().addRoundRect(new RectF(floatValue5, floatValue6, floatValue7 + floatValue5, floatValue8 + floatValue6), floatValue9, floatValue9, Path.Direction.CW);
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
            this.f5643e = new Path();
            Path path = this.f5643e;
            if (path != null) {
                path.set(e.a());
            }
        }
    }
}
