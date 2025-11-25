package com.slzhibo.library.ui.view.widget.svga.wire;



import java.io.IOException;
import java.net.ProtocolException;

/* renamed from: com.slzhibo.library.ui.view.widget.svga.wire.FieldEncoding */
/* loaded from: classes6.dex */
public enum FieldEncoding {
    VARINT(0),
    FIXED64(1),
    LENGTH_DELIMITED(2),
    FIXED32(5);

    final int value;

    FieldEncoding(int i) {
        this.value = i;
    }

    static FieldEncoding get(int i) throws IOException {
        if (i == 0) {
            return VARINT;
        }
        if (i == 1) {
            return FIXED64;
        }
        if (i == 2) {
            return LENGTH_DELIMITED;
        }
        if (i == 5) {
            return FIXED32;
        }
        throw new ProtocolException("Unexpected FieldEncoding: " + i);
    }

    /* renamed from: com.slzhibo.library.ui.view.widget.svga.wire.FieldEncoding$1 */
    /* loaded from: classes6.dex */
    static /* synthetic */ class C80021 {

        /* renamed from: $SwitchMap$com$slzhibo$library$ui$view$widget$svga$wire$FieldEncoding */
        static final /* synthetic */ int[] f3207x8af90a45 = new int[FieldEncoding.values().length];

        static {
            try {
                f3207x8af90a45[FieldEncoding.VARINT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f3207x8af90a45[FieldEncoding.FIXED32.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f3207x8af90a45[FieldEncoding.FIXED64.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f3207x8af90a45[FieldEncoding.LENGTH_DELIMITED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public ProtoAdapter<?> rawProtoAdapter() {
        int i = C80021.f3207x8af90a45[ordinal()];
        if (i == 1) {
            return ProtoAdapter.UINT64;
        }
        if (i == 2) {
            return ProtoAdapter.FIXED32;
        }
        if (i == 3) {
            return ProtoAdapter.FIXED64;
        }
        if (i == 4) {
            return ProtoAdapter.BYTES;
        }
        throw new AssertionError();
    }
}


