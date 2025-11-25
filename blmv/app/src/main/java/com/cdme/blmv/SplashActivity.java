package com.cdme.blmv;

import static java.lang.Thread.sleep;
import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.WindowManager;

import com.cdme.blmv.Userbin.FilmInfo;
import com.cdme.blmv.jiami.DataJiaJieMi;
import com.cdme.blmv.jiami.MD5Util;
import com.zhy.http.okhttp.OkHttpUtils;
import com.zhy.http.okhttp.callback.StringCallback;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import okhttp3.Call;
import okhttp3.Request;

public class SplashActivity extends AppCompatActivity  {
    String url="http://api.myb6api.com:8080/api.php/api/mvnew/home";
    String data="{\"bundle_id\":\"com.doecn.blmv\",\"token\":\"3b7a439549a63153594b5a14724400a6\",\"oauth_id\":\"b2c305bf92a9dc90af3eae369764e54a\",\"oauth_type\":\"android\",\"version\":\"3.1.5\",\"new_player\":\"fx\"}";
    String datas="{\"token\":\"3b7a439549a63153594b5a14724400a6\",\"oauth_id\":\"b2c305bf92a9dc90af3eae369764e54a\",\"oauth_type\":\"android\",\"version\":\"3.1.5\",\"new_player\":\"fx\"}";
    List<FilmInfo> list=new ArrayList<>();
    /**
     * SplashActivity实现全屏：  https://www.jianshu.com/p/6b442e2e3229
     * @param savedInstanceState
     */
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        //supportRequestWindowFeature(Window.FEATURE_NO_TITLE);
        getWindow().setFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN,
                WindowManager.LayoutParams.FLAG_FULLSCREEN);
        getSupportActionBar().hide();
        setContentView(R.layout.activity_splash);

        /**
         * 加载数据
         */
        long currentTimeMillis = System.currentTimeMillis();
        String datajia =DataJiaJieMi.m15641b("ljhlksslgkjfhlksuo8472rju6p2od03", data);
        String sign =  MD5Util.m15777a(DataJiaJieMi.m15636a("data=" + datajia + "&timestamp=" + currentTimeMillis + "kihfks3kjdhfksjh3kdjfs745dkslfh4"));
//        String datadata="74BE4E705C1A059BEC92B06E6A47D2E6C5DB7B6112B254142564FB4C8106308D6E3AB851A4E61B90E03E23A1255C3EB154FBC1238C72F19A486ED5C6AD87072D21B081B8E09C42C62C5060210E8C43DE0B3CEAF91A3F2F71B62EE69147BB063DA6E6A00770AA21E0468922E7070A48B37090C80538497B177F052FC1CEC6CD52D004B2AF6A2C8855D1CAFD69BAF2319E376E3F6ECCD75929E2454888C022A965E0E106CFA0";
            System.out.println("@@@@@@@@@@@@@@@@@@@@@@@@@@@"+sign);
//        String timestamp="1640760334171";
//        String signsign="22eafb64e27da4108abc0dcbb0686057";

//        String signGU =  MD5Util.m15777a(DataJiaJieMi.m15636a("data=" + datajia + "&timestamp=" + sign + "kihfks3kjdhfksjh3kdjfs745dkslfh4"));

        String UserAgentIPhone="Mozilla/5.0 (iPhone; U; CPU iPhone OS 4_3_3 like Mac OS X; en-us) AppleWebKit/533.17.9 (KHTML, like Gecko) Version/5.0.2 Mobile/8J2 Safari/6533.18.5";
        String UserAgentHUAWEI="Mozilla/5.0 (Linux; U; Android 8.0.0; zh-CN; HUAWEI NXT-TL00 Build/HUAWEINXT-TL00) AppleWebKit/537.36 (KHTML, like Gecko) Version/4.0 Chrome/57.0.2987.108 UCBrowser/12.1.4.994 Mobile Safari/537.36";
        OkHttpUtils.post().url(url).addHeader("Accept-Language","zh-CN,zh;q=0.8").addHeader("User-Agent",UserAgentHUAWEI)
                .addParams("timestamp", String.valueOf(currentTimeMillis))
                .addParams("data", datajia)
                .addParams("sign", sign)
                .build()//
                .execute(new MyStringCallback());



        /**
         * 等待跳转
         */
        new Thread(new Runnable() {
            @Override
            public void run() {
                try {
                    sleep(5000);//使程序休眠5秒
                    Intent intent =new Intent(getApplicationContext(),BlmvMainActivity.class);//启动菠萝页面
                    intent.putExtra("list", (Serializable)list);//把获取的数据解析传过去
                    intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                    startActivity(intent);
                    finish();//关闭当前活动
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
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
            Log.e("onError:",e.getMessage());
            //editText.setText("onError:" + e.getMessage());
        }


        public void onResponse(String response, int id) {
            //String d="\",\"sign";
            //Log.e("111111111111111111",response);
            response=response.substring(response.indexOf("data\":\"")+7,response.lastIndexOf("\",\"sign"));
            //数据解密
            String data=DataJiaJieMi.m15637a("ljhlksslgkjfhlksuo8472rju6p2od03",response);
            //Log.e("111111111111111111222",response);
            //Log.e("111111111111111111333",DataJiaJieMi.b("ljhlksslgkjfhlksuo8472rju6p2od03",response));
            // editText.setText(response);
            //解析数据
            try {
                JSONObject jsonObject= new JSONObject(data);
                String student = jsonObject.optString("data", null);
                JSONObject jsonObjects = new JSONObject(student);
                String name = jsonObjects.optString("body", null);
                JSONArray item = new JSONArray (name);
                for (int i = 0; i < item.length(); i++) {
                    // JSON数组里面的具体-JSON对象
                    JSONObject   items = item.getJSONObject (i);
                    String itemss = items.optString("item", null);
                    JSONArray  image = new JSONArray (itemss);
                    for (int k = 0; k < image.length(); k++){
                        JSONObject   itemsss = image.getJSONObject(k);
                        String title = itemsss.optString("title", null);
                        String play_url = itemsss.optString("play_url", null);
                        String tags_list = itemsss.optString("tags_list", null);
                        String cover_thumb_url = itemsss.optString("cover_thumb_url", null);
                        String duration_str = itemsss.optString("duration_str", null);
                        String created_str = itemsss.optString("created_str", null);
                        String user = itemsss.optString("user", null);
                        JSONObject users= new JSONObject(user);
                        String nickname = users.optString("nickname", null);
                        String avatar_url = users.optString("avatar_url", null);
                        FilmInfo film=new FilmInfo();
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