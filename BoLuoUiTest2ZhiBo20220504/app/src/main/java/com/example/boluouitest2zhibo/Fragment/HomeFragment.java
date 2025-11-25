package com.example.boluouitest2zhibo.Fragment;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import com.example.boluouitest2zhibo.R;
import com.google.gson.reflect.TypeToken;
import com.slzhibo.library.download.GiftDownLoadManager;
import com.slzhibo.library.download.GiftDownLoaderImpl;
import com.slzhibo.library.http.ApiRetrofit;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.function.HttpResultFunction;
import com.slzhibo.library.http.function.ServerResultFunction;
import com.slzhibo.library.http.utils.EncryptUtil;
import com.slzhibo.library.http.utils.RetryWithDelayUtils;
import com.slzhibo.library.model.GiftBatchItemEntity;
import com.slzhibo.library.model.GiftDownloadItemEntity;
import com.slzhibo.library.model.db.GiftDownloadItemDBEntity;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.DBUtils;
import com.slzhibo.library.utils.FileUtils;
import com.slzhibo.library.utils.GsonUtils;
import com.slzhibo.library.utils.NumberUtils;
import com.slzhibo.library.utils.StringUtils;
import com.slzhibo.library.utils.live.SimpleRxObserver;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;

import io.reactivex.schedulers.Schedulers;

/**
 * 首页
 */
public class HomeFragment extends Fragment {
    TextView textView;
    public View mFragmentRootView;
    public HomeFragment() {
        // Required empty public constructor
    }


    public static HomeFragment newInstance() {
        HomeFragment fragment = new HomeFragment();

        return fragment;
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        Log.e("HomeFragment:::","onViewCreated");
        textView = mFragmentRootView.findViewById(R.id.tv1);
//        ApiRetrofit.getInstance().getApiService().giftListV2(new RequestParams().getDefaultParams()).map(new ServerResultFunction<List<GiftDownloadItemEntity>>() { // from class: com.slzhibo.library.download.GiftDownLoadManager.3
//        }).onErrorResumeNext(new HttpResultFunction<List<GiftDownloadItemEntity>>() { // from class: com.slzhibo.library.download.GiftDownLoadManager.2
//        }).retryWhen(new RetryWithDelayUtils(3, 3)).subscribeOn(Schedulers.computation()).observeOn(Schedulers.computation()).subscribe(new SimpleRxObserver<List<GiftDownloadItemEntity>>() { // from class: com.slzhibo.library.download.GiftDownLoadManager.1
//            public void accept(List<GiftDownloadItemEntity> list) {
//                updateLocalAnim(list);
//                textView.setText(list.size());
//            }
//        });
//
//        test();
    }

    private void test() {
//        ApiRetrofit.getInstance().getApiService().giftListV2(new RequestParams().getDefaultParams()).map()
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Log.e("HomeFragment:::","onCreate");
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        Log.e("HomeFragment:::","onCreateView");
        // Inflate the layout for this fragment
        if (this.mFragmentRootView == null) {
            this.mFragmentRootView=inflater.inflate(R.layout.fragment_home, container, false);
        }
        return mFragmentRootView;
    }












    /* JADX INFO: Access modifiers changed from: private */
    public void updateLocalAnim(List<GiftDownloadItemEntity> list) {
        List<GiftDownloadItemEntity> localDownloadList = getLocalDownloadList();
        if (localDownloadList != null && !localDownloadList.isEmpty()) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            for (GiftDownloadItemEntity giftDownloadItemEntity : localDownloadList) {
                linkedHashMap.put(giftDownloadItemEntity.markId, giftDownloadItemEntity);
            }
            for (GiftDownloadItemEntity giftDownloadItemEntity2 : list) {
                if (linkedHashMap.containsKey(giftDownloadItemEntity2.markId)) {
                    GiftDownloadItemEntity giftDownloadItemEntity3 = (GiftDownloadItemEntity) linkedHashMap.get(giftDownloadItemEntity2.markId);
                    if (FileUtils.isFile(AppUtils.getLocalGiftFilePath(giftDownloadItemEntity3.giftDirPath))) {
                        giftDownloadItemEntity2.giftDirPath = giftDownloadItemEntity3.giftDirPath;
                    }
                }
                linkedHashMap2.put(giftDownloadItemEntity2.markId, giftDownloadItemEntity2);
            }
            linkedHashMap.clear();
            localDownloadList.clear();
            localDownloadList.addAll(linkedHashMap2.values());
            list = localDownloadList;
        }
        setLocalDownloadList(list);
        startLoadRes(list);
    }

    public synchronized List<GiftDownloadItemEntity> getLocalDownloadList() {
        try {
            List<GiftDownloadItemDBEntity> findAll = DBUtils.findAll(GiftDownloadItemDBEntity.class);
            if (findAll == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            for (GiftDownloadItemDBEntity giftDownloadItemDBEntity : findAll) {
                arrayList.add(formatGiftDownloadItemEntity(giftDownloadItemDBEntity));
            }
            return arrayList;
        } catch (Exception unused) {
            return null;
        }
    }
    public GiftDownloadItemEntity formatGiftDownloadItemEntity(GiftDownloadItemDBEntity giftDownloadItemDBEntity) {
        GiftDownloadItemEntity giftDownloadItemEntity = new GiftDownloadItemEntity();
        giftDownloadItemEntity.markId = giftDownloadItemDBEntity.markId;
        giftDownloadItemEntity.giftDirPath = giftDownloadItemDBEntity.giftDirPath;
        giftDownloadItemEntity.name = giftDownloadItemDBEntity.name;
        giftDownloadItemEntity.imgurl = giftDownloadItemDBEntity.imgurl;
        giftDownloadItemEntity.price = giftDownloadItemDBEntity.price;
        giftDownloadItemEntity.giftNum = String.valueOf(giftDownloadItemDBEntity.num);
        giftDownloadItemEntity.duration = giftDownloadItemDBEntity.duration;
        giftDownloadItemEntity.active_time = giftDownloadItemDBEntity.active_time;
        giftDownloadItemEntity.effect_type = giftDownloadItemDBEntity.effect_type;
        giftDownloadItemEntity.animalUrl = giftDownloadItemDBEntity.animalUrl;
        giftDownloadItemEntity.broadcastRange = giftDownloadItemDBEntity.broadcastRange;
        giftDownloadItemEntity.boxType = giftDownloadItemDBEntity.boxType;
        giftDownloadItemEntity.boxId = giftDownloadItemDBEntity.boxId;
        giftDownloadItemEntity.boxName = giftDownloadItemDBEntity.boxName;
        giftDownloadItemEntity.isBroadcast = giftDownloadItemDBEntity.isBroadcast;
        giftDownloadItemEntity.giftCostType = giftDownloadItemDBEntity.giftCostType;
        giftDownloadItemEntity.giftBatchItemList = formatJsonToGiftBatchList(giftDownloadItemDBEntity.giftBatchJson);
        giftDownloadItemEntity.avatar = giftDownloadItemDBEntity.avatar;
        giftDownloadItemEntity.anchorName = giftDownloadItemDBEntity.anchorName;
        giftDownloadItemEntity.userName = giftDownloadItemDBEntity.userName;
        giftDownloadItemEntity.isStarGift = giftDownloadItemDBEntity.isStarGift;
        giftDownloadItemEntity.caption = giftDownloadItemDBEntity.caption;
        giftDownloadItemEntity.isShakeGift = giftDownloadItemDBEntity.isShakeGift;
        giftDownloadItemEntity.boomModeNum = giftDownloadItemDBEntity.boomModeNum;
        return giftDownloadItemEntity;
    }
    private List<GiftBatchItemEntity> formatJsonToGiftBatchList(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            return (List) GsonUtils.fromJson(EncryptUtil.DESDecrypt("246887c3-ee20-4fe8-a320-1fde4a8d10b6", StringUtils.uncompress(str)), new TypeToken<List<GiftBatchItemEntity>>() { // from class: com.slzhibo.library.download.GiftDownLoadManager.6
            }.getType());
        } catch (Exception unused) {
            return null;
        }
    }

    public synchronized void setLocalDownloadList(List<GiftDownloadItemEntity> list) {
        ArrayList arrayList = new ArrayList();
        for (GiftDownloadItemEntity giftDownloadItemEntity : list) {
            arrayList.add(formatGiftDownloadItemDBEntity(giftDownloadItemEntity));
        }
        DBUtils.saveGiftDownloadItemList(arrayList);
    }


    public GiftDownloadItemDBEntity formatGiftDownloadItemDBEntity(GiftDownloadItemEntity giftDownloadItemEntity) {
        GiftDownloadItemDBEntity giftDownloadItemDBEntity = new GiftDownloadItemDBEntity();
        giftDownloadItemDBEntity.markId = giftDownloadItemEntity.markId;
        giftDownloadItemDBEntity.giftDirPath = giftDownloadItemEntity.giftDirPath;
        giftDownloadItemDBEntity.name = giftDownloadItemEntity.name;
        giftDownloadItemDBEntity.imgurl = giftDownloadItemEntity.imgurl;
        giftDownloadItemDBEntity.price = giftDownloadItemEntity.price;
        giftDownloadItemDBEntity.num = NumberUtils.string2int(giftDownloadItemEntity.giftNum);
        giftDownloadItemDBEntity.duration = giftDownloadItemEntity.duration;
        giftDownloadItemDBEntity.active_time = giftDownloadItemEntity.active_time;
        giftDownloadItemDBEntity.effect_type = giftDownloadItemEntity.effect_type;
        giftDownloadItemDBEntity.animalUrl = giftDownloadItemEntity.animalUrl;
        giftDownloadItemDBEntity.broadcastRange = giftDownloadItemEntity.broadcastRange;
        giftDownloadItemDBEntity.boxType = giftDownloadItemEntity.boxType;
        giftDownloadItemDBEntity.boxId = giftDownloadItemEntity.boxId;
        giftDownloadItemDBEntity.boxName = giftDownloadItemEntity.boxName;
        giftDownloadItemDBEntity.isBroadcast = giftDownloadItemEntity.isBroadcast;
        giftDownloadItemDBEntity.giftCostType = giftDownloadItemEntity.giftCostType;
        giftDownloadItemDBEntity.giftBatchJson = formatGiftBatchListToJson(giftDownloadItemEntity.giftBatchItemList);
        giftDownloadItemDBEntity.avatar = giftDownloadItemEntity.avatar;
        giftDownloadItemDBEntity.anchorName = giftDownloadItemEntity.anchorName;
        giftDownloadItemDBEntity.userName = giftDownloadItemEntity.userName;
        giftDownloadItemDBEntity.isStarGift = giftDownloadItemEntity.isStarGift;
        giftDownloadItemDBEntity.caption = giftDownloadItemEntity.caption;
        giftDownloadItemDBEntity.isShakeGift = giftDownloadItemEntity.isShakeGift;
        giftDownloadItemDBEntity.boomModeNum = giftDownloadItemEntity.boomModeNum;
        return giftDownloadItemDBEntity;
    }

    private String formatGiftBatchListToJson(List<GiftBatchItemEntity> list) {
        if (list != null && !list.isEmpty()) {
            try {
                return StringUtils.compress(EncryptUtil.DESEncrypt("246887c3-ee20-4fe8-a320-1fde4a8d10b6", GsonUtils.toJson(list)));
            } catch (Exception e) {
                e.printStackTrace();
            } catch (Throwable throwable) {
                throwable.printStackTrace();
            }
        }
        return "";
    }


    private void startLoadRes(List<GiftDownloadItemEntity> list) {
        ArrayList arrayList = new ArrayList();
        for (GiftDownloadItemEntity giftDownloadItemEntity : list) {
            if (isNeedDownload(giftDownloadItemEntity.giftDirPath)) {
                arrayList.add(giftDownloadItemEntity);
            }
        }
        if (arrayList.size() > 0) {
            GiftDownLoaderImpl.getInstance().startDownLoad(arrayList);
        }
    }
    private boolean isNeedDownload(String str) {
        return TextUtils.isEmpty(str);
    }

}