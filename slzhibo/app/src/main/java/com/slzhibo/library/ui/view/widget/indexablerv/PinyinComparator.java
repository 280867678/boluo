package com.slzhibo.library.ui.view.widget.indexablerv;

import androidx.annotation.NonNull;
import com.slzhibo.library.ui.view.widget.indexablerv.IndexableEntity;
import java.util.Comparator;

/* loaded from: classes11.dex */
class PinyinComparator<T extends IndexableEntity> implements Comparator<EntityWrapper<T>> {
    @Override // java.util.Comparator
    public /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
        return compare((EntityWrapper) ((EntityWrapper) obj), (EntityWrapper) ((EntityWrapper) obj2));
    }

    public int compare(EntityWrapper<T> entityWrapper, EntityWrapper<T> entityWrapper2) {
        String indexByField = entityWrapper.getIndexByField();
        String indexByField2 = entityWrapper2.getIndexByField();
        if (indexByField == null) {
            indexByField = "";
        }
        if (indexByField2 == null) {
            indexByField2 = "";
        }
        return compareIndexName(indexByField.trim(), indexByField2.trim());
    }

    private int compareIndexName(String str, String str2) {
        int i = 0;
        String word = getWord(str, 0);
        String word2 = getWord(str2, 0);
        while (word.equals(word2) && !word.equals("")) {
            i++;
            word = getWord(str, i);
            word2 = getWord(str2, i);
        }
        return word.compareTo(word2);
    }

    @NonNull
    private String getWord(String str, int i) {
        int i2 = i + 1;
        if (str.length() < i2) {
            return "";
        }
        if (PinyinUtil.matchingPolyphone(str)) {
            return PinyinUtil.getPingYin(PinyinUtil.getPolyphoneRealHanzi(str).substring(i, i2));
        }
        return PinyinUtil.getPingYin(str.substring(i, i2));
    }
}
