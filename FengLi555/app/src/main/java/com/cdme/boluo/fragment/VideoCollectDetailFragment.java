package com.cdme.boluo.fragment;

import android.annotation.SuppressLint;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Handler;
import android.os.Message;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.cdme.boluo.GlideApp.ImgLoader;
import com.cdme.boluo.R;
import com.cdme.boluo.Utils.MD5Util;
import com.cdme.boluo.Utils.NumberUtil;
import com.cdme.boluo.adapter.FeaturedAdapter;
import com.cdme.boluo.adapter.MoviesAdapter;
import com.cdme.boluo.adapter.VideoCollectVideoListAdapter;
import com.cdme.boluo.custonView.CustomTextView;
import com.cdme.boluo.entity.FeaturedBin;
import com.cdme.boluo.entity.FilmInfo;
import com.cdme.boluo.jiemi.DataJiaJieMi;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.lzy.okgo.OkGo;
import com.lzy.okgo.callback.StringCallback;
import com.makeramen.roundedimageview.RoundedImageView;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * A simple {@link Fragment} subclass.
 * Use the {@link VideoCollectDetailFragment#newInstance} factory method to
 * create an instance of this fragment.
 */
public class VideoCollectDetailFragment extends BaseFragment {


    VideoCollectDetailFragment fragment;
    String id;
    private boolean isFirst = true;
private static FilmInfo filmInfo1;

    /* renamed from: b */
    public RoundedImageView img_cover;

    /* renamed from: c */
    public TextView tv_collect_title;

    /* renamed from: d */
    public RoundedImageView img_avatar;

    /* renamed from: e */
    public TextView tv_name;

    /* renamed from: f */
    public CustomTextView tv_num;

    /* renamed from: g */
    public TextView tv_intro;

    /* renamed from: h */
    public LinearLayout layout_like_collect;

    /* renamed from: i */
    public RecyclerView recyclerView;

    /* renamed from: j */
    public VideoCollectVideoListAdapter adapter;

    /* renamed from: k */
    public ImageView img_like_tag;

    /* renamed from: l */
    public TextView tv_like_hint;

    /* renamed from: m */
    public int f1095m;

    /* renamed from: n */
    public LinearLayout layout_user_info;

    /* renamed from: o */
    public View view_loading;

    /* renamed from: p */
//    public VideoCollectBean videoCollectBean;

    public VideoCollectDetailFragment() {
        // Required empty public constructor
    }


    public static VideoCollectDetailFragment newInstance(String param1) {
        VideoCollectDetailFragment fragment = new VideoCollectDetailFragment();
        fragment.fragment = fragment;
        fragment.id = param1;

        return fragment;
    }

    @Override
    protected int initLayout() {
        return R.layout.fragment_video_collect_detail;
    }

    @Override
    protected void initView() {
        this.img_cover = (RoundedImageView) mRootView.findViewById(R.id.img_cover);
        this.tv_collect_title = (TextView) mRootView.findViewById(R.id.tv_collect_title);
        this.img_avatar = (RoundedImageView) mRootView.findViewById(R.id.img_avatar);
        this.tv_name = (TextView) mRootView.findViewById(R.id.tv_name);
        this.tv_num = (CustomTextView) mRootView.findViewById(R.id.tv_num);
        this.tv_intro = (TextView) mRootView.findViewById(R.id.tv_intro);
        this.layout_like_collect = (LinearLayout) mRootView.findViewById(R.id.layout_like_collect);
//        this.layout_like_collect.setOnClickListener(this);
        this.recyclerView = (RecyclerView) mRootView.findViewById(R.id.recyclerView);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext());
        linearLayoutManager.setOrientation(RecyclerView.VERTICAL);
        this.recyclerView.setLayoutManager(linearLayoutManager);
//        this.f1092j = new VideoCollectVideoListAdapter();
//        this.recyclerView.setAdapter(this.f1092j);
//        this.f1092j.setOnItemClickListener(this);
        this.img_like_tag = (ImageView) mRootView.findViewById(R.id.img_like_tag);
        this.tv_like_hint = (TextView) mRootView.findViewById(R.id.tv_like_hint);
        this.layout_user_info = (LinearLayout) mRootView.findViewById(R.id.layout_user_info);
        this.view_loading = mRootView.findViewById(R.id.view_loading);
    }

    @Override
    protected void initData() {
//        Log.e("这个是什么玩意：",fragment.id);
        getDataOKGo(fragment.id);
    }




    private void getDataOKGo(String topic_id) {
        Map form = new HashMap();
        form.put("bundle_id", "com.doecn.blmv");
        form.put("token", "3b7a439549a63153594b5a14724400a6");
        form.put("oauth_id", "b2c305bf92a9dc90af3eae369764e54a");
        form.put("oauth_type", "android");
        form.put("version", "3.1.5");
        form.put("topic_id", topic_id);
        form.put("new_player", "fx");
        JSONObject jsonObject = new JSONObject(form);//转换成JSON格式
        String jsonStr = jsonObject.toString();
        long currentTimeMillis = System.currentTimeMillis() / 1000;
        String datajia = DataJiaJieMi.m15641b("ljhlksslgkjfhlksuo8472rju6p2od03", jsonStr);
        String sign = MD5Util.m15777a(DataJiaJieMi.m15636a("data=" + datajia + "&timestamp=" + currentTimeMillis + "kihfks3kjdhfksjh3kdjfs745dkslfh4"));

        OkGo.<String>post("http://api.myb6api.xyz:8080/api.php/api/usertopic/listmvOfTopic")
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
                        //                        Json格式化
//                        JsonParser jsonParsers = new JsonParser();
//                        JsonObject jsonOb = jsonParsers.parse(data).getAsJsonObject();
//                        Gson gson = new GsonBuilder().setPrettyPrinting().create();
//                        Log.e("返回数据：",gson.toJson(jsonOb));


                        List<FilmInfo> list = new ArrayList<>();
                        try {
                            JSONObject jsonObject = new JSONObject(data);
                            String student = jsonObject.optString("data", null);



                            JSONObject jsonOinfo= new JSONObject(student);
                            String info = jsonOinfo.optString("info", null);
                            JSONObject jsonInfo = new JSONObject(info);
                            String ids = jsonInfo.optString("id", null);
                            String uid = jsonInfo.optString("uid", null);
                            String is_top = jsonInfo.optString("is_top", null);
                            String titles = jsonInfo.optString("title", null);
                            String desp = jsonInfo.optString("desp", null);
                            String image = jsonInfo.optString("image", null);
                            String video_count = jsonInfo.optString("video_count", null);
                            String like_count = jsonInfo.optString("like_count", null);
                            String image_url = jsonInfo.optString("image_url", null);
                            String mv_id_ary = jsonInfo.optString("mv_id_ary", null);
                            String user1 = jsonInfo.optString("user", null);
                            JSONObject jsonUser = new JSONObject(user1);
                            String uidS = jsonUser.optString("uid", null);
                            String nicknames = jsonUser.optString("nickname", null);
                            String thumb = jsonUser.optString("thumb", null);
                            String expired_at = jsonUser.optString("expired_at", null);
                            String vip_level = jsonUser.optString("vip_level", null);
                            String uuid = jsonUser.optString("uuid", null);
                            String avatar_url1 = jsonUser.optString("avatar_url", null);
                            String expired_str = jsonUser.optString("expired_str", null);
                            String is_vip = jsonUser.optString("is_vip", null);
                            String sexType = jsonUser.optString("sexType", null);
//                            FilmInfo filmInfo = new FilmInfo();
//                            filmInfo.setId(ids);
//                            filmInfo.setTitle(titles);
//                            filmInfo.setImage_url(image_url);
//                            filmInfo1 = filmInfo;

                            getActivity().runOnUiThread(new Runnable() {
                                @Override
                                public void run() {
                                    ImgLoader.m9424b(image_url, img_cover, (int) R.drawable.bg_cover_default_horizontal);
                                    tv_collect_title.setText(titles);
                                    ImgLoader.m9426b(getContext(), avatar_url1, img_avatar);
                                    tv_name.setText(nicknames);
//                                    m20555b(like_count);
                                    tv_num.setText(String.format("%s人喜欢ㆍ共%s集", NumberUtil.m9067a(Integer.parseInt(like_count), 1), String.valueOf(video_count)));

                                    String format = String.format("合集简介：%s", desp);
                                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                                    spannableStringBuilder.append((CharSequence) format);
                                    spannableStringBuilder.setSpan(new ForegroundColorSpan(-10066330), 5, format.length(), 33);
                                    tv_intro.setText(spannableStringBuilder);
                                    layout_user_info.setOnClickListener(new View.OnClickListener() {
                                        @Override
                                        public void onClick(View view) {
                                            showToast("layout_user_info");
                                        }
                                    });
                                }
                            });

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
                            isFirst = false;
                        } else {
                            Message message = new Message();
                            message.what = 2;
                            message.obj = list;
                            handler.sendMessage(message);
                        }
//                        Log.e("有多少：",);
//                        Log.e("有多少：",);

                    }
                });
    }



    Handler handler = new Handler() {
        @SuppressLint("HandlerLeak")
        @Override
        public void handleMessage(@NonNull Message msg) {
            super.handleMessage(msg);
            if (msg.what == 1) {
//                tuiJianList = (List<FilmInfo>) msg.obj;
                adapter = new VideoCollectVideoListAdapter(mRootView.getContext(), (List<FilmInfo>) msg.obj);
                recyclerView.setAdapter(adapter);
                view_loading.setVisibility(View.GONE);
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




}