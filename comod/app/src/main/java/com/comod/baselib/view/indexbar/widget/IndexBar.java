package com.comod.baselib.view.indexbar.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.support.v7.widget.LinearLayoutManager;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import com.comod.baselib.R$styleable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes.dex */
public class IndexBar extends View {
    public static String[] p = {"A", "B", "C", "D", "E", "F", "G", "H", "I", "J", "K", "L", "M", "N", "O", "P", "Q", "R", "S", "T", "U", "V", "W", "X", "Y", "Z", "#"};

    /* renamed from: b  reason: collision with root package name */
    public boolean f1071b;

    /* renamed from: c  reason: collision with root package name */
    public List<String> f1072c;

    /* renamed from: d  reason: collision with root package name */
    public int f1073d;

    /* renamed from: e  reason: collision with root package name */
    public int f1074e;

    /* renamed from: f  reason: collision with root package name */
    public int f1075f;

    /* renamed from: g  reason: collision with root package name */
    public Paint f1076g;

    /* renamed from: h  reason: collision with root package name */
    public int f1077h;

    /* renamed from: i  reason: collision with root package name */
    public int f1078i;
    public e.f.a.e.e.b.a j;
    public TextView k;
    public List<? extends e.f.a.e.e.a.b> l;
    public LinearLayoutManager m;
    public int n;
    public b o;

    /* loaded from: classes.dex */
    public class a implements b {
        public a() {
        }

        @Override // com.comod.baselib.view.indexbar.widget.IndexBar.b
        public void onIndexPressed(int i2, String str) {
            int a2;
            if (IndexBar.this.k != null) {
                IndexBar.this.k.setVisibility(0);
                IndexBar.this.k.setText(str);
            }
            if (IndexBar.this.m != null && (a2 = IndexBar.this.a(str)) != -1) {
                IndexBar.this.m.scrollToPositionWithOffset(a2, 0);
            }
        }

        @Override // com.comod.baselib.view.indexbar.widget.IndexBar.b
        public void onMotionEventEnd() {
            if (IndexBar.this.k != null) {
                IndexBar.this.k.setVisibility(8);
            }
        }
    }

    /* loaded from: classes.dex */
    public interface b {
        void onIndexPressed(int i2, String str);

        void onMotionEventEnd();
    }

    public IndexBar(Context context) {
        this(context, null);
    }

    public e.f.a.e.e.b.a getDataHelper() {
        return this.j;
    }

    public int getHeaderViewCount() {
        return this.n;
    }

    public b getmOnIndexPressedListener() {
        return this.o;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        int paddingTop = getPaddingTop();
        for (int i2 = 0; i2 < this.f1072c.size(); i2++) {
            String str = this.f1072c.get(i2);
            Paint.FontMetrics fontMetrics = this.f1076g.getFontMetrics();
            canvas.drawText(str, (this.f1073d / 2) - (this.f1076g.measureText(str) / 2.0f), (this.f1075f * i2) + paddingTop + ((int) (((this.f1075f - fontMetrics.bottom) - fontMetrics.top) / 2.0f)), this.f1076g);
        }
    }

    @Override // android.view.View
    public void onMeasure(int i2, int i3) {
        int mode = MeasureSpec.getMode(i2);
        int size = MeasureSpec.getSize(i2);
        int mode2 = MeasureSpec.getMode(i3);
        int size2 = MeasureSpec.getSize(i3);
        Rect rect = new Rect();
        int i4 = 0;
        int i5 = 0;
        for (int i6 = 0; i6 < this.f1072c.size(); i6++) {
            String str = this.f1072c.get(i6);
            this.f1076g.getTextBounds(str, 0, str.length(), rect);
            i5 = Math.max(rect.width(), i5);
            i4 = Math.max(rect.height(), i4);
        }
        int size3 = this.f1072c.size() * i4;
        if (mode == Integer.MIN_VALUE) {
            size = Math.min(i5, size);
        } else if (mode != 1073741824) {
            size = i5;
        }
        if (mode2 == Integer.MIN_VALUE) {
            size2 = Math.min(size3, size2);
        } else if (mode2 != 1073741824) {
            size2 = size3;
        }
        setMeasuredDimension(size, size2);
    }

    @Override // android.view.View
    public void onSizeChanged(int i2, int i3, int i4, int i5) {
        super.onSizeChanged(i2, i3, i4, i5);
        this.f1073d = i2;
        this.f1074e = i3;
        List<String> list = this.f1072c;
        if (list != null && !list.isEmpty()) {
            a();
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            setBackgroundColor(this.f1077h);
        } else if (action != 2) {
            setBackgroundResource(17170445);
            b bVar = this.o;
            if (bVar != null) {
                bVar.onMotionEventEnd();
            }
            return true;
        }
        int y = (int) ((motionEvent.getY() - getPaddingTop()) / this.f1075f);
        if (y < 0) {
            y = 0;
        } else if (y >= this.f1072c.size()) {
            y = this.f1072c.size() - 1;
        }
        if (this.o != null && y > -1 && y < this.f1072c.size()) {
            this.o.onIndexPressed(y, this.f1072c.get(y));
        }
        return true;
    }

    public void setmOnIndexPressedListener(b bVar) {
        this.o = bVar;
    }

    public IndexBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public final void b() {
        if (this.f1071b) {
            this.f1072c = new ArrayList();
        } else {
            this.f1072c = Arrays.asList(p);
        }
    }

    public IndexBar(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.n = 0;
        a(context, attributeSet, i2);
    }

    public final void a(Context context, AttributeSet attributeSet, int i2) {
        int applyDimension = (int) TypedValue.applyDimension(2, 16.0f, getResources().getDisplayMetrics());
        this.f1077h = -16777216;
        this.f1078i = -16777216;
        TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R$styleable.IndexBar, i2, 0);
        int indexCount = obtainStyledAttributes.getIndexCount();
        for (int i3 = 0; i3 < indexCount; i3++) {
            int index = obtainStyledAttributes.getIndex(i3);
            if (index == R$styleable.IndexBar_indexBarTextSize) {
                applyDimension = obtainStyledAttributes.getDimensionPixelSize(index, applyDimension);
            } else if (index == R$styleable.IndexBar_indexBarPressBackground) {
                this.f1077h = obtainStyledAttributes.getColor(index, this.f1077h);
            } else if (index == R$styleable.IndexBar_indexBarTextColor) {
                this.f1078i = obtainStyledAttributes.getColor(index, this.f1078i);
            }
        }
        obtainStyledAttributes.recycle();
        b();
        this.f1076g = new Paint();
        this.f1076g.setAntiAlias(true);
        this.f1076g.setTextSize(applyDimension);
        this.f1076g.setColor(this.f1078i);
        setmOnIndexPressedListener(new a());
        this.j = new e.f.a.e.e.b.b();
    }

    public final void a() {
        this.f1075f = ((this.f1074e - getPaddingTop()) - getPaddingBottom()) / this.f1072c.size();
    }

    public final int a(String str) {
        List<? extends e.f.a.e.e.a.b> list = this.l;
        if (list == null || list.isEmpty() || TextUtils.isEmpty(str)) {
            return -1;
        }
        for (int i2 = 0; i2 < this.l.size(); i2++) {
            if (str.equals(((e.f.a.e.e.a.b) this.l.get(i2)).getBaseIndexTag())) {
                return i2 + getHeaderViewCount();
            }
        }
        return -1;
    }
}
