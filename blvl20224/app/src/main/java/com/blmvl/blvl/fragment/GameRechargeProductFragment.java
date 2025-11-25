package com.blmvl.blvl.fragment;

import android.content.Context;
import android.os.Bundle;
import android.support.v7.widget.GridLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.view.View;
import com.blmvl.blvl.adapter.GameProductAdapter;
import com.blmvl.blvl.bean.GameProductBean;
import com.comod.baselib.fragment.AbsLazyFragment;
import com.comod.baselib.util.GridSpacingItemDecoration;
import e.f.a.d.n;
import java.util.ArrayList;
import java.util.Objects;
import me.pzyhe.gdlrup.R;

/* loaded from: classes.dex */
public class GameRechargeProductFragment extends AbsLazyFragment {

    /* renamed from: e  reason: collision with root package name */
    public RecyclerView f762e;

    /* renamed from: f  reason: collision with root package name */
    public GameProductAdapter f763f;

    /* renamed from: g  reason: collision with root package name */
    public ArrayList<GameProductBean> f764g;

    public static GameRechargeProductFragment a(ArrayList<GameProductBean> arrayList) {
        GameRechargeProductFragment gameRechargeProductFragment = new GameRechargeProductFragment();
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList("key_pay_list", arrayList);
        gameRechargeProductFragment.setArguments(bundle);
        return gameRechargeProductFragment;
    }

    public final void b(View view) {
        this.f762e = (RecyclerView) view.findViewById(R.id.productRecyclerView);
    }

    @Override // com.comod.baselib.fragment.AbsLazyFragment
    public void initView(View view) {
        if (getArguments() != null) {
            this.f764g = getArguments().getParcelableArrayList("key_pay_list");
            ArrayList<GameProductBean> arrayList = this.f764g;
            if (arrayList != null && !arrayList.isEmpty()) {
                b(view);
                this.f762e.setNestedScrollingEnabled(false);
                this.f762e.setLayoutManager(new GridLayoutManager(getContext(), 3));
                this.f762e.addItemDecoration(new GridSpacingItemDecoration(3, n.a((Context) Objects.requireNonNull(getContext()), 12), true, true, true));
                this.f763f = new GameProductAdapter();
                this.f762e.setAdapter(this.f763f);
                this.f763f.refreshAddItems(this.f764g);
            }
        }
    }

    @Override // com.comod.baselib.fragment.AbsLazyFragment
    public void onLazyLoad() {
    }

    @Override // com.comod.baselib.fragment.AbsFragment
    public int r() {
        return R.layout.fragment_game_recharge_product;
    }
}
