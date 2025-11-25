package com.example.boluouitest2zhibo.Fragment.xinlei.bean;

//package com.seven.movie.commonres.value;
//
//import com.seven.movie.StringFog;
//import com.seven.movie.commonservice.systemsetting.bean.NavBean;
//import com.seven.movie.commonservice.systemsetting.bean.NavItem;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes10.dex */
public class Values {
    public static Values instance;
    public static final String MOVIE_AA = StringFog.decrypt("FS4=");
    public static final String MOVIE_THIRD = StringFog.decrypt("sMD6g9zn");
    public static final String CUP = StringFog.decrypt("s8Xagvvv");
    public static final String CUP_A = StringFog.decrypt("FQ==");
    public static final String CUP_B = StringFog.decrypt("Fg==");
    public static final String CUP_C = StringFog.decrypt("Fw==");
    public static final String CUP_D = StringFog.decrypt("EA==");
    public static final String CUP_E = StringFog.decrypt("EQ==");
    public static final String CUP_F = StringFog.decrypt("Eg==");
    public static final String CUP_G = StringFog.decrypt("E1M=");
    public static final String MOSAIC = StringFog.decrypt("suT6g8bBxbOB1ZO1");
    public static final String MOSAIC_HAVE = StringFog.decrypt("suT6g8bB");
    public static final String MOSAIC_HAVE_NO = StringFog.decrypt("su/Tg8bB");
    public static final String MOVIE_NUMBER = StringFog.decrypt("s+3Zgen3");
    public static final String ACTION_HAPPY = StringFog.decrypt("scj8gvT4xaSA1LCxrtn4");
    protected String actress = StringFog.decrypt("sf3bjeXoxoGS1o+s");
    protected String actressInfo = StringFog.decrypt("sd3AgNrYx5+q1Yi5");
    protected String searchInputTips = StringFog.decrypt("vMbggePlxLGL17yDrtjqlpyA0P/7y6K+s9/Dgu7WxK2m16O5");
    protected String actressFilter = StringFog.decrypt("suTzgvDwxquw14u3blFLQgnWvMVMyYaTsMLJS4/fisG6jw==");

    public boolean isShowLongVideoCheck() {
        return true;
    }

    public boolean isShowWifiCoverPreview() {
        return true;
    }

    public static Values getInstance() {
        if (instance == null) {
            instance = new Values();
        }
        return instance;
    }

    public static void setInstance(Values values) {
        instance = values;
    }

    public List<String> getCups() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(CUP);
        arrayList.add(CUP_A);
        arrayList.add(CUP_B);
        arrayList.add(CUP_C);
        arrayList.add(CUP_D);
        arrayList.add(CUP_E);
        arrayList.add(CUP_F);
        arrayList.add(CUP_G);
        return arrayList;
    }

    public List<String> getMosaic() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(MOSAIC);
        arrayList.add(MOSAIC_HAVE);
        arrayList.add(MOSAIC_HAVE_NO);
        return arrayList;
    }

    public String getSearchInputTips() {
        return this.searchInputTips;
    }

    public String getActressInfo() {
        return this.actressInfo;
    }

    public String getActress() {
        return this.actress;
    }

    public String getActressFilter() {
        return this.actressFilter;
    }

    public String getMovieCachePath() {
        return StringFog.decrypt("HDQkIAk3TUhOU1c=");
    }

    public NavBean defaultNavBean() {
        NavBean navBean = new NavBean();
        navBean.setSidePromotionSwitch(0);
        navBean.setId(1);
        ArrayList arrayList = new ArrayList();
        arrayList.add(new NavItem(-1, StringFog.decrypt("vdrijefT"), 1, true));
        arrayList.add(new NavItem(-1, StringFog.decrypt("s+fejMHGyoaw"), 3, true));
        arrayList.add(new NavItem(-1, StringFog.decrypt("ssDLgu7Px5yM14y3"), 4, true));
        arrayList.add(new NavItem(-1, StringFog.decrypt("s+PHgvTt"), 9, true));
        arrayList.add(new NavItem(-1, StringFog.decrypt("svDig/zE"), 10, true));
        navBean.setList(arrayList);
        return navBean;
    }

    public String getBrandChannel() {
        return StringFog.decrypt("PBQE");
    }

    public String getMainActivityName() {
        return StringFog.decrypt("GRkaClQBQFBIRFpAOA==");
    }
}

