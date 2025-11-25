package com.slzhibo.library.ui.view.widget.svga;

import android.graphics.Bitmap;
import android.media.AudioAttributes;
import android.media.SoundPool;
import android.os.Build;
import com.slzhibo.library.ui.view.widget.svga.bitmap.SVGABitmapByteArrayDecoder;
import com.slzhibo.library.ui.view.widget.svga.bitmap.SVGABitmapFileDecoder;
import com.slzhibo.library.ui.view.widget.svga.entities.SVGAAudioEntity;
import com.slzhibo.library.ui.view.widget.svga.entities.SVGAVideoSpriteEntity;
import com.slzhibo.library.ui.view.widget.svga.proto.AudioEntity;
import com.slzhibo.library.ui.view.widget.svga.proto.MovieEntity;
import com.slzhibo.library.ui.view.widget.svga.proto.MovieParams;
import com.slzhibo.library.ui.view.widget.svga.proto.SpriteEntity;
import com.slzhibo.library.ui.view.widget.svga.utils.SVGARect;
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
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt__StringsJVMKt;
import okio.ByteString;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: SVGAVideoEntity.kt */
public final class SVGAVideoEntity {
    private int FPS = 15;
    private boolean antiAlias = true;
    private List<SVGAAudioEntity> audioList = CollectionsKt__CollectionsKt.emptyList();
    private int frames;
    private final HashMap<String, Bitmap> imageMap = new HashMap<>();
    private final File mCacheDir;
    private final int mFrameHeight;
    private final int mFrameWidth;
    private MovieEntity movieItem;
    private SoundPool soundPool;
    private List<SVGAVideoSpriteEntity> spriteList = CollectionsKt__CollectionsKt.emptyList();
    private SVGARect videoSize = new SVGARect(0.0d, 0.0d, 0.0d, 0.0d);

    public final boolean getAntiAlias() {
        return this.antiAlias;
    }

    public final void setAntiAlias(boolean z) {
        this.antiAlias = z;
    }

    public final SVGARect getVideoSize() {
        return this.videoSize;
    }

    public final int getFPS() {
        return this.FPS;
    }

    public final int getFrames() {
        return this.frames;
    }

    public final List<SVGAVideoSpriteEntity> getSpriteList$SLLiveLibrary_release() {
        return this.spriteList;
    }

    public final List<SVGAAudioEntity> getAudioList$SLLiveLibrary_release() {
        return this.audioList;
    }

    public final SoundPool getSoundPool$SLLiveLibrary_release() {
        return this.soundPool;
    }

    public final HashMap<String, Bitmap> getImageMap$SLLiveLibrary_release() {
        return this.imageMap;
    }

    public SVGAVideoEntity(JSONObject jSONObject, File file, int i, int i2) {
        Intrinsics.checkParameterIsNotNull(jSONObject, "json");
        Intrinsics.checkParameterIsNotNull(file, "cacheDir");
        this.mFrameWidth = i;
        this.mFrameHeight = i2;
        this.mCacheDir = file;
        JSONObject optJSONObject = jSONObject.optJSONObject("movie");
        if (optJSONObject != null) {
            setupByJson(optJSONObject);
            try {
                parserImages(jSONObject);
            } catch (Exception e) {
                e.printStackTrace();
            } catch (OutOfMemoryError e2) {
                e2.printStackTrace();
            }
            resetSprites(jSONObject);
        }
    }

    private final void setupByJson(JSONObject jSONObject) {
        JSONObject optJSONObject = jSONObject.optJSONObject("viewBox");
        if (optJSONObject != null) {
            this.videoSize = new SVGARect(0.0d, 0.0d, optJSONObject.optDouble("width", 0.0d), optJSONObject.optDouble("height", 0.0d));
        }
        this.FPS = jSONObject.optInt("fps", 20);
        this.frames = jSONObject.optInt("frames", 0);
    }

    public SVGAVideoEntity(MovieEntity movieEntity, File file, int i, int i2) {
        Intrinsics.checkParameterIsNotNull(movieEntity, "entity");
        Intrinsics.checkParameterIsNotNull(file, "cacheDir");
        this.mFrameWidth = i;
        this.mFrameHeight = i2;
        this.mCacheDir = file;
        this.movieItem = movieEntity;
        MovieParams movieParams = movieEntity.params;
        if (movieParams != null) {
            setupByMovie(movieParams);
        }
        try {
            parserImages(movieEntity);
        } catch (Exception e) {
            e.printStackTrace();
        } catch (OutOfMemoryError e2) {
            e2.printStackTrace();
        }
        resetSprites(movieEntity);
    }

    private final void setupByMovie(MovieParams movieParams) {
        Float f = movieParams.viewBoxWidth;
        float f2 = 0.0f;
        double floatValue = (double) (f != null ? f.floatValue() : 0.0f);
        Float f3 = movieParams.viewBoxHeight;
        if (f3 != null) {
            f2 = f3.floatValue();
        }
        this.videoSize = new SVGARect(0.0d, 0.0d, floatValue, (double) f2);
        Integer num = movieParams.fps;
        this.FPS = num != null ? num.intValue() : 20;
        Integer num2 = movieParams.frames;
        this.frames = num2 != null ? num2.intValue() : 0;
    }

    public final void prepare$SLLiveLibrary_release(Function0<Unit> function0) {
        Intrinsics.checkParameterIsNotNull(function0, "callback");
        MovieEntity movieEntity = this.movieItem;
        if (movieEntity == null) {
            function0.invoke();
        } else if (movieEntity != null) {
            setupAudios(movieEntity, new SVGAVideoEntity$prepare$1(function0));
        } else {
            Intrinsics.throwNpe();
            throw null;
        }
    }

    private final void parserImages(JSONObject jSONObject) {
        JSONObject optJSONObject = jSONObject.optJSONObject("images");
        if (optJSONObject != null) {
            Iterator<String> keys = optJSONObject.keys();
            Intrinsics.checkExpressionValueIsNotNull(keys, "imgJson.keys()");
            while (keys.hasNext()) {
                String next = keys.next();
                String obj = optJSONObject.get(next).toString();
                Intrinsics.checkExpressionValueIsNotNull(next, "imgKey");
                String generateBitmapFilePath = generateBitmapFilePath(obj, next);
                if (!(generateBitmapFilePath.length() == 0)) {
                    String str = StringsKt__StringsJVMKt.replace$default(next, ".matte", "", false, 4, null);
                    Bitmap createBitmap = createBitmap(generateBitmapFilePath);
                    if (createBitmap != null) {
                        this.imageMap.put(str, createBitmap);
                    }
                } else {
                    return;
                }
            }
        }
    }

    private final String generateBitmapFilePath(String str, String str2) {
        String str3 = this.mCacheDir.getAbsolutePath() + "/" + str;
        String str4 = str3 + ".png";
        String str5 = this.mCacheDir.getAbsolutePath() + "/" + str2 + ".png";
        if (new File(str3).exists()) {
            return str3;
        }
        if (new File(str4).exists()) {
            return str4;
        }
        return new File(str5).exists() ? str5 : "";
    }

    private final Bitmap createBitmap(String str) {
        return SVGABitmapFileDecoder.INSTANCE.decodeBitmapFrom(str, this.mFrameWidth, this.mFrameHeight);
    }

    private final void parserImages(MovieEntity movieEntity) {
        Set<Map.Entry<String, ByteString>> entrySet;
        Map<String, ByteString> map = movieEntity.images;
        if (!(map == null || (entrySet = map.entrySet()) == null)) {
            for (T t : entrySet) {
                byte[] byteArray = ((ByteString) t.getValue()).toByteArray();
                Intrinsics.checkExpressionValueIsNotNull(byteArray, "byteArray");
                if (byteArray.length >= 4) {
                    List<Byte> list = ArraysKt___ArraysKt.slice(byteArray, new IntRange(0, 3));
                    if (list.get(0).byteValue() != 73 || list.get(1).byteValue() != 68 || list.get(2).byteValue() != 51) {
                        String utf8 = ((ByteString) t.getValue()).utf8();
                        Intrinsics.checkExpressionValueIsNotNull(utf8, "entry.value.utf8()");
                        Object key = t.getKey();
                        Intrinsics.checkExpressionValueIsNotNull(key, "entry.key");
                        Bitmap createBitmap = createBitmap(byteArray, generateBitmapFilePath(utf8, (String) key));
                        if (createBitmap != null) {
                            AbstractMap abstractMap = this.imageMap;
                            Object key2 = t.getKey();
                            Intrinsics.checkExpressionValueIsNotNull(key2, "entry.key");
                            abstractMap.put(key2, createBitmap);
                        }
                    }
                }
            }
        }
    }

    private final Bitmap createBitmap(byte[] bArr, String str) {
        Bitmap decodeBitmapFrom = SVGABitmapByteArrayDecoder.INSTANCE.decodeBitmapFrom(bArr, this.mFrameWidth, this.mFrameHeight);
        return decodeBitmapFrom != null ? decodeBitmapFrom : createBitmap(str);
    }

    private final void resetSprites(JSONObject jSONObject) {
        ArrayList arrayList = new ArrayList();
        JSONArray optJSONArray = jSONObject.optJSONArray("sprites");
        if (optJSONArray != null) {
            int length = optJSONArray.length();
            for (int i = 0; i < length; i++) {
                JSONObject optJSONObject = optJSONArray.optJSONObject(i);
                if (optJSONObject != null) {
                    arrayList.add(new SVGAVideoSpriteEntity(optJSONObject));
                }
            }
        }
        this.spriteList = CollectionsKt___CollectionsKt.toList(arrayList);
    }

    private final void resetSprites(MovieEntity movieEntity) {
        List<SVGAVideoSpriteEntity> list;
        List<SpriteEntity> list2 = movieEntity.sprites;
        if (list2 != null) {
            list = new ArrayList<>(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
            for (T t : list2) {
                Intrinsics.checkExpressionValueIsNotNull(t, "it");
                list.add(new SVGAVideoSpriteEntity((SpriteEntity) t));
            }
        } else {
            list = CollectionsKt__CollectionsKt.emptyList();
        }
        this.spriteList = list;
    }

    private final void setupAudios(MovieEntity movieEntity, Function0<Unit> function0) {
        List<AudioEntity> list = movieEntity.audios;
        if (list == null || list.isEmpty()) {
            function0.invoke();
            return;
        }
        setupSoundPool(movieEntity, function0);
        HashMap<String, File> generateAudioFileMap = generateAudioFileMap(movieEntity);
        List<AudioEntity> list2 = movieEntity.audios;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
        for (T t : list2) {
            Intrinsics.checkExpressionValueIsNotNull(t, "audio");
            arrayList.add(createSvgaAudioEntity(t, generateAudioFileMap));
        }
        this.audioList = arrayList;
    }

    private final SVGAAudioEntity createSvgaAudioEntity(AudioEntity audioEntity, HashMap<String, File> hashMap) {
        Throwable th;
        SVGAAudioEntity sVGAAudioEntity = new SVGAAudioEntity(audioEntity);
        Integer num = audioEntity.startTime;
        int i = 0;
        double intValue = (double) (num != null ? num.intValue() : 0);
        Integer num2 = audioEntity.totalTime;
        if (num2 != null) {
            i = num2.intValue();
        }
        double d = (double) i;
        if (((int) d) == 0) {
            return sVGAAudioEntity;
        }
        File file = hashMap.get(audioEntity.audioKey);
        if (file != null) {
            FileInputStream fileInputStream = new FileInputStream(file);
            try {
                double available = (double) fileInputStream.available();
                long j = (long) ((intValue / d) * available);
                try {
                    SoundPool soundPool2 = this.soundPool;
                    sVGAAudioEntity.setSoundID(soundPool2 != null ? Integer.valueOf(soundPool2.load(fileInputStream.getFD(), j, (long) available, 1)) : null);
                    Unit unit = Unit.INSTANCE;
                    CloseableKt.closeFinally(fileInputStream, null);
                } catch (Throwable th2) {
                    th = th2;
                    try {
                        throw th;
                    } catch (Throwable th3) {
                        CloseableKt.closeFinally(fileInputStream, th);
                        throw th3;
                    }
                }
            } catch (Throwable th4) {
                th = th4;
                throw th;
            }
        }
        return sVGAAudioEntity;
    }

    private final File generateAudioFile(File file, byte[] bArr) {
        file.createNewFile();
        new FileOutputStream(file).write(bArr);
        return file;
    }

    private final HashMap<String, File> generateAudioFileMap(MovieEntity movieEntity) {
        HashMap<String, byte[]> generateAudioMap = generateAudioMap(movieEntity);
        HashMap<String, File> hashMap = new HashMap<>();
        if (generateAudioMap.size() > 0) {
            for (Map.Entry<String, byte[]> entry : generateAudioMap.entrySet()) {
                File buildAudioFile = SVGACache.INSTANCE.buildAudioFile(entry.getKey());
                String key = entry.getKey();
                File file = buildAudioFile.exists() ? buildAudioFile : null;
                if (file != null) {
                    buildAudioFile = file;
                } else {
                    generateAudioFile(buildAudioFile, entry.getValue());
                }
                hashMap.put(key, buildAudioFile);
            }
        }
        return hashMap;
    }

    private final HashMap<String, byte[]> generateAudioMap(MovieEntity movieEntity) {
        Set<Map.Entry<String, ByteString>> entrySet;
        HashMap<String, byte[]> hashMap = new HashMap<>();
        Map<String, ByteString> map = movieEntity.images;
        if (!(map == null || (entrySet = map.entrySet()) == null)) {
            for (T t : entrySet) {
                String str = (String) t.getKey();
                byte[] byteArray = ((ByteString) t.getValue()).toByteArray();
                Intrinsics.checkExpressionValueIsNotNull(byteArray, "byteArray");
                if (byteArray.length >= 4) {
                    List<Byte> list = ArraysKt___ArraysKt.slice(byteArray, new IntRange(0, 3));
                    if (list.get(0).byteValue() == 73 && list.get(1).byteValue() == 68 && list.get(2).byteValue() == 51) {
                        Intrinsics.checkExpressionValueIsNotNull(str, "imageKey");
                        hashMap.put(str, byteArray);
                    }
                }
            }
        }
        return hashMap;
    }

    private final void setupSoundPool(MovieEntity movieEntity, Function0<Unit> function0) {
        Ref$IntRef ref$IntRef = new Ref$IntRef();
        ref$IntRef.element = 0;
        this.soundPool = generateSoundPool(movieEntity);
        SoundPool soundPool2 = this.soundPool;
        if (soundPool2 != null) {
            soundPool2.setOnLoadCompleteListener(new SVGAVideoEntity$setupSoundPool$1(ref$IntRef, movieEntity, function0));
        }
    }

    private final SoundPool generateSoundPool(MovieEntity movieEntity) {
        if (Build.VERSION.SDK_INT >= 21) {
            SoundPool.Builder audioAttributes = new SoundPool.Builder().setAudioAttributes(new AudioAttributes.Builder().setUsage(1).build());
            List<AudioEntity> list = movieEntity.audios;
            Intrinsics.checkExpressionValueIsNotNull(list, "entity.audios");
            return audioAttributes.setMaxStreams(RangesKt.coerceAtMost(12, list.size())).build();
        }
        List<AudioEntity> list2 = movieEntity.audios;
        Intrinsics.checkExpressionValueIsNotNull(list2, "entity.audios");
        return new SoundPool(RangesKt.coerceAtMost(12, list2.size()), 3, 0);
    }

    public final void clear() {
        SoundPool soundPool2 = this.soundPool;
        if (soundPool2 != null) {
            soundPool2.release();
        }
        this.soundPool = null;
        this.audioList = CollectionsKt__CollectionsKt.emptyList();
        this.spriteList = CollectionsKt__CollectionsKt.emptyList();
        this.imageMap.clear();
    }
}
