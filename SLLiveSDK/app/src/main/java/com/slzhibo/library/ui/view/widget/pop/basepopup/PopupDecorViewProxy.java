package com.slzhibo.library.ui.view.widget.pop.basepopup;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.Rect;
import android.os.Message;
//import android.support.constraint.solver.widgets.analyzer.BasicMeasure;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;

import androidx.constraintlayout.solver.widgets.analyzer.BasicMeasure;

import com.slzhibo.library.ui.view.widget.pop.basepopup.BasePopupEvent;
import com.slzhibo.library.ui.view.widget.pop.basepopup.BasePopupWindow;
import com.slzhibo.library.ui.view.widget.pop.util.KeyboardUtils;
import com.slzhibo.library.ui.view.widget.pop.util.PopupUiUtils;
import com.slzhibo.library.ui.view.widget.pop.util.log.PopupLog;
//import io.requery.android.database.sqlite.SQLiteDatabase;

/* access modifiers changed from: package-private */
public final class PopupDecorViewProxy extends ViewGroup implements KeyboardUtils.OnKeyboardChangeListener, BasePopupEvent.EventObserver, ClearMemoryObject {
    private final Rect anchorRect;
    private int childBottomMargin;
    private int childLeftMargin;
    private int childRightMargin;
    private int childTopMargin;
    private final Rect contentBounds;
    private final Rect contentRect;
    private final View.OnClickListener emptyInterceptClickListener;
    private boolean isStatusBarVisible;
    Rect keyboardBoundsCache;
    boolean keyboardVisibleCache;
    private final Rect lastKeyboardBounds;
    private final int[] location;
    private BasePopupHelper mHelper;
    private PopupMaskLayout mMaskLayout;
    private View mTarget;
    private final Rect popupRect;
    private final Rect touchableRect;

    public boolean shouldDelayChildPressedState() {
        return false;
    }

    private PopupDecorViewProxy(Context context) {
        super(context);
        this.popupRect = new Rect();
        this.anchorRect = new Rect();
        this.contentRect = new Rect();
        this.contentBounds = new Rect();
        this.touchableRect = new Rect();
        this.location = new int[2];
        this.lastKeyboardBounds = new Rect();
        this.emptyInterceptClickListener = new View.OnClickListener(this) {
            /* class com.slzhibo.library.ui.view.widget.pop.basepopup.PopupDecorViewProxy.AnonymousClass1 */

            public void onClick(View view) {
            }
        };
        this.isStatusBarVisible = true;
        this.keyboardVisibleCache = false;
    }

    PopupDecorViewProxy(Context context, BasePopupHelper basePopupHelper) {
        this(context);
        this.isStatusBarVisible = PopupUiUtils.isStatusBarVisible(context);
        init(basePopupHelper);
    }

    @SuppressLint({"ClickableViewAccessibility"})
    private void init(BasePopupHelper basePopupHelper) {
        this.mHelper = basePopupHelper;
        this.mHelper.observerEvent(this, this);
        BasePopupHelper basePopupHelper2 = this.mHelper;
        basePopupHelper2.mKeyboardStateChangeListener = this;
        setClipChildren(basePopupHelper2.isClipChildren());
        this.mMaskLayout = new PopupMaskLayout(getContext(), this.mHelper);
        setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        addViewInLayout(this.mMaskLayout, -1, new ViewGroup.LayoutParams(-1, -1));
    }

    public void wrapPopupDecorView(View view, WindowManager.LayoutParams layoutParams) {
        if (view == null) {
            throw new NullPointerException("contentView不能为空");
        } else if (view.getParent() == null) {
            int childCount = getChildCount();
            if (childCount >= 2) {
                removeViewsInLayout(1, childCount - 1);
            }
            this.mTarget = view;
            view.setOnClickListener(this.emptyInterceptClickListener);
            WindowManager.LayoutParams layoutParams2 = new WindowManager.LayoutParams();
            layoutParams2.copyFrom(layoutParams);
            layoutParams2.x = 0;
            layoutParams2.y = 0;
            View findViewById = view.findViewById(this.mHelper.contentRootId);
            if (findViewById != null) {
                ViewGroup.LayoutParams layoutParams3 = findViewById.getLayoutParams();
                if (layoutParams3 == null) {
                    layoutParams3 = new FrameLayout.LayoutParams(this.mHelper.getLayoutParams());
                } else {
                    layoutParams3.width = this.mHelper.getLayoutParams().width;
                    layoutParams3.height = this.mHelper.getLayoutParams().height;
                    if (layoutParams3 instanceof ViewGroup.MarginLayoutParams) {
                        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams3;
                        marginLayoutParams.leftMargin = this.mHelper.getLayoutParams().leftMargin;
                        marginLayoutParams.topMargin = this.mHelper.getLayoutParams().topMargin;
                        marginLayoutParams.rightMargin = this.mHelper.getLayoutParams().rightMargin;
                        marginLayoutParams.bottomMargin = this.mHelper.getLayoutParams().bottomMargin;
                    }
                }
                View view2 = (View) findViewById.getParent();
                if (PopupUiUtils.isPopupBackgroundView(view2)) {
                    ViewGroup.LayoutParams layoutParams4 = view2.getLayoutParams();
                    if (layoutParams4 == null) {
                        layoutParams4 = new ViewGroup.LayoutParams(layoutParams3);
                    } else {
                        layoutParams4.height = -1;
                        layoutParams4.width = -1;
                    }
                    view2.setLayoutParams(layoutParams4);
                }
                findViewById.setLayoutParams(layoutParams3);
                if (findViewById.isFocusable()) {
                    if (findViewById instanceof ViewGroup) {
                        ((ViewGroup) findViewById).setDescendantFocusability(262144);
                    }
                    PopupUiUtils.requestFocus(findViewById);
                }
                if (this.mHelper.isAutoShowInputMethod()) {
                    View view3 = this.mHelper.mAutoShowInputEdittext;
                    if (view3 == null) {
                        view3 = findViewById.findFocus();
                    }
                    if (view3 != null) {
                        findViewById = view3;
                    }
                    KeyboardUtils.open(findViewById, 350);
                }
            }
            layoutParams2.width = this.mHelper.getLayoutParams().width;
            layoutParams2.height = this.mHelper.getLayoutParams().height;
            this.childLeftMargin = this.mHelper.getLayoutParams().leftMargin;
            this.childTopMargin = this.mHelper.getLayoutParams().topMargin;
            this.childRightMargin = this.mHelper.getLayoutParams().rightMargin;
            this.childBottomMargin = this.mHelper.getLayoutParams().bottomMargin;
            this.mHelper.refreshNavigationBarBounds();
            if (layoutParams2.width > 0) {
                layoutParams2.width += this.childLeftMargin + this.childRightMargin;
            }
            if (layoutParams2.height > 0) {
                layoutParams2.height += this.childTopMargin + this.childBottomMargin;
            }
            addView(view, layoutParams2);
        }
    }

    /* access modifiers changed from: protected */
    public void onMeasure(int i, int i2) {
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            if (childAt == this.mMaskLayout) {
                measureChild(childAt, adjustWidthMeasureSpec(i, 268435456), adjustHeightMeasureSpec(i2, 268435456));
            } else {
                measureWrappedDecorView(childAt, adjustWidthMeasureSpec(i, SQLiteDatabase.ENABLE_WRITE_AHEAD_LOGGING), adjustHeightMeasureSpec(i2, SQLiteDatabase.ENABLE_WRITE_AHEAD_LOGGING));
            }
        }
        setMeasuredDimension(i, i2);
    }

    private int adjustWidthMeasureSpec(int i, int i2) {
        if ((805306368 & i2) == 0) {
            return i;
        }
        int size = View.MeasureSpec.getSize(i);
        int mode = View.MeasureSpec.getMode(i);
        BasePopupHelper basePopupHelper = this.mHelper;
        if ((i2 & basePopupHelper.overlayNavigationBarMode) == 0) {
            int navigationBarGravity = basePopupHelper.getNavigationBarGravity();
            int navigationBarSize = this.mHelper.getNavigationBarSize();
            if (navigationBarGravity == 3 || navigationBarGravity == 5) {
                size -= navigationBarSize;
            }
        }
        return View.MeasureSpec.makeMeasureSpec(size, mode);
    }

    private int adjustHeightMeasureSpec(int i, int i2) {
        if ((805306368 & i2) == 0) {
            return i;
        }
        int size = View.MeasureSpec.getSize(i);
        int mode = View.MeasureSpec.getMode(i);
        if ((this.mHelper.overlayStatusBarMode & i2) == 0 && this.isStatusBarVisible) {
            size -= PopupUiUtils.getStatusBarHeight();
        }
        BasePopupHelper basePopupHelper = this.mHelper;
        if ((i2 & basePopupHelper.overlayNavigationBarMode) == 0) {
            int navigationBarGravity = basePopupHelper.getNavigationBarGravity();
            int navigationBarSize = this.mHelper.getNavigationBarSize();
            if (navigationBarGravity == 48 || navigationBarGravity == 80) {
                size -= navigationBarSize;
            }
        }
        return View.MeasureSpec.makeMeasureSpec(size, mode);
    }

    private void measureWrappedDecorView(View view, int i, int i2) {
        int i3;
        int i4;
        int i5;
        int i6;
        if (view != null && view.getVisibility() != 8) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            int childMeasureSpec = ViewGroup.getChildMeasureSpec(i, 0, layoutParams.width);
            int childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i2, 0, layoutParams.height);
            int size = View.MeasureSpec.getSize(childMeasureSpec);
            int size2 = View.MeasureSpec.getSize(childMeasureSpec2);
            int mode = View.MeasureSpec.getMode(childMeasureSpec);
            int mode2 = View.MeasureSpec.getMode(childMeasureSpec2);
            int popupGravity = this.mHelper.getPopupGravity();
            int navigationBarGravity = this.mHelper.getNavigationBarGravity();
            int navigationBarSize = this.mHelper.getNavigationBarSize();
            if (this.mHelper.isWithAnchor()) {
                Rect anchorViewBound = this.mHelper.getAnchorViewBound();
                int i7 = anchorViewBound.left;
                int i8 = anchorViewBound.top;
                int i9 = anchorViewBound.right;
                int i10 = size - i9;
                int i11 = size2 - anchorViewBound.bottom;
                i4 = mode;
                i3 = mode2;
                if (this.mHelper.horizontalGravityMode == BasePopupWindow.GravityMode.ALIGN_TO_ANCHOR_SIDE) {
                    i7 = size - i7;
                } else {
                    i9 = i10;
                }
                if (this.mHelper.verticalGravityMode == BasePopupWindow.GravityMode.ALIGN_TO_ANCHOR_SIDE) {
                    i8 = size2 - anchorViewBound.top;
                    i11 = anchorViewBound.bottom;
                }
                if ((this.mHelper.overlayNavigationBarMode & SQLiteDatabase.ENABLE_WRITE_AHEAD_LOGGING) == 0) {
                    if (navigationBarGravity == 3) {
                        i7 -= navigationBarSize;
                    } else if (navigationBarGravity == 5) {
                        i9 -= navigationBarSize;
                    } else if (navigationBarGravity == 48) {
                        i8 -= navigationBarSize;
                    } else if (navigationBarGravity == 80) {
                        i11 -= navigationBarSize;
                    }
                }
                int i12 = popupGravity & 7;
                if (i12 == 3) {
                    if (layoutParams.width == -1) {
                        size = i7;
                    }
                    if (this.mHelper.isFitsizable()) {
                        size = Math.min(size, i7);
                    }
                } else if (i12 == 5) {
                    if (layoutParams.width == -1) {
                        size = i9;
                    }
                    if (this.mHelper.isFitsizable()) {
                        size = Math.min(size, i9);
                    }
                }
                int i13 = popupGravity & 112;
                if (i13 == 48) {
                    if (layoutParams.height == -1) {
                        size2 = i8;
                    }
                    if (this.mHelper.isFitsizable()) {
                        size2 = Math.min(size2, i8);
                    }
                } else if (i13 == 80) {
                    if (layoutParams.height == -1) {
                        size2 = i11;
                    }
                    if (this.mHelper.isFitsizable()) {
                        size2 = Math.min(size2, i11);
                    }
                }
            } else {
                i4 = mode;
                i3 = mode2;
            }
            boolean isAlignAnchorWidth = this.mHelper.isAlignAnchorWidth();
            int i14 = BasicMeasure.EXACTLY;
            if (isAlignAnchorWidth) {
                size = this.mHelper.getAnchorViewBound().width();
                i5 = BasicMeasure.EXACTLY;
            } else {
                i5 = i4;
            }
            if (this.mHelper.isAlignAnchorHeight()) {
                size2 = this.mHelper.getAnchorViewBound().height();
                i6 = BasicMeasure.EXACTLY;
            } else {
                i6 = i3;
            }
            if (this.mHelper.getMinWidth() > 0 && size < this.mHelper.getMinWidth()) {
                size = this.mHelper.getMinWidth();
                i5 = BasicMeasure.EXACTLY;
            }
            if (this.mHelper.getMaxWidth() > 0 && size > this.mHelper.getMaxWidth()) {
                size = this.mHelper.getMaxWidth();
                i5 = BasicMeasure.EXACTLY;
            }
            if (this.mHelper.getMinHeight() > 0 && size2 < this.mHelper.getMinHeight()) {
                size2 = this.mHelper.getMinHeight();
                i6 = BasicMeasure.EXACTLY;
            }
            if (this.mHelper.getMaxHeight() <= 0 || size2 <= this.mHelper.getMaxHeight()) {
                i14 = i6;
            } else {
                size2 = this.mHelper.getMaxHeight();
            }
            view.measure(View.MeasureSpec.makeMeasureSpec(size, i5), View.MeasureSpec.makeMeasureSpec(size2, i14));
        }
    }

    /* access modifiers changed from: protected */
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        getLocationOnScreen(this.location);
        layoutInternal(i, i2, i3, i4);
    }

    /* JADX WARNING: Removed duplicated region for block: B:145:0x034d  */
    /* JADX WARNING: Removed duplicated region for block: B:147:0x0366  */
    @SuppressLint({"RtlHardcoded"})
    private void layoutInternal(int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int childCount = getChildCount();
        char c = 0;
        int i10 = i2;
        int i11 = 0;
        while (i11 < childCount) {
            View childAt = getChildAt(i11);
            if (childAt.getVisibility() == 8) {
                i5 = childCount;
            } else {
                Object[] objArr = new Object[2];
                objArr[c] = childAt;
                objArr[1] = Integer.valueOf(i10);
                PopupLog.i("lllay", objArr);
                int i12 = this.mHelper.overlayStatusBarMode;
                PopupMaskLayout popupMaskLayout = this.mMaskLayout;
                int i13 = SQLiteDatabase.ENABLE_WRITE_AHEAD_LOGGING;
                if ((i12 & (childAt == popupMaskLayout ? 268435456 : SQLiteDatabase.ENABLE_WRITE_AHEAD_LOGGING)) != 0) {
                    i10 = 0;
                } else if (i10 == 0) {
                    i10 += PopupUiUtils.getStatusBarHeight();
                }
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight = childAt.getMeasuredHeight();
                this.contentBounds.set(i, i10, i3, i4);
                int navigationBarGravity = this.mHelper.getNavigationBarGravity();
                int i14 = this.mHelper.overlayNavigationBarMode;
                if (childAt == this.mMaskLayout) {
                    i13 = 268435456;
                }
                int navigationBarSize = (i14 & i13) == 0 ? this.mHelper.getNavigationBarSize() : 0;
                if (navigationBarGravity == 3) {
                    this.contentBounds.left += navigationBarSize;
                } else if (navigationBarGravity == 5) {
                    this.contentBounds.right -= navigationBarSize;
                } else if (navigationBarGravity == 48) {
                    this.contentBounds.top += navigationBarSize;
                } else if (navigationBarGravity == 80) {
                    this.contentBounds.bottom -= navigationBarSize;
                }
                int popupGravity = this.mHelper.getPopupGravity();
                int offsetX = this.mHelper.getOffsetX();
                int offsetY = this.mHelper.getOffsetY();
                boolean z = this.mHelper.isAlignBackground() && this.mHelper.getAlignBackgroundGravity() != 0;
                if (childAt == this.mMaskLayout) {
                    Rect rect = this.contentBounds;
                    BasePopupHelper basePopupHelper = this.mHelper;
                    rect.offset(basePopupHelper.maskOffsetX, basePopupHelper.maskOffsetY);
                    Rect rect2 = this.contentBounds;
                    int i15 = rect2.left;
                    childAt.layout(i15, rect2.top, getMeasuredWidth() + i15, this.contentBounds.top + getMeasuredHeight());
                    i5 = childCount;
                    i6 = i10;
                } else {
                    this.anchorRect.set(this.mHelper.getAnchorViewBound());
                    Rect rect3 = this.anchorRect;
                    int[] iArr = this.location;
                    i5 = childCount;
                    rect3.offset(-iArr[0], -iArr[1]);
                    boolean isWithAnchor = this.mHelper.isWithAnchor();
                    boolean z2 = this.mHelper.horizontalGravityMode == BasePopupWindow.GravityMode.ALIGN_TO_ANCHOR_SIDE;
                    i6 = i10;
                    boolean z3 = this.mHelper.verticalGravityMode == BasePopupWindow.GravityMode.ALIGN_TO_ANCHOR_SIDE;
                    if (this.mHelper.layoutDirection == 1) {
                        offsetX = (~offsetX) + 1;
                    }
                    int i16 = popupGravity & 7;
                    if (i16 != 1) {
                        if (i16 != 3) {
                            if (i16 != 5) {
                                if (isWithAnchor) {
                                    this.contentRect.left = this.anchorRect.left;
                                } else {
                                    this.contentRect.left = this.contentBounds.left;
                                }
                            } else if (isWithAnchor) {
                                this.contentRect.left = z2 ? this.anchorRect.right - measuredWidth : this.anchorRect.right;
                            } else {
                                this.contentRect.left = this.contentBounds.right - measuredWidth;
                            }
                        } else if (isWithAnchor) {
                            this.contentRect.left = z2 ? this.anchorRect.left : this.anchorRect.left - measuredWidth;
                        } else {
                            this.contentRect.left = this.contentBounds.left;
                        }
                    } else if (isWithAnchor) {
                        Rect rect4 = this.contentRect;
                        Rect rect5 = this.anchorRect;
                        rect4.left = rect5.left;
                        offsetX += rect5.centerX() - (this.contentRect.left + (measuredWidth >> 1));
                    } else {
                        Rect rect6 = this.contentRect;
                        Rect rect7 = this.contentBounds;
                        rect6.left = rect7.left + ((rect7.width() - measuredWidth) >> 1);
                    }
                    Rect rect8 = this.contentRect;
                    rect8.left += this.childLeftMargin - this.childRightMargin;
                    int i17 = popupGravity & 112;
                    if (i17 != 16) {
                        if (i17 != 48) {
                            if (i17 != 80) {
                                if (isWithAnchor) {
                                    rect8.top = this.anchorRect.bottom;
                                } else {
                                    rect8.top = this.contentBounds.top;
                                }
                            } else if (isWithAnchor) {
                                int i18 = this.anchorRect.bottom;
                                if (z3) {
                                    i18 -= measuredHeight;
                                }
                                rect8.top = i18;
                            } else {
                                rect8.top = this.contentBounds.bottom - measuredHeight;
                            }
                        } else if (isWithAnchor) {
                            int i19 = this.anchorRect.top;
                            if (!z3) {
                                i19 -= measuredHeight;
                            }
                            rect8.top = i19;
                        } else {
                            rect8.top = this.contentBounds.top;
                        }
                    } else if (isWithAnchor) {
                        Rect rect9 = this.anchorRect;
                        rect8.top = rect9.bottom;
                        offsetY += rect9.centerY() - (this.contentRect.top + (measuredHeight >> 1));
                    } else {
                        Rect rect10 = this.contentBounds;
                        rect8.top = rect10.top + ((rect10.height() - measuredHeight) >> 1);
                    }
                    Rect rect11 = this.contentRect;
                    rect11.top = (rect11.top + this.childTopMargin) - this.childBottomMargin;
                    if (this.mHelper.isAutoLocatePopup() && this.mHelper.isWithAnchor()) {
                        int i20 = this.contentRect.top + measuredHeight + offsetY;
                        if (i17 != 48) {
                            if (z3) {
                                i8 = this.anchorRect.bottom;
                            } else {
                                i8 = this.contentBounds.height() - this.anchorRect.bottom;
                            }
                            if (measuredHeight > i8) {
                                if (z3) {
                                    i9 = 0;
                                } else {
                                    i9 = i20 - this.anchorRect.top;
                                }
                                offsetY -= i9;
                            }
                        } else {
                            int i21 = this.anchorRect.top;
                            if (z3) {
                                i21 = i4 - i21;
                            }
                            if (measuredHeight > i21) {
                                if (z3) {
                                    i7 = 0;
                                } else {
                                    i7 = this.anchorRect.bottom - this.contentRect.top;
                                }
                                offsetY += i7;
                            }
                        }
                    }
                    Rect rect12 = this.contentRect;
                    int i22 = rect12.left;
                    int i23 = rect12.top;
                    rect12.set(i22, i23, measuredWidth + i22, measuredHeight + i23);
                    this.contentRect.offset(offsetX, offsetY);
                    if (!this.contentBounds.contains(this.contentRect)) {
                        Rect rect13 = this.contentRect;
                        int i24 = rect13.left;
                        int i25 = this.contentBounds.left;
                        if (i24 < i25) {
                            rect13.offsetTo(i25, rect13.top);
                        }
                        Rect rect14 = this.contentRect;
                        int i26 = rect14.right;
                        Rect rect15 = this.contentBounds;
                        int i27 = rect15.right;
                        if (i26 > i27) {
                            int i28 = i26 - i27;
                            int i29 = rect14.left;
                            int i30 = rect15.left;
                            if (i28 > i29 - i30) {
                                rect14.offsetTo(i30, rect14.top);
                                this.contentRect.right = this.contentBounds.right;
                            } else {
                                rect14.offset(-i28, 0);
                            }
                        }
                        Rect rect16 = this.contentRect;
                        int i31 = rect16.top;
                        int i32 = this.contentBounds.top;
                        if (i31 < i32) {
                            rect16.offsetTo(rect16.left, i32);
                        }
                        Rect rect17 = this.contentRect;
                        int i33 = rect17.bottom;
                        Rect rect18 = this.contentBounds;
                        int i34 = rect18.bottom;
                        if (i33 > i34) {
                            int i35 = i33 - i34;
                            if (i35 > i33 - i34) {
                                rect17.offsetTo(rect17.left, rect18.top);
                                this.contentRect.bottom = this.contentBounds.bottom;
                            } else {
                                rect17.offset(0, -i35);
                                this.touchableRect.set(this.contentRect);
                                Rect rect19 = this.touchableRect;
                                rect19.left += this.childLeftMargin;
                                rect19.top += this.childTopMargin;
                                rect19.right -= this.childRightMargin;
                                rect19.bottom -= this.childBottomMargin;
                                Rect rect20 = this.contentRect;
                                childAt.layout(rect20.left, rect20.top, rect20.right, rect20.bottom);
                                if (z) {
                                    PopupMaskLayout popupMaskLayout2 = this.mMaskLayout;
                                    int alignBackgroundGravity = this.mHelper.getAlignBackgroundGravity();
                                    Rect rect21 = this.contentRect;
                                    popupMaskLayout2.handleAlignBackground(alignBackgroundGravity, rect21.left, rect21.top, rect21.right, rect21.bottom);
                                }
                                if (isWithAnchor) {
                                    this.popupRect.set(this.contentRect);
                                    this.mHelper.onPopupLayout(this.popupRect, this.anchorRect);
                                }
                            }
                        }
                    }
                    this.touchableRect.set(this.contentRect);
                    Rect rect192 = this.touchableRect;
                    rect192.left += this.childLeftMargin;
                    rect192.top += this.childTopMargin;
                    rect192.right -= this.childRightMargin;
                    rect192.bottom -= this.childBottomMargin;
                    Rect rect202 = this.contentRect;
                    childAt.layout(rect202.left, rect202.top, rect202.right, rect202.bottom);
                    if (z) {
                    }
                    if (isWithAnchor) {
                    }
                }
                i10 = i6;
            }
            i11++;
            childCount = i5;
            c = 0;
        }
    }

    /* access modifiers changed from: protected */
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        PopupMaskLayout popupMaskLayout = this.mMaskLayout;
        if (popupMaskLayout != null) {
            popupMaskLayout.handleStart(-2);
        }
        BasePopupHelper basePopupHelper = this.mHelper;
        if (basePopupHelper != null) {
            basePopupHelper.onAttachToWindow();
        }
    }

    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        BasePopupHelper basePopupHelper = this.mHelper;
        if (basePopupHelper != null && basePopupHelper.onInterceptTouchEvent(motionEvent)) {
            return true;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.childLeftMargin > 0 || this.childTopMargin > 0 || this.childRightMargin > 0 || this.childBottomMargin > 0) {
            if (this.mMaskLayout == null) {
                return super.dispatchTouchEvent(motionEvent);
            }
            int x = (int) motionEvent.getX();
            int y = (int) motionEvent.getY();
            if (this.contentRect.contains(x, y) && !this.touchableRect.contains(x, y)) {
                return this.mMaskLayout.dispatchTouchEvent(motionEvent);
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        KeyEvent.DispatcherState keyDispatcherState;
        BasePopupHelper basePopupHelper = this.mHelper;
        if (basePopupHelper != null && basePopupHelper.onDispatchKeyEvent(keyEvent)) {
            return true;
        }
        if (keyEvent.getKeyCode() != 4) {
            return super.dispatchKeyEvent(keyEvent);
        }
        if (getKeyDispatcherState() == null) {
            return super.dispatchKeyEvent(keyEvent);
        }
        if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
            KeyEvent.DispatcherState keyDispatcherState2 = getKeyDispatcherState();
            if (keyDispatcherState2 != null) {
                keyDispatcherState2.startTracking(keyEvent, this);
            }
            return true;
        } else if (keyEvent.getAction() != 1 || (keyDispatcherState = getKeyDispatcherState()) == null || !keyDispatcherState.isTracking(keyEvent) || keyEvent.isCanceled() || this.mHelper == null) {
            return super.dispatchKeyEvent(keyEvent);
        } else {
            PopupLog.i("PopupDecorViewProxy", "dispatchKeyEvent: >>> onBackPressed");
            return this.mHelper.onBackPressed();
        }
    }

    public boolean onTouchEvent(MotionEvent motionEvent) {
        BasePopupHelper basePopupHelper = this.mHelper;
        if (basePopupHelper != null && basePopupHelper.onTouchEvent(motionEvent)) {
            return true;
        }
        int x = (int) motionEvent.getX();
        int y = (int) motionEvent.getY();
        if (motionEvent.getAction() != 0 || (x >= 0 && x < getWidth() && y >= 0 && y < getHeight())) {
            if (motionEvent.getAction() == 4 && this.mHelper != null) {
                PopupLog.i("PopupDecorViewProxy", "onTouchEvent:[ACTION_OUTSIDE] >>> onOutSideTouch");
                return this.mHelper.onOutSideTouch();
            }
        } else if (this.mHelper != null) {
            PopupLog.i("PopupDecorViewProxy", "onTouchEvent:[ACTION_DOWN] >>> onOutSideTouch");
            return this.mHelper.onOutSideTouch();
        }
        return super.onTouchEvent(motionEvent);
    }

    /* access modifiers changed from: protected */
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        clear(true);
    }

    public void updateLayout() {
        BasePopupHelper basePopupHelper = this.mHelper;
        if (basePopupHelper != null) {
            basePopupHelper.onUpdate();
        }
        PopupMaskLayout popupMaskLayout = this.mMaskLayout;
        if (popupMaskLayout != null) {
            popupMaskLayout.update();
        }
        requestLayout();
    }

    /* access modifiers changed from: protected */
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        (getContext() instanceof Activity ? ((Activity) getContext()).getWindow().getDecorView() : this).post(new Runnable() {
            /* class com.slzhibo.library.ui.view.widget.pop.basepopup.PopupDecorViewProxy.AnonymousClass2 */

            public void run() {
                PopupDecorViewProxy.this.updateLayout();
            }
        });
    }

    @Override // com.slzhibo.library.ui.view.widget.pop.basepopup.BasePopupEvent.EventObserver
    public void onEvent(Message message) {
        Rect rect;
        if (message.what == 3 && (rect = this.keyboardBoundsCache) != null) {
            onKeyboardChange(rect, this.keyboardVisibleCache);
        }
    }

    public void onWindowFocusChanged(boolean z) {
        BasePopupWindow basePopupWindow;
        super.onWindowFocusChanged(z);
        BasePopupHelper basePopupHelper = this.mHelper;
        if (basePopupHelper != null && (basePopupWindow = basePopupHelper.mPopupWindow) != null) {
            basePopupWindow.onWindowFocusChanged(this, z);
        }
    }

    @Override // com.slzhibo.library.ui.view.widget.pop.util.KeyboardUtils.OnKeyboardChangeListener
    public void onKeyboardChange(Rect rect, boolean z) {
        int i;
        if (!this.mHelper.isOutSideTouchable() || this.mHelper.isOverlayStatusbar()) {
            int i2 = 0;
            if (((this.mHelper.flag & 1048576) != 0) || (PopupUiUtils.getScreenOrientation() != 2 && (this.mHelper.getSoftInputMode() == 32 || this.mHelper.getSoftInputMode() == 16))) {
                if (this.keyboardBoundsCache == null) {
                    this.keyboardBoundsCache = new Rect();
                }
                this.keyboardBoundsCache.set(rect);
                this.keyboardVisibleCache = z;
                BasePopupHelper basePopupHelper = this.mHelper;
                View view = basePopupHelper.keybaordAlignView;
                if (!((basePopupHelper.flag & 65536) == 0 || (i = basePopupHelper.keybaordAlignViewId) == 0)) {
                    view = this.mTarget.findViewById(i);
                }
                if ((this.mHelper.flag & 131072) != 0 || view == null) {
                    view = this.mTarget;
                }
                boolean z2 = (this.mHelper.flag & 524288) != 0;
                view.getLocationOnScreen(this.location);
                int height = this.location[1] + view.getHeight();
                if (z && rect.height() > 0) {
                    int i3 = rect.top;
                    int i4 = i3 - height;
                    if (height > i3 || (this.mHelper.flag & 262144) == 0 || !this.lastKeyboardBounds.isEmpty()) {
                        i2 = (!this.mHelper.isWithAnchor() || (PopupUiUtils.computeGravity(this.popupRect, this.anchorRect) & 112) != 48) ? i4 : i4 - this.mHelper.getAnchorViewBound().height();
                    }
                }
                if (z2) {
                    animateTranslate(this.mTarget, z, i2);
                } else {
                    View view2 = this.mTarget;
                    view2.setTranslationY(z ? view2.getTranslationY() + ((float) i2) : 0.0f);
                }
                if (z) {
                    this.lastKeyboardBounds.set(rect);
                } else {
                    this.lastKeyboardBounds.setEmpty();
                }
            }
        }
    }

    private void animateTranslate(View view, boolean z, int i) {
        view.animate().cancel();
        if (z) {
            view.animate().translationYBy((float) i).setDuration(300).start();
        } else {
            view.animate().translationY(0.0f).setDuration(200).start();
        }
    }

    public void clear(boolean z) {
        BasePopupHelper basePopupHelper = this.mHelper;
        if (basePopupHelper != null) {
            basePopupHelper.mKeyboardStateChangeListener = null;
            basePopupHelper.removeEventObserver(this);
        }
        PopupMaskLayout popupMaskLayout = this.mMaskLayout;
        if (popupMaskLayout != null) {
            popupMaskLayout.clear(z);
        }
        View view = this.mTarget;
        if (view != null) {
            view.setOnClickListener(null);
        }
        this.mHelper = null;
        this.mTarget = null;
    }
}
