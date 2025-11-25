package com.slzhibo.library.ui.view.widget.matisse.filter;

import android.content.Context;
import com.slzhibo.library.ui.view.widget.matisse.internal.entity.IncapableCause;
import com.slzhibo.library.ui.view.widget.matisse.internal.entity.Item;

/* loaded from: classes3.dex */
public abstract class Filter {
    public abstract IncapableCause filter(Context context, Item item);
}
