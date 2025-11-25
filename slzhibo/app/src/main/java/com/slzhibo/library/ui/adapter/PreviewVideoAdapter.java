package com.slzhibo.library.ui.adapter;

import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;
import com.slzhibo.library.model.HJProductContentEntity;
import com.slzhibo.library.ui.activity.shelf.VodPlayerFragment;
import com.slzhibo.library.ui.fragment.ml.MLImagePreviewFragment;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes10.dex */
public class PreviewVideoAdapter extends FragmentPagerAdapter {
    private boolean isImagePreviewMode;
    private boolean isMLPreviewMode;
    private boolean isOnlinePreviewMode;
    private List<HJProductContentEntity> mItems;
    private OnPrimaryItemSetListener mListener;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes10.dex */
    public interface OnPrimaryItemSetListener {
        void onPrimaryItemSet(int i);
    }

    public PreviewVideoAdapter(FragmentManager fragmentManager, boolean z, OnPrimaryItemSetListener onPrimaryItemSetListener) {
        this(fragmentManager, z, true, false, onPrimaryItemSetListener);
    }

    public PreviewVideoAdapter(FragmentManager fragmentManager, boolean z, boolean z2, boolean z3, OnPrimaryItemSetListener onPrimaryItemSetListener) {
        super(fragmentManager);
        this.mItems = new ArrayList();
        this.isImagePreviewMode = z;
        this.isOnlinePreviewMode = z2;
        this.isMLPreviewMode = z3;
        this.mListener = onPrimaryItemSetListener;
    }

    @Override // androidx.fragment.app.FragmentPagerAdapter
    public Fragment getItem(int i) {
        return this.isImagePreviewMode ? MLImagePreviewFragment.newInstance(this.mItems.get(i), !this.isOnlinePreviewMode) : VodPlayerFragment.newInstance(this.isMLPreviewMode, this.mItems.get(i));
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public int getCount() {
        return this.mItems.size();
    }

    @Override // androidx.fragment.app.FragmentPagerAdapter, androidx.viewpager.widget.PagerAdapter
    public void setPrimaryItem(ViewGroup viewGroup, int i, Object obj) {
        super.setPrimaryItem(viewGroup, i, obj);
        OnPrimaryItemSetListener onPrimaryItemSetListener = this.mListener;
        if (onPrimaryItemSetListener != null) {
            onPrimaryItemSetListener.onPrimaryItemSet(i);
        }
    }

    public HJProductContentEntity getMediaItem(int i) {
        return this.mItems.get(i);
    }

    public void addAll(List<HJProductContentEntity> list) {
        this.mItems.addAll(list);
    }
}
