package com.slzhibo.library.ui.view.widget.luban;

import android.graphics.BitmapFactory;
import android.util.Log;
import com.amazonaws.services.s3.model.InstructionFileId;
import com.flurry.android.Constants;
import e.t.a.h.f.k.t.c;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes2.dex */
public enum Checker {
    SINGLE;
    
    public static final String GIF = ".gif";
    public static final String JPEG = ".jpeg";
    public static final String JPG = ".jpg";
    public static final String PNG = ".png";
    public static final String TAG = "Luban";
    public static final String WEBP = ".webp";
    public static List<String> format = new ArrayList();
    public final byte[] JPEG_SIGNATURE = {-1, -40, -1};

    static {
        format.add(".jpg");
        format.add(JPEG);
        format.add(".png");
        format.add(WEBP);
        format.add(GIF);
    }

    Checker() {
    }

    private int pack(byte[] bArr, int i2, int i3, boolean z) {
        int i4;
        if (z) {
            i2 += i3 - 1;
            i4 = -1;
        } else {
            i4 = 1;
        }
        int i5 = 0;
        while (true) {
            i3--;
            if (i3 <= 0) {
                return i5;
            }
            i5 = (bArr[i2] & Constants.UNKNOWN) | (i5 << 8);
            i2 += i4;
        }
    }

    private byte[] toByteArray(InputStream inputStream) {
        if (inputStream == null) {
            return new byte[0];
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[4096];
        while (true) {
            try {
                try {
                    int read = inputStream.read(bArr, 0, bArr.length);
                    if (read != -1) {
                        byteArrayOutputStream.write(bArr, 0, read);
                    } else {
                        try {
                            break;
                        } catch (IOException unused) {
                        }
                    }
                } catch (Exception unused2) {
                    byte[] bArr2 = new byte[0];
                    try {
                        byteArrayOutputStream.close();
                    } catch (IOException unused3) {
                    }
                    return bArr2;
                }
            } catch (Throwable th) {
                try {
                    byteArrayOutputStream.close();
                } catch (IOException unused4) {
                }
                throw th;
            }
        }
        byteArrayOutputStream.close();
        return byteArrayOutputStream.toByteArray();
    }

    public String extSuffix(c cVar) {
        try {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            BitmapFactory.decodeStream(cVar.open(), null, options);
            return options.outMimeType.replace("image/", InstructionFileId.DOT);
        } catch (Exception unused) {
            return ".jpg";
        }
    }

    public int getOrientation(InputStream inputStream) {
        return getOrientation(toByteArray(inputStream));
    }

    public boolean isJPG(InputStream inputStream) {
        return isJPG(toByteArray(inputStream));
    }

    public boolean needCompress(int i2, String str) {
        if (i2 <= 0) {
            return true;
        }
        File file = new File(str);
        return file.exists() && file.length() > ((long) (i2 << 10));
    }

    private int getOrientation(byte[] bArr) {
        int i2;
        int i3;
        if (bArr == null) {
            return 0;
        }
        int i4 = 0;
        while (i4 + 3 < bArr.length) {
            i4++;
            if ((bArr[i4] & Constants.UNKNOWN) == 255) {
                int i5 = bArr[i4] & Constants.UNKNOWN;
                if (i5 != 255) {
                    i4++;
                    if (!(i5 == 216 || i5 == 1)) {
                        if (i5 != 217 && i5 != 218) {
                            int pack = pack(bArr, i4, 2, false);
                            if (pack >= 2 && (i3 = i4 + pack) <= bArr.length) {
                                if (i5 == 225 && pack >= 8 && pack(bArr, i4 + 2, 4, false) == 1165519206 && pack(bArr, i4 + 6, 2, false) == 0) {
                                    i4 += 8;
                                    i2 = pack - 8;
                                    break;
                                }
                                i4 = i3;
                            } else {
                                Log.e("Luban", "Invalid length");
                                return 0;
                            }
                        }
                    }
                }
            }
        }
        i2 = 0;
        if (i2 > 8) {
            int pack2 = pack(bArr, i4, 4, false);
            if (pack2 == 1229531648 || pack2 == 1296891946) {
                boolean z = pack2 == 1229531648;
                int pack3 = pack(bArr, i4 + 4, 4, z) + 2;
                if (pack3 >= 10 && pack3 <= i2) {
                    int i6 = i4 + pack3;
                    int i7 = i2 - pack3;
                    int pack4 = pack(bArr, i6 - 2, 2, z);
                    while (true) {
                        pack4--;
                        if (pack4 <= 0 || i7 < 12) {
                            break;
                        } else if (pack(bArr, i6, 2, z) == 274) {
                            int pack5 = pack(bArr, i6 + 8, 2, z);
                            if (pack5 == 1) {
                                return 0;
                            }
                            if (pack5 == 3) {
                                return 180;
                            }
                            if (pack5 == 6) {
                                return 90;
                            }
                            if (pack5 == 8) {
                                return 270;
                            }
                            Log.e("Luban", "Unsupported orientation");
                            return 0;
                        } else {
                            i6 += 12;
                            i7 -= 12;
                        }
                    }
                } else {
                    Log.e("Luban", "Invalid offset");
                    return 0;
                }
            } else {
                Log.e("Luban", "Invalid byte order");
                return 0;
            }
        }
        Log.e("Luban", "Orientation not found");
        return 0;
    }

    private boolean isJPG(byte[] bArr) {
        if (bArr == null || bArr.length < 3) {
            return false;
        }
        return Arrays.equals(this.JPEG_SIGNATURE, new byte[]{bArr[0], bArr[1], bArr[2]});
    }
}
