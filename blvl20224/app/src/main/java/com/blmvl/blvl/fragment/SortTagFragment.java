package com.blmvl.blvl.fragment;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.blmvl.blvl.activity.TagVideoActivity;
import com.blmvl.blvl.fragment.SortTagFragment;
import com.comod.baselib.fragment.AbsLazyFragment;
import com.comod.baselib.view.flow.AutoFlowLayout;
import java.util.ArrayList;
import java.util.List;
import me.pzyhe.gdlrup.R;

/* loaded from: classes.dex */
public class SortTagFragment extends AbsLazyFragment {

    /* renamed from: e  reason: collision with root package name */
    public AutoFlowLayout f853e;

    /* loaded from: classes.dex */
    public class a extends e.f.a.e.d.a<String> {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ List f854b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(List list, List list2) {
            super(list);
            this.f854b = list2;
        }

        @Override // e.f.a.e.d.a
        public View a(int i2) {
            try {
                if (!TextUtils.isEmpty(((String) this.f854b.get(i2)).trim())) {
                    View inflate = LayoutInflater.from(SortTagFragment.this.getContext()).inflate(R.layout.item_bg_sort_tag, (ViewGroup) null, false);
                    ((TextView) inflate.findViewById(R.id.text_tag)).setText(String.format("%s", ((String) this.f854b.get(i2)).trim()));
                    return inflate;
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
            return null;
        }
    }

    public static SortTagFragment a(ArrayList<String> arrayList) {
        SortTagFragment sortTagFragment = new SortTagFragment();
        Bundle bundle = new Bundle();
        bundle.putStringArrayList("key_list_data", arrayList);
        sortTagFragment.setArguments(bundle);
        return sortTagFragment;
    }

    public final void b(final List<String> list) {
        try {
            this.f853e.a();
            this.f853e.setAdapter(new a(list, list));
            this.f853e.setOnItemClickListener(new AutoFlowLayout.c() { // from class: e.c.a.g.x
                @Override // com.comod.baselib.view.flow.AutoFlowLayout.c
                public final void a(int i2, View view) {
                    SortTagFragment.this.a(list, i2, view);
                }
            });
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @Override // com.comod.baselib.fragment.AbsLazyFragment
    public void initView(View view) {
        Bundle arguments = getArguments();
        if (arguments != null) {
            ArrayList<String> stringArrayList = arguments.getStringArrayList("key_list_data");
            b(view);
            b(stringArrayList);
        }
    }

    @Override // com.comod.baselib.fragment.AbsLazyFragment
    public void onLazyLoad() {
    }

    @Override // com.comod.baselib.fragment.AbsFragment
    public int r() {
        return R.layout.fragment_sort_tag;
    }

    public /* synthetic */ void a(List list, int i2, View view) {
        try {
            if (i2 < list.size()) {
                TagVideoActivity.a(getContext(), (String) list.get(i2));
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public final void b(View view) {
        this.f853e = (AutoFlowLayout) view.findViewById(R.id.layout_tags);
    }
}
