package com.slzhibo.library.ui.view.widget.indexablerv;

/* loaded from: classes11.dex */
public class EntityWrapper<T> {
    static final int TYPE_CONTENT = Integer.MAX_VALUE;
    static final int TYPE_FOOTER = 2;
    static final int TYPE_HEADER = 1;
    static final int TYPE_TITLE = 2147483646;
    private T data;
    private int headerFooterType;
    private String index;
    private String indexByField;
    private String indexTitle;
    private int itemType;
    private int originalPosition;
    private String pinyin;

    /* JADX INFO: Access modifiers changed from: package-private */
    public EntityWrapper() {
        this.originalPosition = -1;
        this.itemType = Integer.MAX_VALUE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public EntityWrapper(String str, int i) {
        this.originalPosition = -1;
        this.itemType = Integer.MAX_VALUE;
        this.index = str;
        this.indexTitle = str;
        this.pinyin = str;
        this.itemType = i;
    }

    public String getIndex() {
        return this.index;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setIndex(String str) {
        this.index = str;
    }

    public String getIndexTitle() {
        return this.indexTitle;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setIndexTitle(String str) {
        this.indexTitle = str;
    }

    public String getPinyin() {
        return this.pinyin;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setPinyin(String str) {
        this.pinyin = str;
    }

    public String getIndexByField() {
        return this.indexByField;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setIndexByField(String str) {
        this.indexByField = str;
    }

    public T getData() {
        return this.data;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setData(T t) {
        this.data = t;
    }

    public int getOriginalPosition() {
        return this.originalPosition;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setOriginalPosition(int i) {
        this.originalPosition = i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int getItemType() {
        return this.itemType;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setItemType(int i) {
        this.itemType = i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int getHeaderFooterType() {
        return this.headerFooterType;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setHeaderFooterType(int i) {
        this.headerFooterType = i;
    }

    public boolean isTitle() {
        return this.itemType == TYPE_TITLE;
    }

    public boolean isContent() {
        return this.itemType == Integer.MAX_VALUE;
    }

    public boolean isHeader() {
        return this.headerFooterType == 1;
    }

    public boolean isFooter() {
        return this.headerFooterType == 2;
    }
}
