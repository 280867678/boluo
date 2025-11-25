package com.slzhibo.library.ui.view.widget.matisse.internal.ui.widget;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.support.v7.widget.RecyclerView;
import android.text.format.DateUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.ui.view.widget.matisse.internal.entity.Item;
import e.t.a.h.f.k.w.e.a.c;

/* loaded from: classes2.dex */
public class MediaGrid extends SquareFrameLayout implements View.OnClickListener {

    /* renamed from: b  reason: collision with root package name */
    public ImageView f5407b;

    /* renamed from: c  reason: collision with root package name */
    public CheckView f5408c;

    /* renamed from: d  reason: collision with root package name */
    public ImageView f5409d;

    /* renamed from: e  reason: collision with root package name */
    public TextView f5410e;

    /* renamed from: f  reason: collision with root package name */
    public Item f5411f;

    /* renamed from: g  reason: collision with root package name */
    public b f5412g;

    /* renamed from: h  reason: collision with root package name */
    public a f5413h;

    /* loaded from: classes2.dex */
    public interface a {
        void a(ImageView imageView, Item item, RecyclerView.ViewHolder viewHolder);

        void a(CheckView checkView, Item item, RecyclerView.ViewHolder viewHolder);
    }

    /* loaded from: classes2.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        public int f5414a;

        /* renamed from: b  reason: collision with root package name */
        public Drawable f5415b;

        /* renamed from: c  reason: collision with root package name */
        public boolean f5416c;

        /* renamed from: d  reason: collision with root package name */
        public RecyclerView.ViewHolder f5417d;

        public b(int i2, Drawable drawable, boolean z, RecyclerView.ViewHolder viewHolder) {
            this.f5414a = i2;
            this.f5415b = drawable;
            this.f5416c = z;
            this.f5417d = viewHolder;
        }
    }

    public MediaGrid(Context context) {
        super(context);
        a(context);
    }

    public final void a(Context context) {
        LayoutInflater.from(context).inflate(R$layout.fq_matisse_media_grid_content, (ViewGroup) this, true);
        this.f5407b = (ImageView) findViewById(R$id.media_thumbnail);
        this.f5408c = (CheckView) findViewById(R$id.check_view);
        this.f5409d = (ImageView) findViewById(R$id.gif);
        this.f5410e = (TextView) findViewById(R$id.video_duration);
        this.f5407b.setOnClickListener(this);
        this.f5408c.setOnClickListener(this);
    }

    public final void b() {
        this.f5409d.setVisibility(this.f5411f.p() ? 0 : 8);
    }

    public final void c() {
        if (this.f5411f.p()) {
            e.t.a.h.f.k.w.c.a aVar = c.g().p;
            Context context = getContext();
            b bVar = this.f5412g;
            aVar.b(context, bVar.f5414a, bVar.f5415b, this.f5407b, this.f5411f.n());
            return;
        }
        e.t.a.h.f.k.w.c.a aVar2 = c.g().p;
        Context context2 = getContext();
        b bVar2 = this.f5412g;
        aVar2.a(context2, bVar2.f5414a, bVar2.f5415b, this.f5407b, this.f5411f.n());
    }

    public final void d() {
        if (this.f5411f.r()) {
            this.f5410e.setVisibility(0);
            this.f5410e.setText(DateUtils.formatElapsedTime(this.f5411f.f5345f / 1000));
            return;
        }
        this.f5410e.setVisibility(8);
    }

    public Item getMedia() {
        return this.f5411f;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        a aVar = this.f5413h;
        if (aVar != null) {
            ImageView imageView = this.f5407b;
            if (view == imageView) {
                aVar.a(imageView, this.f5411f, this.f5412g.f5417d);
                return;
            }
            CheckView checkView = this.f5408c;
            if (view == checkView) {
                aVar.a(checkView, this.f5411f, this.f5412g.f5417d);
            }
        }
    }

    public void setCheckEnabled(boolean z) {
        this.f5408c.setEnabled(z);
    }

    public void setChecked(boolean z) {
        this.f5408c.setChecked(z);
    }

    public void setCheckedNum(int i2) {
        this.f5408c.setCheckedNum(i2);
    }

    public void setOnMediaGridClickListener(a aVar) {
        this.f5413h = aVar;
    }

    public MediaGrid(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a(context);
    }

    public void a(b bVar) {
        this.f5412g = bVar;
    }

    public void a(Item item) {
        this.f5411f = item;
        b();
        a();
        c();
        d();
    }

    public final void a() {
        this.f5408c.setCountable(this.f5412g.f5416c);
    }
}
