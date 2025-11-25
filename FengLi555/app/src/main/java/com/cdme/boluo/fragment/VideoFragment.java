package com.cdme.boluo.fragment;

import android.annotation.SuppressLint;
import android.icu.math.BigDecimal;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Handler;
import android.os.Message;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;

import com.cdme.boluo.R;
import com.cdme.boluo.Utils.MD5Util;
import com.cdme.boluo.View.SplashActivity;
import com.cdme.boluo.adapter.MoviesAdapter;
import com.cdme.boluo.api.ApiConfig;
import com.cdme.boluo.entity.FilmInfo;
import com.cdme.boluo.entity.TypeInfoEntity;
import com.cdme.boluo.jiemi.DataJiaJieMi;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.scwang.smartrefresh.layout.api.RefreshLayout;
import com.scwang.smartrefresh.layout.listener.OnLoadMoreListener;
import com.scwang.smartrefresh.layout.listener.OnRefreshListener;
import com.zhy.http.okhttp.OkHttpUtils;
import com.zhy.http.okhttp.callback.StringCallback;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.List;

import okhttp3.Call;
import okhttp3.Request;

import com.scwang.smartrefresh.layout.footer.ClassicsFooter;
import com.scwang.smartrefresh.layout.header.ClassicsHeader;

public class VideoFragment extends BaseFragment {
    private TypeInfoEntity typeInfo;
    public String datas = "";

    public List<FilmInfo> tuiJianList = new ArrayList<>();
    //private List<FilmInfo> list=new ArrayList<>();
    public TextView textView6;
    VideoFragment fragment;
    private SmartRefreshLayout refreshLayout;//刷新布局

    public VideoFragment() {

    }


    public static VideoFragment newInstance(TypeInfoEntity typeInfoEntity) {
        VideoFragment fragment = new VideoFragment();
        fragment.typeInfo = typeInfoEntity;
        fragment.fragment = fragment;
        return fragment;
    }


    @Override
    protected int initLayout() {
        return R.layout.fragment_video;
    }

    int i = 0;
    int j = 0;

    RecyclerView recyclerView;
    GridLayoutManager layoutManager;
    MoviesAdapter adapter;

    @Override
    protected void initView() {
        textView6 = mRootView.findViewById(R.id.textView6);
        textView6.setText(fragment.typeInfo.getName());
        refreshLayout = mRootView.findViewById(R.id.refreshLayout);
        recyclerView = (RecyclerView) mRootView.findViewById(R.id.rv);
        //LayoutManager用于指定RecyclerView的布局方式。LinearLayoutManager指的是线性布局。
        //LinearLayoutManager layoutManager = new LinearLayoutManager(this);
        layoutManager = new GridLayoutManager(mRootView.getContext(), 1);
        recyclerView.setLayoutManager(layoutManager);
    }


    public int page = 1;

    @Override
    protected void initData() {

        if (typeInfo.getName().equals("推荐")) {
            String data = "{\"bundle_id\":\"com.doecn.blmv\",\"token\":\"3b7a439549a63153594b5a14724400a6\",\"oauth_id\":\"b2c305bf92a9dc90af3eae369764e54a\",\"oauth_type\":\"android\",\"version\":\"3.1.5\",\"tabId\":\"0\",\"new_player\":\"fx\",\"page\":\"" + page + "\"}";

            getData(typeInfo.getApi(), data, true);

//            adapter = new MoviesAdapter(mRootView.getContext(),fragment.tuiJianList);
//            System.out.println("@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@");
//            System.out.println(typeInfo.getApi());
//            System.out.println(tuiJianList.size());
//            System.out.println("@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@");
//            recyclerView.setAdapter(adapter);


//            //上滑加载更多
//            recyclerView.addOnScrollListener(new RecyclerView.OnScrollListener() {
//                @Override
//                public void onScrollStateChanged(RecyclerView recyclerView, int newState) {
//                    //方法2
//                    GridLayoutManager gm = (GridLayoutManager) recyclerView.getLayoutManager();
//                    int lastItem = gm.findLastVisibleItemPosition();
//                    System.out.println("@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@ lastItem:" + lastItem);
//                    System.out.println("@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@ newState:" + newState);
//                    System.out.println("@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@ adapter.getItemCount():" + adapter.getItemCount());
//                    System.out.println("@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@ RecyclerView.SCROLL_STATE_IDLE:" + RecyclerView.SCROLL_STATE_IDLE);
//                    if (newState == RecyclerView.SCROLL_STATE_IDLE && adapter.getItemCount() == lastItem+1) {
//
//                        page++;
//                        System.out.println("@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@ 加载更多：" + page);
//                        /**
//                         * 加载数据
//                         */
////                        long currentTimeMillis = System.currentTimeMillis();
////                        String datajia = DataJiaJieMi.m15641b("ljhlksslgkjfhlksuo8472rju6p2od03", data);
////                        String sign = MD5Util.m15777a(DataJiaJieMi.m15636a("data=" + datajia + "&timestamp=" + currentTimeMillis + "kihfks3kjdhfksjh3kdjfs745dkslfh4"));
////                        String UserAgentIPhone = "Mozilla/5.0 (iPhone; U; CPU iPhone OS 4_3_3 like Mac OS X; en-us) AppleWebKit/533.17.9 (KHTML, like Gecko) Version/5.0.2 Mobile/8J2 Safari/6533.18.5";
////                        String UserAgentHUAWEI = "Mozilla/5.0 (Linux; U; Android 8.0.0; zh-CN; HUAWEI NXT-TL00 Build/HUAWEINXT-TL00) AppleWebKit/537.36 (KHTML, like Gecko) Version/4.0 Chrome/57.0.2987.108 UCBrowser/12.1.4.994 Mobile Safari/537.36";
////                        OkHttpUtils.post().url(ApiConfig.URl + url).addHeader("Accept-Language", "zh-CN,zh;q=0.8").addHeader("User-Agent", UserAgentHUAWEI)
////                                .addParams("timestamp", String.valueOf(currentTimeMillis))
////                                .addParams("data", datajia)
////                                .addParams("sign", sign)
////                                .build()//
////                                .execute(new MyStringCallbackR());
//
//
////                        adapter.notifyItemInserted(adapter.getItemCount());
//                    }
//                    //#####################################################################################
//                }
//            });

            initRefreshLayout(data);
        }else{
            String data="{\"bundle_id\":\"com.doecn.blmv\",\"token\":\"3b7a439549a63153594b5a14724400a6\",\"oauth_id\":\"b2c305bf92a9dc90af3eae369764e54a\",\"oauth_type\":\"android\",\"version\":\"3.1.5\",\"tabId\":\"0\",\"new_player\":\"fx\",\"page\":\"1\"}";
            initRefreshLayout(data);
        }


    }

    //上拉加载//下拉刷新
    private void initRefreshLayout(String data){


        //下拉刷新
        refreshLayout.setRefreshHeader(new ClassicsHeader(getActivity()));
        //上拉加载
        refreshLayout.setRefreshFooter(new ClassicsFooter(getActivity()));
        //为下来刷新添加事件
        refreshLayout.setOnRefreshListener(new OnRefreshListener() {
            @Override
            public void onRefresh(RefreshLayout refreshlayout) {
//                initData();
                if(!datas.isEmpty()){
                    page=1;
                    getData(typeInfo.getApi(), data, false);
                }
                refreshlayout.finishRefresh(2000/*,false*/);//传入false表示刷新失败
            }
        });
        //为上拉下载添加事件
        refreshLayout.setOnLoadMoreListener(new OnLoadMoreListener() {
            @Override
            public void onLoadMore(RefreshLayout refreshlayout) {
                getData(typeInfo.getApi(), data, false);
                showToast("第" + page + "页");
//                    initData1();
                page++;
                refreshlayout.finishLoadMore(2000/*,false*/);//传入false表示加载失败
            }
        });
//————————————————
//            版权声明：本文为CSDN博主「奔跑中的小猿」的原创文章，遵循CC 4.0 BY-SA版权协议，转载请附上原文出处链接及本声明。
//            原文链接：https://blog.csdn.net/weixin_42230348/article/details/103069707
    }

//    //为每一次刷新添加数据
//    private void initData1() {
//        data = new ArrayList<>();
//        for (int i = 0; i < 5; i++) {
//            Entity entity = new Entity("index" + i);
//            data.add(entity);
//        }
//
//        adapter.addData(data);
//    }
//————————————————
//    版权声明：本文为CSDN博主「奔跑中的小猿」的原创文章，遵循CC 4.0 BY-SA版权协议，转载请附上原文出处链接及本声明。
//    原文链接：https://blog.csdn.net/weixin_42230348/article/details/103069707


    private boolean isFirst;

    public void getData(String url, String data, boolean isFirstLoding) {

        isFirst = isFirstLoding;
        /**
         * 加载数据
         */
        long currentTimeMillis = System.currentTimeMillis();
        String datajia = DataJiaJieMi.m15641b("ljhlksslgkjfhlksuo8472rju6p2od03", data);
        String sign = MD5Util.m15777a(DataJiaJieMi.m15636a("data=" + datajia + "&timestamp=" + currentTimeMillis + "kihfks3kjdhfksjh3kdjfs745dkslfh4"));
        String UserAgentIPhone = "Mozilla/5.0 (iPhone; U; CPU iPhone OS 4_3_3 like Mac OS X; en-us) AppleWebKit/533.17.9 (KHTML, like Gecko) Version/5.0.2 Mobile/8J2 Safari/6533.18.5";
        String UserAgentHUAWEI = "Mozilla/5.0 (Linux; U; Android 8.0.0; zh-CN; HUAWEI NXT-TL00 Build/HUAWEINXT-TL00) AppleWebKit/537.36 (KHTML, like Gecko) Version/4.0 Chrome/57.0.2987.108 UCBrowser/12.1.4.994 Mobile Safari/537.36";
        OkHttpUtils.post().url(ApiConfig.URl + url).addHeader("Accept-Language", "zh-CN,zh;q=0.8").addHeader("User-Agent", UserAgentHUAWEI)
                .addParams("timestamp", String.valueOf(currentTimeMillis))
                .addParams("data", datajia)
                .addParams("sign", sign)
                .build()//
                .execute(new MyStringCallback());


    }


    /**
     * okhttp回调
     */
    public class MyStringCallback extends StringCallback {


        public void onBefore(Request request, int id) {
            //setTitle("loading...");

        }

        public void onAfter(int id) {
            //setTitle("OkHttpDemo");
        }

        public void onError(Call call, Exception e, int id) {
            e.printStackTrace();
            Log.e("onError:", e.getMessage());
            showToast("加载失败");
        }


        public void onResponse(String response, int id) {
            response = response.substring(response.indexOf("data\":\"") + 7, response.lastIndexOf("\",\"sign"));
            //数据解密
            String data = DataJiaJieMi.m15637a("ljhlksslgkjfhlksuo8472rju6p2od03", response);
            datas = data;

            //                        Json格式化
            JsonParser jsonParsers = new JsonParser();
            JsonObject jsonOb = jsonParsers.parse(data).getAsJsonObject();
            Gson gson = new GsonBuilder().setPrettyPrinting().create();
            Log.e("返回数据：",gson.toJson(jsonOb));



            List<FilmInfo> list = new ArrayList<>();
            try {
                JSONObject jsonObject = new JSONObject(data);
                String student = jsonObject.optString("data", null);
                JSONObject jsonObjects = new JSONObject(student);
                String name = jsonObjects.optString("list", null);
                JSONArray item = new JSONArray(name);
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
                handler.sendMessage(message);
            } else {
                Message message = new Message();
                message.what = 2;
                message.obj = list;
                handler.sendMessage(message);
            }

//            adapter = new MoviesAdapter(mRootView.getContext(), fragment.tuiJianList);
//            recyclerView.setAdapter(adapter);
        }


        public void inProgress(float progress, long total, int id) {
            Log.e("s", "inProgress:" + progress);

        }

        public void onError(Request request, Exception e) {
            e.printStackTrace();
            //tv.setText("onError:" + e.getMessage());
        }


    }


    Handler handler = new Handler() {
        @SuppressLint("HandlerLeak")
        @Override
        public void handleMessage(@NonNull Message msg) {
            super.handleMessage(msg);
            if (msg.what == 1) {
                tuiJianList = (List<FilmInfo>) msg.obj;
                adapter = new MoviesAdapter(mRootView.getContext(), fragment.tuiJianList);
                recyclerView.setAdapter(adapter);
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
            }


        }
    };


    /**
     * okhttp回调
     */
    public class MyStringCallbackR extends StringCallback {


        public void onBefore(Request request, int id) {
            //setTitle("loading...");
        }

        public void onAfter(int id) {
            //setTitle("OkHttpDemo");
        }

        public void onError(Call call, Exception e, int id) {
            e.printStackTrace();
            Log.e("onError:", e.getMessage());
        }


        public void onResponse(String response, int id) {
            response = response.substring(response.indexOf("data\":\"") + 7, response.lastIndexOf("\",\"sign"));
            //数据解密
            String data = DataJiaJieMi.m15637a("ljhlksslgkjfhlksuo8472rju6p2od03", response);
            try {
                JSONObject jsonObject = new JSONObject(data);
                String student = jsonObject.optString("data", null);
                JSONObject jsonObjects = new JSONObject(student);
                String name = jsonObjects.optString("list", null);
                JSONArray item = new JSONArray(name);
                for (int i = 0; i < item.length(); i++) {
                    // JSON数组里面的具体-JSON对象
                    JSONObject items = item.getJSONObject(i);
                    //String itemss = items.optString("item", null);
                    //JSONArray  image = new JSONArray (itemss);
                    String title = items.optString("title", null);
                    String play_url = items.optString("play_url", null);
                    String tags_list = items.optString("tags_list", null);
                    String cover_thumb_url = items.optString("cover_thumb_url", null);
                    String duration_str = items.optString("duration_str", null);
                    String created_str = items.optString("created_str", null);
                    String user = items.optString("user", null);
                    JSONObject users = new JSONObject(user);
                    String nickname = users.optString("nickname", null);
                    String avatar_url = users.optString("avatar_url", null);
                    FilmInfo film = new FilmInfo();
                    film.setAvatar_url(avatar_url);
                    film.setCreated_str(created_str);
                    film.setTitle(title);
                    film.setNickname(nickname);
                    film.setPlay_url(play_url);
                    film.setTags_list(tags_list);
                    film.setCover_thumb_url(cover_thumb_url);
                    film.setDuration_str(duration_str);
                    tuiJianList.add(film);
                }


            } catch (JSONException e) {
                e.printStackTrace();
            }


        }


        public void inProgress(float progress, long total, int id) {
            Log.e("s", "inProgress:" + progress);

        }

        public void onError(Request request, Exception e) {
            e.printStackTrace();
            //tv.setText("onError:" + e.getMessage());
        }


    }


}