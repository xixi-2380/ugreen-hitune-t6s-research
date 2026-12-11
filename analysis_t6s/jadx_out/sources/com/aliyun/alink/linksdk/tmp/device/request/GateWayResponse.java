package com.aliyun.alink.linksdk.tmp.device.request;

import android.text.TextUtils;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class GateWayResponse<T> implements Serializable {
    public int code;
    public T data;
    public String localizedMsg;
    public String message;

    public void setData(T t3) {
        this.data = t3;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("code:");
        sb2.append(this.code);
        sb2.append("message:");
        boolean zIsEmpty = TextUtils.isEmpty(this.message);
        String str = TmpConstant.GROUP_ROLE_UNKNOWN;
        sb2.append(zIsEmpty ? TmpConstant.GROUP_ROLE_UNKNOWN : this.message);
        sb2.append("data:");
        if (this.data != null) {
            str = this.message;
        }
        sb2.append(str);
        return sb2.toString();
    }
}
