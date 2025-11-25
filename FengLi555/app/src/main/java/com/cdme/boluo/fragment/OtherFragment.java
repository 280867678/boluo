package com.cdme.boluo.fragment;

import android.annotation.SuppressLint;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;

import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import com.cdme.boluo.R;
import com.cdme.boluo.Utils.EncryptUtil;
import com.cdme.boluo.Utils.MD5Util;
import com.cdme.boluo.View.Api;
import com.cdme.boluo.View.SearchActivity;
import com.cdme.boluo.View.SplashActivity;
import com.cdme.boluo.adapter.ListViewAdapter;
import com.cdme.boluo.api.ApiConfig;
import com.cdme.boluo.entity.FilmInfo;
import com.cdme.boluo.jiemi.DataJiaJieMi;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.zhy.http.okhttp.OkHttpUtils;
import com.zhy.http.okhttp.callback.StringCallback;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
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


public class OtherFragment extends BaseFragment  {
    public static List<FilmInfo> filmLists = new ArrayList<>();
    ListView listView;
    ListViewAdapter adapter;
//    public TextView tvother;
//    public TextView tvother2;
//    public TextView tvother3;
//    public TextView tvother4;
//    public TextView tvother9;
    public static boolean isOne=true;

    public OtherFragment() {
        // Required empty public constructor
    }


    public static OtherFragment newInstance() {
        OtherFragment fragment = new OtherFragment();

        return fragment;
    }


    @Override
    protected int initLayout() {
        return R.layout.fragment_other;
    }

    @Override
    protected void initView() {
        listView = mRootView.findViewById(R.id.listView);
        adapter=new ListViewAdapter(getContext(),filmLists);

//        tvother = mRootView.findViewById(R.id.tvother);
//        tvother2 = mRootView.findViewById(R.id.tvother2);
//        tvother3 = mRootView.findViewById(R.id.tvother3);
//        tvother4 = mRootView.findViewById(R.id.tvother4);
//        tvother9 = mRootView.findViewById(R.id.textView9);
    }

    @Override
    protected void initData() {
        if(isOne){
            getByAppId();
            listView.setAdapter(adapter);
            isOne=false;
        }else{
            adapter.notifyDataSetChanged();
        }

//        getToken();
//        getTokens();
//        tvother.setText("d");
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
//        Log.e("RRRRRRRRRRRRRRRRRRsss2:",sb.toString());
        Log.e("RRRRRRRRRRRRRRRRRRsss3:","8zy8nbs9lyddx02slcz8ypmwcr2tlu72"+ "_" +sb.toString().toUpperCase());
        String signMD5 = MD5Util.m15777a("8zy8nbs9lyddx02slcz8ypmwcr2tlu72"+ "_" + sb.toString().toUpperCase());


        //第三步创建Rquest
        Request request = new Request.Builder()
                .url("https://api.zhongqihuanbao.com/tl/index/feeList")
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
//                        System.out.println("QQQQQQQQQQQQQQQQQQEEEgetToken:密钥:"+getKey);
                        //解密
                        String data=EncryptUtil.DESDecrypt(getKey,uid.trim().replaceAll("\\n\\r",""));
                        System.out.println("QQQQQQQQQQQQQQQQQQEEEgetToken:解密数据:"+data);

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

//                            System.out.println("QQQQQQQQQQQQQQQQQQEEEgetToken:解密数据:"+gson.toJson(jsonObjects));
                        getActivity().runOnUiThread(new Runnable() {
                            @Override
                            public void run() {
//                                tvother.setText("/syncUserInfo2LiveModuleAndGetToken \n getFreeList: \n"+gson.toJson(jsonObjects));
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






    private void getToken() {

        //第一步创建OKHttpClient
        OkHttpClient client = new OkHttpClient.Builder()
                .build();
        TreeMap m = new TreeMap();
        m.put("name",Api.zbInfo_nickname);
        m.put("isLogin",1);
        m.put("isRisk",0);
        m.put("sex",0);
        m.put("ntoken",Api.zbToken);
        m.put("userId",Api.zbUid);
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
//        Log.e("RRRRRRRRRRRRRRRRRRsss3:","8zy8nbs9lyddx02slcz8ypmwcr2tlu72"+ "_" +sb.toString().toUpperCase());
        String signMD5 = MD5Util.m15777a("8zy8nbs9lyddx02slcz8ypmwcr2tlu72"+ "_" + sb.toString().toUpperCase());
        //第三步创建Rquest
        Request request = new Request.Builder()
                .url("https://api.zhongqihuanbao.com/tl/auth/userService/mobile/index/syncUserInfo2LiveModuleAndGetToken")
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
                            getActivity().runOnUiThread(new Runnable() {
                                @Override
                                public void run() {
//                                    tvother3.setText("/syncUserInfo2LiveModuleAndGetToken \n getToken: \n"+gson.toJson(jsonObjects));
                                }
                            });

                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                } catch (JSONException e) {
                    e.printStackTrace();
                }




                getActivity().runOnUiThread(new Runnable() {
                    @Override
                    public void run() {


                        if(!result.isEmpty()){

//                            Json解析
                            JsonParser jsonParser = new JsonParser();
                            JsonObject jsonObject = jsonParser.parse(result).getAsJsonObject();
                            Gson gson = new GsonBuilder().setPrettyPrinting().create();
//                            tvother4.setText("https://api.zhongqihuanbao.com/tl/auth/userService/mobile/index/syncUserInfo2LiveModuleAndGetToken \n getToken: \n"+gson.toJson(jsonObject));

                        }
//                        tvother.setText(result);
//                        Toast.makeText(getActivity(), "OtherFragment:"+result, Toast.LENGTH_SHORT).show();
//                        showToast(result);

                    }
                });
                getFreeList();
//                Message message = new Message();
//                message.what = 1;
//                message.obj = result;
//                handler.sendMessage(message);
            }
        });


    }



































    private void getByAppId() {

        //第一步创建OKHttpClient
        OkHttpClient client = new OkHttpClient.Builder()
                .build();
        TreeMap m = new TreeMap();
        m.put("appId",Api.zbInfo_app_id);

//        m.put("appId",Api.zbInfo_app_id);


//        {"":"游客-ff223-70889",
//                "":"1",
//                "":"0",
//                "":"0",
//                "":"ZFrXiNEJcdxvjhprTj6cxbW/Q+VIPFetu5Hw2OeX1+ZQx7IuTW00X86o7izPVd3lmod1ogfd/jXFS7EPywlIbA==.RfyjsANMUfkWALn32LOk9zjRZAVfLFqpEPnFj6O/u5CbtHqyymvT54O7QPVtiMUyRecgeehNnc1Ki2VwDUypg2y1cyZY9asjGfY15LH/eylhBXu0gv6R7EiVAim+Teb1mi/voOybolkDIbk48zU0Fex8Gwfz/kvOugCFbfLJdq4=",
//                "":"d727a4f1208341bcc18b14b06b2255cf",
//                "":"https://images.tthykps.cn/new/head/20210125/2021012519470396115.png"}




//        m.put("pageSize","40");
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
        long currentTimeMillis= System.currentTimeMillis()/1000;
//        String data = "{\"bundle_id\":\"com.doecn.blmv\",\"token\":\"3b7a439549a63153594b5a14724400a6\",\"oauth_id\":\"b2c305bf92a9dc90af3eae369764e54a\",\"oauth_type\":\"android\",\"version\":\"3.1.5\",\"new_player\":\"fx\"}";
        String datajia = DataJiaJieMi.m15641b("ljhlksslgkjfhlksuo8472rju6p2od03", jsonStr);
////        m.put("data", datajia);
        String sign = MD5Util.m15777a(DataJiaJieMi.m15636a("data=" + datajia + "&timestamp=" + currentTimeMillis + "kihfks3kjdhfksjh3kdjfs745dkslfh4"));
//        Log.e("RRRRRRRRRRRRRRRRRRRRR2:",sign);
//        Log.e("RRRRRRRRRRRRRRRRRRRRR2:","fe0aa923ccce6b61ea9dfea83d16f962");
        //第三步创建Rquest
//        8zy8nbs9lyddx02slcz8ypmwcr2tlu72_APPID=15&DEVICEID=A93745164B6B7FF3&RANDOMSTR=NLC3IED5HGZGDLBV&TIMESTAMPSTR=1647152406
        String signMD5="8zy8nbs9lyddx02slcz8ypmwcr2tlu72_APPID=15&DEVICEID=A93745164B6B7FF3&RANDOMSTR=NLC3IED5HGZGDLBV&TIMESTAMPSTR="+currentTimeMillis;
        Request request = new Request.Builder()
                .url("https://api.zhongqihuanbao.com/tl/shop/activity/searchActivityListByAppId")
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
//                System.out.println("QQQQQQQQQQQQQQQQQQEEEgetByAppId:"+result);
                getActivity().runOnUiThread(new Runnable() {
                    @Override
                    public void run() {
                        if(!result.isEmpty()){

//                            Json解析
                            JsonParser jsonParser = new JsonParser();
                            JsonObject jsonObject = jsonParser.parse(result).getAsJsonObject();
                            Gson gson = new GsonBuilder().setPrettyPrinting().create();
//                            tvother2.setText("https://api.zhongqihuanbao.com/tl/shop/activity/searchActivityListByAppId \n getByAppId: \n"+gson.toJson(jsonObject));

                        }
//                        tvother.setText(result);
//                        Toast.makeText(getActivity(), "OtherFragment:"+result, Toast.LENGTH_SHORT).show();
//                        showToast(result);
                        getToken();
                    }
                });

//                Message message = new Message();
//                message.what = 1;
//                message.obj = result;
//                handler.sendMessage(message);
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
                .url("https://api.zhongqihuanbao.com/tl/index/live/list")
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

                        System.out.println("QQQQQQQQQQQQQQQQQQEEEgetToken:解密数据:"+gson.toJson(jsonObjects));
                        JSONObject json = new JSONObject(data);
                        String dataList = json.optString("dataList", null);
                        JSONArray jsonObs = new JSONArray(dataList);
                        for (int i = 0; i < jsonObs.length(); i++){
                            FilmInfo film = new FilmInfo();
                            List<String> list = new ArrayList<>();
                            JSONObject   jsonOb = jsonObs.getJSONObject (i);
                            String pullStreamUrl = jsonOb.optString("pullStreamUrl", null);
                            for (String str:pullStreamUrl.split(",")){
                                Log.e("直播播放地址"+i+"：",str);
                                list.add(str);
                            }
                            String nickname = jsonOb.optString("nickname", null);
                            String avatar = jsonOb.optString("avatar", null);
                            String pendantUrl = jsonOb.optString("pendantUrl", null);
                            String lowDefinitionPullStreamUrlH265 = jsonOb.optString("lowDefinitionPullStreamUrlH265", null);
                            for (String str:lowDefinitionPullStreamUrlH265.split(",")){
                                Log.e("直播播放地址"+i+"：",str);
                                list.add(str);
                            }
                            String pullStreamUrlH265 = jsonOb.optString("pullStreamUrlH265", null);
                            for (String str:pullStreamUrlH265.split(",")){
                                film.setPlay_url(str);
                                Log.e("直播播放地址"+i+"：",str);
                                list.add(str);
                            }
                            String topic = jsonOb.optString("topic", null);
                            String liveCoverUrl = jsonOb.optString("liveCoverUrl", null);

                            film.setAvatar_url(avatar);
                            film.setCreated_str(liveCoverUrl);
                            film.setTitle(topic);
                            film.setNickname(nickname);

                            film.setTags_list(liveCoverUrl);
                            film.setCover_thumb_url(ApiConfig.URl);
                            film.setDuration_str(liveCoverUrl);
                            film.setListUrl(list);

                            filmLists.add(film);

                        }

//                        String type = jsonOb.optString("type", null);

//

//                        getActivity().runOnUiThread(new Runnable() {
//                            @Override
//                            public void run() {
//                                tvother9.setText("/syncUserInfo2LiveModuleAndGetToken \n getLiveList: \n"+gson.toJson(jsonObjects));
//                            }
//                        });

                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                } catch (JSONException e) {
                    e.printStackTrace();
                }



//                getActivity().runOnUiThread(new Runnable() {
//                    @Override
//                    public void run() {
//                        if(!result.isEmpty()){
//
////                            Json解析
//                            JsonParser jsonParser = new JsonParser();
//                            JsonObject jsonObject = jsonParser.parse(result).getAsJsonObject();
//                            Gson gson = new GsonBuilder().setPrettyPrinting().create();
//                            tvother.setText("https://api.zhongqihuanbao.com/tl/index/feeList \n getData:\n"+gson.toJson(jsonObject));
//
//                        }
////                        tvother.setText(result);
//                        Toast.makeText(getActivity(), "OtherFragment:"+result, Toast.LENGTH_SHORT).show();
////                        showToast(result);
//
//                    }
//                });

//                Message message = new Message();
//                message.what = 1;
//                message.obj = result;
//                handler.sendMessage(message);
            }
        });


    }












    private void getTokens() {

//        Map m = new HashMap();
//        m.put("name",Api.zbInfo_nickname);
//        m.put("isLogin",1);
//        m.put("isRisk",0);
//        m.put("sex",0);
//        m.put("ntoken",Api.zbToken);
//        m.put("userId",Api.zbUid);
//        m.put("avatar", Api.zbInfo_avatar_url);
//        JSONObject jsonObject = new JSONObject(m);
//        String jsonStr = jsonObject.toString();
//        Log.e("HHHHHHHHHHGetTokens:",jsonStr);




        String UserAgentHUAWEI = "Mozilla/5.0 (Linux; U; Android 8.0.0; zh-CN; HUAWEI NXT-TL00 Build/HUAWEINXT-TL00) AppleWebKit/537.36 (KHTML, like Gecko) Version/4.0 Chrome/57.0.2987.108 UCBrowser/12.1.4.994 Mobile Safari/537.36";
        long currentTimeMillis= System.currentTimeMillis()/1000;

        String signdatas="8zy8nbs9lyddx02slcz8ypmwcr2tlu72_AVATAR=HTTPS://IMAGES.TTHYKPS.CN/NEW/HEAD/20210125/2021012519470396115.PNG&DEVICEID=A93745164B6B7FF3&ISLOGIN=1&ISRISK=0&NAME=游客-FF223-70889&NTOKEN=PUOSMJK6VTIS7VLJ0PGUE+ZHYVAFQPPSYR+T/IK09DXGK81RULWRJN059YYFPUUUJWIM24GOM1SRCE2EILGWNQ==.PRYD4ADV2O0LASBYPYMFZHFGHL75OCJ82DYCSH8GN2PI1VI6AI7QILRV9QIMJB6HO2MRJQ5X05UGUPPVJOHUTS3ZLTHT6HS0QGF9UJ+BV4T4RZIA4BSJUUBRJ7KSTBWX1JPF9NREPLKAPE9KX9WBICHSAS8A66XH4IW437CFMVC=&RANDOMSTR=G3CCMPQSZNVH77NL&SEX=0&TIMESTAMPSTR=1647250252&USERID=D727A4F1208341BCC18B14B06B2255CF";
//        1647249663
        String datasing="8zy8nbs9lyddx02slcz8ypmwcr2tlu72_" +
                "AVATAR="+Api.zbInfo_avatar_url +
                "&DEVICEID=a93745164b6b7ff3" +
                "&ISLOGIN=1" +
                "&ISRISK=0" +
                "&NAME="+Api.zbInfo_nickname +
                "&NTOKEN="+Api.zbToken +
                "&RANDOMSTR=NLC3IED5HGZGDLBV" +
                "&SEX=0" +
                "&TIMESTAMPSTR="+currentTimeMillis +
                "&USERID="+Api.zbUid;


        Log.e("HHHHHHHHHHGetTokens:",datasing);
        Log.e("HHHHHHHHHHGetTokens:",signdatas);
           String signMD5=MD5Util.m15777a(datasing);
        OkHttpUtils.post().url("https://api.zhongqihuanbao.com/tl/auth/userService/mobile/index/syncUserInfo2LiveModuleAndGetToken")
                .addHeader("User-Agent", UserAgentHUAWEI)
                .addHeader("appId", Api.zbInfo_app_id)
                .addHeader("appKey", Api.zbInfo_app_key)
                .addHeader("deviceId", "a93745164b6b7ff3")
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

                .addParams("name", Api.zbInfo_nickname)
                .addParams("isLogin", String.valueOf(1))
                .addParams("isRisk", String.valueOf(0))
                .addParams("sex", String.valueOf(0))
                .addParams("ntoken", Api.zbToken)
                .addParams("userId", Api.zbUid)
                .addParams("avatar", Api.zbInfo_avatar_url)
                .build()//
                .execute(new MyStringCallbackBaseInfo());


    }







    /**
     * okhttp回调
     */
    public class MyStringCallbackBaseInfo extends StringCallback {

        public void onBefore(Request request, int id) {
        }

        public void onAfter(int id) {
        }

        public void onError(Call call, Exception e, int id) {
            e.printStackTrace();
            Log.e("onError:", e.getMessage());
        }


        public void onResponse(String response, int id) {

//            response = response.substring(response.indexOf("data\":\"") + 7, response.lastIndexOf("\",\"sign"));
//            //数据解密
//            //response="F3844E5942DDFCD788F5C43DCD7D796A412A3A39051A775CDDEDFFE6809EB2886F75E864B3C9E9B28A32AF48E7AAE7542ED13951B760F087EF100C2E127B966F503B12A07C5089CAC9AA54CF013FB43DCCD85A6FD75F2019FDD8B30A63824AC7871995F4A5D0E73E97FB4D223C6D527F9316FFA52CB9B64FA12B6B02DEDACE3FD4419DC38DCA05AF46F37652632AB4CE2AA5A4DD173059C2C21C1D792E68E55F0CD77FC13E9F3B8AF3B396BC106C2E12E30D4C5021520DF67D3150EA707018B6D40787BCD9025DD90B1736B3658D8FC85DB34004CA2C1FA7FA14462714BC82EC7BDA1CD06D8513515223AA162BEF9E5653A506D71CEA7CC5F15C73D3C6270922418F4113618F6DA57C8400AEFF38AE19EA49E5E3FF8C9645D164270277A7705E9E94C7BC7FE6CD6BE4BCAC780826E45F891523B06D6F859F9B605DC7B1296CFC4C5032680FCA557F5C8EF100153AD91887AE367E423591CCFFBD7AD02B31144DF1962E111EFF3699D34ABB78C2E1A7250F1932816039130E3E77D5B9B9CA0FADF2B5321001A6487DB350F637500CFBA28901F551F844201D8C6700D9884F9A064C637F6240AAA1F7DBD254F4A8DBD386D1CCA687B6159F9F6D84612879D6FF8B087966E9AC1C050F5521A46B5B489E2B59CAED2AC580EB19E40D07844C40890A6DE972E855629531B77F86ED79861814D8423DFEF4E130D6DD83208F4221FEF22D4B2505E7A81A9C7A7329C80F5900E315D38C205C7569C5DDB1482C1A8C3AF3B40CD1756E43239DE580452890138B4C0F97914F231EC9709B1C96091076160EC5823C97F13A38B62CFEC06330C5B59EC1C5106069EB15BAB0066FC6A66DC1C5765DCEC5747E7C589D5158BBFAA092579F720A2D8446BCD11AF4AE5883BE8FD98AE9019C9D56AA8227766FF30B77C4432DA668CDC5C3B3F7CA1ADFEC742DB1C8AC9621EC20403A5F2AAF8F8DF8E1BFFDEC042D4E77F03B56364D162CE0F58266C48297295C9E15D422A92ED96B9295A80B7E8631A212FF093A6475770CE1D0157347F0AF2BFB992CCA9ED491AA3DD5934A4A2ECC2F7199F630626B54245484F9CECF50723B447B5D277BE181C172CF7EEA17CC55079DD9FBCE16FE76734B0B38BDE81DF43D4AA98628F8511017AAB52AF84EAA6363643ED05B04EF63447389A89B7B9D1E5B4E9F6D84A5B501EF32E10F3BDB8E2D971EE709BFA1999E1ACF8606EC9311DE3D5D4980666D8795D3944380145590FF289FAB98DC8754C1980FF6315EB04D3356EAC239F94B394D23D0A44C131D971C913AAB3E078E9ED285678AA64CFCDA5707C3A59AA83D2B5885DEC4D36239638C0B47D524E3C20E4784146A9C28101C6AD17487A45203EEF0DFA19DD1F8ECEECE058CEE73ABADE97C1B5AC1BEFCA578F2A01D885D7E50DFF5F2A55DFE3EEA60EB7092CA32CE1B0C24E2398D0A3761CBAD8C500DFB617CB9013A13B942AF4C149117C4C806E38C5337A4BF8CD9CFEBADFEEBF0C4C3F600041A32FD098FD80D5430159FE55D9F60017D0CE70DF7FE6016BACA3E2C1D5F57908041F33E2D3FA9C01D4BA55EA87D59CC2E4045ED6B3003D9AEFAF97148F20CE6E292DA165AE4BA25A716833285355310A668BA56A815EB738AF36DA39D8934A3B3D6172FFE327822B0679D7FA9CA57C8E207AB62B23377C7D8C3BFE66574FEEDC8531F7209F243CFE7F095F338E652C9362F53B641F27D02D01CB53231E1ACB41174E7723F79B25C656189AD8212A94033932ED683E1BFA04D40CC07458F44744884EB433A010916C813BECA4F2B723C1142EEDA968AC4F6949DB6B10D4F99CF3D1EB339F7BC362915FF0A8A861E292A3FB7937F1FD6B99942B99FBF353AEAA5B443A8B667EC0E4B585D3CA0F67F5388F55C67A19A32A9B656A7B550282E5011AD7C026821ACFAAC3918ED58314410BE8C16E9919B6088A9BCF65B95FF2095BE0EAD4331D8D3D6BEB62622D86AA03ADEEC6AAF6BB0E2E65DEC0C8012757235823E6B6EA8280E7F43F7D158ACDC5E5B485B297AC2B8B4C5D3E3A61EB4D3C2964B9627AF2022BD52C10C3FEE09368414CCFFADB7A4C82F094CAF1D299694198DBD720168B467A8C15831EE96633FB51D36FF219F002B9BE54711C3A643D08F7FE113EFA4CE325CCA561D1CDAC87AC91B0E802DFCF34CA9C420FA63614037979B0A18A658D1D8BEA89C5E2AF318A6446206ECE5E83191B5EE05F61DAE74A67D487C896BCDAEC686B0E2D0E146828237EEF276CF50C307AA1DBE390AFFDF80EE4ABA266CF3D53E7F3B11BE08A2B3E4FFC3BE670CFFC8F7AEB47F378AD85DAAE1B2FBD92189965E7CA48D74463FF0DE099E3027797A4B3872326BDD0FF52E080BC6FD06CDB4FFE2BEE6A269D800FEF33AB623E93FD76522A24D0BB42EF7E0AABC846D007F52A681B1310C4507498E464CADA79CAE28567C61261815E968D07582ECABE40C8103C14E2220488A84FFC5ED9F20C20A73A0F3C3DFCB8D48A11E3A0ACD322A38AE80EBA4D70A644F59A85EC6A53027D7560CE3D64619BE059F28CF7E4784E27A3A83739E06DC9EAE8714345FDC2510BAC35531CAE74571A277AF2DBB5509B976AD4402C9D90909AAC08BC64C39F143C9242E18CAA11568F990E2F9490523D5E48728E233F02F70A7DFA3B091A1FF84D1AA2216DFC2C444FE3BA938D0FB10B9EFCBC20776E980CDCAA48948DE7BAC2D8550EA1BA32CCD8DDC9B44C063EB8139D330A3B3FB43B7508A9C831B968E1B473CEFAB5061F15716708B230843C77A143E825FB5B42BDB3FCAD5B067AB8518D67100FFA2637E0F97A2D5BAF24DF4373DAA69B2024EC70E991DB9A2BA9E39063C3354D2FCD5B80807E661AB9A7791FA336729C8301FDF9F471B5DE81365FBD82C968B5C219E0FB302FEA097117F8E0E73E9E9456BE1D306D4D99F56ED4A056BA59723C981B624BD9AD35BB9894D46BC2819D3F4DF60FA08D96D1A867B705DDB49FFA5C615EB40E68A9264D4710CE66FE17901E916169DB93A7DD08E101EEF0BC81ABF56FBB5A8E35ACAAC748A655ACBD38E48DA74ECC8CB0BA32C3F13D780C71E86CFAA2D3596B48FF2D78DADE1590B13237816CCCCA4312A375F8EA4464AE86F7443DEA511BEBDC3CC220DD942F8823E194BE70F300FAC2423F5E5C8D8B67CCF5716C4C2AE107023463711FCB9DB24A419F588E98F088D36EB776AFB87815B17130E9A07AAAFFFBC0CF3FC7B2382798A0B335BE501324E0838D4147FAE74A49B6984E37C7EFA63841EFAD99E66EAEECEE320C5F78D8412F466275D3641DCDA56376630175858719635F18632AC1727DFED185DB97B2BE336690918ECD8B9F4784CF5D22031BA14F772147D6FAE1D8219AF7D2AE2B8CC44DEED716A1360EE17BF979A83D664A7BD4824A9B91FA84F09E9BF6B00E9FE79F63A383D73076B263805087ACC7EF4E2408EABAE7683672D0F19A4C872EA0DDAFD9293C82A53B53D9B5CD56A61F5B992A67A9D1B2098351650D80F4044678AC5CF2EF19280E0977982C2E6AC3A1A734F01E4AE078726AA650F3A0CF18EDC8DB76D8A8760F8A6311FC5D0A02C14868566B1F3A38891BA35DD4DC6C60D27426D15F49042C9F5379DC9E88FE1EE66FE2D73C3A333B5FDF94FC9AE764D7CCBD4B177B56B8D8CEEA6130A1E57F2019692FB4C56DEDA90B65DF40914137151707BDB96E0E4F8F540DB7D42F71C12ADEC71D1BEA4111D4A8F80780A0BD812E3A92FC82BDC58F85692E1D2FBA8223A413A546ACB8FD551CA02D4FD36C5A59889EDA1F0D1DBA7E92F1AAB0BAAAD61D62F3585CB60FE9F2CB6C483ED428F4692CA8D528E51E2ACB3EF69D904C3A599547C19515F4A1FBA1635D36A6270506D04E8F651BD5E98196C473AB68A79F79C9EA7B15B51BDCCC6BA3C8AEF8FD8C6DCAFDF0AA79235D415E49A5215637CC026FEF74003CD3A9BCD02D9740CDC154520BFE30C911D0DCA7E0A22DCD607B5EBD69F3A65C8D7477808BF2E5970A0E3ADD6D6EA2F1EE9371EB3DAF1026A2C582EDA8058E46A03547BCA1E45133D8DFF114CCA7A4242169D16BBB1F3A5A1C9D3732ABD82648D818D175609441476897D2BCEE829E4B3C94530DCE9BA22A0BA11AA62D2A33B87021C4DEEBD331C69786C0A44077F13DE20DE42E9D205C2E51FDED52C18A928DE6830C49EC772CA44107B568FED1B2598586ABF54DD72EE69823B79522EA7E9D96E892541599CF3E9E19E5A153EFFCB55E604368078261CAB1BD000D4584CC53A94814BBE5C4FF24F830347B38906B3D78306F99723F61A3CA82C4E34997369E3A3DB5E98870F46746D2CF512272E9A2357090F9331F06F22EE42855769763CCD96D39D2622F32157C37873A7C3B0965A477AFA1530B70145BF9B9F431577047784846B451B6466D57300BCB4C72B6AD3A8427A552FFF199F0A9EC48A0C32E6C8A06613E1B111B8320F36EECDA7F9A15DF68646A6F454F694A206F7E3F2B27A73FDC84D736ED41A844DBDD78D54046C986997716C729F088F9E545E30679B8205766471B77EB2937148608538F0C3F5A291D39E4C00A406804DA5E3DC6287642AD80829751FEFDE696C16C4BA41989C78C313D76C3387745D63F25004CA23750D629146A6567FC4D618007660F4A163FB35D8AA745EDA89E7A038AC57A4ECE3212B33F383516FD5515D1E5E2B5957DE3A56BA6F821CAF8F6A7842856CDBACF17DB81918D1CDF8C4E098E7D4FF0ACEB228D967F2857ACA33BB0A0563F15571698FE3EE7CF38ED44A0E3D57D94D98CBCCE8431ED4E6D309AD0CAA47A8835E2F0674FB09F02F466B0EEC9406507A9F0AE7E161666C6A913DB5DE0F91320E9E452E5BBAB4A234D8898D4DCEAA821ACAF1037A62CEC0CFB0581C52BF58B0A9D4ADA7D12BCCA3386DD0878E0A4E551CA3AFE1CA4F3D0899BD785FD737ADEA74B48BC52974453C0CCBF6354F9E9BDD734118152A43A30AC128D93E7B3CFD4354FC143950A7994E0C609B2EF08465C0FCA5B91B27B844469CFF3D35AB3EFE8D3D07E8451FEAD8E55A0A7A92C5D3C4D99D7C308181B3792ED3B9D7E150D9DE563BD735AFA83CE1D1F9CB62E3E8E9C9EF1DF60CFF16AB5BE1606B31E48EA542A728A6918D076E82C75EB72EE1B53499423AD353FDBC977362473DE7B0FBCC46DE7B2B28442A9FF958DBFD9B417AFED8CE904412E1A9C06CE6331ADA36B754C8A88424DFBB483314ED4DE0674E1A6B0B7D449407AFD9B6CC673BDEE244A28996596CFE6DB3109D39AED6E325C3B196F862D2395536C6A09BF17407151CF8B3D98D4DEA6A4927AA83303840F0EDAAFB9C7CBF99A2DFEBFE03709937331393591B9903326F77F61529D2377FFF6998FA04E60AEA5599CAA38DE066E86AC76EF252E2CAEE4EC7E09EB5A91E9D32291F7806D5EDE2FB8C916C5168911031C13BC5A821F8A2091AAF0FF211D55617E3EDC725A5DB81DAE30FDECB5B718D65879DB97B4C462CCA7A8707445AABE9B7DC42637A6D47D7F188B355F6B59214A2F76887E9B0ADC2CDAA25ECD126D9EDFED15B60675E0106CCCF6BE93D824CC95054C5574C176EA229A8B7AE78505FEB63263C42C6A8F7279C66CA68318630DE451FDA12209B47A5D3F93EEE0683EBF13E2C2805778158B0913E14B95C984BCAF64A8F8417C1B1479523D58868D55EC4EA9E3B517315A44820C305857B919A2697917D486AFC57F8DED800550A965AEB6E1C5FE78A1A573D0B768367ED4B25957C40D0DC78A2822E354DC68015B6EE4F46288BD081872190D255A88B4C67AEB26008300066E2BA374BF517E2DA60CCFAD4F2C8CA65B3D04F949889541E948E72943B2243B1ABC518BECF043AD4AECF9CA50FEA82D6CFC81402E3368418943705221E4062E3EBA5F0FEF6DEA65A02B4A78C96A54833E655BE648316647B07E5B371E676C5DE08536F5EE5AC96632402EAC49EDBF406907A6946CAE9B37DC7FB85292BC52A21C33967840D26E0578614BB459930C0CCA5B4C5248C9AEDF8279715C69C00AD9DAA0CEAC006D3E830F4275867D10C406CBF8C798122AE65208CC42E982D0E2D81659EA0373A12FA8B73BCAB984F5D53DAC1056CDFD0E4CD0AB963443EDB1E111135030EE9FB7EE39127300A06BF4ABB13B7DBAD98472588CF57B42DC7D5B3393624C4FE83DFFE6924259904658E0AD1E154A4A5B09F65D7400EB51D18B778686499C657312E69B1F5A6A47E15EECA59F8B2ABAE5C0A6D5077D628AF3385BD53B272B0FCA9DFAA3BB4AF6C6A65CF22B026BC90FECC5C78B9A383E3D66AA05926701CC06EBEAE145B42A77C4E16BF32F14A49F4E49A55AF153D1417DBE83759D077719887DB64B84533442D03FD5B0479E18E657227B70434E44A4239A49CB1DEDF31D26CD52C0987B23972BCB59FD3E58B6D3DEEA630166A21D196803C1717F91052E0B78422EE71B458D103D8C454EE0F770B83A02197489FA10A5B93893AD2CCC9D44F447DCC768088554259FA96F9069A0F7DE4547AC28B31DE1D434E520D11E8DFDE97F44F1E65BAEE7689763DC2F63209884C0AA722C904BCC621B0E73FD6E4BDB8133C71D8FD82366B6C8A351DF8EEA98BEF7B01FE301188611ADD616089CB61D9C8C6818C320742A81F1A8C455F4DDF03BDDD6C93E106580B8F511DD0CDEA4D53E8FE45C022536D628DE976CC1A242D070B12ECC52F2A4C642E4B69FF7D3DDEE834671E262E7E02A62A41E63E81D551F5EAEF42E403A7D89AEEA7CE731C7FB248601747AF6BA0F78BC211DE48681D26B786AED822B0A0265CD9FE3B9A47115C6D74E9939F8DFD56B8390F7977CCA1BA1B8CA4AA32096FE2B52168168F0E1C22E6A58FF6F24F7C3A3303C01C6A9C88F8413EE0C06AD38478D7900BEC79E38AD82C4A86AEA414C4C909B9DE14AAB1D8AE13FFCDBA95A6CD783E18694EC9806374255989EDC5B8C4DB115C783B62DEA66C90705906A38E73756C640F3E9149E3AC56A2A66539B046390A7CF43EE7C39DF3CB9ED78C13899F8138A40868D637B34E872C1B64D636C64DE1B947A114D869B67ED7237B884F3159D084BFFE49373A7DF38F3F5B75DAA103AAE21C7D6206E90EB4C6AAF2D701E5A67E9D839D51AB30B99293970432F90B2B545EF80F3B668FE2119E596A2037AD79D41B6445F31ADA2865323ADB270FDB86E737B87F3D6F4132DF5789FCB26D6AA5EEA40BDFFEF096899303FB3784E8E9E44A91A0CFB05C0A7301E41A92BE92C807AE5F0F03A1CE1F181B56D8A7D1EFE6584842935F1071A26A64B0D4C169E0F39E099BFE35BD85CEBE49BCEB1D52712216F70C8F2D2C90336A70E504C4CFC696283088237B065BF9B5D12B11FE0A982B54DA77F4ED09BD50FF463BB87EDC8145EE982C38F97816C11D45415E40E8C664B3F21C1FDB97E145CACB1DE9CBE54D304EFBB016C22D7B8A7F0E86DE11B69BEB7B3D5DE5A8E5009CB21074CED3FA37F25F80429C21E5392EBF5C75C9FBD2602E05DBEE7E8447B7CCF91744679AC5165A5B00FAA6F4C687668A455545A2E130F059CB01A2B392204F57026D6FBA5B243664AC329E46706E903302B3112B5A6C382705AAAA549B5642AB13EE0AF1E4FCCE8F900E1B5846B5ED077DEA1DB59624AB03015C80E386A013A2033522672D0E6AF935FA272F4F7FF46650F2E6CA425014D8F200204E702C88083C0AD70A9E5CCD11907F86A39F4136905AA79991DE3785C704954CBB8054A208B8B66A42B909CEFBB38F476C9BB3792EB14CA45B6F93B2E781B5641EE3035EC9C6FBD81613E12B32C1F000FD423F55BEF3A7AB0BE83527DC22450EFE574FB68E599609B123450F1EA7F25EC9E19E01499E34838E372DC89A585ACABD689BFD37F149EB44AE9E063ACD9910EB5139578B7039F8B22E1404A2422940931B6B6C6CEACE809B098842F9D1B161ADF39611C6B308838F301C9951B212B0BA456A998F8AD415F0730B188332624A609A30E5AA3BA1F59A866BEE3057AC700F27C84A16D2FF18B4218C82BE36E3A274F2DD146E7B8388C218A9DA546FB8E0A04D12635C84233BAAF71AFC55997E5F4762477A1FBB063806A51EDD5B1BD8A4BF3E9F2969F84C78E9A00EEE68419E92737B78436F0DB982008FB083D2BAE25FCA90B90873C94D9CD1553AA1C4F9D6387401FDB3E0536DF450D9CFFE59A9102105C09D569D53602ACF3250996C1415A3FBB611C6B80441C5DA079B85944750B8BC66C3CEEF1CC334221F21C6AE9B812CC44BEDD5C6174E65EBDB0E693188DE57ED3354247987536AA0BF2CB6EABBE9497DBFC9E46C8793E3F2129281B7AEA7233F426D8F5A6744FA6C477A560B5C66EDC8CECA729D4B1ABF16437CB47DDE465DA43912AEB668C211CA5AAB09D31F0106066E364850D08A6A868408EFE211D09C9560600E4CD8415657B463B97DC2F7168F28B85F34B6E23C87B30E58381D800B6C4F6BB851FA9DE5C7970DBD346E3D770965C9E23B7390008E1AE01EC1535DC6F160ED168AED0C1D261E8CFEE67C0DA1FDF50D80E2B46C33D6C866DE3D30E8DBFF961C9AB9FF4B2D90585877AE6F11D6BA0A2A9D716C7DE259DC19DD25A7F8D5DB1928205764C57071E8168A5D0B808AA2DB921A9CE44B9AC9A6EF8645858FE3564856A265203AFEB1F412294E8D1200BDA9C03B8F454D5863A5A534EAFA75E7D4D25AEE015E1437ED5027485B5CE2E9807376A39F2FA2889567D5ED0A7E168CF6D985F75B79ED3EB2A564F3C58DC9182FD5901314B63B5C42EFE37F25944DF769A9C7DB1641A93C58BE6106C7DB1A71C74DBCD0E46625C62621E2AAE143B7A3A571A064662A583F68912A65D9A1C736BA21C40305471ADE7BB5F9D5721BAD7113CB3E6F4DC60E7F4DA7A18D14031DC05349AC5871AEC596AC955A2A1761456EAD0BAB05F70D30E137896E49B55921DD86176B5CB64D46AE90F01D7A31FF6BB409315E34C55EB1FEA591B14742B29B886B5B9F99FA5D70031AFBF2839B17C08AF4F31501CC06EE7BC81BEAC8ED3E54FA4A279D45D72F9C3D9BC82F3A97D546E85F2C074722A2182364AB3B96C6E75789D880FE9E77F0406C01E6E68BF21D58ECC20ECCF0D24F910A1B2CD30BFEB593762235190EA67E618417DB7BD21AB95DA3C2F3C89168CA7C8D3BEE8FAFDFA5B32E953894838C0D37AA860406FB9C0C36D37467F5AB7161F883A7908EDAAA469A3EE8672C40A8C1A81BF40FA7A7727EE65E93CC2DB4DAFC75AE93198E712555D18573EB9E185A2AE82DF03AE3608672577F590459A166C8CE87FBBF26F19F2B7F2B0C8BB3B8DDD6475ECC9C71F8A48455BAE0D45B406988825A9BB34974E5CF369DA12169F32DA75D9CA838574CC006728B1E4D62BF2B44CAB3EC367D6A3C6437337F35B5F4AAC99D46823848048E8686776F933A9F8E70CFACDA53AF9FF14CE7EBDD2DE9A12104F32F068A806C1C5995B65EEDBD071B7E58E03D546CDF2765DC07D3D7F42D24BB45170C42EBE2E7C102A66F44B2E92E39DA18B43765750365912809EA86B9770A93FCEE84E1556B40D54B549F9CD813BE3E08F940F7FEE1CC8A7A1879140B706E34E04ADC25AFD70875E55A2EFD79FD77A66AF61A833816378D0032BAD0470426B8411D64377ACD2370781181B465E031EEF5834BFC5CA7F2411303C9C219A83BBFCE2EDBD69B3940C231F97260789D8B90BBC7BCB0A704F035399E720CC02C5E9BFA69C464F13969749CBAF48F1678DC9192596EF31930A86B73EC55D9EA335271B9CE2DC8DF6FDF6C0701672BBF27F21341699502BEC34F6480637A41D7B301E79BB9A2F39D7C33A1D768C7525F7D1836CF650903E98DBDF95EA416DD6C42D463C1324CCAE930D63CC5DB12AC9547DFF755B80BC1C7EB26E634C0AB706C3F2E03CFDFB2DB181F3AB47C7946FF91D696344DE1A36194E5E34B251075A2A1FD0B3AEDFE526DA91D0E943F1C39076E346D52C96E01FE9D3E38869E9A9F6A44FC4E76DE94B5EB9D677A2A07BEFC7FEA399A00702E78490E8FF5529CE70513AD8EE55D4CE5D771D55C821275BDED013FA5CA7EDB3AD92AAA67B9CE6DDE4099EA4194F15F89510D24976C6F90C8ADF3C259526BC136D1E5F2DE9C6136A03E5908BFBF060714D02827EEA5F039209DD4A61E8876EB5548A03E6C05C5E14AB41C49431B6A79BDDC6EC8FA9800A26C87094F97CA81AAEBC5A8C6F085FFB12ECFD77F38CAF8A68CB0EA734793949F524A13C7883281365F1D177C66ABC2AE89EDB866FDA1972E8DA089F866B454A3B6ACE179AD9EC5C322D66BB19F96474149B2E666945F26D249A1F97032E7814F0008109E7A967D67F98B0CF45413334D368013568637FE5BC21E11C86CCC806FD7BEA5E6DDF584C66547FE68FB37E921EC40DBA1040CFE2E3A1DC96B9A041A7B505AD2047E9C2FDC1AFC07F3392EE89BEE8F82952DDE3CDC1B34F6C2F26D289E307870176D7F48907C5B39D2C5CC5309F237CA646D588473C816FBF0716CCBD84E33ACA91B8BC4A8C59E9A5214856195E16502DE68D37D263509115659D3BE01D29D790712BCA9514C30C9990237AFE42CB5CEE34EB4AE67134F6D489669907AE0EBB3672E5BAA22627D02F3E3590EF1A3BD09EAC06A0C9DD5405AC5E2D7F05266531AF5DBF3DA32FAD57F96F3CEC181FF6D8998CF4099CCDD63783A55D681ED09EE7FC7E596268BE8AC49A52ABEA7A5718B671274BFCBC0DD426728C4302AFDEB529AFEA965A7D2ADE64BB95DBF2AEB22ED83F727A6B50A8D4D751E6760876C1409CE9B43719214AA155630FC8520022ADF942BA489E8F4F5727756BE49DD60A91CAF20CFDA80B950B800147227DFBD7A01C606C0F59559144BF791A2EB32F2FDD608543A818425126667586C598E403C0F5A642BFA38DEF48795DF234A2F672A0171D730147FC37F2DFFB707B80C5B787BAD5A1C499806B2D52822A16EFCC6D1721D09E5B0D7C39F20BA34C74BE843A8A2ACD6BFC0034CA37B8AD26629578DA0795315A7B0F8B5806719807A6973DBA00CEC24DA26C8AEB6FF1DD3F55A6082E3EB0FDA443DC84B06432A6B50FBC4681542B6F44A31A6AF5727A6D37144EE1810B30C6183200D122C59DAB3BAB629312DB9102DE1CF85E7ADFE567A8CDCA41ED874210172F0488AC192B725E96A413863C4F9ED02869FA41889EE7C67CD972B830CE99A04526F61504D370DB8CE03ECD0C82F73189138868B2BF02A87AB007A570893E59A24E85C788487206683DD4EB0BE33521F71D64DC8ED67379F5B28CE47903386A217484E106FFBC04B33C3BFB924600F5EC34EBCA66943F502380FF46524CBC44BEC69A55AAA2505A77A85DD6E44470D281DA1354F9A1F9FCBBDCAF0ABECB53B2A14E7BB4E320432158CBDF13A39AE76591ACAF7193C2AFDBEB9BAF103355D7B291D6B34FEB2E6A3C48CCA049BBC72BD0D97BA5EDB9070C527F7155BD3EB1C06C9DEF1DC7D43D2BF185CF340991B9BDF1D6DDA2CCC0E01EDE3C389B7396FC8040D46236D6AD4276212FCD2E9D94EA6E489712DCDF49D63563B821F2E2FBE628C167B8672C0CD19A6A2D3AEEBD391D6F93732B123ADCB00B5F45C7DD3E4B66B169F6E3928B9C911CD79AE1A08557A1D61B1B0A08DBCB45A19CEE9B75E49DFB6E624645FF9045FB458CFAFAC15382946B01E624AFC32474602FD6A023AC11630966CEF711E48A1832305309DC3CC5264EFC233B1B5F7924E34AFE2233C420A7649A0C402F354B9C5F4BE7E5C14D08F75AB90EDB677DFFC4BD18AA65435B7F914630B6D6A18F60DD48E7C3001F57B70A5E43247762AFD2D3BB15A67BF8EE2FFC7C18BCF2B9E3E77F794C254FA313C0DC88B776F5A115598C44DFD2B07C9B86A2997ADB6B7F520F21E74EB9C1A9CB6C1112AF17766D0848DB875BAC3B1EEB713A159030A028042C5B88EBDFA0571B254261B5C9FF79562B1935689016C15938623DB66BF82CE52902D894FE4E6675A79C55DB975B8A74075A99FB1C056D5CAA4FEBFA9D8244B50F43ECBEF52ED3DC84947240E19205C92C2BA1707634D7A385874237B45729396FE57B14650EBE8D6A0CEF58642B48A7FA2F83CA09CA937435F2C69481B0A82EC4ED5DCC01CF276FF2C67DDF0BD3134B5D3E2F66679446016CE9A402C687AE1AFC105721BE824783F075CFE2E28EAC9F6FAB0CB880E48C1375476428902A6C77BB1133855ECE1E68137B2B388245051B903E8EA98E854DA346171092DB547D614875DC8E4236A8F8826B9DC9F93F1BCCAF68E6E385C6B8A914A1CE5B666440DD686312D031199990E41C3BC7CDB4C10766E4A78F364AEA0E5EFA9F65D8AABAF47C8544676DCEDD89791EE6C4B77DA8AECAA05D4741F902A463137D8E2D976CE7E46776DCEBF754844615AC5C8EC8E1501513243FA9DF9DC67FBEE78EB4BC03A3A959DE58625A52CAC4F0A16B5F42BC3DA62EB63784758E1749227F7803E73E3E0E3F0467E44E937F05E5817746FCDBB77DCB79DA34749B8E71383EF87CCF69986E6E5C67F9738BE254FD2BC8EB671464CE2DC5A2729F3763DB534A98A78DB94E539F6103B5D30E6DEE63813A43F0D0DD42940F16FB5BE447CAC811C7382D3C317473A85E6EFEB00521EFA3CD71FDE500474CFF163F28A2D148DD9B8FBE77A24C3CFD78FC9775C8C50AD9452A3C0737F415FFC9C8F3F5472330480C9346C53C5515D3D78B052335E228D652BC0BBF54C20CE1588361414FD95DDC551D0CC7D0E6C5B4D377AA775753C6CCBE02750237850F3D38C7AD7DA1DB2257800F0F0A8AA24C8CFD7361BCF5AD37824D1FC809765175D2696F67CBF85FCFBFF9B8C50C48A9F68CE9C6C2664E711E5A8A9B96A94D17784A1F71F275BDDDF7FB1ADB16BEDE5F85A75F9EE1FA90D8960CDB1558EAA223F1C97C9788C415DC37A628D4BAF0628007D37F8338B6D35801FF3ED0E2586B2EA7B0E078E279A1F6D3568B809392FAF3A80089946507A6325C1708A467BD1C3FF2E44B27F186624ADB91AC68C8E8774598EAA4C0289B123F925B568DA64CD66BBAED39103A801715F478984747CDFAFA45F2AE8DD23E6CD80418F00108DE3DFB6ECD33F1DF6F76A3CDB4625FD3238D4496FB5CEF33DB411CE2261124A6019154D38A44DC5713EA2FE3F265D9EC3F1276A121AD7B79B7C8352608F873F6B98EE11903E5C6EDF3104855A80F686BE2579CD8F538C341AF887CC71BD7789882047C9F6947091A60E9DA1735E178AD207654CD7B6ECCCA0AD6EA29B3A2C8FAB9098D2CBCB28D04457866024C24E97828DFB66E95DBC3FBD424008F57C3EEF45CB32EFDA0249E56AA08241A9A0E387B7A3221D00F78D7A164019FE871F2254E9DBA0343C12E598C00520403941307B44B2EF72604B7623340E74AEAE3DB609A759663B66DDCDE0C50BB43FE8518F8818BAECE4133245D7672D616F09F42CFE20A13117CFB0034D14F4C2725368D19FB53F6D0F47E46ABF87A878B837E70EF548AAADE256E71BD8315E206DA23E54B925E482F22ED3F9060B722CFA76AFAE66B046BBFC436D42446CFC837713F81D5F3499E83F3D91AF90698C40A478326B987E9580226ED708BB0D31DA20770EDAFA4B802E65E7A04EF90A8E11FA4085335C56AE0D9460DC3F4322E14A323D1C000831B050F5998C11DBF8B4688D8FC41F1B8821A44C70AC889B3EC6C4F2A312E3EAFD878B9E06520D47E0794F1112F29B5B5B0B25494E52549FD0A130582A02D5D74250C8D3582C7C8D0B7188F28FCBC30D8E85BCCA0899BCD14BC2F4B1827C87DE194ACEA3D5607F779F3FD9E8FF20BB2C7B10ED47482ECE226A7A807870D0CA1562E4CEF4D640692FD17A84A6322E746917FD24AD3DFF8017CE9E00EACB837021D3656CF4EE594A0B701E1B19610F60F1E3339BCAD4730EFCAF31A4F625C57C21B8F62027684076227A2AD5B7969496BD74F6AB7C5AF03714BC1BF095C3A8225DA43DE37AC119B64636D745917862638F4B39EF33C2F1C458BB1B11FB41990AA568D2909CC5678EBDBFCC2F6DFABF83A990B6FCC14C27E25A352E3FBC3C07FA900605E59D9E4E196BEE4AB236F4F62896FEC2277838D60098642D597C7793E1C2ECADCE8D0A94FEF11C7BF8E2F6D452E80EB9D0EA0A49FE16BD0EC924CE86B65DB94CEAF5C8C96FC54AD6A10FBF82D5BF1E801F4F052B236914CD559C8F5CEA349CD398F280309E44A342215CA683712BFFBD99E3B4C94ED6C57645DD5329E84A46FB95E0AFFE59F2B7B5792CB295768C1E7D663D5322C4D6CBD4B6D0BFD92EE847DB110F29CA36AD85D86A4A2D32F1CF207BFADF796FE9954447EE0EDB70FD2FF052E18D7205535CBD1E3656EE98856D33DE6BB094DD21C1D37863DD8FF2CBE23CD5E3D538219A8AF836F16594472D0573B41874F226563F21351E75C754A9E65DB1548E1C90B62AC649D478BE262C988D5E8D705D8A6B7E5BEC119C9626BA089AA4D5AD18AA0AED8777BDE0818B695D38B0739F37D1A93BF5A0D1EFEEF2958F4344F43E0D3F407590341F920FCAF24E01B9D7D5EA4C770900523BF50F039FC409B5883B1BE53ACD2E675A7E4D1DA1E44B597AE772D88A58AEEDE4828ACD440E76DA443E588CB3DE26BAE6C4FFCEDD9980761D8597D13E4FF808F4CE6674119403E407D18F75A4F8E5F968EEE8809A5F549E5BB9C49FF2B4FEDF38B4A75EAD01A4E7964659E2F360D4790AF08A412D9245FBE234822DD4FF694C3A714F132AA3C6A133475D7EBE2123465DB54507ACD5F112B5311249B5728D72F27FA74A844CB07956D0A5EA77AE48B77ACF7C7A0266D9830E9DDDDD48099A8C280F29C46D0FFCE84E10AFF108CEFF043F3E368C07196B9A29B71BA7AD13E69FFF42FCA8CA512B4E7CABE1438E8D8437D5235A205E8D9440AE97E76CB18ABE9D3CD0592E653954AAF1143E3B2501BD8F321E96040A27BB1C28A05BADEC0043F9B08D58A7AEAC8BDA23C056F1E7329EF5429B1B58BDADCBD022C9CD9467718E4690E6E51780430ED0C8EE2E7A274B1798CB92737DCDF816851A4373A3A797DFA03A1539C82C94C44B84193543A7DB8CC0CD1C8A48B4DE6BA085112E9256CC8BF0B64266BDA0D598F31B3C26AA824B5536646F76C05BB56E473AEFA3F3A5505E9EF3269E08B925AD9BE4F4F42930D477387270E6BE2893E4F9E72092488B1DB9044D507A5D4BDEACDADD183A23075F7CEF593B4A808E34C69B220AB1C7C4F0443B8E4E33A7B5315F7F3A22B36B13DD5373D72067C2AFEA9A42EA973FB170EC9DF7A5C2D14767E83C5DE058A1EA6F92DFE9ACC3410E2E3C64A17825B8D4AE5A6F0ED5E491AC59C5C82370C21182C2C89D96AC6720E8C046B1D220EF175C185D6055B6CA0B95F1E87EAFD11CCA22F88E87D8D2332943F44DC0B9137C01F5B731DCB7ADB5113BB6D648DB5F7C56C62C2F956C59EF3843772B17CBAA57881EE6FA29AF15F106985EE5E22DC41F3D9B48EE071811A8BC9D87C2E215E618550955D1C60C65D41D4910B322D913A41C435E3AB161A5E06A605B9F1913B8FFC9EFDFA9F52653CB5599203B5A8961E19AFA587B70DCA9CABE1EDD24CD2C9CDFB01DF79BF62194A722CCEA3DCAFB5B5C2A4802690190A2EAAD74BF30DB1BA03573ADECA8645C56499720BFC3B56C02CD152B11065EE7FCA0A449E88BEF48134BF239D5E8703A07B1057716AC3BF251FC3C87381AB66D2D8000F821964E8FA9AE96E3F9AE97F7FA4FE53B7C8704CD1E59011B4A56356EDA77BEA5169F4A51CE67FBC1419B31642E049E48C2B45F4C199C7C4E7836F92752749CAA5FEEA7E88FA741438DBBCB83EA2662F2B8ADED1C892F007FC0620EC89D13E91F41960D000F18F8F8FB6743487F988355C9F52FD62657417EB5D2978F4A746D3BC74291044A341EB7133D5BF68EEB1BE6B44F787731E67003B30D3A2D761E9F62D219D72E4DCE48CE41361D6980606D3066049553EFAB00221EEC24385728BB372C0138A9B3E6C2ADC9D8705FB570BADE69A72A1A3DA5742410F673DCCF1258DBD995EE0A1839ECE921C2B1CA89C5605FFC9BE00F4BEE713A795347E714985363D16E44F3E3648EFDE153BB67F46684D8036F34D0D9115CF67C9D3912B8AB9CB7F647A6C8841206B09926F8ACDE541867DE9EA136838C4B58620B7A5A60EB2223E0447D03A4F485A02BC700A3E156F5A720359C2FA4B70A5773D92BAF2A75C443D9AB2372CE38D331B57D4CF1EB1CB375BEE2D9329B3548818F9EABA6C95663F0293B7E43321AA698A438B7C1B5FF34830188D8B697F31F512279565C2037E62F92AA972080C69B73B67578237C6AD161B337C24BCA6EE079C617EB5EDC8688BB9330AC369CED19CCEAA27452EE5D2185403729313969301E2D04B7CA6B02B3B73329BF3CD8482708593F0FC6151FF6600B5A65A0102CD3AF46FF2F64786171CD962AABDFA43ACC9E8A4FD7B3F075619254B638E8815253FF2C3058D8E8052123A895FE8D812D512370BB0BF6C197442889E3C0E24B394F85A0BFCC84E647BBDE7F66B56C219394127DDA4E430579FDDB73FCEB2230E46BEBCB60676536EA9332A3D9C1CE9DBADFCAEBAD3B7A266B463A49208F4C58031E5732EE41753FD89A5B51A2441F8C72335F1DB4A42EC14EF21F3E38FA7CFF4DB9DCF1760413FB2D19888CA67890067B274F5F3E4480A57F2E078994AF4E4D2ADCC5652201F5C85F01AA83050122993B10133A83099D333FC3A80713F6A48887EFC5D905A6D4C7759156C7A8D61AD07EF89B86856F11358B363BD560CF4892FE5D0984299BAAD04A9AEB33500B7A3CA7FAD51C0039257C0D08EFA06401F268FFC651D372FCE9990F84CE4DE1ED74F010DC057C5B03CAAF97045DDA29DB3B94517F6C183F555B81F4C1220A67EB0B2B5CE56C9AAC403F98DF9B506766C3826F80A7D2F8C19FE97CA5DB2F8561978C7EC94397F0422EA6DD811769A796FD625834F73B95D564685E3590734D3C43A6521F8143AACF33E70D7427C7108DE49DC9AA8161D06FD3A507DD651E8067663382AA3FDDA58CE42A08613B0108B5AB4072BCB8E7DC3B104136F0F2F0DC4CF0E4C2037EA722F8B01FCA5612E7EDE656A376E0AEB4C6C0C9106C231BB7E47DEBA6113DCAA876AA9A9403B67B5995F2F6B3338E93305485F420E1EB1452EA8CD80C28F7D15995AFA6B7BCFA70386BBA129C1B4301FE89C64463F153470E274F8189033D81112CADC06F5A735DE9E6203721D0698D2F47E7A35B92CDB85C1D0C6DC908A7FD4F0048D00FF250C7B43D64018155D4CA0FBA27B45E4AC582C36A28E90CFEFA5D3749496DB44553E59A547C65E7708E8EE278ED559247D1B95B665D2B733719F8AF173BAAC94B9CC340D243090990438FDF235DF2B03E4941485A3D41B17BF00EB25B624C82E92E5099E80B33AEDB0AAF9EEC1B53E6D95DC42EA543D56B89979F98FEF916CE8DDA012E438E616751A3C161DF6AE3863728082DE6A519FF2170C30B16F966845CC5F3243FE9C182F216042F91B5AD8CCA841E11DA6F7B32E899C3FDFA71B50BC905657BB1437984AFD194CF233F6490D2E008179588F04A63B71BFCD1B892324F30B6779BA5D3ECD21564AD1D3769C0A011F9F47803D2D6296299797968FED4AB73A41195E600E822F4EB1C2FFE90EB2CDFE004AEF3EACA1ECDBF18C4264A7AFD3F87576666BF8E71D721F76FD5444C3421CF6CAC8C11E179F713CB336C64C408C7EE9E3481319A678D8C3A1740B788724E65692979D3B9A0D85AC3568546AC8D7DA270F6340C6CC73C347F81F65741E5221A5FAAF81FF69DB52ECCE49A0768C06C131242E86E6037F44DF10400BF77309C9E5238422291C2CE18FDD89A96632AB7B504A15CBFD462733E1F84E4999906298E9937E045318CEFDB164ACFDCDA0DE9B1989181E68721F012904A037179DB4C58DC3086ACE6FC4C3B632C92F4A84A9FC32A74DDF28C40B16F270AED2955D79C1AF2C94500728E4B21C4765696AF509F6157FE1B1A411DE01D306B158B04DBE01D8D0F7F35D8CC057F332F2829583783491AF0D571D93687027A7AEB14915EE7FDBBF0D823979E512317A97746760FBB7635004FB5D8E0C859739C280DA0E8C6B83A5EE8A1AE1E7592BEFDEEFBC3A1D582A1B240DF67F0B97E8C8E7721E4D77992DAAF19A55F4ED8F193A15BAC8346C12A0CC4CF092234A86CD88B7D985107A2A014B556FB3C46A054E2AD10C615107032EF32A4EF0E21C6AC5F5B127767D23A54F496F67D5A2723810EF3FD1C81B38A9F55113A328ADEC56EF22A81D1A7E395809746E33EE4CEC17C4CC18DBB6B4A86DB4E80361F7819F934C4E2276AF076AB34B651A68EEC75429B8E9CC0FCBD3C7D61E02B81F426EC654F51A3AA0FE70A715A8BAB46F45AC13D2AE61DFCBFD0D84DAA21A0DB22536F8F071BBFEE6AAD4AB7F88A5A3AFE174469C36B7D40360812C1B63C92E3EAB6335643E6B2EC43B4905CB40B18D81030DA83543FA5727F5BA91C93969BE30972A0486FAD0AAC9ACAF2D8B4A4760B9FD80E45E27996575DEDDC8BB25D8201575E34170954F25BD06C5865B703249586BE2322EBA5BCDDE25C39010C356B5E692799982CC69953D34366DB08FB14C3FBF0278F27101D4BCF238607BDD53678CC6F42D7932BFBFEFF4D3B784170021A54F37C7BEBC15FAEAF5DA2B3843CC9333B32097B4CE70ECF1BAE8EE53FFBA85725C32C449B89D737EED772BCAB0EB0F4A4B4EBB562C56DC163AB4E76FC165BDBFFFB86BB2CEC72333A0B17143CF95963BF35DB3E3BCBB8FD5D92D53ED5B2B13F2B9C49D6691C0AC19668B6746CFBB04C1BE34E00B43067F1DFCBF275B391AA3ADAFCC86E4665BF04A4DCFD7CD85FA14C3995ECCBA944A41FFC1279A53B5E9619C79A5CD452339C566A74227C71745C1DB3685C6C299AC0313D99812465EC2C771FF183E44985E47E3306765F839F4EFA5E19DEECFE46A28F624ADF28CDFC8C96462FA2088B352518E33356F189E06008408B75F2AC7B297C8091DD26892AA134A505A1192BA2E342B1E5FCB3785C227A04998CB99359B5FCEDD1ED733D2BEFC2F0E3D58626C67DBDD9E0992D9C57DA3C68D9BEE000B9C11D79486ADA66BFEF25C058891F4FE640A2E59473DD3CA0F3DAEED9640404B162446D850F843C11DF47856D977556723D08C63899D48121A82FA593EFA5298564488B8783C762853A388CA377CA197C104127FDA0370691356BC986407FC0DD64A5F52D162955169AC6E617D06972EE999BE735036085A09EFBC79A6C18013BB82FDA17CE00F56FB2482C4E770137B40DF502D7AC86E5FFC26D3DFB8A102530E7EE1BC88E99C2A73D8EEB9A92D6D51F9B305183797A782E78B9810459477E2BE9293CAD00694F292B443C94964CC6B87091FCCD4E1B702345FA844D419D2E98EA54230025E4700A5D4787D13F28A5F28F559DAED212C83A8A925136FB3F688F991789021E24D7FFFBD605EDCAB15FC193D18D857B7D7602D22AE8A28B7B5A98F49D67FFFF02FAF025FC4FD93B183DE8BF23CB9048AED2AEDE9C87144FB8FA24442EBA1647092B57E214C380EAD73D3F295B3CB0981E8B7A020F880B70C919EE2FEBE811C1233EE923942BED7E951EA796BECDDF4057E6AA3633974CE73C07FCBC1B8608E080D60602C109BA20833CCC338C7F7A4E8467A124B3539A341A784086A04CF58BD8F621A4C6FD090A44A5E9ED0BFFFDA84CF04D91F4C291AD89292AC0CA73F5EE164F639261688D2E4FA9B3E0E025B1A56BCB9F45C46A5F3AF466BF806A87654BDE90FBCB4E82CEADC95B2E829B4D5FB388EBC5E916FA47DEE9D915F58C80561F4A03F6927A1FF7359DB32923E766C39059E2447C9B349EA0EEDEB7EFD36B7E255E5F24F277F8A6035B5BDF833E6A5D9194204D9CB02A0C68790C8B1D0F04917713BA5F0E80F3B9AD6B81809D411621045046EA3025914270503B171660A7183AA2E9346E198719E6CB74197B634804F9692B1D4EA37239ED8FD1CE65F31892F53205E962F323F577A9F36F09BC5D59A5ADF40B26E91E6DD56842359D86CC1D508CA5069FCC3AD343D5A1E10E37E278FD7A5AAE4C668667005A2D198D89D66B7D3A37E74D9096228F474516DE94ECB2CFDCE794D287530FE42C548416F0709F63AD097E5ECAE85E28C6E56C02D60048E630813B4A29000F2764D461215D11E512721BF9CB9A217EEC587A00B460544E72F7F017CE1816609FF1CEB755E753968EF70644A856DA639E38D912D5C010CB66B176F14728C3C0223E3A6EED9DFEBB8C23F846465F78E209D27CE88A8FB6A2EDEC0C55D391248BE6F99B38053E7B7B9008DEA59C82BC2AC581DE03EA8D87753BF099C52F50F1549D16742D958449A014D6056CD56B87F88DBC7A717455D54A0F8F5CCF7E9FD4F932FE5058BC1A51BAF6B2442E7C8EC8B114DC7E4E82C7C45B13E4CF99E6F796E349D55257C3BDB2652090D3E5AAC78075279B12CBBD40A5D9FC2795253EEDC3D4E670DB760AA4B6BEDB11C37F3D9DBB7DB489F28BAA78296D2C2DEE144E2627F71983497894A6468857614CE56DE22ED52F0DA929FFE6BA4690C721C7A02742186E8E2AD7E23050A8E221BDAECD7F16A34AFBE0A401418579E2BD04E8F8D93D03AC866665B3AE574DA1075EBCE3CF9FAED8717FC0DBA9219CF162D90F4A8A874EE0E48A63ED2BD22BDE54457CB27EAA0C49588FD5C2C585899302C2E36053C9D122E8A419B6DC82A1EE3C5363B2E30A2316E09F2FE39407955FFE0A617459CC6AA9022FB4EC1F64167F37D5F49B35B4FF9D49F44DA645D9EB7D1BFB7F7F9FC774BBE476AB0D9E3E9C95AB4E6321C6B019E80A9038374C9A762B96840846974A684BECC04DBA5EF30FE4B4E59E70CF49A20AAFB6D969A539226B4F6DB44C64212EBAFDB6A478194DFF5F3A50F5FDF6EF6C7293391FCD2A35E6346B8A5C826FD56C9FF4D6ACEF39C1652DC4B341DE5A94A291F4C9E5624CADE6AA4754A02ED297B44BC3A3CA38E06083471C19BF1FF0B6315F86AF88BF755AD1BB0DC9A201F4626E73E136BABB335B49DDC4822321C9A104ABCBF557050C7BB854B6A62DEA1209F754EF74CB374FA9FEDEC77F4B4BF82CB912D761E6DD1661589656E267A87F44E070610E9A818011D0F2E28F23A99E77FA798250C1CDA6E5E0CC137E3C171E6AE1A0A80304C5FD13F47E70DD5A40ED64A08C23970EC2971311DA741C4CB288C2160E63AF279C3647D467F06F1F9C39F98EAD47768B90AFBF2A967B66A08BDC6471DEB22028CA281DCA538049AD20E01B941AB18AF1680FA78DB2A2BBB81FD4A823717E47A045B356AFC630AD9439B01CB7F447948D129F7B856CBD0ADDA9F2EE90797DF68D60E2744BCAE0F63D61AA69F444330360538CB7F38B2190B9B8CFAF2F67D500C9DBF2EC5D500B639EC0017299EB474D3D15755F2CAF7C0674DF91402F073E75EA5816DF0517E7EB4B87F4E138FC23E6B0F4785F023F416E457FADF349591E24506E69B7CC68ECB0298C00C51476100C1800581E802B437B5BA8D6AEA9E8642917AC8D66055E580DBE5938BED7A1E6D90C42754DC29FC3D3D5CC29B72ED603101C0D6FC947EE099D6874BC88DA676B7EBA78A3335AF9A6A48CC5763C574FE221C9239666F7CAE74874C8EE202650FD3FE26568135AE62B97525E8F8D15B5FF35A5AE88601875C35CFD61F052FE24E784E0A6AE33E946BAE03ADBB28901423AE1926FE60A1B209D61FC7E9CACBE25791EC953096AE63D7C56215566800C5DDE5740A08FE0E9D44917A6D769FAC99C64B79D7B4C7AF4B4EDBE35D2C64A27DF667FE71F95F3E8260574024ADD58DC30C545E55019937B1CA99CC846200765D33A6EA58BFB22E4B4BC8F3C15C995CD05AB4EB8E40BB7959E52ECD58C77FFF38817E32A8570474B3E28DCB324CC3728A4DCE5A9DF547D8496ECBE68BF078B260673E0B33A5448ABA59BC584D7B4E4C676A3CD5B66A0861DAF4FA6D6845EB621D2CAAADD21AAB96F693E9E343D4FE4CE653F129DC14E98F74253414206828D831A8AF0DC542C4CED605EF66108C88C3AF78A4BD856C1C78D0DA4F452427303E857B8726FDB88A5885E88F37FE3D4B76E4340681998C030CC6506CEAB9DAD0BC87593D1C646EEC87A03DC2520AE4FCD8EFB15D1FEE1E81E900B95FFFBAC3DBF0C4AC247ABE1584DEF6B89541921770242DC95DCAB834696754EABF7FCE4C11996AEA4F42D692FFA10BDC6D283AB08AA61D6D3D10642D445435DE3C1C414C11B2856FCACA5E58F0919062D2A138374E9B738AFF4C81325C29E31E85032F69E870FB7FA742E1459E8F41EAAC8A2DBB1CCD3E967B09554E4FA366E77EC5D63257F33555E9D3191AF36A965992A191620B4C17635AD99F987DA8E7A63CDCA4C05017056A895307E027C3D64C68F251F6B4C25068F86C7F7A0AF3E25DC8A8777456A659EDBB7B8355FE40FB5B0F418CC306DCC56237BF8865137B493618B76FF914C00CCAB07607E37F970D7D30587902C6CD340CE686E142BC165AF10AE0BF27951141EC6B0E01012ED4A270CEC1F78E256057A4F1D9BD07F51B59FDB8FA7C99206BB1A97F3B5380FA535A6D98FEE05C9557B30DFCF651D0B47D396F643B6AF082C180C712857027918CEFE907E5C3FD22047D844D6439F7C75025197DB64A886995CAF020803898C495E48207D6CACA3CC35F2F6BCCD1436F04F24BDB082A71E0AA79E27640A05978F8620EB866B9C3C32DF3667B2761120AE01196E88B65C9D7D71E3B1621E2C56E4BAF5B00078B422A8CC2C1756518C4E330BB824360CA628F6EB02844B4BDE51A6095F01337281927FB6FFF65EEC613065B0C52D2B51BAE5E5625D1B905E22C62237759980A6A6A114AA5D8CDCC52F08829A9E34206435EA8F2D0DCAA61464E46DD8D0AA9BB6E1EE44E03D7FA65F8A4DD90D5FFC51CF7AAD80A3EE9C85A483BA99D319086A8AAAA36A7BE90B281CFBFA4DA3995F4124689A1F361EEE27CD655291BFD6CC87800BD325EA0B1AB220647027EB0BFA3AF005C67E1DE79418E60439C8D6532665BFD93FA04347590941A8643993F69BB86CDD5997C5CFBAFB71729847DFAEE306156AFEF860C3158E4353CE513B41BF16D63790100B96AF3E74CC07263F1DB2F086C83B703868E09CDBE484832DF5B71F73CDA133D603A18229751D884A9E0C72A1D8777810E957830C906E0F2F36BD78D5D5FF0ACF848CEC7EC774765A87362E6C8875AB9EB15AD0C8510565DEB21CDD2648EB5E0FAFBA0A3FC6765A5A9A74BDBCAB0D02075F7BDF29D136EC0ADC8E22DA7C9C9A3C3A26AF24E8260E7C07DED7CE63F2E3F266824CDC50FF07FF534403CF42C35BBA50C9FEF15B3A2E4D803A55255BC0759E6256827CF990A96EEA366A1A366047F5E2D63A6E9FEB7C0905140D97C5CB3A211F16A4CAC12252360E893ED14B3169D9A827793B5A7875ADAB7798F3E0CB66292B62B61DA20ED95C1311AEAB798637BF5491E0FCD2DD2F7B440348581AD240805123870D4CB9B18244A8BCB75E0571BBF435F37F65749FB6BBEE685A7A66926FE9BE9968ABC1C2D37D5CE1CDE11E3AD72D71C18C7969DC557251D4FD7D16D679E315E58975015BC7CF9286227F08D080E82BC95F438B8AF714D2CF07915CFC2C5FF8CF90ABEFC17B121146DAB7A40047B958CFAC6A8BB8A40ACF8932806E6CAE8418CBDE51138397A6C8D79925F16384D06A741AB51A59A4AEF6BC07B6BEDE031661F3D7C849B3600924EF839D5BCC6668C69F827B0B8C2872A692AD34EA07ACD52A18498957FE7CC89E26BBFA4E95F7FFAAB46B41C16B8D186F3DCA2598D347AFC5882862D8DC1F6D50C528E5A097D4F7EEA12BB610BD22BDFC24DF3B7C6F3C92C70AD6239E18931BA0B80A935AFF2F5C5653A73E3C960E083932B562BFEF4307FC75A671024BCB8586EA26CC388B4B33EA31016A1031C69711EBEBE0E07B1692B939A2E2DA339554C5B1B91472422D074CEECD37FFF8C28856C39A9782D4BC763398932DF85BC68705219F12B38F4C0658720DFBABACD8A403599E5E508C3656B7D2B78C66DBB4344D4D1A1E99A1633EBB9AD84AF3EF6C89B1305699343B0178FEE0CA283B4FC2E20B71DF58622D2EBB4A928FA706CAA0820BEB158BE4E4ECEC0AAE8E355AAB0B20EB93ECA986DF58C22756E9592A3B50302711B129D813386FB2D4810734603FB24FCB9B17B2FF2F1CA2914941D7710B37FDC81CAB3E8CD1F820C56E0A5560C5FE8F782A626F35C130F4691C397067C9AD3D224D3D0BBAEEC27A8E1BC1250E98017A74DAF28535F57CA7A382A5D7C9EEB94A8510CE2596791D9140FD98C46659AE39FF09704D1C30E812B1E455C9F38754285C8D76405F84E9ACBA0536009CD4EEB246A57BCD3372B3B3553D6A34647817F6AAC706A29636692D5B25FECE1EE5E8FA421BC9ED14D1A834F880593D5E8A7380C8410B2B533112AA5157B148BD05D6ADF8CBD65509F5704171938D8F7FE520B359078F14E9F42E0EC7443C411A28FD513656269135E624A2A0F9097A5BF1EB58B4652408822CD7D8962E6914A1DD1A3B05665F65D32CBB1B43EF3541F674A04D10D1D4F2BA835961AB15551C57F83B3A41F5EA97ACE73640A8C391C680ED57976A9F1CF0C6F3F3C8C1FC6C87698B0C20F8F85720920A6744F8A973F9148F1336621659ACC67C590468B3F823477199E022056AFDD73FA8E72328CC92C169FE53D67460FF74DFA912BE4AA5476E38A0C96CD9AC5E1AC30DB6C9742767C491DFF1E8D865BADDBA12B7E4DC5C12E9D49DC732517F6DECEFEA1F3FEB043FCDC40128AFAE154ED1DC57A0D996DFACC5D7E3237AEBBDD33E13952503E1D7DDABFDF53B505E1141321BFA02EE55E2962546044761E5E2404043095347ED748C01FAAC43F0DF6F1D1F69EABDCF995F0A14DD5626EB5ABB46BF173D9A67D75B45253A0B91ECEE234E7B7B5EF7D86FA668962872DC92359CDB39A67709ED2C9CF1E019461938F693220BA870E433D56351A1396CF35FB9C0946710769F570FC7B0CAD91C2EED9828797533559A498B196F075DA6ACE791E0A357334DD131BBF5BC95BACF3BEA0642FEB687C7EE6BB792DBF8CC49B0BC776C2466EF74B9E706E67828EEA6A1D65CE8496F04ADA0B32DDC5B5D2A3BA3F2A001AFB017E4E3E0EEA5B60DB0AF767CC03EB19783A4CD6A8814C61DB1C8772D5B0A363A0856BDA9BC5FF2FD8A160D8E132663710EFCCFD18FCF98F9B347D947428913D9C9BA7430D3BF23D9B7818FA344F49879B5ADE3A84C3BE869C8E8594EB766978AD1F5C01AB4F4CFFD736A5ACDE81EEF5D31668D96B1275D0B5432F82363DB9BA97BA884FA7754251F7AE3032F382D6952708323E21EAC868D8B9957FA8660454410AE55F0C78EA98AAB87D26E65C352A70F3CD57189F69A0CFF6BD1CF498A12734F444BA86C290F0AF32BC8A320FB923AC51BDB4D8B4E418ADBE62335E0A1BAE3FD3B78E481A45D65DB808D2A6F0EA7226EB07F2540D9284C524FE6208EAAE72B778F4CD7346EA697C69EF0BF37B60D1A9EB3BEC328BD2F4FBC5F43323B36A309989887C45BBE9524DBB83CE4D8C6157D95ED5FD4E0D99730E8FAA8BE178ABF053BC74D4186072370BA85F63482D034D4B733CEB48B3EF0626EBA1FEB58BA94787D7EB87F42A6B1805E5B748658E1A8F21EED13D0CBBD33BA14EED979C35A511AE5CEAAAC1C8E09DEB25897455D8F2692D78D38D6BC7ED771A6486DB4CDEA123F8A85F417DBDC7DFC328092FBF2930923A47CCCEF4E6550A5342E59C998306F51226D375B7EA09BDE5D9A73859252E58DFF93C843444E89B027C43AF676A193B3D8E9903B0BB218C6DCE9D47B6AE4D0D08AAF1A459D5B5F15CDCED8A150108D393AD578A347CAC851FB2FB927A70AF72A233A99F677B2693AC9E9976E0FD4A0074AC1836BC8200729FF3E8C0B30F3D0159488FB753EB0C3412E015B548E9213A056B8E6A75970D340C4DC9735757190B70A6C2DDE045846A189CFC097690562BCD54848E1B5842D35DC1013CBE023293B04C1DB8884A41ECCFE4A0BD6A79A654B03DD0F838863559488209FF997008FD13F753AA52491734A377AB5FABEFF18566CE6590D9E75BFCEF12AF04904DD0F18669958DFD8A88F4B5227CB3D435E4BD914B91A17BD7FFCD5A120C9B6181DAF4DBEFAB5E16BCB18BF372F9C434DDFACB1BAE14CB0542F88632A96334FCF50762F12A3F7CE1456A9B2D6A9EEA1F7859753BEE6D9A07A3056A07FC5631F003A6E46EAA68A4AFEBCDF14406E2AB6F011D1D59A2878390C9335D082669257A19B58048B04AECC3952921984B343264A34C8B6BA871E4323513295C5124FD92D80426A149D2A43A8903362F7F8F4CDDEAB36679A00FC50AD5FBCCEA9A93DC2962F9EF0103705329D4CA76B4198F540ACFBDD0EC5A3E20F55BD8E4CF7AD616AF5CE412A9D4B528B95279B2E96B8F2AE5B40062659BD2644D0EFD20B9837CF4C82911E071D8E5D77434B6566D9C899EECBD85DC3124DB79B9CD95A2D3DA30EA5BB4F4711DE0DAC5D604260403D368B84FDB94B614D2D5A2ED494D3C356FD99F3BFCCA3D3C36024019B3190E1BFBCC88482E5679DEB5878685AE17A3E007115EEBE579D4BB983CAFBA6478D86AA749A82F1B2599CF6B59F2737AF85259370F061BECD6FD9CED3F2E40DAA1BA19689928759056F19E49A34316FCF9342BFD181F2EB73E2FE42ACE419EE8074426969E523DB2333AA9C9579E7F4B74C46BD61489BBE6B20374A6FF6233BA870786EEE2CC7C3A0470DF325A7B6A9168CF84398A5BBCEAC6D7B9DFB69828DA303BF819D57192B8ADA5C1D0965D993965BAE2BE4C6F1A190CF162638930DFC278F2920D21DF6FCD3AB747586A277838D30274E6705B57FF18CAACBCE1CB65ED43947C6C0D83DD7781FE54D578FE077C83166820F4A6D993E5B6B2B3CC491E8836A9C44A6A4B061C7876C83FAF8FD2AC7522AA40C2C3DBE29046BB8DE4DA35E5A2F3D0A23EB7303BD33318BE150EC434637022CE79E1D15657B540055336051FFAB659DCDBEA139529A64B0D1D15A1EED673CB0511154AC42ED010D7D63A6357F40D9F391F141999F2B42B03111DDDD01E2F2E14D5C88B300ED50756783997464E6E011FD458C0C27DFE23B2F3CAD4C8E70AA7605BF10BB3831EC86811BEA59CBB7811B70A86689D31CAD31E7B7814EEC9BF3AA137BA2F6261A3FEB57252A0C7056F1C9FC59A6B8E53EA3ED60A95E02B67C92B6A7717B9B64D77E553D2F81498234E19DB540F5C636B7B82DC1C548DEA01EEA719D90A873ADC788ACD8F0BB1A551BBA248D1D14F0B4B1439BD63CCF9229323969D180D0E080D869E2EA7908675D75F19DBDCE867F9AE0520CF0314FE8B73FD5C331ED45AA49229285BAF6D04A9C17A86E2FFE10519A8E24651449CCEE7035627BB8A54BFA4BA1E4C30BE0E589B8B3330C8CAACBED7797269964978AA47B8FAD42F9BE037B2C0862EAB5E9DE7F587D2EE719F32576D10FAEE8B70F774273D4481AE8449A853E8090CB4FCE0EF2E6C92EB3787A5CD43D2E7056AA1CDA334DA30776039D7650C52C1C353F15F80EB7812C393F241DE994962B3A7DD494EB8181CE2D8E3D3856B4F03EE2422AF4B8959797BEB88C78ECD571ACDDAF552EA3E048EE690948D9DB2E66BD5B3317A955E7C080123751C0116BC0BC850BD559A14E414EB30E4BFABD6018C0A70FB038B3B6DB1632296528019194C1D8AE3ECC5C054F2BBFA24A75EC7427A2324165A4F6122C17BAA1FA148B2290829E243E2BDB3EE0D31810EB5E26BB161B3F4DB6D9CBF475E9C1E6DC109E3CFFEC827A27EA63EF57749BC6C8B46A525FE448DFA5E09D36862F8C3EBFF3E40E2AD46E68F815E8FF976F48560E6E8B51FE642AD1D2CF4A9727D6EEF577D00FD8E0C9649C597751A253CD21856E8405C61FCD94F49DC3E62EF16A7B485AC4B54429445BBEB94BFB2BC197F035EAF72933C1AA984CD4ED43DCC6C4536AB6F1340CD077AC38FC3A6D7FAF06B5E9C45FE70642B06BF15B729E723774A09C4644C2E9421056830CB7C214E69FD08D9CDFC3C112ABE8A995EEBC205004FD90548E8BC3EF7FDDC442C04CA18730786083F2D1A1A8D2C1140411828F2E53BE4FAA1B8CFE2EF21FC67FC0234E790E30648488344CF0D8A37437242943EE1DC250E4DA20963988BF3724FA83E518DE5A6CB1CCCB0A3932754F2184BD49B0FB7823FDED898832FDB303006163BB4E46A32F6E1B100E0205D50D6ECBC44A2C3868D01EFF3F37152976F2782F1A47D9D5C70C3E2FAAA8A8DA9611646AFE1A45D1DDA6D90D90DD84444C9D17B6029B4131D90A69AC44A06A50299F1852362D8B9E4A7050BA0C5DDF011DECDC7D44EF31596FFA3A91254D5A01B1581E5391F562754F12EA4AD093AC0877AB61A6885C42A568C4A183FD6E4A4EC6DEEBDE6A4E1904C3C0C7ED2976EE30623872E2DEEFAD82BDEAE4777799521B64A130B6FDCA69BEFB0612A53CF1F011BA556F9D33EAB7DAE27BF93EC810B335064A8A4C8FD20624335D32B40D9A68018EACD28B9F814A7F6FB48F8E1F145C155570617606CBB29FBDABB9BF6907CC3305B89F5E309EC4C252A2CAAD7B9BF0A956334CE1ED7413D7E0A32DA55A9428DBFB2D8B4D8DFC2651681FB7016E1A25D3EA3FF354B432DCF1F3FF1D5E4F3AA56B3CAA8C5FB9B5F16969B7AAA747DF370302BC34A41E372943BDCEE6A561229EDB9072B5B870F61D7DB4330AE58478C0970FE06EC9B3C30BB4E6A8C467EF5A3DDAD055F10E6B9641278F01F2BC2DCD84FE7F31895D0177FAC98FD1E387D2D4D05364D27CCC6BBC084DB5BF51B6AE6FB5ED22EF2C46F2AAB95749AE688385D640BE0577E45411D0A54C335CFDA2B45E54207FAF5232120A9419E6AAE318D5D883B9AAAD90BDF93941E6C801CEC200564B4625DFAF375D9337BAEF41CB94DD11BE0397E6803F01E84E84D9251E0813AE3A80E24BF66445FFDD026AF44BF5B495160938022C8D26FAED03EEC2C4631D5D0FEF604BB878B115598EFD2DF713F6B5A185767EE8BFACE3A2B406365FE6B38443DBD3B87C0CC930F3E4767EC15ECDBB39EF1B2502E702E2F9FC2B1F11CCD94CE896E358CC924344FA5E66229CDB198DD87E1BCBB113D4DD3FA3914F15CFCC5C34ECBC6B7D30C5613E1672B54EBDB6E92C5396D3289DD8225D4A187A7F3091FC3AD617781AFA6012D1BE96C08DB48F9D68D8304E4967DC273616A132FC22260E6B7E7CCB1B959663C5A5613039D8A7782CD53AE49E05B5F361BEE68AB6967419FFC499D7558AB84E17B5939652FB72434C0DB85FE8A371F320DD9FE2418DD1189C943D72F531DB9E54FE1B3848F4C9A2A116ABCF7D4AEE2F32730D9F05E1289552AD504BEB7B2C1F0F760981328B23ED31D6349955974820C7ED008D171C321745C5F18CC2058F8B7386E2A378E5C56CBD61CBAFB2FB2CAF70E9BDF7A17A021CCCC9C3BC254AA97047FDF0E8E96FAD49A271B64264ECB69F484A005B6950D31659B1AA8164DB0E006FB545ECA605E94AB3FB1F08CC4C84D107499DC98E9F5ECE30D9C265708BC56CFEDF81172C48CAFE83871C794A59CC9C9B6856A8CDE147B6C49B538DD12D983925116282B200DFB1E9FDD4DE424D64316C0C706E7D17F5FA27ADB6DBDE0F830075049F31E0315BDCF17C097EDB0E2A01C5E58AB316F5DBDAC39060A8C1F6A215376C1C9E62D49CD68732AC8E96446D4DF63446861D0C5F3A6C614692C3C246E2F37C63FD8FE5988E8F2CC77C0143FE5097D4ECEFBE261782FD60831E631E2B61E17FC37B19EC73233FBF6700390B8E676B6DD9250760EBA3B86307F04C2D0481A3069094F6FAC058085378069A886495650C62834C30878D05EA83A7345EA640FB80DC6C5D16B66C302554E4955D7564F033495A4C3195E639719884DF5CB74735D031B0E440633115107B460D614C8EC54B6302E7C8CAC7FB560007E77365A4ADDA440D871A52C0558DE326480E6DBC94175021F4AB35938E19FE65D0E39783FE654A6EDF069026B67A03E7A0A69B5E67828A022DDCE0FBB634A9643BE1A734BFDB90E025AD2B944471C170ADAA507010CB182F4BBE7E25BAFE8BA6A5712BB44ABE6C2AF16CDC40A636B684D7220F9E0E013BD1944094520238427D8680E20D4755453B403146FFD35392E12062553A402B962831EF8F355CE91E71FAD7C2B37432890AD3969C3222643BDB7731318F31190E5D55B000CDCB80EA99B1EAA05193B9425DE05C3BE2F53F8FA399C2B287F00F6B43281E16ED296983846097FFBAEBB56FB1A43271B2720162ABA96A6A3BE50726B1EF896A764C11C2D60E05508F1BAE1EAC5F5EA8D5A9632E589F675E5270D3AA9510C649C8C435F507302BD628CD42DBD4721633A20AE779BF2887DEF54039472A4082129808C57FA191A457672A280E33CF725DDDB3FADE6166D9C3C3FD21C79F9A62720C05B06227A94EF247D715B9EB245D2C016D49C39FF867C2662212FD66DC543D1469FCE213DDFDF1F2A13682EC7416B82509CD6AA82FEE30CE3A788C9ABAAC791447526B6D15FB2557C26040D571440246185468C1026C3E42927D5ECF90587CE39C66D9CEE5F48A66D32FC8BE430D34A023E5C19B15CAB53F9436B610077269FBFD8AB58F29BDE196EAA5BC323A228525F65F66D25073F11EEDD33FD3D3CC744D85C072F1A2E514D0F016056EE4DD4454C6C2C8CA01B48F0BA99CE83221D92335F99CEA61DBC2F3B55E8E22F0AF79C20A66DFC753CD089D6A1839CE7AB774BBEB0C19125BF9C0651131EBDFFCC59FEFE6C138DBB9EE9DEE15D9FC1D6196F363E7DB08321326FD3A416274A26B5EEA96CA3D9F38C89BF59050F05E5AF58AC630EA027BBD5D6FA5752A7575FFDDB22F60F5A714186F4DF95CDD1BB92355339AEF7655F1EADF0DB8F866260441CABE8D9C7275D5C1317BE817F04E961646ED9A188E83E5EB3E88B59F4DFACD4D53228E67A4F7966040F88F0FAA29553042A458B2745F87313B186255CD5B92A1AAEECA56942C6E980B138ED7296060CF73CA664C0106F0FE58829E316D44CE49F56ABC8F5B30B7EF10271F2897C0458032E80DB7090C5C836D1E53C3572D5BB7652C31A6F9858997C5963010E56EAA50A532F8FFB9CD90E0ADCE161E3DF0A9E8878E0A955F30DC828121AC7012D8DF7E126D88B1D6458EF3C6EC92222A82A416E0E684E4F26B2E0A1D7CD37DA3E984112BC18F3BFA8588A083EAE13574C11BC43A202CE3A3EE18151F75ED088B6BFDAA074BEE4753F52E62246B8ED7C0C97107C8FD0A820F23F8465FBF2FDAFD80C376795B0B82E9E051C13172E2C0FC5793DCC8D05A828A30218D90DD2505F3DD42B6CDFC156D39D1AF40EAAAC3EE9AB4AACE589ED9B749AFB608AAB8C11163D190AA75F7B69C39C24C3E4541F85DF55EFE0127FA52B30A1FB6E316D7D8C17740C21882228862BE39AFE487053B1E1B70602FD024AFB37C9D06E958EC62316066B3DF81C5559D44E9A6484E9F07FB270DCDC9E4B639F0111B51FA1686FEB2644A1F9FEE542506E669DBF7314AE1DFBA44471201940E912240937145F8DA09E5526D403484B383245B9BF75772CCC4F98854F72D92BE7D56ADB72E0D2A38FE325D56E9051F6A278BB9A152D8F3EE5821DBFE8D2CBECD53C17A6F819DB74400B572EC872ABF9C9B9DAEEF51E836DAC68781CB108C1074DAA59BF3DF2CA1DC7108A0D05E793CFAF9A2499FFC40C94636B61ECAE19E7EAE62C63BBADA4BD19D905305EA070FE8A4B5BBBB0B35D9EFCC993A3591E66ED4F95C99A2E4018D44F405190BB1E426B99A94B93E8F7146E10884E59047DA718F570468EE5CBDB41EBAF490163E8D9F67A7DD596F519E79AA011F2517F0CF6DF03F1FF59E31482F965E2DCC891A0641BF9ADF3089BFDF221200B4AEA2EB7EC1FDC0A04936EB53310A5F23774988672665D2A3D703083B2427FD6AEC112FA8F2D594D99B940C16FC0C4D28A64E5E48367801DF7CFF5AA17B97558E375EEDF38A3820627CB3B3A8DA288DEE5957044F35E4B3604DE63E24E18D98363A6C7C9A83456250FE7CFCA13AAD76554F6669EEECC1E7DB9AC7B2664DA8991556379FC7B3AE05090538200D91E896ECDAF4F1AF57B62293B266DC436ECA436693686A4FC9DE6F6A495C175FA8EC8EA769FA87DBCA9D157CA2F971E8F27F957FBD9CAC484900C6DE2701B1291C9C3919156B798B18499A8C589AD4BB2450C976694D33575F5B524AC04A323CEE8924E69A65F4803AD469E365F5ADAD01762744EC82710F715E6538533C1526ECC79C083112E108FB90DD6271A8FC8D0758F2975840B05CCF418255BE5A573A09CB83575FD681655B6236DE107164B11AA0A33213562ADC7140B8530577D8D3A8841B7B689E836F5A3AA15311BE0F5BC30BA87750F18A32181F8B230CBC950B477DF7BE85599F82A29A6FBCA9225D483F19166DF4420138741735E4F74819E14E27EC391B735779D3841E312211F8DE04C8FC5D2AAB9D24B8438B50838FC1B9554079B0C85AC0935E6459DFFA96D87F5D985624421DDBA598C3832B7546D17193BD5EB522B5251B9A5DC36D2BCA2DE3BD7609004CC2F4BD5B783521DDED2DABC1BDC1E54DE84C0FB7FFD5B907AE40EE79C521117562B0914E29C5D7409728C7E9DDC57D88A0C95E112107E4D2CED339D6C67E54D0D0CFA902CCA5B203A8DE756E6CE1A912149F8B801FD8DAEC2B8B2E9FF8C0758567AFD1A621D4176528AB19D5E7DAF9D6C51EDE849B4FD8162B0F1085E92BB390838CA23628355DE6A16A07A1CF7E8D09388EE99EEEB90A3D03E61E57A18822828046C9A73C5E2B8BE973FE7BC3E62D2BDA92744126358089298C44DE0CAFF05553B847EF33DCDC7059EE756FB07030F69E44955618992F2AEC7FCAFD2E3432D8FB8917319EF4E03C00920F2F38F4B2E0104625492A43E29BD850A3020944AA82C1F2D8071E7307CAD6DE2E8A4E92F726595ECD1B821C234CCA76323272A007C65BC1C2F64F8663E4C600D4A8CAD8BE832BE9FEA3B59BF8319777E245A728E7E0C8276A213571A75D40ABE97E5AC8A729D7B5B6B8C11442D1016E786D152037FEA2DCBF26D0BC65682E58AE723AE7CE6FA95777BB4C4A4A2EA339829ED08D03224978DC54DF114FFE35B890A7DD037B334DBDF556AC745D6B847631C782E474FCE5EF3881B2E8927A2DD1EC00E167B64673185961AE9A8A1E73DA81EE2D60E6712EDFB5DD970D7DEE2D97FF640BB9700CD785A92845D76DEB2471923FC6F61C6A1F5BD2B7F1FEEA323BE89ECE6B3FC6F69577F57D6614055ED5B91C0A872DDF7F82131F3C0C240795C428A9291C60D042469BC0F2B9C2AFC8DF0E2642F52A183821ED98A41238E01D8C6B47452E5DF1113245AB0977B4CFBC63AF6D020B377A9EC41BF71B31F21DF92339FDB2F74FD79DEA09EAC18880C97B16A2EA7F0FE4ABA7372A4829C2EC5194BA14420EA85BD29DF747E3BA81A22B6ED9270C1D116196F4AE5F0848DF242988505B06F78B60660AD2C995973CB9A976874CB76317CA6941970C19CD48514F1A8CD8849DAB1B349B889417958DF18653AC478E10256AC4D6E5B844BC7EE0D69D012F452E460941444F9CC64713BAFF98FB2F35A6426980DE1EF3A50EE5BB10888A0CA665AE4E2E636E273A1461DEC3FB9DC608ABCAE73CDC9E62F1FD84F3E140F44D16F1575F8B124138FF98E3F0691544E027ED678F02122B038E58458D5AFE9E450D7B1A2E4BEB18F040EABEC5C69923751EE5A00836B0A0D7BAFA530847E755E6D96DD9541B4ADB7EFBD99B3821D2824A5B34CA10A489F4076A8C809BA2CAAE49BDCCCE480BC03B50BC3E530705801BF7924406F002C1847C122C3B5E93DEDF67F09CBCF4600465E7758E572F511CD47E94DEE0201E985D40406489AB53A04A9C3EC58CBA08F3A8D3F7E4110104B966C4CA9E8899FC77D2BC6F9B8D876843D6A397F5B1ABD575D6E1DC9B65B2784AC76D7C5F491FC50777C93AD177BD33AC43270F46864A90326FDACF17F8BEDC894D7CFA490ACDD2E1BF25D3F1C2A91CF6E45EA215C0E22098326431C07059D8C74411D8FA80A45B4027C18A20206EFCBE000C5EDBDA80A81988892B58861829CE2343839C065BDEF91EB8E6DF91F816F6B918BE02EB0931E2C08005C98396C5F745FA2743FE74E222989A839B97799E568934BCC51E9F2FBEDBF8D7B8248BED057B006C1617D8852E881C6CD1E17647D9536AEFDA8F94C59FA4189E28E62587CE83D323F70965E600A5359ED76EDA38F5FAC68C2139315575343563BD9C4B4ABD21DB1A8BDBB223D887762437FEEAAB513D4F362D9FC30916FEF6DE35A175BED1EB0BE3F899B9F2BFF21772F65811B8137A56375A4BE81A7647CDF3BE28F55C8C94C4A30C0A3C3EB408247C58AE7F7E7F7DE8757EE421844E9F1F4C88C2080E796CA06C3676F75ABD0F1B25C053A945B3D33BDA671262DC18A0F6BB377659FECA0EA149E5F8850DC6D02CE9F68F6055E2A112AD1E21487E9930AC1951B8732E62D7CEB9B9A7C68FBE39D6CA8AB9E7DE04E7B8C7DD63BB9099A7ED5853AEEA11F287922763E8DDF751435BC7DD4A0C58C512F1D7D62D22B4A93D897563DC32DC126183CB49E26805F5B6EB6C38A42F085B86C6939EA340A595B37DD7435164D622F7F182848FCE305915125F92EC0ADB0A0AD3D5B4DC7C29108E86EA2EC84B19AE7F4C156C1564B482D5DCCD73711FE9D9D5CD786862084EFB07AF8F787DA280CDFCB72912E3B8189AA899039DF916DFE959FB87E18207ECB1F1EBDD409867FCFAA61EB7349762D50064B75926B4A73B2071ED7BC90ACB60831BCA453BEF166AD33D28B436FD8167D8D191D5AB49DD1FC54C0ACD146747D3D04A23445CD7B4D30ED218FB4E32160542CF9A9B173668C6491A5411BD4E98F96BC05AA166C0BC46C8ECD37C9CD77BEAB1460A42B7133DE328E8C1F003B5357216B48D8A634AC18FE706A28C9E1DEB6930453C99FDEFE645AB403F8325C11FFB3E2D8A8CDCC35E3231E3A9431355FCDEBA3A5FCDD293E80D6263468EC61B69183C06268FC558D42353631E6FD1E90DC556760C1AE4833A14ABFAEA978AB11178981D6A4383978F85489C2BC09F99C094A56FC955B65E4C8B2F7C5CFB423839C54C6506D92642C55E8E87E18B52198FB8071B4630577556AFD07F0D04E90B495919FD745B1067E540D22293248C51B23F55CD06A8ECB8D418EA60E31FD3E2E72AF26E6FEE3496425C8C1E2786896AC853F133B8A70752DE09D28437F9E826DFA0069C511DD19B41A253EA218BC390CB63466E115B0E195090C52B78A24573438BF678166826E94D8EAEC605041F82507A8E9A62626878901098D29E3E79366A2BD306884A8ED2C991C486BEDC257E910533A992A2CDDE0996419028725DA36B7D6DC7AB62085D0F78F6A9BC6E48B0B4112B602EF0C4A1226B2EC139EAFB3540DA87349F695A3EA0B247B079A5DB108FF5D6FABD9B359DAA1B5CD3B8588146389D53CF203CD949A3226165720144ECE1E44F2B6360B4772BB0F2F36937FCC21F84D089571A3CD71DBE224765A0FB7B0F42E4CBC2D6765659B2BEC9D931C026EE8E37837D3D13BA92C02AE4D4E352F840D6162EFFED0678BE46E4C3D89BF4873EE14682838FB0DBC2307BE2752F25B44B96D732F1044D8AC317C71C7ABFCFD6F200ABC3E91D8DBB13C097446F4A522373AD603076B29571EFD3DCE188A5DEA3477151ACA4DBA95D23DBECDAC45EE598FB46168C2CE7E2B5A18EDAC4FD60BEFBB32086BFA315708F572C3324A15CFF68A76E894D886C843B3133E2262A62F59451CFD3BBC68784826DAC63AADA46F939D17B800EA3C83196844F9392B27005EB84671AC8299991713AF2AF75A8022BAC56CD5D88F40B333F2E199F6F8FCBA96EDAAE18BB3B56C65C2AD68B0EFE22224CC0DF39E19BB62FB544BF8AA29065C50A444EFFBE0E4B695F25048051CA6E2378DB36B8C72FB3734ACCD95D1E6E30AE38DF926C2C88D6064E6C7D42C221F7B865F3CF70EE5102A6DDA77C849FF355A982778527AE4F6F33C0C40AB510224DE2A47F0DE720C4A32C30930634CB678A0461952D811103971E7A05CF305AF8769E60CDECE6FB4361D3D8D8C32D8F716BFC7DAB67D9B659F8D87CC2E63E03D315F3A15A5073733D908977D7AA0C3A26554D430DA5E1D6DD313C33A989EA7712A4140A44F90775AD2A83CEC12CA03B99FF3254128C0840321F9F6A56E98D8D130BF4167B269FD0260C64B7C5E9D61D012FAB107ACAE03DC02372DF705C80A98DF99E2F80F5FEC52BCB551B9AED578FA97284EC53DD9D6DD35BD351094C0C91FCBFD4AD3255612CE20A3619721C85B88DA29892BF93E647CC0758D82E1C4800019599812BF75CEEEF538DC5DE2E9A24911BF9347DF0F60E669F2F46FC9D8133D5F91BB1117DD4C7F57FD495740A965521451A2CEEE4CAADD4F4BFFDD3F8322A269BF64A792F75183102EB5D7D6F9E8A85CB56CB05A840DD6D7F510056E1FFF9DD785163539276C099B5B831039E34B14DCD17A57E9396BE4DE7F32321B6CC374EE23963E015C61181455E3A3B20DD99E54BC7428CFB07506B0E23F89304ABB2C4E466BBD6424BA797CDD1DB2EDB5AB295E7C85BCE55F00E88DFBD1C970CAB2E88DA740944F74663C2EEE59D957CD4AE69DC17FC9E4142ACAA35FB8BC8E2171ABCAAC0AB6C2B06EAA7D4FB455F1385B94D1D36C453C063B1711A457985BD466FA01A56469CA5";
//            String data = DataJiaJieMi.m15637a("ljhlksslgkjfhlksuo8472rju6p2od03", response);
//
//
//            //                            Json解析
            JsonParser jsonParser = new JsonParser();
            JsonObject jsonObject = jsonParser.parse(response).getAsJsonObject();
            Gson gson = new GsonBuilder().setPrettyPrinting().create();
//            tvother4.setText("OkHttpUtils:\n"+gson.toJson(jsonObject));


//                        tvother.setText(result);
            Toast.makeText(getActivity(), "OtherFragment:"+response, Toast.LENGTH_SHORT).show();
//                        showToast(result);




        }


        public void inProgress(float progress, long total, int id) {
            Log.e("s", "inProgress:" + progress);
        }

        public void onError(Request request, Exception e) {
            e.printStackTrace();
        }


    }









//
//    Handler handler = new Handler() {
//        @SuppressLint("HandlerLeak")
//        @Override
//        public void handleMessage(@NonNull Message msg) {
//            super.handleMessage(msg);
//            if (msg.what == 1) {
//
//                tvother.setText(msg.obj.toString());
//            }
//        }
//    };


}