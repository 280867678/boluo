package com.cdme.boluo.entity;

public class TypeInfoEntity {
    private String name;

    private String type;

    private String api;

    private String tabId;

    public TypeInfoEntity() {

    }

    public TypeInfoEntity(String name, String type, String api, String tabId) {
        this.name = name;
        this.type = type;
        this.api = api;
        this.tabId = tabId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getApi() {
        return api;
    }

    public void setApi(String api) {
        this.api = api;
    }

    public String getTabId() {
        return tabId;
    }

    public void setTabId(String tabId) {
        this.tabId = tabId;
    }
}
