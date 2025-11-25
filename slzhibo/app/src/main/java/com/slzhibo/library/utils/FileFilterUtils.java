package com.slzhibo.library.utils;

import android.text.TextUtils;
import com.blankj.utilcode.util.FileUtils;
import java.io.File;
import java.io.FileFilter;

/* loaded from: classes12.dex */
public class FileFilterUtils implements FileFilter {
    private String fileSuffixName;

    public FileFilterUtils(String str) {
        this.fileSuffixName = str;
    }

    @Override // java.io.FileFilter
    public boolean accept(File file) {
        if (FileUtils.isDir(file)) {
            return true;
        }
        return TextUtils.equals(FileUtils.getFileExtension(file), this.fileSuffixName);
    }
}
