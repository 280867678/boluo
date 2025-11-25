package com.slzhibo.library.ui.view.widget.matisse.internal.ui;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.graphics.Point;
import android.os.Bundle;
import android.support.annotation.Nullable;
import android.support.v4.app.Fragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.ui.view.widget.imagezoom.ImageViewTouch;
import com.slzhibo.library.ui.view.widget.imagezoom.ImageViewTouchBase;
import com.slzhibo.library.ui.view.widget.matisse.internal.entity.Item;
import e.t.a.h.f.k.w.e.a.c;
import e.t.a.h.f.k.w.e.d.d;

/* loaded from: classes2.dex */
public class PreviewItemFragment extends Fragment {

    /* renamed from: b  reason: collision with root package name */
    public e.t.a.h.f.k.w.f.b f5379b;

    /* loaded from: classes2.dex */
    public class a implements View.OnClickListener {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ Item f5380b;

        public a(Item item) {
            this.f5380b = item;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setDataAndType(this.f5380b.f5343d, "video/*");
            try {
                PreviewItemFragment.this.startActivity(intent);
            } catch (ActivityNotFoundException unused) {
                Toast.makeText(PreviewItemFragment.this.getContext(), R$string.fq_matisse_error_no_video_activity, 0).show();
            }
        }
    }

    /* loaded from: classes2.dex */
    public class b implements ImageViewTouch.c {
        public b() {
        }

        @Override // com.slzhibo.library.ui.view.widget.imagezoom.ImageViewTouch.c
        public void a() {
            if (PreviewItemFragment.this.f5379b != null) {
                PreviewItemFragment.this.f5379b.c();
            }
        }
    }

    @Override // android.support.v4.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        if (context instanceof e.t.a.h.f.k.w.f.b) {
            this.f5379b = (e.t.a.h.f.k.w.f.b) context;
            return;
        }
        throw new RuntimeException(context.toString() + " must implement OnFragmentInteractionListener");
    }

    @Override // android.support.v4.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.inflate(R$layout.fq_matisse_fragment_preview_item, viewGroup, false);
    }

    @Override // android.support.v4.app.Fragment
    public void onDetach() {
        super.onDetach();
        this.f5379b = null;
    }

    @Override // android.support.v4.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        Item item = (Item) getArguments().getParcelable("args_item");
        if (item != null) {
            View findViewById = view.findViewById(R$id.video_play_button);
            if (item.r()) {
                findViewById.setVisibility(0);
                findViewById.setOnClickListener(new a(item));
            } else {
                findViewById.setVisibility(8);
            }
            ImageViewTouch imageViewTouch = (ImageViewTouch) view.findViewById(R$id.image_view);
            imageViewTouch.setDisplayType(ImageViewTouchBase.DisplayType.FIT_TO_SCREEN);
            imageViewTouch.setSingleTapListener(new b());
            Point a2 = d.a(item.n(), getActivity());
            if (item.p()) {
                c.g().p.b(getContext(), a2.x, a2.y, imageViewTouch, item.n());
            } else {
                c.g().p.a(getContext(), a2.x, a2.y, imageViewTouch, item.n());
            }
        }
    }

    public void q() {
        if (getView() != null) {
            ((ImageViewTouch) getView().findViewById(R$id.image_view)).d();
        }
    }

    public static PreviewItemFragment a(Item item) {
        PreviewItemFragment previewItemFragment = new PreviewItemFragment();
        Bundle bundle = new Bundle();
        bundle.putParcelable("args_item", item);
        previewItemFragment.setArguments(bundle);
        return previewItemFragment;
    }
}
