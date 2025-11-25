package com.slzhibo.library.ui.presenter;

import android.content.Context;
import com.slzhibo.library.base.BasePresenter;
import com.slzhibo.library.ui.view.iview.IWatchRecordView;

public class WatchRecordPresenter extends BasePresenter<IWatchRecordView> {
    public WatchRecordPresenter(Context context, IWatchRecordView iWatchRecordView) {
        super(context, iWatchRecordView);
    }
}
