package com.example.boluouitest2zhibo.ViewPager;



import android.content.Context;
import android.database.DataSetObservable;
import android.database.DataSetObserver;





import android.content.Context;
import android.database.DataSetObservable;
import android.database.DataSetObserver;

import com.example.boluouitest2zhibo.ViewPager.IPagerIndicator.IPagerIndicator;
import com.example.boluouitest2zhibo.ViewPager.IPagerTitleView.IPagerTitleView;


/* renamed from: com.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.abs.CommonNavigatorAdapter */
/* loaded from: classes6.dex */
public abstract class CommonNavigatorAdapter {
//    private final DataSetObservable mDataSetObservable = new DataSetObservable();
//
//    public abstract int getCount();
//
//    public abstract IPagerIndicator getIndicator(Context context);
//
//    public abstract IPagerTitleView getTitleView(Context context, int i);
//
//    public float getTitleWeight(Context context, int i) {
//        return 1.0f;
//    }
//
//    public final void registerDataSetObserver(DataSetObserver dataSetObserver) {
//        this.mDataSetObservable.registerObserver(dataSetObserver);
//    }
//
//    public final void unregisterDataSetObserver(DataSetObserver dataSetObserver) {
//        this.mDataSetObservable.unregisterObserver(dataSetObserver);
//    }
//
//    public final void notifyDataSetChanged() {
//        this.mDataSetObservable.notifyChanged();
//    }
//
//    public final void notifyDataSetInvalidated() {
//        this.mDataSetObservable.notifyInvalidated();
//    }










    /* renamed from: a */
    public final DataSetObservable f13255a = new DataSetObservable();

    /* renamed from: a */
    public abstract int mo8987a();

    /* renamed from: a */
    public abstract IPagerIndicator mo8986a(Context context);

    /* renamed from: a */
    public abstract IPagerTitleView mo8985a(Context context, int i);

    /* renamed from: a */
    public final void m8984a(DataSetObserver dataSetObserver) {
        this.f13255a.registerObserver(dataSetObserver);
    }

    /* renamed from: b */
    public float mo8982b(Context context, int i) {
        return 1.0f;
    }

    /* renamed from: b */
    public final void m8981b(DataSetObserver dataSetObserver) {
        this.f13255a.unregisterObserver(dataSetObserver);
    }

    /* renamed from: b */
    public final void m8983b() {
        this.f13255a.notifyChanged();
    }


}


