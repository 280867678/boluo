package com.slzhibo.library.ui.activity.shelf;

import android.os.Bundle;
import android.support.annotation.Nullable;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.base.BaseFragment;
import com.slzhibo.library.model.HJProductContentEntity;
import com.slzhibo.library.model.HJProductUrlEntity;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.live.vod.listener.OnPlayVodListener;
import com.slzhibo.library.utils.live.vod.widget.PlayerView;
import e.b.a.b.b;
import e.t.a.h.e.j1;
import e.t.a.h.f.g.b1;
import java.util.List;

/* loaded from: classes2.dex */
public class VodPlayerFragment extends BaseFragment<j1> implements b1 {

    /* renamed from: b  reason: collision with root package name */
    public PlayerView f3457b;

    /* renamed from: c  reason: collision with root package name */
    public HJProductContentEntity f3458c;

    /* loaded from: classes2.dex */
    public class a implements OnPlayVodListener {
        public a() {
        }

        @Override // com.slzhibo.library.utils.live.vod.listener.OnPlayVodListener
        public void onLineUrlError() {
            VodPlayerFragment.this.showToast(R$string.fq_hj_can_not_play);
            if (VodPlayerFragment.this.f3458c.isOnlineTranscodingSucBoolean()) {
                ((j1) VodPlayerFragment.this.mPresenter).a(VodPlayerFragment.this.f3458c.id, true);
            }
        }

        @Override // com.slzhibo.library.utils.live.vod.listener.OnPlayVodListener
        public void onProgressChange(int i2) {
        }

        @Override // com.slzhibo.library.utils.live.vod.listener.OnPlayVodListener
        public void onShowThumbnail(ImageView imageView) {
            if (VodPlayerFragment.this.f3458c.isOnlineTranscodingSucBoolean()) {
                GlideUtils.loadImage(VodPlayerFragment.this.mContext, imageView, VodPlayerFragment.this.f3458c.imgUrl, R$drawable.fq_hj_video_default_bg, true);
            } else {
                GlideUtils.loadLocalImage(VodPlayerFragment.this.mContext, imageView, VodPlayerFragment.this.f3458c.getUri() != null ? VodPlayerFragment.this.f3458c.getUri() : VodPlayerFragment.this.f3458c.path);
            }
        }

        @Override // com.slzhibo.library.utils.live.vod.listener.OnPlayVodListener
        public void onSubmitReport(View view, String str) {
        }
    }

    @Override // e.t.a.h.f.g.b1
    public void g() {
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public void getBundle(Bundle bundle) {
        super.getBundle(bundle);
        this.f3458c = (HJProductContentEntity) bundle.getParcelable(ConstantUtils.RESULT_ITEM);
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public int getLayoutId() {
        return R$layout.fq_hj_simple_player_view_player;
    }

    @Override // e.t.a.h.f.g.b1
    public void h() {
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public void initView(View view, @Nullable Bundle bundle) {
        b.a(this.mActivity, false);
        this.f3457b = new PlayerView(this.mActivity, this.mFragmentRootView, 0).setBottomTitle(TextUtils.isEmpty(this.f3458c.fileName) ? this.f3458c.displayName : this.f3458c.fileName).showThumbnail(new a());
        if (this.f3458c.isOnlineTranscodingSucBoolean()) {
            ((j1) this.mPresenter).a(this.f3458c.id, false);
        } else {
            this.f3457b.setPlaySource(this.f3458c.path);
        }
    }

    @Override // com.slzhibo.library.base.BaseFragment, com.slzhibo.library.utils.rxlifecycle2.components.support.RxFragment, android.support.v4.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        PlayerView playerView = this.f3457b;
        if (playerView != null) {
            playerView.onDestroy();
        }
    }

    @Override // com.slzhibo.library.base.BaseFragment, com.slzhibo.library.utils.rxlifecycle2.components.support.RxFragment, android.support.v4.app.Fragment
    public void onPause() {
        super.onPause();
        PlayerView playerView = this.f3457b;
        if (playerView != null) {
            playerView.onPause();
        }
    }

    @Override // com.slzhibo.library.base.BaseFragment, com.slzhibo.library.utils.rxlifecycle2.components.support.RxFragment, android.support.v4.app.Fragment
    public void onResume() {
        super.onResume();
        PlayerView playerView = this.f3457b;
        if (playerView != null) {
            playerView.onResume();
        }
    }

    public void q() {
        PlayerView playerView = this.f3457b;
        if (playerView != null) {
            playerView.stopPlay();
        }
    }

    public static VodPlayerFragment a(HJProductContentEntity hJProductContentEntity) {
        Bundle bundle = new Bundle();
        bundle.putParcelable(ConstantUtils.RESULT_ITEM, hJProductContentEntity);
        VodPlayerFragment vodPlayerFragment = new VodPlayerFragment();
        vodPlayerFragment.setArguments(bundle);
        return vodPlayerFragment;
    }

    @Override // e.t.a.h.f.g.b1
    public void b(List<HJProductUrlEntity> list, boolean z) {
        this.f3457b.setPlaySource(list);
        if (z) {
            this.f3457b.startPlay();
        }
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public j1 createPresenter() {
        return new j1(this.mContext, this);
    }
}
