package com.seven.fenglizhibo;

import androidx.appcompat.app.AppCompatActivity;

import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import com.google.android.exoplayer2.ExoPlayer;
import com.google.android.exoplayer2.MediaItem;
import com.google.android.exoplayer2.source.hls.HlsMediaSource;
import com.google.android.exoplayer2.ui.PlayerView;
import com.google.android.exoplayer2.upstream.DataSource;
import com.google.android.exoplayer2.util.EventLogger;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

import org.json.JSONException;
import org.json.JSONObject;

import java.io.IOException;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;

public class PlayerActivity extends AppCompatActivity {
//    String playerUrl;//
//    String name;//
//    List<String> listUrl;
    ExoPlayer exoPlayer;
    PlayerView playerView;
    String liveId;
    TextView textView;
    TextView textView2;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_player);
//        playerUrl =  getIntent().getStringExtra("playerUrl");
//        name =  getIntent().getStringExtra("name");
        liveId =  getIntent().getStringExtra("liveId");
//        listUrl = Api.listUrl;


        playerView = findViewById(R.id.video_view);
        textView = findViewById(R.id.textView);
        textView2 = findViewById(R.id.textView2);
        exoPlayer = new ExoPlayer.Builder(getApplication()).build();
        playerView.setPlayer(exoPlayer);
        getCache();

//        Button button = findViewById(R.id.button2);
//        button.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View view) {
//                if(i<=listUrl.size()){
//                    i++;
//                }else {i=0;}
//            }
//        });

//        mPlayerView = findViewById(R.id.video_view);
//        exoPlayer = new SimpleExoPlayer.Builder(this).build();

//        exoPlayer.setPlayWhenReady(playWhenReady);
//        exoPlayer.seekTo(currentWindow, playbackPosition);
//        Uri playUri = Uri.parse("https://stream7.iqilu.com/10339/upload_transcode/202002/18/20200218114723HDu3hhxqIT.mp4");

//        MediaItem mediaItem = new MediaItem.Builder().build();
//        for (int i = 0; i<listUrl.length();i++ ){
//            mediaItem.
//        }

//        DataSource.Factory m=new MyDefaultHttpDataSource.Factory();
//
//        HlsMediaSource hlsMediaSource =
//                new HlsMediaSource.Factory(m)
//                        .createMediaSource(MediaItem.fromUri(listUrl.get(i)));




//        exoPlayer.setMediaSource(hlsMediaSource);
//        player.addAnalyticsListener(new EventLogger());
//        exoPlayer.addAnalyticsListener(new EventLogger(/* trackSelector= */ null));

        //MediaItem y=MediaItem.fromUri(AES128);
        // player.setMediaItem(y);

//        exoPlayer.prepare();
//        exoPlayer.play();

    }


    @Override
    protected void onDestroy() {
        super.onDestroy();
        exoPlayer.release();
    }









    private void getCache() {

        //第一步创建OKHttpClient
        OkHttpClient client = new OkHttpClient.Builder().build();

        String UserAgentHUAWEI = "Mozilla/5.0 (Linux; U; Android 8.0.0; zh-CN; HUAWEI NXT-TL00 Build/HUAWEINXT-TL00) AppleWebKit/537.36 (KHTML, like Gecko) Version/4.0 Chrome/57.0.2987.108 UCBrowser/12.1.4.994 Mobile Safari/537.36";

        Request request = new Request.Builder()
                .url("https://api.zhongqihuanbao.com/tl/index/cache/version?appId=15")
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
                runOnUiThread(new Runnable() {
                    @Override
                    public void run() {
                        Toast.makeText(getApplicationContext(),result,Toast.LENGTH_LONG).show();
                    }
                });
                getComponentList();
            }
        });


    }










    private void getComponentList() {

        //第一步创建OKHttpClient
        OkHttpClient client = new OkHttpClient.Builder().build();
        TreeMap m = new TreeMap();
//        m.put("{}","");
        JSONObject jsonObject = new JSONObject(m);
        String jsonStr = jsonObject.toString();
        RequestBody requestBodyJson =
                RequestBody.create(MediaType.parse("application/json; charset=UTF-8")
                        , jsonStr);
        String UserAgentHUAWEI = "Mozilla/5.0 (Linux; U; Android 8.0.0; zh-CN; HUAWEI NXT-TL00 Build/HUAWEINXT-TL00) AppleWebKit/537.36 (KHTML, like Gecko) Version/4.0 Chrome/57.0.2987.108 UCBrowser/12.1.4.994 Mobile Safari/537.36";
        long currentTimeMillis= System.currentTimeMillis()/1000;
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
        Log.e("getComponentMD5签名数据：","8zy8nbs9lyddx02slcz8ypmwcr2tlu72"+ "_" +sb.toString().toUpperCase());
        String signMD5 = MD5Util.m15777a("8zy8nbs9lyddx02slcz8ypmwcr2tlu72"+ "_" + sb.toString().toUpperCase());
        Request request = new Request.Builder()
                .url("https://api.zhongqihuanbao.com/tl/liveCore/mobile/live/getLiveInitInfo")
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
                .addHeader("token", Api.Token)      //getToken token
                .addHeader("userId", Api.openId)      //getToken  userId
                .post(requestBodyJson)
                .build();
        Log.e("userId：",Api.openId);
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
                runOnUiThread(new Runnable() {
                    @Override
                    public void run() {
                        textView.setText(result);
                    }
                });

                Log.e("getLiveInitIfo返回数据: ",result);
                try {
                    JSONObject jsonObject = new JSONObject(result);
                    String datainfo = jsonObject.optString("data", null);
                    JSONObject datajson = new JSONObject(datainfo);
//                    String uid = datajson.optString("data", null);
//                    String key = datajson.optString("key", null);
//
//                    //获取密钥
//                    String getKey=EncryptUtil.RSADecrypt( Api.ENCRYPT_FILE_KEY,key);
//                    //解密
//                    String data=EncryptUtil.DESDecrypt(getKey,uid.trim().replaceAll("\\n\\r",""));
//                    //                            Json格式化
//                    JsonParser jsonParser = new JsonParser();
//                    JsonObject jsonOb = jsonParser.parse(result).getAsJsonObject();
//                    Gson gson = new GsonBuilder().setPrettyPrinting().create();
//                    String str=gson.toJson(jsonOb);
//                    Log.e("ComponentList解密数据: ",str);

                } catch (JSONException e) {
                    e.printStackTrace();
                } catch (Exception e) {
                    e.printStackTrace();
                }
                getLiveInitIfo(liveId);
            }
        });


    }























    private void getLiveInitIfo(String liveId) {

        //第一步创建OKHttpClient
        OkHttpClient client = new OkHttpClient.Builder().build();
        TreeMap m = new TreeMap();
        m.put("enterWay","1");
        m.put("needBuyTicket","0");
        m.put("liveId",liveId);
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
        Log.e("getLiveInitIfoMD5签名数据：","8zy8nbs9lyddx02slcz8ypmwcr2tlu72"+ "_" +sb.toString().toUpperCase());
        String signMD5 = MD5Util.m15777a("8zy8nbs9lyddx02slcz8ypmwcr2tlu72"+ "_" + sb.toString().toUpperCase());
        Request request = new Request.Builder()
                .url("https://api.zhongqihuanbao.com/tl/liveCore/mobile/live/getLiveInitInfo")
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
                .addHeader("token", Api.Token)      //getToken token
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
                runOnUiThread(new Runnable() {
                    @Override
                    public void run() {
                        textView2.setText(result);
                    }
                });
                Log.e("getLiveInitIfo返回数据: ",result);
                try {
                    JSONObject jsonObject = new JSONObject(result);
                    String datainfo = jsonObject.optString("data", null);
                    JSONObject datajson = new JSONObject(datainfo);
                    String uid = datajson.optString("data", null);
                    String key = datajson.optString("key", null);

                    //获取密钥
                    String getKey=EncryptUtil.RSADecrypt( Api.ENCRYPT_FILE_KEY,key);
                    //解密
                    String data=EncryptUtil.DESDecrypt(getKey,uid.trim().replaceAll("\\n\\r",""));
                    //                            Json格式化
                    JsonParser jsonParser = new JsonParser();
                    JsonObject jsonOb = jsonParser.parse(result).getAsJsonObject();
                    Gson gson = new GsonBuilder().setPrettyPrinting().create();
                    String str=gson.toJson(jsonOb);
                    Log.e("getLiveInitIfo解密数据: ",str);


                } catch (JSONException e) {
                    e.printStackTrace();
                } catch (Exception e) {
                    e.printStackTrace();
                }

            }
        });


    }






}