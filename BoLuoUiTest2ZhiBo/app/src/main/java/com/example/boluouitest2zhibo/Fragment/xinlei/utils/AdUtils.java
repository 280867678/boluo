package com.example.boluouitest2zhibo.Fragment.xinlei.utils;



import kotlin.Metadata;


public final class AdUtils {
    public static final AdUtils INSTANCE = new AdUtils();

    public final int convertBootAdTargetType(int i) {
        if (i == 0) {
            return 2;
        }
        if (i == 1) {
            return 1;
        }
        if (i == 20) {
            return 20;
        }
        if (i == 10) {
            return 10;
        }
        return (i == 22 || i == 21 || i == 25) ? i : i + 1;
    }

    private AdUtils() {
    }
}

