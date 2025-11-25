package com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.loader.android;

import com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.loader.ILoader;
import com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.loader.IllegalDataException;
import com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.parser.android.AndroidFileSource;
import java.io.InputStream;

/* loaded from: classes11.dex */
public class BiliDanmakuLoader implements ILoader {
    private static BiliDanmakuLoader _instance;
    private AndroidFileSource dataSource;

    private BiliDanmakuLoader() {
    }

    public static BiliDanmakuLoader instance() {
        if (_instance == null) {
            _instance = new BiliDanmakuLoader();
        }
        return _instance;
    }

    @Override // com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.loader.ILoader
    public void load(String str) throws IllegalDataException {
        try {
            this.dataSource = new AndroidFileSource(str);
        } catch (Exception e) {
            throw new IllegalDataException(e);
        }
    }

    @Override // com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.loader.ILoader
    public void load(InputStream inputStream) {
        this.dataSource = new AndroidFileSource(inputStream);
    }

    @Override // com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.loader.ILoader
    public AndroidFileSource getDataSource() {
        return this.dataSource;
    }
}
