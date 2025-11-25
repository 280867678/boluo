package com.example.boluouitest2zhibo.Fragment.xinlei.bean;


import com.blankj.utilcode.util.GsonUtils;
import com.example.boluouitest2zhibo.Fragment.xinlei.LiveManager.SessionManager;
import com.example.boluouitest2zhibo.Fragment.xinlei.utils.StringUtils;
import com.google.gson.reflect.TypeToken;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public final class PlayerUserLine {
//    public static final Companion Companion = new Companion(null);
//    @NotNull
//    public static final String PLAYER_USER_LINE = "player_user_line";
//    public static final int USER_CDN = 4;
//    public static final int USER_IPFS = 3;
//    public static final int USER_NORMAL = 0;
//    public static final int USER_SVIP = 2;
//    public static final int USER_VIP = 1;
//    private int itemId = -1;
//    @NotNull
//    private String itemName = "";
//    private boolean itemSelect;
//
//    public final int getItemId() {
//        return this.itemId;
//    }
//
//    public final void setItemId(int i) {
//        this.itemId = i;
//    }
//
//    @NotNull
//    public final String getItemName() {
//        return this.itemName;
//    }
//
//    public final void setItemName(@NotNull String str) {
//        Intrinsics.checkNotNullParameter(str, "<set-?>");
//        this.itemName = str;
//    }
//
//    public final boolean getItemSelect() {
//        return this.itemSelect;
//    }
//
//    public final void setItemSelect(boolean z) {
//        this.itemSelect = z;
//    }
//
//
//    public static final class Companion {
//        private Companion() {
//        }
//
//        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
//            this();
//        }
//    }
//
//    private final List<PlayerUserLine> initUserLine() {
//        ArrayList arrayList = new ArrayList();
//        IPFSManager instance = IPFSManager.getInstance();
//        Intrinsics.checkNotNullExpressionValue(instance, "IPFSManager.getInstance()");
//        if (instance.isInit()) {
//            PlayerUserLine playerUserLine = new PlayerUserLine();
//            playerUserLine.itemId = 3;
//            playerUserLine.itemName = "IPFS";
//            playerUserLine.itemSelect = false;
//            arrayList.add(playerUserLine);
//        }
//        PlayerUserLine playerUserLine2 = new PlayerUserLine();
//        playerUserLine2.itemId = 4;
//        playerUserLine2.itemName = "CDN";
//        playerUserLine2.itemSelect = false;
//        arrayList.add(playerUserLine2);
//        return arrayList;
//    }
//
//    @NotNull
//    public final List<PlayerUserLine> getUserLine() {
//        List<PlayerUserLine> mutableList;
//        String commonCache = SessionManager.getDefault().getCommonCache(PLAYER_USER_LINE);
//        if (StringUtils.isEmpty(commonCache)) {
//            List<PlayerUserLine> initUserLine = initUserLine();
//            SessionManager.getDefault().putCommonCache(PLAYER_USER_LINE, GsonUtils.toJson(initUserLine));
//            return initUserLine;
//        }
//        List userLines = (List) GsonUtils.fromJson(commonCache, new TypeToken<List<? extends PlayerUserLine>>() { // from class: com.seven.movie.commonservice.player.bean.PlayerUserLine$getUserLine$userLines$1
//        }.getType());
//        Intrinsics.checkNotNullExpressionValue(userLines, "userLines");
//        mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) userLines);
//        return mutableList;
//    }
//
//    @NotNull
//    public final List<PlayerUserLine> getUserLine(@NotNull String videoUrl) {
//        List<PlayerUserLine> mutableList;
//        Intrinsics.checkNotNullParameter(videoUrl, "videoUrl");
//        String commonCache = SessionManager.getDefault().getCommonCache(PLAYER_USER_LINE);
//        if (StringUtils.isEmpty(commonCache)) {
//            List<PlayerUserLine> initUserLine = initUserLine(videoUrl);
//            SessionManager.getDefault().putCommonCache(PLAYER_USER_LINE, GsonUtils.toJson(initUserLine));
//            return initUserLine;
//        }
//        List userLines = (List) GsonUtils.fromJson(commonCache, new TypeToken<List<? extends PlayerUserLine>>() { // from class: com.seven.movie.commonservice.player.bean.PlayerUserLine$getUserLine$userLines$2
//        }.getType());
//        Intrinsics.checkNotNullExpressionValue(userLines, "userLines");
//        mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) userLines);
//        return mutableList;
//    }
//
//    private final List<PlayerUserLine> initUserLine(String str) {
//        ArrayList arrayList = new ArrayList();
//        PlayerUserLine playerUserLine = new PlayerUserLine();
//        playerUserLine.itemId = 4;
//        playerUserLine.itemName = "线路一";
//        playerUserLine.itemSelect = true;
//        arrayList.add(playerUserLine);
//        if (IPFSManager.getInstance().hasIpfs(str)) {
//            PlayerUserLine playerUserLine2 = new PlayerUserLine();
//            playerUserLine2.itemId = 3;
//            playerUserLine2.itemName = "线路二";
//            playerUserLine2.itemSelect = false;
//            arrayList.add(playerUserLine2);
//        }
//        return arrayList;
//    }
//
//    public final void selectUserLine(int i) {
//        List<PlayerUserLine> userLine = getUserLine();
//        for (PlayerUserLine playerUserLine : userLine) {
//            playerUserLine.itemSelect = playerUserLine.itemId == i;
//        }
//        SessionManager.getDefault().putCommonCache(PLAYER_USER_LINE, GsonUtils.toJson(userLine));
//    }
//
//    public final void clean() {
//        SessionManager.getDefault().putCommonCache(PLAYER_USER_LINE, "");
//    }
}

