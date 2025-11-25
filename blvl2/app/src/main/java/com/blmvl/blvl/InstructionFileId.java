package com.blmvl.blvl;



import java.io.Serializable;

/* renamed from: com.amazonaws.services.s3.model.S3ObjectId */
public class S3ObjectId implements Serializable {
    public final String bucket;
    public final String key;
    public final String versionId;

    public S3ObjectId(String str, String str2) {
        this(str, str2, null);
    }

    public String getBucket() {
        return this.bucket;
    }

    public String getKey() {
        return this.key;
    }

    public String getVersionId() {
        return this.versionId;
    }

    public InstructionFileId instructionFileId() {
        return instructionFileId(null);
    }

    public String toString() {
        return "bucket: " + this.bucket + ", key: " + this.key + ", versionId: " + this.versionId;
    }

    public S3ObjectId(String str, String str2, String str3) {
        if (str == null || str2 == null) {
            throw new IllegalArgumentException("bucket and key must be specified");
        }
        this.bucket = str;
        this.key = str2;
        this.versionId = str3;
    }

    public InstructionFileId instructionFileId(String str) {
        StringBuilder sb = new StringBuilder();
        sb.append(this.key + InstructionFileId.DOT);
        if (str == null || str.trim().length() == 0) {
            str = "instruction";
        }
        sb.append(str);
        return new InstructionFileId(this.bucket, sb.toString(), this.versionId);
    }

    public S3ObjectId(S3ObjectIdBuilder s3ObjectIdBuilder) {
        this.bucket = s3ObjectIdBuilder.getBucket();
        this.key = s3ObjectIdBuilder.getKey();
        this.versionId = s3ObjectIdBuilder.getVersionId();
    }
}
