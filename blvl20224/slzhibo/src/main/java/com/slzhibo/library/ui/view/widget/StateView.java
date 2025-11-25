package com.slzhibo.library.ui.view.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.support.annotation.LayoutRes;
import android.support.annotation.NonNull;
import android.support.v4.view.NestedScrollingChild;
import android.support.v4.view.NestedScrollingParent;
import android.support.v4.view.ScrollingView;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.WindowManager;
import android.widget.AdapterView;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import com.slzhibo.library.R$attr;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$styleable;
import e.t.a.h.f.k.j;

/* loaded from: classes2.dex */
public class StateView extends View {

    /* renamed from: b  reason: collision with root package name */
    public int f4987b;

    /* renamed from: c  reason: collision with root package name */
    public int f4988c;

    /* renamed from: d  reason: collision with root package name */
    public int f4989d;

    /* renamed from: e  reason: collision with root package name */
    public View f4990e;

    /* renamed from: f  reason: collision with root package name */
    public View f4991f;

    /* renamed from: g  reason: collision with root package name */
    public View f4992g;

    /* renamed from: h  reason: collision with root package name */
    public LoadingView f4993h;

    /* renamed from: i  reason: collision with root package name */
    public LayoutInflater f4994i;
    public e j;
    public d k;
    public RelativeLayout.LayoutParams l;
    public j m;

    /* loaded from: classes2.dex */
    public class a implements OnClickListener {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ View f4995b;

        /* renamed from: com.slzhibo.library.ui.view.widget.StateView$a$a  reason: collision with other inner class name */
        /* loaded from: classes2.dex */
        public class RunnableC0032a implements Runnable {
            public RunnableC0032a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                StateView.this.j.a();
            }
        }

        public a(View view) {
            this.f4995b = view;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (StateView.this.j != null) {
                StateView.this.c();
                this.f4995b.postDelayed(new RunnableC0032a(), 400L);
            }
        }
    }

    /* loaded from: classes2.dex */
    public class b implements OnClickListener {

        /* loaded from: classes2.dex */
        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                StateView.this.j.a();
            }
        }

        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (StateView.this.j != null) {
                StateView.this.c();
                StateView.this.f4991f.postDelayed(new a(), 400L);
            }
        }
    }

    /* loaded from: classes2.dex */
    public class c extends AnimatorListenerAdapter {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ boolean f5000b;

        /* renamed from: c  reason: collision with root package name */
        public final /* synthetic */ View f5001c;

        public c(StateView stateView, boolean z, View view) {
            this.f5000b = z;
            this.f5001c = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            if (!this.f5000b) {
                this.f5001c.setVisibility(8);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            super.onAnimationStart(animator);
            if (this.f5000b) {
                this.f5001c.setVisibility(0);
            }
        }
    }

    /* loaded from: classes2.dex */
    public interface d {
        void a(int i2, View view);
    }

    /* loaded from: classes2.dex */
    public interface e {
        void a();
    }

    public StateView(Context context) {
        this(context, null);
    }

    public static StateView e(@NonNull View view) {
        return a(view, false);
    }

    private int getActionBarHeight() {
        TypedValue typedValue = new TypedValue();
        if (getContext().getTheme().resolveAttribute(R$attr.actionBarSize, typedValue, true)) {
            return TypedValue.complexToDimensionPixelSize(typedValue.data, getResources().getDisplayMetrics());
        }
        return 0;
    }

    public View c() {
        if (this.f4992g == null) {
            this.f4992g = a(this.f4989d, 2);
            this.f4993h = (LoadingView) this.f4992g.findViewById(R$id.iv_loading);
        }
        c(this.f4992g);
        LoadingView loadingView = this.f4993h;
        if (loadingView != null) {
            loadingView.b();
        }
        return this.f4992g;
    }

    public View d() {
        if (this.f4991f == null) {
            this.f4991f = a(this.f4988c, 1);
            View findViewById = this.f4991f.findViewById(R$id.tv_btn_reload);
            if (findViewById != null) {
                findViewById.setOnClickListener(new a(findViewById));
            } else {
                this.f4991f.setOnClickListener(new b());
            }
        }
        LoadingView loadingView = this.f4993h;
        if (loadingView != null) {
            loadingView.c();
        }
        c(this.f4991f);
        return this.f4991f;
    }

    @Override // android.view.View
    public void dispatchDraw(Canvas canvas) {
    }

    @Override // android.view.View
    @SuppressLint({"MissingSuperCall"})
    public void draw(Canvas canvas) {
    }

    public LayoutInflater getInflater() {
        return this.f4994i;
    }

    @Override // android.view.View
    public void onMeasure(int i2, int i3) {
        setMeasuredDimension(0, 0);
    }

    public void setAnimatorProvider(j jVar) {
        this.m = jVar;
        b(this.f4990e);
        b(this.f4992g);
        b(this.f4991f);
    }

    public void setEmptyResource(@LayoutRes int i2) {
        this.f4987b = i2;
    }

    public void setInflater(LayoutInflater layoutInflater) {
        this.f4994i = layoutInflater;
    }

    public void setLoadingResource(@LayoutRes int i2) {
        this.f4989d = i2;
    }

    public void setOnInflateListener(d dVar) {
        this.k = dVar;
    }

    public void setOnRetryClickListener(e eVar) {
        this.j = eVar;
    }

    public void setRetryResource(@LayoutRes int i2) {
        this.f4988c = i2;
    }

    @Override // android.view.View
    public void setVisibility(int i2) {
        a(this.f4990e, i2);
        a(this.f4991f, i2);
        a(this.f4992g, i2);
    }

    public StateView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public static StateView a(@NonNull Activity activity) {
        return a(activity, false);
    }

    public void b() {
        LoadingView loadingView = this.f4993h;
        if (loadingView != null) {
            loadingView.c();
        }
        setVisibility(8);
    }

    public StateView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.m = null;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.StateView);
        this.f4987b = obtainStyledAttributes.getResourceId(R$styleable.StateView_emptyResource, 0);
        this.f4988c = obtainStyledAttributes.getResourceId(R$styleable.StateView_retryResource, 0);
        this.f4989d = obtainStyledAttributes.getResourceId(R$styleable.StateView_loadingResource, 0);
        obtainStyledAttributes.recycle();
        if (this.f4987b == 0) {
            this.f4987b = R$layout.fq_base_empty;
        }
        if (this.f4988c == 0) {
            this.f4988c = R$layout.fq_base_retry;
        }
        if (this.f4989d == 0) {
            this.f4989d = R$layout.fq_base_loading;
        }
        if (attributeSet == null) {
            this.l = new RelativeLayout.LayoutParams(-1, -1);
        } else {
            this.l = new RelativeLayout.LayoutParams(context, attributeSet);
        }
        setVisibility(8);
        setWillNotDraw(true);
    }

    public static StateView a(@NonNull Activity activity, boolean z) {
        return a((ViewGroup) activity.getWindow().getDecorView().findViewById(16908290), z);
    }

    public static StateView a(@NonNull ViewGroup viewGroup) {
        return a(viewGroup, false);
    }

    public final void b(View view) {
        if (view != null) {
            view.setTranslationX(0.0f);
            view.setTranslationY(0.0f);
            view.setAlpha(1.0f);
            view.setRotation(0.0f);
            view.setScaleX(1.0f);
            view.setScaleY(1.0f);
        }
    }

    public static StateView a(@NonNull ViewGroup viewGroup, boolean z) {
        boolean z2 = viewGroup instanceof LinearLayout;
        int i2 = 0;
        if (z2 || (viewGroup instanceof ScrollView) || (viewGroup instanceof AdapterView) || (((viewGroup instanceof ScrollingView) && (viewGroup instanceof NestedScrollingChild)) || ((viewGroup instanceof NestedScrollingParent) && (viewGroup instanceof NestedScrollingChild)))) {
            ViewParent parent = viewGroup.getParent();
            if (parent == null) {
                FrameLayout frameLayout = new FrameLayout(viewGroup.getContext());
                frameLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
                if (z2) {
                    LinearLayout linearLayout = new LinearLayout(viewGroup.getContext());
                    linearLayout.setLayoutParams(viewGroup.getLayoutParams());
                    linearLayout.setOrientation(((LinearLayout) viewGroup).getOrientation());
                    int childCount = viewGroup.getChildCount();
                    for (int i3 = 0; i3 < childCount; i3++) {
                        View childAt = viewGroup.getChildAt(0);
                        viewGroup.removeView(childAt);
                        linearLayout.addView(childAt);
                    }
                    frameLayout.addView(linearLayout);
                } else if ((viewGroup instanceof ScrollView) || (viewGroup instanceof ScrollingView)) {
                    if (viewGroup.getChildCount() == 1) {
                        View childAt2 = viewGroup.getChildAt(0);
                        viewGroup.removeView(childAt2);
                        frameLayout.addView(childAt2);
                        DisplayMetrics displayMetrics = new DisplayMetrics();
                        ((WindowManager) viewGroup.getContext().getSystemService("window")).getDefaultDisplay().getMetrics(displayMetrics);
                        i2 = displayMetrics.heightPixels;
                    } else {
                        throw new IllegalStateException("the ScrollView does not have one direct child");
                    }
                } else if (!(viewGroup instanceof NestedScrollingParent) || !(viewGroup instanceof NestedScrollingChild)) {
                    throw new IllegalStateException("the view does not have parent, view = " + viewGroup.toString());
                } else if (viewGroup.getChildCount() == 2) {
                    View childAt3 = viewGroup.getChildAt(1);
                    viewGroup.removeView(childAt3);
                    frameLayout.addView(childAt3);
                } else if (viewGroup.getChildCount() > 2) {
                    throw new IllegalStateException("the view is not refresh layout? view = " + viewGroup.toString());
                }
                viewGroup.addView(frameLayout);
                viewGroup = frameLayout;
            } else {
                FrameLayout frameLayout2 = new FrameLayout(viewGroup.getContext());
                frameLayout2.setLayoutParams(viewGroup.getLayoutParams());
                viewGroup.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
                if (parent instanceof ViewGroup) {
                    ViewGroup viewGroup2 = (ViewGroup) parent;
                    viewGroup2.removeView(viewGroup);
                    viewGroup2.addView(frameLayout2);
                }
                frameLayout2.addView(viewGroup);
                viewGroup = frameLayout2;
            }
        }
        StateView stateView = new StateView(viewGroup.getContext());
        if (i2 > 0) {
            if (z) {
                i2 -= stateView.getActionBarHeight();
            }
            viewGroup.addView(stateView, new ViewGroup.LayoutParams(-1, i2));
        } else {
            viewGroup.addView(stateView);
        }
        if (z) {
            stateView.a();
        }
        stateView.getLayoutParams().width = -1;
        stateView.getLayoutParams().height = -1;
        return stateView;
    }

    public final void c(View view) {
        a(view, 0);
        a(view);
    }

    public final void d(View view) {
        int i2 = 0;
        boolean z = view.getVisibility() == 8;
        j jVar = this.m;
        Animator b2 = z ? jVar.b(view) : jVar.a(view);
        if (b2 == null) {
            if (!z) {
                i2 = 8;
            }
            view.setVisibility(i2);
            return;
        }
        b2.addListener(new c(this, z, view));
        b2.start();
    }

    public static StateView a(@NonNull View view, boolean z) {
        if (view instanceof ViewGroup) {
            return a((ViewGroup) view, z);
        }
        ViewParent parent = view.getParent();
        if (parent instanceof ViewGroup) {
            return a((ViewGroup) parent, z);
        }
        throw new ClassCastException("view or view.getParent() must be ViewGroup");
    }

    public final void a(View view, int i2) {
        if (view != null && i2 != view.getVisibility()) {
            if (this.m != null) {
                d(view);
            } else {
                view.setVisibility(i2);
            }
        }
    }

    public final void a(View view) {
        View view2 = this.f4990e;
        if (view2 == view) {
            a(this.f4992g, 8);
            a(this.f4991f, 8);
        } else if (this.f4992g == view) {
            a(view2, 8);
            a(this.f4991f, 8);
        } else {
            a(view2, 8);
            a(this.f4992g, 8);
        }
    }

    public final View a(@LayoutRes int i2, int i3) {
        ViewParent parent = getParent();
        if (!(parent instanceof ViewGroup)) {
            throw new IllegalStateException("StateView must have a non-null ViewGroup viewParent");
        } else if (i2 != 0) {
            ViewGroup viewGroup = (ViewGroup) parent;
            LayoutInflater layoutInflater = this.f4994i;
            if (layoutInflater == null) {
                layoutInflater = LayoutInflater.from(getContext());
            }
            View inflate = layoutInflater.inflate(i2, viewGroup, false);
            int indexOfChild = viewGroup.indexOfChild(this);
            inflate.setClickable(true);
            inflate.setVisibility(8);
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            if (layoutParams == null) {
                viewGroup.addView(inflate, indexOfChild);
            } else if (viewGroup instanceof RelativeLayout) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                this.l.setMargins(marginLayoutParams.leftMargin, marginLayoutParams.topMargin, marginLayoutParams.rightMargin, marginLayoutParams.bottomMargin);
                viewGroup.addView(inflate, indexOfChild, this.l);
            } else {
                viewGroup.addView(inflate, indexOfChild, layoutParams);
            }
            if (!(this.f4992g == null || this.f4991f == null || this.f4990e == null)) {
                viewGroup.removeViewInLayout(this);
            }
            d dVar = this.k;
            if (dVar != null) {
                dVar.a(i3, inflate);
            }
            return inflate;
        } else {
            throw new IllegalArgumentException("StateView must have a valid layoutResource");
        }
    }

    public final void a() {
        ((ViewGroup.MarginLayoutParams) getLayoutParams()).topMargin = getActionBarHeight();
    }
}
