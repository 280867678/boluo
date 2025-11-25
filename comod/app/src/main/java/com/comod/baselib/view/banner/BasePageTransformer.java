package com.comod.baselib.view.banner;

import android.support.v4.view.ViewPager;
import android.view.View;

/* loaded from: classes.dex */
public abstract class BasePageTransformer implements ViewPager.PageTransformer {

    /* loaded from: classes.dex */
    public static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f998a = new int[Transformer.values().length];

        static {
            try {
                f998a[Transformer.Default.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f998a[Transformer.Alpha.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f998a[Transformer.Rotate.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f998a[Transformer.Cube.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f998a[Transformer.Flip.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f998a[Transformer.Accordion.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f998a[Transformer.ZoomFade.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f998a[Transformer.ZoomCenter.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f998a[Transformer.ZoomStack.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f998a[Transformer.Stack.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f998a[Transformer.Depth.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f998a[Transformer.Zoom.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f998a[Transformer.Scale.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
        }
    }

    public static BasePageTransformer a(Transformer transformer) {
        switch (a.f998a[transformer.ordinal()]) {
            case 1:
                return new DefaultPageTransformer();
            case 2:
                return new AlphaPageTransformer();
            case 3:
                return new RotatePageTransformer();
            case 4:
                return new CubePageTransformer();
            case 5:
                return new FlipPageTransformer();
            case 6:
                return new AccordionPageTransformer();
            case 7:
                return new ZoomFadePageTransformer();
            case 8:
                return new ZoomCenterPageTransformer();
            case 9:
                return new ZoomStackPageTransformer();
            case 10:
                return new StackPageTransformer();
            case 11:
                return new DepthPageTransformer();
            case 12:
                return new ZoomPageTransformer();
            case 13:
                return new ScalePageTransformer();
            default:
                return new DefaultPageTransformer();
        }
    }

    public abstract void a(View view, float f2);

    public abstract void b(View view, float f2);

    public abstract void c(View view, float f2);

    @Override // android.support.v4.view.ViewPager.PageTransformer
    public void transformPage(View view, float f2) {
        if (f2 < -1.0f) {
            a(view, f2);
        } else if (f2 <= 0.0f) {
            b(view, f2);
        } else if (f2 <= 1.0f) {
            c(view, f2);
        } else {
            a(view, f2);
        }
    }
}
