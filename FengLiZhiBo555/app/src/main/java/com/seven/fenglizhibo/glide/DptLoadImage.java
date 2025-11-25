package com.seven.fenglizhibo.glide;



import android.content.Context;
import android.util.Log;
import android.widget.ImageView;

import com.bumptech.glide.Glide;

import com.seven.fenglizhibo.R;

import java.io.File;
import java.io.IOException;

public class DptLoadImage {

    private static final String TAG="mylog_DptLoadImage";
    /** 缓存文件夹的名称，清除缓存时可以指定这个文件夹*/
    private static final String DPT_CACHE_DIR="dptCache";


    public static void load(String imgUrl, final ImageView imageView){
        final Context context=imageView.getContext();
        String externalCacheDirPath=context.getExternalCacheDir().getAbsolutePath();
        File dptFileCacheDir=new File(externalCacheDirPath+ File.separator+DPT_CACHE_DIR);
        if (!dptFileCacheDir.exists()){
            Log.i(TAG,"不存在缓存文件夹，进行创建");
            dptFileCacheDir.mkdir();
        }
        //根据图片url获取存储的文件名称，防止地址泄露
        try {
            String fileName= CXAESUtil.encrypt(CXAESUtil.AES_KEY,imgUrl);
            //System.out.println("%%%%%%%%%%%%%%%%%%%%%%%%%%%%"+fileName);

            //判断这个文件本地是否存在
            File imageFile=new File(dptFileCacheDir,fileName);
            if (imageFile.exists()){
                //文件存在，直接加载文件，不用网络下载，直接进行解密成文件流
                Glide.with(context).load(new MyDptFile(imageFile)).placeholder(R.drawable.ic_launcher_background).into(imageView);
            }else{
                DptDownload.okHttpDownloadFile(imgUrl,dptFileCacheDir.getAbsolutePath(),fileName,new DptDownload.CallBackDownloadFile() {
                    @Override
                    public void onDownloadOk(final String str) {
                        ThreadUtils.runOnUI(new Runnable() {
                            @Override
                            public void run() {
                                Glide.with(context).load(new MyDptFile(new File(str))).into(imageView);
                            }
                        });
                    }

                    @Override
                    public void onFailure(IOException e) {
                        showErrorImage(imageView);
                    }
                });
            }
        } catch (Exception e) {
            e.printStackTrace();
            showErrorImage(imageView);
        }
    }

    /** 显示错误图片*/
    private static void showErrorImage(ImageView imageView){
        Glide.with(imageView).load(R.drawable.ic_launcher_background).into(imageView);
    }

    /** 获取缓存存在的路径*/
    public static File getEptCachePath(Context context){
        String externalCacheDirPath=context.getExternalCacheDir().getAbsolutePath();
        return new File(externalCacheDirPath+ File.separator+DPT_CACHE_DIR);
    }

}


