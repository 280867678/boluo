package com.example.boluouitest2zhibo.Fragment.xinlei.service;

//package com.seven.movie.commonservice.permission;

import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;

import kotlin.Metadata;
//import kotlin.collections.CollectionsKt__MutableCollectionsKt;
//import kotlin.collections.CollectionsKt___CollectionsKt;
//import kotlin.collections.ArraysKt___ArraysJvmKt;
//import kotlin.collections.ArraysUtilJVM;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

//@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0015\n\u0002\b\u0003\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000fB\u0005¢\u0006\u0002\u0010\u0002J\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rRB\u0010\u0003\u001a*\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00060\u0004j\u0014\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0006`\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000b¨\u0006\u0010"}, m104d2 = {"Lcom/seven/movie/commonservice/permission/Permission;", "", "()V", "map", "Ljava/util/HashMap;", "", "", "Lkotlin/collections/HashMap;", "getMap", "()Ljava/util/HashMap;", "setMap", "(Ljava/util/HashMap;)V", "obtainPermission", "", "permissionArray", "Companion", "CommonService_release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes10.dex */
public final class Permission {
    public static final Companion Companion = new Companion(null);
    public static final int GROUP_PLAY = 10;
    public static final int LOGIN = 1;
    public static final int VIP = 2;
    @NotNull
    private HashMap<Integer, Integer[]> map = new HashMap<>();

    public Permission() {
        this.map.put(10, new Integer[]{1, 2});
    }

    @NotNull
    public final HashMap<Integer, Integer[]> getMap() {
        return this.map;
    }

    public final void setMap(@NotNull HashMap<Integer, Integer[]> hashMap) {
        Intrinsics.checkNotNullParameter(hashMap, "<set-?>");
        this.map = hashMap;
    }

    @NotNull
    public final int[] obtainPermission(@NotNull int[] permissionArray) {
        int[] intArray;
        Intrinsics.checkNotNullParameter(permissionArray, "permissionArray");
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (int i : permissionArray) {
            if (this.map.containsKey(Integer.valueOf(i))) {
                Integer[] numArr = this.map.get(Integer.valueOf(i));
                boolean z = true;
                if (numArr != null) {
                    if (!(numArr.length == 0)) {
                        z = false;
                    }
                }
                if (!z) {
                    Integer[] it2 = this.map.get(Integer.valueOf(i));
                    if (it2 != null) {
                        Intrinsics.checkNotNullExpressionValue(it2, "it");
                        addAll(linkedHashSet, it2);
                    }
                }
            }
            linkedHashSet.add(Integer.valueOf(i));
        }
        intArray = toIntArray(linkedHashSet);
        return intArray;
    }

    @NotNull
    public static int[] toIntArray(@NotNull Collection<Integer> toIntArray) {
        Intrinsics.checkNotNullParameter(toIntArray, "$this$toIntArray");
        int[] iArr = new int[toIntArray.size()];
        int i = 0;
        for (Integer num : toIntArray) {
            i++;
            iArr[i] = num.intValue();
        }
        return iArr;
    }

    public static <T> boolean addAll(@NotNull Collection<? super T> addAll, @NotNull T[] elements) {
        List asList;
        Intrinsics.checkNotNullParameter(addAll, "$this$addAll");
        Intrinsics.checkNotNullParameter(elements, "elements");
        asList = asList(elements);
        return addAll.addAll(asList);
    }

    @NotNull
    public static <T> List<T> asList(@NotNull T[] asList) {
        Intrinsics.checkNotNullParameter(asList, "$this$asList");
        List<T> asList2 = ArraysUtilJVM.asList(asList);
        Intrinsics.checkNotNullExpressionValue(asList2, "ArraysUtilJVM.asList(this)");
        return asList2;
    }


    //    @Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, m104d2 = {"Lcom/seven/movie/commonservice/permission/Permission$Companion;", "", "()V", "GROUP_PLAY", "", "LOGIN", "VIP", "CommonService_release"}, m103k = 1, m102mv = {1, 4, 0})
    /* loaded from: classes10.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }
}

