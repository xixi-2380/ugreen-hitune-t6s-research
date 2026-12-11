package com.aliyun.alink.linksdk.tmp.utils;

import android.text.TextUtils;
import com.aliyun.alink.linksdk.tools.AError;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class ErrorInfo {
    private int mErrorCode;
    private String mErrorMsg;

    public ErrorInfo(int i3, String str) {
        this.mErrorCode = i3;
        this.mErrorMsg = str;
    }

    public int getErrorCode() {
        return this.mErrorCode;
    }

    public String getErrorMsg() {
        return this.mErrorMsg;
    }

    public boolean isSuccess() {
        int i3 = this.mErrorCode;
        if (i3 != 0) {
            return i3 >= 200 && i3 < 300;
        }
        return true;
    }

    public void setErrorCode(int i3) {
        this.mErrorCode = i3;
    }

    public void setErrorMsg(String str) {
        this.mErrorMsg = str;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.mErrorCode);
        sb2.append(TextUtils.isEmpty(this.mErrorMsg) ? TmpConstant.GROUP_ROLE_UNKNOWN : this.mErrorMsg);
        return sb2.toString();
    }

    public ErrorInfo(AError aError) {
        if (aError != null) {
            this.mErrorCode = aError.getCode();
            this.mErrorMsg = aError.getMsg();
        }
    }
}
