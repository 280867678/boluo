package com.slzhibo.library.ui.view.widget.svga;

import com.slzhibo.library.ui.view.widget.svga.SVGAParser;
import com.slzhibo.library.ui.view.widget.svga.proto.MovieEntity;
import e.t.a.h.f.k.b0.j.f.c;
import g.i.b.d;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;

/* compiled from: SVGAParser.kt */
/* loaded from: classes2.dex */
public final class SVGAParser$_decodeFromInputStream$1 implements Runnable {

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ SVGAParser f5606b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ InputStream f5607c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ String f5608d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ SVGAParser.c f5609e;

    /* compiled from: SVGAParser.kt */
    /* loaded from: classes2.dex */
    public static final class a implements Runnable {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ byte[] f5610b;

        /* renamed from: c  reason: collision with root package name */
        public final /* synthetic */ SVGAParser$_decodeFromInputStream$1 f5611c;

        public a(byte[] bArr, SVGAParser$_decodeFromInputStream$1 sVGAParser$_decodeFromInputStream$1) {
            this.f5610b = bArr;
            this.f5611c = sVGAParser$_decodeFromInputStream$1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            File d2 = SVGACache.f5579c.d(this.f5611c.f5608d);
            File file = d2.exists() ^ true ? d2 : null;
            if (file != null) {
                file.createNewFile();
            }
            new FileOutputStream(d2).write(this.f5610b);
        }
    }

    public SVGAParser$_decodeFromInputStream$1(SVGAParser sVGAParser, InputStream inputStream, String str, SVGAParser.c cVar) {
        this.f5606b = sVGAParser;
        this.f5607c = inputStream;
        this.f5608d = str;
        this.f5609e = cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte[] a2;
        byte[] a3;
        int i2;
        int i3;
        try {
            try {
                c.f13219a.c("SVGAParser", "Input.binary change to entity");
                a2 = this.f5606b.a(this.f5607c);
                if (a2 != null) {
                    SVGAParser.f5595g.a().execute(new a(a2, this));
                    c.f13219a.c("SVGAParser", "Input.inflate start");
                    a3 = this.f5606b.a(a2);
                    if (a3 != null) {
                        c.f13219a.c("SVGAParser", "Input.inflate success");
                        MovieEntity decode = MovieEntity.ADAPTER.decode(a3);
                        d.a((Object) decode, "MovieEntity.ADAPTER.decode(inflateBytes)");
                        File file = new File(this.f5608d);
                        i2 = this.f5606b.f5597b;
                        i3 = this.f5606b.f5598c;
                        SVGAVideoEntity sVGAVideoEntity = new SVGAVideoEntity(decode, file, i2, i3);
                        sVGAVideoEntity.a(new SVGAParser$_decodeFromInputStream$1$$special$$inlined$let$lambda$3(sVGAVideoEntity, this));
                    } else {
                        this.f5606b.d("Input.inflate(bytes) cause exception", this.f5609e);
                    }
                } else {
                    this.f5606b.d("Input.readAsBytes(inputStream) cause exception", this.f5609e);
                }
            } catch (Exception e2) {
                this.f5606b.a(e2, this.f5609e);
            }
        } finally {
            this.f5607c.close();
        }
    }
}
