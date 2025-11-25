package com.slzhibo.library.analytics;

import org.json.JSONException;
import org.json.JSONObject;

public interface ScreenAutoTracker {
    String getScreenUrl();

    JSONObject getTrackProperties() throws JSONException;
}
