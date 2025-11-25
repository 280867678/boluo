package com.slzhibo.library.ui.view.widget.matisse.internal.entity;

//import android.support.annotation.StyleRes;

import android.annotation.SuppressLint;

import androidx.annotation.StyleRes;

import com.slzhibo.library.R;
import com.slzhibo.library.ui.view.widget.matisse.MimeType;
import com.slzhibo.library.ui.view.widget.matisse.engine.ImageEngine;
import com.slzhibo.library.ui.view.widget.matisse.engine.impl.GlideEngine;
import com.slzhibo.library.ui.view.widget.matisse.filter.Filter;
import com.slzhibo.library.ui.view.widget.matisse.listener.OnCheckedListener;
import com.slzhibo.library.ui.view.widget.matisse.listener.OnSelectedListener;
import java.util.List;
import java.util.Set;

public final class SelectionSpec {
    public boolean autoHideToobar;
    public boolean capture;
    public CaptureStrategy captureStrategy;
    public boolean countable;
    public List<Filter> filters;
    public int gridExpectedSize;
    public boolean hasInited;
    public ImageEngine imageEngine;
    public int maxImageSelectable;
    public int maxSelectable;
    public int maxVideoSelectable;
    public boolean mediaTypeExclusive;
    public Set<MimeType> mimeTypeSet;
    public OnCheckedListener onCheckedListener;
    public OnSelectedListener onSelectedListener;
    public int orientation;
    public int originalMaxSize;
    public boolean originalable;
    public boolean showSingleMediaType;
    public int spanCount;
    @StyleRes
    public int themeId;
    public float thumbnailScale;

    /* access modifiers changed from: private */
    public static final class InstanceHolder {
        private static final SelectionSpec INSTANCE = new SelectionSpec();
    }

    private SelectionSpec() {
    }

    public static SelectionSpec getInstance() {
        return InstanceHolder.INSTANCE;
    }

    public static SelectionSpec getCleanInstance() {
        SelectionSpec instance = getInstance();
        instance.reset();
        return instance;
    }

    @SuppressLint("ResourceType")
    private void reset() {
        this.mimeTypeSet = null;
        this.mediaTypeExclusive = true;
        this.showSingleMediaType = false;
        this.themeId = 2131820774;
        this.orientation = 0;
        this.countable = false;
        this.maxSelectable = 1;
        this.maxImageSelectable = 0;
        this.maxVideoSelectable = 0;
        this.filters = null;
        this.capture = false;
        this.captureStrategy = null;
        this.spanCount = 3;
        this.gridExpectedSize = 0;
        this.thumbnailScale = 0.5f;
        this.imageEngine = new GlideEngine();
        this.hasInited = true;
        this.originalable = false;
        this.autoHideToobar = false;
        this.originalMaxSize = Integer.MAX_VALUE;
    }

    public boolean singleSelectionModeEnabled() {
        if (!this.countable) {
            if (this.maxSelectable != 1) {
                return this.maxImageSelectable == 1 && this.maxVideoSelectable == 1;
            }
            return true;
        }
        return true;
    }

    public boolean needOrientationRestriction() {
        return this.orientation != -1;
    }

    public boolean onlyShowImages() {
        return this.showSingleMediaType && MimeType.ofImage().containsAll(this.mimeTypeSet);
    }

    public boolean onlyShowVideos() {
        return this.showSingleMediaType && MimeType.ofVideo().containsAll(this.mimeTypeSet);
    }
}
