package com.slzhibo.library.ui.view.widget.svga;

import android.graphics.Bitmap;
import android.media.AudioAttributes;
import android.media.SoundPool;
import android.os.Build;
import com.slzhibo.library.ui.view.widget.svga.proto.AudioEntity;
import com.slzhibo.library.ui.view.widget.svga.proto.MovieEntity;
import com.slzhibo.library.ui.view.widget.svga.proto.MovieParams;
import com.slzhibo.library.ui.view.widget.svga.proto.SpriteEntity;
import e.t.a.h.f.k.b0.g.b;
import e.t.a.h.f.k.b0.i.f;
import e.t.a.h.f.k.b0.j.c;
import g.f.e;
import g.f.i;
import g.f.q;
import g.i.b.d;
import g.j.j;
import g.j.p;
import g.m.k;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Ref$IntRef;
import okio.ByteString;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: SVGAVideoEntity.kt */
/* loaded from: classes2.dex */
public final class SVGAVideoEntity {

    /* renamed from: b  reason: collision with root package name */
    public MovieEntity f5628b;

    /* renamed from: e  reason: collision with root package name */
    public int f5631e;

    /* renamed from: h  reason: collision with root package name */
    public SoundPool f5634h;
    public File j;
    public int k;
    public int l;

    /* renamed from: a  reason: collision with root package name */
    public boolean f5627a = true;

    /* renamed from: c  reason: collision with root package name */
    public c f5629c = new c(0.0d, 0.0d, 0.0d, 0.0d);

    /* renamed from: d  reason: collision with root package name */
    public int f5630d = 15;

    /* renamed from: f  reason: collision with root package name */
    public List<f> f5632f = i.a();

    /* renamed from: g  reason: collision with root package name */
    public List<e.t.a.h.f.k.b0.i.a> f5633g = i.a();

    /* renamed from: i  reason: collision with root package name */
    public HashMap<String, Bitmap> f5635i = new HashMap<>();

    /* compiled from: SVGAVideoEntity.kt */
    /* loaded from: classes2.dex */
    public static final class a implements SoundPool.OnLoadCompleteListener {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ Ref$IntRef f5636a;

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ MovieEntity f5637b;

        /* renamed from: c  reason: collision with root package name */
        public final /* synthetic */ g.i.a.a f5638c;

        public a(Ref$IntRef ref$IntRef, MovieEntity movieEntity, g.i.a.a aVar) {
            this.f5636a = ref$IntRef;
            this.f5637b = movieEntity;
            this.f5638c = aVar;
        }

        @Override // android.media.SoundPool.OnLoadCompleteListener
        public final void onLoadComplete(SoundPool soundPool, int i2, int i3) {
            Ref$IntRef ref$IntRef = this.f5636a;
            ref$IntRef.element++;
            int i4 = ref$IntRef.element;
            List<AudioEntity> list = this.f5637b.audios;
            d.a((Object) list, "entity.audios");
            if (i4 >= list.size()) {
                this.f5638c.invoke();
            }
        }
    }

    public SVGAVideoEntity(JSONObject jSONObject, File file, int i2, int i3) {
        d.b(jSONObject, "json");
        d.b(file, "cacheDir");
        this.l = i2;
        this.k = i3;
        this.j = file;
        JSONObject optJSONObject = jSONObject.optJSONObject("movie");
        if (optJSONObject != null) {
            c(optJSONObject);
            try {
                a(jSONObject);
            } catch (Exception e2) {
                e2.printStackTrace();
            } catch (OutOfMemoryError e3) {
                e3.printStackTrace();
            }
            b(jSONObject);
        }
    }

    public final void a(boolean z) {
        this.f5627a = z;
    }

    public final boolean b() {
        return this.f5627a;
    }

    public final List<e.t.a.h.f.k.b0.i.a> c() {
        return this.f5633g;
    }

    public final int d() {
        return this.f5630d;
    }

    public final int e() {
        return this.f5631e;
    }

    public final HashMap<String, Bitmap> f() {
        return this.f5635i;
    }

    public final SoundPool g() {
        return this.f5634h;
    }

    public final List<f> h() {
        return this.f5632f;
    }

    public final c i() {
        return this.f5629c;
    }

    public final void a(MovieParams movieParams) {
        Float f2 = movieParams.viewBoxWidth;
        float f3 = 0.0f;
        double floatValue = f2 != null ? f2.floatValue() : 0.0f;
        Float f4 = movieParams.viewBoxHeight;
        if (f4 != null) {
            f3 = f4.floatValue();
        }
        this.f5629c = new c(0.0d, 0.0d, floatValue, f3);
        Integer num = movieParams.fps;
        this.f5630d = num != null ? num.intValue() : 20;
        Integer num2 = movieParams.frames;
        this.f5631e = num2 != null ? num2.intValue() : 0;
    }

    public final void b(JSONObject jSONObject) {
        ArrayList arrayList = new ArrayList();
        JSONArray optJSONArray = jSONObject.optJSONArray("sprites");
        if (optJSONArray != null) {
            int length = optJSONArray.length();
            for (int i2 = 0; i2 < length; i2++) {
                JSONObject optJSONObject = optJSONArray.optJSONObject(i2);
                if (optJSONObject != null) {
                    arrayList.add(new f(optJSONObject));
                }
            }
        }
        this.f5632f = q.b((Iterable) arrayList);
    }

    public final void c(JSONObject jSONObject) {
        JSONObject optJSONObject = jSONObject.optJSONObject("viewBox");
        if (optJSONObject != null) {
            this.f5629c = new c(0.0d, 0.0d, optJSONObject.optDouble("width", 0.0d), optJSONObject.optDouble("height", 0.0d));
        }
        this.f5630d = jSONObject.optInt("fps", 20);
        this.f5631e = jSONObject.optInt("frames", 0);
    }

    public final void d(MovieEntity movieEntity) {
        Set<Map.Entry<String, ByteString>> entrySet;
        Map<String, ByteString> map = movieEntity.images;
        if (map != null && (entrySet = map.entrySet()) != null) {
            Iterator<T> it = entrySet.iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                byte[] byteArray = ((ByteString) entry.getValue()).toByteArray();
                d.a((Object) byteArray, "byteArray");
                if (byteArray.length >= 4) {
                    List<Byte> a2 = e.a(byteArray, new j(0, 3));
                    if (a2.get(0).byteValue() != 73 || a2.get(1).byteValue() != 68 || a2.get(2).byteValue() != 51) {
                        String utf8 = ((ByteString) entry.getValue()).utf8();
                        d.a((Object) utf8, "entry.value.utf8()");
                        Object key = entry.getKey();
                        d.a(key, "entry.key");
                        Bitmap a3 = a(byteArray, a(utf8, (String) key));
                        if (a3 != null) {
                            AbstractMap abstractMap = this.f5635i;
                            Object key2 = entry.getKey();
                            d.a(key2, "entry.key");
                            abstractMap.put(key2, a3);
                        }
                    }
                }
            }
        }
    }

    public final void e(MovieEntity movieEntity) {
        List<f> list;
        List<SpriteEntity> list2 = movieEntity.sprites;
        if (list2 != null) {
            list = new ArrayList<>(g.f.j.a(list2, 10));
            for (SpriteEntity spriteEntity : list2) {
                d.a((Object) spriteEntity, "it");
                list.add(new f(spriteEntity));
            }
        } else {
            list = i.a();
        }
        this.f5632f = list;
    }

    public final void a(g.i.a.a<g.e> aVar) {
        d.b(aVar, "callback");
        MovieEntity movieEntity = this.f5628b;
        if (movieEntity == null) {
            aVar.invoke();
        } else if (movieEntity != null) {
            a(movieEntity, new SVGAVideoEntity$prepare$1(aVar));
        } else {
            d.a();
            throw null;
        }
    }

    public final HashMap<String, byte[]> b(MovieEntity movieEntity) {
        Set<Map.Entry<String, ByteString>> entrySet;
        HashMap<String, byte[]> hashMap = new HashMap<>();
        Map<String, ByteString> map = movieEntity.images;
        if (!(map == null || (entrySet = map.entrySet()) == null)) {
            Iterator<T> it = entrySet.iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                String str = (String) entry.getKey();
                byte[] byteArray = ((ByteString) entry.getValue()).toByteArray();
                d.a((Object) byteArray, "byteArray");
                if (byteArray.length >= 4) {
                    List<Byte> a2 = e.a(byteArray, new j(0, 3));
                    if (a2.get(0).byteValue() == 73 && a2.get(1).byteValue() == 68 && a2.get(2).byteValue() == 51) {
                        d.a((Object) str, "imageKey");
                        hashMap.put(str, byteArray);
                    }
                }
            }
        }
        return hashMap;
    }

    public final SoundPool c(MovieEntity movieEntity) {
        if (Build.VERSION.SDK_INT >= 21) {
            SoundPool.Builder audioAttributes = new SoundPool.Builder().setAudioAttributes(new AudioAttributes.Builder().setUsage(1).build());
            List<AudioEntity> list = movieEntity.audios;
            d.a((Object) list, "entity.audios");
            return audioAttributes.setMaxStreams(p.b(12, list.size())).build();
        }
        List<AudioEntity> list2 = movieEntity.audios;
        d.a((Object) list2, "entity.audios");
        return new SoundPool(p.b(12, list2.size()), 3, 0);
    }

    public final void a(JSONObject jSONObject) {
        JSONObject optJSONObject = jSONObject.optJSONObject("images");
        if (optJSONObject != null) {
            Iterator<String> keys = optJSONObject.keys();
            d.a((Object) keys, "imgJson.keys()");
            while (keys.hasNext()) {
                String next = keys.next();
                String obj = optJSONObject.get(next).toString();
                d.a((Object) next, "imgKey");
                String a2 = a(obj, next);
                if (!(a2.length() == 0)) {
                    String a3 = k.a(next, ".matte", "", false, 4, (Object) null);
                    Bitmap a4 = a(a2);
                    if (a4 != null) {
                        this.f5635i.put(a3, a4);
                    }
                } else {
                    return;
                }
            }
        }
    }

    public SVGAVideoEntity(MovieEntity movieEntity, File file, int i2, int i3) {
        d.b(movieEntity, "entity");
        d.b(file, "cacheDir");
        this.l = i2;
        this.k = i3;
        this.j = file;
        this.f5628b = movieEntity;
        MovieParams movieParams = movieEntity.params;
        if (movieParams != null) {
            a(movieParams);
        }
        try {
            d(movieEntity);
        } catch (Exception e2) {
            e2.printStackTrace();
        } catch (OutOfMemoryError e3) {
            e3.printStackTrace();
        }
        e(movieEntity);
    }

    public final void b(MovieEntity movieEntity, g.i.a.a<g.e> aVar) {
        Ref$IntRef ref$IntRef = new Ref$IntRef();
        ref$IntRef.element = 0;
        this.f5634h = c(movieEntity);
        SoundPool soundPool = this.f5634h;
        if (soundPool != null) {
            soundPool.setOnLoadCompleteListener(new a(ref$IntRef, movieEntity, aVar));
        }
    }

    public final String a(String str, String str2) {
        String str3 = this.j.getAbsolutePath() + "/" + str;
        String str4 = str3 + ".png";
        String str5 = this.j.getAbsolutePath() + "/" + str2 + ".png";
        return new File(str3).exists() ? str3 : new File(str4).exists() ? str4 : new File(str5).exists() ? str5 : "";
    }

    public final Bitmap a(String str) {
        return e.t.a.h.f.k.b0.g.d.f13166a.a(str, this.l, this.k);
    }

    public final Bitmap a(byte[] bArr, String str) {
        Bitmap a2 = b.f13165a.a(bArr, this.l, this.k);
        return a2 != null ? a2 : a(str);
    }

    public final void a(MovieEntity movieEntity, g.i.a.a<g.e> aVar) {
        List<AudioEntity> list = movieEntity.audios;
        if (list == null || list.isEmpty()) {
            aVar.invoke();
            return;
        }
        b(movieEntity, aVar);
        HashMap<String, File> a2 = a(movieEntity);
        List<AudioEntity> list2 = movieEntity.audios;
        ArrayList arrayList = new ArrayList(g.f.j.a(list2, 10));
        for (AudioEntity audioEntity : list2) {
            d.a((Object) audioEntity, "audio");
            arrayList.add(a(audioEntity, a2));
        }
        this.f5633g = arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v9, types: [java.lang.Throwable] */
    public final e.t.a.h.f.k.b0.i.a a(AudioEntity audioEntity, HashMap<String, File> hashMap) {
        File file;
        Throwable th;
        e.t.a.h.f.k.b0.i.a aVar = new e.t.a.h.f.k.b0.i.a(audioEntity);
        Integer num = audioEntity.startTime;
        int i2 = 0;
        double intValue = num != null ? num.intValue() : 0;
        Integer num2 = audioEntity.totalTime;
        if (num2 != null) {
            i2 = num2.intValue();
        }
        double d2 = i2;
        if (!(((int) d2) == 0 || (file = hashMap.get(audioEntity.audioKey)) == null)) {
            FileInputStream fileInputStream = new FileInputStream(file);
            try {
                double available = fileInputStream.available();
                Double.isNaN(intValue);
                Double.isNaN(d2);
                Double.isNaN(available);
                long j = (long) ((intValue / d2) * available);
                try {
                    SoundPool soundPool = this.f5634h;
                    th = 0;
                    aVar.b(soundPool != null ? Integer.valueOf(soundPool.load(fileInputStream.getFD(), j, (long) available, 1)) : th);
                    g.e eVar = g.e.f14583a;
                } catch (Throwable th2) {
                    th = th2;
                    try {
                        throw th;
                    } finally {
                        g.h.a.a(fileInputStream, th);
                    }
                }
            } catch (Throwable th3) {
                th = th3;
            }
        }
        return aVar;
    }

    public final File a(File file, byte[] bArr) {
        file.createNewFile();
        new FileOutputStream(file).write(bArr);
        return file;
    }

    public final HashMap<String, File> a(MovieEntity movieEntity) {
        HashMap<String, byte[]> b2 = b(movieEntity);
        HashMap<String, File> hashMap = new HashMap<>();
        if (b2.size() > 0) {
            for (Map.Entry<String, byte[]> entry : b2.entrySet()) {
                File a2 = SVGACache.f5579c.a(entry.getKey());
                String key = entry.getKey();
                File file = a2.exists() ? a2 : null;
                if (file != null) {
                    a2 = file;
                } else {
                    a(a2, entry.getValue());
                }
                hashMap.put(key, a2);
            }
        }
        return hashMap;
    }

    public final void a() {
        SoundPool soundPool = this.f5634h;
        if (soundPool != null) {
            soundPool.release();
        }
        this.f5634h = null;
        this.f5633g = i.a();
        this.f5632f = i.a();
        this.f5635i.clear();
    }
}
