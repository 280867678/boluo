package com.example.boluouitest2zhibo.Fragment.xinlei.bean;

//package com.seven.movie.common.data;

import com.blankj.utilcode.util.GsonUtils;
//import com.common.use.util.ArrayUtils;
//import com.common.use.util.GsonUtils;
//import com.common.use.util.StringUtils;
import com.example.boluouitest2zhibo.Fragment.xinlei.LiveManager.ChannelInfoMgr;
import com.example.boluouitest2zhibo.Fragment.xinlei.LiveManager.SessionManager;
import com.example.boluouitest2zhibo.Fragment.xinlei.utils.ArrayUtils;
import com.example.boluouitest2zhibo.Fragment.xinlei.utils.StringUtils;
//import com.seven.movie.commonres.utils.data.PromotionConfigHelper;
//import com.seven.movie.commonres.value.Values;
//import com.seven.movie.commonservice.cache.session.SessionManager;
//import com.seven.movie.commonservice.systemsetting.bean.NavBean;
//import com.seven.movie.commonservice.systemsetting.bean.NavItem;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes10.dex */
public class PageNavigation {
    public static final String KEY_CATCH_PAGE_NAVIGATION = "key_catch_page_navigation";
    private NavBean mNavBean;
    private List<NavItem> navItems = new ArrayList();
    private List<NavBean> navBeans = new ArrayList();
    private int curSelectedPageId = 1;

    public boolean isGameCenterNav(int i) {
        return i == 4;
    }

    public boolean isGameHomeNav(int i) {
        return i == 2;
    }

    public boolean isLVideoNav(int i) {
        return i == 3;
    }

    public boolean isLiveNav(int i) {
        return i == 8;
    }

    public boolean isPromotionNav(int i) {
        return i == 5;
    }

    public boolean isPromotionVIPNav(int i) {
        return i == 8;
    }

    public void initNavBean() {
        NavBean navBean = null;
        NavBean navBean2 = null;
        NavBean navBean3 = null;
        for (NavBean navBean4 : this.navBeans) {
            String code = navBean4.getCode();
            if (code.equals("1")) {
                navBean = navBean4;
            } else if (code.equals("2")) {
                navBean2 = navBean4;
            } else if (code.equals("3")) {
                navBean3 = navBean4;
            }
        }
        boolean isYellowState = SessionManager.getDefault().getSessionUser().isYellowState();
        int showHome = ChannelInfoMgr.getChannelInfo().getShowHome();
        if (!isYellowState) {
            this.mNavBean = navBean;
        } else if (showHome == 3) {
            this.mNavBean = navBean;
        } else if (showHome == 1) {
            this.mNavBean = navBean2;
        } else if (showHome == 2) {
            this.mNavBean = navBean2;
        } else if (showHome == 4) {
            this.mNavBean = navBean3;
        } else {
            this.mNavBean = navBean2;
        }
        initData();
    }

    public void initData() {
        if (this.mNavBean == null) {
            this.mNavBean = fetchCachePageNav();
        }
        cachePageNav();
        List<NavItem> list = this.mNavBean.getList();
        if (!ArrayUtils.isEmpty(list)) {
            this.navItems.clear();
            for (NavItem navItem : list) {
                if (navItem != null) {
                    if (navItem.getId() == -1) {
                        this.navItems.add(navItem);
                    } else if (checkSwitch(navItem.getValue())) {
                        this.navItems.add(navItem);
                    }
                }
            }
        }
    }

    private void cachePageNav() {
        NavBean navBean = this.mNavBean;
        if (navBean != null) {
            String json = GsonUtils.toJson(navBean);
            String commonCache = SessionManager.getDefault().getCommonCache(KEY_CATCH_PAGE_NAVIGATION);
            if (!StringUtils.isNotEmpty(commonCache) || !StringUtils.equalsIgnoreCase(commonCache, json)) {
                SessionManager.getDefault().putCommonCache(KEY_CATCH_PAGE_NAVIGATION, json);
            }
        }
    }

    private NavBean fetchCachePageNav() {
        String commonCache = SessionManager.getDefault().getCommonCache(KEY_CATCH_PAGE_NAVIGATION);
        if (StringUtils.isEmpty(commonCache)) {
            return Values.getInstance().defaultNavBean();
        }
        NavBean navBean = (NavBean) GsonUtils.fromJson(commonCache,  NavBean.class);
        return navBean == null ? Values.getInstance().defaultNavBean() : navBean;
    }

    public int checkPageNavIndex(int i) {
        if (ArrayUtils.isEmpty(this.navItems)) {
            return -1;
        }
        for (NavItem navItem : this.navItems) {
            int value = navItem.getValue();
            if (value == i) {
                return value;
            }
        }
        return -1;
    }

    /* JADX WARN: Removed duplicated region for block: B:5:0x000c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
//    public int navIndexToGame() {
//        for (NavItem navItem : this.navItems) {
//            int value = navItem.getValue();
//            if (value == 2 || isOpenGameCenter(value) == 1) {
//                return value;
//            }
//            while (r0.hasNext()) {
//            }
//        }
//        return -1;
//    }

    public boolean switchSidePromotion() {
        NavBean navBean;
        return ChannelInfoMgr.isUniversalPromotionSwitch() && (navBean = this.mNavBean) != null && navBean.getSidePromotionSwitch() == 1;
    }

//    public boolean switchSideAgent() {
//        NavBean navBean;
//        return PromotionConfigHelper.INSTANCE.getPromotionConfig().getOpenAgent() && (navBean = this.mNavBean) != null && navBean.getSidePromotionSwitch() == 2;
//    }

    public boolean appointMentAgent() {
        NavBean navBean = this.mNavBean;
        return navBean != null && navBean.getSidePromotionSwitch() == 3;
    }

    public boolean checkSwitch(int i) {
        return (isOpenGameCenter(i) == 2 || isOpenPromotion(i) == 2 || isOpenPromoteVIP(i) == 2 || isOpenLive(i) == 2) ? false : true;
    }

    private int isOpenGameCenter(int i) {
        if (!isGameCenterNav(i) || !ChannelInfoMgr.isOpenGamecenter()) {
            return isGameCenterNav(i) ? 2 : 0;
        }
        return 1;
    }

    private int isOpenPromotion(int i) {
        if (!isPromotionNav(i) || !ChannelInfoMgr.isUniversalPromotionSwitch()) {
            return isPromotionNav(i) ? 2 : 0;
        }
        return 1;
    }

    private int isOpenPromoteVIP(int i) {
        if (!isPromotionVIPNav(i) || !SessionManager.getDefault().getSessionUser().isPromoteVipSwitch()) {
            return isPromotionVIPNav(i) ? 2 : 0;
        }
        return 1;
    }

    private int isOpenLive(int i) {
        if (!isLiveNav(i) || !ChannelInfoMgr.getChannelInfo().isOpenLive()) {
            return isLiveNav(i) ? 2 : 0;
        }
        return 1;
    }

    public List<NavItem> getNavItems() {
        return this.navItems;
    }

    public void setNavBeans(List<NavBean> list) {
        if (ArrayUtils.isEmpty(list)) {
            list = new ArrayList<>();
        }
        this.navBeans.clear();
        this.navBeans.addAll(list);
    }

    public int getCurSelectedPageId() {
        return this.curSelectedPageId;
    }

    public void setCurSelectedPageId(int i) {
        this.curSelectedPageId = i;
    }
}

