package com.aliyun.alink.linksdk.cmp.manager.connect.auth.mqtt;

import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class MobileTripleValue {
    public String deviceName;
    public String deviceSecret;
    public String productKey;

    public MobileTripleValue(String str, String str2, String str3) {
        this.productKey = str;
        this.deviceName = str2;
        this.deviceSecret = str3;
    }

    public boolean checkValid() {
        return (TextUtils.isEmpty(this.productKey) || TextUtils.isEmpty(this.deviceName) || TextUtils.isEmpty(this.deviceSecret)) ? false : true;
    }

    public Map<String, String> getMap() {
        HashMap map = new HashMap();
        map.put("PK", this.productKey);
        map.put("DN", this.deviceName);
        map.put("DS", this.deviceSecret);
        return map;
    }
}
