package com.slzhibo.library.ui.view.widget.svga.proto;



import com.slzhibo.library.ui.view.widget.svga.wire.FieldEncoding;
import com.slzhibo.library.ui.view.widget.svga.wire.Message;
import com.slzhibo.library.ui.view.widget.svga.wire.ProtoAdapter;
import com.slzhibo.library.ui.view.widget.svga.wire.ProtoReader;
import com.slzhibo.library.ui.view.widget.svga.wire.ProtoWriter;
import com.slzhibo.library.ui.view.widget.svga.wire.WireField;
import com.slzhibo.library.ui.view.widget.svga.wire.internal.Internal;
import java.io.IOException;
import okio.ByteString;

/* renamed from: com.slzhibo.library.ui.view.widget.svga.proto.Transform */
/* loaded from: classes.dex */
public final class Transform extends Message<Transform, Transform.Builder> {
    public static final ProtoAdapter<Transform> ADAPTER = new ProtoAdapter_Transform();
    public static final Float DEFAULT_A;
    public static final Float DEFAULT_B;
    public static final Float DEFAULT_C;
    public static final Float DEFAULT_D;
    public static final Float DEFAULT_TX;
    public static final Float DEFAULT_TY;
    private static final long serialVersionUID = 0;
    @WireField(adapter = "com.slzhibo.library.ui.view.widget.svga.wire.ProtoAdapter#FLOAT", tag = 1)

    /* renamed from: a */
    public final Float f3191a;
    @WireField(adapter = "com.slzhibo.library.ui.view.widget.svga.wire.ProtoAdapter#FLOAT", tag = 2)

    /* renamed from: b */
    public final Float f3192b;
    @WireField(adapter = "com.slzhibo.library.ui.view.widget.svga.wire.ProtoAdapter#FLOAT", tag = 3)

    /* renamed from: c */
    public final Float f3193c;
    @WireField(adapter = "com.slzhibo.library.ui.view.widget.svga.wire.ProtoAdapter#FLOAT", tag = 4)

    /* renamed from: d */
    public final Float f3194d;
    @WireField(adapter = "com.slzhibo.library.ui.view.widget.svga.wire.ProtoAdapter#FLOAT", tag = 5)

    /* renamed from: tx */
    public final Float f3195tx;
    @WireField(adapter = "com.slzhibo.library.ui.view.widget.svga.wire.ProtoAdapter#FLOAT", tag = 6)

    /* renamed from: ty */
    public final Float f3196ty;

    static {
        Float valueOf = Float.valueOf(0.0f);
        DEFAULT_A = valueOf;
        DEFAULT_B = valueOf;
        DEFAULT_C = valueOf;
        DEFAULT_D = valueOf;
        DEFAULT_TX = valueOf;
        DEFAULT_TY = valueOf;
    }

    public Transform(Float f, Float f2, Float f3, Float f4, Float f5, Float f6) {
        this(f, f2, f3, f4, f5, f6, ByteString.EMPTY);
    }

    public Transform(Float f, Float f2, Float f3, Float f4, Float f5, Float f6, ByteString byteString) {
        super(ADAPTER, byteString);
        this.f3191a = f;
        this.f3192b = f2;
        this.f3193c = f3;
        this.f3194d = f4;
        this.f3195tx = f5;
        this.f3196ty = f6;
    }

    @Override // com.slzhibo.library.p115ui.view.widget.svga.wire.Message
    /* renamed from: newBuilder */
    public Message.Builder<Transform, Builder> newBuilder() {
        Builder builder = new Builder();
        builder.f3197a = this.f3191a;
        builder.f3198b = this.f3192b;
        builder.f3199c = this.f3193c;
        builder.f3200d = this.f3194d;
        builder.f3201tx = this.f3195tx;
        builder.f3202ty = this.f3196ty;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Transform)) {
            return false;
        }
        Transform transform = (Transform) obj;
        return unknownFields().equals(transform.unknownFields()) && Internal.equals(this.f3191a, transform.f3191a) && Internal.equals(this.f3192b, transform.f3192b) && Internal.equals(this.f3193c, transform.f3193c) && Internal.equals(this.f3194d, transform.f3194d) && Internal.equals(this.f3195tx, transform.f3195tx) && Internal.equals(this.f3196ty, transform.f3196ty);
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i != 0) {
            return i;
        }
        int hashCode = unknownFields().hashCode() * 37;
        Float f = this.f3191a;
        int i2 = 0;
        int hashCode2 = (hashCode + (f != null ? f.hashCode() : 0)) * 37;
        Float f2 = this.f3192b;
        int hashCode3 = (hashCode2 + (f2 != null ? f2.hashCode() : 0)) * 37;
        Float f3 = this.f3193c;
        int hashCode4 = (hashCode3 + (f3 != null ? f3.hashCode() : 0)) * 37;
        Float f4 = this.f3194d;
        int hashCode5 = (hashCode4 + (f4 != null ? f4.hashCode() : 0)) * 37;
        Float f5 = this.f3195tx;
        int hashCode6 = (hashCode5 + (f5 != null ? f5.hashCode() : 0)) * 37;
        Float f6 = this.f3196ty;
        if (f6 != null) {
            i2 = f6.hashCode();
        }
        int i3 = hashCode6 + i2;
        this.hashCode = i3;
        return i3;
    }

    @Override // com.slzhibo.library.p115ui.view.widget.svga.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.f3191a != null) {
            sb.append(", a=");
            sb.append(this.f3191a);
        }
        if (this.f3192b != null) {
            sb.append(", b=");
            sb.append(this.f3192b);
        }
        if (this.f3193c != null) {
            sb.append(", c=");
            sb.append(this.f3193c);
        }
        if (this.f3194d != null) {
            sb.append(", d=");
            sb.append(this.f3194d);
        }
        if (this.f3195tx != null) {
            sb.append(", tx=");
            sb.append(this.f3195tx);
        }
        if (this.f3196ty != null) {
            sb.append(", ty=");
            sb.append(this.f3196ty);
        }
        StringBuilder replace = sb.replace(0, 2, "Transform{");
        replace.append('}');
        return replace.toString();
    }

    /* renamed from: com.slzhibo.library.ui.view.widget.svga.proto.Transform$Builder */
    /* loaded from: classes6.dex */
    public static final class Builder extends Message.Builder<Transform, Builder> {

        /* renamed from: a */
        public Float f3197a;

        /* renamed from: b */
        public Float f3198b;

        /* renamed from: c */
        public Float f3199c;

        /* renamed from: d */
        public Float f3200d;

        /* renamed from: tx */
        public Float f3201tx;

        /* renamed from: ty */
        public Float f3202ty;

        /* renamed from: a */
        public Builder m1195a(Float f) {
            this.f3197a = f;
            return this;
        }

        /* renamed from: b */
        public Builder m1194b(Float f) {
            this.f3198b = f;
            return this;
        }

        /* renamed from: c */
        public Builder m1193c(Float f) {
            this.f3199c = f;
            return this;
        }

        /* renamed from: d */
        public Builder m1192d(Float f) {
            this.f3200d = f;
            return this;
        }

        /* renamed from: tx */
        public Builder m1191tx(Float f) {
            this.f3201tx = f;
            return this;
        }

        /* renamed from: ty */
        public Builder m1190ty(Float f) {
            this.f3202ty = f;
            return this;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.slzhibo.library.p115ui.view.widget.svga.wire.Message.Builder
        public Transform build() {
            return new Transform(this.f3197a, this.f3198b, this.f3199c, this.f3200d, this.f3201tx, this.f3202ty, super.buildUnknownFields());
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.widget.svga.proto.Transform$ProtoAdapter_Transform */
    /* loaded from: classes6.dex */
    private static final class ProtoAdapter_Transform extends ProtoAdapter<Transform> {
        ProtoAdapter_Transform() {
            super(FieldEncoding.LENGTH_DELIMITED, Transform.class);
        }

        public int encodedSize(Transform transform) {
            Float f = transform.f3191a;
            int i = 0;
            int encodedSizeWithTag = f != null ? ProtoAdapter.FLOAT.encodedSizeWithTag(1, f) : 0;
            Float f2 = transform.f3192b;
            int encodedSizeWithTag2 = encodedSizeWithTag + (f2 != null ? ProtoAdapter.FLOAT.encodedSizeWithTag(2, f2) : 0);
            Float f3 = transform.f3193c;
            int encodedSizeWithTag3 = encodedSizeWithTag2 + (f3 != null ? ProtoAdapter.FLOAT.encodedSizeWithTag(3, f3) : 0);
            Float f4 = transform.f3194d;
            int encodedSizeWithTag4 = encodedSizeWithTag3 + (f4 != null ? ProtoAdapter.FLOAT.encodedSizeWithTag(4, f4) : 0);
            Float f5 = transform.f3195tx;
            int encodedSizeWithTag5 = encodedSizeWithTag4 + (f5 != null ? ProtoAdapter.FLOAT.encodedSizeWithTag(5, f5) : 0);
            Float f6 = transform.f3196ty;
            if (f6 != null) {
                i = ProtoAdapter.FLOAT.encodedSizeWithTag(6, f6);
            }
            return encodedSizeWithTag5 + i + transform.unknownFields().size();
        }

        public void encode(ProtoWriter protoWriter, Transform transform) throws IOException {
            Float f = transform.f3191a;
            if (f != null) {
                ProtoAdapter.FLOAT.encodeWithTag(protoWriter, 1, f);
            }
            Float f2 = transform.f3192b;
            if (f2 != null) {
                ProtoAdapter.FLOAT.encodeWithTag(protoWriter, 2, f2);
            }
            Float f3 = transform.f3193c;
            if (f3 != null) {
                ProtoAdapter.FLOAT.encodeWithTag(protoWriter, 3, f3);
            }
            Float f4 = transform.f3194d;
            if (f4 != null) {
                ProtoAdapter.FLOAT.encodeWithTag(protoWriter, 4, f4);
            }
            Float f5 = transform.f3195tx;
            if (f5 != null) {
                ProtoAdapter.FLOAT.encodeWithTag(protoWriter, 5, f5);
            }
            Float f6 = transform.f3196ty;
            if (f6 != null) {
                ProtoAdapter.FLOAT.encodeWithTag(protoWriter, 6, f6);
            }
            protoWriter.writeBytes(transform.unknownFields());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.slzhibo.library.p115ui.view.widget.svga.wire.ProtoAdapter
        public Transform decode(ProtoReader protoReader) throws IOException {
            Builder builder = new Builder();
            long beginMessage = protoReader.beginMessage();
            while (true) {
                int nextTag = protoReader.nextTag();
                if (nextTag != -1) {
                    switch (nextTag) {
                        case 1:
                            builder.m1195a(ProtoAdapter.FLOAT.decode(protoReader));
                            break;
                        case 2:
                            builder.m1194b(ProtoAdapter.FLOAT.decode(protoReader));
                            break;
                        case 3:
                            builder.m1193c(ProtoAdapter.FLOAT.decode(protoReader));
                            break;
                        case 4:
                            builder.m1192d(ProtoAdapter.FLOAT.decode(protoReader));
                            break;
                        case 5:
                            builder.m1191tx(ProtoAdapter.FLOAT.decode(protoReader));
                            break;
                        case 6:
                            builder.m1190ty(ProtoAdapter.FLOAT.decode(protoReader));
                            break;
                        default:
                            FieldEncoding peekFieldEncoding = protoReader.peekFieldEncoding();
                            builder.addUnknownField(nextTag, peekFieldEncoding, peekFieldEncoding.rawProtoAdapter().decode(protoReader));
                            break;
                    }
                } else {
                    protoReader.endMessage(beginMessage);
                    return builder.build();
                }
            }
        }

        public Transform redact(Transform transform) {
            Message.Builder<Transform, Builder> newBuilder = transform.newBuilder();
            newBuilder.clearUnknownFields();
            return newBuilder.build();
        }
    }
}

