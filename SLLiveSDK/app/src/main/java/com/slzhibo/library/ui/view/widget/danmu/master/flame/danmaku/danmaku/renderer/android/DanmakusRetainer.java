package com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.renderer.android;

import com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.BaseDanmaku;
import com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.IDanmakus;
import com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.IDisplayer;
import com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.android.Danmakus;
import com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.util.DanmakuUtils;

public class DanmakusRetainer {
    private IDanmakusRetainer fbdrInstance = null;
    private IDanmakusRetainer ftdrInstance = null;
    private IDanmakusRetainer lrdrInstance = null;
    private IDanmakusRetainer rldrInstance = null;

    public interface IDanmakusRetainer {
        void clear();

        void fix(BaseDanmaku baseDanmaku, IDisplayer iDisplayer, Verifier verifier);
    }

    public interface Verifier {
        boolean skipLayout(BaseDanmaku baseDanmaku, float f, int i, boolean z);
    }

    public DanmakusRetainer(boolean z) {
        alignBottom(z);
    }

    public void alignBottom(boolean z) {
        this.rldrInstance = z ? new AlignBottomRetainer() : new AlignTopRetainer();
        this.lrdrInstance = z ? new AlignBottomRetainer() : new AlignTopRetainer();
        if (this.ftdrInstance == null) {
            this.ftdrInstance = new FTDanmakusRetainer();
        }
        if (this.fbdrInstance == null) {
            this.fbdrInstance = new AlignBottomRetainer();
        }
    }

    public void fix(BaseDanmaku baseDanmaku, IDisplayer iDisplayer, Verifier verifier) {
        int type = baseDanmaku.getType();
        if (type == 1) {
            this.rldrInstance.fix(baseDanmaku, iDisplayer, verifier);
        } else if (type == 4) {
            this.fbdrInstance.fix(baseDanmaku, iDisplayer, verifier);
        } else if (type == 5) {
            this.ftdrInstance.fix(baseDanmaku, iDisplayer, verifier);
        } else if (type == 6) {
            this.lrdrInstance.fix(baseDanmaku, iDisplayer, verifier);
        } else if (type == 7) {
            baseDanmaku.layout(iDisplayer, 0.0f, 0.0f);
        }
    }

    public void clear() {
        IDanmakusRetainer iDanmakusRetainer = this.rldrInstance;
        if (iDanmakusRetainer != null) {
            iDanmakusRetainer.clear();
        }
        IDanmakusRetainer iDanmakusRetainer2 = this.lrdrInstance;
        if (iDanmakusRetainer2 != null) {
            iDanmakusRetainer2.clear();
        }
        IDanmakusRetainer iDanmakusRetainer3 = this.ftdrInstance;
        if (iDanmakusRetainer3 != null) {
            iDanmakusRetainer3.clear();
        }
        IDanmakusRetainer iDanmakusRetainer4 = this.fbdrInstance;
        if (iDanmakusRetainer4 != null) {
            iDanmakusRetainer4.clear();
        }
    }

    public void release() {
        clear();
    }

    /* access modifiers changed from: private */
    public static class RetainerState {
        public BaseDanmaku firstItem;
        public BaseDanmaku insertItem;
        public BaseDanmaku lastItem;
        public int lines;
        public BaseDanmaku minRightRow;
        public boolean overwriteInsert;
        public BaseDanmaku removeItem;
        public boolean shown;
        public boolean willHit;

        private RetainerState() {
            this.lines = 0;
            this.insertItem = null;
            this.firstItem = null;
            this.lastItem = null;
            this.minRightRow = null;
            this.removeItem = null;
            this.overwriteInsert = false;
            this.shown = false;
            this.willHit = false;
        }
    }

    /* access modifiers changed from: private */
    public static class AlignTopRetainer implements IDanmakusRetainer {
        protected boolean mCancelFixingFlag;
        protected RetainerConsumer mConsumer;
        protected Danmakus mVisibleDanmakus;

        protected class RetainerConsumer extends IDanmakus.Consumer<BaseDanmaku, RetainerState> {
            public IDisplayer disp;
            public BaseDanmaku drawItem = null;
            public BaseDanmaku firstItem = null;
            public BaseDanmaku insertItem = null;
            public BaseDanmaku lastItem = null;
            int lines = 0;
            public BaseDanmaku minRightRow = null;
            boolean overwriteInsert = false;
            boolean shown = false;
            boolean willHit = false;

            protected RetainerConsumer() {
            }

            @Override // com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.IDanmakus.Consumer
            public void before() {
                this.lines = 0;
                this.minRightRow = null;
                this.lastItem = null;
                this.firstItem = null;
                this.insertItem = null;
                this.willHit = false;
                this.shown = false;
                this.overwriteInsert = false;
            }

            public int accept(BaseDanmaku baseDanmaku) {
                if (AlignTopRetainer.this.mCancelFixingFlag) {
                    return 1;
                }
                this.lines++;
                if (baseDanmaku == this.drawItem) {
                    this.insertItem = baseDanmaku;
                    this.lastItem = null;
                    this.shown = true;
                    this.willHit = false;
                    return 1;
                }
                if (this.firstItem == null) {
                    this.firstItem = baseDanmaku;
                }
                if (this.drawItem.paintHeight + baseDanmaku.getTop() > ((float) this.disp.getHeight())) {
                    this.overwriteInsert = true;
                    return 1;
                }
                BaseDanmaku baseDanmaku2 = this.minRightRow;
                if (baseDanmaku2 == null) {
                    this.minRightRow = baseDanmaku;
                } else if (baseDanmaku2.getRight() >= baseDanmaku.getRight()) {
                    this.minRightRow = baseDanmaku;
                }
                IDisplayer iDisplayer = this.disp;
                BaseDanmaku baseDanmaku3 = this.drawItem;
                this.willHit = DanmakuUtils.willHitInDuration(iDisplayer, baseDanmaku, baseDanmaku3, baseDanmaku3.getDuration(), this.drawItem.getTimer().currMillisecond);
                if (!this.willHit) {
                    this.insertItem = baseDanmaku;
                    return 1;
                }
                this.lastItem = baseDanmaku;
                return 0;
            }

            public RetainerState result() {
                RetainerState retainerState = new RetainerState();
                retainerState.lines = this.lines;
                retainerState.firstItem = this.firstItem;
                retainerState.insertItem = this.insertItem;
                retainerState.lastItem = this.lastItem;
                retainerState.minRightRow = this.minRightRow;
                retainerState.overwriteInsert = this.overwriteInsert;
                retainerState.shown = this.shown;
                retainerState.willHit = this.willHit;
                return retainerState;
            }
        }

        private AlignTopRetainer() {
            this.mVisibleDanmakus = new Danmakus(1);
            this.mCancelFixingFlag = false;
            this.mConsumer = new RetainerConsumer();
        }

        /* JADX WARNING: Removed duplicated region for block: B:35:0x00b1  */
        /* JADX WARNING: Removed duplicated region for block: B:36:0x00bd  */
        /* JADX WARNING: Removed duplicated region for block: B:38:0x00c0  */
        /* JADX WARNING: Removed duplicated region for block: B:39:0x00c8  */
        /* JADX WARNING: Removed duplicated region for block: B:45:0x00da  */
        @Override // com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.renderer.android.DanmakusRetainer.IDanmakusRetainer
        public void fix(BaseDanmaku baseDanmaku, IDisplayer iDisplayer, Verifier verifier) {
            BaseDanmaku baseDanmaku2;
            float f;
            boolean z = false;
            boolean z2;
            int i;
            BaseDanmaku baseDanmaku3;
            BaseDanmaku baseDanmaku4;
            BaseDanmaku baseDanmaku5;
            BaseDanmaku baseDanmaku6;
            boolean z3;
            boolean z4;
            boolean z5;
            boolean z6;
            boolean z7;
            if (!baseDanmaku.isOutside()) {
                float allMarginTop = (float) iDisplayer.getAllMarginTop();
                boolean isShown = baseDanmaku.isShown();
                int i2 = 1;
                boolean z8 = false;
                boolean z9 = !isShown && !this.mVisibleDanmakus.isEmpty();
                int margin = iDisplayer.getMargin();
                if (!isShown) {
                    this.mCancelFixingFlag = false;
                    RetainerConsumer retainerConsumer = this.mConsumer;
                    retainerConsumer.disp = iDisplayer;
                    retainerConsumer.drawItem = baseDanmaku;
                    this.mVisibleDanmakus.forEachSync(retainerConsumer);
                    RetainerState result = this.mConsumer.result();
                    if (result != null) {
                        int i3 = result.lines;
                        baseDanmaku6 = result.insertItem;
                        baseDanmaku5 = result.firstItem;
                        baseDanmaku4 = result.lastItem;
                        baseDanmaku3 = result.minRightRow;
                        boolean z10 = result.overwriteInsert;
                        z2 = result.shown;
                        z4 = result.willHit;
                        i = i3;
                        z3 = z10;
                    } else {
                        z2 = isShown;
                        z4 = z9;
                        baseDanmaku6 = null;
                        baseDanmaku5 = null;
                        baseDanmaku4 = null;
                        baseDanmaku3 = null;
                        z3 = false;
                        i = 0;
                    }
                    if (baseDanmaku6 != null) {
                        if (baseDanmaku4 != null) {
                            f = baseDanmaku4.getBottom() + ((float) margin);
                        } else {
                            f = baseDanmaku6.getTop();
                        }
                        z5 = z4;
                        if (baseDanmaku6 != baseDanmaku) {
                            baseDanmaku2 = baseDanmaku6;
                            z7 = true;
                            z6 = false;
                            z = z7 && isOutVerticalEdge(z3, baseDanmaku, iDisplayer, f, baseDanmaku5, baseDanmaku4);
                            if (z) {
                                f = (float) iDisplayer.getAllMarginTop();
                                z9 = true;
                            } else {
                                i2 = baseDanmaku2 != null ? i - 1 : i;
                                z9 = z5;
                            }
                            if (f != ((float) iDisplayer.getAllMarginTop())) {
                                z8 = z6;
                            }
                        }
                    } else if (z3 && baseDanmaku3 != null) {
                        z5 = z4;
                        f = baseDanmaku3.getTop();
                        baseDanmaku2 = null;
                        z7 = false;
                        z6 = false;
                        if (z7) {
                        }
                        if (z) {
                        }
                        if (f != ((float) iDisplayer.getAllMarginTop())) {
                        }
                    } else if (baseDanmaku4 != null) {
                        f = baseDanmaku4.getBottom() + ((float) margin);
                        z6 = z2;
                        z7 = true;
                        z5 = false;
                        baseDanmaku2 = null;
                        if (z7) {
                        }
                        if (z) {
                        }
                        if (f != ((float) iDisplayer.getAllMarginTop())) {
                        }
                    } else if (baseDanmaku5 != null) {
                        z5 = z4;
                        f = baseDanmaku5.getTop();
                        baseDanmaku2 = baseDanmaku5;
                        z7 = true;
                        z6 = false;
                        if (z7) {
                        }
                        if (z) {
                        }
                        if (f != ((float) iDisplayer.getAllMarginTop())) {
                        }
                    } else {
                        z5 = z4;
                        f = (float) iDisplayer.getAllMarginTop();
                    }
                    z6 = z2;
                    z7 = true;
                    baseDanmaku2 = null;
                    if (z7) {
                    }
                    if (z) {
                    }
                    if (f != ((float) iDisplayer.getAllMarginTop())) {
                    }
                } else {
                    f = allMarginTop;
                    z8 = isShown;
                    baseDanmaku2 = null;
                    z = false;
                    i2 = 0;
                }
                if (verifier == null || !verifier.skipLayout(baseDanmaku, f, i2, z9)) {
                    if (z) {
                        clear();
                    }
                    baseDanmaku.layout(iDisplayer, baseDanmaku.getLeft(), f);
                    if (!z8) {
                        this.mVisibleDanmakus.removeItem(baseDanmaku2);
                        this.mVisibleDanmakus.addItem(baseDanmaku);
                    }
                }
            }
        }

        /* access modifiers changed from: protected */
        public boolean isOutVerticalEdge(boolean z, BaseDanmaku baseDanmaku, IDisplayer iDisplayer, float f, BaseDanmaku baseDanmaku2, BaseDanmaku baseDanmaku3) {
            if (f >= ((float) iDisplayer.getAllMarginTop())) {
                return (baseDanmaku2 != null && baseDanmaku2.getTop() > 0.0f) || f + baseDanmaku.paintHeight > ((float) iDisplayer.getHeight());
            }
            return true;
        }

        @Override // com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.renderer.android.DanmakusRetainer.IDanmakusRetainer
        public void clear() {
            this.mCancelFixingFlag = true;
            this.mVisibleDanmakus.clear();
        }
    }

    /* access modifiers changed from: private */
    public static class FTDanmakusRetainer extends AlignTopRetainer {
        private FTDanmakusRetainer() {
            super();
        }

        /* access modifiers changed from: protected */
        @Override // com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.renderer.android.DanmakusRetainer.AlignTopRetainer
        public boolean isOutVerticalEdge(boolean z, BaseDanmaku baseDanmaku, IDisplayer iDisplayer, float f, BaseDanmaku baseDanmaku2, BaseDanmaku baseDanmaku3) {
            return f + baseDanmaku.paintHeight > ((float) iDisplayer.getHeight());
        }
    }

    /* access modifiers changed from: private */
    public static class AlignBottomRetainer extends FTDanmakusRetainer {
        protected RetainerConsumer mConsumer;
        protected Danmakus mVisibleDanmakus;

        protected class RetainerConsumer extends IDanmakus.Consumer<BaseDanmaku, RetainerState> {
            public IDisplayer disp;
            public BaseDanmaku drawItem = null;
            public BaseDanmaku firstItem = null;
            int lines = 0;
            public BaseDanmaku removeItem = null;
            float topPos;
            boolean willHit = false;

            protected RetainerConsumer() {
            }

            @Override // com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.IDanmakus.Consumer
            public void before() {
                this.lines = 0;
                this.firstItem = null;
                this.removeItem = null;
                this.willHit = false;
            }

            public int accept(BaseDanmaku baseDanmaku) {
                if (AlignBottomRetainer.this.mCancelFixingFlag) {
                    return 1;
                }
                this.lines++;
                if (baseDanmaku == this.drawItem) {
                    this.removeItem = null;
                    this.willHit = false;
                    return 1;
                }
                if (this.firstItem == null) {
                    this.firstItem = baseDanmaku;
                    if (this.firstItem.getBottom() != ((float) this.disp.getHeight())) {
                        return 1;
                    }
                }
                if (this.topPos < ((float) this.disp.getAllMarginTop())) {
                    this.removeItem = null;
                    return 1;
                }
                IDisplayer iDisplayer = this.disp;
                BaseDanmaku baseDanmaku2 = this.drawItem;
                this.willHit = DanmakuUtils.willHitInDuration(iDisplayer, baseDanmaku, baseDanmaku2, baseDanmaku2.getDuration(), this.drawItem.getTimer().currMillisecond);
                if (!this.willHit) {
                    this.removeItem = baseDanmaku;
                    return 1;
                }
                this.topPos = (baseDanmaku.getTop() - ((float) this.disp.getMargin())) - this.drawItem.paintHeight;
                return 0;
            }

            public RetainerState result() {
                RetainerState retainerState = new RetainerState();
                retainerState.lines = this.lines;
                retainerState.firstItem = this.firstItem;
                retainerState.removeItem = this.removeItem;
                retainerState.willHit = this.willHit;
                return retainerState;
            }
        }

        private AlignBottomRetainer() {
            super();
            this.mConsumer = new RetainerConsumer();
            this.mVisibleDanmakus = new Danmakus(2);
        }

        @Override // com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.renderer.android.DanmakusRetainer.AlignTopRetainer, com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.renderer.android.DanmakusRetainer.IDanmakusRetainer
        public void fix(BaseDanmaku baseDanmaku, IDisplayer iDisplayer, Verifier verifier) {
            boolean z;
            BaseDanmaku baseDanmaku2;
            float f;
            boolean z2;
            boolean z3;
            int i;
            BaseDanmaku baseDanmaku3;
            if (!baseDanmaku.isOutside()) {
                boolean isShown = baseDanmaku.isShown();
                float top = isShown ? baseDanmaku.getTop() : -1.0f;
                boolean z4 = true;
                int i2 = 0;
                boolean z5 = !isShown && !this.mVisibleDanmakus.isEmpty();
                if (top < ((float) iDisplayer.getAllMarginTop())) {
                    top = ((float) iDisplayer.getHeight()) - baseDanmaku.paintHeight;
                }
                if (!isShown) {
                    this.mCancelFixingFlag = false;
                    RetainerConsumer retainerConsumer = this.mConsumer;
                    retainerConsumer.topPos = top;
                    retainerConsumer.disp = iDisplayer;
                    retainerConsumer.drawItem = baseDanmaku;
                    this.mVisibleDanmakus.forEachSync(retainerConsumer);
                    RetainerState result = this.mConsumer.result();
                    f = this.mConsumer.topPos;
                    if (result != null) {
                        int i3 = result.lines;
                        BaseDanmaku baseDanmaku4 = result.firstItem;
                        BaseDanmaku baseDanmaku5 = result.removeItem;
                        boolean z6 = result.shown;
                        i = i3;
                        z3 = result.willHit;
                        baseDanmaku3 = baseDanmaku4;
                        baseDanmaku2 = baseDanmaku5;
                        z = z6;
                    } else {
                        z = isShown;
                        z3 = z5;
                        baseDanmaku3 = null;
                        baseDanmaku2 = null;
                        i = 0;
                    }
                    z2 = isOutVerticalEdge(false, baseDanmaku, iDisplayer, f, baseDanmaku3, null);
                    if (z2) {
                        f = ((float) iDisplayer.getHeight()) - baseDanmaku.paintHeight;
                        i2 = 1;
                    } else {
                        z4 = !(f >= ((float) iDisplayer.getAllMarginTop())) && z3;
                        i2 = baseDanmaku2 != null ? i - 1 : i;
                    }
                } else {
                    z = isShown;
                    f = top;
                    z4 = z5;
                    baseDanmaku2 = null;
                    z2 = false;
                }
                if (verifier == null || !verifier.skipLayout(baseDanmaku, f, i2, z4)) {
                    if (z2) {
                        clear();
                    }
                    baseDanmaku.layout(iDisplayer, baseDanmaku.getLeft(), f);
                    if (!z) {
                        this.mVisibleDanmakus.removeItem(baseDanmaku2);
                        this.mVisibleDanmakus.addItem(baseDanmaku);
                    }
                }
            }
        }

        /* access modifiers changed from: protected */
        @Override // com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.renderer.android.DanmakusRetainer.FTDanmakusRetainer, com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.renderer.android.DanmakusRetainer.AlignTopRetainer
        public boolean isOutVerticalEdge(boolean z, BaseDanmaku baseDanmaku, IDisplayer iDisplayer, float f, BaseDanmaku baseDanmaku2, BaseDanmaku baseDanmaku3) {
            if (f >= ((float) iDisplayer.getAllMarginTop())) {
                return baseDanmaku2 != null && baseDanmaku2.getBottom() != ((float) iDisplayer.getHeight());
            }
            return true;
        }

        @Override // com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.renderer.android.DanmakusRetainer.AlignTopRetainer, com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.renderer.android.DanmakusRetainer.IDanmakusRetainer
        public void clear() {
            this.mCancelFixingFlag = true;
            this.mVisibleDanmakus.clear();
        }
    }
}
