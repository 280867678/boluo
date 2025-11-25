package com.slzhibo.library.ui.view.task;

import com.slzhibo.library.model.TaskBoxEntity;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes3.dex */
public class TaskBoxUtils {
    private List<TaskBoxEntity> mData = new ArrayList();
    private boolean isPushInBackground = false;

    public void setOpenTime(String str) {
    }

    public boolean isPushInBackground() {
        return this.isPushInBackground;
    }

    public void setPushInBackground(boolean z) {
        this.isPushInBackground = z;
    }

    public List<TaskBoxEntity> getData() {
        return this.mData;
    }

    public void setData(List<TaskBoxEntity> list) {
        this.mData = list;
    }

    public void clear() {
        clearList();
        setOpenTime("0");
    }

    public void clearList() {
        this.mData.clear();
    }

    /* loaded from: classes3.dex */
    private static class LazyHolder {
        private static final TaskBoxUtils INSTANCE = new TaskBoxUtils();
    }

    public static TaskBoxUtils getInstance() {
        return LazyHolder.INSTANCE;
    }
}
