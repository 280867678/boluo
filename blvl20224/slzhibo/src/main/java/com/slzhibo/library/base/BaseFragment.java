package com.slzhibo.library.base;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.support.annotation.LayoutRes;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.support.annotation.StringRes;
import android.support.annotation.UiThread;
import android.support.v7.widget.GridLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.slzhibo.library.R$string;
import com.slzhibo.library.model.event.BaseEvent;
import com.slzhibo.library.ui.view.widget.StateView;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.immersionbar.ImmersionBar;
import com.slzhibo.library.utils.rxlifecycle2.LifecycleProvider;
import com.slzhibo.library.utils.rxlifecycle2.android.FragmentEvent;
import com.slzhibo.library.utils.rxlifecycle2.components.support.RxFragment;
import e.b.a.b.s;
import e.t.a.e.a;
import e.t.a.i.o;
import f.a.a0.e;
import f.a.m;
import h.a.a.c;
import h.a.a.l;
import java.util.concurrent.TimeUnit;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes.dex */
public abstract class BaseFragment<T extends e.t.a.e.a> extends RxFragment {
    public String TAG;
    public f.a.y.a compositeDisposable;
    public boolean isLazyLoaded;
    public boolean isLoadingMore;
    public boolean isNoMoreData;
    public boolean isPrepared;
    public Activity mActivity;
    public Context mContext;
    public View mFragmentRootView;
    public ImmersionBar mImmersionBar;
    public T mPresenter;
    public StateView mStateView;
    public String pageStayTimer;
    public int pageNum = 1;
    public boolean isDownRefresh = false;

    /* loaded from: classes2.dex */
    public class a implements e<Long> {
        public a() {
        }

        /* renamed from: a */
        public void accept(Long l) throws Exception {
            if (BaseFragment.this.getUserVisibleHint()) {
                BaseFragment.this.onAutoRefreshData();
            }
        }
    }

    private void lazyLoad() {
        if (getUserVisibleHint() && this.isPrepared && !this.isLazyLoaded) {
            onLazyLoad();
            this.isLazyLoaded = true;
        }
    }

    private void onReleaseDisposable() {
        f.a.y.a aVar = this.compositeDisposable;
        if (aVar != null) {
            aVar.a();
            this.compositeDisposable = null;
        }
    }

    public abstract T createPresenter();

    public void getBundle(Bundle bundle) {
    }

    @LayoutRes
    public abstract int getLayoutId();

    public View getLayoutView() {
        return null;
    }

    public LifecycleProvider<FragmentEvent> getLifecycleProvider() {
        return this;
    }

    public String getPageStayTimerType() {
        return getString(R$string.fq_hot_list);
    }

    public void initListener(View view) {
    }

    public abstract void initView(View view, @Nullable Bundle bundle);

    public View injectStateView(View view) {
        return null;
    }

    public boolean isAutoPreLoadingMore(RecyclerView recyclerView) {
        if (!this.isLoadingMore && !this.isNoMoreData) {
            GridLayoutManager gridLayoutManager = (GridLayoutManager) recyclerView.getLayoutManager();
            BaseQuickAdapter baseQuickAdapter = (BaseQuickAdapter) recyclerView.getAdapter();
            int itemCount = baseQuickAdapter.getItemCount();
            int findLastVisibleItemPosition = gridLayoutManager.findLastVisibleItemPosition();
            int childCount = recyclerView.getChildCount();
            int headerLayoutCount = baseQuickAdapter.getHeaderLayoutCount();
            int spanCount = gridLayoutManager.getSpanCount();
            int i2 = (itemCount - headerLayoutCount) % spanCount;
            if (i2 != 0) {
                spanCount = i2;
            }
            int i3 = itemCount - 1;
            int i4 = i3 - spanCount;
            if ((findLastVisibleItemPosition == i4 || findLastVisibleItemPosition == i4 - 2 || findLastVisibleItemPosition == i3) && childCount > 0) {
                return true;
            }
        }
        return false;
    }

    public boolean isAutoRefreshDataEnable() {
        return false;
    }

    public boolean isConsumptionPermissionUser() {
        return AppUtils.isConsumptionPermissionUser();
    }

    public boolean isConsumptionPermissionUserToLogin() {
        return AppUtils.isConsumptionPermissionUser(this.mContext);
    }

    public boolean isEnablePageStayReport() {
        return false;
    }

    public boolean isLazyLoad() {
        return false;
    }

    public boolean isLoginUser() {
        return AppUtils.isLogin(this.mContext);
    }

    @Override // android.support.v4.app.Fragment
    public void onActivityCreated(@Nullable Bundle bundle) {
        super.onActivityCreated(bundle);
        if (isLazyLoad()) {
            this.isPrepared = true;
            lazyLoad();
        }
    }

    @Override // android.support.v4.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        onAttachToContext(context);
    }

    public void onAttachToContext(Context context) {
        this.mContext = context;
        this.mActivity = getActivity() == null ? (Activity) context : getActivity();
    }

    public void onAutoRefreshData() {
    }

    @Override // com.slzhibo.library.utils.rxlifecycle2.components.support.RxFragment, android.support.v4.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.TAG = getClass().getSimpleName();
        this.mPresenter = createPresenter();
        getBundle(getArguments());
        c.d().c(this);
    }

    @Override // android.support.v4.app.Fragment
    public View onCreateView(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        if (getLayoutView() != null) {
            return getLayoutView();
        }
        this.mFragmentRootView = layoutInflater.inflate(getLayoutId(), viewGroup, false);
        return this.mFragmentRootView;
    }

    @Override // com.slzhibo.library.utils.rxlifecycle2.components.support.RxFragment, android.support.v4.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        c.d().d(this);
        onReleaseDisposable();
        T t = this.mPresenter;
        if (t != null) {
            t.b();
        }
    }

    @l
    public void onEventMainThread(BaseEvent baseEvent) {
    }

    @l(sticky = true, threadMode = ThreadMode.MAIN)
    public void onEventMainThreadSticky(BaseEvent baseEvent) {
    }

    public void onFragmentVisible(boolean z) {
    }

    @UiThread
    public void onLazyLoad() {
    }

    @Override // com.slzhibo.library.utils.rxlifecycle2.components.support.RxFragment, android.support.v4.app.Fragment
    public void onPause() {
        super.onPause();
        if (isAutoRefreshDataEnable()) {
            onReleaseDisposable();
            if (this.compositeDisposable == null) {
                this.compositeDisposable = new f.a.y.a();
            }
            this.compositeDisposable.b(m.a(300L, 300L, TimeUnit.SECONDS).a(f.a.x.c.a.a()).b(new a()));
        }
    }

    @Override // com.slzhibo.library.utils.rxlifecycle2.components.support.RxFragment, android.support.v4.app.Fragment
    public void onResume() {
        super.onResume();
        if (isAutoRefreshDataEnable()) {
            onReleaseDisposable();
        }
    }

    @Override // com.slzhibo.library.utils.rxlifecycle2.components.support.RxFragment, android.support.v4.app.Fragment
    public void onStart() {
        try {
            super.onStart();
        } catch (Exception unused) {
        }
    }

    @Override // com.slzhibo.library.utils.rxlifecycle2.components.support.RxFragment, android.support.v4.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        if (injectStateView(view) != null) {
            this.mStateView = StateView.e(injectStateView(view));
        }
        initView(view, bundle);
        initListener(view);
    }

    @Override // android.support.v4.app.Fragment
    public void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        if (isEnablePageStayReport()) {
            if (z) {
                this.pageStayTimer = o.b();
            } else if (isAdded()) {
                o.a(this.pageStayTimer, getPageStayTimerType());
            }
        }
        if (isLazyLoad()) {
            lazyLoad();
        }
        if (this.isLazyLoaded) {
            onFragmentVisible(z);
        }
    }

    public void showToast(String str) {
        s.a(str);
    }

    public void startActivity(Class<? extends Activity> cls) {
        startActivity(new Intent(this.mContext, cls));
    }

    public void showToast(@StringRes int i2) {
        showToast(getString(i2));
    }

    @Override // com.slzhibo.library.utils.rxlifecycle2.components.support.RxFragment, android.support.v4.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        if (Build.VERSION.SDK_INT < 23) {
            onAttachToContext(activity);
        }
    }

    public void startActivity(Class<? extends Activity> cls, String str, int i2) {
        Intent intent = new Intent(this.mContext, cls);
        intent.putExtra(str, i2);
        startActivity(intent);
    }
}
