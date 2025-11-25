package com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.loader;

import com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.parser.IDataSource;
import java.io.InputStream;

/* loaded from: classes11.dex */
public interface ILoader {
    IDataSource<?> getDataSource();

    void load(InputStream inputStream) throws IllegalDataException;

    void load(String str) throws IllegalDataException;
}
