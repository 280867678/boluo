package com.slzhibo.library.ui.view.widget.magicindicator;


//import com.slzhibo.library.p115ui.view.widget.magicindicator.buildins.commonnavigator.model.PositionData;
import com.slzhibo.library.ui.view.widget.magicindicator.model.PositionData;

import java.util.List;

/* renamed from: com.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.abs.IPagerIndicator */
/* loaded from: classes6.dex */
public interface IPagerIndicator {
    void onPageScrollStateChanged(int i);

    void onPageScrolled(int i, float f, int i2);

    void onPageSelected(int i);

    void onPositionDataProvide(List<PositionData> list);
}
