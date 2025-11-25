package com.cdme.boluo.entity;


import java.io.Serializable;
import java.util.List;

public class FilmInfo implements Serializable {
    public String id;
    public String uid;
    public String coins;
    public String image_url;

    public String getImage_url() {
        return image_url;
    }

    public void setImage_url(String image_url) {
        this.image_url = image_url;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getUid() {
        return uid;
    }

    public void setUid(String uid) {
        this.uid = uid;
    }

    public String getCoins() {
        return coins;
    }

    public void setCoins(String coins) {
        this.coins = coins;
    }

    public String title; //标题
    public String created_str;// 更新时间
    public String play_url; //更新时间
    public String hasLongVideo; //是否时长视频
    public String tags_list;  //标签
    public String avatar_url; //用户头像
    public String nickname;  //用户昵称
    public String cover_thumb_url;// 图片
    public String duration_str; //视频长度
    public String like;
    public String duration;  //播放次数

    public String getDuration() {
        return duration;
    }

    public void setDuration(String duration) {
        this.duration = duration;
    }

    public String getLike() {
        return like;
    }

    public void setLike(String like) {
        this.like = like;
    }

    public List<String> listUrl;

    public List<String> getListUrl() {
        return listUrl;
    }

    public void setListUrl(List<String> listUrl) {
        this.listUrl = listUrl;
    }


    public String getDuration_str() {
        return duration_str;
    }

    public void setDuration_str(String duration_str) {
        this.duration_str = duration_str;
    }

    public String getCover_thumb_url() {
        return cover_thumb_url;
    }

    public void setCover_thumb_url(String cover_thumb_url) {
        this.cover_thumb_url = cover_thumb_url;
    }





    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getCreated_str() {
        return created_str;
    }

    public void setCreated_str(String created_str) {
        this.created_str = created_str;
    }

    public String getPlay_url() {
        return play_url;
    }

    public void setPlay_url(String play_url) {
        this.play_url = play_url;
    }

    public String getHasLongVideo() {
        return hasLongVideo;
    }

    public void setHasLongVideo(String hasLongVideo) {
        this.hasLongVideo = hasLongVideo;
    }

    public String getTags_list() {
        return tags_list;
    }

    public void setTags_list(String tags_list) {
        this.tags_list = tags_list;
    }

    public String getAvatar_url() {
        return avatar_url;
    }

    public void setAvatar_url(String avatar_url) {
        this.avatar_url = avatar_url;
    }

    public String getNickname() {
        return nickname;
    }

    public void setNickname(String nickname) {
        this.nickname = nickname;
    }



}

