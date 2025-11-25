package com.seven.fenglizhibo;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.IOException;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.FormBody;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;

public class MainActivity extends AppCompatActivity {
    public static List<LiveInfo> filmLists = new ArrayList<>();
    String base_api_url;
    ListView listView;
    ListViewAdapter adapter;
    public TextView tvother;
    public TextView tvother2;
    public TextView tvother3;
    public TextView tvother4;
    public TextView textView3;
    public TextView textView4;
    public TextView textView5;
    public TextView textView6;
    public TextView textView7;
    public TextView textView8;
    public TextView textView9;
    public TextView textView10;
    public TextView textView11;
    public TextView textView12;
    public TextView textView13;
    public TextView textView14;
    public TextView textView15;
    public TextView textView16;
    public TextView textView17;
    public TextView textView18;
    public TextView textView19;
    public TextView textView20;
    public TextView textView21;
    public TextView textView22;
    public TextView textView23;
    public TextView textView24;
    public TextView textView25;


    public Button button;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        tvother = findViewById(R.id.tvother);
        tvother2 = findViewById(R.id.tvother2);
        tvother3 = findViewById(R.id.tvother3);
        tvother4 = findViewById(R.id.tvother4);
        textView3 = findViewById(R.id.textView3);
        textView4 = findViewById(R.id.textView4);
        textView5 = findViewById(R.id.textView5);
        textView6 = findViewById(R.id.textView6);
        textView7 = findViewById(R.id.textView7);
        textView8 = findViewById(R.id.textView8);
        textView9 = findViewById(R.id.textView9);
        textView10 = findViewById(R.id.textView10);
        textView11 = findViewById(R.id.textView11);
        textView12 = findViewById(R.id.textView12);
        textView13 = findViewById(R.id.textView13);
        textView14 = findViewById(R.id.textView14);
        textView15 = findViewById(R.id.textView15);
        textView16 = findViewById(R.id.textView16);
        textView17 = findViewById(R.id.textView17);
        textView18 = findViewById(R.id.textView18);
        textView19 = findViewById(R.id.textView19);
        textView20 = findViewById(R.id.textView20);
        textView21 = findViewById(R.id.textView21);
        textView22 = findViewById(R.id.textView22);
        textView23 = findViewById(R.id.textView23);
        textView24 = findViewById(R.id.textView24);
        textView25 = findViewById(R.id.textView25);




        button = findViewById(R.id.button);
        listView = findViewById(R.id.listView);
        adapter=new ListViewAdapter(MainActivity.this,filmLists);
        String data="UN3VzS1hDRfBInBwrDx4q+pdYw6YtWG6brN8EZuPIjzKBGIEdKlbzYnzZXkLsGDD7BhvALFnqCjzDanZjNhs+ZZeOZGcRNNneKYSsRdWrzDD24kp+XEnqB8tqbAYZpuMhxcYntPayQ5U+ghLcQTgIQ8qD7tpFSAHaRTHSo6hGRCIa6XphCPRV7vOMupCqA3magRswz+zvYfHqXiGEqaFE/woGZArzJEkX1lwyzN7B6taADO4nG1izfncKIWOjeSGeLuRT5yt+ZpnGn36z1bLaSElNFBMLQ+EufupCSONuLPaVs9BDQg7V4QyQxVu4lR5CiU/8LQzzTmsfqSmJM3k56Vx5KJBlF8EEhhRDdzjPgCtocLAz0t80nXEZ85pSj1x0eL9/3eJBDfd08fyk/H0kBDWxy6U4cq+tCUwsZzAl4IGj9sExYz5q1kkvKJXIZ9I/czOJEWa8T7d6VWxgrv0CyayDfyLZLjTXWR+9Zdi14vGKtmosKFEX7n8ukvPFQTR7lTijUvYuqmeWUcof8vL7yNtZzqT/7mwkAG5LnghXW/BG6Jw61nXXDT6++JXklzq/1ytoWPSa06NEhW9wjcYq4BzYTQmZ3vlwfxkwuf32ZfYsTvPUEUWyjJRY3UQ5f0Ofq7j1/Gg3A1vBpUNqJl14KGd9CTcwcwIpWGL7f+PPZLQT8x2+7e3Vw==";
        String key="RlXixuQGhgR2V7MNo0iul91Q4nEcT/PcN5Cs1Oq4T+ZH2PNgp81SzlQE2OVQ37Oig6wGNcSWhPnvYPpPojRvbbnR6czlGaNhr4kiS8o8zFvOjB8X94WD+N7R9b5ZUZrX9F3ONh997QUqu7dTewHSqPUlWABr02/PpIsLe9l1U0g=";
        //获取密钥

        try {
            //获取密钥
            String getKey=EncryptUtil.RSADecrypt( Api.ENCRYPT_FILE_KEY,key);
            getKey=getKey.substring(0,getKey.lastIndexOf("-")+1);
            //解密
            String datas=EncryptUtil.DESDecrypt(getKey,data);
            //                            Json格式化
            JsonParser jsonParser = new JsonParser();
            JsonObject jsonOb = jsonParser.parse(datas).getAsJsonObject();
            Gson gson = new GsonBuilder().setPrettyPrinting().create();
            String str=gson.toJson(jsonOb);
            Log.e("测试解密数据: ",str);
        } catch (Exception e) {
            e.printStackTrace();
        }


        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                adapter.notifyDataSetChanged();
//                if (Api.BaseInfo.isEmpty()) {
//                    getBaseInfo();
//                } else {
//                        if(Api.getTokenById.isEmpty()){
//                            getByAppId();
//                        }else{
//                            getToken();
//                        }
//                }
            }
        });
        getBaseInfo();
        listView.setAdapter(adapter);
    }
    private void getBaseInfo() {
        Map form = new HashMap();
        form.put("bundle_id", "com.doecn.blmv");
        form.put("token", "3b7a439549a63153594b5a14724400a6");
        form.put("oauth_id", "b2c305bf92a9dc90af3eae369764e54a");
        form.put("oauth_type", "android");
        form.put("version", "3.1.5");
        form.put("new_player", "fx");

        JSONObject jsonObject = new JSONObject(form);//转换成JSON格式
        String jsonStr = jsonObject.toString();
        System.out.println("FFFFFFFFFFFFFFFFFFFform:" + form.toString());
        System.out.println("FFFFFFFFFFFFFFFFFFFjsonStr:" + jsonStr);


        //第一步创建OKHttpClient
        OkHttpClient client = new OkHttpClient.Builder()
                .build();
        long currentTimeMillis = System.currentTimeMillis() / 1000;
        String datajia = DataJiaJieMi.m15641b("ljhlksslgkjfhlksuo8472rju6p2od03", jsonStr);
        String sign = MD5Util.m15777a(DataJiaJieMi.m15636a("data=" + datajia + "&timestamp=" + currentTimeMillis + "kihfks3kjdhfksjh3kdjfs745dkslfh4"));
        ////默认普通提交表单MediaType.parse("application/x-www-form-urlencoded")
        RequestBody requestBody = new FormBody.Builder()
                .add("timestamp", String.valueOf(currentTimeMillis))
                .add("data", datajia)
                .add("sign", sign)
                .build();


        String UserAgentHUAWEI = "Mozilla/5.0 (Linux; U; Android 8.0.0; zh-CN; HUAWEI NXT-TL00 Build/HUAWEINXT-TL00) AppleWebKit/537.36 (KHTML, like Gecko) Version/4.0 Chrome/57.0.2987.108 UCBrowser/12.1.4.994 Mobile Safari/537.36";

        //第三步创建Rquest
        Request request = new Request.Builder()
                .url("http://api.myb6api.org:8080/api.php/api/users/getBaseInfo")
//                .addHeader("Accept-Encoding", "gzip")
//                .addHeader("Accept-Language", "zh-CN,zh;q=0.8")
//                .addHeader("User-Agent", "okhttp-okgo/jeasonlzy")
                .post(requestBody)
                .build();
        //第四步创建call回调对象
        final Call call = client.newCall(request);
        //第五步发起请求
        call.enqueue(new Callback() {
            @Override
            public void onFailure(Call call, IOException e) {
                Log.e("onFailure", e.getMessage());
            }

            @Override
            public void onResponse(Call call, Response response) throws IOException {
                final String result = response.body().string();
//                final String result = new String(response.body().bytes(),"UTF-8");
                System.out.println("FFFFFFFFFFFFFFFFFFF:" + new String(result));
                System.out.println("FFFFFFFFFFFFFFFFFFF:" + result);
                //乱码
                String results = result.substring(result.indexOf("data\":\"") + 7, result.lastIndexOf("\",\"sign"));
//                //数据解密
                String data = DataJiaJieMi.m15637a("ljhlksslgkjfhlksuo8472rju6p2od03", results);
                Api.BaseInfo = result;

                //
                JsonParser jsonParser = new JsonParser();
                JsonObject jsonObjects = jsonParser.parse(data).getAsJsonObject();
                Gson gson = new GsonBuilder().setPrettyPrinting().create();
                System.out.println(gson.toJson(jsonObjects));

                runOnUiThread(new Runnable() {
                    @Override
                    public void run() {
                        //showToast(result);
                        tvother.setText("getBaseInfo:\n"+gson.toJson(jsonObjects));
                        Toast.makeText(MainActivity.this, result, Toast.LENGTH_LONG).show();
                    }
                });




                //解析数据
                try {

                    JSONObject jsonObject = new JSONObject(data);
                    String datainfo = jsonObject.optString("data", null);
                    JSONObject datajson = new JSONObject(datainfo);
                    String uid = datajson.optString("uid", null);

                    String nickname = datajson.optString("nickname", null);
                    String avatar_url = datajson.optString("avatar_url", null);
                    String token = datajson.optString("token", null);
                    String zbUid = datajson.optString("zbUid", null);
                    String zbToken = datajson.optString("zbToken", null);
                    String zbInfo = datajson.optString("zbInfo", null);

                    JSONObject zbInfojson = new JSONObject(zbInfo);
                    String app_id = zbInfojson.optString("app_id", null);
                    String app_name = zbInfojson.optString("app_name", null);
                    String app_key = zbInfojson.optString("app_key", null);
                    String base_api_urls = zbInfojson.optString("base_api_url", null);
                    String download_url = zbInfojson.optString("download_url", null);
                    String report_url = zbInfojson.optString("report_url", null);
//                String app_key = zbInfojson.optString("app_key", null);
                    base_api_url = base_api_urls;

                    String zbDefaultThumb = datajson.optString("zbDefaultThumb", null);
                    String aff_code = datajson.optString("aff_code", null);
                    Api.Token = token;
                    Api.zbUid = zbUid;
                    Api.zbToken = zbToken;
                    Api.zbInfo_app_id = app_id;
                    Api.zbInfo_app_name = app_name;
                    Api.zbInfo_app_key = app_key;
                    Api.zbInfo_base_api_url = base_api_url;
                    Api.zbInfo_aff_code = aff_code;
                    Api.zbInfo_Default_Thumb = zbDefaultThumb;
                    Api.zbInfo_nickname = nickname;
                    Api.zbInfo_avatar_url = avatar_url;

                    Log.e("QQQQQQQQQQQ:", uid);
//

                } catch (JSONException e) {
                    e.printStackTrace();
                }


                searchActivityListByAppId();

            }
        });
    }




    private void searchActivityListByAppId() {

        //第一步创建OKHttpClient
        OkHttpClient client = new OkHttpClient.Builder().build();
        Map m = new HashMap();
        m.put("appId", Api.zbInfo_app_id);
        JSONObject jsonObject = new JSONObject(m);
        String jsonStr = jsonObject.toString();
        RequestBody requestBodyJson =
                RequestBody.create(MediaType.parse("application/json; charset=UTF-8")
                        , jsonStr);

        ////默认普通提交表单MediaType.parse("application/x-www-form-urlencoded")
//        RequestBody requestBody = new  FormBody.Builder()
//                .add("appId", Api.zbInfo_app_id)
//                .build();
        String UserAgentHUAWEI = "Mozilla/5.0 (Linux; U; Android 8.0.0; zh-CN; HUAWEI NXT-TL00 Build/HUAWEINXT-TL00) AppleWebKit/537.36 (KHTML, like Gecko) Version/4.0 Chrome/57.0.2987.108 UCBrowser/12.1.4.994 Mobile Safari/537.36";
        long currentTimeMillis = System.currentTimeMillis() / 1000;
//        String data = "{\"bundle_id\":\"com.doecn.blmv\",\"token\":\"3b7a439549a63153594b5a14724400a6\",\"oauth_id\":\"b2c305bf92a9dc90af3eae369764e54a\",\"oauth_type\":\"android\",\"version\":\"3.1.5\",\"new_player\":\"fx\"}";
        String datajia = DataJiaJieMi.m15641b("ljhlksslgkjfhlksuo8472rju6p2od03", jsonStr);
////        m.put("data", datajia);
        String sign = MD5Util.m15777a(DataJiaJieMi.m15636a("data=" + datajia + "&timestamp=" + currentTimeMillis + "kihfks3kjdhfksjh3kdjfs745dkslfh4"));
//        Log.e("RRRRRRRRRRRRRRRRRRRRR2:",sign);
        Log.e("RRRRRRRRRRRRRRRRRRRRR2:", "fe0aa923ccce6b61ea9dfea83d16f962");
        //第三步创建Rquest
//        8zy8nbs9lyddx02slcz8ypmwcr2tlu72_APPID=15&DEVICEID=A93745164B6B7FF3&RANDOMSTR=NLC3IED5HGZGDLBV&TIMESTAMPSTR=1647152406
        String signMD5 = "8zy8nbs9lyddx02slcz8ypmwcr2tlu72_APPID=15&DEVICEID=A93745164B6B7FF3&RANDOMSTR=NLC3IED5HGZGDLBV&TIMESTAMPSTR=" + currentTimeMillis;
        Request request = new Request.Builder()
                .url(base_api_url+"/tl/shop/activity/searchActivityListByAppId")
                .addHeader("User-Agent", UserAgentHUAWEI)
                .addHeader("appId", String.valueOf(15))
                .addHeader("appKey", Api.zbInfo_app_key)
                .addHeader("deviceId", "a93745164b6b7ff3")
                .addHeader("deviceName", "MI9")
                .addHeader("deviceType", "android")
                .addHeader("openId", "")
                .addHeader("osVersion", "5.1.1")
                .addHeader("randomStr", "nLC3IeD5HGzgdlbv")
                .addHeader("sdkVersion", "3.6.0")
                .addHeader("sign", MD5Util.m15777a(signMD5))
                .addHeader("timeStampStr", String.valueOf(currentTimeMillis))
                .addHeader("token", "")
                .addHeader("userId", "")
                .post(requestBodyJson)
                .build();

        //第四步创建call回调对象
        final Call call = client.newCall(request);
        //第五步发起请求
        call.enqueue(new Callback() {
            @Override
            public void onFailure(Call call, IOException e) {
                Log.e("onFailure", e.getMessage());
            }

            @Override
            public void onResponse(Call call, Response response) throws IOException {
                final String result = response.body().string();
                try {
                    JSONObject jsonObject = new JSONObject(result);
                    String datainfo = jsonObject.optString("data", null);
                    JSONObject datajson = new JSONObject(datainfo);
                    String uid = datajson.optString("data", null);
                    String key = datajson.optString("key", null);
                    try {
                        Log.e("公钥",Api.ENCRYPT_FILE_KEY);
                        Log.e("私钥",key);
                        //获取密钥
                        String getKey=EncryptUtil.RSADecrypt( Api.ENCRYPT_FILE_KEY,key);
//                        System.out.println("QQQQQQQQQQQQQQQQQQEEEgetToken:密钥:"+getKey);
                        Log.e("获取密钥：",getKey);
                        getKey=getKey.substring(0,getKey.lastIndexOf("-")+1);
//                        System.out.println("QQQQQQQQQQQQQQQQQQEEEgetToken:密钥:"+getKey);
                        Log.e("截取密钥：",getKey);
                        //解密
                        String data=EncryptUtil.DESDecrypt(getKey,uid);
//                        Log.e("截截取密钥取截取密钥密截取密钥钥：",data);
                        runOnUiThread(new Runnable() {
                            @Override
                            public void run() {


                                    tvother2.setText("\n searchActivityListByAppId: \n" + data);

                            }
                        });

                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                } catch (JSONException e) {
                    e.printStackTrace();
                }

                syncUserInfo2LiveModuleAndGetToken();
            }
        });


    }


    private void syncUserInfo2LiveModuleAndGetToken() {

        //第一步创建OKHttpClient
        OkHttpClient client = new OkHttpClient.Builder()
                .build();
        TreeMap m = new TreeMap();
        m.put("name", Api.zbInfo_nickname);
        m.put("isLogin", 1);
        m.put("isRisk", 0);
        m.put("sex", 0);
        m.put("ntoken", Api.zbToken);
        m.put("userId", Api.zbUid);
        m.put("avatar", Api.zbInfo_avatar_url);
        JSONObject jsonObject = new JSONObject(m);
        String jsonStr = jsonObject.toString();
        RequestBody requestBodyJson =
                RequestBody.create(MediaType.parse("application/json; charset=UTF-8")
                        , jsonStr);

        ////默认普通提交表单MediaType.parse("application/x-www-form-urlencoded")
//        RequestBody requestBody = new  FormBody.Builder()
//                .add("appId", Api.zbInfo_app_id)
//                .build();
        String UserAgentHUAWEI = "Mozilla/5.0 (Linux; U; Android 8.0.0; zh-CN; HUAWEI NXT-TL00 Build/HUAWEINXT-TL00) AppleWebKit/537.36 (KHTML, like Gecko) Version/4.0 Chrome/57.0.2987.108 UCBrowser/12.1.4.994 Mobile Safari/537.36";
        long currentTimeMillis = System.currentTimeMillis() / 1000;
        m.put("timeStampStr", currentTimeMillis);
        m.put("randomStr", "NLC3IED5HGZGDLBV");
        m.put("deviceId", "A93745164B6B7FF3");
        StringBuilder sb = new StringBuilder();
        for (Object key : m.keySet()) {//keySet获取map集合key的集合  然后在遍历key即可
            String str2 = (String) key;
            Object value = m.get(key);
            if (!TextUtils.equals("pageSize", str2) && !TextUtils.equals("pageNumber", str2) && value != null) {
                sb.append(str2);
                sb.append("=");
                sb.append(value);
                sb.append("&");
            }
        }

        Log.e("RRRRRRRRRRRRRRRRRRsss1:", sb.toString());
        if (sb.indexOf("&") != -1) {
            sb.deleteCharAt(sb.lastIndexOf("&"));
        }
        Log.e("RRRRRRRRRRRRRRRRRRsss2:", sb.toString());
        Log.e("RRRRRRRRRRRRRRRRRRsss3:", "8zy8nbs9lyddx02slcz8ypmwcr2tlu72" + "_" + sb.toString().toUpperCase());
        String signMD5 = MD5Util.m15777a("8zy8nbs9lyddx02slcz8ypmwcr2tlu72" + "_" + sb.toString().toUpperCase());
        //第三步创建Rquest
        Request request = new Request.Builder()
                .url(base_api_url+"/tl/auth/userService/mobile/index/syncUserInfo2LiveModuleAndGetToken")
                .addHeader("User-Agent", UserAgentHUAWEI)
                .addHeader("appId", "15")
                .addHeader("appKey", Api.zbInfo_app_key)//
                .addHeader("deviceId", "A93745164B6B7FF3")
                .addHeader("deviceName", "MI9")
                .addHeader("deviceType", "android")
                .addHeader("openId", Api.zbUid)
                .addHeader("osVersion", "5.1.1")
                .addHeader("randomStr", "NLC3IED5HGZGDLBV")
                .addHeader("sdkVersion", "3.6.0")
                .addHeader("sign", signMD5)
                .addHeader("timeStampStr", String.valueOf(currentTimeMillis))
                .addHeader("token", "")
                .addHeader("userId", "")
                .post(requestBodyJson)
                .build();

        //第四步创建call回调对象
        final Call call = client.newCall(request);
        //第五步发起请求
        call.enqueue(new Callback() {
            @Override
            public void onFailure(Call call, IOException e) {
                Log.e("onFailure", e.getMessage());
            }

            @Override
            public void onResponse(Call call, Response response) throws IOException {
                final String result = response.body().string();





                try {
                    JSONObject jsonObject = new JSONObject(result);
                    String datainfo = jsonObject.optString("data", null);
                    JSONObject datajson = new JSONObject(datainfo);
                    String uid = datajson.optString("data", null);
                    String key = datajson.optString("key", null);
                    System.out.println("QQQQQQQQQQQQQQQQQQEEEgetToken:result:"+result);
                    System.out.println("QQQQQQQQQQQQQQQQQQEEEgetToken:Data:"+uid);
                    System.out.println("QQQQQQQQQQQQQQQQQQEEEgetToken:key:"+key);
                    try {
//                        String data=EncryptUtil.DESDecrypt(key,uid);
//                        System.out.println("QQQQQQQQQQQQQQQQQQEEEgetToken:jie:"+data);
                        String ENCRYPT_FILE_KEY = "MIICdgIBADANBgkqhkiG9w0BAQEFAASCAmAwggJcAgEAAoGBAJ4BUmnAVmr+0JE7zL195q1QIg1NAW/zln54MjEM6qv45OpTB/jp2zRdw9i4kNPk/IjrOPYPh4dv4+YgYWQkVs0vzVnzuse9rbfoEKDFbze9pyo3EfLnrSUhe3dJp9BWwnq105/zFPkgbx7Qv5T25CMbLTfD0cFHvOAN/HEN/l0HAgMBAAECgYBnFse1dacsgfqEd3a6v5UsyNaexPpGF7C97SAaPqox798zP185OSMrBG5OTQU5KvLVRltQt4seg5M2xzOjyc3TY4/XGZIQtRA35Sovx/s+NvSy6VD+L5SEJ4r8/SXR8mXKJfxKVg8jNOcWiRR4VuQmIozzPEFqZH9qIVJcVjWt0QJBAONHlIRN4OVFzsC3hhc1yv2vYZzzjXcTw8np9wlx1Qjup3rzVhbsAd1KXqpFCTZYlqSfrudDSwQCEXaFyu32uukCQQCx+LyJOoNbnMbPSkZOoQkQfPjgHqy0yAhqiNKT7ciIVyREFmpbB1Q9ptQWDmMwEBb2ksTBNCrgUOX/IE5KsYJvAkEA3Wz6Y5+gEJ7fHGBwUiKFXnxEZG3gD/gAkrHPjLMLMwWXw7BY2kIaWua+rbJOlFTghwhPlV25MvF04/zbRNVRKQJAE5Lv6Yft+p17oEDjCrLbdFzKYpv9EsUNZ+o0fuCgNZ6f9n0gpXJg6Yb3vJVIg3jBjc0Gptk9/f3nze+XrM9pMQJAQ2EroFmPUTuv86Ghwdjnh0z4DnJkr60a6ccoNiqNZpmTAND6og99djzJqGWFHGDGS/JLfbiVdafzj6QZ5TQBzQ==";
//                        String keyc=EncryptUtil.RSADecrypt(ENCRYPT_FILE_KEY, key);
//                        System.out.println("QQQQQQQQQQQQQQQQQQEEEgetToken:keyc:"+keyc);
                        Log.e("公钥",Api.ENCRYPT_FILE_KEY);
                        Log.e("私钥",key);
                        //获取密钥
                        String getKey=EncryptUtil.RSADecrypt( Api.ENCRYPT_FILE_KEY,key);
//                        System.out.println("QQQQQQQQQQQQQQQQQQEEEgetToken:密钥:"+getKey);
                        Log.e("获取密钥：",getKey);
                        getKey=getKey.substring(0,getKey.lastIndexOf("-")+1);
//                        System.out.println("QQQQQQQQQQQQQQQQQQEEEgetToken:密钥:"+getKey);
                        Log.e("截取密钥：",getKey);
                        //解密
                        String data=EncryptUtil.DESDecrypt(getKey,uid);
                        System.out.println("QQQQQQQQQQQQQQQQQQEEEgetToken:解密数据:"+data);

                        JSONObject jsonOb = new JSONObject(data);
                        String avatar = jsonOb.optString("avatar", null);
                        String userId = jsonOb.optString("userId", null);
                        String isRankHide = jsonOb.optString("isRankHide", null);
                        String token = jsonOb.optString("token", null);
                        String name = jsonOb.optString("name", null);
                        String type = jsonOb.optString("type", null);
//                        Api.Token=token;
                        Api.openId=userId;
                        Api.zbToken=token;
//                        Api.zbInfo_app_id=app_id;
//                        Api.zbInfo_app_name=app_name;
//                        Api.zbInfo_app_key=app_key;
//                        Api.zbInfo_base_api_url=base_api_url;
                        Api.isRankHide=isRankHide;
//                        Api.zbInfo_Default_Thumb=zbDefaultThumb;
                        Api.zbInfo_nickname=name;
                        Api.zbInfo_avatar_url =avatar;


//                        Json格式化
                        JsonParser jsonParsers = new JsonParser();
                        JsonObject jsonObjects = jsonParsers.parse(data).getAsJsonObject();
                        Gson gson = new GsonBuilder().setPrettyPrinting().create();

//                            System.out.println("QQQQQQQQQQQQQQQQQQEEEgetToken:解密数据:"+gson.toJson(jsonObjects));
                        runOnUiThread(new Runnable() {
                            @Override
                            public void run() {
                                tvother3.setText("syncUserInfo2LiveModuleAndGetToken: \n"+gson.toJson(jsonObjects));
                            }
                        });

                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                } catch (JSONException e) {
                    e.printStackTrace();
                }




//                runOnUiThread(new Runnable() {
//                    @Override
//                    public void run() {
//
//
//                        if(!result.isEmpty()){
//
////                            Json解析
//                            JsonParser jsonParser = new JsonParser();
//                            JsonObject jsonObject = jsonParser.parse(result).getAsJsonObject();
//                            Gson gson = new GsonBuilder().setPrettyPrinting().create();
//                            tvother4.setText("GetToken \n getToken: \n"+gson.toJson(jsonObject));
//
//                        }
////                        tvother.setText(result);
////                        Toast.makeText(getActivity(), "OtherFragment:"+result, Toast.LENGTH_SHORT).show();
////                        showToast(result);
//
//                    }
//                });


                giftList();
//                Message message = new Message();
//                message.what = 1;
//                message.obj = result;
//                handler.sendMessage(message);
            }
        });

    }

    private void giftList() {

        //第一步创建OKHttpClient
        OkHttpClient client = new OkHttpClient.Builder()
                .build();
        TreeMap m = new TreeMap();
//        m.put("name", Api.zbInfo_nickname);
//        m.put("isLogin", 1);
//        m.put("isRisk", 0);
//        m.put("sex", 0);
//        m.put("ntoken", Api.zbToken);
//        m.put("userId", Api.zbUid);
//        m.put("avatar", Api.zbInfo_avatar_url);
        JSONObject jsonObject = new JSONObject(m);
        String jsonStr = jsonObject.toString();
        RequestBody requestBodyJson =
                RequestBody.create(MediaType.parse("application/json; charset=UTF-8")
                        , jsonStr);

        ////默认普通提交表单MediaType.parse("application/x-www-form-urlencoded")
//        RequestBody requestBody = new  FormBody.Builder()
//                .add("appId", Api.zbInfo_app_id)
//                .build();
        String UserAgentHUAWEI = "Mozilla/5.0 (Linux; U; Android 8.0.0; zh-CN; HUAWEI NXT-TL00 Build/HUAWEINXT-TL00) AppleWebKit/537.36 (KHTML, like Gecko) Version/4.0 Chrome/57.0.2987.108 UCBrowser/12.1.4.994 Mobile Safari/537.36";
        long currentTimeMillis = System.currentTimeMillis() / 1000;
        m.put("timeStampStr", currentTimeMillis);
        m.put("randomStr", "NLC3IED5HGZGDLBV");
        m.put("deviceId", "A93745164B6B7FF3");
        StringBuilder sb = new StringBuilder();
        for (Object key : m.keySet()) {//keySet获取map集合key的集合  然后在遍历key即可
            String str2 = (String) key;
            Object value = m.get(key);
            if (!TextUtils.equals("pageSize", str2) && !TextUtils.equals("pageNumber", str2) && value != null) {
                sb.append(str2);
                sb.append("=");
                sb.append(value);
                sb.append("&");
            }
        }

        Log.e("RRRRRRRRRRRRRRRRRRsss1:", sb.toString());
        if (sb.indexOf("&") != -1) {
            sb.deleteCharAt(sb.lastIndexOf("&"));
        }
        Log.e("RRRRRRRRRRRRRRRRRRsss2:", sb.toString());
        Log.e("RRRRRRRRRRRRRRRRRRsss3:", "8zy8nbs9lyddx02slcz8ypmwcr2tlu72" + "_" + sb.toString().toUpperCase());
        String signMD5 = MD5Util.m15777a("8zy8nbs9lyddx02slcz8ypmwcr2tlu72" + "_" + sb.toString().toUpperCase());
        //第三步创建Rquest
        Request request = new Request.Builder()
                .url(base_api_url+"/tl/gift/v2/giftList")
                .addHeader("User-Agent", UserAgentHUAWEI)
                .addHeader("appId", "15")
                .addHeader("appKey", Api.zbInfo_app_key)//
                .addHeader("deviceId", "A93745164B6B7FF3")
                .addHeader("deviceName", "MI9")
                .addHeader("deviceType", "android")
                .addHeader("openId", Api.zbUid)
                .addHeader("osVersion", "5.1.1")
                .addHeader("randomStr", "NLC3IED5HGZGDLBV")
                .addHeader("sdkVersion", "3.6.0")
                .addHeader("sign", signMD5)
                .addHeader("timeStampStr", String.valueOf(currentTimeMillis))
                .addHeader("token", "")
                .addHeader("userId", "")
                .post(requestBodyJson)
                .build();

        //第四步创建call回调对象
        final Call call = client.newCall(request);
        //第五步发起请求
        call.enqueue(new Callback() {
            @Override
            public void onFailure(Call call, IOException e) {
                Log.e("onFailure", e.getMessage());
            }

            @Override
            public void onResponse(Call call, Response response) throws IOException {
                final String result = response.body().string();





                try {
                    JSONObject jsonObject = new JSONObject(result);
                    String datainfo = jsonObject.optString("data", null);
                    JSONObject datajson = new JSONObject(datainfo);
                    String uid = datajson.optString("data", null);
                    String key = datajson.optString("key", null);
                    try {
                        Log.e("公钥",Api.ENCRYPT_FILE_KEY);
                        Log.e("私钥",key);
                        //获取密钥
                        String getKey=EncryptUtil.RSADecrypt( Api.ENCRYPT_FILE_KEY,key);
//                        System.out.println("QQQQQQQQQQQQQQQQQQEEEgetToken:密钥:"+getKey);
                        Log.e("获取密钥：",getKey);
                        getKey=getKey.substring(0,getKey.lastIndexOf("-")+1);
//                        System.out.println("QQQQQQQQQQQQQQQQQQEEEgetToken:密钥:"+getKey);
                        Log.e("截取密钥：",getKey);
                        //解密
                        String data=EncryptUtil.DESDecrypt(getKey,uid);
                        System.out.println("QQQQQQQQQQQQQQQQQQEEEgetToken:解密数据:"+data);


//                        Json格式化
                        JsonParser jsonParsers = new JsonParser();
                        JsonObject jsonObjects = jsonParsers.parse(data).getAsJsonObject();
                        Gson gson = new GsonBuilder().setPrettyPrinting().create();

//                            System.out.println("QQQQQQQQQQQQQQQQQQEEEgetToken:解密数据:"+gson.toJson(jsonObjects));
                        runOnUiThread(new Runnable() {
                            @Override
                            public void run() {
                                textView3.setText("giftList"+gson.toJson(jsonObjects));
                            }
                        });

                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                } catch (JSONException e) {
                    e.printStackTrace();
                }


                sourceList();
//                Message message = new Message();
//                message.what = 1;
//                message.obj = result;
//                handler.sendMessage(message);
            }
        });

    }



    private void sourceList() {

        //第一步创建OKHttpClient
        OkHttpClient client = new OkHttpClient.Builder()
                .build();
        TreeMap m = new TreeMap();
//        m.put("name", Api.zbInfo_nickname);
//        m.put("isLogin", 1);
//        m.put("isRisk", 0);
//        m.put("sex", 0);
//        m.put("ntoken", Api.zbToken);
//        m.put("userId", Api.zbUid);
//        m.put("avatar", Api.zbInfo_avatar_url);
        JSONObject jsonObject = new JSONObject(m);
        String jsonStr = jsonObject.toString();
        RequestBody requestBodyJson =
                RequestBody.create(MediaType.parse("application/json; charset=UTF-8")
                        , jsonStr);

        ////默认普通提交表单MediaType.parse("application/x-www-form-urlencoded")
//        RequestBody requestBody = new  FormBody.Builder()
//                .add("appId", Api.zbInfo_app_id)
//                .build();
        String UserAgentHUAWEI = "Mozilla/5.0 (Linux; U; Android 8.0.0; zh-CN; HUAWEI NXT-TL00 Build/HUAWEINXT-TL00) AppleWebKit/537.36 (KHTML, like Gecko) Version/4.0 Chrome/57.0.2987.108 UCBrowser/12.1.4.994 Mobile Safari/537.36";
        long currentTimeMillis = System.currentTimeMillis() / 1000;
        m.put("timeStampStr", currentTimeMillis);
        m.put("randomStr", "NLC3IED5HGZGDLBV");
        m.put("deviceId", "A93745164B6B7FF3");
        StringBuilder sb = new StringBuilder();
        for (Object key : m.keySet()) {//keySet获取map集合key的集合  然后在遍历key即可
            String str2 = (String) key;
            Object value = m.get(key);
            if (!TextUtils.equals("pageSize", str2) && !TextUtils.equals("pageNumber", str2) && value != null) {
                sb.append(str2);
                sb.append("=");
                sb.append(value);
                sb.append("&");
            }
        }

        Log.e("RRRRRRRRRRRRRRRRRRsss1:", sb.toString());
        if (sb.indexOf("&") != -1) {
            sb.deleteCharAt(sb.lastIndexOf("&"));
        }
        Log.e("RRRRRRRRRRRRRRRRRRsss2:", sb.toString());
        Log.e("RRRRRRRRRRRRRRRRRRsss3:", "8zy8nbs9lyddx02slcz8ypmwcr2tlu72" + "_" + sb.toString().toUpperCase());
        String signMD5 = MD5Util.m15777a("8zy8nbs9lyddx02slcz8ypmwcr2tlu72" + "_" + sb.toString().toUpperCase());
        //第三步创建Rquest
        Request request = new Request.Builder()
                .url(base_api_url+"/tl/nobility/source/list")
                .addHeader("User-Agent", UserAgentHUAWEI)
                .addHeader("appId", "15")
                .addHeader("appKey", Api.zbInfo_app_key)//
                .addHeader("deviceId", "A93745164B6B7FF3")
                .addHeader("deviceName", "MI9")
                .addHeader("deviceType", "android")
                .addHeader("openId", Api.zbUid)
                .addHeader("osVersion", "5.1.1")
                .addHeader("randomStr", "NLC3IED5HGZGDLBV")
                .addHeader("sdkVersion", "3.6.0")
                .addHeader("sign", signMD5)
                .addHeader("timeStampStr", String.valueOf(currentTimeMillis))
                .addHeader("token", "")
                .addHeader("userId", "")
                .post(requestBodyJson)
                .build();

        //第四步创建call回调对象
        final Call call = client.newCall(request);
        //第五步发起请求
        call.enqueue(new Callback() {
            @Override
            public void onFailure(Call call, IOException e) {
                Log.e("onFailure", e.getMessage());
            }

            @Override
            public void onResponse(Call call, Response response) throws IOException {
                final String result = response.body().string();





                try {
                    JSONObject jsonObject = new JSONObject(result);
                    String datainfo = jsonObject.optString("data", null);
                    JSONObject datajson = new JSONObject(datainfo);
                    String uid = datajson.optString("data", null);
                    String key = datajson.optString("key", null);
                    try {

                        //获取密钥
                        String getKey=EncryptUtil.RSADecrypt( Api.ENCRYPT_FILE_KEY,key);
//                        System.out.println("QQQQQQQQQQQQQQQQQQEEEgetToken:密钥:"+getKey);
                        Log.e("获取密钥：",getKey);
                        getKey=getKey.substring(0,getKey.lastIndexOf("-")+1);
//                        System.out.println("QQQQQQQQQQQQQQQQQQEEEgetToken:密钥:"+getKey);
                        Log.e("截取密钥：",getKey);
                        //解密
                        String data=EncryptUtil.DESDecrypt(getKey,uid);
//                        System.out.println("QQQQQQQQQQQQQQQQQQEEEgetToken:解密数据:"+data);


//                        Json格式化
                        JsonParser jsonParsers = new JsonParser();
                        JsonObject jsonObjects = jsonParsers.parse(data).getAsJsonObject();
                        Gson gson = new GsonBuilder().setPrettyPrinting().create();

//                            System.out.println("QQQQQQQQQQQQQQQQQQEEEgetToken:解密数据:"+gson.toJson(jsonObjects));
                        runOnUiThread(new Runnable() {
                            @Override
                            public void run() {
                                textView5.setText("sourceList:\n"+gson.toJson(jsonObjects));
                            }
                        });

                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                } catch (JSONException e) {
                    e.printStackTrace();
                }





                updateToken();
//                Message message = new Message();
//                message.what = 1;
//                message.obj = result;
//                handler.sendMessage(message);
            }
        });

    }


    private void updateToken() {

        //第一步创建OKHttpClient
        OkHttpClient client = new OkHttpClient.Builder()
                .build();
        TreeMap m = new TreeMap();
//        m.put("name", Api.zbInfo_nickname);
//        m.put("isLogin", 1);
//        m.put("isRisk", 0);
//        m.put("sex", 0);
//        m.put("ntoken", Api.zbToken);
//        m.put("userId", Api.zbUid);
//        m.put("avatar", Api.zbInfo_avatar_url);
        JSONObject jsonObject = new JSONObject(m);
        String jsonStr = jsonObject.toString();
        RequestBody requestBodyJson =
                RequestBody.create(MediaType.parse("application/json; charset=UTF-8")
                        , jsonStr);

        ////默认普通提交表单MediaType.parse("application/x-www-form-urlencoded")
//        RequestBody requestBody = new  FormBody.Builder()
//                .add("appId", Api.zbInfo_app_id)
//                .build();
        String UserAgentHUAWEI = "Mozilla/5.0 (Linux; U; Android 8.0.0; zh-CN; HUAWEI NXT-TL00 Build/HUAWEINXT-TL00) AppleWebKit/537.36 (KHTML, like Gecko) Version/4.0 Chrome/57.0.2987.108 UCBrowser/12.1.4.994 Mobile Safari/537.36";
        long currentTimeMillis = System.currentTimeMillis() / 1000;
        m.put("timeStampStr", currentTimeMillis);
        m.put("randomStr", "NLC3IED5HGZGDLBV");
        m.put("deviceId", "A93745164B6B7FF3");
        StringBuilder sb = new StringBuilder();
        for (Object key : m.keySet()) {//keySet获取map集合key的集合  然后在遍历key即可
            String str2 = (String) key;
            Object value = m.get(key);
            if (!TextUtils.equals("pageSize", str2) && !TextUtils.equals("pageNumber", str2) && value != null) {
                sb.append(str2);
                sb.append("=");
                sb.append(value);
                sb.append("&");
            }
        }

        Log.e("RRRRRRRRRRRRRRRRRRsss1:", sb.toString());
        if (sb.indexOf("&") != -1) {
            sb.deleteCharAt(sb.lastIndexOf("&"));
        }
        Log.e("RRRRRRRRRRRRRRRRRRsss2:", sb.toString());
        Log.e("RRRRRRRRRRRRRRRRRRsss3:", "8zy8nbs9lyddx02slcz8ypmwcr2tlu72" + "_" + sb.toString().toUpperCase());
        String signMD5 = MD5Util.m15777a("8zy8nbs9lyddx02slcz8ypmwcr2tlu72" + "_" + sb.toString().toUpperCase());
        //第三步创建Rquest
        Request request = new Request.Builder()
                .url(base_api_url+"/tl/auth/updateToken")
                .addHeader("User-Agent", UserAgentHUAWEI)
                .addHeader("appId", "15")
                .addHeader("appKey", Api.zbInfo_app_key)//
                .addHeader("deviceId", "A93745164B6B7FF3")
                .addHeader("deviceName", "MI9")
                .addHeader("deviceType", "android")
                .addHeader("openId", Api.zbUid)
                .addHeader("osVersion", "5.1.1")
                .addHeader("randomStr", "NLC3IED5HGZGDLBV")
                .addHeader("sdkVersion", "3.6.0")
                .addHeader("sign", signMD5)
                .addHeader("timeStampStr", String.valueOf(currentTimeMillis))
                .addHeader("token", Api.Token.replaceAll("\\n\\r\n\r",""))      //getToken token
                .addHeader("userId", Api.openId)
                .post(requestBodyJson)
                .build();

        //第四步创建call回调对象
        final Call call = client.newCall(request);
        //第五步发起请求
        call.enqueue(new Callback() {
            @Override
            public void onFailure(Call call, IOException e) {
                Log.e("onFailure", e.getMessage());
            }

            @Override
            public void onResponse(Call call, Response response) throws IOException {
                final String result = response.body().string();





//                try {
//                    JSONObject jsonObject = new JSONObject(result);
//                    String datainfo = jsonObject.optString("data", null);
//                    JSONObject datajson = new JSONObject(datainfo);
//                    String uid = datajson.optString("data", null);
//                    String key = datajson.optString("key", null);
//                    System.out.println("QQQQQQQQQQQQQQQQQQEEEgetToken:result:"+result);
//                    System.out.println("QQQQQQQQQQQQQQQQQQEEEgetToken:Data:"+uid);
//                    System.out.println("QQQQQQQQQQQQQQQQQQEEEgetToken:key:"+key);
//                    try {
////                        String data=EncryptUtil.DESDecrypt(key,uid);
////                        System.out.println("QQQQQQQQQQQQQQQQQQEEEgetToken:jie:"+data);
//                        String ENCRYPT_FILE_KEY = "MIICdgIBADANBgkqhkiG9w0BAQEFAASCAmAwggJcAgEAAoGBAJ4BUmnAVmr+0JE7zL195q1QIg1NAW/zln54MjEM6qv45OpTB/jp2zRdw9i4kNPk/IjrOPYPh4dv4+YgYWQkVs0vzVnzuse9rbfoEKDFbze9pyo3EfLnrSUhe3dJp9BWwnq105/zFPkgbx7Qv5T25CMbLTfD0cFHvOAN/HEN/l0HAgMBAAECgYBnFse1dacsgfqEd3a6v5UsyNaexPpGF7C97SAaPqox798zP185OSMrBG5OTQU5KvLVRltQt4seg5M2xzOjyc3TY4/XGZIQtRA35Sovx/s+NvSy6VD+L5SEJ4r8/SXR8mXKJfxKVg8jNOcWiRR4VuQmIozzPEFqZH9qIVJcVjWt0QJBAONHlIRN4OVFzsC3hhc1yv2vYZzzjXcTw8np9wlx1Qjup3rzVhbsAd1KXqpFCTZYlqSfrudDSwQCEXaFyu32uukCQQCx+LyJOoNbnMbPSkZOoQkQfPjgHqy0yAhqiNKT7ciIVyREFmpbB1Q9ptQWDmMwEBb2ksTBNCrgUOX/IE5KsYJvAkEA3Wz6Y5+gEJ7fHGBwUiKFXnxEZG3gD/gAkrHPjLMLMwWXw7BY2kIaWua+rbJOlFTghwhPlV25MvF04/zbRNVRKQJAE5Lv6Yft+p17oEDjCrLbdFzKYpv9EsUNZ+o0fuCgNZ6f9n0gpXJg6Yb3vJVIg3jBjc0Gptk9/f3nze+XrM9pMQJAQ2EroFmPUTuv86Ghwdjnh0z4DnJkr60a6ccoNiqNZpmTAND6og99djzJqGWFHGDGS/JLfbiVdafzj6QZ5TQBzQ==";
////                        String keyc=EncryptUtil.RSADecrypt(ENCRYPT_FILE_KEY, key);
////                        System.out.println("QQQQQQQQQQQQQQQQQQEEEgetToken:keyc:"+keyc);
//                        Log.e("公钥",Api.ENCRYPT_FILE_KEY);
//                        Log.e("私钥",key);
//                        //获取密钥
//                        String getKey=EncryptUtil.RSADecrypt( Api.ENCRYPT_FILE_KEY,key);
////                        System.out.println("QQQQQQQQQQQQQQQQQQEEEgetToken:密钥:"+getKey);
//                        Log.e("获取密钥：",getKey);
//                        getKey=getKey.substring(0,getKey.lastIndexOf("-")+1);
////                        System.out.println("QQQQQQQQQQQQQQQQQQEEEgetToken:密钥:"+getKey);
//                        Log.e("截取密钥：",getKey);
//                        //解密
//                        String data=EncryptUtil.DESDecrypt(getKey,uid);
//                        System.out.println("QQQQQQQQQQQQQQQQQQEEEgetToken:解密数据:"+data);





//                        Json格式化
                        JsonParser jsonParsers = new JsonParser();
                        JsonObject jsonObjects = jsonParsers.parse(result).getAsJsonObject();
                        Gson gson = new GsonBuilder().setPrettyPrinting().create();

//                            System.out.println("QQQQQQQQQQQQQQQQQQEEEgetToken:解密数据:"+gson.toJson(jsonObjects));
                        runOnUiThread(new Runnable() {
                            @Override
                            public void run() {
                                textView6.setText("updateToken:\n"+gson.toJson(jsonObjects));
                            }
                        });

//                    } catch (Exception e) {
//                        e.printStackTrace();
//                    }
//                } catch (JSONException e) {
//                    e.printStackTrace();
//                }




//                runOnUiThread(new Runnable() {
//                    @Override
//                    public void run() {
//
//
//                        if(!result.isEmpty()){
//
////                            Json解析
//                            JsonParser jsonParser = new JsonParser();
//                            JsonObject jsonObject = jsonParser.parse(result).getAsJsonObject();
//                            Gson gson = new GsonBuilder().setPrettyPrinting().create();
//                            tvother3.setText("GetToken \n getToken: \n"+gson.toJson(jsonObject));
//
//                        }
////                        tvother.setText(result);
////                        Toast.makeText(getActivity(), "OtherFragment:"+result, Toast.LENGTH_SHORT).show();
////                        showToast(result);
//
//                    }
//                });


                tlInitConfig();
//                Message message = new Message();
//                message.what = 1;
//                message.obj = result;
//                handler.sendMessage(message);
            }
        });

    }




    private void tlInitConfig() {

        //第一步创建OKHttpClient
        OkHttpClient client = new OkHttpClient.Builder()
                .build();
        TreeMap m = new TreeMap();
//        m.put("name", Api.zbInfo_nickname);
//        m.put("isLogin", 1);
//        m.put("isRisk", 0);
//        m.put("sex", 0);
//        m.put("ntoken", Api.zbToken);
//        m.put("userId", Api.zbUid);
//        m.put("avatar", Api.zbInfo_avatar_url);
        JSONObject jsonObject = new JSONObject(m);
        String jsonStr = jsonObject.toString();
        RequestBody requestBodyJson =
                RequestBody.create(MediaType.parse("application/json; charset=UTF-8")
                        , jsonStr);

        ////默认普通提交表单MediaType.parse("application/x-www-form-urlencoded")
//        RequestBody requestBody = new  FormBody.Builder()
//                .add("appId", Api.zbInfo_app_id)
//                .build();
        String UserAgentHUAWEI = "Mozilla/5.0 (Linux; U; Android 8.0.0; zh-CN; HUAWEI NXT-TL00 Build/HUAWEINXT-TL00) AppleWebKit/537.36 (KHTML, like Gecko) Version/4.0 Chrome/57.0.2987.108 UCBrowser/12.1.4.994 Mobile Safari/537.36";
        long currentTimeMillis = System.currentTimeMillis() / 1000;
        m.put("timeStampStr", currentTimeMillis);
        m.put("randomStr", "NLC3IED5HGZGDLBV");
        m.put("deviceId", "A93745164B6B7FF3");
        StringBuilder sb = new StringBuilder();
        for (Object key : m.keySet()) {//keySet获取map集合key的集合  然后在遍历key即可
            String str2 = (String) key;
            Object value = m.get(key);
            if (!TextUtils.equals("pageSize", str2) && !TextUtils.equals("pageNumber", str2) && value != null) {
                sb.append(str2);
                sb.append("=");
                sb.append(value);
                sb.append("&");
            }
        }

        Log.e("RRRRRRRRRRRRRRRRRRsss1:", sb.toString());
        if (sb.indexOf("&") != -1) {
            sb.deleteCharAt(sb.lastIndexOf("&"));
        }
        Log.e("RRRRRRRRRRRRRRRRRRsss2:", sb.toString());
        Log.e("RRRRRRRRRRRRRRRRRRsss3:", "8zy8nbs9lyddx02slcz8ypmwcr2tlu72" + "_" + sb.toString().toUpperCase());
        String signMD5 = MD5Util.m15777a("8zy8nbs9lyddx02slcz8ypmwcr2tlu72" + "_" + sb.toString().toUpperCase());
        //第三步创建Rquest
        Request request = new Request.Builder()
                .url(base_api_url+"/tl/index/tlInitConfig")
                .addHeader("User-Agent", UserAgentHUAWEI)
                .addHeader("appId", "15")
                .addHeader("appKey", Api.zbInfo_app_key)//
                .addHeader("deviceId", "A93745164B6B7FF3")
                .addHeader("deviceName", "MI9")
                .addHeader("deviceType", "android")
                .addHeader("openId", Api.zbUid)
                .addHeader("osVersion", "5.1.1")
                .addHeader("randomStr", "NLC3IED5HGZGDLBV")
                .addHeader("sdkVersion", "3.6.0")
                .addHeader("sign", signMD5)
                .addHeader("timeStampStr", String.valueOf(currentTimeMillis))
                .addHeader("token", Api.Token.replaceAll("\\n\\r\n\r",""))      //getToken token
                .addHeader("userId", Api.openId)
                .post(requestBodyJson)
                .build();

        //第四步创建call回调对象
        final Call call = client.newCall(request);
        //第五步发起请求
        call.enqueue(new Callback() {
            @Override
            public void onFailure(Call call, IOException e) {
                Log.e("onFailure", e.getMessage());
            }

            @Override
            public void onResponse(Call call, Response response) throws IOException {
                final String result = response.body().string();





                try {
                    JSONObject jsonObject = new JSONObject(result);
                    String datainfo = jsonObject.optString("data", null);
                    JSONObject datajson = new JSONObject(datainfo);
                    String uid = datajson.optString("data", null);
                    String key = datajson.optString("key", null);
                    System.out.println("QQQQQQQQQQQQQQQQQQEEEgetToken:result:"+result);
                    System.out.println("QQQQQQQQQQQQQQQQQQEEEgetToken:Data:"+uid);
                    System.out.println("QQQQQQQQQQQQQQQQQQEEEgetToken:key:"+key);
                    try {
//                        String data=EncryptUtil.DESDecrypt(key,uid);
//                        System.out.println("QQQQQQQQQQQQQQQQQQEEEgetToken:jie:"+data);
                        String ENCRYPT_FILE_KEY = "MIICdgIBADANBgkqhkiG9w0BAQEFAASCAmAwggJcAgEAAoGBAJ4BUmnAVmr+0JE7zL195q1QIg1NAW/zln54MjEM6qv45OpTB/jp2zRdw9i4kNPk/IjrOPYPh4dv4+YgYWQkVs0vzVnzuse9rbfoEKDFbze9pyo3EfLnrSUhe3dJp9BWwnq105/zFPkgbx7Qv5T25CMbLTfD0cFHvOAN/HEN/l0HAgMBAAECgYBnFse1dacsgfqEd3a6v5UsyNaexPpGF7C97SAaPqox798zP185OSMrBG5OTQU5KvLVRltQt4seg5M2xzOjyc3TY4/XGZIQtRA35Sovx/s+NvSy6VD+L5SEJ4r8/SXR8mXKJfxKVg8jNOcWiRR4VuQmIozzPEFqZH9qIVJcVjWt0QJBAONHlIRN4OVFzsC3hhc1yv2vYZzzjXcTw8np9wlx1Qjup3rzVhbsAd1KXqpFCTZYlqSfrudDSwQCEXaFyu32uukCQQCx+LyJOoNbnMbPSkZOoQkQfPjgHqy0yAhqiNKT7ciIVyREFmpbB1Q9ptQWDmMwEBb2ksTBNCrgUOX/IE5KsYJvAkEA3Wz6Y5+gEJ7fHGBwUiKFXnxEZG3gD/gAkrHPjLMLMwWXw7BY2kIaWua+rbJOlFTghwhPlV25MvF04/zbRNVRKQJAE5Lv6Yft+p17oEDjCrLbdFzKYpv9EsUNZ+o0fuCgNZ6f9n0gpXJg6Yb3vJVIg3jBjc0Gptk9/f3nze+XrM9pMQJAQ2EroFmPUTuv86Ghwdjnh0z4DnJkr60a6ccoNiqNZpmTAND6og99djzJqGWFHGDGS/JLfbiVdafzj6QZ5TQBzQ==";
//                        String keyc=EncryptUtil.RSADecrypt(ENCRYPT_FILE_KEY, key);
//                        System.out.println("QQQQQQQQQQQQQQQQQQEEEgetToken:keyc:"+keyc);
                        Log.e("公钥",Api.ENCRYPT_FILE_KEY);
                        Log.e("私钥",key);
                        //获取密钥
                        String getKey=EncryptUtil.RSADecrypt( Api.ENCRYPT_FILE_KEY,key);
//                        System.out.println("QQQQQQQQQQQQQQQQQQEEEgetToken:密钥:"+getKey);
                        Log.e("获取密钥：",getKey);
                        getKey=getKey.substring(0,getKey.lastIndexOf("-")+1);
//                        System.out.println("QQQQQQQQQQQQQQQQQQEEEgetToken:密钥:"+getKey);
                        Log.e("截取密钥：",getKey);
                        //解密
                        String data=EncryptUtil.DESDecrypt(getKey,uid);
                        System.out.println("QQQQQQQQQQQQQQQQQQEEEgetToken:解密数据:"+data);





//                        Json格式化
                        JsonParser jsonParsers = new JsonParser();
                        JsonObject jsonObjects = jsonParsers.parse(data).getAsJsonObject();
                        Gson gson = new GsonBuilder().setPrettyPrinting().create();

//                            System.out.println("QQQQQQQQQQQQQQQQQQEEEgetToken:解密数据:"+gson.toJson(jsonObjects));
                        runOnUiThread(new Runnable() {
                            @Override
                            public void run() {
                                textView7.setText("tlInitConfig: \n"+gson.toJson(jsonObjects));
                            }
                        });

                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                } catch (JSONException e) {
                    e.printStackTrace();
                }




//                runOnUiThread(new Runnable() {
//                    @Override
//                    public void run() {
//
//
//                        if(!result.isEmpty()){
//
////                            Json解析
//                            JsonParser jsonParser = new JsonParser();
//                            JsonObject jsonObject = jsonParser.parse(result).getAsJsonObject();
//                            Gson gson = new GsonBuilder().setPrettyPrinting().create();
//                            textView8.setText("GetToken \n getToken: \n"+gson.toJson(jsonObject));
//
//                        }
////                        tvother.setText(result);
////                        Toast.makeText(getActivity(), "OtherFragment:"+result, Toast.LENGTH_SHORT).show();
////                        showToast(result);
//
//                    }
//                });


                labels();
//                Message message = new Message();
//                message.what = 1;
//                message.obj = result;
//                handler.sendMessage(message);
            }
        });

    }



    private void labels() {

        //第一步创建OKHttpClient
        OkHttpClient client = new OkHttpClient.Builder()
                .build();
        TreeMap m = new TreeMap();
//        m.put("name", Api.zbInfo_nickname);
//        m.put("isLogin", 1);
//        m.put("isRisk", 0);
//        m.put("sex", 0);
//        m.put("ntoken", Api.zbToken);
//        m.put("userId", Api.zbUid);
//        m.put("avatar", Api.zbInfo_avatar_url);
        JSONObject jsonObject = new JSONObject(m);
        String jsonStr = jsonObject.toString();
        RequestBody requestBodyJson =
                RequestBody.create(MediaType.parse("application/json; charset=UTF-8")
                        , jsonStr);

        ////默认普通提交表单MediaType.parse("application/x-www-form-urlencoded")
//        RequestBody requestBody = new  FormBody.Builder()
//                .add("appId", Api.zbInfo_app_id)
//                .build();
        String UserAgentHUAWEI = "Mozilla/5.0 (Linux; U; Android 8.0.0; zh-CN; HUAWEI NXT-TL00 Build/HUAWEINXT-TL00) AppleWebKit/537.36 (KHTML, like Gecko) Version/4.0 Chrome/57.0.2987.108 UCBrowser/12.1.4.994 Mobile Safari/537.36";
        long currentTimeMillis = System.currentTimeMillis() / 1000;
        m.put("timeStampStr", currentTimeMillis);
        m.put("randomStr", "NLC3IED5HGZGDLBV");
        m.put("deviceId", "A93745164B6B7FF3");
        StringBuilder sb = new StringBuilder();
        for (Object key : m.keySet()) {//keySet获取map集合key的集合  然后在遍历key即可
            String str2 = (String) key;
            Object value = m.get(key);
            if (!TextUtils.equals("pageSize", str2) && !TextUtils.equals("pageNumber", str2) && value != null) {
                sb.append(str2);
                sb.append("=");
                sb.append(value);
                sb.append("&");
            }
        }

        Log.e("RRRRRRRRRRRRRRRRRRsss1:", sb.toString());
        if (sb.indexOf("&") != -1) {
            sb.deleteCharAt(sb.lastIndexOf("&"));
        }
        Log.e("RRRRRRRRRRRRRRRRRRsss2:", sb.toString());
        Log.e("RRRRRRRRRRRRRRRRRRsss3:", "8zy8nbs9lyddx02slcz8ypmwcr2tlu72" + "_" + sb.toString().toUpperCase());
        String signMD5 = MD5Util.m15777a("8zy8nbs9lyddx02slcz8ypmwcr2tlu72" + "_" + sb.toString().toUpperCase());
        //第三步创建Rquest
        Request request = new Request.Builder()
                .url(base_api_url+"/tl/index/mobile/labels")
                .addHeader("User-Agent", UserAgentHUAWEI)
                .addHeader("appId", "15")
                .addHeader("appKey", Api.zbInfo_app_key)//
                .addHeader("deviceId", "A93745164B6B7FF3")
                .addHeader("deviceName", "MI9")
                .addHeader("deviceType", "android")
                .addHeader("openId", Api.zbUid)
                .addHeader("osVersion", "5.1.1")
                .addHeader("randomStr", "NLC3IED5HGZGDLBV")
                .addHeader("sdkVersion", "3.6.0")
                .addHeader("sign", signMD5)
                .addHeader("timeStampStr", String.valueOf(currentTimeMillis))
                .addHeader("token", Api.Token.replaceAll("\\n\\r\n\r",""))      //getToken token
                .addHeader("userId", Api.openId)
                .post(requestBodyJson)
                .build();

        //第四步创建call回调对象
        final Call call = client.newCall(request);
        //第五步发起请求
        call.enqueue(new Callback() {
            @Override
            public void onFailure(Call call, IOException e) {
                Log.e("onFailure", e.getMessage());
            }

            @Override
            public void onResponse(Call call, Response response) throws IOException {
                final String result = response.body().string();

                try {
                    JSONObject jsonObject = new JSONObject(result);
                    String datainfo = jsonObject.optString("data", null);
                    JSONObject datajson = new JSONObject(datainfo);
                    String uid = datajson.optString("data", null);
                    String key = datajson.optString("key", null);

                    try {
                        //获取密钥
                        String getKey=EncryptUtil.RSADecrypt( Api.ENCRYPT_FILE_KEY,key);
//                        System.out.println("QQQQQQQQQQQQQQQQQQEEEgetToken:密钥:"+getKey);
                        Log.e("获取密钥：",getKey);
                        getKey=getKey.substring(0,getKey.lastIndexOf("-")+1);
//                        System.out.println("QQQQQQQQQQQQQQQQQQEEEgetToken:密钥:"+getKey);
                        Log.e("截取密钥：",getKey);
                        //解密
                        String data=EncryptUtil.DESDecrypt(getKey,uid);
//                        System.out.println("QQQQQQQQQQQQQQQQQQEEEgetToken:解密数据:"+data);





//                        Json格式化
                        JsonParser jsonParsers = new JsonParser();
                        JsonObject jsonObjects = jsonParsers.parse(data).getAsJsonObject();
                        Gson gson = new GsonBuilder().setPrettyPrinting().create();

//                            System.out.println("QQQQQQQQQQQQQQQQQQEEEgetToken:解密数据:"+gson.toJson(jsonObjects));
                        runOnUiThread(new Runnable() {
                            @Override
                            public void run() {
                                textView9.setText("labels: \n"+gson.toJson(jsonObjects));
                            }
                        });

                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                } catch (JSONException e) {
                    e.printStackTrace();
                }





                config();
//                Message message = new Message();
//                message.what = 1;
//                message.obj = result;
//                handler.sendMessage(message);
            }
        });

    }

    private void config() {

        //第一步创建OKHttpClient
        OkHttpClient client = new OkHttpClient.Builder()
                .build();
        TreeMap m = new TreeMap();
        JSONObject jsonObject = new JSONObject(m);
        String jsonStr = jsonObject.toString();
        RequestBody requestBodyJson =
                RequestBody.create(MediaType.parse("application/json; charset=UTF-8")
                        , jsonStr);
        String UserAgentHUAWEI = "Mozilla/5.0 (Linux; U; Android 8.0.0; zh-CN; HUAWEI NXT-TL00 Build/HUAWEINXT-TL00) AppleWebKit/537.36 (KHTML, like Gecko) Version/4.0 Chrome/57.0.2987.108 UCBrowser/12.1.4.994 Mobile Safari/537.36";
        //第三步创建Rquest
        Request request = new Request.Builder()
                .url("https://bigapi.zhongqihuanbao.com/tl/data/event/config")
                .addHeader("User-Agent", UserAgentHUAWEI)
                .post(requestBodyJson)
                .build();

        //第四步创建call回调对象
        final Call call = client.newCall(request);
        //第五步发起请求
        call.enqueue(new Callback() {
            @Override
            public void onFailure(Call call, IOException e) {
                Log.e("onFailure", e.getMessage());
            }

            @Override
            public void onResponse(Call call, Response response) throws IOException {
                final String result = response.body().string();

//                        Json格式化
                JsonParser jsonParsers = new JsonParser();
                JsonObject jsonObjects = jsonParsers.parse(result).getAsJsonObject();
                Gson gson = new GsonBuilder().setPrettyPrinting().create();
                        runOnUiThread(new Runnable() {
                            @Override
                            public void run() {
                                textView10.setText("config: \n"+gson.toJson(jsonObjects));
                            }
                        });




                getFreeList();

            }
        });

    }







    private void getFreeList() {
        String token   ="voigjYbe13re6veih1NQkHx%2B8trIJihjYggIRIlf%2BRnHXE7LzZLA2zB7wyUvcgCoKv4Euc%2BtLWWQwN7x8jW8lVFvPWfxxKcYP2mk1LaVVYXcuYjIQxkE4dweNcYz6riX";
        String reqtoken="voigjYbe13re6veih1NQkHx%2B8trIJihjYggIRIlf%2BRnHXE7LzZLA2zB7wyUvcgCoKv4Euc%2BtLWWQwN7x8jW8lVFvPWfxxKcYP2mk1LaVVYXcuYjIQxkE4dweN";

        //第一步创建OKHttpClient
        OkHttpClient client = new OkHttpClient.Builder()
                .build();
        TreeMap m = new TreeMap();
        m.put("pageNumber","1");
        m.put("pageSize","20");
        JSONObject jsonObject = new JSONObject(m);
        String jsonStr = jsonObject.toString();
        RequestBody requestBodyJson =
                RequestBody.create(MediaType.parse("application/json; charset=UTF-8")
                        , jsonStr);

        ////默认普通提交表单MediaType.parse("application/x-www-form-urlencoded")
//        RequestBody requestBody = new  FormBody.Builder()
//                .add("pageNumber", "1")
//                .add("pageSize", "40")
//                .build();
        String UserAgentHUAWEI = "Mozilla/5.0 (Linux; U; Android 8.0.0; zh-CN; HUAWEI NXT-TL00 Build/HUAWEINXT-TL00) AppleWebKit/537.36 (KHTML, like Gecko) Version/4.0 Chrome/57.0.2987.108 UCBrowser/12.1.4.994 Mobile Safari/537.36";
        long currentTimeMillis= System.currentTimeMillis()/1000;
//        String data = "{\"bundle_id\":\"com.doecn.blmv\",\"token\":\"3b7a439549a63153594b5a14724400a6\",\"oauth_id\":\"b2c305bf92a9dc90af3eae369764e54a\",\"oauth_type\":\"android\",\"version\":\"3.1.5\",\"new_player\":\"fx\"}";
//        String datajia = DataJiaJieMi.m15641b("ljhlksslgkjfhlksuo8472rju6p2od03", data);
////        m.put("data", datajia);
//        String sign = MD5Util.m15777a(DataJiaJieMi.m15636a("data=" + datajia + "&timestamp=" + currentTimeMillis + "kihfks3kjdhfksjh3kdjfs745dkslfh4"));
//        Log.e("RRRRRRRRRRRRRRRRRRRRR2:",sign);
//        Log.e("RRRRRRRRRRRRRRRRRRRRR2:","fe0aa923ccce6b61ea9dfea83d16f962");

        m.put("timeStampStr", currentTimeMillis);
        m.put("randomStr", "NLC3IED5HGZGDLBV");
        m.put("deviceId", "A93745164B6B7FF3");
        StringBuilder sb = new StringBuilder();
        for(Object key:m.keySet()){//keySet获取map集合key的集合  然后在遍历key即可
            String str2 = (String) key;
            Object value = m.get(key);
            if (!TextUtils.equals("pageSize", str2) && !TextUtils.equals("pageNumber", str2) && value != null) {
                sb.append(str2);
                sb.append("=");
                sb.append(value);
                sb.append("&");
            }
        }

//        Log.e("RRRRRRRRRRRRRRRRRRsss1:",sb.toString());
        if (sb.indexOf("&") != -1) {
            sb.deleteCharAt(sb.lastIndexOf("&"));
        }
        Log.e("QQQQQQQQQQQQQ:openId:",Api.openId);
        Log.e("RRRRRRRRRRRRRRRRRRsss3:","8zy8nbs9lyddx02slcz8ypmwcr2tlu72"+ "_" +sb.toString().toUpperCase());
        String signMD5 = MD5Util.m15777a("8zy8nbs9lyddx02slcz8ypmwcr2tlu72"+ "_" + sb.toString().toUpperCase());


        //第三步创建Rquest
        Request request = new Request.Builder()
                .url(base_api_url+"/tl/index/feeList")
                .addHeader("User-Agent", UserAgentHUAWEI)
                .addHeader("appId", "15")
                .addHeader("appKey", Api.zbInfo_app_key)//Baseinfo app_key
                .addHeader("deviceId", "A93745164B6B7FF3")
                .addHeader("deviceName", "MI9")
                .addHeader("deviceType", "android")
                .addHeader("openId", Api.zbUid)                     //Baseinfo zbUid
                .addHeader("osVersion", "5.1.1")
                .addHeader("randomStr", "NLC3IED5HGZGDLBV")
                .addHeader("sdkVersion", "3.6.0")
                .addHeader("sign", signMD5)
                .addHeader("timeStampStr", String.valueOf(currentTimeMillis))
                .addHeader("token", Api.Token.replaceAll("\\n\\r",""))      //getToken token
                .addHeader("userId", Api.openId)      //getToken  userId
                .post(requestBodyJson)
                .build();

        //第四步创建call回调对象
        final Call call = client.newCall(request);
        //第五步发起请求
        call.enqueue(new Callback() {
            @Override
            public void onFailure(Call call, IOException e) {
                Log.e("onFailure", e.getMessage());
            }

            @Override
            public void onResponse(Call call, Response response) throws IOException {
                final String result = response.body().string();
                Log.e("RRRRRRRRRRRRRRRRRRDDD:",result);




                try {
                    JSONObject jsonObject = new JSONObject(result);
                    String datainfo = jsonObject.optString("data", null);
                    JSONObject datajson = new JSONObject(datainfo);
                    String uid = datajson.optString("data", null);
                    String key = datajson.optString("key", null);
                    System.out.println("QQQQQQQQQQQQQQQQQQEEEgetToken:result:"+result);
                    System.out.println("QQQQQQQQQQQQQQQQQQEEEgetToken:Data:"+uid);
                    System.out.println("QQQQQQQQQQQQQQQQQQEEEgetToken:key:"+key);
                    try {
//                        String data=EncryptUtil.DESDecrypt(key,uid);
//                        System.out.println("QQQQQQQQQQQQQQQQQQEEEgetToken:jie:"+data);
//                        String ENCRYPT_FILE_KEY = "MIICdgIBADANBgkqhkiG9w0BAQEFAASCAmAwggJcAgEAAoGBAJ4BUmnAVmr+0JE7zL195q1QIg1NAW/zln54MjEM6qv45OpTB/jp2zRdw9i4kNPk/IjrOPYPh4dv4+YgYWQkVs0vzVnzuse9rbfoEKDFbze9pyo3EfLnrSUhe3dJp9BWwnq105/zFPkgbx7Qv5T25CMbLTfD0cFHvOAN/HEN/l0HAgMBAAECgYBnFse1dacsgfqEd3a6v5UsyNaexPpGF7C97SAaPqox798zP185OSMrBG5OTQU5KvLVRltQt4seg5M2xzOjyc3TY4/XGZIQtRA35Sovx/s+NvSy6VD+L5SEJ4r8/SXR8mXKJfxKVg8jNOcWiRR4VuQmIozzPEFqZH9qIVJcVjWt0QJBAONHlIRN4OVFzsC3hhc1yv2vYZzzjXcTw8np9wlx1Qjup3rzVhbsAd1KXqpFCTZYlqSfrudDSwQCEXaFyu32uukCQQCx+LyJOoNbnMbPSkZOoQkQfPjgHqy0yAhqiNKT7ciIVyREFmpbB1Q9ptQWDmMwEBb2ksTBNCrgUOX/IE5KsYJvAkEA3Wz6Y5+gEJ7fHGBwUiKFXnxEZG3gD/gAkrHPjLMLMwWXw7BY2kIaWua+rbJOlFTghwhPlV25MvF04/zbRNVRKQJAE5Lv6Yft+p17oEDjCrLbdFzKYpv9EsUNZ+o0fuCgNZ6f9n0gpXJg6Yb3vJVIg3jBjc0Gptk9/f3nze+XrM9pMQJAQ2EroFmPUTuv86Ghwdjnh0z4DnJkr60a6ccoNiqNZpmTAND6og99djzJqGWFHGDGS/JLfbiVdafzj6QZ5TQBzQ==";
//                        String keyc=EncryptUtil.RSADecrypt(ENCRYPT_FILE_KEY, key);
//                        System.out.println("QQQQQQQQQQQQQQQQQQEEEgetToken:keyc:"+keyc);
                        //获取密钥
                        String getKey=EncryptUtil.RSADecrypt( Api.ENCRYPT_FILE_KEY,key);
//                        System.out.println("QQQQQQQQQQQQQQQQQQEEEgetToken:密钥:"+getKey);
                        getKey=getKey.substring(0,getKey.lastIndexOf("-")+1);
                        System.out.println("QQQQQQQQQQQQQQQQQQEEEgetToken:密钥:"+getKey);
                        //解密
                        String data=EncryptUtil.DESDecrypt(getKey,uid.trim().replaceAll("\\n\\r",""));
//                        System.out.println("QQQQQQQQQQQQQQQQQQEEEgetToken:解密数据:"+data);

//                        JSONObject jsonOb = new JSONObject(data);
//                        String avatar = jsonOb.optString("avatar", null);
//                        String userId = jsonOb.optString("userId", null);
//                        String isRankHide = jsonOb.optString("isRankHide", null);
//                        String token = jsonOb.optString("token", null);
//                        String name = jsonOb.optString("name", null);
//                        String type = jsonOb.optString("type", null);


//                        Json格式化
                        JsonParser jsonParsers = new JsonParser();
                        JsonObject jsonObjects = jsonParsers.parse(data).getAsJsonObject();
                        Gson gson = new GsonBuilder().setPrettyPrinting().create();
                        Log.e("getFreeList解密数据: ",gson.toJson(jsonObjects));
//                            System.out.println("QQQQQQQQQQQQQQQQQQEEEgetToken:解密数据:"+gson.toJson(jsonObjects));
                        runOnUiThread(new Runnable() {
                            @Override
                            public void run() {
                                textView11.setText(" \n getFreeList: \n"+gson.toJson(jsonObjects));
                            }
                        });

                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                } catch (JSONException e) {
                    e.printStackTrace();
                }



                getLiveList();
            }
        });


    }






    private void getLiveList() {
        String token   ="voigjYbe13re6veih1NQkHx%2B8trIJihjYggIRIlf%2BRnHXE7LzZLA2zB7wyUvcgCoKv4Euc%2BtLWWQwN7x8jW8lVFvPWfxxKcYP2mk1LaVVYXcuYjIQxkE4dweNcYz6riX";
        String reqtoken="voigjYbe13re6veih1NQkHx%2B8trIJihjYggIRIlf%2BRnHXE7LzZLA2zB7wyUvcgCoKv4Euc%2BtLWWQwN7x8jW8lVFvPWfxxKcYP2mk1LaVVYXcuYjIQxkE4dweN";

        //第一步创建OKHttpClient
        OkHttpClient client = new OkHttpClient.Builder()
                .build();
        TreeMap m = new TreeMap();
        m.put("pageNumber","1");
        m.put("pageSize","40");
        JSONObject jsonObject = new JSONObject(m);
        String jsonStr = jsonObject.toString();
        RequestBody requestBodyJson =
                RequestBody.create(MediaType.parse("application/json; charset=UTF-8")
                        , jsonStr);

        ////默认普通提交表单MediaType.parse("application/x-www-form-urlencoded")
//        RequestBody requestBody = new  FormBody.Builder()
//                .add("pageNumber", "1")
//                .add("pageSize", "40")
//                .build();
        String UserAgentHUAWEI = "Mozilla/5.0 (Linux; U; Android 8.0.0; zh-CN; HUAWEI NXT-TL00 Build/HUAWEINXT-TL00) AppleWebKit/537.36 (KHTML, like Gecko) Version/4.0 Chrome/57.0.2987.108 UCBrowser/12.1.4.994 Mobile Safari/537.36";
        long currentTimeMillis= System.currentTimeMillis()/1000;
//        String data = "{\"bundle_id\":\"com.doecn.blmv\",\"token\":\"3b7a439549a63153594b5a14724400a6\",\"oauth_id\":\"b2c305bf92a9dc90af3eae369764e54a\",\"oauth_type\":\"android\",\"version\":\"3.1.5\",\"new_player\":\"fx\"}";
//        String datajia = DataJiaJieMi.m15641b("ljhlksslgkjfhlksuo8472rju6p2od03", data);
////        m.put("data", datajia);
//        String sign = MD5Util.m15777a(DataJiaJieMi.m15636a("data=" + datajia + "&timestamp=" + currentTimeMillis + "kihfks3kjdhfksjh3kdjfs745dkslfh4"));
//        Log.e("RRRRRRRRRRRRRRRRRRRRR2:",sign);
//        Log.e("RRRRRRRRRRRRRRRRRRRRR2:","fe0aa923ccce6b61ea9dfea83d16f962");

        m.put("timeStampStr", currentTimeMillis);
        m.put("randomStr", "NLC3IED5HGZGDLBV");
        m.put("deviceId", "A93745164B6B7FF3");
        StringBuilder sb = new StringBuilder();
        for(Object key:m.keySet()){//keySet获取map集合key的集合  然后在遍历key即可
            String str2 = (String) key;
            Object value = m.get(key);
            if (!TextUtils.equals("pageSize", str2) && !TextUtils.equals("pageNumber", str2) && value != null) {
                sb.append(str2);
                sb.append("=");
                sb.append(value);
                sb.append("&");
            }
        }

//        Log.e("RRRRRRRRRRRRRRRRRRsss1:",sb.toString());
        if (sb.indexOf("&") != -1) {
            sb.deleteCharAt(sb.lastIndexOf("&"));
        }
//        Log.e("RRRRRRRRRRRRRRRRRRsss2:",sb.toString());
        Log.e("RRRRRRRRRRRRRRRRRRsss3:","8zy8nbs9lyddx02slcz8ypmwcr2tlu72"+ "_" +sb.toString().toUpperCase());
        String signMD5 = MD5Util.m15777a("8zy8nbs9lyddx02slcz8ypmwcr2tlu72"+ "_" + sb.toString().toUpperCase());


        //第三步创建Rquest
        Request request = new Request.Builder()
                .url(base_api_url+"/tl/index/live/list")
                .addHeader("User-Agent", UserAgentHUAWEI)
                .addHeader("appId", "15")
                .addHeader("appKey", Api.zbInfo_app_key)//Baseinfo app_key
                .addHeader("deviceId", "A93745164B6B7FF3")
                .addHeader("deviceName", "MI9")
                .addHeader("deviceType", "android")
                .addHeader("openId", Api.zbUid)                     //Baseinfo zbUid
                .addHeader("osVersion", "5.1.1")
                .addHeader("randomStr", "NLC3IED5HGZGDLBV")
                .addHeader("sdkVersion", "3.6.0")
                .addHeader("sign", signMD5)
                .addHeader("timeStampStr", String.valueOf(currentTimeMillis))
                .addHeader("token", Api.Token.replaceAll("\\n\\r\n\r",""))      //getToken token
                .addHeader("userId", Api.openId)      //getToken  userId
                .post(requestBodyJson)
                .build();

        //第四步创建call回调对象
        final Call call = client.newCall(request);
        //第五步发起请求
        call.enqueue(new Callback() {
            @Override
            public void onFailure(Call call, IOException e) {
                Log.e("onFailure", e.getMessage());
            }

            @Override
            public void onResponse(Call call, Response response) throws IOException {
                final String result = response.body().string();
                Log.e("RRRRRRRRRRRRRRRRRRDDD:",result);




                try {
                    JSONObject jsonObject = new JSONObject(result);
                    String datainfo = jsonObject.optString("data", null);
                    JSONObject datajson = new JSONObject(datainfo);
                    String uid = datajson.optString("data", null);
                    String key = datajson.optString("key", null);
                    System.out.println("QQQQQQQQQQQQQQQQQQEEEgetToken:result:"+result);
                    System.out.println("QQQQQQQQQQQQQQQQQQEEEgetToken:Data:"+uid);
                    System.out.println("QQQQQQQQQQQQQQQQQQEEEgetToken:key:"+key);
                    try {
//                        String data=EncryptUtil.DESDecrypt(key,uid);
//                        System.out.println("QQQQQQQQQQQQQQQQQQEEEgetToken:jie:"+data);
//                        String ENCRYPT_FILE_KEY = "MIICdgIBADANBgkqhkiG9w0BAQEFAASCAmAwggJcAgEAAoGBAJ4BUmnAVmr+0JE7zL195q1QIg1NAW/zln54MjEM6qv45OpTB/jp2zRdw9i4kNPk/IjrOPYPh4dv4+YgYWQkVs0vzVnzuse9rbfoEKDFbze9pyo3EfLnrSUhe3dJp9BWwnq105/zFPkgbx7Qv5T25CMbLTfD0cFHvOAN/HEN/l0HAgMBAAECgYBnFse1dacsgfqEd3a6v5UsyNaexPpGF7C97SAaPqox798zP185OSMrBG5OTQU5KvLVRltQt4seg5M2xzOjyc3TY4/XGZIQtRA35Sovx/s+NvSy6VD+L5SEJ4r8/SXR8mXKJfxKVg8jNOcWiRR4VuQmIozzPEFqZH9qIVJcVjWt0QJBAONHlIRN4OVFzsC3hhc1yv2vYZzzjXcTw8np9wlx1Qjup3rzVhbsAd1KXqpFCTZYlqSfrudDSwQCEXaFyu32uukCQQCx+LyJOoNbnMbPSkZOoQkQfPjgHqy0yAhqiNKT7ciIVyREFmpbB1Q9ptQWDmMwEBb2ksTBNCrgUOX/IE5KsYJvAkEA3Wz6Y5+gEJ7fHGBwUiKFXnxEZG3gD/gAkrHPjLMLMwWXw7BY2kIaWua+rbJOlFTghwhPlV25MvF04/zbRNVRKQJAE5Lv6Yft+p17oEDjCrLbdFzKYpv9EsUNZ+o0fuCgNZ6f9n0gpXJg6Yb3vJVIg3jBjc0Gptk9/f3nze+XrM9pMQJAQ2EroFmPUTuv86Ghwdjnh0z4DnJkr60a6ccoNiqNZpmTAND6og99djzJqGWFHGDGS/JLfbiVdafzj6QZ5TQBzQ==";
//                        String keyc=EncryptUtil.RSADecrypt(ENCRYPT_FILE_KEY, key);
//                        System.out.println("QQQQQQQQQQQQQQQQQQEEEgetToken:keyc:"+keyc);
                        //获取密钥
                        String getKey=EncryptUtil.RSADecrypt( Api.ENCRYPT_FILE_KEY,key);
//                        System.out.println("QQQQQQQQQQQQQQQQQQEEEgetToken:密钥:"+getKey);
                        getKey=getKey.substring(0,getKey.lastIndexOf("-")+1);
//                        System.out.println("QQQQQQQQQQQQQQQQQQEEEgetToken:密钥:"+getKey);
                        //解密
                        String data=EncryptUtil.DESDecrypt(getKey,uid.trim().replaceAll("\\n\\r",""));
//                        System.out.println("QQQQQQQQQQQQQQQQQQEEEgetToken:解密数据:"+data);

//                        Json格式化
                        JsonParser jsonParsers = new JsonParser();
                        JsonObject jsonObjects = jsonParsers.parse(data).getAsJsonObject();
                        Gson gson = new GsonBuilder().setPrettyPrinting().create();

//                        System.out.println("QQQQQQQQQQQQQQQQQQEEEgetToken:解密数据:"+gson.toJson(jsonObjects));
                        Log.e("live/list解密数据：",gson.toJson(jsonObjects));
                        JSONObject json = new JSONObject(data);
                        String dataList = json.optString("dataList", null);
                        JSONArray jsonObs = new JSONArray(dataList);
                        for (int i = 0; i < jsonObs.length(); i++){
                            LiveInfo film = new LiveInfo();
                            List<String> listpullStreamUrl = new ArrayList<>();
                            JSONObject   jsonOb = jsonObs.getJSONObject (i);
                            String pullStreamUrl = jsonOb.optString("pullStreamUrl", null);
                            for (String str:pullStreamUrl.split(",")){
                                listpullStreamUrl.add(str);
//                                Log.e("播放地址"+i+"：",str);
                            }
                            String nickname = jsonOb.optString("nickname", null);
                            String avatar = jsonOb.optString("avatar", null);
                            String pendantUrl = jsonOb.optString("pendantUrl", null);
                            String lowDefinitionPullStreamUrlH265 = jsonOb.optString("lowDefinitionPullStreamUrlH265", null);
                            List<String> listlowDefinitionPullStreamUrlH265 = new ArrayList<>();
                            for (String str:lowDefinitionPullStreamUrlH265.split(",")){
                                listlowDefinitionPullStreamUrlH265.add(str);
//                                Log.e("播放地址"+i+"：",str);
                            }
                            String pullStreamUrlH265 = jsonOb.optString("pullStreamUrlH265", null);
                            List<String> listpullStreamUrlH265 = new ArrayList<>();
                            for (String str:pullStreamUrlH265.split(",")){
//                                film.setPlay_url(str);
                                listpullStreamUrlH265.add(str);
//                                Log.e("播放地址"+i+"：",str);
                            }
                            String lowDefinitionPullStreamUrl = jsonOb.optString("lowDefinitionPullStreamUrl", null);
                            List<String> listlowDefinitionPullStreamUrl = new ArrayList<>();
                            for (String str:pullStreamUrlH265.split(",")){
//                                film.setPlay_url(str);
                                listlowDefinitionPullStreamUrl.add(str);
//                                Log.e("播放地址"+i+"：",str);
                            }

//                            String topic = jsonOb.optString("topic", null);
//                            String liveCoverUrl = jsonOb.optString("liveCoverUrl", null);
//                            String markerUrl = jsonOb.optString("markerUrl", null);
//                            film.setAvatar_url(avatar);
//                            film.setCreated_str(liveCoverUrl);
//                            film.setTitle(topic);
//                            film.setNickname(nickname);
//                            film.setListUrl(list);
//                            film.setTags_list(liveCoverUrl);
//                            film.setCover_thumb_url("https://down.tsfsb.com/"+liveCoverUrl);//"download_url": "https://down.tsfsb.com/",
//                            film.setDuration_str(liveCoverUrl);

                            String onlineUserCount = jsonOb.optString("onlineUserCount", null);
                            String expGrade = jsonOb.optString("expGrade", null);
                            String openId = jsonOb.optString("openId", null);
                            String liveType = jsonOb.optString("liveType", null);
                            String liveCount = jsonOb.optString("liveCount", null);
                            String appId = jsonOb.optString("appId", null);
                            String popularity = jsonOb.optString("popularity", null);
                            String startTime = jsonOb.optString("startTime", null);
                            String tag = jsonOb.optString("tag", null);
                            String liveStatus = jsonOb.optString("liveStatus", null);
                            String sex = jsonOb.optString("sex", null);
                            String pkAccept = jsonOb.optString("pkAccept", null);
                            String onlineUserCountPeekValue = jsonOb.optString("onlineUserCountPeekValue", null);
                            String userId = jsonOb.optString("userId", null);
                            String liveId = jsonOb.optString("liveId", null);
                            String liveCoverUrl = jsonOb.optString("liveCoverUrl", null);
                            String topic = jsonOb.optString("topic", null);

                            film.setOnlineUserCount(onlineUserCount);
                            film.setExpGrade(expGrade);
                            film.setOpenId(openId);
                            film.setLiveType(liveType);
                            film.setLiveCount(liveCount);
                            film.setPullStreamUrlList(listpullStreamUrl);
                            film.setLowDefinitionPullStreamUrlList(listlowDefinitionPullStreamUrl);
                            film.setLowDefinitionPullStreamUrlH265lList(listlowDefinitionPullStreamUrlH265);
                            film.setPullStreamUrlH265List(listpullStreamUrlH265);
                            film.setAppId(appId);
                            film.setPopularity(popularity);
                            film.setNickname(nickname);
                            film.setStartTime(startTime);
                            film.setTag(tag);
                            film.setLiveStatus(liveStatus);
                            film.setSex(sex);
                            film.setPendantUrl("https://down.tsfsb.com/"+pendantUrl);
                            film.setPkAccept(pkAccept);
                            film.setAvatar(avatar);
                            film.setOnlineUserCountPeekValue(onlineUserCountPeekValue);
                            film.setUserId(userId);
                            film.setLiveId(liveId);
                            film.setTopic(topic);
                            film.setLiveCoverUrl("https://down.tsfsb.com/"+liveCoverUrl);
                            filmLists.add(film);

                        }

//                        String type = jsonOb.optString("type", null);

//
                        String str=URLDecoder.decode(gson.toJson(jsonObjects), "UTF-8");
                        runOnUiThread(new Runnable() {
                            @Override
                            public void run() {
                                textView12.setText("\n getLiveList: \n"+str);
                            }
                        });

                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                } catch (JSONException e) {
                    e.printStackTrace();
                }

                recommendList();

            }
        });


    }



    private void recommendList() {
        String token   ="voigjYbe13re6veih1NQkHx%2B8trIJihjYggIRIlf%2BRnHXE7LzZLA2zB7wyUvcgCoKv4Euc%2BtLWWQwN7x8jW8lVFvPWfxxKcYP2mk1LaVVYXcuYjIQxkE4dweNcYz6riX";
        String reqtoken="voigjYbe13re6veih1NQkHx%2B8trIJihjYggIRIlf%2BRnHXE7LzZLA2zB7wyUvcgCoKv4Euc%2BtLWWQwN7x8jW8lVFvPWfxxKcYP2mk1LaVVYXcuYjIQxkE4dweN";

        //第一步创建OKHttpClient
        OkHttpClient client = new OkHttpClient.Builder()
                .build();
        TreeMap m = new TreeMap();
        m.put("pageNumber","1");
        m.put("pageSize","20");
        JSONObject jsonObject = new JSONObject(m);
        String jsonStr = jsonObject.toString();
        RequestBody requestBodyJson =
                RequestBody.create(MediaType.parse("application/json; charset=UTF-8")
                        , jsonStr);

        ////默认普通提交表单MediaType.parse("application/x-www-form-urlencoded")
//        RequestBody requestBody = new  FormBody.Builder()
//                .add("pageNumber", "1")
//                .add("pageSize", "40")
//                .build();
        String UserAgentHUAWEI = "Mozilla/5.0 (Linux; U; Android 8.0.0; zh-CN; HUAWEI NXT-TL00 Build/HUAWEINXT-TL00) AppleWebKit/537.36 (KHTML, like Gecko) Version/4.0 Chrome/57.0.2987.108 UCBrowser/12.1.4.994 Mobile Safari/537.36";
        long currentTimeMillis= System.currentTimeMillis()/1000;
//        String data = "{\"bundle_id\":\"com.doecn.blmv\",\"token\":\"3b7a439549a63153594b5a14724400a6\",\"oauth_id\":\"b2c305bf92a9dc90af3eae369764e54a\",\"oauth_type\":\"android\",\"version\":\"3.1.5\",\"new_player\":\"fx\"}";
//        String datajia = DataJiaJieMi.m15641b("ljhlksslgkjfhlksuo8472rju6p2od03", data);
////        m.put("data", datajia);
//        String sign = MD5Util.m15777a(DataJiaJieMi.m15636a("data=" + datajia + "&timestamp=" + currentTimeMillis + "kihfks3kjdhfksjh3kdjfs745dkslfh4"));
//        Log.e("RRRRRRRRRRRRRRRRRRRRR2:",sign);
//        Log.e("RRRRRRRRRRRRRRRRRRRRR2:","fe0aa923ccce6b61ea9dfea83d16f962");

        m.put("timeStampStr", currentTimeMillis);
        m.put("randomStr", "NLC3IED5HGZGDLBV");
        m.put("deviceId", "A93745164B6B7FF3");
        StringBuilder sb = new StringBuilder();
        for(Object key:m.keySet()){//keySet获取map集合key的集合  然后在遍历key即可
            String str2 = (String) key;
            Object value = m.get(key);
            if (!TextUtils.equals("pageSize", str2) && !TextUtils.equals("pageNumber", str2) && value != null) {
                sb.append(str2);
                sb.append("=");
                sb.append(value);
                sb.append("&");
            }
        }

//        Log.e("RRRRRRRRRRRRRRRRRRsss1:",sb.toString());
        if (sb.indexOf("&") != -1) {
            sb.deleteCharAt(sb.lastIndexOf("&"));
        }
        Log.e("QQQQQQQQQQQQQ:openId:",Api.openId);
        Log.e("RRRRRRRRRRRRRRRRRRsss3:","8zy8nbs9lyddx02slcz8ypmwcr2tlu72"+ "_" +sb.toString().toUpperCase());
        String signMD5 = MD5Util.m15777a("8zy8nbs9lyddx02slcz8ypmwcr2tlu72"+ "_" + sb.toString().toUpperCase());


        //第三步创建Rquest
        Request request = new Request.Builder()
                .url(base_api_url+"/tl/index/recommendList")
                .addHeader("User-Agent", UserAgentHUAWEI)
                .addHeader("appId", "15")
                .addHeader("appKey", Api.zbInfo_app_key)//Baseinfo app_key
                .addHeader("deviceId", "A93745164B6B7FF3")
                .addHeader("deviceName", "MI9")
                .addHeader("deviceType", "android")
                .addHeader("openId", Api.zbUid)                     //Baseinfo zbUid
                .addHeader("osVersion", "5.1.1")
                .addHeader("randomStr", "NLC3IED5HGZGDLBV")
                .addHeader("sdkVersion", "3.6.0")
                .addHeader("sign", signMD5)
                .addHeader("timeStampStr", String.valueOf(currentTimeMillis))
                .addHeader("token", Api.Token.replaceAll("\\n\\r",""))      //getToken token
                .addHeader("userId", Api.openId)      //getToken  userId
                .post(requestBodyJson)
                .build();

        //第四步创建call回调对象
        final Call call = client.newCall(request);
        //第五步发起请求
        call.enqueue(new Callback() {
            @Override
            public void onFailure(Call call, IOException e) {
                Log.e("onFailure", e.getMessage());
            }

            @Override
            public void onResponse(Call call, Response response) throws IOException {
                final String result = response.body().string();
                Log.e("RRRRRRRRRRRRRRRRRRDDD:",result);




                try {
                    JSONObject jsonObject = new JSONObject(result);
                    String datainfo = jsonObject.optString("data", null);
                    JSONObject datajson = new JSONObject(datainfo);
                    String uid = datajson.optString("data", null);
                    String key = datajson.optString("key", null);
                    System.out.println("QQQQQQQQQQQQQQQQQQEEEgetToken:result:"+result);
                    System.out.println("QQQQQQQQQQQQQQQQQQEEEgetToken:Data:"+uid);
                    System.out.println("QQQQQQQQQQQQQQQQQQEEEgetToken:key:"+key);
                    try {
//                        String data=EncryptUtil.DESDecrypt(key,uid);
//                        System.out.println("QQQQQQQQQQQQQQQQQQEEEgetToken:jie:"+data);
//                        String ENCRYPT_FILE_KEY = "MIICdgIBADANBgkqhkiG9w0BAQEFAASCAmAwggJcAgEAAoGBAJ4BUmnAVmr+0JE7zL195q1QIg1NAW/zln54MjEM6qv45OpTB/jp2zRdw9i4kNPk/IjrOPYPh4dv4+YgYWQkVs0vzVnzuse9rbfoEKDFbze9pyo3EfLnrSUhe3dJp9BWwnq105/zFPkgbx7Qv5T25CMbLTfD0cFHvOAN/HEN/l0HAgMBAAECgYBnFse1dacsgfqEd3a6v5UsyNaexPpGF7C97SAaPqox798zP185OSMrBG5OTQU5KvLVRltQt4seg5M2xzOjyc3TY4/XGZIQtRA35Sovx/s+NvSy6VD+L5SEJ4r8/SXR8mXKJfxKVg8jNOcWiRR4VuQmIozzPEFqZH9qIVJcVjWt0QJBAONHlIRN4OVFzsC3hhc1yv2vYZzzjXcTw8np9wlx1Qjup3rzVhbsAd1KXqpFCTZYlqSfrudDSwQCEXaFyu32uukCQQCx+LyJOoNbnMbPSkZOoQkQfPjgHqy0yAhqiNKT7ciIVyREFmpbB1Q9ptQWDmMwEBb2ksTBNCrgUOX/IE5KsYJvAkEA3Wz6Y5+gEJ7fHGBwUiKFXnxEZG3gD/gAkrHPjLMLMwWXw7BY2kIaWua+rbJOlFTghwhPlV25MvF04/zbRNVRKQJAE5Lv6Yft+p17oEDjCrLbdFzKYpv9EsUNZ+o0fuCgNZ6f9n0gpXJg6Yb3vJVIg3jBjc0Gptk9/f3nze+XrM9pMQJAQ2EroFmPUTuv86Ghwdjnh0z4DnJkr60a6ccoNiqNZpmTAND6og99djzJqGWFHGDGS/JLfbiVdafzj6QZ5TQBzQ==";
//                        String keyc=EncryptUtil.RSADecrypt(ENCRYPT_FILE_KEY, key);
//                        System.out.println("QQQQQQQQQQQQQQQQQQEEEgetToken:keyc:"+keyc);
                        //获取密钥
                        String getKey=EncryptUtil.RSADecrypt( Api.ENCRYPT_FILE_KEY,key);
//                        System.out.println("QQQQQQQQQQQQQQQQQQEEEgetToken:密钥:"+getKey);
                        getKey=getKey.substring(0,getKey.lastIndexOf("-")+1);
                        System.out.println("QQQQQQQQQQQQQQQQQQEEEgetToken:密钥:"+getKey);
                        //解密
                        String data=EncryptUtil.DESDecrypt(getKey,uid.trim().replaceAll("\\n\\r",""));
//                        System.out.println("QQQQQQQQQQQQQQQQQQEEEgetToken:解密数据:"+data);

//                        JSONObject jsonOb = new JSONObject(data);
//                        String avatar = jsonOb.optString("avatar", null);
//                        String userId = jsonOb.optString("userId", null);
//                        String isRankHide = jsonOb.optString("isRankHide", null);
//                        String token = jsonOb.optString("token", null);
//                        String name = jsonOb.optString("name", null);
//                        String type = jsonOb.optString("type", null);


//                        Json格式化
                        JsonParser jsonParsers = new JsonParser();
                        JsonObject jsonObjects = jsonParsers.parse(data).getAsJsonObject();
                        Gson gson = new GsonBuilder().setPrettyPrinting().create();
                        Log.e("index/feeList解密数据: ",gson.toJson(jsonObjects));
//                            System.out.println("QQQQQQQQQQQQQQQQQQEEEgetToken:解密数据:"+gson.toJson(jsonObjects));
                        runOnUiThread(new Runnable() {
                            @Override
                            public void run() {
                                textView13.setText(" \n recommendList: \n"+gson.toJson(jsonObjects));
                            }
                        });

                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                } catch (JSONException e) {
                    e.printStackTrace();
                }



                cacheVersion();
            }
        });


    }




    private void cacheVersion() {

        //第一步创建OKHttpClient
        OkHttpClient client = new OkHttpClient.Builder()
                .build();

        String UserAgentHUAWEI = "Mozilla/5.0 (Linux; U; Android 8.0.0; zh-CN; HUAWEI NXT-TL00 Build/HUAWEINXT-TL00) AppleWebKit/537.36 (KHTML, like Gecko) Version/4.0 Chrome/57.0.2987.108 UCBrowser/12.1.4.994 Mobile Safari/537.36";
        //第三步创建Rquest
        Request request = new Request.Builder()
                .url(base_api_url+"/tl/index/cache/version?appId=15")
                .addHeader("User-Agent", UserAgentHUAWEI)
                .get()
                .build();

        //第四步创建call回调对象
        final Call call = client.newCall(request);
        //第五步发起请求
        call.enqueue(new Callback() {
            @Override
            public void onFailure(Call call, IOException e) {
                Log.e("onFailure", e.getMessage());
            }

            @Override
            public void onResponse(Call call, Response response) throws IOException {
                final String result = response.body().string();



//                            System.out.println("QQQQQQQQQQQQQQQQQQEEEgetToken:解密数据:"+gson.toJson(jsonObjects));
                runOnUiThread(new Runnable() {
                    @Override
                    public void run() {
                        textView14.setText("cacheVersion: \n"+result);
                    }
                });




                indexRank();
//                Message message = new Message();
//                message.what = 1;
//                message.obj = result;
//                handler.sendMessage(message);
            }
        });

    }




    private void indexRank() {
        String token   ="voigjYbe13re6veih1NQkHx%2B8trIJihjYggIRIlf%2BRnHXE7LzZLA2zB7wyUvcgCoKv4Euc%2BtLWWQwN7x8jW8lVFvPWfxxKcYP2mk1LaVVYXcuYjIQxkE4dweNcYz6riX";
        String reqtoken="voigjYbe13re6veih1NQkHx%2B8trIJihjYggIRIlf%2BRnHXE7LzZLA2zB7wyUvcgCoKv4Euc%2BtLWWQwN7x8jW8lVFvPWfxxKcYP2mk1LaVVYXcuYjIQxkE4dweN";

        //第一步创建OKHttpClient
        OkHttpClient client = new OkHttpClient.Builder()
                .build();
        TreeMap m = new TreeMap();
//        m.put("pageNumber","1");
//        m.put("pageSize","20");
        JSONObject jsonObject = new JSONObject(m);
        String jsonStr = jsonObject.toString();
        RequestBody requestBodyJson =
                RequestBody.create(MediaType.parse("application/json; charset=UTF-8")
                        , jsonStr);

        ////默认普通提交表单MediaType.parse("application/x-www-form-urlencoded")
//        RequestBody requestBody = new  FormBody.Builder()
//                .add("pageNumber", "1")
//                .add("pageSize", "40")
//                .build();
        String UserAgentHUAWEI = "Mozilla/5.0 (Linux; U; Android 8.0.0; zh-CN; HUAWEI NXT-TL00 Build/HUAWEINXT-TL00) AppleWebKit/537.36 (KHTML, like Gecko) Version/4.0 Chrome/57.0.2987.108 UCBrowser/12.1.4.994 Mobile Safari/537.36";
        long currentTimeMillis= System.currentTimeMillis()/1000;
//        String data = "{\"bundle_id\":\"com.doecn.blmv\",\"token\":\"3b7a439549a63153594b5a14724400a6\",\"oauth_id\":\"b2c305bf92a9dc90af3eae369764e54a\",\"oauth_type\":\"android\",\"version\":\"3.1.5\",\"new_player\":\"fx\"}";
//        String datajia = DataJiaJieMi.m15641b("ljhlksslgkjfhlksuo8472rju6p2od03", data);
////        m.put("data", datajia);
//        String sign = MD5Util.m15777a(DataJiaJieMi.m15636a("data=" + datajia + "&timestamp=" + currentTimeMillis + "kihfks3kjdhfksjh3kdjfs745dkslfh4"));
//        Log.e("RRRRRRRRRRRRRRRRRRRRR2:",sign);
//        Log.e("RRRRRRRRRRRRRRRRRRRRR2:","fe0aa923ccce6b61ea9dfea83d16f962");

        m.put("timeStampStr", currentTimeMillis);
        m.put("randomStr", "NLC3IED5HGZGDLBV");
        m.put("deviceId", "A93745164B6B7FF3");
        StringBuilder sb = new StringBuilder();
        for(Object key:m.keySet()){//keySet获取map集合key的集合  然后在遍历key即可
            String str2 = (String) key;
            Object value = m.get(key);
            if (!TextUtils.equals("pageSize", str2) && !TextUtils.equals("pageNumber", str2) && value != null) {
                sb.append(str2);
                sb.append("=");
                sb.append(value);
                sb.append("&");
            }
        }

//        Log.e("RRRRRRRRRRRRRRRRRRsss1:",sb.toString());
        if (sb.indexOf("&") != -1) {
            sb.deleteCharAt(sb.lastIndexOf("&"));
        }
        Log.e("QQQQQQQQQQQQQ:openId:",Api.openId);
        Log.e("RRRRRRRRRRRRRRRRRRsss3:","8zy8nbs9lyddx02slcz8ypmwcr2tlu72"+ "_" +sb.toString().toUpperCase());
        String signMD5 = MD5Util.m15777a("8zy8nbs9lyddx02slcz8ypmwcr2tlu72"+ "_" + sb.toString().toUpperCase());


        //第三步创建Rquest
        Request request = new Request.Builder()
                .url(base_api_url+"/tl/statistic/indexRank")
                .addHeader("User-Agent", UserAgentHUAWEI)
                .addHeader("appId", "15")
                .addHeader("appKey", Api.zbInfo_app_key)//Baseinfo app_key
                .addHeader("deviceId", "A93745164B6B7FF3")
                .addHeader("deviceName", "MI9")
                .addHeader("deviceType", "android")
                .addHeader("openId", Api.zbUid)                     //Baseinfo zbUid
                .addHeader("osVersion", "5.1.1")
                .addHeader("randomStr", "NLC3IED5HGZGDLBV")
                .addHeader("sdkVersion", "3.6.0")
                .addHeader("sign", signMD5)
                .addHeader("timeStampStr", String.valueOf(currentTimeMillis))
                .addHeader("token", Api.Token.replaceAll("\\n\\r",""))      //getToken token
                .addHeader("userId", Api.openId)      //getToken  userId
                .post(requestBodyJson)
                .build();

        //第四步创建call回调对象
        final Call call = client.newCall(request);
        //第五步发起请求
        call.enqueue(new Callback() {
            @Override
            public void onFailure(Call call, IOException e) {
                Log.e("onFailure", e.getMessage());
            }

            @Override
            public void onResponse(Call call, Response response) throws IOException {
                final String result = response.body().string();
                Log.e("RRRRRRRRRRRRRRRRRRDDD:",result);




//                try {
//                    JSONObject jsonObject = new JSONObject(result);
//                    String datainfo = jsonObject.optString("data", null);
//                    JSONObject datajson = new JSONObject(datainfo);
//                    String uid = datajson.optString("data", null);
//                    String key = datajson.optString("key", null);
//                    System.out.println("QQQQQQQQQQQQQQQQQQEEEgetToken:result:"+result);
//                    System.out.println("QQQQQQQQQQQQQQQQQQEEEgetToken:Data:"+uid);
//                    System.out.println("QQQQQQQQQQQQQQQQQQEEEgetToken:key:"+key);
//                    try {
////                        String data=EncryptUtil.DESDecrypt(key,uid);
////                        System.out.println("QQQQQQQQQQQQQQQQQQEEEgetToken:jie:"+data);
////                        String ENCRYPT_FILE_KEY = "MIICdgIBADANBgkqhkiG9w0BAQEFAASCAmAwggJcAgEAAoGBAJ4BUmnAVmr+0JE7zL195q1QIg1NAW/zln54MjEM6qv45OpTB/jp2zRdw9i4kNPk/IjrOPYPh4dv4+YgYWQkVs0vzVnzuse9rbfoEKDFbze9pyo3EfLnrSUhe3dJp9BWwnq105/zFPkgbx7Qv5T25CMbLTfD0cFHvOAN/HEN/l0HAgMBAAECgYBnFse1dacsgfqEd3a6v5UsyNaexPpGF7C97SAaPqox798zP185OSMrBG5OTQU5KvLVRltQt4seg5M2xzOjyc3TY4/XGZIQtRA35Sovx/s+NvSy6VD+L5SEJ4r8/SXR8mXKJfxKVg8jNOcWiRR4VuQmIozzPEFqZH9qIVJcVjWt0QJBAONHlIRN4OVFzsC3hhc1yv2vYZzzjXcTw8np9wlx1Qjup3rzVhbsAd1KXqpFCTZYlqSfrudDSwQCEXaFyu32uukCQQCx+LyJOoNbnMbPSkZOoQkQfPjgHqy0yAhqiNKT7ciIVyREFmpbB1Q9ptQWDmMwEBb2ksTBNCrgUOX/IE5KsYJvAkEA3Wz6Y5+gEJ7fHGBwUiKFXnxEZG3gD/gAkrHPjLMLMwWXw7BY2kIaWua+rbJOlFTghwhPlV25MvF04/zbRNVRKQJAE5Lv6Yft+p17oEDjCrLbdFzKYpv9EsUNZ+o0fuCgNZ6f9n0gpXJg6Yb3vJVIg3jBjc0Gptk9/f3nze+XrM9pMQJAQ2EroFmPUTuv86Ghwdjnh0z4DnJkr60a6ccoNiqNZpmTAND6og99djzJqGWFHGDGS/JLfbiVdafzj6QZ5TQBzQ==";
////                        String keyc=EncryptUtil.RSADecrypt(ENCRYPT_FILE_KEY, key);
////                        System.out.println("QQQQQQQQQQQQQQQQQQEEEgetToken:keyc:"+keyc);
//                        //获取密钥
//                        String getKey=EncryptUtil.RSADecrypt( Api.ENCRYPT_FILE_KEY,key);
////                        System.out.println("QQQQQQQQQQQQQQQQQQEEEgetToken:密钥:"+getKey);
//                        getKey=getKey.substring(0,getKey.lastIndexOf("-")+1);
//                        System.out.println("QQQQQQQQQQQQQQQQQQEEEgetToken:密钥:"+getKey);
//                        //解密
//                        String data=EncryptUtil.DESDecrypt(getKey,uid.trim().replaceAll("\\n\\r",""));
//                        System.out.println("QQQQQQQQQQQQQQQQQQEEEgetToken:解密数据:"+data);

//                        JSONObject jsonOb = new JSONObject(data);
//                        String avatar = jsonOb.optString("avatar", null);
//                        String userId = jsonOb.optString("userId", null);
//                        String isRankHide = jsonOb.optString("isRankHide", null);
//                        String token = jsonOb.optString("token", null);
//                        String name = jsonOb.optString("name", null);
//                        String type = jsonOb.optString("type", null);


//                        Json格式化
                        JsonParser jsonParsers = new JsonParser();
                        JsonObject jsonObjects = jsonParsers.parse(result).getAsJsonObject();
                        Gson gson = new GsonBuilder().setPrettyPrinting().create();
                        Log.e("index/feeList解密数据: ",gson.toJson(jsonObjects));
//                            System.out.println("QQQQQQQQQQQQQQQQQQEEEgetToken:解密数据:"+gson.toJson(jsonObjects));
                        runOnUiThread(new Runnable() {
                            @Override
                            public void run() {
                                textView15.setText(" \n indexRank: \n"+gson.toJson(jsonObjects));
                            }
                        });

//                    } catch (Exception e) {
//                        e.printStackTrace();
//                    }
//                } catch (JSONException e) {
//                    e.printStackTrace();
//                }



                recommendList2();
            }
        });


    }






    private void recommendList2() {
        String token   ="voigjYbe13re6veih1NQkHx%2B8trIJihjYggIRIlf%2BRnHXE7LzZLA2zB7wyUvcgCoKv4Euc%2BtLWWQwN7x8jW8lVFvPWfxxKcYP2mk1LaVVYXcuYjIQxkE4dweNcYz6riX";
        String reqtoken="voigjYbe13re6veih1NQkHx%2B8trIJihjYggIRIlf%2BRnHXE7LzZLA2zB7wyUvcgCoKv4Euc%2BtLWWQwN7x8jW8lVFvPWfxxKcYP2mk1LaVVYXcuYjIQxkE4dweN";

        //第一步创建OKHttpClient
        OkHttpClient client = new OkHttpClient.Builder()
                .build();
        TreeMap m = new TreeMap();
        m.put("pageNumber","1");
        m.put("pageSize","20");
        JSONObject jsonObject = new JSONObject(m);
        String jsonStr = jsonObject.toString();
        RequestBody requestBodyJson =
                RequestBody.create(MediaType.parse("application/json; charset=UTF-8")
                        , jsonStr);

        ////默认普通提交表单MediaType.parse("application/x-www-form-urlencoded")
//        RequestBody requestBody = new  FormBody.Builder()
//                .add("pageNumber", "1")
//                .add("pageSize", "40")
//                .build();
        String UserAgentHUAWEI = "Mozilla/5.0 (Linux; U; Android 8.0.0; zh-CN; HUAWEI NXT-TL00 Build/HUAWEINXT-TL00) AppleWebKit/537.36 (KHTML, like Gecko) Version/4.0 Chrome/57.0.2987.108 UCBrowser/12.1.4.994 Mobile Safari/537.36";
        long currentTimeMillis= System.currentTimeMillis()/1000;
//        String data = "{\"bundle_id\":\"com.doecn.blmv\",\"token\":\"3b7a439549a63153594b5a14724400a6\",\"oauth_id\":\"b2c305bf92a9dc90af3eae369764e54a\",\"oauth_type\":\"android\",\"version\":\"3.1.5\",\"new_player\":\"fx\"}";
//        String datajia = DataJiaJieMi.m15641b("ljhlksslgkjfhlksuo8472rju6p2od03", data);
////        m.put("data", datajia);
//        String sign = MD5Util.m15777a(DataJiaJieMi.m15636a("data=" + datajia + "&timestamp=" + currentTimeMillis + "kihfks3kjdhfksjh3kdjfs745dkslfh4"));
//        Log.e("RRRRRRRRRRRRRRRRRRRRR2:",sign);
//        Log.e("RRRRRRRRRRRRRRRRRRRRR2:","fe0aa923ccce6b61ea9dfea83d16f962");

        m.put("timeStampStr", currentTimeMillis);
        m.put("randomStr", "NLC3IED5HGZGDLBV");
        m.put("deviceId", "A93745164B6B7FF3");
        StringBuilder sb = new StringBuilder();
        for(Object key:m.keySet()){//keySet获取map集合key的集合  然后在遍历key即可
            String str2 = (String) key;
            Object value = m.get(key);
            if (!TextUtils.equals("pageSize", str2) && !TextUtils.equals("pageNumber", str2) && value != null) {
                sb.append(str2);
                sb.append("=");
                sb.append(value);
                sb.append("&");
            }
        }

//        Log.e("RRRRRRRRRRRRRRRRRRsss1:",sb.toString());
        if (sb.indexOf("&") != -1) {
            sb.deleteCharAt(sb.lastIndexOf("&"));
        }
        Log.e("QQQQQQQQQQQQQ:openId:",Api.openId);
        Log.e("RRRRRRRRRRRRRRRRRRsss3:","8zy8nbs9lyddx02slcz8ypmwcr2tlu72"+ "_" +sb.toString().toUpperCase());
        String signMD5 = MD5Util.m15777a("8zy8nbs9lyddx02slcz8ypmwcr2tlu72"+ "_" + sb.toString().toUpperCase());


        //第三步创建Rquest
        Request request = new Request.Builder()
                .url(base_api_url+"/tl/index/recommendList")
                .addHeader("User-Agent", UserAgentHUAWEI)
                .addHeader("appId", "15")
                .addHeader("appKey", Api.zbInfo_app_key)//Baseinfo app_key
                .addHeader("deviceId", "A93745164B6B7FF3")
                .addHeader("deviceName", "MI9")
                .addHeader("deviceType", "android")
                .addHeader("openId", Api.zbUid)                     //Baseinfo zbUid
                .addHeader("osVersion", "5.1.1")
                .addHeader("randomStr", "NLC3IED5HGZGDLBV")
                .addHeader("sdkVersion", "3.6.0")
                .addHeader("sign", signMD5)
                .addHeader("timeStampStr", String.valueOf(currentTimeMillis))
                .addHeader("token", Api.Token.replaceAll("\\n\\r",""))      //getToken token
                .addHeader("userId", Api.openId)      //getToken  userId
                .post(requestBodyJson)
                .build();

        //第四步创建call回调对象
        final Call call = client.newCall(request);
        //第五步发起请求
        call.enqueue(new Callback() {
            @Override
            public void onFailure(Call call, IOException e) {
                Log.e("onFailure", e.getMessage());
            }

            @Override
            public void onResponse(Call call, Response response) throws IOException {
                final String result = response.body().string();
                Log.e("RRRRRRRRRRRRRRRRRRDDD:",result);




                try {
                    JSONObject jsonObject = new JSONObject(result);
                    String datainfo = jsonObject.optString("data", null);
                    JSONObject datajson = new JSONObject(datainfo);
                    String uid = datajson.optString("data", null);
                    String key = datajson.optString("key", null);
                    System.out.println("QQQQQQQQQQQQQQQQQQEEEgetToken:result:"+result);
                    System.out.println("QQQQQQQQQQQQQQQQQQEEEgetToken:Data:"+uid);
                    System.out.println("QQQQQQQQQQQQQQQQQQEEEgetToken:key:"+key);
                    try {
//                        String data=EncryptUtil.DESDecrypt(key,uid);
//                        System.out.println("QQQQQQQQQQQQQQQQQQEEEgetToken:jie:"+data);
//                        String ENCRYPT_FILE_KEY = "MIICdgIBADANBgkqhkiG9w0BAQEFAASCAmAwggJcAgEAAoGBAJ4BUmnAVmr+0JE7zL195q1QIg1NAW/zln54MjEM6qv45OpTB/jp2zRdw9i4kNPk/IjrOPYPh4dv4+YgYWQkVs0vzVnzuse9rbfoEKDFbze9pyo3EfLnrSUhe3dJp9BWwnq105/zFPkgbx7Qv5T25CMbLTfD0cFHvOAN/HEN/l0HAgMBAAECgYBnFse1dacsgfqEd3a6v5UsyNaexPpGF7C97SAaPqox798zP185OSMrBG5OTQU5KvLVRltQt4seg5M2xzOjyc3TY4/XGZIQtRA35Sovx/s+NvSy6VD+L5SEJ4r8/SXR8mXKJfxKVg8jNOcWiRR4VuQmIozzPEFqZH9qIVJcVjWt0QJBAONHlIRN4OVFzsC3hhc1yv2vYZzzjXcTw8np9wlx1Qjup3rzVhbsAd1KXqpFCTZYlqSfrudDSwQCEXaFyu32uukCQQCx+LyJOoNbnMbPSkZOoQkQfPjgHqy0yAhqiNKT7ciIVyREFmpbB1Q9ptQWDmMwEBb2ksTBNCrgUOX/IE5KsYJvAkEA3Wz6Y5+gEJ7fHGBwUiKFXnxEZG3gD/gAkrHPjLMLMwWXw7BY2kIaWua+rbJOlFTghwhPlV25MvF04/zbRNVRKQJAE5Lv6Yft+p17oEDjCrLbdFzKYpv9EsUNZ+o0fuCgNZ6f9n0gpXJg6Yb3vJVIg3jBjc0Gptk9/f3nze+XrM9pMQJAQ2EroFmPUTuv86Ghwdjnh0z4DnJkr60a6ccoNiqNZpmTAND6og99djzJqGWFHGDGS/JLfbiVdafzj6QZ5TQBzQ==";
//                        String keyc=EncryptUtil.RSADecrypt(ENCRYPT_FILE_KEY, key);
//                        System.out.println("QQQQQQQQQQQQQQQQQQEEEgetToken:keyc:"+keyc);
                        //获取密钥
                        String getKey=EncryptUtil.RSADecrypt( Api.ENCRYPT_FILE_KEY,key);
//                        System.out.println("QQQQQQQQQQQQQQQQQQEEEgetToken:密钥:"+getKey);
                        getKey=getKey.substring(0,getKey.lastIndexOf("-")+1);
                        System.out.println("QQQQQQQQQQQQQQQQQQEEEgetToken:密钥:"+getKey);
                        //解密
                        String data=EncryptUtil.DESDecrypt(getKey,uid.trim().replaceAll("\\n\\r",""));
//                        System.out.println("QQQQQQQQQQQQQQQQQQEEEgetToken:解密数据:"+data);

//                        JSONObject jsonOb = new JSONObject(data);
//                        String avatar = jsonOb.optString("avatar", null);
//                        String userId = jsonOb.optString("userId", null);
//                        String isRankHide = jsonOb.optString("isRankHide", null);
//                        String token = jsonOb.optString("token", null);
//                        String name = jsonOb.optString("name", null);
//                        String type = jsonOb.optString("type", null);


//                        Json格式化
                        JsonParser jsonParsers = new JsonParser();
                        JsonObject jsonObjects = jsonParsers.parse(data).getAsJsonObject();
                        Gson gson = new GsonBuilder().setPrettyPrinting().create();
                        Log.e("index/feeList解密数据: ",gson.toJson(jsonObjects));
//                            System.out.println("QQQQQQQQQQQQQQQQQQEEEgetToken:解密数据:"+gson.toJson(jsonObjects));
                        runOnUiThread(new Runnable() {
                            @Override
                            public void run() {
                                textView16.setText(" \n recommendList2: \n"+gson.toJson(jsonObjects));
                            }
                        });

                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                } catch (JSONException e) {
                    e.printStackTrace();
                }



                indexRank2();
            }
        });


    }





    private void indexRank2() {
        String token   ="voigjYbe13re6veih1NQkHx%2B8trIJihjYggIRIlf%2BRnHXE7LzZLA2zB7wyUvcgCoKv4Euc%2BtLWWQwN7x8jW8lVFvPWfxxKcYP2mk1LaVVYXcuYjIQxkE4dweNcYz6riX";
        String reqtoken="voigjYbe13re6veih1NQkHx%2B8trIJihjYggIRIlf%2BRnHXE7LzZLA2zB7wyUvcgCoKv4Euc%2BtLWWQwN7x8jW8lVFvPWfxxKcYP2mk1LaVVYXcuYjIQxkE4dweN";

        //第一步创建OKHttpClient
        OkHttpClient client = new OkHttpClient.Builder()
                .build();
        TreeMap m = new TreeMap();
//        m.put("pageNumber","1");
//        m.put("pageSize","20");
        JSONObject jsonObject = new JSONObject(m);
        String jsonStr = jsonObject.toString();
        RequestBody requestBodyJson =
                RequestBody.create(MediaType.parse("application/json; charset=UTF-8")
                        , jsonStr);

        ////默认普通提交表单MediaType.parse("application/x-www-form-urlencoded")
//        RequestBody requestBody = new  FormBody.Builder()
//                .add("pageNumber", "1")
//                .add("pageSize", "40")
//                .build();
        String UserAgentHUAWEI = "Mozilla/5.0 (Linux; U; Android 8.0.0; zh-CN; HUAWEI NXT-TL00 Build/HUAWEINXT-TL00) AppleWebKit/537.36 (KHTML, like Gecko) Version/4.0 Chrome/57.0.2987.108 UCBrowser/12.1.4.994 Mobile Safari/537.36";
        long currentTimeMillis= System.currentTimeMillis()/1000;
//        String data = "{\"bundle_id\":\"com.doecn.blmv\",\"token\":\"3b7a439549a63153594b5a14724400a6\",\"oauth_id\":\"b2c305bf92a9dc90af3eae369764e54a\",\"oauth_type\":\"android\",\"version\":\"3.1.5\",\"new_player\":\"fx\"}";
//        String datajia = DataJiaJieMi.m15641b("ljhlksslgkjfhlksuo8472rju6p2od03", data);
////        m.put("data", datajia);
//        String sign = MD5Util.m15777a(DataJiaJieMi.m15636a("data=" + datajia + "&timestamp=" + currentTimeMillis + "kihfks3kjdhfksjh3kdjfs745dkslfh4"));
//        Log.e("RRRRRRRRRRRRRRRRRRRRR2:",sign);
//        Log.e("RRRRRRRRRRRRRRRRRRRRR2:","fe0aa923ccce6b61ea9dfea83d16f962");

        m.put("timeStampStr", currentTimeMillis);
        m.put("randomStr", "NLC3IED5HGZGDLBV");
        m.put("deviceId", "A93745164B6B7FF3");
        StringBuilder sb = new StringBuilder();
        for(Object key:m.keySet()){//keySet获取map集合key的集合  然后在遍历key即可
            String str2 = (String) key;
            Object value = m.get(key);
            if (!TextUtils.equals("pageSize", str2) && !TextUtils.equals("pageNumber", str2) && value != null) {
                sb.append(str2);
                sb.append("=");
                sb.append(value);
                sb.append("&");
            }
        }

//        Log.e("RRRRRRRRRRRRRRRRRRsss1:",sb.toString());
        if (sb.indexOf("&") != -1) {
            sb.deleteCharAt(sb.lastIndexOf("&"));
        }
        Log.e("QQQQQQQQQQQQQ:openId:",Api.openId);
        Log.e("RRRRRRRRRRRRRRRRRRsss3:","8zy8nbs9lyddx02slcz8ypmwcr2tlu72"+ "_" +sb.toString().toUpperCase());
        String signMD5 = MD5Util.m15777a("8zy8nbs9lyddx02slcz8ypmwcr2tlu72"+ "_" + sb.toString().toUpperCase());


        //第三步创建Rquest
        Request request = new Request.Builder()
                .url(base_api_url+"/tl/statistic/indexRank")
                .addHeader("User-Agent", UserAgentHUAWEI)
                .addHeader("appId", "15")
                .addHeader("appKey", Api.zbInfo_app_key)//Baseinfo app_key
                .addHeader("deviceId", "A93745164B6B7FF3")
                .addHeader("deviceName", "MI9")
                .addHeader("deviceType", "android")
                .addHeader("openId", Api.zbUid)                     //Baseinfo zbUid
                .addHeader("osVersion", "5.1.1")
                .addHeader("randomStr", "NLC3IED5HGZGDLBV")
                .addHeader("sdkVersion", "3.6.0")
                .addHeader("sign", signMD5)
                .addHeader("timeStampStr", String.valueOf(currentTimeMillis))
                .addHeader("token", Api.Token.replaceAll("\\n\\r",""))      //getToken token
                .addHeader("userId", Api.openId)      //getToken  userId
                .post(requestBodyJson)
                .build();

        //第四步创建call回调对象
        final Call call = client.newCall(request);
        //第五步发起请求
        call.enqueue(new Callback() {
            @Override
            public void onFailure(Call call, IOException e) {
                Log.e("onFailure", e.getMessage());
            }

            @Override
            public void onResponse(Call call, Response response) throws IOException {
                final String result = response.body().string();


                try {
                    JSONObject jsonObject = new JSONObject(result);
                    String datainfo = jsonObject.optString("data", null);
                    JSONObject datajson = new JSONObject(datainfo);
                    String uid = datajson.optString("data", null);
                    String key = datajson.optString("key", null);
                    try {

                        //获取密钥
                        String getKey=EncryptUtil.RSADecrypt( Api.ENCRYPT_FILE_KEY,key);
//                        System.out.println("QQQQQQQQQQQQQQQQQQEEEgetToken:密钥:"+getKey);
                        getKey=getKey.substring(0,getKey.lastIndexOf("-")+1);
                        System.out.println("QQQQQQQQQQQQQQQQQQEEEgetToken:密钥:"+getKey);
                        //解密
                        String data=EncryptUtil.DESDecrypt(getKey,uid.trim().replaceAll("\\n\\r",""));
                        data = data.replaceAll("[,]","");


//                        Json格式化
                        JsonParser jsonParsers = new JsonParser();
                        JsonObject jsonObjects = jsonParsers.parse(data).getAsJsonObject();
                        Gson gson = new GsonBuilder().setPrettyPrinting().create();
                        Log.e("index/feeList解密数据: ",gson.toJson(jsonObjects));
//                            System.out.println("QQQQQQQQQQQQQQQQQQEEEgetToken:解密数据:"+gson.toJson(jsonObjects));
                        runOnUiThread(new Runnable() {
                            @Override
                            public void run() {
                                textView17.setText(" \n indexRank2: \n"+gson.toJson(jsonObjects));
                            }
                        });

                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                } catch (JSONException e) {
                    e.printStackTrace();
                }



                advList();
            }
        });


    }





    private void advList() {
        String token   ="voigjYbe13re6veih1NQkHx%2B8trIJihjYggIRIlf%2BRnHXE7LzZLA2zB7wyUvcgCoKv4Euc%2BtLWWQwN7x8jW8lVFvPWfxxKcYP2mk1LaVVYXcuYjIQxkE4dweNcYz6riX";
        String reqtoken="voigjYbe13re6veih1NQkHx%2B8trIJihjYggIRIlf%2BRnHXE7LzZLA2zB7wyUvcgCoKv4Euc%2BtLWWQwN7x8jW8lVFvPWfxxKcYP2mk1LaVVYXcuYjIQxkE4dweN";

        //第一步创建OKHttpClient
        OkHttpClient client = new OkHttpClient.Builder()
                .build();
        TreeMap m = new TreeMap();
        m.put("id","1");
//        m.put("pageSize","20");
        JSONObject jsonObject = new JSONObject(m);
        String jsonStr = jsonObject.toString();
        RequestBody requestBodyJson =
                RequestBody.create(MediaType.parse("application/json; charset=UTF-8")
                        , jsonStr);

        ////默认普通提交表单MediaType.parse("application/x-www-form-urlencoded")
//        RequestBody requestBody = new  FormBody.Builder()
//                .add("pageNumber", "1")
//                .add("pageSize", "40")
//                .build();
        String UserAgentHUAWEI = "Mozilla/5.0 (Linux; U; Android 8.0.0; zh-CN; HUAWEI NXT-TL00 Build/HUAWEINXT-TL00) AppleWebKit/537.36 (KHTML, like Gecko) Version/4.0 Chrome/57.0.2987.108 UCBrowser/12.1.4.994 Mobile Safari/537.36";
        long currentTimeMillis= System.currentTimeMillis()/1000;
//        String data = "{\"bundle_id\":\"com.doecn.blmv\",\"token\":\"3b7a439549a63153594b5a14724400a6\",\"oauth_id\":\"b2c305bf92a9dc90af3eae369764e54a\",\"oauth_type\":\"android\",\"version\":\"3.1.5\",\"new_player\":\"fx\"}";
//        String datajia = DataJiaJieMi.m15641b("ljhlksslgkjfhlksuo8472rju6p2od03", data);
////        m.put("data", datajia);
//        String sign = MD5Util.m15777a(DataJiaJieMi.m15636a("data=" + datajia + "&timestamp=" + currentTimeMillis + "kihfks3kjdhfksjh3kdjfs745dkslfh4"));
//        Log.e("RRRRRRRRRRRRRRRRRRRRR2:",sign);
//        Log.e("RRRRRRRRRRRRRRRRRRRRR2:","fe0aa923ccce6b61ea9dfea83d16f962");

        m.put("timeStampStr", currentTimeMillis);
        m.put("randomStr", "NLC3IED5HGZGDLBV");
        m.put("deviceId", "A93745164B6B7FF3");
        StringBuilder sb = new StringBuilder();
        for(Object key:m.keySet()){//keySet获取map集合key的集合  然后在遍历key即可
            String str2 = (String) key;
            Object value = m.get(key);
            if (!TextUtils.equals("pageSize", str2) && !TextUtils.equals("pageNumber", str2) && value != null) {
                sb.append(str2);
                sb.append("=");
                sb.append(value);
                sb.append("&");
            }
        }

//        Log.e("RRRRRRRRRRRRRRRRRRsss1:",sb.toString());
        if (sb.indexOf("&") != -1) {
            sb.deleteCharAt(sb.lastIndexOf("&"));
        }
        Log.e("QQQQQQQQQQQQQ:openId:",Api.openId);
        Log.e("RRRRRRRRRRRRRRRRRRsss3:","8zy8nbs9lyddx02slcz8ypmwcr2tlu72"+ "_" +sb.toString().toUpperCase());
        String signMD5 = MD5Util.m15777a("8zy8nbs9lyddx02slcz8ypmwcr2tlu72"+ "_" + sb.toString().toUpperCase());


        //第三步创建Rquest
        Request request = new Request.Builder()
                .url(base_api_url+"/tl/index/adv/list")
                .addHeader("User-Agent", UserAgentHUAWEI)
                .addHeader("appId", "15")
                .addHeader("appKey", Api.zbInfo_app_key)//Baseinfo app_key
                .addHeader("deviceId", "A93745164B6B7FF3")
                .addHeader("deviceName", "MI9")
                .addHeader("deviceType", "android")
                .addHeader("openId", Api.zbUid)                     //Baseinfo zbUid
                .addHeader("osVersion", "5.1.1")
                .addHeader("randomStr", "NLC3IED5HGZGDLBV")
                .addHeader("sdkVersion", "3.6.0")
                .addHeader("sign", signMD5)
                .addHeader("timeStampStr", String.valueOf(currentTimeMillis))
                .addHeader("token", Api.Token.replaceAll("\\n\\r",""))      //getToken token
                .addHeader("userId", Api.openId)      //getToken  userId
                .post(requestBodyJson)
                .build();

        //第四步创建call回调对象
        final Call call = client.newCall(request);
        //第五步发起请求
        call.enqueue(new Callback() {
            @Override
            public void onFailure(Call call, IOException e) {
                Log.e("onFailure", e.getMessage());
            }

            @Override
            public void onResponse(Call call, Response response) throws IOException {
                final String result = response.body().string();
                Log.e("RRRRRRRRRRRRRRRRRRDDD:",result);


                try {
                    JSONObject jsonObject = new JSONObject(result);
                    String datainfo = jsonObject.optString("data", null);
                    JSONObject datajson = new JSONObject(datainfo);
                    String uid = datajson.optString("data", null);
                    String key = datajson.optString("key", null);

                    try {
                        //获取密钥
                        String getKey=EncryptUtil.RSADecrypt( Api.ENCRYPT_FILE_KEY,key);
//                        System.out.println("QQQQQQQQQQQQQQQQQQEEEgetToken:密钥:"+getKey);
                        getKey=getKey.substring(0,getKey.lastIndexOf("-")+1);

                        //解密
                        String data=EncryptUtil.DESDecrypt(getKey,uid.trim().replaceAll("\\n\\r",""));
                        Log.e("################",data);

//                        Json格式化
                        JsonParser jsonParsers = new JsonParser();
                        JsonObject jsonObjects = jsonParsers.parse(data).getAsJsonObject();
                        Gson gson = new GsonBuilder().setPrettyPrinting().create();
                        Log.e("index/feeList解密数据: ",gson.toJson(jsonObjects));
//                            System.out.println("QQQQQQQQQQQQQQQQQQEEEgetToken:解密数据:"+gson.toJson(jsonObjects));
                        runOnUiThread(new Runnable() {
                            @Override
                            public void run() {
                                textView18.setText(" \n advList: \n"+gson.toJson(jsonObjects));
                            }
                        });

                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                } catch (JSONException e) {
                    e.printStackTrace();
                }



                followAnchorList();
            }
        });


    }


    private void followAnchorList() {
        String token   ="voigjYbe13re6veih1NQkHx%2B8trIJihjYggIRIlf%2BRnHXE7LzZLA2zB7wyUvcgCoKv4Euc%2BtLWWQwN7x8jW8lVFvPWfxxKcYP2mk1LaVVYXcuYjIQxkE4dweNcYz6riX";
        String reqtoken="voigjYbe13re6veih1NQkHx%2B8trIJihjYggIRIlf%2BRnHXE7LzZLA2zB7wyUvcgCoKv4Euc%2BtLWWQwN7x8jW8lVFvPWfxxKcYP2mk1LaVVYXcuYjIQxkE4dweN";

        //第一步创建OKHttpClient
        OkHttpClient client = new OkHttpClient.Builder()
                .build();
        TreeMap m = new TreeMap();
        m.put("pageNumber","1");
        m.put("pageSize","20");
        JSONObject jsonObject = new JSONObject(m);
        String jsonStr = jsonObject.toString();
        RequestBody requestBodyJson =
                RequestBody.create(MediaType.parse("application/json; charset=UTF-8")
                        , jsonStr);

        ////默认普通提交表单MediaType.parse("application/x-www-form-urlencoded")
//        RequestBody requestBody = new  FormBody.Builder()
//                .add("pageNumber", "1")
//                .add("pageSize", "40")
//                .build();
        String UserAgentHUAWEI = "Mozilla/5.0 (Linux; U; Android 8.0.0; zh-CN; HUAWEI NXT-TL00 Build/HUAWEINXT-TL00) AppleWebKit/537.36 (KHTML, like Gecko) Version/4.0 Chrome/57.0.2987.108 UCBrowser/12.1.4.994 Mobile Safari/537.36";
        long currentTimeMillis= System.currentTimeMillis()/1000;
//        String data = "{\"bundle_id\":\"com.doecn.blmv\",\"token\":\"3b7a439549a63153594b5a14724400a6\",\"oauth_id\":\"b2c305bf92a9dc90af3eae369764e54a\",\"oauth_type\":\"android\",\"version\":\"3.1.5\",\"new_player\":\"fx\"}";
//        String datajia = DataJiaJieMi.m15641b("ljhlksslgkjfhlksuo8472rju6p2od03", data);
////        m.put("data", datajia);
//        String sign = MD5Util.m15777a(DataJiaJieMi.m15636a("data=" + datajia + "&timestamp=" + currentTimeMillis + "kihfks3kjdhfksjh3kdjfs745dkslfh4"));
//        Log.e("RRRRRRRRRRRRRRRRRRRRR2:",sign);
//        Log.e("RRRRRRRRRRRRRRRRRRRRR2:","fe0aa923ccce6b61ea9dfea83d16f962");

        m.put("timeStampStr", currentTimeMillis);
        m.put("randomStr", "NLC3IED5HGZGDLBV");
        m.put("deviceId", "A93745164B6B7FF3");
        StringBuilder sb = new StringBuilder();
        for(Object key:m.keySet()){//keySet获取map集合key的集合  然后在遍历key即可
            String str2 = (String) key;
            Object value = m.get(key);
            if (!TextUtils.equals("pageSize", str2) && !TextUtils.equals("pageNumber", str2) && value != null) {
                sb.append(str2);
                sb.append("=");
                sb.append(value);
                sb.append("&");
            }
        }

//        Log.e("RRRRRRRRRRRRRRRRRRsss1:",sb.toString());
        if (sb.indexOf("&") != -1) {
            sb.deleteCharAt(sb.lastIndexOf("&"));
        }
        Log.e("QQQQQQQQQQQQQ:openId:",Api.openId);
        Log.e("RRRRRRRRRRRRRRRRRRsss3:","8zy8nbs9lyddx02slcz8ypmwcr2tlu72"+ "_" +sb.toString().toUpperCase());
        String signMD5 = MD5Util.m15777a("8zy8nbs9lyddx02slcz8ypmwcr2tlu72"+ "_" + sb.toString().toUpperCase());


        //第三步创建Rquest
        Request request = new Request.Builder()
                .url(base_api_url+"/tl/follow/mobile/follow/followAnchorList")
                .addHeader("User-Agent", UserAgentHUAWEI)
                .addHeader("appId", "15")
                .addHeader("appKey", Api.zbInfo_app_key)//Baseinfo app_key
                .addHeader("deviceId", "A93745164B6B7FF3")
                .addHeader("deviceName", "MI9")
                .addHeader("deviceType", "android")
                .addHeader("openId", Api.zbUid)                     //Baseinfo zbUid
                .addHeader("osVersion", "5.1.1")
                .addHeader("randomStr", "NLC3IED5HGZGDLBV")
                .addHeader("sdkVersion", "3.6.0")
                .addHeader("sign", signMD5)
                .addHeader("timeStampStr", String.valueOf(currentTimeMillis))
                .addHeader("token", Api.Token.replaceAll("\\n\\r",""))      //getToken token
                .addHeader("userId", Api.openId)      //getToken  userId
                .post(requestBodyJson)
                .build();

        //第四步创建call回调对象
        final Call call = client.newCall(request);
        //第五步发起请求
        call.enqueue(new Callback() {
            @Override
            public void onFailure(Call call, IOException e) {
                Log.e("onFailure", e.getMessage());
            }

            @Override
            public void onResponse(Call call, Response response) throws IOException {
                final String result = response.body().string();
                Log.e("RRRRRRRRRRRRRRRRRRDDD:",result);




//                try {
//                    JSONObject jsonObject = new JSONObject(result);
//                    String datainfo = jsonObject.optString("data", null);
//                    JSONObject datajson = new JSONObject(datainfo);
//                    String uid = datajson.optString("data", null);
//                    String key = datajson.optString("key", null);
//                    System.out.println("QQQQQQQQQQQQQQQQQQEEEgetToken:result:"+result);
//                    System.out.println("QQQQQQQQQQQQQQQQQQEEEgetToken:Data:"+uid);
//                    System.out.println("QQQQQQQQQQQQQQQQQQEEEgetToken:key:"+key);
//                    try {
//                        String data=EncryptUtil.DESDecrypt(key,uid);
//                        System.out.println("QQQQQQQQQQQQQQQQQQEEEgetToken:jie:"+data);
//                        String ENCRYPT_FILE_KEY = "MIICdgIBADANBgkqhkiG9w0BAQEFAASCAmAwggJcAgEAAoGBAJ4BUmnAVmr+0JE7zL195q1QIg1NAW/zln54MjEM6qv45OpTB/jp2zRdw9i4kNPk/IjrOPYPh4dv4+YgYWQkVs0vzVnzuse9rbfoEKDFbze9pyo3EfLnrSUhe3dJp9BWwnq105/zFPkgbx7Qv5T25CMbLTfD0cFHvOAN/HEN/l0HAgMBAAECgYBnFse1dacsgfqEd3a6v5UsyNaexPpGF7C97SAaPqox798zP185OSMrBG5OTQU5KvLVRltQt4seg5M2xzOjyc3TY4/XGZIQtRA35Sovx/s+NvSy6VD+L5SEJ4r8/SXR8mXKJfxKVg8jNOcWiRR4VuQmIozzPEFqZH9qIVJcVjWt0QJBAONHlIRN4OVFzsC3hhc1yv2vYZzzjXcTw8np9wlx1Qjup3rzVhbsAd1KXqpFCTZYlqSfrudDSwQCEXaFyu32uukCQQCx+LyJOoNbnMbPSkZOoQkQfPjgHqy0yAhqiNKT7ciIVyREFmpbB1Q9ptQWDmMwEBb2ksTBNCrgUOX/IE5KsYJvAkEA3Wz6Y5+gEJ7fHGBwUiKFXnxEZG3gD/gAkrHPjLMLMwWXw7BY2kIaWua+rbJOlFTghwhPlV25MvF04/zbRNVRKQJAE5Lv6Yft+p17oEDjCrLbdFzKYpv9EsUNZ+o0fuCgNZ6f9n0gpXJg6Yb3vJVIg3jBjc0Gptk9/f3nze+XrM9pMQJAQ2EroFmPUTuv86Ghwdjnh0z4DnJkr60a6ccoNiqNZpmTAND6og99djzJqGWFHGDGS/JLfbiVdafzj6QZ5TQBzQ==";
//                        String keyc=EncryptUtil.RSADecrypt(ENCRYPT_FILE_KEY, key);
//                        System.out.println("QQQQQQQQQQQQQQQQQQEEEgetToken:keyc:"+keyc);
                        //获取密钥
//                        String getKey=EncryptUtil.RSADecrypt( Api.ENCRYPT_FILE_KEY,key);
////                        System.out.println("QQQQQQQQQQQQQQQQQQEEEgetToken:密钥:"+getKey);
//                        getKey=getKey.substring(0,getKey.lastIndexOf("-")+1);
//                        System.out.println("QQQQQQQQQQQQQQQQQQEEEgetToken:密钥:"+getKey);
//                        //解密
//                        String data=EncryptUtil.DESDecrypt(getKey,uid.trim().replaceAll("\\n\\r",""));
//                        System.out.println("QQQQQQQQQQQQQQQQQQEEEgetToken:解密数据:"+data);

//                        JSONObject jsonOb = new JSONObject(data);
//                        String avatar = jsonOb.optString("avatar", null);
//                        String userId = jsonOb.optString("userId", null);
//                        String isRankHide = jsonOb.optString("isRankHide", null);
//                        String token = jsonOb.optString("token", null);
//                        String name = jsonOb.optString("name", null);
//                        String type = jsonOb.optString("type", null);


//                        Json格式化
                        JsonParser jsonParsers = new JsonParser();
                        JsonObject jsonObjects = jsonParsers.parse(result).getAsJsonObject();
                        Gson gson = new GsonBuilder().setPrettyPrinting().create();
                        Log.e("index/feeList解密数据: ",gson.toJson(jsonObjects));
//                            System.out.println("QQQQQQQQQQQQQQQQQQEEEgetToken:解密数据:"+gson.toJson(jsonObjects));
                        runOnUiThread(new Runnable() {
                            @Override
                            public void run() {
                                textView19.setText(" \n followAnchorList: \n"+gson.toJson(jsonObjects));
                            }
                        });

//                    } catch (Exception e) {
//                        e.printStackTrace();
//                    }
//                } catch (JSONException e) {
//                    e.printStackTrace();
//                }



                subscribeInfoList();
            }
        });


    }









    private void subscribeInfoList() {
        String token   ="voigjYbe13re6veih1NQkHx%2B8trIJihjYggIRIlf%2BRnHXE7LzZLA2zB7wyUvcgCoKv4Euc%2BtLWWQwN7x8jW8lVFvPWfxxKcYP2mk1LaVVYXcuYjIQxkE4dweNcYz6riX";
        String reqtoken="voigjYbe13re6veih1NQkHx%2B8trIJihjYggIRIlf%2BRnHXE7LzZLA2zB7wyUvcgCoKv4Euc%2BtLWWQwN7x8jW8lVFvPWfxxKcYP2mk1LaVVYXcuYjIQxkE4dweN";

        //第一步创建OKHttpClient
        OkHttpClient client = new OkHttpClient.Builder()
                .build();
        TreeMap m = new TreeMap();
        m.put("pageNumber","1");
        m.put("pageSize","20");
        JSONObject jsonObject = new JSONObject(m);
        String jsonStr = jsonObject.toString();
        RequestBody requestBodyJson =
                RequestBody.create(MediaType.parse("application/json; charset=UTF-8")
                        , jsonStr);

        ////默认普通提交表单MediaType.parse("application/x-www-form-urlencoded")
//        RequestBody requestBody = new  FormBody.Builder()
//                .add("pageNumber", "1")
//                .add("pageSize", "40")
//                .build();
        String UserAgentHUAWEI = "Mozilla/5.0 (Linux; U; Android 8.0.0; zh-CN; HUAWEI NXT-TL00 Build/HUAWEINXT-TL00) AppleWebKit/537.36 (KHTML, like Gecko) Version/4.0 Chrome/57.0.2987.108 UCBrowser/12.1.4.994 Mobile Safari/537.36";
        long currentTimeMillis= System.currentTimeMillis()/1000;
//        String data = "{\"bundle_id\":\"com.doecn.blmv\",\"token\":\"3b7a439549a63153594b5a14724400a6\",\"oauth_id\":\"b2c305bf92a9dc90af3eae369764e54a\",\"oauth_type\":\"android\",\"version\":\"3.1.5\",\"new_player\":\"fx\"}";
//        String datajia = DataJiaJieMi.m15641b("ljhlksslgkjfhlksuo8472rju6p2od03", data);
////        m.put("data", datajia);
//        String sign = MD5Util.m15777a(DataJiaJieMi.m15636a("data=" + datajia + "&timestamp=" + currentTimeMillis + "kihfks3kjdhfksjh3kdjfs745dkslfh4"));
//        Log.e("RRRRRRRRRRRRRRRRRRRRR2:",sign);
//        Log.e("RRRRRRRRRRRRRRRRRRRRR2:","fe0aa923ccce6b61ea9dfea83d16f962");

        m.put("timeStampStr", currentTimeMillis);
        m.put("randomStr", "NLC3IED5HGZGDLBV");
        m.put("deviceId", "A93745164B6B7FF3");
        StringBuilder sb = new StringBuilder();
        for(Object key:m.keySet()){//keySet获取map集合key的集合  然后在遍历key即可
            String str2 = (String) key;
            Object value = m.get(key);
            if (!TextUtils.equals("pageSize", str2) && !TextUtils.equals("pageNumber", str2) && value != null) {
                sb.append(str2);
                sb.append("=");
                sb.append(value);
                sb.append("&");
            }
        }

//        Log.e("RRRRRRRRRRRRRRRRRRsss1:",sb.toString());
        if (sb.indexOf("&") != -1) {
            sb.deleteCharAt(sb.lastIndexOf("&"));
        }
        Log.e("QQQQQQQQQQQQQ:openId:",Api.openId);
        Log.e("RRRRRRRRRRRRRRRRRRsss3:","8zy8nbs9lyddx02slcz8ypmwcr2tlu72"+ "_" +sb.toString().toUpperCase());
        String signMD5 = MD5Util.m15777a("8zy8nbs9lyddx02slcz8ypmwcr2tlu72"+ "_" + sb.toString().toUpperCase());


        //第三步创建Rquest
        Request request = new Request.Builder()
                .url(base_api_url+"/tl/store/user/product/subscribeInfo/list")
                .addHeader("User-Agent", UserAgentHUAWEI)
                .addHeader("appId", "15")
                .addHeader("appKey", Api.zbInfo_app_key)//Baseinfo app_key
                .addHeader("deviceId", "A93745164B6B7FF3")
                .addHeader("deviceName", "MI9")
                .addHeader("deviceType", "android")
                .addHeader("openId", Api.zbUid)                     //Baseinfo zbUid
                .addHeader("osVersion", "5.1.1")
                .addHeader("randomStr", "NLC3IED5HGZGDLBV")
                .addHeader("sdkVersion", "3.6.0")
                .addHeader("sign", signMD5)
                .addHeader("timeStampStr", String.valueOf(currentTimeMillis))
                .addHeader("token", Api.Token.replaceAll("\\n\\r",""))      //getToken token
                .addHeader("userId", Api.openId)      //getToken  userId
                .post(requestBodyJson)
                .build();

        //第四步创建call回调对象
        final Call call = client.newCall(request);
        //第五步发起请求
        call.enqueue(new Callback() {
            @Override
            public void onFailure(Call call, IOException e) {
                Log.e("onFailure", e.getMessage());
            }

            @Override
            public void onResponse(Call call, Response response) throws IOException {
                final String result = response.body().string();
                Log.e("RRRRRRRRRRRRRRRRRRDDD:",result);




//                try {
//                    JSONObject jsonObject = new JSONObject(result);
//                    String datainfo = jsonObject.optString("data", null);
//                    JSONObject datajson = new JSONObject(datainfo);
//                    String uid = datajson.optString("data", null);
//                    String key = datajson.optString("key", null);
//                    System.out.println("QQQQQQQQQQQQQQQQQQEEEgetToken:result:"+result);
//                    System.out.println("QQQQQQQQQQQQQQQQQQEEEgetToken:Data:"+uid);
//                    System.out.println("QQQQQQQQQQQQQQQQQQEEEgetToken:key:"+key);
//                    try {
//                        String data=EncryptUtil.DESDecrypt(key,uid);
//                        System.out.println("QQQQQQQQQQQQQQQQQQEEEgetToken:jie:"+data);
//                        String ENCRYPT_FILE_KEY = "MIICdgIBADANBgkqhkiG9w0BAQEFAASCAmAwggJcAgEAAoGBAJ4BUmnAVmr+0JE7zL195q1QIg1NAW/zln54MjEM6qv45OpTB/jp2zRdw9i4kNPk/IjrOPYPh4dv4+YgYWQkVs0vzVnzuse9rbfoEKDFbze9pyo3EfLnrSUhe3dJp9BWwnq105/zFPkgbx7Qv5T25CMbLTfD0cFHvOAN/HEN/l0HAgMBAAECgYBnFse1dacsgfqEd3a6v5UsyNaexPpGF7C97SAaPqox798zP185OSMrBG5OTQU5KvLVRltQt4seg5M2xzOjyc3TY4/XGZIQtRA35Sovx/s+NvSy6VD+L5SEJ4r8/SXR8mXKJfxKVg8jNOcWiRR4VuQmIozzPEFqZH9qIVJcVjWt0QJBAONHlIRN4OVFzsC3hhc1yv2vYZzzjXcTw8np9wlx1Qjup3rzVhbsAd1KXqpFCTZYlqSfrudDSwQCEXaFyu32uukCQQCx+LyJOoNbnMbPSkZOoQkQfPjgHqy0yAhqiNKT7ciIVyREFmpbB1Q9ptQWDmMwEBb2ksTBNCrgUOX/IE5KsYJvAkEA3Wz6Y5+gEJ7fHGBwUiKFXnxEZG3gD/gAkrHPjLMLMwWXw7BY2kIaWua+rbJOlFTghwhPlV25MvF04/zbRNVRKQJAE5Lv6Yft+p17oEDjCrLbdFzKYpv9EsUNZ+o0fuCgNZ6f9n0gpXJg6Yb3vJVIg3jBjc0Gptk9/f3nze+XrM9pMQJAQ2EroFmPUTuv86Ghwdjnh0z4DnJkr60a6ccoNiqNZpmTAND6og99djzJqGWFHGDGS/JLfbiVdafzj6QZ5TQBzQ==";
//                        String keyc=EncryptUtil.RSADecrypt(ENCRYPT_FILE_KEY, key);
//                        System.out.println("QQQQQQQQQQQQQQQQQQEEEgetToken:keyc:"+keyc);
                        //获取密钥
//                        String getKey=EncryptUtil.RSADecrypt( Api.ENCRYPT_FILE_KEY,key);
////                        System.out.println("QQQQQQQQQQQQQQQQQQEEEgetToken:密钥:"+getKey);
//                        getKey=getKey.substring(0,getKey.lastIndexOf("-")+1);
//                        System.out.println("QQQQQQQQQQQQQQQQQQEEEgetToken:密钥:"+getKey);
//                        //解密
//                        String data=EncryptUtil.DESDecrypt(getKey,uid.trim().replaceAll("\\n\\r",""));
//                        System.out.println("QQQQQQQQQQQQQQQQQQEEEgetToken:解密数据:"+data);

//                        JSONObject jsonOb = new JSONObject(data);
//                        String avatar = jsonOb.optString("avatar", null);
//                        String userId = jsonOb.optString("userId", null);
//                        String isRankHide = jsonOb.optString("isRankHide", null);
//                        String token = jsonOb.optString("token", null);
//                        String name = jsonOb.optString("name", null);
//                        String type = jsonOb.optString("type", null);


//                        Json格式化
                        JsonParser jsonParsers = new JsonParser();
                        JsonObject jsonObjects = jsonParsers.parse(result).getAsJsonObject();
                        Gson gson = new GsonBuilder().setPrettyPrinting().create();
                        Log.e("index/feeList解密数据: ",gson.toJson(jsonObjects));
//                            System.out.println("QQQQQQQQQQQQQQQQQQEEEgetToken:解密数据:"+gson.toJson(jsonObjects));
                        runOnUiThread(new Runnable() {
                            @Override
                            public void run() {
                                textView20.setText(" \n subscribeInfoList: \n"+gson.toJson(jsonObjects));
                            }
                        });

//                    } catch (Exception e) {
//                        e.printStackTrace();
//                    }
//                } catch (JSONException e) {
//                    e.printStackTrace();
//                }



                commendatory();
            }
        });


    }



    private void commendatory() {
        String token   ="voigjYbe13re6veih1NQkHx%2B8trIJihjYggIRIlf%2BRnHXE7LzZLA2zB7wyUvcgCoKv4Euc%2BtLWWQwN7x8jW8lVFvPWfxxKcYP2mk1LaVVYXcuYjIQxkE4dweNcYz6riX";
        String reqtoken="voigjYbe13re6veih1NQkHx%2B8trIJihjYggIRIlf%2BRnHXE7LzZLA2zB7wyUvcgCoKv4Euc%2BtLWWQwN7x8jW8lVFvPWfxxKcYP2mk1LaVVYXcuYjIQxkE4dweN";

        //第一步创建OKHttpClient
        OkHttpClient client = new OkHttpClient.Builder()
                .build();
        TreeMap m = new TreeMap();
        m.put("pageNumber","1");
        m.put("pageSize","3");
        JSONObject jsonObject = new JSONObject(m);
        String jsonStr = jsonObject.toString();
        RequestBody requestBodyJson =
                RequestBody.create(MediaType.parse("application/json; charset=UTF-8")
                        , jsonStr);

        ////默认普通提交表单MediaType.parse("application/x-www-form-urlencoded")
//        RequestBody requestBody = new  FormBody.Builder()
//                .add("pageNumber", "1")
//                .add("pageSize", "40")
//                .build();
        String UserAgentHUAWEI = "Mozilla/5.0 (Linux; U; Android 8.0.0; zh-CN; HUAWEI NXT-TL00 Build/HUAWEINXT-TL00) AppleWebKit/537.36 (KHTML, like Gecko) Version/4.0 Chrome/57.0.2987.108 UCBrowser/12.1.4.994 Mobile Safari/537.36";
        long currentTimeMillis= System.currentTimeMillis()/1000;
//        String data = "{\"bundle_id\":\"com.doecn.blmv\",\"token\":\"3b7a439549a63153594b5a14724400a6\",\"oauth_id\":\"b2c305bf92a9dc90af3eae369764e54a\",\"oauth_type\":\"android\",\"version\":\"3.1.5\",\"new_player\":\"fx\"}";
//        String datajia = DataJiaJieMi.m15641b("ljhlksslgkjfhlksuo8472rju6p2od03", data);
////        m.put("data", datajia);
//        String sign = MD5Util.m15777a(DataJiaJieMi.m15636a("data=" + datajia + "&timestamp=" + currentTimeMillis + "kihfks3kjdhfksjh3kdjfs745dkslfh4"));
//        Log.e("RRRRRRRRRRRRRRRRRRRRR2:",sign);
//        Log.e("RRRRRRRRRRRRRRRRRRRRR2:","fe0aa923ccce6b61ea9dfea83d16f962");

        m.put("timeStampStr", currentTimeMillis);
        m.put("randomStr", "NLC3IED5HGZGDLBV");
        m.put("deviceId", "A93745164B6B7FF3");
        StringBuilder sb = new StringBuilder();
        for(Object key:m.keySet()){//keySet获取map集合key的集合  然后在遍历key即可
            String str2 = (String) key;
            Object value = m.get(key);
            if (!TextUtils.equals("pageSize", str2) && !TextUtils.equals("pageNumber", str2) && value != null) {
                sb.append(str2);
                sb.append("=");
                sb.append(value);
                sb.append("&");
            }
        }

//        Log.e("RRRRRRRRRRRRRRRRRRsss1:",sb.toString());
        if (sb.indexOf("&") != -1) {
            sb.deleteCharAt(sb.lastIndexOf("&"));
        }
        Log.e("QQQQQQQQQQQQQ:openId:",Api.openId);
        Log.e("RRRRRRRRRRRRRRRRRRsss3:","8zy8nbs9lyddx02slcz8ypmwcr2tlu72"+ "_" +sb.toString().toUpperCase());
        String signMD5 = MD5Util.m15777a("8zy8nbs9lyddx02slcz8ypmwcr2tlu72"+ "_" + sb.toString().toUpperCase());


        //第三步创建Rquest
        Request request = new Request.Builder()
                .url(base_api_url+"/tl/user/anchor/commendatory")
                .addHeader("User-Agent", UserAgentHUAWEI)
                .addHeader("appId", "15")
                .addHeader("appKey", Api.zbInfo_app_key)//Baseinfo app_key
                .addHeader("deviceId", "A93745164B6B7FF3")
                .addHeader("deviceName", "MI9")
                .addHeader("deviceType", "android")
                .addHeader("openId", Api.zbUid)                     //Baseinfo zbUid
                .addHeader("osVersion", "5.1.1")
                .addHeader("randomStr", "NLC3IED5HGZGDLBV")
                .addHeader("sdkVersion", "3.6.0")
                .addHeader("sign", signMD5)
                .addHeader("timeStampStr", String.valueOf(currentTimeMillis))
                .addHeader("token", Api.Token.replaceAll("\\n\\r",""))      //getToken token
                .addHeader("userId", Api.openId)      //getToken  userId
                .post(requestBodyJson)
                .build();

        //第四步创建call回调对象
        final Call call = client.newCall(request);
        //第五步发起请求
        call.enqueue(new Callback() {
            @Override
            public void onFailure(Call call, IOException e) {
                Log.e("onFailure", e.getMessage());
            }

            @Override
            public void onResponse(Call call, Response response) throws IOException {
                final String result = response.body().string();

                try {
                    JSONObject jsonObject = new JSONObject(result);
                    String datainfo = jsonObject.optString("data", null);
                    JSONObject datajson = new JSONObject(datainfo);
                    String uid = datajson.optString("data", null);
                    String key = datajson.optString("key", null);

                    try {

                        //获取密钥
                        String getKey=EncryptUtil.RSADecrypt( Api.ENCRYPT_FILE_KEY,key);
//                        System.out.println("QQQQQQQQQQQQQQQQQQEEEgetToken:密钥:"+getKey);
                        getKey=getKey.substring(0,getKey.lastIndexOf("-")+1);
//                        System.out.println("QQQQQQQQQQQQQQQQQQEEEgetToken:密钥:"+getKey);
                        //解密
                        String data=EncryptUtil.DESDecrypt(getKey,uid.trim().replaceAll("\\n\\r",""));

                        runOnUiThread(new Runnable() {
                            @Override
                            public void run() {
                                textView21.setText(" \n commendatory: \n"+data);
                            }
                        });

                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                } catch (JSONException e) {
                    e.printStackTrace();
                }



                syncUserInfo2LiveModuleAndGetToken2();
            }
        });


    }

    private void syncUserInfo2LiveModuleAndGetToken2() {

        //第一步创建OKHttpClient
        OkHttpClient client = new OkHttpClient.Builder()
                .build();
        TreeMap m = new TreeMap();
        m.put("name", Api.zbInfo_nickname);
        m.put("isLogin", 1);
        m.put("isRisk", 0);
        m.put("sex", 0);
        m.put("ntoken", Api.zbToken);
        m.put("userId", Api.zbUid);
        m.put("avatar", Api.zbInfo_avatar_url);
        JSONObject jsonObject = new JSONObject(m);
        String jsonStr = jsonObject.toString();
        RequestBody requestBodyJson =
                RequestBody.create(MediaType.parse("application/json; charset=UTF-8")
                        , jsonStr);

        ////默认普通提交表单MediaType.parse("application/x-www-form-urlencoded")
//        RequestBody requestBody = new  FormBody.Builder()
//                .add("appId", Api.zbInfo_app_id)
//                .build();
        String UserAgentHUAWEI = "Mozilla/5.0 (Linux; U; Android 8.0.0; zh-CN; HUAWEI NXT-TL00 Build/HUAWEINXT-TL00) AppleWebKit/537.36 (KHTML, like Gecko) Version/4.0 Chrome/57.0.2987.108 UCBrowser/12.1.4.994 Mobile Safari/537.36";
        long currentTimeMillis = System.currentTimeMillis() / 1000;
        m.put("timeStampStr", currentTimeMillis);
        m.put("randomStr", "NLC3IED5HGZGDLBV");
        m.put("deviceId", "A93745164B6B7FF3");
        StringBuilder sb = new StringBuilder();
        for (Object key : m.keySet()) {//keySet获取map集合key的集合  然后在遍历key即可
            String str2 = (String) key;
            Object value = m.get(key);
            if (!TextUtils.equals("pageSize", str2) && !TextUtils.equals("pageNumber", str2) && value != null) {
                sb.append(str2);
                sb.append("=");
                sb.append(value);
                sb.append("&");
            }
        }

        Log.e("RRRRRRRRRRRRRRRRRRsss1:", sb.toString());
        if (sb.indexOf("&") != -1) {
            sb.deleteCharAt(sb.lastIndexOf("&"));
        }
        Log.e("RRRRRRRRRRRRRRRRRRsss2:", sb.toString());
        Log.e("RRRRRRRRRRRRRRRRRRsss3:", "8zy8nbs9lyddx02slcz8ypmwcr2tlu72" + "_" + sb.toString().toUpperCase());
        String signMD5 = MD5Util.m15777a("8zy8nbs9lyddx02slcz8ypmwcr2tlu72" + "_" + sb.toString().toUpperCase());
        //第三步创建Rquest
        Request request = new Request.Builder()
                .url(base_api_url+"/tl/auth/userService/mobile/index/syncUserInfo2LiveModuleAndGetToken")
                .addHeader("User-Agent", UserAgentHUAWEI)
                .addHeader("appId", "15")
                .addHeader("appKey", Api.zbInfo_app_key)//
                .addHeader("deviceId", "A93745164B6B7FF3")
                .addHeader("deviceName", "MI9")
                .addHeader("deviceType", "android")
                .addHeader("openId", Api.zbUid)
                .addHeader("osVersion", "5.1.1")
                .addHeader("randomStr", "NLC3IED5HGZGDLBV")
                .addHeader("sdkVersion", "3.6.0")
                .addHeader("sign", signMD5)
                .addHeader("timeStampStr", String.valueOf(currentTimeMillis))
                .addHeader("token", "")
                .addHeader("userId", "")
                .post(requestBodyJson)
                .build();

        //第四步创建call回调对象
        final Call call = client.newCall(request);
        //第五步发起请求
        call.enqueue(new Callback() {
            @Override
            public void onFailure(Call call, IOException e) {
                Log.e("onFailure", e.getMessage());
            }

            @Override
            public void onResponse(Call call, Response response) throws IOException {
                final String result = response.body().string();





                try {
                    JSONObject jsonObject = new JSONObject(result);
                    String datainfo = jsonObject.optString("data", null);
                    JSONObject datajson = new JSONObject(datainfo);
                    String uid = datajson.optString("data", null);
                    String key = datajson.optString("key", null);
                    System.out.println("QQQQQQQQQQQQQQQQQQEEEgetToken:result:"+result);
                    System.out.println("QQQQQQQQQQQQQQQQQQEEEgetToken:Data:"+uid);
                    System.out.println("QQQQQQQQQQQQQQQQQQEEEgetToken:key:"+key);
                    try {
//                        String data=EncryptUtil.DESDecrypt(key,uid);
//                        System.out.println("QQQQQQQQQQQQQQQQQQEEEgetToken:jie:"+data);
                        String ENCRYPT_FILE_KEY = "MIICdgIBADANBgkqhkiG9w0BAQEFAASCAmAwggJcAgEAAoGBAJ4BUmnAVmr+0JE7zL195q1QIg1NAW/zln54MjEM6qv45OpTB/jp2zRdw9i4kNPk/IjrOPYPh4dv4+YgYWQkVs0vzVnzuse9rbfoEKDFbze9pyo3EfLnrSUhe3dJp9BWwnq105/zFPkgbx7Qv5T25CMbLTfD0cFHvOAN/HEN/l0HAgMBAAECgYBnFse1dacsgfqEd3a6v5UsyNaexPpGF7C97SAaPqox798zP185OSMrBG5OTQU5KvLVRltQt4seg5M2xzOjyc3TY4/XGZIQtRA35Sovx/s+NvSy6VD+L5SEJ4r8/SXR8mXKJfxKVg8jNOcWiRR4VuQmIozzPEFqZH9qIVJcVjWt0QJBAONHlIRN4OVFzsC3hhc1yv2vYZzzjXcTw8np9wlx1Qjup3rzVhbsAd1KXqpFCTZYlqSfrudDSwQCEXaFyu32uukCQQCx+LyJOoNbnMbPSkZOoQkQfPjgHqy0yAhqiNKT7ciIVyREFmpbB1Q9ptQWDmMwEBb2ksTBNCrgUOX/IE5KsYJvAkEA3Wz6Y5+gEJ7fHGBwUiKFXnxEZG3gD/gAkrHPjLMLMwWXw7BY2kIaWua+rbJOlFTghwhPlV25MvF04/zbRNVRKQJAE5Lv6Yft+p17oEDjCrLbdFzKYpv9EsUNZ+o0fuCgNZ6f9n0gpXJg6Yb3vJVIg3jBjc0Gptk9/f3nze+XrM9pMQJAQ2EroFmPUTuv86Ghwdjnh0z4DnJkr60a6ccoNiqNZpmTAND6og99djzJqGWFHGDGS/JLfbiVdafzj6QZ5TQBzQ==";
//                        String keyc=EncryptUtil.RSADecrypt(ENCRYPT_FILE_KEY, key);
//                        System.out.println("QQQQQQQQQQQQQQQQQQEEEgetToken:keyc:"+keyc);
                        Log.e("公钥",Api.ENCRYPT_FILE_KEY);
                        Log.e("私钥",key);
                        //获取密钥
                        String getKey=EncryptUtil.RSADecrypt( Api.ENCRYPT_FILE_KEY,key);
//                        System.out.println("QQQQQQQQQQQQQQQQQQEEEgetToken:密钥:"+getKey);
                        Log.e("获取密钥：",getKey);
                        getKey=getKey.substring(0,getKey.lastIndexOf("-")+1);
//                        System.out.println("QQQQQQQQQQQQQQQQQQEEEgetToken:密钥:"+getKey);
                        Log.e("截取密钥：",getKey);
                        //解密
                        String data=EncryptUtil.DESDecrypt(getKey,uid);
                        System.out.println("QQQQQQQQQQQQQQQQQQEEEgetToken:解密数据:"+data);

                        JSONObject jsonOb = new JSONObject(data);
                        String avatar = jsonOb.optString("avatar", null);
                        String userId = jsonOb.optString("userId", null);
                        String isRankHide = jsonOb.optString("isRankHide", null);
                        String token = jsonOb.optString("token", null);
                        String name = jsonOb.optString("name", null);
                        String type = jsonOb.optString("type", null);
//                        Api.Token=token;
                        Api.openId=userId;
                        Api.zbToken=token;
//                        Api.zbInfo_app_id=app_id;
//                        Api.zbInfo_app_name=app_name;
//                        Api.zbInfo_app_key=app_key;
//                        Api.zbInfo_base_api_url=base_api_url;
                        Api.isRankHide=isRankHide;
//                        Api.zbInfo_Default_Thumb=zbDefaultThumb;
                        Api.zbInfo_nickname=name;
                        Api.zbInfo_avatar_url =avatar;


//                        Json格式化
                        JsonParser jsonParsers = new JsonParser();
                        JsonObject jsonObjects = jsonParsers.parse(data).getAsJsonObject();
                        Gson gson = new GsonBuilder().setPrettyPrinting().create();

//                            System.out.println("QQQQQQQQQQQQQQQQQQEEEgetToken:解密数据:"+gson.toJson(jsonObjects));
                        runOnUiThread(new Runnable() {
                            @Override
                            public void run() {
                                textView22.setText("syncUserInfo2LiveModuleAndGetToken2:\n"+gson.toJson(jsonObjects));
                            }
                        });

                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                } catch (JSONException e) {
                    e.printStackTrace();
                }




//                runOnUiThread(new Runnable() {
//                    @Override
//                    public void run() {
//
//
//                        if(!result.isEmpty()){
//
////                            Json解析
//                            JsonParser jsonParser = new JsonParser();
//                            JsonObject jsonObject = jsonParser.parse(result).getAsJsonObject();
//                            Gson gson = new GsonBuilder().setPrettyPrinting().create();
//                            tvother3.setText("GetToken \n getToken: \n"+gson.toJson(jsonObject));
//
//                        }
////                        tvother.setText(result);
////                        Toast.makeText(getActivity(), "OtherFragment:"+result, Toast.LENGTH_SHORT).show();
////                        showToast(result);
//
//                    }
//                });

//                Log.e("&&&&&&&&&&&&&&&&&&&&&:",Api.openId);


                Api.openId = "597272df-83b5-4b14-bda7-254846735fc7";
                followAnchorList2();
//                Message message = new Message();
//                message.what = 1;
//                message.obj = result;
//                handler.sendMessage(message);
            }
        });

    }




    private void followAnchorList2() {
        String token   ="voigjYbe13re6veih1NQkHx%2B8trIJihjYggIRIlf%2BRnHXE7LzZLA2zB7wyUvcgCoKv4Euc%2BtLWWQwN7x8jW8lVFvPWfxxKcYP2mk1LaVVYXcuYjIQxkE4dweNcYz6riX";
        String reqtoken="voigjYbe13re6veih1NQkHx%2B8trIJihjYggIRIlf%2BRnHXE7LzZLA2zB7wyUvcgCoKv4Euc%2BtLWWQwN7x8jW8lVFvPWfxxKcYP2mk1LaVVYXcuYjIQxkE4dweN";

        //第一步创建OKHttpClient
        OkHttpClient client = new OkHttpClient.Builder()
                .build();
        TreeMap m = new TreeMap();
        m.put("pageNumber","1");
        m.put("pageSize","20");
        JSONObject jsonObject = new JSONObject(m);
        String jsonStr = jsonObject.toString();
        RequestBody requestBodyJson =
                RequestBody.create(MediaType.parse("application/json; charset=UTF-8")
                        , jsonStr);

        ////默认普通提交表单MediaType.parse("application/x-www-form-urlencoded")
//        RequestBody requestBody = new  FormBody.Builder()
//                .add("pageNumber", "1")
//                .add("pageSize", "40")
//                .build();
        String UserAgentHUAWEI = "Mozilla/5.0 (Linux; U; Android 8.0.0; zh-CN; HUAWEI NXT-TL00 Build/HUAWEINXT-TL00) AppleWebKit/537.36 (KHTML, like Gecko) Version/4.0 Chrome/57.0.2987.108 UCBrowser/12.1.4.994 Mobile Safari/537.36";
        long currentTimeMillis= System.currentTimeMillis()/1000;
//        String data = "{\"bundle_id\":\"com.doecn.blmv\",\"token\":\"3b7a439549a63153594b5a14724400a6\",\"oauth_id\":\"b2c305bf92a9dc90af3eae369764e54a\",\"oauth_type\":\"android\",\"version\":\"3.1.5\",\"new_player\":\"fx\"}";
//        String datajia = DataJiaJieMi.m15641b("ljhlksslgkjfhlksuo8472rju6p2od03", data);
////        m.put("data", datajia);
//        String sign = MD5Util.m15777a(DataJiaJieMi.m15636a("data=" + datajia + "&timestamp=" + currentTimeMillis + "kihfks3kjdhfksjh3kdjfs745dkslfh4"));
//        Log.e("RRRRRRRRRRRRRRRRRRRRR2:",sign);
//        Log.e("RRRRRRRRRRRRRRRRRRRRR2:","fe0aa923ccce6b61ea9dfea83d16f962");

        m.put("timeStampStr", currentTimeMillis);
        m.put("randomStr", "NLC3IED5HGZGDLBV");
        m.put("deviceId", "A93745164B6B7FF3");
        StringBuilder sb = new StringBuilder();
        for(Object key:m.keySet()){//keySet获取map集合key的集合  然后在遍历key即可
            String str2 = (String) key;
            Object value = m.get(key);
            if (!TextUtils.equals("pageSize", str2) && !TextUtils.equals("pageNumber", str2) && value != null) {
                sb.append(str2);
                sb.append("=");
                sb.append(value);
                sb.append("&");
            }
        }

//        Log.e("RRRRRRRRRRRRRRRRRRsss1:",sb.toString());
        if (sb.indexOf("&") != -1) {
            sb.deleteCharAt(sb.lastIndexOf("&"));
        }
//        Log.e("QQQQQQQQQQQQQ:openId:",Api.openId);
        Log.e("RRRRRRRRRRRRRRRRRRsss3:","8zy8nbs9lyddx02slcz8ypmwcr2tlu72"+ "_" +sb.toString().toUpperCase());
        String signMD5 = MD5Util.m15777a("8zy8nbs9lyddx02slcz8ypmwcr2tlu72"+ "_" + sb.toString().toUpperCase());


        //第三步创建Rquest
        Request request = new Request.Builder()
                .url(base_api_url+"/tl/follow/mobile/follow/followAnchorList")
                .addHeader("User-Agent", UserAgentHUAWEI)
                .addHeader("appId", "15")
                .addHeader("appKey", Api.zbInfo_app_key)//Baseinfo app_key
                .addHeader("deviceId", "A93745164B6B7FF3")
                .addHeader("deviceName", "MI9")
                .addHeader("deviceType", "android")
                .addHeader("openId", Api.zbUid)                     //Baseinfo zbUid
                .addHeader("osVersion", "5.1.1")
                .addHeader("randomStr", "NLC3IED5HGZGDLBV")
                .addHeader("sdkVersion", "3.6.0")
                .addHeader("sign", signMD5)
                .addHeader("timeStampStr", String.valueOf(currentTimeMillis))
                .addHeader("token", Api.Token.replaceAll("\\n\\r",""))      //getToken token
                .addHeader("userId", Api.openId)      //getToken  userId
                .post(requestBodyJson)
                .build();

        //第四步创建call回调对象
        final Call call = client.newCall(request);
        //第五步发起请求
        call.enqueue(new Callback() {
            @Override
            public void onFailure(Call call, IOException e) {
                Log.e("onFailure", e.getMessage());
            }

            @Override
            public void onResponse(Call call, Response response) throws IOException {
                final String result = response.body().string();
                Log.e("RRRRRRRRRRRRRRRRRRDDD:",result);




                try {
                    JSONObject jsonObject = new JSONObject(result);
                    String datainfo = jsonObject.optString("data", null);
                    JSONObject datajson = new JSONObject(datainfo);
                    String uid = datajson.optString("data", null);
                    String key = datajson.optString("key", null);
                    System.out.println("QQQQQQQQQQQQQQQQQQEEEgetToken:result:"+result);
                    System.out.println("QQQQQQQQQQQQQQQQQQEEEgetToken:Data:"+uid);
                    System.out.println("QQQQQQQQQQQQQQQQQQEEEgetToken:key:"+key);
                    try {
//                        String data=EncryptUtil.DESDecrypt(key,uid);
//                        System.out.println("QQQQQQQQQQQQQQQQQQEEEgetToken:jie:"+data);
//                        String ENCRYPT_FILE_KEY = "MIICdgIBADANBgkqhkiG9w0BAQEFAASCAmAwggJcAgEAAoGBAJ4BUmnAVmr+0JE7zL195q1QIg1NAW/zln54MjEM6qv45OpTB/jp2zRdw9i4kNPk/IjrOPYPh4dv4+YgYWQkVs0vzVnzuse9rbfoEKDFbze9pyo3EfLnrSUhe3dJp9BWwnq105/zFPkgbx7Qv5T25CMbLTfD0cFHvOAN/HEN/l0HAgMBAAECgYBnFse1dacsgfqEd3a6v5UsyNaexPpGF7C97SAaPqox798zP185OSMrBG5OTQU5KvLVRltQt4seg5M2xzOjyc3TY4/XGZIQtRA35Sovx/s+NvSy6VD+L5SEJ4r8/SXR8mXKJfxKVg8jNOcWiRR4VuQmIozzPEFqZH9qIVJcVjWt0QJBAONHlIRN4OVFzsC3hhc1yv2vYZzzjXcTw8np9wlx1Qjup3rzVhbsAd1KXqpFCTZYlqSfrudDSwQCEXaFyu32uukCQQCx+LyJOoNbnMbPSkZOoQkQfPjgHqy0yAhqiNKT7ciIVyREFmpbB1Q9ptQWDmMwEBb2ksTBNCrgUOX/IE5KsYJvAkEA3Wz6Y5+gEJ7fHGBwUiKFXnxEZG3gD/gAkrHPjLMLMwWXw7BY2kIaWua+rbJOlFTghwhPlV25MvF04/zbRNVRKQJAE5Lv6Yft+p17oEDjCrLbdFzKYpv9EsUNZ+o0fuCgNZ6f9n0gpXJg6Yb3vJVIg3jBjc0Gptk9/f3nze+XrM9pMQJAQ2EroFmPUTuv86Ghwdjnh0z4DnJkr60a6ccoNiqNZpmTAND6og99djzJqGWFHGDGS/JLfbiVdafzj6QZ5TQBzQ==";
//                        String keyc=EncryptUtil.RSADecrypt(ENCRYPT_FILE_KEY, key);
//                        System.out.println("QQQQQQQQQQQQQQQQQQEEEgetToken:keyc:"+keyc);
                        //获取密钥
                        String getKey=EncryptUtil.RSADecrypt( Api.ENCRYPT_FILE_KEY,key);
//                        System.out.println("QQQQQQQQQQQQQQQQQQEEEgetToken:密钥:"+getKey);
                        getKey=getKey.substring(0,getKey.lastIndexOf("-")+1);
                        System.out.println("QQQQQQQQQQQQQQQQQQEEEgetToken:密钥:"+getKey);
                        //解密
                        String data=EncryptUtil.DESDecrypt(getKey,uid.trim().replaceAll("\\n\\r",""));
//                        System.out.println("QQQQQQQQQQQQQQQQQQEEEgetToken:解密数据:"+data);

//                        JSONObject jsonOb = new JSONObject(data);
//                        String avatar = jsonOb.optString("avatar", null);
//                        String userId = jsonOb.optString("userId", null);
//                        String isRankHide = jsonOb.optString("isRankHide", null);
//                        String token = jsonOb.optString("token", null);
//                        String name = jsonOb.optString("name", null);
//                        String type = jsonOb.optString("type", null);


//                        Json格式化
                        JsonParser jsonParsers = new JsonParser();
                        JsonObject jsonObjects = jsonParsers.parse(data).getAsJsonObject();
                        Gson gson = new GsonBuilder().setPrettyPrinting().create();
                        Log.e("index/feeList解密数据: ",gson.toJson(jsonObjects));
//                            System.out.println("QQQQQQQQQQQQQQQQQQEEEgetToken:解密数据:"+gson.toJson(jsonObjects));
                        runOnUiThread(new Runnable() {
                            @Override
                            public void run() {
                                textView23.setText(" \n followAnchorList2: \n"+gson.toJson(jsonObjects));
                            }
                        });

                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                } catch (JSONException e) {
                    e.printStackTrace();
                }



                subscribeInfoList2();
            }
        });


    }










    private void subscribeInfoList2() {
        String token   ="voigjYbe13re6veih1NQkHx%2B8trIJihjYggIRIlf%2BRnHXE7LzZLA2zB7wyUvcgCoKv4Euc%2BtLWWQwN7x8jW8lVFvPWfxxKcYP2mk1LaVVYXcuYjIQxkE4dweNcYz6riX";
        String reqtoken="voigjYbe13re6veih1NQkHx%2B8trIJihjYggIRIlf%2BRnHXE7LzZLA2zB7wyUvcgCoKv4Euc%2BtLWWQwN7x8jW8lVFvPWfxxKcYP2mk1LaVVYXcuYjIQxkE4dweN";

        //第一步创建OKHttpClient
        OkHttpClient client = new OkHttpClient.Builder()
                .build();
        TreeMap m = new TreeMap();
        m.put("pageNumber","1");
        m.put("pageSize","20");
        JSONObject jsonObject = new JSONObject(m);
        String jsonStr = jsonObject.toString();
        RequestBody requestBodyJson =
                RequestBody.create(MediaType.parse("application/json; charset=UTF-8")
                        , jsonStr);

        ////默认普通提交表单MediaType.parse("application/x-www-form-urlencoded")
//        RequestBody requestBody = new  FormBody.Builder()
//                .add("pageNumber", "1")
//                .add("pageSize", "40")
//                .build();
        String UserAgentHUAWEI = "Mozilla/5.0 (Linux; U; Android 8.0.0; zh-CN; HUAWEI NXT-TL00 Build/HUAWEINXT-TL00) AppleWebKit/537.36 (KHTML, like Gecko) Version/4.0 Chrome/57.0.2987.108 UCBrowser/12.1.4.994 Mobile Safari/537.36";
        long currentTimeMillis= System.currentTimeMillis()/1000;
//        String data = "{\"bundle_id\":\"com.doecn.blmv\",\"token\":\"3b7a439549a63153594b5a14724400a6\",\"oauth_id\":\"b2c305bf92a9dc90af3eae369764e54a\",\"oauth_type\":\"android\",\"version\":\"3.1.5\",\"new_player\":\"fx\"}";
//        String datajia = DataJiaJieMi.m15641b("ljhlksslgkjfhlksuo8472rju6p2od03", data);
////        m.put("data", datajia);
//        String sign = MD5Util.m15777a(DataJiaJieMi.m15636a("data=" + datajia + "&timestamp=" + currentTimeMillis + "kihfks3kjdhfksjh3kdjfs745dkslfh4"));
//        Log.e("RRRRRRRRRRRRRRRRRRRRR2:",sign);
//        Log.e("RRRRRRRRRRRRRRRRRRRRR2:","fe0aa923ccce6b61ea9dfea83d16f962");

        m.put("timeStampStr", currentTimeMillis);
        m.put("randomStr", "NLC3IED5HGZGDLBV");
        m.put("deviceId", "A93745164B6B7FF3");
        StringBuilder sb = new StringBuilder();
        for(Object key:m.keySet()){//keySet获取map集合key的集合  然后在遍历key即可
            String str2 = (String) key;
            Object value = m.get(key);
            if (!TextUtils.equals("pageSize", str2) && !TextUtils.equals("pageNumber", str2) && value != null) {
                sb.append(str2);
                sb.append("=");
                sb.append(value);
                sb.append("&");
            }
        }

//        Log.e("RRRRRRRRRRRRRRRRRRsss1:",sb.toString());
        if (sb.indexOf("&") != -1) {
            sb.deleteCharAt(sb.lastIndexOf("&"));
        }
        Log.e("QQQQQQQQQQQQQ:openId:",Api.openId);
        Log.e("RRRRRRRRRRRRRRRRRRsss3:","8zy8nbs9lyddx02slcz8ypmwcr2tlu72"+ "_" +sb.toString().toUpperCase());
        String signMD5 = MD5Util.m15777a("8zy8nbs9lyddx02slcz8ypmwcr2tlu72"+ "_" + sb.toString().toUpperCase());


        //第三步创建Rquest
        Request request = new Request.Builder()
                .url(base_api_url+"/tl/store/user/product/subscribeInfo/list")
                .addHeader("User-Agent", UserAgentHUAWEI)
                .addHeader("appId", "15")
                .addHeader("appKey", Api.zbInfo_app_key)//Baseinfo app_key
                .addHeader("deviceId", "A93745164B6B7FF3")
                .addHeader("deviceName", "MI9")
                .addHeader("deviceType", "android")
                .addHeader("openId", Api.zbUid)                     //Baseinfo zbUid
                .addHeader("osVersion", "5.1.1")
                .addHeader("randomStr", "NLC3IED5HGZGDLBV")
                .addHeader("sdkVersion", "3.6.0")
                .addHeader("sign", signMD5)
                .addHeader("timeStampStr", String.valueOf(currentTimeMillis))
                .addHeader("token", Api.Token.replaceAll("\\n\\r",""))      //getToken token
                .addHeader("userId", Api.openId)      //getToken  userId
                .post(requestBodyJson)
                .build();

        //第四步创建call回调对象
        final Call call = client.newCall(request);
        //第五步发起请求
        call.enqueue(new Callback() {
            @Override
            public void onFailure(Call call, IOException e) {
                Log.e("onFailure", e.getMessage());
            }

            @Override
            public void onResponse(Call call, Response response) throws IOException {
                final String result = response.body().string();
                Log.e("RRRRRRRRRRRRRRRRRRDDD:",result);




                try {
                    JSONObject jsonObject = new JSONObject(result);
                    String datainfo = jsonObject.optString("data", null);
                    JSONObject datajson = new JSONObject(datainfo);
                    String uid = datajson.optString("data", null);
                    String key = datajson.optString("key", null);
                    System.out.println("QQQQQQQQQQQQQQQQQQEEEgetToken:result:"+result);
                    System.out.println("QQQQQQQQQQQQQQQQQQEEEgetToken:Data:"+uid);
                    System.out.println("QQQQQQQQQQQQQQQQQQEEEgetToken:key:"+key);
                    try {
//                        String data=EncryptUtil.DESDecrypt(key,uid);
//                        System.out.println("QQQQQQQQQQQQQQQQQQEEEgetToken:jie:"+data);
//                        String ENCRYPT_FILE_KEY = "MIICdgIBADANBgkqhkiG9w0BAQEFAASCAmAwggJcAgEAAoGBAJ4BUmnAVmr+0JE7zL195q1QIg1NAW/zln54MjEM6qv45OpTB/jp2zRdw9i4kNPk/IjrOPYPh4dv4+YgYWQkVs0vzVnzuse9rbfoEKDFbze9pyo3EfLnrSUhe3dJp9BWwnq105/zFPkgbx7Qv5T25CMbLTfD0cFHvOAN/HEN/l0HAgMBAAECgYBnFse1dacsgfqEd3a6v5UsyNaexPpGF7C97SAaPqox798zP185OSMrBG5OTQU5KvLVRltQt4seg5M2xzOjyc3TY4/XGZIQtRA35Sovx/s+NvSy6VD+L5SEJ4r8/SXR8mXKJfxKVg8jNOcWiRR4VuQmIozzPEFqZH9qIVJcVjWt0QJBAONHlIRN4OVFzsC3hhc1yv2vYZzzjXcTw8np9wlx1Qjup3rzVhbsAd1KXqpFCTZYlqSfrudDSwQCEXaFyu32uukCQQCx+LyJOoNbnMbPSkZOoQkQfPjgHqy0yAhqiNKT7ciIVyREFmpbB1Q9ptQWDmMwEBb2ksTBNCrgUOX/IE5KsYJvAkEA3Wz6Y5+gEJ7fHGBwUiKFXnxEZG3gD/gAkrHPjLMLMwWXw7BY2kIaWua+rbJOlFTghwhPlV25MvF04/zbRNVRKQJAE5Lv6Yft+p17oEDjCrLbdFzKYpv9EsUNZ+o0fuCgNZ6f9n0gpXJg6Yb3vJVIg3jBjc0Gptk9/f3nze+XrM9pMQJAQ2EroFmPUTuv86Ghwdjnh0z4DnJkr60a6ccoNiqNZpmTAND6og99djzJqGWFHGDGS/JLfbiVdafzj6QZ5TQBzQ==";
//                        String keyc=EncryptUtil.RSADecrypt(ENCRYPT_FILE_KEY, key);
//                        System.out.println("QQQQQQQQQQQQQQQQQQEEEgetToken:keyc:"+keyc);
                        //获取密钥
                        String getKey=EncryptUtil.RSADecrypt( Api.ENCRYPT_FILE_KEY,key);
//                        System.out.println("QQQQQQQQQQQQQQQQQQEEEgetToken:密钥:"+getKey);
                        getKey=getKey.substring(0,getKey.lastIndexOf("-")+1);
                        System.out.println("QQQQQQQQQQQQQQQQQQEEEgetToken:密钥:"+getKey);
                        //解密
                        String data=EncryptUtil.DESDecrypt(getKey,uid.trim().replaceAll("\\n\\r",""));
//                        System.out.println("QQQQQQQQQQQQQQQQQQEEEgetToken:解密数据:"+data);

//                        JSONObject jsonOb = new JSONObject(data);
//                        String avatar = jsonOb.optString("avatar", null);
//                        String userId = jsonOb.optString("userId", null);
//                        String isRankHide = jsonOb.optString("isRankHide", null);
//                        String token = jsonOb.optString("token", null);
//                        String name = jsonOb.optString("name", null);
//                        String type = jsonOb.optString("type", null);


//                        Json格式化
                        JsonParser jsonParsers = new JsonParser();
                        JsonObject jsonObjects = jsonParsers.parse(data).getAsJsonObject();
                        Gson gson = new GsonBuilder().setPrettyPrinting().create();
                        Log.e("index/feeList解密数据: ",gson.toJson(jsonObjects));
//                            System.out.println("QQQQQQQQQQQQQQQQQQEEEgetToken:解密数据:"+gson.toJson(jsonObjects));
                        runOnUiThread(new Runnable() {
                            @Override
                            public void run() {
                                textView24.setText(" \n subscribeInfoList2: \n"+gson.toJson(jsonObjects));
                            }
                        });

                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                } catch (JSONException e) {
                    e.printStackTrace();
                }



                commendatory2();
            }
        });


    }






    private void commendatory2() {
        String token   ="voigjYbe13re6veih1NQkHx%2B8trIJihjYggIRIlf%2BRnHXE7LzZLA2zB7wyUvcgCoKv4Euc%2BtLWWQwN7x8jW8lVFvPWfxxKcYP2mk1LaVVYXcuYjIQxkE4dweNcYz6riX";
        String reqtoken="voigjYbe13re6veih1NQkHx%2B8trIJihjYggIRIlf%2BRnHXE7LzZLA2zB7wyUvcgCoKv4Euc%2BtLWWQwN7x8jW8lVFvPWfxxKcYP2mk1LaVVYXcuYjIQxkE4dweN";

        //第一步创建OKHttpClient
        OkHttpClient client = new OkHttpClient.Builder()
                .build();
        TreeMap m = new TreeMap();
        m.put("pageNumber","1");
        m.put("pageSize","3");
        JSONObject jsonObject = new JSONObject(m);
        String jsonStr = jsonObject.toString();
        RequestBody requestBodyJson =
                RequestBody.create(MediaType.parse("application/json; charset=UTF-8")
                        , jsonStr);

        ////默认普通提交表单MediaType.parse("application/x-www-form-urlencoded")
//        RequestBody requestBody = new  FormBody.Builder()
//                .add("pageNumber", "1")
//                .add("pageSize", "40")
//                .build();
        String UserAgentHUAWEI = "Mozilla/5.0 (Linux; U; Android 8.0.0; zh-CN; HUAWEI NXT-TL00 Build/HUAWEINXT-TL00) AppleWebKit/537.36 (KHTML, like Gecko) Version/4.0 Chrome/57.0.2987.108 UCBrowser/12.1.4.994 Mobile Safari/537.36";
        long currentTimeMillis= System.currentTimeMillis()/1000;
//        String data = "{\"bundle_id\":\"com.doecn.blmv\",\"token\":\"3b7a439549a63153594b5a14724400a6\",\"oauth_id\":\"b2c305bf92a9dc90af3eae369764e54a\",\"oauth_type\":\"android\",\"version\":\"3.1.5\",\"new_player\":\"fx\"}";
//        String datajia = DataJiaJieMi.m15641b("ljhlksslgkjfhlksuo8472rju6p2od03", data);
////        m.put("data", datajia);
//        String sign = MD5Util.m15777a(DataJiaJieMi.m15636a("data=" + datajia + "&timestamp=" + currentTimeMillis + "kihfks3kjdhfksjh3kdjfs745dkslfh4"));
//        Log.e("RRRRRRRRRRRRRRRRRRRRR2:",sign);
//        Log.e("RRRRRRRRRRRRRRRRRRRRR2:","fe0aa923ccce6b61ea9dfea83d16f962");

        m.put("timeStampStr", currentTimeMillis);
        m.put("randomStr", "NLC3IED5HGZGDLBV");
        m.put("deviceId", "A93745164B6B7FF3");
        StringBuilder sb = new StringBuilder();
        for(Object key:m.keySet()){//keySet获取map集合key的集合  然后在遍历key即可
            String str2 = (String) key;
            Object value = m.get(key);
            if (!TextUtils.equals("pageSize", str2) && !TextUtils.equals("pageNumber", str2) && value != null) {
                sb.append(str2);
                sb.append("=");
                sb.append(value);
                sb.append("&");
            }
        }

//        Log.e("RRRRRRRRRRRRRRRRRRsss1:",sb.toString());
        if (sb.indexOf("&") != -1) {
            sb.deleteCharAt(sb.lastIndexOf("&"));
        }
        Log.e("QQQQQQQQQQQQQ:openId:",Api.openId);
        Log.e("RRRRRRRRRRRRRRRRRRsss3:","8zy8nbs9lyddx02slcz8ypmwcr2tlu72"+ "_" +sb.toString().toUpperCase());
        String signMD5 = MD5Util.m15777a("8zy8nbs9lyddx02slcz8ypmwcr2tlu72"+ "_" + sb.toString().toUpperCase());


        //第三步创建Rquest
        Request request = new Request.Builder()
                .url(base_api_url+"/tl/user/anchor/commendatory")
                .addHeader("User-Agent", UserAgentHUAWEI)
                .addHeader("appId", "15")
                .addHeader("appKey", Api.zbInfo_app_key)//Baseinfo app_key
                .addHeader("deviceId", "A93745164B6B7FF3")
                .addHeader("deviceName", "MI9")
                .addHeader("deviceType", "android")
                .addHeader("openId", Api.zbUid)                     //Baseinfo zbUid
                .addHeader("osVersion", "5.1.1")
                .addHeader("randomStr", "NLC3IED5HGZGDLBV")
                .addHeader("sdkVersion", "3.6.0")
                .addHeader("sign", signMD5)
                .addHeader("timeStampStr", String.valueOf(currentTimeMillis))
                .addHeader("token", Api.Token.replaceAll("\\n\\r",""))      //getToken token
                .addHeader("userId", Api.openId)      //getToken  userId
                .post(requestBodyJson)
                .build();

        //第四步创建call回调对象
        final Call call = client.newCall(request);
        //第五步发起请求
        call.enqueue(new Callback() {
            @Override
            public void onFailure(Call call, IOException e) {
                Log.e("onFailure", e.getMessage());
            }

            @Override
            public void onResponse(Call call, Response response) throws IOException {
                final String result = response.body().string();
                Log.e("RRRRRRRRRRRRRRRRRRDDD:",result);




                try {
                    JSONObject jsonObject = new JSONObject(result);
                    String datainfo = jsonObject.optString("data", null);
                    JSONObject datajson = new JSONObject(datainfo);
                    String uid = datajson.optString("data", null);
                    String key = datajson.optString("key", null);
                    System.out.println("QQQQQQQQQQQQQQQQQQEEEgetToken:result:"+result);
                    System.out.println("QQQQQQQQQQQQQQQQQQEEEgetToken:Data:"+uid);
                    System.out.println("QQQQQQQQQQQQQQQQQQEEEgetToken:key:"+key);
                    try {
//                        String data=EncryptUtil.DESDecrypt(key,uid);
//                        System.out.println("QQQQQQQQQQQQQQQQQQEEEgetToken:jie:"+data);
//                        String ENCRYPT_FILE_KEY = "MIICdgIBADANBgkqhkiG9w0BAQEFAASCAmAwggJcAgEAAoGBAJ4BUmnAVmr+0JE7zL195q1QIg1NAW/zln54MjEM6qv45OpTB/jp2zRdw9i4kNPk/IjrOPYPh4dv4+YgYWQkVs0vzVnzuse9rbfoEKDFbze9pyo3EfLnrSUhe3dJp9BWwnq105/zFPkgbx7Qv5T25CMbLTfD0cFHvOAN/HEN/l0HAgMBAAECgYBnFse1dacsgfqEd3a6v5UsyNaexPpGF7C97SAaPqox798zP185OSMrBG5OTQU5KvLVRltQt4seg5M2xzOjyc3TY4/XGZIQtRA35Sovx/s+NvSy6VD+L5SEJ4r8/SXR8mXKJfxKVg8jNOcWiRR4VuQmIozzPEFqZH9qIVJcVjWt0QJBAONHlIRN4OVFzsC3hhc1yv2vYZzzjXcTw8np9wlx1Qjup3rzVhbsAd1KXqpFCTZYlqSfrudDSwQCEXaFyu32uukCQQCx+LyJOoNbnMbPSkZOoQkQfPjgHqy0yAhqiNKT7ciIVyREFmpbB1Q9ptQWDmMwEBb2ksTBNCrgUOX/IE5KsYJvAkEA3Wz6Y5+gEJ7fHGBwUiKFXnxEZG3gD/gAkrHPjLMLMwWXw7BY2kIaWua+rbJOlFTghwhPlV25MvF04/zbRNVRKQJAE5Lv6Yft+p17oEDjCrLbdFzKYpv9EsUNZ+o0fuCgNZ6f9n0gpXJg6Yb3vJVIg3jBjc0Gptk9/f3nze+XrM9pMQJAQ2EroFmPUTuv86Ghwdjnh0z4DnJkr60a6ccoNiqNZpmTAND6og99djzJqGWFHGDGS/JLfbiVdafzj6QZ5TQBzQ==";
//                        String keyc=EncryptUtil.RSADecrypt(ENCRYPT_FILE_KEY, key);
//                        System.out.println("QQQQQQQQQQQQQQQQQQEEEgetToken:keyc:"+keyc);
                        //获取密钥
                        String getKey=EncryptUtil.RSADecrypt( Api.ENCRYPT_FILE_KEY,key);
//                        System.out.println("QQQQQQQQQQQQQQQQQQEEEgetToken:密钥:"+getKey);
                        getKey=getKey.substring(0,getKey.lastIndexOf("-")+1);
                        System.out.println("QQQQQQQQQQQQQQQQQQEEEgetToken:密钥:"+getKey);
                        //解密
                        String data=EncryptUtil.DESDecrypt(getKey,uid.trim().replaceAll("\\n\\r",""));
//                        System.out.println("QQQQQQQQQQQQQQQQQQEEEgetToken:解密数据:"+data);

//                        JSONObject jsonOb = new JSONObject(data);
//                        String avatar = jsonOb.optString("avatar", null);
//                        String userId = jsonOb.optString("userId", null);
//                        String isRankHide = jsonOb.optString("isRankHide", null);
//                        String token = jsonOb.optString("token", null);
//                        String name = jsonOb.optString("name", null);
//                        String type = jsonOb.optString("type", null);


//                        Json格式化
//                        JsonParser jsonParsers = new JsonParser();
//                        JsonObject jsonObjects = jsonParsers.parse(data).getAsJsonObject();
//                        Gson gson = new GsonBuilder().setPrettyPrinting().create();
//                        Log.e("index/feeList解密数据: ",gson.toJson(jsonObjects));
//                            System.out.println("QQQQQQQQQQQQQQQQQQEEEgetToken:解密数据:"+gson.toJson(jsonObjects));
                        runOnUiThread(new Runnable() {
                            @Override
                            public void run() {
                                textView25.setText(" \n commendatory2: \n"+data);
                            }
                        });

                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                } catch (JSONException e) {
                    e.printStackTrace();
                }



//                syncUserInfo2LiveModuleAndGetToken2();
            }
        });


    }

}