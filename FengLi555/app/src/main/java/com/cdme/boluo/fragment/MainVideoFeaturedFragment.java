package com.cdme.boluo.fragment;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.annotation.SuppressLint;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.cdme.boluo.AppContext;
import com.cdme.boluo.R;
import com.cdme.boluo.Utils.MD5Util;
import com.cdme.boluo.Utils.NumberUtil;
import com.cdme.boluo.adapter.FeaturedAdapter;
import com.cdme.boluo.adapter.MoviesAdapter;
import com.cdme.boluo.api.ApiConfig;
import com.cdme.boluo.entity.FeaturedBin;
import com.cdme.boluo.entity.FilmInfo;
import com.cdme.boluo.jiemi.DataJiaJieMi;
import com.cdme.boluo.width.MultipleStatusLayout;
import com.cooltechworks.views.shimmer.ShimmerRecyclerView;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.lzy.okgo.OkGo;
import com.lzy.okgo.callback.StringCallback;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.FormBody;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;

/**
 * A simple {@link Fragment} subclass.
 * Use the {@link MainVideoFeaturedFragment#newInstance} factory method to
 * create an instance of this fragment.
 */
public class MainVideoFeaturedFragment extends BaseFragment {
    //    TextView tv1;
    public static boolean isOne = true;

    RecyclerView recyclerView;
    GridLayoutManager layoutManager;
    //    LinearLayoutManager layoutManager;
    FeaturedAdapter adapter;


    public MainVideoFeaturedFragment() {
        // Required empty public constructor
    }

    public static MainVideoFeaturedFragment newInstance() {
        MainVideoFeaturedFragment fragment = new MainVideoFeaturedFragment();

        return fragment;
    }


    @Override
    protected int initLayout() {
        return R.layout.fragment_main_video_featured;
    }

    @Override
    protected void initView() {
//        tv1 = mRootView.findViewById(R.id.tv1);
        recyclerView = (RecyclerView) mRootView.findViewById(R.id.rv);
        //LayoutManager用于指定RecyclerView的布局方式。LinearLayoutManager指的是线性布局。
        //LinearLayoutManager layoutManager = new LinearLayoutManager(this);
        layoutManager = new GridLayoutManager(mRootView.getContext(), 1);
//        layoutManager = new LinearLayoutManager();
        recyclerView.setLayoutManager(layoutManager);

//        ShimmerRecyclerView shimmerRecyclerView = (ShimmerRecyclerView) mRootView.findViewById(R.id.recyclerView);
//        SmartRefreshLayout smartRefreshLayout = (SmartRefreshLayout) mRootView.findViewById(R.id.smartRefreshLayout);
//        MultipleStatusLayout multipleStatusLayout = (MultipleStatusLayout) mRootView.findViewById(R.id.multipleStatusLayout);
//
//        multipleStatusLayout.e();
//        multipleStatusLayout.a();
//        multipleStatusLayout.c();
//        multipleStatusLayout.d();
//        multipleStatusLayout.f();
    }

    @Override
    protected void initData() {


        if (isOne) {
//            getHomeData();
            getHomeDataOKGo();
//            listView.setAdapter(adapter);
            isOne = false;
        } else {
//            adapter.notifyDataSetChanged();
        }


//        String hr="##########################################################################################################";
//        if(!Api.config.isEmpty()){
//            //Json解析
//            JsonParser jsonParser = new JsonParser();
//            JsonObject jsonObject = jsonParser.parse(Api.config).getAsJsonObject();
//            Gson gson = new GsonBuilder().setPrettyPrinting().create();
//
//            if(!Api.BaseInfo.isEmpty()){
//                JsonParser json = new JsonParser();
//                JsonObject jsonOb = json.parse(Api.BaseInfo).getAsJsonObject();
//                Gson gsons = new GsonBuilder().setPrettyPrinting().create();
//                textView6.setText(hr+"\n http://api.myb6api.org:8080/api.php/api/home/getConfig\n"+hr+"\n"+gson.toJson(jsonObject)+"\n"+hr+"\n"+"http://api.myb6api.xyz:8080/api.php/api/users/getBaseInfo \n"+hr+"\n"+gsons.toJson(jsonOb));
//
//            }else{
//                textView6.setText(hr+"\n http://api.myb6api.org:8080/api.php/api/home/getConfig\n"+hr+"\n"+gson.toJson(jsonObject)+"\n"+hr);
//            }
//
//        }

    }


//    private void getHomeData() {
//        Map form = new HashMap();
//        form.put("bundle_id", "com.doecn.blmv");
//        form.put("token", "3b7a439549a63153594b5a14724400a6");
//        form.put("oauth_id", "b2c305bf92a9dc90af3eae369764e54a");
//        form.put("oauth_type", "android");
//        form.put("version", "3.1.5");
//        form.put("new_player", "fx");
//
//        JSONObject jsonObject = new JSONObject(form);//转换成JSON格式
//        String jsonStr = jsonObject.toString();
////        System.out.println("FFFFFFFFFFFFFFFFFFFform:"+form.toString());
////        System.out.println("FFFFFFFFFFFFFFFFFFFjsonStr:"+jsonStr);
//
//
//        //第一步创建OKHttpClient
//        OkHttpClient client = new OkHttpClient.Builder()
//                .build();
//        long currentTimeMillis = System.currentTimeMillis() / 1000;
//        String datajia = DataJiaJieMi.m15641b("ljhlksslgkjfhlksuo8472rju6p2od03", jsonStr);
//        String sign = MD5Util.m15777a(DataJiaJieMi.m15636a("data=" + datajia + "&timestamp=" + currentTimeMillis + "kihfks3kjdhfksjh3kdjfs745dkslfh4"));
//        ////默认普通提交表单MediaType.parse("application/x-www-form-urlencoded")
//        RequestBody requestBody = new FormBody.Builder()
//                .add("timestamp", String.valueOf(currentTimeMillis))
//                .add("data", datajia)
//                .add("sign", sign)
//                .build();
//
//
//        String UserAgentHUAWEI = "Mozilla/5.0 (Linux; U; Android 8.0.0; zh-CN; HUAWEI NXT-TL00 Build/HUAWEINXT-TL00) AppleWebKit/537.36 (KHTML, like Gecko) Version/4.0 Chrome/57.0.2987.108 UCBrowser/12.1.4.994 Mobile Safari/537.36";
//
//        //第三步创建Rquest
//        Request request = new Request.Builder()
//                .url("http://api.myb6api.com:8080/api.php/api/mvnew/home")
////                .addHeader("Accept-Encoding", "gzip")
////                .addHeader("Accept-Language", "zh-CN,zh;q=0.8")
////                .addHeader("User-Agent", "okhttp-okgo/jeasonlzy")
//                .post(requestBody)
//                .build();
//        //第四步创建call回调对象
//        final Call call = client.newCall(request);
//        //第五步发起请求
//        call.enqueue(new Callback() {
//            @Override
//            public void onFailure(Call call, IOException e) {
//                Log.e("onFailure", e.getMessage());
//            }
//
//            @Override
//            public void onResponse(Call call, Response response) throws IOException {
//                final String result = response.body().string();
////                final String result = new String(response.body().bytes(),"UTF-8");
////                System.out.println("FFFFFFFFFFFFFFFFFFF:"+new String(result));
////                System.out.println("FFFFFFFFFFFFFFFFFFF:"+result);
//                //乱码
//                String results = result.substring(result.indexOf("data\":\"") + 7, result.lastIndexOf("\",\"sign"));
////                //数据解密
//                String data = DataJiaJieMi.m15637a("ljhlksslgkjfhlksuo8472rju6p2od03", results);
////                Api.BaseInfo = result;
////                        Json格式化
////                JsonParser jsonP = new JsonParser();
////                JsonObject jsonO = jsonP.parse(data).getAsJsonObject();
////                Gson gson = new GsonBuilder().setPrettyPrinting().create();
////                String str= gson.toJson(jsonO);
//////                Log.e("精选：",str);
////                System.out.println("****************************************************************************************************");
////                System.out.println("精选精选精选精选：\n"+str);
////                System.out.println("****************************************************************************************************");
////                getActivity().runOnUiThread(new Runnable() {
////                    @Override
////                    public void run() {
////                        textView6.setText(str);
////                    }
////                });
//
//
//                List<FeaturedBin> listFeature = new ArrayList<>();
//                FeaturedBin feature = null;
//                try {
//                    JSONObject jsonData = new JSONObject(data);
//                    String datas = jsonData.optString("data", null);
//                    JSONObject jsonBody = new JSONObject(datas);
//                    String body = jsonBody.optString("body", null);
//                    String info = jsonBody.optString("info", null);
//                    JSONObject jsonInfo = new JSONObject(info);
//
//                    String id = jsonInfo.optString("id", null);
//                    String uid = jsonInfo.optString("uid", null);
//                    String is_top = jsonInfo.optString("is_top", null);
//                    String titles = jsonInfo.optString("title", null);
//                    String desp = jsonInfo.optString("desp", null);
//                    String image = jsonInfo.optString("image", null);
//                    String video_count = jsonInfo.optString("video_count", null);
//                    String like_count = jsonInfo.optString("like_count", null);
//                    String image_url = jsonInfo.optString("image_url", null);
//                    String mv_id_ary = jsonInfo.optString("mv_id_ary", null);
//                    String user1 = jsonInfo.optString("user", null);
//                    JSONObject jsonUser = new JSONObject(user1);
//                    String uidS = jsonUser.optString("uid", null);
//                    String nicknames = jsonUser.optString("nickname", null);
//                    String thumb = jsonUser.optString("thumb", null);
//                    String expired_at = jsonUser.optString("expired_at", null);
//                    String vip_level = jsonUser.optString("vip_level", null);
//                    String uuid = jsonUser.optString("uuid", null);
//                    String avatar_url1 = jsonUser.optString("avatar_url", null);
//                    String expired_str = jsonUser.optString("expired_str", null);
//                    String is_vip = jsonUser.optString("is_vip", null);
//                    String sexType = jsonUser.optString("sexType", null);
//                    FilmInfo filmInfo = new FilmInfo();
//                    filmInfo.setId(id);
//                    filmInfo.setTitle(titles);
//                    filmInfo.setImage_url(image_url);
//
//
//                    getActivity().runOnUiThread(new Runnable() {
//                        @Override
//                        public void run() {
//                            //Json格式化
//                            JsonParser jsonP = new JsonParser();
//                            JsonObject jsonO = jsonP.parse(body).getAsJsonObject();
//                            Gson gson = new GsonBuilder().setPrettyPrinting().create();
//                            String str = gson.toJson(jsonO);
//
////                            tv1.setText(str);
//                        }
//                    });
//
//
////                    JSONObject jsonObjects = new JSONObject(datas);
////                    String name = jsonObjects.optString("list", null);
//
//                    JSONArray item = new JSONArray(body);
//                    for (int i = 0; i < item.length(); i++) {
//                        feature = new FeaturedBin();
//                        JSONObject itemFeauter = item.getJSONObject(i);
//                        String type = itemFeauter.optString("type", null);
//                        String name = itemFeauter.optString("name", null);
//                        String subName = itemFeauter.optString("subName", null);
//                        String icon = itemFeauter.optString("icon", null);
//                        String desc = itemFeauter.optString("desc", null);
//                        feature.setType(type);
//                        feature.setName(name);
//                        feature.setSubName(subName);
//                        feature.setIcon(icon);
//                        feature.setDesc(desc);
//
//
//                        List<FilmInfo> listFilm = new ArrayList<>();
//                        String itemList = itemFeauter.optString("item", null);
//                        JSONArray itemJson = new JSONArray(itemList);
//                        for (int j = 0; j < item.length(); j++) {
//                            JSONObject itemItem = itemJson.getJSONObject(j);
//
//                            // JSON数组里面的具体-JSON对象
////                            JSONObject items = item.getJSONObject(i);
//                            String title = itemItem.optString("title", null);
//                            String play_url = itemItem.optString("play_url", null);
//                            String tags_list = itemItem.optString("tags_list", null);
//                            String cover_thumb_url = itemItem.optString("cover_thumb_url", null);
//                            String duration_str = itemItem.optString("duration_str", null);
//                            String created_str = itemItem.optString("created_str", null);
//
//                            String like = itemItem.optString("like", null);
//                            String duration = itemItem.optString("duration", null);
//                            String user = itemItem.optString("user", null);
//                            JSONObject users = new JSONObject(user);
//                            String nickname = users.optString("nickname", null);
//                            String avatar_url = users.optString("avatar_url", null);
//                            FilmInfo film = new FilmInfo();
//                            film.setAvatar_url(avatar_url);
//                            film.setCreated_str(created_str);
//                            film.setTitle(title);
//                            film.setLike(like);
//                            film.setDuration(duration);
//                            film.setNickname(nickname);
//                            film.setPlay_url(play_url);
//                            film.setTags_list(tags_list);
//                            film.setCover_thumb_url(cover_thumb_url);
//                            film.setDuration_str(duration_str);
//                            listFilm.add(film);
//
//                        }
//                        feature.setListFilm(listFilm);
//
//                    }
//                    listFeature.add(feature);
//
//
//                } catch (JSONException e) {
//                    e.printStackTrace();
//                }
//
//
//                Message message = new Message();
//                message.what = 1;
//                message.obj = listFeature;
//                handler.sendMessage(message);
//
//            }
//        });
//    }


    private void getHomeDataOKGo() {
        Map form = new HashMap();
        form.put("bundle_id", "com.doecn.blmv");
        form.put("token", "3b7a439549a63153594b5a14724400a6");
        form.put("oauth_id", "b2c305bf92a9dc90af3eae369764e54a");
        form.put("oauth_type", "android");
        form.put("version", "3.1.5");
        form.put("new_player", "fx");
        JSONObject jsonObject = new JSONObject(form);//转换成JSON格式
        String jsonStr = jsonObject.toString();
        long currentTimeMillis = System.currentTimeMillis() / 1000;
        String datajia = DataJiaJieMi.m15641b("ljhlksslgkjfhlksuo8472rju6p2od03", jsonStr);
        String sign = MD5Util.m15777a(DataJiaJieMi.m15636a("data=" + datajia + "&timestamp=" + currentTimeMillis + "kihfks3kjdhfksjh3kdjfs745dkslfh4"));

        OkGo.<String>post("http://api.myb6api.com:8080/api.php/api/mvnew/home")
                .params("timestamp", String.valueOf(currentTimeMillis))
                .params("data", datajia)
                .params("sign", sign)
                .execute(new StringCallback() {
                    @Override
                    public void onSuccess(com.lzy.okgo.model.Response<String> response) {
                        String str = response.body();
                        String results = str.substring(str.indexOf("data\":\"") + 7, str.lastIndexOf("\",\"sign"));
//                //数据解密
                        String data = DataJiaJieMi.m15637a("ljhlksslgkjfhlksuo8472rju6p2od03", results);


                        List<FeaturedBin> listFeature = new ArrayList<>();
                        FeaturedBin feature = null;
                        try {
                            JSONObject jsonData = new JSONObject(data);
                            String datas = jsonData.optString("data", null);
                            JSONObject jsonBody = new JSONObject(datas);
                            String body = jsonBody.optString("body", null);




                            String hot_topic = jsonBody.optString("hot_topic", null);


//                            JsonParser jsonP = new JsonParser();
//                            JsonObject jsonO = jsonP.parse(body).getAsJsonObject();
//                            Gson gson = new GsonBuilder().setPrettyPrinting().create();
//                            String strs = gson.toJson(jsonO);


//                    JSONObject jsonObjects = new JSONObject(datas);
//                    String name = jsonObjects.optString("list", null);

                            JSONArray item = new JSONArray(body);
                            for (int i = 0; i < item.length(); i++) {
                                feature = new FeaturedBin();
                                JSONObject itemFeauter = item.getJSONObject(i);
                                String type = itemFeauter.optString("type", null);
                                String name = itemFeauter.optString("name", null);
                                String subName = itemFeauter.optString("subName", null);
                                String icon = itemFeauter.optString("icon", null);
                                String desc = itemFeauter.optString("desc", null);
                                feature.setType(type);
                                feature.setName(name);
                                feature.setSubName(subName);
                                feature.setIcon(icon);
                                feature.setDesc(desc);

//                                Log.e("OkGoOkGoOkGoOkGoOkName:", name);

                                List<FilmInfo> listFilm = new ArrayList<>();
                                String itemList = itemFeauter.optString("item", null);
                                JSONArray itemJson = new JSONArray(itemList);
                                for (int j = 0; j < itemJson.length(); j++) {
                                    JSONObject itemItem = itemJson.getJSONObject(j);

                                    // JSON数组里面的具体-JSON对象
//                            JSONObject items = item.getJSONObject(i);
                                    String title = itemItem.optString("title", null);
                                    String play_url = itemItem.optString("play_url", null);
                                    String tags_list = itemItem.optString("tags_list", null);
                                    String cover_thumb_url = itemItem.optString("cover_thumb_url", null);
                                    String duration_str = itemItem.optString("duration_str", null);
                                    String created_str = itemItem.optString("created_str", null);
                                    String hasLongVideo = itemItem.optString("hasLongVideo", null);
                                    String like = itemItem.optString("like", null);
                                    String duration = itemItem.optString("duration", null);
                                    String user = itemItem.optString("user", null);
                                    JSONObject users = new JSONObject(user);
                                    String nickname = users.optString("nickname", null);
                                    String avatar_url = users.optString("avatar_url", null);
//                                    Log.e("OkGoOkGoOkGoOkGotitle:", title);
                                    FilmInfo film = new FilmInfo();
                                    film.setAvatar_url(avatar_url);
                                    film.setCreated_str(created_str);
                                    film.setTitle(title);
                                    film.setLike(like);
                                    film.setDuration(duration+"次播放");
                                    film.setNickname(nickname);
                                    film.setPlay_url(play_url);
                                    film.setTags_list(tags_list);
                                    film.setCover_thumb_url(cover_thumb_url);
                                    film.setDuration_str(duration_str);
                                    film.setHasLongVideo(hasLongVideo);
                                    listFilm.add(film);

                                }
                                feature.setListFilm(listFilm);
                                listFeature.add(feature);
                            }


                            ////////////////////////////////////////////////////////////////////////////////////////
//                            JsonParser jsonP = new JsonParser();
//                            JsonObject jsonO = jsonP.parse(hot_topic).getAsJsonObject();
//                            Gson gson = new GsonBuilder().setPrettyPrinting().create();
//                            String strs = gson.toJson(jsonO);
//
//                            Log.e("OkGoOkGoOkGoOkGoOkGo:", strs);
                            JSONObject itemHot_topic = new JSONObject(hot_topic);
//                            JSONObject itemFeauter = itemHot_topic.getJSONObject(0);
//                            String type = itemFeauter.optString("type", null);


//                            for (int i = 0; i < itemHot_topic.length(); i++) {
                            feature = new FeaturedBin();
//                                JSONObject itemFeauter = itemHot_topic.getJSONObject(i);
                            String type = itemHot_topic.optString("type", null);

                            String name = itemHot_topic.optString("name", null);
                            String subName = itemHot_topic.optString("subName", null);
                            String icon = itemHot_topic.optString("icon", null);
                            String desc = itemHot_topic.optString("desc", null);
                            feature.setType(type);
                            feature.setName(name);
                            feature.setSubName(subName);
                            feature.setIcon(icon);
                            feature.setDesc(desc);
//
//
                            List<FilmInfo> listFilm = new ArrayList<>();
                            String itemList = itemHot_topic.optString("item", null);
                            JSONArray itemJson = new JSONArray(itemList);
                            for (int j = 0; j < itemJson.length(); j++) {
                                JSONObject itemItem = itemJson.getJSONObject(j);

                                // JSON数组里面的具体-JSON对象
//                            JSONObject items = item.getJSONObject(i);
                                String id = itemItem.optString("id", null);

                                Log.e("这个是什么玩意：", id);
                                String title = itemItem.optString("title", null);
                                String play_url = itemItem.optString("play_url", null);
                                String tags_list = itemItem.optString("tags_list", null);
                                String cover_thumb_url = itemItem.optString("image_url", null);
                                String duration_str = itemItem.optString("duration_str", null);
                                String created_str = itemItem.optString("created_str", null);
                                String hasLongVideo = itemItem.optString("hasLongVideo", null);
                                String like = itemItem.optString("like", null);
                                String duration = itemItem.optString("duration", null);
                                String mv_id_ary = itemItem.optString("mv_id_ary", null);
                                String video_count = itemItem.optString("video_count", null);
                                String like_count = itemItem.optString("like_count", null);
//                                    JSONObject users = new JSONObject(mv_id_ary);
//                                    String nickname = users.optString("nickname", null);
//                                    String avatar_url = users.optString("avatar_url", null);
                                FilmInfo film = new FilmInfo();
//                                    film.setAvatar_url(avatar_url);
                                film.setCreated_str(created_str);
                                film.setTitle(title);
                                film.setLike(video_count+"集");
//                                film.setDuration(like_count+"千人喜欢");
                                film.setDuration(String.format("%s人喜欢", NumberUtil.m9067a(Integer.parseInt(like_count), 1)));
//                                    film.setNickname(nickname);
                                film.setPlay_url(play_url);
                                film.setTags_list(tags_list);
                                film.setCover_thumb_url(cover_thumb_url);
                                film.setDuration_str(duration_str);
                                film.setHasLongVideo(hasLongVideo);
                                film.setId(id);
                                listFilm.add(film);

                            }
                            feature.setListFilm(listFilm);
                            listFeature.add(feature);
//                            }


                        } catch (JSONException e) {
                            e.printStackTrace();
                        }


                        Message message = new Message();
                        message.what = 1;
                        message.obj = listFeature;
                        handler.sendMessage(message);

//                        Log.e("有多少1：", String.valueOf(listFeature.size()));
//                        Log.e("有多少2：", String.valueOf(listFeature.get(0).getListFilm().size()));
//                        Log.e("有多少：",);
//                        Log.e("有多少：",);

                    }
                });
    }


    Handler handler = new Handler() {
        @SuppressLint("HandlerLeak")
        @Override
        public void handleMessage(@NonNull Message msg) {
            super.handleMessage(msg);
            if (msg.what == 1) {
                List<FeaturedBin> listFeature = (List<FeaturedBin>) msg.obj;
                adapter = new FeaturedAdapter(mRootView.getContext(), listFeature);
                recyclerView.setAdapter(adapter);
//                Toast.makeText(getContext(), textView6.getText() + "首次加载", Toast.LENGTH_SHORT).show();
            }


        }
    };


}