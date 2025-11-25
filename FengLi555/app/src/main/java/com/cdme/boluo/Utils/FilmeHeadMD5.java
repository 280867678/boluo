package com.cdme.boluo.Utils;

import java.security.MessageDigest;
import java.util.Random;

public class FilmeHeadMD5 {
    /**
     *  b(String arg6) 加密方法
     * @param arg6  加密内容
     *              ca3a2848d4e4417eb6ebfbffdc1f3212   X_auth()
     * @return
     */
    public static String b(String arg6) {
        String v0 = "ca3a2848d4e4417eb6ebfbffdc1f3212";//AppConfig.getInstance().getConfig().getPlayer_cfg().getX_auth();
        long v1 = 1642506087;//System.currentTimeMillis() / 1000 + 60;
        String v1_1 = v1 + "";
        String v2 = FilmeHeadMD5.a(8);
        v0 = "md5" + "|" + v0 + "|" + v1_1 + "|" + v2;
        v1_1 = "md5" + "|" + v1_1 + "|" + v2;
        StringBuilder v2_1 = new StringBuilder();
        v2_1.append(v0);
        v2_1.append("|");
        v2_1.append(arg6);
        arg6 = FilmeHeadMD5.a(v2_1.toString());
        return v1_1 + "|" + arg6;
    }

    public static String a(int arg7) {
        Random v0 = new Random();
        String v1 = "";
        int v2;
        for(v2 = 0; v2 < arg7; ++v2) {
            int v3 = 2;
            String v5 = "char";
            String v6 = "num";
            String v4 = v0.nextInt(v3) % v3 == 0 ? v5 : v6;
            if(v5.equalsIgnoreCase(v4)) {
                v3 = v0.nextInt(v3) % v3 == 0 ? 65 : 97;
                v1 = v1 + (((char)(v0.nextInt(26) + v3)));
            }
            else {
                if(!v6.equalsIgnoreCase(v4)) {

                }

                v1 = v1 + String.valueOf(v0.nextInt(10));
            }


        }

        return v1;
    }



    public static String a(String arg2) {
        try {
            arg2 = FilmeHeadMD5.a(MessageDigest.getInstance("MD5").digest(arg2.getBytes("UTF-8")));
        }
        catch(Exception v2) {
            v2.printStackTrace();
            arg2 = "";
        }

        return arg2;
    }

    public static String a(byte[] arg5) {
        StringBuilder v0 = new StringBuilder();
        int v1 = arg5.length;
        int v2;
        for(v2 = 0; v2 < v1; ++v2) {
            int v3 = arg5[v2];
            if(v3 < 0) {
                v3 += 0x100;
            }

            if(v3 < 16) {
                v0.append("0");
            }

            v0.append(Integer.toHexString(v3));
        }

        return v0.toString();
    }

}
