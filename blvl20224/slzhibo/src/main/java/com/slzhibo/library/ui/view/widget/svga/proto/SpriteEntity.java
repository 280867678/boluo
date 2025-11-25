package com.slzhibo.library.ui.view.widget.svga.proto;

import com.slzhibo.library.ui.view.widget.svga.wire.FieldEncoding;
import com.slzhibo.library.ui.view.widget.svga.wire.Message;
import com.slzhibo.library.ui.view.widget.svga.wire.ProtoAdapter;
import com.slzhibo.library.ui.view.widget.svga.wire.ProtoReader;
import com.slzhibo.library.ui.view.widget.svga.wire.ProtoWriter;
import com.slzhibo.library.ui.view.widget.svga.wire.WireField;
import com.slzhibo.library.ui.view.widget.svga.wire.internal.Internal;
import java.io.IOException;
import java.util.List;
import okio.ByteString;

/* loaded from: classes.dex */
public final class SpriteEntity extends Message<SpriteEntity, Builder> {
    public static final ProtoAdapter<SpriteEntity> ADAPTER = new ProtoAdapter_SpriteEntity();
    public static final String DEFAULT_IMAGEKEY = "";
    public static final String DEFAULT_MATTEKEY = "";
    public static final long serialVersionUID = 0;
    @WireField(adapter = "com.slzhibo.library.ui.view.widget.svga.proto.FrameEntity#ADAPTER", label = WireField.Label.REPEATED, tag = 2)
    public final List<FrameEntity> frames;
    @WireField(adapter = "com.slzhibo.library.ui.view.widget.svga.wire.ProtoAdapter#STRING", tag = 1)
    public final String imageKey;
    @WireField(adapter = "com.slzhibo.library.ui.view.widget.svga.wire.ProtoAdapter#STRING", tag = 3)
    public final String matteKey;

    /* loaded from: classes2.dex */
    public static final class Builder extends Message.Builder<SpriteEntity, Builder> {
        public List<FrameEntity> frames = Internal.newMutableList();
        public String imageKey;
        public String matteKey;

        public Builder frames(List<FrameEntity> list) {
            Internal.checkElementsNotNull(list);
            this.frames = list;
            return this;
        }

        public Builder imageKey(String str) {
            this.imageKey = str;
            return this;
        }

        public Builder matteKey(String str) {
            this.matteKey = str;
            return this;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.slzhibo.library.ui.view.widget.svga.wire.Message.Builder
        public SpriteEntity build() {
            return new SpriteEntity(this.imageKey, this.frames, this.matteKey, super.buildUnknownFields());
        }
    }

    /* loaded from: classes2.dex */
    public static final class ProtoAdapter_SpriteEntity extends ProtoAdapter<SpriteEntity> {
        public ProtoAdapter_SpriteEntity() {
            super(FieldEncoding.LENGTH_DELIMITED, SpriteEntity.class);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.slzhibo.library.ui.view.widget.svga.wire.ProtoAdapter
        public SpriteEntity decode(ProtoReader protoReader) throws IOException {
            Builder builder = new Builder();
            long beginMessage = protoReader.beginMessage();
            while (true) {
                int nextTag = protoReader.nextTag();
                if (nextTag == -1) {
                    protoReader.endMessage(beginMessage);
                    return builder.build();
                } else if (nextTag == 1) {
                    builder.imageKey(ProtoAdapter.STRING.decode(protoReader));
                } else if (nextTag == 2) {
                    builder.frames.add(FrameEntity.ADAPTER.decode(protoReader));
                } else if (nextTag != 3) {
                    FieldEncoding peekFieldEncoding = protoReader.peekFieldEncoding();
                    builder.addUnknownField(nextTag, peekFieldEncoding, peekFieldEncoding.rawProtoAdapter().decode(protoReader));
                } else {
                    builder.matteKey(ProtoAdapter.STRING.decode(protoReader));
                }
            }
        }

        public void encode(ProtoWriter protoWriter, SpriteEntity spriteEntity) throws IOException {
            String str = spriteEntity.imageKey;
            if (str != null) {
                ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, str);
            }
            FrameEntity.ADAPTER.asRepeated().encodeWithTag(protoWriter, 2, spriteEntity.frames);
            String str2 = spriteEntity.matteKey;
            if (str2 != null) {
                ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, str2);
            }
            protoWriter.writeBytes(spriteEntity.unknownFields());
        }

        public int encodedSize(SpriteEntity spriteEntity) {
            String str = spriteEntity.imageKey;
            int i2 = 0;
            int encodedSizeWithTag = (str != null ? ProtoAdapter.STRING.encodedSizeWithTag(1, str) : 0) + FrameEntity.ADAPTER.asRepeated().encodedSizeWithTag(2, spriteEntity.frames);
            String str2 = spriteEntity.matteKey;
            if (str2 != null) {
                i2 = ProtoAdapter.STRING.encodedSizeWithTag(3, str2);
            }
            return encodedSizeWithTag + i2 + spriteEntity.unknownFields().size();
        }

        /* JADX WARN: Type inference failed for: r3v1, types: [com.slzhibo.library.ui.view.widget.svga.proto.SpriteEntity$Builder, com.slzhibo.library.ui.view.widget.svga.wire.Message$Builder] */
        /* JADX WARN: Unknown variable types count: 1 */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public SpriteEntity redact(SpriteEntity r3) {
            /*
                r2 = this;
                com.slzhibo.library.ui.view.widget.svga.proto.SpriteEntity$Builder r3 = r3.newBuilder2()
                java.util.List<com.slzhibo.library.ui.view.widget.svga.proto.FrameEntity> r0 = r3.frames
                com.slzhibo.library.ui.view.widget.svga.wire.ProtoAdapter<com.slzhibo.library.ui.view.widget.svga.proto.FrameEntity> r1 = com.slzhibo.library.ui.view.widget.svga.proto.FrameEntity.ADAPTER
                com.slzhibo.library.ui.view.widget.svga.wire.internal.Internal.redactElements(r0, r1)
                r3.clearUnknownFields()
                com.slzhibo.library.ui.view.widget.svga.proto.SpriteEntity r3 = r3.build()
                return r3
            */
            throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.ui.view.widget.svga.proto.SpriteEntity.ProtoAdapter_SpriteEntity.redact(com.slzhibo.library.ui.view.widget.svga.proto.SpriteEntity):com.slzhibo.library.ui.view.widget.svga.proto.SpriteEntity");
        }
    }

    public SpriteEntity(String str, List<FrameEntity> list, String str2) {
        this(str, list, str2, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SpriteEntity)) {
            return false;
        }
        SpriteEntity spriteEntity = (SpriteEntity) obj;
        return unknownFields().equals(spriteEntity.unknownFields()) && Internal.equals(this.imageKey, spriteEntity.imageKey) && this.frames.equals(spriteEntity.frames) && Internal.equals(this.matteKey, spriteEntity.matteKey);
    }

    public int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int hashCode = unknownFields().hashCode() * 37;
        String str = this.imageKey;
        int i3 = 0;
        int hashCode2 = (((hashCode + (str != null ? str.hashCode() : 0)) * 37) + this.frames.hashCode()) * 37;
        String str2 = this.matteKey;
        if (str2 != null) {
            i3 = str2.hashCode();
        }
        int i4 = hashCode2 + i3;
        this.hashCode = i4;
        return i4;
    }

    @Override // com.slzhibo.library.ui.view.widget.svga.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.imageKey != null) {
            sb.append(", imageKey=");
            sb.append(this.imageKey);
        }
        if (!this.frames.isEmpty()) {
            sb.append(", frames=");
            sb.append(this.frames);
        }
        if (this.matteKey != null) {
            sb.append(", matteKey=");
            sb.append(this.matteKey);
        }
        StringBuilder replace = sb.replace(0, 2, "SpriteEntity{");
        replace.append('}');
        return replace.toString();
    }

    public SpriteEntity(String str, List<FrameEntity> list, String str2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.imageKey = str;
        this.frames = Internal.immutableCopyOf("frames", list);
        this.matteKey = str2;
    }

    @Override // com.slzhibo.library.ui.view.widget.svga.wire.Message
    /* renamed from: newBuilder */
    public Message.Builder<SpriteEntity, Builder> newBuilder2() {
        Builder builder = new Builder();
        builder.imageKey = this.imageKey;
        builder.frames = Internal.copyOf("frames", this.frames);
        builder.matteKey = this.matteKey;
        builder.addUnknownFields(unknownFields());
        return builder;
    }
}
