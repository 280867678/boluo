package com.cdme.boluo.api;

import com.cdme.boluo.entity.FilmInfo;
import com.cdme.boluo.entity.TypeInfoEntity;

import java.util.ArrayList;
import java.util.List;

public class ApiConfig {
    public static  String x_auth;   //视频请求头信息
    public static  String refer;
    public static  String dekey;   //图片视频密钥
    public static List<TypeInfoEntity> typeList = new ArrayList<>();
    public static final String URl = "http://api.myb6api.xyz:8080/api.php/";


    public static final int PAGE_SIZE = 5;
    public static final String BASE_URl = "http://192.168.31.32:8080/renren-fast";
    public static final String LOGIN = "/app/login"; //登录
    public static final String REGISTER = "/app/register";//注册
    public static final String VIDEO_LIST_ALL = "/app/videolist/listAll";//所有类型视频列表
    public static final String VIDEO_LIST_BY_CATEGORY = "/app/videolist/getListByCategoryId";//各类型视频列表
    public static final String VIDEO_CATEGORY_LIST = "/app/videocategory/list";//视频类型列表
    public static final String NEWS_LIST = "/app/news/api/list";//资讯列表
    public static final String VIDEO_UPDATE_COUNT = "/app/videolist/updateCount";//更新点赞,收藏,评论
    public static final String VIDEO_MYCOLLECT = "/app/videolist/mycollect";//我的收藏

}
