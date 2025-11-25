package com.slzhibo.library.ui.presenter;

import android.content.Context;
import android.text.TextUtils;
//import com.slzhibo.library.R$string;
import com.slzhibo.library.R;
import com.slzhibo.library.base.BasePresenter;
import com.slzhibo.library.http.HttpRxObserver;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.ResultCallBack;
import com.slzhibo.library.http.function.HttpResultFunction;
import com.slzhibo.library.http.function.ServerResultFunction;
import com.slzhibo.library.model.LabelEntity;
import com.slzhibo.library.ui.view.iview.IRankingTabView;
import com.slzhibo.library.ui.view.widget.StateView;
import com.slzhibo.library.utils.ConstantUtils;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Function;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.List;

public class RankingTabPresenter extends BasePresenter<IRankingTabView> {
    public RankingTabPresenter(Context context, IRankingTabView iRankingTabView) {
        super(context, iRankingTabView);
    }

    public void getRankConfig(StateView stateView) {
        this.mApiService.getIndexRankConfigService(new RequestParams().getDefaultParams()).map(new ServerResultFunction<List<String>>() {
            /* class com.slzhibo.library.ui.presenter.RankingTabPresenter.AnonymousClass3 */
        }).flatMap(new Function<List<String>, ObservableSource<List<LabelEntity>>>() {
            /* class com.slzhibo.library.ui.presenter.RankingTabPresenter.AnonymousClass2 */

            public ObservableSource<List<LabelEntity>> apply(List<String> list) throws Exception {
                ArrayList arrayList = new ArrayList();
                boolean isShowAllRanking = RankingTabPresenter.this.isShowAllRanking(list);
                for (String str : list) {
                    char c = 65535;
                    int hashCode = str.hashCode();
                    if (hashCode != 99228) {
                        if (hashCode != 3645428) {
                            if (hashCode == 104080000 && str.equals(ConstantUtils.TOP_MONTH)) {
                                c = 2;
                            }
                        } else if (str.equals(ConstantUtils.TOP_WEEK)) {
                            c = 1;
                        }
                    } else if (str.equals(ConstantUtils.TOP_DAY)) {
                        c = 0;
                    }
                    if (c == 0) {
                        arrayList.add(new LabelEntity(ConstantUtils.TOP_DAY, RankingTabPresenter.this.getContext().getString(R.string.fq_top_day), isShowAllRanking));
                    } else if (c == 1) {
                        arrayList.add(new LabelEntity(ConstantUtils.TOP_WEEK, RankingTabPresenter.this.getContext().getString(R.string.fq_top_week), isShowAllRanking));
                    } else if (c == 2) {
                        arrayList.add(new LabelEntity(ConstantUtils.TOP_MONTH, RankingTabPresenter.this.getContext().getString(R.string.fq_top_month), isShowAllRanking));
                    }
                }
                return Observable.just(arrayList);
            }
        }).onErrorResumeNext(new HttpResultFunction()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new HttpRxObserver(getContext(), (ResultCallBack) new ResultCallBack<List<LabelEntity>>() {
            /* class com.slzhibo.library.ui.presenter.RankingTabPresenter.AnonymousClass1 */

            public void onSuccess(List<LabelEntity> list) {
                if (!RankingTabPresenter.this.isViewNull()) {
                    ((IRankingTabView) RankingTabPresenter.this.getView()).onRankConfigSuccess(list);
                }
            }

            @Override // com.slzhibo.library.http.ResultCallBack
            public void onError(int i, String str) {
                if (!RankingTabPresenter.this.isViewNull()) {
                    ((IRankingTabView) RankingTabPresenter.this.getView()).onRankConfigFail();
                }
            }
        }, stateView, true));
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private boolean isShowAllRanking(List<String> list) {
        boolean z = false;
        if (list != null && !list.isEmpty()) {
            for (String str : list) {
                if (TextUtils.equals(str, "all")) {
                    z = true;
                }
            }
        }
        return z;
    }
}
