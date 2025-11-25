package com.slzhibo.library.ui.activity.shelf;

import android.content.Intent;
import android.os.Bundle;
//import android.support.v4.view.ViewPager;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
//import com.slzhibo.library.R$id;
//import com.slzhibo.library.R$layout;
import androidx.viewpager.widget.ViewPager;

import com.slzhibo.library.R;
import com.slzhibo.library.base.BaseActivity;
import com.slzhibo.library.base.BasePresenter;
import com.slzhibo.library.model.HJProductContentEntity;
import com.slzhibo.library.ui.adapter.PreviewVideoAdapter;
import com.slzhibo.library.utils.live.ProductEntityManage;
import java.util.ArrayList;
import java.util.List;

public class VodPreviewPlayerActivity extends BaseActivity implements ViewPager.OnPageChangeListener {
    protected PreviewVideoAdapter adapter;
    private List<HJProductContentEntity> allList;
    private boolean appendMode;
    private int curPos;
    private boolean isHideIndex;
    protected ViewPager mPager;
    protected int mPreviousPos = -1;
    private List<HJProductContentEntity> selectList;
    private int startIndex;
    private TextView tvIndex;

    /* access modifiers changed from: protected */
    @Override // com.slzhibo.library.base.BaseActivity
    public BasePresenter createPresenter() {
        return null;
    }

    @Override // android.support.v4.view.ViewPager.OnPageChangeListener
    public void onPageScrollStateChanged(int i) {
    }

    @Override // android.support.v4.view.ViewPager.OnPageChangeListener
    public void onPageScrolled(int i, float f, int i2) {
    }

    /* access modifiers changed from: protected */
    @Override // com.slzhibo.library.base.BaseActivity
    public int getLayoutId() {
        return R.layout.fq_hj_activity_player_view;
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void initView(Bundle bundle) {
        this.mPager = (ViewPager) findViewById(R.id.vp);
        this.tvIndex = (TextView) findViewById(R.id.tv_index);
        initAdapter();
    }

    private void initAdapter() {
        this.isHideIndex = getIntent().getBooleanExtra("hide_index", false);
        this.mPager.addOnPageChangeListener(this);
        this.adapter = new PreviewVideoAdapter(getSupportFragmentManager(), null);
        this.mPager.setAdapter(this.adapter);
        this.allList = ProductEntityManage.getInstance().getPreviewList();
        this.appendMode = getIntent().getBooleanExtra("APPEND_MODE", false);
        if (this.appendMode) {
            this.selectList = new ArrayList();
            this.startIndex = getIntent().getIntExtra("START_INDEX", 0);
        } else {
            initSelect();
        }
        this.adapter.addAll(this.allList);
        this.adapter.notifyDataSetChanged();
        this.curPos = getIntent().getIntExtra("pos", 0);
        this.mPager.setCurrentItem(this.curPos);
    }

    private void initSelect() {
        if (!this.isHideIndex) {
            this.selectList = new ArrayList();
            for (HJProductContentEntity hJProductContentEntity : this.allList) {
                if (hJProductContentEntity.isSelect()) {
                    this.selectList.add(hJProductContentEntity);
                }
            }
        }
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void initData() {
        super.initData();
        if (this.isHideIndex) {
            this.tvIndex.setVisibility(View.GONE);
            return;
        }
        HJProductContentEntity mediaItem = this.adapter.getMediaItem(this.curPos);
        if (this.selectList.contains(mediaItem)) {
            this.tvIndex.setText(String.valueOf(this.selectList.indexOf(mediaItem) + 1));
            this.tvIndex.setSelected(true);
            return;
        }
        this.tvIndex.setText("");
        this.tvIndex.setSelected(false);
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void initListener() {
        super.initListener();
        findViewById(R.id.app_video_finish).setOnClickListener(new View.OnClickListener() {
            /* class com.slzhibo.library.ui.activity.shelf.VodPreviewPlayerActivity.AnonymousClass1 */

            public void onClick(View view) {
                VodPreviewPlayerActivity.this.onBackPressed();
            }
        });
        this.tvIndex.setOnClickListener(new View.OnClickListener() {
            /* class com.slzhibo.library.ui.activity.shelf.VodPreviewPlayerActivity.AnonymousClass2 */

            public void onClick(View view) {
                VodPreviewPlayerActivity.this.tvIndex.setSelected(!VodPreviewPlayerActivity.this.tvIndex.isSelected());
                VodPreviewPlayerActivity vodPreviewPlayerActivity = VodPreviewPlayerActivity.this;
                HJProductContentEntity mediaItem = vodPreviewPlayerActivity.adapter.getMediaItem(vodPreviewPlayerActivity.mPager.getCurrentItem());
                if (VodPreviewPlayerActivity.this.tvIndex.isSelected()) {
                    VodPreviewPlayerActivity.this.selectList.add(mediaItem);
                    mediaItem.selectStatus = 1;
                    VodPreviewPlayerActivity.this.tvIndex.setText(String.valueOf(VodPreviewPlayerActivity.this.appendMode ? VodPreviewPlayerActivity.this.startIndex + VodPreviewPlayerActivity.this.selectList.indexOf(mediaItem) + 1 : VodPreviewPlayerActivity.this.selectList.indexOf(mediaItem) + 1));
                    return;
                }
                mediaItem.selectStatus = 0;
                VodPreviewPlayerActivity.this.selectList.remove(mediaItem);
                VodPreviewPlayerActivity.this.tvIndex.setText("");
            }
        });
    }

    @Override // android.support.v4.view.ViewPager.OnPageChangeListener
    public void onPageSelected(int i) {
        if (this.mPreviousPos == -1) {
            ((VodPlayerFragment) this.adapter.instantiateItem((ViewGroup) this.mPager, 0)).reset();
            if (!this.isHideIndex) {
                HJProductContentEntity mediaItem = this.adapter.getMediaItem(i);
                if (this.selectList.contains(mediaItem)) {
                    this.tvIndex.setText(String.valueOf(this.appendMode ? this.startIndex + this.selectList.indexOf(mediaItem) + 1 : this.selectList.indexOf(mediaItem) + 1));
                    this.tvIndex.setSelected(true);
                } else {
                    this.tvIndex.setText("");
                    this.tvIndex.setSelected(false);
                }
            }
        }
        int i2 = this.mPreviousPos;
        if (!(i2 == -1 || i2 == i)) {
            ((VodPlayerFragment) this.adapter.instantiateItem((ViewGroup) this.mPager, i2)).reset();
            if (!this.isHideIndex) {
                HJProductContentEntity mediaItem2 = this.adapter.getMediaItem(i);
                if (this.selectList.contains(mediaItem2)) {
                    this.tvIndex.setText(String.valueOf(this.appendMode ? this.startIndex + this.selectList.indexOf(mediaItem2) + 1 : this.selectList.indexOf(mediaItem2) + 1));
                    this.tvIndex.setSelected(true);
                } else {
                    this.tvIndex.setText("");
                    this.tvIndex.setSelected(false);
                }
            }
        }
        this.mPreviousPos = i;
    }

    @Override // android.support.v4.app.FragmentActivity
    public void onBackPressed() {
        if (!this.isHideIndex) {
            ProductEntityManage.getInstance().setUploadList(this.selectList);
            Intent intent = new Intent();
            intent.putExtra("APPEND_MODE", this.appendMode);
            setResult(-1, intent);
        }
        super.onBackPressed();
    }
}
