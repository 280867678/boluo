package com.slzhibo.library.model;

public class HJProductUrlEntity {
    public String addr;
    public String duration;
    public String resolution;
    public String resolutionName;
    public boolean select;
    public String size;
    public String uploadId;

    public String getStreamName() {
        return this.resolutionName;
    }
}
