package com.blmvl.blvl.bean;

import com.comod.baselib.list.BaseListViewAdapter;

/* loaded from: classes.dex */
public class VideoCreatorBean extends BaseListViewAdapter.c {
    public String avatar_url;
    public String expired_str;
    public int is_attention;
    public int likes_count;
    public String nickname;
    public String thumb;
    public int uid;
    public int videos_count;
    public int votes;

    public String getAvatar_url() {
        return this.avatar_url;
    }

    public String getExpired_str() {
        return this.expired_str;
    }

    public int getLikes_count() {
        return this.likes_count;
    }

    public String getNickname() {
        return this.nickname;
    }

    public String getThumb() {
        return this.thumb;
    }

    public int getUid() {
        return this.uid;
    }

    public int getVideos_count() {
        return this.videos_count;
    }

    public int getVotes() {
        return this.votes;
    }

    public int isIs_attention() {
        return this.is_attention;
    }

    public void setAvatar_url(String str) {
        this.avatar_url = str;
    }

    public void setExpired_str(String str) {
        this.expired_str = str;
    }

    public void setIs_attention(int i2) {
        this.is_attention = i2;
    }

    public void setLikes_count(int i2) {
        this.likes_count = i2;
    }

    public void setNickname(String str) {
        this.nickname = str;
    }

    public void setThumb(String str) {
        this.thumb = str;
    }

    public void setUid(int i2) {
        this.uid = i2;
    }

    public void setVideos_count(int i2) {
        this.videos_count = i2;
    }

    public void setVotes(int i2) {
        this.votes = i2;
    }
}
