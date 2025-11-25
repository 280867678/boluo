package com.slzhibo.library.ui.view.widget.svga;



import android.graphics.Bitmap;
import android.media.AudioAttributes;
import android.media.SoundPool;
import android.os.Build;

import com.slzhibo.library.ui.view.widget.svga.proto.AudioEntity;
import com.slzhibo.library.ui.view.widget.svga.proto.MovieEntity;
import com.slzhibo.library.ui.view.widget.svga.proto.MovieParams;
import com.slzhibo.library.ui.view.widget.svga.proto.SpriteEntity;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

import kotlin.Unit;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

import kotlin.ranges.IntRange;

import okio.ByteString;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONObject;


public final class SVGAVideoEntity {
    private int FPS;
    private boolean antiAlias;
    @NotNull
    private List<SVGAAudioEntity> audioList;
    private int frames;
    @NotNull
    private HashMap<String, Bitmap> imageMap;
    private File mCacheDir;
    private int mFrameHeight;
    private int mFrameWidth;
    @Nullable
    private MovieEntity movieItem;
    @Nullable
    private SoundPool soundPool;
//    @NotNull
//    private List<SVGAVideoSpriteEntity> spriteList;
//    @NotNull
//    private SVGARect videoSize;

    public final boolean getAntiAlias() {
        return this.antiAlias;
    }

    public final void setAntiAlias(boolean z) {
        this.antiAlias = z;
    }

    @Nullable
    public final MovieEntity getMovieItem() {
        return this.movieItem;
    }

    public final void setMovieItem(@Nullable MovieEntity movieEntity) {
        this.movieItem = movieEntity;
    }

//    private final void setVideoSize(SVGARect sVGARect) {
//        this.videoSize = sVGARect;
//    }

    @NotNull
//    public final SVGARect getVideoSize() {
//        return this.videoSize;
//    }

    private final void setFPS(int i) {
        this.FPS = i;
    }

    public final int getFPS() {
        return this.FPS;
    }

    private final void setFrames(int i) {
        this.frames = i;
    }

    public final int getFrames() {
        return this.frames;
    }

//    @NotNull
//    public final List<SVGAVideoSpriteEntity> getSpriteList$TomatoLiveLibrary_zmRelease() {
//        return this.spriteList;
//    }
//
//    public final void setSpriteList$TomatoLiveLibrary_zmRelease(@NotNull List<SVGAVideoSpriteEntity> list) {
//        Intrinsics.checkParameterIsNotNull(list, "<set-?>");
//        this.spriteList = list;
//    }

    @NotNull
    public final List<SVGAAudioEntity> getAudioList$TomatoLiveLibrary_zmRelease() {
        return this.audioList;
    }

    public final void setAudioList$TomatoLiveLibrary_zmRelease(@NotNull List<SVGAAudioEntity> list) {
        Intrinsics.checkParameterIsNotNull(list, "<set-?>");
        this.audioList = list;
    }

    @Nullable
    public final SoundPool getSoundPool$TomatoLiveLibrary_zmRelease() {
        return this.soundPool;
    }

    public final void setSoundPool$TomatoLiveLibrary_zmRelease(@Nullable SoundPool soundPool) {
        this.soundPool = soundPool;
    }

    @NotNull
    public final HashMap<String, Bitmap> getImageMap$TomatoLiveLibrary_zmRelease() {
        return this.imageMap;
    }

    public final void setImageMap$TomatoLiveLibrary_zmRelease(@NotNull HashMap<String, Bitmap> hashMap) {
        Intrinsics.checkParameterIsNotNull(hashMap, "<set-?>");
        this.imageMap = hashMap;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SVGAVideoEntity(@NotNull JSONObject json, @NotNull File cacheDir) {
        this(json, cacheDir, 0, 0);
        Intrinsics.checkParameterIsNotNull(json, "json");
        Intrinsics.checkParameterIsNotNull(cacheDir, "cacheDir");
    }

    public SVGAVideoEntity(@NotNull JSONObject json, @NotNull File cacheDir, int i, int i2) {
//        List<SVGAVideoSpriteEntity> emptyList;
        List<SVGAAudioEntity> emptyList2;
        Intrinsics.checkParameterIsNotNull(json, "json");
        Intrinsics.checkParameterIsNotNull(cacheDir, "cacheDir");
        this.antiAlias = true;
//        this.videoSize = new SVGARect(0.0d, 0.0d, 0.0d, 0.0d);
        this.FPS = 15;
//        emptyList = CollectionsKt__CollectionsKt.emptyList();
//        this.spriteList = emptyList;
//        emptyList2 = CollectionsKt__CollectionsKt.emptyList();
//        this.audioList = emptyList2;
        this.imageMap = new HashMap<>();
        this.mFrameWidth = i;
        this.mFrameHeight = i2;
        this.mCacheDir = cacheDir;
        JSONObject optJSONObject = json.optJSONObject("movie");
        if (optJSONObject != null) {
            setupByJson(optJSONObject);
            try {
                parserImages(json);
            } catch (Exception e) {
                e.printStackTrace();
            } catch (OutOfMemoryError e2) {
                e2.printStackTrace();
            }
            resetSprites(json);
        }
    }

    private final void setupByJson(JSONObject jSONObject) {
        JSONObject optJSONObject = jSONObject.optJSONObject("viewBox");
        if (optJSONObject != null) {
//            this.videoSize = new SVGARect(0.0d, 0.0d, optJSONObject.optDouble("width", 0.0d), optJSONObject.optDouble("height", 0.0d));
        }
        this.FPS = jSONObject.optInt("fps", 20);
        this.frames = jSONObject.optInt("frames", 0);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SVGAVideoEntity(@NotNull MovieEntity entity, @NotNull File cacheDir) {
        this(entity, cacheDir, 0, 0);
        Intrinsics.checkParameterIsNotNull(entity, "entity");
        Intrinsics.checkParameterIsNotNull(cacheDir, "cacheDir");
    }

    public SVGAVideoEntity(@NotNull MovieEntity entity, @NotNull File cacheDir, int i, int i2) {
//        List<SVGAVideoSpriteEntity> emptyList;
        List<SVGAAudioEntity> emptyList2;
        Intrinsics.checkParameterIsNotNull(entity, "entity");
        Intrinsics.checkParameterIsNotNull(cacheDir, "cacheDir");
        this.antiAlias = true;
//        this.videoSize = new SVGARect(0.0d, 0.0d, 0.0d, 0.0d);
        this.FPS = 15;
//        emptyList = CollectionsKt__CollectionsKt.emptyList();
//        this.spriteList = emptyList;
//        emptyList2 = CollectionsKt__CollectionsKt.emptyList();
//        this.audioList = emptyList2;
        this.imageMap = new HashMap<>();
        this.mFrameWidth = i;
        this.mFrameHeight = i2;
        this.mCacheDir = cacheDir;
        this.movieItem = entity;
        MovieParams movieParams = entity.params;
        if (movieParams != null) {
            setupByMovie(movieParams);
        }
        try {
            parserImages(entity);
        } catch (Exception e) {
            e.printStackTrace();
        } catch (OutOfMemoryError e2) {
            e2.printStackTrace();
        }
        resetSprites(entity);
    }

    private final void setupByMovie(MovieParams movieParams) {
//        Float f = movieParams.viewBoxWidth;
//        float f2 = 0.0f;
//        double floatValue = f != null ? f.floatValue() : 0.0f;
//        Float f3 = movieParams.viewBoxHeight;
//        if (f3 != null) {
//            f2 = f3.floatValue();
//        }
//        this.videoSize = new SVGARect(0.0d, 0.0d, floatValue, f2);
//        Integer num = movieParams.fps;
//        this.FPS = num != null ? num.intValue() : 20;
//        Integer num2 = movieParams.frames;
//        this.frames = num2 != null ? num2.intValue() : 0;
    }

    public final void prepare$TomatoLiveLibrary_zmRelease(@NotNull Function0<Unit> callback) {
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        MovieEntity movieEntity = this.movieItem;
        if (movieEntity == null) {
            callback.invoke();
            return;
        }
        if (movieEntity == null) {
            Intrinsics.throwNpe();
        }
//        setupAudios(movieEntity, new SVGAVideoEntity$prepare$1(callback));
    }

    private final void parserImages(JSONObject jSONObject) {
        String replace$default;
        JSONObject optJSONObject = jSONObject.optJSONObject("images");
        if (optJSONObject != null) {
            Iterator<String> keys = optJSONObject.keys();
            Intrinsics.checkExpressionValueIsNotNull(keys, "imgJson.keys()");
            while (keys.hasNext()) {
//                String imgKey = keys.next();
//                String obj = optJSONObject.get(imgKey).toString();
//                Intrinsics.checkExpressionValueIsNotNull(imgKey, "imgKey");
//                String generateBitmapFilePath = generateBitmapFilePath(obj, imgKey);
//                if (!(generateBitmapFilePath.length() == 0)) {
//                    replace$default = StringsKt__StringsJVMKt.replace$default(imgKey, ".matte", "", false, 4, (Object) null);
//                    Bitmap createBitmap = createBitmap(generateBitmapFilePath);
//                    if (createBitmap != null) {
//                        this.imageMap.put(replace$default, createBitmap);
//                    }
//                } else {
//                    return;
//                }
            }
        }
    }

    private final String generateBitmapFilePath(String str, String str2) {
        String str3 = this.mCacheDir.getAbsolutePath() + "/" + str;
        String str4 = str3 + ".png";
        String str5 = this.mCacheDir.getAbsolutePath() + "/" + str2 + ".png";
        return new File(str3).exists() ? str3 : new File(str4).exists() ? str4 : new File(str5).exists() ? str5 : "";
    }

    private final Bitmap createBitmap(String str) {
//        return SVGABitmapFileDecoder.INSTANCE.decodeBitmapFrom(str, this.mFrameWidth, this.mFrameHeight);
        return null;
    }

    private final void parserImages(MovieEntity movieEntity) {
//        Set<Map.Entry<String, ByteString>> entrySet;
//        List<Byte> slice;
//        Map<String, ByteString> map = movieEntity.images;
//        if (map != null && (entrySet = map.entrySet()) != null) {
//            Iterator<T> it2 = entrySet.iterator();
//            while (it2.hasNext()) {
//                Map.Entry entry = (Map.Entry) it2.next();
//                byte[] byteArray = ((ByteString) entry.getValue()).toByteArray();
//                Intrinsics.checkExpressionValueIsNotNull(byteArray, "byteArray");
//                if (byteArray.length >= 4) {
//                    slice = ArraysKt___ArraysKt.slice(byteArray, new IntRange(0, 3));
//                    if (slice.get(0).byteValue() != 73 || slice.get(1).byteValue() != 68 || slice.get(2).byteValue() != 51) {
//                        String utf8 = ((ByteString) entry.getValue()).utf8();
//                        Intrinsics.checkExpressionValueIsNotNull(utf8, "entry.value.utf8()");
//                        Object key = entry.getKey();
//                        Intrinsics.checkExpressionValueIsNotNull(key, "entry.key");
//                        Bitmap createBitmap = createBitmap(byteArray, generateBitmapFilePath(utf8, (String) key));
//                        if (createBitmap != null) {
//                            AbstractMap abstractMap = this.imageMap;
//                            Object key2 = entry.getKey();
//                            Intrinsics.checkExpressionValueIsNotNull(key2, "entry.key");
//                            abstractMap.put(key2, createBitmap);
//                        }
//                    }
//                }
//            }
//        }
    }

    private final Bitmap createBitmap(byte[] bArr, String str) {
//        Bitmap decodeBitmapFrom = SVGABitmapByteArrayDecoder.INSTANCE.decodeBitmapFrom(bArr, this.mFrameWidth, this.mFrameHeight);
//        return decodeBitmapFrom != null ? decodeBitmapFrom : createBitmap(str);
        return null;
    }

    private final void resetSprites(JSONObject jSONObject) {
//        List<SVGAVideoSpriteEntity> list;
//        ArrayList arrayList = new ArrayList();
//        JSONArray optJSONArray = jSONObject.optJSONArray("sprites");
//        if (optJSONArray != null) {
//            int length = optJSONArray.length();
//            for (int i = 0; i < length; i++) {
//                JSONObject optJSONObject = optJSONArray.optJSONObject(i);
//                if (optJSONObject != null) {
//                    arrayList.add(new SVGAVideoSpriteEntity(optJSONObject));
//                }
//            }
//        }
//        list = CollectionsKt___CollectionsKt.toList(arrayList);
//        this.spriteList = list;
    }

    private final void resetSprites(MovieEntity movieEntity) {
//        List<SVGAVideoSpriteEntity> list;
        int collectionSizeOrDefault;
        List<SpriteEntity> list2 = movieEntity.sprites;
        if (list2 != null) {
//            collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10);
//            list = new ArrayList<>(collectionSizeOrDefault);
//            for (SpriteEntity it2 : list2) {
//                Intrinsics.checkExpressionValueIsNotNull(it2, "it");
//                list.add(new SVGAVideoSpriteEntity(it2));
//            }
        } else {
//            list = CollectionsKt__CollectionsKt.emptyList();
        }
//        this.spriteList = list;
    }

    private final void setupAudios(MovieEntity movieEntity, Function0<Unit> function0) throws FileNotFoundException {
        int collectionSizeOrDefault;
        List<AudioEntity> list = movieEntity.audios;
        if (list == null || list.isEmpty()) {
            function0.invoke();
            return;
        }
        setupSoundPool(movieEntity, function0);
        HashMap<String, File> generateAudioFileMap = generateAudioFileMap(movieEntity);
        List<AudioEntity> list2 = movieEntity.audios;
//        collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10);
//        ArrayList arrayList = new ArrayList(collectionSizeOrDefault);
//        for (AudioEntity audio : list2) {
//            Intrinsics.checkExpressionValueIsNotNull(audio, "audio");
//            arrayList.add(createSvgaAudioEntity(audio, generateAudioFileMap));
//        }
//        this.audioList = arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v9, types: [java.lang.Throwable] */
    private final SVGAAudioEntity createSvgaAudioEntity(AudioEntity audioEntity, HashMap<String, File> hashMap) throws FileNotFoundException {
        File file;
        Throwable th = null;
        SVGAAudioEntity sVGAAudioEntity = new SVGAAudioEntity(audioEntity);
        Integer num = audioEntity.startTime;
        int i = 0;
        double intValue = num != null ? num.intValue() : 0;
        Integer num2 = audioEntity.totalTime;
        if (num2 != null) {
            i = num2.intValue();
        }
        double d = i;
        if (!(((int) d) == 0 || (file = hashMap.get(audioEntity.audioKey)) == null)) {
            FileInputStream fileInputStream = new FileInputStream(file);
            try {
                double available = fileInputStream.available();
                Double.isNaN(intValue);
                Double.isNaN(d);
                Double.isNaN(available);
                long j = (long) ((intValue / d) * available);
                try {
                    SoundPool soundPool = this.soundPool;
//                    th = 0;
//                    sVGAAudioEntity.setSoundID(soundPool != null ? Integer.valueOf(soundPool.load(fileInputStream.getFD(), j, (long) available, 1)) : th);
                    Unit unit = Unit.INSTANCE;
                } catch (Throwable th2) {
                    th = th2;
                    try {
                        throw th;
                    } finally {
//                        CloseableKt.closeFinally(fileInputStream, th);
                    }
                }
            } catch (Throwable th3) {
                th = th3;
            }
        }
        return sVGAAudioEntity;
    }

    private final File generateAudioFile(File file, byte[] bArr) {
//        file.createNewFile();
//        new FileOutputStream(file).write(bArr);
        return file;
    }

    private final HashMap<String, File> generateAudioFileMap(MovieEntity movieEntity) {
        HashMap<String, byte[]> generateAudioMap = generateAudioMap(movieEntity);
        HashMap<String, File> hashMap = new HashMap<>();
        if (generateAudioMap.size() > 0) {
            for (Map.Entry<String, byte[]> entry : generateAudioMap.entrySet()) {
//                File buildAudioFile = SVGACache.INSTANCE.buildAudioFile(entry.getKey());
//                String key = entry.getKey();
//                File file = buildAudioFile.exists() ? buildAudioFile : null;
//                if (file == null) {
//                    file = generateAudioFile(buildAudioFile, entry.getValue());
//                }
//                hashMap.put(key, file);
            }
        }
        return hashMap;
    }

    private final HashMap<String, byte[]> generateAudioMap(MovieEntity movieEntity) {
        Set<Map.Entry<String, ByteString>> entrySet;
        List<Byte> slice;
        HashMap<String, byte[]> hashMap = new HashMap<>();
        Map<String, ByteString> map = movieEntity.images;
        if (!(map == null || (entrySet = map.entrySet()) == null)) {
//            Iterator<T> it2 = entrySet.iterator();
//            while (it2.hasNext()) {
////                Map.Entry entry = (Map.Entry) it2.next();
//                String imageKey = (String) entry.getKey();
//                byte[] byteArray = ((ByteString) entry.getValue()).toByteArray();
//                Intrinsics.checkExpressionValueIsNotNull(byteArray, "byteArray");
//                if (byteArray.length >= 4) {
////                    slice = ArraysKt___ArraysKt.slice(byteArray, new IntRange(0, 3));
//                    if (slice.get(0).byteValue() == 73 && slice.get(1).byteValue() == 68 && slice.get(2).byteValue() == 51) {
//                        Intrinsics.checkExpressionValueIsNotNull(imageKey, "imageKey");
//                        hashMap.put(imageKey, byteArray);
//                    }
//                }
//            }
        }
        return hashMap;
    }

    private final void setupSoundPool(final MovieEntity movieEntity, final Function0<Unit> function0) {
        final Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = 0;
        this.soundPool = generateSoundPool(movieEntity);
        SoundPool soundPool = this.soundPool;
        if (soundPool != null) {
            soundPool.setOnLoadCompleteListener(new SoundPool.OnLoadCompleteListener() { // from class: com.slzhibo.library.ui.view.widget.svga.SVGAVideoEntity$setupSoundPool$1
                @Override // android.media.SoundPool.OnLoadCompleteListener
                public final void onLoadComplete(SoundPool soundPool2, int i, int i2) {
//                    Ref.IntRef intRef2 = Ref.IntRef.this;
//                    intRef2.element++;
//                    int i3 = intRef2.element;
                    List<AudioEntity> list = movieEntity.audios;
                    Intrinsics.checkExpressionValueIsNotNull(list, "entity.audios");
//                    if (i3 >= list.size()) {
//                        function0.invoke();
//                    }
                }
            });
        }
    }

    private final SoundPool generateSoundPool(MovieEntity movieEntity) {
        int coerceAtMost;
        int coerceAtMost2;
        if (Build.VERSION.SDK_INT >= 21) {
            SoundPool.Builder audioAttributes = new SoundPool.Builder().setAudioAttributes(new AudioAttributes.Builder().setUsage(AudioAttributes.USAGE_MEDIA).build());
            List<AudioEntity> list = movieEntity.audios;
            Intrinsics.checkExpressionValueIsNotNull(list, "entity.audios");
//            coerceAtMost2 = RangesKt___RangesKt.coerceAtMost(12, list.size());
//            return audioAttributes.setMaxStreams(coerceAtMost2).build();
        }
        List<AudioEntity> list2 = movieEntity.audios;
        Intrinsics.checkExpressionValueIsNotNull(list2, "entity.audios");
//        coerceAtMost = RangesKt___RangesKt.coerceAtMost(12, list2.size());
//        return new SoundPool(coerceAtMost, 3, 0);
        return null;
    }

    public final void clear() {
        List<SVGAAudioEntity> emptyList;
//        List<SVGAVideoSpriteEntity> emptyList2;
        SoundPool soundPool = this.soundPool;
        if (soundPool != null) {
            soundPool.release();
        }
        this.soundPool = null;
//        emptyList = CollectionsKt__CollectionsKt.emptyList();
//        this.audioList = emptyList;
//        emptyList2 = CollectionsKt__CollectionsKt.emptyList();
//        this.spriteList = emptyList2;
        this.imageMap.clear();
    }
}

