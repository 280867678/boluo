package com.cdme.boluo.entity;

import java.util.List;

public class FeaturedBin {
    public String type;
    public String name;
    public String subName;
    public String icon;
    public String desc;
    public List<FilmInfo> listFilm;

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSubName() {
        return subName;
    }

    public void setSubName(String subName) {
        this.subName = subName;
    }

    public String getIcon() {
        return icon;
    }

    public void setIcon(String icon) {
        this.icon = icon;
    }

    public String getDesc() {
        return desc;
    }

    public void setDesc(String desc) {
        this.desc = desc;
    }

    public List<FilmInfo> getListFilm() {
        return listFilm;
    }

    public void setListFilm(List<FilmInfo> listFilm) {
        this.listFilm = listFilm;
    }
}
