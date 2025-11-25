package com.example.fengli;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.webkit.WebSettings;
import android.widget.Button;
import android.widget.EditText;

import com.zhy.http.okhttp.OkHttpUtils;
import com.zhy.http.okhttp.callback.StringCallback;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import bin.FilmInfo;
import jiami.DataJiaJieMi;

import jiami.MD5Util;
import okhttp3.Call;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okio.Okio;

public class MainActivity extends AppCompatActivity {
    String url="http://api.myb6api.com:8080/api.php/api/mvnew/home";
    String data="{\"bundle_id\":\"com.doecn.blmv\",\"token\":\"3b7a439549a63153594b5a14724400a6\",\"oauth_id\":\"b2c305bf92a9dc90af3eae369764e54a\",\"oauth_type\":\"android\",\"version\":\"3.1.5\",\"new_player\":\"fx\"}";
    String datas="{\"token\":\"3b7a439549a63153594b5a14724400a6\",\"oauth_id\":\"b2c305bf92a9dc90af3eae369764e54a\",\"oauth_type\":\"android\",\"version\":\"3.1.5\",\"new_player\":\"fx\"}";
    EditText editText;
    EditText editText2;
    List<FilmInfo> list=new ArrayList<>();
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Button button= findViewById(R.id.button);
        Button button2= findViewById(R.id.button2);
        Button button4= findViewById(R.id.button4);
        Button downLoadPag= findViewById(R.id.downLoadPag);

        editText = findViewById(R.id.editTextTextMultiLine);
        editText2 = findViewById(R.id.editTextTextMultiLine2);

        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                long currentTimeMillis = System.currentTimeMillis();
                String datajia =DataJiaJieMi.m15641b("ljhlksslgkjfhlksuo8472rju6p2od03", data);
                String sign =  MD5Util.m15777a(DataJiaJieMi.m15636a("data=" + datajia + "&timestamp=" + currentTimeMillis + "kihfks3kjdhfksjh3kdjfs745dkslfh4"));
                String datadata="74BE4E705C1A059BEC92B06E6A47D2E6C5DB7B6112B254142564FB4C8106308D6E3AB851A4E61B90E03E23A1255C3EB154FBC1238C72F19A486ED5C6AD87072D21B081B8E09C42C62C5060210E8C43DE0B3CEAF91A3F2F71B62EE69147BB063DA6E6A00770AA21E0468922E7070A48B37090C80538497B177F052FC1CEC6CD52D004B2AF6A2C8855D1CAFD69BAF2319E376E3F6ECCD75929E2454888C022A965E0E106CFA0";
                editText.setText(DataJiaJieMi.m15637a("ljhlksslgkjfhlksuo8472rju6p2od03", datadata));
                String timestamp="1640760334171";
                String signsign="22eafb64e27da4108abc0dcbb0686057";

                String signGU =  MD5Util.m15777a(DataJiaJieMi.m15636a("data=" + datadata + "&timestamp=" + timestamp + "kihfks3kjdhfksjh3kdjfs745dkslfh4"));

                Log.e("sign",sign);
                Log.e("sign",signsign);
                Log.e("signGU",signGU);
                Log.e("timestamp", String.valueOf(currentTimeMillis));
                Log.e("timestamp",timestamp);
                String UserAgentIPhone="Mozilla/5.0 (iPhone; U; CPU iPhone OS 4_3_3 like Mac OS X; en-us) AppleWebKit/533.17.9 (KHTML, like Gecko) Version/5.0.2 Mobile/8J2 Safari/6533.18.5";
                String UserAgentHUAWEI="Mozilla/5.0 (Linux; U; Android 8.0.0; zh-CN; HUAWEI NXT-TL00 Build/HUAWEINXT-TL00) AppleWebKit/537.36 (KHTML, like Gecko) Version/4.0 Chrome/57.0.2987.108 UCBrowser/12.1.4.994 Mobile Safari/537.36";
                OkHttpUtils.post().url(url).addHeader("Accept-Language","zh-CN,zh;q=0.8").addHeader("User-Agent",UserAgentHUAWEI)
                        .addParams("timestamp", String.valueOf(currentTimeMillis))
                        .addParams("data", datajia)
                        .addParams("sign", sign)
                        .build()//
                        .execute(new MyStringCallback());
            }
        });

        button4.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                long currentTimeMillis = System.currentTimeMillis();
                String urls=editText.getText().toString();
                if(urls.equals("http://api.myb6api.com:8080/api.php")){
                    data="";
                }else if(urls.equals("http://api.myb6api.com:8080/api.php/api/home/getConfig")){
                    data="{\"bundle_id\":\"com.doecn.blmv\",\"token\":\"3b7a439549a63153594b5a14724400a6\",\"oauth_id\":\"b2c305bf92a9dc90af3eae369764e54a\",\"oauth_type\":\"android\",\"version\":\"3.1.5\",\"new_player\":\"fx\"}";
                }else if(urls.equals("http://api.myb6api.com:8080/api.php/api/users/getBaseInfo")){
                    data="{\"bundle_id\":\"com.doecn.blmv\",\"token\":\"3b7a439549a63153594b5a14724400a6\",\"oauth_id\":\"b2c305bf92a9dc90af3eae369764e54a\",\"oauth_type\":\"android\",\"version\":\"3.1.5\",\"new_player\":\"fx\"}";
                }else if(urls.equals("http://api.myb6api.com:8080/api.php/api/mv/watching")){
                    data="{\"id_log\":\"74970\",\"bundle_id\":\"com.doecn.blmv\",\"token\":\"3b7a439549a63153594b5a14724400a6\",\"oauth_id\":\"b2c305bf92a9dc90af3eae369764e54a\",\"oauth_type\":\"android\",\"version\":\"3.1.5\",\"log\":\"{\\\"74970\\\":1}\",\"timestamp\":\"1643126400\",\"new_player\":\"fx\"}";
                }else if(urls.equals("http://api.myb6api.com:8080/api.php/api/tab/index")){
                    data="{\"bundle_id\":\"com.doecn.blmv\",\"token\":\"3b7a439549a63153594b5a14724400a6\",\"oauth_id\":\"b2c305bf92a9dc90af3eae369764e54a\",\"oauth_type\":\"android\",\"version\":\"3.1.5\",\"new_player\":\"fx\"}";
                }else if(urls.equals("http://api.myb6api.com:8080/api.php/api/mvnew/home")){
                    data="{\"bundle_id\":\"com.doecn.blmv\",\"token\":\"3b7a439549a63153594b5a14724400a6\",\"oauth_id\":\"b2c305bf92a9dc90af3eae369764e54a\",\"oauth_type\":\"android\",\"version\":\"3.1.5\",\"new_player\":\"fx\"}";
                }else if(urls.equals("http://api.myb6api.com:8080/api.php/api/mvnew/listOfFollow")){
                    data="{\"bundle_id\":\"com.doecn.blmv\",\"token\":\"3b7a439549a63153594b5a14724400a6\",\"oauth_id\":\"b2c305bf92a9dc90af3eae369764e54a\",\"oauth_type\":\"android\",\"version\":\"3.1.5\",\"tabId\":\"0\",\"new_player\":\"fx\",\"page\":\"1\"}";
                }else if(urls.equals("http://api.myb6api.com:8080/api.php/api/mvnew/listOfFeature")){
                    data="{\"bundle_id\":\"com.doecn.blmv\",\"token\":\"3b7a439549a63153594b5a14724400a6\",\"oauth_id\":\"b2c305bf92a9dc90af3eae369764e54a\",\"oauth_type\":\"android\",\"version\":\"3.1.5\",\"tabId\":\"0\",\"new_player\":\"fx\",\"page\":\"1\"}";
                }
                String datajia =DataJiaJieMi.m15641b("ljhlksslgkjfhlksuo8472rju6p2od03", data);
                String sign =  MD5Util.m15777a(DataJiaJieMi.m15636a("data=" + datajia + "&timestamp=" + currentTimeMillis + "kihfks3kjdhfksjh3kdjfs745dkslfh4"));
                //editText.setText(DataJiaJieMi.b("ljhlksslgkjfhlksuo8472rju6p2od03", datadata));

                String UserAgentIPhone="Mozilla/5.0 (iPhone; U; CPU iPhone OS 4_3_3 like Mac OS X; en-us) AppleWebKit/533.17.9 (KHTML, like Gecko) Version/5.0.2 Mobile/8J2 Safari/6533.18.5";
                String UserAgentHUAWEI="Mozilla/5.0 (Linux; U; Android 8.0.0; zh-CN; HUAWEI NXT-TL00 Build/HUAWEINXT-TL00) AppleWebKit/537.36 (KHTML, like Gecko) Version/4.0 Chrome/57.0.2987.108 UCBrowser/12.1.4.994 Mobile Safari/537.36";

                OkHttpUtils.post().url(urls).addHeader("Accept-Language","zh-CN,zh;q=0.8").addHeader("User-Agent",UserAgentHUAWEI)
                        .addParams("timestamp", String.valueOf(currentTimeMillis))
                        .addParams("data", datajia)
                        .addParams("sign", sign)
                        .build()//
                        .execute(new MyCallback());

            }
        });



        button2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                Intent  intent  = new Intent(MainActivity.this, HomeActivity.class);
                //intent.putExtra("list",list);
                intent.putExtra("list", (Serializable)list);
                intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                startActivity(intent);
            }
        });



        downLoadPag.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                Intent  intent  = new Intent(MainActivity.this, DownLoadActivity.class);
                startActivity(intent);
            }
        });


    }





    public class MyStringCallback extends StringCallback {

        public void onBefore(Request request, int id) {
            setTitle("loading...");
        }


        public void onAfter(int id) {
            setTitle("OkHttpDemo");
        }


        public void onError(Call call, Exception e, int id) {
            e.printStackTrace();
            Log.e("tttttttttt",e.getMessage());
            Log.e("tttttttttt", String.valueOf(id));
            Log.e("tttttttttt",call.request().toString());
            editText.setText("onError:" + e.getMessage());
        }


        public void onResponse(String response, int id) {
            //String d="\",\"sign";
            //Log.e("111111111111111111",response);
            response=response.substring(response.indexOf("data\":\"")+7,response.lastIndexOf("\",\"sign"));
            String data=DataJiaJieMi.m15637a("ljhlksslgkjfhlksuo8472rju6p2od03",response);
            //Log.e("111111111111111111222",response);
            //Log.e("111111111111111111333",DataJiaJieMi.b("ljhlksslgkjfhlksuo8472rju6p2od03",response));
            editText.setText("嗨"+response);
            // editText.setText(response);
            try {
                JSONObject jsonObject= new JSONObject(data);
                String student = jsonObject.optString("data", null);

                JSONObject jsonObjects = new JSONObject(student);
                String name = jsonObjects.optString("body", null);

                //JSONArray jsonArray = jsonObject.getJSONArray("data");
//                Log.e("111111111111111111","name:"+name);
                JSONArray  item = new JSONArray (name);
                for (int i = 0; i < item.length(); i++) {
                    // JSON数组里面的具体-JSON对象
                    JSONObject   items = item.getJSONObject (i);
                    String itemss = items.optString("item", null);
//                    Log.e("111111111111111111",":::"+i+itemss);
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
//                        Log.e("111111111111111111","user::"+user);
                        JSONObject users= new JSONObject(user);
                        String nickname = users.optString("nickname", null);
                        String avatar_url = users.optString("avatar_url", null);
//                        Log.e("111111111111111111","$$"+k+title);
//                        Log.e("111111111111111111","$$"+k+play_url);
//                        Log.e("111111111111111111","$$"+k+tags_list);
                        Log.e("111111111111111111","$$"+k+cover_thumb_url);
//                        Log.e("111111111111111111","$$"+k+duration_str);
//                        Log.e("111111111111111111","$$"+k+nickname);
//                        Log.e("111111111111111111","$$"+k+avatar_url);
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


//                String items = jsonObjects.optString("item", null);
//                Log.e("111111111111111111","items:"+items);
                //JSONArray jarray1 = jsonArray.getJSONArray("data")
//                JSONArray jsonArraydata = new JSONArray(data);
//                String da = jsonArraydata.optString("data", null);
//                JSONArray jsonArray = new JSONArray(da);
//                String student = jsonArray.optString(Integ er.parseInt("body"), null);
//                Log.e("111111111111111111","ppp"+student);
//                JSONArray jsonArrays = new JSONArray(student);
//                String students = jsonArrays.optString(Integer.parseInt("item"), null);
//                Log.e("111111111111111111", "hhh"+String.valueOf(students.length()));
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


//        public void onResponse(String response) {
//
//            //String body = response.body();
//
//            Log.e("cc", "onResponse：complete");
//            tv.setText("onResponse:" + response);
//            it.setText(response);
//            Log.e("oooooooooooooooooo", response);
//            Toast.makeText(MainActivity.this, "https", Toast.LENGTH_SHORT)
//                    .show();
//        }



    }
















    public class MyCallback extends StringCallback {

        public void onBefore(Request request, int id) {
            setTitle("loading...");
        }


        public void onAfter(int id) {
            setTitle("OkHttpDemo");
        }


        public void onError(Call call, Exception e, int id) {
            e.printStackTrace();

            editText2.setText("onError:" + e.getMessage());
        }


        public void onResponse(String response, int id) {
            response=response.substring(response.indexOf("data\":\"")+7,response.lastIndexOf("\",\"sign"));
            String data=DataJiaJieMi.m15637a("ljhlksslgkjfhlksuo8472rju6p2od03",response);
            editText2.setText("嗨"+data);

        }


        public void inProgress(float progress, long total, int id) {
            Log.e("s", "inProgress:" + progress);

        }






    }

















}