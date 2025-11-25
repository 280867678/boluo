package com.slzhibo.library.ui.view.widget.indexablerv;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import com.slzhibo.library.R;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes11.dex */
public class IndexBar extends View {
    private ArrayList<EntityWrapper> mDatas;
    private float mIndexHeight;
    private int mSelectionPosition;
    private float mTextSpace;
    private int mTotalHeight;
    private List<String> mIndexList = new ArrayList();
    private HashMap<String, Integer> mMapping = new HashMap<>();
    private Paint mPaint = new Paint(1);
    private Paint mFocusPaint = new Paint(1);

    public IndexBar(Context context) {
        super(context);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void init(Drawable drawable, int i, int i2, float f, float f2) {
        if (Build.VERSION.SDK_INT >= 16) {
            setBackground(drawable);
        } else {
            setBackgroundDrawable(drawable);
        }
        this.mTextSpace = f2;
        this.mPaint.setColor(i);
        this.mPaint.setTextAlign(Paint.Align.CENTER);
        this.mPaint.setTextSize(f);
        this.mFocusPaint.setTextAlign(Paint.Align.CENTER);
        this.mFocusPaint.setTextSize(f + ((int) TypedValue.applyDimension(1, 1.0f, getResources().getDisplayMetrics())));
        this.mFocusPaint.setColor(i2);
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        MeasureSpec.getMode(i);
        int size = MeasureSpec.getSize(i2);
        if (this.mIndexList.size() > 0) {
            this.mTotalHeight = (int) (((this.mIndexList.size() - 1) * this.mPaint.getTextSize()) + this.mFocusPaint.getTextSize() + ((this.mIndexList.size() + 1) * this.mTextSpace));
        }
        if (this.mTotalHeight > size) {
            this.mTotalHeight = size;
        }
        super.onMeasure(i, MeasureSpec.makeMeasureSpec(this.mTotalHeight, 1073741824));
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.mIndexList.size() != 0) {
            this.mIndexHeight = getHeight() / this.mIndexList.size();
            for (int i = 0; i < this.mIndexList.size(); i++) {
                if (this.mSelectionPosition == i) {
                    float f = this.mIndexHeight;
                    canvas.drawText(this.mIndexList.get(i), getWidth() / 2, (0.85f * f) + (f * i), this.mFocusPaint);
                } else {
                    float f2 = this.mIndexHeight;
                    canvas.drawText(this.mIndexList.get(i), getWidth() / 2, (0.85f * f2) + (f2 * i), this.mPaint);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int getPositionForPointY(float f) {
        if (this.mIndexList.size() <= 0) {
            return -1;
        }
        int i = (int) (f / this.mIndexHeight);
        if (i < 0) {
            return 0;
        }
        return i > this.mIndexList.size() + (-1) ? this.mIndexList.size() - 1 : i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int getSelectionPosition() {
        return this.mSelectionPosition;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setSelectionPosition(int i) {
        this.mSelectionPosition = i;
        invalidate();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int getFirstRecyclerViewPositionBySelection() {
        String str = this.mIndexList.get(this.mSelectionPosition);
        if (this.mMapping.containsKey(str)) {
            return this.mMapping.get(str).intValue();
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public List<String> getIndexList() {
        return this.mIndexList;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setDatas(boolean z, ArrayList<EntityWrapper> arrayList) {
        ArrayList arrayList2;
        this.mDatas = arrayList;
        this.mIndexList.clear();
        this.mMapping.clear();
        if (z) {
            this.mIndexList = Arrays.asList(getResources().getStringArray(R.array.fq_indexable_rv_letter));
            this.mIndexList = new ArrayList(this.mIndexList);
            arrayList2 = new ArrayList();
        } else {
            arrayList2 = null;
        }
        for (int i = 0; i < arrayList.size(); i++) {
            EntityWrapper entityWrapper = arrayList.get(i);
            if (entityWrapper.getItemType() == 2147483646 || entityWrapper.getIndexTitle() == null) {
                String index = entityWrapper.getIndex();
                if (!TextUtils.isEmpty(index)) {
                    if (!z) {
                        this.mIndexList.add(index);
                    } else if ("#".equals(index)) {
                        this.mIndexList.add("#");
                    } else if (this.mIndexList.indexOf(index) < 0) {
                        if (entityWrapper.getHeaderFooterType() == 1 && arrayList2.indexOf(index) < 0) {
                            arrayList2.add(index);
                        } else if (entityWrapper.getHeaderFooterType() == 2) {
                            this.mIndexList.add(index);
                        }
                    }
                    if (!this.mMapping.containsKey(index)) {
                        this.mMapping.put(index, Integer.valueOf(i));
                    }
                }
            }
        }
        if (z) {
            this.mIndexList.addAll(0, arrayList2);
        }
        requestLayout();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setSelection(int i) {
        int indexOf;
        ArrayList<EntityWrapper> arrayList = this.mDatas;
        if (arrayList != null && arrayList.size() > i && i >= 0 && this.mSelectionPosition != (indexOf = this.mIndexList.indexOf(this.mDatas.get(i).getIndex())) && indexOf >= 0) {
            this.mSelectionPosition = indexOf;
            invalidate();
        }
    }
}
