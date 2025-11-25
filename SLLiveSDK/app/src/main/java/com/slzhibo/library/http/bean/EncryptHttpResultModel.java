package com.slzhibo.library.http.bean;

import com.slzhibo.library.http.utils.EncryptUtil;
import com.slzhibo.library.utils.CommonTransferUtils;
import java.io.Serializable;

public class EncryptHttpResultModel implements Serializable {
    private final int code = 0;
    private final EncryptMode data = null;
    private String msg;
    private int status;

    public int getStatus() {
        return this.status;
    }

    public void setStatus(int i) {
        this.status = i;
    }

    public boolean isSuccess() {
        return this.code == 100001 || this.status == 1;
    }

    public String getMessage() {
        return this.msg;
    }

    public void setMessage(String str) {
        this.msg = str;
    }

    public int getCode() {
        return this.code;
    }

    public String getJsonData() {
        try {
            return this.data.getJsonData();
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }

    public static class EncryptMode implements Serializable {
        public String data;
        public String key;

        public String getJsonData() throws Exception {
            return EncryptUtil.DESDecrypt(EncryptUtil.RSADecrypt(CommonTransferUtils.getSingleton().ENCRYPT_API_KEY, this.key), this.data);
        }
    }
}
