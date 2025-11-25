package com.cdme.boluo.activity;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import android.widget.ListView;

import com.cdme.boluo.R;
import com.cdme.boluo.Utils.MD5Util;
import com.cdme.boluo.Utils.NumberUtil;
import com.cdme.boluo.adapter.FeaturedAdapter;
import com.cdme.boluo.adapter.ListViewAdapter;
import com.cdme.boluo.adapter.MoviesAdapter;
import com.cdme.boluo.entity.FeaturedBin;
import com.cdme.boluo.entity.FilmInfo;
import com.cdme.boluo.jiemi.DataJiaJieMi;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.lzy.okgo.OkGo;
import com.lzy.okgo.callback.StringCallback;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

//合计更多按钮
public class VideoHotRankActivity extends AppCompatActivity {
    private String url;
    private String name;
    List<FilmInfo> filmLists = new ArrayList<>();
    private boolean isFirst = true;
    ListViewAdapter adapter;
//    RecyclerView recyclerView;
    ListView listView;
    FeaturedAdapter adapters;
    RecyclerView recyclerViews;
//    GridLayoutManager layoutManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_video_hot_rank);
        name = getIntent().getStringExtra("name");
        listView = findViewById(R.id.listView);
        recyclerViews = (RecyclerView) findViewById(R.id.rv);
        if (name.equals("大家都喜欢")) {
            //热门点赞
            url = "http://api.myb6api.xyz:8080/api.php/api/topvideo/like";
        } else if (name.equals("大家都在买")) {
//            热门购买
            url = "http://api.myb6api.xyz:8080/api.php/api/topvideo/sale";
        } else if (name.equals("热门合集")) {
            url = "http://api.myb6api.xyz:8080/api.php/api/topvideo/commentTop1";
        }

        getDataOKGo();
        setTitle(name);
    }


    private void getDataOKGo() {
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

        OkGo.<String>post(url)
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
//                        JsonParser jsonP = new JsonParser();
//                        JsonObject jsonO = jsonP.parse(data).getAsJsonObject();
//                        Gson gson = new GsonBuilder().setPrettyPrinting().create();
//                        String strs = gson.toJson(jsonO);
//                        Log.e("OkGoOkGoOkGoOkGoOkName:", strs);

//                        if (name.equals("热门合集")) {
////                            JsonParser jsonP = new JsonParser();
////                            JsonObject jsonO = jsonP.parse(body).getAsJsonObject();
////                            Gson gson = new GsonBuilder().setPrettyPrinting().create();
////                            String strs = gson.toJson(jsonO);
//
//                            List<FeaturedBin> listFeature = new ArrayList<>();
//                            FeaturedBin feature = null;
//                            try {
//                                JSONObject jsonData = new JSONObject(data);
//                                String datas = jsonData.optString("data", null);
//                                JSONObject jsonBody = new JSONObject(datas);
//                                String body = jsonBody.optString("body", null);
//
//
//                                String hot_topic = jsonBody.optString("hot_topic", null);
//
//
////                    JSONObject jsonObjects = new JSONObject(datas);
////                    String name = jsonObjects.optString("list", null);
//
//                                JSONArray item = new JSONArray(body);
//                                for (int i = 0; i < item.length(); i++) {
//                                    feature = new FeaturedBin();
//                                    JSONObject itemFeauter = item.getJSONObject(i);
//                                    String type = itemFeauter.optString("type", null);
//                                    String name = itemFeauter.optString("name", null);
//                                    String subName = itemFeauter.optString("subName", null);
//                                    String icon = itemFeauter.optString("icon", null);
//                                    String desc = itemFeauter.optString("desc", null);
//                                    feature.setType(type);
//                                    feature.setName(name);
//                                    feature.setSubName(subName);
//                                    feature.setIcon(icon);
//                                    feature.setDesc(desc);
//
////                                Log.e("OkGoOkGoOkGoOkGoOkName:", name);
//
//                                    List<FilmInfo> listFilm = new ArrayList<>();
//                                    String itemList = itemFeauter.optString("item", null);
//                                    JSONArray itemJson = new JSONArray(itemList);
//                                    for (int j = 0; j < itemJson.length(); j++) {
//                                        JSONObject itemItem = itemJson.getJSONObject(j);
//
//                                        // JSON数组里面的具体-JSON对象
////                            JSONObject items = item.getJSONObject(i);
//                                        String title = itemItem.optString("title", null);
//                                        String play_url = itemItem.optString("play_url", null);
//                                        String tags_list = itemItem.optString("tags_list", null);
//                                        String cover_thumb_url = itemItem.optString("cover_thumb_url", null);
//                                        String duration_str = itemItem.optString("duration_str", null);
//                                        String created_str = itemItem.optString("created_str", null);
//                                        String hasLongVideo = itemItem.optString("hasLongVideo", null);
//                                        String like = itemItem.optString("like", null);
//                                        String duration = itemItem.optString("duration", null);
//                                        String user = itemItem.optString("user", null);
//                                        JSONObject users = new JSONObject(user);
//                                        String nickname = users.optString("nickname", null);
//                                        String avatar_url = users.optString("avatar_url", null);
////                                    Log.e("OkGoOkGoOkGoOkGotitle:", title);
//                                        FilmInfo film = new FilmInfo();
//                                        film.setAvatar_url(avatar_url);
//                                        film.setCreated_str(created_str);
//                                        film.setTitle(title);
//                                        film.setLike(like);
//                                        film.setDuration(duration + "次播放");
//                                        film.setNickname(nickname);
//                                        film.setPlay_url(play_url);
//                                        film.setTags_list(tags_list);
//                                        film.setCover_thumb_url(cover_thumb_url);
//                                        film.setDuration_str(duration_str);
//                                        film.setHasLongVideo(hasLongVideo);
//                                        listFilm.add(film);
//
//                                    }
//                                    feature.setListFilm(listFilm);
//                                    listFeature.add(feature);
//                                }
//
//
//                                ////////////////////////////////////////////////////////////////////////////////////////
////                               JsonParser jsonP = new JsonParser();
////                               JsonObject jsonO = jsonP.parse(hot_topic).getAsJsonObject();
////                               Gson gson = new GsonBuilder().setPrettyPrinting().create();
////                               String strs = gson.toJson(jsonO);
////
////                               Log.e("OkGoOkGoOkGoOkGoOkGo:", strs);
//                                JSONObject itemHot_topic = new JSONObject(hot_topic);
////                            JSONObject itemFeauter = itemHot_topic.getJSONObject(0);
////                            String type = itemFeauter.optString("type", null);
//
//
////                            for (int i = 0; i < itemHot_topic.length(); i++) {
//                                feature = new FeaturedBin();
////                                JSONObject itemFeauter = itemHot_topic.getJSONObject(i);
//                                String type = itemHot_topic.optString("type", null);
//
//                                String name = itemHot_topic.optString("name", null);
//                                String subName = itemHot_topic.optString("subName", null);
//                                String icon = itemHot_topic.optString("icon", null);
//                                String desc = itemHot_topic.optString("desc", null);
//                                feature.setType(type);
//                                feature.setName(name);
//                                feature.setSubName(subName);
//                                feature.setIcon(icon);
//                                feature.setDesc(desc);
////
////
//                                List<FilmInfo> listFilm = new ArrayList<>();
//                                String itemList = itemHot_topic.optString("item", null);
//                                JSONArray itemJson = new JSONArray(itemList);
//                                for (int j = 0; j < itemJson.length(); j++) {
//                                    JSONObject itemItem = itemJson.getJSONObject(j);
//
//                                    // JSON数组里面的具体-JSON对象
////                            JSONObject items = item.getJSONObject(i);
//                                    String id = itemItem.optString("id", null);
//
//                                    Log.e("这个是什么玩意：", id);
//                                    String title = itemItem.optString("title", null);
//                                    String play_url = itemItem.optString("play_url", null);
//                                    String tags_list = itemItem.optString("tags_list", null);
//                                    String cover_thumb_url = itemItem.optString("image_url", null);
//                                    String duration_str = itemItem.optString("duration_str", null);
//                                    String created_str = itemItem.optString("created_str", null);
//                                    String hasLongVideo = itemItem.optString("hasLongVideo", null);
//                                    String like = itemItem.optString("like", null);
//                                    String duration = itemItem.optString("duration", null);
//                                    String mv_id_ary = itemItem.optString("mv_id_ary", null);
//                                    String video_count = itemItem.optString("video_count", null);
//                                    String like_count = itemItem.optString("like_count", null);
////                                    JSONObject users = new JSONObject(mv_id_ary);
////                                    String nickname = users.optString("nickname", null);
////                                    String avatar_url = users.optString("avatar_url", null);
//                                    FilmInfo film = new FilmInfo();
////                                    film.setAvatar_url(avatar_url);
//                                    film.setCreated_str(created_str);
//                                    film.setTitle(title);
//                                    film.setLike(video_count + "集");
////                                film.setDuration(like_count+"千人喜欢");
//                                    film.setDuration(String.format("%s人喜欢", NumberUtil.m9067a(Integer.parseInt(like_count), 1)));
////                                    film.setNickname(nickname);
//                                    film.setPlay_url(play_url);
//                                    film.setTags_list(tags_list);
//                                    film.setCover_thumb_url(cover_thumb_url);
//                                    film.setDuration_str(duration_str);
//                                    film.setHasLongVideo(hasLongVideo);
//                                    film.setId(id);
//                                    listFilm.add(film);
//
//                                }
//                                feature.setListFilm(listFilm);
//                                listFeature.add(feature);
////                            }
//
//
//                            } catch (JSONException e) {
//                                e.printStackTrace();
//                            }
//
//
//                            Message message = new Message();
//                            message.what = 5;
//                            message.obj = listFeature;
//                            handler.sendMessage(message);
//
//                        } else {
                        List<FilmInfo> list = new ArrayList<>();
                        try {
                            JSONObject jsonObject = new JSONObject(data);
                            String student = jsonObject.optString("data", null);
//                            JSONObject jsonObjects = new JSONObject(student);
//                            String name = jsonObjects.optString("list", null);
                            JSONArray item = new JSONArray(student);
                            for (int i = 0; i < item.length(); i++) {
                                // JSON数组里面的具体-JSON对象
                                JSONObject items = item.getJSONObject(i);
                                String title = items.optString("title", null);
                                String play_url = items.optString("play_url", null);
                                String tags_list = items.optString("tags_list", null);
                                String cover_thumb_url = items.optString("cover_thumb_url", null);
                                String duration_str = items.optString("duration_str", null);
                                String created_str = items.optString("created_str", null);
                                String user = items.optString("user", null);
                                String like = items.optString("like", null);
                                String duration = items.optString("duration", null);
                                String hasLongVideo = items.optString("hasLongVideo", null);

                                JSONObject users = new JSONObject(user);
                                String nickname = users.optString("nickname", null);
                                String avatar_url = users.optString("avatar_url", null);
                                FilmInfo film = new FilmInfo();
                                film.setAvatar_url(avatar_url);
                                film.setCreated_str(created_str);
                                film.setTitle(title);
                                film.setLike(like);
                                film.setDuration(duration);
                                film.setNickname(nickname);
                                film.setPlay_url(play_url);
                                film.setTags_list(tags_list);
                                film.setCover_thumb_url(cover_thumb_url);
                                film.setDuration_str(duration_str);
                                film.setHasLongVideo(hasLongVideo);
                                list.add(film);
                            }


                        } catch (JSONException e) {
                            e.printStackTrace();
                        }
                        if (isFirst) {
                            Message message = new Message();
                            message.what = 1;
                            message.obj = list;
                            isFirst = false;
                            handler.sendMessage(message);
                        } else {
                            Message message = new Message();
                            message.what = 2;
                            message.obj = list;
                            handler.sendMessage(message);
                        }
                    }

//                    }
                });


        if (name.equals("热门合集")) {
            getDataOKGos();
        }


    }


    Handler handler = new Handler() {
        @SuppressLint("HandlerLeak")
        @Override
        public void handleMessage(@NonNull Message msg) {
            super.handleMessage(msg);
            if (msg.what == 1) {
//                tuiJianList = ;
                adapter = new ListViewAdapter(getApplicationContext(), (List<FilmInfo>) msg.obj);
                listView.setAdapter(adapter);
//                Toast.makeText(getContext(), textView6.getText() + "首次加载", Toast.LENGTH_SHORT).show();
            } else if (msg.what == 2) {
//                for (FilmInfo f :(List<FilmInfo>) msg.obj) {
////                    tuiJianList.add(f);
//                    adapter.addData(f);
//                    adapter.notifyDataSetChanged();;
//                }
                adapter.addData((List<FilmInfo>) msg.obj);
//                adapter.notify();
//                adapter.setHasStableIds(true);
//                adapter.notifyItemRangeChanged(true);
                adapter.notifyDataSetChanged();
//                adapter.notifyItemChanged(adapter.getItemCount()+1);
//                adapter.notifyItemRangeChanged
//                Toast.makeText(getActivity(), textView6.getText() + "第二次加载", Toast.LENGTH_SHORT).show();
            } else if (msg.what == 5) {
                List<FeaturedBin> listFeature = (List<FeaturedBin>) msg.obj;
                adapters = new FeaturedAdapter(getApplicationContext(), listFeature);
                recyclerViews.setAdapter(adapters);
//                Toast.makeText(getContext(), textView6.getText() + "首次加载", Toast.LENGTH_SHORT).show();
            }


        }
    };


    private void getDataOKGos() {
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

        OkGo.<String>post("http://api.myb6api.xyz:8080/api.php/api/usertopic/popular")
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
                        JsonParser jsonP = new JsonParser();
                        JsonObject jsonO = jsonP.parse(data).getAsJsonObject();
                        Gson gson = new GsonBuilder().setPrettyPrinting().create();
                        String strs = gson.toJson(jsonO);
                        Log.e("OkGoOkGoOkGoOkGoOkName:", strs);


//                            JsonObject jsonO = jsonP.parse(body).getAsJsonObject();
//                            Gson gson = new GsonBuilder().setPrettyPrinting().create();
//                            String strs = gson.toJson(jsonO);

//                            List<FeaturedBin> listFeature = new ArrayList<>();
//                            FeaturedBin feature = null;
//                        try {
//                                JSONObject jsonData = new JSONObject(data);
//                                String datas = jsonData.optString("data", null);
//                                JSONObject jsonBody = new JSONObject(datas);
//                                String body = jsonBody.optString("list", null);
//
//
////                                String hot_topic = jsonBody.optString("hot_topic", null);
//
//
////                    JSONObject jsonObjects = new JSONObject(datas);
////                    String name = jsonObjects.optString("list", null);
//
//                                JSONArray item = new JSONArray(body);
//                                for (int i = 0; i < item.length(); i++) {
//                                    feature = new FeaturedBin();
//                                    JSONObject itemFeauter = item.getJSONObject(i);
//                                    String type = itemFeauter.optString("type", null);
//                                    String name = itemFeauter.optString("name", null);
//                                    String subName = itemFeauter.optString("subName", null);
//                                    String icon = itemFeauter.optString("icon", null);
//                                    String desc = itemFeauter.optString("desc", null);
//                                    feature.setType(type);
//                                    feature.setName(name);
//                                    feature.setSubName(subName);
//                                    feature.setIcon(icon);
//                                    feature.setDesc(desc);

//                                Log.e("OkGoOkGoOkGoOkGoOkName:", name);

//                                    List<FilmInfo> listFilm = new ArrayList<>();
//                                    String itemList = itemFeauter.optString("item", null);
//                                    JSONArray itemJson = new JSONArray(itemList);
//                                    for (int j = 0; j < itemJson.length(); j++) {
//                                        JSONObject itemItem = itemJson.getJSONObject(j);
//
//                                        // JSON数组里面的具体-JSON对象
////                            JSONObject items = item.getJSONObject(i);
//                                        String title = itemItem.optString("title", null);
//                                        String play_url = itemItem.optString("play_url", null);
//                                        String tags_list = itemItem.optString("tags_list", null);
//                                        String cover_thumb_url = itemItem.optString("cover_thumb_url", null);
//                                        String duration_str = itemItem.optString("duration_str", null);
//                                        String created_str = itemItem.optString("created_str", null);
//                                        String hasLongVideo = itemItem.optString("hasLongVideo", null);
//                                        String like = itemItem.optString("like", null);
//                                        String duration = itemItem.optString("duration", null);
//                                        String user = itemItem.optString("user", null);
//                                        JSONObject users = new JSONObject(user);
//                                        String nickname = users.optString("nickname", null);
//                                        String avatar_url = users.optString("avatar_url", null);
////                                    Log.e("OkGoOkGoOkGoOkGotitle:", title);
//                                        FilmInfo film = new FilmInfo();
//                                        film.setAvatar_url(avatar_url);
//                                        film.setCreated_str(created_str);
//                                        film.setTitle(title);
//                                        film.setLike(like);
//                                        film.setDuration(duration + "次播放");
//                                        film.setNickname(nickname);
//                                        film.setPlay_url(play_url);
//                                        film.setTags_list(tags_list);
//                                        film.setCover_thumb_url(cover_thumb_url);
//                                        film.setDuration_str(duration_str);
//                                        film.setHasLongVideo(hasLongVideo);
//                                        listFilm.add(film);
//
//                                    }
//                                    feature.setListFilm(listFilm);
//                                    listFeature.add(feature);
//                                }


                            ////////////////////////////////////////////////////////////////////////////////////////
//                               JsonParser jsonP = new JsonParser();
//                               JsonObject jsonO = jsonP.parse(hot_topic).getAsJsonObject();
//                               Gson gson = new GsonBuilder().setPrettyPrinting().create();
//                               String strs = gson.toJson(jsonO);
//
//                               Log.e("OkGoOkGoOkGoOkGoOkGo:", strs);
//                                JSONObject itemHot_topic = new JSONObject(hot_topic);
//                            JSONObject itemFeauter = itemHot_topic.getJSONObject(0);
//                            String type = itemFeauter.optString("type", null);


//                            for (int i = 0; i < itemHot_topic.length(); i++) {
//                                feature = new FeaturedBin();
////                                JSONObject itemFeauter = itemHot_topic.getJSONObject(i);
//                                String type = itemHot_topic.optString("type", null);
//
//                                String name = itemHot_topic.optString("name", null);
//                                String subName = itemHot_topic.optString("subName", null);
//                                String icon = itemHot_topic.optString("icon", null);
//                                String desc = itemHot_topic.optString("desc", null);
//                                feature.setType(type);
//                                feature.setName(name);
//                                feature.setSubName(subName);
//                                feature.setIcon(icon);
//                                feature.setDesc(desc);
//
                            List<FeaturedBin> listFeature = new ArrayList<>();
                            FeaturedBin feature = new FeaturedBin();

                        try {
                            JSONObject jsonData = new JSONObject(data);
                            String datas = jsonData.optString("data", null);
                            JSONObject jsonBody = new JSONObject(datas);
                            String body = jsonBody.optString("list", null);

                            List<FilmInfo> listFilm = new ArrayList<>();
//                                String itemList = itemHot_topic.optString("item", null);
                            JSONArray itemJson = new JSONArray(body);
                            for (int j = 0; j < itemJson.length(); j++) {
                                JSONObject itemItem = itemJson.getJSONObject(j);

                                // JSON数组里面的具体-JSON对象
//                            JSONObject items = item.getJSONObject(i);
                                String id = itemItem.optString("id", null);

//                                Log.e("这个是什么玩意：", id);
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
                                film.setLike(video_count + "集");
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
                        message.what = 5;
                        message.obj = listFeature;
                        handler.sendMessage(message);

                    }
                });


    }


}