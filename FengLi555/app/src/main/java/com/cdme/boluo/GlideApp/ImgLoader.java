package com.cdme.boluo.GlideApp;

import android.content.Context;
import android.widget.ImageView;

import com.bumptech.glide.Glide;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.cdme.boluo.R;



public class ImgLoader {
    public static void m15399a(String str, ImageView imageView) {
        m15406c(str, imageView, R.drawable.ic_launcher_background);
    }

    public static void m15406c(String str, ImageView imageView, int i) {
        Glide.with(imageView.getContext()).load(str).error(i).placeholder(i).diskCacheStrategy(DiskCacheStrategy.ALL).into(imageView);
    }



    public static void m15403b(String str, ImageView imageView, int i) {
        Glide.with(imageView.getContext()).load(str).error(i).placeholder(i).diskCacheStrategy(DiskCacheStrategy.ALL).into(imageView);
    }







    public static void m9426b(Context context, String str, ImageView imageView) {
        m9422c(context, str, imageView, R.drawable.fq_ic_placeholder_avatar);
    }



    public static void m9422c(Context context, String str, ImageView imageView, int i) {
        if (context != null) {
            try {
                GlideApp.with(context).load(str).error(i).placeholder(i).diskCacheStrategy(DiskCacheStrategy.ALL).into(imageView);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public static void m9424b(String str, ImageView imageView, int i) {
        GlideApp.with(imageView.getContext()).load(str).error(i).placeholder(i).diskCacheStrategy(DiskCacheStrategy.ALL).into(imageView);
    }
}
