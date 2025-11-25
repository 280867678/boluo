package com.cdme.boluo.fragment;

import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.os.Message;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import com.bumptech.glide.Glide;
import com.cdme.boluo.GlideApp.ImgLoader;
import com.cdme.boluo.R;
import com.cdme.boluo.Utils.MD5Util;
import com.cdme.boluo.View.Api;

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

/**
 * A simple {@link Fragment} subclass.
 * Use the {@link MyFragment#newInstance} factory method to
 * create an instance of this fragment.
 */
public class MyFragment extends BaseFragment {
    TextView textView;
    ImageView imageView;
    ImageView imageView2;
    ImageView imageView3;
    Button button3;
    public static boolean isOne = true;
    public MyFragment() {
        // Required empty public constructor
    }

    /**
     * Use this factory method to create a new instance of
     * this fragment using the provided parameters.
     *

     * @return A new instance of fragment MyFragment.
     */
    // TODO: Rename and change types and number of parameters
    public static MyFragment newInstance() {
        MyFragment fragment = new MyFragment();

        return fragment;
    }


    @Override
    protected int initLayout() {
        return R.layout.fragment_my;
    }

    @Override
    protected void initView() {
        button3 = mRootView.findViewById(R.id.button3);
        textView = mRootView.findViewById(R.id.MyTextView);
        imageView = mRootView.findViewById(R.id.imageView);
        imageView2 = mRootView.findViewById(R.id.imageView2);
        imageView3 = mRootView.findViewById(R.id.imageView3);
    }

    @Override
    protected void initData() {
        if (isOne) {
//            getHomeData();
            getHomeDataOKGo();
//            listView.setAdapter(adapter);
            isOne = false;
        }
    }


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

                        getActivity().runOnUiThread(new Runnable() {
                            @Override
                            public void run() {
                                JsonParser jsonP = new JsonParser();
                                JsonObject jsonO = jsonP.parse(data).getAsJsonObject();
                                Gson gson = new GsonBuilder().setPrettyPrinting().create();
                                String strs = gson.toJson(jsonO);
                                textView.setText(strs);
                            }
                        });


                        List<FeaturedBin> listFeature = new ArrayList<>();
                        FeaturedBin feature = null;
                        try {
                            JSONObject jsonData = new JSONObject(data);
                            String datas = jsonData.optString("data", null);
                            JSONObject jsonBody = new JSONObject(datas);
                            String body = jsonBody.optString("body", null);



//                            JsonParser jsonP = new JsonParser();
//                            JsonObject jsonO = jsonP.parse(body).getAsJsonObject();
//                            Gson gson = new GsonBuilder().setPrettyPrinting().create();
//                            String strs = gson.toJson(jsonO);

//                            Log.e("OkGoOkGoOkGoOkGoOkGo:", body);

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


                                List<FilmInfo> listFilm = new ArrayList<>();
                                String itemList = itemFeauter.optString("item", null);
                                JSONArray itemJson = new JSONArray(itemList);
                                for (int j = 0; j < item.length(); j++) {
                                    JSONObject itemItem = itemJson.getJSONObject(j);

                                    // JSON数组里面的具体-JSON对象
//                            JSONObject items = item.getJSONObject(i);
                                    String title = itemItem.optString("title", null);
                                    String play_url = itemItem.optString("play_url", null);
                                    String tags_list = itemItem.optString("tags_list", null);
                                    String cover_thumb_url = itemItem.optString("cover_thumb_url", null);
                                    String duration_str = itemItem.optString("duration_str", null);
                                    String created_str = itemItem.optString("created_str", null);

                                    String like = itemItem.optString("like", null);
                                    String duration = itemItem.optString("duration", null);
                                    String user = itemItem.optString("user", null);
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
                                    listFilm.add(film);

                                }
                                feature.setListFilm(listFilm);
                                listFeature.add(feature);
                            }


                        } catch (JSONException e) {
                            e.printStackTrace();
                        }


//                        Message message = new Message();
//                        message.what = 1;
//                        message.obj = listFeature;
//                        handler.sendMessage(message);
//
//                        Log.e("有多少1：", String.valueOf(listFeature.size()));
//                        Log.e("有多少2：", String.valueOf(listFeature.get(0).getListFilm().size()));
//                        Log.e("有多少：",);
//                        Log.e("有多少：",);

                    }
                });
    }



}