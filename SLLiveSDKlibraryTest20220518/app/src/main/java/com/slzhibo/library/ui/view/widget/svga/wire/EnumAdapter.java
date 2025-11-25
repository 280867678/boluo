package com.slzhibo.library.ui.view.widget.svga.wire;



import com.slzhibo.library.ui.view.widget.svga.wire.ProtoAdapter;
import com.slzhibo.library.ui.view.widget.svga.wire.WireEnum;
import java.io.IOException;

/* renamed from: com.slzhibo.library.ui.view.widget.svga.wire.EnumAdapter */
/* loaded from: classes6.dex */
public abstract class EnumAdapter<E extends WireEnum> extends ProtoAdapter<E> {
    protected abstract E fromValue(int i);

//    /* JADX WARN: Multi-variable type inference failed */
//    @Override // com.slzhibo.library.p115ui.view.widget.svga.wire.ProtoAdapter
//    public /* bridge */ /* synthetic */ void encode(ProtoWriter protoWriter, Object obj) throws IOException {
//        encode(protoWriter, (ProtoWriter) ((WireEnum) obj));
//    }
//
//    /* JADX WARN: Multi-variable type inference failed */
//    @Override // com.slzhibo.library.p115ui.view.widget.svga.wire.ProtoAdapter
//    public /* bridge */ /* synthetic */ int encodedSize(Object obj) {
//        return encodedSize((EnumAdapter<E>) ((WireEnum) obj));
//    }

    /* JADX INFO: Access modifiers changed from: protected */
    public EnumAdapter(Class<E> cls) {
        super(FieldEncoding.VARINT, cls);
    }

    public final int encodedSize(E e) {
        return ProtoWriter.varint32Size(e.getValue());
    }

    public final void encode(ProtoWriter protoWriter, E e) throws IOException {
        protoWriter.writeVarint32(e.getValue());
    }

    @Override // com.slzhibo.library.p115ui.view.widget.svga.wire.ProtoAdapter
    public final E decode(ProtoReader protoReader) throws IOException {
        int readVarint32 = protoReader.readVarint32();
        E fromValue = fromValue(readVarint32);
        if (fromValue != null) {
            return fromValue;
        }
        throw new ProtoAdapter.EnumConstantNotFoundException(readVarint32, this.javaType);
    }
}

