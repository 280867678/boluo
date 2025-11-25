package com.seven.fenglizhibo;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import com.bumptech.glide.Glide;
import com.bumptech.glide.request.RequestOptions;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.shuyu.gsyvideoplayer.GSYBaseActivityDetail;
import com.shuyu.gsyvideoplayer.builder.GSYVideoOptionBuilder;
import com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer;

import org.json.JSONException;
import org.json.JSONObject;

import java.io.IOException;
import java.util.TreeMap;

import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;

/**
 * 简单详情实现模式1
 */
public class PlayerMainActivity2 extends GSYBaseActivityDetail<StandardGSYVideoPlayer> {
    LiveInfo liveInfo;
    StandardGSYVideoPlayer detailPlayer;
    TextView liveInitInfo;
    private String url = "http://alvideo.ippzone.com/zyvd/98/90/b753-55fe-11e9-b0d8-00163e0c0248";
    int i = 0;
    int j = 0;
    int k = 0;
    int m = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_player_main2);

        liveInfo = (LiveInfo) getIntent().getSerializableExtra("liveInfo");
        liveInitInfo = findViewById(R.id.liveInitInfo);
        getLiveInitInfo(liveInfo.getLiveId());
        url = liveInfo.getPullStreamUrlList().get(0);
        detailPlayer = (StandardGSYVideoPlayer) findViewById(R.id.detail_player);
        //增加title
        detailPlayer.getTitleTextView().setVisibility(View.GONE);
        detailPlayer.getBackButton().setVisibility(View.GONE);

        initVideoBuilderMode();
        detailPlayer.startPlayLogic();
        findViewById(R.id.button2).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {


                if (i > liveInfo.getPullStreamUrlList().size()) {
                    if (j > liveInfo.getPullStreamUrlH265List().size()) {
                        if (k > liveInfo.getLowDefinitionPullStreamUrlList().size()) {
                            if (m > liveInfo.getLowDefinitionPullStreamUrlH265lList().size()) {
                                i = 0;
                                j = 0;
                                k = 0;
                                m = 0;
                                url = liveInfo.getPullStreamUrlList().get(i);
                                initVideoBuilderMode();
                                Toast.makeText(getApplicationContext(), url, Toast.LENGTH_SHORT).show();
                            } else {
                                url = liveInfo.getLowDefinitionPullStreamUrlH265lList().get(m);
                                initVideoBuilderMode();
                                Toast.makeText(getApplicationContext(), url, Toast.LENGTH_SHORT).show();
                            }
                            m++;
                        } else {
                            url = liveInfo.getLowDefinitionPullStreamUrlList().get(k);
                            initVideoBuilderMode();
                            Toast.makeText(getApplicationContext(), url, Toast.LENGTH_SHORT).show();
                        }
                        k++;
                    } else {
                        url = liveInfo.getPullStreamUrlH265List().get(j);
                        initVideoBuilderMode();
                        Toast.makeText(getApplicationContext(), url, Toast.LENGTH_SHORT).show();
                    }
                    j++;
                } else {
                    url = liveInfo.getPullStreamUrlList().get(i);
                    initVideoBuilderMode();
                    Toast.makeText(getApplicationContext(), url, Toast.LENGTH_SHORT).show();

                }
                i++;
                detailPlayer.startPlayLogic();
            }
        });
    }


    @Override
    public StandardGSYVideoPlayer getGSYVideoPlayer() {
        return detailPlayer;
    }

    @Override
    public GSYVideoOptionBuilder getGSYVideoOptionBuilder() {
        //内置封面可参考SampleCoverVideo
        ImageView imageView = new ImageView(this);
        //loadCover(imageView, url);
        return new GSYVideoOptionBuilder()
                .setThumbImageView(imageView)
                .setUrl(url.replaceAll("\\\\", ""))
                .setCacheWithPlay(true)
                .setVideoTitle("这里是一个竖直方向的视频")
                .setIsTouchWiget(true)
                //.setAutoFullWithSize(true)
                .setRotateViewAuto(false)
                .setLockLand(false)
                .setShowFullAnimation(false)//打开动画
                .setNeedLockFull(true)
                .setSeekRatio(1);
    }

    @Override
    public void clickForFullScreen() {

    }


    /**
     * 是否启动旋转横屏，true表示启动
     */
    @Override
    public boolean getDetailOrientationRotateAuto() {
        return true;
    }

    private void loadCover(ImageView imageView, String url) {
        imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        imageView.setImageResource(R.mipmap.ic_launcher);
        Glide.with(this.getApplicationContext())
                .setDefaultRequestOptions(
                        new RequestOptions()
                                .frame(3000000)
                                .centerCrop()
                                .error(R.mipmap.ic_launcher)
                                .placeholder(R.mipmap.ic_launcher))
                .load(url)
                .into(imageView);
    }










    private void getLiveInitInfo(String liveId) {
      //第一步创建OKHttpClient
        OkHttpClient client = new OkHttpClient.Builder()
                .build();
        TreeMap m = new TreeMap();
        m.put("enterWay","1");
        m.put("liveId",liveId);
        m.put("needBuyTicket","0");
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
        Log.e("QQQQQQQQQQQQQ:openId:",Api.openId);
        Log.e("RRRRRRRRRRRRRRRRRRsss3:","8zy8nbs9lyddx02slcz8ypmwcr2tlu72"+ "_" +sb.toString().toUpperCase());
        String signMD5 = MD5Util.m15777a("8zy8nbs9lyddx02slcz8ypmwcr2tlu72"+ "_" + sb.toString().toUpperCase());


        //第三步创建Rquest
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



//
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
                                liveInitInfo.setText(" \n index/feeList: \n"+gson.toJson(jsonObjects));
                            }
                        });

//                    } catch (Exception e) {
//                        e.printStackTrace();
//                    }
//                } catch (JSONException e) {
//                    e.printStackTrace();
//                }




            }
        });


    }
}