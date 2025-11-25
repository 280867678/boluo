package com.slzhibo.library.model.db;

/* loaded from: classes2.dex */
public class StickerEntity extends BaseDBEntity {
    public int color;
    public float rotation;
    public float scale;
    public String text;
    public float translationX;
    public float translationY;
    public String userId;
    public String uuID;

    public StickerEntity() {
    }

    public StickerEntity(String str, float f2, float f3, float f4, float f5, int i2, String str2) {
        this.userId = str;
        this.translationX = f2;
        this.translationY = f3;
        this.scale = f4;
        this.rotation = f5;
        this.color = i2;
        this.text = str2;
    }

    public StickerEntity(String str, String str2, float f2, float f3, float f4, float f5, int i2, String str3) {
        this.uuID = str;
        this.userId = str2;
        this.translationX = f2;
        this.translationY = f3;
        this.scale = f4;
        this.rotation = f5;
        this.color = i2;
        this.text = str3;
    }
}
