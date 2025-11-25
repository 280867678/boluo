package com.slzhibo.library.model;

import java.util.List;

public class LiveHelperAppConfigEntity {
    public String androidPackageName;
    public List<ChannelConfigEntity> customerChannelConfigs;
    public String startLiveAppDownloadUrl;

    public static class ChannelConfigEntity {
        public String channelName;
        public String channelType;
        public String channelUrl;
    }
}
