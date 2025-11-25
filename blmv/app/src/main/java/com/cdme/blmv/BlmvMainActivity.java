package com.cdme.blmv;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.os.Environment;

import android.os.Handler;
import android.os.Message;
import android.util.Log;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Toast;


import com.cdme.blmv.Userbin.FilmInfo;
import com.cdme.blmv.jiami.DataJiaJieMi;
import com.cdme.blmv.jiami.MD5Util;
import com.cdme.blmv.jiami.imageJiaJieMi;
import com.zhy.http.okhttp.OkHttpUtils;
import com.zhy.http.okhttp.callback.StringCallback;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.List;

import okhttp3.Call;
import okhttp3.Request;

public class BlmvMainActivity extends AppCompatActivity {
    static String path = Environment.getExternalStorageDirectory() + "/.cacheboluo/";
    List<FilmInfo> list = new ArrayList<>();
    Bitmap bitmap;
    LinearLayout l;
    ImageView imageView;
    String pic;
    String url = "http://api.myb6api.com:8080/api.php/api/mvnew/home";
    int page = 1;
    String data = "{\"bundle_id\":\"com.doecn.blmv\",\"token\":\"3b7a439549a63153594b5a14724400a6\",\"oauth_id\":\"b2c305bf92a9dc90af3eae369764e54a\",\"oauth_type\":\"android\",\"version\":\"3.1.5\",\"tabId\":\"0\",\"new_player\":\"fx\",\"page\":\"" + page + "\"}";
    MoviesAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_blmv_main);

        list = (List<FilmInfo>) getIntent().getSerializableExtra("list");
        for (FilmInfo f : list) {
            System.out.println("%$%$%$%$%$%$" + f);
        }


        //Button button = findViewById(R.id.button3);
        imageView = findViewById(R.id.imageView);

        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.rv);
        //LayoutManager用于指定RecyclerView的布局方式。LinearLayoutManager指的是线性布局。
        //LinearLayoutManager layoutManager = new LinearLayoutManager(this);
        GridLayoutManager layoutManager = new GridLayoutManager(this, 1);
        recyclerView.setLayoutManager(layoutManager);
        adapter = new MoviesAdapter(this, list);
        recyclerView.setAdapter(adapter);

        long currentTimeMillis = System.currentTimeMillis();
        String datajia = DataJiaJieMi.m15641b("ljhlksslgkjfhlksuo8472rju6p2od03", data);
        String sign = MD5Util.m15777a(DataJiaJieMi.m15636a("data=" + datajia + "&timestamp=" + currentTimeMillis + "kihfks3kjdhfksjh3kdjfs745dkslfh4"));

        String UserAgentIPhone = "Mozilla/5.0 (iPhone; U; CPU iPhone OS 4_3_3 like Mac OS X; en-us) AppleWebKit/533.17.9 (KHTML, like Gecko) Version/5.0.2 Mobile/8J2 Safari/6533.18.5";
        String UserAgentHUAWEI = "Mozilla/5.0 (Linux; U; Android 8.0.0; zh-CN; HUAWEI NXT-TL00 Build/HUAWEINXT-TL00) AppleWebKit/537.36 (KHTML, like Gecko) Version/4.0 Chrome/57.0.2987.108 UCBrowser/12.1.4.994 Mobile Safari/537.36";
        OkHttpUtils.post().url(url).addHeader("Accept-Language", "zh-CN,zh;q=0.8").addHeader("User-Agent", UserAgentHUAWEI)
                .addParams("timestamp", String.valueOf(currentTimeMillis))
                .addParams("data", datajia)
                .addParams("sign", sign)
                .build()//
                .execute(new MyStringCallback());




        //上滑加载更多
        recyclerView.addOnScrollListener(new RecyclerView.OnScrollListener() {
            @Override
            public void onScrollStateChanged(RecyclerView recyclerView, int newState) {


                //#####################################################################################
                //方法1
//                GridLayoutManager lm = (GridLayoutManager) recyclerView.getLayoutManager();
//                int totalItemCount = recyclerView.getAdapter().getItemCount();
//                int lastVisibleItemPosition = lm.findLastVisibleItemPosition();
//                int visibleItemCount = recyclerView.getChildCount();
//                if (newState == RecyclerView.SCROLL_STATE_IDLE
//                        && lastVisibleItemPosition == totalItemCount - 1
//                        && visibleItemCount > 0) {
//                    //加载更多
//                    initFruits();
//                    //adapter.notifyDataSetChanged();
//                    adapter.notifyItemInserted(adapter.getItemCount());
//                }

                //#####################################################################################

                //方法2
                //GridLayoutManager gm = (GridLayoutManager) recyclerView.getLayoutManager();
                int lastItem = layoutManager.findLastVisibleItemPosition();
                if (newState == RecyclerView.SCROLL_STATE_IDLE && adapter.getItemCount() > lastItem) {
                    //initFruits();
                    //adapter.notifyItemInserted(adapter.getItemCount());

                    page++;
                    long currentTimeMillis = System.currentTimeMillis();
                    String datajia = DataJiaJieMi.m15641b("ljhlksslgkjfhlksuo8472rju6p2od03", data);
                    String sign = MD5Util.m15777a(DataJiaJieMi.m15636a("data=" + datajia + "&timestamp=" + currentTimeMillis + "kihfks3kjdhfksjh3kdjfs745dkslfh4"));

                    String UserAgentIPhone = "Mozilla/5.0 (iPhone; U; CPU iPhone OS 4_3_3 like Mac OS X; en-us) AppleWebKit/533.17.9 (KHTML, like Gecko) Version/5.0.2 Mobile/8J2 Safari/6533.18.5";
                    String UserAgentHUAWEI = "Mozilla/5.0 (Linux; U; Android 8.0.0; zh-CN; HUAWEI NXT-TL00 Build/HUAWEINXT-TL00) AppleWebKit/537.36 (KHTML, like Gecko) Version/4.0 Chrome/57.0.2987.108 UCBrowser/12.1.4.994 Mobile Safari/537.36";
                    OkHttpUtils.post().url(url).addHeader("Accept-Language", "zh-CN,zh;q=0.8").addHeader("User-Agent", UserAgentHUAWEI)
                            .addParams("timestamp", String.valueOf(currentTimeMillis))
                            .addParams("data", datajia)
                            .addParams("sign", sign)
                            .build()//
                            .execute(new MyStringCallback());


                }
                //#####################################################################################
            }
        });


    }


    public Bitmap loadImages(String pic) throws Exception {
        loadImage(pic);
        return bitmap;
    }

    byte[] bytes;

    public byte[] getImages(String pic) throws Exception {
        loadImage(pic);
        return bytes;
    }

    public void loadImage(String pic) {
//        byte []   bytes = imageJiaJieMi.GetData.getImage(pic);
//        return BitmapFactory.decodeByteArray(bytes, 0, bytes.length);
//        final ExecutorService threadPoolExecutorPic = Executors.newCachedThreadPool();
//        threadPoolExecutorPic.execute();
//        threadPoolExecutorPic.shutdown();
        new Thread(new Runnable() {
            @Override
            public void run() {

                try {
                    bytes = imageJiaJieMi.GetData.getImage(pic);
                    byte[] bytes = imageJiaJieMi.GetData.getImage(pic);
                    bitmap = BitmapFactory.decodeByteArray(bytes, 0, bytes.length);
                    ;
                } catch (Exception e) {
                    e.printStackTrace();
                }

//                                imageView.setImageBitmap(bitmap);
                //handler.sendEmptyMessage(0x002);
            }
        }).start();
    }


    /**
     * okhttp回调
     */
    public class MyStringCallback extends StringCallback {

        public void onBefore(Request request, int id) {
            setTitle("loading...");
        }

        public void onAfter(int id) {
            setTitle("OkHttpDemo");
        }

        public void onError(Call call, Exception e, int id) {
            e.printStackTrace();
            Log.e("onError:", e.getMessage());
            //editText.setText("onError:" + e.getMessage());
        }


        public void onResponse(String response, int id) {
            //String d="\",\"sign";
            //Log.e("111111111111111111",response);
            response = response.substring(response.indexOf("data\":\"") + 7, response.lastIndexOf("\",\"sign"));
            //数据解密
            String data = DataJiaJieMi.m15637a("ljhlksslgkjfhlksuo8472rju6p2od03", response);
            //Log.e("111111111111111111222",response);
            //Log.e("111111111111111111333",DataJiaJieMi.b("ljhlksslgkjfhlksuo8472rju6p2od03",response));
            // editText.setText(response);
            //解析数据
            try {
                JSONObject jsonObject = new JSONObject(data);
                String student = jsonObject.optString("data", null);
                JSONObject jsonObjects = new JSONObject(student);
                String name = jsonObjects.optString("body", null);
                JSONArray item = new JSONArray(name);
                for (int i = 0; i < item.length(); i++) {
                    // JSON数组里面的具体-JSON对象
                    JSONObject items = item.getJSONObject(i);
                    String itemss = items.optString("item", null);
                    JSONArray image = new JSONArray(itemss);
                    for (int k = 0; k < image.length(); k++) {
                        JSONObject itemsss = image.getJSONObject(k);
                        String title = itemsss.optString("title", null);
                        String play_url = itemsss.optString("play_url", null);
                        String tags_list = itemsss.optString("tags_list", null);
                        String cover_thumb_url = itemsss.optString("cover_thumb_url", null);
                        String duration_str = itemsss.optString("duration_str", null);
                        String created_str = itemsss.optString("created_str", null);
                        String user = itemsss.optString("user", null);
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
                        list.add(film);
                    }
                }

                Message message = new Message();
                message.what = 356;
                message.obj = "";
                handler.sendMessage(message);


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


    Handler handler = new Handler() {
        @Override
        public void handleMessage(Message msg) {
            super.handleMessage(msg);
            if (msg.what == 356) {
                adapter.notifyItemInserted(adapter.getItemCount());
                runOnUiThread(new Runnable() {
                    @Override
                    public void run() {
                        Toast.makeText(BlmvMainActivity.this, "第"+page+"页", Toast.LENGTH_SHORT).show();
                    }
                });
            }
        }
    };


}