package com.slzhibo.library.analytics;

import java.util.List;
import org.json.JSONObject;

public interface GetAnalyticsDataListener {
    void getAnalyticsDataList(List<JSONObject> list);
}
