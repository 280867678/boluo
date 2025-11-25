package com.slzhibo.library.ui.view.widget.smartrefreshlayout.header.internal.pathview;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;

/* loaded from: classes2.dex */
public class PathsView extends View {
    public PathsDrawable mPathsDrawable;

    public PathsView(Context context) {
        this(context, null);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        this.mPathsDrawable.draw(canvas);
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        if (getTag() instanceof String) {
            parserPaths(getTag().toString());
        }
    }

    @Override // android.view.View
    public void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        super.onLayout(z, i2, i3, i4, i5);
        this.mPathsDrawable.setBounds(getPaddingLeft(), getPaddingTop(), Math.max((i4 - i2) - getPaddingRight(), getPaddingLeft()), Math.max((i5 - i3) - getPaddingTop(), getPaddingTop()));
    }

    @Override // android.view.View
    public void onMeasure(int i2, int i3) {
        PathsDrawable pathsDrawable = this.mPathsDrawable;
        super.setMeasuredDimension(View.resolveSize(pathsDrawable.getBounds().width() + getPaddingLeft() + getPaddingRight(), i2), View.resolveSize(pathsDrawable.getBounds().height() + getPaddingTop() + getPaddingBottom(), i3));
    }

    public void parserColors(int... iArr) {
        this.mPathsDrawable.parserColors(iArr);
    }

    public boolean parserPaths(String... strArr) {
        return this.mPathsDrawable.parserPaths(strArr);
    }

    public PathsView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mPathsDrawable = new PathsDrawable();
    }
}
