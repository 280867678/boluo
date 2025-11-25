package com.blmvl.blvl.view.indexbar.helper;

import com.blmvl.blvl.view.indexbar.bean.BaseIndexPinyinBean;
import e.i.a.a.a;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* loaded from: classes.dex */
public class IndexBarDataHelperImpl implements IIndexBarDataHelper {
    @Override // com.blmvl.blvl.view.indexbar.helper.IIndexBarDataHelper
    public IIndexBarDataHelper convert(List<? extends BaseIndexPinyinBean> list) {
        if (list != null && !list.isEmpty()) {
            int size = list.size();
            for (int i2 = 0; i2 < size; i2++) {
                BaseIndexPinyinBean baseIndexPinyinBean = (BaseIndexPinyinBean) list.get(i2);
                StringBuilder sb = new StringBuilder();
                if (baseIndexPinyinBean.isNeedToPinyin()) {
                    String target = baseIndexPinyinBean.getTarget();
                    for (int i3 = 0; i3 < target.length(); i3++) {
                        sb.append(a.c(target.charAt(i3)).toUpperCase());
                    }
                    baseIndexPinyinBean.setBaseIndexPinyin(sb.toString());
                }
            }
        }
        return this;
    }

    @Override // com.blmvl.blvl.view.indexbar.helper.IIndexBarDataHelper
    public IIndexBarDataHelper fillInexTag(List<? extends BaseIndexPinyinBean> list) {
        if (list != null && !list.isEmpty()) {
            int size = list.size();
            for (int i2 = 0; i2 < size; i2++) {
                BaseIndexPinyinBean baseIndexPinyinBean = (BaseIndexPinyinBean) list.get(i2);
                if (baseIndexPinyinBean.isNeedToPinyin()) {
                    String substring = baseIndexPinyinBean.getBaseIndexPinyin().toString().substring(0, 1);
                    if (substring.matches("[A-Z]")) {
                        baseIndexPinyinBean.setBaseIndexTag(substring);
                    } else {
                        baseIndexPinyinBean.setBaseIndexTag("#");
                    }
                }
            }
        }
        return this;
    }

    @Override // com.blmvl.blvl.view.indexbar.helper.IIndexBarDataHelper
    public IIndexBarDataHelper getSortedIndexDatas(List<? extends BaseIndexPinyinBean> list, List<String> list2) {
        if (list != null && !list.isEmpty()) {
            int size = list.size();
            for (int i2 = 0; i2 < size; i2++) {
                String baseIndexTag = ((BaseIndexPinyinBean) list.get(i2)).getBaseIndexTag();
                if (!list2.contains(baseIndexTag)) {
                    list2.add(baseIndexTag);
                }
            }
        }
        return this;
    }

    @Override // com.blmvl.blvl.view.indexbar.helper.IIndexBarDataHelper
    public IIndexBarDataHelper sortSourceDatas(List<? extends BaseIndexPinyinBean> list) {
        if (list != null && !list.isEmpty()) {
            convert(list);
            fillInexTag(list);
            Collections.sort(list, new Comparator<BaseIndexPinyinBean>() { // from class: com.blmvl.blvl.view.indexbar.helper.IndexBarDataHelperImpl.1
                public int compare(BaseIndexPinyinBean baseIndexPinyinBean, BaseIndexPinyinBean baseIndexPinyinBean2) {
                    if (!baseIndexPinyinBean.isNeedToPinyin() || !baseIndexPinyinBean2.isNeedToPinyin()) {
                        return 0;
                    }
                    if (baseIndexPinyinBean.getBaseIndexTag().equals("#")) {
                        return 1;
                    }
                    if (baseIndexPinyinBean2.getBaseIndexTag().equals("#")) {
                        return -1;
                    }
                    return baseIndexPinyinBean.getBaseIndexPinyin().compareTo(baseIndexPinyinBean2.getBaseIndexPinyin());
                }
            });
        }
        return this;
    }
}
