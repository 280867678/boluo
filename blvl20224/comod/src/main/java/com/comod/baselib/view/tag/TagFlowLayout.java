package com.comod.baselib.view.tag;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import com.comod.baselib.R$styleable;
import e.f.a.e.g.a;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes.dex */
public class TagFlowLayout extends FlowLayout implements a.AbstractC0088a {

    /* renamed from: g  reason: collision with root package name */
    public e.f.a.e.g.a f1092g;

    /* renamed from: h  reason: collision with root package name */
    public int f1093h;

    /* renamed from: i  reason: collision with root package name */
    public Set<Integer> f1094i;
    public b j;
    public c k;

    /* loaded from: classes.dex */
    public class a implements OnClickListener {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ TagView f1095b;

        /* renamed from: c  reason: collision with root package name */
        public final /* synthetic */ int f1096c;

        public a(TagView tagView, int i2) {
            this.f1095b = tagView;
            this.f1096c = i2;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            TagFlowLayout.this.a(this.f1095b, this.f1096c);
            if (TagFlowLayout.this.k != null) {
                TagFlowLayout.this.k.a(this.f1095b, this.f1096c, TagFlowLayout.this);
            }
        }
    }

    /* loaded from: classes.dex */
    public interface b {
        void a(Set<Integer> set);
    }

    /* loaded from: classes.dex */
    public interface c {
        boolean a(View view, int i2, FlowLayout flowLayout);
    }

    public TagFlowLayout(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.f1093h = -1;
        this.f1094i = new HashSet();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.TagFlowLayout);
        this.f1093h = obtainStyledAttributes.getInt(R$styleable.TagFlowLayout_max_select, -1);
        obtainStyledAttributes.recycle();
    }

    public final void b(int i2, TagView tagView) {
        tagView.setChecked(false);
        this.f1092g.b(i2, tagView.getTagView());
    }

    public e.f.a.e.g.a getAdapter() {
        return this.f1092g;
    }

    public Set<Integer> getSelectedList() {
        return new HashSet(this.f1094i);
    }

    @Override // com.comod.baselib.view.tag.FlowLayout, android.view.View
    public void onMeasure(int i2, int i3) {
        int childCount = getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            TagView tagView = (TagView) getChildAt(i4);
            if (tagView.getVisibility() != 8 && tagView.getTagView().getVisibility() == 8) {
                tagView.setVisibility(8);
            }
        }
        super.onMeasure(i2, i3);
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof Bundle) {
            Bundle bundle = (Bundle) parcelable;
            String string = bundle.getString("key_choose_pos");
            if (!TextUtils.isEmpty(string)) {
                for (String str : string.split("\\|")) {
                    int parseInt = Integer.parseInt(str);
                    this.f1094i.add(Integer.valueOf(parseInt));
                    TagView tagView = (TagView) getChildAt(parseInt);
                    if (tagView != null) {
                        a(parseInt, tagView);
                    }
                }
            }
            super.onRestoreInstanceState(bundle.getParcelable("key_default"));
            return;
        }
        super.onRestoreInstanceState(parcelable);
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        Bundle bundle = new Bundle();
        bundle.putParcelable("key_default", super.onSaveInstanceState());
        String str = "";
        if (this.f1094i.size() > 0) {
            for (Integer num : this.f1094i) {
                str = str + num.intValue() + "|";
            }
            str = str.substring(0, str.length() - 1);
        }
        bundle.putString("key_choose_pos", str);
        return bundle;
    }

    public void setAdapter(e.f.a.e.g.a aVar) {
        this.f1092g = aVar;
        this.f1092g.setOnDataChangedListener(this);
        this.f1094i.clear();
        a();
    }

    public void setMaxSelectCount(int i2) {
        if (this.f1094i.size() > i2) {
            Log.w("TagFlowLayout", "you has already select more than " + i2 + " views , so it will be clear .");
            this.f1094i.clear();
        }
        this.f1093h = i2;
    }

    public void setOnSelectListener(b bVar) {
        this.j = bVar;
    }

    public void setOnTagClickListener(c cVar) {
        this.k = cVar;
    }

    public final void a() {
        removeAllViews();
        e.f.a.e.g.a aVar = this.f1092g;
        HashSet<Integer> b2 = aVar.b();
        for (int i2 = 0; i2 < aVar.a(); i2++) {
            View a2 = aVar.a(this, i2, aVar.a(i2));
            TagView tagView = new TagView(getContext());
            a2.setDuplicateParentStateEnabled(true);
            if (a2.getLayoutParams() != null) {
                tagView.setLayoutParams(a2.getLayoutParams());
            } else {
                MarginLayoutParams marginLayoutParams = new MarginLayoutParams(-2, -2);
                marginLayoutParams.setMargins(a(getContext(), 5.0f), a(getContext(), 5.0f), a(getContext(), 5.0f), a(getContext(), 5.0f));
                tagView.setLayoutParams(marginLayoutParams);
            }
            a2.setLayoutParams(new LayoutParams(-1, -1));
            tagView.addView(a2);
            addView(tagView);
            if (b2.contains(Integer.valueOf(i2))) {
                a(i2, tagView);
            }
            if (this.f1092g.a(i2, (int) aVar.a(i2))) {
                a(i2, tagView);
            }
            a2.setClickable(false);
            tagView.setOnClickListener(new a(tagView, i2));
        }
        this.f1094i.addAll(b2);
    }

    public TagFlowLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public TagFlowLayout(Context context) {
        this(context, null);
    }

    public final void a(int i2, TagView tagView) {
        tagView.setChecked(true);
        this.f1092g.a(i2, tagView.getTagView());
    }

    public final void a(TagView tagView, int i2) {
        if (tagView.isChecked()) {
            b(i2, tagView);
            this.f1094i.remove(Integer.valueOf(i2));
        } else if (this.f1093h == 1 && this.f1094i.size() == 1) {
            Integer next = this.f1094i.iterator().next();
            b(next.intValue(), (TagView) getChildAt(next.intValue()));
            a(i2, tagView);
            this.f1094i.remove(next);
            this.f1094i.add(Integer.valueOf(i2));
        } else if (this.f1093h <= 0 || this.f1094i.size() < this.f1093h) {
            a(i2, tagView);
            this.f1094i.add(Integer.valueOf(i2));
        } else {
            return;
        }
        b bVar = this.j;
        if (bVar != null) {
            bVar.a(new HashSet(this.f1094i));
        }
    }

    public static int a(Context context, float f2) {
        return (int) ((f2 * context.getResources().getDisplayMetrics().density) + 0.5f);
    }
}
