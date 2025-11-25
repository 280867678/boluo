package com.blmvl.blvl.fragment;

import android.os.Bundle;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import com.alibaba.fastjson.JSON;
import com.blmvl.blvl.adapter.SearchResultUserAdapter;
import com.blmvl.blvl.bean.UserBean;
import com.blmvl.blvl.event.FollowEvent;
import com.comod.baselib.list.BaseListViewAdapter;
import com.lzy.okgo.model.HttpParams;
import com.slzhibo.library.utils.litepal.parser.LitePalParser;
import e.c.a.k.v;
import e.f.a.d.d0;
import h.a.a.c;
import h.a.a.l;
import java.util.ArrayList;
import java.util.List;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes.dex */
public class SearchResultUserFragment extends AbsLazyListFragment<UserBean> {
    public String o;

    public static SearchResultUserFragment b(String str) {
        SearchResultUserFragment searchResultUserFragment = new SearchResultUserFragment();
        Bundle bundle = new Bundle();
        bundle.putString("keyword", str);
        searchResultUserFragment.setArguments(bundle);
        return searchResultUserFragment;
    }

    @Override // com.blmvl.blvl.fragment.AbsLazyListFragment
    public RecyclerView.LayoutManager A() {
        return d0.a(getContext());
    }

    @Override // com.blmvl.blvl.fragment.AbsLazyListFragment
    public BaseListViewAdapter<UserBean> E() {
        return new SearchResultUserAdapter();
    }

    @Override // com.blmvl.blvl.fragment.AbsLazyListFragment
    public String I() {
        return "getSearchUserList";
    }

    @Override // com.blmvl.blvl.fragment.AbsLazyListFragment
    public void a(Bundle bundle) {
        super.a(bundle);
        this.o = bundle.getString("keyword");
    }

    @Override // com.blmvl.blvl.fragment.AbsLazyListFragment
    public void c(View view) {
        super.c(view);
        ((SearchResultUserAdapter) this.k).a(this.o);
        c.d().c(this);
        v.a("BL_SEARCH_RESULT_USER_PAGE");
    }

    @Override // com.blmvl.blvl.fragment.AbsLazyListFragment, android.support.v4.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        c.d().d(this);
    }

    @l(threadMode = ThreadMode.MAIN)
    public void onFollowEvent(FollowEvent followEvent) {
        try {
            if (!(this.k == null || this.k.getItems().isEmpty())) {
                for (int i2 = 0; i2 < this.k.getItems().size(); i2++) {
                    UserBean userBean = (UserBean) this.k.getItems().get(i2);
                    if (userBean != null && userBean.getUid() == followEvent.getToUid()) {
                        userBean.setIs_attention(followEvent.getIsAttention());
                        this.k.notifyItemChanged(i2);
                    }
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @Override // com.blmvl.blvl.fragment.AbsLazyListFragment
    public String w() {
        return "/api/search/user";
    }

    @Override // com.blmvl.blvl.fragment.AbsLazyListFragment
    public List<UserBean> a(String str) {
        try {
            if (!TextUtils.isEmpty(str)) {
                return JSON.parseArray(JSON.parseObject(str).getString(LitePalParser.NODE_LIST), UserBean.class);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        return new ArrayList();
    }

    @Override // com.blmvl.blvl.fragment.AbsLazyListFragment
    public void a(HttpParams httpParams) {
        super.a(httpParams);
        httpParams.put("kwy", this.o, new boolean[0]);
    }
}
