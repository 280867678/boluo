package com.slzhibo.library.ui.presenter;

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.slzhibo.library.R;
import com.slzhibo.library.base.BasePresenter;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.bean.HttpResultModel;
import com.slzhibo.library.http.function.HttpResultFunction;
import com.slzhibo.library.http.function.ServerResultFunction;
import com.slzhibo.library.model.WeekStarAnchorEntity;
import com.slzhibo.library.ui.view.iview.IWeekStarRankingAnchorView;
import com.slzhibo.library.utils.live.SimpleRxObserver;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Function;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.List;

public class WeekStarRankingAnchorPresenter extends BasePresenter<IWeekStarRankingAnchorView> {
    private final int defListCount = 5;

    public WeekStarRankingAnchorPresenter(Context context, IWeekStarRankingAnchorView iWeekStarRankingAnchorView) {
        super(context, iWeekStarRankingAnchorView);
    }

    public void getDataList(final boolean z, boolean z2, String str, final LinearLayout linearLayout, final TextView textView, final TextView textView2, final boolean z3, final boolean z4) {
        Observable<HttpResultModel<List<WeekStarAnchorEntity>>> observable;
        if (z2) {
            observable = this.mApiService.getStarGiftUserListService(new RequestParams().getStarGiftAnchorListParams(str));
        } else {
            observable = this.mApiService.getStarGiftAnchorListService(new RequestParams().getStarGiftAnchorListParams(str));
        }
        observable.map(new ServerResultFunction<List<WeekStarAnchorEntity>>() {
            /* class com.slzhibo.library.ui.presenter.WeekStarRankingAnchorPresenter.AnonymousClass3 */
        }).flatMap(new Function<List<WeekStarAnchorEntity>, ObservableSource<List<WeekStarAnchorEntity>>>() {
            /* class com.slzhibo.library.ui.presenter.WeekStarRankingAnchorPresenter.AnonymousClass2 */

            public ObservableSource<List<WeekStarAnchorEntity>> apply(List<WeekStarAnchorEntity> list) throws Exception {
                return Observable.just(WeekStarRankingAnchorPresenter.this.formatDataList(z, list));
            }
        }).onErrorResumeNext(new HttpResultFunction()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SimpleRxObserver<List<WeekStarAnchorEntity>>(getContext()) {
            /* class com.slzhibo.library.ui.presenter.WeekStarRankingAnchorPresenter.AnonymousClass1 */

            @Override // io.reactivex.Observer, com.slzhibo.library.utils.live.SimpleRxObserver
            public void onSubscribe(Disposable disposable) {
                super.onSubscribe(disposable);
                WeekStarRankingAnchorPresenter.this.baseCompositeDisposableAdd(disposable);
                if (z4) {
                    textView.setVisibility(View.VISIBLE);
                    textView2.setVisibility(View.INVISIBLE);
                    linearLayout.setVisibility(View.INVISIBLE);
                }
            }

            public void accept(List<WeekStarAnchorEntity> list) {
                textView.setVisibility(View.INVISIBLE);
                textView2.setVisibility(View.INVISIBLE);
                linearLayout.setVisibility(View.VISIBLE);
                if (!WeekStarRankingAnchorPresenter.this.isViewNull()) {
                    ((IWeekStarRankingAnchorView) WeekStarRankingAnchorPresenter.this.getView()).onDataListSuccess(list, z3);
                }
            }

            @Override // io.reactivex.Observer, com.slzhibo.library.utils.live.SimpleRxObserver
            public void onComplete() {
                super.onComplete();
            }

            @Override // io.reactivex.Observer, com.slzhibo.library.utils.live.SimpleRxObserver
            public void onError(Throwable th) {
                super.onError(th);
                if (!WeekStarRankingAnchorPresenter.this.isViewNull()) {
                    ((IWeekStarRankingAnchorView) WeekStarRankingAnchorPresenter.this.getView()).onDataListFail(z3);
                    textView.setVisibility(View.INVISIBLE);
                    textView2.setVisibility(View.VISIBLE);
                    linearLayout.setVisibility(View.INVISIBLE);
                }
            }
        });
    }

    public void getUserRanking(boolean z, String str, String str2) {
        Observable<HttpResultModel<WeekStarAnchorEntity>> observable;
        if (z) {
            observable = this.mApiService.getStarGiftUserRankService(new RequestParams().getStarGiftUserRankParams(str));
        } else {
            observable = this.mApiService.getStarGiftAnchorRankService(new RequestParams().getStarGiftAnchorRankParams(str, str2));
        }
        observable.map(new ServerResultFunction<WeekStarAnchorEntity>() {
            /* class com.slzhibo.library.ui.presenter.WeekStarRankingAnchorPresenter.AnonymousClass5 */
        }).onErrorResumeNext(new HttpResultFunction()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SimpleRxObserver<WeekStarAnchorEntity>(getContext()) {
            /* class com.slzhibo.library.ui.presenter.WeekStarRankingAnchorPresenter.AnonymousClass4 */

            @Override // io.reactivex.Observer, com.slzhibo.library.utils.live.SimpleRxObserver
            public void onSubscribe(Disposable disposable) {
                super.onSubscribe(disposable);
                WeekStarRankingAnchorPresenter.this.baseCompositeDisposableAdd(disposable);
            }

            public void accept(WeekStarAnchorEntity weekStarAnchorEntity) {
                ((IWeekStarRankingAnchorView) WeekStarRankingAnchorPresenter.this.getView()).onUserRankingSuccess(weekStarAnchorEntity);
            }

            @Override // io.reactivex.Observer, com.slzhibo.library.utils.live.SimpleRxObserver
            public void onError(Throwable th) {
                super.onError(th);
                ((IWeekStarRankingAnchorView) WeekStarRankingAnchorPresenter.this.getView()).onUserRankingFail();
            }
        });
    }

    public void getDefaultHomeStarRanking(final LinearLayout linearLayout, final TextView textView, final TextView textView2, final boolean z, final boolean z2) {
        Observable.just(getDefaultList(this.defListCount)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SimpleRxObserver<List<WeekStarAnchorEntity>>(getContext()) {
            /* class com.slzhibo.library.ui.presenter.WeekStarRankingAnchorPresenter.AnonymousClass6 */

            @Override // io.reactivex.Observer, com.slzhibo.library.utils.live.SimpleRxObserver
            public void onSubscribe(Disposable disposable) {
                super.onSubscribe(disposable);
                WeekStarRankingAnchorPresenter.this.baseCompositeDisposableAdd(disposable);
                if (z2) {
                    textView.setVisibility(View.VISIBLE);
                    textView2.setVisibility(View.INVISIBLE);
                    linearLayout.setVisibility(View.INVISIBLE);
                }
            }

            public void accept(List<WeekStarAnchorEntity> list) {
                textView.setVisibility(View.INVISIBLE);
                textView2.setVisibility(View.INVISIBLE);
                linearLayout.setVisibility(View.VISIBLE);
                if (!WeekStarRankingAnchorPresenter.this.isViewNull()) {
                    ((IWeekStarRankingAnchorView) WeekStarRankingAnchorPresenter.this.getView()).onDataListSuccess(list, z);
                }
            }

            @Override // io.reactivex.Observer, com.slzhibo.library.utils.live.SimpleRxObserver
            public void onComplete() {
                super.onComplete();
            }

            @Override // io.reactivex.Observer, com.slzhibo.library.utils.live.SimpleRxObserver
            public void onError(Throwable th) {
                super.onError(th);
                if (!WeekStarRankingAnchorPresenter.this.isViewNull()) {
                    ((IWeekStarRankingAnchorView) WeekStarRankingAnchorPresenter.this.getView()).onDataListFail(z);
                    textView.setVisibility(View.INVISIBLE);
                    textView2.setVisibility(View.VISIBLE);
                    linearLayout.setVisibility(View.INVISIBLE);
                }
            }
        });
    }

    private List<WeekStarAnchorEntity> getDefaultList(int i) {
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < i; i2++) {
            WeekStarAnchorEntity weekStarAnchorEntity = new WeekStarAnchorEntity();
            weekStarAnchorEntity.anchorName = getContext().getString(R.string.fq_text_list_empty_waiting);
            weekStarAnchorEntity.name = getContext().getString(R.string.fq_text_list_empty_waiting);
            weekStarAnchorEntity.userStarGiftNum = "0";
            weekStarAnchorEntity.anchorStarGiftNum = "0";
            weekStarAnchorEntity.giftNum = "0";
            arrayList.add(weekStarAnchorEntity);
        }
        return arrayList;
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private List<WeekStarAnchorEntity> formatDataList(boolean z, List<WeekStarAnchorEntity> list) {
        if (list == null || list.isEmpty()) {
            return getDefaultList(this.defListCount);
        }
        int size = list.size();
        int i = this.defListCount;
        if (size < i) {
            list.addAll(getDefaultList(i - list.size()));
            return list;
        }
        int size2 = list.size();
        int i2 = this.defListCount;
        if (size2 <= i2 || z) {
            return list;
        }
        return list.subList(0, i2);
    }
}
