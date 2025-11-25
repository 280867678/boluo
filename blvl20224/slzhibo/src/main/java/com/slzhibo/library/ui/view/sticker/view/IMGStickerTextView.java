package com.slzhibo.library.ui.view.sticker.view;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.widget.TextView;
import e.t.a.h.f.i.a;
import e.t.a.h.f.i.b.c;

/* loaded from: classes2.dex */
public class IMGStickerTextView extends IMGStickerView implements a.AbstractC0134a {
    public static float p = -1.0f;
    public TextView m;
    public c n;
    public a o;

    public IMGStickerTextView(Context context) {
        this(context, null, 0);
    }

    private a getDialog() {
        if (this.o == null) {
            this.o = new a(getContext(), this);
        }
        return this.o;
    }

    @Override // com.slzhibo.library.ui.view.sticker.view.IMGStickerView
    public View a(Context context) {
        this.m = new TextView(context);
        this.m.setTextSize(p);
        this.m.setPadding(20, 20, 20, 20);
        this.m.setTextColor(-1);
        this.m.setSingleLine();
        this.m.setEllipsize(TextUtils.TruncateAt.END);
        return this.m;
    }

    @Override // com.slzhibo.library.ui.view.sticker.view.IMGStickerView
    public void b(Context context) {
        if (p <= 0.0f) {
            p = TypedValue.applyDimension(2, 7.0f, context.getResources().getDisplayMetrics());
        }
        super.b(context);
    }

    public c getText() {
        return this.n;
    }

    public void setText(c cVar) {
        TextView textView;
        this.n = cVar;
        c cVar2 = this.n;
        if (cVar2 != null && (textView = this.m) != null) {
            textView.setText(cVar2.b());
            this.m.setTextColor(this.n.a());
        }
    }

    public IMGStickerTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public IMGStickerTextView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
    }

    @Override // com.slzhibo.library.ui.view.sticker.view.IMGStickerView
    public void a() {
        a dialog = getDialog();
        dialog.a(this.n);
        dialog.show();
    }

    @Override // e.t.a.h.f.i.a.AbstractC0134a
    public void a(c cVar) {
        TextView textView;
        this.n = cVar;
        c cVar2 = this.n;
        if (cVar2 != null && (textView = this.m) != null) {
            textView.setText(cVar2.b());
            this.m.setTextColor(this.n.a());
        }
    }
}
