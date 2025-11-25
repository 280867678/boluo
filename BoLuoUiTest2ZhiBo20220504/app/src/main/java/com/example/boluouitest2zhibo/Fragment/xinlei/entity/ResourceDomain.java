package com.example.boluouitest2zhibo.Fragment.xinlei.entity;




import com.example.boluouitest2zhibo.Fragment.xinlei.utils.ArrayUtils;
import com.example.boluouitest2zhibo.Fragment.xinlei.utils.StringUtils;
import com.example.boluouitest2zhibo.Fragment.xinlei.utils.UrlParse;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes10.dex */
public class ResourceDomain {
    public Map<String, Domain> domainMap = new HashMap();

    public void setDomainMap(Map<String, Domain> map) {
        this.domainMap.clear();
        this.domainMap.putAll(map);
    }

    public String getFullVideoUrl(String str) {
        return StringUtils.isEmpty(str) ? str : concatUrl(getChannelVideoAdr(getChannelType(str), str), str);
    }

    public String getFullImgUrl(String str) {
        return StringUtils.isEmpty(str) ? str : concatUrl(getChannelImgAdr(getChannelType(str), str), str);
    }

    public String getChannelVideoAdr(String str, String str2) {
        if (this.domainMap.isEmpty()) {
            return "";
        }
        if (StringUtils.isEmpty(str)) {
            str = "0";
        }
        Domain domain = this.domainMap.get(str);
        if (domain == null) {
            return "";
        }
        List<String> video_addr = domain.getVideo_addr();
        if (ArrayUtils.isEmpty(video_addr)) {
            return "";
        }
        String str3 = video_addr.get(calHostIndex(video_addr, str2));
        return StringUtils.isEmpty(str3) ? "" : str3;
    }

    public String getChannelImgAdr(String str, String str2) {
        if (this.domainMap.isEmpty()) {
            return "";
        }
        if (StringUtils.isEmpty(str)) {
            str = "0";
        }
        Domain domain = this.domainMap.get(str);
        if (domain == null) {
            return "";
        }
        List<String> img_addr = domain.getImg_addr();
        if (ArrayUtils.isEmpty(img_addr)) {
            return "";
        }
        String str3 = img_addr.get(calHostIndex(img_addr, str2));
        return StringUtils.isEmpty(str3) ? "" : str3;
    }

    private String concatUrl(String str, String str2) {
        if (str2.toLowerCase().startsWith("http")) {
            return str2;
        }
        return str + str2;
    }

    private String getChannelType(String str) {
        if (StringUtils.isEmpty(str)) {
            return "0";
        }
        String urlParamForKey = UrlParse.urlParamForKey(str, "type");
        return StringUtils.isEmpty(urlParamForKey) ? "0" : urlParamForKey;
    }

    private int calHostIndex(List<String> list, String str) {
        int indexOf;
        if (ArrayUtils.isEmpty(list) || StringUtils.isEmpty(str) || (indexOf = str.indexOf(".")) <= 8) {
            return 0;
        }
        if (indexOf >= 32) {
            str = str.substring(indexOf - 32, indexOf);
        }
        int i = 1730056868;
        for (int i2 = 0; i2 < str.length(); i2++) {
            int charAt = i ^ str.charAt(i2);
            i = charAt + (charAt << 1) + (charAt << 4) + (charAt << 7) + (charAt << 8) + (charAt << 24);
        }
        return Math.abs(i) % list.size();
    }

    public Map<String, List<String>> fetchVideoDomain() {
        HashMap hashMap = new HashMap();
        Map<String, Domain> map = this.domainMap;
        if (map != null && !map.isEmpty()) {
            for (String str : this.domainMap.keySet()) {
                Domain domain = this.domainMap.get(str);
                if (domain != null) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.addAll(domain.getVideo_addr());
                    if (!ArrayUtils.isEmpty(arrayList)) {
                        hashMap.put(str, arrayList);
                    }
                }
            }
        }
        return hashMap;
    }

    public Map<String, List<String>> fetchTsDomain() {
        HashMap hashMap = new HashMap();
        Map<String, Domain> map = this.domainMap;
        if (map != null && !map.isEmpty()) {
            for (String str : this.domainMap.keySet()) {
                Domain domain = this.domainMap.get(str);
                if (domain != null) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.addAll(domain.getVideo_ts_addr());
                    if (!ArrayUtils.isEmpty(arrayList)) {
                        hashMap.put(str, arrayList);
                    }
                }
            }
        }
        return hashMap;
    }

    public Map<String, List<String>> fetchImgDomain() {
        HashMap hashMap = new HashMap();
        Map<String, Domain> map = this.domainMap;
        if (!(map == null || map.size() == 0)) {
            for (String str : this.domainMap.keySet()) {
                Domain domain = this.domainMap.get(str);
                if (domain != null) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.addAll(domain.getImg_addr());
                    if (!ArrayUtils.isEmpty(arrayList)) {
                        hashMap.put(str, arrayList);
                    }
                }
            }
        }
        return hashMap;
    }

    public String get100DomainPosition() {
        Domain domain;
        Map<String, Domain> map = this.domainMap;
        if (map == null || map.size() == 0 || (domain = this.domainMap.get("100")) == null) {
            return "";
        }
        List<String> domain_pos = domain.getDomain_pos();
        if (ArrayUtils.isNotEmpty(domain_pos)) {
            return domain_pos.get(0);
        }
        return "";
    }
}

